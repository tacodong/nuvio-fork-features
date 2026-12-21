# Agent guide: nuvio-fork-features

For Claude Code, Codex and any other coding agent. `CLAUDE.md` imports this file. [README.md](README.md) explains the layout and the commands; this file says when to use them.

This repository holds what my three Nuvio + IPTV forks share: the Android TV app (`tacodong/NuvioPlusIPTV`), Desktop (`tacodong/NuvioPlusIPTV-Desktop`) and Smart TV (`tacodong/NuvioPlusIPTV-SmartTV`). Each fork's own `AGENTS.md` points back here.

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
   - Kotlin forks: `git submodule update --remote shared/nuvio-fork-features`, rebuild, and run the fork's tests, which include these fixture tests.
   - Smart TV: `node tools/vendor.mjs --to <Smart TV checkout> --features <name>` from a clean commit here, then run `npm run test:livetv`.
   - If strings changed, rerun the strings command.
3. **Here again:** update that fork's cell in `FEATURES.md` ("Wired at vN" and the fork's commit).

A fork moves to a new version only when its own PR does. Never push a fork's submodule pointer to a commit that isn't on `main` here.

## Rules

- Keep each fork's upstream merges easy. Code that calls the library from files that come from upstream stays small and is marked `// Live TV (fork)`. New code goes in fork-owned files.
- `kotlin/src/commonMain` uses the Kotlin standard library only and must compile with the oldest fork compiler (Kotlin 2.3.0). No JVM-only APIs: the Desktop fork also compiles it for iOS.
- Never commit secrets, keys, provider logins, real playlists or provider addresses. The Android TV `LIVETV_APP_KEY` never comes here.
- Licence GPL-3.0, as the forks.
- This repository is public.
