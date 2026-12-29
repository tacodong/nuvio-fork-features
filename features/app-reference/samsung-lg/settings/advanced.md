# Advanced — Samsung and LG

Source `7314b70d` (1.12.0). No Nuvio Focus Scrolling, image decoding switches, crash reports or playback issue reports. The experience, startup, speed test and cache rows are present.

## Experience mode

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ADV-01, SET-ADV-02 | Same | Same titles and subtitles; no saved mode counts as Advanced. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`) |
| SET-ADV-03 | Same | "Cancel". | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`) |
| SET-ADV-04, SET-ADV-05 | Different | The button reads "Confirm" instead of "Switch to Essential/Advanced"; it has first focus. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`) |

## Performance & navigation; Startup & exit

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ADV-06 | Same | "Fast Horizontal Navigation", off by default. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`), `js/platform/sharedKeys.js` (`isFastHorizontalNavigationEnabled`) |
| SET-ADV-07 | Missing | No "Nuvio Focus Scrolling" switch. |  |
| SET-ADV-08, SET-ADV-09 | Not applicable | The TV browser decodes images; the app cannot choose the bitmap format. |  |
| SET-ADV-10 | Same | "Startup Splash", on by default. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`), `js/core/profile/profileManager.js` (`isStartupSplashEnabled`) |
| SET-ADV-11 | Same | "Remember Last Profile", off by default, kept on this TV. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`) |
| SET-ADV-12 | Same | "Full exit on close", off by default; Back twice within 2 seconds. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`), `js/ui/navigation/appExit.js` (`requestAppExit`) |

## Diagnostics

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ADV-13, SET-ADV-14, SET-ADV-15, SET-ADV-16, SET-ADV-17 | Missing | No crash reporting switch or dialogs. |  |
| SET-ADV-18 | Missing | No playback issue reports. |  |
| SET-ADV-19 | Same | "Playback stats overlay", off by default. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`), `js/data/local/deviceLocalPlayerPreferences.js` (`isPlayerStatsHudButtonEnabled`) |

## Network tests; Cache; DV Diagnostics

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ADV-20 | Different | Same test and fast.com note, with no "Results" heading. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderNetworkTestsSection`), `js/core/network/networkSpeedTestService.js` |
| SET-ADV-21 | Different | Same stages and results, with no "Average Video Bitrate" line or "served from this device" message. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderNetworkTestsSection`) |
| SET-ADV-22 | Same | "Clear Continue Watching Cache", then "Cache cleared". | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`) |
| SET-ADV-23 | Not applicable | The TV's own decoder handles Dolby Vision; the app does not convert it. |  |
