# Features by fork

Versions are this repository's feature versions (the spec, tokens and fixtures together). A fork's cell says what that fork has today and from where.

| Feature | Version | Smart TV (Samsung, LG) | Android TV | Desktop | Shared here |
|---|---|---|---|---|---|
| [TiviMate-style guide](features/tivimate-guide/spec.md) | 1 | **Origin. On hold.** `main` now shows Android TV's Modern guide. The TiviMate guides are kept on `livetv-tivimate-grid` (f1ddb06c, shipped in 1.7.1) and `livetv-tivimate-guide` (1d7bce8a); do not delete either branch. The title mark tests on `main` still read the vendored fixtures v1 (PR #2, 2fefb5620). | On hold. Has Brian's Modern guide. **Title marks checked at v1** since PR #3 (daa28f3bb); agrees with every case since PR #5 (83921eb14). Its own base64 (lenient) and 2-hour window (epoch floor) differ from the spec and are not tested yet. | On hold. Shows Android TV's Modern guide (`MuiGuide.kt`, PR #63, #66, #70). The older guide with a group rail and TiviMate-style column (19179ca59) is no longer shown; its code stays in the tree to keep upstream merges easy. | Kotlin `livetv/` (title marks, strict base64, window, rows, column, blocks); fixtures; tokens; 47 `tivimate_guide_*` strings (English). |
| [Modern Interface](features/modern-interface/spec.md): Live TV, full-screen player, Sports, and the ordinary pages | 2 (reference) | Has all of it. Ported in PR #7 (72512232f), released in 1.8.0; fixes in PR #8 and #10. Compared with the 1.2.0 app side by side and tried on an LG. Live TV and Sports playback have been used on a 2019 Samsung, but its screens haven't been compared. | **Origin** (homelessbrian's 1.2.0). `dev` is newer than this reference; the spec lists what changed. | Partly. Live TV and Sports match: PR #63, #66, #70 (6fc145627) and #71 (18e106712), compared with captures of the TV app. The full-screen player keeps Desktop's own controls. Arrow keys reach items inside scrolling lists since PR #75 (15a5e6153). | Written reference and tokens. No fixtures, so nothing to vendor or check. |
| [Multi-language](features/multi-language/spec.md): language lists, metadata language, original-language titles, dates | 2 | Partly. Has the metadata language and its own language names. No original-language titles. | Partly. **Checked at v1** since PR #3 (daa28f3bb): the same 78-language list and TMDB extras, in its own code. Agrees with every code case since PR #5 (83921eb14). Known difference: stores `pt-br` (shared `pt-BR`). No translated names, no date skeletons. **Original-language titles were built here** but aren't merged: `feat/tmdb-original-language` (4a9e513eb), no PR. | Has all of it. **Checked at v1** (PR #60 118fa44dc, then PR #61 9a178ec99): its own code in the upstream files passes every v1 fixture case; its fork-owned TMDB picker and date formatting call the library. **Origin** of the lists, pickers and dates: PR #50 (bbc401051) and b4751a005. Original-language titles came from Android TV in PR #32 and #44. | Kotlin `language/` (language list and codes, TMDB codes, original-language text, date skeletons); fixtures; `lang_*` names in 30 locales, the TMDB picker and original-language strings (English). |
| [Voice search languages](features/voice-search-languages/spec.md) | 2 | Not possible: voice comes from the TV's own keyboard. | **Origin.** Merged in PR #7 (76d29e887) and tried on a TV. Has all of version 2. **Checked at v2** since PR #9 (60379fe3c); agrees with every case. | Merged in PR #58 (2bf118fcd). Has all of version 2. **Checked at v2** since PR #80 (f3346f9ec); agrees with every case. Needs a test with a real microphone. Adds voice search itself too. | Kotlin `search/` (languages offered, saved pick, switching, button codes); fixtures; 5 strings, translated. |
| [Live TV memory](features/live-tv-memory/spec.md) | 1 | **Origin.** Merged in PR #9 (3c1b16ff3), released in 1.9.0. | Not needed: Kotlin copies cut text, and repeated text is already stored once. | Not needed: Kotlin copies cut text, and repeated text is already stored once. | Spec only. |
| [App reference](features/app-reference/README.md): every screen, control and setting | 1 (reference) | Not compared. | **The reference**, from upstream `e048e94c7`. | Compared, except parts of five settings pages. | Documentation only. |
| [App polish checklist](features/app-polish/spec.md): menu, first run, live player, mouse and keyboard, wording | 1 (reference) | Not checked. | Reference for pages and rules. | **Origin.** | Checklist only, with the status of NuvioWeb and the Rust desktop app. No fixtures. |

