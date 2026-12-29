# Advanced — Android TV

Open Settings → Advanced for performance, startup, diagnostics, network tests and clearing the Continue Watching cache. In Essential mode this page only offers switching to Advanced. Back closes the current confirmation or picker first; then it returns to the rail.

## Experience mode

**Screenshot.** `tv-settings-advanced.jpg`, `tv-settings-advanced-experience.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ADV-01 | Switch to Essential | Hide advanced setup surfaces without changing your saved values. | Essential; **Advanced if no mode is loaded** | Profile `experience_settings/mode` | Advanced mode | Opens confirmation to hide advanced controls while leaving their stored values unchanged. | Account (profile settings) |
| SET-ADV-02 | Switch to Advanced | Show full layout, plug-in, integration, catalog, collection, and tuning settings. | Advanced | Profile `experience_settings/mode` | Essential mode | Opens confirmation to restore the full Settings surface. | Account (profile settings) |
| SET-ADV-03 | Cancel | — | Dismiss | — | Either confirmation | Keeps the current mode. | — |
| SET-ADV-04 | Switch to Essential | — | **Initial focus** | Profile `experience_settings/mode` | Switch to Essential? | Applies Essential and dismisses. | Account (profile settings) |
| SET-ADV-05 | Switch to Advanced | — | **Initial focus** | Profile `experience_settings/mode` | Switch to Advanced? | Applies Advanced and dismisses. | Account (profile settings) |

Full mode subtitle: “Performance, navigation, cache, and diagnostics”. Essential subtitle: “Switch to Advanced for the full settings surface.” “Switch to Essential?” says “Advanced setup surfaces will be hidden, but your saved settings stay unchanged. You can switch back anytime.” “Switch to Advanced?” says “This reveals the full settings surface, including advanced setup, catalog, collection, and tuning controls.” Left/Right move between buttons; Back cancels.

**Code.** `NetworkSettingsScreen.kt` (`AdvancedSettingsContent`), `SettingsScreen.kt` (`EssentialAdvancedSettingsContent`), `ExperienceModeConfirmationDialog.kt`, `ExperienceModeSettingsViewModel.kt`, `data/local/ExperienceModeDataStore.kt`.

## Performance & navigation; Startup & exit

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ADV-06 | Fast Horizontal Navigation | Increase D-pad repeat speed in rows while keeping repeat throttling enabled. | **Off**; On | Profile `layout_settings/fast_horizontal_navigation_enabled` | Advanced mode | Speeds up repeated Left/Right navigation in rows. | Account (profile settings) |
| SET-ADV-07 | Nuvio Focus Scrolling | Use Nuvio's custom global focus scroll animation and positioning. | Off; **On** | Profile `layout_settings/smooth_bring_into_view_enabled` | Advanced mode | Enables custom animation and placement for scrolling the focused item into view. | Account (profile settings) |
| SET-ADV-08 | RGB565 image decoding | Use lower-memory 16-bit color for eligible opaque images. Changing this restarts the app. | Off; **On** | Shared `image_performance/rgb565_enabled` | Advanced mode | Restarts the app with lower memory image decoding for eligible images. | Live TV setup sync |
| SET-ADV-09 | Hardware image decoding | Keep decoded images only in graphics memory. Uses less RAM, but loading new images can stutter on weaker GPUs. | **Off**; On | Shared `image_performance/hardware_bitmaps_enabled` | Advanced mode | Changes bitmap allocation and clears the image memory cache immediately. | Live TV setup sync |
| SET-ADV-10 | Startup Splash | Show logo and loading indicator after selecting a profile | Off; **On** | `profile_settings/startup_splash_enabled` | Advanced mode | Shows the startup splash after profile selection. | Live TV setup sync |
| SET-ADV-11 | Remember Last Profile | Remember last selected profile at startup | **Off**; On | `profile_settings/remember_last_profile_enabled` | Advanced mode | Reuses the last profile on startup instead of requiring a selection when it can be resumed. | Live TV setup sync |
| SET-ADV-12 | Full exit on close | Fully terminate the app and free memory when exiting. Requires pressing back twice to confirm. | **Off**; On | `profile_settings/confirm_exit_enabled` | Advanced mode | Makes exiting terminate the process after confirmation. | Live TV setup sync |

**Code.** `NetworkSettingsScreen.kt` (`AdvancedSettingsContent`); `AdvancedSettingsViewModel.kt` (`onEvent`); `data/local/ImagePerformancePreferences.kt`, `LayoutPreferenceDataStore.kt`, `ProfileDataStore.kt`; `core/profile/ProfileManager.kt`.

## Diagnostics

**Screenshot.** `tv-settings-advanced-crash-reports.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ADV-13 | Sentry crash reports | Send crash and ANR reports with safe context. On by default. | Off; **On** | Global Sentry `enabled` | Advanced mode | Opens an explanation and confirmation before changing reporting. | Live TV setup sync |
| SET-ADV-14 | Keep on | — | Dismiss | — | Turn off crash reports? | Leaves reporting on. | — |
| SET-ADV-15 | Turn off | — | Confirm | Global Sentry `enabled` | Turn off crash reports? | Disables future reporting. | Live TV setup sync |
| SET-ADV-16 | Cancel | — | Dismiss | — | Turn on crash reports? | Leaves reporting off. | — |
| SET-ADV-17 | Turn on | — | Confirm | Global Sentry `enabled` | Turn on crash reports? | Enables crash and ANR reporting. | Live TV setup sync |
| SET-ADV-18 | Playback issue reports | Show report buttons during playback, long loading, and playback errors | **Off**; On | Profile `player_settings/playback_issue_reports_enabled` | Advanced mode | Makes report buttons visible in playback and its loading/error UI. | Account (profile settings) |
| SET-ADV-19 | Playback stats overlay | Show a button in stream info to toggle live cpu, memory, buffer, bitrate and thermal readings during playback | **Off**; On | Global `device_player/player_stats_hud_enabled` | Advanced mode | Adds the stats control to stream info. | Live TV setup sync |

