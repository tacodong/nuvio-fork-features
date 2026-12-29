# Layout — Samsung and LG

Source `7314b70d` (1.12.0). The groups, order and most rows match Android TV. The main differences: card width and corner radius only reach Modern Home and collection folder pages, the Classic focus gradient takes no colour from the artwork, sidebar blur is a plain on/off switch, and there is no 4K Trailers setting. The Sidebar & Navigation group here also holds Show/Hide Discover, Discover Location, Hide Calendar and (LG only) NuTube and Music, which Android TV keeps in Menu & Features; Samsung hides the NuTube and Music switches.

## Home Layout

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-01 | Same | "Modern View" preview card, the default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/data/local/layoutPreferences.js` (`DEFAULTS.homeLayout`) |
| SET-LAYOUT-02 | Same | "Grid View" preview card. | `js/ui/screens/settings/settingsLayoutActions.js` (`registerLayoutActions`) |
| SET-LAYOUT-03 | Same | "Classic View" preview card. | `js/ui/screens/settings/settingsLayoutActions.js` (`registerLayoutActions`) |
| SET-LAYOUT-04 | Same | "Fullscreen Hero Backdrop", Modern only, off by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/ui/screens/home/homeScreenMethods-23-render.js` (render) |
| SET-LAYOUT-05 | Different | Same name, description and default, but the effect is a fixed, very faint white wash on the right side of the page. No colour is sampled from the focused artwork. | `css/components-29.css` (`.home-classic-focus-gradient`); `js/ui/screens/home/homeScreenMethods-23-render.js` (`classicGradientClass`) |
| SET-LAYOUT-06 | Same | "Show Hero Section", Grid and Classic, on by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |
| SET-LAYOUT-07 | Different | Multi-choice list with no explicit selection by default, but each entry is labelled with the catalog's internal key (add-on ID, type and catalog ID joined by underscores) unless the catalog was renamed. The list is built from the saved Home order, so it can also offer collection and Live TV rows, and the row is shown even when the list is empty. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:heroCatalogs`); `js/core/addons/homeCatalogs.js` (`buildCatalogOrderKey`) |

