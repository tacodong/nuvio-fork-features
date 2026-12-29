# Music & NuTube

Open Settings → Live TV & extras → Music & NuTube, then Music or NuTube, to enable the feature and edit its own playback and browsing settings. The gear inside either feature also opens its settings. Back closes the editor or picker in use, then returns to Settings or to the media screen that opened it.

## Music

Screenshot: `tv-settings-music.jpg`. Up/Down moves between rows and OK either toggles or cycles the value. The in-Music settings screen uses the same player/store settings; a Sleep timer needs an active Music player. Opening the main Settings page does not start the Music player or account.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MEDIA-01 | Music | Browse songs, albums and playlists, or play music from USB and personal servers. | **Off** / On | `music_enabled`, Live TV preferences | Always | Adds the Music destination and enables its session. | Drive backup |
| SET-MEDIA-02 | Keep playing while browsing | Music pauses when a video starts. Turn off to pause when you leave Music. | Off / **On** | `music_while_browsing`, Live TV preferences | Music on | Keeps audio playing while browsing other app pages until video starts. | Drive backup |
| SET-MEDIA-03 | Background play | Keep music playing when you leave Nuvio for the home screen. | **Off** / On | `music_background_play`, Live TV preferences | Music on | Keeps playback running when leaving the app for the launcher. | Drive backup |
| SET-MEDIA-04 | Audio quality | ~96 kbps · saves data; ~192 kbps; Best available | Low, Medium, **High** | `audio_quality`, Music settings | Music session exists | Changes the requested bitrate when starting tracks. | account / Drive backup |
| SET-MEDIA-05 | Autoplay | Starts a radio mix when the queue ends. | Off / **On** | `autoplay`, Music settings | Music session exists | Extends the queue with a radio mix. | account / Drive backup |
| SET-MEDIA-06 | Track transition | Gapless uses the prefetched next stream; a fade softens the join. | **Gapless**, Fade 2s, Fade 4s | `fade_seconds`, Music settings | Music session exists | Selects a gapless transition or a 2- or 4-second fade. | account / Drive backup |
| SET-MEDIA-07 | Skip silence | Skips long silent passages inside a track. | **Off** / On | `skip_silence`, Music settings | Music session exists | Removes long silent spans during playback. | account / Drive backup |
| SET-MEDIA-08 | Playback speed | Lyrics and progress follow the speed. | 0.75x, **1x**, 1.25x, 1.5x, 2x | `playback_speed`, Music settings | Music session exists | Changes Music playback rate, with timed lyrics and progress following. | account / Drive backup |
| SET-MEDIA-09 | Equalizer | Applied to the music player. / Not supported on this device; the choice is remembered. | **Off**, Flat, Bass, Vocal, Rock | `equalizer_preset`, Music settings | Music session; the choice saves even without a supported equalizer | Changes the player's frequency response when available. | account / Drive backup |
| SET-MEDIA-10 | Download quality | ~96 kbps · saves data; ~192 kbps; Best available | Low, Medium, **High** | `download_quality`, Music settings | Music session exists | Shares the destination-independent quality choice with Song quality (`SET-DL-05`). | account / Drive backup |
| SET-MEDIA-11 | Sleep timer | Shows time remaining when running | **Off**, 15 min, 30 min, 45 min, 60 min, 90 min | Live Music player, not saved | Player running | Pauses playback after the selected duration. | this device only |
| SET-MEDIA-12 | Integrations | — | Open page | No setting | Music session exists | Opens the Music integration screen. | this device only |

Code: `mediaextras/MediaSettingsPages.kt`; `music-tv/kotlin/com/nuvio/tv/music/MusicSettingsScreen.kt` → `MusicSettingsBody`, `MusicBrowseSwitches`; `MusicSettings.kt` → `MusicSettingsStore`.

## NuTube

