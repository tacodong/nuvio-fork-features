# Watching — Samsung and LG

Source `7314b70d` (1.12.0). There is no Watching section in app Settings: a few options are in the full-screen player and in Live TV display, and Home rows are set up under Home catalog ordering. Pause and rewind, surfing, buffer and sound settings, clock placement and Home preview are missing.

## Changing channels

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-01, SET-WATCH-02 | Missing | No simple mode and no "OK opens full screen"; with the preview off OK plays full screen. | `js/ui/screens/livetv/liveTvScreen.js` (`play`) |
| SET-WATCH-03 | Different | "Browse by channel name" (off): Left reaches the names column; picking a group still focuses the schedule. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/ui/screens/livetv/liveTvScreen.js` (`selectGroup`) |
| SET-WATCH-04 | Different | "Overlay mode" (on); off makes Left show the play bar, not the guide group list. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| SET-WATCH-05 | Different | "Keep list open" (off). | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-06 | Different | "Show details" (on). | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-07 | Different | Channel keys always stay within the current group; no All Channels choice. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`zap`) |
| SET-WATCH-08, SET-WATCH-09 | Missing | No channel surfing or reverse option. | |
| SET-WATCH-10 | Different | "Show Quick Channels" (on) with Recently Watched and Favorites only. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-11 | Different | "Backup grouping": Source (default), Quality or Off; nothing can be reordered. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-12 | Different | "Bar darkness": Light, Standard (default), Dark. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-13 | Different | "Info bar stays for": adds 30 seconds; default 5. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |

### Quick Channels

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-54 | Same | "Show Quick Channels", on. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-55 | Different | A switch, "Always open the first list" (off), instead of "Opens On". | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| SET-WATCH-56 | Same | "Recently Watched", on by default. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-57 | Check on screen | "Favorites" exists and is off by default on Samsung and LG; the Android default for this list is not stated. | `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-58, SET-WATCH-59, SET-WATCH-60, SET-WATCH-61, SET-WATCH-62, SET-WATCH-63 | Missing | No added group lists and no list ordering. | |

### Backup order

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-64 | Different | "Backup grouping" cycles Source, Quality, Off. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| SET-WATCH-65, SET-WATCH-66, SET-WATCH-67, SET-WATCH-68, SET-WATCH-69, SET-WATCH-70, SET-WATCH-71, SET-WATCH-72, SET-WATCH-73 | Missing | No ordering of playlists, qualities or preferred groups in Live TV. | |

## Picture & sound

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-14, SET-WATCH-15, SET-WATCH-16 | Check on screen | No Live TV setting; the app-wide subtitle language and appearance settings may or may not apply to live captions. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| SET-WATCH-17, SET-WATCH-18, SET-WATCH-19 | Missing | No per-channel audio offsets, passthrough or frame rate matching setting. | |
| SET-WATCH-20, SET-WATCH-21, SET-WATCH-22, SET-WATCH-23 | Missing | Pause uses the TV's player; there is no rewind buffer or catch-up cache. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| SET-WATCH-24 | Different | Always tries HLS first for catch-up; no switch. | `js/livetv/data/catchupUrlBuilder.js` |
| SET-WATCH-25, SET-WATCH-26 | Missing | No live buffer settings ("Target Buffer Size" is for MKV and MP4 files). | `js/ui/screens/settings/settingsScreenPlaybackMarkup-06-section.js` |
| SET-WATCH-27 | Different | Always retries a stopped stream; no switch. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| SET-WATCH-28 | Different | "Automatic backups", on by default. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |

## When Live TV opens

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-29 | Different | Behaves the same; labelled "Open on group". | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-WATCH-30 | Different | Behaves the same; labelled "Open Live TV on tab". | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-WATCH-31 | Different | The preview only comes back to a channel previewed since the app started; nothing plays on a fresh start. | `js/ui/screens/livetv/liveTvScreen.js` (`resumePreview`) |
| SET-WATCH-32 | Missing | No start in full screen. | |

## Home preview

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-33, SET-WATCH-34, SET-WATCH-35, SET-WATCH-36 | Missing | Home cards do not preview; OK plays full screen. | `js/livetv/home/homeLiveRowsScreen.js` |

## Clock

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-37 | Different | Only a "Clock" switch in the play bar layout: shown with the controls or not. No "Always". | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-WATCH-38, SET-WATCH-39, SET-WATCH-40, SET-WATCH-41 | Missing | No persistent corner clock. | |
| SET-WATCH-42 | Different | "24-hour clock" follows the TV until chosen; the player shows 12-hour unless the switch was turned on. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): the player follows the TV too. | `js/livetv/data/liveTvGuideDisplay.js`, `js/ui/screens/livetv/player/livePlayerOverlay.js` |

## Live TV in Nuvio

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-WATCH-43 | Not applicable | It shapes cards on the Android launcher; Samsung and LG have no such row. | |
| SET-WATCH-44 | Different | Off until added with "Add a Live TV or Sports row" in Home catalog ordering; several rows allowed, per profile. | `js/livetv/home/homeLiveRowsDialog.js`, `js/livetv/home/homeLiveRowsStore.js` |
| SET-WATCH-45 | Different | Favorites, Recently watched or a playlist group, plus live sports rows. | `js/livetv/home/homeLiveRowsDialog.js` |
| SET-WATCH-46 | Different | "Row name"; default names are "Favorite Channels" or "Recently Watched Channels" and so on, not "Live TV". | `js/livetv/home/homeLiveRowsDialog.js`, `js/livetv/home/homeLiveRowsStore.js` |
| SET-WATCH-47 | Different | "Order": "Same as the guide", "Channel number", "Ending soonest". | `js/livetv/home/homeLiveRowsDialog.js` |
| SET-WATCH-48 | Different | "Hide channels with no guide", off by default. | `js/livetv/home/homeLiveRowsDialog.js`, `js/livetv/home/homeLiveRowsStore.js` |
| SET-WATCH-49 | Missing | OK always plays. | `js/livetv/home/homeLiveRowsScreen.js` |
| SET-WATCH-50 | Different | "Show what's on next", on by default. | `js/livetv/home/homeLiveRowsDialog.js`, `js/livetv/home/homeLiveRowsStore.js` |
| SET-WATCH-51, SET-WATCH-52, SET-WATCH-53 | Missing | No compact cards, no search result order (the Live TV row comes first) and no preview behind Search. | `js/livetv/search/liveTvSearchRow.js` |

## Still to check

- `SET-WATCH-14` to `SET-WATCH-16` — Whether captions start by themselves on a live channel and follow the app's subtitle appearance on each TV.
