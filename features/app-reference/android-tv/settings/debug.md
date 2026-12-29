# Debug — Android TV

Open Settings → Debug in an Advanced debug build to preview UI states or run developer actions. Back dismisses the simulated playback popup or returns to the Settings rail. The page subtitle is “Developer tools and feature flags (debug builds only)”.

**Screenshot.** `tv-settings-debug.jpg`, `tv-settings-debug-playback-error.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-DEBUG-01 | Playback Error Screen | Show a simulated playback error popup | Open | — | Popup / Dialog Testing | Opens the simulated Playback Error dialog. | — |
| SET-DEBUG-02 | Dismiss | — | Close | — | Playback Error | Returns to Debug with no real playback error. | — |
| SET-DEBUG-03 | Loading Indicator | Preview the shared loading animation at common UI sizes | Read only | — | Progress Indicator | Displays Small (18 dp), Default (48 dp), and Large (56 dp) examples of the shared loading animation. | — |
| SET-DEBUG-04 | Account Tab | Show the Account tab in Settings navigation | **Off**; On | `debug_settings/account_tab_enabled` | Feature Toggles | Changes the stored debug Account flag; the current Settings rail also has its primary-profile gate. | Live TV setup sync (diagnostic preferences) |
| SET-DEBUG-05 | Sync Code Features | Show Generate/Enter Sync Code buttons in Account settings | **Off**; On | `debug_settings/sync_code_features_enabled` | Feature Toggles | Changes the stored debug sync-code flag. | Live TV setup sync (diagnostic preferences) |
| SET-DEBUG-06 | Simulate Supporter Tier | Choose the verified supporter tier returned in this debug build | **None**; Supporter; Supporter+ | `debug_settings/member_tier` | Feature Toggles | Simulates the selected cosmetics entitlement tier. | This device only |
| SET-DEBUG-07 | Compose Highlighter | Flash borders around recomposing UI elements for performance debugging. | **Off**; On | Profile `layout_settings/compose_highlighter_enabled` | Feature Toggles | Draws flashes around recomposing UI. | Account (layout settings) |
| SET-DEBUG-08 | Enable BUFFER Logs | Emit periodic player buffer diagnostics to logcat (disabled by default) | **Off**; On | Profile player settings, `enable_buffer_logs` | Feature Toggles | Enables periodic buffer logs. | This device only |
| SET-DEBUG-09 | Number of items | Add random movies/shows to the library for testing | Positive integer, **blank** at first | Draft | Library, Generate Library Items | Sets how many test items will be generated. | — |
| SET-DEBUG-10 | Generate | — | Generate | Active library | Ignores empty, nonpositive or out-of-range counts, or a press while busy | Adds synthetic titles and displays the result. | Account when using a synced library |
| SET-DEBUG-11 | Email | Sign in with email and password (Supabase auth) | Text | Draft | Account, Manual Sign In | Supplies the login email. | — |
| SET-DEBUG-12 | Password | — | Secret text | Draft | Manual Sign In | Supplies the login password. | — |
| SET-DEBUG-13 | Sign In | — | Sign in | Nuvio authentication session | Manual Sign In | Attempts direct account authentication. | Account |

The popup says “Playback Error” and “An error occurred during playback.” followed by “Error: Test simulated error - this is not a real failure. Source returned HTTP 503 (Service Unavailable).” Generate reports “Added [count] items to library” or “Failed: [error]”. A busy Generate button reads “Generating…”; the sign-in button says “Signing in…” and ignores presses until finished. Sign In trims the email, leaves the password unchanged and does nothing if either field is blank. A successful sign-in reports “Signed in successfully”. Up/Down move among debug cards, OK opens/toggles, and Back dismisses dialogs or the keyboard first.

**Code.** `DebugSettingsScreen.kt` (`DebugSettingsContent`, `DebugProgressIndicatorCard`, `DebugGenerateLibraryCard`, `DebugSignInCard`); `DebugSettingsViewModel.kt` (`onEvent`); `DebugSettingsDataStore.kt`, `PlayerSettingsDataStore.kt`, `LayoutPreferenceDataStore.kt`.

## Still to check

- SET-DEBUG-03, SET-DEBUG-06 — Split the static progress examples and supporter tier choices into separate rows.
- SET-DEBUG-09–13 — Check exact failure fallback text and focus on returning from the field keyboard.