“Turn off crash reports?”: “Future crashes and current ANRs from this device will not be reported. This can make device-specific bugs much harder to fix.” “Turn on crash reports?”: “Crash reports help identify device-specific failures without asking you to reproduce the issue with ADB logs.” Both say “How it helps” / “Reports are grouped by app version, device model, Android version, and stack trace so the most common real crashes can be fixed first.” “Sent”: “Crashes, current ANRs, stack traces, app version, build type, flavor, device and OS metadata, plus safe network breadcrumbs with method, host, path, status, duration, and exception type.” “Not sent”: “Passwords, access tokens, refresh tokens, request bodies, response bodies, headers, cookies, screenshots, view hierarchy, session replay, raw diagnostics, and stream URL query or fragment values.” Back dismisses.

**Code.** `NetworkSettingsScreen.kt` (`AdvancedSettingsContent`); `SentrySettingsDialog.kt` (`SentrySettingsDialog`); `AdvancedSettingsViewModel.kt`; `SentrySettingsDataStore.kt`, `PlayerSettingsDataStore.kt`, `DeviceLocalPlayerPreferences.kt`.

## Network tests; Cache; DV Diagnostics

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ADV-20 | Run Speed Test | Measure download speed and latency | Run | Result in screen state | Advanced; disabled while running | Measures latency in milliseconds and download speed in megabits per second. | This device only |
| SET-ADV-21 | Run Last Played Stream Speed Test | Server: [host] | Run | Result in screen state | An earlier stream has a non-local URL; disabled while running | Measures baseline and parallel throughput to the last stream server. | This device only |
| SET-ADV-22 | Clear Continue Watching Cache | Remove cached thumbnails, titles, and enrichment data for Continue Watching, and check the calendar schedules again | Clear | Continue Watching enrichment cache for the active profile and calendar cache | Advanced | Clears stored enrichment and expires calendar data for rechecking. | This device only |
| SET-ADV-23 | Conversion mode | Conversion mode (auto-selected, do not change unless instructed). Pick one to force it; None uses auto. Active only when DV7 Handling is Convert to DV8.1. | **None**; Mode 0 — Copy (no convert); Mode 1 — MEL; Mode 2 — 8.1 (no-op mapping); Mode 3 — Profile 5 to 8.1; Mode 4 — 8.4 (static) | Profile `player_settings/dv7_libdovi_mode_override` | ExoPlayer or Auto; enabled only if DV7 Handling is Convert to DV8.1 | Forces the chosen Dolby Vision metadata conversion; outside that mode only None is displayed. | This device only (excluded from profile and setup sync) |

Speed test replaces its title with “Running Speed Test” and its value reads “Measuring latency” then “Measuring download speed”. The result card is “Results”, “Latency”, “Download”, and “Powered by fast.com”; failure adds “Error: [message]”. No last stream says “No playback recorded. Play a video to run diagnostic tests on its host.” A local stream says “The last stream was served from this device and closed with its playback, so there is no server to test.” Running says “Running...” and identifies “Measuring Baseline...” then “Measuring Parallel (1 connection)...”, “Measuring Parallel (4 connections)...”, “Measuring Parallel (8 connections)...”, and “Measuring Parallel (16 connections)...”. The result card “Stream Throughput Diagnostics” lists “Standard Single Connection (Baseline)”, “Parallel Connect (1 connection)”, “Parallel Connect (4 connections)”, “Parallel Connect (8 connections)”, “Parallel Connect (16 connections)”, and “Average Video Bitrate: [value]” when known. A failed baseline says “Error: Connection failed. The last played stream link may have expired or is unreachable. Please play the video again and retry.” Cache completion changes the subtitle to “Cache cleared”; the action is not run again while that condition remains.

The 460 dp “Conversion mode” picker repeats the description and shows, in order: “No override. Uses the automatically selected conversion mode.”; “Parse the RPU and write it back untouched. No profile conversion.”; “Convert the RPU to be MEL (Minimum Enhancement Layer) compatible.”; “Convert to profile 8.1 with luma and chroma mapping set to no-op. The standard conversion.”; “Convert Profile 5 (DV5) streams to Profile 8.1. Same conversion the Convert DV5 to DV8.1 toggle uses.”; “Convert to static profile 8.4.” Up/Down move through Advanced and picker rows; OK activates or selects, Back cancels an unsaved picker choice.

**Code.** `NetworkSettingsScreen.kt` (`AdvancedSettingsContent`, `runSpeedTest`, `runStreamDiagnostics`, `NetworkMetricCard`, `StreamTestResultRow`); `PlaybackSettingsViewModel.kt`; `data/local/PlayerSettingsDataStore.kt`.

## Still to check

- SET-ADV-20–21 — Check complete speed-test stage, empty and failure copy, including any network exception text shown to the user.
- SET-ADV-23 — Give each conversion mode its own row and check picker focus and return.
