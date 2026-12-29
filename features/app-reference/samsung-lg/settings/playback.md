# Playback settings — Samsung and LG

Source `7314b70d` (1.12.0). Stream selection, Up Next, skipping, interface and most subtitle settings are there. All Android engine, decoder, video, audio processing and buffer settings are gone, except three webOS buffer settings on LG. There is no Best quality auto-selection, and the default subtitle language is English rather than System default.

## Player

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-01 | Not applicable | No player choice: external Android player apps do not exist on these TVs. |  |
| SET-PLAY-02 | Not applicable | ExoPlayer and libmpv are Android engines; the app picks the TV's playback engine itself. |  |
| SET-PLAY-03 | Not applicable | No ExoPlayer/libmpv pair to switch between. |  |
| SET-PLAY-04 | Missing | No release-in-background setting. |  |
| SET-PLAY-05, SET-PLAY-06 | Not applicable | Only for external Android players. |  |

## Stream Selection

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-07 | Different | Manual (default), Auto-play first source, Auto-play regex match. No Best quality; the picker shows no option descriptions. | `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js` (`labelForOptionId`), `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-08 | Same | Shown for regex mode, same empty text. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-09 | Same | Off by default, shown for non-manual modes. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-10 | Same | 1 to 10, default 3. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-11 | Same | 5 to 45 s in steps of 5, default 15. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-12 | Different | Same three scopes and default, but the picker shows no descriptions. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-13 | Different | Row reads All installed addons or N selected, but the picker has no All installed addons row (clear it by unchecking each) and no No items available text. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-14 | Different | Shown only where plugins are supported; same missing All row. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-15 | Same | Instant, 1 to 10, 15, 20, 25, 30 seconds, Unlimited; default 3. | `js/data/local/playerSettingsStore.js` (`normalizeStreamAutoPlayTimeout`) |
| SET-PLAY-16 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-17 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-18 | Different | Same durations and default, written 1h, 12h, 1d, 7d. | `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js` (`formatReuseCacheDuration`) |
| SET-PLAY-19, SET-PLAY-20, SET-PLAY-21, SET-PLAY-22, SET-PLAY-23, SET-PLAY-24, SET-PLAY-25, SET-PLAY-26, SET-PLAY-27, SET-PLAY-28, SET-PLAY-29, SET-PLAY-30, SET-PLAY-31 | Same | Same thirteen presets and patterns. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-32, SET-PLAY-33, SET-PLAY-34 | Same | Cancel, None and Save, including Invalid regex pattern. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |

## Up Next

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-35 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-36 | Same | On by default; shown when autoplay is on and selection is Manual. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-37 | Different | Percentage (default) or Minutes before end, without the descriptions under each choice. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-38 | Same | 97 to 100% in 0.5 steps, default 99%. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-39 | Same | 0 to 3.5 minutes, default 2. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-40 | Different | Off by default, but hidden (not dimmed with an explanation) while Auto-play Next Episode is off. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-41 | Same | 2 to 6, default 3. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |
| SET-PLAY-42 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-43 | Same | Off by default, shown when Prefer Binge Group is on. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-44 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-45 | Same | 80 to 100%, default 96%. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` (`registerPlaybackActionsPart01`) |

## Skip Segments

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-46 | Same | Skip Intro, on by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| SET-PLAY-47 | Missing | No recognition of openings by sound. |  |
| SET-PLAY-48 | Missing | No sharing of found openings. |  |
| SET-PLAY-49, SET-PLAY-50, SET-PLAY-51, SET-PLAY-52 | Same | Intro, Recap, Outro and End Credits toggles, off by default, dimmed when Skip Intro is off. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |

