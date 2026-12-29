# Tracking — Android TV

Open **Settings → Tracking** to link accounts that store lists, viewing history or ratings. The header says “Connect tracking providers and choose which one powers your Library and Continue Watching.” Back dismisses a picker, returns from an account dialog to its row, or leaves the category. Up/Down moves through the scrollable list, OK opens or toggles the focused row, Left/Right adjusts Watched threshold by one percentage point. The slider has no plus or minus buttons. **Screenshot.** `tv-settings-tracking.jpg`

## Accounts

Connect and manage tracking services.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-01 | Trakt | Sync your watchlist, watch progress, continue watching, scrobbles, and personal lists with Trakt. | **Not connected**, Connecting, Waiting for approval, Connected | Trakt credential for the active profile | Always | Enables Trakt lists and playback updates, reviews and recommendations. | Account (provider account) |
| SET-TRACK-02 | Simkl | Connect Simkl to sync lists, watched history, playback progress, and scrobbles. | **Not connected**, Connecting, Waiting for approval, Connected | Simkl credential for the active profile | Always | Enables Simkl lists, playback updates and rewatch tracking. | Account (provider account) |
| SET-TRACK-03 | MDBList | Sync watched history and playback progress across devices | **Not connected**, Connecting, Waiting for approval, Connected | MDBList tracker credential for the active profile | Always | Enables MDBList lists, playback updates and personal ratings. | Account (provider account) |

When connecting the subtitle is “Starting [provider] connection…”. While awaiting approval it is “Finish connection approval” or, for MDBList, its connection error. Connected reads “Connected as [user]”. A pending connection shows the browser address, device code, activation QR and expiry where applicable. Trakt says “Go to trakt.tv/activate and enter this code:”; Simkl says “Open the Simkl verification page and enter this code.” An expired Trakt code gives “Device code expired. Start again.” A used code gives “Device code already used. Start again.” MDBList can give “Approve the connection in your MDBList account.” or “MDBList connection is unavailable in this build.” Cancel closes approval; Retry requests another attempt where shown. If MDBList did not grant write scope: “MDBList did not grant permission to update watch history. Reconnect and allow write access.”

Approval shows the provider wordmark, then the instruction, QR (if it can be drawn), code, address and “Code expires in [duration]”; the timer updates once a second. MDBList says “Scan the QR code, or enter this code at the address below.” During the initial request the code area instead shows a spinner and “Starting [provider] connection…”. Without a code it displays the error, “Not connected”, or the build-specific missing-credentials message. **Cancel** is always first. **Retry** is second: without a code it starts a new request (disabled if credentials are missing); with a code it retries the existing approval only after polling stops with an error. It is absent while the initial request is loading.

When connected, **Sync now** requests an immediate refresh; **Disconnect** opens a separate confirmation. Both are disabled during the account's loading state. Connected Trakt shows Movies, Shows, Episodes and Watched Hours when summary counts are available, and “Trakt access token refreshes in [duration]”. The Simkl footer is **Visit Simkl**, **Disconnect**, **How syncing works**.

**How Simkl syncing works** displays these paragraphs, in order:

> Nuvio automatically checks Simkl at most once every 15 minutes. Changes made through another app or the Simkl website may take that long to appear.
>
> Each refresh first checks whether Simkl reports any changes and downloads only the updates. This follows Simkl’s API rules, reduces unnecessary data use, and helps keep the service stable.
>
> Changes made in Nuvio are sent to Simkl immediately. Use Sync now whenever you want Nuvio to check for remote changes sooner.
>
> Shows placed in Simkl’s On Hold or Dropped lists are hidden from Continue Watching. They remain hidden for as long as they stay in either list.

**Back** is focused on entry and returns to the account summary. **Read the Simkl sync guide** opens the guide in the browser; if it cannot open, “Failed to open browser” appears above the buttons.

