# Layout — Desktop

Open Settings → Look → Layout. The page opens Home Layout, Continue Watching, Poster Card Style, Hover Preview, Streams and Detail Page, in that order, before the Navigation Bar controls. Escape dismisses the active sheet, then returns from a nested page to Layout and from Layout to Look. Catalog ordering belongs to Content and Discovery → Catalogs, not Home Layout.

**Screenshot.** [`desktop-settings-layout.jpg`](../images/desktop-settings-layout.jpg), `desktop-settings-hover-preview.jpg`, `desktop-settings-stream-badges.jpg`, `desktop-settings-detail-page.jpg`, `desktop-settings-navigation-style.jpg`.

![Desktop: settings layout](../images/desktop-settings-layout.jpg)

## Home Layout

Store: profile `nuvio_home_catalog_settings/home_catalog_settings` unless noted.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-06 | Show Hero Section | — | Off; **On** | `heroEnabled` | Home Layout | Different on Desktop. Toggles the featured Home hero. | Account |
| D-LAYOUT-02 | Background Mode | How artwork appears behind Home | **Normal**; Cinematic; Dominant Color | `nuvio_poster_card_style/poster_card_style`, `homeBackgroundMode` | Hero on | Uses the standard background, blurred artwork or the backdrop’s dominant color. | Account |
| SET-LAYOUT-11 | Show Catalog Type | — | Off; **On** | `showCatalogType` | Always | Different on Desktop. Includes catalog type in Home headings. | Account |
| SET-LAYOUT-10 | Show Addon Name | — | **Off**; On | `showAddonName` | Always | Different on Desktop. Adds the source addon name to catalog headings. | Account |
| SET-LAYOUT-12 | Hide Unreleased Content | — | **Off**; On | `hideUnreleasedContent` | Always | Different on Desktop. Filters unreleased titles out of applicable home catalogs. | Account |
| SET-LAYOUT-07 | HERO SOURCES | — | Up to two catalog sources | `items[].heroSourceEnabled` by catalog key | Hero on and at least one ordinary catalog | Different — Desktop excludes live and collection rows and caps selection at two. Selects which catalogs feed the hero. Collections and Live TV rows are excluded from the picker. | Account |

**Code.** `HomescreenSettingsPage.kt` (`homescreenSettingsContent`, `HeroSourcesDropdown`, `ShowAddonNameRow`); `HomeCatalogSettingsRepository.kt`, `HomeCatalogSettingsSyncService.kt`; `PosterCardStyleRepository.kt`; `HomeScreen.kt`.

## Continue Watching

