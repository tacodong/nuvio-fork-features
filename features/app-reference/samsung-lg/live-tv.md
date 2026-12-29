# Live TV and playlist On Demand — Samsung and LG

Source `7314b70d` (1.12.0). Live TV covers browsing, the guide and playback from Xtream and M3U playlists, one playlist in use at a time. There is no On Demand from playlists, no downloads, no recording, no Stalker or add-on sources, and much less channel and group management.

### LIVE-01 Playlists & guides

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-01A | Missing | No phone or QR entry; details are typed with the remote. | |
| LIVE-01B | Different | Name, "Xtream login" or "M3U link" and "in use". No status or channel count. OK switches to that playlist; "Edit" and "Remove" sit beside it. | `js/ui/screens/livetv/liveTvScreen.js` (`renderPlaylists`) |
| LIVE-01C | Different | Only "+ Add an Xtream login" and "+ Add an M3U playlist link". No Stalker or add-on source. Reached from Live TV, not from app Settings. | `js/ui/screens/livetv/liveTvScreen.js` (`playlistRows`) |
| LIVE-01D | Missing | No separate guide sources; an M3U playlist has one "Guide link (optional)" field. | |
| LIVE-01E | Different | "Reload channels and guide" (Playlists) and "Refresh playlists and guide" (Tools) reload the playlist in use. | `js/ui/screens/livetv/liveTvScreen.js` (`openTools`) |

### LIVE-02 Add/edit source forms

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-02-01 | Different | "Name (optional)", placeholder "My IPTV". A blank name shows the server host. | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| LIVE-02-02 | Different | "Playlist link". Must start with http:// or https:// (no prefix is added). An Xtream `get.php` link is saved as an Xtream login. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| LIVE-02-03 | Different | "Server address", placeholder "http://example.com:8080". The prefix is added if missing. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| LIVE-02-04, LIVE-02-05 | Missing | No Stalker portal support. | |
| LIVE-02-06 | Different | "Guide link (optional)" on M3U only, when adding and editing; no Xtream guide link. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| LIVE-02-07 | Same | "Username". | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| LIVE-02-08 | Different | "Password" is always masked; there is no login lock. | `js/ui/screens/livetv/liveTvScreen.js` (`renderForm`) |
| LIVE-02-09 | Missing | No user agent field. | |
| LIVE-02-10 | Different | "Backup servers", "Server URLs separated by commas". Entries are not rejected as invalid. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |
| LIVE-02-11, LIVE-02-12, LIVE-02-13, LIVE-02-14, LIVE-02-15, LIVE-02-16, LIVE-02-17, LIVE-02-18, LIVE-02-19, LIVE-02-20 | Missing | No Stalker portal support. | |
| LIVE-02-21 | Missing | No "Include TV channels" switch. | |
| LIVE-02-22 | Same | "Sports Hub Only: On/Off", default Off, on both forms. | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| LIVE-02-23, LIVE-02-24 | Missing | No guide switches; the provider guide or the playlist's linked guide is always loaded. | |
| LIVE-02-25 | Missing | No On Demand from playlists. | |
| LIVE-02-26 | Missing | No separate XMLTV source form. | |
| LIVE-02-27 | Same | "Cancel". | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| LIVE-02-28 | Different | "Save" first checks the login or link with the provider ("Checking with your provider…") and saves only if that works. | `js/ui/screens/livetv/liveTvScreen.js` (`saveForm`) |

