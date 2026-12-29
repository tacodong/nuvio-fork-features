# Layout — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/layout.md).

Settings uses OK to cycle many options in place. On-device display scaling was not measured.

## Home Layout — Choose structure and hero source.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-01 | Different | “Home style” cycles Modern (default), Classic, Grid. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-02 | Different | “Home style” cycles Modern (default), Classic, Grid. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-03 | Different | “Home style” cycles Modern (default), Classic, Grid. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-04 | Different | Fullscreen hero backdrop in Modern only, off by default. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-05 | Different | Focused item gradient in Classic only, off by default. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-06 | Different | Show hero is on outside Modern by default. “Hero catalogs” lets you pick one or more; empty is Automatic. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`HeroCats_Open`) |
| SET-LAYOUT-07 | Different | Show hero is on outside Modern by default. “Hero catalogs” lets you pick one or more; empty is Automatic. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`HeroCats_Open`) |

## Home Content — Control what appears on home and search.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-08 | Different | One “Names under posters” toggle, off by default, applies to rows, grid and See all. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-09 | Different | One “Names under posters” toggle, off by default, applies to rows, grid and See all. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-10–SET-LAYOUT-11 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-12 | Same | Hide unreleased defaults off; Overall ratings defaults on. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-13 | Same | Hide unreleased defaults off; Overall ratings defaults on. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-14 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Sidebar & Navigation — Sidebar style and where Discover appears.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-15 | Different | Modern sidebar defaults off. In Modern, translucent (not blurred) background and hiding the floating pill are off; otherwise Collapse sidebar is off. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-16 | Different | Modern sidebar defaults off. In Modern, translucent (not blurred) background and hiding the floating pill are off; otherwise Collapse sidebar is off. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-17 | Different | Modern sidebar defaults off. In Modern, translucent (not blurred) background and hiding the floating pill are off; otherwise Collapse sidebar is off. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-18 | Different | Modern sidebar defaults off. In Modern, translucent (not blurred) background and hiding the floating pill are off; otherwise Collapse sidebar is off. | `components/Settings.brs` (`Settings_Model`) |

## Continue Watching — Settings for the Continue Watching section.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-19 | Different | Continue Watching toggles the Home row. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-20 | Different | “Continue Watching style” has Horizontal (default) and Poster. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-21 | Different | “Continue Watching style” has Horizontal (default) and Poster. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-22 | Different | “Continue Watching style” has Horizontal (default) and Poster. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-23 | Same | Episode thumbnails on, unwatched blur off, furthest episode on, unaired next episodes on. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-24 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-25 | Same | Episode thumbnails on, unwatched blur off, furthest episode on, unaired next episodes on. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-26 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-27 | Same | Episode thumbnails on, unwatched blur off, furthest episode on, unaired next episodes on. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-28 | Same | Episode thumbnails on, unwatched blur off, furthest episode on, unaired next episodes on. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-29 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-30 | Different | “On select” cycles Open stream (default), Open details, Details for upcoming only. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-89 | Different | “On select” cycles Open stream (default), Open details, Details for upcoming only. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-90 | Different | “On select” cycles Open stream (default), Open details, Details for upcoming only. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-91 | Different | “On select” cycles Open stream (default), Open details, Details for upcoming only. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-31 | Different | “Continue Watching order” cycles Default, Streaming style, Separate upcoming row. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-92 | Different | “Continue Watching order” cycles Default, Streaming style, Separate upcoming row. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-93 | Different | “Continue Watching order” cycles Default, Streaming style, Separate upcoming row. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-94 | Different | “Continue Watching order” cycles Default, Streaming style, Separate upcoming row. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |

## Focused Poster — Advanced behavior for focused poster cards.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-32 | Different | Focused poster expands by default; delay cycles 1, 2, 3, 4, 5, 7, 10 seconds, default 3. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-33 | Different | Focused poster expands by default; delay cycles 1, 2, 3, 4, 5, 7, 10 seconds, default 3. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-34 | Different | Focused-poster trailer off by default; muted on; playback location is hero by default or expanded card. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-35 | Different | Focused-poster trailer off by default; muted on; playback location is hero by default or expanded card. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-36 | Different | Focused-poster trailer off by default; muted on; playback location is hero by default or expanded card. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-37 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-38 | Different | Focused-poster trailer off by default; muted on; playback location is hero by default or expanded card. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |

## Poster Card — Tune card width and corner radius.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-39–SET-LAYOUT-44 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Card Depth Effect — Edge light and sheen on image cards.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-45–SET-LAYOUT-59 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Custom Poster Source — Use artwork from an external poster service.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-60 | Different | Custom poster pattern can be entered here or through phone setup. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-61–SET-LAYOUT-68 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Detail Page — Settings for the detail and episode screens.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-69 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-70 | Same | Shuffle on, season posters off, Hide spoilers off. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-71 | Same | Shuffle on, season posters off, Hide spoilers off. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-72 | Same | Shuffle on, season posters off, Hide spoilers off. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-73–SET-LAYOUT-106 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-74 | Different | Details trailer autoplay off, delay 3/5/7/10/15 seconds (default 7), trailer button on, full release date on. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-75–SET-LAYOUT-76 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-77 | Different | Details trailer autoplay off, delay 3/5/7/10/15 seconds (default 7), trailer button on, full release date on. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-78–SET-LAYOUT-79 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-80 | Different | Details trailer autoplay off, delay 3/5/7/10/15 seconds (default 7), trailer button on, full release date on. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-81 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-82 | Different | Details trailer autoplay off, delay 3/5/7/10/15 seconds (default 7), trailer button on, full release date on. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |

## Streams — Display settings for stream results and player source panels.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LAYOUT-83 | Different | Playback sources offer Size badges and Add-on logo (both on), and badge position Bottom (default) or Top. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-84 | Different | Playback sources offer Size badges and Add-on logo (both on), and badge position Bottom (default) or Top. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-100 | Different | Playback sources offer Size badges and Add-on logo (both on), and badge position Bottom (default) or Top. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-101 | Different | Playback sources offer Size badges and Add-on logo (both on), and badge position Bottom (default) or Top. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-LAYOUT-85 | Not verified | Not verified: imported rules are counted on Roku; this pass did not compare the phone import editor controls. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-95 | Not verified | Not verified: imported rules are counted on Roku; this pass did not compare the phone import editor controls. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-96 | Not verified | Not verified: imported rules are counted on Roku; this pass did not compare the phone import editor controls. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-97 | Not verified | Not verified: imported rules are counted on Roku; this pass did not compare the phone import editor controls. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-98 | Not verified | Not verified: imported rules are counted on Roku; this pass did not compare the phone import editor controls. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-99 | Not verified | Not verified: imported rules are counted on Roku; this pass did not compare the phone import editor controls. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-86–SET-LAYOUT-103 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-LAYOUT-88 | Different | Playback sources offer Size badges and Add-on logo (both on), and badge position Bottom (default) or Top. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