## Player Interface

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-53 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-03-interface.js` (`renderPlaybackInterfaceBody`) |
| SET-PLAY-54 | Same | Show loading status, on by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-03-interface.js` (`renderPlaybackInterfaceBody`) |
| SET-PLAY-55 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-03-interface.js` (`renderPlaybackInterfaceBody`) |
| SET-PLAY-56 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-03-interface.js` (`renderPlaybackInterfaceBody`) |
| SET-PLAY-57 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-03-interface.js` (`renderPlaybackInterfaceBody`) |
| SET-PLAY-58 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-03-interface.js` (`renderPlaybackInterfaceBody`) |
| SET-PLAY-59 | Same | On by default, dimmed unless Show Chapters is on. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-03-interface.js` (`renderPlaybackInterfaceBody`) |

## Audio

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-60 | Different | Choices are System (default), Original language, None, then languages. There is no Default (media file), and no TMDB note on Original language. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-02-audio.js` (`renderPlaybackAudioBody`), `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js` (`labelForOptionId`) |
| SET-PLAY-61 | Different | Same choices, but the row reads None rather than Not set. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-02-audio.js` (`renderPlaybackAudioBody`) |
| SET-PLAY-62 | Missing | No Skip Silence. |  |
| SET-PLAY-63 | Missing | No Night Mode. |  |
| SET-PLAY-64 | Missing | No audio delay to remember. |  |
| SET-PLAY-65, SET-PLAY-66, SET-PLAY-67, SET-PLAY-68, SET-PLAY-69, SET-PLAY-70, SET-PLAY-71 | Not applicable | Android decoder, FFmpeg downmix, tunneling and optical transcoding options; the TV's own player decodes and outputs audio. |  |

## Subtitles

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SUBS-01 | Different | None or a language; default English. No System default choice. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`), `js/data/local/playerSettingsStore.js` (`normalizeSelectableSubtitleLanguageCode`) |
| SET-SUBS-02 | Different | None (default) or a language; the row reads None rather than Not set. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-03 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-04 | Same | Off to 500 ms, default 300 ms, shown when Auto Sync is on. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-05 | Same | Off by default, dimmed without Auto Sync. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-06 | Missing | No English speech model download. |  |
| SET-SUBS-07 | Same | Off, Low (default), High with the same descriptions. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-08 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-09 | Same | Off by default; dimmed with the same hint when no language is chosen. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-10 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-11 | Same | Opens an editor with a live preview; each value row opens a list instead of a slider. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-12 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-13 | Different | Six named colors (White, Silver, Gold, Cyan, Red, Green) instead of nine swatches. | `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js` (`labelForOptionId`) |
| SET-SUBS-14 | Same | 0 to 100 in steps of 5, default 40. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-15 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-04-subtitles.js` (`renderPlaybackSubtitleBody`) |
| SET-SUBS-16 | Missing | No libass switch. |  |
| SET-SUBS-17 | Missing | No ASS render mode. |  |
| SET-SUBS-18 | Missing | No subtitle render resolution. |  |

### Subtitle Appearance

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SUBS-19 | Different | Default, Serif, Monospace, imported fonts and Import from Phone; no Font unavailable on this device message when a saved font is missing. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-20 | Same | 50 to 200%, step 10, default 100%. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-21 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-22 | Same | Same nine colors; the list also prints each color code. | `js/ui/screens/settings/subtitleAppearanceEditor.js` (`buildSubtitleAppearancePreviewHtml`), `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-23 | Same | 0 to 100%, step 5, default 100%. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-24 | Same | Transparent until chosen; same five colors, first pick sets 75%. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-25 | Same | 0 to 100%, step 5, default 0%. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-26 | Same | 0 to 24, step 2, default 0; does nothing while the background is transparent. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-27 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-28 | Same | Black (default), very dark gray, dark gray, white; shown when Outline is on. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-29 | Same | 1 to 5, default 2. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-30 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-31 | Same | 0 to 100%, step 5, default 75%. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-32 | Same | 1 to 8, default 2. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-33 | Same | -20 to 50%, step 1, default 5%. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-34 | Different | Reset Appearance sets size back to 100%, not 120%. | `js/ui/screens/settings/subtitleAppearanceEditor.js` (`subtitleAppearanceResetValues`) |

#### Font

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SUBS-37, SET-SUBS-38, SET-SUBS-39, SET-SUBS-40 | Same | Default, Serif, Monospace and each imported font by name. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-35 | Different | A separate Remove [name] row in the same list rather than a trash icon; removes without confirmation. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-SUBS-36 | Same | Import from Phone shows a QR code. | `js/ui/screens/settings/subtitleFontPhoneImport.js` (`openSubtitleFontPhoneImport`) |
| SET-SUBS-41 | Same | Close stops the importer. | `js/ui/screens/settings/subtitleFontPhoneImport.js` (`openSubtitleFontPhoneImport`) |

