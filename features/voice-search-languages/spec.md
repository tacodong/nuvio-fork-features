# Voice search languages

Version 2. **Status:** merged on Android TV and tried on a TV. Merged on Desktop, not tried with a real microphone yet. Not possible on Samsung and LG.
**Origin:** Android TV. The first version is also on `feat/voice-search-languages`, based on upstream so it can be offered to homelessbrian; that branch still shows full names on the button.
**Sources:**
- Android TV PR #7, merged (76d29e887 on `dev`): `VoiceSearchLanguageDataStore.kt`, `VoiceSearchLanguagePicker.kt`, the chip, message and mic changes in `SearchScreen.kt`, the settings row in `livetv/mui/MuiSearch.kt`. Tried on a TV.
- Desktop PR #58, merged (2bf118fcd on `desktop`): the same picker, plus voice search itself, which Desktop didn't have. Not tried with a real microphone yet.

**People who search in more than one language pick those languages once, then switch between them with one press next to the mic.**

## What users see

1. A **language button** beside the mic on the Search screen. It shows a short code for the language the mic listens for next: "Auto", "EN", "ZH", "HU".
2. **Press it** to move to the next picked language, going back to the first after the last. A short message then gives the full name: "Voice search language: Magyar (Magyarország)". With only one picked, pressing it opens the list instead.
3. **The list** opens from the same button: hold OK on a TV; the arrow beside the button on Desktop, or X on a game controller. Tick any number of languages, then Save. Leaving without Save changes nothing.
4. **The settings row** "Voice search languages" opens the same list, because holding the button is hard to discover. It shows the codes of the picked languages, such as "EN · ZH". It comes first in the search settings: the gear on Android TV's Search screen; Settings → Content & Discovery → Search on Desktop, where settings search finds it too. Hide it where there is no voice search.
5. Until someone picks a language, voice search uses the device's own choice ("Auto").
6. The button can't be used while the mic is listening.

## Rules

`VoiceSearchLanguages` (Kotlin). Cases: `fixtures/voice-search-languages.json`.

- **Languages offered:** "Device language", then 45 languages, as tags such as `en-US` and `yue-HK`, in the fixture's order.
- **Picked languages** keep the order they were picked in, without repeats. Nothing picked means Device language.
- **The next language** stays the same after Save if it is still picked. Otherwise it becomes the first one.
- **Saved per profile**, on the device. It is not part of the profile settings that sync.
- **Device language** is the word `device`, never sent to the speech service: leave the language out of the request.

### Names

- On the button and in the settings row: the language's code from its tag, in capitals ("EN", "HU", "YUE"). Only when two picked languages are the same language do both show the whole tag ("EN-US", "EN-GB"). Device language shows the word "Auto".
- Take the code from the tag itself, not from the platform's `Locale`, which can give outdated ones (`iw` for Hebrew, `in` for Indonesian).
- The button has a fixed minimum width, wide enough for "EN-US", with the code centred, so the search box doesn't move when the language changes.
- In the message after switching, and for screen readers: the language's own name with its region, in `cd_voice_search_language`.
- In the list: the language's own name with its region, then the same in the app's language on a second line when it differs.
- Picked languages come first in the list. The order doesn't change while the list is open.

### When a language isn't supported

Never switch to another region or language without saying so.

- **Android TV** can't tell in advance, so it offers every language and shows `voice_search_language_unsupported` when the speech service refuses one.
- **Desktop** asks the operating system first and lists only what it supports. Chinese must match the script as well: Simplified for `zh-CN`, Traditional for `zh-TW` and `yue-HK`.

## Strings

In `strings/values*/strings.xml`: `voice_search_language_auto`, `voice_search_language_device`, `voice_search_languages_title`, `cd_voice_search_language` (screen reader, and the message after switching), `voice_search_language_unsupported`, translated in every locale the forks have.

`voice_search_languages_subtitle` stays in each fork, because it explains that fork's own buttons. So do Desktop's messages about microphone and speech permissions.

## Which forks have it

| Fork | State | Notes |
|---|---|---|
| Android TV | Merged (PR #7), tried on a TV | Uses the TV's speech service. The words appear when you stop speaking. |
| Desktop | Merged (PR #58), needs a test with a real microphone | Uses the speech recognition in macOS and Windows; the words appear as you speak. No mic on Linux. |
| Samsung, LG | Not possible | Voice comes from the TV's own keyboard, which chooses the language itself. The app turns on its own voice search only in a web browser (`searchScreenMethods-01-get-route-state-key.js`), where it uses the browser's language. |

What each fork's tests check:

- **Desktop:** `SharedFixtureParityTest` compares `VoiceSearchLanguages.normalize` and `cycle` with `normalize`, and `tvLanguageOptions` (which leaves out `device`) with `options`. `VoiceSearchLanguageCodeTest` checks the codes. When Desktop moves to version 2 of these fixtures, compare `voiceSearchLanguageCode` with `codes` as well.
- **Android TV:** `VoiceSearchLanguageCodeTest` checks the codes. It doesn't read these fixtures yet. Compare `VOICE_SEARCH_LANGUAGE_OPTIONS` with `options` and `voiceSearchLanguageCode` with `codes`. `normalize` is private in the data store, so test it through `setChosen` and `cycleActive`.

## Not shared

The mic itself, the speech services, permissions, screens, and how the choice is stored (Android TV keeps two values, Desktop one).
