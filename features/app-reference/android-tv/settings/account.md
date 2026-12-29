# Account — Android TV

Open Settings → Account on the primary profile to see whether Nuvio account sync is connected and how many items the server reports. Back from the account pane returns to its rail item; Back from login returns to Settings.

## Account and sync status

**Screenshot.** `tv-settings-account-signed-out.jpg`, `tv-settings-account-signed-in.jpg`, `tv-settings-account-sign-out.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ACCOUNT-01 | Sign In with QR | Scan a QR code and complete email login on your phone | Open | Nuvio authentication session on successful sign-in | Signed out, except a custom server with email/password enabled | Opens phone-assisted sign-in to connect account sync. | Account |
| SET-ACCOUNT-02 | Sign In | Enter your self-hosted account email and password | Open | Nuvio authentication session on successful sign-in | Signed out on a custom server with email/password enabled | Opens direct sign-in to connect account sync. | Account |
| SET-ACCOUNT-03 | Signed in | Account email | Read only | Active Nuvio authentication session | Signed in | Identifies the current account. | Account |
| SET-ACCOUNT-04 | Total | addons, plugins, library, progress, watched | Read only | Server sync overview | Overview available | Shows counts summed across server profiles. | Account |
| SET-ACCOUNT-05 | Profile name | addons, plugins, library, progress, watched | Read only | Server sync overview | One row per returned profile | Shows counts for each profile in ascending ID order; missing counts are zero. | Account |
| SET-ACCOUNT-06 | Sign Out | — | Open confirmation | — | Signed in | Shows “Sign out?” without ending the session yet. | — |
| SET-ACCOUNT-07 | Cancel | — | **First focus** | — | Sign out? dialog | Dismisses the dialog, leaving the session intact. | — |
| SET-ACCOUNT-08 | Sign Out | — | Confirm | Clears Nuvio authentication session | Sign out? dialog | Disconnects account sync on this device and returns to signed-out controls. | This device only |

Header subtitle: “Account and sync status”. While auth is loading: “Loading…”. Signed out: “Sync your library, watch progress, addons, and plugins across devices.” The note shown whether signed in or out is “Sync is not real-time across active devices. Restart this device after signing in or to pick up changes made elsewhere.” While fetching the overview without cached data: “Loading sync data…”. A failed overview keeps the previous overview if any, otherwise draws no overview or error row. Each profile uses its local name and avatar color if known, then the server name/color, then “Profile [ID]” and blue. The footer Sign Out remains below the scrolling area. Up/Down move between focusable profile rows and the footer; OK on a profile count row does nothing. The confirmation says “You will need to sign in again to sync library, watch progress, addons, and plugins on this device.” Left/Right choose Cancel or Sign Out; Back cancels.

**Code.** `ui/screens/settings/SettingsScreen.kt` (`AccountSettingsInline`); `ui/screens/account/AccountSettingsContent.kt` (`AccountSettingsContent`, `SignedInAccountSettingsContent`, `SyncOverviewCard`, `ProfileSyncRow`); `AccountSignOutConfirmationDialog.kt` (`AccountSignOutConfirmationDialog`); `AccountViewModel.kt` (`usesEmailPasswordLogin`, `observeAuthState`, `loadSyncOverview`, `signOut`).

## Still to check

- SET-ACCOUNT-01–02 — Check where focus returns after aborting each sign-in route.