## Home Content

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-08 | Same | "Show Poster Labels" for Modern, off by default. | `js/data/local/layoutPreferences.js` (`posterLabelsEnabledForLayout`) |
| SET-LAYOUT-09 | Same | "Show Poster Labels" for Classic and Grid, on by default. | `js/data/local/layoutPreferences.js` (`posterLabelsEnabledForLayout`) |
| SET-LAYOUT-10 | Same | "Show Addon Name", Classic and Grid, on by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/ui/screens/home/homeScreenMethods-23-render.js` (`showCatalogAddonName`) |
| SET-LAYOUT-11 | Same | "Show Catalog Type", on by default. | `js/ui/screens/home/homeScreenMethods-23-render.js` (`showCatalogTypeSuffix`) |
| SET-LAYOUT-12 | Different | "Hide Unreleased Content", off by default. It filters Home, the Search results and Search's own Discover rows, See All and some folder sources, but the separate Discover screen does not apply it. | `js/ui/screens/home/homeScreenMethods-22-pick-initial-hero.js` (`filterUnreleasedResult`); `js/ui/screens/search/searchScreenMethods-02-load-discover-rows.js`; `js/ui/screens/search/discoverScreenMethods-02-reload-items.js` (no filter) |
| SET-LAYOUT-13 | Same | "Overall Ratings" with the same two descriptions, on by default. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:homeImdbRatings`) |
| SET-LAYOUT-14 | Same | "Auto-scroll Descriptions", off by default, shown under the same conditions. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/ui/screens/home/homeScreenMethods-05-apply-hero-to-dom.js` |

## Sidebar & Navigation

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-15 | Same | "Modern Sidebar", off by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |
| SET-LAYOUT-16 | Different | An on/off switch ("Toggle blur effect for modern sidebar surfaces."), off by default. There is no Dark glass or Light glass choice. Shown only with Modern Sidebar on, and hidden on TVs the app rates as too weak for blur. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/app.js` (`applyPerformanceMode`) |
| SET-LAYOUT-17 | Same | "Hide Floating Pill", with Modern Sidebar on, off by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/data/local/layoutPreferences.js` (`collapseSidebar`) |
| SET-LAYOUT-18 | Same | "Collapse Sidebar", with Modern Sidebar off, off by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |

## Continue Watching

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-19 | Same | "Show Continue Watching", on by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |
| SET-LAYOUT-20, SET-LAYOUT-21, SET-LAYOUT-22 | Same | Card (default), Wide and Poster preview cards. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/data/local/layoutPreferences.js` (`continueWatchingCardStyle`) |
| SET-LAYOUT-23, SET-LAYOUT-24 | Same | One switch, on by default, relabelled for Calendar when the card style is Poster. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`); `js/ui/screens/calendar/calendarScreenMethods-03-render.js` |
| SET-LAYOUT-25, SET-LAYOUT-26 | Same | One switch, off by default, shown while episode thumbnails are on, relabelled for Calendar. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |
| SET-LAYOUT-27 | Same | "Up Next From Furthest Episode", on by default. | `js/ui/screens/home/homeScreenMethods-26-build-next-up-items.js` |
| SET-LAYOUT-28 | Same | "Show Unaired Next Up Episodes", on by default. | `js/ui/screens/home/nextUpAiringVisibility.js` |
| SET-LAYOUT-29 | Same | "Show Premieres in Continue Watching", on by default. | `js/ui/screens/home/homeScreenMethods-27-enrich-continue-watching.js`; `js/ui/screens/home/libraryPremieres.js` |
| SET-LAYOUT-30, SET-LAYOUT-89, SET-LAYOUT-90, SET-LAYOUT-91 | Same | "On Select" picker with the same three choices and descriptions; Open Stream is the default. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:continueWatchingClickAction`); `js/ui/screens/home/continueWatchingClickAction.js` (`continueWatchingClickOpensDetails`) |
| SET-LAYOUT-31, SET-LAYOUT-92, SET-LAYOUT-93, SET-LAYOUT-94 | Same | "Sort Order" picker with the same three choices and descriptions; Default is the default. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:continueWatchingSortMode`); `js/data/local/layoutPreferences.js` (`normalizeContinueWatchingSortMode`) |

## Focused Poster

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-32 | Same | "Expand Focused Poster to Backdrop", on by default, hidden in Modern landscape. The whole group is hidden in Grid. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`layoutFocusedPosterHasOptions`) |
| SET-LAYOUT-33 | Same | "Backdrop Expand Delay", 0 to 10 seconds in a list, default 3. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:focusedPosterExpandDelay`) |
| SET-LAYOUT-34, SET-LAYOUT-35 | Different | Same labels and default off, but on older LG TVs the preview is silently suppressed although the switch is still shown and can be turned on. | `js/ui/screens/home/homeScreenMethods-12-sync-collection-hero-media.js` (`getFocusedPosterFlowConfig`); `js/ui/screens/home/homeScreenMethods-03-is-scroll-animation-active.js` (`shouldSuppressAutomaticTrailerPlayback`) |
| SET-LAYOUT-36 | Same | "Play Trailer Muted", on by default, description differs between Modern and Classic. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |
| SET-LAYOUT-37 | Same | "Continue Trailer in Details", off by default. | `js/ui/screens/home/homeScreenMethods-13-mount-trailer-layer.js` |
| SET-LAYOUT-38 | Same | Hero Media (default), Hero Media (No Expand), Expanded Card; only the list order differs. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:focusedPosterTrailerTarget`) |

## Poster Card

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-39 | Different | Same six presets, default 126, but they size cards only on Modern Home and collection folder pages. Classic and Grid Home, Search and Library keep fixed sizes (Grid only changes how many rows it shows at Compact). | `js/ui/screens/home/homeScreenMethods-23-render.js` (`sizingStyle`); `js/ui/screens/home/homeScreenHelpers-01-modern-sidebar-pill-auto-collapse-ms.js` (`buildModernHomeSizingStyle`) |
| SET-LAYOUT-40 | Different | Same five presets, default 12, but poster corners change only on Modern Home, collection folder and cast pages (the Details page also uses it for episode and some related cards). | `js/ui/screens/home/homeScreenMethods-23-render.js` (`sizingStyle`); `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` |
| SET-LAYOUT-41 | Different | "Landscape Poster Mode", off by default. It applies to Modern Home, Discover, cast pages and folder pages, not to Classic or Grid Home. | `js/ui/screens/home/homeScreenMethods-23-render.js` (`modernLandscapePostersEnabled`); `js/ui/screens/search/discoverScreenMethods-01-clear-closing-picker.js` |
| SET-LAYOUT-42 | Different | Same label, off by default. Honoured by Home and folder cards; Discover and cast landscape cards ignore it. | `js/ui/screens/home/homeScreenHelpers-15-create-poster-card-markup.js` (`ignoreLandscapePoster`); `js/ui/screens/collection/folderDetailScreenMethods-03-render.js` |
| SET-LAYOUT-43 | Same | "Show "In Library" Badge", on by default. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:showLibraryBadge`); `js/core/tracking/libraryBadgeIndex.js` |
| SET-LAYOUT-44 | Same | "Reset to Default" restores width 126 and radius 12. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:posterCardReset`) |

## Card Depth Effect

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-45 | Same | "Enable depth effect", off by default. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |
| SET-LAYOUT-46, SET-LAYOUT-47, SET-LAYOUT-48 | Same | Preset chips with the same names and values: edge 28/42/56, sheen 0/10/16, coverage 0/50/100. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`CARD_DEPTH_EDGE_PRESETS`, `CARD_DEPTH_SHEEN_PRESETS`, `CARD_DEPTH_COVERAGE_PRESETS`) |
| SET-LAYOUT-49 | Different | "Fine-tune" opens a plain list of the three values plus Reset to Default. No live poster sample and no sliders, although the hint still says to use left and right. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:cardDepthFineTune`) |
| SET-LAYOUT-50, SET-LAYOUT-51, SET-LAYOUT-52 | Different | Same ranges (0 to 70, 0 to 25, 0 to 100), but each value is picked from a long list of percentages instead of a slider. | `js/ui/screens/settings/settingsLayoutActions.js` (`pickValue`) |
| SET-LAYOUT-53 | Same | "Reset to Default" in Fine-tune sets 28%, 10% and 0%. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:cardDepthFineTune`) |
| SET-LAYOUT-54 | Different | "Posters", on by default, but only Home posters get the effect. | `js/ui/screens/home/homeScreenMethods-23-render.js` (`depthClass`); `css/components-29.css` |
| SET-LAYOUT-55 | Same | "Continue Watching", on by default. | `js/ui/screens/home/homeScreenMethods-23-render.js` (`depthClass`) |
| SET-LAYOUT-56, SET-LAYOUT-57, SET-LAYOUT-58 | Same | Episode cards, Cast and Trailers switches, all on by default. | `js/data/local/layoutPreferences.js` (`applyCardDepthPresentation`); `css/components-29.css` |
| SET-LAYOUT-59 | Same | Resets effect off, default amounts and all surfaces on. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:cardDepthReset`) |

