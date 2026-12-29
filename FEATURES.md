# Features by fork

Versions are this repository's feature versions (the spec, tokens and fixtures together). A fork's cell says what that fork has today and from where.

The features are in two groups that move separately: a fork can take the languages without any of the interface work.

- **[Languages](#languages-roll-out-to-every-fork)** come first: they go to every fork.
- **[Interface](#interface)** features are decided fork by fork.

The Roku fork is [`tacodong-forks/NuvioPlusIPTV-Roku`](https://github.com/tacodong-forks/NuvioPlusIPTV-Roku). Rust desktop is [`tacodong/NuvioDesktop-rs`](https://github.com/tacodong/NuvioDesktop-rs), a fork of haaihond's app and a prototype: its `main` is upstream's, with no Live TV. Both were checked by reading their code on 2026-12-28 (Roku 536c0fab, Rust 0fdb802); neither tests itself against the fixtures.

## Languages: roll out to every fork

Two features: [Multi-language](features/multi-language/spec.md), version 2, and [Voice search languages](features/voice-search-languages/spec.md), version 2.

| Part | Android TV | Desktop | Smart TV (Samsung, LG) | Roku | Rust desktop |
|---|---|---|---|---|---|
| **Metadata language and original-language titles**, descriptions and episode text (one feature) | **Origin**, checked at v2 | **Yes**, checked at v2 | **Yes**, checked at v2 | **Yes**, checked at v2. Text in letters Roku's font lacks (Korean, for one) stays as it was; only the logo can change | Metadata language only, typed as a code |
| Shared language list | Yes, checked at v1 | **Origin**, checked at v2 | Yes, checked at v2 | The same list plus Spanish (Mexico), for metadata, audio and subtitles | Same 78 languages, from the Kotlin app |
| Language names in the app's language | No, English | **Yes** | Yes, the shared names | Not in its lists, which are English; about 40 names are translated for tracks | Yes in settings; English in the player |
| Dates in the language's order | No | **Origin** | The browser's own dates, not checked | Not by the shared rules | Its own, after Desktop's; not checked |
| Voice search languages | **Origin**, checked at v2 | Yes, checked at v2 | Not possible: voice comes from the TV's own keyboard | Not looked into | Not started: no voice search |

### What's next in each fork

In this order, each in its own PR. The steps are in the spec under "What each fork adds".

| Fork | Next | Details |
|---|---|---|
| 1. Android TV | Try Continue Watching, folders, the player and syncing between two devices. Later: translated language names and dates | Original-language titles: merged in PR #10 (06b2381e4), **checked at v2**, with no known differences there. The title page, globe and Home were tried on a TV. Lists **checked at v1** since PR #3 (daa28f3bb); every code case agrees since PR #5 (83921eb14). Known difference: stores `pt-br` (shared `pt-BR`). Voice: merged in PR #7 (76d29e887) and tried on a TV, **checked at v2** since PR #9 (60379fe3c). |
| 2. Desktop | Done | Has all of it. **Checked at v2** since PR #85 (b673317ef): its own code in the upstream files passes every v1 and v2 case, with no known differences; its fork-owned TMDB picker and date formatting call the library. Lists, pickers and dates: PR #50 (bbc401051) and b4751a005. Original-language titles came from Android TV in PR #32 and #44. Voice: PR #58 (2bf118fcd), **checked at v2** since PR #80 (f3346f9ec); needs a test with a real microphone. |
| 3. Smart TV | Try it on a Samsung TV, and syncing with a real account | Has all of it but the dates, merged in PR #19 (d89964fb) and released in 1.12.0. **Checked at v2**: its own code in `js/core/language/` is tested on the shared fixtures. The title page and globe were tried on an LG TV. |
| 4. Roku | Try original-language titles on a real Roku | Has the metadata language (`Lang_Catalog`, `Tmdb_Lang`) and original-language titles (`components/OrigLang.brs`, PR #9, e2d57a57) in its own code, and syncs both. Its test passes every original-language case, **v2**; its language list and codes aren't tested against the fixtures. |
| 5. Rust desktop | Add original-language titles and a language list to pick from | Has the metadata language, ported from the Kotlin app. Decide first whether to offer it to haaihond or keep it in our fork. |

**Shared here:** Kotlin `language/` (language list and codes, TMDB codes, original-language text, date skeletons) and `search/` (voice languages offered, saved pick, switching, button codes); fixtures; `lang_*` names in 30 locales; the TMDB picker and original-language strings (English); 5 voice strings, translated.

## Interface

| Feature | Version | Android TV | Desktop | Smart TV (Samsung, LG) | Roku | Rust desktop | Shared here |
|---|---|---|---|---|---|---|---|
| [Modern Interface](features/modern-interface/spec.md): Live TV, full-screen player, Sports | 1 (reference) | **Origin** (homelessbrian's 1.2.0). `dev` is newer than this reference; the spec lists what changed. | Partly. Live TV and Sports match: PR #63, #66, #70 (6fc145627) and #71 (18e106712), compared with captures of the TV app. The full-screen player keeps Desktop's own controls. Arrow keys reach items inside scrolling lists since PR #75 (15a5e6153). | Has all of it. Ported in PR #7 (72512232f), released in 1.8.0; fixes in PR #8 and #10. Compared with the 1.2.0 app side by side and tried on an LG. Live TV and Sports playback have been used on a 2019 Samsung, but its screens haven't been compared. | Not started. Has its own guide, from the Roku app it's based on, and its own Sports pages (PR #3, #6, #7). Whether it should follow this isn't decided. | Not started. No Live TV or Sports. | Written reference and tokens. No fixtures, so nothing to vendor or check. |
| [TiviMate-style guide](features/tivimate-guide/spec.md) | 1 | On hold. Has Brian's Modern guide. **Title marks checked at v1** since PR #3 (daa28f3bb); agrees with every case since PR #5 (83921eb14). Its own base64 (lenient) and 2-hour window (epoch floor) differ from the spec and are not tested yet. | On hold. Shows Android TV's Modern guide (`MuiGuide.kt`, PR #63, #66, #70). The older guide with a group rail and TiviMate-style column (19179ca59) is no longer shown; its code stays in the tree to keep upstream merges easy. | **Origin. On hold.** `main` now shows Android TV's Modern guide. The TiviMate guides are kept on `livetv-tivimate-grid` (f1ddb06c, shipped in 1.7.1) and `livetv-tivimate-guide` (1d7bce8a); do not delete either branch. The title mark tests on `main` still read the vendored fixtures v1 (PR #2, 2fefb5620). | Not started. Its guide starts on an epoch half hour, unlike the spec. | Not started. No Live TV. | Kotlin `livetv/` (title marks, strict base64, window, rows, column, blocks); fixtures; tokens; 47 `tivimate_guide_*` strings (English). |

## Performance

| Feature | Version | Android TV | Desktop | Smart TV (Samsung, LG) | Roku | Rust desktop | Shared here |
|---|---|---|---|---|---|---|---|
| [Live TV memory](features/live-tv-memory/spec.md) | 1 | Not needed: Kotlin copies cut text, and repeated text is already stored once. | Not needed: Kotlin copies cut text, and repeated text is already stored once. | **Origin.** Merged in PR #9 (3c1b16ff3), released in 1.9.0. | Not checked. Has its own light loading for low memory (PR #4). | Not needed yet: no Live TV. | Spec only. |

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
| live-tv-memory | 1 | 2026-12-23 | PR #5 | First write-up, from Smart TV 1.9.0 (3c1b16ff3). |

## Decisions

- **Languages first (2026-12-28):** the language features are the ones to bring to every fork. They are kept apart from the interface features, so neither waits for the other.
- **Guide on Android TV, Desktop and Smart TV (2026-12-23):** Android TV's Modern guide, as written up in modern-interface.
- **TiviMate guide (2026-12-23):** on hold on every fork while they settle on Android TV's Modern guide. It comes back later; keep its branches, spec and fixtures.
- **Metadata language and original-language titles, descriptions and episode text (2026-12-23):** one feature, part of multi-language. Goes to all five forks (2026-12-28). Written up as version 2 on 2026-12-24; the rollout started on 2026-12-28.
- **Logos with original-language titles (2026-12-28):** when TMDB has no logo in the original language, keep the usual one rather than showing the title as text.
- **Voice search languages (2026-12-24):** on Android TV and Desktop. Samsung and LG can't have it; Roku and Rust desktop aren't decided.
- **Desktop only (2026-12-23):** account switcher, menu bar, external players and right-click menus. Do not port them.

Raise a feature's version when its fixtures or spec change behaviour, and say so here; forks then move to it when they choose.
