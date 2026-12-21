#!/usr/bin/env node
// The master strings (strings/values*/strings.xml) for the forks.
//
//   node tools/strings.mjs check
//       Every translation key exists in values/, no key twice, the same format
//       arguments (%1$s, %2$d) as values/.
//   node tools/strings.mjs js --out <file.js> [--prefix lang_,tivimate_guide_]
//       An ES module for the Smart TV app: FORK_FEATURE_STRINGS[locale][key],
//       with the Smart TV app's locale codes (pt-br, zh-tw, sr-latn) and Android
//       escapes decoded. Strings keep Android format arguments (%1$d).
//   node tools/strings.mjs android --res <fork res dir> [--file strings_fork_features.xml]
//                                  [--prefix …] [--skip-existing]
//       Copies the master strings into a Kotlin fork's resource folder as one
//       fork-owned file per locale. --skip-existing leaves out keys the fork
//       already defines in its other files (so resource merging finds no
//       duplicates).
//
// No dependencies: Node 20 or later.

import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

const ROOT = path.resolve(path.dirname(fileURLToPath(import.meta.url)), "..");
const MASTER = path.join(ROOT, "strings");

// Android resource qualifier -> Smart TV locale code (js/i18n/index.js SUPPORTED_LOCALES).
const JS_LOCALES = {
  "b+zh+Hant": "zh-tw",
  "zh-rTW": "zh-tw",
  "zh": "zh-cn",
  "zh-rCN": "zh-cn",
  "pt-rBR": "pt-br",
  "pt": "pt-pt",
  "pt-rPT": "pt-pt",
  "b+es+419": "es-419",
  "b+sr+Latn": "sr-latn",
  "iw": "he",
  "in": "id",
  "nb": "no"
};

function parseArgs(argv) {
  const [command, ...rest] = argv;
  const options = {};
  for (let index = 0; index < rest.length; index += 1) {
    const arg = rest[index];
    if (!arg.startsWith("--")) throw new Error(`Unexpected argument: ${arg}`);
    const name = arg.slice(2);
    const next = rest[index + 1];
    if (next === undefined || next.startsWith("--")) options[name] = true;
    else {
      options[name] = next;
      index += 1;
    }
  }
  return { command, options };
}

const STRING = /<string\s+name="([^"]+)"[^>]*>([\s\S]*?)<\/string>/g;

// { key: { raw, xml } } in file order.
export function readStrings(file) {
  const text = fs.readFileSync(file, "utf8").replace(/<!--[\s\S]*?-->/g, "");
  const out = new Map();
  for (const match of text.matchAll(STRING)) {
    if (out.has(match[1])) throw new Error(`${file}: "${match[1]}" twice`);
    out.set(match[1], { raw: match[2], xml: match[0] });
  }
  return out;
}

function localeDirs() {
  return fs
    .readdirSync(MASTER, { withFileTypes: true })
    .filter((entry) => entry.isDirectory() && /^values(-|$)/.test(entry.name))
    .map((entry) => entry.name)
    .sort((a, b) => (a === "values" ? -1 : b === "values" ? 1 : a.localeCompare(b)));
}

function qualifierOf(dir) {
  return dir === "values" ? "" : dir.slice("values-".length);
}

function jsLocaleOf(dir) {
  const qualifier = qualifierOf(dir);
  if (!qualifier) return "en";
  return JS_LOCALES[qualifier] || qualifier.toLowerCase().replace("-r", "-");
}

