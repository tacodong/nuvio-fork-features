# Menu & Features — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/menu-and-features.md).

The Roku sidebar is changed by edition and feature-specific preferences; there is no menu order editor.

## When the App Starts

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-MENU-01–SET-MENU-27 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Pages

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-MENU-02 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-MENU-03 | Different | “Discover location” in Layout: In Search (default), In the sidebar, Off. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-MENU-04–SET-MENU-11 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-MENU-12 | Different | “Show NuTube in the menu” under Music & NuTube; default off. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MENU-13 | Different | “Show Music in the menu” under Music & NuTube; default off. | `components/MusicUi.brs` (`Music_Section`) |
| SET-MENU-14, SET-MENU-15 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Music; How the Menu Looks

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-MENU-16–SET-MENU-17 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-MENU-18 | Different | Layout has Modern sidebar and Collapse sidebar/Hide floating pill; no line above Live TV or fit-to-items sizing. | `components/Settings.brs` (`Settings_Model`) |
| SET-MENU-19 | Different | Layout has Modern sidebar and Collapse sidebar/Hide floating pill; no line above Live TV or fit-to-items sizing. | `components/Settings.brs` (`Settings_Model`) |
| SET-MENU-20 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
