# Playback — Android TV

Open **Settings → Playback** to choose how on-demand streams start and how the built-in player behaves. Advanced mode shows **Playback Settings** and “Configure video playback and subtitle options”; Essential mode replaces that view with the shorter list below. Back closes the open picker before leaving Playback. There is no separate page for each Advanced group: OK on a header toggles it in place, and more than one group can stay open. Ordinary entry starts with everything folded and focuses Player; a search jump starts with its target group expanded. Up/Down move through visible controls, Left/Right adjust a focused slider, and OK opens choices or toggles switches. No long-OK, colour, play/pause, channel or digit shortcut is registered on the group headers. **Player** below means the active profile's `PlayerSettingsDataStore`; “Account” means eligible profile keys, not device-dependent engine options.

**Screenshot.** `tv-settings-playback.jpg`

## Player

Default player, internal engine and error fallback.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-01 | Default Player | — | **Internal**, External, Ask every time | Player · `player_preference` | Always | Plays in Nuvio, sends the stream to an external app, or shows the player chooser when opening a stream. | This device only |
| SET-PLAY-02 | Internal Engine | — | **ExoPlayer**, Libmpv (Beta), Auto (Best for Content) | Player · `internal_player_engine` | Disabled if Default Player is External | Selects the built-in engine; Auto uses ExoPlayer for movies and shows and MPV for anime. | This device only |
| SET-PLAY-03 | Auto-switch engine on startup error | If stream startup fails, switch between ExoPlayer and libmpv automatically. | **Off**, On | Player · `auto_switch_internal_player_on_error` | Disabled for External, or if fallback to the next matching source is active; in the latter case “Turn off fallback to next matching source to use this.” | Retries a startup failure in the other internal engine instead of trying another link. | This device only |
| SET-PLAY-04 | Release decoder in background | Free the video decoder when Nuvio goes to the background. Turn on if playback fails with a decoder error after returning to the app. The player reloads on return, also after the screensaver | **Off**, On | `release_decoder_on_background` · `DeviceLocalPlayerPreferences` | Not shown for External | Frees the decoder while backgrounded and reloads the player on return. | This device only |
| SET-PLAY-05 | Forward subtitles to external player | Fetch subtitles in your preferred language from addons and pass them to the external player. | **Off**, On | Player · `external_player_forward_subtitles` | External or Ask every time | Adds the fetched preferred-language subtitle URLs to external playback. | This device only |
| SET-PLAY-06 | Send intro and outro timestamps | Pass resolved intro/outro skip timestamps to the external player for auto-skipping. Only works in players that support it; other players ignore it. | **Off**, On | Player · `external_player_send_skip_segments` | External or Ask every time | Sends resolved skip times with the external playback request; does not skip inside an external app that ignores them. | This device only |

**Default Player** opens a single-choice dialog with the same title. Its options in order: **Internal** — “Use NuvioTV's built-in player”; **External** — “Always open streams in an external app”; **Ask every time** — “Choose the player each time”. **Internal Engine** opens the same style of picker: **ExoPlayer** — “Best compatibility with current Nuvio features.”; **Libmpv (Beta)** — “Uses libmpv with Nuvio OSD controls. Experimental.”; **Auto (Best for Content)** — “ExoPlayer for Movies & TV Shows · MPV for Anime”. OK saves and closes; Back dismisses without changing the selection. The two external-player switches sit below **External Player**.

**Code.** `ui/screens/settings/PlaybackPlayerSettings.kt` → `PlaybackPlayerSection`, `PlayerPreferenceDialog`, `InternalPlayerEngineDialog`; `data/local/PlayerSettingsDataStore.kt`, `DeviceLocalPlayerPreferences.kt`; `ui/screens/stream/StreamScreenViewModel.kt`; `ui/screens/player/PlayerRuntimeControllerPlaybackEvents.kt`; `core/player/ExternalPlaybackTracker.kt`.

## Stream Selection

How a stream is picked when you press play.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-07 | Auto Stream Selection | Current choice | **Manual (choose stream)**, Auto-play first source, Best quality, Auto-play regex match | Player · `stream_auto_play_mode` | Always | Shows the picker, takes the first available source, applies Quality rules, or takes the first matching stream. | Account |
| SET-PLAY-08 | Regex Pattern | Current pattern or “No pattern set. Example: 4K\|2160p\|Remux” | **Empty**; custom regular expression or preset | Player · `stream_auto_play_regex` | Only for Auto-play regex match | Tests stream name, title, description, add-on and URL without case sensitivity. | Account |
| SET-PLAY-09 | Fallback to next matching source on failure | If the auto-selected source fails or does not start in time, quietly try the next matching sources. | **Off**, On | Player · `stream_auto_play_fallback_on_failure` | Non-manual stream selection; disabled when engine auto-switch is on and this is off, with “Turn off auto-switch engine on startup error to use this.” | Tries another matching source without opening the picker; only takes effect for internal playback. | Account |
| SET-PLAY-10 | Sources to try on failure | How many more matching sources to try before showing the error. | 1–10 sources, step 1; **3 sources** | Player · `stream_auto_play_fallback_max_sources` | Fallback on | Stops the retry queue after this many additional candidates. | Account |
| SET-PLAY-11 | Time for a source to start | How long to wait for a source to start before trying the next one. | 5–45 seconds, step 5; **15 seconds** | Player · `stream_auto_play_fallback_startup_timeout_seconds` | Fallback on | Treats a source that does not start within the limit as a failed attempt. | Account |
| SET-PLAY-12 | Auto-play Source Scope | Current choice | **All sources**, Installed addons only, Enabled plugins only | Player · `stream_auto_play_source` | Non-manual; plugin-only choice requires plugins in the build | Restricts auto-selection, not the ability to browse sources manually. | Account |
| SET-PLAY-13 | Allowed Addons | “All installed addons” or “N selected” | **All installed addons**; any subset by installed name | Player · `stream_auto_play_selected_addons` | Non-manual and effective scope is not Enabled plugins only | Disqualifies nonselected add-ons from autoplay when the set is nonempty. | Account |
| SET-PLAY-14 | Allowed Plugins | “All enabled plugins” or “N selected” | **All enabled plugins**; any subset by enabled name | Player · `stream_auto_play_selected_plugins` | Non-manual, build permits plugins and scope is not Installed addons only | Disqualifies nonselected plugins from autoplay when the set is nonempty. | Account |
| SET-PLAY-15 | Stream Selection Timeout | Wait time for addons before selecting. | Instant (0 seconds), 1, 2, **3**, 4, 5, 6, 7, 8, 9, 10, 15, 20, 25, 30 seconds, Unlimited (discrete steps) | Player · `stream_auto_play_timeout_seconds` | Always | Governs how long results can accumulate before a choice; legacy saved 11 maps to Unlimited. | Account |
| SET-PLAY-16 | Preload Next Episode Sources | Start searching for sources in the background before the next episode button appears. | **Off**, On | Player · `preload_next_episode_sources` | Always | Starts the next episode source fetch before the prompt opens. | Account |
| SET-PLAY-17 | Reuse Last Link | Auto-play your last working stream for this same movie/episode when cache is still valid | **Off**, On | Player · `stream_reuse_last_link_enabled` | Always | Reuses a still-valid successful link for the same movie or episode. | Account (setting; not the cached URL) |
| SET-PLAY-18 | Last Link Cache Duration | Current duration | 1 hour, 2 hours, 3 hours, 6 hours, 12 hours, **1 day** (24 hours), 2 days, 3 days, 7 days | Player · `stream_reuse_last_link_cache_hours` | Reuse Last Link on | Expires remembered links after the chosen duration. | Account |

