# Channels & playlists — Samsung and LG

Source `7314b70d` (1.12.0). There is no such section in app Settings: playlists and a few list options are inside Live TV. Only Xtream and M3U playlists are supported, one in use at a time, and most cleanup, sorting and reset tools are missing.

## Playlists & Guides

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SOURCE-01 | Missing | No phone or QR entry. | |
| SET-SOURCE-02 | Different | Row shows name, type and "in use", no status, channel count or expiry; OK switches playlist. | `js/ui/screens/livetv/liveTvScreen.js` (`renderPlaylists`) |
| SET-SOURCE-03 | Different | "+ Add an M3U playlist link". No On Demand import. | `js/ui/screens/livetv/liveTvScreen.js` (`playlistRows`) |
| SET-SOURCE-04 | Different | "+ Add an Xtream login"; checked with the provider before saving. | `js/ui/screens/livetv/liveTvScreen.js` (`playlistRows`), `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| SET-SOURCE-05, SET-SOURCE-06, SET-SOURCE-07, SET-SOURCE-08 | Missing | No Stalker, add-on or separate guide sources. | |
| SET-SOURCE-09 | Different | "Refresh playlists and guide" or "Reload channels and guide", for the playlist in use. | `js/ui/screens/livetv/liveTvScreen.js` (`openTools`) |
| SET-SOURCE-10 | Missing | Fixed at one day. | `js/livetv/data/liveTvRepository.js` |
| SET-SOURCE-11 | Missing | Fixed at 6 hours for XMLTV guides. | `js/livetv/data/liveTvGuide.js` |
| SET-SOURCE-12 | Missing | No update banner setting. | |

### Playlist actions

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SOURCE-13 | Different | "Edit" on the row; no PIN gate. | `js/ui/screens/livetv/liveTvScreen.js` (`onPlaylistKey`) |
| SET-SOURCE-14 | Different | A field in the Xtream form, "Channel lineup from an M3U link". | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| SET-SOURCE-15 | Different | Reload of the playlist in use only. | `js/ui/screens/livetv/liveTvScreen.js` (`playlistRows`) |
| SET-SOURCE-16 | Different | "Sports Hub Only: On/Off" inside the form. | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| SET-SOURCE-17, SET-SOURCE-18 | Missing | No disable or enable. | |
| SET-SOURCE-19 | Different | "Remove", then "Press OK again to remove". | `js/ui/screens/livetv/liveTvScreen.js` (`onPlaylistKey`) |
| SET-SOURCE-20, SET-SOURCE-21, SET-SOURCE-22, SET-SOURCE-23, SET-SOURCE-24, SET-SOURCE-25, SET-SOURCE-26, SET-SOURCE-27, SET-SOURCE-28, SET-SOURCE-29, SET-SOURCE-30 | Missing | No guide matching, logo, stream format, catch-up time zone or format, guide assignment, time shifts, profile visibility or reordering. | |

### Guide actions

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SOURCE-57, SET-SOURCE-58, SET-SOURCE-59, SET-SOURCE-60, SET-SOURCE-61, SET-SOURCE-62 | Missing | No separate guide sources. | |

### Add or edit provider forms

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SOURCE-63 | Different | "Name (optional)", placeholder "My IPTV". | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| SET-SOURCE-64 | Different | "Playlist link"; http:// or https:// required. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| SET-SOURCE-65 | Different | "Server address", placeholder "http://example.com:8080". | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| SET-SOURCE-66 | Same | "Username". | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| SET-SOURCE-67 | Different | "Password", always masked. | `js/ui/screens/livetv/liveTvScreen.js` (`renderForm`) |
| SET-SOURCE-68, SET-SOURCE-69 | Missing | No Stalker. | |
| SET-SOURCE-70 | Different | "Guide link (optional)", M3U only. Clearing it while editing keeps the old link. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): clearing it works, on that TV only. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| SET-SOURCE-71, SET-SOURCE-72 | Missing | No XMLTV source form and no user agent field. | |
| SET-SOURCE-73 | Different | "Backup servers", comma-separated; not validated. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| SET-SOURCE-74, SET-SOURCE-75, SET-SOURCE-76, SET-SOURCE-77, SET-SOURCE-78, SET-SOURCE-79, SET-SOURCE-80, SET-SOURCE-81, SET-SOURCE-82, SET-SOURCE-83, SET-SOURCE-84 | Missing | No Stalker settings and no "Include TV channels". | |
| SET-SOURCE-85 | Different | "Sports Hub Only", off by default. | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| SET-SOURCE-86, SET-SOURCE-87, SET-SOURCE-88 | Missing | No guide switches and no On Demand switch. | |
| SET-SOURCE-89 | Same | "Cancel". | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| SET-SOURCE-90 | Different | "Save" verifies with the provider first; errors show in the form. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |

## Channels

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SOURCE-31, SET-SOURCE-32, SET-SOURCE-33, SET-SOURCE-34 | Missing | No channel or group name cleanup. | |
| SET-SOURCE-35 | Different | M3U film and episode entries are always left out; no switch. | `js/livetv/data/m3uParser.js` |
| SET-SOURCE-36, SET-SOURCE-37 | Different | One list, "Hidden channels and categories"; OK shows an item again. | `js/ui/screens/livetv/liveTvScreen.js` (`openHidden`) |
| SET-SOURCE-38 | Different | No list; delete a custom group by holding OK on it. | `js/ui/screens/livetv/liveTvScreen.js` (`openCategoryMenu`) |
| SET-SOURCE-39 | Missing | No clear favorites. | |
| SET-SOURCE-40 | Different | "Clear" card in the player's Quick Channels, not in settings. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| SET-SOURCE-41, SET-SOURCE-42, SET-SOURCE-43, SET-SOURCE-44, SET-SOURCE-45 | Missing | No resets for names, order, copies or guide assignments. | |

## Groups

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SOURCE-46, SET-SOURCE-47, SET-SOURCE-48 | Different | On by default; "Favorites", "Recents", "All channels" under Live TV display, "Built-in groups". | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-SOURCE-49, SET-SOURCE-50, SET-SOURCE-51 | Different | On by default; "Group by playlist", "Group icons", "Channel counts". Only the playlist in use is listed. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/ui/screens/livetv/liveTvScreen.js` (`groupTiles`) |
| SET-SOURCE-52 | Missing | No group order choice (groups move one at a time). | |
| SET-SOURCE-53 | Missing | No duplicate grouping in Live TV. | |
| SET-SOURCE-54 | Different | Only "Check channels automatically" (on/off) in Sports channel settings. | `js/ui/screens/sports/channels/channelDialogs.js` |
| SET-SOURCE-55 | Missing | Channels keep playlist order. | |
| SET-SOURCE-56 | Different | Behaves the same (off); "Number 1, 2, 3…" under Live TV display. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-SOURCE-01 | Samsung and LG only | An M3U link that is really an Xtream `get.php` link is saved as an Xtream login. | `js/livetv/data/xtreamClient.js` (`xtreamFromPlaylistUrl`) |
| L-SOURCE-02 | Samsung and LG only | For invited accounts, "Setup Sync" on the playlists screen shares playlists through a test server, off by default. | `js/ui/screens/livetv/liveTvScreen.js` (`renderPlaylists`), `js/livetv/sync/liveTvSetupSync.js` |