| ID | Dialog | Description on screen | Buttons in order |
|---|---|---|---|
| SET-TRACK-04 | Disconnect Trakt? | This will disconnect your Trakt account from Nuvio. | Cancel, Disconnect |
| SET-TRACK-05 | Disconnect Simkl? | This removes the Simkl account and cached Simkl data from this profile. | Cancel, Disconnect |
| SET-TRACK-06 | Disconnect MDBList? | Stop sending watch updates from this profile. Your MDBList history is kept. | Cancel, Disconnect |

Selecting a disconnected account starts its request immediately; successful approval closes the overlay and returns focus to the corresponding account row. A stored Trakt summary can be marked **Cached**. Missing configuration reads “Missing TRAKT_CLIENT_ID / TRAKT_CLIENT_SECRET in local.properties.”, “Missing SIMKL_CLIENT_ID”, or “MDBList connection is unavailable in this build.” respectively.

| ID | Control | Shown or enabled when | Action |
|---|---|---|---|
| SET-TRACK-18 | Cancel | Any approval overlay; first button | Stops the unresolved device flow and returns to the account row. Back does the same. |
| SET-TRACK-19 | Retry | No loading and no code; second button, disabled if credentials are missing | Requests a new device code. |
| SET-TRACK-20 | Retry | Code exists, request is not loading, polling stopped with an error; second button | Retries approval of the existing code. |
| SET-TRACK-21 | Sync now | Connected Trakt, Simkl or MDBList; disabled during loading | Refreshes data from the connected provider. |
| SET-TRACK-22 | Visit Simkl | Connected Simkl; first footer button | Opens Simkl in the browser. |
| SET-TRACK-23 | Disconnect | Connected Trakt, Simkl or MDBList; after Visit Simkl when shown; disabled during loading | Opens the confirmation for that provider. |
| SET-TRACK-24 | How syncing works | Connected Simkl; last footer button | Replaces the account summary with the Simkl guide. |
| SET-TRACK-25 | Back | Simkl guide; first button | Returns to the account summary. |
| SET-TRACK-26 | Read the Simkl sync guide | Simkl guide; second button | Opens the help page without changing tracking settings. |
| SET-TRACK-27 | Cancel | A disconnect confirmation; first button | Reopens the connected summary without disconnecting. Back does the same. |
| SET-TRACK-28 | Disconnect | A disconnect confirmation; second button | Removes the selected account and returns to its row. |

**Code.** `ui/screens/settings/TrackingSettingsScreen.kt` → `TrackingSettingsContent`, `TrackingSettingsOverview`, connection presentation functions; `TrackingProviderDialogs.kt` → `TraktAccountDialog`, `SimklAccountDialog`; `MdbListAccountDialog.kt`; `data/local/TraktAuthDataStore.kt`, `data/simkl/`; `core/sync/ProviderCredentialSyncService.kt`.

## Sources

“Choose where Nuvio reads your library and watch progress. Playback scrobbles to every connected service.” Scrobbling means sending playback updates; choosing a read source does not turn the other services' uploads off. The local choices remain usable while signed out of tracking services. The stored first-run fallback for Library and Watch Progress is Trakt, but it is not selectable when disconnected.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-07 | Library Source | Choose which source Nuvio reads for your Library | **Nuvio Library** without connected providers; Trakt, Simkl, MDBList when connected | `trakt_settings` · `library_source_mode` | Enabled when tracking preferences load | Chooses the service used to view and manage library items. | Account |
| SET-TRACK-08 | Watch Progress | Choose which progress source powers resume and continue watching | **Nuvio Sync** without connected providers; Trakt, Simkl, MDBList when connected | `trakt_settings` · `watch_progress_source` | Enabled when tracking preferences load | Chooses the progress and watched history used for resume and Continue Watching. | Account |
| SET-TRACK-09 | More Like This source | Choose where recommendations come from on detail and post-play screens | **Trakt**, TMDB, Simkl | `trakt_settings` · `more_like_this_source` | Trakt or Simkl connected | Changes which provider supplies recommendations. | Account |
| SET-TRACK-10 | Ratings | Where your ratings are saved and shown from | **Off**, Trakt, Simkl, MDBList; only available services are listed | `trakt_settings` · `rating_source` | At least one eligible ratings service | Off hides Rate; otherwise details read and write personal ratings to the chosen provider. | Account |