function formatArgs(raw) {
  return [...raw.matchAll(/%(\d+\$)?[-#+ 0,(]*\d*(?:\.\d+)?[sdfx]/g)].map((m) => m[0]).sort();
}

// Android string escapes and XML entities, as Android's resource compiler reads them.
export function decodeAndroidString(raw) {
  let text = raw.trim();
  if (text.length >= 2 && text.startsWith('"') && text.endsWith('"')) text = text.slice(1, -1);
  text = text
    .replace(/&lt;/g, "<")
    .replace(/&gt;/g, ">")
    .replace(/&quot;/g, '"')
    .replace(/&apos;/g, "'")
    .replace(/&#(\d+);/g, (_, code) => String.fromCodePoint(Number(code)))
    .replace(/&#x([0-9a-f]+);/gi, (_, code) => String.fromCodePoint(parseInt(code, 16)))
    .replace(/&amp;/g, "&");
  return text.replace(/\\(u[0-9a-fA-F]{4}|.)/g, (_, escaped) => {
    if (escaped[0] === "u" && escaped.length === 5) return String.fromCharCode(parseInt(escaped.slice(1), 16));
    return { n: "\n", t: "\t" }[escaped] ?? escaped;
  });
}

function prefixFilter(options) {
  if (!options.prefix || options.prefix === true) return () => true;
  const prefixes = String(options.prefix).split(",").filter(Boolean);
  return (key) => prefixes.some((prefix) => key.startsWith(prefix));
}

function check() {
  const base = readStrings(path.join(MASTER, "values", "strings.xml"));
  let problems = 0;
  for (const dir of localeDirs()) {
    if (dir === "values") continue;
    const strings = readStrings(path.join(MASTER, dir, "strings.xml"));
    for (const [key, value] of strings) {
      if (!base.has(key)) {
        console.error(`${dir}: "${key}" is not in values/`);
        problems += 1;
      } else if (formatArgs(value.raw).join() !== formatArgs(base.get(key).raw).join()) {
        console.error(`${dir}: "${key}" has format arguments ${formatArgs(value.raw)}; values/ has ${formatArgs(base.get(key).raw)}`);
        problems += 1;
      }
    }
  }
  if (problems) {
    console.error(`${problems} problem(s)`);
    process.exit(1);
  }
  console.log(`strings ok: ${base.size} keys, ${localeDirs().length - 1} translations`);
}

function toJs(options) {
  if (!options.out || options.out === true) throw new Error("js needs --out <file.js>");
  const keep = prefixFilter(options);
  const bundle = {};
  for (const dir of localeDirs()) {
    const locale = jsLocaleOf(dir);
    const messages = (bundle[locale] = bundle[locale] || {});
    for (const [key, value] of readStrings(path.join(MASTER, dir, "strings.xml"))) {
      if (keep(key)) messages[key] = decodeAndroidString(value.raw);
    }
  }
  const header = [
    "// Generated by nuvio-fork-features tools/strings.mjs from strings/values*/strings.xml.",
    "// Do not edit here: change the master strings and run the tool again.",
    "// Missing keys in a locale fall back to \"en\". Format arguments are Android's (%1$d)."
  ].join("\n");
  const body = `export const FORK_FEATURE_STRINGS = ${JSON.stringify(bundle, null, 2)};\n`;
  fs.mkdirSync(path.dirname(path.resolve(options.out)), { recursive: true });
  fs.writeFileSync(options.out, `${header}\n${body}`);
  console.log(`wrote ${options.out}: ${Object.keys(bundle).length} locales`);
}

function existingKeys(resDir, skipFile) {
  const keys = new Set();
  if (!fs.existsSync(resDir)) return keys;
  for (const dir of fs.readdirSync(resDir)) {
    const full = path.join(resDir, dir);
    if (!/^values/.test(dir) || !fs.statSync(full).isDirectory()) continue;
    for (const file of fs.readdirSync(full)) {
      if (!file.endsWith(".xml") || file === skipFile) continue;
      try {
        for (const key of readStrings(path.join(full, file)).keys()) keys.add(key);
      } catch (_) {
        // Not a strings file the simple reader understands: nothing to skip from it.
      }
    }
  }
  return keys;
}

function toAndroid(options) {
  if (!options.res || options.res === true) throw new Error("android needs --res <fork res dir>");
  const file = options.file && options.file !== true ? options.file : "strings_fork_features.xml";
  const keep = prefixFilter(options);
  const skip = options["skip-existing"] ? existingKeys(options.res, file) : new Set();
  let written = 0;
  for (const dir of localeDirs()) {
    const strings = [...readStrings(path.join(MASTER, dir, "strings.xml"))].filter(
      ([key]) => keep(key) && !skip.has(key)
    );
    const target = path.join(options.res, dir, file);
    if (!strings.length) {
      if (fs.existsSync(target)) fs.rmSync(target);
      continue;
    }
    const lines = [
      '<?xml version="1.0" encoding="utf-8"?>',
      "<!-- Generated by nuvio-fork-features tools/strings.mjs. Change the master strings there, then run it again. -->",
      "<resources>",
      ...strings.map(([, value]) => `    ${value.xml}`),
      "</resources>",
      ""
    ];
    fs.mkdirSync(path.dirname(target), { recursive: true });
    fs.writeFileSync(target, lines.join("\n"));
    written += 1;
  }
  console.log(`wrote ${file} in ${written} folder(s) under ${options.res}${skip.size ? `, skipping ${skip.size} keys the fork already has` : ""}`);
}

const isMain = process.argv[1] && path.resolve(process.argv[1]) === fileURLToPath(import.meta.url);
if (isMain) {
  const { command, options } = parseArgs(process.argv.slice(2));
  try {
    if (command === "check") check();
    else if (command === "js") toJs(options);
    else if (command === "android") toAndroid(options);
    else {
      console.error("usage: node tools/strings.mjs check | js --out <file> | android --res <dir>");
      process.exit(2);
    }
  } catch (error) {
    console.error(error.message);
    process.exit(1);
  }
}
