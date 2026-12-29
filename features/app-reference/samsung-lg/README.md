# Samsung and LG app compared with Android TV

How [NuvioPlusIPTV-SmartTV](https://github.com/tacodong/NuvioPlusIPTV-SmartTV) 1.12.0 (`7314b70d`) does each numbered part of the [Android TV reference](../android-tv/). The pages have the same names. Written December 29, 2026 from the code only; nothing here was tried on a TV. Totals and rows describe 1.12.0; rows changed since then also say "After PR 20".

## Totals

| Area | Same | Different | Missing | Not applicable | Check on screen |
|---|---|---|---|---|---|
| Menus, sign-in, profiles | 94 | 80 | 165 | 5 | 3 |
| Home, Search, Library, Calendar, collections | 319 | 42 | 32 | 3 | 6 |
| Movies, shows, streams | 117 | 25 | 60 | 1 | 0 |
| Live TV and On Demand | 67 | 132 | 240 | 1 | 4 |
| Recordings and downloads | 0 | 0 | 251 | 0 | 0 |
| Player and playback | 146 | 60 | 127 | 28 | 3 |
| Sports | 158 | 114 | 68 | 0 | 1 |
| NuTube, Music, VPN | 70 | 45 | 271 | 2 | 1 |
| Content and integrations | 221 | 143 | 82 | 0 | 0 |
| Sync and tracking | 26 | 32 | 41 | 0 | 2 |
| Everything else | 47 | 23 | 36 | 14 | 0 |
| **All** | **1,265** | **696** | **1,373** | **54** | **20** |

These count numbered parts, not features. A few missing features make up much of the Missing column: recordings and downloads alone are 251. "Different" ranges from another label to a missing choice; many Live TV settings differ only in wording, and their rows start "Behaves the same".

## Largest missing features

- Recording and downloads: [recordings](recordings.md), [settings](settings/recordings-downloads.md)
- On Demand from playlists: `LIVE-11A`, [settings](settings/on-demand.md)
- Remote button changes: [settings](settings/remote-buttons.md)
- Live pause and rewind buffer: `PLAY-06A`, `SET-WATCH-20`
- VPN: [settings](settings/vpn.md)
- First-time setup, settings search, start page and menu choices: `SHELL-03a`, `SET-SHELL-01`, [menu settings](settings/menu-and-features.md)
- Backups and most of sync: [settings](settings/sync-backups.md)
- Channel order, guide matching and logos, guide reminders: `LIVE-07-28`, `LIVE-07-35`, `LIVE-05B-10`
- Sports catch-up replays, spreads and top bar changes: `SPORT-16A`, `SPORT-19B`, `SPORT-35A`
- Home's empty and error messages with Retry: `HOME-01i`

NuTube and Music work on LG only.

## Problems confirmed in the code

All nine are fixed in code in [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20), not yet tried on a TV. The [handoff page](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/blob/main/docs/iptv/android-tv-gaps.md) says what changed, what to try and what is still different.

| Problem | Code |
|---|---|
| Sports "Only Games on My Channels" is saved, but nothing reads it. | `js/ui/screens/sports/mysports/mySportsSettings.js` |
| The guide's Category and Episode numbers switches do nothing: no guide reader fills those values. | `js/ui/screens/livetv/liveTvScreen.js`, `js/livetv/data/xmltvParser.js` |
| Clearing an M3U playlist's guide link keeps the old link. | `js/ui/screens/livetv/liveTvScreen.js`, `js/livetv/data/liveTvSources.js` (`update`) |
| The Live TV player shows 12-hour times on a 24-hour TV until the clock switch is changed. The guide gets it right. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`time`) |
| Tracking's Ratings row says "Off" when Trakt is chosen. | `js/ui/screens/settings/trackingSettingsMethods.js` |
| A score pinned on the game page isn't pinned in the player's own list, and the other way round. | `js/ui/screens/sports/mysports/mySportsActions.js`, `js/livetv/sports/sportsLive.js` |
| A collection's Focus Glow switch does nothing. | `js/ui/screens/collection/collectionEditorScreen.js` |
| Usenet engine settings are shown but not sent on Samsung or LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`) |
| MDBList ratings need a typed key, even when an account is connected. | `js/data/repository/mdbListRepository.js` |

Other possible problems are noted in the rows of each page. They haven't been confirmed.