**Auto Stream Selection** option text, in order: **Manual (choose stream)** — “Always show source list and let me choose.”; **Auto-play first source** — “Play the first available source automatically.”; **Best quality** — “Play the best source by your Quality rules: resolution, source, trusted release groups, HDR and audio.”; **Auto-play regex match** — “Play first source whose text matches your regex pattern.” **Auto-play Source Scope**: **All sources** — “Auto-play can use both installed addons and enabled plugins.”; **Installed addons only** — “Auto-play only considers streams coming from your installed addons.”; **Enabled plugins only** — “Auto-play only considers streams coming from enabled plugins.” A saved plugin-only scope behaves as Installed addons only when the build has no plugins. **Last Link Cache Duration** has no additional buttons. These single-choice pickers apply with OK and close.

**Allowed Addons** and **Allowed Plugins** are 560 dp wide. OK on the first row, **All installed addons** or **All enabled plugins**, clears the set; OK on any following row toggles its check. “No items available” appears below the first row if the list is empty. Up/Down moves between choices; focus starts on a selected item when possible, otherwise on the first row. Back saves and closes; there is no separate Save or Cancel.

**Regex Pattern** opens with “Matches against stream name/title/description/addon/url. Example: 4K|2160p|Remux”. The field has initial focus; **Presets** supplies the following values in order. OK on a preset fills the field, not the stored setting.

| ID | Preset | Pattern |
|---|---|---|
| SET-PLAY-19 | Any 1080p+ | `(2160p\|4k\|1080p)` |
| SET-PLAY-20 | 4K / Remux | `(2160p\|4k\|remux)` |
| SET-PLAY-21 | 1080p Standard | `(1080p\|full\s*hd)` |
| SET-PLAY-22 | 720p / Smaller | `(720p\|webrip\|web-dl)` |
| SET-PLAY-23 | WEB Sources | `(web[-\s]?dl\|webrip)` |
| SET-PLAY-24 | BluRay Quality | `(bluray\|b[dr]rip\|remux)` |
| SET-PLAY-25 | HEVC / x265 | `(hevc\|x265\|h\.265)` |
| SET-PLAY-26 | AVC / x264 | `(x264\|h\.264\|avc)` |
| SET-PLAY-27 | HDR / Dolby Vision | `(hdr\|hdr10\+?\|dv\|dolby\s*vision)` |
| SET-PLAY-28 | Dolby Atmos / DTS | `(atmos\|truehd\|dts[-\s]?hd\|dtsx?)` |
| SET-PLAY-29 | English | `(\beng\b\|english)` |
| SET-PLAY-30 | No CAM/TS | `^(?!.*\b(cam\|hdcam\|ts\|telesync)\b).*$` |
| SET-PLAY-31 | No REMUX/HDR | `(?is)^(?!.*\b(hdr\|hdr10\|dv\|dolby\|vision\|hevc\|remux\|2160p)\b).+$` |
| SET-PLAY-32 | Cancel | Exits without storing changes. |
| SET-PLAY-33 | None | Clears the field and error; stays open. |
| SET-PLAY-34 | Save | Trims and saves; an empty field is valid. A nonempty invalid pattern keeps the dialog open with “Invalid regex pattern”. |

**Code.** `ui/screens/settings/PlaybackAutoPlaySettings.kt` → `PlaybackStreamSelectionSection`, `AutoPlaySettingsDialogs`, `StreamRegexDialog`; `data/local/PlayerSettingsDataStore.kt` → `applyLegacyTimeoutSentinelMigration`; `ui/screens/stream/StreamScreenViewModel.kt`; `ui/screens/player/PlayerRuntimeControllerSourceFallback.kt` and `PlayerRuntimeControllerStreams.kt`.

## Up Next

Next episode autoplay and post-play suggestions.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-35 | Auto-play Next Episode | Start next episode automatically when prompt appears. | **Off**, On | Player · `stream_auto_play_next_episode_enabled` | Always | Allows the next episode to start without confirmation. | Account |
| SET-PLAY-36 | Fallback when binge group fails | Auto-select first available stream if binge group is not found. When off, shows the stream picker instead. | Off, **On** | Player · `stream_auto_play_next_episode_fallback_enabled` | Next episode autoplay on and Auto Stream Selection is Manual | Determines whether to play the first available source after the matching group fails or ask the viewer to pick. | Account |
| SET-PLAY-37 | Next Episode Threshold Mode | Current choice | **Percentage**, Minutes before end | Player · `next_episode_threshold_mode` | Always | Chooses the fallback clock for the prompt when there is no outro timestamp. | Account |
| SET-PLAY-38 | Threshold Percentage | Fallback when no outro timestamp exists. | 97–100%, step 0.5 percentage points; **99%** | Player · `next_episode_threshold_percent_v2` | Percentage selected | Opens the prompt at this percentage of the episode if no outro is known. | Account |
| SET-PLAY-39 | Threshold Minutes | Fallback when no outro timestamp exists. | 0–3.5 minutes, step 0.5 minute; **2 minutes** | Player · `next_episode_threshold_minutes_before_end_v2` | Minutes before end selected | Opens the prompt this long before episode end if no outro is known. | Account |
| SET-PLAY-40 | Are You Still Watching? | Prompt after consecutive auto-played episodes. | **Off**, On | Player · `still_watching_enabled` | Disabled with “Turn on “Auto-play Next Episode” to use this.” when next episode autoplay is off | Interrupts unattended episode autoplay with “Are you still watching?”, “Play”, “Exit” and “Stopping in N”. | Account |
| SET-PLAY-41 | Episode Threshold | Number of auto-played episodes before prompting. | 2–6 episodes, step 1; **3 episodes** | Player · `still_watching_episode_threshold` | Both preceding switches on | Counts consecutive automatically started episodes before asking. | Account |
| SET-PLAY-42 | Prefer Binge Group (Next Episode) | Try the same source profile first (same addon/quality group) before normal auto-play rules. | Off, **On** | Player · `stream_auto_play_prefer_bingegroup_next_episode` | Always | Attempts the matching release/source group before applying ordinary auto-selection. | Account |
| SET-PLAY-43 | Reuse Binge Group | Remember and reuse the last binge group across sessions (Continue Watching, Details, etc.). | **Off**, On | Player · `stream_auto_play_reuse_binge_group` | Prefer Binge Group on | Uses the previously successful group even after leaving playback. | Account (setting) |
| SET-PLAY-44 | Post-play Recommendations | Show recommendations near the end of movies and series. | Off, **On** | Player · `post_play_recommendations_enabled` | Always | Adds recommendations near the end of a film or series. | Account |
| SET-PLAY-45 | Movie Recommendation Timing | Choose when movie recommendations appear. Episodes follow the Next Episode Threshold setting. | 80–100%, step 1 percentage point; **96%** | Player · `post_play_movie_threshold_percent` | Post-play Recommendations on | Sets the movie-only trigger; episodes use the next-episode timing. | Account |

The **Next Episode Threshold Mode** picker saves on OK. **Percentage** — “Show by playback percent when no outro timestamp is available.” **Minutes before end** — “Show this many minutes before episode end when no outro timestamp is available.” Back dismisses. The outro cue takes precedence over either fallback.

**Code.** `ui/screens/settings/PlaybackAutoPlaySettings.kt` → `PlaybackUpNextSection`, `NextEpisodeThresholdModeDialog`; `data/local/PlayerSettingsDataStore.kt`; `ui/screens/player/PlayerRuntimeControllerMetadata.kt`, `PlayerRuntimeControllerObservers.kt`, `PlayerRuntimeControllerStreams.kt`.

## Skip Segments