### LIVE-03 Source actions, guide selection, offsets and deletion

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-03-01 | Different | "Edit" on the playlist row; no PIN gate and no guide sources. | `js/ui/screens/livetv/liveTvScreen.js` (`onPlaylistKey`) |
| LIVE-03-02 | Different | A field in the Xtream form, "Channel lineup from an M3U link", not a separate action. | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| LIVE-03-03 | Different | Only a reload of the playlist in use. | `js/ui/screens/livetv/liveTvScreen.js` (`playlistRows`) |
| LIVE-03-04 | Different | Switched inside the edit form, then saved. | `js/ui/screens/livetv/liveTvScreen.js` (`formRows`) |
| LIVE-03-05, LIVE-03-06 | Missing | A playlist cannot be disabled. | |
| LIVE-03-07 | Different | "Remove", confirmed with "Press OK again to remove". | `js/ui/screens/livetv/liveTvScreen.js` (`onPlaylistKey`) |
| LIVE-03-08, LIVE-03-09, LIVE-03-10 | Missing | No guide matching, logo preference or stream format choice. | |
| LIVE-03-11 | Missing | The provider's time zone is used automatically; no override. | |
| LIVE-03-12, LIVE-03-13, LIVE-03-14, LIVE-03-15, LIVE-03-16, LIVE-03-17, LIVE-03-18, LIVE-03-19, LIVE-03-20 | Missing | No replay type, guide assignment, time shifts, profile visibility, reordering or guide sources. | |
| LIVE-03-21, LIVE-03-22 | Different | No confirmation window; a second press of "Remove" deletes, moving away cancels. | `js/ui/screens/livetv/liveTvScreen.js` (`onPlaylistKey`) |
| LIVE-03-23 | Missing | No guide or profile lists. | |

### LIVE-04 Channels

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-04A | Different | "Search…", "Favorites", "Recents", "All channels", then the groups of the one playlist in use (collapsible heading) and custom groups. | `js/ui/screens/livetv/liveTvScreen.js` (`groupTiles`) |
| LIVE-04B | Different | OK previews, OK again opens full screen. The quality badge is guessed from the channel or group name. There is no "open full screen on select" option. | `js/ui/screens/livetv/liveTvScreen.js` (`renderRow`) |
| LIVE-04C | Different | Video, LIVE and NEXT cards, "Past shows · N days" and "··· Options". No full-screen button (press OK on the channel). | `js/ui/screens/livetv/liveTvScreen.js` (`renderChannelPreview`) |

### LIVE-05 Guide, show menu and programme information

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-05A | Same | Info panel, group and channel columns and a time grid. | `js/ui/screens/livetv/liveTvScreen.js` (`renderGuide`) |
| LIVE-05B-01 | Missing | The show menu has no "Watch now"; OK on a live cell plays the channel. | `js/ui/screens/livetv/liveTvScreen.js` (`openShowMenu`) |
| LIVE-05B-02 | Different | Labelled "Watch replay" in the show menu, catch-up channels only. No restart from a live buffer. | `js/ui/screens/livetv/liveTvScreen.js` (`openShowMenu`) |
| LIVE-05B-03 | Same | "Program info". | `js/ui/screens/livetv/liveTvScreen.js` (`openShowMenu`) |
| LIVE-05B-04 | Same | "Fix match". | `js/ui/screens/livetv/liveTvScreen.js` (`openFixMatch`) |
| LIVE-05B-05, LIVE-05B-06, LIVE-05B-07, LIVE-05B-08, LIVE-05B-09 | Missing | No recording. | |
| LIVE-05B-10, LIVE-05B-11 | Missing | Not in the guide. Reminders exist only in the full-screen player, for the next show of the channel playing. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| LIVE-05B-12 | Missing | No Calendar bell on guide shows. | |
| LIVE-05B-13 | Same | "Channel options", keeping the chosen show. | `js/ui/screens/livetv/liveTvScreen.js` (`openShowMenu`) |
| LIVE-05B-14 | Same | "Close". | `js/ui/screens/livetv/liveTvScreen.js` (`openProgramInfo`) |
| LIVE-05C | Different | Information shows title, time, channel and description, no poster. "Fix match" searches TMDB with a type filter and "Clear match"; the match only changes artwork. | `js/ui/screens/livetv/liveTvScreen.js` (`openProgramInfo`), `js/ui/screens/livetv/liveTvScreen.js` (`openFixMatch`) |