These pickers save on OK and close; Back dismisses unchanged. Focus returns to the originating row. An unavailable selected provider falls back to Nuvio Library or Nuvio Sync for reads; it does not select another connected provider in its place. **Library Source** says “Choose the service Nuvio reads for your Library. Playback scrobbles to every connected service.” **Watch Progress** says “Choose the service Nuvio reads for resume and Continue Watching. Scrobbling remains active for every connected service.” **More Like This source** says “Select the source for recommendations shown on detail and post-play screens.” **Ratings** says “Rate titles from their details page. Your ratings are saved to and shown from the service you pick.”

| ID | Picker | Option | Description on screen | Shown when | OK action |
|---|---|---|---|---|---|
| SET-TRACK-29 | Library Source | **Nuvio Library** | — | Always | Uses Nuvio's own library. |
| SET-TRACK-30 | Library Source | Trakt | — | Trakt connected | Uses Trakt's watchlist and personal lists. |
| SET-TRACK-31 | Library Source | Simkl | — | Simkl connected | Uses Simkl's lists. |
| SET-TRACK-32 | Library Source | MDBList | — | MDBList connected | Uses MDBList's Watchlist and visible lists. |
| SET-TRACK-33 | Watch Progress | **Nuvio Sync** | — | Always | Uses Nuvio's playback position and watched history. |
| SET-TRACK-34 | Watch Progress | Trakt | — | Trakt connected | Uses Trakt resume and watched data; the Trakt window can limit Continue Watching history. |
| SET-TRACK-35 | Watch Progress | Simkl | — | Simkl connected | Uses Simkl playback and watched history, excluding titles on hold or dropped from Continue Watching. |
| SET-TRACK-36 | Watch Progress | MDBList | — | MDBList connected | Uses MDBList playback and watched history. |
| SET-TRACK-37 | More Like This source | **Trakt** | — | Picker open, even if this provider is disconnected | Prefers Trakt recommendations while authenticated. |
| SET-TRACK-38 | More Like This source | TMDB | — | Picker open | Uses TMDB recommendations when TMDB Enrichment and its More Like This are on. |
| SET-TRACK-39 | More Like This source | Simkl | — | Picker open, even if this provider is disconnected | Prefers Simkl recommendations while authenticated. |
| SET-TRACK-40 | Ratings | **Off** | Hide the rate button. | Picker open | Does not display or send personal ratings. |
| SET-TRACK-41 | Ratings | Trakt | Rate movies, shows and episodes. | Trakt connected | Reads and writes personal ratings in Trakt. |
| SET-TRACK-42 | Ratings | Simkl | Rate movies and shows. Rating a title that isn't in your Simkl lists adds it to them. | Simkl connected | Reads and writes Simkl ratings; no episode rating. |
| SET-TRACK-43 | Ratings | MDBList | Rate movies, shows and episodes. | MDBList connected | Reads and writes personal ratings in MDBList. |

Post-play recommendations use TMDB when the preferred tracking provider is not signed in and TMDB More Like This is enabled. A failed or empty result from the connected preferred provider is not a second TMDB request on that post-play path. See `core/tracking/TrackingSources.kt`, `TrackingRatings.kt`, `ui/screens/detail/MetaDetailsViewModel.kt` and `ui/screens/player/PostPlayRecommendationController.kt`.

**Code.** `ui/screens/settings/TrackingSettingsViewModel.kt`; `TrackingSettingsScreen.kt` → `TrackingSettingsContent`, `TrackingSettingsOverview`; `data/local/TraktSettingsDataStore.kt`; tracking repositories and details rating readers.

