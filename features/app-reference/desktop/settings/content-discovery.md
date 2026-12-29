# Content and Discovery — Desktop

> **Only partly compared with Android TV.** A TV number that isn't on this page hasn't been compared yet. It doesn't mean Desktop lacks it.

Open **Settings → Media → Content and Discovery**. Compare [Android TV](../../android-tv/settings/content-discovery.md). The Desktop page uses separate **SEARCH**, **SOURCES** and **HOME** sections. Rows open by click; Collections leaves Settings for its own destination and editor. Source: `81c33439d`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-CONT-01 | Voice search languages | Current language | **Device language**, selected language set | `nuvio_voice_search_languages` → profile `languages` | macOS or Windows; not Linux | Opens the language picker for speech recognition. | Device only |
| D-CONT-02 | Recent Searches | Save recent searches and show them when the search bar is focused. | Off, **On** | Profile `recent_searches_enabled` | SEARCH | Stores recent searches and offers them on search field focus. | Check below |
| SET-CONT-01 | Addons | Install, remove, refresh, and sort your content sources. | Open | Route state | SOURCES | Opens add-on management. Desktop renders its own list content. | — |
| SET-CONT-02 | Media servers | Connect Jellyfin, Emby, Plex or Silo to browse and play your own library. | Open | Route state | SOURCES | Opens connected servers and provider add rows. | — |
| SET-CONT-03 | Plugins | Install JavaScript scraper repositories and test providers internally. | Open | Route state | SOURCES; Desktop feature policy enables plugins | Opens the plugin manager. | — |
| SET-CONT-04 | Catalogs | Choose, rename, and reorder the catalogs and collections shown on Home. | Open | Route state | HOME | Opens Home catalog management rather than the TV reorder screen. | — |
| SET-CONT-05 | Collections | Create custom catalog groupings with folders shown on Home. | Open | Route state | HOME | Opens Collections management, then the collection editor. This is the Desktop entry to the TV Collections feature, not a new kind of collection. | — |

**Code.** `ContentDiscoverySettingsPage.kt` → `contentDiscoveryContent`; `SettingsScreen.kt` → route branches; `AppFeaturePolicy.desktop.kt`; `SettingsDestinations.kt` → `CollectionsDestination`.

## Voice search and recent searches

On the supported hosts, voice search stores a distinct ordered set for each profile. The stored value is the active tag followed by the language set. Normalization trims, removes blanks and duplicates, falls back to the device language when the set is empty, and uses the first entry if the old active language is no longer selected. The Search control can cycle to the next entry and wraps at the end. These settings affect recognition, not the app's UI language. The list is built from fixed language tags filtered by native capability; the native backend obtains supported locales. The per-profile recent searches switch uses On if the reader returns no value, independently of whether voice search is available.

**Code.** `VoiceSearchLanguagesSettingsRow.kt`; `VoiceSearchLanguagePicker.kt`; `VoiceSearchLanguageDataStore.kt` → `load`, `save`, `normalize`, `cycle`; `NativeVoiceSearch.kt` → `voiceSearchAvailable`, `availableLocales`; `SearchHistoryRepository.kt`; `SearchHistoryStorage.desktop.kt`.

## Addons, Plugins, and Catalogs

The `Addons` route uses `addonsSettingsContent` → `addonsPageContent`, not the TV's remote-oriented QR approval component. The `Plugins` route uses `pluginsSettingsContent` in the Desktop build; the fallback to add-ons is for builds without plugins. The `Catalogs` route uses `catalogsSettingsContent`; it is a real Settings subpage. The Settings shell updates its catalog model with the current collections so those can take part in the Home layout.

**Code.** `AddonsSettingsPage.kt`; `PluginsSettingsPage.kt`; `SettingsScreen.kt` → `SettingsPage.Addons`, `SettingsPage.Plugins`, `SettingsPage.Catalogs`; `HomeCatalogSettingsRepository.syncCollections`.

## Media Servers

`MediaServersSettingsPage.kt` shows a connected card per server and an add row per provider. These are separate Desktop sheet flows, not the TV remote's dialog. Provider routes exist for Jellyfin, Emby, Plex and Silo. Clicking a connected server opens its detail page. Clicking an add row opens the appropriate sign-in flow, not a global server enable switch.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-17 | Enabled | Show this server in Home, search, and stream results. | Off, On | Server connection | Connected server detail | Includes or excludes this server's content. | Check below |
| SET-CONT-18 | Use addon metadata | Titles open with your addons' details and sync like any other catalog title, with playback and watched marks still sent to [provider]. Some titles may not match or play if your addons number or identify them differently. | Off, On | Server connection | Connected server detail | Allows matched addon metadata. | Check below |
| SET-CONT-19 | Import watch progress | Add titles you're watching in [provider] to Continue watching, along with its watched marks. Playback resumes from [provider] either way. | Off, On | Server connection | Connected server detail | Allows reading this server's progress. | Check below |
| D-CONT-04 | Libraries | Current libraries | Select library | Server connection | Connected server detail | Controls which libraries contribute catalogs. | Check below |
| D-CONT-05 | Refresh libraries | — | Refresh | Runtime | Connected server detail | Reloads the server library list. | — |
| D-CONT-06 | Sign in again | — | Open sign-in sheet | Server connection credentials | Connected server detail | Reauthorizes this connection. | Check below |
| D-CONT-07 | Remove server | — | Open confirmation | Server connection | Connected server detail | Removes the connection only after confirmation. | Check below |

**Code.** `MediaServersSettingsPage.kt` → `mediaServersSettingsContent`; `MediaServerSettingsPage.kt` → `MediaServerSettingsBody`; `ServerSignInSheet.kt`, `ServerSignInParts.kt`, `PlexSignInSheet.kt`, `SiloSignInSheet.kt`.

## Collections

The Desktop route has Collections management and `CollectionEditorScreen` with a folder reorderable list, folder editor, catalog picker, TMDB picker and Trakt picker. These are present; do not remove Collections from a parity port based on an earlier route index. The Home shell's navigation callback and `CollectionsDestination` both resolve the management destination; the editor is a separate route with back handling.

**Code.** `SettingsDestinations.kt` → `CollectionsDestination`; `CollectionEditorScreen.kt` → `CollectionEditorScreen`, `FolderReorderableList`, `FolderEditorPage`, `CatalogPickerScreen`, `TmdbSourcePickerScreen`, `TraktSourcePickerScreen`.

## Still to check

- D-CONT-01–02 — exact speech dialog options and button copy, disabled search history behavior and profile sync allowlist.
- SET-CONT-01, 03–04 — Addons, Plugins and Catalogs action order, editors, source defaults and sync; Android TV generated Home row and phone approval equivalence not established.
- SET-CONT-17–19, D-CONT-04–07 — exact server descriptions, absent-field defaults, sign-in and removal states, provider capabilities and sync boundary.
- SET-CONT-05, 52–84, 117–121 — Collections editor options, layouts, draft and save behavior, separators, source picker defaults and sync.
- D-CONT-01–02, 04–07 — check on screen: keyboard focus on returning from a sheet or editor and narrow-window wrapping. Screenshot slot: `desktop-settings-content-discovery.jpg`.
