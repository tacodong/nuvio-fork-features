# Settings shell — Samsung and LG

Source `7314b70d` (1.12.0). There is no settings search, no "Live TV & extras" category and no Debug category. Live TV, Sports, Music and NuTube keep their own settings inside those screens.

## Categories

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SHELL-65 | Same | Settings opens from the side menu on the last used or first category. | `js/ui/screens/settings/settingsScreenHelpers-03-clamp-subtitle-text-opacity.js` (`SECTION_META`), `js/ui/screens/settings/settingsScreenHelpers-08-update-settings-scroll-indicators.js` (`getVisibleSections`) |
| SET-SHELL-66 | Different | Back closes a dialog or nested page, then opens the side menu (from the rail or the options). Back again leaves the app. | `js/ui/screens/settings/settingsScreenMethods-14-activate-focused.js` (`onKeyDown`) |
| SET-SHELL-01 | Missing | No settings search. |  |
| SET-SHELL-02, SET-SHELL-03 | Same | Shown to the primary profile only; Account is the first category. | `js/ui/screens/settings/settingsScreenHelpers-08-update-settings-scroll-indicators.js` (`getVisibleSections`) |
| SET-SHELL-04 | Same | "Watch party" when the service is available. | `js/ui/screens/settings/settingsWatchPartySection.js` (`isWatchPartySectionVisible`) |
| SET-SHELL-05, SET-SHELL-06, SET-SHELL-07, SET-SHELL-08, SET-SHELL-10, SET-SHELL-11, SET-SHELL-12, SET-SHELL-13 | Same | Same categories in the same order. | `js/ui/screens/settings/settingsScreenHelpers-03-clamp-subtitle-text-opacity.js` (`SECTION_META`) |
| SET-SHELL-09 | Missing | No "Live TV & extras" category in Settings. |  |
| SET-SHELL-14 | Missing | No Debug category. |  |

## Live TV & extras

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SHELL-15, SET-SHELL-16 | Different | Not in Settings. Playlists and guide links are in Live TV > Tools > Live TV settings > Playlists. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`) |
| SET-SHELL-17 | Different | Not a heading. Hidden channels are under Live TV settings, and Quick Channels has its own page inside Live TV. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`) |
| SET-SHELL-18 | Different | Not a heading. "New group" and category options are inside Live TV. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`) |
| SET-SHELL-19, SET-SHELL-20 | Different | Guide display choices are a panel inside Live TV ("Groups & channels", "Guide", "Look & filters"). | `js/ui/screens/livetv/liveTvDisplayPanel.js` (`DISPLAY_TABS`) |
| SET-SHELL-21, SET-SHELL-22, SET-SHELL-23, SET-SHELL-24, SET-SHELL-25, SET-SHELL-26 | Missing | No settings for listing retention, programme reminders, changing channels, picture and sound, or remote buttons. |  |
| SET-SHELL-27, SET-SHELL-28, SET-SHELL-29, SET-SHELL-30, SET-SHELL-31, SET-SHELL-32 | Different | Inside the Sports screen: "Your Teams", "Watching", "Reminders", "Channels", "Replays & Highlights". | `js/ui/screens/sports/mysports/mySportsSettings.js` |
| SET-SHELL-33, SET-SHELL-34, SET-SHELL-35, SET-SHELL-36, SET-SHELL-37 | Missing | No On Demand, source, seek thumbnail or watch statistics settings. |  |
| SET-SHELL-38, SET-SHELL-39, SET-SHELL-40 | Missing | No recordings or downloads. |  |
| SET-SHELL-41, SET-SHELL-42, SET-SHELL-43 | Different | Settings sit inside the Music and NuTube screens. LG only. | `js/ui/screens/music/musicScreen.js`, `js/ui/screens/nutube/nutubeScreen.js` |
| SET-SHELL-44, SET-SHELL-45 | Different | Only a few switches in Settings > Layout (Calendar, NuTube, Music). No startup page or menu order. | `js/ui/screens/settings/settingsLayoutMarkup.js` |
| SET-SHELL-46 | Different | Only "Open Live TV on tab" in the Live TV display panel. | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-SHELL-47 | Missing | No preview, integration or search settings group. |  |
| SET-SHELL-48 | Different | Only a "24-hour clock" switch in the Live TV display panel. | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-SHELL-49 | Missing | No calendar settings group. |  |
| SET-SHELL-50 | Different | A Live TV PIN: "Set Live TV PIN" / "Remove Live TV PIN" inside Live TV. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`), `js/ui/screens/livetv/liveTvLockGate.js` |
| SET-SHELL-51 | Missing | No "Internet & app" group. |  |
| SET-SHELL-52 | Not applicable | A web app on these TVs cannot run a VPN. |  |
| SET-SHELL-53, SET-SHELL-54, SET-SHELL-55 | Missing | No connection and help, TV setup or webhook settings. |  |
| SET-SHELL-56 | Different | No group. Only Live TV setup sync, on the Playlists page. | `js/ui/screens/livetv/liveTvScreen.js` (`openPlaylists`), `js/livetv/sync/liveTvSetupSyncService.js` |
| SET-SHELL-57 | Missing | No profile sharing or matching controls. |  |
| SET-SHELL-58 | Different | "Sync now" or "Setup Sync is off" row on the Playlists page. | `js/ui/screens/livetv/liveTvScreen.js` (`openPlaylists`) |
| SET-SHELL-59 | Missing | No settings backup or restore. |  |

## Search

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SHELL-60, SET-SHELL-61, SET-SHELL-62, SET-SHELL-63, SET-SHELL-64 | Missing | No settings search. |  |

## Still to check

- SET-SHELL-05 — whether every Appearance option listed by Android is present; see the Appearance page.
- SET-SHELL-21, SET-SHELL-24, SET-SHELL-25 — single options inside the Live TV player were not traced; only the absence of a settings group was checked.
