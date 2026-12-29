# Sharing, Setup Sync and Backups

> **Only partly compared with Android TV.** A TV number that isn't on this page hasn't been compared yet. It doesn't mean Desktop lacks it.

Open Settings → Live TV & extras → Sharing. Expand **Profiles**, **Sync to your other devices**, **Backups**, or **Other settings**. Click a row to open a choice or file dialog. Escape dismisses the current dialog and the settings back arrow leaves Sharing. Screenshot slots: `desktop-settings-sharing.jpg`, `desktop-settings-setup-sync.jpg`, [`desktop-settings-backups.jpg`](../images/desktop-settings-backups.jpg).

![Desktop: settings backups](../images/desktop-settings-backups.jpg)

## Profiles and Other settings

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SYNC-24 | Copy settings | Copy chosen settings to other profiles once. | Choose source, targets and settings; review; apply | The copied settings' own stores | Enabled on the main profile when not busy | Makes a one-time copy, not a shared value. | this device only |
| SET-SYNC-23 | Other settings | — | Expand or collapse | Current screen state | Desktop sharing initialized | Lists groups and individual settings not already exposed on an Applies to line. | this device only |
| SET-SYNC-25 | All settings in this group | Current scope and sync summary | This profile; All profiles; Sync to other devices; Done | `settings_sharing`, per-account policy | Group expanded | Changes applicable rows together; owner-managed fields keep independent rules. | account |
| SET-SYNC-26 | Use this setting for | All profiles share one value. A profile set to This profile keeps its own. | This profile, All profiles | `settings_sharing`, per-account policy | Field supports profile scope | Chooses whether this setting follows a common value for profiles on this device. | account |
| SET-SYNC-27 | Sync to other devices | This switch syncs across devices. Turn it on to share the current value from this device. | Off / On; unset follows its section switch | `settings_sharing`, per-account policy | The field supports sync | Lets this setting override its Setup Sync section. | account |

A secondary profile shows “Only the main profile can copy settings.” For copy, **Copy from** selects a profile; **Copy to** selects the destinations; **Settings to copy** determines the scope. Review says “Settings you didn't choose, watch history and reminders stay as they are.” For scope dialogs, **This profile** says “Let this profile keep its own choice.”; **All profiles** says “Keep this setting the same for every profile on this device.” A secondary profile cannot introduce a new All profiles rule; an individual field with an existing rule can still use it. A device-wide field shows disabled **Use this setting for** with “Already the same for every profile on this device.” A field managed outside this screen has its own disabled explanation. **Done** closes the rules dialog; supported changes are saved when chosen. Code: `SharingSettingsContent.kt` → `GroupChoicesDialog`, `SettingChoicesDialog`; `SharingPlatform.desktop.kt` → `initialize`; `DesktopSharingKeys.kt`.

## Sync to your other devices — Setup Sync

