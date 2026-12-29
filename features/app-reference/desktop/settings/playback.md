# Playback — Desktop

> **Only partly compared with Android TV.** A TV number that isn't on this page hasn't been compared yet. It doesn't mean Desktop lacks it.

Open **Settings → Media → Playback**. Unlike [Android TV](../../android-tv/settings/playback.md), this is a list of routes, not collapsible groups. Click a row to open it. Choices open dialogs rather than TV focus lists. `Player` below means `PlayerSettingsStorage.desktop.kt`, loaded by `PlayerSettingsRepository`; this is the revision `81c33439d`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-PLAY-01 | Player | Default player and playback engine | Open | Navigation state | Desktop | Opens the player and external app choices. | — |
| D-PLAY-02 | Stream selection | Choose streams automatically or reuse the last link | Open | Navigation state | Always | Opens the stream reuse and automatic selection settings. | — |
| D-PLAY-03 | Up next | Next episode autoplay and when to show the prompt | Open | Navigation state | Always | Opens next episode settings. | — |
| D-PLAY-04 | Skip segments | Skip intros, recaps, and credits | Open | Navigation state | Always | Opens skip detection, automatic skip, Anime Skip and submission. | — |
| D-PLAY-05 | Player interface | Controls, overlays, and hold to speed | Open | Navigation state | Always | Opens overlay and player gesture settings; Desktop does not render the mobile touch settings. | — |
| D-PLAY-06 | Audio | Preferred languages and audio output | Open | Navigation state | Always | Opens audio preferences. | — |
| D-PLAY-07 | Subtitles | Languages, style, and rendering | Open | Navigation state | Always | Opens subtitle preferences. | — |
| D-PLAY-08 | Video | Decoding, video output, and HDR | Open | Navigation state | Always | Opens decoder and Windows RTX choices. | — |
| D-PLAY-09 | P2P streaming | Torrent playback, profile, and cache | Open | Navigation state | `P2pSettingsRepository.isVisible` | Opens torrent settings. | — |

**Code.** `PlaybackSettingsPage.kt` → `playbackSettingsContent`; `PlaybackSettingsModel.kt` → `visiblePlaybackSections`; `SettingsScreen.kt` → route availability. No Buffer & Network route or TV Essential Playback list.

![Desktop: settings playback](../images/desktop-settings-playback.jpg)

## Player

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-01 | Player | Current selection | **Internal**, External | `desktop_external_player_enabled` | Always | Applies to new playback; no Ask every time. | Device only |
| D-PLAY-10 | Internal | — | **Selected** on first use | Same as Player above | Always in picker | Opens new playback inside Nuvio. Saves and closes. | Device only |
| D-PLAY-11 | External | — | Select | Same as Player above | Disabled if no available app | Opens new playback in the chosen app. If none was selected, selects the first available app before enabling External. | Device only |
| D-PLAY-12 | External Player App | Selected name, or Choose custom player… when no app is available | Select installed app or choose custom | `desktop_external_player_id` | Also visible in Internal mode | Chooses the destination for new external playback. Reader resolves the stored ID against available players; invalid or missing selection keeps internal mode on load and the picker uses the first available app as fallback. | Device only |
| D-PLAY-13 | Installed app name | Video only · No watch progress, for an app without playback options | Select | `desktop_external_player_id` | One per detected or saved app | Saves the app without changing Internal or External mode. | Device only |
| D-PLAY-14 | Choose custom player… | — | Open file picker | Custom app registration and app ID | External Player App dialog | Opens a native picker; cancellation changes nothing; failure displays “Choose a video player application or executable file.” | Device only |
| D-PLAY-15 | Done | — | Dismiss | — | Player or app dialog | Closes without selecting a new value. | — |
| SET-PLAY-05 | Forward Subtitles to External Player | Fetch addon subtitles in your preferred language and pass them to the external player. | **Off**, On | `external_player_forward_subtitles` | The selected app supports playback options; also visible in Internal mode | Passes fetched subtitle tracks. | Profile |

Player dialog body with an available app: “Keep Nuvio open to track watch progress in mpv, IINA and VLC.” Otherwise: “Choose a custom player under External Player App to enable external playback.” Empty app picker: “No supported external players installed.” No TV internal-engine picker, startup engine fallback, release-decoder switch or external skip-timestamp switch (`SET-PLAY-02`–`04`, `06`).

**Code.** `PlaybackPlayerSettings.kt` → `PlaybackPlayerSettings`, `PlayerPreferenceDialog`, `ExternalPlayerSelectionDialog`; `PlayerSettingsRepository.kt` → storage reload; `ExternalPlayerPlatform.desktop.kt`.

