# Account — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/account.md).

Account was listed as seen in Roku Ultra stills.

## Account and sync status

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-ACCOUNT-01 | Same | “Sign in with QR” uses a phone to approve the Roku. | `components/Settings.brs` (`onSettingsEvent`); `components/Auth.brs` (`Auth_Open`) |
| SET-ACCOUNT-02 | Different | “Sign in with email” sends you to phone setup, not a Roku email form. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-ACCOUNT-03 | Different | Connected account appears as a read-only row, with “Sync now” and its last result. | `components/Settings.brs` (`Settings_Model`) |
| SET-ACCOUNT-04–SET-ACCOUNT-05 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-ACCOUNT-06 | Different | “Sign out” clears account tokens immediately and keeps local data. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-ACCOUNT-07–SET-ACCOUNT-08 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
