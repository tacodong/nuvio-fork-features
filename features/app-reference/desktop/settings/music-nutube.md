# Music and NuTube

Open Settings → Live TV & extras → Music & NuTube, then choose the feature's heading. Click its switch to make the feature available; its options appear below while it is on. The back arrow returns to Settings. Escape dismisses a picker or sign-in dialog before leaving the page. Screenshot slots: [`desktop-settings-music.jpg`](../images/desktop-settings-music.jpg), `desktop-settings-nutube.jpg`.

![Desktop: settings music](../images/desktop-settings-music.jpg)

## Music

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MEDIA-01 | Music | Play music from your own library. | **Off** / On | `music_enabled`, Live TV preferences | Music heading | Makes Music and its options available. | Live TV setup sync / Drive backup |
| SET-MEDIA-02 | Keep playing while browsing | Keep listening when you leave Music. | Off / **On** | `music_while_browsing`, Live TV preferences | Music on | Continues playback on other pages. | Live TV setup sync / Drive backup |
| SET-MEDIA-03 | Background play | Continue playback when you leave the app or turn off the screen. | **Off** / On | `music_background_play`, Live TV preferences | Music on | Keeps audio playing when the app is not foregrounded. | Live TV setup sync / Drive backup |
| D-SET-MEDIA-01 | Open Music | Account, sources and more are inside the page | Open | No setting | Music on | Opens Music. | this device only |
| SET-MEDIA-04 | Audio quality | Preferred stream bitrate for online YouTube Music. | Low (~96 kbps), Medium (~192 kbps), **High (Best available)** | `music_audio_quality_[profile]`, Desktop media preferences | Music on | Chooses the preferred audio bitrate for online songs. | this device only |
| SET-MEDIA-06 | Track transitions | — | **Gapless**, Fade 2s, Fade 4s | `fade_seconds_[profile]`, Desktop media preferences | Music on | Uses a fade at each transition rather than gapless playback. | this device only |
| D-SET-MEDIA-02 | Server streaming quality | Applies to the next track on Navidrome servers. | **Best available**, Low · 96 kbps, Medium · 192 kbps, High · 320 kbps | `stream_quality_[profile]`, Desktop media preferences | Music on | Selects the server bitrate for the next song. | this device only |
| SET-MEDIA-05 | Play the next local track | — | Off / **On** | `autoplay_[profile]`, Desktop media preferences | Music on | Advances the local queue after the current track. | this device only |
| SET-MEDIA-09 | Equalizer | — | Off, **Flat**, Bass boost, Vocals, Treble boost, Rock | `equalizer_[profile]`, Desktop media preferences | Music on | Changes the tone of playback. | this device only |
| SET-MEDIA-07 | Skip silence | — | **Off** / On | `skip_silence_[profile]`, Desktop media preferences | Music on | Removes sufficiently quiet passages of at least 1 second. | this device only |
| SET-MEDIA-08 | Speed [value] | — | 0.5x to 2x, step 0.25x; **1x** | `speed_[profile]`, Desktop media preferences | Music on | Slower decreases and Faster increases speed, clamped at the ends. | this device only |
| SET-MEDIA-11 | Sleep timer | Start playing music to arm the sleep timer. | **Off**, 15m, 30m, 45m, 60m, 90m | Running Music session only | Choices shown only while a track is loaded | Stops Music at expiry and shows minutes left while armed. | this device only |
| D-SET-MEDIA-03 | Wi-Fi / unmetered downloads only | — | **Off** / On | `music_wifi_only_downloads_[profile]`, Desktop media preferences | Music on | Blocks downloads on ineligible connections. | this device only |
| D-SET-MEDIA-04 | Keep music transfers running in the system tray | — | **Off** / On | `keep_music_transfers`, Desktop local media store | Music on | Allows Music transfers to continue in the tray. | this device only |
| SET-MEDIA-12 | Open Music Integrations | — | Open | No setting | Music on | Opens Music with Integrations selected. | this device only |

These controls are shared between the feature's settings and its gear page. Download destination and bitrate controls are in [Recordings and Downloads](recordings-downloads.md#downloads), not inside Music Preferences. Code: `commonMain/.../livetv/ui/MediaSettingsPages.kt` → `MediaSettingsBody`, `MediaOptionsCard`; `desktopMain/.../tv/MediaControls.kt` → `WindowsMediaOptions`, `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`; `MediaDesk.kt`; `MusicStreaming.kt`; `music/YtMusicModels.kt`.