## Trakt features

Trakt-specific history, reviews, and recommendations. Only while Trakt is connected.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-11 | Continue Watching Window | Trakt history considered for continue watching | 14 days, 30 days, **60 days**, 90 days, 180 days, 365 days, All history | `trakt_settings` · `continue_watching_days_cap` | Trakt is Watch Progress source; otherwise disabled with “Available when Trakt is the Watch Progress source” | Cuts off older Trakt playback from Continue Watching. | Account |
| SET-TRACK-12 | Comments | Show Trakt reviews on metadata pages | Off, **On** | `trakt_settings` · `show_meta_comments` | Trakt connected | Adds Trakt reviews to title details. | Account |

The **Continue Watching Window** picker says “Choose how much Trakt activity should appear in continue watching.” The current value has the check mark and initial focus. Up/Down traverses the options below, OK saves and closes, and Back cancels. All history stores zero, which means no days cap.

| ID | Option | OK action |
|---|---|---|
| SET-TRACK-44 | 14 days | Caps eligible Trakt playback history at 14 days. |
| SET-TRACK-45 | 30 days | Caps eligible Trakt playback history at 30 days. |
| SET-TRACK-46 | **60 days** | Caps eligible Trakt playback history at 60 days. |
| SET-TRACK-47 | 90 days | Caps eligible Trakt playback history at 90 days. |
| SET-TRACK-48 | 180 days | Caps eligible Trakt playback history at 180 days. |
| SET-TRACK-49 | 365 days | Caps eligible Trakt playback history at 365 days. |
| SET-TRACK-50 | All history | Removes the days cap. |

**Code.** `TrackingSettingsScreen.kt` → `TrackingSettingsOverview`, `continueWatchingWindowLabel`; `data/local/TraktSettingsDataStore.kt`; Trakt progress and comments readers.

## Simkl features

Simkl-specific settings. Only while Simkl is connected.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-13 | Anime ID preference | Controls how anime series are identified. Choosing MAL or Kitsu gives each season its own entry instead of grouping under one IMDB ID. | **Prefer IMDB**, Prefer MyAnimeList, Prefer Kitsu, Prefer TVDB | `trakt_settings` · `simkl_anime_id_preference` | Simkl connected | Groups or separates anime in Library and watched history by the selected identifier. | Account |
| SET-TRACK-14 | Watched threshold | Playback percentage required to mark a title as watched. End-credits markers take priority when available. | 80–100%, step 1; **80%** | `trakt_settings` · `simkl_watched_threshold_percent` | Simkl connected | Marks watched at a recognized credits cue or, without one, the percentage. | Account |
| SET-TRACK-15 | Track Rewatches | Log repeat viewings of titles finished over 2 days ago as separate Simkl rewatch sessions, and track active runs in Continue Watching. | **Off**, Semi-automatic, Automatic | `trakt_settings` · `simkl_rewatch_mode` | Simkl connected; non-Off requires Simkl PRO or VIP | Hides repeat sessions, asks once before creating them, or creates them automatically. | Account |

**Anime ID preference** repeats the row description. **Track Rewatches** says “Rewatch sessions require Simkl PRO or VIP and are only created for titles you already finished.” Each list opens on the selected entry; Up/Down moves focus, OK selects, Back cancels. Choosing a non-Off mode without PRO or VIP closes the picker without saving the change and opens the upgrade dialog.

