# TV guide

Open Settings → Live TV & extras → TV guide. Guide Layout changes channel rows; Guide Listings changes schedule retention; Reminders lists and schedules notifications. Click a switch or action; Escape closes its dialog and the back button returns to headings. Screenshot: [`desktop-settings-tv-guide.jpg`](../images/desktop-settings-tv-guide.jpg).

![Desktop: settings tv guide](../images/desktop-settings-tv-guide.jpg)

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-GUIDE-01 | Compact guide | Fit more channels on the screen. | **Off** / On | `compact_rows`, Live TV preferences | Guide Layout | Switches to compact rows and clears Detailed rows even when turned off. | Drive backup |
| SET-GUIDE-19 | Detailed Rows | Show more programme information in taller rows. | **Off** / On | `detailed_guide_rows`, Live TV preferences | Guide Layout | Adds row details and clears Compact guide. | Drive backup |
| SET-GUIDE-20 | Two-line channel names | Wrap long names in the channel list and guide. | **Off** / On | `two_line_channel_names`, Live TV preferences | Guide Layout | Stores wrapping independently of the other row switches. | Drive backup |
| SET-GUIDE-30 | Show Episode Numbers | Include episode numbers when available. | Off / **On** | `show_episode_numbers`, Live TV preferences | Guide Layout | Shows episode numbers in guide titles. | Drive backup |
| SET-GUIDE-29 | Show Times in the Guide | Show start and end times beside the current programme in channel lists. | **Off** / On | `show_program_times`, Live TV preferences | Guide Layout | Adds the programme time line. | Drive backup |
| SET-GUIDE-32 | Quality Badges | Show the last played quality in the guide, or the quality listed in the channel name or group. | Off / **On** | `show_quality_badges`, Live TV preferences | Guide Layout | Shows the observed quality when known and falls back to a name-derived quality. | Drive backup |
| SET-GUIDE-31 | Show the "Now" Line | The line that marks the current time across the guide | Off / **On** | `show_now_line`, Live TV preferences | Guide Layout | Draws the vertical current-time marker. | Drive backup |

Code: `LiveTvSettingsPage.kt` → `GuideLayout`; `LiveTvGuideScreen.kt`; `LiveTvModels.kt`; `LiveTvPreferences.kt`.

## Guide Listings

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-GUIDE-35 | Days ahead | How far into the future the guide keeps shows | 1 day, 2 days, **3 days**, 5 days, 7 days, 10 days, 14 days | `epg_future_days`, Live TV preferences | Guide Listings | Sets the future listing horizon and refreshes guide data. | Live TV setup sync / Drive backup |
| SET-GUIDE-36 | Past Shows Kept | How far back the TV guide goes, for picking catch-up shows | 1 hour, 3 hours, 6 hours, 12 hours, **1 day**, 2 days, 3 days, 7 days, 14 days; includes the current value if different | `epg_past_hours`, Live TV preferences | Guide Listings | Updates the retained history and refreshes guide data; the guide applies its visible time-axis limit separately. | Live TV setup sync / Drive backup |

Code: `LiveTvSettingsPage.kt` → `GuideListings`, `EpgFuture`, `EpgPast`; `LiveTvGuideScreen.kt`; `LiveTvRepository.kt`; `LiveTvPreferences.kt`.

## Reminders

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-GUIDE-38 | Your reminders | Shows you asked to be reminded about; tap one to cancel it | **None**; remove a listed reminder | `reminders`, Live TV user preferences | Reminders | Opens scheduled reminders; clicking a checked programme removes it immediately. | Live TV setup sync / Drive backup |
| D-SET-GUIDE-02 | Remind me | How long before a show starts its notification arrives; Open plays the channel | At the start, **1 minute before**, 2, 5, 10, 15 or 30 minutes before | `reminder_lead_minutes`, Live TV preferences | Reminders | Sets the default lead time. | Live TV setup sync / Drive backup |

The reminders dialog displays show title and “channel · date/time” in a list up to 420 dp high. Empty text: “No reminders. Open a show in the guide and click Remind me.” **Close** dismisses. The other TV-only layout and poster-cache rows are not rendered in these Settings headings; channel numbers, names and logos are in [Channels](channels-playlists.md#channels). Code: `commonMain/.../livetv/ui/LiveTvSettingsPage.kt` → `GuideLayout`, `GuideListings`, `Reminders`, `ReminderLead`; `LiveTvGuideScreen.kt`; `LiveTvPreferences.kt`; `desktopMain/desktop-string-overrides.txt`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-GUIDE-01 | Interface size | No TV-style interface-size picker in Guide Layout. |
| SET-GUIDE-02 | Full screen info bar | No Fade/Panel picker in Guide Layout. |
| SET-GUIDE-03 | Country flags on categories | No flag setting in Guide Layout. |
| SET-GUIDE-04 | Show Info Panel | No corresponding Guide Layout switch. |
| SET-GUIDE-05 | Show Preview Window | No corresponding Guide Layout switch. |
| SET-GUIDE-06 | Smaller Info Panel & Preview | No corresponding Guide Layout switch. |
| SET-GUIDE-08 | Info panel artwork | No separate artwork-part switch. |
| SET-GUIDE-09 | Show Playlist Name in Info Panel | No separate playlist-part switch. |
| SET-GUIDE-10 | Show Channel Name & Logo | No separate info-panel switch; channel-list labels and logos are independent controls. |
| SET-GUIDE-11 | Show LIVE & Catch-up Tags | No separate tags-part switch. |
| SET-GUIDE-12 | Show Title | No separate title-part switch. |
| SET-GUIDE-13 | Show Start & End Time | No separate time-part switch. |
| SET-GUIDE-14 | Show Time Left | No separate time-left switch. |
| SET-GUIDE-15 | Show Category | No separate category-part switch. |
| SET-GUIDE-16 | Show Progress Bar | No separate progress-part switch. |
| SET-GUIDE-17 | Show Description | No separate description-part switch. |
| SET-GUIDE-23 | Favorite star | No corresponding Guide Layout switch. |
| SET-GUIDE-24 | Catch-up icon | No corresponding Guide Layout switch. |
| SET-GUIDE-25 | Outline the Playing Channel | No configurable outline in Guide Layout. |
| SET-GUIDE-26 | Two-line programme titles | No program-title wrapping switch. |
| SET-GUIDE-27 | Visible time slots | No adjustable slot-count picker in Guide Layout. |
| SET-GUIDE-28 | Guide rows | No adjustable row-count picker in Guide Layout. |
| SET-GUIDE-33 | Frame Rate on the Info Bar | No corresponding Guide Layout switch. |
| SET-GUIDE-34 | Guide & Sports Background | No corresponding shared backdrop choice. |
| SET-GUIDE-37 | Clear Posters and Show Info | No poster-cache action in Guide Listings. |

## Still to check

- SET-GUIDE-19, SET-GUIDE-20, D-SET-GUIDE-01 — Verify narrow-window appearance and transfer eligibility for each density switch.
- SET-GUIDE-35, SET-GUIDE-36 — Number the complete picker choices, including the out-of-range saved-value row.
- SET-GUIDE-38, D-SET-GUIDE-02 — Separate the lead picker from reminder actions and confirm the appropriate baseline IDs.
