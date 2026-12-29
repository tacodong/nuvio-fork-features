# Profiles, sync and backups

Open Settings → Live TV & extras → Profiles, sync and backups to decide what follows a profile or device, set up Live TV transfer, and export or restore a backup. Back leaves a confirmation without accepting, steps out of the copy/sharing subpage, or returns to the Settings headings. Profile management is a separate destination.

## Sync to your other devices

Screenshot: `tv-settings-setup-sync.jpg`. Up and Down moves between actions and switches; OK activates the current row. The Setup Sync master switch is local; the choices of what to sync are account choices and take precedence over old local switches. With Setup Sync available but signed out, the page directs the user to the Nuvio account. A build without Setup Sync can show the legacy Google Drive flow instead. If neither is available, a setup note replaces the controls.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SYNC-01 | Turn on | Save this TV’s setup and keep every device up to date | **Off**; turn on | `enabled_` per account, `LiveTvCloudSync` | Setup Sync supported, signed in, disabled | Starts syncing setup for this TV. | this device only |
| SET-SYNC-02 | Account | The Nuvio sign-in this setup follows | Status only | Current Nuvio session | Setup Sync enabled | Shows the account followed by Setup Sync. | account |
| SET-SYNC-03 | Playlists and logins | Your IPTV links, usernames and passwords. Stored encrypted. | Off / **On** | Setup Sync part LOGINS | What to sync | Includes playlists, guides and their connection settings. | account |
| SET-SYNC-04 | VPN profiles and protection | Share saved VPN profiles, logins, selection and protection mode. Turning this on sends the profiles on this device. | Off / **On** | Setup Sync part VPN | What to sync | Includes VPN profiles and protection choices. | account |
| SET-SYNC-05 | Favorites and groups | Favorite channels, hidden channels and group order. | Off / **On** | Setup Sync part FAVORITES | What to sync | Carries channel and group customizations. | account |
| SET-SYNC-06 | Home rows | Live TV, Sports and On Demand rows you added to Home. Shared with your phone too. | Off / **On** | Setup Sync part HOME_ROWS | What to sync | Carries custom Home rows. | account |
| SET-SYNC-07 | Sports | Followed teams and leagues, and your league list. | Off / **On** | Setup Sync part SPORTS | What to sync | Carries Sports follows and options. | account |
| SET-SYNC-08 | Calendar | Followed and hidden shows. | Off / **On** | Setup Sync part CALENDAR | What to sync | Carries followed and hidden shows. | account |
| SET-SYNC-09 | Behavior and options | Playback and seek preview choices, guide refresh, recording, sorting, search and Calendar. Choices that depend on each device stay on it. Compatible options are shared with your phone. | Off / **On** | Setup Sync part BEHAVIOR | What to sync | Carries the portable behavior settings. | account |
| SET-SYNC-10 | Look and layout | Themes, menu, card styles and other options, kept the same on your TVs. Turn off to keep each TV its own. | Off / **On** | Setup Sync part LOOK | What to sync | Carries TV appearance and layout options. | account |
| SET-SYNC-11 | Sync Now | Changes also sync by themselves a few seconds after you make them | Run now | No setting | Setup Sync enabled | Requests sync immediately. | Live TV setup sync |
| SET-SYNC-12 | Restore Earlier Copy | Go back to the copy saved before the current one | Confirm Restore | Setup Sync snapshot | Setup Sync enabled; PIN gate | Replaces local setup with the earlier saved copy. | Live TV setup sync |
| SET-SYNC-13 | Import from Google Drive | Bring your Google Drive backup over to this account | Confirm Import | Setup Sync snapshot and Drive backup | Nuvio signed in; both services available | Signs into Google if necessary, then combines the Drive backup with the setup. | Live TV setup sync / Drive backup |
| SET-SYNC-14 | Turn Off Setup Sync | Stop syncing on this TV. The saved copy stays. | Turn off | Local setup sync state | Setup Sync enabled | Leaves other devices and the saved copy alone. | this device only |
| SET-SYNC-15 | Delete Saved Setup | Remove the saved copy and stop syncing | Confirm Delete | Setup Sync snapshot | Setup Sync enabled | Deletes the stored copy and stops syncing this TV. | Live TV setup sync |
| SET-SYNC-16 | Google Drive | The Google account your Live TV setup is saved to | Status only | Drive account session | Setup Sync supported and Drive connected | Shows an existing Drive connection even in Setup Sync builds. | this device only |
| SET-SYNC-17 | Connect Google Drive | Keeps your Live TV setup the same on your devices | Connect | `LiveTvDriveSync` connection | Setup Sync unavailable and Drive disconnected | Starts Google code sign-in. | this device only |
| SET-SYNC-18 | Account | The Google account your Live TV setup is saved to | Status only | Drive account session | Legacy Drive connected | Shows account email or “Connected”. | this device only |
| SET-SYNC-19 | Sync Automatically | Back up changes and pick up changes made on other devices | Off / **On** | `auto_sync`, Drive sync preferences | Legacy Drive connected | Enables automatic upload and restore checks. | this device only |
| SET-SYNC-20 | Back Up Now | Save this TV's setup to Google Drive | Confirm Back up | Drive backup | Legacy Drive connected | Replaces the Drive copy with this TV's setup. | Drive backup |
| SET-SYNC-21 | Restore from Google Drive | Replace this TV's setup with the saved copy | Confirm Restore | Drive backup | Legacy Drive connected; PIN gate | Applies the selected Drive copy locally. | Drive backup |
| SET-SYNC-22 | Disconnect Google Drive | Stop syncing on this TV. Your backup stays. | Confirm Disconnect | Drive account session | Drive connected | Ends this TV's connection without deleting its backup. | this device only |
| SET-SYNC-23 | Other settings | Choose which devices and profiles get these Nuvio settings | Open field settings | Sharing rules | Sync heading | Opens the category and individual setting sharing controls. | account |