Skip intros, recaps and credits.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-46 | Skip Intro | Use introdb.app to detect intros and recaps. | Off, **On** | Player · `skip_intro_enabled` | Internal playback can be chosen | Enables intro/recap lookup and the skip action for a detected interval. | Account |
| SET-PLAY-47 | Recognize Openings by Sound | Find the opening by its music in the file you play, by comparing a season's episodes with each other and with the open database nuvio-openings on GitHub. The sound never leaves this device. | **Off**, On | Player · `recognize_openings_enabled` | Enabled only when internal playback can be chosen and Skip Intro is on | Looks for recurring opening audio to supply opening timestamps. | Account |
| SET-PLAY-48 | Share Found Openings | Send the times and the opening's fingerprint to that public database, with the episode and the file's size, length and hashed name. Nothing about you or your add-ons. | **Off**, On | Player · `share_openings_enabled` | Enabled only for internal playback with Skip Intro and recognition on | Permits submitting opening matches as fingerprints and timestamps, not the audio. | Account |
| SET-PLAY-49 | Intro / Opening | Skip intros and anime openings automatically. | **Off**, On | Player · `auto_skip_segment_types`, `intro` | Enabled only when internal playback can be chosen and Skip Intro is on | Seeks past a recognized opening without OK. | Account |
| SET-PLAY-50 | Recap | Skip recap segments automatically. | **Off**, On | Player · `auto_skip_segment_types`, `recap` | Enabled only when internal playback can be chosen and Skip Intro is on | Seeks past a recognized recap without OK. | Account |
| SET-PLAY-51 | Outro / Ending | Skip outros and anime endings automatically. | **Off**, On | Player · `auto_skip_segment_types`, `outro` | Enabled only when internal playback can be chosen and Skip Intro is on | Seeks past a recognized outro without OK. | Account |
| SET-PLAY-52 | End Credits | Skip movie credits automatically, keeping post-credits scenes. | **Off**, On | Player · `auto_skip_segment_types`, `movie-credits` | Enabled only when internal playback can be chosen and Skip Intro is on | Seeks past the marked movie credit interval without discarding a following scene. | Account |

**Code.** `ui/screens/settings/PlaybackPlayerSettings.kt` → `PlaybackSkipSegmentsSection`, `AutoSkipToggle`; `data/local/PlayerSettingsDataStore.kt` → `AutoSkipSegmentType.fromSkipIntervalType`; `ui/screens/player/PlayerRuntimeControllerObservers.kt`, `openings/OpeningSound.kt`.

## Player Interface

Overlays, clock and details shown during playback. See [Modern Interface: Full-screen player](../../../modern-interface/player.md) for the player overlay layout.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-53 | Loading Overlay | Show loading screen until first video frame appears. | Off, **On** | Player · `loading_overlay_enabled` | Disabled for External | Covers the opening player until video begins. | Account |
| SET-PLAY-54 | Show loading status | Display step-by-step progress while the player is initializing. | Off, **On** | Player · `show_player_loading_status` | Always enabled | Shows initialization status text. | Account |
| SET-PLAY-55 | Pause Overlay | Show details overlay after 5 seconds while paused. | Off, **On** | Player · `pause_overlay_enabled` | Disabled for External | Shows program details after the player stays paused for 5 seconds. | Account |
| SET-PLAY-56 | OSD Clock | Show current time and end time while controls are visible. | Off, **On** | Player · `osd_clock_enabled` | Disabled for External | Shows the wall clock and estimated finish time over the video. | Account |
| SET-PLAY-57 | Content Warnings | Show parental guidance overlay when playback starts. | Off, **On** | Player · `parental_guide_enabled` | Disabled for External | Draws parental guidance at playback start. | Account |
| SET-PLAY-58 | Show Chapters | Read the chapters of MKV files to mark them on the progress bar and skip between them. | **Off**, On | Player · `exo_chapters_enabled` | Disabled for External | Shows chapter marks and chapter navigation; turning this off does not suppress chapter-based skip detection. | Account |
| SET-PLAY-59 | Show Chapter Title | Show the name of the current chapter above the progress bar. | Off, **On** | Player · `chapter_title_enabled` | Enabled only when internal playback can be chosen and Show Chapters is on | Adds the current chapter name above the timeline. | This device only |

**Code.** `ui/screens/settings/PlaybackPlayerSettings.kt` → `PlaybackPlayerInterfaceSection`; `data/local/PlayerSettingsDataStore.kt`; `ui/screens/player/PlayerRuntimeController.kt`, `PlayerRuntimeControllerObservers.kt`.

## Audio

Languages, decoding and audio output. The first note says: “Audio passthrough (TrueHD, DTS, AC-3, etc.) is automatic. When connected to a compatible AV receiver or soundbar via HDMI, lossless audio is sent as-is without decoding.” Controls are disabled for External. ExoPlayer controls also appear for Auto. **Advanced Audio** begins with “These settings may cause issues on some devices. Change only if you know what you're doing.”

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-60 | Preferred Audio Language | — | Default (media file), **Device language**, Original language, then languages below | Player · `preferred_audio_language` | Internal playback can be chosen | Selects the preferred track, using the file flag, device locale, metadata original language or specified language. | Account |
| SET-PLAY-61 | Secondary Preferred Language | — | **None** (“Not set” on the row), Original language, then languages below | Player · `secondary_preferred_audio_language` | Internal playback can be chosen | Tries the second language if the first cannot be matched. | Account |
| SET-PLAY-62 | Skip Silence | Skip silent portions of audio during playback | **Off**, On | Player · `skip_silence` | ExoPlayer or Auto | Skips silent audio portions on ExoPlayer. | Account |
| SET-PLAY-63 | Night Mode | Lifts dialogue and quiet sounds, so you can keep the volume low | **Off**, Light, Medium, Strong | Player · `night_mode` | ExoPlayer or Auto | Lifts quiet decoded audio while leaving passthrough alone. | This device only |
| SET-PLAY-64 | Remember audio delay per device | Save and restore the in-player audio delay for the current audio output route | Off, **On** | Player · `remember_audio_delay_per_device` | Internal playback can be chosen | Restores a delay saved for the active physical audio route. | This device only |
| SET-PLAY-65 | Decoder Priority | — | Device decoders only, **Prefer device decoders**, Prefer app decoders (FFmpeg) | Player · `decoder_priority` | ExoPlayer or Auto | Changes whether the built-in decoder or FFmpeg takes precedence. | This device only |
| SET-PLAY-66 | Enable downmix | Uses the FFmpeg downmix path. Requires Prefer app decoders (FFmpeg). When disabled, audio follows the previous Android/device path. | **Off**, On | Player · `downmix_enabled` | ExoPlayer or Auto; enabled only for Prefer app decoders (FFmpeg) | Mixes audio into the selected speaker layout in FFmpeg. | This device only |
| SET-PLAY-67 | Number of channels | — | 2.0, 2.1, 3.0, 3.1, 4.0, 4.1, 5.0, 5.1, 7.0, **7.1** | Player · `audio_output_channels` | Effective downmix on | Defines the downmix speaker layout, including a separate subwoofer for `.1` choices. | This device only |
| SET-PLAY-68 | Maintain original audio on downmix | When disabled, downmix normalization can reduce overall volume. | Off, **On** | Player · `maintain_original_audio_on_downmix` | Effective downmix on | Avoids normalization that reduces the original level. | This device only |
| SET-PLAY-69 | LFE level on downmix | Mixes the subwoofer (LFE) channel into the other speakers instead of dropping it. Only for layouts without LFE, such as 2.0. | **Off**, 50%, 100% | Player · `downmix_lfe_level` | Effective downmix on; disabled for `.1` layouts | Folds that percentage of the original LFE into other speakers when the output has no LFE. | This device only |
| SET-PLAY-70 | Tunneled Playback | Hardware-level audio/video sync. May improve playback on some Android TV devices | **Off**, On | Player · `tunneling_enabled` | ExoPlayer or Auto; disabled with Prefer app decoders (FFmpeg) | Routes sync through hardware and forces libass to Overlay. | This device only |
| SET-PLAY-71 | Force AC-3 Transcoding (Optical/SPDIF) | Transcodes multichannel formats (TrueHD, DTS, AAC, etc.) to Dolby Digital 5.1 in real-time for Optical/SPDIF connections. | **Off**, On | Player · `force_optical_passthrough` | ExoPlayer or Auto; disabled with Device decoders only | Sends Dolby Digital 5.1 instead of the original multichannel codec for optical output. | This device only |