Screenshot: `tv-settings-nutube.jpg`. NuTube must be available in the build. Enabling it adds the NuTube destination. Below, “NuTube settings” means the profile-resolved media preferences for NuTube (`YouTubeSettings`, using `MediaSharing`). OK activates the focused row; Up/Down moves between settings. Cycle rows save on OK; choosing Back only closes the editor.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MEDIA-13 | NuTube | Find and play videos from YouTube. Off until you enable it. | **Off** / On | `videos_enabled`, Live TV preferences | NuTube available | Toggles the NuTube destination. | Drive backup |
| SET-MEDIA-14 | Sign in | Get a code to enter at youtube.com/activate | Request code | YouTube account session | Signed out | Starts the approval flow; the pending view shows a code and destination. | this device only |
| SET-MEDIA-15 | Cancel | Waiting for approval | Cancel request | No setting | Code displayed | Stops the pending approval request. | this device only |
| SET-MEDIA-16 | Signed in | Account name or “Your YouTube account is connected” | Status | No setting | Signed in | Shows connection state without changing it. | this device only |
| SET-MEDIA-17 | Sign out | Removes the account from this device | Sign out | YouTube account session | Signed in | Removes this device's connected YouTube session. | this device only |
| SET-MEDIA-18 | Continue watching on Home | Show unfinished videos in a separate row for this profile | **Off** / On | `continue_watching_home`, NuTube settings | NuTube settings loaded | Adds unfinished NuTube videos to Home. | account / Drive backup |
| SET-MEDIA-19 | Clock | Show the time in the NuTube header | Off / **On** | `show_clock`, NuTube settings | NuTube settings loaded | Shows the header clock. | account / Drive backup |
| SET-MEDIA-20 | Thumbnail previews with sound | Play a preview when you pause on a thumbnail | **Off** / On | `video_previews`, NuTube settings | Playback | Starts a preview with audio while focus rests on an eligible thumbnail. | account / Drive backup |
| SET-MEDIA-21 | Automatically select subtitles | Use your preferred subtitles when available | **Off** / On | `auto_subtitles`, NuTube settings | Playback | Uses the subtitle language preference for available tracks. | account / Drive backup |
| SET-MEDIA-22 | Content region | The country whose videos show in News and Live. Automatic follows this device. | **Automatic**; any listed ISO country | `content_region`, NuTube settings | Playback | Changes the country used by the News and Live feeds. | account / Drive backup |
| SET-MEDIA-23 | Posters per row | How many videos fit across NuTube rows and grids | 3, 4, **5** posters | `poster_columns`, NuTube settings | Playback | Changes the number of video cards across. | account / Drive backup |
| SET-MEDIA-24 | Autoplay next video | When a video ends, play a related video, or the next one in the list | Off / **On** | `autoplay_next`, NuTube settings | Playback | Starts the next item or a related video at the end. | account / Drive backup |
| SET-MEDIA-25 | Device compatibility | Subtitle changes with mode and detected hardware | **Auto**, On, Off | `compatibility_mode`, NuTube settings | Playback | Prefers H.264 and caps initial quality when compatibility is active. | account / Drive backup |
| SET-MEDIA-26 | Video format | Auto prefers VP9, then H.264, and leaves AV1 for last. Pick H.264 if video stutters. | **Auto**, H.264 (most compatible), VP9, AV1 | `codec_preference`, NuTube settings | Playback | Sets codec preference; compatible Auto tries H.264 first. | account / Drive backup |
| SET-MEDIA-27 | Default quality | The video size to start at. You can still change it in the player. | **Auto**, 2160p, 1440p, 1080p, 720p, 480p, 360p | `preferred_height`, NuTube settings | Playback | Changes startup resolution without removing the player override. | account / Drive backup |
| SET-MEDIA-28 | Volume offset | Makes NuTube quieter or louder than the other sections. Negative is quieter. | **0 dB**, −3 dB, −6 dB, −9 dB, −12 dB, +3 dB, +6 dB | `volume_offset_db`, NuTube settings | Playback | Changes relative volume for NuTube. | account / Drive backup |
| SET-MEDIA-29 | Better titles | Plain titles where the community has written one | Off / **On** | `dearrow_titles`, NuTube settings | DeArrow | Replaces clickbait titles on the next load where replacements exist. | account / Drive backup |
| SET-MEDIA-30 | Better thumbnails | Thumbnails picked from the video itself | Off / **On** | `dearrow_thumbnails`, NuTube settings | DeArrow | Replaces thumbnails on the next load where replacements exist. | account / Drive backup |
| SET-MEDIA-31 | Hide Shorts | Short vertical videos | **Off** / On | `hide_shorts`, NuTube settings | Feeds | Removes Shorts from feeds. | account / Drive backup |
| SET-MEDIA-32 | Hide watched videos | Videos you've mostly watched, on this device or on your account | **Off** / On | `hide_watched`, NuTube settings | Feeds | Hides mostly watched items from feeds; History still shows them. | account / Drive backup |
| SET-MEDIA-33 | Hide upcoming videos | Premieres and streams that haven't started, which can't be played yet | Off / **On** | `hide_upcoming`, NuTube settings | Feeds | Filters unstarted premieres and streams. | account / Drive backup |
| SET-MEDIA-34 | Add a word or phrase | Press OK to type one | **None**; enter text and press Done | `hidden_keywords`, NuTube settings | Hidden words and channels | Hides videos whose title or channel name contains the term. | account / Drive backup |
| SET-MEDIA-35 | [Hidden word] | Press OK to stop hiding this word | Remove filter | `hidden_keywords`, NuTube settings | One per saved term | Removes that filter immediately. | account / Drive backup |
| SET-MEDIA-36 | [Hidden channel] | Hidden channel. Press OK to show it again | Restore | `hidden_channels`, NuTube settings | One per hidden channel | Restores that channel in feeds. | account / Drive backup |
| SET-MEDIA-37 | Open on the last tab used | Off: the page always opens on the first tab | Off / **On** | `remember_last_tab`, NuTube settings | Tabs | Restores the last visited visible tab. | account / Drive backup |
| SET-MEDIA-38 | Change the order | Pick a tab, then move it up or down | **Built-in order**; reorder | `tab_order`, NuTube settings | Tabs | Reorders visible tabs. | account / Drive backup |
| SET-MEDIA-39 | [Tab name] | At least one tab has to stay on / Needs a signed-in account | Hidden / **Shown** | `hidden_tabs`, NuTube settings | Tabs; last available tab cannot be hidden | Hides the chosen tab without clearing its content. | account / Drive backup |
| SET-MEDIA-40 | Skip marked segments | Jumps past them and shows what was skipped | **Off** / On | `sponsorblock_enabled`, NuTube settings | SponsorBlock | Enables skipping marked video intervals. | account / Drive backup |
| SET-MEDIA-41 | Ask before skipping | Shows a card when a marked part starts; press OK to skip it | **Off** / On | `sponsorblock_ask`, NuTube settings | Skip marked segments on | Replaces automatic seek with an OK prompt. | account / Drive backup |
| SET-MEDIA-42 | Show a notice when skipping | A short message such as “Skipped: Sponsor” | Off / **On** | `sponsorblock_notice`, NuTube settings | Skip marked segments on | Shows a brief skip notice. | account / Drive backup |
| SET-MEDIA-43 | Sponsor | — | Off / **On** | `sponsorblock_categories`, sponsor | Skip marked segments on | Includes sponsor reads. | account / Drive backup |
| SET-MEDIA-44 | Self-promotion | — | Off / **On** | `sponsorblock_categories`, selfpromo | Skip marked segments on | Includes self-promotion. | account / Drive backup |
| SET-MEDIA-45 | Like and subscribe reminders | — | Off / **On** | `sponsorblock_categories`, interaction | Skip marked segments on | Includes calls to interact. | account / Drive backup |
| SET-MEDIA-46 | Intros | — | **Off** / On | `sponsorblock_categories`, intro | Skip marked segments on | Includes marked intros. | account / Drive backup |
| SET-MEDIA-47 | Outros and end cards | — | **Off** / On | `sponsorblock_categories`, outro | Skip marked segments on | Includes marked endings. | account / Drive backup |
| SET-MEDIA-48 | Previews and recaps | — | **Off** / On | `sponsorblock_categories`, preview | Skip marked segments on | Includes marked previews and recaps. | account / Drive backup |
| SET-MEDIA-49 | Non-music parts | — | **Off** / On | `sponsorblock_categories`, music_offtopic | Skip marked segments on | Includes marked non-music spans. | account / Drive backup |
| SET-MEDIA-50 | Filler | — | **Off** / On | `sponsorblock_categories`, filler | Skip marked segments on | Includes marked filler. | account / Drive backup |

