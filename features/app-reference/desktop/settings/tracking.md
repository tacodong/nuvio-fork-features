# Tracking — Desktop

> **Only partly compared with Android TV.** A TV number that isn't on this page hasn't been compared yet. It doesn't mean Desktop lacks it.

Open **Settings → Services → Tracking**. Compare [Android TV](../../android-tv/settings/tracking.md). Desktop provider cards expand in the page. Preference rows use an adaptive picker: tablet layout uses a dialog, compact layout a bottom sheet. Selecting an enabled option applies it and closes the picker. Source: `81c33439d`.

![Desktop: settings tracking](../images/desktop-settings-tracking.jpg)

## Accounts

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-01 | Trakt | Connection status in card header | **Disconnected**, waiting for approval, connected | Trakt account storage | Tracking service policy permits Trakt | Expands to connection or account actions. | Provider connection, separate from data-source settings |
| SET-TRACK-02 | Simkl | Connection status in card header | **Disconnected**, waiting for approval, connected | Simkl account storage | Service policy permits Simkl | Expands to connection or account actions. | Provider connection, separate from data-source settings |
| SET-TRACK-03 | MDBList | Connection status in card header | **Disconnected**, waiting for approval, connected | MDBList tracker storage | Service policy permits MDBList | Expands its own tracking connection card. Does not configure MDBList Ratings. | Provider connection, separate from data-source settings |
| D-TRACK-01 | Approval code | Click the code to copy it | Copy | Clipboard | Device flow supplies a nonblank code | Copies the temporary approval code, not account credentials. | — |
| SET-TRACK-18 | Cancel | — | Cancel authorization | Connection flow | Waiting for approval | Cancels the pending authorization. | — |
| SET-TRACK-21 | Sync now | — | Refresh | Temporary sync state | Connected | Requests a provider refresh. | — |
| SET-TRACK-23 | Disconnect | — | Open prompt | Connection flow | Connected | Opens provider confirmation. | — |
| SET-TRACK-27 | Cancel | — | Dismiss | Dialog state | Disconnect prompt | Leaves the connection intact. | — |
| SET-TRACK-28 | Disconnect | — | Disconnect | Provider storage | Disconnect prompt | Detaches the selected provider; does not delete provider-side data. | Provider connection |

The Trakt and Simkl cards can open the provider authorization page from the card. The disconnected card starts authorization; the waiting card resumes it, displays a code if provided and offers Cancel. The provider confirmation title is “Disconnect [provider]?”; body: “This removes the connection from Nuvio. Your data on [provider] stays intact, and unavailable library or progress sources temporarily fall back to Nuvio.” The code control is clickable. Connected cards can expose their website and Simkl's sync help as separate actions.

**Code.** `TrackingSettingsPage.kt` → `trackingSettingsContent`; `TrackingProviderCards.kt` → `TrackingProviderCards`, `TrackingProviderCard`, `TrackingApprovalCode`, `TrackingDisconnectDialog`; `MdbListProviderCard.kt`.

## Data sources, viewing and discovery

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-07 | Library Source | Current effective source | **Nuvio Library** with no connection; Trakt, Simkl, MDBList | Profile tracking payload | Data Sources | Chooses which service supplies the Library. Stored default is Trakt, but disconnected clients use Nuvio Library. | Profile |
| SET-TRACK-08 | Watch Progress | Current effective source | **Nuvio Sync** with no connection; Trakt, Simkl, MDBList | Profile tracking payload | Data Sources | Chooses the viewing progress source. Stored default is Trakt; unavailable saved providers fall back to Nuvio Sync. | Profile |
| SET-TRACK-09 | More Like This source | Current selection | **Trakt**, TMDB, Simkl | Profile tracking payload | Data Sources | Chooses the recommendation source, independent of watch progress. | Profile |
| SET-TRACK-10 | Ratings | Current selection | **Off**, Trakt, Simkl, MDBList | Profile tracking payload | Data Sources | Selects the account to receive personal ratings; unrelated to external scores. | Profile |
| SET-TRACK-11 | Continue Watching Window | Current duration | 14 days, 30 days, **60 days**, 90 days, 180 days, 365 days, All history | Profile tracking payload | Viewing & Discovery when Trakt connected; enabled only with Trakt Watch Progress selected | Filters Trakt's Continue Watching by age. | Profile |
| SET-TRACK-12 | Comments | — | Off, On | Trakt comments preference | Viewing & Discovery when Trakt connected | Controls Trakt comments in the app. | Check below |

Unavailable account choices are represented in the picker with a connection requirement, rather than silently redirecting a click to a different provider. Selecting a watch-progress source enters the progress-source change path, not the account connection flow. The read-source choices do not themselves disconnect any provider or turn off write-side scrobbling.

**Code.** `TrackingSettingsPage.kt` → `TrackingDataSources`, `TrackingViewingAndDiscovery`, source option builders; `TrackingAdaptivePicker.kt`; `TrackingSources.kt`; `TrackingSettings.kt`; `TraktSettingsRepository.kt` → `loadFromDisk`; `TraktStorage.desktop.kt`.

## Simkl and MDBList

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-TRACK-13 | Anime ID preference | Current priority | **Prefer IMDB**, Prefer MyAnimeList, Prefer Kitsu, Prefer TVDB | Profile tracking payload | Simkl connected | Selects the preferred identifier for anime tracking. | Profile |
| SET-TRACK-14 | Watched threshold | Current percentage | 80–100%, step 1 percentage point; **80%** | Profile tracking payload | Simkl connected | Sets the watched cutoff for Simkl. | Profile |
| SET-TRACK-15 | Track Rewatches | Current mode | **Off**, Semi-automatic, Automatic | Profile tracking payload | Simkl connected | Changes how rewatches are recorded. Updates current Continue Watching runs immediately; enabling also triggers a background refresh. | Profile |
| SET-TRACK-16 | Library lists | Visible list count | Per-list visibility | MDBList library snapshot | MDBList connected | Opens the MDBList library list picker. | Check below |
| SET-TRACK-17 | Watched threshold | Current percentage | 80–100%, step 1 percentage point; **80%** | Profile tracking payload | MDBList connected | Sets the watched cutoff for MDBList. | Profile |

No AniList connection card or AniList tracking settings route is rendered. The Simkl anime ID choices are identifiers for Simkl, not separate service accounts.

**Code.** `TrackingSettingsPage.kt` → `SimklFeaturesSection`, `MdbListLibraryListsSection`; `MdbListLibraryListsPicker.kt`; `TrackingSettings.kt` → `setSimklRewatchMode`; `TraktSettingsRepository.kt` → `loadFromDisk`.

## Still to check

- SET-TRACK-01–06, 18–28, D-TRACK-01 — exact provider card actions in order, browser failure and synchronization states, approval timing, capability gates and account sync.
- SET-TRACK-07–12, 29–50 — exact Desktop label/copy per picker option, disconnected and source-change state differences, comments default and sync.
- SET-TRACK-13–17, 51–59 — exact Simkl upgrade flow, MDBList list visibility states and sync, slider behavior and connected-state copy.
- SET-TRACK-01–17 — check on screen: card and picker initial keyboard focus, mouse/keyboard dismissal and compact-width sheet behavior. Screenshot slot: [`desktop-settings-tracking.jpg`](../images/desktop-settings-tracking.jpg).
