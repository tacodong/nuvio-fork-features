# Tracking — Samsung and LG

Source `7314b70d` (1.12.0). Settings → Tracking has the same three services and most of the same settings. The main differences: account panels open inside the page instead of in pop-ups, Simkl cannot be picked for More Like This, disconnecting MDBList asks nothing, and the Ratings row reads "Off" when Trakt is chosen.

## Accounts

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-TRACK-01 | Different | Same description. The row shows "Not connected", "Waiting for approval" or "Connected"; OK opens a panel under the list with a QR code, address, code and countdown. No "Connecting" state on the row. | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingTraktAccount`) |
| SET-TRACK-02 | Different | Same description and states; the panel shows the address, code and countdown but no QR code. | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingSimklAccount`) |
| SET-TRACK-03 | Different | Same description; "Not connected" or "Connected" only. OK opens a pop-up with QR, code and Cancel, or, once connected, Sync now, Disconnect and Cancel. | `js/ui/screens/settings/settingsMdbListAccount.js` (`openMdbListAuthorization`, `registerMdbListAccountActions`) |
| SET-TRACK-04 | Different | "Disconnect Trakt?" with no message; buttons are Disconnect, then Cancel (Cancel focused). | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:traktDisconnect`) |
| SET-TRACK-05 | Different | "Disconnect Simkl?" with no message; buttons Disconnect, then Cancel. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:simklDisconnect`) |
| SET-TRACK-06 | Missing | No confirmation: choosing Disconnect in the MDBList pop-up disconnects at once. | `js/ui/screens/settings/settingsMdbListAccount.js` (`registerMdbListAccountActions`) |
| SET-TRACK-18 | Different | Cancel is first for Trakt and Simkl. Back does not cancel the pending code (only MDBList's pop-up does). | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:traktCancel`, `tracking:simklCancel`), `js/ui/screens/settings/settingsScreenMethods-14-activate-focused.js` (`consumeBackRequest`) |
| SET-TRACK-19 | Different | No "Retry"; a "Login" (Trakt) or "Connect Simkl" button asks for a new code. | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingTraktAccount`, `renderTrackingSimklAccount`) |
| SET-TRACK-20 | Missing | No Retry button for an existing code; polling carries on by itself. | `js/ui/screens/settings/settingsScreenMethods-11-start-trakt-device-auth.js` (`startTraktPolling`) |
| SET-TRACK-21 | Same | "Sync now" for Trakt and Simkl in the panel, for MDBList in its pop-up. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:traktSync`, `tracking:simklSync`) |
| SET-TRACK-22 | Check on screen | "Visit Simkl" calls the TV's open-window function; whether anything opens depends on the TV. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:simklVisit`) |
| SET-TRACK-23 | Different | Buttons are stacked rows with a line underneath; Simkl's reads "Disconnect Simkl" and comes after "How syncing works". | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingSimklAccount`) |
| SET-TRACK-24 | Different | "How syncing works" unfolds the same four paragraphs under the buttons instead of replacing the panel. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:simklInfo`) |
| SET-TRACK-25 | Missing | No Back button; pressing "How syncing works" again folds the text. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:simklInfo`) |
| SET-TRACK-26 | Check on screen | "Read the Simkl sync guide" uses the same open-window call; no "Failed to open browser" message. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:simklDocs`) |
| SET-TRACK-27 | Different | Cancel is the second button (it has the focus) and closes the question. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:traktDisconnect`) |
| SET-TRACK-28 | Different | Disconnect is the first button. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:traktDisconnect`) |

## Sources

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-TRACK-07 | Different | "Library Source"; the built-in choice is called "Nuvio", and MDBList is listed first. The row shows the dialog sentence, and the picker has no message. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:librarySource`) |
| SET-TRACK-08 | Different | "Watch Progress" with the same choices (MDBList listed first), but the row shows the dialog sentence and the picker has no message. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:progressSource`) |
| SET-TRACK-09 | Different | Only Trakt (default) and TMDB; no Simkl. Shown when Trakt or Simkl is connected. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:moreLikeThis`), `js/data/local/traktSettingsStore.js` (`normalizeMoreLikeThisSource`) |
| SET-TRACK-10 | Different | Same choices, but with Trakt chosen the row reads "Off" (only Simkl and MDBList are named). After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): the row says Trakt. | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingSection`) |
| SET-TRACK-29 | Different | Labelled "Nuvio", not "Nuvio Library". | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingSection`) |
| SET-TRACK-30, SET-TRACK-31, SET-TRACK-32 | Same | Offered when that service is connected. | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingSection`) |
| SET-TRACK-33, SET-TRACK-34, SET-TRACK-35, SET-TRACK-36 | Same | "Nuvio Sync" always; Trakt, Simkl and MDBList when connected. | `js/ui/screens/settings/trackingSettingsMethods.js` (`renderTrackingSection`) |
| SET-TRACK-37, SET-TRACK-38 | Same | Trakt (default) and TMDB are both listed. | `js/ui/screens/detail/metaDetailsScreenMethods-04-fetch-more-like-this.js` (`fetchMoreLikeThis`) |
| SET-TRACK-39 | Missing | No Simkl recommendations choice. | `js/data/local/traktSettingsStore.js` (`MoreLikeThisSourcePreference`) |
| SET-TRACK-40, SET-TRACK-41, SET-TRACK-42, SET-TRACK-43 | Same | Off (default), Trakt, Simkl, MDBList with the same descriptions; only connected services listed. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:ratings`), `js/core/tracking/trackingRatings.js` (`availableSources`) |