## Video

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-72, SET-PLAY-73 | Not applicable | The TV chooses the display mode; the app has no refresh rate or resolution control. |  |
| SET-PLAY-74, SET-PLAY-75, SET-PLAY-76, SET-PLAY-77, SET-PLAY-78, SET-PLAY-79, SET-PLAY-80, SET-PLAY-81 | Not applicable | Dolby Vision/HDR processing, black bar painting and MPV decoding belong to the Android player engines; the TV's decoder handles the picture. |  |
| SET-PLAY-82, SET-PLAY-83, SET-PLAY-84 | Not applicable | No frame rate or resolution matching to warn about. |  |

## Buffer & Network

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-85 | Not applicable | ExoPlayer native memory. |  |
| SET-PLAY-86, SET-PLAY-87, SET-PLAY-88, SET-PLAY-89, SET-PLAY-90, SET-PLAY-91, SET-PLAY-92 | Missing | No custom buffer durations or memory budget. |  |
| SET-PLAY-93 | Different | LG (webOS 5 and newer) only: Target Buffer Size Auto (default), 64, 128 or 256 MB for direct MKV/MP4. Samsung has no Buffer & Network group. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-06-section.js` (`renderPlaybackSectionMarkup`) |
| SET-PLAY-94, SET-PLAY-95, SET-PLAY-96, SET-PLAY-97, SET-PLAY-98, SET-PLAY-99 | Missing | No larger buffer, buffer reset, disk cache or Custom Network switch. |  |
| SET-PLAY-100 | Different | LG only, off by default, no Custom Network switch above it. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-06-section.js` (`renderPlaybackSectionMarkup`) |
| SET-PLAY-101 | Different | LG only: 2 (default), 3 or 4. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`), `js/data/local/deviceLocalPlayerPreferences.js` (`getWebOsParallelConnectionCount`) |
| SET-PLAY-102, SET-PLAY-103 | Missing | No chunk size or network reset. |  |

## P2P Streaming

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-104 | Different | Enable P2P, off until consent. On Samsung TVs without P2P support it is dimmed: Not supported on this TV. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-05-p2p.js` (`renderPlaybackP2pBody`) |
| SET-PLAY-105 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-05-p2p.js` (`renderPlaybackP2pBody`) |
| SET-PLAY-106 | Same | Soft, Balanced (default), Fast; the description is on the settings row. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-05-p2p.js` (`renderPlaybackP2pBody`) |
| SET-PLAY-107 | Different | No persistent cache, 2 GB (default), 5 GB, 10 GB; no Memory only. Works on Samsung only; on LG it reads Not available on this TV. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`), `js/data/local/torrentSettingsStore.js` (`normalizeTorrentCacheSize`) |
| SET-PLAY-108 | Different | Clear torrent cache works on Samsung only; LG shows Not available on this TV. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-05-p2p.js` (`renderPlaybackP2pBody`), `js/core/p2p/p2pCacheService.js` (`supportsCacheControls`) |
| SET-PLAY-117 | Different | Cancel is there, but focus starts on Enable P2P instead of Cancel. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-118 | Same | Accepts and turns P2P on. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-119, SET-PLAY-120, SET-PLAY-121 | Same | Soft, Balanced, Fast. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-122 | Missing | No Memory only choice. |  |
| SET-PLAY-123, SET-PLAY-124, SET-PLAY-125, SET-PLAY-126 | Different | Same four choices, only selectable on Samsung. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |

## Essential Playback

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PLAY-109 | Same | Manual or First stream, switched with OK; Smart match shown for a saved regex mode. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-110 | Same | Off by default. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-111 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-112 | Same | Same consent and switch as above; dimmed where P2P is unsupported. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-113 | Different | No System default; default English. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-114 | Same | On by default. | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-115 | Different | Same list as SET-PLAY-60: no Default (media file). | `js/ui/screens/settings/settingsScreenPlaybackActions-02.js` (`registerPlaybackActionsPart02`) |
| SET-PLAY-116 | Not applicable | No Android/FFmpeg decoders to choose between. |  |

## Still to check

- Which values each TV actually applies during playback was not tested on a device.
- The Syncs column of the Android page (which settings follow the account) was not compared.
