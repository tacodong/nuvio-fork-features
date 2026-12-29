# Integrations — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/integrations.md).

Integrations lists TMDB, MDBList and Connected Services. There is no built-in Usenet settings area.

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-01 | Different | Connected Services shows account rows and connection status; TorBox offers QR or key and Premiumize accepts a key. | `components/Connected.brs` (`Conn_Sections`); `components/Connected.brs` (`Conn_Row`) |
| SET-INT-02 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-INT-03 | Same | TMDB and MDBList settings are in Integrations. | `components/Settings.brs` (`Settings_Model`) |
| SET-INT-04 | Same | TMDB and MDBList settings are in Integrations. | `components/Settings.brs` (`Settings_Model`) |
| SET-INT-05 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Connected Services

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-06 | Different | Cloud library switch shown if a supported account is connected; default on. | `components/Connected.brs` (`Conn_Sections`) |
| SET-INT-07 | Same | “Resolve playable links” defaults off. | `components/Connected.brs` (`Conn_Sections`) |
| SET-INT-08 | Different | “Resolve with” appears only with multiple connected choices. | `components/Connected.brs` (`Conn_Sections`) |
| SET-INT-09 | Different | Connected Services shows account rows and connection status; TorBox offers QR or key and Premiumize accepts a key. | `components/Connected.brs` (`Conn_Sections`); `components/Connected.brs` (`Conn_Row`) |
| SET-INT-10 | Different | Connected Services shows account rows and connection status; TorBox offers QR or key and Premiumize accepts a key. | `components/Connected.brs` (`Conn_Sections`); `components/Connected.brs` (`Conn_Row`) |
| SET-INT-11–SET-INT-20 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Web editor

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-158–SET-INT-170 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Direct Debrid filters

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-21–SET-INT-43 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Usenet

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-44–SET-INT-205 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Search results

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-50–SET-INT-139 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Playback and engine

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-69–SET-INT-142 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## TMDB

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-85 | Different | “Use TMDB” enables translated details and enrichment; setting the key is a separate row. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-86–SET-INT-87 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-INT-88 | Different | “Metadata language” is per profile. If unset, uses the app’s TMDB default; 900 px picker. | `components/Settings.brs` (`Set_OpenLangPicker`); `components/Settings.brs` (`Settings_Model`) |
| SET-INT-89 | Different | “TMDB images” controls logos and backgrounds, not individual artwork types. | `components/Settings.brs` (`Settings_Model`) |
| SET-INT-90–SET-INT-99 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## MDBList

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-100 | Different | “MDBList ratings” and a separate “MDBList key” row; account linking is under Tracking. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-101 | Different | “MDBList ratings” and a separate “MDBList key” row; account linking is under Tracking. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-102 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-INT-103 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-104 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-105 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-106 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-107 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-108 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-109 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-110 | Different | Individual MDBList rating-source toggles in Integrations. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-INT-111–SET-INT-173 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Anime Skip

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-112–SET-INT-176 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Playback webhooks

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-INT-114–SET-INT-122 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
