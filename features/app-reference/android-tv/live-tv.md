# Live TV and playlist On Demand — Android TV

Reference: Android TV `e048e94c7`. Code paths are relative to `app/src/main/java/com/nuvio/tv/`. Use the [Modern design](../../modern-interface/spec.md#units-and-scale), [Live TV look](../../modern-interface/live-tv.md) and [tokens](../../modern-interface/tokens.json) for the Android TV geometry, colors and focus. Where that 1.2.0 write-up and this newer source differ, use the cited source for behavior.

### LIVE-01 Playlists & guides

**What it's for.** Add and maintain sources. A playlist supplies channel and optionally movie/series links; an electronic programme guide (EPG) supplies listings.
**Opens from.** Settings › Live TV › Playlists & guides; Live TV Tools › Live TV settings. Back returns to settings navigation or Live TV.
**Screenshot.** `tv-live-sources.jpg`
**Layout.** A scrollable settings section: phone transfer, existing playlists, add actions, existing guides, Add EPG source and Update everything now.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-01A | Add from your phone | Setup instructions and address/QR | Accepts source details from paired browser | Source setup available |
| LIVE-01B | Playlist row | Name, Xtream/Stalker/add-on suffix, status and channel count | Opens source actions | Source saved |
| LIVE-01C | Add M3U playlist / Add Xtream Codes login / Add Stalker / Ministra portal / add from add-on | One row per source type | Opens its own form or installed add-on picker | Live TV enabled |
| LIVE-01D | Guide row / Add EPG source | Source name and status | Opens guide actions or new guide form | Existing row only when saved |
| LIVE-01E | Update everything now | Manual refresh | Refreshes enabled sources | Sources present |

**States.** A row reports disabled, last update/count or source error; a failure is not an empty result. If Live TV is off the settings section says “Live TV is turned off.” No account is needed to type sources.
**Remote.** Up/Down step through rows, OK opens, Back dismisses. Phone setup is a separate dialog, not a keyboard substitute without confirmation.
**Rules.** Do not show real provider addresses in fixtures. Provider accounts supply metadata; an account detail line is not an action.
**Settings that change it.** Master Live TV switch and parental protection of playlist logins.
**Code.** `ui/screens/settings/LiveTvSettingsContent.kt` `LiveTvSettingsContent`, `sourceStatus`, `AddFromPhoneDialog`, `AddFromAddonDialog`; `livetv/model/LiveTvModels.kt` `PlaylistSource`, `EpgSource`.

### LIVE-02 Add/edit source forms

**What it's for.** Enter an M3U URL, Xtream login, Stalker portal or XMLTV listings URL.
**Opens from.** Source list add rows, first-time setup, or source actions › Edit; Back discards unsubmitted entries.
**Screenshot.** `tv-live-source-form.jpg`
**Layout.** `SourceFormDialog` is 620 dp wide with fields scrolling inside a maximum of 300 dp. Error then Cancel and Save below scroll. Focus first field after 80 ms. Stalker advanced rows expand in place; Box type is a separate list with a check on the selected value.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-02-01 | "Name" | Name field | Sets source's display name | All forms |
| LIVE-02-02 | "Playlist URL" | Address field | HTTP prefix help if bare, saves M3U address | M3U add/edit |
| LIVE-02-03 | "Server" | Address field | HTTP prefix help if bare, saves Xtream base | Xtream add/edit |
| LIVE-02-04 | "Portal URL" | Address field | Must include HTTP(S) and a host | Stalker add/edit |
| LIVE-02-05 | "Provider-issued MAC address" | Six hexadecimal pairs | Sets identity issued by provider | Stalker add/edit |
| LIVE-02-06 | "Guide (EPG) link (optional)" | Address field | Sets separate guide at source creation | M3U/Xtream/Stalker add only |
| LIVE-02-07 | "Username" | Login field | Sets provider login | Xtream add/edit |
| LIVE-02-08 | "Password" | Text entry (masked on protected edit) | Sets provider password | Xtream add/edit |
| LIVE-02-09 | "User agent (optional)" | Text entry | Overrides default HTTP User-Agent | M3U add/edit, guide add/edit, Xtream edit |
| LIVE-02-10 | Backup servers (optional, comma-separated) | Host list | Adds validated fallback hosts | Xtream add/edit |
| LIVE-02-11 | "Advanced provider settings" | Switch off initially | Reveals remaining fields | Stalker add/edit |
| LIVE-02-12 | "Username (optional)" | Text entry | Saves exact supplied login without trimming | Stalker advanced |
| LIVE-02-13 | "Password (optional)" | Text entry, masked on protected edit | Saves exact supplied password without trimming | Stalker advanced |
| LIVE-02-14 | Box type | Current box type | Opens single-choice list and commits selected type to form | Stalker advanced |
| LIVE-02-15 | "Serial number (optional)" | Text entry | Saves supplied serial without trimming | Stalker advanced |
| LIVE-02-16 | "Device ID (optional)" | Text entry | Saves supplied device ID without trimming | Stalker advanced |
| LIVE-02-17 | "Device ID 2 (optional)" | Text entry | Saves supplied second ID without trimming | Stalker advanced |
| LIVE-02-18 | "Signature (optional)" | Text entry | Saves supplied signature without trimming | Stalker advanced |
| LIVE-02-19 | "Provider time zone" | Text entry default UTC | Sets provider clock | Stalker advanced |
| LIVE-02-20 | "Language" | Text entry default en | Sets provider language | Stalker advanced |
| LIVE-02-21 | "Include TV channels" | Switch default on | Imports live services | Xtream or Stalker |
| LIVE-02-22 | Sports Hub Only | Switch default off | Keeps channels for sports use | Live import is on, including M3U |
| LIVE-02-23 | "Load built-in guide" | Switch default on for new Stalker | Imports listings from playlist provider | Stalker and Xtream edit with live on |
| LIVE-02-24 | "Load guide linked in playlist" | Switch uses saved value | Loads guide linked by M3U | M3U edit |
| LIVE-02-25 | "Include movies & series (On Demand)" | Switch default on | Imports movies and series independently of Live | M3U/Xtream/Stalker |
| LIVE-02-26 | "XMLTV URL" | Address field | Sets guide source URL | Guide add/edit |
| LIVE-02-27 | Cancel | Action | Discards pending entries | Form |
| LIVE-02-28 | Save | Primary action | Validates, commits and closes if valid | Form |

**States.** Blank address keeps applicable forms open: “Enter the address.” Stalker requires full HTTP or HTTPS portal URL with a host and no URL user info, and a MAC address in six hex pairs separated by `:` or `-`. Invalid Xtream backup hosts block save. Provider fetching happens after save; don't couple the dialog's lifetime to load completion.
**Remote.** Up/Down through form; OK on field enters TV text input; Cancel/Back dismisses; Save focuses/opens no next screen after success.
**Rules.** Complete applicable M3U/Xtream addresses without a scheme; trim other values except preserved Stalker login/device fields. Do not generate or infer provider identity. New Xtream/Stalker import live and VOD by default; Stalker loads built-in guide by default. New M3U VOD on; Sports only off. Edit seeds saved values; blank edit name keeps existing name. No local M3U/XMLTV file field in these TV forms; see the Desktop delta.
**Settings that change it.** Parental “hide logins” masks password in edit; lock gates opening edit. Model fields `useEmbeddedEpg`, `importLive`, `importVod`, `sportsOnly`, `xtreamBackupHosts`.
**Code.** `ui/screens/settings/LiveTvSettingsContent.kt` `AddPlaylistDialog`, `StalkerSourceDialog`, `SourceFormDialog`, `LiveTvSettingsContent` cases `EditPlaylist`/`EditEpg`; `livetv/model/PlaylistAddressInput.kt` `completePlaylistAddress`.

### LIVE-03 Source actions, guide selection, offsets and deletion

**What it's for.** Control one playlist or guide without opening the browser.
**Opens from.** An existing source row; Back closes a child first and returns to the source list.
**Screenshot.** `tv-live-source-actions.jpg`
**Layout.** Title is source name. A text subtitle can show account status, expiry (“No expiry date” fallback), connections used of total. Actions scroll. Guides is a 560 dp dialog, list max 360 dp, then Done. Catch-up time zone picker max height 420 dp.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-03-01 | "Edit" | Action | Opens edit after login PIN if required | Playlist and EPG |
| LIVE-03-02 | Channel lineup · Xtream / Channel lineup · M3U | Shows selected source | Opens lineup URL form, blank valid uses provider | Xtream only |
| LIVE-03-03 | "Update now" | Action | Refresh this source and close | Playlist and EPG |
| LIVE-03-04 | Sports Hub Only: %1$s | Current On or Off | Flip and close | Live playlist |
| LIVE-03-05 | "Disable" | Action | Disable without deleting | Enabled source |
| LIVE-03-06 | "Enable" | Action | Re-enable | Disabled source |
| LIVE-03-07 | "Delete playlist" | Action | Open delete confirmation | Playlist |
| LIVE-03-08 | "Guide matching: On" / "Guide matching: Off" | Current matching flag | Flip name-based listings lookup | Add-on playlist |
| LIVE-03-09 | "Logos: Prefer logos from EPG" / "Logos: Prefer logos from playlist" | Current logo preference | Flip priority, other is fallback | Playlist |
| LIVE-03-10 | "Stream format: " | Current Auto (Xtream) or As in playlist (M3U), TS or HLS (m3u8) | Cycle auto → ts → m3u8 → auto | Not Stalker/add-on |
| LIVE-03-11 | "Catch-up time zone: %1$s" | Clock selection | Open Automatic / area picker with current wall clocks | Not Stalker/add-on |
| LIVE-03-12 | Replay link type: %1$s | Current Automatic, HLS or TS | Cycle Automatic → HLS → TS → Automatic | Not Stalker/add-on |
| LIVE-03-13 | "Guides: %1$s" | Guide summary | Toggle built-in and external sources immediately | Assignable playlist |
| LIVE-03-14 | "Guide time shift: %1$s" | Signed offset | Shift own guide independently | Live playlist |
| LIVE-03-15 | "Catch-up time shift: %1$s" | Signed offset | Shift archive independently | Live non-Stalker/non-add-on |
| LIVE-03-16 | Show on Profiles: %1$s | All or n of total | Toggle one profile immediately | Multiple profiles or retained exclusion |
| LIVE-03-17 | "Move up" | Action | Move one spot earlier, no wrap | Playlist |
| LIVE-03-18 | "Move down" | Action | Move one spot later, no wrap | Playlist |
| LIVE-03-19 | "Time shift: %1$s" | Signed offset | Open shift picker | EPG, after Update now and before Enable/Disable |
| LIVE-03-20 | "Delete EPG source" | Action | Open delete confirmation | EPG |
| LIVE-03-21 | Cancel | Action | Keep the source | Confirmation |
| LIVE-03-22 | Delete | Destructive action | Delete and close | Confirmation |
| LIVE-03-23 | "Done" | Action | Close the list, changes already saved | Guide/profile assignment |

**States.** Guide list can show no other guide sources; a removed selected source closes its child dialog. Catch-up Automatic says detected time zone or “Not found yet”. Disabled is not deleted.
**Remote.** Up/Down through actions and options, OK applies. Guides and Profiles stay open while toggling. Back cancels deletion.
**Rules.** Do not apply the guide shift to replay timestamps: these offsets are independent. Move has no wrap. Provider stream format only switches links that support it.
**Settings that change it.** `logoSource`, `streamFormat`, `catchupFormat`, `guideShiftMinutes`, `catchupShiftMinutes`, `catchupTimezone`, `useEmbeddedEpg` and profile visibility.
**Code.** `ui/screens/settings/LiveTvSettingsContent.kt` `LiveTvSettingsContent` cases `PlaylistActions`, `EpgActions`, `XtreamLineup`, `CatchupZone`, `PlaylistGuideShift`, `PlaylistCatchupShift`, `EpgSourceShift`, `ConfirmDeletePlaylist`/`ConfirmDeleteEpg`; `PlaylistGuidesDialog`, `PlaylistProfilesDialog`.

### LIVE-04 Channels

**What it's for.** Browse groups, tune a preview and open full-screen.
**Opens from.** Side menu Live TV, Guide's top tabs, channel links. Back closes an overlay before restoring focus; see [top bar and entry](../../modern-interface/live-tv.md#top-bar-and-entry).
**Screenshot.** `tv-live-channels.jpg`
**Layout.** Copy [three Channels panels](../../modern-interface/live-tv.md#channels). Left group rail, center channels, right preview/now-next with show actions.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-04A | Groups | All, Favorites, Recently watched and source/custom groups | Sets channel list; playlist headings can collapse | According to display switches/content |
| LIVE-04B | Channel row | Number/logo/title; optional quality/favorite | Select/preview; another OK on current feed opens full-screen | Accessible group |
| LIVE-04C | Preview | Video, progress, current/next show and actions | Channel options, past shows, full-screen | Video is hidden if Show preview is off; Past shows only on an archive-capable channel; Options requires a selected channel |

**States.** Empty: without a source, “Add a playlist in Live TV settings”; loading: source status (or “"Loading…"”) then “Large playlists and guides can take several minutes the first time. It keeps going if you leave this screen, and next time it opens straight away.”; nonblank search with no match: “No channels match "%1$s"”; otherwise “No channels here”. An active filter takes precedence over the query, and appends filter help. One item still keeps rails. A protected group gates selection, not just play.
**Remote.** D-pad moves between and within rails. OK selects, hold OK opens options; numeric input can tune by number. Back returns through focus hierarchy.
**Rules.** If preview is off or opening full-screen on select is on, do not require two presses. A new channel chosen while time-shifted can require an explicit “leave” decision.
**Settings that change it.** [Groups & channels](../../modern-interface/live-tv.md#groups--channels); `showPreview`, `openFullscreenOnSelect`, start group and opening page.
**Code.** `livetv/mui/MuiLiveTv.kt` `MuiLiveTvScreen`, `MuiBrowse`, `CategoryRow`, `ChannelRow`, `PreviewInfo`, `muiEmptyChannelsText`.

### LIVE-05 Guide, show menu and programme information

**What it's for.** Choose a station or act on a now, upcoming or earlier listing.
**Opens from.** Live TV Guide tab or configured landing page; full-screen player has its own guide overlay. Back dismisses the selected menu and restores the cell.
**Screenshot.** `tv-live-guide.jpg` · `tv-live-show-menu.jpg` · `tv-live-program-info.jpg`
**Layout.** Use [Guide](../../modern-interface/live-tv.md#guide), [Show menu](../../modern-interface/live-tv.md#show-menu) and [Programme information](../../modern-interface/live-tv.md#programme-information). The timeline is not a fixed-width poster grid; cell width reflects time.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-05A | Top info / group and station lists / timeline | Highlight details, current time, day, rows and time cells | Move along time or between rows; tune current channel | Guide |
| LIVE-05B-01 | Watch now | Play action | Close and tune the station | No program selected or currently live |
| LIVE-05B-02 | Watch from the start | Replay action | Restart live or play the earlier program as archived, opens player if start succeeds | Real show already begun and local restart supported, or finished archival show still available |
| LIVE-05B-03 | Program info | Program information | Hand off to program-description dialog | A listing exists |
| LIVE-05B-04 | Fix Match | Match action | Hand off to matching dialog | Real listing and canFixMatch permits it |
| LIVE-05B-05 | Record | Recording action | Schedule or start the selected show | Real listing has not ended and is not already scheduled |
| LIVE-05B-06 | Cancel recording | Recording action | Cancel that schedule | Real listing has not ended and is already scheduled |
| LIVE-05B-07 | Record series | Rule action | Create rule for all episodes | Real non-placeholder listing has no rule |
| LIVE-05B-08 | Stop recording series | Rule action | Stop existing series rule | Real non-placeholder listing with an existing rule |
| LIVE-05B-09 | Record new episodes only | Rule action | Create new-airings-only rule | Real non-placeholder listing has no rule |
| LIVE-05B-10 | Remind me | Reminder action | Set reminder and close | Real upcoming listing without reminder |
| LIVE-05B-11 | Cancel reminder | Reminder action | Cancel reminder and close | Real upcoming listing with reminder |
| LIVE-05B-12 | Calendar bell | Label and state from the Calendar title-follow action | Toggle follow/Calendar inclusion | Only when a valid title bell exists |
| LIVE-05B-13 | Channel options | Channel action | Hand off to channel drawer and retain picked listing | Always |
| LIVE-05B-14 | Close | Dialog action | Dismiss the information dialog | In Program information |
| LIVE-05C | Programme information / Fix Match | Selected guide description, poster and title match choices | Read or replace the metadata match for the show | From programme menu; match only where supported |

**States.** Missing listing does not remove the station. A show replaced by a guide update is looked up again before taking action. Empty source/search/locked behavior is shared with Channels.
**Remote.** Direction keys move on the timeline, hold OK opens show options, Back restores highlighted cell. Time/row navigation in linked Guide reference.
**Rules.** Guide listings refer to the current visible station, not any hidden alternative stream. Recordings and replay use show interval, not the focused screen slot.
**Settings that change it.** [Guide display](../../modern-interface/live-tv.md#guide-1), `use24HourClock`, guide window and sources.
**Code.** `livetv/mui/MuiGuide.kt` `MuiGuide`; `livetv/mui/MuiLiveTv.kt` `MuiLiveTvScreen`; `livetv/mui/MuiGuide.kt` `MuiGuideShowMenu`, `GuideProgramDescription`; `livetv/ui/LiveTvGuideScreen.kt` `GuideFixMatch`.

### LIVE-06 Search, Tools and Live TV display

**What it's for.** Find channels or shows, filter the browser, or open management surfaces.
**Opens from.** Live TV top search or Tools; Tools › Search enters Nuvio app search from Live TV. Back restores opener. See [Search](../../modern-interface/live-tv.md#search) and [Tools](../../modern-interface/live-tv.md#right-menu-frame-and-tools).
**Screenshot.** `tv-live-tools.jpg` · `tv-live-search.jpg` · `tv-live-display.jpg`
**Layout.** Search channels is a text prompt. Tools is a right drawer. Display uses [three tabs](../../modern-interface/live-tv.md#live-tv-display), seeded with Groups or Guide according to current tab.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-06A | Search channels | Current query | Blank exits search; other queries select a Search group in Channels, or send search from Guide | Channel search prompt |
| LIVE-06-01 | Search… | App-search hint | Close Tools and open Nuvio Search with origin Guide | Tools |
| LIVE-06-02 | Live TV display | Display hint | Close Tools and open Groups tab from Channels or Guide tab from Guide | Tools |
| LIVE-06-03 | Manage groups | Visibility hint | Open group manager in place of Tools | Sources exist |
| LIVE-06-04 | Manage channels | Selected group name hint | Open channel manager in place of Tools | Selected non-Search group and sources exist |
| LIVE-06-05 | Live TV settings | Settings icon | Close Tools and open settings | Tools |
| LIVE-06-06 | Recordings | Record icon | Close Tools and open Recordings | Tools |
| LIVE-06-07 | Multiview | Grid icon | Close Tools and open Multiview | Tools |
| LIVE-06-08 | Refresh playlists and guide | Refresh icon | Close Tools and request refresh | Tools |
| LIVE-06-09 | Groups & channels | Display tab | Open group and channel display settings | Display |
| LIVE-06-10 | Guide | Display tab | Open guide display settings | Display |
| LIVE-06-11 | Look & filters | Display tab | Open backdrop and filter settings | Display |

**States.** Blank and no-match searches are distinct. “Manage channels” is absent when a Search group is selected. No account required.
**Remote.** OK opens; TV keyboard submits channel query. Back closes the active drawer/tab panel first.
**Rules.** Keep app search distinct from channel search. Query clear restores the non-search state. Refresh does not erase visibility settings.
**Settings that change it.** See [Live TV display](../../modern-interface/live-tv.md#live-tv-display) for controls and defaults.
**Code.** `livetv/mui/MuiLiveTv.kt` `MuiLiveTvScreen`; `livetv/ui/LiveTvSearch.kt` `LiveTvSearchBridge`; `livetv/mui/MuiGuideDisplay.kt` `MuiGuideDisplayPanel`.

### LIVE-07 Channel options and edit dialogs

**What it's for.** Operate on a channel, its schedule or its place in a group.
**Opens from.** Hold OK on a selected channel; Show menu › channel options; preview options. Back restores channel selection or returns from a nested editor to options.
**Screenshot.** `tv-live-channel-options.jpg` · `tv-live-channel-edit.jpg` · `tv-live-logo-picker.jpg` · `tv-live-epg-picker.jpg`
**Layout.** Use [Channel options](../../modern-interface/live-tv.md#channel-options); drawer header pairs channel logo/name with channel number. A nested form replaces the options list.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-07-01 | Add to favorites | Star action | Save to Favorites and close | Not a favorite |
| LIVE-07-02 | Remove from favorites | Star action | Remove from Favorites and close | Is a favorite |
| LIVE-07-03 | Remind me | Upcoming title | Set reminder and close | Next listing with no reminder |
| LIVE-07-04 | Cancel reminder | Upcoming title | Cancel reminder and close | Next listing with reminder |
| LIVE-07-05 | Add to Multiview | Pane icon | Queue channel and close | Always |
| LIVE-07-06 | Record | Red-dot action | Toggle immediate capture and close | Always |
| LIVE-07-07 | Schedule a recording… | Schedule hint | Open manual recording schedule | Always |
| LIVE-07-08 | Watch from the start | Replay icon | Start from beginning via live buffer or catch-up, or show replay-unavailable notice | Restart supported, wording can change by restart path |
| LIVE-07-09 | Watch full screen | Full-screen action | Close and tune full-screen | Always |
| LIVE-07-10 | Choose stream | Available stream count | Open feed list | More than one equivalent feed |
| LIVE-07-11 | Past shows | Archive hint | Open day/show chooser | Channel has catch-up |
| LIVE-07-12 | Program info | Selected/current/next title, or no hint | Open information | Always |
| LIVE-07-13 | Find and stream in Nuvio | Show title | Search or open matched title in Nuvio | Real show exists |
| LIVE-07-14 | Fix Match | Show title | Open metadata correction | Real show accepts corrections |
| LIVE-07-15 | Calendar bell | Follow action, name from Calendar state | Toggle title follow / add to Calendar | Non-placeholder real show yields a bell |
| LIVE-07-16 | Record series | Show title | Create series rule | Real show not already recording as series |
| LIVE-07-17 | Stop recording series | Show title | Stop series | Real show already recording as series |
| LIVE-07-18 | Record new episodes only | Show title | Create series rule only for new airings | Real show has no rule |
| LIVE-07-19 | Schedule a recording | Next show title | Toggle recording of the next show | Next listing exists |
| LIVE-07-20 | Remove from recently watched | Action | Remove history entry and show notice | Recents |
| LIVE-07-21 | Remove from this group | Action | Remove group membership | Custom group |
| LIVE-07-22 | Copy to group | Action | Choose destination group | Always |
| LIVE-07-23 | Copy several to group | Action | Open multi-channel picker | Always |
| LIVE-07-24 | Remove copy from this group | Action | Remove a copied placement | Channel is a copy in this group |
| LIVE-07-25 | Hide channel | Action | Hide and close | Always |
| LIVE-07-26 | Hide group “%1$s” | Group name | Hide its group and close | Nonempty group ID except Search and Recents |
| LIVE-07-27 | Manage visibility | Visibility hint | Open toggle list | Same guard as Hide group |
| LIVE-07-28 | Move channel up | Position or already first | Move one earlier | Can reorder |
| LIVE-07-29 | Move channel down | Position or already last | Move one later | Can reorder |
| LIVE-07-30 | Move to the top | Already first if at first | Move to first | Can reorder |
| LIVE-07-31 | Move to the bottom | Already last if at last | Move to last | Can reorder |
| LIVE-07-32 | Reorder channels… | Multi-move hint | Open reorder panel | Can reorder |
| LIVE-07-33 | "Sort by name (A–Z)" | Action | Alphabetize list and close | Favorites or custom group |
| LIVE-07-34 | Rename | Action | Open rename field with current name | Always |
| LIVE-07-35 | Assign EPG | Listings hint | Open guide assignment/search | Always |
| LIVE-07-36 | Change logo | Action | Open logo selection/search | Always |
| LIVE-07-37 | Change channel number | Action | Open channel number editor | Always |
| LIVE-07-38 | Reset EPG | Automatic-match hint | Clear override and commit | Always |
| LIVE-07-39 | Update playlists and EPG | Action | Refresh and show notice | Always |
| LIVE-07-40 | Live TV settings | Action | Open settings | Always |

**States.** No programme still allows tuning and editing. Ends of reorder list keep move rows but do nothing. Replay failure shows a notice and leaves viewing unchanged. For logo image-loading errors and exact picker empty copy: Check on screen.
**Remote.** Up/Down through long list; retain scroll/focus on reorder actions. OK enters edit, Back one level out.
**Rules.** Do not present a placeholder listing as a real show. A guide update may replace the target. Group copies and favorites are references, not duplicated provider subscriptions.
**Settings that change it.** Channel/group sort and per-channel display/EPG overrides.
**Code.** `livetv/mui/MuiMenus.kt` `MuiChannelOptions`, `MuiLogoPicker`, `MuiEpgPicker`, `MuiTextPrompt`, `MuiReorderMenu`; `livetv/mui/MuiChannelExtras.kt` `MuiCopyOne`, `MuiCopySeveral`, `MuiChannelVisibility`.

### LIVE-08 Group options, visibility, copy and lock

**What it's for.** Manage original groups without editing the provider and build custom groups for favorites.
**Opens from.** Hold OK on a group or playlist header; Tools › Manage groups/channels; channel options › Copy or Manage visibility. Back returns to option list and restores focus.
**Screenshot.** `tv-live-group-options.jpg` · `tv-live-visibility.jpg` · `tv-live-copy-group.jpg` · `tv-live-lock.jpg`
**Layout.** Right-side menus in [Group and playlist options](../../modern-interface/live-tv.md#group-and-playlist-options); visibility shows item-by-item state, and copy opens destination/picker lists.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-08A-01 | Clear recently watched | Action | Clear recent channels and notify | Recents |
| LIVE-08A-02 | "Add to favorite groups" | Star | Add group to favorites | Ordinary group not already favorite |
| LIVE-08A-03 | "Remove from favorite groups" | Star | Remove favorite status | Ordinary favorite group |
| LIVE-08A-04 | Pick favorites | Picker action | Choose which channels are favorites and Save | Not Favorites, Recents or Search |
| LIVE-08A-05 | Rename category | Editor | Save local group name | Ordinary group |
| LIVE-08A-06 | Move category up | Position or already first | Move one spot earlier | Can move |
| LIVE-08A-07 | Move category down | Position or already last | Move one spot later | Can move |
| LIVE-08A-08 | Move to the top | Position hint | Move to first | Can move |
| LIVE-08A-09 | Move to the bottom | Position hint | Move to last | Can move |
| LIVE-08A-10 | Reorder groups… | Multi-move hint | Open list reorder tool | Can move and multiple peers |
| LIVE-08A-11 | Sort categories | Current group order | Opens group and channel order choices | Group menu |
| LIVE-08A-12 | Copy channels to group | Copy hint | Open destination group list and copy | Not Search or Recents |
| LIVE-08A-13 | New group | Action | Name and create a group | Group menu |
| LIVE-08A-14 | Manage visibility | Visibility hint | Open group visibility picker | Group menu |
| LIVE-08A-15 | Group duplicate channels | On or Off | Toggle equivalent station grouping | Group menu |
| LIVE-08A-16 | Remove parental lock | Unlock action | Enter PIN to remove group lock | Ordinary group with existing lock and parental control enabled |
| LIVE-08A-17 | Lock with PIN | Lock action | Enable lock for group | Ordinary group with no lock and parental control enabled |
| LIVE-08A-18 | Hide category | Destructive action | Hide rather than delete | Group menu |
| LIVE-08A-19 | Delete group | Destructive action | Open confirm prompt | Custom group |
| LIVE-08A-20 | "Rename playlist…" | Edit action | Open name prompt | Playlist heading menu |
| LIVE-08A-21 | "Guide matching: On" / "Guide matching: Off" | Matching action | Toggle name matching | Add-on playlist heading menu |
| LIVE-08A-22 | "Update now" | Refresh action | Refresh that source | Add-on playlist heading menu |
| LIVE-08B | Manage groups / channels | Visible and hidden entries | Change visibility; Done exits drawer, Back returns to Tools | Manage selected scope |
| LIVE-08C | Copy to group / Copy several / New group | Destinations, selected channels and name form | Make copies; optionally create a destination first | Channel options |
| LIVE-08D | PIN prompt | Name of locked group; wrong-PIN retry | Unlock selected group upon correct entry | Protected group selection |

**States.** Hidden item can be brought back; recently watched removal doesn't hide the channel. Repeated wrong PIN keeps the prompt. Settings separately supports restoring all hidden groups or channels.
**Remote.** OK picks/toggles, hold OK opens options; Back returns to previous list or leaves lock intact.
**Rules.** New group and playlist rename commit only on confirmation. Parental control applies before showing locked group content. Show on profiles is a separate source-level visibility rule.
**Settings that change it.** `parentalPin`, playlist grouping/heading display, custom order and visibility.
**Code.** `livetv/mui/MuiLiveTv.kt` `MuiLiveTvScreen`, `MuiPlaylistHeading`; `livetv/mui/MuiCategoryOptions.kt` `MuiCategoryOptions`; `livetv/mui/MuiChannelExtras.kt` `MuiChannelVisibility`, `MuiCopyOne`, `MuiCopySeveral`; `livetv/mui/MuiCategoryOptions.kt` `MuiGroupVisibility`; `livetv/parental/ParentalControls.kt` `ParentalControls`.

### LIVE-09 Past shows, reminder and alternate streams

**What it's for.** Use provider archive, schedule a tune reminder, or select a different feed of the station.
**Opens from.** Channel options/Past shows, Guide earlier cell; upcoming show › Remind me; Choose stream or player Backups. Back returns to the same channel/show. Playback parts are in [player](player.md).
**Screenshot.** `tv-live-past-shows.jpg` · `tv-live-reminder.jpg` · `tv-live-stream-picker.jpg`
**Layout.** Use [Past shows](../../modern-interface/live-tv.md#past-shows), [Backups](../../modern-interface/player.md#backups) and [Reminder pop-up](../../modern-interface/player.md#reminder-pop-up). Grouped station picker and retry overlay are distinct: the former is a list of equivalent feeds, not a schedule.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-09A | Past shows / show menu | Days of replayable listings | Select plays archive; hold opens show actions, including title discovery where available | Catch-up channel |
| LIVE-09B | Remind me / Cancel reminder / reminder pop-up | Programme and channel | Schedule/cancel; at the popup choose tune or dismiss | Future programme / firing reminder |
| LIVE-09C | Choose stream / Backups | Equivalent station feeds | Tune chosen feed or show alternatives during playback | Equivalent sources available |
| LIVE-09D | Leave paused confirmation | Current local buffer position will be lost | Keep current or leave and tune | Attempt to change channel while behind live/paused |

**States.** A provider may advertise replay but return no archive; an archive item can't be played after its availability window. No equivalent feed means no Choose stream row. Reminder can be cancelled without stopping current playback.
**Remote.** D-pad navigates listings and chooser; OK selects. Back dismisses without committing tune. Firing reminder focus and timeout follow the linked Android TV reference.
**Rules.** A provider's archive and the temporary local live buffer are separate. Keep the original station identity when switching a backup feed.
**Settings that change it.** Catch-up format/zone/shift, grouped station choices, backup order, preview/full-screen preference.
**Code.** `livetv/mui/MuiChannelExtras.kt` `MuiArchiveSheet`; `livetv/ui/GuideStations.kt` `GroupedGuideChannelPicker`; `livetv/mui/MuiLiveTv.kt` `MuiLiveTvScreen`; `livetv/mui/MuiReminderPopup.kt`; `livetv/reminders/LiveTvReminderHost.kt`; `livetv/data/CatchupUrlBuilder.kt`.

### LIVE-10 Multiview workspace, source picker and layout picker

**What it's for.** Watch one to four feeds in panes with one audible at a time.
**Opens from.** Tools, channel queue or sports; in the workspace open Streams or select a pane. Back closes picker, then full-pane mode, then returns to origin (see [Multiview](../../modern-interface/player.md#multiview)).
**Screenshot.** `tv-live-multiview.jpg` · `tv-live-multiview-source.jpg` · `tv-live-multiview-layout.jpg`
**Layout.** The linked look defines the 1280 canvas. A pane hosts picture, focus ring and overlay; the chip bar is separate. Layout dialog is full-window with a dim 15% scrim and right rail with 10 dp outer padding; `PickerWidth − 30 dp`.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-10A | Streams, layout, Full screen / All panes, Exit | Top control bar | Select sources/layout, enlarge/restore, exit | Workspace |
| LIVE-10B | Panes and sound | Selected pane, channel/program, error or empty instruction; sound pane number / Paused | Tune/select; focus chooses audio; pause/resume audio | Workspace |
| LIVE-10C | Channel/game picker | Group rows, provider/channel rows, games and alternative streams | Select replacement; support for live TV and sports content | From Streams, empty or edited pane |
| LIVE-10D | Layout picker | One screen Full screen; Two screens Side by side or Stacked; Three screens Two top, one wide / One wide, two below / Big left; Four screens 2 × 2 / One wide, three below | Apply and close | Layout chip |

**States.** Empty pane shows pick-channel or pick-game instruction. Error offers another game or stream and, when known, names next candidate and additional count. Sound can be paused independently; full-screen shows “Back” hint for all panes.
**Remote.** Arrows select panes; hold OK toggles full screen, OK on empty chooses a source. In full-pane mode Up enters bar, Down opens editor, Left/Right flips eligible panes. Menu is handled. Layout picker focuses current layout after 60 ms.
**Rules.** Show clock refreshes every 30 s; leftover OK press suppression uses 300 ms. Separate layout, temporary full pane and playback state. Capacity follows layout, at most four.
**Settings that change it.** `MultiviewLayoutMemory`, `MultiviewHdrWindowMemory`, `MultiviewCollapseMemory`, backdrop/panel choices.
**Code.** `livetv/multiview/MultiviewScreen.kt` `MultiviewScreen`, `MultiviewReturn`; `MultiviewPicker.kt` `MultiviewChannelPicker`, `MultiviewLayoutPicker`, `MULTIVIEW_LAYOUT_CHOICES`; `MultiviewDesign.kt` `MultiviewPane`.

### LIVE-11 On Demand — browse, playlist, folders, title actions

**What it's for.** Browse movies and series imported from IPTV playlists, not live broadcasts or the app's add-on catalog.
**Opens from.** On Demand side menu or attached Home tab; Back leaves See all, folder or menu first, then opens side menu. Search can include On Demand results.
**Screenshot.** `tv-live-on-demand.jpg` · `tv-live-od-playlist.jpg` · `tv-live-od-folder.jpg` · `tv-live-od-see-all.jpg` · `tv-live-od-title-menu.jpg`
**Layout.** Same shell/layout choice as Home; “Tidy” merges clutter into folders. Playlist picker popup is 340 dp wide with 18 dp radius, 10 dp pad, 4 dp list gaps, 52 dp rows (14 dp inner pad), 8 dp under button. On Demand card/folder menu is 460 dp wide; See all has 36 dp side / 56 dp bottom coat edges.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-11A | On Demand rows, Continue Watching, Tidy | Playlist catalogs/home rows and folders; artwork | Open detail or folder, resume, switch presentation | Catalog lives in an enabled import |
| LIVE-11B | Show from / All playlists | Filter list and per-source availability | Restrict listing or remove filter | Playlist button |
| LIVE-11C | See all / sort | Group's cards and default or current sort | Page within one category, pick sort or use default | Category/link |
| LIVE-11D | Card or folder menu | Fix Match / Manage groups, or Hide / Manage groups | Change match, hide whole folder, or manage group choices | Hold OK on corresponding card |
| LIVE-11E | Adult unlock | PIN prompt | Unlock protected On Demand content | Adult group gated |
| LIVE-11F | Search / title / playback source | Imported tiles with movie/episode links | Open Nuvio details, select playlist source and play; distinguish playlist download actions | Valid matches |

**States.** Empty catalog: “Nothing to show yet” / “Turn on On Demand for a playlist in Settings → Live TV & extras → Channels & playlists, or show some groups with the settings button.”. Empty open folder: “Nothing here from your playlists”. Incorrect PIN: “Incorrect PIN.”. Hero samples are capped, not every title painted at once.
**Remote.** Arrows browse rows/cards; hold OK for menu, OK opens, Back clears the child state before leaving.
**Rules.** Folder hero uses up to eight backdrops from first six of each row. Tidy hero candidates up to 40 from first eligible row, ordinary hero from first six titles of six rows with duplicate IDs removed. A Fix Match is not an edit to the provider title.
**Settings that change it.** Playlist `importVod`; Home layout; Adult protection; On Demand landing/menu choice, sort by group/default and hidden groups.
**Code.** `livetv/ondemand/OnDemandHomeScreen.kt` `OnDemandHomeScreen`, `PlaylistPicker`, `PlaylistChoiceRow`, `FixMatchFor`; `OnDemandSeeAll.kt` `OnDemandSeeAll`; `MuiTidyPage.kt` `MuiTidyHeader`, `MuiTidyBody`, `tidyCardSize`; `OnDemandSearch.kt` `OnDemandSearchRow`; `OnDemandStreams.kt` `OnDemandStreams`.

### LIVE-12 Playlist Downloads

**What it's for.** Save imported movies/episodes locally and manage the files. This is separate from a live recording and NuTube/Music downloads.
**Opens from.** Download action on playlist source and Downloads › playlist downloads; Back returns from a show folder or action first.
**Screenshot.** `tv-live-od-downloads.jpg`
**Layout.** Modern 1280 scale when Modern mode is active; art cards, rows for active work and grouped episode pages. Download show expands into episode stills/rows, not another copy of the home catalog.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-12A | Downloading now | Download title, progress, cancel/menu | Open actions or confirm cancel | Active transfer |
| LIVE-12B | Saved cards / show page | Poster, episode metadata/status | Play complete local item; open series folder | Saved item/show |
| LIVE-12C | Cancel / Remove / Move | Confirmation or location picker | Cancel task, remove download, choose destination | Eligible item |

**States.** Unknown total yields zero calculated progress, not an invented percentage. A failure is not Complete. For platform folder picker appearance: Check on screen.
**Remote.** OK chooses card or button; Back dismisses the active sheet/folder. Retain the source item when a cancellation dialog is dismissed.
**Rules.** Percentage is `(bytes / total × 100)` truncated and clamped to 0–100; zero if total is absent. Group shows from episode identity, not poster URL.
**Settings that change it.** Download destination; Modern interface mode.
**Code.** `livetv/ondemand/PlaylistDownloadsScreen.kt` `PlaylistDownloadsScreen`, `DownloadingNowCard`, `DownloadPosterCard`, `DownloadRow`, `DownloadShowPage`, `groupShows`, `percent`; `PlaylistDownloadActions.kt`; `PlaylistDownloadFolderPicker.kt`.

### LIVE-13 Live TV display — individual controls

**What it's for.** Adjust the shared browser and the guide without leaving Live TV.
**Opens from.** Tools › Live TV display. Back in a nested view returns to its parent tile; other Back closes to Live TV Tools focus.
**Screenshot.** `tv-live-display-built-in.jpg` · `tv-live-display-info-parts.jpg` · `tv-live-display-filters.jpg`
**Layout.** See [Live TV display geometry](../../modern-interface/live-tv.md#live-tv-display). Drawer width 620 dp. Tiles are in two columns, ordered left then right. Groups & channels and Guide share the first two opening tiles.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| LIVE-13-01 | Starting page | Guide by default | Cycle guide, channels, last-used | Groups or Guide |
| LIVE-13-02 | Starting group | Last by default | Cycle last, favorites, default | Groups or Guide |
| LIVE-13-03 | Group icons | On by default | Show group icons | Groups |
| LIVE-13-04 | Channel counts | On by default | Show group counts | Groups |
| LIVE-13-05 | Group by playlist | On by default | Show grouped playlist headings | Groups |
| LIVE-13-06 | Built-in groups | Summary of visible groups | Open built-in groups submenu | Groups |
| LIVE-13-07 | "Favorites" | On by default | Show Favorites group | Built-in groups |
| LIVE-13-08 | Recents | On by default | Show recently watched group | Built-in groups |
| LIVE-13-09 | All channels | On by default | Show all channels group | Built-in groups |
| LIVE-13-10 | Channel numbers | On by default | Show numbers | Groups |
| LIVE-13-11 | Number 1, 2, 3… | Off by default | Use sequential numbering | Groups |
| LIVE-13-12 | Channel logos | On by default | Show logos | Groups |
| LIVE-13-13 | Channel names | On by default | Show names | Groups |
| LIVE-13-14 | Two-line names | Off by default | Wrap channel name | Groups |
| LIVE-13-15 | Quality badges | On by default | Show quality badges | Groups |
| LIVE-13-16 | Favorite star | On by default | Show star on Guide rows | Groups |
| LIVE-13-17 | Catch-up icon | On by default | Show catch-up mark on Guide cells | Groups |
| LIVE-13-18 | Show info panel | On by default | Show programme information section | Guide |
| LIVE-13-19 | Info panel artwork | On by default; off when Poster is in hidden info parts | Toggle artwork | Guide |
| LIVE-13-20 | 24-hour clock | Off by default | Use 24-hour clock | Guide |
| LIVE-13-21 | Poster | On by default | Use poster images | Guide |
| LIVE-13-22 | Smaller top | Off by default | Use shorter information header | Guide |
| LIVE-13-23 | Info panel parts | All 8 or n / 8 | Open info rows selector | Guide |
| LIVE-13-24 | Channel name & logo | Switch | Toggle channel part | Info parts |
| LIVE-13-25 | Tags | Switch | Toggle tags | Info parts |
| LIVE-13-26 | Show title | Switch | Toggle title | Info parts |
| LIVE-13-27 | Start – end time | Switch | Toggle time | Info parts |
| LIVE-13-28 | Time left | Switch | Toggle time remaining | Info parts |
| LIVE-13-29 | Category | Switch | Toggle category | Info parts |
| LIVE-13-30 | Progress bar | Switch | Toggle progress | Info parts |
| LIVE-13-31 | Description | Switch | Toggle description | Info parts |
| LIVE-13-32 | Visible time slots | Auto by default | Change horizontal count of half-hour columns | Guide |
| LIVE-13-33 | Guide rows | Auto by default | Change visible row count | Guide |
| LIVE-13-34 | Two-line programme titles | Off by default | Permit two-line programme titles | Guide |
| LIVE-13-35 | Preview window | On by default | Show preview video | Guide |
| LIVE-13-36 | Detailed rows | Off by default | Use detailed station rows | Guide |
| LIVE-13-37 | Episode numbers | On by default | Include season/episode identifiers | Guide |
| LIVE-13-38 | Playlist name | On by default | Show source name in info | Guide |
| LIVE-13-39 | Background color | Auto by default | Cycle backdrop | Look & filters |
| LIVE-13-40 | Language | Current language | Filter channel rows to selected language | Look & filters |
| LIVE-13-41 | Provider listings | All by default | Filter to all, available, missing or placeholders | Look & filters |
| LIVE-13-42 | Include unknown languages | On by default | Keep channels without a recognized language | Look & filters |
| LIVE-13-43 | Clear filters | On when a filter is active | Reset session filters to defaults | Look & filters |
| LIVE-13-44 | All Live TV settings | Action | Close drawer and open settings | Look & filters |

**States.** A checked tile is on. Read-only/sync-limited hints are rendered beside applicable settings. Clearing filters does not refresh or remove any source.
**Remote.** Left/Right choose the next tile in a row or step a value tile; Up/Down move between rows; OK toggles or opens the selection/subview; Back closes the deepest subview first. First nested tile takes focus; closing nested view returns to its launch tile.
**Rules.** Save display configuration separately from session guide filters. With no saved opening group, uses **Last group** because the legacy remember-group fallback is on; with legacy off, uses **Default group**. The no-preference hidden-info string is empty, so all eight parts are enabled. The artwork switch uses the same hidden-part storage as information toggles. Timestamp display does not alter provider times.
**Settings that change it.** The source writes `live/open_live_tv_tab`, `live/open_group`, `live/guide_info_hidden`, `live/guide_backdrop` and row-specific display preferences. `GuideChannelFilters` stores display-only state independently.
**Code.** `livetv/mui/MuiGuideDisplay.kt` `MuiGuideDisplayPanel`; `livetv/data/LiveTvPreferences.kt` `buildSettings` (including legacy opening-group fallback); `livetv/model/LiveTvModels.kt` `LiveTvSettings`, `GuideTimeSlots`, `GuideRowCounts`; `livetv/model/GuideChannelFilters.kt` `GuideChannelFilters`, `GuideListings`.

**Coverage check.** Individual display controls LIVE-13; Sources and transfer/add-on entry LIVE-01; add/edit and provider pickers LIVE-02; actions, deletion, guides/profile/offset pickers LIVE-03; Channels LIVE-04; Guide/show/details/match LIVE-05; search, display and tools LIVE-06; edit/reorder/logo/EPG LIVE-07; group/playlist headings, copy, visibility and PIN LIVE-08; archive/reminder/choose-stream/leave-paused LIVE-09; multiview/workspace/source/layout LIVE-10; On Demand picker/catalog/folder/sort/match/PIN LIVE-11; playlist downloads/show/actions/destination LIVE-12. Dedicated settings, Sports, recordings and playback controls are cross-references, not omissions.

## Still to check

- `LIVE-02` — Expand source-specific provider-field choices and errors into exact rows, including Stalker advanced fields.
- `LIVE-03` — Verify source actions and guide-selection, offset and delete dialogs one control at a time.
- `LIVE-04` — Verify Classic Channels focus and empty states.
- `LIVE-05` — Verify Classic Guide programme and channel actions, focus return, and playback error copy.
- `LIVE-07` — Verify exact channel edit and visibility submenu labels and conditions.
- `LIVE-08` — Separate each group copy, hide, PIN and favorites picker action; verify ordering.
- `LIVE-09` — Check on screen where the pause/leave prompt lands after return.
- `LIVE-10` — Verify Multiview picker, per-pane controls and failure actions.
- `LIVE-11` — Verify On Demand nested layout, filters, actions and failure copy.
- `LIVE-12` — Separate cancel, remove and move confirmations; check the OS folder picker on screen.
- `LIVE-13` — Split numeric layout, background and listing filter choices into individual rows.