## Trakt features

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-TRACK-11 | Different | Same choices and 60-day default, but the row stays usable when Trakt is not the Watch Progress source, and the picker has no message. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:cwWindow`) |
| SET-TRACK-12 | Same | "Comments", On by default, shown while Trakt is connected. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:comments`), `js/data/local/traktSettingsStore.js` (`normalize`) |
| SET-TRACK-44, SET-TRACK-45, SET-TRACK-46, SET-TRACK-47, SET-TRACK-48, SET-TRACK-49, SET-TRACK-50 | Same | 14, 30, 60 (default), 90, 180, 365 days and "All history" (saved as 0). | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:cwWindow`) |

## Simkl features

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-TRACK-13 | Different | Same title and description; choices are labelled "IMDb / TMDB" (default), "MyAnimeList", "Kitsu", "TVDB". | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:animeId`) |
| SET-TRACK-14 | Different | 80–100% in steps of 1, default 80%, picked from a list rather than moved with Left/Right. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:completionThreshold`) |
| SET-TRACK-15 | Same | Off (default), Semi-automatic, Automatic; the last two need Simkl PRO or VIP. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:rewatchMode`) |
| SET-TRACK-51 | Different | "IMDb / TMDB", not "Prefer IMDB". | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:animeId`) |
| SET-TRACK-52, SET-TRACK-53, SET-TRACK-54 | Different | No "Prefer" in the labels. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:animeId`) |
| SET-TRACK-55, SET-TRACK-56, SET-TRACK-57 | Same | Same labels and descriptions. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:rewatchMode`) |
| SET-TRACK-58 | Different | "Not now" is the second button (it has the focus). | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:rewatchMode`) |
| SET-TRACK-59 | Different | "Upgrade" is first and asks the TV to open Simkl's page; no "Failed to open browser" message. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:rewatchMode`) |

## MDBList features

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-TRACK-16 | Different | Same title, description and "[n] of [total] shown". The Watchlist is not listed in the pop-up, each row has a tick box, there is a Back-only close and no spinner. When more than 10 new dynamic or liked lists arrive, they start hidden. | `js/ui/screens/settings/settingsMdbListAccount.js` (`openMdbListVisibility`), `js/data/repository/mdbListLibrary.js` |
| SET-TRACK-17 | Different | 80–100%, default 80%, picked from a list rather than moved with Left/Right. | `js/ui/screens/settings/trackingSettingsMethods.js` (`tracking:mdblistCompletionThreshold`) |

## Still to check

- SET-TRACK-22, SET-TRACK-26, SET-TRACK-59: whether links open on each TV.
- Every approval, expiry and error message on screen.