Store: profile `nuvio_continue_watching_preferences/continue_watching_preferences`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-19 | Show Continue Watching | — | Off; **On** | `isVisible` | Always | Different on Desktop. Shows the profile’s Continue Watching row on Home. | Account |
| SET-LAYOUT-20 | Card | TV-style landscape card | **Card** | `style` | Always | Different on Desktop. Changes artwork and text arrangement of resume cards. | Account |
| SET-LAYOUT-21 | Wide | Info-dense horizontal card | Select | Continue Watching `style` | Card Style | Different on Desktop. Shows the wide Continue Watching card. | Account |
| SET-LAYOUT-22 | Poster | Artwork-first poster card | Select | Continue Watching `style` | Card Style | Different on Desktop. Uses poster art for Continue Watching. | Account |
| SET-LAYOUT-23 | Use Episode Thumbnails | — | Off; **On** | `use_episode_thumbnails_in_cw` | Card or Wide selected | Different on Desktop. Prefers episode-specific art on supported cards and Calendar. | Account |
| SET-LAYOUT-24 | Use Episode Thumbnails in Calendar | Poster cards do not show episode thumbnails, so this applies only to the episode calendar. | Off; **On** | `use_episode_thumbnails_in_cw` | Card style does not use episode thumbnails | Different on Desktop. Toggles episode art for Calendar using the same flag as Continue Watching. | Account |
| SET-LAYOUT-27 | Next Up From Furthest Episode | — | Off; **On** | `upNextFromFurthestEpisode` | Always | Different on Desktop. Uses the furthest episode instead of the most recent episode as the next-up anchor. | Account |
| SET-LAYOUT-28 | Show Unaired Next Up Episodes | — | Off; **On** | `show_unaired_next_up` | Always | Different on Desktop. Keeps a next episode visible even if it has not aired yet. | Account |
| SET-LAYOUT-29 | Show Premieres in Continue Watching | — | Off; **On** | `show_premieres_in_cw` | Always | Different on Desktop. Allows upcoming premieres to appear in the row. | Account |
| SET-LAYOUT-25 | Blur Next Up | — | **Off**; On | `blur_continue_watching_next_up` | Card or Wide selected and episode thumbnails on | Different on Desktop. Blurs future episode images on the surfaces using them. | Account |
| SET-LAYOUT-26 | Blur Unwatched in Calendar | Poster cards do not show episode thumbnails, so this applies only to the episode calendar. | **Off**; On | `blur_continue_watching_next_up` | Episode thumbnails on and current card style does not use them | Different on Desktop. Blurs the relevant Calendar episode images. | Account |
| SET-LAYOUT-30 | On Select | What opens when you select a Continue Watching item | Opens choice dialog | `click_action` | Always | Different on Desktop. Chooses stream/resume, details for all titles, or details only for unaired episodes. | Account |
| SET-LAYOUT-89 | Open Stream | Pick a source or resume playback | **Open Stream** | `click_action` | On Select dialog | Same visible action: opens sources or resumes playback. | Account |
| SET-LAYOUT-90 | Open Details | Open the details page of the title | Open Details | `click_action` | On Select dialog | Same visible action: opens the selected title's details. | Account |
| SET-LAYOUT-91 | Details for Upcoming Only | Open details for episodes that have not aired yet, the stream for the rest | Details for Upcoming Only | `click_action` | On Select dialog | Same visible action: uses Details only for unaired items. | Account |
| D-LAYOUT-15 | Resume prompt on launch | — | Off; **On** | `showResumePromptOnLaunch` | Always | Allows the app to offer to resume playback at launch. | Account |
| SET-LAYOUT-31 | Sort Order | — | Opens choice dialog | `sort_mode` | Always | Different on Desktop. Orders by recency, moves upcoming to the end, or places unaired episodes in a separate Upcoming row. | Account |
| SET-LAYOUT-92 | Default | Sort all items by recency | **Default** | `sort_mode` | Sort Order dialog | Same visible action: orders all items by recency. | Account |
| SET-LAYOUT-93 | Streaming Style | Released items first, upcoming at the end | Streaming Style | `sort_mode` | Sort Order dialog | Same visible action: keeps upcoming items at the end. | Account |
| SET-LAYOUT-94 | Separate Upcoming Row | Move unaired episodes to a separate Upcoming row | Separate Upcoming Row | `sort_mode` | Sort Order dialog | Same visible action: moves unaired items into an Upcoming row. | Account |

On Select and Sort Order open single-choice dialogs with a check on the active choice; selecting applies it and closes, and dismissal preserves the old value.

**Code.** `ContinueWatchingSettingsPage.kt` (`continueWatchingSettingsContent`, `ContinueWatchingClickActionDialog`, `ContinueWatchingSortModeDialog`); `ContinueWatchingPreferencesRepository.kt`; `WatchProgressModels.kt`; `HomeScreen.kt`; `HomeContinueWatchingSection.kt`.

## Poster Card Style and custom poster source