**Preferred Audio Language**: single-choice dialog 400 dp wide, 320 dp list cap. The first three entries are in the order above; Original language adds “Requires TMDB enrichment to be enabled”. Language rows are sorted by their localized name with uppercase code at the right. **Secondary Preferred Language** prepends None and Original language. **Night Mode** picker text: “Lifts dialogue and quiet sounds; loud scenes stay as they were mixed. Works on audio decoded by the app. Dolby and DTS sent to a receiver or soundbar as passthrough are left as they are.” Light: “Gentle lift, up to +6 dB”; Medium: “Dialogue clearly lifted, up to +10 dB”; Strong: “Up to +15 dB, for late-night viewing at low volume”. **Decoder Priority**: “Controls whether hardware or software (FFmpeg) decoders are used for audio and video”. Device decoders only: “Only use built-in hardware decoders. Most compatible but may not support all formats.” Prefer device decoders: “Use hardware decoders when available, fall back to FFmpeg. Recommended for most devices.” Prefer app decoders (FFmpeg): “Use FFmpeg decoders when available. Better format support but higher CPU usage.” **Number of channels**: “Sets the speaker layout used for FFmpeg downmix.” **LFE level on downmix**: “Used when the downmix layout has no LFE channel. Applies from the next playback.” Each picker selects on OK and closes; Back cancels.

**Languages** for both Audio and Subtitles (localized names, English order): Afrikaans, Albanian, Amharic, Arabic, Armenian, Azerbaijani, Basque, Belarusian, Bengali, Bosnian, Bulgarian, Burmese, Catalan, Chinese, Chinese (Simplified), Chinese (Traditional), Croatian, Czech, Danish, Dutch, English, Estonian, Filipino, Finnish, French, Galician, Georgian, German, Greek, Gujarati, Hebrew, Hindi, Hungarian, Icelandic, Indonesian, Irish, Italian, Japanese, Kannada, Kazakh, Khmer, Korean, Lao, Latvian, Lithuanian, Macedonian, Malay, Malayalam, Maltese, Marathi, Mongolian, Nepali, Norwegian, Punjabi, Persian, Polish, Portuguese (Brazil), Portuguese (Portugal), Romanian, Russian, Serbian, Sinhala, Slovak, Slovenian, Spanish, Spanish (Latin America), Swahili, Swedish, Tamil, Telugu, Thai, Turkish, Ukrainian, Urdu, Uzbek, Vietnamese, Welsh, Zulu.

**Code.** `ui/screens/settings/PlaybackAudioSettings.kt` → `PlaybackAudioSection`, `AudioSettingsDialogs`, `DecoderPriorityDialog`; `data/local/PlayerSettingsDataStore.kt` → `effectiveDownmixEnabled`, `effectiveTunnelingEnabled`; audio runtime under `ui/screens/player/`.

## Subtitles

Language, style, and render mode. **Languages** comes first, then **Style**, then **Advanced Subtitle Rendering**. External disables normal subtitle controls; forwarding subtitles to the external player re-enables the two language rows.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SUBS-01 | Preferred Language | — | None, **System default**, then the Audio language list | Player · `subtitle_preferred_language` | Internal playback or external forwarding | Picks the preferred subtitle language or chooses no preferred subtitles. | Account |
| SET-SUBS-02 | Secondary Preferred Language | — | **None** (“Not set” on row), then the Audio language list | Player · `subtitle_secondary_language` | Internal playback or external forwarding | Adds a fallback subtitle language. | Account |
| SET-SUBS-03 | Auto Sync Subtitles | Match the selected add-on subtitle to the timing of the subtitles embedded in the video. | Off, **On** | `nuvio_tv_autosync` · `automatic_subtitle_sync_enabled` | Internal playback | Calculates a timing correction against embedded subtitles. | Live TV setup sync / Drive backup |
| SET-SUBS-04 | Auto Sync Tolerance | Keep the original timing when the correction needed is this small or smaller. | Off (0 ms), 100 ms, 200 ms, **300 ms**, 400 ms, 500 ms | `nuvio_tv_autosync` · `automatic_subtitle_sync_tolerance_ms` | Auto Sync on; enabled for internal playback | Ignores corrections no larger than the selected number of milliseconds. | Live TV setup sync / Drive backup |
| SET-SUBS-05 | Sync subtitles to audio | Aligns subtitles with the dialogue when Auto Sync can't find a reliable match. | **Off**, On | `nuvio_audio_sync_settings` · `audio_sync_fallback_enabled` | Enabled for internal playback with Auto Sync on | Uses dialogue as a fallback timing reference. | Live TV setup sync / Drive backup |
| SET-SUBS-06 | English speech model (74 MB) | Optional. Recognizes English speech and matches it with external English subtitles, for faster and more accurate sync. Uses more CPU and memory. | **Download**, Delete | Local speech-model file | Auto Sync and audio fallback on; disabled when unsupported, downloading or External | Adds or removes the optional English recognizer without turning off speech detection. | This device only |
| SET-SUBS-07 | Audio sampling | Listens to dialogue ahead of playback, so the sync is found sooner. | Off, **Low**, High | `nuvio_audio_sync_settings` · `audio_sync_sampling_mode` | Auto Sync and audio fallback on; enabled for internal playback | Determines how aggressively the sync logic fetches and inspects upcoming audio. | Live TV setup sync / Drive backup |
| SET-SUBS-08 | Use Forced Subtitles | Prefer forced subtitles when audio matches subtitle language; if unavailable, select nothing | Off, **On** | Player · `subtitle_use_forced_subtitles` | Internal playback | Avoids automatically enabling full subtitles over dialogue in the matching language. | Account |
| SET-SUBS-09 | Show Only Preferred Languages | Hide all other subtitles languages from selection list | **Off**, On | Player · `subtitle_show_only_preferred_languages` | Internal playback and at least one preferred language; otherwise “Choose a preferred or secondary subtitle language first” | Filters the track list to the two preferred languages. | Account |
| SET-SUBS-10 | Strip SDH subtitles | Hide sound descriptions and speaker labels from text subtitles | **Off**, On | Player · `subtitle_strip_sdh` | Internal playback | Removes speaker labels and sound descriptions from the text. | Account |
| SET-SUBS-11 | Subtitle Appearance | Font, colors, background and shadow | Open editor | — | Internal playback | Opens the text subtitle editor below. | — |
| SET-SUBS-12 | Separate HDR / Dolby Vision style | Use a different text color and a dimmer brightness for subtitles on HDR and Dolby Vision video | **Off**, On | Player · `subtitle_hdr_style_enabled` | Internal playback | Switches to HDR color and brightness on HDR and Dolby Vision videos only. | Account |
| SET-SUBS-13 | HDR Text Color | — | **White**, light gray, yellow, cyan, green, magenta, salmon, orange, light green (unlabelled swatches) | Player · `subtitle_hdr_text_color` | HDR style on; enabled for internal playback | Replaces the text color on HDR / Dolby Vision. | Account |
| SET-SUBS-14 | HDR Brightness | — | 0–100, step 5; **40** | Player · `subtitle_hdr_brightness` | HDR style on; enabled for internal playback | Scales RGB to 30–100% brightness linearly, keeping alpha unchanged. | Account |
| SET-SUBS-15 | Dim player controls on HDR | Apply the HDR brightness to the player controls and menus shown over HDR and Dolby Vision video | **Off**, On | Player · `subtitle_hdr_dim_player_controls` | HDR style on; enabled for internal playback | Applies the same brightness factor to the player overlay. | Account |
| SET-SUBS-16 | Use libass for ASS/SSA subtitles | Advanced ASS/SSA rendering (styles, positioning, animations) | Off, **On** | Player · `use_libass` | Internal playback | Enables the libass path for styled subtitles. | This device only |
| SET-SUBS-17 | ASS Render Mode | How ASS/SSA subtitles are drawn onto the video | **Overlay**, Video Effect | Player · `libass_render_mode` | Libass on; locked to Overlay with effective tunneling | Chooses a separate surface or writes the subtitles onto each video frame. | Account |
| SET-SUBS-18 | Subtitle Render Resolution | Lower resolution improves performance on heavy typesetting at the cost of sharpness | **1:1**, ¾, ½, ⅓, ¼ | Player · `libass_render_scale` | Libass on | Shrinks the ASS drawing surface before upscaling it. | Account |

