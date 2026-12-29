# Home & menu — Desktop

Open Settings → Live TV & extras → Home & menu. Click a heading to switch the visible section; Back returns to Live TV & extras. Desktop does not render the TV’s menu ordering editor or the phone’s five-slot bar editor.

**Screenshot.** `desktop-settings-menu-features.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MENU-07 | Show Live TV tab | Live TV in the tab bar. Off, it stays reachable from here. | Off; **On** | Live TV settings `showInSidebar` | Menu & Features heading | Different on Desktop. Shows or hides the Live TV destination in app navigation. | Live TV setup sync |
| SET-MENU-08 | Show Sports | The Sports hub in the Live TV tab: scores, your teams, and which channels show each game | Off; **On** | Sports settings `showInSidebar` | Menu & Features heading | Different on Desktop. Enables access to the Sports hub from the Desktop menu when available. | Live TV setup sync |


Default middle order is Search, Library, Calendar, Live TV, Sports, On Demand, Recordings, Downloads, NuTube, Music. Calendar requires follows/episode data or its menu flag, Recordings and Downloads require content, and On Demand needs its sidebar setting and imported content. Those pages are not forced into the menu just because their ordering keys exist. When Live opens, Live in Nuvio, Clock and Calendar are distinct headings; the first two are part of Live TV settings, not the menu editor.

**Code.** `ExtrasSettings.kt` (`ExtrasHeading`, `extrasPageContent`); `PhoneMenu.kt` (`supported`); `LiveTvSettingsPage.kt` (`LiveTvSettingsBody`); `DesktopMenu.kt` (`DesktopMenu.order`, `DesktopMenu.pages`, `rememberDesktopMenuPages`); `LiveTvModels.kt`, `SportsModels.kt`.

Desktop reads the saved menu order but offers no menu order editor. Home and Settings cannot be moved; the hidden list is used for Calendar, Recordings and Downloads only.

## On another Desktop page

| TV ID | TV control | On Desktop |
|---|---|---|
| SET-MENU-12 | NuTube | SET-MEDIA-13 on [Music and NuTube](music-nutube.md) |
| SET-MENU-13 | Music | SET-MEDIA-01 on [Music and NuTube](music-nutube.md) |
| SET-MENU-16 | Keep playing while browsing | SET-MEDIA-02 on [Music and NuTube](music-nutube.md) |
| SET-MENU-17 | Background play | SET-MEDIA-03 on [Music and NuTube](music-nutube.md) |

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-MENU-01 | Open the App On |
| SET-MENU-02 | Home |
| SET-MENU-03 | Discover |
| SET-MENU-04 | Search |
| SET-MENU-05 | Library |
| SET-MENU-06 | Calendar |
| SET-MENU-09 | On Demand |
| SET-MENU-10 | Recordings |
| SET-MENU-11 | Downloads |
| SET-MENU-14 | Move up |
| SET-MENU-15 | Move down |
| SET-MENU-18 | Line Above Live TV |
| SET-MENU-19 | Shrink the Menu to Fit |
| SET-MENU-20 | Put Back the Usual Order |
| SET-MENU-21 | Home startup choice |
| SET-MENU-22 | Live TV startup choice |
| SET-MENU-23 | Sports startup choice |
| SET-MENU-24 | On Demand startup choice |
| SET-MENU-25 | Calendar startup choice |
| SET-MENU-26 | Library startup choice |
| SET-MENU-27 | Search startup choice |