Store: profile `nuvio_poster_card_style/poster_card_style` for card style, `nuvio_custom_poster_url` for the custom source.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-39 | Width | Live Preview shows Width and Height in dp | Compact 104; Dense 112; Standard 120; **Balanced 126**; Comfort 134; Large 140 dp | `widthDp`, `heightDp` | Always | Different on Desktop. Changes poster size and the computed height. | Account |
| SET-LAYOUT-40 | Corner Radius | Live Preview shows Corner radius in dp | Sharp 0; Subtle 4; Classic 8; **Rounded 12**; Pill 16 dp | `cornerRadiusDp` | Always | Different on Desktop. Changes poster rounding. | Account |
| SET-LAYOUT-41 | Landscape Posters | — | **Off**; On | `catalogLandscapeModeEnabled` | Always | Different on Desktop. Uses wide artwork for supported catalog posters. | Account |
| SET-LAYOUT-08 | Hide labels | — | **Off**; On | `hideLabelsEnabled` | Always | Different — the inverted Hide labels switch acts on Desktop poster cards. Removes the title label below eligible posters. | Account |
| SET-LAYOUT-42 | Always backdrop with logo for landscape posters | — | **Off**; On | `alwaysShowLandscapeClearlogo` | Always | Different on Desktop. Prefers a backdrop and clearlogo combination on landscape posters. | Account |
| D-LAYOUT-22 | Animated artwork | — | **Always**; On hover; Off | `animatedArtworkMode` | Always | Plays supported artwork animation continuously, only while hovered, or never. | Account |
| SET-LAYOUT-43 | Show "In library" badge | — | Off; **On** | `showLibraryBadge` | Always | Different on Desktop. Marks items saved to the library. | Account |
| SET-LAYOUT-44 | Reset | — | Reset | Poster card style payload | Poster Card Style header | Different — Desktop resets a poster preferences payload, not just three TV dimensions. Restores poster preferences to their defaults. | Account |
| SET-LAYOUT-60 | Custom Poster Source | Pattern with `{id}`, `{id_type}` and `{type}` placeholders | **Blank**; URL pattern; Save | `custom_poster_url_pattern` | Save enables when trimmed text differs | Different — type the URL pattern locally rather than scanning a QR. Adds a source for supported poster requests; activation displays “Custom poster source active”. | Account |
| SET-LAYOUT-61 | Clear | — | Clear | `custom_poster_url_pattern` | Custom source currently active | Different on Desktop. Removes the configured pattern. | Account |
| SET-LAYOUT-62 | Home | Apply custom posters to | Off; **On** | `custom_poster_enabled_screens` | Custom pattern configured | Different on Desktop. Applies custom art to Home. | Account |
| SET-LAYOUT-63 | Continue Watching | Apply custom posters to | Off; **On** | `custom_poster_enabled_screens` | Custom pattern configured | Different on Desktop. Applies custom art to Continue Watching. | Account |
| SET-LAYOUT-64 | Collections | Apply custom posters to | Off; **On** | `custom_poster_enabled_screens` | Custom pattern configured | Different on Desktop. Applies custom art to Collections. | Account |
| SET-LAYOUT-65 | Library | Apply custom posters to | Off; **On** | `custom_poster_enabled_screens` | Custom pattern configured | Different on Desktop. Applies custom art to Library. | Account |
| SET-LAYOUT-66 | Search | Apply custom posters to | Off; **On** | `custom_poster_enabled_screens` | Custom pattern configured | Different on Desktop. Applies custom art to Search. | Account |
| SET-LAYOUT-67 | Details Screen | Apply custom posters to | Off; **On** | `custom_poster_enabled_screens` | Custom pattern configured | Different on Desktop. Applies custom art to title details. | Account |


**Code.** `PosterCustomizationSettingsPage.kt` (`posterCustomizationSettingsContent`, `PosterCardStyleControls`, `PosterCardLivePreview`); `PosterCardStyleRepository.kt`; `CustomPosterUrlStorage.desktop.kt`; `ProfileSettingsSync.kt`.

## Card depth