## Stream selection and Up next

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-17 | Reuse Last Link | — | **Off**, On | `stream_reuse_last_link_enabled` | Above automatic selection | Reuses a successful link for the same item within the cache window. | Profile setting only |
| SET-PLAY-18 | Last Link Cache Duration | Current duration | 1 hour, 2 hours, 3 hours, 6 hours, 12 hours, **1 day**, 2 days, 3 days, 7 days | `stream_reuse_last_link_cache_hours` | Reuse Last Link on | New profiles use 24 hours. | Profile |
| SET-PLAY-07 | Auto Stream Selection | Current mode | **Manual**, first source, best quality, regex | `stream_auto_play_mode` | Always | Applies the selected rule when playback starts. | Profile |
| SET-PLAY-08 | Regex Pattern | Current pattern or hint | **Empty**, regex | `stream_auto_play_regex` | Regex mode | Matches source text. | Profile |
| SET-PLAY-09 | Fallback to next matching source on failure | — | **Off**, On | `stream_auto_play_fallback_on_failure` | Non-manual | Desktop does not block this switch based on the Android engine fallback setting. | Profile |
| SET-PLAY-10 | Sources to try on failure | — | **3 sources** | `stream_auto_play_fallback_max_sources` | Fallback on | Limits additional matching candidates. | Profile |
| SET-PLAY-11 | Time for a source to start | — | **15 seconds** | `stream_auto_play_fallback_startup_timeout_seconds` | Fallback on | Times out a candidate before moving on. | Profile |
| SET-PLAY-12 | Auto-play Source Scope | Current scope | **All sources**, addons, plugins | `stream_auto_play_source` | Automatic selection | Restricts eligible sources. | Profile |
| SET-PLAY-13 | Allowed Addons | Current selection | **All installed addons**, selected subset | `stream_auto_play_selected_addons` | Addon scope allowed | Filters addon candidates. | Profile |
| SET-PLAY-14 | Allowed Plugins | Current selection | **All enabled plugins**, selected subset | `stream_auto_play_selected_plugins` | Plugin scope allowed | Filters plugin candidates. | Profile |
| SET-PLAY-44 | Post-play Recommendations | — | Off, **On** | Player | First row of Up next | Shows end-of-playback recommendations. | Profile |
| SET-PLAY-35 | Auto-play Next Episode | — | **Off**, On | Player | Up next | Starts the next episode automatically. | Profile |
| SET-PLAY-36 | Fallback when binge group fails | — | Off, **On** | Player | Next episode auto-play on, manual stream choice | Falls back when the matching source group fails. | Profile |
| SET-PLAY-40 | Are You Still Watching? | — | **Off**, On | Player | Up next | Stops unattended episode playback at the threshold. | Profile |
| SET-PLAY-41 | Episode Threshold | — | **3 episodes** | Player | Still-watching enabled | Counts consecutive autoplayed episodes. | Profile |
| SET-PLAY-42 | Prefer Binge Group (Next Episode) | — | Off, **On** | Player | Up next | Looks for the same source group first. | Profile |
| SET-PLAY-43 | Reuse Binge Group | — | **Off**, On | Player | Prefer Binge Group on | Retains a working group across sessions. | Profile |
| SET-PLAY-16 | Preload Next Episode Sources | — | **Off**, On | Player | Up next, not Stream selection | Prefetches the next episode source list. | Profile |
| SET-PLAY-37 | Next Episode Threshold Mode | Current choice | **Percentage**, Minutes before end | Player | Up next | Chooses the fallback unit for the prompt. | Profile |
| SET-PLAY-38 | Threshold Percentage | — | **99%** | Player | Percentage mode | Sets the percentage fallback. | Profile |
| SET-PLAY-39 | Threshold Minutes | — | **2 minutes** | Player | Minutes mode | Sets the time remaining fallback. | Profile |

**Code.** `PlaybackStreamSettings.kt`, `PlaybackStreamDialogs.kt`, `PlaybackUpNextSettings.kt`; `PlayerSettingsRepository.kt` → reload and update functions. The stored 3-second stream timeout exists, but is not a row in this Desktop subpage.

