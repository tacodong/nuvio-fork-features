# Layout — Android TV

Open Settings → Layout to change Home, Continue Watching, navigation, poster cards, Details and the stream list. The header is “Layout Settings” / “Adjust home layout, content visibility, and poster behavior”. Back closes a picker or QR overlay before returning focus to the category rail.

The groups below are collapsible in this order. In Advanced they start closed, except a search jump opens its target group; several can be expanded at once. Essential shows only Home Layout, already open, with “Choose your home screen layout”. Up/Down move between groups and settings, OK toggles or opens them, Left/Right adjust sliders or choose among horizontal samples. Pickers focus the current option, apply on OK and dismiss on Back without changing it. Unless specified, keys in this page are in the active profile’s `layout_settings` DataStore. Live TV setup sync applies to the registered fields when included in sharing; profile-owned items are not automatically identical across profiles.

## Home Layout — Choose structure and hero source.

**Screenshot.** `tv-settings-layout-home.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-01 | Modern View | — | **Modern View** | `selected_layout`, `has_chosen_layout` | Always | Uses Modern Home with the large focused-item hero. | Account (profile settings) |
| SET-LAYOUT-02 | Grid View | — | Grid View | `selected_layout`, `has_chosen_layout` | Always | Uses a grid of posters. | Account (profile settings) |
| SET-LAYOUT-03 | Classic View | — | Classic View | `selected_layout`, `has_chosen_layout` | Always | Uses Classic Home. | Account (profile settings) |
| SET-LAYOUT-04 | Fullscreen Hero Backdrop | Expand the hero backdrop to fill the entire screen. | **Off**; On | `modern_hero_full_screen_backdrop` | Modern View | Extends the hero art behind the entire viewport. | Account (profile settings) |
| SET-LAYOUT-05 | Focused Item Gradient | Blend artwork colors into the right side of Classic home. | **Off**; On | `classic_focus_gradient_enabled` | Classic View | Uses a color gradient sampled from the focused artwork. | Account (profile settings) |
| SET-LAYOUT-06 | Show Hero Section | Display hero carousel at top of home. | Off; **On** | `hero_section_enabled` | Grid or Classic | Shows the carousel above other Home content. | Account (profile settings) |
| SET-LAYOUT-07 | Hero Catalogs | Select one or more catalogs for hero content. | **No explicit selection**; select catalog names | `hero_catalog_keys` | Grid or Classic, hero on, at least one catalog | Restricts hero content to the selected catalogs. | Account (profile settings) |

**Code.** `LayoutSettingsScreen.kt` (`LayoutSettingsContent`, `LayoutSectionContent`); `LayoutSettingsModel.kt` (`visibleLayoutSections`); `LayoutHomeSettings.kt` (`LayoutHomeLayoutSection`, `LayoutCard`); `LayoutSettingsViewModel.kt`; `LayoutPreferenceDataStore.kt`; `ui/screens/home/HomeScreen.kt`, `HomeViewModel.kt`.

## Home Content — Control what appears on home and search.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-08 | Show Poster Labels | Show the title and year under posters in Home rows. | **Off**; On | `modern_poster_labels_enabled` | Modern | Adds a title and year under posters in Home rows. | Account (profile settings) |
| SET-LAYOUT-09 | Show Poster Labels | Show titles under posters in rows, grid, and see-all. | Off; **On** | `poster_labels_enabled` | Classic or Grid | Adds titles to posters in those views. | Account (profile settings) |
| SET-LAYOUT-10 | Show Addon Name | Show source name under catalog titles. | Off; **On** | `catalog_addon_name_enabled` | Classic or Grid | Labels catalog sections with their source name. | Account (profile settings) |
| SET-LAYOUT-11 | Show Catalog Type | Show type suffix next to catalog name (Movie/Series). | Off; **On** | `catalog_type_suffix_enabled` | Always | Appends the content type to eligible catalog titles. | Account (profile settings) |
| SET-LAYOUT-12 | Hide Unreleased Content | Hide movies and shows that haven't been released yet. | **Off**; On | `hide_unreleased_content` | Always | Filters unreleased titles from browse content. | Account (profile settings) |
| SET-LAYOUT-13 | Overall Ratings | Standard and TMDB ratings are shown. / Standard and TMDB ratings are Hidden. MDBList provider settings take priority on detail pages. | Off; **On** | `home_imdb_ratings_visibility` | Always | Shows or hides standard and TMDB ratings; MDBList provider selection can override on Details. | Account (profile settings) |
| SET-LAYOUT-14 | Auto-scroll Descriptions | Slowly scroll long descriptions on the Home screen instead of cutting them off. | **Off**; On | `hero_description_auto_scroll_enabled` | Modern, hero on, or Classic with focused-poster expansion on | Scrolls descriptions that do not fit in the available height. | Account (profile settings) |

**Code.** `LayoutHomeSettings.kt` (`LayoutHomeContentSection`); `LayoutPreferenceDataStore.kt`; `ui/screens/home/HomeScreen.kt`; `ui/screens/detail/DetailScreen.kt`; `settings/sharing/SharingCatalog.kt`.

## Sidebar & Navigation — Sidebar style and where Discover appears.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-15 | Modern Sidebar | Enable floating sidebar navigation. | **Off**; On | `modern_sidebar_enabled` (old fallback `glass_sidepanel_enabled`) | Always | Switches from the regular sidebar to the floating design. | Account (profile settings) |
| SET-LAYOUT-16 | Modern Sidebar Blur | Choose how the modern sidebar looks over the page. | **None when blur is off**; Dark glass; Light glass | `modern_sidebar_blur_enabled`, `modern_sidebar_glass` | Modern Sidebar on, Android 12 or newer | Chooses a solid sidebar or a blurred overlay; legacy enabled blur without a strength uses Dark glass. | Account (profile settings) |
| SET-LAYOUT-17 | Hide Floating Pill | Hide the floating navigation indicator on the home screen. | **Off**; On | `sidebar_collapsed_by_default` | Modern Sidebar on | Hides the idle floating navigation hint. | Account (profile settings) |
| SET-LAYOUT-18 | Collapse Sidebar | Hide sidebar by default; show when focused. | **Off**; On | `sidebar_collapsed_by_default` | Modern Sidebar off | Collapses the regular sidebar until it takes focus. | Account (profile settings) |

The 460 dp “Modern Sidebar Blur” picker descriptions in order are “Solid sidebar without blur.”, “Blur the page behind the sidebar and darken it.” and “Brighter glass that shows more of the page.” Discover location and Calendar visibility are not rendered here; they are in Menu & Features.

**Code.** `LayoutHomeSettings.kt` (`LayoutSidebarSection`); `SidebarGlassRow.kt` (`SidebarGlassRow`); `LayoutPreferenceDataStore.kt`; main navigation sidebar renderer.

## Continue Watching — Settings for the Continue Watching section.

**Screenshot.** `tv-settings-layout-continue-watching.jpg`, `tv-settings-layout-cw-action.jpg`, `tv-settings-layout-cw-sort.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-19 | Show Continue Watching | Show the Continue Watching row on the home screen. | Off; **On** | `continue_watching_enabled` | Always | Shows or hides the Home row. | Account (profile settings) |
| SET-LAYOUT-20 | Card | — | **Card** | `continue_watching_card_style` | Continue Watching on | Uses the standard card design. | Account (profile settings) |
| SET-LAYOUT-21 | Wide | — | Wide | `continue_watching_card_style` | Continue Watching on | Uses wider cards. | Account (profile settings) |
| SET-LAYOUT-22 | Poster | — | Poster | `continue_watching_card_style` | Continue Watching on | Uses poster art instead of episode thumbnail cards. | Account (profile settings) |
| SET-LAYOUT-23 | Use Episode Thumbnails in Continue Watching | Use episode thumbnails as default image. When disabled, uses backdrop. | Off; **On** | `use_episode_thumbnails_in_cw` | Continue Watching on; Card or Wide | Uses the episode image instead of the series backdrop. | Account (profile settings) |
| SET-LAYOUT-24 | Use Episode Thumbnails in Calendar | Poster cards do not show episode thumbnails, so this applies only to the episode calendar. When disabled, uses backdrop. | Off; **On** | `use_episode_thumbnails_in_cw` | Continue Watching on; Poster | Applies that same artwork choice to Calendar, not poster cards. | Account (profile settings) |
| SET-LAYOUT-25 | Blur Unwatched in Continue Watching | Blur unwatched episode thumbnails in Continue Watching to avoid spoilers. | **Off**; On | `blur_continue_watching_next_up` | Thumbnails on; Card or Wide | Obscures unwatched episode thumbnails. | Account (profile settings) |
| SET-LAYOUT-26 | Blur Unwatched in Calendar | Poster cards do not show episode thumbnails, so this applies only to the episode calendar. | **Off**; On | `blur_continue_watching_next_up` | Thumbnails on; Poster | Obscures unwatched episode images in Calendar. | Account (profile settings) |
| SET-LAYOUT-27 | Up Next From Furthest Episode | Show next episode based on the furthest watched episode. Disable for rewatches to use the most recently watched episode instead. | Off; **On** | `next_up_from_furthest_episode` | Continue Watching on | Chooses the furthest watched episode or the most recently watched episode as the next-up starting point. | Account (profile settings) |
| SET-LAYOUT-28 | Show Unaired Next Up Episodes | Include upcoming episodes in Continue Watching before they air. | Off; **On** | `show_unaired_next_up` | Continue Watching on | Lets future episodes appear before airing. | Account (profile settings) |
| SET-LAYOUT-29 | Show Premieres in Continue Watching | Show the first episode of new series from your library in Continue Watching. | Off; **On** | `show_premieres_in_cw` | Continue Watching on | Includes qualifying library premieres even before watching. | Account (profile settings) |
| SET-LAYOUT-30 | On Select | What opens when you select a Continue Watching item | Opens choice dialog | `continue_watching_click_action` | Continue Watching on | Chooses the route on OK: stream, Details, or Details only for unaired episodes. | Account (profile settings) |
| SET-LAYOUT-89 | Open Stream | Pick a source or resume playback | **Open Stream** | `continue_watching_click_action` | On Select dialog | Opens source selection or resumes playback. | Account (profile settings) |
| SET-LAYOUT-90 | Open Details | Open the details page of the title | Open Details | `continue_watching_click_action` | On Select dialog | Opens the selected title's details. | Account (profile settings) |
| SET-LAYOUT-91 | Details for Upcoming Only | Open details for episodes that have not aired yet, the stream for the rest | Details for Upcoming Only | `continue_watching_click_action` | On Select dialog | Uses Details for unaired items and stream or resume for the rest. | Account (profile settings) |
| SET-LAYOUT-31 | Sort Order | How Continue Watching items are arranged | Opens choice dialog | `continue_watching_sort_mode` | Continue Watching on | Sorts by recency or separates released items from unaired items. | Account (profile settings) |
| SET-LAYOUT-92 | Default | Sort all items by recency | **Default** | `continue_watching_sort_mode` | Sort Order dialog | Orders all items by recency. | Account (profile settings) |
| SET-LAYOUT-93 | Streaming Style | Released items first, upcoming at the end | Streaming Style | `continue_watching_sort_mode` | Sort Order dialog | Keeps upcoming items at the end of the row. | Account (profile settings) |
| SET-LAYOUT-94 | Separate Upcoming Row | Move unaired episodes to a separate Upcoming row | Separate Upcoming Row | `continue_watching_sort_mode` | Sort Order dialog | Moves unaired items into an Upcoming row. | Account (profile settings) |