Store: profile `nuvio_card_depth_style` payload.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-45 | Enable depth effect | — | **Off**; On | `enabled` | Always | Different on Desktop. Enables glow and sheen on the selected surfaces. | Account |
| SET-LAYOUT-46 | Edge glow | — | **Subtle 28%**; Balanced 42%; Bold 56% | `edgeStrength` | Depth on | Different on Desktop. Changes glow strength. | Account |
| SET-LAYOUT-47 | Top sheen | — | Off 0%; **Soft 10%**; Bright 16% | `sheenStrength` | Depth on | Different on Desktop. Changes the strength of the highlight along the top. | Account |
| SET-LAYOUT-48 | Edge coverage | — | **Top only 0%**; Half 50%; Full outline 100% | `edgeCoverage` | Depth on | Different on Desktop. Sets how far down the outline the edge treatment extends. | Account |
| SET-LAYOUT-49 | Fine-tune | Fine-tune Depth | Edge glow and sheen pad; Edge coverage | Same three depth fields | Depth on | Different — a tuning pad and slider replace the TV sliders. Adjusts the effect with a live preview, beyond the presets. | Account |
| SET-LAYOUT-50 | Edge glow | Edge glow → | 0–70%; rounds to whole percentage points on save; **28%** | `edgeStrength` | Fine-tune Depth | Different on Desktop. Move horizontally on the tuning pad; changes the preview and saves the final value. | Account |
| SET-LAYOUT-51 | Sheen | ↑ Sheen | 0–25%; rounds to whole percentage points on save; **10%** | `sheenStrength` | Fine-tune Depth | Different on Desktop. Move vertically on the tuning pad; changes the preview and saves the final value. | Account |
| SET-LAYOUT-52 | Edge coverage | — | 0–100%; rounds to whole percentage points on save; **0%** | `edgeCoverage` | Fine-tune Depth | Different on Desktop. Drag the slider to change the coverage preview and save the final value. | Account |
| SET-LAYOUT-53 | Reset | — | Reset | Three card depth fields | Fine-tune Depth | Different on Desktop. Restores edge glow to 28%, sheen to 10%, edge coverage to 0%. | Account |
| SET-LAYOUT-54 | Posters | Apply to | Off; **On** | `postersEnabled` | Depth on | Different on Desktop. Applies depth to posters. | Account |
| SET-LAYOUT-55 | Continue Watching | Apply to | Off; **On** | `continueWatchingEnabled` | Depth on | Different on Desktop. Applies depth to resume cards. | Account |
| SET-LAYOUT-56 | Episode cards | Apply to | Off; **On** | `episodeCardsEnabled` | Depth on | Different on Desktop. Applies depth to episode artwork. | Account |
| SET-LAYOUT-57 | Cast | Apply to | Off; **On** | `castEnabled` | Depth on | Different on Desktop. Applies depth to cast cards. | Account |
| SET-LAYOUT-58 | Trailers | Apply to | Off; **On** | `trailersEnabled` | Depth on | Different on Desktop. Applies depth to trailer cards. | Account |

**Code.** `PosterCustomizationSettingsPage.kt` (`CardDepthStyleControls`, `CardDepthFineTuneSheet`, `CardDepthTuningPad`); `CardDepthStyleRepository.kt`; `CardDepthStyleStorage.desktop.kt`.

## Hover Preview

Store: profile `nuvio_poster_card_style/poster_card_style`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-LAYOUT-38 | Enable Hover Preview | Show a larger preview after hovering over a poster. | Off; **On** | `hoverPreviewEnabled` | Desktop Hover Preview page | Enables the mouse-hover preview overlay for eligible posters. | Account |
| D-LAYOUT-39 | Open Delay | How long a poster must be hovered before its preview opens. | 0.5–5.0 s, step 0.5 s; **2.0 s** | `hoverPreviewOpenDelayMillis` | Enabled with Hover Preview on | Waits this long before opening a preview. | Account |
| D-LAYOUT-40 | Preview Trailers | Play a trailer in the hover preview when one is available. | **Off**; On | `hoverPreviewTrailerEnabled` | In-app trailers supported; enabled with Hover Preview on | Starts an available trailer in the overlay. | Account |
| D-LAYOUT-41 | Play with Sound | Play hover preview trailers with audio. Turn this off to keep previews muted. | **Off**; On | `hoverPreviewTrailerSoundEnabled` | In-app trailers supported; hover and preview trailers on | Unmutes the overlay trailer. | Account |
| D-LAYOUT-42 | Trailer Start Time | Choose how far into the trailer the hover preview begins. | 0–5 s, step 1 s; **0 s** | `hoverPreviewTrailerStartSeconds` | Same availability as Play with Sound | Seeks the preview to the selected offset. | Account |
| D-LAYOUT-43 | Home Banner Trailers | — | **Off**; On | `homeHeroTrailerEnabled` | In-app trailers supported, independently of hover | Enables available trailer playback in the Home hero. | Account |

