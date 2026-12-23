# Features by fork

Versions are this repository's feature versions (the spec, tokens and fixtures together). A fork's cell says what that fork has today and from where.

| Feature | Version | Smart TV (Samsung, LG) | Android TV | Desktop | Shared here |
|---|---|---|---|---|---|
| [TiviMate-style guide](features/tivimate-guide/spec.md) | 1 | **Origin. Checked at v1.** Shipped on `codex/live-tv-phase1` (8a9123f0, guide display options fe2e2777). Its Live TV tests read the vendored fixtures v1 since PR #2 (2fefb5620). | Not started. Has Brian's guide. **Title marks checked at v1** since PR #3 (daa28f3bb); agrees with every case since PR #5 (83921eb14). Its own base64 (lenient) and 2-hour window (epoch floor) differ from the spec and are not tested yet. | Not started. Has Brian's guide plus a group rail you can hide and a TiviMate-style channel column (19179ca59), not checked against the fixtures. | Kotlin `livetv/` (title marks, strict base64, window, rows, column, blocks); fixtures; tokens; 47 `tivimate_guide_*` strings (English). |
| [Multi-language](features/multi-language/spec.md) | 1 | Not started. Has its own language names. | Partly. **Checked at v1** since PR #3 (daa28f3bb): the same 78-language list and TMDB extras, in its own code. Agrees with every code case since PR #5 (83921eb14). Known difference: stores `pt-br` (shared `pt-BR`). No translated names, no original-language option, no date skeletons. | **Origin. Checked at v1** (PR #60 118fa44dc, then PR #61 9a178ec99): its own code in the upstream files passes every fixture case; its fork-owned TMDB picker and date formatting call the library. Shipped on `desktop` in PR #50 (bbc401051) and b4751a005, building on PR #32 and #44. | Kotlin `language/` (language list and codes, TMDB codes, date skeletons); fixtures; `lang_*` names in 30 locales and the TMDB picker strings. |
| [Modern Interface](features/modern-interface/spec.md) | 1 (reference) | Partly. First port on `claude/android-1.2.0` was written from source only and needs rework against this. | **Origin** (homelessbrian's 1.2.0). | Partly. Has the Modern screens on `desktop` (PR #63, #66), not yet compared with the TV app; the spec lists what to compare first. | Written reference and tokens. No fixtures, so nothing to vendor or check yet. |

## States

- **Origin**: where the feature was built; the spec describes this fork's behaviour.
- **Checked at vN**: the fork's tests run its own code against the fixtures at feature version N (Kotlin forks: `SharedFixtureParityTest`; Smart TV: its Live TV tests on the vendored fixtures). Known differences are listed in the test and here.
- **Upstream**: homelessbrian merged it; the fork's code is upstream's and the fork's test still checks it.
- **Partly**: the fork has its own version of some of it.
- **Not started**.

## Versions

| Feature | Version | Date | Commit | What changed |
|---|---|---|---|---|
| tivimate-guide | 1 | 2026-12-21 | 21064d6 | First spec, tokens and fixtures from Smart TV `codex/live-tv-phase1` @ 8a9123f0. Pins every NEW mark removed (Android) with spaces tidied (Smart TV), and the half-hour floor on the local clock. |
| multi-language | 1 | 2026-12-21 | 21064d6 | First spec and fixtures from Desktop `desktop` @ 8d07f5c42 (PR #50, b4751a005). |
| modern-interface | 1 | 2026-12-22 | this PR | First reference for Android TV 1.2.0: Live TV, player and Sports, from the running app and its source. |

Raise a feature's version when its fixtures or spec change behaviour, and say so here; forks then move to it when they choose.