## NuTube — header and playback

The `nutube-settings-[profile]` DesktopStorage store is abbreviated to **NuTube store** below. Playback controls are in Settings and the NuTube gear view; clicks on an option save it immediately. A different codec is used if the preferred codec is unavailable; a matching quality only applies when the source offers that format.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MEDIA-13 | NuTube | Search, play and download videos. | **Off** / On | `videos_enabled`, Live TV preferences | NuTube heading | Enables the feature and reveals its options. | Live TV setup sync / Drive backup |
| D-SET-MEDIA-05 | Open NuTube | Account, sources and more are inside the page | Open | No setting | NuTube on | Opens the video library. | this device only |
| SET-MEDIA-23 | Cards per row | — | 3, 4, **5** | `nutube_columns_[profile]`, Desktop media preferences | NuTube on | Sets the feed grid width in cards. | this device only |
| SET-MEDIA-19 | Clock | — | Off / **On** | `nutube_clock_[profile]`, Desktop media preferences | NuTube on | Shows the time in the NuTube header. | this device only |
| SET-MEDIA-31 | Hide Shorts | — | **Off** / On | `nutube_hide_shorts_[profile]`, Desktop media preferences | NuTube on | Hides short videos and the Shorts tab. | this device only |
| SET-MEDIA-18 | Continue watching on Home | — | **Off** / On | `continue_on_home`, NuTube store | NuTube on | Shows unfinished videos on Home. | this device only |
| SET-MEDIA-24 | Autoplay next video | — | Off / **On** | `autoplay_next`, NuTube store | NuTube on | Plays the next video when one is available. | this device only |
| SET-MEDIA-37 | Remember last tab | — | Off / **On** | `remember_tab`, NuTube store | NuTube on | Returns to the last used tab. | this device only |
| SET-MEDIA-20 | Silent video previews on focus | Previews require bundled FFmpeg tools and do not play sound. | **Off** / On | `video_previews`, NuTube store | NuTube on; help only while on | Previews a focused video without audio, unlike TV. | this device only |
| SET-MEDIA-27 | Preferred video quality | Used when the source offers a matching format. | **Auto**, 360p, 480p, 720p, 1080p, 1440p, 2160p | `preferred_height`, NuTube store | NuTube on | Chooses the target resolution through explicit buttons rather than cycling. | this device only |
| SET-MEDIA-26 | Preferred video codec | Uses another codec when the preferred format is unavailable. | **AUTO**, H.264, VP9, AV1 | `video_codec`, NuTube store | NuTube on | Chooses the preferred codec. | this device only |
| SET-MEDIA-28 | Player volume offset [value] dB | — | −12 to +6 dB, 1 dB steps; **0 dB** | `volume_offset_db`, NuTube store | NuTube on | Adjusts volume independently of other players. | this device only |
| D-SET-MEDIA-06 | Default playback speed | — | 0.25x, 0.5x, 0.75x, **1x**, 1.25x, 1.5x, 1.75x, 2x | `playback_speed`, NuTube store | NuTube on | Supplies the initial video speed. | this device only |
| SET-MEDIA-25 | Device compatibility mode | Help follows the chosen mode | **Auto**, On, Off | `compatibility_mode`, NuTube store | NuTube on | On prefers H.264 and caps starting quality; Off uses full codec and resolution selection; Auto follows the preferred quality and codec. | this device only |