The language dialogs list the special entries first, then the languages. OK applies the selected language or swatch and Back dismisses. **Audio sampling** is 460 dp wide, with a 420 dp maximum list. Off: “Listens only to what is playing, so syncing takes longer. Doesn't work with the mpv player.” Low: “Listens ahead to a few dialogue scenes over one extra connection, up to 75 MB per title. Also used instead of High on metered networks.” High: “Fastest sync. Listens ahead to more scenes over several connections, usually up to 150 MB per title, and uses more CPU. Some servers limit how many connections they allow.” The model row reports “Downloading… N%”, “Downloaded. If playback struggles, delete it to sync with speech detection only.”, or “Download failed. Select to retry. Speech detection still works.” **ASS Render Mode**: Overlay — “Renders subtitles on a separate surface layer. Preserves HDR output. Subtitle timing may not be perfectly accurate on some devices.” Video Effect — “Draws subtitles directly onto each video frame. Frame-accurate timing on all hardware. HDR content is tone-mapped to SDR.” While tunneled, the row reads “Tunneled playback bypasses the video effects pipeline. Overlay is used automatically.”

### Subtitle Appearance

900 dp dialog: “Applies to text subtitles. Styled ASS and image subtitles keep their original appearance.” Scrollable control column at left, **Preview** at right, reading “Every story begins with a little curiosity.” Focus starts on Font. OK commits switches and swatches, Left/Right changes a focused slider, Up/Down switches lines, and Back closes (edits already persisted). No Save button.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SUBS-19 | Font | “Font unavailable on this device. Using the default font.” if the saved font is missing | **Default**, Serif, Monospace, installed fonts, Import from Phone | Player · `subtitle_font_id` | Always | Chooses the font for plain text subtitles. | Account (font choice only) |
| SET-SUBS-20 | Size | — | 50–200%, step 10; **100%** | Player · `subtitle_size` | Always | Scales the subtitle text. | Account |
| SET-SUBS-21 | Bold | Use bold font weight for subtitles | **Off**, On | Player · `subtitle_bold` | Always | Makes plain subtitle text bold. | Account |
| SET-SUBS-22 | Text Color | — | **White**, light gray, yellow, cyan, green, magenta, salmon, orange, light green | Player · `subtitle_text_color` | Always | Replaces RGB, preserving text opacity. | Account |
| SET-SUBS-23 | Text Opacity | — | 0–100%, step 5; **100%** | Player · alpha of `subtitle_text_color` | Always | Adjusts the opacity of subtitle text. | Account |
| SET-SUBS-24 | Background Color | — | **Transparent until chosen**; black, charcoal, white, gold, dark blue | Player · `subtitle_background_color` | Always | Sets the background RGB; first selection from transparent sets opacity to 75%. | Account |
| SET-SUBS-25 | Background Opacity | — | 0–100%, step 5; **0%** | Player · alpha of `subtitle_background_color` | Always | Adjusts the opacity of the background. | Account |
| SET-SUBS-26 | Corner Roundness | — | 0–24 radius units, step 2; **0** | Player · `subtitle_background_radius` | Always | Rounds the subtitle background corners. | Account |
| SET-SUBS-27 | Outline | Add outline around subtitle text for better visibility | Off, **On** | Player · `subtitle_outline_enabled` | Always | Draws an edge around the letters. | Account |
| SET-SUBS-28 | Outline Color | — | **Black**, very dark gray, dark gray, white | Player · `subtitle_outline_color` | Outline on | Changes the edge color. | Account |
| SET-SUBS-29 | Outline Width | — | 1–5 width units, step 1; **2** | Player · `subtitle_outline_width` | Outline on | Changes outline thickness. | Account |
| SET-SUBS-30 | Drop Shadow | Separate the text from bright scenes | **Off**, On | Player · `subtitle_shadow_enabled` | Always | Draws a shadow behind the subtitle text. | Account |
| SET-SUBS-31 | Shadow Opacity | — | 0–100%, step 5; **75%** | Player · `subtitle_shadow_opacity` | Drop Shadow on | Changes the shadow opacity. | Account |
| SET-SUBS-32 | Shadow Size | — | 1–8 size units, step 1; **2** | Player · `subtitle_shadow_size` | Drop Shadow on | Changes the shadow extent. | Account |
| SET-SUBS-33 | Vertical Offset | — | −20–50%, step 1; **5%** from bottom | Player · `subtitle_vertical_offset` | Always | Moves the subtitles vertically. | Account |
| SET-SUBS-34 | Reset Appearance | — | Reset | Player · plain text appearance keys above | Always | Writes the appearance reset values immediately, including 120% size; first launch without a saved size is 100%. Does not change the language or remove imported files. | Account |
#### Font

The **Font** picker says “Add a .ttf or .otf font up to 10 MB. Imported fonts stay on this TV.” The current font gets the check mark and focus. If it is missing, focus starts at Default and the picker says “Font unavailable on this device. Using the default font.” Up/Down moves through built-in fonts, imported fonts in import order, then Import from Phone. Right from an imported font moves to its remove icon; Left returns to the name. OK on a name saves and closes the picker. Back closes the picker without changing the selection.

| ID | Control | Shown when | OK action |
|---|---|---|---|
| SET-SUBS-37 | **Default** | First in Font | Saves the built-in default font. |
| SET-SUBS-38 | Serif | Second in Font | Saves the system serif font. |
| SET-SUBS-39 | Monospace | Third in Font | Saves the system monospace font. |
| SET-SUBS-40 | [Imported font name] | One per local imported font | Saves its identifier, not the actual font file, for this profile. |
| SET-SUBS-35 | Remove [font name] | Trash icon at the right of each imported name | Deletes that file without confirmation. If selected, the saved font is reset to Default. |
| SET-SUBS-36 | Import from Phone | Last in Font | Opens the local upload QR overlay. |
| SET-SUBS-41 | Close | Import overlay | Closes the overlay and stops the importer; Back does the same. |

The overlay says “Scan with your phone to add a .ttf or .otf font” or, without a local network address, “Connect to Wi-Fi or Ethernet to use this feature”. If the temporary listener cannot start, it says “Could not start server. All ports in use.” The browser page is **Subtitle Fonts**: “Choose a .ttf or .otf file to use it for subtitles on your TV.” **Choose Font File** opens the file chooser and submits the chosen file; it says “Uploading…” then “Added to your TV”. Invalid files give “Could not import this font. Choose a valid .ttf or .otf file under 10 MB.” A transport failure says “Connection error”. The actual file limit is 10 MiB; only a parseable `.ttf` or `.otf` is accepted. Identical file contents reuse the existing font and ID. Success immediately selects the imported font and closes the QR overlay after one second. Import and removal are local; if the font choice comes from account sync without the file, import the same file to restore it. See `SubtitleFontsViewModel.kt`, `core/player/SubtitleFonts.kt`, `core/server/SubtitleFontUploadServer.kt`.