The 420 dp “On Select” picker descriptions are “Pick a source or resume playback”, “Open the details page of the title”, and “Open details for episodes that have not aired yet, the stream for the rest”. The 420 dp “Sort Order” picker descriptions are “Sort all items by recency”, “Released items first, upcoming at the end”, and “Move unaired episodes to a separate Upcoming row”. Both lists are at most 320 dp high.

**Code.** `LayoutCardSettings.kt` (`LayoutContinueWatchingSection`, `CwStyleCard`, `ContinueWatchingClickActionDialog`, `ContinueWatchingSortModeDialog`); `LayoutPreferenceDataStore.kt`; `ui/screens/home/HomeViewModel.kt` and Home Continue Watching rendering.

## Focused Poster — Advanced behavior for focused poster cards.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-32 | Expand Focused Poster to Backdrop | Expand focused poster after idle delay. | Off; **On** | `focused_poster_backdrop_expand_enabled` | Classic or Modern without Landscape Poster Mode | Replaces the focused poster with a wider backdrop after the delay. | Account (profile settings) |
| SET-LAYOUT-33 | Backdrop Expand Delay | How long to wait before expanding focused cards. | 0–10 seconds, step 1 second; **3 seconds** | `focused_poster_backdrop_expand_delay_seconds` | Expansion on, not Modern landscape or Grid | Sets the idle delay before a focused poster expands. | Account (profile settings) |
| SET-LAYOUT-34 | Autoplay Trailer | Play trailer preview for focused content when available. | **Off**; On | `focused_poster_backdrop_trailer_enabled` | Modern with in-app trailers available and expansion on or Landscape Poster Mode on | Automatically plays a trailer for focused content. | Account (profile settings) |
| SET-LAYOUT-35 | Autoplay Trailer in Expanded Card | Play trailer inside expanded backdrop when available. | **Off**; On | `focused_poster_backdrop_trailer_enabled` | Classic with in-app trailers available and expansion on | Plays preview video in the expanded backdrop. | Account (profile settings) |
| SET-LAYOUT-36 | Play Trailer Muted | Mute trailer audio during autoplay preview. / Mute trailer audio in expanded cards. | Off; **On** | `focused_poster_backdrop_trailer_muted` | Focused trailer autoplay on | Silences the automatic preview; subtitle varies between Modern and Classic. | Account (profile settings) |
| SET-LAYOUT-37 | Continue Trailer in Details | Keep the trailer playing when you open the details page. | **Off**; On | `focused_poster_trailer_continue_in_details` | Focused trailer autoplay on | Carries the playing trailer into Details. | Account (profile settings) |
| SET-LAYOUT-38 | Modern Trailer Playback Location | Choose where trailer preview plays in Modern Home. | Expanded Card; **Hero Media**; Hero Media (No Expand) | `focused_poster_backdrop_trailer_playback_target` | Modern and focused trailer autoplay on | Changes whether preview video plays in the card or hero and whether the card expands. | Account (profile settings) |

