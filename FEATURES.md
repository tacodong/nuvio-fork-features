# Features by fork

Versions are this repository's feature versions (the spec, tokens and fixtures together). A fork's cell says what that fork has today and from where.

| Feature | Version | Smart TV (Samsung, LG) | Android TV | Desktop | Shared here |
|---|---|---|---|---|---|
| [TiviMate-style guide](features/tivimate-guide/spec.md) | 1 | **Origin. Wired at v1.** Shipped on `codex/live-tv-phase1` (8a9123f0, guide display options fe2e2777). Its Live TV tests read the vendored fixtures v1 since PR #2 (2fefb5620). | Not started. Has Brian's guide; pure logic it already shares in its own code: title marks, base64 (lenient, see spec), 2-hour window (epoch floor, see spec). | Not started. | Kotlin `livetv/` (title marks, strict base64, window, rows, column, blocks); fixtures; tokens; 47 `tivimate_guide_*` strings (English). |
| [Multi-language](features/multi-language/spec.md) | 1 | Not started. Has its own language names. | Partly: same language list and TMDB extras in its own code; no translated names, no original-language option, no date skeletons. Not wired to the library. | **Origin. Wired at v1** since PR #60 (118fa44dc): compiles the library through the `shared/nuvio-fork-features` submodule and runs its fixture tests in `desktopTest`. Shipped on `desktop` in PR #50 (bbc401051) and b4751a005, building on PR #32 and #44. | Kotlin `language/` (language list and codes, TMDB codes, date skeletons); fixtures; `lang_*` names in 30 locales and the TMDB picker strings. |

## States

- **Origin**: where the feature was built; the spec describes this fork's behaviour.
- **Wired at vN**: the fork compiles the shared library (Kotlin) or tests against the shared fixtures (Smart TV) at feature version N, and its screen follows that spec.
- **Partly**: the fork has its own version of some of it, not tied to this repository.
- **Not started**.

## Versions

| Feature | Version | Date | Commit | What changed |
|---|---|---|---|---|
| tivimate-guide | 1 | 2026-12-21 | 21064d6 | First spec, tokens and fixtures from Smart TV `codex/live-tv-phase1` @ 8a9123f0. Pins every NEW mark removed (Android) with spaces tidied (Smart TV), and the half-hour floor on the local clock. |
| multi-language | 1 | 2026-12-21 | 21064d6 | First spec and fixtures from Desktop `desktop` @ 8d07f5c42 (PR #50, b4751a005). |

Raise a feature's version when its fixtures or spec change behaviour, and say so here; forks then move to it when they choose.
