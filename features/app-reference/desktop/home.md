# Home, Search and Library — Desktop implementation

Source `3f7e7117d`. Paths are in `composeApp/src/commonMain/kotlin/com/nuvio/app/` unless prefixed `desktopMain:`. Sizes are dp unless stated. Private captures were used only for the shell, rail and search layout; their content is not a fixture.

### HOME-01 Home: Classic, Grid and Modern

**Screenshot.** [`desktop-home-main.jpg`](images/desktop-home-main.jpg), `desktop-home-hero.jpg`

![Desktop: home main](images/desktop-home-main.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-01a | Different | Featured carousel, not the TV focused-card hero variants. It can advance every 8 s; trailer starts after 800 ms and only within 35% scroll distance. Hover exposes 48 previous/next buttons with 30 icons; page indicators and title click navigate. Ultrawide padding 120 side and 192 bottom; fade height 300. Mute and full-screen are 48 buttons with 24 icons. | `features/home/components/HomeHeroSection.kt` (`HomeHeroSection`, `DesktopHomeHeroFrame`, `HeroArrowButton`, `HeroPageIndicatorRow`, `HomeHeroTrailerLayer`) |
| HOME-01b | Same | Continue Watching and separately titled upcoming rail; gaps below sections 12. Click acts on resume or upcoming item. | `features/home/HomeScreen.kt` (`homeContinueWatchingSections`, `splitUpcomingItems`) |
| HOME-01c | Same | A collection adds a row of folder cards with title/cover; click opens the folder. | `features/home/components/HomeCollectionRowSection.kt`, `features/home/HomeScreen.kt` |
| HOME-01d | Different | Row cards scroll horizontally under the heading. Desktop attempts continuation up to four pages and caps each row at 64 items; preserve stable keys while replacing/expanding the row. | `features/home/DesktopHomeRows.kt` (`desktopRowContinuation`, `extendedWith`, `continuesWith`), `features/home/components/HomeCatalogSection.kt` |
| HOME-01e | Same | Row heading action opens Catalog grid. A catalog can include a “From {add-on}” subtitle. | `features/home/HomeScreen.kt`, `features/home/components/HomeCatalogSection.kt`, `features/catalog/CatalogScreen.kt` |
| HOME-01f | Different | Fork channel row uses Desktop's Live TV data and opens the selected live route rather than TV focus navigation. | `features/home/HomeScreen.kt`, `MainAppContent.kt` |
| HOME-01g | Same | NuTube items can contribute a Home rail with its own open-video callback. | `features/home/HomeScreen.kt`, `MainAppContent.kt` |
| HOME-01h | Different | Upcoming is split by release time from continue-watching candidates; it is not the TV library-premiere focus rail. | `features/home/HomeScreen.kt` (`splitUpcomingItems`, `homeContinueWatchingSections`) |
| HOME-01i | Different | “Retry” only on a load failure, including the offline card. With no enabled source and a manifest error it forces a network check and refreshes add-ons; after a Home-catalog load failure it forces a network check and reloads Home with enabled add-ons. | `features/home/HomeScreen.kt` (`HomeEmptyStateCard`, `home_empty`) |

**Empty and error states.** The no-sources branch can retain Continue Watching and Upcoming above the card. With no manifest error: “No content sources” and “Add an addon or connect a media server to see catalogs on Home.”, no button. With a manifest error and usable network: “Couldn’t load Home”, returned error and “Retry”. With enabled sources but no sections, hero, visible Continue Watching or collection and no failure: “No Home content available” and “Your enabled addons do not provide catalogs that can be shown on Home.”, no button. With failure in the latter branch: “Couldn’t load Home”, returned error, “Retry”. Offline-like network plus either failure uses the offline status card instead, with “Retry”.

### HOME-02 Continue Watching and options

**Screenshot.** [`desktop-home-continue.jpg`](images/desktop-home-continue.jpg), `desktop-home-continue-options.jpg`

![Desktop: home continue](images/desktop-home-continue.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-02a | Same | Click resumes progress or opens source selection depending on click behavior, available local media and original progress. | `MainAppContent.kt` (`canPlayContinueWatching`, `canSelectContinueWatchingStreams`); `features/home/HomeScreen.kt` (`ContinueWatchingClickAction.opensDetails`) |
| HOME-02b | Different | Eligible future items can be split into a separate Upcoming rail. Metadata and rewatch reconciliation preserve the correct episode target. | `features/home/HomeScreen.kt` (`splitUpcomingItems`, `applyRewatchRunPositions`, `filterNextUpItemsByCurrentSeeds`) |
| HOME-02c | Same | “Go to details” opens parent title and passes episode focus when known. The Details item can be omitted by a caller. | `MainAppContent.kt` (`toContinueWatchingDetailRoute`); `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-02f | Same | Eligible movie action “Download movie” dismisses before opening download source selection; double activation guarded. | `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-02g | Same | Eligible series action “Download episode” dismisses before opening the selected episode’s download source list; double activation guarded. | `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-02h | Missing | No Calendar alert snooze action in the Desktop Continue Watching sheet. | `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-02i | Same | “Play manually” shown only when enabled by caller and callback supplied; opens manual source choice. | `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-02j | Same | “Start from beginning” if callback supplied and item is not next-up; plays from the beginning. | `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-02e | Same | “Mark as watched” if callback supplied; records watch state then closes sheet. | `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-02d | Same | “Remove” is the final action; removes the entry, not the downloaded file. | `core/ui/ContinueWatchingActionSheet.kt` (`NuvioContinueWatchingActionSheet`); `MainAppContent.kt` |

### HOME-03 Home title options, list picker and tracking removal

**Screenshot.** [`desktop-home-title-options.jpg`](images/desktop-home-title-options.jpg), `desktop-home-list-picker.jpg`

![Desktop: home title options](images/desktop-home-title-options.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-03a | Different | Secondary mouse action dispatches the same callback as a long selection; opens Compose poster action UI, not the TV dialog. | `core/ui/PosterLift.kt` (`onSecondaryAction`), `core/ui/PosterActionSheet.kt`, `MainAppContent.kt` |
| HOME-03b | Different | Fork item removal is separate from removing a saved title. | `features/home/HomeScreen.kt`; `MainAppContent.kt` |
| HOME-03c | Same | See Continue Watching options above. | `MainAppContent.kt` (`NuvioContinueWatchingActionSheet`) |
| HOME-03d | Same | Movie download enters download-source selection. | `MainAppContent.kt` (poster actions/carried download mode), `navigation/Routes.kt` (`StreamRoute`) |
| HOME-03e | Same | Series download enters episode picker before source selection. | `MainAppContent.kt`; `navigation/Routes.kt` (`DetailRoute.chooseDownloadEpisode`) |
| HOME-03f | Same | Add to library saves title, with optimistic updating state. | `core/ui/PosterActionSheet.kt`, `features/library/LibraryRepository.kt` |
| HOME-03g | Same | Remove from library clears the save without deleting the source add-on. | `core/ui/PosterActionSheet.kt`, `features/library/LibraryRepository.kt` |
| HOME-03h | Same | Manage lists enters the current tracking list picker; separate from editing list definitions. | `MainAppContent.kt` (`TrackingListPickerDialog` call) |
| HOME-03i | Same | Marks unwatched movie/title watched. | `core/ui/PosterActionSheet.kt` |
| HOME-03j | Same | Removes watched state when current state is watched. | `core/ui/PosterActionSheet.kt` |
| HOME-03m | Different | No source buttons. One 280 dp-tall scroll panel groups list rows with provider headers when multiple groups; initial scroll targets preferred provider if present. | `core/ui/TrackingListPickerDialog.kt` (`TrackingListPickerDialog`) |
| HOME-03k | Same | Each named list is a checkbox, or radio when in an exclusive selection group. Click changes proposed membership; disabled while pending. | `core/ui/TrackingListPickerDialog.kt` (`TrackingListPickerDialog`) |
| HOME-03n | Different | “Cancel” then “Save” at bottom. Save shows loading while pending; Cancel is then disabled. Pending with no list data shows a loading indicator in the list area. | `core/ui/TrackingListPickerDialog.kt` (`TrackingListPickerDialog`) |
| HOME-03l | Same | “Remove anyway” confirms removal, retries against the confirmed providers and resurfaces any remaining confirmations; duplicate provider names are suppressed. | `features/library/TrackingMembershipRemovalConfirmation.kt` (`TrackingMembershipRemovalConfirmationHost`) |
| HOME-03o | Same | “Cancel” discards the pending confirmation unless busy. No write is initiated by dismissing. | `features/library/TrackingMembershipRemovalConfirmation.kt` (`TrackingMembershipRemovalConfirmationHost`) |

### HOME-04 Search, voice and recent searches

**Screenshot.** [`desktop-home-search.jpg`](images/desktop-home-search.jpg), [`desktop-home-search-results.jpg`](images/desktop-home-search-results.jpg), `desktop-home-search-voice.jpg`

![Desktop: home search](images/desktop-home-search.jpg)

![Desktop: home search results](images/desktop-home-search-results.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-04a | Different | Desktop Search text box with 16 side inset; title gap 6 before input, 14 after. 350 ms request debounce. The root shortcut focuses search. | `features/search/SearchScreen.kt` (`SearchScreen`), `MainAppContent.kt`, `desktopMain:DesktopAppNavigationShortcuts.kt` |
| HOME-04b | Different | Desktop shares one query UI instead of the TV combined-only placeholder. | `features/search/SearchScreen.kt` |
| HOME-04c | Different | Dedicated channel-search surface remains in Live TV; matching lives under unified search here. | `features/search/SearchScreen.kt` (`liveTvSearchSections` call) |
| HOME-04d | Different | On Demand results can be included in unified search; normal text entry is shared. | `features/search/SearchScreen.kt` |
| HOME-04e | Same | Click trailing clear icon or use focused secondary action to clear query; blank shows discovery and eligible recents. | `features/search/SearchScreen.kt` |
| HOME-04f | Different | Microphone uses desktop platform recognizer and writes recognized text back to query; includes selectable speech language and privacy feedback. | `desktopMain:features/search/VoiceSearchControls.desktop.kt` (`VoiceSearchControls`, `ProfileVoiceSearchControls`) |
| HOME-04g | Different | Discover is embedded at blank query, not a separate Desktop root menu destination. | `features/search/SearchScreen.kt` (`discoverContent` call), `navigation/Routes.kt` |
| HOME-04h | Different | Catalog result fetch and blank-query discovery replace TV's separate ranked-suggestion row in this UI. | `features/search/SearchScreen.kt`, `SearchRepository.kt` |
| HOME-04i | Same | Recents visible on Desktop at blank query when populated; click uses previous query. Recent panel margin 16, vertical pad 4, gap 4; row shape 16 and inner gap 8. | `features/search/SearchScreen.kt` (`SearchRecentSection`, `SearchRecentRow`) |
| HOME-04j | Same | Trailing per-row remove button changes only that history entry. | `features/search/SearchScreen.kt` (`SearchRecentRow`), `SearchHistoryRepository.kt` (`removeSearch`) |
| HOME-04k | Same | “Clear” in the Recent Searches header clears history. | `features/search/SearchScreen.kt` (`SearchRecentSection`), `SearchHistoryRepository.kt` (`clearHistory`) |
| HOME-04l | Same | Results as `HomeCatalogRowSection` rails; stable keys, 12 bottom gap. Two skeleton rows while waiting or loading initial results. | `features/search/SearchScreen.kt`, `SearchRepository.kt` |
| HOME-04m | Same | Live TV entries can be inserted before or after catalog block by configured order; click resolves target. | `features/search/SearchScreen.kt` (`liveTvSearchSections`) |
| HOME-04n | Same | On Demand entries participate in same configured fork-section order. | `features/search/SearchScreen.kt` (`liveTvSearchSections`) |
| HOME-04o | Same | Request-failed Search state offers Retry; no-match does not. | `features/search/SearchScreen.kt` (`SearchEmptyStateCard`) |

### HOME-05 Discover and catalog grid

**Screenshot.** [`desktop-home-discover.jpg`](images/desktop-home-discover.jpg), `desktop-home-catalog.jpg`

![Desktop: home discover](images/desktop-home-discover.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-05a | Same | Discover type selector changes available catalogs. | `features/search/SearchScreen.kt` (`discoverContent` call), `SearchRepository.kt` (`selectDiscoverType`) |
| HOME-05b | Same | Catalog selector picks current type's source. | `features/search/SearchRepository.kt` (`selectDiscoverCatalog`) |
| HOME-05c | Same | Genre selector requests revised results. | `features/search/SearchRepository.kt` (`selectDiscoverGenre`) |
| HOME-05f | Different | “All genres” clears genre selection; omitted if a genre is required by this catalog. Selector uses a horizontally scrollable chip row with 8 dp gaps. | `features/search/SearchDiscoverContent.kt` (`DiscoverFilterRow`) |
| HOME-05d | Different | Separate Catalog route via row. Grid is 3 columns below 840, then 4 at 840, 5 at 1000, 6 at 1200, 7 at 1400. Gaps 12 × 18; header top 32, bottom 12; 48 Back, 24 icon; 16 then title; grid top measured header + 12. Click opens title, right-click opens actions. | `features/catalog/CatalogScreen.kt` (`CatalogScreen`, `CatalogHeader`, `CatalogPosterTile`, `catalogGridColumnsForWidth`), `MainAppContent.kt` (`entry<CatalogRoute>`) |
| HOME-05e | Different | Desktop Discover has no explicit Load more card. Separate Catalog loads further on scroll; Discover displays a 22 dp footer spinner with 8 dp vertical padding while loading more into nonempty results. | `features/search/SearchDiscoverContent.kt` (`discoverContent`, `CatalogLoadingFooter`); `features/catalog/CatalogScreen.kt` |
| HOME-05g | Different | Empty/error state can offer Retry rather than an inline grid action for continuation failure. Retry refreshes network status first, then retries failed enabled add-on manifests if any, otherwise forces Discover refresh. | `features/search/SearchDiscoverContent.kt` (`DiscoverEmptyStateCard`); `features/search/SearchScreen.kt` |

### HOME-06 Saved Library and filters

**Screenshot.** [`desktop-home-library.jpg`](images/desktop-home-library.jpg), `desktop-home-library-layout.jpg`

![Desktop: home library](images/desktop-home-library.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-06a | Same | Saved tab shows library/tracking source, provider lists, and grid or rows. Heading and filters use 16 inset. | `features/library/LibraryScreen.kt` (`LibraryScreen`), `LibraryRepository.kt` |
| HOME-06b | Same | Cloud Library shows cloud files in a separate mode. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-06c | Different | Connected media server browse is its own content mode/source integration. | `features/library/LibraryScreen.kt` |
| HOME-06d | Same | List/tabs select the active saved or tracked list. | `features/library/LibraryScreen.kt`, `LibraryRepository.kt` (`libraryListTabs`) |
| HOME-06e | Same | Type filter applies to selected list. | `features/library/LibraryScreen.kt`, `LibraryRepository.kt` |
| HOME-06f | Different | Desktop sort controls are provider-specific; preserve provider order when selected. | `features/library/LibraryRepository.kt`, Library sort controls |
| HOME-06g | Same | Newest additions first in date-added descending order. | `features/library/LibraryRepository.kt` |
| HOME-06h | Same | Oldest additions first in date-added ascending order. | `features/library/LibraryRepository.kt` |
| HOME-06i | Different | Release order comes from the active list/sort provider. | `features/library/LibraryRepository.kt` |
| HOME-06j | Different | Ascending release order is distinct from adding order. | `features/library/LibraryRepository.kt` |
| HOME-06k | Same | Ascending title sorting. | `features/library/LibraryRepository.kt` |
| HOME-06l | Same | Descending title sorting. | `features/library/LibraryRepository.kt` |
| HOME-06m | Different | Desktop feeds provider/list filters into its library body instead of TV full-height dropdown stack. | `features/library/LibraryScreen.kt` |
| HOME-06n | Different | Year selection is controlled by the selected list UI. | `features/library/LibraryScreen.kt` |
| HOME-06o | Same | Unrestricted status shows both kinds. | `features/library/LibraryScreen.kt`, `LibraryRepository.kt` |
| HOME-06p | Same | Watched filter/status can use the source's watched information. | `features/library/LibraryRepository.kt` |
| HOME-06q | Same | Unwatched uses active watched state, not whether file exists offline. | `features/library/LibraryRepository.kt` |
| HOME-06r | Same | Manage Lists opens bottom-sheet version. | `features/library/LibraryListManagementButton.kt` |
| HOME-06s | Different | Failure box shows Retry and per-provider error headings. | `features/library/LibraryScreen.kt` (`LibraryScreen`) |
| HOME-06t | Different | Downloads is a route/menu page; Library also can link to Calendar and toggle vertical/horizontal view using its header controls. | `features/library/LibraryScreen.kt`; `navigation/Routes.kt` (`DownloadsRoute`, `CalendarRoute`) |

### HOME-07 Manage Lists, editor and delete

**Screenshot.** `desktop-home-manage-lists.jpg`, `desktop-home-list-editor.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-07a | Different | Bottom sheet max content height 640 and safe keyboard/navigation padding; list row selects a target. | `features/library/LibraryListManagementDialog.kt` (`LibraryListManagementDialog`) |
| HOME-07b | Same | Create opens blank editor. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07c | Same | Edit opens selected editable list. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07d | Different | Reorder uses Desktop list management controls and respects source permission. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07e | Different | Reorder is not a universal per-provider action. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07f | Same | Delete opens selected list removal. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07g | Different | Closing animates/dismisses the sheet before returning to Library. | `features/library/LibraryListManagementDialog.kt` (`dismissNuvioBottomSheet` call) |
| HOME-07h | Same | Name is editable in list form. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07i | Same | Description applies to list, not individual title. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07j | Same | “Private” sets private visibility. Desktop shows choices as radio tiles two per row. | `features/library/LibraryListEditor.kt` (`privacyLabel`, `LibraryListEditor`) |
| HOME-07m | Same | “Link” sets link privacy when provider permits it. | `features/library/LibraryListEditor.kt` (`privacyLabel`) |
| HOME-07n | Same | “Friends” sets friends privacy when provider permits it. | `features/library/LibraryListEditor.kt` (`privacyLabel`) |
| HOME-07o | Same | “Public” sets public visibility. | `features/library/LibraryListEditor.kt` (`privacyLabel`) |
| HOME-07k | Different | Create uses the create action; edit uses “Save”, both show “Saving…” during submission. Blank names disable submit rather than showing a validation message on click. | `features/library/LibraryListManagementDialog.kt` |
| HOME-07l | Different | “Delete this list?” uses “This removes ‘{name}’ and all its list items from MDBList.” (title name has curly double quotes), with “Cancel” then “Delete”; both disabled pending. | `features/library/LibraryListManagementDialog.kt` |

### HOME-08 Cloud Library and file picker

**Screenshot.** `desktop-home-cloud.jpg`, `desktop-home-cloud-files.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-08a | Different | Provider-specific cloud state and errors are rendered in the list. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-08b | Same | All types keeps the active cloud set unrestricted. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-08c | Same | Torrent type narrows results to torrent items. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-08d | Same | Usenet type narrows cloud results. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-08e | Same | Web download type narrows results. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-08f | Same | File type narrows results. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-08g | Same | Cloud text query has shape radius 12. | `features/library/LibraryScreen.kt` (`CloudLibrarySearchField`) |
| HOME-08h | Same | Clear removes current query. | `features/library/LibraryScreen.kt` (`CloudLibrarySearchField`) |
| HOME-08i | Different | Provider load failure offers Retry; filtered no-match does not. | `features/library/LibraryScreen.kt` (`cloudLibraryContent`) |
| HOME-08j | Same | Click resolves selected file/item; multiple playable files require choice. | `features/library/LibraryScreen.kt` |
| HOME-08k | Same | Choose one file, then launch through the current playback path. | `features/library/LibraryScreen.kt` |
| HOME-08l | Different | Choosing a file uses the Desktop playback route; the file chooser is an inline list replacing cloud item rows. | `MainAppContent.kt`; `features/library/LibraryScreen.kt` (`CloudLibraryFilePicker`) |
| HOME-08m | Missing | The cloud file picker has no separate External Player action. | `features/library/LibraryScreen.kt` (`CloudLibraryFilePicker`) |

### HOME-09 Calendar

**Screenshot.** `desktop-home-calendar.jpg`, `desktop-home-calendar-agenda.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-09a | Different | Mode action shows the other mode; large layout when both dimensions are at least 600 and landscape or Agenda, compact alternative in smaller landscape. | `features/calendar/CalendarScreen.kt` (`CalendarScreen`, `ViewModeButton`) |
| HOME-09b | Same | Agenda is the alternate mode and persists by repository. | `features/calendar/CalendarScreen.kt`, `CalendarRepository.kt` (`setViewMode`) |
| HOME-09c | Same | Changes month; chooses first day if not current month. | `features/calendar/CalendarScreen.kt` (`changeMonth`) |
| HOME-09d | Same | Changes forward with same day selection rule. | `features/calendar/CalendarScreen.kt` (`changeMonth`) |
| HOME-09e | Same | Returns to current month and actual today date. | `features/calendar/CalendarScreen.kt` (`changeMonth`, `selectDay`) |
| HOME-09f | Same | Click updates selected date and month; day detail reacts. | `features/calendar/CalendarScreen.kt` (`selectDay`) |
| HOME-09g | Same | Click opens series, carrying episode target when supplied. Back can return to Library or Home according to menu/route entry. | `features/calendar/CalendarScreen.kt`; `MainAppContent.kt` |
| HOME-09h | Missing | No matching Next airing button in the month day panel on Desktop. | `features/calendar/CalendarScreen.kt` |

### HOME-10 Collection list and import

**Screenshot.** [`desktop-home-collections.jpg`](images/desktop-home-collections.jpg), `desktop-home-collection-import.jpg`, `desktop-home-collection-delete.jpg`

![Desktop: home collections](images/desktop-home-collections.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-10a | Different | Header offers Copy JSON (clipboard), and shows copy error separately. | `features/collection/CollectionManagementScreen.kt` (`CollectionManagementScreen`) |
| HOME-10b | Same | Header Import opens a dialog. | `features/collection/CollectionManagementScreen.kt` |
| HOME-10c | Same | New Collection opens the editor. | `features/collection/CollectionManagementScreen.kt` |
| HOME-10d | Different | Drag handle 36 with 20 icon, list max 720, gaps 12; dragging raises elevation to 4. | `features/collection/CollectionManagementScreen.kt` (`CollectionReorderableList`, `CollectionListItem`) |
| HOME-10e | Same | Edit button 36 with 20 icon. | `features/collection/CollectionManagementScreen.kt` (`CollectionListItem`) |
| HOME-10f | Same | Delete button 36 with 20 icon, then named delete confirmation. | `features/collection/CollectionManagementScreen.kt` |
| HOME-10g | Different | Paste JSON into 160-high field with 14 radius. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10h | Missing | No TV File import tab in this dialog. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10i | Missing | No TV URL import tab in this dialog. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10n | Missing | No separate clipboard button; paste into the import field with regular keyboard or system controls. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10j | Different | Import CTA performs validation rather than TV's separate Validate mode. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10o | Different | “JSON” placeholder in 160 dp-tall editor; max 10 lines, validation error shown as supporting text. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10p | Missing | No Downloads export file loader in this dialog. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10q | Missing | No URL input. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10r | Missing | No Fetch URL control. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10k | Same | “Import” submits valid pasted data. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10l | Same | “Cancel” dismisses without applying. | `features/collection/CollectionManagementScreen.kt` (`ImportDialog`) |
| HOME-10s | Same | Cancel dismisses collection deletion, with no collection write. | `features/collection/CollectionManagementScreen.kt` |
| HOME-10m | Same | “Delete” commits named collection removal. | `features/collection/CollectionManagementScreen.kt` |

### HOME-11 Collection and folder editors

**Screenshot.** `desktop-home-collection-editor.jpg`, `desktop-home-folder-editor.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-11a | Same | Editable row title at top. | `features/collection/CollectionEditorScreen.kt` (`CollectionEditorScreen`) |
| HOME-11b | Same | Backdrop input under title. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11c | Same | Pin above switch moves the collection relative to catalogs. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11d | Missing | TV Focus Glow setting isn't exposed on the desktop collection page. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11e | Same | Tabbed Grid view choice. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11f | Same | Rows view choice; chip gaps 8. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11g | Different | Stored Follow Layout has a Rows fallback label; no separate TV Home-style renderer in folder browse. | `features/collection/CollectionEditorScreen.kt`, `FolderDetailScreen.kt` |
| HOME-11h | Same | Show All is conditional on tabbed layout. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11i | Same | Add Folder enters folder leaf. | `features/collection/CollectionEditorScreen.kt`; `navigation/Routes.kt` (`CollectionEditorPageRoute`) |
| HOME-11j | Same | Edit uses same folder leaf with existing state. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11k | Different | Mouse drag in reordering list max 720, 12 gap. | `features/collection/CollectionEditorScreen.kt` (`FolderReorderableList`, `FolderListItem`) |
| HOME-11l | Different | Folder remove runs in editor state; it is not a separate destination. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11m | Different | Sticky bottom action “Create Collection” or “Save Changes”; 16 × 12 padding. Scroll body reserves 96 plus bottom inset. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11n | Same | Folder title field. | `features/collection/CollectionEditorScreen.kt` (folder page) |
| HOME-11o | Same | None removes cover. | `features/collection/CollectionEditorScreen.kt` (folder page) |
| HOME-11p | Same | Emoji choice sets folder cover. | `features/collection/CollectionEditorScreen.kt` (folder page) |
| HOME-11q | Same | “Image URL” selects the alternate cover mode. | `features/collection/CollectionEditorScreen.kt` (`FolderEditorPage`) |
| HOME-11ai | Same | Clicking Image URL initializes an empty value if none; the field is then shown. | `features/collection/CollectionEditorScreen.kt` (`FolderEditorPage`) |
| HOME-11r | Different | Desktop folder preview is not TV's focus-driven GIF presentation. | `features/collection/CollectionEditorScreen.kt`, `FolderDetailScreen.kt` |
| HOME-11s | Missing | No Play GIF on Focus toggle in this editor; it exposes the GIF URL field only. | `features/collection/CollectionEditorScreen.kt` (`FolderEditorPage`) |
| HOME-11t | Different | Folder cover/backdrop is rendered in desktop folder layout, including a blurred layer. | `features/collection/FolderDetailScreen.kt` (`FolderDetailScreen`) |
| HOME-11u | Different | No TV immersive hero-video behavior in the desktop folder route. | `features/collection/FolderDetailScreen.kt` |
| HOME-11v | Different | Desktop folder header uses its folder identity rather than TV immersive title logo. | `features/collection/FolderDetailScreen.kt` |
| HOME-11w | Same | Poster shape uses portrait tiles. | `features/collection/FolderDetailScreen.kt` (`toNuvioPosterShape`) |
| HOME-11x | Same | Wide shape uses landscape tiles. | `features/collection/FolderDetailScreen.kt` (`toNuvioPosterShape`) |
| HOME-11y | Same | Square shape uses square tiles. | `features/collection/FolderDetailScreen.kt` (`toNuvioPosterShape`) |
| HOME-11z | Different | Card layout is derived from Desktop folder cover/title controls. | `features/home/components/HomeCollectionRowSection.kt` |
| HOME-11aa | Same | Add Catalog opens nested catalog picker. | `features/collection/CollectionEditorScreen.kt` (`CatalogPickerScreen`) |
| HOME-11ab | Same | Add TMDB Source opens nested TMDB picker. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-11ac | Same | Add Trakt Source opens nested Trakt picker. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-11ad | Same | Edit opens relevant source picker or genre sheet. | `features/collection/CollectionEditorScreen.kt` (`GenrePickerSheet`) |
| HOME-11ae | Different | Desktop row reordering is pointer-oriented. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11af | Same | Remove source removes it from this folder draft. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11aj | Different | Back/close disposes the nested editor page; not the TV Cancel header action. | `features/collection/CollectionEditorScreen.kt` (`FolderEditorPage`); `MainAppContent.kt` |
| HOME-11ag | Same | Save folder returns to collection editor. | `features/collection/CollectionEditorScreen.kt` |
| HOME-11ah | Different | Nested editor navigation disposes the active editor page through its typed child route. Check on screen: escape handling with a dirty child draft. | `features/collection/CollectionEditorScreen.kt` (`disposeCollectionEditorPage`); `MainAppContent.kt` |
| HOME-11ak | Missing | No matching Save button in a TV-style unsaved dialog. The folder editor has its own save action. | `features/collection/CollectionEditorScreen.kt` (`FolderEditorPage`) |
| HOME-11al | Missing | No separate cancel action for this folder removal; the list control calls removal directly on the draft. | `features/collection/CollectionEditorScreen.kt` (`FolderReorderableList` call) |
| HOME-11am | Missing | No second Delete click; direct draft removal is committed only when saving the parent collection. | `features/collection/CollectionEditorScreen.kt` (`FolderReorderableList` call) |

### HOME-12 Folder source pickers

**Screenshot.** `desktop-home-folder-sources.jpg`, `desktop-home-folder-tmdb.jpg`, `desktop-home-folder-trakt.jpg`, `desktop-home-folder-genre.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-12a | Same | Click catalog result to add source. | `features/collection/CollectionEditorScreen.kt` (`CatalogPickerScreen`) |
| HOME-12b | Same | Genre opens a modal bottom sheet, then applies selected genre. | `features/collection/CollectionEditorScreen.kt` (`GenrePickerSheet`) |
| HOME-12c | Same | TMDB public list form. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12d | Same | TMDB network form. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12e | Same | TMDB collection lookup. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12f | Same | TMDB production-company lookup. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12g | Same | TMDB person form. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12h | Same | TMDB director form. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12i | Same | TMDB Discover builder. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12j | Same | Display title overrides the source name. | `features/collection/CollectionEditorScreen.kt` |
| HOME-12k | Same | Trakt list field and search. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12l | Same | Movie filter. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12m | Same | Series filter. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12n | Same | Both filter. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12o | Same | List order by rank. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12p | Same | Recently added order. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12q | Same | Title order. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12r | Same | Released order. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12s | Same | Popular order. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12t | Same | Votes order. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12u | Same | Ascending. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12v | Same | Descending. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12w | Same | Search loads matching results for nonblank Trakt input. The button is clickable with empty input. | `features/collection/CollectionEditorScreen.kt` |
| HOME-12x | Different | Trakt Add Source/Save Source disabled when input is blank; a selected search result adds directly. TMDB Add Source disabled only when the mode requires an ID and input is blank; nonblank invalid ID is validated on click; Custom needs no ID. | `features/collection/CollectionEditorScreen.kt` |
| HOME-12y | Same | Save Source updates existing source. | `features/collection/CollectionEditorScreen.kt` |
| HOME-12aa | Same | “Presets”: shows ready-made sources. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ab | Same | “Marvel Studios”: adds movie company source `420`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12ac | Same | “Walt Disney Pictures”: adds movie company source `2`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12ad | Same | “Pixar”: adds movie company source `3`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12ae | Same | “Lucasfilm”: adds movie company source `1`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12af | Same | “Warner Bros.”: adds movie company source `174`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12ag | Same | “Netflix”: adds series network source `213`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12ah | Same | “HBO”: adds series network source `49`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12ai | Same | “Disney+”: adds series network source `2739`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12aj | Same | “Prime Video”: adds series network source `1024`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12ak | Same | “Hulu”: adds series network source `453`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12al | Same | “Apple TV+”: adds series network source `2552`. | `features/collection/TmdbCollectionSourceResolver.kt` (`presets`) |
| HOME-12am | Same | “Public TMDB list”: enter a public list URL or numeric ID. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12an | Same | “Network ID”: enter network ID or URL. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ao | Same | “Collection ID”: enter a collection name to search, or an ID. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ap | Same | “Production company name, ID, or URL”: enter a name to search or an ID/URL to add. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12aq | Same | “Person ID”: enter person ID/URL; source uses cast credits. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ar | Same | “Person ID”: enter person ID/URL; source uses director credits. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12as | Same | “Search”: fetches company result cards. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12at | Same | “Company name”: adds company source for selected type(s) with current sort/filters; subtitle Production and origin country. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12au | Same | “Search”: fetches movie collection results. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12av | Same | “Collection name”: adds movie franchise source with current sort. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12aw | Same | “Movie”: selects movies only. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ax | Same | “Series”: selects series only. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ay | Same | “Both”: builds separate Movie and Series sources; suffixes display titles. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12az | Different | List and Collection retain Original, with no sort chip in these modes. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ba | Same | “Popular”: sorts by popularity descending. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bb | Different | “Top Rated” sorts by vote average descending; shown for Production, Network, Person, Director and Custom only. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bc | Different | “Most Voted” sorts by vote count descending; shown for Production, Network, Person, Director and Custom only. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bd | Different | “Recent” sorts by air date descending for Series only, otherwise release date descending. Same visibility as Top Rated. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12be | Same | “Action”: writes `28` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bf | Same | “Adventure”: writes `12` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bg | Same | “Animation”: writes `16` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bh | Same | “Comedy”: writes `35` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bi | Same | “Horror”: writes `27` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bj | Same | “Sci-Fi”: writes `878` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bk | Same | “Drama”: writes `18` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bl | Same | “Crime”: writes `80` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bm | Same | “Sci-Fi”: writes `10765` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bn | Same | “Reality”: writes `10764` into Genre IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bo | Same | “Genre IDs”: includes these TMDB genre IDs; comma = AND, pipe = OR. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bp | Same | “Excluded genre IDs”: excludes titles with specified genres. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bq | Same | “Release or air date from”: sets inclusive lower date bound in YYYY-MM-DD. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12br | Same | “Release or air date to”: sets inclusive upper date bound in YYYY-MM-DD. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bs | Same | “Minimum rating”: sets minimum rating; help says 0–10; nonnumeric becomes unset. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bt | Same | “Maximum rating”: sets maximum rating; help says 0–10; nonnumeric becomes unset. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bu | Same | “Minimum votes”: sets integer vote-count floor; noninteger becomes unset. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bv | Same | “English”: writes `en` into Original language. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bw | Same | “Korean”: writes `ko` into Original language. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bx | Same | “Japanese”: writes `ja` into Original language. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12by | Same | “Hindi”: writes `hi` into Original language. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12bz | Same | “Spanish”: writes `es` into Original language. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ca | Same | “Original language”: sets provider language filter using a two-letter code. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cb | Same | “United States”: writes `US` into Origin country. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cc | Same | “Korea”: writes `KR` into Origin country. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cd | Same | “Japan”: writes `JP` into Origin country. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ce | Same | “India”: writes `IN` into Origin country. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cf | Same | “United Kingdom”: writes `GB` into Origin country. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cg | Same | “Origin country”: sets provider origin filter; use a two-letter country code. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ch | Same | “Superhero”: writes `9715` into Keyword IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ci | Same | “Based on Novel”: writes `818` into Keyword IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cj | Same | “Time Travel”: writes `4379` into Keyword IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ck | Same | “Space”: writes `9882` into Keyword IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cl | Same | “Keyword IDs”: includes specified keyword IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cm | Same | “Excluded keyword IDs”: excludes specified keyword IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cn | Same | “Marvel”: writes `420` into Company IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12co | Same | “Disney”: writes `2` into Company IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cp | Same | “Pixar”: writes `3` into Company IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cq | Same | “Lucasfilm”: writes `1` into Company IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cr | Same | “Warner Bros.”: writes `174` into Company IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cs | Same | “Company IDs”: includes specified company IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12ct | Same | “Excluded company IDs”: excludes specified company IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cu | Same | “Netflix”: writes `213` into Network IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cv | Same | “HBO”: writes `49` into Network IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cw | Same | “Disney+”: writes `2739` into Network IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cx | Same | “Prime Video”: writes `1024` into Network IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cy | Same | “Hulu”: writes `453` into Network IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12cz | Same | “Network IDs”: sets TMDB network IDs; provider applies to series. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12da | Same | “Year”: sets integer year; help says four digits; noninteger becomes unset. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12db | Same | “Netflix”: writes `8` into Watch provider IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dc | Same | “Prime Video”: writes `119` into Watch provider IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dd | Same | “Disney+”: writes `337` into Watch provider IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12de | Same | “Apple TV+”: writes `350` into Watch provider IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12df | Same | “Hulu”: writes `15` into Watch provider IDs. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dg | Same | “Watch provider IDs”: includes selected availability IDs in the chosen region; comma = AND, pipe = OR. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dh | Same | “Excluded watch provider IDs”: excludes selected availability IDs in the chosen region. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12di | Same | “United States”: writes `US` into Watch region. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dj | Same | “United Kingdom”: writes `GB` into Watch region. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dk | Same | “Canada”: writes `CA` into Watch region. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dl | Same | “Australia”: writes `AU` into Watch region. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dm | Same | “Germany”: writes `DE` into Watch region. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12dn | Same | “Watch region”: sets availability region with an ISO two-letter country code. | `features/collection/CollectionEditorScreen.kt` (`TmdbSourcePickerScreen`) |
| HOME-12do | Same | “List title”: adds resolved public list for selected type(s), with current sort/direction. | `features/collection/CollectionEditorScreen.kt` (`TraktSourcePickerScreen`) |
| HOME-12dp | Different | No Done action. Click a catalog to stage or remove its source immediately; use header Back to return with the draft intact. | `features/collection/CollectionEditorScreen.kt` (`CatalogPickerScreen`) |
| HOME-12dq | Different | Desktop uses picker header back/navigation. It does not submit. | `features/collection/CollectionEditorScreen.kt` |

### HOME-13 Folder browse

**Screenshot.** `desktop-home-folder-tabs.jpg`, `desktop-home-folder-rows.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| HOME-13a | Different | All is first only with Show All on and 2+ sources. Recomputes round-robin across current provider contents, deduplicating by `type:id`; when the merge is empty the first provider error wins after loading ends. | `features/collection/FolderDetailRepository.kt` (`rebuildAllTab`); `features/collection/FolderDetailScreen.kt` (`TabbedGridContent`) |
| HOME-13b | Different | Click selects source. Desktop fixes grid cell width from poster setting with `GridCells.FixedSize`, not mobile breakpoint columns; gaps 12 dp horizontal and 18 dp vertical; top inset 8 dp and safe bottom 18 dp. Missing folder shows “Folder not found”; selected tab with zero items shows loading first, then source error or “No items found”. | `features/collection/FolderDetailScreen.kt` (`TabbedGridContent`, `EmptyMessage`) |
| HOME-13c | Different | Both Rows and Follow Layout render `RowsContent` on Desktop, not the TV Home variant. Sections limit to populated sources. “No items found” when none exist after load. Rows 16 dp apart, safe bottom 18 dp. Catalog heading can expand to full Catalog route. | `features/collection/FolderDetailScreen.kt` (`FolderDetailScreen`, `RowsContent`); `features/collection/FolderDetailRepository.kt` (`getCatalogSectionsForRows`) |
| HOME-13d | Same | Click poster opens Details. Controller scroll integration covers grid and rows list. Back is in the app header when native navigation is not used. | `features/collection/FolderDetailScreen.kt`; `MainAppContent.kt` |
| HOME-13f | Different | Secondary click/long press opens poster menu through the poster callback. | `features/collection/FolderDetailScreen.kt` (`TabbedGridContent`, `RowsContent`); `MainAppContent.kt` |
| HOME-13e | Different | No Load More end card. At `lastVisible >= totalItems − 6`, pages selected tab if allowed and no page load active; pagination spinner 28 dp with 8 dp vertical padding. Row header goes to Catalog instead of paging the row. | `features/collection/FolderDetailScreen.kt` (`TabbedGridContent`, `RowsContent`, `PaginationLoadingFooter`) |

## Desktop only

### D-HOME-01 Poster hover preview

**What it's for.** Expands a hovered poster into a separate detail card without opening a route.
**Opens from.** Hovering a supported poster while Hover Preview is enabled; leaving both origin and preview dismisses.
**Screenshot.** [`desktop-home-hover.jpg`](images/desktop-home-hover.jpg), `desktop-home-hover-trailer.jpg`

![Desktop: home hover](images/desktop-home-hover.jpg)
**Layout.** Width 420. Artwork/title/logo over metadata, description and action footer; logo box 180 × 52. Pane follows the source anchor with visible-window bounds. Enter 260 ms, exit 170 ms.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-HOME-01a | Artwork | Preview backdrop or trailer | Updates while hovered | Preview open |
| D-HOME-01b | Title action | Title/hero information | Click opens details | Preview open |
| D-HOME-01c | Watched | Watched/unwatched icon | Toggles current watched state | Preview actions |
| D-HOME-01d | Library | Saved/not saved icon | Toggles save | Preview actions |

**States.** Missing logo falls back to title. Trailer resolution can leave static art; dismiss waits 120 ms to let the pointer cross the gap.
**Remote / keyboard.** Mouse hover activates; route actions remain clickable and ordinary keyboard navigation doesn't require preview.
**Rules.** Trailer extraction debounces 1000 ms; fade 480 ms. Pointer leave and selecting a route are different events.
**Settings that change it.** Hover Preview enabled and opening delay; hover trailer and its audio/playback options.
**Code.** `features/home/components/HomePosterHoverPreview.kt` (`HomePosterHoverPreview`, `HomePosterHoverPreviewActiveHost`, `HomePosterPreviewCard`), `HomePosterHoverTrailer.kt` (`HomePosterHoverTrailer`, `resolveHomePosterHoverTrailerPlaybackSource`).

### D-HOME-02 Speech language picker and permission feedback

**What it's for.** Sets speech-recognition language independently from the visible app language.
**Opens from.** Search voice controls, or voice-language Settings row. Cancel returns to query/settings without saving.
**Screenshot.** `desktop-home-voice-languages.jpg`, `desktop-home-voice-permission.jpg`
**Layout.** Search language chip 40 high, radius 20, label width 56–120, focus border 2 or idle border 1; dialog max 560, list max 340 with 10 gaps.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-HOME-02a | Microphone | Start or Stop voice search | Starts/stops the recognizer | Platform voice controls |
| D-HOME-02b | Language chip | Auto or selected language | Cycles selected languages | Voice controls |
| D-HOME-02c | Picker arrow | Voice Search Languages | Opens selection list | Voice controls |
| D-HOME-02d | Language | Device default and supported languages | Adds/removes chosen language | Picker |
| D-HOME-02e | Save | “Save” | Saves profile language selections | Picker |
| D-HOME-02f | Cancel | “Cancel” | Leaves without applying | Picker |
| D-HOME-02g | Open Settings | Permission action | Opens OS permission settings page | Error has a known privacy page |
| D-HOME-02h | Close | “Close” | Clears current voice message | Error displayed |

**States.** Unsupported language, microphone permission, speech permission, online speech privacy, no microphone, unavailable and recognition failure each select their own message. Never overwrite manual query on a failed attempt.
**Remote / keyboard.** Tab/mouse reach chip, arrow, options and actions; Escape/dismiss leaves the picker.
**Rules.** Supported recognizer locales come from OS. Chosen list and active language persist per profile via `languages`; Auto uses device language.
**Settings that change it.** Voice Search Languages, platform recognizer capabilities, permissions.
**Code.** `desktopMain:features/search/VoiceSearchControls.desktop.kt` (`ProfileVoiceSearchControls`), `VoiceSearchLanguagePicker.kt` (`VoiceSearchLanguageChip`, `VoiceSearchLanguageDialog`), `VoiceSearchLanguageDataStore.kt`, `VoicePrivacySettings.kt`.

### D-HOME-03 Home catalog ordering and hero sources

**What it's for.** Changes which catalog/collection rows appear and which can fill Desktop's hero.
**Opens from.** Home settings and Catalogs settings leaves; Back returns to Settings.
**Screenshot.** `desktop-home-row-settings.jpg`, `desktop-home-hero-sources.jpg`
**Layout.** Standard settings leaf with scrollable entries; row labels and enabled state come from the catalog settings repository.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-HOME-03a | Row enable | Available catalog/collection | Switches visibility | Catalog settings |
| D-HOME-03b | Row order | Ordered entries | Changes saved row order | Catalog settings |
| D-HOME-03c | Custom title | Row display title | Renames heading without changing source identity | Editable row |
| D-HOME-03d | Hero source | Chosen eligible catalog | Feeds top carousel | Hero source selection |

**States.** If installed providers expose no eligible rows, Home shows no-source/empty state instead of retained old IDs as placeholders.
**Remote / keyboard.** Mouse opens Settings actions and reorders where a draggable row is used; Back restores Settings.
**Rules.** At most two hero source selections. New rows get order after existing entries rather than erasing custom order. Repository keeps stable keys across display-name changes.
**Settings that change it.** Profile-specific catalog preferences and enabled provider addons.
**Code.** `features/settings/SettingsFullScreenPages.kt` (`HomescreenSettingsScreen`, `CatalogsSettingsScreen`, `SyncHomeCatalogSettings`), `features/home/HomeCatalogSettingsRepository.kt` (`HERO_SOURCE_SELECTION_LIMIT`, catalog-order normalization), `HomeCatalogSettingsSyncService.kt`.

## Route and overlay check

`TabsRoute` Home, Search, Library → HOME-01–08; `CatalogRoute` → HOME-05; Calendar tab/`CalendarRoute` → HOME-09; `CollectionsRoute`, `CollectionEditorRoute`, nested `CollectionEditorPageRoute`, `FolderDetailRoute` → HOME-10–13; `HomescreenSettingsRoute` / `CatalogsSettingsRoute` → D-HOME-03. Poster/watching action sheet and tracking list picker → HOME-02/03; Library management → HOME-07; Cloud file chooser → HOME-08; collection import/copy/delete and genre picker → HOME-10/12; pointer preview and speech dialog → D-HOME-01/02. Live television and On Demand root routes are separate from the app's search-result rows.

## Still to check

- HOME-01–03 — Verify remaining hover/context actions, play availability and scroll restoration across layout and input variants.
- HOME-10–12 — Verify remaining per-mode TMDB/Trakt defaults, quick chips, edit-vs-add behavior and empty/error copy; not all “Same” rows were audited.
- HOME-11ah — Check on screen: Escape from a dirty nested editor.
