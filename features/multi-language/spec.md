# Multi-language

**Status:** shipped on Desktop, whose own code passes every fixture case. Android TV has the language list in its own code and is checked against the fixtures; it agrees with every code case since Android TV PR #5. Not on Smart TV yet.
**Owner fork:** `tacodong/NuvioPlusIPTV-Desktop` (branch `desktop`).
**Sources:**
- PR #50 `codex/desktop-tmdb-language-pickers` "Desktop: TMDB language pickers" (merged 2026-12-16, bbc401051): `TmdbLanguageRow.desktop.kt`, `TmdbSettingsPage.kt`, the `settings_tmdb_language_picker_*` strings, `TmdbLanguagePickerTest.kt`.
- b4751a005 "Fix locale formatting, recording text and desktop Tab focus" (2026-12-15): `DateSkeletonDisplay.desktop.kt` month headings in Japanese, Chinese and Korean.
- What those build on: `PlayerLanguagePreferences.kt` (language list, codes, names), `TmdbMetadataService.kt` `normalizeTmdbLanguage`, `TmdbSettingsRepository.kt` `normalizeLanguage`, `TmdbSettings.kt` `normalizeOriginalLanguageOnly` (PR #32 and #44, original-language titles).

Related Desktop work left out of this pilot: PR #58 (voice search language per profile) and the original-language toggle itself (PR #32, #44). They can move here later the same way.

## What users see

1. **Language lists** that are the same in every fork: the player's 78 languages (audio and subtitle preferences), and for TMDB metadata the same list plus English (Australia), English (Canada) and English (United Kingdom).
2. **TMDB "Language" picker** (Desktop): a list with "Default / app language" first, then every language sorted by its name in the app's language. Choosing one saves it and closes. A stored code the list lacks (typed on a phone, or synced in) is kept and shown as the code itself.
3. **TMDB "Original languages" picker** (Desktop): checkboxes over the two-letter languages, with Chinese shown as "Chinese and Cantonese" (TMDB files Cantonese under `zh`). "All languages" (empty) first. Cancel and Save; Save is enabled only when the choice changed; saved as `"ja, ko, zh"` (sorted, comma and space).
4. **Dates in the locale's order**: "Sun, Dec 13" or "dim., 13 déc."; month headings "December 2026", "2026年12月", "2026년 12월".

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
- `settings_tmdb_language_picker_default`, `_all`, `_chinese_cantonese`, `_english_australia`, `_english_canada`, `_english_uk`: English only so far.

The Desktop fork already has all of these (the `lang_*` names come from Nuvio upstream). Android TV has none of them: its lists use English names in code (`SubtitleLanguage("en-CA", "English (Canada)")`). The Smart TV app shows its own language names.

## What each fork adds

### Desktop (`NuvioPlusIPTV-Desktop`, branch `desktop`)

Desktop is where this came from; the fixtures were generated from its code.

1. **Submodule** at `shared/nuvio-fork-features` (Desktop PR #60). `composeApp/build.gradle.kts` compiles its `commonMain` into the app and its `jvmTest` into `desktopTest`, with `nuvio.featuresRoot` set. Every workflow and job that builds `composeApp` checks out submodules (`actions/checkout` with `submodules: true`; `git submodule update --init` in the DX sync resolver).
2. **Upstream files keep Desktop's own code** (`PlayerLanguagePreferences.kt`, identical to upstream; `TmdbMetadataService.kt`, `TmdbSettings.kt`, `TmdbSettingsRepository.kt`). PR #60 first switched them to library calls; PR #61 (9a178ec99) put their own code back, so these features can still go to upstream as ordinary PRs.
3. **Fork-owned files call the library:** `desktopMain/…/settings/TmdbLanguageRow.desktop.kt` (`TmdbLanguage.metadataChoices`, `originalChoices`, `originalLanguageCodes`) and `desktopMain/…/core/format/DateSkeletonDisplay.desktop.kt` (`DateSkeleton`).
4. **Tests:** `desktopTest/…/forkfeatures/SharedFixtureParityTest.kt` runs `AvailableLanguageOptions`, `normalizeLanguageCode`, `languageMatchesPreference`, `languageLabelResForCode`, `normalizeTmdbLanguage`, `normalizeLanguage` and `normalizeOriginalLanguageOnly` against the fixtures, with no known differences. Desktop's own `TmdbLanguagePickerTest.kt` and `PlayerLanguagePreferencesTest.kt` stay.
5. **Strings:** nothing to add; the master strings match what Desktop has.

### Android TV (`NuvioPlusIPTV`, branch `dev`)

Android TV has its own language list and code helpers (from Nuvio upstream TV). Its app code is unchanged; Android TV PR #3 (daa28f3bb) added the submodule to its unit tests only and `app/src/test/…/forkfeatures/SharedFixtureParityTest.kt`.

1. **Checked:** `AVAILABLE_SUBTITLE_LANGUAGES` and `AVAILABLE_TMDB_LANGUAGES` (`data/local/PlayerSettingsDataStore.kt`) against the catalog, and `PlayerSubtitleUtils.normalizeLanguageCode` (`ui/screens/player/PlayerSubtitleUtils.kt`) against `normalize`.
2. **Known differences:** one. Android TV stores Brazilian Portuguese as `pt-br` in its lists (shared `pt-BR`); compare case-insensitively, as `TmdbLanguage.choiceFor` does. Changing it would touch saved settings, so it stays.

   Android TV PR #5 (83921eb14) fixed the other three, each in its own commit so it can go upstream on its own: "Castellano" read as `es-419` (the Latin American check matched "la" inside the word; that code is from Nuvio upstream TV, so the fix belongs at NuvioMedia/NuvioTV), and `"ger-CH"` / `"por-BR"` kept as they came (now `de-ch` / `pt-br`).
3. **Not checked yet:** `normalizeTmdbLanguage` (`core/tmdb/TmdbMetadataService.kt`, private) and `normalizeSelectableLanguageCode` (`data/local/PlayerSettingsDataStore.kt`, which also maps "forced" and `iw` → `he`). `ui/util/LanguageUtils.kt` names languages with Java `Locale`, a different design. `domain/model/Meta.kt` `normalizeLanguageCode` is for TMDB metadata only.
4. **Translated names:** `node tools/strings.mjs android --res <AndroidTV>/app/src/main/res --prefix lang_,settings_tmdb_language_picker_ --skip-existing` would add the 30-locale names as new fork-owned `values*/strings_fork_features.xml` files, for when Android TV's pickers use them.
5. **New for Android TV:** the TMDB original-language option (Desktop PR #32/#44) and the date skeletons are not on Android TV; port them as separate features.

### Smart TV (`NuvioPlusIPTV-SmartTV`)

1. `node tools/vendor.mjs --to <SmartTV> --features multi-language --strings js/i18n/forkFeatureStrings.js --prefix lang_,settings_tmdb_language_picker_`.
2. In `js/i18n/index.js`, merge `FORK_FEATURE_STRINGS[locale]` (falling back to `en`) under the loaded messages: one import and one spread, marked `// Live TV (fork)`.
3. Port `LanguageCodes.normalize` and `TmdbLanguage` to `js/core/language/` and test them with the vendored fixtures, as `js/livetv/data/titleMarks.test.mjs` does.

## Not shared

Pickers and sheets, Compose `StringResource` lookups, where settings are stored and synced, platform date formatting.