The group is omitted in Grid and in Modern landscape if in-app trailer playback is unavailable. Without YouTube trailer support, both autoplay descriptions append “Requires a meta addon that returns direct trailer streams, YouTube trailers are not supported in this version.”

**Code.** `LayoutCardSettings.kt` (`focusedPosterHasOptions`, `LayoutFocusedPosterSection`, `ModernTrailerPlaybackTargetRow`); `LayoutSettingsViewModel.kt`; `LayoutPreferenceDataStore.kt`; Modern and Classic Home focused-poster renderers.

## Poster Card — Tune card width and corner radius.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-39 | Width | — | Compact 104 dp; Dense 112 dp; Standard 120 dp; **Balanced 126 dp**; Comfort 134 dp; Large 140 dp | `poster_card_width_dp` | Always | Sets the poster card scale. | Account (profile settings) |
| SET-LAYOUT-40 | Corner Radius | — | Sharp 0 dp; Subtle 4 dp; Classic 8 dp; **Rounded 12 dp**; Pill 16 dp | `poster_card_corner_radius_dp` | Always | Changes rounding on poster corners. | Account (profile settings) |
| SET-LAYOUT-41 | Landscape Poster Mode | Use landscape cards everywhere. | **Off**; On | `modern_landscape_posters_enabled` | Always | Makes supported poster cards landscape. | Account (profile settings) |
| SET-LAYOUT-42 | Always Backdrop with Logo for Landscape Posters | Ignore landscape poster from addon and use backdrop with clearlogo overlay instead. | **Off**; On | `always_show_landscape_clearlogo` | Always | Uses backdrop and title logo rather than addon landscape art. | Account (profile settings) |
| SET-LAYOUT-43 | Show "In Library" Badge | Mark posters of titles in your library with a bookmark badge. | Off; **On** | `show_library_badge` | Always | Marks library titles on their posters. | Account (profile settings) |
| SET-LAYOUT-44 | Reset to Default | — | Reset | Poster width, height and radius | Always | Restores 126 dp width, 189 dp height and 12 dp radius. | Account (profile settings) |

