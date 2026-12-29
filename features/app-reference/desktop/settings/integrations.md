# Integrations — Desktop

> **Only partly compared with Android TV.** A TV number that isn't on this page hasn't been compared yet. It doesn't mean Desktop lacks it.

Open **Settings → Services → Integrations**. Compare [Android TV](../../android-tv/settings/integrations.md). This page is one **INTEGRATIONS** group. Click a row to open it. Source: `81c33439d`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-03 | TMDB Enrichment | Metadata enrichment controls | Open | Navigation state | Always | Opens metadata enrichment. | — |
| SET-INT-04 | MDBList Ratings | External ratings providers | Open | Navigation state | Always | Opens external scores, not the MDBList account used for Tracking. | — |
| SET-INT-01 | Connected Services | Connect accounts for links and library access | Open | Navigation state | Always | Opens Debrid account and result settings. | — |
| SET-INT-02 | Usenet | Providers, indexers, playback and diagnostics | Open | Navigation state | App feature policy allows Usenet and Desktop engine binary is available | Opens Usenet. | — |

Unlike TV there is no separate Anime Skip integration entry. Open **Media → Playback → Skip segments** for the [Anime Skip switch and Client ID](playback.md#skip-segments-player-interface-audio-subtitles-video-and-p2p). No Playback webhooks route or sender was found; `ExtrasSettings.kt` explicitly excludes webhooks as TV-only. Do not infer a route from legacy Windows text mappings. AniList is not an Integrations route.

**Code.** `IntegrationsSettingsPage.kt` → `integrationsContent`; `SettingsScreen.kt` → page dispatch; `ExtrasSettings.kt`; `UsenetRepository.kt` → `isSupported`; `UsenetPlatform.desktop.kt` → `isSupported`.

![Desktop: settings integrations](../images/desktop-settings-integrations.jpg)

## TMDB Enrichment

The page exposes enrichment, key, metadata language, original-language override and module switches. Defaults below are after reading Desktop storage, not before it loads. Desktop defaults Season Posters **On** unlike TV. It does not render the TV Modern Home or Enrich Continue Watching switches in this page.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-85 | Enable TMDB Enrichment | Use TMDB as a metadata source to enhance addon data | **Off**, On | TMDB settings `enabled` | Always | Enables enrichment via TMDB. | Profile |
| D-INT-01 | API Key | — | **Empty**, personal override | TMDB settings `apiKey` | TMDB settings page | Supplies a personal override; empty leaves the app's configured credential path. | Check below |
| SET-INT-88 | Language | TMDB metadata language for title, logo, and enabled fields | **en**, edited language code | TMDB settings `language` | Localization | Uses language for localized metadata. Desktop uses a text-field editor instead of the TV language list. | Profile |
| D-INT-02 | Prefer original-language titles and synopses | Use the original language for TMDB titles, synopses, and episode text when available. | **Off**, On | TMDB settings `preferOriginalLanguage` | Localization; enabled when enrichment on | Gives original-language text precedence when available. | Profile |
| D-INT-03 | Original languages | Enter comma-separated two-letter language codes. Leave blank to apply to all languages. Use zh for Chinese and Cantonese. | **Empty**, language codes | TMDB settings `originalLanguageOnly` | Localization; enabled when enrichment and original-language preference are on | Restricts the original-language rule; blank applies it to all languages. | Profile |
| SET-INT-97 | Trailers | — | Off, **On** | TMDB settings `useTrailers` | Modules; enabled when enrichment is on | Allows TMDB trailers. | Profile |
| SET-INT-89 | Artwork | — | Off, **On** | TMDB settings `useArtwork` | Modules; enabled when enrichment is on | Allows TMDB artwork. | Profile |
| SET-INT-90 | Basic Info | — | Off, **On** | TMDB settings `useBasicInfo` | Modules; enabled when enrichment is on | Allows TMDB basic information. | Profile |
| SET-INT-91 | Details | — | Off, **On** | TMDB settings `useDetails` | Modules; enabled when enrichment is on | Allows TMDB details. | Profile |
| SET-INT-92 | Credits | — | Off, **On** | TMDB settings `useCredits` | Modules; enabled when enrichment is on | Allows TMDB credits. | Profile |
| SET-INT-93 | Productions | Production companies from TMDB | Off, **On** | TMDB settings `useProductions` | Modules; enabled when enrichment is on | Allows TMDB company data. | Profile |
| SET-INT-94 | Networks | — | Off, **On** | TMDB settings `useNetworks` | Modules; enabled when enrichment is on | Allows TMDB network data. | Profile |
| SET-INT-95 | Episodes | — | Off, **On** | TMDB settings `useEpisodes` | Modules; enabled when enrichment is on | Allows TMDB episode data. | Profile |
| SET-INT-96 | Season Posters | — | Off, **On** | TMDB settings `useSeasonPosters` | Modules; enabled when enrichment is on | Allows TMDB season-specific posters. | Profile |
| SET-INT-98 | More Like This | — | Off, **On** | TMDB settings `useMoreLikeThis` | Modules; enabled when enrichment is on | Allows TMDB recommendations. | Profile |
| SET-INT-99 | Collections | — | Off, **On** | TMDB settings `useCollections` | Modules; enabled when enrichment is on | Allows TMDB movie collection metadata. | Profile |

**Code.** `TmdbSettingsPage.kt` → `tmdbSettingsContent`, `TmdbApiKeyRow`, `TmdbLanguageTextField`; `TmdbSettingsRepository.kt` → `loadFromDisk`; `TmdbSettingsStorage.desktop.kt`.

## MDBList Ratings

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-100 | Enable MDBList Ratings | Fetch ratings from external providers in metadata detail screen | **Off**, On | MDBList settings `enabled` | MDBList Ratings | Enables external scores. | Profile |
| SET-INT-102 | Use Ratings on Hero | Show MDBList ratings on the home hero | **Off**, On | MDBList settings `showOnHero` | MDBList Ratings | Allows scores on the hero. | Profile |
| SET-INT-101 | API Key | — | **Empty**, personal override | MDBList settings `apiKey` | MDBList Ratings | Sets the ratings credential independently from the tracker connection. | Check below |
| SET-INT-103 | IMDb | — | Off, **On** | `useImdb` | Rating Providers | Includes IMDb. | Profile |
| SET-INT-104 | Trakt | — | Off, **On** | `useTrakt` | Rating Providers | Includes Trakt. | Profile |
| SET-INT-105 | TMDB | — | Off, **On** | `useTmdb` | Rating Providers | Includes TMDB. | Profile |
| SET-INT-106 | Rotten Tomatoes | — | Off, **On** | `useTomatoes` | Rating Providers | Includes Rotten Tomatoes. | Profile |
| SET-INT-107 | Audience Score | — | Off, **On** | `useAudience` | Rating Providers | Includes the audience score. | Profile |
| SET-INT-108 | Letterboxd | — | Off, **On** | `useLetterboxd` | Rating Providers | Includes Letterboxd. | Profile |
| SET-INT-109 | Metacritic | — | Off, **On** | `useMetacritic` | Rating Providers | Includes Metacritic. | Profile |
| SET-INT-110 | MyAnimeList | — | Off, **On** | `useMal` | Rating Providers | Includes MyAnimeList. | Profile |
| SET-INT-111 | Reorder | — | Change saved provider order | `ratingOrder` | Rating Providers | Changes which enabled scores come first. | Profile |

The visible order follows the stored provider order; this inventory does not establish the fresh-profile row order. **Code.** `MdbListSettingsPage.kt` → `mdbListSettingsContent`, `MdbListRatingProviderListEntry`, `MdbListApiKeyRow`; `MdbListSettingsRepository.kt` → `loadFromDisk`.

## Connected Services

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-06 | Cloud library | Browse and play files already in your connected accounts. | Off, **On** | `debrid_cloud_library_enabled` | Connected Services | Includes cloud files from connected providers. No provider means no cloud content even with this on. | Profile |
| SET-INT-07 | Resolve playable links | — | **Off**, On | Debrid settings `enabled` | Connected Services; requires resolver for effective On | Resolves playable links through a connected provider. | Profile |
| SET-INT-08 | Resolve with | Choose which connected account handles playable links. | Connected resolver | `debrid_preferred_resolver_provider_id` | Connected Services | Selects the resolver; the repository normalizes unavailable IDs. | Profile |
| SET-INT-11 | Prepare links | — | **Off**, On | `debrid_instant_playback_preparation_limit` | Instant Playback | Prepares sources ahead of playback; 0 means disabled. | Profile |
| SET-INT-12 | Links to prepare | Current count | 1 link, 2 links, 3 links, 5 links | `debrid_instant_playback_preparation_limit` | Preparation on | Sets how many links to prepare. | Profile |
| SET-INT-16 | Max results | — | **All streams** | Debrid settings `streamMaxResults` | Result Management | Caps displayed results. | Profile |
| SET-INT-17 | Sort results | — | **Original order** | Debrid settings `streamSortMode` | Result Management | Changes the order applied to results. | Profile |
| D-INT-04 | Detailed preset | — | Apply | Debrid stream templates | Formatting | Applies Desktop's detailed formatting preset. | Profile |
| SET-INT-14 | Use for media servers | — | **Off**, On | Debrid settings `formatServerResults` | Formatting | Formats media server streams with Debrid's format. | Profile |
| SET-INT-15 | Reset formatting | — | Reset | Debrid stream templates | Formatting | Resets formatting. | Profile |

Desktop's provider list uses per-provider connection routes or credential editors, not a TV QR formatter flow. `DebridSettingsPage.kt` renders provider rows, preparation, result management and formatting. `DebridSettingsRepository.kt` normalizes resolver and result preferences after reading; `DebridSettingsStorage.desktop.kt` exports settings separately from provider credentials.

## Usenet

The Usenet page is absent when the Desktop engine binary is not available. When available, it renders **Sources** with a master switch, separate provider and indexer editors, and a not-ready state when enabled without both kinds of source. It also renders **Search** and **Playback** sections and links to distinct sorting, diagnostics and source stats pages through Settings. The options include ranked result controls, fetch limit, disk/startup behavior, source fallback and tuner. Do not apply the TV Shared Settings Sync behavior to the Desktop engine without checking its storage and export path.

**Code.** `UsenetSettingsPage.kt`, `UsenetSortingPage.kt`, `UsenetDiagnosticsPage.kt`, `UsenetStatsPage.kt`, `UsenetSourceSheets.kt`, `UsenetProviderTuneDialog.kt`; `UsenetPlatform.desktop.kt`.

## Still to check

- SET-INT-06–28, D-INT-04 — exact provider buttons, connection and format editor screens, preparation default on enable, limits and choices, credentials versus preferences sync.
- SET-INT-30–84, 114–205 — Usenet source/engine defaults, sorting, providers, editing, reports, diagnostics, permissions and sync; IDs are TV audit ranges, not an assertion of Desktop parity.
- SET-INT-85–111, D-INT-01–03 — exact module descriptions, editor validation and gating, ratings provider order and credential sync.
- SET-INT-01–04 — check on screen: keyboard focus after closing an integration editor; narrow-window wrapping. Screenshot slot: [`desktop-settings-integrations.jpg`](../images/desktop-settings-integrations.jpg).
