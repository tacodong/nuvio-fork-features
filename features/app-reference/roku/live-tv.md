# Live TV and playlist On Demand — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../android-tv/live-tv.md).

The guide matching in LIVE-05A was updated from `2f6939b8` (`main`) and seen on a Roku Ultra unless a row says otherwise.

The Guide, Channels, options and Tools drawers, full-screen banner and button bar, Quick Channels and the channel browser were listed as seen in Roku Ultra stills. The behavior and measurements below come from source.

### LIVE-01 Playlists & guides

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-01A | Different | “Set up from your phone” is in Account; the phone setup page can manage playlists. There is no phone row on Channels & playlists. | `components/Settings.brs` (`Settings_Model`) |
| LIVE-01B | Different | Shows source type, guide and shared/owned or enabled state. OK opens playlist actions. No channel count on this row. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-01C | Different | M3U playlist, Xtream account, Stalker portal and add-on choices; keyboard prompts or an installed add-on picker. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-01D | Different | A “Guide for {n}” row per playlist opens custom XMLTV slots; no independent guide list. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_EpgSheet`) |
| LIVE-01E | Different | “Refresh channels and guide” in Tools and settings reloads the data. | `components/LiveUi.brs` (`onLiveEvent`); `components/LiveUi.brs` (`Live_Row`) |

### LIVE-02 Add/edit source forms

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-02-01 | Different | “Playlist name” is the final keyboard prompt before save. | `components/LiveUi.brs` (`Live_Keyboard`) |
| LIVE-02-02 | Different | “M3U playlist address”; entered in its own keyboard prompt. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`) |
| LIVE-02-03 | Different | Server is the first Xtream keyboard prompt. | `components/LiveUi.brs` (`Live_Row`) |
| LIVE-02-04 | Different | “Portal address” in its own prompt; Stalker adds a prefix when needed. | `components/StalkerUi.brs` (`Stalker_Ask`); `components/StalkerUi.brs` (`Stalker_Keyboard`) |
| LIVE-02-05 | Different | “MAC address” is the next Stalker prompt. | `components/StalkerUi.brs` (`Stalker_Ask`); `components/StalkerUi.brs` (`Stalker_Keyboard`) |
| LIVE-02-06 | Different | Set one or two custom XMLTV guides after saving, not in the add prompts. | `components/LiveUi.brs` (`Live_EpgSheet`) |
| LIVE-02-07 | Same | “Username” for Xtream. | `components/LiveUi.brs` (`Live_Keyboard`) |
| LIVE-02-08 | Different | “Password” follows the Xtream username as a separate keyboard step. | `components/LiveUi.brs` (`Live_Keyboard`) |
| LIVE-02-09 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-02-10 | Different | “Backup servers” is an Xtream playlist action after save. | `components/SourceUi.brs` (`Source_Items`); `components/SourceUi.brs` (`Source_HostsSheet`) |
| LIVE-02-11 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-02-12 | Different | Optional Stalker login uses separate username and password prompts, without an Advanced switch. | `components/StalkerUi.brs` (`Stalker_Ask`); `components/StalkerUi.brs` (`Stalker_Keyboard`) |
| LIVE-02-13 | Different | Optional Stalker login uses separate username and password prompts, without an Advanced switch. | `components/StalkerUi.brs` (`Stalker_Ask`); `components/StalkerUi.brs` (`Stalker_Keyboard`) |
| LIVE-02-14–LIVE-02-21 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-02-22 | Different | “Sports only” is per playlist, off unless set; change it after save. | `components/SourceUi.brs` (`Source_Items`) |
| LIVE-02-23 | Different | Custom guide drawer offers “Also use the playlist guide” or “Use only the playlist guide”; built-in guide is automatic without overrides. | `components/LiveUi.brs` (`Live_EpgSheet`) |
| LIVE-02-24 | Different | Custom guide drawer offers “Also use the playlist guide” or “Use only the playlist guide”; built-in guide is automatic without overrides. | `components/LiveUi.brs` (`Live_EpgSheet`) |
| LIVE-02-25 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-02-26 | Different | Custom XMLTV accepts up to two guide entries on an existing playlist. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| LIVE-02-27 | Different | Back dismisses keyboard prompts; M3U/Xtream submit via the last prompt. Stalker checks first and can offer “Correct the details” or “Save anyway”. | `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`onStalkerCheck`) |
| LIVE-02-28 | Different | Back dismisses keyboard prompts; M3U/Xtream submit via the last prompt. Stalker checks first and can offer “Correct the details” or “Save anyway”. | `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`onStalkerCheck`) |

