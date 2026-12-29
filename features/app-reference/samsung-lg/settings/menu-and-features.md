# Menu & Features — Samsung and LG

Source `7314b70d` (1.12.0). Samsung and LG have no Menu & Features page: you cannot choose the opening page, turn most pages off or change the menu order. The few menu switches that exist are under Settings → Layout → Sidebar & Navigation. NuTube and Music are offered on LG only.

## When the App Starts

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-MENU-01, SET-MENU-21, SET-MENU-22, SET-MENU-23, SET-MENU-24, SET-MENU-25, SET-MENU-26, SET-MENU-27 | Missing | No Open the App On setting. The app opens on Home; LG may instead return to the screen you were on if you come back soon after. | — |

## Pages

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-MENU-02 | Missing | Home is always in the menu. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`ROOT_SIDEBAR_ITEMS`) |
| SET-MENU-03 | Different | Two settings: Show/Hide Discover, then Discover Location with Show in Search (default) or Show in Side Panel. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`sidebarBody`), `js/ui/screens/settings/settingsLayoutActions.js` |
| SET-MENU-04, SET-MENU-05 | Missing | Search and Library are always in the menu. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`sidebarItems`) |
| SET-MENU-06 | Different | A single Hide Calendar switch, off by default. There is no Automatic mode: Calendar is always in the menu unless hidden. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`sidebarBody`), `js/ui/screens/calendar/calendarScreenMethods-01-lifecycle.js` |
| SET-MENU-07 | Missing | No switch to turn Live TV off. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`ROOT_SIDEBAR_ITEMS`) |
| SET-MENU-08 | Missing | No Sports switch, and the menu ignores the saved value. A value synced from another device can still silence game alerts. | `js/livetv/sports/sportsFollowsModel.js` (`showInSidebar`) |
| SET-MENU-09 | Missing | There is no On Demand feature. | `js/livetv/data/m3uParser.js` (`VOD_PATH`) |
| SET-MENU-10 | Missing | There is no recording on the TV, so no Recordings shortcut. | — |
| SET-MENU-11 | Missing | There are no downloads, so no Downloads shortcut. | — |
| SET-MENU-12 | Different | NuTube switch, off by default, worded "Show YouTube in the menu. An account is optional." LG webOS 5 or newer only; hidden on Samsung. | `js/nutube/nutubeSettings.js` (`available`) |
| SET-MENU-13 | Different | Music switch, off by default, worded "Show YouTube Music in the menu. An account is optional." YouTube Music only (no USB or personal servers), and LG only. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`sidebarBody`) |
| SET-MENU-14, SET-MENU-15 | Missing | The menu order is fixed. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`sidebarItems`) |

## Music; How the Menu Looks

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-MENU-16 | Missing | No switch. Music keeps playing while you move between pages and stops for videos. | `js/music/musicPlayer.js` (`tick`) |
| SET-MENU-17 | Missing | No switch. Music pauses when the app is hidden. | `js/music/musicPlayer.js` (`onHidden`) |
| SET-MENU-18 | Different | The line above Live TV is always drawn in the classic sidebar, cannot be turned off, and is not drawn in the other menu styles. | `css/nav-android.css` (`.home-nav-item` for `gotoLiveTv`) |
| SET-MENU-19, SET-MENU-20 | Missing | No Shrink the Menu to Fit and no Put Back the Usual Order. | — |
