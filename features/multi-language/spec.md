# Multi-language

**Status:** shipped on Desktop and wired there to the library (Desktop PR #60, 118fa44dc). Not on Android TV or Smart TV yet.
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

Line numbers are as of `desktop` at 8d07f5c42 (2026-12-20).

Desktop is where this came from; wiring it means using the library instead of its own copies, so the three forks cannot drift.

1. **Submodule:** `git submodule add https://github.com/tacodong/nuvio-fork-features.git shared/nuvio-fork-features`.
2. **Gradle**, `composeApp/build.gradle.kts`. As wired, the submodule folder is one value, checked at configuration time so a clone without the submodule stops with "run git submodule update --init":
   ```kotlin
   val forkFeaturesDir = rootProject.layout.projectDirectory.dir("shared/nuvio-fork-features")
   // kotlin { sourceSets { … } }
   val commonMain by getting { kotlin.srcDir(forkFeaturesDir.dir("kotlin/src/commonMain/kotlin")) } // Live TV (fork)
   val desktopTest by getting { kotlin.srcDir(forkFeaturesDir.dir("kotlin/src/jvmTest/kotlin")) }   // Live TV (fork)
   // the desktopTest task
   systemProperty("nuvio.featuresRoot", forkFeaturesDir.dir("features").asFile.absolutePath)
   ```
   `kotlinx-serialization-json` and `kotlin.test` are already on Desktop's test classpath. Every workflow and job that builds `composeApp` needs the submodule (`actions/checkout` with `submodules: true`; `git submodule update --init` in the DX sync resolver).
3. **Call sites** (`composeApp/src/…`):

   | File | Now | Switch to |
   |---|---|---|
   | `commonMain/…/features/player/PlayerLanguagePreferences.kt:110` | `AvailableLanguageOptions` with `Res.string.lang_*` | `LanguageCodes.available.map { LanguagePreferenceOption(it.code, Res.allStringResources.getValue(it.labelKey)) }` (`Res.allStringResources` is generated by Compose Multiplatform resources 1.7 and later) |
   | same file `:191`, `:304`, `:384`, `:397` | `LanguageCodeAliases`, `LanguageNameAliases`, `normalizeLanguageCode` | delete; `normalizeLanguageCode(x) = LanguageCodes.normalize(x)` (keep the name as a one-line wrapper so upstream call sites stay untouched) |
   | same file `:458` | `languageMatchesPreference` | `LanguageCodes.matchesPreference` |
   | same file `:388`, `:468` | `LanguageLabelResByNormalizedCode`, `languageLabelResForCode` | `LanguageCodes.labelKeyFor(code)?.let { Res.allStringResources[it] }` |
   | `commonMain/…/features/tmdb/TmdbMetadataService.kt:1586` | `normalizeTmdbLanguage` | `TmdbLanguage.requestCode` |
   | `commonMain/…/features/tmdb/TmdbSettingsRepository.kt:249` | `normalizeLanguage` | `TmdbLanguage.normalizeSetting` |
   | `commonMain/…/features/tmdb/TmdbSettings.kt:45` | `normalizeOriginalLanguageOnly` | `TmdbLanguage.normalizeOriginalLanguages` |
   | `desktopMain/…/features/settings/TmdbLanguageRow.desktop.kt:55–74` | `metadataLanguages`, `originalLanguages`, `tmdbLanguageChoice`, `tmdbOriginalLanguageCodes` | `TmdbLanguage.metadataChoices`, `originalChoices`, `choiceFor`, `originalLanguageCodes` |
   | `desktopMain/…/core/format/DateSkeletonDisplay.desktop.kt:13–28` | field order and `when (skeleton)` | `DateSkeleton.fieldOrder(localized)` and `DateSkeleton.pattern(skeleton, locale.language, order)` |

   `PlayerLanguagePreferences.kt`, `TmdbMetadataService.kt`, `TmdbSettings*.kt` are upstream files: keep each edit to the lines above and mark it `// Live TV (fork)`. `TmdbLanguageRow.desktop.kt` and `DateSkeletonDisplay.desktop.kt` are Desktop-only and can change freely.
4. **Strings:** nothing to add; the master strings match what Desktop has. `node tools/strings.mjs android --res <Desktop>/composeApp/src/commonMain/composeResources --skip-existing` adds only keys Desktop lacks (today: the guide's `tivimate_guide_*`) as `strings_fork_features.xml`.
5. **Tests:** the library's fixture tests run in `desktopTest`. Desktop's own `TmdbLanguagePickerTest.kt` and `PlayerLanguagePreferencesTest.kt` stay: they now check the one-line wrappers and the `Res` labels.

### Android TV (`NuvioPlusIPTV`, branch `dev`)

Line numbers are as of `dev` at f67d90a01 (2026-12-20, level with Brian's `dev`).

Android TV has its own TMDB language list and language-code helpers already (from Nuvio upstream TV), so the gain is one list and one set of rules shared with Desktop, and translated names.

1. **Submodule:** same path, `shared/nuvio-fork-features`.
2. **Gradle**, `app/build.gradle.kts`, in `android { sourceSets { getByName("main") { … } } }` (line 367):
   ```kotlin
   java.srcDir(rootProject.file("shared/nuvio-fork-features/kotlin/src/commonMain/kotlin")) // Live TV (fork)
   ```
   and a `getByName("test") { java.srcDir(rootProject.file("shared/nuvio-fork-features/kotlin/src/jvmTest/kotlin")) }` with `testImplementation(libs.kotlinx.serialization.json)` and, in `testOptions.unitTests.all { systemProperty("nuvio.featuresRoot", rootProject.file("shared/nuvio-fork-features/features").path) }`.
3. **Strings:** `node tools/strings.mjs android --res <AndroidTV>/app/src/main/res --prefix lang_,settings_tmdb_language_picker_ --skip-existing` writes `values*/strings_fork_features.xml` (new fork-owned files; no upstream file changes). Android TV already defines `subtitle_language_unknown`; the tool never copies keys it does not own.
4. **Call sites** (`app/src/main/java/com/nuvio/tv/…`):

   | File | Now | Switch to |
   |---|---|---|
   | `data/local/PlayerSettingsDataStore.kt:57` | `AVAILABLE_SUBTITLE_LANGUAGES` with English names in code | build from `LanguageCodes.available`, names from a `labelKey → R.string` map (or `resources.getIdentifier`). The lists are the same 78 languages in the same order; the one difference is that Android TV writes `pt-br` where the library has `pt-BR`, so stored values must be compared case-insensitively (as `TmdbLanguage.choiceFor` does) or migrated. |
   | same file `:138` | `AVAILABLE_TMDB_LANGUAGES` (the same three English extras) | `TmdbLanguage.metadataChoices` |
   | same file `:1798` | `normalizeSelectableLanguageCode` | keep: it also maps "forced" and `iw` → `he`, which the library does not. Compare against `LanguageCodes.normalize` with the fixture before replacing. |
   | `core/tmdb/TmdbMetadataService.kt:1212` | `normalizeTmdbLanguage` (same rules) | `TmdbLanguage.requestCode` |
   | `ui/util/LanguageUtils.kt:28`, `:156`, `:235` | `LANGUAGE_OVERRIDES`, `LANGUAGE_NAME_ALIASES`, `resolveLanguageNameAlias` | `LanguageCodes.normalize` for the code; keep `languageCodeToName` (it uses Java `Locale` names, a different design) |
   | `ui/screens/player/PlayerSubtitleUtils.kt:21` | `normalizeLanguageCode` | `LanguageCodes.normalize`, after running Android TV's subtitle tests |

   `domain/model/Meta.kt:106` `normalizeLanguageCode` keeps two-letter codes and maps 639-2 for TMDB metadata only; leave it.
5. **New for Android TV:** the TMDB original-language option (Desktop PR #32/#44) and the date skeletons are not on Android TV; port them as separate features.

### Smart TV (`NuvioPlusIPTV-SmartTV`)

1. `node tools/vendor.mjs --to <SmartTV> --features multi-language --strings js/i18n/forkFeatureStrings.js --prefix lang_,settings_tmdb_language_picker_`.
2. In `js/i18n/index.js`, merge `FORK_FEATURE_STRINGS[locale]` (falling back to `en`) under the loaded messages: one import and one spread, marked `// Live TV (fork)`.
3. Port `LanguageCodes.normalize` and `TmdbLanguage` to `js/core/language/` and test them with the vendored fixtures, as `js/livetv/data/titleMarks.test.mjs` does.

## Not shared

Pickers and sheets, Compose `StringResource` lookups, where settings are stored and synced, platform date formatting.