**Code.** `LayoutCardSettings.kt` (`LayoutPosterCardSection`); `LayoutSettingsViewModel.kt`; `LayoutPreferenceDataStore.kt`; Home and shared poster card rendering.

## Card Depth Effect — Edge light and sheen on image cards.

**Screenshot.** `tv-settings-layout-depth.jpg`, `tv-settings-layout-depth-fine-tune.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-45 | Enable depth effect | Adds a lit top edge and a soft sheen to image cards for a subtle sense of depth. | **Off**; On | `card_depth_enabled` | Always | Enables image edge lighting and top sheen. | Account (profile settings) |
| SET-LAYOUT-46 | Edge glow | — | **Subtle 28%**; Balanced 42%; Bold 56% | `card_depth_edge_strength` | Effect on | Changes the strength of the lit edge. | Account (profile settings) |
| SET-LAYOUT-47 | Top sheen | — | Off 0%; **Soft 10%**; Bright 16% | `card_depth_sheen_strength` | Effect on | Changes the strength of the gloss. | Account (profile settings) |
| SET-LAYOUT-48 | Edge coverage | — | **Top only 0%**; Half 50%; Full outline 100% | `card_depth_edge_coverage` | Effect on | Extends the highlight from the top towards a full outline. | Account (profile settings) |
| SET-LAYOUT-49 | Fine-tune | Use left and right on your remote to adjust each value. | Open | — | Effect on | Opens a dialog with a live poster sample and three sliders. | — |
| SET-LAYOUT-50 | Edge glow | — | 0–70%, step 1 percentage point; **28%** | `card_depth_edge_strength` | Fine-tune Depth | Adjusts edge light continuously. | Account (profile settings) |
| SET-LAYOUT-51 | Sheen | — | 0–25%, step 1 percentage point; **10%** | `card_depth_sheen_strength` | Fine-tune Depth | Adjusts top sheen continuously. | Account (profile settings) |
| SET-LAYOUT-52 | Edge coverage | — | 0–100%, step 1 percentage point; **0%** | `card_depth_edge_coverage` | Fine-tune Depth | Adjusts how much of the edge is lit. | Account (profile settings) |
| SET-LAYOUT-53 | Reset to Default | — | Reset | Three fine-tune keys | Fine-tune Depth | Sets the three amounts back to 28%, 10% and 0%. | Account (profile settings) |
| SET-LAYOUT-54 | Posters | — | Off; **On** | `card_depth_posters_enabled` | Effect on, under Apply to | Applies depth to posters. | Account (profile settings) |
| SET-LAYOUT-55 | Continue Watching | — | Off; **On** | `card_depth_continue_watching_enabled` | Effect on, under Apply to | Applies depth to Continue Watching cards. | Account (profile settings) |
| SET-LAYOUT-56 | Episode cards | — | Off; **On** | `card_depth_episode_cards_enabled` | Effect on, under Apply to | Applies depth to episode cards. | Account (profile settings) |
| SET-LAYOUT-57 | Cast | — | Off; **On** | `card_depth_cast_enabled` | Effect on, under Apply to | Applies depth to cast cards. | Account (profile settings) |
| SET-LAYOUT-58 | Trailers | — | Off; **On** | `card_depth_trailers_enabled` | Effect on, under Apply to | Applies depth to trailer cards. | Account (profile settings) |
| SET-LAYOUT-59 | Reset to Default | — | Reset | `card_depth_*` | Depth section | Restores effect off, default amounts and all surfaces selected. | Account (profile settings) |

“Fine-tune Depth” repeats the hint, is 680 dp wide and uses a 260 dp wide 2:3 art sample. Arrows adjust on the focused slider and values save immediately; Back closes without rolling edits back.

**Code.** `LayoutCardSettings.kt` (`LayoutCardDepthSection`, `CardDepthStyleControls`, `CardDepthFineTuneDialog`); `LayoutPreferenceDataStore.kt`; `domain/model/CardDepthStyle.kt`; `ui/components/CardDepthEffect.kt`.

## Custom Poster Source — Use artwork from an external poster service.

**Screenshot.** `tv-settings-layout-custom-poster.jpg`, `tv-settings-layout-custom-poster-qr.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-60 | Configure via Phone | ✓ Custom poster source active | **No URL**; poster URL pattern | `custom_poster_url_pattern` | Always; subtitle only when configured | Opens the QR overlay for adding or editing the URL pattern. | Account (profile settings) |
| SET-LAYOUT-61 | Clear | — | Clear | `custom_poster_url_pattern`, `custom_poster_enabled_screens` | A pattern exists | Removes the pattern and returns to normal posters. | Account (profile settings) |
| SET-LAYOUT-62 | Home | — | Off; **On** | `custom_poster_enabled_screens` | A pattern exists | Replaces Home posters. | Account (profile settings) |
| SET-LAYOUT-63 | Continue Watching | — | Off; **On** | `custom_poster_enabled_screens` | A pattern exists | Replaces Continue Watching posters. | Account (profile settings) |
| SET-LAYOUT-64 | Collections | — | Off; **On** | `custom_poster_enabled_screens` | A pattern exists | Replaces collection posters. | Account (profile settings) |
| SET-LAYOUT-65 | Library | — | Off; **On** | `custom_poster_enabled_screens` | A pattern exists | Replaces library posters. | Account (profile settings) |
| SET-LAYOUT-66 | Search | — | Off; **On** | `custom_poster_enabled_screens` | A pattern exists | Replaces search-result posters. | Account (profile settings) |
| SET-LAYOUT-67 | Details Screen | — | Off; **On** | `custom_poster_enabled_screens` | A pattern exists | Replaces cover art on Details. | Account (profile settings) |
| SET-LAYOUT-68 | TV Recommendations | — | Off; **On** | `custom_poster_enabled_screens` | A pattern exists | Replaces posters in Android TV recommendations. | Account (profile settings) |