## States

- **Origin**: where the feature was built; the spec describes this fork's behaviour.
- **Checked at vN**: the fork's tests run its own code against the fixtures at feature version N (Kotlin forks: `SharedFixtureParityTest`; Smart TV: its Live TV tests on the vendored fixtures). Known differences are listed in the test and here.
- **Upstream**: homelessbrian merged it; the fork's code is upstream's and the fork's test still checks it.
- **Partly**: the fork has its own version of some of it.
- **On hold**: not being worked on, by choice; see Decisions.
- **Built, not merged**: finished on a branch, waiting for a test or a decision.
- **Not possible**: the platform can't do it.
- **Not started**.

## Versions

| Feature | Version | Date | Commit | What changed |
|---|---|---|---|---|
| tivimate-guide | 1 | 2026-12-21 | 21064d6 | First spec, tokens and fixtures from Smart TV `codex/live-tv-phase1` @ 8a9123f0. Pins every NEW mark removed (Android) with spaces tidied (Smart TV), and the half-hour floor on the local clock. |
| multi-language | 1 | 2026-12-21 | 21064d6 | First spec and fixtures from Desktop `desktop` @ 8d07f5c42 (PR #50, b4751a005). |
| multi-language | 2 | 2026-12-24 | PR #7 | Adds original-language titles, descriptions, episode text and logos (rules, synced names, `original-language.json`), as one feature with the metadata language. No version 1 case changed. |
| voice-search-languages | 1 | 2026-12-24 | PR #7 | First write-up, from Android TV PR #7 and Desktop PR #58. |
| voice-search-languages | 2 | 2026-12-28 | PR #8 | After trying it on a TV: the button shows short codes at a fixed width instead of names, switching briefly shows the full name, and the search settings have a row that opens the list. Adds `codes` to the fixtures; no version 1 case changed. |
| modern-interface | 1 | 2026-12-24 | PR #4 | First reference for Android TV 1.2.0: Live TV, player and Sports, from the running app and its source. |
| modern-interface | 2 | 2026-12-29 | this commit | Adds the ordinary pages: menu, Home, details, Search, Library, Calendar, On Demand, Settings, profiles and the movie player, a `page` group in the tokens, and a status table for them. Nothing from version 1 changed. |
| app-polish | 1 | 2026-12-29 | this commit | First checklist, from a look through every Desktop page. |
| live-tv-memory | 1 | 2026-12-23 | PR #5 | First write-up, from Smart TV 1.9.0 (3c1b16ff3). |
| app-reference | 1 | 2026-12-29 | this commit | First version: Android TV first, then Desktop, with a permanent number for every control. |

## Decisions

- **Guide on every fork (2026-12-23):** Android TV's Modern guide, as written up in modern-interface.
- **TiviMate guide (2026-12-23):** on hold on every fork while they settle on Android TV's Modern guide. It comes back later; keep its branches, spec and fixtures.
- **Metadata language and original-language titles, descriptions and episode text (2026-12-23):** one feature, part of multi-language. Proposed for all three forks. Written up as version 2 on 2026-12-24; the rollout hasn't started.
- **Voice search languages (2026-12-24):** Android TV and Desktop only. Samsung and LG can't have it.
- **Desktop only (2026-12-23):** account switcher, menu bar, external players and right-click menus. Do not port them.

Raise a feature's version when its fixtures or spec change behaviour, and say so here; forks then move to it when they choose.
