# Parental lock

Open Settings → Live TV & extras → Parental lock to set a PIN for Live TV groups and On Demand categories, optionally including playlist logins. Back leaves an open dialog without saving; Back on the page returns to the Settings headings.

## Parental Controls

Screenshot: `tv-settings-parental-lock.jpg`. The collapsed summary is “Off” or “On · [count] locked”, where the count is the number of explicitly locked groups. The note reads “Locked groups and categories need the PIN to open, and stay out of All Channels and search until unlocked.” OK activates a focused row; Up and Down move between rows. Removing the PIN returns focus to the PIN row after 150 ms because the removal row disappears.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LOCK-01 | Set a PIN | Turns parental controls on | **Not set**; 4–8 digits | `parental_pin`, Live TV preferences | No PIN | Enables the PIN gates for locked groups and categories. | Live TV setup sync / Drive backup |
| SET-LOCK-02 | Change PIN | Parental controls are on | Check the current PIN, then enter a new 4–8 digit PIN | `parental_pin`, Live TV preferences | PIN set | Replaces the PIN and relocks what was opened with the old PIN. | Live TV setup sync / Drive backup |
| SET-LOCK-03 | Lock Adult Content Automatically | Locks groups and categories with names like Adult, XXX or 18+ | Off / **On** | `lock_adult_content`, Live TV preferences | PIN set | Hides or gates adult groups and adult On Demand titles by their provider classification or name. | Live TV setup sync / Drive backup |
| SET-LOCK-04 | Lock Playlist Logins | Editing playlists, guides and the network folder, and making backups, need the PIN. Passwords show as dots. | **Off** / On | `lock_logins`, Live TV preferences | PIN set | Gates protected actions and masks login fields even after the gate is unlocked. | Live TV setup sync / Drive backup |
| SET-LOCK-05 | Turn Off Parental Controls | Removes the PIN. Your locked groups are remembered. | Confirm with Turn off | Clears `parental_pin`; retains `locked_groups`, Live TV preferences | PIN set; shows “[count] locked” | Stops requiring the PIN without erasing the manual lock list. | Live TV setup sync / Drive backup |

Code: `ui/screens/settings/LiveTvSettingsContent.kt` → `LiveTvSettingsContent` (`parental`); `livetv/data/LiveTvPreferences.kt`; `livetv/parental/ParentalControls.kt` → `needsPin`, `isAdultTitle`, `hideLogins`, `relockOnChange`; `livetv/sync/SyncParts.kt` (PIN and lock switches travel even without the optional setup parts; manual locks are user data).

### PIN dialogs

All start with an empty numeric field. Activate the field to type; Up/Down or directional focus move among field and actions. Cancel or Back dismisses; an invalid confirmation leaves the dialog open. Current PIN entry is masked; the new PIN entry is not masked on Android TV. A correct PIN is compared after trimming spaces. Explicit group unlocks, adult-content, recordings and playlist-login unlocks are held in memory only. They are cleared on app restart, profile or PIN change. An adult-named provider group stays subject to the adult lock even if renamed; ordinary labels such as “Adult Animation” or “Young Adult” do not count by name alone.

| ID | Opens from | Title | Field | Confirmation and result |
|---|---|---|---|---|
| SET-LOCK-06 | Set a PIN or accepted current PIN | Choose a PIN (4 to 8 digits) | New PIN | **Save** writes 4–8 digits. Invalid lengths or non-digits change the title to “The PIN needs 4 to 8 digits”. |
| SET-LOCK-07 | Change PIN | Enter your current PIN | Current PIN | **Next** opens the new PIN dialog. Wrong entry shows “Wrong PIN, try again”. |
| SET-LOCK-08 | Switching automatic adult lock off; switching it on needs no dialog | Enter your current PIN | PIN | **Turn off** disables automatic locking. Wrong entry shows “Wrong PIN, try again”. |
| SET-LOCK-09 | Turn Off Parental Controls | Enter your PIN to turn parental controls off | PIN | **Turn off** clears the PIN. Wrong entry shows “Wrong PIN, try again”. |
| SET-LOCK-10 | Protected login operation, including switching Lock Playlist Logins off when not already unlocked | Enter your PIN to see playlist logins | PIN | **Next** unlocks logins for this app session and resumes the waiting action. Wrong entry shows “Wrong PIN, try again”. |

Code: `LiveTvSettingsContent.kt` → `withLogins` and the `PinNew`, `PinCheck`, `AdultLockOff`, `PinRemove`, `LoginPin` dialog branches; `ParentalControls.kt` → `checkPin`, `unlockLogins`, `relockAll`.

## Still to check

- SET-LOCK-03, SET-LOCK-04 — Verify whether the switches retain their previous values after PIN removal and setup again.
- SET-LOCK-06–10 — Verify cancel text, initial focus, and which prompts retain an incorrect entry.