### LIVE-06 Search, Tools and Live TV display

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-06A | Different | "Search channels" opens the app's Search screen scoped to the guide; there is no Search group in Channels. | `js/ui/screens/livetv/liveTvScreen.js` (`openSearch`) |
| LIVE-06-01 | Same | "Search…". Its hint also promises On Demand, which does not exist. | `js/ui/screens/livetv/liveTvScreen.js` (`openTools`) |
| LIVE-06-02 | Same | "Live TV display"; opens the Guide tab from the guide, Groups & channels otherwise. | `js/ui/screens/livetv/liveTvScreen.js` (`openGear`) |
| LIVE-06-03, LIVE-06-04 | Missing | No group or channel manager. | |
| LIVE-06-05 | Different | Opens a small menu: "Playlists", "New group", "Hidden channels and categories", set or remove PIN. App Settings has no Live TV section. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`) |
| LIVE-06-06, LIVE-06-07 | Missing | Tools has no "Recordings" or "Multiview" (Multiview opens from the player and Sports). | `js/ui/screens/livetv/liveTvScreen.js` (`openTools`) |
| LIVE-06-08 | Same | "Refresh playlists and guide". | `js/ui/screens/livetv/liveTvScreen.js` (`openTools`) |
| LIVE-06-09, LIVE-06-10, LIVE-06-11 | Same | Tabs "Groups & channels", "Guide", "Look & filters". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |

### LIVE-07 Channel options and edit dialogs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-07-01, LIVE-07-02 | Same | "Add to Favorites" / "Remove from Favorites". | `js/ui/screens/livetv/liveTvScreen.js` (`openChannelOptions`) |
| LIVE-07-03, LIVE-07-04 | Missing | Not in channel options; reminders are set only in the player. | |
| LIVE-07-05 | Missing | Not in channel options; only the full-screen player offers Multiview. | |
| LIVE-07-06, LIVE-07-07 | Missing | No recording. | |
| LIVE-07-08 | Different | "Watch from the beginning" or "Watch replay", only where catch-up covers the show. | `js/ui/screens/livetv/liveTvScreen.js` (`openChannelOptions`) |
| LIVE-07-09 | Same | "Watch full screen". | `js/ui/screens/livetv/liveTvScreen.js` (`openChannelOptions`) |
| LIVE-07-10 | Missing | No "Choose stream" here; other feeds are under Backups in the player. | |
| LIVE-07-11 | Same | "Past shows" on catch-up channels. | `js/ui/screens/livetv/liveTvScreen.js` (`openPastShows`) |
| LIVE-07-12 | Different | "Program info" only when a show is known. | `js/ui/screens/livetv/liveTvScreen.js` (`openChannelOptions`) |
| LIVE-07-13 | Missing | Not in channel options; "Find in Nuvio" is in the player. | |
| LIVE-07-14 | Same | "Fix match" when a show is known. | `js/ui/screens/livetv/liveTvScreen.js` (`openFixMatch`) |
| LIVE-07-15 | Missing | No Calendar bell. | |
| LIVE-07-16, LIVE-07-17, LIVE-07-18, LIVE-07-19 | Missing | No recording. | |
| LIVE-07-20 | Missing | One channel cannot be removed from Recents. | |
| LIVE-07-21 | Different | Through "Add to group", then "Remove from <group>". | `js/ui/screens/livetv/liveTvScreen.js` (`openAddToGroup`) |
| LIVE-07-22 | Different | "Add to group", with custom groups and "New group". | `js/ui/screens/livetv/liveTvScreen.js` (`openAddToGroup`) |
| LIVE-07-23 | Missing | One channel at a time. | |
| LIVE-07-24 | Different | Same "Remove from <group>" entry inside "Add to group". | `js/ui/screens/livetv/liveTvScreen.js` (`openAddToGroup`) |
| LIVE-07-25 | Same | "Hide channel". | `js/ui/screens/livetv/liveTvScreen.js` (`openChannelOptions`) |
| LIVE-07-26, LIVE-07-27 | Missing | No hide-group or visibility entry in channel options. | |
| LIVE-07-28, LIVE-07-29, LIVE-07-30, LIVE-07-31, LIVE-07-32, LIVE-07-33 | Missing | Channels cannot be reordered or sorted. | |
| LIVE-07-34 | Same | "Rename channel", starting with the current name. | `js/ui/screens/livetv/liveTvScreen.js` (`openTextPrompt`) |
| LIVE-07-35, LIVE-07-36, LIVE-07-37, LIVE-07-38 | Missing | No guide assignment, logo change or channel renumbering. | |
| LIVE-07-39, LIVE-07-40 | Missing | Not in channel options; refresh and settings are in Tools. | `js/ui/screens/livetv/liveTvScreen.js` (`openTools`) |

### LIVE-08 Group options, visibility, copy and lock

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-08A-01 | Different | Favorites, Recents and All channels have no hold menu. Recents can be cleared with the "Clear" card in the player's Quick Channels. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| LIVE-08A-02, LIVE-08A-03, LIVE-08A-04 | Missing | No favorite groups and no multi-pick of favorites. | |
| LIVE-08A-05 | Same | "Rename category". | `js/ui/screens/livetv/liveTvScreen.js` (`openCategoryMenu`) |
| LIVE-08A-06, LIVE-08A-07 | Different | "Move up" / "Move down", without position hints. | `js/ui/screens/livetv/liveTvScreen.js` (`openCategoryMenu`) |
| LIVE-08A-08, LIVE-08A-09, LIVE-08A-10, LIVE-08A-11, LIVE-08A-12 | Missing | No move to top or bottom, reorder tool, sort choices or copy of a whole group. | |
| LIVE-08A-13 | Different | "New group" is in Live TV settings and "Add to group", not in the group menu. | `js/ui/screens/livetv/liveTvScreen.js` (`newGroup`) |
| LIVE-08A-14, LIVE-08A-15 | Missing | No visibility picker or duplicate-channel grouping. | |
| LIVE-08A-16 | Different | "Remove lock", only after a PIN exists; custom groups cannot be locked. | `js/ui/screens/livetv/liveTvScreen.js` (`lockOption`) |
| LIVE-08A-17 | Different | "Lock with PIN", only after a PIN exists; custom groups cannot be locked. | `js/ui/screens/livetv/liveTvScreen.js` (`lockOption`) |
| LIVE-08A-18 | Same | "Hide category". | `js/ui/screens/livetv/liveTvScreen.js` (`openCategoryMenu`) |
| LIVE-08A-19 | Same | "Delete group" on custom groups, then confirm. | `js/ui/screens/livetv/liveTvScreen.js` (`openCategoryMenu`) |
| LIVE-08A-20, LIVE-08A-21, LIVE-08A-22 | Missing | Holding OK on the playlist heading opens Live TV settings instead. | `js/ui/screens/livetv/liveTvScreen.js` (`openCategoryMenu`) |
| LIVE-08B | Different | Only "Hidden channels and categories", a list that brings hidden items back. | `js/ui/screens/livetv/liveTvScreen.js` (`openHidden`) |
| LIVE-08C | Different | One channel is added to a custom group at a time; "New group" creates one. | `js/ui/screens/livetv/liveTvScreen.js` (`openAddToGroup`) |
| LIVE-08D | Different | "Enter PIN" on an on-screen 4-digit keypad; the locked group is not named. | `js/ui/screens/livetv/liveTvPinPrompt.js` (`promptLiveTvPin`) |

### LIVE-09 Past shows, reminder and alternate streams

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-09A | Different | Day pills and a show list; OK plays. No hold menu on a past show. | `js/ui/screens/livetv/liveTvScreen.js` (`openPastShows`) |
| LIVE-09B | Different | Set only in the player (next show of the current channel). The pop-up ("Watch now" / "Dismiss") appears only while live full screen is open. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| LIVE-09C | Different | "Backups" in the full-screen player and channel list; not offered from the guide or channel options. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
| LIVE-09D | Missing | No "leave paused" question; there is no local pause buffer. | |

### LIVE-10 Multiview workspace, source picker and layout picker

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-10A | Same | Layout, "Streams", "Full screen" / "All panes", "Exit". | `js/ui/screens/sports/overlay/sportsMultiviewScreen.js` |
| LIVE-10B | Different | "Sound: Pn" follows focus; sound cannot be paused. If the TV cannot decode two pictures, one pane plays and the others show scoreboards. | `js/ui/screens/sports/overlay/sportsMultiviewScreen.js`, `js/livetv/sports/sportsMultiviewPlayers.js` |
| LIVE-10C | Same | Games and channels tabs, groups, channels and alternative streams. | `js/ui/screens/sports/overlay/sportsMultiviewScreen.js` |
| LIVE-10D | Same | Eight layouts for one to four screens (wording differs slightly, for example "2 on top, 1 wide below"). | `js/ui/screens/sports/overlay/sportsMultiviewScreen.js` |

### LIVE-11 On Demand — browse, playlist, folders, title actions

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-11A, LIVE-11B, LIVE-11C, LIVE-11D, LIVE-11E, LIVE-11F | Missing | Playlist movies and series are skipped or never requested; there is no On Demand screen and Search has no playlist titles. | |

### LIVE-12 Playlist Downloads

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-12A, LIVE-12B, LIVE-12C | Missing | No downloads. | |

### LIVE-13 Live TV display — individual controls

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| LIVE-13-01 | Same | "Open Live TV on tab": Guide (default), Channels, Last used. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-02 | Same | "Open on group": Last group (default), Favorites, Default group. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-03, LIVE-13-04, LIVE-13-05, LIVE-13-06, LIVE-13-07, LIVE-13-08, LIVE-13-09 | Same | Same switches, all on by default. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-10, LIVE-13-11, LIVE-13-12, LIVE-13-13, LIVE-13-14 | Same | Same switches and defaults. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-15 | Different | On by default, but the badge comes from the channel or group name, not a measurement. | `js/ui/screens/livetv/liveTvScreen.js` (`renderRow`) |
| LIVE-13-16, LIVE-13-17 | Missing | The star and catch-up icon always show; no switches. | `js/ui/screens/livetv/liveTvScreen.js` (`renderRow`) |
| LIVE-13-18, LIVE-13-19 | Same | "Show info panel" and "Info panel artwork", on by default. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-20 | Different | "24-hour clock" follows the TV's locale until chosen, instead of Off. | `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-21, LIVE-13-22, LIVE-13-23 | Same | "Poster" (on), "Smaller top" (off), "Info panel parts" ("All 8" or "n / 8"). | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| LIVE-13-24, LIVE-13-25, LIVE-13-26, LIVE-13-27, LIVE-13-28 | Same | Same part switches. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-29 | Different | The "Category" switch is there but does nothing: the guide never reads a category. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): works with XMLTV guides. | `js/ui/screens/livetv/liveTvScreen.js` (`renderHeroInfo`), `js/livetv/data/xmltvParser.js` |
| LIVE-13-30, LIVE-13-31 | Same | Progress bar and description switches. | `js/ui/screens/livetv/liveTvScreen.js` (`renderHeroInfo`) |
| LIVE-13-32, LIVE-13-33, LIVE-13-34 | Missing | No visible time slots, guide rows or two-line title settings. | |
| LIVE-13-35, LIVE-13-36 | Same | "Preview window" (on), "Detailed rows" (off). | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| LIVE-13-37 | Different | "Episode numbers" is there but does nothing: the guide never reads episode numbers. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): works with XMLTV guides. | `js/ui/screens/livetv/liveTvScreen.js` (`renderHeroInfo`), `js/livetv/data/xmltvParser.js` |
| LIVE-13-38 | Same | "Playlist name", on. | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| LIVE-13-39 | Same | "Background color", Match Theme by default, same seven other colors. | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| LIVE-13-40 | Same | "Language" list, "All" by default. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/guideChannelFilters.js` |
| LIVE-13-41 | Different | "All channels", "Has listings", "Missing listings"; no placeholders choice. | `js/livetv/data/guideChannelFilters.js` |
| LIVE-13-42 | Same | "Include unknown languages", on by default. | `js/livetv/data/guideChannelFilters.js` |
| LIVE-13-43 | Different | "Clear filters" works, but filters are saved on the TV rather than lasting one session. | `js/livetv/data/guideChannelFilters.js` |
| LIVE-13-44 | Different | "All Live TV settings" opens the small Live TV settings menu. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`) |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-LIVE-01 | Samsung and LG only | "Browse by channel name": Left from the grid moves to the channel names. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| L-LIVE-02 | Samsung and LG only | An M3U link that is really an Xtream `get.php` link is turned into an Xtream login. | `js/livetv/data/xtreamClient.js` (`xtreamFromPlaylistUrl`) |

## Still to check

- `LIVE-10B` — How many pictures each Samsung and LG model can show at once; Samsung uses one AVPlay instance per pane, LG one video element per pane.
- Number and channel up/down keys in the guide on Samsung: they are registered only when the full-screen player first opens.
