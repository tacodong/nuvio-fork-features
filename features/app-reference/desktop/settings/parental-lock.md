# Parental lock

Open Settings → Live TV & extras → Parental lock. Click a row to open its dialog; Escape or dismissal leaves it unchanged unless already saved. The top-level PIN row opens a menu when set instead of directly prompting to change it. Screenshot: `desktop-settings-parental-lock.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LOCK-01 | Parental PIN | A PIN of 4 digits or more. Locked groups and adult channels ask for it before they open. | **Not set**; Set | `parental_pin`, Live TV preferences | Always | Opens Set PIN if unset, otherwise the PIN action menu. | Live TV setup sync / Drive backup |
| SET-LOCK-03 | Lock Adult Content Automatically | Groups and categories with adult names lock by themselves, and adult channels stay out of search and Recently watched | Off / **On** | `lock_adult_content`, Live TV preferences | Visible but disabled until PIN set | Switching off confirms the current PIN; either change clears current unlocks. | Live TV setup sync / Drive backup |
| SET-LOCK-04 | Lock playlist logins | Editing playlists, guides and the network folder, and saving backup files, need the PIN. Passwords show as dots. | **Off** / On | `lock_logins`, Live TV preferences | Visible but disabled until PIN set | Switching off invokes the existing playlist-login gate unless already unlocked. | Live TV setup sync / Drive backup |
| D-SET-LOCK-01 | Locked groups | Channel groups and On Demand categories that need the PIN | **None**; select group | `locked_groups`, Live TV user preferences | Visible but disabled until PIN set | Opens the group list behind the current PIN. | Live TV setup sync / Drive backup |

### PIN and locked groups

| ID | Control | Action and condition |
|---|---|---|
| SET-LOCK-02 | Change PIN | First action in **Parental PIN** with subtitle “Set”. **Enter your PIN** asks for the current PIN before opening **New PIN**. |
| SET-LOCK-05 | Remove PIN (turn parental controls off) | Second action. **Enter your PIN** asks for the current PIN; a correct answer immediately clears it. |
| SET-LOCK-06 | Parental PIN | Input field in PIN dialogs. It masks every digit, removes non-digits, accepts at most eight digits and enables the primary button at four digits. |
| SET-LOCK-07 | Save | In **New PIN**, sets the PIN. In **Enter your PIN** for change, removal or Locked groups, validates the current PIN and advances. |
| SET-LOCK-08 | Unlock | In a PIN prompt for disabling automatic adult lock, validates the PIN and switches the setting off. |
| SET-LOCK-10 | Unlock | In the playlist-login prompt, unlocks logins before applying the requested change. |
| D-SET-LOCK-02 | Cancel | Closes the PIN prompt without applying the pending action. |
| D-SET-LOCK-03 | [Channel group] | In Locked groups, clicking a channel group toggles its lock immediately. |
| D-SET-LOCK-04 | [On Demand category] | Clicking a movie or series category toggles its lock immediately; the description distinguishes Movies and Series. |
| D-SET-LOCK-05 | Close | Closes Locked groups without undoing choices. |

**New PIN** repeats the Parental PIN row description. A wrong current PIN clears the input and shows “Wrong PIN, try again”. Editing the field clears the error. **Locked groups** repeats the row description and shows **Channel groups** before **On Demand categories** in a list up to 420 dp high. Unchecking a group also clears current unlocks. The original row shows “[count] locked”. Code: `commonMain/.../livetv/ui/LiveTvSettingsPage.kt` → `ExtrasHeading.Parental`, `ParentalMenu`, `ParentalAskPin`, `ParentalSetPin`, `ParentalGroups`, `LockedGroupsDialog`; `ParentalPinDialog.kt`; `LiveTvPreferences.kt`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-LOCK-09 | Turn off in the dedicated removal PIN dialog | Desktop uses the shared Enter your PIN dialog and its Save button; there is no additional Turn off button. |

## Still to check

- SET-LOCK-05, SET-LOCK-07, SET-LOCK-09 — Double-check removal confirmation parity with TV's dedicated prompt and which state survives PIN removal.
- D-SET-LOCK-01, D-SET-LOCK-03, D-SET-LOCK-04 — Verify empty or failed category loading and the scope of group-lock export.
