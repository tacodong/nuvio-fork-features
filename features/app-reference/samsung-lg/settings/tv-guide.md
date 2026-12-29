# TV guide — Samsung and LG

Source `7314b70d` (1.12.0). There is no TV guide section in app Settings; the display switches are in Live TV under Tools, "Live TV display", with shorter labels and saved only on that TV. Guide days, past hours and a reminders list in Settings are missing.

## Guide Layout

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-GUIDE-01 | Missing | No size control; code exists but nothing opens it. | `js/livetv/data/liveTvGuideDisplay.js` |
| SET-GUIDE-02 | Different | "Bar style" in the player: fade (default) or panel. | `js/ui/screens/livetv/player/livePlayerOverlay.js`, `js/livetv/player/livePlayerPresentation.js` |
| SET-GUIDE-03 | Different | Behaves the same (on by default), labelled "Country flags", for group and channel rows. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/ui/screens/livetv/liveTvScreen.js` (`renderRow`) |
| SET-GUIDE-04 | Same | "Show info panel", on. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-GUIDE-05 | Different | Behaves the same (on); labelled "Preview window". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-06 | Different | Behaves the same (off); labelled "Smaller top". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-07 | Different | On by default; labelled "Poster". | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/ui/screens/livetv/liveTvScreen.js` (`renderHeroInfo`) |
| SET-GUIDE-08 | Same | "Info panel artwork", on. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-GUIDE-09 | Different | Behaves the same (on); labelled "Playlist name". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-10, SET-GUIDE-11 | Different | Behave the same (on); "Channel name & logo" and "Tags" under "Info panel parts". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-12 | Same | "Show title", on. | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-13, SET-GUIDE-14 | Different | Behave the same (on); "Start – end time" and "Time left". | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/ui/screens/livetv/liveTvScreen.js` (`renderHeroInfo`) |
| SET-GUIDE-15 | Different | "Category" switch does nothing: the guide never reads a category. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): works with XMLTV guides. | `js/ui/screens/livetv/liveTvScreen.js` (`renderHeroInfo`), `js/livetv/data/xmltvParser.js` |
| SET-GUIDE-16, SET-GUIDE-17 | Different | Behave the same (on); "Progress bar" and "Description". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-18 | Different | Behaves the same (on); "Channel names". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-19 | Same | "Detailed rows", off. | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-GUIDE-20, SET-GUIDE-21, SET-GUIDE-22 | Different | Same defaults; "Two-line names", "Channel numbers", "Channel logos". | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-GUIDE-23, SET-GUIDE-24 | Missing | Star and catch-up icon always show. | `js/ui/screens/livetv/liveTvScreen.js` (`renderRow`) |
| SET-GUIDE-25 | Different | On by default; "Highlight playing channel". | `js/ui/screens/livetv/liveTvDisplayPanel.js`, `js/livetv/data/liveTvGuideDisplay.js` |
| SET-GUIDE-26, SET-GUIDE-27, SET-GUIDE-28 | Missing | No two-line titles, visible time slots or guide rows. | |
| SET-GUIDE-29 | Different | Behaves the same (off); "Show program times". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-30 | Different | "Episode numbers" switch does nothing: no episode number is read. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): works with XMLTV guides. | `js/ui/screens/livetv/liveTvScreen.js` (`renderHeroInfo`), `js/livetv/data/xmltvParser.js` |
| SET-GUIDE-31 | Different | Behaves the same (on); "Show now line". | `js/ui/screens/livetv/liveTvDisplayPanel.js` |
| SET-GUIDE-32 | Different | On by default, but the badge is taken from the channel or group name, not measured. | `js/ui/screens/livetv/liveTvScreen.js` (`renderRow`) |
| SET-GUIDE-33 | Missing | No frame rate on the info bar. | |
| SET-GUIDE-34 | Different | "Background color", same eight choices, Match Theme by default. | `js/ui/screens/livetv/liveTvDisplayPanel.js` |

## Guide Listings

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-GUIDE-35 | Missing | Fixed at 24 hours ahead for XMLTV guides. | `js/livetv/data/liveTvGuide.js` |
| SET-GUIDE-36 | Missing | Fixed at 2 hours of past shows for XMLTV guides; Xtream catch-up channels use the provider's archive. | `js/livetv/data/liveTvGuide.js` |
| SET-GUIDE-37 | Missing | No clear action. | |

## Reminders

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-GUIDE-38 | Different | No list in Settings; "Reminders" is a sheet in the full-screen player, and messages appear only while watching live full screen. | `js/ui/screens/livetv/player/livePlayerOverlay.js` |