Code: `ui/screens/settings/SharingSettingsContent.kt` → Sync section, `DriveDisconnectRow`; `LiveTvSettingsContent.kt` → `syncPartLabels`, `DriveSignInDialog`, `restoreMessage`; `livetv/sync/LiveTvCloudSync.kt`, `LiveTvDriveSync.kt`, `SyncParts.kt`.

## Profiles and Other settings

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SYNC-24 | Copy settings to profiles | Source, targets and selected settings are reviewed before applying | Choose source, target profiles and individual settings | Sharing catalog and target profile settings | Main profile only; disabled while busy | Copies selected settings without linking profile values together. | account |
| SET-SYNC-25 | All settings in a group | Group sharing choice | Choose the profile sharing scope for its eligible settings | `SharingPolicy`, account sharing rules | Other settings category | Changes which profiles resolve settings to the same stored value. | account |
| SET-SYNC-26 | Use for | Per-setting profile scope | Choose offered profile scope | `SharingPolicy`, account sharing rules | Editable field dialog | Changes which profiles use the field's value. | account |
| SET-SYNC-27 | Sync to other devices | Field's sync help or exception note | Off / On | `SharingPolicy`, account sharing rules | Field can be synced | Controls account transfer for that field. | account |

Copy flow: choose **From**, choose **To**, select the settings, then open the review. Apply remains separate from review; Back can leave without copying. Fields managed separately show that status instead of editable profile choices; device-only rows explain why they stay local. Code: `SharingSettingsContent.kt` → review/copy/other views, `SettingChoicesDialog`, `GroupChoicesDialog`; `SharingOtherSettings.kt` → `otherSettings`, `nuvioLeavesOut`; `settings/sharing/SharingPolicy.kt`.

## Backups

Screenshot: `tv-settings-backups.jpg`. Note: “Your .nptv file includes playlists and their logins, guides, favorites, groups, Sports, and settings for Music and NuTube. Music and NuTube sign-ins, history and downloads stay on this TV.”

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SYNC-28 | Save a Backup on This TV | Saved in Downloads › Nuvio + IPTV | Export now | `.nptv` backup file | Backups; playlist-login PIN if locked | Writes a dated setup backup locally. | this device only |
| SET-SYNC-29 | Restore from This TV | Backups saved on this TV, newest first | Choose a backup, then confirm | `.nptv` backup file | Backups; parental PIN gate | Imports a saved backup. | this device only |
| SET-SYNC-30 | Back Up or Restore with Your Phone | Scan a code to save the file on your phone, or send one back | Download a backup or send one to the TV | `.nptv` backup file | Backups; parental and playlist-login PIN gates | Opens a temporary phone-transfer endpoint. | this device only |