**Code.** `ui/screens/settings/PlaybackSubtitleSettings.kt` → `PlaybackSubtitlesSection`, `SubtitleSettingsDialogs`; `SubtitleAppearanceEditor.kt` → `SubtitleAppearanceDialog`, `SubtitleAppearanceControls`; `SubtitleFontPicker.kt` → `SubtitleFontPickerDialog`; `AutoSyncSettingsItems.kt`, `AudioSyncSettingsItems.kt`; `data/local/PlayerSettingsDataStore.kt` → `SubtitleStyleSettings.forVideo`, `playerControlsBrightness`; `ui/screens/player/SubtitleColorPresets.kt`, `autosync/AutoSyncPreferences.kt`, `audiosync/AudioSyncSettings.kt`; `livetv/sync/PlaybackSettingsBackup.kt`.

## Video

Frame rate matching, Dolby Vision and HDR. For External the controls are disabled. **Auto Frame Rate & Resolution** comes first, then **Dolby Vision & HDR** for ExoPlayer or Auto, then **MPV Decoding** for Libmpv or Auto.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-72 | Frame Rate Matching | — | **Off**, On start, On start/stop | Player · `frame_rate_matching_mode` (legacy `frame_rate_matching`) | Internal playback can be chosen | Requests a matching display refresh rate at start, optionally restoring the original at stop. | This device only |
| SET-PLAY-73 | Resolution matching | Allow display mode changes to match video resolution. | **Off**, On | Player · `resolution_matching_enabled` | Internal playback can be chosen | Lets the player request the video resolution in addition to its refresh rate; a single-resolution screen shows “Display reports only one resolution; matching may have no effect.” | This device only |
| SET-PLAY-74 | Dolby Vision Handling | — | **Auto (recommended)**, HDR10 base layer, Convert to DV8.1, Always Strip DV, Off (native) | Player · `dv7_handling_mode` (legacy `map_dv7_to_hevc`) | ExoPlayer or Auto | Selects conversion, discarding Dolby Vision metadata or retaining the original signal. | This device only |
| SET-PLAY-75 | Preserve DV mapping (DV7 to DV8.1) | Keeps original creator-intended tone-mapping at the cost of slightly more processing per frame. | **Off**, On | Player · `experimental_dv7_to_dv81_preserve_mapping_enabled` | Enabled only with Convert to DV8.1 | Retains source tone mapping during DV7 conversion. | This device only |
| SET-PLAY-76 | Convert DV5 to DV8.1 | Signal Profile 5 streams as Profile 8.1 for HDR10-compatible output. Helps on devices that do not have a native DV5 decoder. | **Off**, On | Player · `experimental_dv5_to_dv81_enabled` | Enabled only with Convert to DV8.1 | Applies the DV8.1 output path to Profile 5 as well. | This device only |
| SET-PLAY-77 | Ignore Dolby Vision Letterbox Metadata (L5) | Zeroes out Dolby Vision L5 active-area offsets during playback. Fixes darker or translucent bands along letterbox edges on files with broken L5 metadata. | **Off**, On | `zero_dovi_level5` · DeviceLocalPlayerPreferences | ExoPlayer or Auto | Removes DV active-area offsets before display. | This device only |
| SET-PLAY-78 | Strip HDR10+ Metadata | Remove HDR10+ dynamic metadata from streams. When Convert to DV8.1 is also enabled, stripping runs after conversion. | **Off**, On | Player · `strip_hdr10plus_sei` | ExoPlayer or Auto | Removes HDR10+ metadata without removing the underlying video. | This device only |
| SET-PLAY-79 | True black bars | Leave the bars around the picture unpainted so HDR stays true black. Keep this off if a bright line appears on the bars. | **Off**, On | `transparent_letterbox` · DeviceLocalPlayerPreferences | ExoPlayer or Auto | Stops the player painting the letterbox area. | This device only |
| SET-PLAY-80 | Hardware Decoding (MPV-only) | — | Auto (auto-safe), Hardware (copy) (mediacodec-copy), **Hardware (direct) (mediacodec)**, Disabled (no), Legacy (direct → copy) | Player · `mpv_hardware_decode_mode` | Libmpv or Auto | Chooses how MPV acquires a decoder and whether decoded video is copied back to software memory. | This device only |
| SET-PLAY-81 | Hi10P G-NEXT SW fallback (MPV-only) | Use G-NEXT software decoding when stream details identify H.264 Hi10P. Off by default; enable only if Hi10P playback freezes or fails. | **Off**, On | Player · `mpv_hi10p_gnext_software_fallback_enabled` | Libmpv or Auto | Switches identified 10-bit H.264 to G-NEXT software decoding. | Account |

**Frame Rate Matching** choices: Off — “Don't change display refresh rate.” On start — “Switch when playback starts.” On start/stop — “Switch on start and restore on stop.” On displays reporting only one supported mode, **Some settings may not work** accompanies the relevant options:

| ID | Shown when | Body | Button and action |
|---|---|---|---|
| SET-PLAY-82 | Only refresh rate switching is unsupported and enabled | Auto Frame Rate is enabled but your display reports only one refresh rate. Switching may have no effect, and it is recommended to disable. | **Disable AFR** turns frame rate matching off. |
| SET-PLAY-83 | Only resolution switching is unsupported and enabled | Resolution matching is enabled but your display reports only one resolution. Matching may have no effect, and it is recommended to disable. | **Disable resolution matching** turns it off. |
| SET-PLAY-84 | Both are unsupported and enabled | Auto Frame Rate and resolution matching are both enabled, but your display reports only one refresh rate and one resolution. Neither may take effect, and it is recommended to disable both. | **Disable both** turns both settings off. |

**Dolby Vision Handling**: “Choose how DV streams are processed at playback time.” Auto (recommended) — “Detects your display and picks the best mode. If playback issues occur, try HDR10 base layer.” HDR10 base layer — “Ignore Dolby Vision enhancement data. Can help on devices that support HDR but struggle with DV Profile 7.” Convert to DV8.1 — “Convert DV7 to single-layer DV8.1. Requires Dolby Vision display.” Always Strip DV — “Removes the Dolby Vision RPU layer from all streams.” Off (native) — “Pass DV7 through unmodified. May glitch on hardware that does not support DV Profile 7.”

**Hardware Decoding (MPV-only)**: “Select how libmpv should use hardware decoders.” Auto (auto-safe) — “Safer automatic mode with fallback when some hardware decoders fail.” Hardware (copy) (mediacodec-copy) — “Uses hardware decoding with copy-back to software memory.” Hardware (direct) (mediacodec) — “Uses direct hardware decoding. Fastest path on compatible devices.” Disabled (no) — “Disables hardware decoding and uses software decoding only.” Legacy (direct → copy) — “Previous default behavior: try direct hardware first, then copy-back.” Both pickers cap the options at 360 dp in a 460 dp dialog. OK saves and closes; Back cancels.

**Code.** `ui/screens/settings/PlaybackVideoSettings.kt` → `PlaybackVideoSection`, `AfrCapabilityWarningCard`, `VideoSettingsDialogs`; `data/local/PlayerSettingsDataStore.kt`, `DeviceLocalPlayerPreferences.kt`; `ui/screens/player/PlayerRuntimeController.kt` and player engine helpers.

## Buffer & Network

