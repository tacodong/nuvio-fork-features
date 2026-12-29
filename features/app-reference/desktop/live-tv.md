# Desktop Live TV

Source `3f7e7117d`. See [TV reference](../android-tv/live-tv.md) for corresponding IDs; [Modern Live TV](../../modern-interface/live-tv.md) and [tokens](../../modern-interface/tokens.json) describe look and sizes, not Desktop interactions. In citations, `ui/` and `mui/` belong to the `com.nuvio.app.features.livetv` package under `composeApp/src/{commonMain,desktopMain}/kotlin/`.

### LIVE-01 Playlists & guides

**Screenshot.** [`desktop-live-tv-sources.jpg`](images/desktop-live-tv-sources.jpg)

![Desktop: live tv sources](images/desktop-live-tv-sources.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-01A | Different | Native backup file picker is the verified Desktop transfer surface; do not substitute TV phone-pairing for it. | `ui/LiveTvSettingsPage.kt`: `LiveTvSettingsBody`; `LiveTvBackupFilePicker.desktop.kt` |
| LIVE-01B | Same | Click a playlist row to open that source's actions. | `LiveTvSettingsBody`, `ActionsDialog` |
| LIVE-01C | Same | Separate M3U, Xtream, Stalker and Add from add-on entries. Add-on chooser installs a selected playable source, not an XMLTV file. | `LiveTvSettingsPage.kt`: `AddFromAddonDialog`, `M3uForm`, `XtreamForm`, `StalkerForm` |
| LIVE-01D | Different | Add/edit EPG can take XMLTV URL or local file. Existing guide row opens guide actions. | `LiveTvSettingsPage.kt`: `EpgForm`, `LiveDialog.EpgActions` |
| LIVE-01E | Same | Refresh all source data without discarding profile membership or per-source settings. | `LiveTvSettingsBody`, `LiveTvRepository` |

### LIVE-02 Add/edit sources

**Screenshot.** [`desktop-live-tv-add-m3u.jpg`](images/desktop-live-tv-add-m3u.jpg) · `desktop-live-tv-add-xtream.jpg` · `desktop-live-tv-add-stalker.jpg` · `desktop-live-tv-add-epg.jpg`

![Desktop: live tv add m3u](images/desktop-live-tv-add-m3u.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-02-01 | Same | Name initialized from existing source; empty new value can use source default. | `LiveTvSettingsPage.kt`: source forms |
| LIVE-02-02 | Same | Playlist URL field in M3U form. | `M3uForm` |
| LIVE-02-03 | Same | Server field in Xtream form. | `XtreamForm` |
| LIVE-02-04 | Same | Portal URL requires http/https, host and no credentials in URL. | `StalkerForm` |
| LIVE-02-05 | Same | Provider MAC trims, normalizes dashes to colons and uppercases, then requires six byte pairs. | `StalkerForm` |
| LIVE-02-06 | Same | Guide (EPG) link (optional), only in add form. | `M3uForm`, `XtreamForm`, `StalkerForm` |
| LIVE-02-07 | Same | Xtream Username. | `XtreamForm` |
| LIVE-02-08 | Different | Xtream Password field uses secret field when Hide logins is on. | `XtreamForm`, `StalkerSecretField` |
| LIVE-02-09 | Same | Optional User agent for M3U, Xtream and remote EPG; not an editable Stalker input. | `M3uForm`, `XtreamForm`, `StalkerForm`, `EpgForm` |
| LIVE-02-10 | Same | Optional Xtream backup servers; parse and reject invalid list. | `XtreamForm`, `XtreamBackupHosts.parse` |
| LIVE-02-11 | Same | Stalker advanced device options initially collapsed; scroll form body up to 480 dp. | `StalkerForm` |
| LIVE-02-12 | Same | Optional Stalker username. | `StalkerForm` |
| LIVE-02-13 | Same | Optional masked Stalker password. | `StalkerForm` |
| LIVE-02-14 | Missing | No Box type control in Desktop Stalker form. | `StalkerForm` |
| LIVE-02-15 | Same | Optional serial number. | `StalkerForm` |
| LIVE-02-16 | Same | Optional secret device ID. | `StalkerForm` |
| LIVE-02-17 | Same | Optional secret device ID 2. | `StalkerForm` |
| LIVE-02-18 | Same | Optional secret signature. | `StalkerForm` |
| LIVE-02-19 | Same | Provider time zone defaults to UTC. | `StalkerForm` |
| LIVE-02-20 | Same | Language defaults to en. | `StalkerForm` |
| LIVE-02-21 | Same | Include channels defaults On in new Xtream/Stalker form. | `XtreamForm`, `StalkerForm` |
| LIVE-02-22 | Different | Sports-only action is in applicable source context, not a universal add-form row. | `LiveDialog.PlaylistActions` |
| LIVE-02-23 | Same | Stalker Load built-in guide defaults On. | `StalkerForm` |
| LIVE-02-24 | Same | Playlist-linked guide defaults On. | `M3uForm`, `XtreamForm` |
| LIVE-02-25 | Same | On Demand import defaults On for new M3U/Xtream/Stalker sources. | `M3uForm`, `XtreamForm`, `StalkerForm` |
| LIVE-02-26 | Different | XMLTV URL and User agent hide after local file selection. See D-LIVE-01. | `EpgForm` |
| LIVE-02-27 | Same | Cancel closes, keyboard Escape also dismisses native form. | `DialogSurface`, source forms |
| LIVE-02-28 | Same | Save validates form and applies source configuration. | `M3uForm`, `XtreamForm`, `StalkerForm`, `EpgForm` |

Click or Tab to inputs, use OS text editing keys and mouse for switches. Advanced content scrolls independently of the footer. Closing is not saving. An EPG is guide data; it does not add channels.

### LIVE-03 Source actions and offsets

**Screenshot.** `desktop-live-tv-source-actions.jpg` · `desktop-live-tv-source-guides.jpg` · `desktop-live-tv-source-profiles.jpg` · `desktop-live-tv-source-offset.jpg` · `desktop-live-tv-source-delete.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-03-01 | Same | Edit approved source, checking Hide logins before configuration. | `LiveTvSettingsPage.kt`: playlist/EPG actions |
| LIVE-03-02 | Same | Xtream lineup override displays provider or M3U depending stored URL. | `XtreamLineupForm` |
| LIVE-03-03 | Same | Update now refreshes selected source, closes menu. | `LiveDialog.PlaylistActions`, `LiveDialog.EpgActions` |
| LIVE-03-04 | Same | Sports-only / restore action changes eligible source scope. | `LiveDialog.PlaylistActions` |
| LIVE-03-05 | Same | Disable active source. | Playlist/EPG actions |
| LIVE-03-06 | Same | Enable inactive source. | Playlist/EPG actions |
| LIVE-03-07 | Different | “Delete” opens named destructive confirmation. | `LiveDialog.DeletePlaylist`, `ConfirmDialog` |
| LIVE-03-08 | Same | Toggle guide matching when exposed for source. | `LiveDialog.PlaylistActions` |
| LIVE-03-09 | Same | Toggle EPG versus playlist logo priority. | `LiveDialog.PlaylistActions` |
| LIVE-03-10 | Same | Stream format row shows saved format. | `LiveDialog.PlaylistActions` |
| LIVE-03-11 | Same | Catch-up time zone picker independent of Guide display; automatic can indicate detected server zone or not found. | `LiveDialog.CatchupZone` |
| LIVE-03-12 | Same | Replay link choice Automatic, Always HLS or Always TS. | `LiveDialog.PlaylistActions` |
| LIVE-03-13 | Same | Guide assignment row shows all vs count; opens separate guide checklist. | `PlaylistGuidesDialog` |
| LIVE-03-14 | Same | Shift listings for this playlist, not archive timestamps. | Guide shift dialog |
| LIVE-03-15 | Same | Shift replay timestamps for this playlist, not displayed EPG. | Catch-up shift dialog |
| LIVE-03-16 | Different | Desktop profile action can apply to this profile or open profile checklist, with all/count summary. | `PlaylistProfilesDialog` |
| LIVE-03-17 | Same | Move source up where reorder action offered. | Playlist actions |
| LIVE-03-18 | Same | Move source down where reorder action offered. | Playlist actions |
| LIVE-03-19 | Same | Time shift for external EPG source. | EPG shift dialog |
| LIVE-03-20 | Different | Delete action is shared label on EPG menu and targets named guide. | `LiveDialog.DeleteEpg` |
| LIVE-03-21 | Same | Cancel confirmation without changing sources. | `ConfirmDialog` |
| LIVE-03-22 | Same | Confirm deletion only for selected source. | `ConfirmDialog` |
| LIVE-03-23 | Same | Done closes the guide selection list. | `PlaylistGuidesDialog` |

### LIVE-04 Channels

**Screenshot.** [`desktop-live-tv-channels.jpg`](images/desktop-live-tv-channels.jpg) · `desktop-live-tv-channels-preview.jpg`

![Desktop: live tv channels](images/desktop-live-tv-channels.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-04A | Different | Left group rail after app navigation. Groups use weight 260, rows 48 dp; click selects and scrolls channel list to top. Secondary action opens category options. | `mui/MuiLiveTv.kt`: `MuiBrowse`, `CategoryRow` |
| LIVE-04B | Different | Middle channel list weight 458, 52 dp rows, 3 dp gaps, scrollbar. Click/Enter chooses; context action opens channel menu. An enabled preview starts on first choice of a different channel, then choosing the current preview goes fullscreen. | `MuiBrowse`, `ChannelRow`; `MuiKit.kt`: `MuiFocusBox` |
| LIVE-04C | Different | Right preview/info column weight 387; 16:9 picture. Playing preview wins over highlighted channel, then first row fallback. Current/next program, times and progress below. Preview requires desktop capability and enabled setting. Pointer motion refreshes preview activity. | `MuiBrowse`, `PreviewInfo`, `rememberMuiPreview` |

17 dp gaps between columns. Empty search differs from empty group; Update now appears when provided. Use wheel/scrollbar on list and common focus traversal. Screen check: preview behavior on each supported Desktop engine/window renderer.

### LIVE-05 Guide and programme menus

**Screenshot.** [`desktop-live-tv-guide.jpg`](images/desktop-live-tv-guide.jpg) · [`desktop-live-tv-guide-program.jpg`](images/desktop-live-tv-guide-program.jpg) · `desktop-live-tv-guide-information.jpg`

![Desktop: live tv guide](images/desktop-live-tv-guide.jpg)

![Desktop: live tv guide program](images/desktop-live-tv-guide-program.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-05A | Different | Full-width desktop Guide with toolbar, clock, day/Now/previous-next steps and optional group rail. Rows 64 dp, ruler 42/46 dp, variable 3.4–6.5 dp/min. Names take 26% clamped 190–330 dp, detailed 34% clamped 230–420 dp; without names use icon/number/badge widths. | `mui/MuiGuide.kt`: `MuiGuide`, `GuideGroupColumn`, `GuideCellBox` |
| LIVE-05B-01 | Different | **Play** (footer) only while selected programme is live. Click/focused activation tunes live and closes; Enter on the grid cell does the same. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog`; `MuiGuide.kt`: `GuideCell` |
| LIVE-05B-02 | Different | **Watch from the beginning** if live or **Replay** if ended, only when replay callback exists. Click/focused activation closes and plays archive; Enter on ended replayable cell replays directly. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog`; `MuiGuide.kt`: `GuideCell` |
| LIVE-05B-03 | Different | Grid left click or Space opens full details; grid right-click opens a smaller programme popup whose initially focused **Options** opens full details. | `MuiGuide.kt`: `GuideCell`, `MuiGuideShowMenu`; `MuiProgramInfoDialog.kt` |
| LIVE-05B-04 | Different | **Fix match** in the small popup if not an event-schedule item and title lookup is eligible; in full details also requires the title-opening callback. Click/focused activation opens match picker. | `MuiProgramInfoDialog.kt`; `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-05 | Different | **Record** when not scheduled, not schedule-derived or placeholder, and still running/upcoming or archive is replayable. Click/focused activation saves, shows scheduler notice, then closes. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-06 | Same | **Cancel recording** under same eligibility as Record, when this airing is already scheduled. Click/focused activation cancels and closes. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-07 | Same | **Record series** unselected when recordable and no series rule; click/focused activation adds an all-airings rule and closes. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-08 | Different | **Record series** selected (same label) when recordable and matching rule exists; click/focused activation removes that rule and closes. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-09 | Different | **New episodes only** when recordable and no matching rule. Click/focused activation creates new-only rule, shows notice and closes. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-10 | Different | **Remind me** on upcoming non-schedule-derived entry with no reminder. Click/focused activation sets selected state and requests notices; no unconditional close. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-11 | Different | **Reminder set** on upcoming non-schedule-derived entry with existing reminder. Click/focused activation clears selected state; remains open. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05B-12 | Same | Calendar toggle exists when `rememberCalendarLiveBell` supplies it. See four distinct labels below; click/focused activation toggles entry without closing. | `CalendarLiveBell.kt`: `CalendarLiveBellChip` |
| LIVE-05B-13 | Different | Channel-name cell has its own right-click channel menu; **More** there delegates to full channel actions. No inline channel-options row in programme popup. | `MuiGuide.kt`: `channelMenu`; `MuiChannelOptions.kt` |
| LIVE-05B-14 | Same | **Close** in both popup and full dialog. Click/focused activation or Escape dismisses. | `MuiProgramInfoDialog.kt`; `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| LIVE-05C | Different | Small popup is 680 dp, opens on programme right-click, starts focused on **Options**, shows times, description (six lines), up to eight listed people. Full dialog height capped at window height minus 48 dp and has a scrollable body. | `MuiProgramInfoDialog.kt`; `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |

Grid hover updates selection. Left click focuses the cell and then opens full details. Space does the details action; Enter/Numpad Enter plays during airing, replays an eligible past airing, otherwise opens details. Secondary click opens the small popup, not the full dialog. A focused Direction Center held for 500 ms can dispatch that context action; Enter is intercepted by the cell even though shared MUI controls accept it. Individual dialog actions have no secondary-click action. PageUp/PageDown jump time. Narrow toolbar threshold 330 dp measured room; compact header 104 dp vs 156 dp. At widths ≤90 dp hide time, below 165 dp show start only; replay icon needs 96 dp, and LIVE/New tags 145 dp.

### D-LIVE-05D Full Guide options and popup-specific actions

**Screenshot.** `desktop-live-tv-program-options.jpg`. Full-dialog chip order: Find, Fix match, Calendar, reminder, recording, series, new-only. Footer order: Close, alternatives, replay/start-over, play. Future/recordable items show “Keep Nuvio+IPTV open (minimized is fine).” Event-schedule entries can show “From event schedule” or “From event schedule · End time estimated”.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-LIVE-05D1 | Desktop popup label | **Play from archive** before **Options** if `isReplayable`; activate to close and play selected broadcast. | `MuiProgramInfoDialog.kt` |
| D-LIVE-05D2 | Desktop popup label | **Options** always in popup; click or focused Enter opens full details. | `MuiProgramInfoDialog.kt` |
| D-LIVE-05D3 | Additional action | **Find in Nuvio** on findable full-dialog title; activate to open clear match or picker. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| D-LIVE-05D4 | Busy state | **Finding…** during lookup; repeat activation ignored. | `LiveTvGuideScreen.kt`: `ProgramDetailsDialog` |
| D-LIVE-05D5 | Explicit state | **Put this airing on Calendar** when eligible movie airing is not included; activate to include. | `CalendarLiveBell.kt`: `CalendarLiveBellChip` |
| D-LIVE-05D6 | Explicit state | **Remove this airing** when eligible movie airing is included; activate to remove. | `CalendarLiveBell.kt`: `CalendarLiveBellChip` |
| D-LIVE-05D7 | Explicit state | **Follow on Calendar** when eligible series is not followed; activate to follow. | `CalendarLiveBell.kt`: `CalendarLiveBellChip` |
| D-LIVE-05D8 | Explicit state | **Following on Calendar** when eligible series is followed; activate to unfollow. | `CalendarLiveBell.kt`: `CalendarLiveBellChip` |
| D-LIVE-05D9 | Additional action | **Check alternatives** when at least two station candidates exist; click/focused activation closes full details and opens feed-check dialog. | `LiveTvGuideScreen.kt`: `CurrentGuideStationProbeHost`, `ProgramDetailsDialog` |

### LIVE-06 Search and Tools

**Screenshot.** [`desktop-live-tv-search.jpg`](images/desktop-live-tv-search.jpg) · [`desktop-live-tv-tools.jpg`](images/desktop-live-tv-tools.jpg) · `desktop-live-tv-display.jpg`

![Desktop: live tv search](images/desktop-live-tv-search.jpg)

![Desktop: live tv tools](images/desktop-live-tv-tools.jpg)
**Input.** In **Live TV** › **Tools**, left-click or focused Enter/Numpad Enter activates a row; right-click has no alternative action. Escape or outside click dismisses. Search, display, available standard actions and available additional actions appear in that order. **Live TV display** opens **Guide** from Guide, otherwise **Groups & channels**; its tabs use the same click/focused Enter and no secondary action.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-06A | Different | Left-click the search field, type to filter; results replace channel rows. Search surface can be closed to clear query. | `MuiSearch.kt`, `MuiLiveTv.kt`: `MuiBrowse`; `LiveTvScreen.kt` |
| LIVE-06-01 | Different | **Search…** with hint “Channels, shows and On Demand”; shown when the host provides Search; activates search toggle rather than the TV programme's app-search bridge. | `MuiLiveTv.kt`: `MuiScaffold`; `LiveTvScreen.kt`; `LiveTvGuideScreen.kt` |
| LIVE-06-02 | Same | **Live TV display**, hint “Groups, channels, guide and look”; always in Tools; opens display. | `MuiLiveTv.kt`; `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel` |
| LIVE-06-05 | Same | **Live TV settings**; Channels always, Guide when callback is supplied; closes Tools and opens settings. | `MuiLiveTv.kt`; `LiveTvScreen.kt`; `LiveTvGuideScreen.kt` |
| LIVE-06-06 | Same | **Recordings**; Channels if not already using main menu, Guide when callback is supplied; closes Tools and opens route. | `MuiLiveTv.kt`; `LiveTvScreen.kt`; `LiveTvGuideScreen.kt` |
| LIVE-06-07 | Same | **Multiview**; only if platform supports it (Guide also requires callback); closes Tools and opens workspace. | `MuiLiveTv.kt`; `LiveTvScreen.kt`; `LiveTvGuideScreen.kt` |
| LIVE-06-08 | Different | **Update now**; only with sources; closes Tools and starts forced refresh. | `MuiLiveTv.kt`; `LiveTvScreen.kt`; `LiveTvGuideScreen.kt` |
| LIVE-06-03 | Different | **Manage groups and channels** on Channels with sources; opens shared manager. Use its **Groups** tab, not a dedicated Tools row. | `LiveTvScreen.kt`: `modern` actions |
| LIVE-06-04 | Different | Same **Manage groups and channels** entry; use its **Channels** tab. No dedicated **Manage channels** Tools row. | `LiveTvScreen.kt`: `modern` actions |
| D-LIVE-06A1 | Additional entry | **Sports** in Channels when enabled and main menu not in use; opens Sports. | `LiveTvScreen.kt`: `modern` actions |
| D-LIVE-06A2 | Additional entry | **Calendar** in Channels when main menu not in use; opens Calendar. | `LiveTvScreen.kt`: `modern` actions |
| D-LIVE-06A3 | Additional entry | **On Demand** in Channels when shown and main menu not in use; opens On Demand. | `LiveTvScreen.kt`: `modern` actions |
| D-LIVE-06A4 | Additional entry | **NuTube** in Channels when videos shown and main menu not in use; opens NuTube. | `LiveTvScreen.kt`: `modern` actions |
| D-LIVE-06A5 | Additional entry | **Music** in Channels when Music shown and main menu not in use; opens Music. | `LiveTvScreen.kt`: `modern` actions |
| D-LIVE-06A6 | Additional entry | **Select channels** in Guide when channels exist and not in show-search; opens channel-copy selection. | `LiveTvGuideScreen.kt`: `modern` actions |
| LIVE-06-09 | Same | **Groups & channels**; always on display top level; switches to group/channel controls. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel` |
| LIVE-06-10 | Same | **Guide**; always on display top level; switches to timeline controls. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel` |
| LIVE-06-11 | Same | **Look & filters**; always on display top level; switches to backdrop/filter controls. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel` |

**English source.** These labels use the shared `composeResources/values` plus Desktop `composeResources/values` for `mui_*`; `desktop-string-overrides.txt` does not alter the menu labels above. The management hint is overridden to “Drag the handle to reorder. The eye shows or hides. Click a group to rename it.”

### LIVE-07 Channel options and edit dialogs

**Screenshot.** [`desktop-live-tv-channel-options.jpg`](images/desktop-live-tv-channel-options.jpg)

![Desktop: live tv channel options](images/desktop-live-tv-channel-options.jpg)

Right-click a channel or choose the preview’s options button. The Modern quick menu runs Play → Watch from the start → Past shows → Favorite → Record now/Stop recording → Schedule → Rename → Number → Logo → EPG → Copy → Fix Match → Hide → More. **More actions** hands off to the separate full channel sheet. Quick rows use click or focused Enter/Numpad Enter; right-click opens quick from channel row, but inside the quick menu does not activate a row. Escape/backdrop close. In the full sheet the recording rows are supplied by the Channels caller, but not by Guide.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-07-01 | Same | **Add to favorites** when not favorited; toggles and closes quick or full sheet. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-02 | Same | **Remove from favorites** when favorited; toggles and closes quick or full sheet. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-03 | Different | No reminder action in quick or full channel sheet; the programme dialog has **Remind me**. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-04 | Different | No cancel-reminder action in either channel sheet; the programme dialog toggles **Reminder set**. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-05 | Different | **Add to Multiview** in full sheet, if Multiview supported. Adds current channel and closes. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-06 | Different | **Record now** if no active capture; opens manual recording form. Separate active state below. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-07 | Different | **Schedule a recording** opens schedule-only dialog. The same action is present in Channels full sheet. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-08 | Same | **Watch from the beginning** if current listing can be restarted and restart callback exists. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-09 | Different | **Watch channel** first in quick menu; full sheet calls it **Play**. Tunes selected station. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-10 | Different | No Choose stream row in either channel sheet. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-11 | Different | **Past shows · %1$d days** if archive callback exists. Uses catch-up days, fallback 1. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-12 | Different | No Program info row in either channel sheet; use programme cell details. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-13 | Different | No Find and stream in Nuvio row in either channel sheet; **Find in Nuvio** is in eligible programme details. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-14 | Different | **Fix match** if current show is not event-schedule-derived and title lookup is eligible. Opens picker. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-15 | Different | No Calendar bell in either channel sheet; eligible programme details have it. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-16 | Different | No Record series row in either channel sheet; eligible programme details have it. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-17 | Different | No Stop recording series row in either channel sheet; activate selected **Record series** in eligible programme details. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-18 | Different | No New episodes only row in either channel sheet; eligible programme details have it. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-19 | Same | **Schedule a recording** also opens the schedule-only form in full Channels sheet; no second quick-menu row. | `LiveTvScreen.kt`: Channels `extraRows` |
| LIVE-07-20 | Different | Full Channels sheet, only for row opened from Recently watched; removes the recent entry. | `LiveTvScreen.kt`: Channels `extraRows` |
| LIVE-07-21 | Different | No Remove from this group row in either channel sheet; existing copies use **Remove copy from this group**. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-22 | Different | **Copy to another group** if quick menu has an eligible destination; full sheet has its own picker. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-23 | Different | No Copy several to group row in either channel sheet; group options handle copying several. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-24 | Different | **Remove copy from this group** in full sheet when copy membership contains this channel or its placement key; revalidate edit then remove. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-25 | Different | **Hide channel** opens quick visibility editor; full sheet instead hides directly and closes. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-26 | Different | No Hide group row in the channel sheets; group quick options have **Hide category**. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-27 | Different | Use **Hide channel** in quick menu; not a separate category-visibility row. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-28 | Different | No Move channel up row; use channel management reorder. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-29 | Different | No Move channel down row; use channel management reorder. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-30 | Different | No Move to the top row in either channel sheet. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-31 | Different | No Move to the bottom row in either channel sheet. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-32 | Different | No Reorder channels row in either channel sheet; open management. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-33 | Different | No Sort by name row in either channel sheet; use group sort panel. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-34 | Same | **Rename channel** opens prefilled text prompt; apply trimmed custom name, blank clears override. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-35 | Same | **Assign EPG** opens guide match picker; see D-LIVE-07E. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-36 | Same | **Change logo** opens logo editor. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-37 | Different | **Change channel number** opens `ChannelNumberDialog` with current number. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-38 | Different | No separate Reset EPG row. Quick EPG picker uses **Automatic** to clear override. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-39 | Different | No playlist refresh row in channel sheets; use **Update now** in Tools. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |
| LIVE-07-40 | Different | No **Live TV settings** in channel sheets; use Tools. | `MuiChannelOptions.kt`: `MuiChannelOptions`; `ChannelActionsSheet.kt` |

### LIVE-08 Group options, visibility, copy and lock

**Screenshot.** `desktop-live-tv-group-options.jpg`

Right-click a group to open its menu; native editing is scoped to the current profile. Quick items use click/focused Enter; there is no secondary-click action on a menu item. Escape backs out of nested sort/rename/copy/delete/favorites panels first. More is labeled **More actions**; Tools also has a separate management route. Do not delete provider groups merely because they are hidden.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-08A-01 | Same | **Clear recently watched** is first in quick menu for the Recent group only; clear and close. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-02 | Same | **Add to favorite groups** for non-special, not-favorited group; set and close. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-03 | Same | **Remove from favorite groups** for non-special, favorited group; clear and close. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-04 | Same | **Pick favorites** for non-special group when callback present; open checklist. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-05 | Same | **Rename category** for non-special group; open prefilled name prompt; blank clears override. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-06 | Same | **Move category up** when index of non-special group is above 0; move one position and keep menu open. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-07 | Same | **Move category down** when index is 0 through penultimate in non-special order; move one position and keep menu open. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-08 | Missing | No **Move to the top** in quick or generic group context menu. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-09 | Missing | No **Move to the bottom** in quick or generic group context menu. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-10 | Different | No **Reorder groups…** context row; use drag handle in the management route. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-11 | Same | **Sort categories** always in quick menu; hint is current saved group-sort label. Opens separate group and channel choices below. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-12 | Different | **Copy to another group** when group has channels and another non-special unlocked group exists; opens multi-copy selection. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-13 | Same | **New group** always in quick menu; opens blank name prompt and creates only nonblank trimmed name. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-14 | Different | **More actions** opens host management; no separate Manage visibility quick row. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-15 | Same | **Group duplicate channels** always in quick menu, selected if enabled; toggle persistent `groupDuplicateChannels` and close. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-16 | Different | No **Remove parental lock** row on the quick or generic group context menus. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-17 | Different | No **Lock with PIN** row on the quick or generic group context menus. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-18 | Same | **Hide category** for non-special group; hide and close, without deletion. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-19 | Different | **Delete group** only for custom-prefixed group ID; opens confirmation labeled **Delete group**. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-20 | Different | No **Rename playlist…** in quick or generic group context menus. | `MuiCategoryOptions.kt`: `MuiCategoryOptions` |
| LIVE-08A-21 | Different | **Guide matching: On · %1$s** or **Guide matching: Off · %1$s**, in generic sheet only if group source matches an add-on playlist; toggle then close. | `GroupActionsSheet.kt`: `GroupActionsSheet` |
| LIVE-08A-22 | Different | **Update now · %1$s** in generic sheet only for the group’s add-on playlist; update only that playlist then close. | `GroupActionsSheet.kt`: `GroupActionsSheet` |
| LIVE-08B | Different | Manage groups / channels: Change visibility; Done exits drawer, Back returns to Tools. Enter through the group action or management host. | `MuiCategoryOptions.kt`: `MuiCategoryOptions`; `MuiChannelExtras.kt`: copy/visibility |
| LIVE-08C | Different | Copy to group / Copy several / New group: Make copies; optionally create a destination first. Enter through the group action or management host. | `MuiCategoryOptions.kt`: `MuiCategoryOptions`; `MuiChannelExtras.kt`: copy/visibility |
| LIVE-08D | Different | PIN prompt: Unlock selected group upon correct entry. Enter through the group action or management host. | `MuiCategoryOptions.kt`: `MuiCategoryOptions`; `MuiChannelExtras.kt`: copy/visibility |

### D-LIVE-07E Quick channel submenus and full action sheet

**Screenshot.** `desktop-live-channel-epg-assignment.jpg`. Click/focused Enter activates; right-click on a row does not activate. The quick channel header displays station and optional source name. **More actions** delegates to the full sheet (44 dp logo, name, group/source); tabs/caller determine the optional rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-LIVE-07E1 | Dynamic state | **Stop recording** replaces Record now during an active capture for this channel; stop and close. | `MuiChannelOptions.kt`; `LiveTvScreen.kt`: `extraRows` |
| D-LIVE-07E2 | Quick entry | **More actions**, always last, closes quick and opens host's full actions. | `MuiChannelOptions.kt` |
| D-LIVE-07E3 | Full entry | **Guide** in full Channels sheet only when Guide callback supplied on wide layout; close then open Guide. | `ChannelActionsSheet.kt`; `LiveTvScreen.kt` |
| D-LIVE-07E4 | Full entry | **Add to a group**, after Assign EPG; open placement dialog. | `ChannelActionsSheet.kt` |
| D-LIVE-07E5 | EPG field | **Search guide channels**; trim for case-insensitive ID or display-name match. Include sources with no playlist filter or including this channel's source; take at most 40 per source for blank query, 200 per source otherwise. | `MuiChannelOptions.kt`: `MuiEpgPicker` |
| D-LIVE-07E6 | EPG action | **Automatic**; first choice, selected with no override. Click clears override and closes. | `MuiChannelOptions.kt`: `MuiEpgPicker` |
| D-LIVE-07E7 | EPG action | **No guide**; second choice, selected for explicit none. Click stores explicit none and closes. | `MuiChannelOptions.kt`: `MuiEpgPicker` |
| D-LIVE-07E8 | EPG action | Dynamic channel display name plus source hint. Click stores source/guide ID and closes. | `MuiChannelOptions.kt`: `MuiEpgPicker` |

### D-LIVE-08E Sort categories and favorites checklist

**Screenshot.** `desktop-live-category-sort.jpg` · `desktop-live-category-favorites.jpg`. Click or press focused Enter on a sort row to persist and close; current saved value is selected. **Sort channels** is a visual separator, not actionable. Favorites checklist buffers changes and discards them on Back without Save. Groups use stored `groupSort` and channels use stored `channelSort` independently.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-LIVE-08E1 | Group sort choice | **Playlist order** saves `groupSort=playlist`. | `MuiCategoryOptions.kt`: `CategoryPanel.Sort` |
| D-LIVE-08E2 | Group sort choice | **Sort by name (A–Z)** saves `groupSort=name`. | `MuiCategoryOptions.kt`: `CategoryPanel.Sort` |
| D-LIVE-08E3 | Group sort choice | **My order (manual)** saves `groupSort=custom`. | `MuiCategoryOptions.kt`: `CategoryPanel.Sort` |
| D-LIVE-08E4 | Channel sort choice | **Playlist order** saves channel playlist order. | `MuiCategoryOptions.kt`: `CategoryPanel.Sort` |
| D-LIVE-08E5 | Channel sort choice | **By number** saves channel number order. | `MuiCategoryOptions.kt`: `CategoryPanel.Sort` |
| D-LIVE-08E6 | Channel sort choice | **Sort by name (A–Z)** saves channel name order. | `MuiCategoryOptions.kt`: `CategoryPanel.Sort` |
| D-LIVE-08E7 | Favorites checklist | **Save** first, persists selected favorites within only this group's channel set. | `MuiCategoryOptions.kt`: `MuiChecklist` |
| D-LIVE-08E8 | Favorites checklist | One row per channel name with check indicator; click or focused Enter toggles selection without persisting. | `MuiCategoryOptions.kt`: `MuiChecklist` |
| D-LIVE-08E9 | Generic group sheet | **Sort by name (A–Z)** only for Favorites or custom group with at least two channels; save order and close. | `GroupActionsSheet.kt` |
| D-LIVE-08EA | Generic group sheet | **Delete** if `canDeleteGroup(group)`; open confirmation (not the Modern quick row). | `GroupActionsSheet.kt` |

### LIVE-09 Past shows, reminder and alternate streams

**Screenshot.** `desktop-live-tv-past-shows.jpg`

Past shows lists programmes grouped by local dates. Opening a replay or changing feed releases preview first. Reminders bind to airing start.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-09A | Same | Choose date then show in Past shows, click when replayable. | `MuiChannelExtras.kt`: `MuiArchiveSheet`; `NativeLiveTvOverlay.desktop.kt`; `LiveTvReminders` |
| LIVE-09B | Same | Toggle scheduled notice for distinct upcoming airing. | `MuiChannelExtras.kt`: `MuiArchiveSheet`; `NativeLiveTvOverlay.desktop.kt`; `LiveTvReminders` |
| LIVE-09C | Different | Alternate feeds can open through current player Backups. | `MuiChannelExtras.kt`: `MuiArchiveSheet`; `NativeLiveTvOverlay.desktop.kt`; `LiveTvReminders` |
| LIVE-09D | Different | Check on screen: Desktop pause/leave prompt entry is not verified. | `MuiChannelExtras.kt`: `MuiArchiveSheet`; `NativeLiveTvOverlay.desktop.kt`; `LiveTvReminders` |

### LIVE-10 Multiview workspace, source picker and layout picker

**Screenshot.** [`desktop-live-tv-multiview.jpg`](images/desktop-live-tv-multiview.jpg)

![Desktop: live tv multiview](images/desktop-live-tv-multiview.jpg)

Desktop creates separate player surfaces and validates each selected channel against the profile; selecting sound changes which pane is audible, not which feed the pane plays.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-10A | Different | Select sources/layout, enlarge/restore, exit. Use mouse or focus and Enter on the workspace control. | `multiview/MultiviewPlayer.desktop.kt`: `rememberMultiviewPlayer`, `PlatformMultiviewSurface`; shared Multiview workspace |
| LIVE-10B | Different | Tune/select; focus chooses audio; pause/resume audio. Use mouse or focus and Enter on the workspace control. | `multiview/MultiviewPlayer.desktop.kt`: `rememberMultiviewPlayer`, `PlatformMultiviewSurface`; shared Multiview workspace |
| LIVE-10C | Different | Select replacement; support for live TV and sports content. Use mouse or focus and Enter on the workspace control. | `multiview/MultiviewPlayer.desktop.kt`: `rememberMultiviewPlayer`, `PlatformMultiviewSurface`; shared Multiview workspace |
| LIVE-10D | Different | Apply and close. Use mouse or focus and Enter on the workspace control. | `multiview/MultiviewPlayer.desktop.kt`: `rememberMultiviewPlayer`, `PlatformMultiviewSurface`; shared Multiview workspace |

### LIVE-11 On Demand — browse, playlist, folders, title actions

**Screenshot.** `desktop-live-tv-on-demand.jpg`

Mouse activates card or See all; context actions and title actions are separate. Catalog rows use a width-adaptive card grid on See all. Playlist On Demand is distinct from add-on catalog browsing.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-11A | Different | Open detail or folder, resume, switch presentation. Click the matching card/action; scroll results in the active page. | `ui/OnDemandScreen.kt`: `OnDemandScreen`, `OnDemandSeeAllScreen`, `VodGrid`; `OnDemandOptions.kt`, `OnDemandTitleSheet.kt` |
| LIVE-11B | Different | Restrict listing or remove filter. Click the matching card/action; scroll results in the active page. | `ui/OnDemandScreen.kt`: `OnDemandScreen`, `OnDemandSeeAllScreen`, `VodGrid`; `OnDemandOptions.kt`, `OnDemandTitleSheet.kt` |
| LIVE-11C | Different | Page within one category, pick sort or use default. Click the matching card/action; scroll results in the active page. | `ui/OnDemandScreen.kt`: `OnDemandScreen`, `OnDemandSeeAllScreen`, `VodGrid`; `OnDemandOptions.kt`, `OnDemandTitleSheet.kt` |
| LIVE-11D | Different | Change match, hide whole folder, or manage group choices. Click the matching card/action; scroll results in the active page. | `ui/OnDemandScreen.kt`: `OnDemandScreen`, `OnDemandSeeAllScreen`, `VodGrid`; `OnDemandOptions.kt`, `OnDemandTitleSheet.kt` |
| LIVE-11E | Different | Unlock protected On Demand content. Click the matching card/action; scroll results in the active page. | `ui/OnDemandScreen.kt`: `OnDemandScreen`, `OnDemandSeeAllScreen`, `VodGrid`; `OnDemandOptions.kt`, `OnDemandTitleSheet.kt` |
| LIVE-11F | Different | Open Nuvio details, select playlist source and play; distinguish playlist download actions. Click the matching card/action; scroll results in the active page. | `ui/OnDemandScreen.kt`: `OnDemandScreen`, `OnDemandSeeAllScreen`, `VodGrid`; `OnDemandOptions.kt`, `OnDemandTitleSheet.kt` |

### LIVE-12 Playlist Downloads

**Screenshot.** `desktop-live-tv-playlist-downloads.jpg`

Active transfers and completed playlist titles have separate states. Desktop writes via platform storage and must not use TV document-tree input.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-12A | Different | Open actions or confirm cancel. Transfer persistence and file access are Desktop-native. | `OnDemandStore.desktop.kt`; shared On Demand downloads route |
| LIVE-12B | Different | Play complete local item; open series folder. Transfer persistence and file access are Desktop-native. | `OnDemandStore.desktop.kt`; shared On Demand downloads route |
| LIVE-12C | Different | Cancel task, remove download, choose destination. Transfer persistence and file access are Desktop-native. | `OnDemandStore.desktop.kt`; shared On Demand downloads route |

### LIVE-13 Live TV display — individual controls

**Screenshot.** `desktop-live-tv-display-detail.jpg`

620 dp modal with Groups & channels, Guide, Look & filters. Click tiles; keyboard focus moves among controls. Built-in groups and info parts are child panels. Guide preview is desktop capability gated. Provider listings filter has All, Has listings, No listings, and placeholder-only choices.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| LIVE-13-01 | Different | Cycle Channels, Guide and Last used. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-02 | Different | Cycle Last used, Favorites and Default group. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-03 | Same | Show group icons. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-04 | Same | Show group counts. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-05 | Same | Show grouped playlist headings. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-06 | Different | Open built-in groups subpanel. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-07 | Same | Show Favorites group. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-08 | Same | Show recently watched group. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-09 | Same | Show all channels group. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-10 | Same | Show numbers. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-11 | Same | Use sequential numbering. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-12 | Same | Show logos. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-13 | Same | Show names. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-14 | Same | Wrap channel name. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-15 | Different | Show measured resolution badge or inferred quality label. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-16 | Missing | Favorite indicator is shown by channel renderer; not a separate toggle in this display modal. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-17 | Missing | Catch-up icon is from channel capability; not a separate tile in this modal. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-18 | Same | Show programme information section. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-19 | Different | Toggle artwork via hidden info-part set. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-20 | Same | Use 24-hour clock. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-21 | Same | Use poster images. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-22 | Same | Use shorter information header. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-23 | Different | Open eight individual checkable info parts. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-24 | Same | Toggle channel part. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-25 | Same | Toggle tags. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-26 | Same | Toggle title. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-27 | Same | Toggle time. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-28 | Same | Toggle time remaining. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-29 | Same | Toggle category. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-30 | Same | Toggle progress. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-31 | Same | Toggle description. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-32 | Missing | Guide horizontal scale is width-derived, not a visible time-slots tile in this modal. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-33 | Missing | Desktop Guide row height is 64 dp, not a row-count tile. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-34 | Missing | No independent two-line programme-title tile in the Guide section. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-35 | Different | Toggle Desktop video preview if platform supports it. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-36 | Same | Use detailed station rows. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-37 | Same | Include season/episode identifiers. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-38 | Same | Show source name in info. Click the corresponding display tile; changes update the guide/browser without deleting source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-39 | Different | Cycle Match theme, Onyx, Original, Arctic, Emerald, Rose, Copper, Graphite. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-40 | Different | Choose All or an available language; display labels sorted alphabetically. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-41 | Different | Choose All, Has listings, No listings or placeholder-only listings. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-42 | Different | Include channels whose language is unknown. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-43 | Different | Reset the filter selection, not source data. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |
| LIVE-13-44 | Different | Open full Live TV settings. | `MuiGuideDisplay.kt`: `MuiGuideDisplayPanel`, `GroupsPage`, `GuidePage`, `LookPage` |

## Desktop only

### D-LIVE-01 Local XMLTV file

**What it’s for.** Add an EPG file from the Desktop filesystem.
**Opens from.** Playlists & guides → Add EPG source, or Edit existing guide. Cancel/Escape leave without saving.
**Screenshot.** `desktop-live-tv-epg-file.jpg`
**Layout.** Native EPG dialog fields above a file chooser action and Cancel/Save footer. Native file picker is a separate window.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-LIVE-01A | Choose file | File chooser action | Select/upload local guide | Editing URL or new guide |
| D-LIVE-01B | Choose newer file | Replace-file action | Select replacement | Local upload already associated |
| D-LIVE-01C | Ready/error | Selection feedback | Explain whether local EPG was prepared | After opening/selecting file |
| D-LIVE-01D | Save | Primary action | Commit selected local file as guide source | Valid source |

**States.** Local source hides XMLTV URL and User agent. Failed selection is not a valid replacement.
**Keyboard.** Tab to chooser or footer; Enter activates; Escape dismisses active chooser/dialog.
**Rules.** This imports guide data only, not an M3U catalog or settings backup.
**Settings that change it.** Remote/local kind for existing EPG.
**Code.** `ui/LiveTvSettingsPage.kt`: `EpgForm`; `GuideFilePicker.desktop.kt`; `GuideFiles`.

### D-LIVE-02 Live TV backup file

**What it’s for.** Import or export the Live TV configuration through a file.
**Opens from.** Live TV settings transfer actions. Close OS chooser without selecting to cancel.
**Screenshot.** `desktop-live-tv-backup-file.jpg`
**Layout.** Settings rows launch native Open/Save chooser; import preview/result stays in settings.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-LIVE-02A | Export backup | Save-file chooser | Write settings backup text to selected file | Desktop export available |
| D-LIVE-02B | Import backup | Open-file chooser | Read/validate selected backup | Desktop import available |

**States.** Canceled chooser, import rejection and successful import are distinct. Screenshots must not reveal actual filenames/paths or source secrets.
**Keyboard.** Use OS file-dialog focus and confirmation keys; Escape cancels chooser.
**Rules.** This is configuration transfer, not local XMLTV import or time shift.
**Settings that change it.** Existing source/profile data and valid backup format.
**Code.** `ui/LiveTvSettingsPage.kt`: `LiveTvSettingsBody`, backup picker dispatch; `LiveTvBackupFilePicker.desktop.kt`, `exportBackupFileText`, `importBackupFile`.

### D-LIVE-03 Interface size and Desktop display toggles

**What it’s for.** Change Modern layout scale and additional guide paint.
**Opens from.** Live TV display. Escape closes panel.
**Screenshot.** `desktop-live-tv-display-size.jpg`
**Layout.** Scale in Look & filters; flags in Groups & channels; times and Now line in Guide.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-LIVE-03A | Interface size | Default, Compact, Large, Extra large | Cycle Desktop layout scale | Look & filters |
| D-LIVE-03B | Flags | Toggle | Use group flags when group name maps to country | Groups & channels |
| D-LIVE-03C | Programme times | Toggle | Display enough time information for current cell width | Guide |
| D-LIVE-03D | Now line | Toggle | Draw current-time line over timeline | Guide |

**States.** Active tile displays current option. Tiny programme cells may still hide time when enabled.
**Keyboard.** Tab/arrows select tile, Enter activates, Escape closes.
**Rules.** Scale and flags write Modern preferences; programme times/Now line write live settings.
**Settings that change it.** Modern size and flags, Guide program times and Now line.
**Code.** `mui/MuiGuideDisplay.kt`: `LookPage`, `GroupsPage`, `GuidePage`; `mui/MuiGuide.kt`: `GuideCellBox` and timeline.

## Still to check

- `LIVE-02–LIVE-03` — Verify Desktop-only source file/advanced dialogs and per-source exact labels and actions.
- `LIVE-04` — Verify narrow Channels layout and keyboard focus on screen.
- `LIVE-07–LIVE-08` — Expand remaining manager, visibility and copy child dialogs and verify mouse/keyboard focus return.
- `LIVE-09D` — Verify whether Desktop exposes a separate pause/leave prompt; check any native dialog focus on screen.
- `LIVE-10–LIVE-12` — Verify Multiview, On Demand options and download action labels and platform picker behavior.
- `LIVE-13` — Verify complete choice sets and labels in each Display tab, including narrow-window navigation.
- `D-LIVE-01–D-LIVE-02` — Check native file picker sizing, filters and focus return on screen.
