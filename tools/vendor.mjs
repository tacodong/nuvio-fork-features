#!/usr/bin/env node
// Copies the shared fixtures (and, on request, the master strings as a JS module) into a
// fork that cannot use a git submodule of this repository: the Smart TV app, which is public
// and builds in CI without access to this private repository.
//
//   node tools/vendor.mjs --to <fork checkout> [--features tivimate-guide,multi-language]
//                         [--strings <path in fork>.js] [--prefix lang_,tivimate_guide_]
//
// Writes <fork>/shared/nuvio-fork-features/:
//   features/<name>/fixtures/*.json   the fixtures, byte for byte
//   features/<name>/tokens.json       when the feature has one
//   SOURCE.json                       this repository's commit, so a fork can tell how old its copy is
// Files there are replaced on every run; do not edit them in the fork.

import fs from "node:fs";
import path from "node:path";
import { execFileSync } from "node:child_process";
import { fileURLToPath } from "node:url";

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), "..");
const FEATURES = path.join(ROOT, "features");

function parseArgs(argv) {
  const options = {};
  for (let index = 0; index < argv.length; index += 1) {
    const arg = argv[index];
    if (!arg.startsWith("--")) throw new Error(`Unexpected argument: ${arg}`);
    const next = argv[index + 1];
    if (next === undefined || next.startsWith("--")) options[arg.slice(2)] = true;
    else {
      options[arg.slice(2)] = next;
      index += 1;
    }
  }
  return options;
}

function git(...args) {
  return execFileSync("git", ["-C", ROOT, ...args], { encoding: "utf8" }).trim();
}

function main() {
  const options = parseArgs(process.argv.slice(2));
  if (!options.to || options.to === true) throw new Error("usage: node tools/vendor.mjs --to <fork checkout>");
  const fork = path.resolve(options.to);
  if (!fs.existsSync(path.join(fork, ".git"))) throw new Error(`${fork} is not a git checkout`);
  if (git("status", "--porcelain")) {
    throw new Error("nuvio-fork-features has uncommitted changes: commit them first, so SOURCE.json names a real commit");
  }

  const names =
    options.features && options.features !== true
      ? String(options.features).split(",").filter(Boolean)
      : fs.readdirSync(FEATURES).filter((name) => fs.existsSync(path.join(FEATURES, name, "fixtures")));

  const out = path.join(fork, "shared", "nuvio-fork-features");
  fs.rmSync(out, { recursive: true, force: true });
  let files = 0;
  for (const name of names) {
    const source = path.join(FEATURES, name);
    if (!fs.existsSync(source)) throw new Error(`No feature named ${name}`);
    const target = path.join(out, "features", name);
    const fixtures = path.join(source, "fixtures");
    if (fs.existsSync(fixtures)) {
      fs.mkdirSync(path.join(target, "fixtures"), { recursive: true });
      for (const file of fs.readdirSync(fixtures).filter((file) => file.endsWith(".json"))) {
        fs.copyFileSync(path.join(fixtures, file), path.join(target, "fixtures", file));
        files += 1;
      }
    }
    if (fs.existsSync(path.join(source, "tokens.json"))) {
      fs.mkdirSync(target, { recursive: true });
      fs.copyFileSync(path.join(source, "tokens.json"), path.join(target, "tokens.json"));
      files += 1;
    }
  }

  const stamp = {
    repository: "tacodong/nuvio-fork-features",
    commit: git("rev-parse", "HEAD"),
    committed: git("show", "-s", "--format=%cI", "HEAD"),
    features: names,
    note: "Copied by tools/vendor.mjs in nuvio-fork-features. Do not edit: change the fixtures there and run the tool again."
  };
  fs.writeFileSync(path.join(out, "SOURCE.json"), `${JSON.stringify(stamp, null, 2)}\n`);

  if (options.strings && options.strings !== true) {
    const args = [path.join(ROOT, "tools", "strings.mjs"), "js", "--out", path.join(fork, options.strings)];
    if (options.prefix && options.prefix !== true) args.push("--prefix", String(options.prefix));
    execFileSync(process.execPath, args, { stdio: "inherit" });
  }
  console.log(`vendored ${files} file(s) from ${stamp.commit.slice(0, 12)} into ${path.relative(process.cwd(), out) || out}`);
}

try {
  main();
} catch (error) {
  console.error(error.message);
  process.exit(1);
}