How much content to keep in memory and how to fetch streams. Available for ExoPlayer and Auto. **Buffer** appears with custom buffers, followed by **Disk Cache**, then **Network**. Buffer starts with “These settings affect buffering behavior. Incorrect values may cause playback issues.”

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-85 | ExoPlayer Native Memory | Enable native off-heap allocator and scrubbing optimizations. | **Off**, On | Player · `nuvio_performance_mode_enabled` | Enabled from Android 8.0; otherwise “This feature is not supported by your device.” | Moves ExoPlayer buffering outside the Java heap and activates native seeking optimizations. | This device only |
| SET-PLAY-86 | Custom Playback Buffers | Override Media3's default buffering with the values below. When off, the player uses Media3's stock buffer durations and target size. | **Off**, On | Player · `buffer_engine_enabled` | Always in group | Enables the custom load-control settings. | This device only |
| SET-PLAY-87 | Min Buffer Duration | Minimum amount of media to buffer. The player will try to ensure at least this much content is always buffered ahead of the current playback position. | 5–120 seconds, step 5; native 5–1,200 seconds, step 10; **15 seconds** | Player · `min_buffer_ms` | Custom buffers on | Sets the target minimum ahead of the playhead. | This device only |
| SET-PLAY-88 | Max Buffer Duration | Maximum amount of media to buffer. Must be at least the minimum buffer duration. Higher values use more memory but provide smoother playback on unstable connections. | 5–120 seconds, step 5; native 5–1,200 seconds, step 10; **45 seconds** | Player · `max_buffer_ms` | Custom buffers on | Limits ahead buffering; cannot be saved below the minimum. | This device only |
| SET-PLAY-89 | Initial Buffer | How much content must be buffered before playback starts. Lower values start faster but may cause initial stuttering on slow connections. | 1–60 seconds, step 1; **5 seconds** | Player · `buffer_for_playback_ms` | Custom buffers on | Sets how much is needed before starting. | This device only |
| SET-PLAY-90 | Buffer After Rebuffer | How much content to buffer after playback stalls due to buffering. Higher values reduce repeated buffering interruptions. | 1–120 seconds, step 1; **3 seconds** | Player · `buffer_for_playback_after_rebuffer_ms` | Custom buffers on | Sets how much is needed before resuming after a stall. | This device only |
| SET-PLAY-91 | Back Buffer Duration | How much already-played content to keep in memory. Enables fast backward seeking without re-downloading. Set to 0 to disable and save memory. | 0–120 seconds, step 5; **0 seconds** | Player · `back_buffer_duration_ms` | Custom buffers on | Retains already-viewed video in memory for backwards seeking. | This device only |
| SET-PLAY-92 | Managed Memory Budget | Caps the buffer to a safe share of this device's memory. Turn off to set the Target Buffer Size yourself (advanced — large values can crash low-memory devices). | **Off**, On | Player · `buffer_budget_managed` | Custom buffers on | Lets the player cap its allocation based on device memory. | This device only |
| SET-PLAY-93 | Target Buffer Size | Maximum RAM used for ahead-buffering. The maximum is calculated from your device's available memory (Android's per-app heap limit), so higher-RAM devices unlock larger caps automatically. | 50 MB (or lower on a smaller cap) to device warning cap, step 25 MB; **50 MB**; large mode permits 2,048 MB | Player · `target_buffer_size_mb` | Custom buffers on; disabled under Managed Memory Budget | Allocates the selected ahead-buffer capacity, reserving room for parallel downloads. | This device only |
| SET-PLAY-94 | Allow Larger Target Buffer | Removes the device-memory cap on the Target Buffer Size slider, allowing values up to 2GB. May crash on devices with less than 2GB of RAM. | **Off**, On | Player · `allow_large_target_buffer` | Custom buffers on; disabled under Managed Memory Budget | Replaces the device cap with 2,048 MB. | This device only |
| SET-PLAY-95 | Reset to Default | — | Reset buffer controls | Player · custom buffer values | Custom buffers on | Restores default buffer durations and memory settings. | This device only |
| SET-PLAY-96 | VOD Disk Cache | Persist downloaded bytes to disk for the current stream. Extends instant seek-back beyond the in-memory back buffer and survives brief network drops. Only applies to progressive streams (no HLS/DASH). | **Off**, On | Player · `vod_cache_enabled` | Always in group | Writes progressive on-demand data to disk for reuse. | This device only |
| SET-PLAY-97 | Auto Size | When on, the cache is sized from free disk space. Turn off to pick a size manually. | Off, **On** | Player · `vod_cache_size_mode` | VOD Disk Cache on | Uses about 10% of available space rather than the manual setting. | This device only |
| SET-PLAY-98 | VOD Cache Size | Maximum disk usage for progressive VOD cache (LRU-evicted). | 100 MB to computed cap, step 50 MB; **500 MB** | Player · `vod_cache_size_mb` | Disk Cache on and Auto Size off | Caps disk usage; old data is evicted before newer data. | This device only |
| SET-PLAY-99 | Custom Network | Use multiple parallel connections to fetch progressive streams. When off, a single connection is used. | **Off**, On | Player · `parallel_network_enabled` | Always in group | Gates parallel progressive downloads. | This device only |
| SET-PLAY-100 | Parallel Connections | Use multiple connections in parallel for fetching streams. Activate when you experience buffering although your download speed is definitely more than sufficient. | **Off**, On | Player · `use_parallel_connections` | Custom Network on | Starts concurrent reads for progressive video instead of one connection. | This device only |
| SET-PLAY-101 | Connection Count | Number of parallel TCP connections. Higher values increase memory usage and throughput but with diminishing returns. | 2–4 connections (2–16 with Native Memory), step 1; **2** | Player · `parallel_connection_count` | Custom Network and Parallel Connections on | Sets the number of simultaneous network connections. | This device only |
| SET-PLAY-102 | Chunk Size | Size of each download chunk per connection. Larger chunks reduce overhead but use more memory. | 256 KB, 512 KB, 1 MB, 2 MB, 4 MB, 8 MB, **16 MB**, 24 MB, 32 MB, 48 MB, 64 MB, 96 MB, 128 MB; list truncated to memory cap | Player · `parallel_chunk_size_kb` | Custom Network and Parallel Connections on | Sets data read per download chunk; the cap protects the device or heap budget. | This device only |
| SET-PLAY-103 | Reset to Default | — | Reset network controls | Player · parallel network values | Custom Network on | Restores default connection and chunk settings. | This device only |

The max-buffer readout says “Ns (same as min)” at equality. With back buffer reserved, show “Reserves ~NMB on top of Target Buffer. Raising Max Buffer Duration shrinks this without losing back-buffer time.” Target shows “Managed by the device memory budget. Turn off Managed Memory Budget to set this.” when managed; above the safe cap it shows “Warning: above device safe limit (N MB). App may crash during playback.” and above the warning cap “Danger: Above warning limit (N MB). High crash risk.” Changes to memory-affecting settings can briefly show “Estimated memory usage: N / N MB” for 2.2 seconds.

Turning **VOD Disk Cache** on sets the in-memory Back Buffer Duration to zero. The manual disk maximum is free MB minus 1,024 MB if there is more than 1,024 MB free, otherwise 80% of free MB, clamped to 100–65,536 MB. When cache is on, the first note is “Range: [min]-[max] MB. Auto mode targets about 10% of free space. Manual mode keeps about 1024MB headroom.” With Auto Size off it appends “Free disk available: [size]. New cache cap applies after app restart when changing between modes/sizes.” A separate note says “On devices with built-in storage write activity is steady and can add wear over time.”

The buffer **Reset to Default** writes immediately. It resets min/max/initial/rebuffer to 15/45/5/3 seconds, disables Allow Larger Target Buffer and keyframe retention, and resets VOD Disk Cache off, Auto Size on, and the stored manual size to 500 MB. Without Native Memory it restores a 50 MB target, zero back buffer, and turns Managed Memory Budget on (unlike the first-run Off fallback). With Native Memory it applies a 175 MB target capped to the device's safe native allocation, a 15-second back buffer, and leaves Managed Memory Budget off. It does not turn Custom Playback Buffers off. The network **Reset to Default** turns Parallel Connections off, removes the stored connection count and legacy chunk size, restores the 16 MB chunk default and turns HTTP/2 off. It does not turn Custom Network off. Neither reset opens a confirmation.

**Code.** `ui/screens/settings/PlaybackBufferNetworkSettings.kt` → `PlaybackBufferNetworkSection`, `CustomBufferControls`, `DiskCacheControls`, `ParallelNetworkControls`, `PlaybackMemoryUsageCard`; `MemoryBudget.kt`; `PlaybackSettingsScreen.kt` → `PlaybackSettingsContent`; `data/local/PlayerSettingsDataStore.kt`; `ui/screens/player/NuvioExoPlayerPerformanceHelper.kt`.

