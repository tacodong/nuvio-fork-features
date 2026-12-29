# Channels & playlists — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/channels-playlists.md).

See [Live TV](../live-tv.md) for the playlist and guide drawers.

## Playlists & Guides

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SOURCE-01 | Different | Phone setup is reached through Account rather than a row here. | `components/Settings.brs` (`Settings_Model`) |
| SET-SOURCE-02 | Different | Playlist rows show source type and ownership/status. Guide rows belong to a playlist, with up to two custom XMLTV entries. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_EpgSheet`) |
| SET-SOURCE-03 | Different | M3U, Xtream, Stalker and installed add-on sources are offered. The first three use keyboard prompts. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-04 | Different | M3U, Xtream, Stalker and installed add-on sources are offered. The first three use keyboard prompts. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-05 | Different | M3U, Xtream, Stalker and installed add-on sources are offered. The first three use keyboard prompts. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-06 | Different | M3U, Xtream, Stalker and installed add-on sources are offered. The first three use keyboard prompts. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-07 | Different | Playlist rows show source type and ownership/status. Guide rows belong to a playlist, with up to two custom XMLTV entries. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_EpgSheet`) |
| SET-SOURCE-08 | Different | Playlist rows show source type and ownership/status. Guide rows belong to a playlist, with up to two custom XMLTV entries. | `components/LiveUi.brs` (`Live_Sections`); `components/LiveUi.brs` (`Live_EpgSheet`) |
| SET-SOURCE-09 | Different | “Refresh channels and guide” reloads the sources together. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-10 | Different | “Update the playlists every” cycles 6, 12, 24, 48 hours; default 12. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-11 | Different | “Update the guide every” cycles 3, 6, 12, 24 hours; default 6. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-12 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |

### Playlist actions

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SOURCE-13 | Different | “Change” on Stalker; no general M3U/Xtream editor here. | `components/StalkerUi.brs` (`Stalker_Items`) |
| SET-SOURCE-14 | Different | “Channel order (M3U)” in Xtream playlist actions. | `components/SourceUi.brs` (`Source_Items`) |
| SET-SOURCE-15 | Different | “Refresh channels and guide” reloads the sources together. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-16 | Different | Checked Sports-only playlist action after saving, off until set. | `components/SourceUi.brs` (`Source_Items`); `components/SourceUi.brs` (`Source_Sheet`) |
| SET-SOURCE-17 | Same | “Disable” / “Enable” on owned playlists. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sheet`) |
| SET-SOURCE-18 | Same | “Disable” / “Enable” on owned playlists. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Sheet`) |
| SET-SOURCE-19 | Different | “Remove playlist”; no separate confirmation. | `components/LiveUi.brs` (`Live_Sheet`) |
| SET-SOURCE-20–SET-SOURCE-24 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-25 | Different | “Change guide (XMLTV)” edits or removes two custom slots after saving a playlist, and can include or revert to the playlist guide. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| SET-SOURCE-26 | Different | “Adjust the guide time” is profile-wide: 0, ±30, ±60, ±90, ±120 or ±180 minutes. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-27 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-28 | Different | “Share with profiles” has checked rows and “Done”. | `components/LiveUi.brs` (`Live_ShareSheet`) |
| SET-SOURCE-29–SET-SOURCE-30 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |

### Guide actions

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SOURCE-57 | Different | “Change guide (XMLTV)” edits or removes two custom slots after saving a playlist, and can include or revert to the playlist guide. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| SET-SOURCE-58 | Different | “Refresh channels and guide” reloads the sources together. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-59 | Different | “Adjust the guide time” is profile-wide: 0, ±30, ±60, ±90, ±120 or ±180 minutes. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-60–SET-SOURCE-61 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-62 | Different | “Change guide (XMLTV)” edits or removes two custom slots after saving a playlist, and can include or revert to the playlist guide. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |

### Add or edit provider forms

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SOURCE-63 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-64 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-65 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-66 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-67 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-68 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-69 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-70 | Different | “Change guide (XMLTV)” edits or removes two custom slots after saving a playlist, and can include or revert to the playlist guide. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| SET-SOURCE-71 | Different | “Change guide (XMLTV)” edits or removes two custom slots after saving a playlist, and can include or revert to the playlist guide. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| SET-SOURCE-72 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-73 | Different | Xtream backup servers are managed after save. | `components/SourceUi.brs` (`Source_HostsSheet`) |
| SET-SOURCE-74 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-75 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-76 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-77–SET-SOURCE-84 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-85 | Different | Checked Sports-only playlist action after saving, off until set. | `components/SourceUi.brs` (`Source_Items`); `components/SourceUi.brs` (`Source_Sheet`) |
| SET-SOURCE-86 | Different | “Change guide (XMLTV)” edits or removes two custom slots after saving a playlist, and can include or revert to the playlist guide. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| SET-SOURCE-87 | Different | “Change guide (XMLTV)” edits or removes two custom slots after saving a playlist, and can include or revert to the playlist guide. | `components/LiveUi.brs` (`Live_EpgSheet`); `components/LiveUi.brs` (`Live_Keyboard`) |
| SET-SOURCE-88 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-89 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |
| SET-SOURCE-90 | Different | Sequential Roku keyboard prompts: address/server, applicable login fields and playlist name. Back dismisses; the final submit saves. Stalker checks first. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/StalkerUi.brs` (`Stalker_Ask`) |

## Channels

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SOURCE-31–SET-SOURCE-35 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-36 | Different | “Hidden channels and groups” unhides all in one action. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-37 | Different | “Hidden channels and groups” unhides all in one action. | `components/LiveUi.brs` (`Live_Row`) |
| SET-SOURCE-38–SET-SOURCE-41 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-42 | Different | Change order and reset it in the group or channel * menu, not Settings. | `components/OrderUi.brs` (`Order_GroupItems`); `components/OrderUi.brs` (`Order_Items`) |
| SET-SOURCE-43 | Different | Change order and reset it in the group or channel * menu, not Settings. | `components/OrderUi.brs` (`Order_GroupItems`); `components/OrderUi.brs` (`Order_Items`) |
| SET-SOURCE-44–SET-SOURCE-45 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |

## Groups

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SOURCE-46 | Different | Built-in groups are assembled by the Live TV screen; no three display toggles. | `components/views/LiveGroups.brs` (`Live_BuildGroups`) |
| SET-SOURCE-47 | Different | Built-in groups are assembled by the Live TV screen; no three display toggles. | `components/views/LiveGroups.brs` (`Live_BuildGroups`) |
| SET-SOURCE-48 | Different | Built-in groups are assembled by the Live TV screen; no three display toggles. | `components/views/LiveGroups.brs` (`Live_BuildGroups`) |
| SET-SOURCE-49–SET-SOURCE-51 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-52 | Different | Change order and reset it in the group or channel * menu, not Settings. | `components/OrderUi.brs` (`Order_GroupItems`); `components/OrderUi.brs` (`Order_Items`) |
| SET-SOURCE-53–SET-SOURCE-54 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-SOURCE-55 | Different | Change order and reset it in the group or channel * menu, not Settings. | `components/OrderUi.brs` (`Order_GroupItems`); `components/OrderUi.brs` (`Order_Items`) |
| SET-SOURCE-56 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
