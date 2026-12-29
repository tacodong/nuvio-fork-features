# Settings shell — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/shell.md).

Settings uses a scrolling category rail (440×112 px pills, 132 px pitch), with 1172 px card surfaces. Account, Appearance and Playback were listed as seen in Roku Ultra stills.

## Categories

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SHELL-65 | Different | Settings is a sidebar route. Back returns from search/group to its opener, then out of Settings. | `components/views/SettingsScreen.brs` (`Settings_Key`); `components/views/SettingsScreen.brs` (`Set_BackToSearch`) |
| SET-SHELL-66 | Different | Settings is a sidebar route. Back returns from search/group to its opener, then out of Settings. | `components/views/SettingsScreen.brs` (`Settings_Key`); `components/views/SettingsScreen.brs` (`Set_BackToSearch`) |
| SET-SHELL-01 | Same | “Search Settings” opens a keyboard; shows a keyword prompt, Search and Cancel. | `components/views/SettingsScreen.brs` (`Set_SearchDialog`); `components/views/SettingsScreen.brs` (`Set_SearchButton`) |
| SET-SHELL-02 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-03 | Different | “Profiles & sync” in the main rail, with profile management; playlist sync appears when Live TV is enabled. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-04 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-05 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-06 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-07 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-08 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-09 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-10 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-11 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-12 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-13 | Same | Corresponding category appears in the settings rail. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-14 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |

## Live TV & extras

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SHELL-15 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-16 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-17 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-18 | Different | Groups are managed with * from Live TV and restored alongside hidden channels. | `components/LiveUi.brs` (`Live_GroupSheet`); `components/LiveUi.brs` (`Live_Row`) |
| SET-SHELL-19 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-20 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-21 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-22 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-23 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-24 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-25 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-26 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-27 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-28 | Different | One “Sports options” row opens a compact sheet, not the separate Android headings. | `components/SportsUi.brs` (`Sports_SettingsGroup`); `components/SportsUi.brs` (`Sports_OptionsSheet`) |
| SET-SHELL-29 | Different | One “Sports options” row opens a compact sheet, not the separate Android headings. | `components/SportsUi.brs` (`Sports_SettingsGroup`); `components/SportsUi.brs` (`Sports_OptionsSheet`) |
| SET-SHELL-30 | Different | One “Sports options” row opens a compact sheet, not the separate Android headings. | `components/SportsUi.brs` (`Sports_SettingsGroup`); `components/SportsUi.brs` (`Sports_OptionsSheet`) |
| SET-SHELL-31 | Different | One “Sports options” row opens a compact sheet, not the separate Android headings. | `components/SportsUi.brs` (`Sports_SettingsGroup`); `components/SportsUi.brs` (`Sports_OptionsSheet`) |
| SET-SHELL-32 | Different | One “Sports options” row opens a compact sheet, not the separate Android headings. | `components/SportsUi.brs` (`Sports_SettingsGroup`); `components/SportsUi.brs` (`Sports_OptionsSheet`) |
| SET-SHELL-33–SET-SHELL-34 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-35 | Different | Stream selection rows live in Playback. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-36–SET-SHELL-40 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-41 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-42 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-43 | Different | NuTube has controls inside “Music & NuTube”. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-SHELL-44 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-45 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-46 | Different | The heading is “When opening Live TV”; two switches for last group and channel. | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-47 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-48 | Different | 24-hour format is under Playback. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-49 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-50 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-51 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-52–SET-SHELL-53 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-54 | Same | Corresponding Live TV & extras group or heading (Live TV groups require the IPTV edition). | `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-55 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |
| SET-SHELL-56 | Different | “Profiles & sync” in the main rail, with profile management; playlist sync appears when Live TV is enabled. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-57 | Different | “Profiles & sync” in the main rail, with profile management; playlist sync appears when Live TV is enabled. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-58 | Different | “Profiles & sync” in the main rail, with profile management; playlist sync appears when Live TV is enabled. | `components/Settings.brs` (`Settings_Model`) |
| SET-SHELL-59 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`); `components/LiveUi.brs` (`Live_Sections`) |

## Search

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SHELL-60 | Same | “Search Settings” opens a keyboard; shows a keyword prompt, Search and Cancel. | `components/views/SettingsScreen.brs` (`Set_SearchDialog`); `components/views/SettingsScreen.brs` (`Set_SearchButton`) |
| SET-SHELL-61 | Different | Search matches built setting labels, descriptions and category paths; results jump to the matching row. | `components/views/SettingsScreen.brs` (`Set_Find`); `components/views/SettingsScreen.brs` (`Set_Jump`) |
| SET-SHELL-62 | Same | “Search Settings” opens a keyboard; shows a keyword prompt, Search and Cancel. | `components/views/SettingsScreen.brs` (`Set_SearchDialog`); `components/views/SettingsScreen.brs` (`Set_SearchButton`) |
| SET-SHELL-63 | Same | “Search Settings” opens a keyboard; shows a keyword prompt, Search and Cancel. | `components/views/SettingsScreen.brs` (`Set_SearchDialog`); `components/views/SettingsScreen.brs` (`Set_SearchButton`) |
| SET-SHELL-64 | Same | “Search Settings” opens a keyboard; shows a keyword prompt, Search and Cancel. | `components/views/SettingsScreen.brs` (`Set_SearchDialog`); `components/views/SettingsScreen.brs` (`Set_SearchButton`) |