“Provide a poster URL pattern from an external service. If a placeholder has no value for a given title, the original poster is used instead.” A configured pattern is displayed above its action. The 168 dp QR overlay says “Scan the QR code with your phone to paste a poster URL pattern”. Closing stops the phone entry session and restores focus to Configure via Phone.

**Code.** `LayoutCardSettings.kt` (`LayoutCustomPosterSection`); `LayoutSettingsScreen.kt` (QR overlay); `LayoutSettingsViewModel.kt`; `LayoutPreferenceDataStore.kt`; `core/poster/CustomPosterOverlay.kt` (`withCustomPosterUrl`), `CustomPosterScreen.kt`.

## Detail Page — Settings for the detail and episode screens.

**Screenshot.** `tv-settings-layout-detail.jpg`, `tv-settings-layout-episode-overlay.jpg`, `tv-settings-layout-episode-ratings.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-69 | Episode Options Overlay | Choose the appearance shown when holding an episode. | **Blur**; Artwork; None | `episode_options_overlay_style` | Episodes group | Sets blurred art, full artwork, or gradient only behind held-episode actions. | Account (profile settings) |
| SET-LAYOUT-70 | Shuffle | Shuffle episodes from any series. Turning this off pauses shuffle. | **Off**; On | `random_episode_enabled` | Episodes group | Enables the series shuffle action. | Account (profile settings) |
| SET-LAYOUT-71 | Season Posters | Show seasons as posters instead of text tabs when available. | **Off**; On | `detail_season_posters_enabled` | Episodes group | Shows available season poster art in place of text-only season tabs. | Account (profile settings) |
| SET-LAYOUT-72 | Blur Unwatched Episodes | Blur episode thumbnails until watched to avoid spoilers. | **Off**; On | `blur_unwatched_episodes` | Episodes group | Blurs thumbnails for episodes not marked watched. | Account (profile settings) |
| SET-LAYOUT-73 | Episode Ratings | Choose which episode ratings are visible. | Open picker | `detail_imdb_ratings_visibility` | Episodes group | Shows all episode ratings, hides all episode ratings, or hides only unseen episode ratings. | Account (profile settings) |
| SET-LAYOUT-104 | Show | — | **Show** | `detail_imdb_ratings_visibility` | Episode Ratings picker; first option | Shows all episode scores. | Account (profile settings) |
| SET-LAYOUT-105 | Hide | — | Hide | `detail_imdb_ratings_visibility` | Episode Ratings picker; second option | Hides all episode scores. | Account (profile settings) |
| SET-LAYOUT-106 | Hide Unwatched | — | Hide Unwatched | `detail_imdb_ratings_visibility` | Episode Ratings picker; third option | Hides only unwatched episode scores. | Account (profile settings) |
| SET-LAYOUT-74 | Auto-play Trailers | Automatically play trailers on detail and post-play screens | Off; **On** | Profile `trailer_settings/trailer_enabled` | Trailers group; in-app playback enabled in the build | Automatically starts available trailer streams. | Account (profile settings) |
| SET-LAYOUT-75 | Play in Background | Play the trailer in place of the backdrop while the page stays visible. | **Off**; On | Profile `trailer_settings/trailer_play_in_background` | Trailer autoplay on | Runs the trailer behind Details rather than covering it. | Account (profile settings) |
| SET-LAYOUT-76 | Pause When Scrolling | Pause the trailer when you scroll down and resume it when you return to the top. | Off; **On** | Profile `trailer_settings/trailer_pause_on_scroll` | Trailer autoplay and background playback on | Suspends the background trailer below the top of Details. | Account (profile settings) |
| SET-LAYOUT-77 | Trailer Delay | — | 3–15 seconds, step 1 second; **7 seconds** | Profile `trailer_settings/trailer_delay_seconds` | Trailer autoplay on | Defers the initial autoplay. | Account (profile settings) |
| SET-LAYOUT-78 | 4K Trailers | Play trailers above 1080p when available. Uses much more memory; off by default on devices with 2 GB of RAM or less. | Off; On; **Off at 2 GB or less, On otherwise** | Profile `trailer_settings/trailer_allow_4k` | YouTube trailer playback enabled in the build | Allows trailer formats above 1080p. | This device only (excluded from account sync) |
| SET-LAYOUT-79 | Trailer Subtitles | Show captions on trailers in your preferred subtitle language, when available. | **Off**; On | Profile `trailer_settings/trailer_subtitles_enabled` | YouTube trailer playback enabled in the build | Enables available trailer captions. | Account (profile settings) |
| SET-LAYOUT-80 | Show Trailer Button | Show trailer button on detail page (only when trailer is available). | Off; **On** | `detail_page_trailer_button_enabled` | Trailers group | Shows the manual play-trailer button when a trailer exists. | Account (profile settings) |
| SET-LAYOUT-81 | Prefer meta from external addon | Use metadata from external addon instead of catalog addon. | Off; **On** | `prefer_external_meta_addon_detail` | Metadata group | Prefers external details metadata over the originating catalog addon’s record. | Account (profile settings) |
| SET-LAYOUT-82 | Show full release date | For movies, show full release date instead of year only. | Off; **On** | `show_full_release_date` | Metadata group | Shows day and month along with year on movie Details when available. | Account (profile settings) |

The 460 dp “Episode Options Overlay” dialog descriptions are “Use the full-screen layout with blurred episode artwork.”, “Use the full-screen layout with episode artwork.”, and “Use the full-screen gradient without episode artwork.” The 420 dp “Episode Ratings” picker repeats its description. Without YouTube playback, Auto-play Trailers appends “Requires a meta addon that returns direct trailer streams, YouTube trailers are not supported in this version.”

**Code.** `LayoutDetailSettings.kt` (`LayoutDetailPageSection`, `EpisodeOptionsOverlayStyleDialog`, `EpisodeRatingsDialog`); `LayoutPreferenceDataStore.kt`, `TrailerSettingsDataStore.kt`; `ui/screens/detail/DetailScreen.kt` and `DetailViewModel.kt`.

## Streams — Display settings for stream results and player source panels.

**Screenshot.** `tv-settings-layout-streams.jpg`, `tv-settings-layout-badge-position.jpg`, `tv-settings-layout-badge-qr.jpg`, `tv-settings-layout-player-badges.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-LAYOUT-83 | Size badges | Show file size badges in stream results and player source panels. | Off; **On** | Profile `stream_badge_settings/show_file_size_badges` | Fusion Style | Shows the size badge when the result has a known file size. | Account (profile settings) |
| SET-LAYOUT-84 | Badge position | — | Open picker | Profile `stream_badge_settings/stream_badge_placement` | Fusion Style | Places the Fusion and size badges above or below the stream card content. | Account (profile settings) |
| SET-LAYOUT-100 | Bottom | — | **Bottom** | Profile `stream_badge_settings/stream_badge_placement` | Badge position; first option | Puts badges below the stream card content. | Account (profile settings) |
| SET-LAYOUT-101 | Top | — | Top | Profile `stream_badge_settings/stream_badge_placement` | Badge position; second option | Puts badges above the stream card content. | Account (profile settings) |
| SET-LAYOUT-85 | Fusion badge URLs | — | **No imports**; up to three JSON URL imports | Profile `stream_badge_settings/stream_badge_rules` | Fusion Style | Opens phone-based management of badge rules used for streams. | Account (profile settings) |
| SET-LAYOUT-95 | Fusion badge JSON URL | — | Text, **blank** on open | Phone browser draft | Companion page opened from the QR code | Enters the source URL without changing saved rules. | — |
| SET-LAYOUT-96 | Import | — | Import | Profile `stream_badge_settings/stream_badge_rules` | Companion page opened from the QR code | Adds or updates the URL and selects the resulting pack. | Account (profile settings) |
| SET-LAYOUT-97 | Select | Inactive | Select | Profile `stream_badge_settings/stream_badge_rules` | Inactive source when at least two are imported | Uses that pack for stream badges. | Account (profile settings) |
| SET-LAYOUT-98 | Preview | Fusion badge preview | Open | Companion page state | An import exists | Shows grouped examples and the number of badges in the selected pack. | — |
| SET-LAYOUT-99 | Delete | — | Delete | Profile `stream_badge_settings/stream_badge_rules` | An import exists | Removes that source from the saved list and clears its preview. | Account (profile settings) |
| SET-LAYOUT-86 | Show in player | Show badges for the video and audio that is playing under the player title. Needs a badge pack that matches plain text, like 2160p or Atmos. | **Off**; On | Profile `stream_badge_settings/show_badges_in_player` | Fusion Style | Displays matched badges for the active tracks below the player title. | Account (profile settings) |
| SET-LAYOUT-87 | Player badges | — | Open picker | Profile `stream_badge_settings/player_badge_source` | Show in player on and a pack imported | Selects a specific pack for player badges or uses the stream rules. | Account (profile settings) |
| SET-LAYOUT-102 | Same as stream badges | — | **Same as stream badges** | Profile `stream_badge_settings/player_badge_source`, empty | Player badges; first option | Follows the active stream badge pack. | Account (profile settings) |
| SET-LAYOUT-103 | [Imported source URL] | — | Select source | Profile `stream_badge_settings/player_badge_source` | Player badges; one after the default per normalized import | Uses a separate pack for the player. | Account (profile settings) |
| SET-LAYOUT-88 | Addon logo | Show addon logo and name next to stream sources. | Off; **On** | Profile `stream_badge_settings/show_addon_logo` | Display | Shows the source addon icon and name on streams. | Account (profile settings) |

