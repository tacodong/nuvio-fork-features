# Menu & Features — Android TV

Open Settings → Live TV & extras → Home & menu → Menu & Features to choose the startup page, which features are visible and their order in the side menu. Back from a picker returns to the row; Back from the pane returns to Live TV & extras. The heading says “What's in the app, its order in the side menu, and the page it opens on. A page that's off is off everywhere.” Recordings and Downloads are exceptions: their switches only hide their menu shortcuts.

## When the App Starts

**Screenshot.** `tv-settings-menu-features.jpg`, `tv-settings-menu-start.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MENU-01 | Open the App On | The app opens straight on this page; Back opens the menu as usual. Takes effect the next time the app starts. | Open startup picker | Live TV preferences `open_on` | Always; each non-Home choice requires its page enabled, and On Demand also requires imported content and an enabled shortcut | Changes the initial page on the next app start. | Live TV setup sync |
| SET-MENU-21 | Home | — | **Home** | Live TV preferences `open_on`, `side_menu_hidden` | First; always | Opens Home on next startup and unhides Home in the menu. | Live TV setup sync |
| SET-MENU-22 | Live TV | — | Live TV | Live TV preferences `open_on` | Show Live TV on | Opens the Live TV destination on next startup. | Live TV setup sync |
| SET-MENU-23 | Sports | — | Sports | Live TV preferences `open_on` | Show Sports on | Opens Sports on next startup. | Live TV setup sync |
| SET-MENU-24 | On Demand | — | On Demand | Live TV preferences `open_on` | On Demand on, visible in the menu and has imported content | Opens provider movies and shows on next startup. | Live TV setup sync |
| SET-MENU-25 | Calendar | — | Calendar | Live TV preferences `open_on` | Calendar is not in the hidden list | Opens Calendar on next startup. | Live TV setup sync |
| SET-MENU-26 | Library | — | Library | Live TV preferences `open_on` | Library is not in the hidden list | Opens Library on next startup. | Live TV setup sync |
| SET-MENU-27 | Search | — | Search | Live TV preferences `open_on` | Search is not in the hidden list | Opens Search on next startup. | Live TV setup sync |

Home is always in the picker; selecting it unhides Home as well as changing the startup page. If the configured route cannot be resolved the displayed effective startup choice is Home. Back from the startup page opens the main menu as usual.

## Pages

“OK turns a page on or off. The arrows move it up or down the menu. Settings always stays at the bottom.” Up/Down move through page controls; Left/Right reach the “Move up” and “Move down” arrow buttons. OK activates the focused switch, picker or move button. The first item cannot move up and the last cannot move down. A move swaps the entry with its neighbor; it does not turn either entry on or off. The display follows saved order; duplicates/unknown IDs are discarded and missing IDs are inserted after their usual predecessor.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MENU-02 | Home | Continue Watching, new-episode cards and your rows. To take Home off the menu, open the app on another page first (above). | Off; **On** | Live TV preferences `side_menu_hidden`, `home` | Always; cannot be turned off while Home is the resolved startup page | When off, Home leaves the menu and routes that would return there go to the startup page. | Live TV setup sync |
| SET-MENU-03 | Discover | Browse by genre, network and more | In the menu; **Inside Search**; Off | Profile `layout_settings/discover_location` | Always | Gives Discover its own menu entry, a Search tab, or removes it. | Account (profile settings) |
| SET-MENU-04 | Search | Search movies, shows, channels and On Demand | Off; **On** | Live TV preferences `side_menu_hidden`, `search` | Always | Shows or hides Search. | Live TV setup sync |
| SET-MENU-05 | Library | Your saved movies and shows | Off; **On** | Live TV preferences `side_menu_hidden`, `library` | Always | Shows or hides Library. | Live TV setup sync |
| SET-MENU-06 | Calendar | Shows up in the menu by itself once your shows (watch history, Library or a bell) have episodes coming | **Automatic**; Always in the menu; Off | Live TV preferences `calendar_menu` and `side_menu_hidden`, `calendar` | Always | Adds Calendar automatically for upcoming shows, persistently, or removes Calendar and its related bells/cards. | Live TV setup sync |
| SET-MENU-07 | Live TV | The guide, Recordings, the Live TV row on Home and channels in Search | Off; **On** | Live TV preferences `show_in_sidebar` | Always | Enables or disables the Live TV feature and its entry points. | Live TV setup sync |
| SET-MENU-08 | Sports | The Sports page, game reminders and scores on the info bar | Off; **On** | Sports preferences `show_in_sidebar` | Always | Enables or disables Sports, reminders and score surfaces. | Live TV setup sync |
| SET-MENU-09 | On Demand | Your provider's movies and series: the page, in Search and in the stream list | **On**; Off the menu only; Off | Live TV preferences `on_demand_enabled`, `on_demand_in_sidebar` | Always | Controls both the menu entry and whether provider titles appear in Search and stream lists. | Live TV setup sync |
| SET-MENU-10 | Recordings | In the menu once anything is recorded or set to record. Always in Live TV too (● by the guide's ⚙) | Off; **On** | Live TV preferences `recordings_in_sidebar` | Always | Toggles only the automatic Recordings shortcut. | Live TV setup sync |
| SET-MENU-11 | Downloads | In the menu once anything is downloaded. Always in On Demand and Library too | Off; **On** | Live TV preferences `side_menu_hidden`, `downloads` | Always | Toggles only the automatic Downloads shortcut. | Live TV setup sync |
| SET-MENU-12 | NuTube | Find and play videos from YouTube. Off until you enable it. | **Off**; On | Live TV preferences `videos_enabled` | Video feature available | Enables the NuTube feature. | Live TV setup sync |
| SET-MENU-13 | Music | Browse songs, albums and playlists, or play music from USB and personal servers. | **Off**; On | Live TV preferences `music_enabled` | Always | Enables the Music feature. | Live TV setup sync |
| SET-MENU-14 | Move up | — | Move | Live TV preferences `side_menu_order` | Page has a preceding entry | Swaps the page with the preceding entry. | Live TV setup sync |
| SET-MENU-15 | Move down | — | Move | Live TV preferences `side_menu_order` | Page has a following entry | Swaps the page with the following entry. | Live TV setup sync |

Trying to hide Home when it is the startup page says “Pick another page in Open the App On first”. If another startup page is selected, Home’s subtitle instead ends “Off: Home leaves the menu, and anything that would go back to Home goes to the page the app opens on.” Recordings off: “Off the menu only: recording still works, and Recordings is always in Live TV (● by the guide's ⚙)”. Downloads off: “Off the menu only: downloads still work, and Downloads is always in On Demand and Library”.

The Discover picker labels mean “Its own page in the side menu”, “A tab on the Search page”, and Off. Calendar’s picker descriptions are “In the menu once your shows have episodes coming”, “Including Airing Today, before you follow anything”, and “No Calendar, no bells, no new-episode cards on Home”. Calendar Always row: “Release dates of your shows and movies, bells on show pages and new-episode cards on Home”; Calendar Off: “Off: no bells on show pages, no new-episode cards on Home”. On Demand’s picker descriptions are “In the menu, in Search and in the stream list”, “No page in the menu; still in Search and in the stream list”, and “Nowhere: no page, no Search results, not in the stream list”. Its row explains import is required when On but no titles have been imported, and reports Search and stream availability when off-menu. The current choice is initially selected in each picker; OK commits and Back dismisses.

## Music; How the Menu Looks

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-MENU-16 | Keep playing while browsing | Music pauses when a video starts. Turn off to pause when you leave Music. | Off; **On** | Live TV preferences `music_while_browsing` | Music enabled | Continues playback while navigating inside Nuvio unless a video starts. | Live TV setup sync |
| SET-MENU-17 | Background play | Keep music playing when you leave Nuvio for the home screen. | **Off**; On | Live TV preferences `music_background_play` | Music enabled | Allows music to keep playing outside the app. | Live TV setup sync |
| SET-MENU-18 | Line Above Live TV | The thin line between Nuvio's pages and the Live TV pages. Off: the pages sit a little closer together. | Off; **On** | Live TV preferences `side_menu_line` | Always | Draws a separator above the first visible Live TV family page. | Live TV setup sync |
| SET-MENU-19 | Shrink the Menu to Fit | When there are more pages than fit on screen, the menu gets a little smaller so everything shows without scrolling. Off: the menu scrolls. | Off; **On** | Live TV preferences `side_menu_fit` | Always | Scales the side menu down when otherwise too tall. | Live TV setup sync |
| SET-MENU-20 | Put Back the Usual Order | Home, Discover, Search, Library, Calendar, Live TV, Sports, On Demand, Recordings | Reset | Live TV preferences `side_menu_order` | Always | Restores those entries in order, followed by Downloads, NuTube and Music, without turning entries on. | Live TV setup sync |

Reset shows “Menu order put back”. See [Modern Interface: Units and scale](../../../modern-interface/spec.md#units-and-scale) for sizing of the separate Live TV screens.

**Code.** `ui/screens/settings/SideMenuSettingsContent.kt` (`SideMenuSettingsContent`, `ArrowButton`); `livetv/calendar/CalendarModels.kt` (`SideMenuPages.order`, `DEFAULT_ORDER`); `livetv/data/LiveTvPreferences.kt`; `livetv/model/LiveTvModels.kt`; `livetv/sports/SportsModels.kt`; `data/local/LayoutPreferenceDataStore.kt`.

## Still to check

- SET-MENU-03, SET-MENU-06, SET-MENU-09 — Give Discover, Calendar, and On Demand picker values individual rows and verify focus after Back.
- SET-MENU-14–15 — Check whether focus follows the moved page or remains at its previous position.