### LIVE-03 Source actions, guide selection, offsets and deletion

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-03-01 | Different | Stalker has “Change”; no general M3U/Xtream edit form. | `components/StalkerUi.brs` (`Stalker_Items`) |
| LIVE-03-02 | Different | “Channel order (M3U)” in Xtream playlist actions accepts an M3U lineup. | `components/SourceUi.brs` (`Source_Items`); `components/SourceUi.brs` (`Source_AskLineup`) |
| LIVE-03-03 | Different | Refresh is global, not per source. | `components/LiveUi.brs` (`Live_Row`) |
| LIVE-03-04 | Different | Checked playlist action for Sports only. | `components/SourceUi.brs` (`Source_Items`); `components/SourceUi.brs` (`Source_Sheet`) |
| LIVE-03-05 | Same | “Disable” / “Enable” on an owned playlist. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-03-06 | Same | “Disable” / “Enable” on an owned playlist. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-03-07 | Different | “Remove playlist” is an owned playlist action; it removes without the Android delete confirmation buttons. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-03-08–LIVE-03-12 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-03-13 | Different | “Change guide (XMLTV)” with two custom slots and the playlist guide option. | `components/LiveUi.brs` (`Live_EpgSheet`) |
| LIVE-03-14 | Different | A profile-wide “Adjust the guide time” replaces per-source offsets; starts at no change. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-03-15 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-03-16 | Different | “Share with profiles” has checkable entries and “Done”; only the owner can edit the playlist. | `components/LiveUi.brs` (`Live_ShareSheet`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-03-17–LIVE-03-18 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-03-19 | Different | A profile-wide “Adjust the guide time” replaces per-source offsets; starts at no change. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-03-20 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-03-21 | Missing | No separate Cancel button for deleting a playlist. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-03-22 | Missing | No separate Delete confirmation button; “Remove playlist” acts directly. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-03-23 | Different | “Share with profiles” has checkable entries and “Done”; only the owner can edit the playlist. | `components/LiveUi.brs` (`Live_ShareSheet`); `components/LiveUi.brs` (`Live_Row`) |

### LIVE-04 Channels

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-04A | Different | Three panes on Channels: groups 396 px, channel list 698 px, details 590 px. Group changes filter the channel list. With several playlists, each has a heading that opens and closes its groups. A button beside Guide and Channels, also in Tools, shows one playlist or all. | `components/views/LiveTabs.brs` (`Chans_Build`); `components/views/LiveTabs.brs` (`Chans_Key`) |
| LIVE-04B | Different | 11 slots, 676×74 px on a 78 px pitch; 59 px logo, number, channel and current program. OK tunes; OK on the playing row opens full screen if Preview is on. | `components/views/LiveTabs.brs` (`Chans_Build`); `components/views/LiveTabs.brs` (`Chans_Render`); `components/views/LiveTabs.brs` (`Chans_Key`) |
| LIVE-04C | Different | Right-side 556×313 px preview with now and next, progress and Options. The guide preview is 483×272 px. | `components/views/LiveTabs.brs` (`Live_PlacePreview`); `components/views/LiveTabs.brs` (`Chans_Card`) |

### LIVE-05 Guide, show menu and programme information

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-05A | Different | Top bar, group rail and timeline below the info panel. Poster 147×221 px, info starts at x=323; default guide rows are 79 px high on 91 px pitch. Up on the first row goes to the top bar. Programs are matched by the channel’s guide ID, then by the same ID in another guide, then by name, as on Android TV. | `components/views/LiveScreen.brs` (`Live_Layout`); `components/views/LiveScreen.brs` (`Live_Render`); `components/views/LiveScreen.brs` (`Live_GridKey`); `components/Iptv.brs` (`Iptv_EpgUse`, `Iptv_EpgFill`) |
| LIVE-05B-01 | Different | OK on a current listing tunes or opens full screen; not a separate program-menu row. | `components/views/LiveScreen.brs` (`Live_GridKey`) |
| LIVE-05B-02 | Different | “Watch from the beginning” appears when catch-up and a current program are available. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-05B-03 | Different | Program details are in the guide info panel or channel card, not a standalone program info / Fix Match dialog. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| LIVE-05B-04–LIVE-05B-09 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-05B-10 | Different | Future listing opens a reminder sheet: “Remind me when it starts” or “Remove reminder”. | `components/LiveUi.brs` (`Live_RemindSheet`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-05B-11 | Different | Future listing opens a reminder sheet: “Remind me when it starts” or “Remove reminder”. | `components/LiveUi.brs` (`Live_RemindSheet`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-05B-12 | Different | Guide marks saved reminders; no dedicated Calendar bell action. | `components/views/LiveScreen.brs` (`Live_CellNode`); `components/views/LiveScreen.brs` (`Live_Render`) |
| LIVE-05B-13 | Different | Press * for channel options; the sheet ends with “Close”. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-05B-14 | Different | Press * for channel options; the sheet ends with “Close”. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-05C | Different | Program details are in the guide info panel or channel card, not a standalone program info / Fix Match dialog. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |

### LIVE-06 Search, Tools and Live TV display

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-06A | Different | “Search” in the Live TV toolbar and “Search channels and programs” in Tools/Options; results can include listings. | `components/views/LiveSearchUi.brs` (`LiveSearch_Open`); `components/views/LiveSearchUi.brs` (`LiveSearch_Paint`) |
| LIVE-06-01 | Different | “Search” in the Live TV toolbar and “Search channels and programs” in Tools/Options; results can include listings. | `components/views/LiveSearchUi.brs` (`LiveSearch_Open`); `components/views/LiveSearchUi.brs` (`LiveSearch_Paint`) |
| LIVE-06-02 | Different | Guide settings are in Settings → Live TV & extras → TV guide, not a display tab set. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-06-03 | Different | Use * on a group or channel to hide it; settings can restore all hidden groups and channels, not a manager. | `components/LiveUi.brs` (`Live_GroupSheet`); `components/LiveUi.brs` (`Live_OptionsSheet`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-06-04 | Different | Use * on a group or channel to hide it; settings can restore all hidden groups and channels, not a manager. | `components/LiveUi.brs` (`Live_GroupSheet`); `components/LiveUi.brs` (`Live_OptionsSheet`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-06-05 | Same | Tools → “Live TV settings”. | `components/LiveUi.brs` (`onLiveEvent`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-06-06–LIVE-06-07 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-06-08 | Different | “Refresh channels and guide” in Tools and channel options. | `components/LiveUi.brs` (`onLiveEvent`); `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-06-09 | Different | Guide settings are in Settings → Live TV & extras → TV guide, not a display tab set. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-06-10 | Different | Guide settings are in Settings → Live TV & extras → TV guide, not a display tab set. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-06-11 | Different | Guide settings are in Settings → Live TV & extras → TV guide, not a display tab set. | `components/LiveUi.brs` (`Live_Sections`) |

### LIVE-07 Channel options and edit dialogs

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-07-01 | Same | “Add to favorites” / “Remove from favorites”. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-07-02 | Same | “Add to favorites” / “Remove from favorites”. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-07-03 | Different | Future listing opens a reminder sheet: “Remind me when it starts” or “Remove reminder”. | `components/LiveUi.brs` (`Live_RemindSheet`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-07-04 | Different | Future listing opens a reminder sheet: “Remind me when it starts” or “Remove reminder”. | `components/LiveUi.brs` (`Live_RemindSheet`); `components/LiveUi.brs` (`Live_Sheet`) |
| LIVE-07-05–LIVE-07-07 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-07-08 | Different | “Watch from the beginning” appears when catch-up and a current program are available. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-07-09 | Different | OK on the playing channel opens full screen; no dedicated Watch full screen option. | `components/views/LiveTabs.brs` (`Chans_Key`); `components/views/LiveTabs.brs` (`Live_Tune`) |
| LIVE-07-10 | Different | “Backups” on the full-screen bar appears when more than one stream link is available. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| LIVE-07-11 | Different | “Past programs” first selects a day, then a program; starts a replay from that row. | `components/CatchUi.brs` (`Catch_DaySheet`); `components/CatchUi.brs` (`Catch_ProgramSheet`); `components/CatchUi.brs` (`Catch_Sheet`) |
| LIVE-07-12 | Different | Program details are in the guide info panel or channel card, not a standalone program info / Fix Match dialog. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| LIVE-07-13–LIVE-07-14 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-07-15 | Different | Guide marks saved reminders; no dedicated Calendar bell action. | `components/views/LiveScreen.brs` (`Live_CellNode`); `components/views/LiveScreen.brs` (`Live_Render`) |
| LIVE-07-16–LIVE-07-19 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-07-20 | Different | “Remove from recent channels” is on the Home live channel sheet. | `components/LiveUi.brs` (`Live_HomeSheet`) |
| LIVE-07-21–LIVE-07-24 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-07-25 | Same | “Hide channel” in channel options. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-07-26 | Different | “Hide group” from * on the group. | `components/LiveUi.brs` (`Live_GroupSheet`) |
| LIVE-07-27 | Different | “Hidden channels and groups” in settings clears all hidden entries at once. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-07-28 | Different | “Move channel” enters a move mode instead of separate up/down menu actions. A changed order can be reset to playlist order. Up/Down move one, Rewind/Fast forward seven, OK saves, Back cancels. | `components/OrderUi.brs` (`Order_Items; Order_Sheet`); `components/views/OrderMove.brs` (`Order_Key`) |
| LIVE-07-29 | Different | “Move channel” enters a move mode instead of separate up/down menu actions. A changed order can be reset to playlist order. Up/Down move one, Rewind/Fast forward seven, OK saves, Back cancels. | `components/OrderUi.brs` (`Order_Items; Order_Sheet`); `components/views/OrderMove.brs` (`Order_Key`) |
| LIVE-07-30–LIVE-07-31 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-07-32 | Different | “Move channel” enters a move mode instead of separate up/down menu actions. A changed order can be reset to playlist order. Up/Down move one, Rewind/Fast forward seven, OK saves, Back cancels. | `components/OrderUi.brs` (`Order_Items; Order_Sheet`); `components/views/OrderMove.brs` (`Order_Key`) |
| LIVE-07-33 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-07-34 | Different | “Rename channel”; an empty name restores the original. | `components/LiveUi.brs` (`Live_Sheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| LIVE-07-35–LIVE-07-38 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-07-39 | Different | “Refresh channels and guide” in Tools and channel options. | `components/LiveUi.brs` (`onLiveEvent`); `components/LiveUi.brs` (`Live_OptionsSheet`) |
| LIVE-07-40 | Different | “Live TV settings” is on Tools, not channel options. | `components/LiveUi.brs` (`onLiveEvent`); `components/LiveUi.brs` (`Live_OptionsSheet`) |

### LIVE-08 Group options, visibility, copy and lock

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-08A-01 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-08A-02 | Same | Add/remove favorite groups in the group sheet. | `components/LiveUi.brs` (`Live_GroupSheet`) |
| LIVE-08A-03 | Same | Add/remove favorite groups in the group sheet. | `components/LiveUi.brs` (`Live_GroupSheet`) |
| LIVE-08A-04–LIVE-08A-05 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-08A-06 | Different | “Move group” enters move mode; shows reset to playlist order after a move. Up/Down move one, Rewind/Fast forward seven, OK saves, Back cancels. | `components/OrderUi.brs` (`Order_GroupItems; Order_Sheet`); `components/views/OrderMove.brs` (`Order_Key`) |
| LIVE-08A-07 | Different | “Move group” enters move mode; shows reset to playlist order after a move. Up/Down move one, Rewind/Fast forward seven, OK saves, Back cancels. | `components/OrderUi.brs` (`Order_GroupItems; Order_Sheet`); `components/views/OrderMove.brs` (`Order_Key`) |
| LIVE-08A-08–LIVE-08A-09 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-08A-10 | Different | “Move group” enters move mode; shows reset to playlist order after a move. Up/Down move one, Rewind/Fast forward seven, OK saves, Back cancels. | `components/OrderUi.brs` (`Order_GroupItems; Order_Sheet`); `components/views/OrderMove.brs` (`Order_Key`) |
| LIVE-08A-11–LIVE-08A-13 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-08A-14 | Different | “Hidden channels and groups” in settings clears all hidden entries at once. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-08A-15 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-08A-16 | Different | Group sheet locks/unlocks using the profile Live TV PIN. Set 4–8 digits in settings first. | `components/LiveUi.brs` (`Live_GroupSheet`); `components/LiveUi.brs` (`Live_PinAsk`); `components/LiveUi.brs` (`Live_PinEntered`) |
| LIVE-08A-17 | Different | Group sheet locks/unlocks using the profile Live TV PIN. Set 4–8 digits in settings first. | `components/LiveUi.brs` (`Live_GroupSheet`); `components/LiveUi.brs` (`Live_PinAsk`); `components/LiveUi.brs` (`Live_PinEntered`) |
| LIVE-08A-18 | Different | “Hide group” from * on the group. | `components/LiveUi.brs` (`Live_GroupSheet`) |
| LIVE-08A-19–LIVE-08A-22 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-08B | Different | “Hidden channels and groups” in settings clears all hidden entries at once. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| LIVE-08C | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-08D | Different | Group sheet locks/unlocks using the profile Live TV PIN. Set 4–8 digits in settings first. | `components/LiveUi.brs` (`Live_GroupSheet`); `components/LiveUi.brs` (`Live_PinAsk`); `components/LiveUi.brs` (`Live_PinEntered`) |

### LIVE-09 Past shows, reminder and alternate streams

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-09A | Different | “Past programs” first selects a day, then a program; starts a replay from that row. | `components/CatchUi.brs` (`Catch_DaySheet`); `components/CatchUi.brs` (`Catch_ProgramSheet`); `components/CatchUi.brs` (`Catch_Sheet`) |
| LIVE-09B | Different | One-shot reminder card from 90 seconds before start, with a 10-minute grace period after start; the sheet can also tune now. | `components/LiveUi.brs` (`Live_RemindSheet`); `components/LiveUi.brs` (`Live_CheckReminders`) |
| LIVE-09C | Different | “Backups” on the full-screen bar appears when more than one stream link is available. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| LIVE-09D | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |

### LIVE-10 Multiview workspace, source picker and layout picker

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-10A–LIVE-10D | Missing | No Multiview workspace or pane controls. | `components/views/LiveWatch.brs` (`Watch_Key`) |

### LIVE-11 On Demand — browse, playlist, folders, title actions

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-11A | Different | Like Home: the chosen title at the top, what was being watched, and a row per category. Buttons at the top: playlist, Movies, Series, Categories, Search. Rows load as you move down. | `components/BrowseVod.brs` (`BrowseVod_Show`, `BrowseVod_Bar`, `BrowseVod_Load`) |
| LIVE-11B | Different | The first button shows one playlist or all of them. Two categories with the same name are kept apart and named with their playlist. | `components/BrowseVod.brs` (`BrowseVod_Sheet`); `components/BrowseVodPages.brs` (`BrowseVod_MarkSame`) |
| LIVE-11C | Different | “Categories” lists them with their number of titles. A category opens as a grid of eight across that keeps loading, in the playlist’s order, A to Z or newest first. No Tidy. | `components/BrowseVod.brs` (`BrowseVod_Sheet`, `BrowseVod_Sort`) |
| LIVE-11D | Different | On-demand titles can open Fix Match with a title search and reset to automatic. | `components/VodUi.brs` (`VodUi_FixStart`); `components/VodUi.brs` (`onVodUiResult`) |
| LIVE-11E | Missing | No adult-category PIN flow in On Demand. The Live TV PIN is for channel groups. | `components/BrowseVod.brs` (`BrowseVod_Categories; onBrowseVodCategory`); `components/LiveUi.brs` (`Live_PinAsk`) |
| LIVE-11F | Different | “Search” looks in the chosen playlist and shows a row of movies and one of series; Back or “Clear search” leaves it. A title opens the app’s details page. | `components/BrowseVod.brs` (`BrowseVod_Search`, `BrowseVod_Key`) |

### LIVE-12 Playlist Downloads

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-12A–LIVE-12C | Missing | No playlist download manager or save-to-device flow. | `components/BrowseVod.brs` (`BrowseVod_Enter`); `components/BrowseVod.brs` (`onBrowseVodPage`) |

### LIVE-13 Live TV display — individual controls

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| LIVE-13-01 | Different | Guide/Channels tabs; “Start on the last channel” is separately off by default and opens full screen. | `components/LiveUi.brs` (`Live_Sections`); `components/views/LiveTabs.brs` (`Tabs_Set`) |
| LIVE-13-02 | Different | “Open on the last group” is on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-13-03–LIVE-13-05 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-06 | Different | Built-in groups are built from live data and saved favorites/recents; no individual visibility switches. | `components/views/LiveGroups.brs` (`Live_BuildGroups`) |
| LIVE-13-07 | Different | Built-in groups are built from live data and saved favorites/recents; no individual visibility switches. | `components/views/LiveGroups.brs` (`Live_BuildGroups`) |
| LIVE-13-08 | Different | Built-in groups are built from live data and saved favorites/recents; no individual visibility switches. | `components/views/LiveGroups.brs` (`Live_BuildGroups`) |
| LIVE-13-09 | Different | Built-in groups are built from live data and saved favorites/recents; no individual visibility switches. | `components/views/LiveGroups.brs` (`Live_BuildGroups`) |
| LIVE-13-10 | Same | Channel numbers, logos and names switches default on. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-13-11 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-12 | Same | Channel numbers, logos and names switches default on. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-13-13 | Same | Channel numbers, logos and names switches default on. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-13-14 | Different | “Names on two lines” defaults off. | `components/LiveUi.brs` (`Live_Sections`) |
| LIVE-13-15 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-16 | Different | Guide and Channels draw built-in markers; no separate visibility controls. | `components/views/LiveScreen.brs` (`Live_Render`); `components/views/LiveTabs.brs` (`Chans_Render`) |
| LIVE-13-17 | Different | Guide and Channels draw built-in markers; no separate visibility controls. | `components/views/LiveScreen.brs` (`Live_Render`); `components/views/LiveTabs.brs` (`Chans_Render`) |
| LIVE-13-18 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-19 | Different | “Movie and series images” defaults on; lookup of missing art requires a TMDB key. | `components/LiveUi.brs` (`Live_Sections`); `components/views/LiveScreen.brs` (`Live_AskArt`) |
| LIVE-13-20 | Different | “24-hour clock” is in Playback, off by default; intended for all app clocks. | `components/Settings.brs` (`Settings_Model`) |
| LIVE-13-21 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-22–LIVE-13-23 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-24 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-25 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-26 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-27 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-28 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-29 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-30 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-31 | Different | The guide uses a fixed info layout; these are not individual switches. Poster 147×221 px, progress track 425×6 px, description up to three lines. | `components/views/LiveScreen.brs` (`Live_RenderInfo`); `components/views/LiveScreen.xml` |
| LIVE-13-32 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-33 | Different | “Guide size” cycles Compact, Normal (default), Large. Row heights 63, 79, 96 px. | `components/LiveUi.brs` (`Live_Row`); `components/IptvPrefs.brs` (`Iptv_SizeSpec`) |
| LIVE-13-34 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-35 | Different | “Preview” is on by default under Home & menu; OK tunes in the corner, then opens full screen. | `components/LiveUi.brs` (`Live_Sections`); `components/views/LiveTabs.brs` (`Live_Tune`) |
| LIVE-13-36–LIVE-13-43 | Missing | No matching action or setting in the Guide, Channels, Tools or playlist menus at this revision. | `components/LiveUi.brs` (`Live_Sections; Live_OptionsSheet; Live_GroupSheet`) |
| LIVE-13-44 | Different | “Live TV settings” from Tools opens settings, not a display panel. | `components/LiveUi.brs` (`onLiveEvent`); `components/LiveUi.brs` (`Live_Sheet`) |
