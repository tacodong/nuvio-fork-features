# nuvio-fork-features

Features shared by my three forks of the Nuvio + IPTV apps:

| Fork | Platform | Stack | Default branch |
|---|---|---|---|
| [`tacodong/NuvioPlusIPTV`](https://github.com/tacodong/NuvioPlusIPTV) | Android TV | Kotlin, Compose for TV | `dev` |
| [`tacodong/NuvioPlusIPTV-Desktop`](https://github.com/tacodong/NuvioPlusIPTV-Desktop) | Desktop, mobile | Kotlin Multiplatform, Compose Multiplatform | `desktop` |
| [`tacodong/NuvioPlusIPTV-SmartTV`](https://github.com/tacodong/NuvioPlusIPTV-SmartTV) | Samsung (Tizen), LG (webOS) | web JavaScript | `main` (Live TV on `codex/live-tv-phase1`) |

A feature built in one fork is described here once, so the other forks can copy it in and the upstream merges in each fork stay clean. Which fork has what: [FEATURES.md](FEATURES.md).

## Three layers

The forks cannot share screens: the TV apps are d-pad interfaces, Desktop is mouse and touch, and the Smart TV app is JavaScript. They share everything under the screens.

1. **`kotlin/`: pure logic** for the two Kotlin forks. Kotlin Multiplatform, `commonMain` only, standard library only, no UI. Package `nuvio.forkfeatures`.
2. **`features/<name>/`: the definition of each feature**, for all three forks:
   - `spec.md`: behaviour, layout, keys, defaults, and what each fork adds;
   - `tokens.json`: sizes, gaps, colours, timings;
   - `fixtures/*.json`: inputs and expected outputs that every fork's tests read;
   - `assets/`: icons and images, when a feature has its own.

   Plus **`strings/`**: the master strings in Android `strings.xml` format (`values/` in English, `values-<qualifier>/` translations). The Kotlin forks use the format as it is; `tools/strings.mjs` converts it for the Smart TV app.
3. **Each fork keeps its own screens**, built from the spec, behind a setting such as "Guide layout: Nuvio / TiviMate". Edits to files that come from upstream stay small and are marked `// Live TV (fork)`.

```
kotlin/                         Gradle build of the library and its fixture tests
  src/commonMain/kotlin/nuvio/forkfeatures/
    livetv/                     TitleMarks, GuideText, GuideWindow
    language/                   LanguageCodes, TmdbLanguage, DateSkeleton
  src/jvmTest/kotlin/…          tests that read ../features/*/fixtures
features/
  tivimate-guide/               spec.md, tokens.json, fixtures/
  multi-language/               spec.md, fixtures/
strings/values*/strings.xml     master strings
tools/strings.mjs               check, convert to JS, copy into a Kotlin fork
tools/vendor.mjs                copy fixtures (and strings) into the Smart TV app
FEATURES.md                     which fork has which feature, at which version
```

## How a fork pulls updates

### Kotlin forks (Android TV, Desktop): git submodule, compiled as source

The forks add this repository as a **git submodule** at `shared/nuvio-fork-features` and add its `commonMain` folder to their own source set. They compile the library with their own Kotlin compiler, for all their targets (Android, desktop JVM, and iOS in the Desktop fork). There is no published artifact, no second Gradle build and no plugin version to keep in step.

I chose this over a Gradle included build because the forks run different Kotlin and Gradle versions (Android TV: Kotlin 2.3.0, AGP 8.13; Desktop: Kotlin 2.4.10, Gradle 9.4.1, AGP 9.2). An included build would bring its own Kotlin plugin into each fork's build. As plain source, the library just has to compile on the oldest of them; its own build pins Kotlin 2.3.0 for that reason.

First time, in the fork:

```bash
git submodule add git@github.com:tacodong/nuvio-fork-features.git shared/nuvio-fork-features
```

Then one line in the fork's Gradle file, marked `// Live TV (fork)`:

```kotlin
// Desktop: composeApp/build.gradle.kts, kotlin { sourceSets { … } }
commonMain { kotlin.srcDir("../shared/nuvio-fork-features/kotlin/src/commonMain/kotlin") } // Live TV (fork)

// Android TV: app/build.gradle.kts, android { sourceSets { getByName("main") { … } } }
java.srcDir(rootProject.file("shared/nuvio-fork-features/kotlin/src/commonMain/kotlin")) // Live TV (fork)
```

To run the shared fixture tests inside the fork as well, add `kotlin/src/jvmTest/kotlin` to the fork's JVM test source set, `kotlinx-serialization-json` to its test dependencies, and the system property `nuvio.featuresRoot` pointing at `shared/nuvio-fork-features/features`. Each feature's spec has the exact lines.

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

**While this repository is private:** both Kotlin forks are public. Their GitHub Actions jobs need `submodules: true` and a token or deploy key that can read this repository, and anyone else who clones a fork (Brian included) cannot fetch the submodule. Before wiring a fork, either give its CI read access (a deploy key on this repository and `ssh-key` in `actions/checkout`), or make this repository public (its contents are GPL-3.0 code from public repositories). Nothing is wired yet, so nothing is broken by this today.

### Smart TV: a vendored copy

The Smart TV app is JavaScript, so it takes the fixtures, tokens and converted strings, not the Kotlin code. It is public and builds in CI, so it keeps a copy rather than a submodule:

```bash
node tools/vendor.mjs --to ../NuvioPlusIPTV-SmartTV --features tivimate-guide
```

That replaces `shared/nuvio-fork-features/` in the Smart TV checkout (outside `js/`, `assets/` and `res/`, so none of it ships in the TV package) and writes `SOURCE.json` with this repository's commit. The Smart TV tests read the fixtures from there. With `--strings js/i18n/forkFeatureStrings.js --prefix …` it also writes the master strings as an ES module.

Commit this repository before vendoring: the tool refuses to run with uncommitted changes, so `SOURCE.json` always names a real commit.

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

There is no CI workflow here yet: this is a private repository, so Actions minutes would be billed.

## Rules

- Licence: GPL-3.0, as the forks. Code here is copied or ported from them.
- No secrets, keys or provider logins in code, fixtures or docs. The Android TV `LIVETV_APP_KEY` stays in that fork's local build configuration and never comes here.
- Fixture inputs are made up or public (channel names, show titles); no real playlists or provider addresses.