## Skip segments, player interface, audio, subtitles, video and P2P

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-46 | Skip Intro | Use introdb.app to detect intros and recaps. | Off, **On** | `skip_intro_enabled` | Disabled for External | Enables skip information. | Profile |
| D-PLAY-16 | Automatic Skipping | Current selection | **No segments selected**; multi-select | `auto_skip_segment_types` | Skip Intro on and Internal | Opens the segment selector rather than rendering TV's inline switches. | Profile |
| SET-INT-112 | Anime Skip | Also search AnimeSkip for skip timestamps (requires client ID). | **Off**, On | `animeskip_enabled` | Skip segments | Adds AnimeSkip to skip lookup. | Profile |
| SET-INT-113 | AnimeSkip Client ID | Current value or Not set | **Empty**, custom ID | `animeskip_client_id` | Anime Skip on | Supplies the lookup credential. | Check below |
| D-PLAY-17 | Enable Intro Submission | Show a button to submit intro/outro timestamps to the community database. | **Off**, On | `intro_submit_enabled` | Skip segments | Exposes the player submission action. | Check below |
| D-PLAY-18 | IntroDB API Key | Enter your IntroDB API key to submit timestamps. Required for submission. | **Empty**, custom key | `introdb_api_key` | Intro Submission enabled | Authorizes voluntary timestamp submission. | Check below |
| SET-PLAY-53 | Loading Overlay | — | Off, **On** | Player | Interface | Shows loading overlay. | Profile |
| SET-PLAY-54 | Show loading status | — | Off, **On** | Player | Interface | Shows startup status. | Profile |
| SET-PLAY-55 | Pause Overlay | — | Off, **On** | Player | Interface | Shows details while paused. | Profile |
| SET-PLAY-57 | Content Warnings | — | Off, **On** | Player | Interface | Shows parental guidance. | Profile |
| D-PLAY-19 | Hold To Speed | Hold the primary mouse button on the video or hold Space to temporarily speed up playback. | Off, **On** | `hold_to_speed_enabled` | Internal playback | Changes temporary playback speed while held. | Check below |
| D-PLAY-20 | Hold Speed | Current multiplier | **2×** | `hold_to_speed_value` | Hold To Speed on and Internal | Changes the temporary multiplier. | Check below |
| SET-PLAY-58 | Show Chapters | Mark the chapters of the video on the progress bar and list them in the player | Off, **On** | `android_exo_chapters_enabled` | Interface; disabled in External | Shows embedded chapters; unlike TV this starts on. | Profile |
| SET-PLAY-59 | Show Chapter Title | Show the name of the current chapter above the progress bar. | Off, **On** | `chapter_title_enabled` | Internal, Show Chapters on | Shows the current chapter name. | Check below |
| SET-PLAY-60 | Preferred Audio Language | Current selection | **Device language** | Player | Audio | Sets primary track selection. | Profile |
| SET-PLAY-61 | Secondary Audio Language | Current selection | **None** | Player | Audio | Sets the secondary track preference. | Profile |
| SET-SUBS-01 | Preferred Language | Current selection | **None** | Player | Subtitles | Sets the primary subtitle preference; TV starts at System default. | Profile |
| SET-SUBS-10 | Strip SDH Subtitles | Hide sound descriptions and speaker labels from text subtitles. | **Off**, On | `subtitle_strip_sdh` | Subtitles | Removes supported sound descriptions from subtitles. | Profile |
| SET-SUBS-20 | Size | Current value | **18 sp** | `subtitle_font_size_sp` | Subtitle style | Uses a stored font size in sp, not the TV 100% absent-key size. | Profile |
| SET-PLAY-116 | Decoder Priority | Current choice | Hardware decoding only, **Prefer hardware decoding**, Software decoding (FFmpeg) | `decoder_priority` | Video; disabled in External | Selects decoder preference. | Profile payload |
| D-PLAY-21 | RTX Video Super Resolution | Upscale low-resolution video using NVIDIA RTX AI Super Resolution. | **Off**, On | `nvidia_rtx_super_resolution_enabled` | Windows | Requests NVIDIA video upscale. | Profile payload |
| D-PLAY-22 | RTX Video HDR | Converts SDR video to HDR output using NVIDIA RTX AI for better contrast, colors and brightness. Requires Windows HDR enabled and an HDR-capable display. | **Off**, On | `nvidia_rtx_hdr_enabled` | Windows | Requests SDR-to-HDR conversion. | Profile payload |

Audio also renders secondary language selection; Android-only downmix, remembered audio delay and night-mode rows do not render on Desktop. Subtitles renders Secondary Preferred Subtitle Language (unset), Use Forced Subtitles (on), preferred-only filtering (off), subtitle style and the Libass toggle (on under the default engine state); their resolved absent-key values come from `SubtitleStyleState.DEFAULT` and the repository. Desktop suppresses the TV libass mode/scale choices and TV video frame matching, Dolby Vision and MPV hardware decoding settings. `PlaybackP2pSettings.kt` provides the torrent controls on supported Desktop builds.

**Code.** `PlaybackSkipSettings.kt`, `AutoSkipSegmentSelectionDialog.kt`, `PlaybackInterfaceSettings.kt`, `PlaybackAudioSettings.kt`, `PlaybackSubtitleSettings.kt`, `SubtitleAppearanceSettings.kt`, `SubtitleAudioModels.kt`, `PlaybackVideoSettings.kt`, `PlaybackP2pSettings.kt`; `PlayerSettingsStorage.desktop.kt`; `PlayerSettingsRepository.kt`.

## Still to check

- SET-PLAY-07–18, 35–45 — exact Desktop labels, option rows, range steps, picker dismiss actions and detailed startup gates; do not infer TV parity for unlisted rows.
- SET-PLAY-46–59, D-PLAY-16–20 — automatic skip options, IntroDB and Anime Skip dialog copy, interface enabled states and sync, hold speed picker steps.
- SET-PLAY-60–71, SET-SUBS-01–41 — exact language, style and rendering controls, ASS controls, defaults after native player scaling, audio runtime gates and sync.
- SET-PLAY-104–126 — exact P2P desktop consent, option labels, cache limits and storage defaults.
- D-PLAY-12–15 — detected app order by OS, picker focus and narrow-window geometry. Check on screen: shell focus return and app name cropping. Screenshot slot: [`desktop-settings-playback.jpg`](../images/desktop-settings-playback.jpg).