**Content region:** “Which country's videos appear in News and Live”. The list includes “Automatic (device)” and ISO countries, sorted together by their displayed name. OK selects, applies immediately, and closes; Back leaves the choice. **Change the order:** “Up and Down choose a tab. Press OK to pick it up, move it, then OK to put it down. Back when you're done.” The hidden-list empty message is “Nothing hidden yet. Hide a channel from the NuTube panel in the player.” The keyboard field reads “Type a word or phrase, then press Done”.

When compatibility is active the quality cycle moves from Auto to the detected cap, then lower values descending, then higher values ascending. Selecting above the cap turns compatibility off and shows “Compatibility mode off for higher quality”. Selecting an incompatible codec shows “Compatibility mode off for full codec quality”. Returning to Auto quality from a manual override can restore Automatic compatibility; the notice is “Compatibility mode back on Automatic”.

Code: `optional-videos/kotlin/com/nuvio/tv/ui/screens/settings/YouTubeSettingsContent.kt` → `YouTubeSettingsBody`, `contentRegionChoices`; `YouTubeTabOrderEditor.kt`; `optional-videos/kotlin/com/nuvio/tv/youtube/YouTubeSettings.kt` → `qualityCycle`, `codecMimeOrder`, `sponsorCategories`; `mediaextras/MediaSettingsPages.kt`.

## Still to check

- SET-MEDIA-04–12 — Verify every Music menu option, sleep-timer choices, integration-panel actions, and sharing eligibility.
- SET-MEDIA-14–17 — Finish the account device-code, cancellation, success and failure states.
- SET-MEDIA-22, SET-MEDIA-25–28 — Verify country choices and device-dependent quality order against the rendered rows.
- SET-MEDIA-37–39 — Enumerate built-in tabs and all reorder actions; trace fallback when the remembered tab is hidden.
