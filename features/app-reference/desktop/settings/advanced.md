# Advanced — Desktop

Open Settings → System → Advanced for startup, network tests, diagnostics and computer controls. Back dismisses the crash-report dialog before returning to System. There is no TV-style Essential versus Advanced selector in this page.

**Screenshot.** `desktop-settings-advanced.jpg`, `desktop-settings-crash-reports.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-ADV-01 | Close to system tray | Keep Nuvio running in the Windows system tray when you close its window. | **Off**; On | `nuvio_desktop_tray_settings/close_to_tray` | Supported Windows system tray | Closing the window keeps the app active instead of quitting. | This device only |
| SET-ADV-11 | Remember Last Profile | Remember last selected profile at startup | **Off**; On | `nuvio_profiles/profiles`, `rememberLastProfileEnabled` | Always | Different — Desktop stores startup profile choice locally. Tries the last selected profile at startup, subject to selection history, availability and PIN. | This device only |
| D-ADV-03 | Open at login (in the menu bar) | Start hidden in the menu bar when you log in, so scheduled recordings and reminders still happen after a restart | **Off**; On | macOS login registration | Available macOS login toggle | Starts hidden at login; the switch changes only if platform registration succeeds. | This device only |
| SET-ADV-20 | Run speed test | Tests latency to Cloudflare and download speed from Fast.com (Netflix CDN). Uses data. | Run speed test; Cancel speed test | Screen state only | Always; cancel while measuring | Different — the Desktop check can be cancelled in its row. Measures latency and download in sequence and shows the result in the row. | — |
| D-ADV-05 | Use OpenGL renderer | May fix interface stutter or flicker with NVIDIA G-SYNC and some high-refresh-rate displays. Restart Nuvio to apply. | **Off**; On | `nuvio_desktop_renderer/open_gl_enabled` | Windows; disabled if the renderer is externally specified | Chooses OpenGL on next startup when no environment or property override owns the renderer. | This device only |
| SET-ADV-13 | Sentry Crash Reports | Send crash reports with safe diagnostic context. On by default. | Off; **On** | `nuvio_sentry_settings/enabled` | Desktop reporting configured | Different — Desktop describes native crash reports rather than Android ANRs. Opens the confirmation; only confirming changes reporting. | Live TV setup sync (if sharing permits); explicit backup |
| D-ADV-07 | Discord Rich Presence | Show what you're browsing or watching on your Discord profile. Off by default. | **Off**; On | `nuvio_discord_rich_presence/enabled` | Supported platform | Publishes current browse/watch activity when Discord presence is available. | This device only |
| D-ADV-08 | Controller Input | Use a gamepad to navigate and control playback. Turn this off if another app maps your controller to keyboard shortcuts. | Off; **On** | `nuvio_controller_input/enabled` | Desktop controller settings supported | Disables the app’s own gamepad input mapping without disabling keyboard input. | This device only |
| D-ADV-09 | Controller & Keyboard Sounds | Play audio feedback during keyboard and controller navigation. | Off; **On** | `nuvio_controller_sound/enabled` | Controller sound settings supported | Turns navigation feedback sounds on or off. | This device only |
| SET-ADV-22 | Clear Continue Watching Cache | Remove cached Continue Watching data, refresh watch progress and check the calendar schedules again | Clear | Active profile caches; completion in screen state | Once per saved instance of the row | Different — Desktop explicitly expires Calendar and refreshes the account watch snapshot. Clears local enrichment immediately, displays “Cache cleared”, expires calendar data and forces a watch-progress snapshot refresh. | This device only; reads fresh account watch progress |

The speed test row reports “Measuring latency to Cloudflare…”, then “Measuring download speed from Fast.com…”, then “Cloudflare latency: [ms] ms · Fast.com download: [Mbps] Mbps” with two decimal places. Failure says “Could not complete the Cloudflare / Fast.com speed test.” Cancel stops the job and returns to the idle row.

The crash-report dialog is “Turn off crash reports?” or “Turn on crash reports?” and explains How it helps, Sent, and Not sent. The buttons are Keep on and Turn off, or Cancel and Turn on; Escape dismisses without a change. Desktop copy describes crashes rather than Android ANRs.

**Code.** `AdvancedSettingsPage.kt` (`advancedSettingsContent`, `SentrySettingsDialog`); `NetworkSpeedTestSettings.kt`; `DesktopTraySettings.desktop.kt`, `DesktopRendererSettings.desktop.kt`, `DesktopStartupSettings.kt`, `SentrySettingsStorage.desktop.kt`; `ProfileRepository.kt`; `ControllerInputSettings.desktop.kt`; `ControllerSoundSettingsStorage.desktop.kt`; `DiscordRichPresenceRepository.kt`.

### Crash reports confirmation

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ADV-14 | Keep on | — | Dismiss | — | Turn off crash reports? | Same action. Keeps reporting enabled. | — |
| SET-ADV-15 | Turn off | — | Confirm | `nuvio_sentry_settings/enabled` | Turn off crash reports? | Different on Desktop. Turns off future crash reporting. | Live TV setup sync (if sharing permits); explicit backup |
| SET-ADV-16 | Cancel | — | Dismiss | — | Turn on crash reports? | Same action. Keeps reporting disabled. | — |
| SET-ADV-17 | Turn on | — | Confirm | `nuvio_sentry_settings/enabled` | Turn on crash reports? | Different on Desktop. Enables future crash reporting. | Live TV setup sync (if sharing permits); explicit backup |

“Turn off crash reports?” says “Future application crashes from this computer will not be reported. This can make platform-specific bugs much harder to fix.” “Turn on crash reports?” says “Crash reports help identify Windows and macOS failures without asking you to collect logs manually.” Under “How it helps”: “Reports are grouped by app version, operating system, architecture, and stack trace so the most common real crashes can be fixed first.” Under “Sent”: “Unhandled application errors, stack traces, app version, operating system, architecture, Java runtime metadata, and safe diagnostic breadcrumbs. After a native crash, the next launch also sends the crashing thread's frames, CPU features and the file names of loaded native libraries.”

Under “Not sent”: “Passwords, access tokens, refresh tokens, request bodies, response bodies, headers, cookies, screenshots, view hierarchy, session replay, raw diagnostics, and stream URL query or fragment values.”

Crash reporting is written to the Desktop store immediately. It is not in the per-profile Account payload; it can travel through Live TV Setup Sync when sharing policy permits and through an explicit backup. The restore adapter refreshes the reporting repository. The speed-test and crash-dialog buttons use normal Desktop focus traversal; the crash renderer orders Keep on or Cancel before the confirming button and does not request a specific initial button.

**Code.** `DesktopSharingStore.kt` (`export`, `restore`); `DesktopSharingKeys.kt` (`supports`); `SharingPlatform.desktop.kt` (`refresh`); `SharingTransfer.kt` (native Sentry wire mapping).

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-ADV-01 | Switch to Essential |
| SET-ADV-02 | Switch to Advanced |
| SET-ADV-03 | Cancel |
| SET-ADV-04 | Switch to Essential |
| SET-ADV-05 | Switch to Advanced |
| SET-ADV-06 | Fast Horizontal Navigation |
| SET-ADV-07 | Nuvio Focus Scrolling |
| SET-ADV-08 | RGB565 image decoding |
| SET-ADV-09 | Hardware image decoding |
| SET-ADV-10 | Startup Splash |
| SET-ADV-12 | Full exit on close |
| SET-ADV-18 | Playback issue reports |
| SET-ADV-19 | Playback stats overlay |
| SET-ADV-21 | Run Last Played Stream Speed Test |
| SET-ADV-23 | Conversion mode |

## Still to check

- SET-ADV-13–17 — Check the first focus destination and focus restoration in the crash-report dialogs on Desktop.