“Badge position” says “Select where stream badges appear on stream cards.” “Player badges” says “Choose the badge pack the player uses.” The import row summarizes current imports; the 168 dp QR overlay says “Scan this QR code on your phone to manage Fusion badge URLs.” Closing it stops the management session and returns focus to Fusion badge URLs. Import URLs can be updated and removed separately. A previously chosen player URL missing from the current list falls back to Same as stream badges.

**Code.** `LayoutDetailSettings.kt` (`LayoutStreamsSection`, `StreamBadgePositionDialog`, `PlayerBadgesDialog`); `LayoutSettingsScreen.kt` (badge QR overlay); `LayoutSettingsViewModel.kt`; `StreamBadgeSettingsDataStore.kt`; `core/streams/StreamBadgeSettings.kt`, `StreamBadgeRules.kt`; `StreamBadgeWebPage.kt` and `StreamBadgeConfigServer.kt` (QR companion and source actions); stream lists and player badge rendering.

## Still to check

- SET-LAYOUT-33–40, SET-LAYOUT-46–48 — Split remaining timing or placement choices and dimension/depth presets into rows; verify picker focus upon return.
- SET-LAYOUT-60–68 — Check each custom-poster setup, clearing and no-source state against the TV and its companion page.
- SET-LAYOUT-69 — Split the Blur, Artwork and None choices, with exact descriptions.
- SET-LAYOUT-95–99 — Verify and list the TV badge companion's exact request failures and status messages.
