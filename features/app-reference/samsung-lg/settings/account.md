# Account — Samsung and LG

Source `7314b70d` (1.12.0). Signed-in status, counts and sign-out match. A custom email server has no separate "Sign In" row here.

## Account and sync status

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ACCOUNT-01 | Different | "Sign In with QR" is shown for every signed-out case, including a custom server with email sign-in. | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` (`renderAccountSection`) |
| SET-ACCOUNT-02 | Missing | No "Sign In" row. The "Sign In with QR" row opens a screen that shows the email form on such a server. |  |
| SET-ACCOUNT-03 | Same | "Signed in" and the email ("Linked account" if unknown). | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` (`renderAccountSection`) |
| SET-ACCOUNT-04, SET-ACCOUNT-05 | Same | Total and one row per profile. | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` (`renderAccountSyncOverview`), `js/ui/screens/settings/settingsScreenHelpers-08-update-settings-scroll-indicators.js` (`fetchAccountSyncOverview`) |
| SET-ACCOUNT-06, SET-ACCOUNT-07, SET-ACCOUNT-08 | Same | "Sign Out" opens "Sign out?" with "Cancel" selected, then "Sign Out". | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` (`renderAccountSection`) |