### Live chat overlay and pinned playlists

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-MEDIA-07 | Position: [value] | — | Top left, Top center, Top right, Center left, Center, **Center right**, Bottom left, Bottom center, Bottom right | Chat position in NuTube store | NuTube on | Cycles the chat overlay anchor. | this device only |
| D-SET-MEDIA-08 | Size: [value] | — | Small, **Medium**, Large | Chat size in NuTube store | NuTube on | Cycles the chat overlay size. | this device only |
| D-SET-MEDIA-09 | Text: [value] | — | **White**, gray, yellow, cyan, green, red | Chat text color in NuTube store | NuTube on | Cycles message color. | this device only |
| D-SET-MEDIA-10 | Names: [value] | — | **Light blue** until changed; white, gray, yellow, cyan, green, red cycle | Chat name color in NuTube store | NuTube on | Cycles author color. | this device only |
| D-SET-MEDIA-11 | BG: [value] | — | **60%** until changed; 0%, 25%, 50%, 75%, 90% cycle | Chat background opacity in NuTube store | NuTube on | Cycles overlay background opacity. | this device only |
| D-SET-MEDIA-12 | Remove | [Pinned playlist title] | Remove | `pinned_playlists`, NuTube store | A pinned playlist exists | Unpins that playlist without deleting it. | this device only |

Code: `MediaControls.kt` → `WindowsMediaOptions`; `NuTubeSettings.kt` → `NuTubeParityOptions`; `NuTubeLiveChat.kt` → `NuTubeChatAppearance`, `nextChatPosition`, `nextChatSize`, `nextChatColor`, `nextChatOpacity`.

### Subtitles, Community Enhancements, and Feeds & Filters

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MEDIA-21 | Turn on subtitles when opening the player | — | **Off** / On | `captions_on`, NuTube store | NuTube on | Opens the video with subtitles enabled. | this device only |
| D-SET-MEDIA-13 | Preferred subtitle language | Use a language code or leave blank for automatic. | **Automatic**; language tag up to 35 characters | `caption_language`, NuTube store | NuTube on | Prefers matching captions. | this device only |
| SET-MEDIA-29 | DeArrow community titles | — | Off / **On** | `dearrow_titles`, NuTube store | NuTube on | Uses community titles where available. | this device only |
| SET-MEDIA-30 | DeArrow community thumbnails | — | Off / **On** | `dearrow_thumbnails`, NuTube store | NuTube on | Uses community thumbnails where available. | this device only |
| SET-MEDIA-40 | SponsorBlock | — | Off / **On** | `sponsor_enabled`, NuTube store | NuTube on | Looks up skippable segments. | this device only |
| SET-MEDIA-41 | Ask before skipping | — | **Off** / On | `sponsor_ask`, NuTube store | SponsorBlock on | Prompts rather than automatically skipping. | this device only |
| SET-MEDIA-42 | Show skip notice | — | Off / **On** | `sponsor_notice`, NuTube store | SponsorBlock on | Notifies the viewer when a segment is skipped. | this device only |
| SET-MEDIA-43 | Sponsors | — | Off / **On** | `sponsor_categories`, category `sponsor` | SponsorBlock on | Includes sponsor segments. | this device only |
| SET-MEDIA-44 | Self promotion | — | Off / **On** | `sponsor_categories`, category `selfpromo` | SponsorBlock on | Includes creator promotion. | this device only |
| SET-MEDIA-45 | Interaction and subscribe reminders | — | Off / **On** | `sponsor_categories`, category `interaction` | SponsorBlock on | Includes subscription reminders. | this device only |
| SET-MEDIA-46 | Intros | — | **Off** / On | `sponsor_categories`, category `intro` | SponsorBlock on | Includes openings. | this device only |
| SET-MEDIA-47 | Outros and end cards | — | **Off** / On | `sponsor_categories`, category `outro` | SponsorBlock on | Includes endings. | this device only |
| SET-MEDIA-48 | Previews and recaps | — | **Off** / On | `sponsor_categories`, category `preview` | SponsorBlock on | Includes previews and recaps. | this device only |
| SET-MEDIA-49 | Non-music parts | — | **Off** / On | `sponsor_categories`, category `music_offtopic` | SponsorBlock on | Includes non-music sections. | this device only |
| SET-MEDIA-50 | Filler | — | **Off** / On | `sponsor_categories`, category `filler` | SponsorBlock on | Includes marked filler. | this device only |
| D-SET-MEDIA-14 | Content filters | — | **Closed**; open or close | Transient | NuTube on | Reveals switches and text editors below. | this device only |
| SET-MEDIA-32 | Hide watched videos | — | **Off** / On | `hide_watched`, NuTube store | Content filters open | Hides watched videos in feeds. | this device only |
| SET-MEDIA-33 | Hide upcoming videos | — | Off / **On** | `hide_upcoming`, NuTube store | Content filters open | Filters scheduled streams and premieres. | this device only |
| D-SET-MEDIA-15 | Hide live videos | — | **Off** / On | `hide_live`, NuTube store | Content filters open | Filters ongoing streams. | this device only |
| SET-MEDIA-35 | Hidden words or phrases | One per line | **Empty**; up to 6,000 characters | `hidden_words`, NuTube store | Content filters open | Filters matching titles and authors without editing History. | this device only |
| SET-MEDIA-36 | Hidden channels | Enter one channel name, handle or ID per line. | **Empty**; up to 6,000 characters | `hidden_channels`, NuTube store | Content filters open | Filters matching channel names, handles and IDs, including History. | this device only |
| D-SET-MEDIA-16 | Save filters | — | Save | Both hidden lists | Enabled only when text differs from saved | Normalizes the fields and replaces both lists. | this device only |
| SET-MEDIA-22 | Content region | — | **Automatic**, ISO countries sorted by displayed name; or enter two-letter country code | `region_code`, NuTube store | NuTube on | Changes regional feeds. | this device only |

