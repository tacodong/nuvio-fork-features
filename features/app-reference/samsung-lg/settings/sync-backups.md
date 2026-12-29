# Profiles, sync and backups — Samsung and LG

Source `7314b70d` (1.12.0). Setup Sync carries playlists only, sits on the Live TV playlist list rather than in Settings, and only invited accounts can use it through a test server. There are no file, phone or Google Drive backups and no per-setting sharing.

## Sync to your other devices

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SYNC-01 | Different | On the Live TV playlist list: "Setup Sync is off" with "Turn on" ("For invited accounts only. Turning it on sends your Nuvio sign-in and playlists to a test server."). Off by default; shown only when the build has a sync address, you are signed in and use the official server. | `js/ui/screens/livetv/liveTvScreen.js` (`playlistRows`, `syncStatusText`), `js/livetv/sync/liveTvSetupSyncService.js` (`available`) |
| SET-SYNC-02 | Missing | No row naming the account. | - |
| SET-SYNC-03 | Different | No switch: playlists and their logins are all that syncs. Guide lists and their settings are not synced, and Stalker or add-on playlists are left untouched. | `js/livetv/sync/liveTvSetupSync.js` (`mergePlaylists`, `toTvSource`) |
| SET-SYNC-04, SET-SYNC-05, SET-SYNC-06, SET-SYNC-07, SET-SYNC-08, SET-SYNC-09, SET-SYNC-10 | Missing | Setup Sync does not carry VPN, favorites and groups, Home rows, Sports, Calendar, behavior or look. (Nuvio's own account sync of profile settings is separate.) | `js/livetv/sync/liveTvSetupSync.js` (`PLAYLISTS_KEY`) |
| SET-SYNC-11 | Different | "Sync now" with a status line ("Playlists synced with your Nuvio account · [when]"). It also syncs after a playlist change, when Live TV or Sports opens and every 15 minutes. | `js/livetv/sync/liveTvSetupSyncService.js` (`syncNow`, `start`) |
| SET-SYNC-12, SET-SYNC-13 | Missing | No restore of an earlier copy or Google Drive import. | - |
| SET-SYNC-14 | Different | A "Turn off" button beside "Sync now", with no explanation and no confirmation. | `js/livetv/sync/liveTvSetupSyncService.js` (`setEnabled`) |
| SET-SYNC-15, SET-SYNC-16, SET-SYNC-17, SET-SYNC-18, SET-SYNC-19, SET-SYNC-20, SET-SYNC-21, SET-SYNC-22 | Missing | The saved setup cannot be deleted from the TV, and there is no Google Drive connection. | - |
| SET-SYNC-23 | Missing | No "Other settings" sharing page. | - |

## Profiles and Other settings

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SYNC-24 | Different | On the profile screen: "Copy settings from" when adding a profile, or "Copy Settings" for one profile. It copies all supported TV settings from one source once; you cannot pick settings or several targets, and there is no review page. | `js/core/profile/profileSelectionScreenMethods-09-copy-settings.js` (`openProfileCopySourceDialog`), `js/core/profile/profileSettingsCopyService.js` (`copyProfileSettings`) |
| SET-SYNC-25, SET-SYNC-26, SET-SYNC-27 | Missing | No group or per-setting profile scope, and no per-setting sync switch. | - |

## Backups

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SYNC-28, SET-SYNC-29 | Missing | No .nptv file can be saved on the TV or restored from it. | - |
| SET-SYNC-30 | Missing | No backup or restore with your phone. | - |

### Local and phone backup dialogs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SYNC-31, SET-SYNC-32, SET-SYNC-33, SET-SYNC-34, SET-SYNC-35, SET-SYNC-36, SET-SYNC-37 | Missing | No backup dialogs. | - |

### Cloud confirmations

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SYNC-38, SET-SYNC-39, SET-SYNC-40, SET-SYNC-41, SET-SYNC-42 | Missing | None of these actions exist. | - |

## Still to check

- Whether the published Samsung and LG builds include a sync address (it comes from the build's local configuration).
- Whether the TV could write and read a backup file at all; phone transfer on LG looks more likely than local files.
