# TV guide — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/tv-guide.md).

“TV guide” inside Live TV & extras.

## Guide Layout

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-GUIDE-01 | Different | “Guide size” cycles Compact, Normal (default), Large. Row heights 63, 79, 96 px. | `components/LiveUi.brs` (`Live_Row`); `components/IptvPrefs.brs` (`Iptv_SizeSpec`) |
| SET-GUIDE-02–SET-GUIDE-03 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-GUIDE-04 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-05 | Different | “Preview”, default on, is in Home & menu. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-06 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-GUIDE-07 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-08 | Different | “Movie and series images” on by default; missing art lookup needs a TMDB key. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-09 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-GUIDE-10 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-11 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-12 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-13 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-14 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-15 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-GUIDE-16 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-17 | Different | Info panel is built in; artwork, title, schedule, progress and description are not individually selectable. | `components/views/LiveScreen.brs` (`Live_RenderInfo`) |
| SET-GUIDE-18 | Same | Names, numbers, logos, playing outline, program times and current-time line are on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-19 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-GUIDE-20 | Different | “Names on two lines” off by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-21 | Same | Names, numbers, logos, playing outline, program times and current-time line are on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-22 | Same | Names, numbers, logos, playing outline, program times and current-time line are on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-23 | Different | Markers are drawn automatically, with no separate switches. | `components/views/LiveScreen.brs` (`Live_Render`) |
| SET-GUIDE-24 | Different | Markers are drawn automatically, with no separate switches. | `components/views/LiveScreen.brs` (`Live_Render`) |
| SET-GUIDE-25 | Same | Names, numbers, logos, playing outline, program times and current-time line are on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-26–SET-GUIDE-27 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-GUIDE-28 | Different | “Guide size” cycles Compact, Normal (default), Large. Row heights 63, 79, 96 px. | `components/LiveUi.brs` (`Live_Row`); `components/IptvPrefs.brs` (`Iptv_SizeSpec`) |
| SET-GUIDE-29 | Same | Names, numbers, logos, playing outline, program times and current-time line are on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-30 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-GUIDE-31 | Same | Names, numbers, logos, playing outline, program times and current-time line are on by default. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-GUIDE-32–SET-GUIDE-34 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |

## Guide Listings

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-GUIDE-35–SET-GUIDE-37 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |

## Reminders

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-GUIDE-38 | Different | Future programs have reminder controls, not a reminder list in TV guide settings. | `components/LiveUi.brs` (`Live_RemindSheet`) |
