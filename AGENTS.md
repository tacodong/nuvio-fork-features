# Agent guide: nuvio-fork-features

For Claude Code, Codex and any other coding agent. `CLAUDE.md` imports this file. [README.md](README.md) explains the layout and the commands; this file says when to use them.

This repository holds what my Nuvio forks share: Android TV (`tacodong/NuvioPlusIPTV`), Desktop (`tacodong/NuvioPlusIPTV-Desktop`), Smart TV (`tacodong/NuvioPlusIPTV-SmartTV`), Roku (`tacodong-forks/NuvioPlusIPTV-Roku`) and the Rust desktop prototype (`tacodong/NuvioDesktop-rs`). Each fork's own `AGENTS.md` points back here, except Rust desktop, which has none yet.

Language features go to every fork and come first. Interface features are separate and decided fork by fork. Don't mix the two in one fork PR.

## Before you change a fork feature

1. Read [FEATURES.md](FEATURES.md). It says which shared features exist, which fork each came from, and what each fork has today.
2. If the work touches a feature listed there, read its `features/<name>/spec.md` before you edit the fork. The spec is the agreed behaviour; the fork's screen follows it.
3. If the feature is not listed but another fork might want it, finish it in the fork first. Then offer to write it up here (step 2 of "Working on a feature" in the README). Don't make that decision alone.

## Where a change goes

| The change | Goes in |
|---|---|
| Behaviour every fork should share: rules, maths, parsing, codes, defaults | Here first: spec, fixtures, `kotlin/`. Then each fork picks up the new version. |
| A screen, layout or input for one platform (d-pad, mouse, touch, JS DOM) | That fork only, following the spec. |
| Sizes, gaps, colours and timings that should match across forks | `features/<name>/tokens.json`, then each fork. |
| New user-facing text for a shared feature | `strings/values/strings.xml` here, then copy it into each fork with `tools/strings.mjs`. |
| A bug that the fixtures don't cover | First add a fixture case here that fails, then fix the code here and in the forks. |

If a fork's own code disagrees with a fixture, the fixture wins unless the spec says otherwise. Fix the fork, or change the spec and fixtures here on purpose and raise the feature's version.

## Order of work for a shared change

1. **Here:** update the spec, tokens and fixtures. Generate expected values from real code, not by hand. Port the logic to `kotlin/` and run the checks in the README. Raise the version in `FEATURES.md` if behaviour changed. Commit, push, PR, merge to `main`.
2. **Each fork that should have it**, on its own branch and PR:
   - Kotlin forks: `git submodule update --remote shared/nuvio-fork-features`, rebuild, and run the fork's tests. They include the library's fixture tests and the fork's `SharedFixtureParityTest`, which runs the fork's own code against the fixtures. Where it fails, change the fork's own code to match, or, if the fork should stay different for now, add the case to the test's known differences with the reason.
   - Smart TV: `node tools/vendor.mjs --to <Smart TV checkout> --features <name>` from a clean commit here, then run `npm run test:livetv`.
   - Roku and Rust desktop: port the rules by hand and test them with the fixtures; see the feature's spec.
   - If strings changed, rerun the strings command.
3. **Here again:** update that fork's cell in `FEATURES.md` ("Checked at vN", the fork's commit, and its known differences).

A fork moves to a new version only when its own PR does. Never push a fork's submodule pointer to a commit that isn't on `main` here.

## Rules

- **Upstream files keep their own code.** A fork never replaces code in a file that comes from upstream with a call to this library. That keeps the fork's upstream merges easy and lets any feature go to homelessbrian as an ordinary PR. The forks keep to the shared behaviour by testing their own code against the fixtures instead. Only fork-owned files may call the library (today Desktop's `TmdbLanguageRow.desktop.kt` and `DateSkeletonDisplay.desktop.kt`). Any edit to an upstream file stays small and is marked `// Live TV (fork)`.
- **When upstream takes a feature,** upstream's code becomes the fork's code. Keep the fork's parity test: it then checks upstream's version against the spec. Mark the fork's cell in `FEATURES.md` "Upstream" with the upstream commit. If upstream changed the behaviour, decide whether the spec follows upstream (raise the version here) or the difference is pinned.
- `kotlin/src/commonMain` uses the Kotlin standard library only and must compile with the oldest fork compiler (Kotlin 2.3.0). No JVM-only APIs: the Desktop fork also compiles it for iOS.
- Never commit secrets, keys, provider logins, real playlists or provider addresses. The Android TV `LIVETV_APP_KEY` never comes here.
- Licence GPL-3.0, as the forks.
- This repository is public.