**Code.** `HoverPreviewSettingsPage.kt` (`hoverPreviewSettingsContent`, `HoverPreviewDelaySlider`, `HoverPreviewTrailerStartSlider`); `PosterCardStyleRepository.kt`.

## Streams

Store: profile `nuvio_stream_badge_settings`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-83 | Size badges | — | Off; **On** | `show_file_size_badges` | Always | Different on Desktop. Renders a file-size chip on applicable stream results. | Account |
| SET-LAYOUT-84 | Badge position | Choose whether Fusion and size badges appear above or below stream cards. | Open picker | `stream_badge_placement` | Always | Different on Desktop. Moves the badge group above or below the stream card. | Account |
| SET-LAYOUT-101 | Top | — | Top | `stream_badge_placement` | Badge position; first option | Same placement; Desktop orders Top before Bottom. | Account |
| SET-LAYOUT-100 | Bottom | — | **Bottom** | `stream_badge_placement` | Badge position; second option | Same placement; Desktop orders Bottom after Top. | Account |
| D-LAYOUT-70 | Cancel | — | Dismiss | — | Badge position | Closes without changing badge position. | — |
| SET-LAYOUT-85 | Fusion badge URLs | Import one or more Fusion badge JSON sources | Manage sources, **none imported** | `stream_badge_rules` | Always | Different — Desktop imports through a text dialog instead of TV QR entry. Opens the URL importer; unlike TV, entry is a text field in the dialog. | Account |
| SET-LAYOUT-95 | Fusion badge JSON URL | [count]/3 Fusion URLs imported | Text, **blank** on open | Desktop dialog draft | Fusion badge URLs dialog | Different — type into the Desktop dialog instead of the TV companion page. | — |
| SET-LAYOUT-96 | Import | — | Import | `stream_badge_rules` | Nonblank URL and no import pending | Different — runs from the Desktop dialog and reports errors there. Success saves the source and clears the draft. | Account |
| SET-LAYOUT-97 | Active source | Active or Inactive | Select one source | `stream_badge_rules` | More than one import | Same purpose; Desktop activates the source inside the dialog. | Account |
| SET-LAYOUT-98 | Preview | Fusion badge preview | Open | Dialog state | An import exists | Different — Desktop opens a second dialog; the TV companion renders preview inline. | — |
| SET-LAYOUT-99 | Delete | — | Delete | `stream_badge_rules` | An import exists; disabled during a request | Same result; Desktop removes this source and closes its preview if open. | Account |
| SET-LAYOUT-86 | Show in player | — | **Off**; On | `show_badges_in_player` | Disabled until a source is imported | Different on Desktop. Displays imported badges in the player’s stream information. | Account |
| SET-LAYOUT-87 | Player badges | — | Open picker | `player_badge_source` | Show in player on and an import exists | Different on Desktop. Follows the stream card source or uses a separate source in the player. | Account |
| SET-LAYOUT-102 | Same as stream badges | — | **Same as stream badges** | `player_badge_source`, empty | Player badges; first option | Same result: follows the active stream badge pack. | Account |
| SET-LAYOUT-103 | [Imported source URL] | — | Select | `player_badge_source` | Player badges; one after the default per normalized import | Same result: uses the selected pack only in the player. | Account |
| D-LAYOUT-71 | Cancel | — | Dismiss | — | Player badges | Closes without changing the player's badge source. | — |
| D-LAYOUT-53 | Background | Choose the background for the streams screen. | **Normal**; Cinematic | `stream_background_mode` | Narrow Settings layout | Uses the standard surface or the cinematic backdrop. | Account |
| SET-LAYOUT-88 | Addon logo | — | **Off**; On | `show_addon_logo` | Always | Different — Desktop defaults Off; TV defaults On. Shows the source addon logo when available; default differs from TV. | Account |

