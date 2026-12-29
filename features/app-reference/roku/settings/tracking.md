# Tracking — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/tracking.md).

Tracking has account links and source pickers. Comments and translated comments default on.

## Accounts

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-TRACK-01 | Different | Service rows start account pairing, or disconnect an already linked service. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`startLogin`); `components/Settings.brs` (`Tracking_Disconnect`) |
| SET-TRACK-02 | Different | Service rows start account pairing, or disconnect an already linked service. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`startLogin`); `components/Settings.brs` (`Tracking_Disconnect`) |
| SET-TRACK-03 | Different | Service rows start account pairing, or disconnect an already linked service. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`startLogin`); `components/Settings.brs` (`Tracking_Disconnect`) |
| SET-TRACK-04 | Different | Disconnect handled from the service row; no Android-specific confirm screens. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`Tracking_Disconnect`) |
| SET-TRACK-05 | Different | Disconnect handled from the service row; no Android-specific confirm screens. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`Tracking_Disconnect`) |
| SET-TRACK-06 | Different | Disconnect handled from the service row; no Android-specific confirm screens. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`Tracking_Disconnect`) |
| SET-TRACK-18–SET-TRACK-22 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-TRACK-23 | Different | Disconnect handled from the service row; no Android-specific confirm screens. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`Tracking_Disconnect`) |
| SET-TRACK-24–SET-TRACK-27 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-TRACK-28 | Different | Disconnect handled from the service row; no Android-specific confirm screens. | `components/Settings.brs` (`onSettingsEvent`); `components/Settings.brs` (`Tracking_Disconnect`) |

## Sources

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-TRACK-07 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-08 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-09 | Different | “More like this source” picker: TMDB (default), Trakt or Simkl, subject to connection. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-10 | Different | Ratings opens a source picker; available choices depend on connected services. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-29 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-30 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-31 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-32 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-33 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-34 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-35 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-36 | Different | Library and Continue Watching source choices depend on connected services. | `components/Settings.brs` (`Track_Options`); `components/Settings.brs` (`Track_Pick`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-37 | Different | “More like this source” picker: TMDB (default), Trakt or Simkl, subject to connection. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-38 | Different | “More like this source” picker: TMDB (default), Trakt or Simkl, subject to connection. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-39 | Different | “More like this source” picker: TMDB (default), Trakt or Simkl, subject to connection. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-40 | Different | Ratings opens a source picker; available choices depend on connected services. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-41 | Different | Ratings opens a source picker; available choices depend on connected services. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-42 | Different | Ratings opens a source picker; available choices depend on connected services. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-TRACK-43 | Different | Ratings opens a source picker; available choices depend on connected services. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |

## Trakt features

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-TRACK-11 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-TRACK-12 | Different | “Trakt comments” and “Translate comments” are separate switches, both default on. | `components/Settings.brs` (`Settings_Model`) |
| SET-TRACK-44–SET-TRACK-50 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Simkl features

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-TRACK-13–SET-TRACK-59 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## MDBList features

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-TRACK-16–SET-TRACK-17 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
