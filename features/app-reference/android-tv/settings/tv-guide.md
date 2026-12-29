# TV guide

Open Settings → Live TV & extras → TV guide for Guide Layout, Guide Listings and Reminders. This page changes what fits in the guide, how much schedule data is kept and which reminders are pending. Back closes a picker first, then returns to the Settings headings. See [Guide](../../../modern-interface/live-tv.md#guide) and [Units and scale](../../../modern-interface/spec.md#units-and-scale) for layout.

## Guide Layout

Screenshot: `tv-settings-guide-layout.jpg`. The section summary is “What the guide shows and how much fits”. Use Up/Down to move, OK to toggle or choose, Back to close a chooser without committing. A cycle row applies immediately on OK. All keys below are in Live TV preferences; the display choices travel in Drive backup and the Look and layout part of Live TV setup sync.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-GUIDE-01 | Interface size | Makes everything in the redesigned Live TV and Sports bigger or smaller together, for any screen or eyesight. Nothing is cut off. | Compact, **Default**, Large, Extra large | `modern_size` | Look | Multiplies the design scale by 0.9, 1, 1.14 or 1.3 before clamping. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-02 | Full screen info bar | Fade: fades in and out over the picture. Panel: a rounded panel. | **Fade**, Panel | `modern_full_bar` | Look | Changes the player info bar backdrop; a saved legacy Full is treated as Fade on the next cycle. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-03 | Country flags on categories | Show a flag before each channel category that names a country. | Off / **On** | `modern_flags` | Look | Adds a national flag to recognized category names. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-04 | Show Info Panel | The panel with the highlighted show's poster, title, time and description | Off / **On** | `show_program_details` | Top of the Guide | Shows the selected show's information above the schedule. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-05 | Show Preview Window | The small video of the highlighted channel in the top-right corner | Off / **On** | `show_preview` | Top of the Guide | Reserves the top-right video preview. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-06 | Smaller Info Panel & Preview | Shrinks the top of the guide to about two-thirds of its height, so more channels fit | **Off** / On | `small_header` | Top of the Guide | Gives more height to listings. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-07 | Show Posters | Posters for what's on, from your addons. Off: just the channel logo. | Off / **On** | `show_posters` | Top of the Guide | Enables poster lookup and display for programmes. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-08 | Info panel artwork | Turn off for a larger preview | Off / **On** | `guide_info_hidden`, poster part | Top of the Guide | Hides panel artwork and allows a larger preview. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-09 | Show Playlist Name in Info Panel | Which playlist the highlighted channel comes from | Off / **On** | `show_playlist_in_info` | Top of the Guide | Includes the provider's playlist name in show information. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-10 | Show Channel Name & Logo | The channel line at the top of the info panel | Off / **On** | `guide_info_hidden`, channel part | Info Panel Parts | Hides or shows the channel identity. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-11 | Show LIVE & Catch-up Tags | The small tags beside the channel name | Off / **On** | `guide_info_hidden`, tags part | Info Panel Parts | Hides or shows programme availability tags. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-12 | Show Title | The big show title | Off / **On** | `guide_info_hidden`, title part | Info Panel Parts | Hides or shows the programme heading. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-13 | Show Start & End Time | Like 8:00 PM – 9:00 PM | Off / **On** | `guide_info_hidden`, time part | Info Panel Parts | Hides or shows the time range. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-14 | Show Time Left | Like 25 min left | Off / **On** | `guide_info_hidden`, time-left part | Info Panel Parts | Hides or shows remaining time. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-15 | Show Category | Like Drama or Sports | Off / **On** | `guide_info_hidden`, category part | Info Panel Parts | Hides or shows the programme genre. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-16 | Show Progress Bar | How far into the show you are | Off / **On** | `guide_info_hidden`, progress part | Info Panel Parts | Hides or shows the progress line. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-17 | Show Description | The text about the show | Off / **On** | `guide_info_hidden`, description part | Info Panel Parts | Hides or shows the synopsis. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-18 | Show Channel Names | Off: just numbers and logos, which leaves more room for the schedule | Off / **On** | `show_channel_names` | Channel Rows | Hides channel names and leaves extra schedule width. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-19 | Detailed Rows | Show matchups above feed names and channel numbers. Highlight a long title to scroll it. | **Off** / On | `detailed_guide_rows` | Channel names on | Adds a distinct matchup and information line. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-20 | Two-Line Channel Names | Long names wrap onto a second line, so details like HD, FHD or 4K at the end stay visible | **Off** / On | `two_line_channel_names` | Channel names on and Detailed Rows off | Wraps long plain channel names. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-21 | Show Channel Numbers | The number in front of each channel | Off / **On** | `show_channel_numbers` | Channel Rows | Hides or shows channel numbers in the grid. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-22 | Show Channel Logos | The logo in front of each channel name | Off / **On** | `show_channel_logos` | Channel Rows | Hides or shows the channel logos. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-23 | Favorite star | — | Off / **On** | `modern_guide_favorite_badge` | Channel Rows | Controls the star without altering favorites. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-24 | Catch-up icon | — | Off / **On** | `modern_guide_catchup_badge` | Channel Rows | Controls the icon without disabling catch-up. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-25 | Outline the Playing Channel | A red outline around the channel you're watching | Off / **On** | `mark_playing_channel` | Channel Rows | Marks the playing channel independently of focus. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-26 | Two-line programme titles | Wrap longer titles when programme times are hidden in the grid. | **Off** / On | `two_line_program_titles` | Channel Rows | Wraps programme titles if their second line is not used for times. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-27 | Visible time slots | — | **Auto**, 6, 5, 4, 3 half-hour slots | `guide_time_slots` | Channel Rows | Fits the selected number of half-hour columns into the schedule width. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-28 | Guide rows | — | **Auto**, 4, 5, 6, 7, 8, 9 channel rows | `guide_rows` | Channel Rows | Sets how many channel rows fill the guide; Auto keeps the standard row height. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-29 | Show Times in the Guide | Each show's start and end time under its title (rows get a little taller) | **Off** / On | `show_program_times` | Channel Rows | Adds the programme time line under each grid title. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-30 | Show Episode Numbers | Episode numbers like "S2 E5" after show titles, in the guide, show info and the player | Off / **On** | `show_episode_numbers` | Channel Rows | Adds episode identifiers where present. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-31 | Show the “Now” Line | The line that marks the current time across the guide | Off / **On** | `show_now_line` | Channel Rows | Draws a vertical marker at the current time. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-32 | Quality Badges | 4K, FHD, HD or SD next to channels you've watched | Off / **On** | `show_quality_badges` | Channel Rows | Shows measured quality labels. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-33 | Frame Rate on the Info Bar | Shows how smooth the channel is (25, 30, 50 or 60 FPS) next to the picture size while watching full screen. Handy for live sports. | Off / **On** | `show_frame_rate` | Channel Rows | Includes FPS in the player's info bar. | Live TV setup sync (Look and layout) / Drive backup |
| SET-GUIDE-34 | Guide & Sports Background | The backdrop behind the TV guide and Sports | **Match Theme**, Onyx, Original, Arctic Blue, Emerald, Rose Gold, Copper, Graphite | `guide_backdrop` | Final Look group | Changes the background of Guide, Sports and On Demand. | Live TV setup sync (Look and layout) / Drive backup |

Visible time slots and Guide rows open like-named pickers, in the order above, with the saved choice selected. Out-of-list saved values use Auto. OK writes immediately; Back dismisses. Code: `ui/screens/settings/LiveTvSettingsContent.kt` → `LiveTvSettingsContent` (`layout`), `guideSlotsLabel`, `guideRowsLabel`, `guideBackdropLabel`; `livetv/model/LiveTvModels.kt` → `GuideTimeSlots`, `GuideRowCounts`, `LiveTvSettings`; `livetv/mui/MuiGuide.kt`; `livetv/data/LiveTvPreferences.kt`.

## Guide Listings

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-GUIDE-35 | Days Ahead | How far into the future the guide keeps listings | 1 day, 2 days, **3 days**, 5 days, 7 days, 10 days, 14 days | `epg_future_days` | Guide Listings | Reloads listing data up to the selected horizon. | Live TV setup sync / Drive backup |
| SET-GUIDE-36 | Past Shows Kept | How far back the guide keeps shows for catch-up | 6 hours, 12 hours, **1 day**, 2 days, 3 days, 7 days, 14 days | `epg_past_hours` | Guide Listings | Reloads retained past listings for the selected window. | Live TV setup sync / Drive backup |
| SET-GUIDE-37 | Clear Posters and Show Info | Forgets the posters and show info found for Live TV | Confirm with Clear | Local enrichment cache | Guide Listings, below time-shift note | Clears lookup results, then looks them up as the user browses again. | this device only |

The picker titles are “Guide days ahead” and “Past guide kept”. The note reads “Guide time shift is set for each guide: choose a playlist (its built-in guide) or an EPG source.” **Clear posters and show info?** reads “Live TV forgets every poster and show description it found. They're looked up again from your addons as you browse.” Clear performs the reset and shows “Posters and show info cleared”; Cancel or Back dismisses. Code: `LiveTvSettingsContent.kt` → `listings`, `FutureDays`, `PastHours`, `hoursLabel`; `LiveTvSettingsViewModel.kt` → `updateAndReloadEpg`; `SyncParts.kt`.

## Reminders

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-GUIDE-38 | Upcoming Reminders | Set from a show's info in the guide. You get a message a minute before it starts. | **None set**; open the reminders list | `reminders`, Live TV user preferences | Reminders | Opens the list of scheduled reminders; the section reports “None set” or “[count] upcoming”. | Live TV setup sync / Drive backup |

Code: `LiveTvSettingsContent.kt` → `reminders`; `LiveTvPreferences.kt`; `SyncParts.kt`.

## Still to check

- SET-GUIDE-01 — Follow the no-value fallback through interface size and density; verify exact English labels.
- SET-GUIDE-08–17 — Verify info-panel order, placement when other parts are hidden, and transfer eligibility for each part.
- SET-GUIDE-35–38 — Check the remaining retention, clear-cache, and reminder dialog states against their full renderers.