The importer trims the URL and matches saved sources case-insensitively. It accepts only HTTP and HTTPS and caps new sources at three; updating a matching URL is allowed at the cap. A successful upload saves and activates the source, then clears the entry. The URL dialog displays “No Fusion badge URLs imported.” when empty. Input, row actions and Cancel are disabled during import; editing clears the error. Errors are “Enter a badge JSON URL.”, “Badge URL must start with http:// or https://.”, “You can import up to 3 badge URLs.”, or the import error (fallback “Badge import failed.”). The Badge position and Player badges dialogs leave the selected option unchanged on dismissal. A preview is nested in the importer, not an independent Settings page.

**Code.** `StreamsSettingsPage.kt` (`streamsSettingsContent`, `BadgeUrlManagerDialog`, `BadgeUrlRow`, `BadgePreviewDialog`, `PlayerBadgesDialog`, `StreamBadgePositionDialog`, `StreamBackgroundModeDialog`); `StreamBadgeSettingsRepository.kt`; `StreamBadgeSettingsStorage.desktop.kt`.

## Detail Page

Store: profile `nuvio_meta_screen_settings/meta_screen_settings`, except the separately stored shuffle preference.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-LAYOUT-55 | Background Mode | Choose how artwork appears behind metadata pages. | Normal; Cinematic; **Dominant Color** | `backgroundMode` | Always | Uses standard background, a soft blurred backdrop, or its main color. | Account |
| D-LAYOUT-56 | Poster Transition | — | **Off**; On | `posterTransitionEnabled` | Poster navigation motion supported | Uses the poster transition when navigating to details. | Account |
| SET-LAYOUT-74 | Hero Trailer Playback | Wording differs for direct-only versus YouTube-capable builds | **Off**; On | `heroTrailerPlayback` | Policy supports in-app hero trailers | Different on Desktop. Enables trailers in the details hero. | Account |
| D-LAYOUT-58 | Tab Layout | Group sections into tabs like the TV app. Assign up to 3 sections per tab group. | **Off**; On | `tabLayout` | Always | Enables tab grouping for eligible sections. | Account |
| SET-LAYOUT-13 | Overall Ratings | Subtitle changes with current choice | Off; **On** | `showOverallRatings` | Always | Different on Desktop. Shows or hides ratings for the title as a whole. | Account |
| SET-LAYOUT-73 | Episode Ratings | — | Inline chips below | `episodeRatingsVisibility` | Always | Different on Desktop. Controls whether episode scores are visible before viewing. | Account |
| SET-LAYOUT-104 | Show | — | **Show** | `episodeRatingsVisibility` | First Episode Ratings chip | Same result; Desktop selects this inline rather than opening a picker. | Account |
| SET-LAYOUT-105 | Hide | — | Hide | `episodeRatingsVisibility` | Second Episode Ratings chip | Same result; hides all episode scores using an inline chip. | Account |
| SET-LAYOUT-106 | Hide Unwatched | — | Hide Unwatched | `episodeRatingsVisibility` | Third Episode Ratings chip | Same result; hides only unwatched scores using an inline chip. | Account |
| SET-LAYOUT-70 | Random Episode | — | Off; On | Episode shuffle preference | Always | Different on Desktop. Adds or removes the random episode action; unsuccessful writes display an error toast. | Account |
| D-LAYOUT-62 | Episode Cards | Choose how episodes are rendered on the metadata screen. | **Horizontal**; List | `episodeCardStyle` | Always | Changes the episode card arrangement. | Account |
| SET-LAYOUT-72 | Blur Unwatched Episodes | — | **Off**; On | `blurUnwatchedEpisodes` | Always | Different on Desktop. Obscures artwork of unwatched episodes. | Account |
| D-LAYOUT-64 | Section visibility | Visible / Hidden | Each available section on or off | Per-section `enabled` | Sections list | Includes or removes the chosen details section. | Account |
| D-LAYOUT-65 | Reorder | — | Drag the section handle | Per-section order | Sections list | Changes the display order; hero-owned sections excluded from the Desktop settings list are not dragged. | Account |
| D-LAYOUT-66 | Tab group | Tab Group [number] | None; Group 1; Group 2; Group 3 | Per-section `tabGroup` | Tab Layout on and section visible and eligible | Groups adjacent section destinations into tabs; already selected group stays selectable when full, other full groups cannot be chosen. | Account |
| D-LAYOUT-67 | Reset | — | Reset | Detail settings payload | Sections heading | Restores the repository’s defaults. | Account |

