# nuvio-fork-features

Features shared by my forks of the Nuvio and Nuvio + IPTV apps:

| Fork | Platform | Stack | Default branch |
|---|---|---|---|
| [`tacodong/NuvioPlusIPTV`](https://github.com/tacodong/NuvioPlusIPTV) | Android TV | Kotlin, Compose for TV | `dev` |
| [`tacodong/NuvioPlusIPTV-Desktop`](https://github.com/tacodong/NuvioPlusIPTV-Desktop) | Desktop, mobile | Kotlin Multiplatform, Compose Multiplatform | `desktop` |
| [`tacodong/NuvioPlusIPTV-SmartTV`](https://github.com/tacodong/NuvioPlusIPTV-SmartTV) | Samsung (Tizen), LG (webOS) | web JavaScript | `main` |
| [`tacodong-forks/NuvioPlusIPTV-Roku`](https://github.com/tacodong-forks/NuvioPlusIPTV-Roku) | Roku | BrightScript, SceneGraph | `main` |
| [`tacodong/NuvioDesktop-rs`](https://github.com/tacodong/NuvioDesktop-rs) | Desktop, prototype | Rust, GPUI | `main` |

A feature built in one fork is described here once, so the other forks can copy it in and the upstream merges in each fork stay clean. Which fork has what: [FEATURES.md](FEATURES.md).

## Three layers

The forks cannot share screens: the TV apps are d-pad interfaces, Desktop is mouse and touch, and the Smart TV app is JavaScript. They share everything under the screens.

1. **`kotlin/`: pure logic** for the two Kotlin forks. Kotlin Multiplatform, `commonMain` only, standard library only, no UI. Package `nuvio.forkfeatures`.
2. **`features/<name>/`: the definition of each feature**, for every fork:
   - `spec.md`: behaviour, layout, keys, defaults, and what each fork adds;
   - `tokens.json`: sizes, gaps, colours, timings;
   - `fixtures/*.json`: inputs and expected outputs that every fork's tests read;
   - `assets/`: icons and images, when a feature has its own.

   Plus **`strings/`**: the master strings in Android `strings.xml` format (`values/` in English, `values-<qualifier>/` translations). The Kotlin forks use the format as it is; `tools/strings.mjs` converts it for the Smart TV app.
3. **Each fork keeps its own screens and its own code**, built from the spec, behind a setting such as "Guide layout: Nuvio / TiviMate". Files that come from upstream keep upstream's code, so a feature can still go upstream as an ordinary PR; each fork's tests check its own code against the fixtures. Edits to upstream files stay small and are marked `// Live TV (fork)`.

```
kotlin/                         Gradle build of the library and its fixture tests
  src/commonMain/kotlin/nuvio/forkfeatures/
    livetv/                     TitleMarks, GuideText, GuideWindow
    language/                   LanguageCodes, TmdbLanguage, OriginalLanguage, DateSkeleton
    search/                     VoiceSearchLanguages
  src/jvmTest/kotlin/…          tests that read ../features/*/fixtures
features/
  modern-interface/             spec.md, live-tv.md, player.md, sports.md, tokens.json
  tivimate-guide/               spec.md, tokens.json, fixtures/
  multi-language/               spec.md, fixtures/
  live-tv-memory/               spec.md
  voice-search-languages/       spec.md, fixtures/
strings/values*/strings.xml     master strings
tools/strings.mjs               check, convert to JS, copy into a Kotlin fork
tools/vendor.mjs                copy fixtures (and strings) into the Smart TV app
FEATURES.md                     which fork has which feature, at which version
```

## How a fork pulls updates

### Kotlin forks (Android TV, Desktop): git submodule, compiled as source

The forks add this repository as a **git submodule** at `shared/nuvio-fork-features`. Their unit tests compile the library and its fixture tests, plus a `SharedFixtureParityTest` that runs the fork's own code against the same fixtures. Android TV uses it in tests only. Desktop also compiles `commonMain` into the app, for its fork-owned files. There is no published artifact, no second Gradle build and no plugin version to keep in step.

I chose source over a Gradle included build because the forks run different Kotlin and Gradle versions (Android TV: Kotlin 2.3.0, AGP 8.13; Desktop: Kotlin 2.4.10, Gradle 9.4.1, AGP 9.2). An included build would bring its own Kotlin plugin into each fork's build. As plain source, the library just has to compile on the oldest of them; its own build pins Kotlin 2.3.0 for that reason.

First time, in the fork:

```bash
git submodule add https://github.com/tacodong/nuvio-fork-features.git shared/nuvio-fork-features
```

Then, in the fork's Gradle file, marked `// Live TV (fork)`, add `kotlin/src/commonMain/kotlin` and `kotlin/src/jvmTest/kotlin` to the JVM unit-test source set and give the test task the system property `nuvio.featuresRoot` pointing at `shared/nuvio-fork-features/features`. `kotlinx-serialization-json` must be on the test classpath. After cloning a fork, `git submodule update --init shared/nuvio-fork-features` (name the path: Android TV inherits a `libmpv-android` entry from upstream with no URL, which stops a bare `--init`). Working examples: Android TV `app/build.gradle.kts` (PR #3) and Desktop `composeApp/build.gradle.kts` (PR #60). Then write the fork's `SharedFixtureParityTest` against its own functions; the feature's spec lists them.

Strings go in as fork-owned files, so no upstream `strings.xml` changes:

```bash
node shared/nuvio-fork-features/tools/strings.mjs android --res app/src/main/res --skip-existing --prefix lang_,tivimate_guide_
```

To update later:

```bash
git submodule update --remote shared/nuvio-fork-features
git add shared/nuvio-fork-features
```

then rebuild, run the fork's tests, rerun the strings command if strings changed, and commit the new submodule commit with the fork's own changes. A fork moves to a new version only when it wants to; `FEATURES.md` records which version each fork has.

Use the HTTPS URL: this repository is public, so the forks' GitHub Actions (`actions/checkout` with `submodules: true`), Brian, and anyone else who clones a fork can fetch the submodule without a key.

### Smart TV: a vendored copy

The Smart TV app is JavaScript, so it takes the fixtures, tokens and converted strings, not the Kotlin code. It keeps a copy rather than a submodule, so its build and tests need nothing outside its own repository:

```bash
node tools/vendor.mjs --to ../NuvioPlusIPTV-SmartTV --features tivimate-guide
```

That replaces `shared/nuvio-fork-features/` in the Smart TV checkout (outside `js/`, `assets/` and `res/`, so none of it ships in the TV package) and writes `SOURCE.json` with this repository's commit. The Smart TV tests read the fixtures from there. With `--strings js/i18n/forkFeatureStrings.js --prefix …` it also writes the master strings as an ES module.

Commit this repository before vendoring: the tool refuses to run with uncommitted changes, so `SOURCE.json` always names a real commit.

### Roku and Rust desktop: not set up yet

Neither can use the Kotlin code. They port the rules by hand and can take the fixtures with `tools/vendor.mjs`, as the Smart TV app does. Nobody has tried that in either fork yet.

## Working on a feature

1. Build it in whichever fork it belongs to first.
2. Here, write or update `features/<name>/spec.md` and `tokens.json`. Turn the fork's tests into fixtures: generate expected values from the shipped code, not by hand, and note any case where the forks disagree and which behaviour the fixture pins.
3. Port the pure logic to `kotlin/` with tests that read the same fixtures. Keep it to the standard library.
4. Add new strings to `strings/values/strings.xml` and run `node tools/strings.mjs check`.
5. Update `FEATURES.md`.
6. In each fork, pull the new version and build the screen from the spec.

## Checks

```bash
cd kotlin && ./gradlew jvmTest compileCommonMainKotlinMetadata   # needs JDK 17 or later
node tools/strings.mjs check
```

This Mac has no JDK on its path; the same build runs in the Android SDK image the forks use:

```bash
docker run --rm -v /Volumes/ServerSSD-DX/dev/cache/gradle-nuvio-docker:/gradle-home -e GRADLE_USER_HOME=/gradle-home -v "$PWD":/work -w /work/kotlin ghcr.io/cirruslabs/android-sdk:36 ./gradlew --no-daemon jvmTest compileCommonMainKotlinMetadata
```

The iOS targets are declared so `commonMain` cannot use JVM-only APIs; they compile on macOS with Xcode and are skipped elsewhere.

There is no CI workflow here yet. The repository is public, so GitHub-hosted Actions would be free to add.

## Rules

- Licence: GPL-3.0, as the forks. Code here is copied or ported from them.
- No secrets, keys or provider logins in code, fixtures or docs. The Android TV `LIVETV_APP_KEY` stays in that fork's local build configuration and never comes here.
- Fixture inputs are made up or public (channel names, show titles); no real playlists or provider addresses.
