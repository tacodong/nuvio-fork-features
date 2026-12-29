# Watching — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/watching.md).

The Watching group covers channel changes and track memory; startup and preview are in Home & menu.

## Changing channels

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-01 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-02 | Different | “Preview” on by default; OK starts preview, OK again opens full screen. Off skips the preview. | `components/views/LiveTabs.brs` (`Live_Tune`) |
| SET-WATCH-03 | Different | Full-screen browser and banner show channel details and listings; these are built-in behaviors rather than switches here. | `components/views/LiveWatch.brs` (`Overlay_Render`); `components/views/LiveWatch.brs` (`Overlay_Key`); `components/views/LiveWatch.brs` (`Watch_Key`) |
| SET-WATCH-04 | Different | Full-screen browser and banner show channel details and listings; these are built-in behaviors rather than switches here. | `components/views/LiveWatch.brs` (`Overlay_Render`); `components/views/LiveWatch.brs` (`Overlay_Key`); `components/views/LiveWatch.brs` (`Watch_Key`) |
| SET-WATCH-05 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-06 | Different | Full-screen browser and banner show channel details and listings; these are built-in behaviors rather than switches here. | `components/views/LiveWatch.brs` (`Overlay_Render`); `components/views/LiveWatch.brs` (`Overlay_Key`); `components/views/LiveWatch.brs` (`Watch_Key`) |
| SET-WATCH-07 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-08 | Different | Full-screen browser and banner show channel details and listings; these are built-in behaviors rather than switches here. | `components/views/LiveWatch.brs` (`Overlay_Render`); `components/views/LiveWatch.brs` (`Overlay_Key`); `components/views/LiveWatch.brs` (`Watch_Key`) |
| SET-WATCH-09 | Same | “Reverse Up and Down” off by default; when off, Up advances channels. | `components/LiveUi.brs` (`Live_Sections`); `components/views/LiveWatch.brs` (`Watch_Key`) |
| SET-WATCH-10 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-11 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-12 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-13 | Different | “Channel bar time” default 5 seconds; OK cycles 3, 5, 8, 10, 15, 30 seconds. | `components/LiveUi.brs` (`Live_Row`); `components/IptvPrefs.brs` (`Iptv_PrefDefaults`) |

### Quick Channels

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-54 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-55 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-56 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-57 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-58 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-59 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-60 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-61 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-62 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |
| SET-WATCH-63 | Different | Quick Channels is built into the player bar, not a configurable group picker. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Quick_List`); `components/views/LiveBar.brs` (`Quick_Paint`) |

### Backup order

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-64 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-65 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-66 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-67 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-68 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-69 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-70 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-71 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-72 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |
| SET-WATCH-73 | Different | The player bar can choose a backup; no order editor in Watching. | `components/views/LiveBar.brs` (`Bar_List`); `components/views/LiveBar.brs` (`Bar_Backup`) |

## Picture & sound

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-14–SET-WATCH-26 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-27 | Same | Automatic reconnect and backup failover are both on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-WATCH-28 | Same | Automatic reconnect and backup failover are both on by default. | `components/LiveUi.brs` (`Live_Sections`) |

## When Live TV opens

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-29 | Different | “Open on the last group” defaults on. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-WATCH-30 | Different | “Start on the last channel” opens it full screen; defaults off. | `components/LiveUi.brs` (`Live_Sections`); `components/views/LiveScreen.brs` (`Live_StartLast`) |
| SET-WATCH-31 | Different | “Preview” on by default; OK starts preview, OK again opens full screen. Off skips the preview. | `components/views/LiveTabs.brs` (`Live_Tune`) |
| SET-WATCH-32 | Different | “Start on the last channel” opens it full screen; defaults off. | `components/LiveUi.brs` (`Live_Sections`); `components/views/LiveScreen.brs` (`Live_StartLast`) |

## Home preview

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-33–SET-WATCH-36 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |

## Clock

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-37–SET-WATCH-41 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-42 | Different | “24-hour clock” in Playback; off by default. | `components/Settings.brs` (`Settings_Model`) |

## Live TV in Nuvio

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-WATCH-43 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-44 | Different | Home can show built-in favorite and recent channel rows from saved data, not a configurable named channel row. | `components/LiveUi.brs` (`Live_HomeRows`); `components/LiveUi.brs` (`Live_HomeInsert`) |
| SET-WATCH-45 | Different | Home can show built-in favorite and recent channel rows from saved data, not a configurable named channel row. | `components/LiveUi.brs` (`Live_HomeRows`); `components/LiveUi.brs` (`Live_HomeInsert`) |
| SET-WATCH-46 | Different | Home can show built-in favorite and recent channel rows from saved data, not a configurable named channel row. | `components/LiveUi.brs` (`Live_HomeRows`); `components/LiveUi.brs` (`Live_HomeInsert`) |
| SET-WATCH-47 | Different | Home can show built-in favorite and recent channel rows from saved data, not a configurable named channel row. | `components/LiveUi.brs` (`Live_HomeRows`); `components/LiveUi.brs` (`Live_HomeInsert`) |
| SET-WATCH-48–SET-WATCH-49 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-WATCH-50 | Different | Full-screen browser and banner show channel details and listings; these are built-in behaviors rather than switches here. | `components/views/LiveWatch.brs` (`Overlay_Render`); `components/views/LiveWatch.brs` (`Overlay_Key`); `components/views/LiveWatch.brs` (`Watch_Key`) |
| SET-WATCH-51–SET-WATCH-53 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
