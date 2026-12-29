# Profiles, sync and backups — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/sync-backups.md).

Playlist sync and account sync are separate. No backup browser or restore points in Settings.

## Sync to your other devices

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SYNC-01 | Different | “Sync with your Nuvio account” and “Sync now” in Profiles & sync. Playlist sync covers the active profile’s playlists and logins. | `components/SetupSyncUi.brs` (`SSync_Rows`); `components/SetupSyncUi.brs` (`SSync_Row`) |
| SET-SYNC-02 | Different | “Sync with your Nuvio account” and “Sync now” in Profiles & sync. Playlist sync covers the active profile’s playlists and logins. | `components/SetupSyncUi.brs` (`SSync_Rows`); `components/SetupSyncUi.brs` (`SSync_Row`) |
| SET-SYNC-03 | Different | “Sync with your Nuvio account” and “Sync now” in Profiles & sync. Playlist sync covers the active profile’s playlists and logins. | `components/SetupSyncUi.brs` (`SSync_Rows`); `components/SetupSyncUi.brs` (`SSync_Row`) |
| SET-SYNC-04–SET-SYNC-10 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SYNC-11 | Different | “Sync with your Nuvio account” and “Sync now” in Profiles & sync. Playlist sync covers the active profile’s playlists and logins. | `components/SetupSyncUi.brs` (`SSync_Rows`); `components/SetupSyncUi.brs` (`SSync_Row`) |
| SET-SYNC-12–SET-SYNC-13 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SYNC-14 | Different | “Sync with your Nuvio account” and “Sync now” in Profiles & sync. Playlist sync covers the active profile’s playlists and logins. | `components/SetupSyncUi.brs` (`SSync_Rows`); `components/SetupSyncUi.brs` (`SSync_Row`) |
| SET-SYNC-15–SET-SYNC-23 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Profiles and Other settings

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SYNC-24–SET-SYNC-27 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Backups

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SYNC-28–SET-SYNC-30 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Local and phone backup dialogs

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SYNC-31–SET-SYNC-37 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Cloud confirmations

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SYNC-38–SET-SYNC-42 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