**Save subtitle language** is enabled only after editing the language field. Invalid text stays in the input with “Enter a language code such as en or pt-BR.” For the region, the dropdown saves immediately. The text path uses **Save region**, uppercases and trims entries, and reports “Use a two-letter country code” on invalid input; blank restores Automatic. Code: `NuTubeSettings.kt` → `NuTubeParityOptions`, `NuTubeFilterOptions`, `NuTubeCaptionOptions`, `allows`, `setRegion`; `NuTubeSponsorBlock.kt`.

### YouTube account and tabs

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MEDIA-14 | Sign in with YouTube | — | Open sign-in | YouTube account store | No saved account | Starts code-based sign-in. | this device only |
| D-SET-MEDIA-17 | Add account | — | Open sign-in | YouTube account store | One or more saved accounts | Adds another account without removing the active one. | this device only |
| D-SET-MEDIA-18 | Switch | [Account row] | Select account | YouTube account store | Saved account is not active | Makes it the active YouTube account. | this device only |
| D-SET-MEDIA-19 | Remove | [Account row] | Remove account | YouTube account store | Each saved account | Signs out only that account. | this device only |
| SET-MEDIA-17 | Sign out | — | Sign out | YouTube account store | Any saved account | Signs out via the account store's default sign-out action. | this device only |
| D-SET-MEDIA-20 | Account applies to | — | This profile, All profiles | YouTube account store | Store allows sharing | Changes whether other profiles use the same local sign-in. | this device only |
| SET-MEDIA-38 | Customize tabs | — | **Closed**; Customize tabs; Done customizing tabs | Transient | NuTube on | Shows or hides the tab editor. | this device only |
| SET-MEDIA-39 | [Tab name] | — | Off / **On**; Move [tab] up; Move [tab] down | `hidden_tabs`, `tab_order`, NuTube store | Editor open | Hides or moves the tab without erasing its settings. | this device only |

Tab visibility cannot hide the last visible tab; Shorts is disabled when Hide Shorts is on. The first item cannot move up; the last cannot move down. An account row displays the active marker next to the name; cancelling sign-in leaves the existing selection. Code: `YouTubeAccountOptions.kt` → `YouTubeAccountOptions`, `TvSignInDialog`; `NuTubeSettings.kt` → `NuTubeParityOptions`, `visibleTabs`, `setTabVisible`, `moveTab`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-MEDIA-10 | Download quality | Not repeated in Music Settings; the online Music download quality lives in [Recordings and Downloads](recordings-downloads.md#downloads) as SET-DL-05. |
| SET-MEDIA-34 | Add a word or phrase | No separate add dialog. Desktop edits the hidden-words text as a field in Content filters. |

## Still to check

- SET-MEDIA-06–12, D-SET-MEDIA-02–04 — Verify integration and transfer controls, including their independent stores and remaining picker choices.
- SET-MEDIA-14–17, D-SET-MEDIA-17–20 — Verify the device sign-in states and assign any shared TV IDs to equivalents.
- SET-MEDIA-37–39, D-SET-MEDIA-07–12 — List exact tabs, overlay choices, and keyboard actions; distinguish TV player-only controls from TV Settings controls.
