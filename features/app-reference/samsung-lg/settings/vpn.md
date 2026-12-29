# VPN profiles — Samsung and LG

Source `7314b70d` (1.12.0). There is no VPN, DNS choice or Connection help page. Web apps on these TVs get no system VPN and do not control how the TV looks up addresses, so either feature would need a proxy in the app's background service, which has not been tried.

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-VPN-01, SET-VPN-02, SET-VPN-03, SET-VPN-04, SET-VPN-05, SET-VPN-06, SET-VPN-07, SET-VPN-08 | Missing | No VPN import, protection modes, profile sharing, routing switches or saved profiles. | - |

## Protection and saved-profile dialogs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-VPN-09, SET-VPN-10, SET-VPN-11, SET-VPN-12, SET-VPN-13, SET-VPN-14, SET-VPN-15, SET-VPN-16 | Missing | No VPN pickers or profile menu. | - |

## Connection help

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-VPN-17 | Missing | No DNS choice; the TV's own lookup is used. | - |
| SET-VPN-18 | Missing | No crash report kept from last time. The nearest thing is Settings → About → "Console debug" (latest errors and warnings). | `js/ui/screens/debug/consoleDebugScreen.js` |
| SET-VPN-19, SET-VPN-20, SET-VPN-21 | Missing | No start-up report, poster lookup test or remote button tester. | - |

## Still to check

- Whether a proxy in the background service could offer VPN or DNS choices on LG or Samsung.