## Custom Poster Source

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-60 | Same | "Configure via Phone" shows a QR code served by the TV; the active pattern is shown above it. Needs the TV's local service, which Samsung TVs older than Tizen 5.0 may not run. | `js/ui/screens/settings/settingsCustomPosterSection.js` (`renderCustomPosterSettings`); `js/ui/screens/settings/customPosterPhoneConfig.js` (`openCustomPosterPhoneConfig`) |
| SET-LAYOUT-61 | Same | "Clear" removes the pattern and resets the screen choices. | `js/ui/screens/settings/settingsCustomPosterSection.js` (`renderCustomPosterSettings`) |
| SET-LAYOUT-62, SET-LAYOUT-63, SET-LAYOUT-64, SET-LAYOUT-65, SET-LAYOUT-66 | Same | Home, Continue Watching, Collections, Library and Search switches, on by default. | `js/ui/screens/settings/settingsCustomPosterSection.js` (`renderCustomPosterSettings`); `js/core/poster/customPoster.js` (`customPosterForItem`) |
| SET-LAYOUT-67 | Check on screen | "Details Screen" switch, on by default. It replaces posters on related-title cards, cast pages and company or network pages; the Details page's own artwork is not replaced. Compare with what Android TV replaces. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js`; `js/ui/screens/cast/castDetailScreenMethods-01-get-route-state-key.js` (`renderCreditCard`) |
| SET-LAYOUT-68 | Not applicable | Samsung and LG have no Android TV recommendations row; the switch is left out. | `js/ui/screens/settings/settingsCustomPosterSection.js` (`renderCustomPosterSettings`) |