## P2P Streaming

Allow peer-to-peer (torrent) streams. Both the profile and cache choices remain visible when P2P is off.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-104 | Enable P2P | — | **Off**, On after consent | `torrent` · `p2p_enabled`, `enable_upload` | Always | Allows peer-to-peer torrent streams. | Live TV setup sync / Drive backup |
| SET-PLAY-105 | Hide torrent stats | Hide buffer, seeds, peers and download speed during loading and playback | Off, **On** | `torrent` · `hide_torrent_stats` | Always | Removes torrent telemetry from the overlay. | Live TV setup sync / Drive backup |
| SET-PLAY-106 | Torrent profile | Current choice description | Soft, **Balanced**, Fast | `torrent` · `torrent_profile` | Always | Changes torrent peer connection aggressiveness. | Live TV setup sync / Drive backup |
| SET-PLAY-107 | Torrent cache size | Downloaded torrent data kept on this device for faster replays | Memory only, No persistent cache, **2 GB**, 5 GB, 10 GB | `torrent` · `cache_size` | Always | Keeps read data in RAM only, discards persistent cache, or caps persistent storage. | Live TV setup sync / Drive backup |
| SET-PLAY-108 | Clear torrent cache | Current cache state | Clear inactive torrent data | Local torrent cache | Disabled while connecting, streaming, or clearing | Deletes inactive cached torrent data. | This device only |

**P2P Streaming** consent says “This stream uses peer-to-peer (P2P) technology. By enabling P2P, you acknowledge and agree that:” then “• Your IP address will be visible to other peers in the network”, “• You are solely responsible for the content you access”, “• You confirm you have the legal right to stream this content in your jurisdiction”, “• Nuvio does not host, distribute, or control any P2P content”, “• Nuvio bears no liability for any legal consequences arising from your use of P2P streaming”, then “You use this feature entirely at your own risk. P2P can be disabled anytime in Settings.” **Cancel** or Back leaves P2P off; **Enable P2P** activates it. Turning it off needs no confirmation. **Torrent profile** shows Soft — “Uses fewer peer connections to reduce battery and network load”; Balanced — “Recommended balance of startup speed and connection stability”; Fast — “Uses more peer connections for difficult or high-bitrate torrents”. **Torrent cache size** lists the values above, plus “Torrent data stays in RAM and is never written to storage. Seeking back downloads it again.” under Memory only. Both pickers focus the selected option; Up/Down changes focus, OK saves and closes, and Back cancels. The consent dialog focuses Cancel first; Left/Right moves between its buttons. The clear row reads “N currently used”, “Usage is measured after P2P starts; select to clear cached torrent data”, “Clearing inactive torrent data…”, “Stop P2P playback before clearing the cache”, “Cleared N of inactive torrent data”, or “Could not clear the torrent cache”, in the applicable state. Clear runs immediately with no confirmation.

| ID | Control | In | OK action |
|---|---|---|---|
| SET-PLAY-117 | Cancel | P2P consent; first and initially focused | Dismisses without enabling; Back does the same. |
| SET-PLAY-118 | Enable P2P | P2P consent; second | Accepts and enables P2P. |
| SET-PLAY-119 | Soft | Torrent profile; first | Uses fewer peer connections. |
| SET-PLAY-120 | **Balanced** | Torrent profile; second | Uses the balanced connection profile. |
| SET-PLAY-121 | Fast | Torrent profile; third | Uses more peer connections. |
| SET-PLAY-122 | Memory only | Torrent cache size; first | Stores no torrent bytes on disk. |
| SET-PLAY-123 | No persistent cache | Torrent cache size; second | Does not keep torrent data for replay. |
| SET-PLAY-124 | **2 GB** | Torrent cache size; third | Sets the 2 GB persistent cache cap. |
| SET-PLAY-125 | 5 GB | Torrent cache size; fourth | Sets the 5 GB persistent cache cap. |
| SET-PLAY-126 | 10 GB | Torrent cache size; fifth | Sets the 10 GB persistent cache cap. |

**Code.** `ui/screens/settings/PlaybackP2pSettings.kt` → `PlaybackP2pSection`, `P2pSettingsDialogs`, `torrentCacheSummary`; `ui/components/P2pConsentDialog.kt`; `core/torrent/TorrentSettings.kt`, `TorrentStreamingService`; `livetv/sync/TvPreferenceSettingsSync.kt`.

## Essential Playback

“Simple playback, subtitle, audio, and P2P preferences.” The two cards are **Playback basics** and **Subtitles and audio**. Until preferences load the associated rows are disabled.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PLAY-109 | Stream selection | Choose manually or autoplay the first available stream. | **Manual**, First stream; Smart match or Best quality shown if already set in Advanced | Player · `stream_auto_play_mode` | Essential | OK swaps Manual to First stream or any non-Manual value to Manual; no picker. | Account |
| SET-PLAY-110 | Auto-play next episode | Continue to the next episode after a stream finishes. | **Off**, On | Player · `stream_auto_play_next_episode_enabled` | Essential | Continues episode playback automatically. | Account |
| SET-PLAY-111 | Post-play Recommendations | Show recommendations near the end of movies and series. | Off, **On** | Player · `post_play_recommendations_enabled` | Essential | Shows post-play recommendations. | Account |
| SET-PLAY-112 | P2P streams | Allow peer-to-peer stream sources. | **Off**, On after consent | `torrent` · `p2p_enabled`, `enable_upload` | Essential | Uses the same consent and torrent switch as Advanced. | Live TV setup sync / Drive backup |
| SET-PLAY-113 | Subtitle language | Preferred subtitle language. | None, **System default**, and the language list under Audio | Player · `subtitle_preferred_language` | Essential | Opens the language picker titled Subtitle language and applies the selected preferred language. | Account |
| SET-PLAY-114 | Use Forced Subtitles | Prefer forced subtitles when audio matches subtitle language; if unavailable, select nothing | Off, **On** | Player · `subtitle_use_forced_subtitles` | Essential | Prefers forced subtitles when the audio language matches. | Account |
| SET-PLAY-115 | Audio language | Preferred audio language. | Default (media file), **Device language**, Original language, and the language list under Audio | Player · `preferred_audio_language` | Essential | Opens the language picker titled Audio language and selects the preferred track language. | Account |
| SET-PLAY-116 | Decoder Priority | Controls whether hardware or software (FFmpeg) decoders are used for audio and video | Device decoders only, **Prefer device decoders**, Prefer app decoders (FFmpeg) | Player · `decoder_priority` | Essential | Opens the same decoder picker as Advanced. | This device only |

**Code.** `ui/screens/settings/EssentialPlaybackSettingsContent.kt` → `EssentialPlaybackSettingsContent`; `PlaybackSettingsSections.kt` → `PlaybackSettingsSections`, `PlaybackSectionContent`; `PlaybackSettingsModel.kt` → `visiblePlaybackSections`; `core/sync/ProfileSettingsSyncService.kt` → `shouldExcludePreferenceFromProfileSettingsSync`. Source paths begin at `app/src/main/java/com/nuvio/tv/`; English copy is from `app/src/main/res/values/`.

## Still to check

- SET-PLAY-01–18, 35–45 — add separate IDs for remaining picker options, and verify preload, fallback and post-play state copy.
- SET-PLAY-60–94 — check audio and video runtime decisions, slider steps on native-memory devices, and focus return.
- SET-SUBS-01–41 — separate language, palette and ASS options and verify dialog focus and layout. SET-SUBS-10 and 20 now report stored first-run defaults; appearance reset intentionally uses 120%.
- SET-PLAY-104–126 — verify all cache action states and their exact dialog copy. Screenshot slot: `tv-settings-playback.jpg`.