**Code.** `MetaScreenSettingsPage.kt` (`metaScreenSettingsContent`, `MetaSectionReorderableList`, `MetaSectionRow`, `BackgroundModeRow`, `MetaEpisodeCardStyleSelector`); `RatingsSettings.kt`; `MetaScreenSettingsRepository.kt`, `EpisodeShuffleRepository.kt`.

## Navigation Bar

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-LAYOUT-68 | Desktop Navigation | Current wide layout; Top Bar below the wide breakpoint | **Sidebar**; Top Bar | Profile `nuvio_theme_settings/desktop_navigation_layout` | Desktop; opens chooser only in the wide settings layout | Chooses side versus top navigation where there is width; narrow mode reports Top Bar without overwriting the saved setting. | Account |
| D-LAYOUT-69 | Sidebar Style / Top Bar Style | Current style | **Adaptive**; Always Expanded; Always Compact | Profile `nuvio_theme_settings/nav_bar_style` | Sidebar Style only when wide and Sidebar selected; otherwise Top Bar Style | Chooses adaptive versus fixed presentation of the active navigation chrome. | Account |

“Choose Desktop Navigation” and the active style sheet show a check beside the current option. Selecting saves and closes; dismissal without selection keeps the existing setting. Desktop does not offer Bottom Bar, Classic or the iOS Liquid Glass switch from this branch.

**Code.** `LayoutSettingsPage.kt` (`layoutSettingsContent`, `DesktopNavigationLayoutBottomSheet`, `NavBarStyleBottomSheet`); `DesktopNavigationLayout.kt`, `NavBarStyle.kt`; `ThemeSettingsStorage.desktop.kt`; `AppShellComponents.kt`.

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-LAYOUT-01 | Modern View |
| SET-LAYOUT-02 | Grid View |
| SET-LAYOUT-03 | Classic View |
| SET-LAYOUT-04 | Fullscreen Hero Backdrop |
| SET-LAYOUT-05 | Focused Item Gradient |
| SET-LAYOUT-09 | Show Poster Labels |
| SET-LAYOUT-14 | Auto-scroll Descriptions |
| SET-LAYOUT-15 | Modern Sidebar |
| SET-LAYOUT-16 | Modern Sidebar Blur |
| SET-LAYOUT-17 | Hide Floating Pill |
| SET-LAYOUT-18 | Collapse Sidebar |
| SET-LAYOUT-32 | Expand Focused Poster to Backdrop |
| SET-LAYOUT-33 | Backdrop Expand Delay |
| SET-LAYOUT-34 | Autoplay Trailer |
| SET-LAYOUT-35 | Autoplay Trailer in Expanded Card |
| SET-LAYOUT-36 | Play Trailer Muted |
| SET-LAYOUT-37 | Continue Trailer in Details |
| SET-LAYOUT-38 | Modern Trailer Playback Location |
| SET-LAYOUT-59 | Reset to Default (whole effect; Desktop resets only the three fine-tune values) |
| SET-LAYOUT-68 | TV Recommendations |
| SET-LAYOUT-69 | Episode Options Overlay |
| SET-LAYOUT-71 | Season Posters |
| SET-LAYOUT-75 | Play in Background |
| SET-LAYOUT-76 | Pause When Scrolling |
| SET-LAYOUT-77 | Trailer Delay |
| SET-LAYOUT-78 | 4K Trailers |
| SET-LAYOUT-79 | Trailer Subtitles |
| SET-LAYOUT-80 | Show Trailer Button |
| SET-LAYOUT-81 | Prefer meta from external addon |
| SET-LAYOUT-82 | Show full release date |

## Still to check

- SET-LAYOUT-39–40, SET-LAYOUT-46–48 — Mirror individual poster and depth presets after they have TV IDs.
- SET-LAYOUT-74, D-LAYOUT-58, D-LAYOUT-64–69 — Verify exact Detail Page section roster and tab controls, the hero trailer help text, and each navigation style choice.
- SET-LAYOUT-95–99 — Check initial focus and the return target for the importer and nested preview.
