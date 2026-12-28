# Multi-language

Version 2. **Metadata language and original-language titles, descriptions and episode text are one feature** (decided 2026-12-23): a fork that takes one takes both.

**Status:** Desktop has all of it, and its own code passes every version 1 and version 2 fixture case (PR #85, b673317ef). Android TV has the metadata language and the language list, checked against the version 1 fixtures; its original-language option is finished on a branch that isn't merged. Smart TV has only the metadata language, in its own code. Roku and Rust desktop also have only the metadata language, in their own code. It goes to every fork; the rollout started on 2026-12-28, and where each fork stands is in [FEATURES.md](../../FEATURES.md#whats-next-in-each-fork).
**Owner fork:** `tacodong/NuvioPlusIPTV-Desktop` (branch `desktop`).
**Sources:**
- PR #50 `codex/desktop-tmdb-language-pickers` "Desktop: TMDB language pickers" (merged 2026-12-16, bbc401051): `TmdbLanguageRow.desktop.kt`, `TmdbSettingsPage.kt`, the `settings_tmdb_language_picker_*` strings, `TmdbLanguagePickerTest.kt`.
- b4751a005 "Fix locale formatting, recording text and desktop Tab focus" (2026-12-15): `DateSkeletonDisplay.desktop.kt` month headings in Japanese, Chinese and Korean.
- What those build on: `PlayerLanguagePreferences.kt` (language list, codes, names), `TmdbMetadataService.kt` `normalizeTmdbLanguage`, `TmdbSettingsRepository.kt` `normalizeLanguage`, `TmdbSettings.kt` `normalizeOriginalLanguageOnly` (PR #32 and #44, original-language titles).
- Original-language titles: Android TV `feat/tmdb-original-language` (4a9e513eb), where they were built, and Desktop PR #32 (51aa933cd) and #44 (0a0e85f44), which brought them over: `OriginalLanguageMetadata.kt`, `OriginalLanguageSync.kt`.

The voice search language is a separate feature: [voice-search-languages](../voice-search-languages/spec.md).

## What users see

1. **Language lists** that are the same in every fork: the player's 78 languages (audio and subtitle preferences), and for TMDB metadata the same list plus English (Australia), English (Canada) and English (United Kingdom).
2. **TMDB "Language" picker** (Desktop): a list with "Default / app language" first, then every language sorted by its name in the app's language. Choosing one saves it and closes. A stored code the list lacks (typed on a phone, or synced in) is kept and shown as the code itself.
3. **TMDB "Original languages" picker** (Desktop): checkboxes over the two-letter languages, with Chinese shown as "Chinese and Cantonese" (TMDB files Cantonese under `zh`). "All languages" (empty) first. Cancel and Save; Save is enabled only when the choice changed; saved as `"ja, ko, zh"` (sorted, comma and space).
4. **"Prefer original-language titles and synopses"**: a switch, off by default. When on, a Korean show can have its Korean title, description and episode text while the rest of the app stays in English. "Original languages" limits it to some languages.
5. **A globe button on a title's page**, for titles the switch applies to. It's highlighted while the title shows in its original language; pressing it switches that one title back, or on again.
6. **Dates in the locale's order**: "Sun, Dec 13" or "dim., 13 déc."; month headings "December 2026", "2026年12月", "2026년 12월".

On the TV forks the pickers are d-pad lists; on Desktop they are bottom sheets. The rules below are the same everywhere.

## Language lists

`fixtures/language-catalog.json`, `LanguageCodes.available`, `TmdbLanguage.metadataChoices`, `TmdbLanguage.originalChoices`.

- Each entry is a code and the key of its name in the master strings (`lang_english`, `settings_tmdb_language_picker_english_uk`). Forks look the name up in their own string resources; the Smart TV app looks it up in the converted strings module.
- Order is the list order in the fixture; pickers sort by the shown name at display time.
- The empty entry of each TMDB picker: `settings_tmdb_language_picker_default` ("Default / app language") for Language, `settings_tmdb_language_picker_all` ("All languages") for Original languages.

## Language codes

`LanguageCodes.normalize`, `matchesPreference`, `labelKeyFor`. Cases: `fixtures/language-codes.json`.

Track and subtitle metadata name languages every way: `eng`, `en-US`, `pt_BR`, `pob`, "Brazilian Portuguese", "English [Forced]", "Malayalam SDH". `normalize` turns them into lower-case codes:

1. Trim, `_` → `-`, lower-case; blank → none.
2. Anything mentioning Portuguese → `pt-br` if it also says Brazil/Brasil/BR, else `pt`. Anything mentioning Spanish/Español/Castellano → `es-419` if it also says Latin/LatAm/419, else `es`.
3. A known code alias (ISO 639-2 `fre`, `ger`, `chi`; `pob`; `zh_tw`) → its code.
4. A language name, exactly or as a whole word in the text ("English SDH"). Longer names are tried first (`malayalam` before `malay`); equal lengths go in declaration order.
5. Otherwise the code itself, with a 639-2 primary turned into 639-1 (`ger-CH` → `de-ch`).

`matchesPreference(track, target)` is true when both normalize and share the primary language (`pt-BR` satisfies `pt`).

## TMDB language and region

`TmdbLanguage`. Cases: `fixtures/tmdb-language.json`.

| Function | Rule | Example |
|---|---|---|
| `requestCode` | The `language=` sent to TMDB. Unset → `en`. Two parts → `ll-RR`. `es-419` → `es-MX` (TMDB has no `es-419`). | `PT_br` → `pt-BR` |
| `normalizeSetting` | The stored setting: trimmed, `_` → `-`. | `" pt_BR "` → `pt-BR` |
| `normalizeOriginalLanguages`, `originalLanguageCodes` | Lower-case two-letter codes only, no repeats, sorted. Blank = all languages. | `" ZH, ja, zh, zh-TW, yue "` → `[ja, zh]` |
| `choiceFor` | The list entry for a stored code, matching any case and `_`/`-`; or the code kept as typed, with no name. | `pt_br` → `pt-BR`; `fr-CA` → `fr-CA` (no name) |

## Original-language titles

`OriginalLanguage`. Cases: `fixtures/original-language.json`.

### Settings

They sit under the metadata language in the TMDB settings, and work only while TMDB is on. Every fork uses the same names in synced profile settings:

| Setting | Synced name | Default |
|---|---|---|
| Prefer original-language titles and synopses | `tmdb_prefer_original_language` | off |
| Original languages | `tmdb_original_language_only` | empty: all languages |
| Titles switched back with the globe | `tmdb_original_language_opt_out` | none |

A switched-back title is remembered per profile as `movie:<TMDB id>` or `tv:<TMDB id>`, so a movie and a show with the same number don't clash.

### Which titles

The option applies when the title's original language is one of the picked languages (or none are picked) and isn't already the metadata language. Two exceptions for Chinese:

- TMDB's `zh` (Mandarin) and `cn` (Cantonese) both count as the one choice "Chinese and Cantonese" (`zh`).
- Chinese titles always qualify, even when the metadata language is Chinese, because this also picks Simplified or Traditional.

### Which text

| What shows | First choice | If missing |
|---|---|---|
| Title | TMDB's translation in the original language | TMDB's original title, then the metadata-language title |
| Description | The same translation | The metadata-language description |
| Episode title and description | The season in the original language | The metadata-language text, for each episode and each part on its own |
| Logo, only when the title changed | The best-rated logo in the original language | The logo that would have shown without the option |

- **No logo in the original language:** the usual logo stays, even though its name is in another language and the globe is lit. Don't replace it with a text title (decided 2026-12-28).
- **Which translation:** the title's first origin country (then its first production country), then any in that language.
- **Chinese:** by region, in this order. The title's own code is tried before the other one for each region.

| Metadata language | Order |
|---|---|
| Chinese (Taiwan) | TW, HK, CN, SG |
| Chinese (Hong Kong) | HK, TW, CN |
| Chinese (China or Singapore) | CN, SG, TW, HK |
| Anything else, Mandarin title | CN, SG, TW, HK |
| Anything else, Cantonese title | HK, TW, CN |

### Requests and caching

- With the option off, requests, saved results and text are the same as before.
- With it on, translations come with the details request (`append_to_response=translations`). Shows need one more request per season, only when the option applies to that show.
- Results saved for a title must be kept apart by the option, the picked languages and the globe. Otherwise old text shows after a change.

### Syncing with a device that lacks the option

An app without the option syncs TMDB settings without these three names. **Keep the local values when all three are missing; replace all three when any is there.** Without this rule, a sync from such a device turns the option off and forgets the globe choices, which happened on Desktop until PR #44.

Android TV's branch doesn't follow this rule yet: it clears all TMDB settings before applying a sync. The Smart TV app neither reads nor sends the three names today. Neither does Roku, or Rust desktop, which sends settings it doesn't know back unchanged.

## Locale date formatting

`DateSkeleton`. Cases: `fixtures/date-skeletons.json` (inputs are what JDK 21 gives for each locale).

The platform reads the locale's long date pattern (Java: `DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.LONG, null, IsoChronology.INSTANCE, locale)`; Android: `DateFormat.getBestDateTimePattern` or the same Java call; JS: `Intl.DateTimeFormat(locale, { dateStyle: "long" }).formatToParts`), then:

- `fieldOrder(pattern)`: is the month before the day, and is the year first? Quoted text is ignored.
- `pattern(skeleton, language, order)`:

| Skeleton | Month first | Day first | ja, zh | ko |
|---|---|---|---|---|
| `EEEMMMd` | `EEE, MMM d` | `EEE, d MMM` | (by order) | (by order) |
| `EEEEMMMMd` | `EEEE, MMMM d` | `EEEE, d MMMM` | (by order) | (by order) |
| `MMMMy` | `LLLL y`, or `y LLLL` when the year comes first | same | `y'年'M'月'` | `y'년' M'월'` |
| `MMM` | `LLL` | `LLL` | `LLL` | `LLL` |

Other skeletons pass through. The platform formats the date with the pattern. The Smart TV app has no java.time; it should use `Intl.DateTimeFormat` options that give the same fields and check its output against `jvmFormatted` where the browser's locale data agree.

## Strings

In `strings/values*/strings.xml`:

- `lang_*`: the 78 language names, with every translation the Desktop fork has (30 locales).
- `settings_tmdb_original_language`, `settings_tmdb_original_language_description`, `settings_tmdb_original_language_list`, `hero_show_original_language`, `hero_show_display_language`: English only so far. The text under "Original languages" stays in each fork, because it explains that fork's picker.
- `settings_tmdb_language_picker_default`, `_all`, `_chinese_cantonese`, `_english_australia`, `_english_canada`, `_english_uk`: English only so far.

The Desktop fork already has all of these (the `lang_*` names come from Nuvio upstream). Android TV's branch has the original-language texts under its own names (`tmdb_prefer_original_language_title`, `detail_show_in_original_language` and so on). It has none of the others: its lists use English names in code (`SubtitleLanguage("en-CA", "English (Canada)")`). The Smart TV app shows its own language names.

## What each fork adds

### Desktop (`NuvioPlusIPTV-Desktop`, branch `desktop`)

Desktop is where this came from; the fixtures were generated from its code.

1. **Submodule** at `shared/nuvio-fork-features` (Desktop PR #60). `composeApp/build.gradle.kts` compiles its `commonMain` into the app and its `jvmTest` into `desktopTest`, with `nuvio.featuresRoot` set. Every workflow and job that builds `composeApp` checks out submodules (`actions/checkout` with `submodules: true`; `git submodule update --init` in the DX sync resolver).
2. **Upstream files keep Desktop's own code** (`PlayerLanguagePreferences.kt`, identical to upstream; `TmdbMetadataService.kt`, `TmdbSettings.kt`, `TmdbSettingsRepository.kt`). PR #60 first switched them to library calls; PR #61 (9a178ec99) put their own code back, so these features can still go to upstream as ordinary PRs.
3. **Fork-owned files call the library:** `desktopMain/…/settings/TmdbLanguageRow.desktop.kt` (`TmdbLanguage.metadataChoices`, `originalChoices`, `originalLanguageCodes`) and `desktopMain/…/core/format/DateSkeletonDisplay.desktop.kt` (`DateSkeleton`).
4. **Tests:** `desktopTest/…/forkfeatures/SharedFixtureParityTest.kt` runs `AvailableLanguageOptions`, `normalizeLanguageCode`, `languageMatchesPreference`, `languageLabelResForCode`, `normalizeTmdbLanguage`, `normalizeLanguage` and `normalizeOriginalLanguageOnly` against the fixtures, with no known differences. Desktop's own `TmdbLanguagePickerTest.kt` and `PlayerLanguagePreferencesTest.kt` stay.
5. **Strings:** nothing to add; the master strings match what Desktop has.
6. **Version 2:** the parity test also runs `wantsOriginalSearchText`, `originalEpisodeLocale`, `originalLanguageText`, `originalLogoLanguages`, `pickOriginalLogo` and `tmdbOriginalLanguageKey` (PR #85, no app change). The fixtures don't cover the sync rule or falling back episode by episode.

Desktop loads TMDB details in one place, so the option covers the title page, the big picture on Home, the player and what plays next. Rows of titles on Home don't use TMDB there, so they don't change.

### Android TV (`NuvioPlusIPTV`, branch `dev`)

Android TV has its own language list and code helpers (from Nuvio upstream TV). Its app code is unchanged; Android TV PR #3 (daa28f3bb) added the submodule to its unit tests only and `app/src/test/…/forkfeatures/SharedFixtureParityTest.kt`.

1. **Checked:** `AVAILABLE_SUBTITLE_LANGUAGES` and `AVAILABLE_TMDB_LANGUAGES` (`data/local/PlayerSettingsDataStore.kt`) against the catalog, and `PlayerSubtitleUtils.normalizeLanguageCode` (`ui/screens/player/PlayerSubtitleUtils.kt`) against `normalize`.
2. **Known differences:** one. Android TV stores Brazilian Portuguese as `pt-br` in its lists (shared `pt-BR`); compare case-insensitively, as `TmdbLanguage.choiceFor` does. Changing it would touch saved settings, so it stays.

   Android TV PR #5 (83921eb14) fixed the other three, each in its own commit so it can go upstream on its own: "Castellano" read as `es-419` (the Latin American check matched "la" inside the word; that code is from Nuvio upstream TV, so the fix belongs at NuvioMedia/NuvioTV), and `"ger-CH"` / `"por-BR"` kept as they came (now `de-ch` / `pt-br`).
3. **Not checked yet:** `normalizeTmdbLanguage` (`core/tmdb/TmdbMetadataService.kt`, private) and `normalizeSelectableLanguageCode` (`data/local/PlayerSettingsDataStore.kt`, which also maps "forced" and `iw` → `he`). `ui/util/LanguageUtils.kt` names languages with Java `Locale`, a different design. `domain/model/Meta.kt` `normalizeLanguageCode` is for TMDB metadata only.
4. **Translated names:** `node tools/strings.mjs android --res <AndroidTV>/app/src/main/res --prefix lang_,settings_tmdb_language_picker_ --skip-existing` would add the 30-locale names as new fork-owned `values*/strings_fork_features.xml` files, for when Android TV's pickers use them.
5. **Original-language titles:** finished on `feat/tmdb-original-language` (4a9e513eb, three commits on `dev` of 2026-12-10), never opened as a PR. It covers the title page, Home, Continue Watching, the player, folders and what plays next. To bring it in:
   - resolve two conflicts with `dev` as of 45b9e19be (`TmdbMetadataService.kt`, `HomeViewModelCatalogPipeline.kt`);
   - add the sync rule above;
   - add the functions listed under Desktop to the parity test.
6. **Dates:** the date rules are not on Android TV.

### Smart TV (`NuvioPlusIPTV-SmartTV`)

1. `node tools/vendor.mjs --to <SmartTV> --features multi-language --strings js/i18n/forkFeatureStrings.js --prefix lang_,settings_tmdb_language_picker_`.
2. In `js/i18n/index.js`, merge `FORK_FEATURE_STRINGS[locale]` (falling back to `en`) under the loaded messages: one import and one spread, marked `// Live TV (fork)`.
3. Port `LanguageCodes.normalize`, `TmdbLanguage` and `OriginalLanguage` to `js/core/language/` and test them with the vendored fixtures, as `js/livetv/data/titleMarks.test.mjs` does.
4. Add the three original-language settings to `js/data/local/tmdbSettingsStore.js` and to `js/core/profile/profileSettingsSyncFeature-tmdb-settings.js` (`export`, `project` and `import`), with the sync rule above.
5. Use them in `js/core/tmdb/tmdbMetadataServiceMethods-01-fetch-enrichment.js` and `-02-fetch-episode-enrichment.js`, and add the globe to the title page.

### Roku (`NuvioPlusIPTV-Roku`, branch `main`)

BrightScript, so the rules are ported by hand. From its code at 536c0fab:

1. **Has:** the metadata language per profile, synced as `tmdb_language`. `Lang_Catalog` in `components/Util.brs` is the shared TMDB list plus `es-MX`, with English names; the audio and subtitle settings use it too. `Lang_Name` has about 40 translated names, used for tracks. `Tmdb_Lang` in `components/Store.brs` follows `requestCode`, except that unset means the app's language, not `en`.
2. **Original-language titles:** port `OriginalLanguage` into a new file and test it with the fixtures. `components/tasks/MetaTask.brs` loads the TMDB details and already reads the original language. The three settings go next to the metadata language in `components/Settings.brs`; reading and sending them goes in `components/Account.brs`, with the sync rule above. Add the globe to the title page.
3. **Text:** its interface is written in Spanish with `L("...")` and translated in 11 `locale/*.json` files. `tools/strings.mjs` can't write that format, so new text is added there by hand.
4. **Later:** translated names in the language lists, and dates.

### Rust desktop (`NuvioDesktop-rs`, branch `main`)

A fork of `haaihond/NuvioDesktop-rs`, itself a port of the Kotlin desktop app. From its code at 0fdb802:

1. **Has:** the metadata language, typed as a code, with the same rules as `requestCode` and `normalizeSetting` (`crates/nuvio-metadata/src/tmdb/settings.rs`). The language names and codes in `crates/nuvio-core/src/languages.rs` come from the Kotlin app. Dates follow Desktop's `DateSkeletonDisplay` (`apps/desktop-gpui/src/locale_dates.rs`).
2. **Original-language titles:** port `OriginalLanguage` into `crates/nuvio-metadata` and test it with the fixtures. Add the three settings to `tmdb/settings.rs` and to the list of synced settings in `crates/nuvio-sync/src/settings_blob.rs`, with the sync rule above. Add the globe to the title page.
3. **Picker:** replace the typed code with the shared list.
4. It shares synced settings with the Kotlin Desktop app, so both must use the names above.

## Not shared

Pickers and sheets, Compose `StringResource` lookups, where settings are stored and synced, platform date formatting.