| ID | Picker | Option | Description on screen | OK action |
|---|---|---|---|---|
| SET-TRACK-51 | Anime ID preference | **Prefer IMDB** | — | Prefer IMDb for anime identification and group seasons under its series ID. |
| SET-TRACK-52 | Anime ID preference | Prefer MyAnimeList | — | Prefer MyAnimeList IDs; separate anime seasons when they have distinct IDs. |
| SET-TRACK-53 | Anime ID preference | Prefer Kitsu | — | Prefer Kitsu IDs; separate anime seasons when they have distinct IDs. |
| SET-TRACK-54 | Anime ID preference | Prefer TVDB | — | Prefer TVDB IDs. |
| SET-TRACK-55 | Track Rewatches | **Off** | Don't log repeat viewings to Simkl or display active rewatch sessions in Continue Watching. | Turns rewatch tracking off without deleting remote sessions. |
| SET-TRACK-56 | Track Rewatches | Semi-automatic | Ask once before starting a new rewatch session. Once active, remaining episodes in the run log automatically. | Saves confirmation mode for eligible accounts, otherwise opens the upgrade dialog. |
| SET-TRACK-57 | Track Rewatches | Automatic | Automatically start a rewatch session and log repeat viewings whenever you replay a completed title. | Saves automatic mode for eligible accounts, otherwise opens the upgrade dialog. |

**Rewatch tracking requires Simkl PRO or VIP.** says “Simkl records rewatches only for Pro or VIP accounts. Sessions already on your Simkl account stay there if your plan changes.”

| ID | Control | Position | OK action |
|---|---|---|---|
| SET-TRACK-58 | Not now | First button | Dismisses without changing the mode. Back does the same. |
| SET-TRACK-59 | Upgrade | Second button | Opens Simkl's upgrade page and keeps the current mode. If browser launch fails, the dialog shows “Failed to open browser”. |

**Code.** `TrackingSettingsScreen.kt` → `simklRewatchModeOptions`, `TrackingSettingsOverview`; `TrackingProviderDialogs.kt` → `SimklRewatchUpgradeDialog`; `data/local/TraktSettingsDataStore.kt`; `data/simkl/SimklAnimeIdPreference.kt`.

## MDBList features

MDBList-specific settings. Only while MDBList is connected. This is separate from the external review scores under Integrations → MDBList.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-16 | Library lists | Choose which MDBList lists appear in the Library and in Manage Lists. The Watchlist is always shown. | Per account list: Hidden or **Shown**; Watchlist fixed | `mdblist_sync` · `snapshot.library.hiddenListKeys` | MDBList connected | Hides unchecked lists from both Library and Manage Lists without deleting them remotely. | This device only |
| SET-TRACK-17 | Watched threshold | Playback percentage required to mark a title as watched. End-credits markers take priority when available. | 80–100%, step 1; **80%** | `trakt_settings` · `mdblist_watched_threshold_percent` | MDBList connected | Marks playback as watched in MDBList at a credits marker or the configured percentage. | Account |

**Library lists** reads “[visible count] of [total count] shown” when lists exist. The dialog repeats the row description and refreshes on entry. It shows a spinner if the refresh is running and there are no existing lists; otherwise no results says “No lists found in your MDBList account yet. Sync to load them.” The first editable list receives focus when items become available. Up/Down selects the list row; OK saves its visibility immediately. Extra presses are ignored during a save without disabling the row or shifting focus. Showing a hidden list downloads its items before making it visible. Back returns; there is no Save or Done button. Errors appear below the list, including “Could not sync with MDBList. Please try again.”, “MDBList returned an incomplete response. Please try again.”, “MDBList’s request limit has been reached. Syncing will resume after the limit resets.” and “Your MDBList connection has expired or been revoked. Connect again to resume syncing.”

**Code.** `TrackingSettingsScreen.kt` → `TrackingSettingsOverview`; `MdbListLibraryListsDialog`; `data/local/TraktSettingsDataStore.kt`; MDBList tracking and library repositories. No standalone AniList settings row is rendered by `TrackingSettingsOverview` or the Integrations hub at the pinned TV revision.

## Still to check

- SET-TRACK-01–06, 18–28 — verify every provider-specific pending, retry and error message and initial focus.
- SET-TRACK-29–59 — verify picker focus return, option state order and source/account sync examples.