If the installation cannot use Setup Sync, the section says “Setup Sync works with the official Nuvio sign-in.” If signed out, it says “Sign in with your Nuvio account to keep your Live TV setup the same on all your devices.” The enabled and disabled signed-in states show “Keeps your playlists and settings the same on every device you sign in on.” The **What to sync** switches appear after enablement. They select payload categories; individual exclusions and platform availability still apply.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SYNC-01 | Turn On | Signed-in account | **Off**; Turn On | Setup Sync device flag | Signed in and off; disabled while busy | Enables this device's Setup Sync. | this device only |
| SET-SYNC-02 | On | Account; “last synced [date/time]” after a successful sync | Status | Cloud sync status | Sync enabled | Displays the identity and last sync time; no action. | this device only |
| SET-SYNC-03 | Playlists and logins | Your IPTV links, usernames and passwords. Stored encrypted. | Off / **On** | LOGINS policy, `SyncParts` | Sync enabled | Includes playlist and guide setup. | account |
| SET-SYNC-04 | VPN profiles and protection | VPN configurations, selected profile and automatic protection scope. | Off / **On** | VPN policy, `SyncParts` | Sync enabled | Includes backup-compatible VPN profiles; the Windows playback scope stays local. | account |
| SET-SYNC-05 | Favorites and groups | Favorite channels, hidden channels and group order. | Off / **On** | FAVORITES policy, `SyncParts` | Sync enabled | Includes eligible user lineup state. | account |
| SET-SYNC-06 | Home rows | Live TV, Sports and On Demand rows you added to Home. Shared with your TVs too. | Off / **On** | HOME_ROWS policy, `SyncParts` | Sync enabled | Includes eligible Home row definitions. | account |
| SET-SYNC-07 | Sports | Followed teams and leagues, and your league list. | Off / **On** | SPORTS policy, `SyncParts` | Sync enabled | Includes eligible Sports setup. | account |
| SET-SYNC-08 | Calendar | Followed and hidden shows. | Off / **On** | CALENDAR policy, `SyncParts` | Sync enabled | Includes eligible Calendar state. | account |
| SET-SYNC-09 | Behavior and options | How often lists and guides refresh, recording and catch-up options, sorting, search sources and Calendar choices. Not the look, so it is shared with your phone too. | Off / **On** | BEHAVIOR policy, `SyncParts` | Sync enabled | Includes eligible Live TV behavior. | account |
| SET-SYNC-10 | Look and layout | Layout and visual options for your mobile devices. | Off / **On** | LOOK policy, `SyncParts` | Sync enabled | Includes look data compatible with the receiving platform. | account |
| SET-SYNC-11 | Sync Now | Check for changes from your other devices | Run now | No setting | Sync enabled; disabled while busy | Checks and reconciles changes. | Live TV setup sync |
| SET-SYNC-12 | Restore Earlier Copy | Go back to the copy saved before the last change | Confirm | Earlier account snapshot | Sync enabled; disabled while busy | Replaces both current device setup and saved copy. | Live TV setup sync |
| SET-SYNC-14 | Turn Off Setup Sync | Stop syncing here. Your saved copy stays saved | Confirm | Setup Sync device flag | Sync enabled | Disables this device without deleting the saved setup. | this device only |
| SET-SYNC-15 | Delete Saved Setup | Remove the saved copy. This device keeps its setup | Confirm | Account snapshot and device flag | Sync enabled | Removes the cloud copy and disables sync locally. | Live TV setup sync |

| Action | Confirmation title | Message | Buttons |
|---|---|---|---|
| Restore earlier | Restore the earlier copy? | This replaces the setup on this device and the saved copy with the one saved before the last change. | Cancel; Continue |
| Turn off | Turn off Setup Sync? | This device stops syncing. Your saved copy stays saved. | Cancel; Continue |
| Delete | Delete the saved setup? | The saved copy is removed and sync turns off here. This device keeps its own setup. | Cancel; Continue (destructive) |

Restoring earlier uses the parental PIN gate. A busy sync shows progress where the row normally shows its trailing value; status messages appear below the actions. Code: `LiveTvCloudSyncUi.kt` → `LiveTvCloudSyncSection`; `LiveTvCloudSync.kt`; `SyncParts.kt`; `SharingSettingsContent.kt` → sharing section with `inSharing`.

## Google Drive

