# Advanced — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/advanced.md).

Roku also has Rounded corners and Performance mode; no Essential/Advanced switch.

## Experience mode

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-ADV-01–SET-ADV-05 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Performance & navigation; Startup & exit

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-ADV-06–SET-ADV-10 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-ADV-11 | Different | “Remember last profile” under Profiles & sync is off by default; a PIN is still required if set. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-ADV-12 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Diagnostics

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-ADV-13–SET-ADV-18 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-ADV-19 | Same | “Playback stats overlay” shows resolution, codec, audio and bitrate; default off. | `components/Settings.brs` (`Settings_Model`) |

## Network tests; Cache; DV Diagnostics

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-ADV-20–SET-ADV-21 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-ADV-22 | Different | “Clear Continue Watching history” is for the current profile, not just a cache reset. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-ADV-23 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
