# Account — Desktop

Open Settings → You → Account. Back closes the active dialog or returns to Settings. Account deletion is disabled by the Desktop build policy. Unlike Android TV’s Account page, this screen shows account identity and account actions, not the profile-by-profile sync counters or QR sign-in.

**Screenshot.** `desktop-settings-account.jpg`, `desktop-settings-account-sign-out.jpg`, `desktop-settings-account-delete.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ACCOUNT-03 | Status | Signed in; Anonymous; Not signed in | Read-only | Auth session | The Status label is for authenticated sessions; otherwise the card prints Not signed in | Different — the Status card shows Signed in, Anonymous or Not signed in. A named session shows its email when available. | — |
| SET-ACCOUNT-06 | Sign Out | Sign Out? — You will be returned to the login screen. | Cancel; Sign Out | Auth session | Always on this screen | Different — Desktop leaves the row available without TV’s signed-in gate. Confirm closes the prompt and signs out asynchronously. | This device only |
| D-ACCOUNT-05 | Add another account | — | Add another account | Desktop account index | Signed in and no other local account is saved | Relaunches the app in a new account slot for sign-in. | This device only |
| D-ACCOUNT-06 | Switch account | — | An existing account; Add account | Desktop account index | Signed in with another local account saved; disabled while relaunching | Marks the current entry nonselectable; selecting another account relaunches with its stored session and local data. | This device only |

Adding or switching closes the dropdown; a relaunch failure displays “Could not switch accounts. Please try again.”

**Code.** `AccountSettingsPage.kt` (`AccountSettingsBody`); `PlatformAccountSwitcher.desktop.kt` (`DesktopAccountSwitcher`); `AuthRepository.kt` (`signOut`); `AppFeaturePolicy.desktop.kt`.

### Sign Out confirmation

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ACCOUNT-07 | Cancel | — | Dismiss | — | Sign Out? | Same action. Closes the prompt and leaves the session active. | — |
| SET-ACCOUNT-08 | Sign Out | You will be returned to the login screen. | Confirm | Current account session | Sign Out? | Different on Desktop. Closes the prompt and starts signing out. | This device only |

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-ACCOUNT-01 | Sign In with QR |
| SET-ACCOUNT-02 | Sign In |
| SET-ACCOUNT-04 | Total |
| SET-ACCOUNT-05 | Profile name |

## Still to check

- D-ACCOUNT-05–06 — Check the account menu's full keyboard traversal, exact add-account label when multiple slots exist, and focus after dismissing without a switch.