### Local and phone backup dialogs

| ID | Option or state | Exact on-screen text | Action or condition |
|---|---|---|---|
| SET-SYNC-31 | Save a Backup on This TV | Saved to [destination] | Successful save; the row itself does not open a separate picker. |
| SET-SYNC-32 | Restore from This TV | Backups saved on this TV, newest first | Lists backup filenames and their local modification date/time. Up/Down move between files; OK reads the focused file. |
| SET-SYNC-33 | Empty list | No backups saved on this TV yet. Save one first, or use your phone. | No files in the list. |
| SET-SYNC-34 | Invalid file | That isn't a Nuvio + IPTV backup file (.nptv). | Selected local file cannot be parsed; nothing restores. |
| SET-SYNC-35 | Close | — | Back Up or Restore with Your Phone: closes the local session. Back has the same effect. |
| SET-SYNC-36 | Cancel | — | **Restore This Backup?**; closes the confirmation without restoring. Focus is requested here after 80 ms. |
| SET-SYNC-37 | Restore | Saved [date/time] on [device]. It replaces this TV's Live TV setup. With Setup Sync on, your other TVs change too. | In **Restore This Backup?**; replaces setup. The device is “?” if unknown and the date is empty if absent. |

When a phone can connect, the TV displays a QR code, a local address and these steps:

1. “Put your phone on the same Wi-Fi as this TV.”
2. “Scan the code with your phone's camera.”
3. “Save the backup, or choose a backup file to send here.”

The dialog also says “The backup file holds your playlist logins. Keep it private.” Without a local network it displays “Connect this TV to your home Wi-Fi or network to add playlists from your phone.” Close is focused after 80 ms. Sending a valid file from the phone opens the same confirmation as selecting a local backup. The confirmation closes on Restore and status advances to “Restoring…”, then “Backup restored. Playlists and guides that changed are loading.” or “That backup couldn't be restored (it has no playlists or guides).”

### Cloud confirmations

| ID | Trigger | Title | Message | Buttons in order |
|---|---|---|---|---|
| SET-SYNC-38 | Restore Earlier Copy | Restore the earlier copy? | This TV's setup is replaced with the copy saved before the last save. | Cancel; Restore |
| SET-SYNC-39 | Delete Saved Setup | Delete the saved setup? | The saved copy is deleted and this TV stops syncing. This TV keeps its own setup. | Cancel; Delete |
| SET-SYNC-40 | Back Up Now | Back Up Now | The copy in your Google Drive is replaced with this TV's Live TV setup. | Cancel; Back up |
| SET-SYNC-41 | Restore from Google Drive | Restore from Google Drive | This TV's Live TV setup (playlists, guides, favorites and settings) is replaced with the copy in your Google Drive. | Cancel; Restore |
| SET-SYNC-42 | Disconnect Google Drive | Disconnect Google Drive? | This TV stops syncing. Your backup stays in your Google Drive. | Cancel; Disconnect |

Drive restore appends “Checking when it was saved…” while looking up metadata. If the copy has a valid timestamp, the completed prompt gives its date, device and age. The warning about newer local changes takes precedence over the warning for a copy at least seven days old. **Turn Off Setup Sync** has no confirmation on TV. Code: `SharingSettingsContent.kt` → `SyncDialog.Confirm`, `DriveRestore`, `RestoreBackup`, Backups section; `LiveTvSettingsContent.kt` → `BackupPhoneDialog`, `BackupsOnTvDialog`, `ConfirmDeleteDialog`, `restoreMessage`; `livetv/sync/LiveTvBackupFile.kt`, `livetv/crash/BackupPhoneServer.kt`.

## Still to check

- SET-SYNC-01–16 — Verify all account, entitlement and migration states, especially legacy Drive import.
- SET-SYNC-17–22 — Finish the Drive device-code flow and the exact errors for sign-in, upload and restore.
- SET-SYNC-23–27 — Finish copy/review, per-field restrictions, and focus after choosing profiles.
