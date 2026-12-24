# Voice search languages

Version 1. **Status:** built on Android TV and Desktop, merged in neither. Not possible on Samsung and LG.
**Origin:** Android TV (`feat/voice-search-languages`, based on upstream so it can be offered to homelessbrian).
**Sources:**
- Android TV PR #7, draft (`codex/voice-picker`, 1238c5aa4): `VoiceSearchLanguageDataStore.kt`, `VoiceSearchLanguagePicker.kt`, the chip and mic changes in `SearchScreen.kt`. Not tried on a TV yet.
- Desktop PR #58, open (`claude/desktop-voice-search`, fe1a6a438): the same picker, plus voice search itself, which Desktop didn't have. Not tried with a real microphone yet.

**People who search in more than one language pick those languages once, then switch between them with one press next to the mic.**

## What users see

1. A **language button** beside the mic on the Search screen. It shows the language the mic listens for next: "Auto", "English", "中文".
2. **Press it** to move to the next picked language, going back to the first after the last. With only one picked, pressing it opens the list instead.
3. **The list** opens from the same button: hold OK on a TV; the arrow beside the button on Desktop, or X on a game controller. Tick any number of languages, then Save. Leaving without Save changes nothing.
4. Until someone picks a language, voice search uses the device's own choice ("Auto").
5. The button can't be used while the mic is listening.

## Rules

`VoiceSearchLanguages` (Kotlin). Cases: `fixtures/voice-search-languages.json`.

- **Languages offered:** "Device language", then 45 languages, as tags such as `en-US` and `yue-HK`, in the fixture's order.
- **Picked languages** keep the order they were picked in, without repeats. Nothing picked means Device language.
- **The next language** stays the same after Save if it is still picked. Otherwise it becomes the first one.
- **Saved per profile**, on the device. It is not part of the profile settings that sync.
- **Device language** is the word `device`, never sent to the speech service: leave the language out of the request.

### Names

- On the button: the language's own name without its region ("English"). If two picked languages are the same language, both show the region ("English (United States)").
- In the list: the language's own name with its region, then the same in the app's language on a second line when it differs.
- Picked languages come first in the list. The order doesn't change while the list is open.

### When a language isn't supported

Never switch to another region or language without saying so.

- **Android TV** can't tell in advance, so it offers every language and shows `voice_search_language_unsupported` when the speech service refuses one.
- **Desktop** asks the operating system first and lists only what it supports. Chinese must match the script as well: Simplified for `zh-CN`, Traditional for `zh-TW` and `yue-HK`.

## Strings

In `strings/values*/strings.xml`: `voice_search_language_auto`, `voice_search_language_device`, `voice_search_languages_title`, `cd_voice_search_language` (screen reader), `voice_search_language_unsupported`, translated in every locale the forks have.

`voice_search_languages_subtitle` stays in each fork, because it explains that fork's own buttons. So do Desktop's messages about microphone and speech permissions.

## Which forks have it

| Fork | State | Notes |
|---|---|---|
| Android TV | Built, not merged | Uses the TV's speech service. The words appear when you stop speaking. |
| Desktop | Built, not merged | Uses the speech recognition in macOS and Windows; the words appear as you speak. No mic on Linux. |
| Samsung, LG | Not possible | Voice comes from the TV's own keyboard, which chooses the language itself. The app turns on its own voice search only in a web browser (`searchScreenMethods-01-get-route-state-key.js`), where it uses the browser's language. |

Neither fork's tests read these fixtures yet. The branches were written before this spec, so add the check when each PR is next worked on:

- **Desktop:** compare `VoiceSearchLanguages.normalize` and `cycle` with `normalize`, and `tvLanguageOptions` (which leaves out `device`) with `options`.
- **Android TV:** compare `VOICE_SEARCH_LANGUAGE_OPTIONS` with `options`. `normalize` is private in the data store, so test it through `setChosen` and `cycleActive`.

## Not shared

The mic itself, the speech services, permissions, screens, and how the choice is stored (Android TV keeps two values, Desktop one).