## Detail Page

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-69 | Same | "Episode Options Overlay": Blur (default), Artwork, None, same descriptions. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:detail:episodeOptionsOverlay`) |
| SET-LAYOUT-70 | Same | "Shuffle", off by default. | `js/ui/screens/detail/detailEpisodeShuffle.js` |
| SET-LAYOUT-71 | Same | "Season Posters", off by default. | `js/ui/screens/detail/metaDetailsScreenMethods-09-render-series-insight-section.js` |
| SET-LAYOUT-72 | Same | "Blur Unwatched Episodes", off by default. | `js/ui/screens/detail/metaDetailsScreenMethods-10-get-episode-card-presentation.js` |
| SET-LAYOUT-73, SET-LAYOUT-104, SET-LAYOUT-105, SET-LAYOUT-106 | Same | "Episode Ratings" picker: Show (default), Hide, Hide Unwatched. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:detail:episodeRatings`) |
| SET-LAYOUT-74 | Same | "Auto-play Trailers", on by default. | `js/data/local/playerSettingsStore.js` (`trailerAutoplay`); `js/ui/screens/detail/metaDetailsScreenMethods-17-capture-detail-focus.js` |
| SET-LAYOUT-75, SET-LAYOUT-76 | Same | "Play in Background" (off) and "Pause When Scrolling" (on), shown under the same conditions. | `js/ui/screens/settings/settingsLayoutMarkup.js` (`renderLayoutMarkup`) |
| SET-LAYOUT-77 | Same | "Trailer Delay", 3 to 15 seconds in a list, default 7. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:detail:trailerDelay`) |
| SET-LAYOUT-78 | Missing | No 4K Trailers setting. | |
| SET-LAYOUT-79 | Same | "Trailer Subtitles", off by default. | `js/ui/screens/settings/settingsLayoutActions.js` (`layout:detail:trailerSubtitles`); `js/core/detail/trailerCaptions.js` |
| SET-LAYOUT-80 | Same | "Show Trailer Button", on by default. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` |
| SET-LAYOUT-81 | Same | "Prefer meta from external addon", on by default. | `js/ui/screens/detail/metaDetailsScreenMethods-03-load-detail.js` |
| SET-LAYOUT-82 | Same | "Show full release date", on by default. | `js/ui/screens/detail/metaDetailsScreenHelpers-04-detect-quality.js` |

## Streams

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LAYOUT-83 | Same | "Size badges" under "Fusion Style", on by default. | `js/ui/screens/settings/settingsScreenMethods-09-render-integration-section.js` (`renderStreamsGroupBody`) |
| SET-LAYOUT-84, SET-LAYOUT-100, SET-LAYOUT-101 | Same | "Badge position" picker: Bottom (default) or Top. | `js/ui/screens/settings/settingsScreenMethods-09-render-integration-section.js` (`renderStreamsGroupBody`) |
| SET-LAYOUT-85 | Same | "Fusion badge URLs" opens a QR code for the phone page; up to three imports, with a count summary. | `js/ui/screens/settings/settingsStreamBadgePhone.js` (`openStreamBadgePhoneConfig`) |
| SET-LAYOUT-95, SET-LAYOUT-96, SET-LAYOUT-97, SET-LAYOUT-98, SET-LAYOUT-99 | Same | The phone page has the URL box, Import, Select (with two or more packs), Preview and Delete. It depends on the TV's local service. | `js/ui/screens/settings/phonePages/streamBadgePage.js` (`buildStreamBadgePage`); `js/ui/screens/settings/settingsStreamBadgePhone.js` (`handleStreamBadgePhoneRequest`) |
| SET-LAYOUT-86 | Check on screen | "Show in player", off by default, greyed out until a badge pack is imported. The Android page does not say whether it is greyed out there. | `js/ui/screens/settings/settingsScreenMethods-09-render-integration-section.js` (`renderStreamsGroupBody`) |
| SET-LAYOUT-87, SET-LAYOUT-102, SET-LAYOUT-103 | Same | "Player badges" picker: "Same as stream badges" or one imported URL; a missing URL falls back to the default. | `js/ui/screens/settings/settingsScreenMethods-09-render-integration-section.js` (`renderStreamsGroupBody`) |
| SET-LAYOUT-88 | Same | "Addon logo" under "Display", on by default. | `js/data/local/streamBadgeSettingsStore.js` (`DEFAULT_STREAM_BADGE_SETTINGS`) |

## Still to check

- SET-LAYOUT-60, SET-LAYOUT-85, SET-LAYOUT-95 — Whether the phone pages open on the actual Samsung and LG sets.
- SET-LAYOUT-34, SET-LAYOUT-35 — Whether focused-poster trailers play on the TVs that are not suppressed.