The Drive group appears only if Desktop Drive support is available and either Setup Sync is unavailable or Drive is already connected. It is not a replacement for Setup Sync. It appears above Setup Sync in the expanded section. Sign in with Google launches the code flow instead of asking for a password in Settings.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SYNC-17 | Sign in with Google | Keeps your Live TV setup the same on every device, including a Nuvio TV. Sign in with a code. | Sign in | Desktop Drive connection | Drive shown and disconnected | Starts a new Google Drive session. | this device only |
| SET-SYNC-18 | Account | Account or Connected, then last sync time if known | Status | Drive connection status | Connected | Shows which connection owns the backup. | this device only |
| SET-SYNC-19 | Sync automatically | Back up changes, and pick up changes made on your other devices | Off / **On** | `auto_sync`, Desktop Drive sync preferences | Connected | Starts or stops automatic Drive backup and restore. | this device only |
| SET-SYNC-20 | Back up now | Save this device's setup to Google Drive | Run backup | Drive backup payload | Connected; disabled when busy | Writes the current setup to the connected Drive. | Drive backup |
| SET-SYNC-21 | Restore from Google Drive | Replace this device's setup with the saved copy | Confirm | Drive backup payload | Connected; disabled when busy | Restores from Drive after the parental gate and confirmation. | Drive backup |
| SET-SYNC-22 | Sign out | Stop syncing on this device. Your backup stays in your Google Drive. | Confirm | Desktop Drive connection | Connected | Disconnects without deleting the backup. | this device only |

**Restore from Google Drive?** reads “This device's Live TV setup (playlists, guides, favorites and settings) is replaced with the copy in your Google Drive.” **Cancel** dismisses; **Restore from Google Drive** applies. **Sign out?** repeats the row's description and offers **Cancel** and **Sign out**. Code: `LiveTvSettingsPage.kt` → `showDrive`, `DriveSignInDialog`, `ConfirmRestore`, `ConfirmSignOut`; `LiveTvDriveSync.kt`.

## Backups

“Save your Live TV setup as a file you keep, or load one saved by this app or a Nuvio TV. The file is the same as the Google Drive backup.” Desktop uses native file dialogs, not the Android TV phone-backup route.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SYNC-29 | Import backup file… | Replace this device's setup with a backup file | Choose file; Cancel or Import | `.nptv` backup restored into Live TV stores | Backups, disabled while busy | Previews a valid file then allows replacing local setup. | this device only |
| SET-SYNC-28 | Export backup file… | Save this device's setup as a file | Choose location or cancel | `.nptv` backup file | Backups; behind parental PIN when set | Saves the current setup into a portable file. | this device only |
| D-SET-SYNC-01 | Automatic backups | Saved before a sync could take something out · newest [date/time] | Select a saved time | Local automatic backups | At least one automatic backup | Opens up to three saved copies for restore. | this device only |

**Automatic backups** says “Setup Sync saves one before a change that could take out groups or favorites. The newest 3 are kept. Pick one to restore it.” Selecting a date opens the same confirmation as a valid imported file. **Import this backup?** says “Saved on [device], [date].” then “Playlists: [count] · TV guides: [count]” and “This replaces this device's Live TV setup (playlists, guides, favorites and settings) with the backup.” The parental gate protects that confirmation; **Import** commits the restore and **Cancel** leaves the current setup. Code: `LiveTvSettingsPage.kt` → `ConfirmImportFile`, `AutoBackups`, `pickExportFile`, `pickImportFile`; `LiveTvAutoBackups`; `LiveTvBackup`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-SYNC-13 | Import from Google Drive | No legacy-Drive migration action inside the Desktop Setup Sync card; connected Drive has its own restore action. |
| SET-SYNC-16 | Google Drive | No TV-style expansion action; the Desktop sharing page renders eligible Drive rows directly. |
| SET-SYNC-30 | Back Up or Restore with Your Phone | No phone QR transfer action; use the Desktop native file picker or the connected cloud service. |
| SET-SYNC-32 | Restore from This TV | No TV device-backup list. Desktop uses Import backup file… and a separate Automatic backups list. |

## Still to check

- SET-SYNC-17–22 — Finish the Drive sign-in code, cancellation, and error states.
- SET-SYNC-23–27 — Verify complete source-profile, destination-profile, review and override controls.
- SET-SYNC-28, SET-SYNC-29, D-SET-SYNC-01 — Verify exact file and restore confirmations and identify which saved device settings each operation can apply.
