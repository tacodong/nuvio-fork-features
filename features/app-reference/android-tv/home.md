# Home, Search and Library — Android TV reference

Source `e048e94c7`; files are under `app/src/main/java/com/nuvio/tv/ui/screens/` unless indicated. Catalog means a list supplied by an add-on or another media source; a collection is an editable set of folders, not a movie franchise. Sizes are dp; text sizes are sp. The separate Live TV guide has its own [Search and menus](../../modern-interface/live-tv.md#search).

### HOME-01 Home: Classic, Grid and Modern

**What it's for.** Browses available titles, folders and recent viewing; the three layouts share the same content state.
**Opens from.** `home`, the Home menu entry or startup when chosen. Back first returns to the first card of the row, then opens the side menu; in Grid, the first step applies only to Continue Watching and Upcoming. Returning from a title restores its row/item when still present.
**Screenshot.** `tv-home-modern.jpg`, `tv-home-classic.jpg`, `tv-home-grid.jpg`
**Layout.** Classic has an optional 400-high hero minus top inset and horizontal rows; normal catalog posters scale 1.35×, secondary-row posters 1.2×, row-heading focus inset 85, immersive fade travel 180. Grid has a full-width hero at the same height, sticky catalog headers and adaptive columns. Modern reserves the lower portion for rails; row margin 52; background extends to `min(screenHeight, screenHeight − rowsViewportHeight + rowTitleHeight + 14)`; top art sits behind the upper copy. The row fade distance is 160. Modern's wide cards are 0.4 of the layout's card-sizing reference height.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-01a | Hero | Focused art, title/logo and metadata | Changes background/metadata as focus changes | Layout and hero settings allow it |
| HOME-01b | Continue Watching | In-progress and next episodes | Opens playback or episode detail per entry | Continue Watching enabled and the assembled in-progress/next-up list is nonempty |
| HOME-01c | Collection row | Folder cover/title | Opens selected folder | Collection with folders enabled for Home |
| HOME-01d | Catalog row | Source title and poster tiles | Opens title details | Catalog enabled and populated |
| HOME-01e | See All | Catalog end card | Opens complete catalog | Classic: provider has another page or the row has at least 15 items. Grid: populated non-placeholder row with more items than its display slots or another page; reserve one slot for the shortcut. Modern catalogs page in place within four items of the end when more exists, no load is active, and this item total has not already triggered a request |
| HOME-01f | Live TV row | Channel cards | Opens a live channel | Live TV Home row enabled; Modern can conceal it till focused |
| HOME-01g | NuTube row | Video cards | Opens video | NuTube Home row enabled and populated |
| HOME-01h | Library TV premieres | Aired or upcoming premieres | Opens details | Continue Watching and Show Premieres on; parseable air date up to 7 days ago, or within 7 days ahead with unaired next-up on. Excludes dismissed season-1 premiere key and candidates already shown by matching IDs or compatible normalized title |
| HOME-01i | Retry | “Retry” | Retriggers Home loading | Non-special error with no catalog rows |

**States.** Layout preferences not ready or initial load with no content: no body yet; shared splash can own loader. Initial Home waits for the stable gate and, in Modern, ready presentation. With no catalog/Continue Watching/hero/collection data, the video-only row can appear first if Continue Watching is on and video history exists; it gains initial focus. Otherwise after gate release: special no-add-on error and no catalog rows → “No addons installed. Add one to get started.”, focusable text without button; special no-catalog-add-on error and no rows, collection or hero → “No catalog addons installed. Install a catalog addon to see content.”, no embedded add-on link. Other error with no catalog rows → returned error translated by the shared error presenter and “Retry”. No error, no content and load complete → “No home catalogs available”, no button. Existing catalog rows are not replaced by these error screens.
**Remote.** No-add-on focus target keeps directional escape to the shell possible; Retry is the only focusable button in its error body and OK reloads. Up/Down move rows; Left/Right move within a row; OK opens card or See All; hold OK opens options. In Grid, direction uses the adaptive grid and headings stay associated with the active section. Focus, not mouse hover, selects the hero. Back goes to the first card of the row (see Opens from), then to the side menu.
**Rules.** Modern rail prefetch is debounced 240 ms; hero update normal settle 450 ms, 400 ms during rapid focus movement; sustained rapid horizontal movement avoids unnecessary changes. Focused art expansion waits the configured seconds, minimum 150 ms. Home catalog refresh age is 15 minutes; max three concurrent catalog loads. Installed add-ons, configured catalog order/disable/title, custom collections and fork rows combine before display. Add-on metadata can be enriched after focus; two prefetch delays are 220 ms for focus and 120 ms for adjacent.
**Settings that change it.** Home Layout Modern/Grid/Classic; Follow Add-ons Order, catalog disabled/order/custom title preferences; hero, featured art/preview, row artwork and Live TV/NuTube settings.
**Code.** `home/HomeScreen.kt` (`HomeScreen`, `ClassicHomeRoute`, `GridHomeRoute`, `ModernHomeRoute`), `ClassicHomeContent.kt`, `GridHomeContent.kt`, `ModernHomeContent.kt`, `ModernHomeRowsList.kt`, `HomeViewModel.kt`, `HomeLibraryPremieres.kt`; `../components/ErrorState.kt` and `../../livetv/home/HomeWithoutAddons.kt` (empty/retry body).

**Code (additional).** `ui/components/CatalogRowSection.kt` (`CatalogRowSection`), `HomeViewModelCatalogPipeline.kt` (Grid See All), `ModernHomeRows.kt` (near-end paging) and `HomeLibraryPremieres.kt` (`libraryPremiereCards`, `applyLibraryPremieres`).

### HOME-02 Continue Watching and options

**What it's for.** Resumes progress, starts a next episode, and manages a Home entry without entering Details.
**Opens from.** Home Continue Watching rail. Back closes actions and goes back to the card; returning from playback reselects the entry where available.
**Screenshot.** `tv-home-continue.jpg`, `tv-home-continue-options.jpg`
**Layout.** Rail card style comes from the Home layout; Modern title break 14, side margin 52, and artwork can be blurred for an unwatched episode. The options dialog is centered over Home.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-02a | Resume tile | Series/movie art, episode/progress metadata | Resumes current video | Saved progress |
| HOME-02b | Next-up tile | Episode code and airing/premiere badge when available | Opens eligible next video/episode | A next episode was resolved |
| HOME-02c | Details | “Go to details” | Opens parent movie/show details | Always in dialog; first focus |
| HOME-02f | Movie download | “Download movie” | Closes options and opens movie download selection | Download callback for a non-series item |
| HOME-02g | Episode download | “Download episode” | Closes options and opens download selection for this episode | Download callback for a series item |
| HOME-02h | Snooze | “Not today (back on Home tomorrow)” | Snoozes this Calendar release alert and dismisses menu | Calendar next-up release alert |
| HOME-02i | Manual selection | “Play manually” | Opens Sources for manual selection | Playback enabled on the selected item and effective automatic selection on: reuse last link; both prefer and reuse binge group; first source; quality rank; or a compilable case-insensitive regex containing a letter/digit |
| HOME-02j | Restart | “Start from beginning” | Opens the playback route without the resume position | In-progress item, playback available |
| HOME-02e | Watched | “Mark as watched” | Records watched state | `canMarkWatched()` allows this item |
| HOME-02d | Remove | “Remove” | Removes this entry from Continue Watching | Always in dialog |

**States.** No rail when there are no eligible items. The dialog is titled with the movie/show name, and its subtitle is “Choose what you want to do with this item.” Resume includes “{percent}% Watched”, “{hours}h {minutes}m left”, “{minutes}m left”, or “Almost Done” with under 1 minute remaining. Calendar badges include “Upcoming”, “Next Up”, “New Episode”, “New Season” and “Premiere”; dates can be “Airs Today”, “Airs Tomorrow” or “Airs {date}”. Refresh may replace a reconciled next episode rather than append a duplicate. Fork Live TV/On Demand history has separate removal rules from movie/add-on progress.
**Remote.** Left/Right move between tiles; Up/Down leave to the adjacent Home row. OK resumes or opens; hold OK opens actions and focuses Go to details. Inside options Up/Down follow table order, scrolling if the download action is present; OK invokes focused action, Back dismisses and returns to card. There are no separate colour or numeric shortcuts in this dialog.
**Rules.** Progress window 30 days; at most 300 recent progress items; at most 24 next-up lookups with four concurrent. Startup grace 1.5 s; Continue Watching enrichment grace 1 s.
**Settings that change it.** Continue Watching sort and unwatched-episode blur.
**Code.** `home/HomeViewModel.kt` (`loadContinueWatching`, `removeContinueWatching`, `markContinueWatchingWatched`), `ModernHomeContent.kt` (`ModernHomeContent`), `ContinueWatchingNextUpReconciliation.kt`, `ui/components/ContinueWatchingSection.kt` (`ContinueWatchingOptionsDialog`, `formatRemainingTime`); navigation `NuvioNavHost.kt` (`createContinueWatchingRoute`).

### HOME-03 Home title options, list picker and tracking removal

**What it's for.** Acts on a catalog/title card without first navigating into it.
**Opens from.** Hold OK on an eligible poster; Back closes the foremost dialog and restores the card.
**Screenshot.** `tv-home-title-options.jpg`, `tv-home-list-picker.jpg`, `tv-home-list-remove.jpg`
**Layout.** Centred `NuvioDialog`: title is content name, subtitle “Title actions”, stack of full-width actions. First action gets focus. A list picker or removal confirmation replaces/overlays this step.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-03a | Details | “Go to details” | Opens selected title | Always |
| HOME-03b | Remove from Home | “Remove from Home” | Hides fork content in Home | Removable Home item |
| HOME-03c | Remove from Continue Watching | “Remove from Continue Watching” | Removes saved resume entry | Removable resume item |
| HOME-03d | Movie download | “Download movie” | Opens download-source selection | Movie with download callback |
| HOME-03e | Episode download | “Download episodes” | Opens episode choice | Series with download callback |
| HOME-03f | Add to Library | “Add to library” | Saves title | Not saved; disabled during update |
| HOME-03g | Remove from Library | “Remove from library” | Removes library save | Saved; disabled during update |
| HOME-03h | Manage Lists | “Manage Lists” | Opens list picker for current title | Poster dialog |
| HOME-03i | Mark Watched | “Mark as watched” | Records watched | Unwatched; disabled while pending |
| HOME-03j | Mark Unwatched | “Mark as unwatched” | Clears watched status | Watched; disabled while pending |
| HOME-03m | Source | Provider/group name | Sets which tracking provider's lists are shown on focus; OK enters its list | More than one provider group |
| HOME-03k | List item | List name and membership selection | Toggles selection locally before Save | List picker, disabled while pending |
| HOME-03n | Save | “Save” / “Saving…” | Commits checked membership changes, opening a confirmation first if removal has tracking side effects | List picker; disabled while pending |
| HOME-03l | Confirm tracking removal | “Remove anyway” | Commits saving with acknowledged tracking-history/rating removal | Removal confirmation; disabled while pending |
| HOME-03o | Cancel tracking removal | “Cancel” | Dismisses without committing destructive save | Removal confirmation |

**States.** Pending toggles cannot be repeated. List picker title is the content name; subtitle “Select which lists should include this title.” Returned error, when nonblank, remains in the picker. Tracking removal title “Remove from {providers}?”; subtitle “Removing ‘{title}’ from {providers} will also clear its {impact} there. This can’t be undone.” The quotation marks around the title are double curly quotes. Impact is “watched history”, “rating”, or “watched history and rating”. Confirmation width 560 dp. List picker width 820 dp for multiple provider groups with 240 dp source column, otherwise 500 dp; list height at most 300 dp.
**Remote.** Up/Down between poster actions; OK invokes the focused action, Back dismisses. Picker first focuses preferred provider (if present), otherwise first provider, or first list in single-source view; retries focus up to 10 frames. In split picker, Right/OK from provider enters its list and Left returns to selected provider. Down past last list enters Save; Up from Save goes to the list if it had focus, else selected provider. OK toggles a list or confirms focused button; Back leaves current layer without pressing Save/Remove anyway. No hover or mouse right-click is needed.
**Rules.** Title order is details, optional removal, optional download, library, lists, watched. Provider membership changes and tracking-impact confirmation are separate from deleting a named list. Do not save merely on focus, scrolling or selecting a checkbox.
**Settings that change it.** Download availability and active list/tracking provider.
**Code.** `home/HomeScreen.kt` (`HomeScreen`, `HomePosterOptionsDialog`), `HomeViewModel.kt` (`onEvent`), `ui/components/posteroptions/PosterListPickerDialog.kt` (`PosterListPickerDialog`, `ListOptions`), `ui/components/posteroptions/PosterOptionsDialog.kt` (`TrackingRemovalConfirmationDialog`).

### HOME-04 Search, keyboard and recent searches

**What it's for.** Finds titles, channels/programs or On Demand entries from the enabled sources.
**Opens from.** `search`, the side menu, or app Search from Live TV. Discover toggle switches mode when Discover is integrated; Back dismisses keyboard first, then returns to the root/menu or calling surface.
**Screenshot.** `tv-home-search.jpg`, `tv-home-search-results.jpg`, `tv-home-search-voice.jpg`
**Layout.** Header over a vertical list of sections. Recent/empty blocks use 52 side padding. Recents have 10 gaps, 36 remove targets and 18 remove icons. Microphone animation area 72. Discover input mode top inset 10; normal uses large theme spacing.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-04a | Search field | “Search movies & series” | Searches add-on catalogs; fork sections may also be enabled | Add-on catalog scope active |
| HOME-04b | Search field | “Search channels, shows & On Demand” | Searches live and On Demand | Both fork scopes; no catalog |
| HOME-04c | Search field | “Search channels & shows” | Searches live | Live only |
| HOME-04d | Search field | “Search On Demand” | Searches On Demand | On Demand only |
| HOME-04e | Clear search | Icon: “Clear search” | Empties query | Text entered |
| HOME-04f | Voice Search | Microphone: “Voice search”; listening level animation | Starts platform speech recognition | Voice button present |
| HOME-04g | Discover | Icon: “Open discover” | Enters Discover | Integrated Discover |
| HOME-04h | Suggestion | Ranked title string | Applies/submits suggestion | Eligible text, available results |
| HOME-04i | Recent search | Previous submitted query | Re-runs query | History present and initial view |
| HOME-04j | Remove recent search | “Remove {query} from recent searches” | Deletes this history entry | Each recent |
| HOME-04k | Clear history | “Clear history” | Clears all recent searches | History present |
| HOME-04l | Catalog results | One row per qualifying catalog | Opens title or complete result catalog | Catalog search match |
| HOME-04m | Live TV results | Matched channels and programmes | Channel plays; programme opens/tunes through live result | Live scope matches |
| HOME-04n | On Demand results | Matched On Demand entries | Opens/tunes selected item | On Demand scope matches |
| HOME-04o | Retry | “Retry” | Repeats the failed search request | Catalog search error |

**States.** “Start Searching” and “Enter at least 2 characters”; when Discover disabled “Discover is disabled. Enter at least 2 characters”. For live-only start “Type a channel name, number or show”; for On Demand “Type a movie or series name”. Empty: “No Results”, “No channels, shows or On Demand found”, “No channels or shows found”, or “Nothing found in On Demand”; hint “Try searching with different keywords”. Voice errors: “No speech detected. Try again.”, “Microphone permission is required for voice search.”, “Voice recognition failed. Try again.”, “Voice search is unavailable on this device.” Catalog loading draws skeleton rows; actual error text is shown when reported.
**Remote.** OK on field opens the keyboard, Enter or keypad Enter submits the trimmed query, and IME Done submits and hides keyboard. Down from field when results can take focus hides the keyboard, remembers this search, and targets the Modern fork result tabs when present, otherwise the first enabled result section. Up from the first row of a section goes to the previous section or field. Left/Right moves on a rail; OK opens, hold OK on catalog poster opens title actions. Back in a nonfirst result tile scrolls that rail to item 1 and focuses it; Back at its first item or in recents scrolls to top and requests the last input control (text or mic) while hiding the IME. Back from input then leaves Search. Ignore the Leanback IME's spurious clearing of an existing query within 500 ms of focusing or selecting the field. Keep cursor at end on external changes (voice, history or clear).
**Rules.** Query starts at two characters; suggestions debounce 150 ms, live search 350 ms. Up to eight suggestions and eight recent queries. Ignore stale generations when a new query starts; merge catalog rows in source order rather than reply order. Section order uses configured Catalog/Live TV/On Demand order and skips absent sections. Search failure prefers returned text, otherwise “Search failed”. Voice asks for microphone permission if needed; denial shows permission toast. Start cancels previous recognition, reset sound level after completion/failure, consume first final result after stripping bidi marks and trimming, ignore partials. Busy/client errors do not show a toast; no-match/speech-timeout use no-speech copy, other failures use generic failed copy. Search opened from the TV guide/On Demand inherits its backdrop; selecting a live channel can start playback behind results.
**Settings that change it.** Discover location and enablement, source enable/order in Search & Streams, speech language and microphone permission.
**Code.** `search/SearchScreen.kt` (`SearchScreen`, `SearchInputField`, `RecentSearchesSection`), `SearchViewModel.kt` (`onQueryChanged`, `rankedSuggestions`, `submitSearch`, `performSearch`, `loadMoreCatalogItems`).

### HOME-05 Discover and catalog grid

**What it's for.** Browses beyond the first Home/Search row, or finds a catalog by type/provider/genre before opening a title.
**Opens from.** Discover menu or Search toggle (`discover`); Home/Search See All (`catalog_see_all`). Back restores source row and its focus or returns to the menu.
**Screenshot.** `tv-home-discover.jpg`, `tv-home-catalog.jpg`
**Layout.** Discover controls above a result grid. See All is an adaptive poster grid of the selected catalog; stable focus key is API type plus ID. Keep the chosen poster shape for artwork.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-05a | Type | “Type”; selected localized media type | Selects a type and picks a valid catalog for it | Distinct types supplied by Discover-compatible catalogs |
| HOME-05b | Catalog | “Catalog”; current name or “Select” | Loads that catalog and resets Genre | Catalogs of selected type |
| HOME-05c | Genre | “Genre”; current localized genre, otherwise “Default” | Resets results and passes the selected genre | Discover; options come from the selected catalog |
| HOME-05f | No genre | “Default” | Clears the genre argument and reloads | First Genre dropdown option |
| HOME-05d | Title | Poster and display title | Opens Details with title ID, type and catalog base URL | A result exists |
| HOME-05e | More results | “Load more” | Reveals buffered results or requests another page | Hidden results or further catalog page |
| HOME-05g | Retry | “Retry” | Retries failed continuation and targets first new item on success | More-page request failed |

**States.** Discover header “Discover”; context is provider name, optional type, then selected genre if any, separated by “ • ”. Initial loading uses a centered spinner with 28 dp vertical padding. No catalog: “Select a catalog” / “Choose a discover catalog to browse”; empty result including a failed initial request: “No content found” / “Try a different genre or catalog”. More-page loading keeps existing results and changes the final action card to “Loading...” with no action. Discover off at standalone route: “Discover is disabled” / “Enable Discover in Layout settings”. See All heading is catalog name or “Catalog”; add-on caption “from {name}” when present. Empty See All: “No items available” / “Try a different catalog or check back later”.
**Remote.** Left/Right move across Type, Catalog and Genre; OK opens a picker and tries to focus the selected option after three frames, with retries when not ready. Up/Down inside the picker moves among options, OK selects and closes, Back dismisses. In result grid Left/Right move within row; Up/Down navigate rows and may return to filters. Back from Discover grid goes to Type before backing out of the screen. OK opens title and hold OK opens its poster menu. Load more or Retry targets the first added tile if results arrive. See All restores focus by `apiType:id` after returning; scroll to that tile before attempting focus, default to the first tile if no match.
**Rules.** Build options from catalogs that do not require a search argument. Initial catalog priority: saved catalog, currently selected catalog, first available; type defaults to movie if none, and genre resets to Default on initialization. Save selected catalog key. Discover starts at 100 visible titles and reveals at most 50 more per activation; keep overflow buffered, deduplicate by `apiType:id`, respect hide-unreleased preference, and stop requesting continuation when a page adds no unique IDs. See All auto-loads within 10 items of the end, only when more data exists and provider not already loading; use server, Search or Home loader according to origin. Do not substitute a default catalog page for Search results.
**Settings that change it.** Discover location, catalog-type suffix, hide unreleased, installed catalogs and supported extras/skip step.
**Code.** `search/DiscoverScreen.kt` (`DiscoverScreen`), `search/SearchDiscoverSection.kt` (`DiscoverSection`, `DiscoverDropdownPicker`, `DiscoverGrid`, `DiscoverActionCard`), `search/SearchViewModel.kt` (`loadDiscoverCatalogs`, `resolveDiscoverCatalog`, `selectDiscoverType`, `selectDiscoverCatalog`, `selectDiscoverGenre`, `showMoreDiscoverResults`, `fetchDiscoverContent`); `CatalogSeeAllScreen.kt` (`CatalogSeeAllScreen`, `catalogItemFocusKey`).

### HOME-06 Saved Library and filters

**What it's for.** Browses saved, tracked or server content. Provider Order means the ordering returned by the list provider.
**Opens from.** `library`; a top Downloads action opens Downloads. OK on an item opens Details. Back at root opens side menu.
**Screenshot.** `tv-home-library.jpg`, `tv-home-library-filters.jpg`
**Layout.** Heading and source badge; mode switcher; selectors, action row, adaptive poster grid. Selectors have 14-radius rows, padding 14 × 10, menu height max 320; grid held-key repeat throttled 80 ms.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-06a | Saved | “Saved” | Shows saved items from active library provider | Mode switcher |
| HOME-06b | Cloud | “Cloud” | Shows linked cloud files | Mode switcher |
| HOME-06c | Servers | “Servers” | Shows connected media-server library | Server mode enabled |
| HOME-06d | List | “List” and current list | Filters to that list | Saved |
| HOME-06e | Type | “Type”, “All” and types present | Filters media type | Saved |
| HOME-06f | Sort | “Provider Order” (`default`) | Keeps provider's order | Tracking and MDBList |
| HOME-06g | Sort | “Added ↓” (`added_desc`) | Newest additions first | Tracking, MDBList and local |
| HOME-06h | Sort | “Added ↑” (`added_asc`) | Oldest additions first | Tracking, MDBList and local |
| HOME-06i | Sort | “Released ↓” (`released_desc`) | Newest releases first | MDBList |
| HOME-06j | Sort | “Released ↑” (`released_asc`) | Oldest releases first | MDBList |
| HOME-06k | Sort | “Title A-Z” (`title_asc`) | Ascending title | Tracking, MDBList and local |
| HOME-06l | Sort | “Title Z-A” (`title_desc`) | Descending title | Tracking, MDBList and local |
| HOME-06m | Genre | “Genre” | Selects genre | Selector available |
| HOME-06n | Year | “Year” | Selects release year | Selector available |
| HOME-06o | Watched | “All” (`all`) | Keeps both statuses | Watched selector |
| HOME-06p | Watched | “Watched” (`watched`) | Requires watched status | Watched selector |
| HOME-06q | Watched | “Unwatched” (`unwatched`) | Excludes watched status | Watched selector |
| HOME-06r | Manage Lists | “Manage Lists” | Opens list management | Active source permits it |
| HOME-06s | Sync | “Sync” | Refreshes active saved library | Sync action available |
| HOME-06t | Downloads | “Downloads” | Opens downloaded files | Header settings permit action |

**States.** “Syncing library…”. Empty: “No items to display” with “Change your filters or start saving your favorites to see them here”, “Change your filters or use + in details to add items to watchlist or lists”, or “Change your filters or use + in details to add items to a Simkl status”. Disconnected: “Trakt not connected” / “Connect your Trakt account in Settings to view your Trakt library”; “Simkl not connected” / “Connect your Simkl account in Settings to view your Simkl library”.
**Remote.** OK opens dropdown; D-pad moves its list; OK chooses and returns to the selector. Up/Down bridge between header, selectors/actions and poster grid; OK opens title; Back closes selector before it opens the sidebar.
**Rules.** List and type reduce the item set, then remaining filters apply. Preserve the source when showing the sort list; it is not always the seven-option MDBList list.
**Settings that change it.** Active library/connected tracking provider; provider list permissions; connected server and cloud modes.
**Code.** `library/LibraryScreen.kt` (`LibraryScreen`, `LibraryViewModeRow`, `LibrarySelectorsRow`, `LibraryDropdownPicker`, `LibraryActionsRow`), `LibraryViewModel.kt` (`LibrarySortOption`, `LibraryWatchedFilter`).

### HOME-07 Manage Lists, editor and delete

**What it's for.** Creates and maintains named lists. It does not limit what is stored in device Downloads.
**Opens from.** Saved Library > Manage Lists. Back leaves the active editor/confirmation, then list manager.
**Screenshot.** `tv-home-manage-lists.jpg`, `tv-home-list-editor.jpg`, `tv-home-list-delete.jpg`
**Layout.** Manager width 620, column gap 14, list height 220 and item gap 10; two action rows with 10 gaps. Editor width 560; name/description above privacy choice rail.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-07a | Personal list | Localized title | Selects the action target | Personal list exists; disabled pending |
| HOME-07b | Create | “Create” | Opens blank editor | Manager; disabled pending |
| HOME-07c | Edit | “Edit” | Opens selected list editor | Manager; disabled without selection or pending |
| HOME-07d | Move Up | “Move Up” | Moves selection one position up | Reordering supported; disabled without selection or pending |
| HOME-07e | Move Down | “Move Down” | Moves selection one position down | Reordering supported; disabled without selection or pending |
| HOME-07f | Delete | “Delete” | Opens confirmation | Manager; disabled without selection or pending |
| HOME-07g | Close | “Close” | Returns to Library | Manager; disabled pending |
| HOME-07h | Name | “Name” | Edits one-line name | Editor; disabled pending |
| HOME-07i | Description | “Description” | Edits description; field grows from 3 to 5 lines | Provider supports description; disabled pending |
| HOME-07j | Privacy: Private | “Private” | Selects `private`; default for new lists | Trakt or MDBList |
| HOME-07m | Privacy: Link | “Link” | Selects `link` | Trakt |
| HOME-07n | Privacy: Friends | “Friends” | Selects `friends` | Trakt |
| HOME-07o | Privacy: Public | “Public” | Selects `public` | Trakt or MDBList |
| HOME-07k | Save | “Save” / “Saving…” | Submits trimmed name and description | Editor; disabled pending |
| HOME-07l | Confirm Delete | “Delete” | Deletes selected list | Confirmation; disabled pending |

**States.** Manager title “Manage Lists”; empty “No personal lists yet.” Editor titles “Create List” or “Edit List”. Delete confirmation is 420 dp wide and uses “Delete this list?” / “This removes the list and all list items from Trakt.” even when another supported source is active; only Delete is drawn, Back cancels. Success messages “List created”, “List updated”, “List deleted” and “List order updated”. Blank submitted name “List name is required”; failures prefer the returned message and fall back to “Failed to save list”, “Failed to delete list” or “Failed to reorder lists”.
**Remote.** Focus first personal list (or Create if empty) when manager opens or pending clears. Up/Down move among list entries and the two action rows; Left/Right move in an action row. OK selects the list or invokes the action. Editor opens with Name focused but read-only until OK/Enter; OK/Enter on Description likewise enables editing. Losing focus disables editing; Name keyboard Done hides the IME and does not submit. Left/Right traverse privacy radio choices, OK changes selection, Down reaches Save. Back leaves the keyboard before editor, confirmation before manager, then manager before Library.
**Rules.** Only Personal lists appear. Restore previous manager selection else select first personal list. Existing values populate edit, unknown privacy falls back to Private. UI permits Save when blank but rejects it after trimming; blank description sends no description. Do not apply a pending operation to a different profile/source after a switch; the manager context binds both. A write guards against duplicates, retains the editor on failure and clears it on success. Reorder capability is provided by Trakt, not MDBList.
**Settings that change it.** Active library provider and list capabilities.
**Code.** `library/LibraryListDialogs.kt` (`ManageListsDialog`, `ListEditorDialog`), `library/LibraryScreen.kt` (`ConfirmDeleteDialog`), `library/LibraryViewModel.kt` (`onSubmitEditor`, `runListOperation`), `domain/model/LibraryModels.kt` (`LibraryListPrivacy`), `data/repository/TraktTrackingLibraryProvider.kt`, `data/mdblist/MdbListLibraryWriter.kt`.

### HOME-08 Cloud Library, file and player pickers

**What it's for.** Finds playable files saved by connected cloud providers rather than files downloaded onto this TV.
**Opens from.** Library > Cloud. OK opens a single playable file or asks which file to play. Back dismisses picker then returns to Cloud.
**Screenshot.** `tv-home-cloud.jpg`, `tv-home-cloud-files.jpg`, `tv-home-cloud-player.jpg`
**Layout.** Mode selector, filter row and text search above results. Cloud tile has radius 10, 18 × 14 padding and 9 gap. Empty/loading block height 260. File picker width 860, body max 420, rows radius 10 and padding 14.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-08a | Provider | “Select provider”; “All” and connected names | Filters by provider | Cloud enabled |
| HOME-08b | Type | “Select type”; “All” | Keeps all types | Filter menu; other options only when that type exists under the current provider |
| HOME-08c | Type | “Torrents” | Keeps torrent entries | Filter menu |
| HOME-08d | Type | “Usenet” | Keeps Usenet entries | Filter menu |
| HOME-08e | Type | “Web” | Keeps web downloads | Filter menu |
| HOME-08f | Type | “Files” | Keeps file entries | Filter menu |
| HOME-08g | Search cloud library | Text input | Filters cloud items by query | Cloud |
| HOME-08h | Clear search | “Clear search” | Empties query and leaves edit mode | Query nonempty |
| HOME-08i | Refresh | “Refresh cloud library” / “Syncing…” | Refetches cloud items | Cloud mode, disabled while refreshing |
| HOME-08j | Cloud tile | Title, provider/type, status, file count/size | Resolves/opens media, or opens file picker | Matching item |
| HOME-08k | File | Name, optional size, “Play file” | Resolves selected file | Playable file row in picker |
| HOME-08l | Internal | “Internal” | Plays resolved file inside Nuvio | Player preference Ask |
| HOME-08m | External | “External” | Passes resolved file to an external playback app | Player preference Ask |

**States.** Disabled “Cloud library is off” / “Turn on Cloud library in Connected Services settings to browse files from connected accounts.” Disconnected “No cloud account connected” / “Connect an account in Connected Services settings to browse playable files from your cloud library.” These TV empty cards have no account/settings action. Filtered empty “Nothing here yet” / “No playable cloud files match the current filters.” Refresh with empty results “Syncing library…”; otherwise retain visible rows. Card footer “Opening…” while resolving, otherwise “No playable files”, “1 playable file” or “{count} playable files”; status defaults to “Ready to play” when provider status is missing. Empty/nonplayable selection reports “No playable files”; missing credentials use the connect-account body text; other failures use returned text or “Couldn't play this cloud file.” File picker title “Choose a file to play”, with item name underneath.
**Remote.** Left/Right between provider/type filters, OK opens focused dropdown. Up/Down navigate filter options; OK selects and closes. Down enters Cloud search; OK begins editing. Done hides keyboard and focuses the field; Up/Down while editing hide keyboard and transfer focus in that direction. Clear sits to the right when text exists. Down enters vertical result rows; OK on an item alerts, resolves a single file or opens picker. Within picker Up/Down navigate playable rows, OK resolves, Back dismisses to item. On resolution failure keep the picker; on success close it before routing. Ask initially focuses Internal in the shared player chooser; OK chooses, Back cancels without playing.
**Rules.** Refresh on entry only if not loaded and not currently refreshing. Provider options sorted case-insensitively from existing items; type options derived from the provider-filtered set, in enum order. Retain a selected filter only while valid. Search matches trimmed text case-insensitively against item name or any filename. Sizes absent if unknown or nonpositive. Match playback resolution by combined item/file key and serialize it; create playback context/session before launching. Internal/External stored preferences bypass chooser. Cloud files are not device Downloads.
**Settings that change it.** Cloud library toggle and connected provider accounts; player choice.
**Code.** `library/LibraryScreen.kt` (`CloudLibrarySelectorsRow`, `CloudLibrarySearchRow`, `CloudLibraryLoadingState`, `CloudLibraryCard`, `CloudFilePickerDialog`, `PlayerChoiceDialog` call).

### HOME-09 Calendar: month, agenda and day panel

**What it's for.** Finds new episodes from saved series and current watching, not the guide's separate broadcast schedule.
**Opens from.** `calendar` in the menu. OK on an episode opens its show detail. Back from root opens the side menu.
**Screenshot.** `tv-home-calendar-month.jpg`, `tv-home-calendar-agenda.jpg`, `tv-home-calendar-day.jpg`
**Layout.** Header “Calendar” with update indicator and two mode options (18 icons). Month has seven weekday columns, 6 cell gaps, 10 rounding, 22 day-number circle; art stack 16 × 24 with 11 offset. Side panel 312 wide with 104 thumbnails. Month nav arrow targets 36 and title minimum 180. Agenda date column 64 wide.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-09a | Month | “Month” | Switches to grid | Header |
| HOME-09b | Agenda | “Agenda” | Switches to vertical date list | Header |
| HOME-09c | Previous month | Left arrow: “Previous month” | Shows preceding month | Month; disabled at earliest month |
| HOME-09d | Next month | Right arrow: “Next month” | Shows following month | Month; disabled at latest month |
| HOME-09e | Today | “Today” | Jumps back to current month/day | Month |
| HOME-09f | Day | Date and art peeks | Focus selects date; OK tries to enter panel | Month grid, including spillover dates |
| HOME-09g | Episode | Art, show name, season/episode, status | Opens details for that show/episode | Day panel or agenda entries |
| HOME-09h | Next airing | “Next: {date}” | Jumps to and focuses next airing date | Loaded day panel empty, with a later airing in data |

**States.** “Updating…”; “Nothing airing” for a day with no episodes; optional “Next: {date}”. Empty agenda: “No upcoming episodes” / “New episodes of series in your library and the shows you are watching appear here”. Episode badges: Premiere, Upcoming, Aired, or a more specific aired date/new-season marker.
**Remote.** Initial Month content focuses today unless restoring a saved episode. Left/Right traverse days in the row; Up/Down move between weeks and the controls above the grid. Focus, not OK, updates selected date. OK attempts to enter the panel at its first episode or the Next button. Left out of panel restores selected date; OK on Next focuses later day, switching month if necessary. Back from Calendar content restores selected mode switcher; Back from header returns to shell/menu. Today focuses today's cell after month update. Returning from episode Details attempts to restore the episode stable key and falls back to selected cell.
**Rules.** Month initially current. Previous/Next controls choose the first of target month except current month chooses today; navigation allowed from one month before today's month through the later of next month or latest data month. Spillover cells are dimmed, not a month-change command. Month renders 7 columns from locale first weekday; transition 32 dp over 220 ms. Focused cells scale 1.06×. Refresh input debounced 400 ms; shared-state stop timeout 5 s. Use per-episode watched state to apply optional thumbnail blur.
**Settings that change it.** Calendar mode and menu visibility; saved series and watch progress determine content.
**Code.** `calendar/CalendarScreen.kt` (`CalendarScreen`, `CalendarHeader`, `ViewModeSwitcher`), `CalendarMonthView.kt` (`CalendarMonthView`, `MonthNavigation`, `MonthGrid`, `MonthCell`, `ArtworkStack`), `CalendarAgendaView.kt`, `CalendarDayPanel.kt`, `CalendarViewModel.kt` (`setViewMode`).

### HOME-10 Collection list, import, export and delete

**What it's for.** Manages Home collections and imports/exports collection descriptions.
**Opens from.** Collections settings shortcut (`collections`). Back returns from import, editor or delete confirmation first.
**Screenshot.** `tv-home-collections.jpg`, `tv-home-collection-import.jpg`, `tv-home-collection-delete.jpg`
**Layout.** Header actions above sortable collection rows, each with folders count and pinned state. Import replaces content with an action header, mode buttons, input/validation, then confirmation. Paste input height 200.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-10a | Export | “Export File” | Writes `nuvio-collections.json` in device Downloads, replacing that named export | At least one collection; Android 10+ |
| HOME-10b | Import | “Import” | Opens Import Collections | List |
| HOME-10c | New | “New Collection” | Opens blank editor | List |
| HOME-10d | Reorder | “Reorder” icon | Enters move mode; repeated OK confirms | Row can move or is moving |
| HOME-10e | Edit | “Edit” icon | Opens current collection | Row |
| HOME-10f | Delete | “Delete” icon | Opens collection confirmation | Row |
| HOME-10g | Paste | “Paste JSON” | Switches to Paste controls | Import |
| HOME-10h | File | “From File” | Switches to file controls; default | Import |
| HOME-10i | URL | “From URL” | Switches to URL controls | Import |
| HOME-10n | Paste from Clipboard | “Paste from Clipboard” | No-op in this route: caller supplies an empty callback | Paste mode |
| HOME-10j | Validate | “Validate” | Parses trimmed text | Paste mode and text is not blank |
| HOME-10o | JSON | “Paste collections JSON here…” | Edits raw JSON | Paste mode |
| HOME-10p | Load File | “Load File” | Reads the named export in Downloads and validates it | File mode |
| HOME-10q | URL input | URL placeholder | Edits import URL; clears validation | URL mode |
| HOME-10r | Fetch URL | “Fetch URL” / “Fetching…” | Fetches trimmed URL and validates body | URL mode |
| HOME-10k | Confirm Import | “Confirm Import” | Imports validated JSON | Valid payload |
| HOME-10l | Cancel import | “Cancel” | Leaves import without applying | Import header |
| HOME-10s | Cancel deletion | “Cancel” | Keeps collection and returns focus to row Delete | Delete dialog; initial focus |
| HOME-10m | Confirm deletion | “Delete” | Removes only the collection and its owned folder definitions | Delete dialog |

**States.** Root “Collections”; empty “No collections yet. Create one to organize your catalogs.” Row subtitle “{count} folder(s)” and optional “Pinned”. Export swaps label to “Saved to Downloads” or “Export failed” for 3 s. Import heading “Import Collections” / “Import collections from JSON. Catalogs from addons you don't have installed will show a warning.” File mode description “Reads nuvio-collections.json from the Downloads folder.”; successful read “File loaded ({count} characters)”. Valid “Valid JSON” / “{count} collection(s), {count} folder(s)”. Errors include “File not found in Downloads.” followed by “Export collections first to create it.” on a new line; “Failed to read file: {message}”, “Failed to fetch: HTTP {status}”, “Failed to fetch URL: {message}”, “No data to import” and “Invalid format or empty collections”. Delete title “Delete Collection?”; subtitle `This will permanently delete "{title}". This cannot be undone.`
**Remote.** Initial focus New Collection, or restore saved header/row action. Down from New enters first row Edit. Left/Right traverse row controls. OK on Reorder enters move mode; Up/Down reposition draft, OK commits and Back cancels. On import initial focus is From File; Left/Right selects mode by OK, Down reaches its controls, Back cancels. Cancel delete and Back restore the same row Delete; confirming reselects Edit at the deleted index (or last surviving row, or New Collection when empty).
**Rules.** Changing mode clears validation/error. Load File and successful Fetch validate immediately; Paste requires Validate. Only validated data exposes Confirm Import. Matching imported collection ID replaces at the original index, unmatched IDs append; persist and trigger collection sync. Cancel discards the transient form. Delete does not remove add-ons referenced by folders.
**Settings that change it.** Profile collection data; import mode is transient.
**Code.** `collection/CollectionManagementScreen.kt` (`CollectionManagementScreen`, `ImportContent`, `CollectionListItem`), `CollectionManagementViewModel.kt` (`confirmCollectionMove`, `cancelCollectionMove`, `validateJson`, `fetchUrl`, `loadFromFile`, `confirmImport`).

### HOME-11 Collection editor, folders and dismiss prompts

**What it's for.** Defines a Home row and the folders it opens.
**Opens from.** New/Edit collection (`collection_editor`); existing folders or Add folder open a nested folder editor. Back from dirty state asks whether to leave/save.
**Screenshot.** `tv-home-collection-editor.jpg`, `tv-home-folder-editor.jpg`, `tv-home-collection-unsaved.jpg`, `tv-home-folder-delete.jpg`
**Layout.** Scrollable editor with title/save, art and display switches, followed by folder list; switches use 20 padding. Unsaved dialog width 560.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-11a | Row title | “Row Title” | Sets Home heading | Collection editor |
| HOME-11b | Backdrop | “Backdrop Image” | Sets row art | Collection editor |
| HOME-11c | Pin above | “Pin Above Catalogs” switch, off by default | Places collection above regular catalogs | Collection editor |
| HOME-11d | Focus glow | “Focus Glow” switch, on by default | Enables folder focus glow | Collection editor |
| HOME-11e | View mode | “Tabs” (default) | Uses source tabs above grid | Collection editor |
| HOME-11f | View mode | “Rows” | Creates a rail per source | Collection editor |
| HOME-11g | View mode | “Follow Home Layout” | Uses current Home layout | Collection editor |
| HOME-11h | Show All tab | `Show "All" Tab`, on by default | Adds combined source entry | Tabbed layout |
| HOME-11i | Add Folder | New folder action | Opens blank folder | Collection editor |
| HOME-11j | Edit folder | Edit action | Opens chosen folder | Existing folder |
| HOME-11k | Reorder folder | Reorder control | Changes folder order | Existing folder |
| HOME-11l | Delete folder | Delete action | Opens folder-specific confirmation | Existing folder |
| HOME-11m | Save collection | Save | Persists valid collection | Title and folder requirements met |
| HOME-11n | Folder Title | “Folder Title” | Names folder | Folder editor |
| HOME-11o | Cover | None | Clears cover | Folder editor |
| HOME-11p | Cover | Emoji | Opens emoji picker | Folder editor |
| HOME-11q | Cover | “Image URL” | Switches to URL cover mode | Folder editor |
| HOME-11ai | Cover image field | URL field with passive Preview | Sets image cover; preview appears when nonblank | Image URL cover mode |
| HOME-11r | Focus GIF | URL field | Sets animated focus artwork | Folder editor |
| HOME-11s | Play GIF on Focus | “Play GIF on Focus” toggle; on by default | Enables folder focus animation when a GIF is configured | Folder editor |
| HOME-11t | Hero Backdrop | “Hero Backdrop (Modern Home)” field with passive Preview | Sets folder hero backdrop | Folder editor |
| HOME-11u | Hero Video | “Hero Video (Modern Home)” URL field | Sets folder hero video | Folder editor |
| HOME-11v | Title Logo | “Title Logo (Modern Home)” field with passive Preview | Sets folder title logo | Folder editor |
| HOME-11w | Tile Shape | Poster | Sets portrait aspect | Folder editor |
| HOME-11x | Tile Shape | Wide | Sets landscape aspect | Folder editor |
| HOME-11y | Tile Shape | Square | Sets square aspect | Folder editor |
| HOME-11z | Hide Title | “Hide Title” / “Only show the cover image”; off by default | Hides tile title | Folder editor |
| HOME-11aa | Add Catalog | Add-on catalog picker | Adds catalog source | Folder editor |
| HOME-11ab | Add TMDB Source | Metadata source picker | Adds TMDB source | Folder editor |
| HOME-11ac | Add Trakt Source | Tracking list picker | Adds Trakt source | Folder editor |
| HOME-11ad | Edit source | Source-specific edit | Edits source or its genre filter | Existing editable source |
| HOME-11ae | Reorder source | Reorder control | Changes source order | Existing source |
| HOME-11af | Remove source | Remove icon | Removes source from folder | Existing source |
| HOME-11aj | Cancel folder | “Cancel” | Requests exit from folder editor; prompts when dirty | Folder header |
| HOME-11ag | Save folder | “Save” | Adds or replaces folder in the collection draft and closes folder editor | Has ≥1 source and not moving a source |
| HOME-11ah | Discard changes | “Cancel” | Discards edits and leaves this editor; Back instead keeps editing | Unsaved dialog; initial focus only if draft cannot save |
| HOME-11ak | Save changes | “Save” | Saves edits and leaves current editor | Unsaved dialog and draft valid; initial focus |
| HOME-11al | Cancel folder deletion | “Cancel” | Keeps the folder | Delete Folder dialog |
| HOME-11am | Confirm folder deletion | “Delete” | Removes that folder from the collection draft | Delete Folder dialog |

**States.** Collection titles “New Collection” / “Edit Collection”; folder title “Edit Folder” even for a new folder. Folder summary has shape and “{count} source(s)”; unavailable add-on or catalog remains visible as a missing source. Delete uses “Delete Folder?” and `This will permanently delete "{title}" and its contents.` Dirty collection with valid draft: “Save changes?” / “You have unsaved changes to this collection.” Invalid: “Unsaved changes” and one of “Enter a title and add at least one folder to save this collection.”, “Enter a collection title to save your changes.”, “Add at least one folder to save this collection.” Dirty folder valid: “Save folder changes?” / “You have unsaved changes to this folder.” Invalid: “Unsaved folder changes” / “Add at least one source to save this folder.”
**Remote.** D-pad through editor; OK activates control, starts editing a field or selects the current option. Left/Right move among adjacent options. On Reorder, OK starts move, Up/Down adjust position, OK commits and Back cancels move. Back closes active nested picker first. Dirty exit opens unsaved prompt; Left/Right traverse Cancel/Save, initially Save if present, otherwise Cancel. Cancel discards; Back dismisses prompt and keeps editing; while saving neither is accepted. After emoji picker restore Emoji cover option. Source Edit preserves target index and returns to originating source control where still present.
**Rules.** New collection: blank title/art, no folders, Pin off, Focus Glow on, Tabs, Show All on. New folder: blank title/art, no sources, Poster, Play GIF on Focus on, Hide Title off. Folder save requires a source; blank title becomes “Untitled”. In folder save, blank cover image, hero backdrop/video and title-logo URLs normalize to absent. Folder save updates only collection draft; collection Save requires nonblank title and at least one folder, adds/updates profile data and triggers sync. Source ordering, cover mode and tile shape are independent. Multiple pinned rows use collection creation order according to the visible help text.
**Settings that change it.** Collection data fields, active add-ons and source providers.
**Code.** `collection/CollectionEditorScreen.kt` (`CollectionEditorScreen`, `FolderListItem`), `CollectionEditorFolderContent.kt` (`FolderEditorContent`), `CollectionEditorControls.kt` (`UnsavedChangesDialog`), `CollectionEditorViewModel.kt`.

### HOME-12 Folder source pickers

**What it's for.** Builds the data sources a folder will browse. TMDB is a metadata provider; Trakt is a tracking/list provider.
**Opens from.** Add Catalog, Add TMDB Source, Add Trakt Source, or editing an existing source. Back returns to Folder Editor.
**Screenshot.** `tv-home-folder-sources.jpg`, `tv-home-folder-tmdb.jpg`, `tv-home-folder-trakt.jpg`, `tv-home-folder-genre.jpg`
**Layout.** Headed scrolling forms/results. On TMDB the mode precedes mode-specific form; on Trakt list input and media/sort controls precede Search and results sections.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-12a | Catalog choice | Add-on catalog rows | Adds selected catalog | Catalog picker |
| HOME-12b | Genre choice | All Genres or supported genre | Constrains selected catalog | Catalog supports genre |
| HOME-12c | TMDB List | “Public List” tab | Builds list source | List mode |
| HOME-12d | TMDB Network | “Network” tab | Builds TV network source | Network mode |
| HOME-12e | TMDB Collection | “TMDB Collection” tab | Builds movie franchise source | Collection mode |
| HOME-12f | TMDB Production | “Production” tab | Builds studio source | Production mode |
| HOME-12g | TMDB Person | “Person” tab | Builds credits source | Person mode |
| HOME-12h | TMDB Director | “Director” tab | Builds director credits source | Director mode |
| HOME-12i | TMDB Discover | “Custom” tab | Builds dynamic discovery source | Discover mode |
| HOME-12j | Display title | “Display title” | Replaces UI title only | Source editor |
| HOME-12k | Trakt List | “Trakt list” | Looks up selected public list | Trakt |
| HOME-12l | Trakt Media | Movie | Limits to movies | Trakt |
| HOME-12m | Trakt Media | Series | Limits to series | Trakt |
| HOME-12n | Trakt Media | Both | Includes both | Trakt |
| HOME-12o | Trakt Sort | List Order | Uses list rank | Trakt |
| HOME-12p | Trakt Sort | Recently Added | Uses addition time | Trakt |
| HOME-12q | Trakt Sort | Title | Uses title | Trakt |
| HOME-12r | Trakt Sort | Released | Uses release date | Trakt |
| HOME-12s | Trakt Sort | Popular | Uses popularity | Trakt |
| HOME-12t | Trakt Sort | Votes | Uses votes | Trakt |
| HOME-12u | Direction | Ascending | Orders from smallest/oldest | Trakt |
| HOME-12v | Direction | Descending | Orders from largest/newest | Trakt |
| HOME-12w | Search lists | “Search” | Looks up identifier or queries public list names | Trakt form |
| HOME-12x | Add Source | “Add Source” | Adds current source and returns | Valid new source |
| HOME-12y | Save Source | “Save Source” | Updates current source and returns | Valid existing source |
| HOME-12aa | TMDB preset mode | “Presets” | Shows ready-made sources | TMDB; default on Add |
| HOME-12ab | Preset | “Marvel Studios” | Adds movie company source `420` | Presets |
| HOME-12ac | Preset | “Walt Disney Pictures” | Adds movie company source `2` | Presets |
| HOME-12ad | Preset | “Pixar” | Adds movie company source `3` | Presets |
| HOME-12ae | Preset | “Lucasfilm” | Adds movie company source `1` | Presets |
| HOME-12af | Preset | “Warner Bros.” | Adds movie company source `174` | Presets |
| HOME-12ag | Preset | “Netflix” | Adds series network source `213` | Presets |
| HOME-12ah | Preset | “HBO” | Adds series network source `49` | Presets |
| HOME-12ai | Preset | “Disney+” | Adds series network source `2739` | Presets |
| HOME-12aj | Preset | “Prime Video” | Adds series network source `1024` | Presets |
| HOME-12ak | Preset | “Hulu” | Adds series network source `453` | Presets |
| HOME-12al | Preset | “Apple TV+” | Adds series network source `2552` | Presets |
| HOME-12am | TMDB identifier | “Public TMDB list” | Enter a public list URL or numeric ID | Public List |
| HOME-12an | TMDB identifier | “Network ID” | Enter network ID or URL | Network |
| HOME-12ao | TMDB identifier | “Collection ID” | Enter a collection name to search, or an ID | TMDB Collection |
| HOME-12ap | TMDB identifier | “Production company name, ID, or URL” | Enter a name to search or an ID/URL to add | Production |
| HOME-12aq | TMDB identifier | “Person ID” | Enter person ID/URL; source uses cast credits | Person |
| HOME-12ar | TMDB identifier | “Person ID” | Enter person ID/URL; source uses director credits | Director |
| HOME-12as | Search companies | “Search” | Fetches company result cards | Production |
| HOME-12at | Company result | “Company name” | Adds company source for selected type(s) with current sort/filters; subtitle Production and origin country | Company search result |
| HOME-12au | Search collections | “Search” | Fetches movie collection results | TMDB Collection |
| HOME-12av | Collection result | “Collection name” | Adds movie franchise source with current sort | Collection search result |
| HOME-12aw | TMDB media type | “Movie” | Selects movies only | Production, Person, Director and Custom |
| HOME-12ax | TMDB media type | “Series” | Selects series only | Production, Person, Director and Custom |
| HOME-12ay | TMDB media type | “Both” | Builds separate Movie and Series sources; suffixes display titles | Production, Person, Director and Custom |
| HOME-12az | TMDB sort | “Original” | Keeps original collection/list order | Public List and TMDB Collection; default |
| HOME-12ba | TMDB sort | “Popular” | Sorts by popularity descending | Network, Production, Person, Director and Custom; default |
| HOME-12bb | TMDB sort | “Top Rated” | Sorts by vote average descending | All non-Preset modes |
| HOME-12bc | TMDB sort | “Most Voted” | Sorts by vote count descending | All non-Preset modes |
| HOME-12bd | TMDB sort | “Recent” | Sorts by air date descending for Series only, otherwise release date descending | All non-Preset modes |
| HOME-12be | TMDB quick chip | “Action” | Writes `28` into Genre IDs | Custom; Movie genre set |
| HOME-12bf | TMDB quick chip | “Adventure” | Writes `12` into Genre IDs | Custom; Movie genre set |
| HOME-12bg | TMDB quick chip | “Animation” | Writes `16` into Genre IDs | Custom; Movie and Series genre set |
| HOME-12bh | TMDB quick chip | “Comedy” | Writes `35` into Genre IDs | Custom; Movie and Series genre set |
| HOME-12bi | TMDB quick chip | “Horror” | Writes `27` into Genre IDs | Custom; Movie genre set |
| HOME-12bj | TMDB quick chip | “Sci-Fi” | Writes `878` into Genre IDs | Custom; Movie genre set |
| HOME-12bk | TMDB quick chip | “Drama” | Writes `18` into Genre IDs | Custom; Series genre set |
| HOME-12bl | TMDB quick chip | “Crime” | Writes `80` into Genre IDs | Custom; Series genre set |
| HOME-12bm | TMDB quick chip | “Sci-Fi” | Writes `10765` into Genre IDs | Custom; Series genre set |
| HOME-12bn | TMDB quick chip | “Reality” | Writes `10764` into Genre IDs | Custom; Series genre set |
| HOME-12bo | TMDB Custom field | “Genre IDs” | Includes these TMDB genre IDs; comma = AND, pipe = OR | Custom |
| HOME-12bp | TMDB Custom field | “Excluded genre IDs” | Excludes titles with specified genres | Custom |
| HOME-12bq | TMDB Custom field | “Release or air date from” | Sets inclusive lower date bound in YYYY-MM-DD | Custom |
| HOME-12br | TMDB Custom field | “Release or air date to” | Sets inclusive upper date bound in YYYY-MM-DD | Custom |
| HOME-12bs | TMDB Custom field | “Minimum rating” | Sets minimum rating; help says 0–10; nonnumeric becomes unset | Custom |
| HOME-12bt | TMDB Custom field | “Maximum rating” | Sets maximum rating; help says 0–10; nonnumeric becomes unset | Custom |
| HOME-12bu | TMDB Custom field | “Minimum votes” | Sets integer vote-count floor; noninteger becomes unset | Custom |
| HOME-12bv | TMDB quick chip | “English” | Writes `en` into Original language | Custom |
| HOME-12bw | TMDB quick chip | “Korean” | Writes `ko` into Original language | Custom |
| HOME-12bx | TMDB quick chip | “Japanese” | Writes `ja` into Original language | Custom |
| HOME-12by | TMDB quick chip | “Hindi” | Writes `hi` into Original language | Custom |
| HOME-12bz | TMDB quick chip | “Spanish” | Writes `es` into Original language | Custom |
| HOME-12ca | TMDB Custom field | “Original language” | Sets provider language filter using a two-letter code | Custom |
| HOME-12cb | TMDB quick chip | “United States” | Writes `US` into Origin country | Custom |
| HOME-12cc | TMDB quick chip | “Korea” | Writes `KR` into Origin country | Custom |
| HOME-12cd | TMDB quick chip | “Japan” | Writes `JP` into Origin country | Custom |
| HOME-12ce | TMDB quick chip | “India” | Writes `IN` into Origin country | Custom |
| HOME-12cf | TMDB quick chip | “United Kingdom” | Writes `GB` into Origin country | Custom |
| HOME-12cg | TMDB Custom field | “Origin country” | Sets provider origin filter; use a two-letter country code | Custom |
| HOME-12ch | TMDB quick chip | “Superhero” | Writes `9715` into Keyword IDs | Custom |
| HOME-12ci | TMDB quick chip | “Based on Novel” | Writes `818` into Keyword IDs | Custom |
| HOME-12cj | TMDB quick chip | “Time Travel” | Writes `4379` into Keyword IDs | Custom |
| HOME-12ck | TMDB quick chip | “Space” | Writes `9882` into Keyword IDs | Custom |
| HOME-12cl | TMDB Custom field | “Keyword IDs” | Includes specified keyword IDs | Custom |
| HOME-12cm | TMDB Custom field | “Excluded keyword IDs” | Excludes specified keyword IDs | Custom |
| HOME-12cn | TMDB quick chip | “Marvel” | Writes `420` into Company IDs | Custom |
| HOME-12co | TMDB quick chip | “Disney” | Writes `2` into Company IDs | Custom |
| HOME-12cp | TMDB quick chip | “Pixar” | Writes `3` into Company IDs | Custom |
| HOME-12cq | TMDB quick chip | “Lucasfilm” | Writes `1` into Company IDs | Custom |
| HOME-12cr | TMDB quick chip | “Warner Bros.” | Writes `174` into Company IDs | Custom |
| HOME-12cs | TMDB Custom field | “Company IDs” | Includes specified company IDs | Custom |
| HOME-12ct | TMDB Custom field | “Excluded company IDs” | Excludes specified company IDs | Custom |
| HOME-12cu | TMDB quick chip | “Netflix” | Writes `213` into Network IDs | Custom |
| HOME-12cv | TMDB quick chip | “HBO” | Writes `49` into Network IDs | Custom |
| HOME-12cw | TMDB quick chip | “Disney+” | Writes `2739` into Network IDs | Custom |
| HOME-12cx | TMDB quick chip | “Prime Video” | Writes `1024` into Network IDs | Custom |
| HOME-12cy | TMDB quick chip | “Hulu” | Writes `453` into Network IDs | Custom |
| HOME-12cz | TMDB Custom field | “Network IDs” | Sets TMDB network IDs; provider applies to series | Custom |
| HOME-12da | TMDB Custom field | “Year” | Sets integer year; help says four digits; noninteger becomes unset | Custom |
| HOME-12db | TMDB quick chip | “Netflix” | Writes `8` into Watch provider IDs | Custom |
| HOME-12dc | TMDB quick chip | “Prime Video” | Writes `119` into Watch provider IDs | Custom |
| HOME-12dd | TMDB quick chip | “Disney+” | Writes `337` into Watch provider IDs | Custom |
| HOME-12de | TMDB quick chip | “Apple TV+” | Writes `350` into Watch provider IDs | Custom |
| HOME-12df | TMDB quick chip | “Hulu” | Writes `15` into Watch provider IDs | Custom |
| HOME-12dg | TMDB Custom field | “Watch provider IDs” | Includes selected availability IDs in the chosen region; comma = AND, pipe = OR | Custom |
| HOME-12dh | TMDB Custom field | “Excluded watch provider IDs” | Excludes selected availability IDs in the chosen region | Custom |
| HOME-12di | TMDB quick chip | “United States” | Writes `US` into Watch region | Custom |
| HOME-12dj | TMDB quick chip | “United Kingdom” | Writes `GB` into Watch region | Custom |
| HOME-12dk | TMDB quick chip | “Canada” | Writes `CA` into Watch region | Custom |
| HOME-12dl | TMDB quick chip | “Australia” | Writes `AU` into Watch region | Custom |
| HOME-12dm | TMDB quick chip | “Germany” | Writes `DE` into Watch region | Custom |
| HOME-12dn | TMDB Custom field | “Watch region” | Sets availability region with an ISO two-letter country code | Custom |
| HOME-12do | Trakt result | “List title” | Adds resolved public list for selected type(s), with current sort/direction | Search Results, Trending or Popular section |
| HOME-12dp | Complete catalog selection | “Done” | Closes catalog picker, retaining chosen draft sources | Catalog picker |
| HOME-12dq | Return from a source picker | “Back” | Closes picker; no submit | TMDB, Trakt, Genre or Emoji picker |

**States.** Catalog picker heading “Select Catalogs”; row labels add “Genre required” or “Genre filter available” where applicable. Genre header “Genre Filter”; “All Genres” appears only when genre is optional. TMDB opens “TMDB Sources” or “Edit TMDB Source” and shows current mode help; Trakt opens its corresponding source/edit heading. Trakt search with blank input “Enter a Trakt list name, URL, or ID”; no match “No Trakt lists found”; identifier errors “Enter a Trakt list ID or URL”, “Trakt list not found” or “Trakt list did not include a numeric ID”. Matching lists are titled and clickable, separated into search, trending and popular sections when data exists. Preserve an existing identifier, title, type, sort and filters on edit.
**Remote.** TMDB mode strip remembers focused mode; Left/Right scroll among chips, OK switches the form. Up/Down leave the strip for header or form. In media/sort rows enter selected chip (or first available sort); Left/Right moves, OK selects. Quick rows target first chip and OK copies its value into the field. Search and add/save share one action row; focus enters Search first if it exists, else Add/Save. Catalog picker Done returns to draft; Back dismisses a picker rather than committing its unsaved form. Editing a source restores its originating source row when returning. Trakt Up/Down moves between fields, options, actions and result rows; OK on result adds it. Check on screen: D-pad handoff from long quick-chip rails back to the next field.
**Rules.** TMDB picker resets to Presets with Movie and Popular; choosing a mode clears input/title, results and error, sets Network to Series, Public List and TMDB Collection to Original, otherwise Movie and Popular. Public List/Network/Collection hide media choices; networks represent series, collections represent movie franchises. Custom sliders are text fields, not numeric sliders; quick chips overwrite the field and do not toggle, strings become absent when blank. Custom inherits the selected type/sort and optional filters; Both creates a separate title for each type. Trakt starts Both, List Order, Ascending; query numeric ID or list URL resolves metadata, otherwise searches public list names. Sort and direction are per source, not Library preferences. Genre is constrained to values offered by the selected add-on; changes apply to the draft and persist with the collection.
**Settings that change it.** Installed add-ons, TMDB and Trakt accessibility/catalog availability.
**Code.** `collection/CollectionEditorTmdbPicker.kt` (`TmdbSourcePickerContent`, `TmdbBasicSourceForm`, `TmdbDiscoverForm`), `CollectionEditorTraktPicker.kt` (`TraktSourcePickerContent`, `TraktSourceForm`, `TraktMediaSortControls`, `traktSortOptions`), `CollectionEditorCatalogPicker.kt` (`CatalogPickerContent`), `CollectionEditorGenreEmojiPickers.kt` (`GenrePickerContent`, `EmojiPickerContent`), `CollectionEditorViewModel.kt` (`setTmdbBuilderMode`, `tmdbPresets`, `searchTraktLists`), `CollectionEditorControls.kt`.

### HOME-13 Folder browse

**What it's for.** Opens the saved folder's configured sources and lists their media.
**Opens from.** Home collection card (`folder_detail`). Back restores the collection row.
**Screenshot.** `tv-home-folder-tabs.jpg`, `tv-home-folder-rows.jpg`, `tv-home-folder-follow-layout.jpg`
**Layout.** Folder header then either source tabs plus adaptive grid, separate rows, or Home-style follow layout. Classic preview reserves 90 high and 160 + 12 at the right when active; wide folder icon 64 × 36; source-tab text region max 300.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| HOME-13a | All | “All”; second line “Combined” when catalog type suffix enabled | Focus shows merged source grid; OK moves that grid to top | Tab mode, Show All enabled, at least 2 sources |
| HOME-13b | Source tab | Saved source name; second line “Movie”, “Series” or provider subtype only when catalog type suffix enabled and type not blank | Focus switches source; OK scrolls selected grid to top | At least 2 tabs in grid mode |
| HOME-13c | Source rail | Catalog heading and titles | Navigates one list at a time | Rows or Follow Layout as configured |
| HOME-13d | Title | Artwork, label, release info and any watched mark | Opens Details using result ID/type and source URL; Follow Layout also hands off background trailer when available | Result |
| HOME-13f | Title options | Focused media card | Hold OK opens HOME-03 actions without entering Details | Result in any mode |
| HOME-13e | Load More | “Load More” | Requests next page for catalog/add-on/type and allows explicit retry of failed page | Rows mode with more data and no load in flight |

**States.** Initial folder load uses a centered indicator; missing folder shows “Folder not found”. Tabs show an initial spinner, the raw source error if returned, or a grid. A loaded empty grid has no generic empty-state message. Grid paging reserves a non-focusable loading card at the end. Rows omit successfully loaded empty sources and the combined tab, but keep a source heading over its spinner or returned error. Follow Layout spins until its Home state is built and skips failed source rows without usable items.
**Remote.** In tab strip Left/Right focuses and selects the next tab, Down enters grid on its restored or default card, OK scrolls selected tab to top. In grid Up/Down and Left/Right move across the adaptive columns; leaving upward can return to selected tab. OK on title opens Details; hold OK opens title options in all modes. Close options before navigating out. In Rows Up/Down changes row; Left/Right moves along it. If Back is pressed within a row with index above zero, scroll and focus its first item instead of leaving. Back at the first item returns to the calling collection. Tab-grid restores each tab’s scroll index/offset and focused item key (`id_index`), trying focus for up to 8 frames. Rows saves vertical scroll and per-row first visible/focused position; first loaded card gets focus for a new entry unless direction input already cancelled pending automatic focus. No channel, digit, colour or media key mappings in Folder Detail itself.
**Rules.** The collection’s saved view mode applies to its folders, default Tabbed Grid. Follow Layout uses Classic/Grid/Modern from Home, without injecting Home’s Continue Watching/upcoming/folder rows. All starts at index zero when enabled and at least two sources exist; otherwise first source is index zero. Round-robin merge by source order, one item from each at a time, deduplicates by item ID. Preserve existing combined entries and append newly visible IDs rather than moving focus by rebuilding old order. If an existing All row has items and a new page is pending, keep those items with a loading marker until the pending batch ends. Grid prefetches at `lastVisible >= totalItems − 10`; All triggers next page for every eligible source. Ignore paging while in flight, when no next page exists or after a failed page unless requested by row’s Load More. A page failure retains previously loaded items.
**Settings that change it.** Collection `viewMode` (Tabbed Grid default), `showAllTab` (true default), active Home layout when Follow Layout, poster width/radius, catalog type suffix, release visibility and artwork/preview as in HOME-01.
**Code.** `collection/FolderDetailScreen.kt` (`FolderDetailScreen`, `FolderDetailContent`, `FolderHeader`, `TabbedGridContent`, `RowsContent`, `FollowLayoutContent`); `collection/FolderDetailViewModel.kt` (`loadFolder`, `rebuildAllTab`, `roundRobinMerge`, `loadMoreItems`, `loadMoreForCatalog`, `saveTabFocusState`); `home/HomeScreen.kt` (Home layouts).

## Route and overlay check

`home` → HOME-01–03; `search` → HOME-04; `discover`, `catalog_see_all` → HOME-05; `library` → HOME-06–08; `calendar` → HOME-09; `collections`, `collection_editor`, `folder_detail` → HOME-10–13. Dialog/sheet grep: title and Continue Watching options, poster list picker and tracking confirmation → HOME-02/03; library list manager/editor/delete, dropdowns, cloud file and player pickers → HOME-06–08; collection import/delete, folder edit/delete, source pickers and both unsaved prompts → HOME-10–12. `livetv/calendar/CalendarScreen.kt` and live channel search belong to the Live TV reference; download chooser/player belongs to Details.

## Still to check

- HOME-01–03 — Verify remaining action predicates per Home layout, especially playback availability and hold-OK title options.
- HOME-06–08, HOME-10–12 — Full stored/import default audit not completed for library and collection settings.
- HOME-12 — Check on screen: D-pad handoff from a horizontally scrolled quick-chip rail to the next field.
