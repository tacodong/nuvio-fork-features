# Home, Search and Library — Samsung and LG

Source `7314b70d` (1.12.0). The biggest differences are no Downloads, no collection import or export, no On Demand search or search suggestions, no Retry or empty messages on Home, Search and Discover, and no NuTube row on Home.

### HOME-01 Home: Classic, Grid and Modern

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-01a | Check on screen | Modern's hero follows the focused card. On Classic and Grid the hero is a carousel with dots that changes by itself every 10 seconds; compare with the TV. | `js/ui/screens/home/homeScreenMethods-04-get-hero-focus-delay.js` (`startHeroRotation`) |
| HOME-01b | Same | Shown when Continue Watching is on and has entries. | `js/ui/screens/home/homeScreenMethods-23-render.js` (`render`) |
| HOME-01c | Same | A collection row appears when it has folders; pinned collections go above catalogs. | `js/ui/screens/home/homeScreenMethods-22-pick-initial-hero.js` (`sortAndFilterRows`) |
| HOME-01d | Same | Enabled, populated catalogs make one row each. | `js/ui/screens/home/homeScreenMethods-22-pick-initial-hero.js` (`sortAndFilterRows`) |
| HOME-01e | Same | Classic shows See All with another page or at least 15 titles, Grid when the row holds more than its slots; Modern loads more in the row near its end. | `js/ui/screens/home/homeScreenHelpers-13-continue-watching-stream-params.js` (`renderLegacyCatalogRowsMarkup`) |
| HOME-01f | Check on screen | Live TV rows exist and are off until turned on. No code that hides them in Modern until focused was found. | `js/livetv/home/homeLiveRowsController.js` (`HomeLiveRows`) |
| HOME-01g | Missing | There is no NuTube row for Home. |  |
| HOME-01h | Same | Premieres from the library with a 7-day window, dismissed and already-shown titles left out. | `js/ui/screens/home/libraryPremieres.js` (`buildLibraryPremiereCards`) |
| HOME-01i | Missing | Home has no Retry button and no empty or error messages (no add-ons, no catalog add-ons, no catalogs). It only retries failed rows by itself. |  |

### HOME-02 Continue Watching and options

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-02a, HOME-02b | Same | Resume and next-up cards with progress and premiere, new season and upcoming badges. | `js/ui/screens/home/homeScreenHelpers-08-partition-continue-watching-rows.js` (`partitionContinueWatchingRows`) |
| HOME-02c | Same | "Go to details", first in the menu (not for cloud files). | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getContinueWatchingMenuOptions`) |
| HOME-02f, HOME-02g, HOME-02h | Missing | No downloads and no "Not today" snooze. |  |
| HOME-02i | Same | "Play manually" when automatic stream selection is in effect. | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getContinueWatchingMenuOptions`) |
| HOME-02j | Same | "Start from beginning" on in-progress entries. | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getContinueWatchingMenuOptions`) |
| HOME-02e | Same | "Mark as watched", left out for cloud files and unaired next-up. | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getContinueWatchingMenuOptions`) |
| HOME-02d | Same | "Remove" takes the entry out of Continue Watching. | `js/ui/screens/home/homeScreenMethods-09-toggle-continue-watching-watched.js` (`removeContinueWatchingItem`) |

### HOME-03 Home title options, list picker and tracking removal

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-03a | Same | "Go to details" in a menu with the subtitle "Title actions". | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getPosterHoldMenuOptions`) |
| HOME-03b | Missing | Fork cards on Home, such as Live TV channels, have no hold menu with "Remove from Home". |  |
| HOME-03c | Different | Only Continue Watching cards can be removed, with the button "Remove". The title menu never offers it. | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getContinueWatchingMenuOptions`) |
| HOME-03d, HOME-03e | Missing | No downloads. |  |
| HOME-03f, HOME-03g, HOME-03h | Same | "Add to library", "Remove from library" and "Manage Lists". | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getPosterHoldMenuOptions`) |
| HOME-03i, HOME-03j | Same | Mark as watched or unwatched for movies and series. | `js/ui/screens/home/homeScreenMethods-06-get-hero-source-from-focus-state.js` (`getPosterHoldMenuOptions`) |
| HOME-03m | Missing | Only the active library source's lists are shown; there is no provider column. |  |
| HOME-03k | Same | Ticks change on screen only until Save. | `js/ui/components/posterOptionsMenu.js` (`getPosterListPickerOptions`) |
| HOME-03n | Different | The button stays "Save" (no "Saving…"). | `js/ui/components/posterOptionsMenu.js` (`getPosterListPickerOptions`) |
| HOME-03l | Different | No separate confirmation dialog. For Simkl the picker shows a warning and the button "Remove status and clear Simkl history", in English only. | `js/ui/screens/home/homeScreenMethods-07-mount-continue-watching-dialog.js` (`activatePosterListPickerOption`) |
| HOME-03o | Missing | There is no Cancel button; Back closes the picker. |  |

### HOME-04 Search, keyboard and recent searches

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-04a | Same | "Search movies & series". | `js/ui/screens/search/searchScreenMethods-03-render-recent-searches.js` (`render`) |
| HOME-04b | Missing | The wording is not there, and the app has no On Demand search. |  |
| HOME-04c | Different | Search opened from the guide looks for Live TV only but the field still says "Search movies & series". | `js/ui/screens/search/searchScreenMethods-03-render-recent-searches.js` (`render`) |
| HOME-04d | Missing | No On Demand in this app. |  |
| HOME-04e | Same | A clear button appears once text is entered. | `js/ui/screens/search/searchScreenMethods-03-render-recent-searches.js` (`render`) |
| HOME-04f | Missing | No microphone button on the TV. Code exists but it is only shown in a desktop browser; on TV, voice comes from the system keyboard if it has it. |  |
| HOME-04g | Same | Discover button when Discover is set to be inside Search. | `js/ui/screens/search/searchScreenMethods-06-activate-action-node.js` (`activateActionNode`) |
| HOME-04h | Missing | No search suggestions. |  |
| HOME-04i | Same | "Recent searches", up to 8. | `js/ui/screens/search/searchScreenMethods-03-render-recent-searches.js` (`renderRecentSearches`) |
| HOME-04j | Different | Each entry can be removed; only the screen-reader label differs ("Close {query}"). | `js/ui/screens/search/searchScreenMethods-03-render-recent-searches.js` (`renderRecentSearches`) |
| HOME-04k | Same | "Clear history". | `js/ui/screens/search/searchScreenMethods-05-ensure-header-visible.js` (`clearSearchHistory`) |
| HOME-04l | Same | One row per catalog with "from {add-on}", filled as answers arrive. | `js/ui/screens/search/searchScreenMethods-02-load-discover-rows.js` (`renderRows`) |
| HOME-04m | Different | Channel cards with what is on now or next, and locked channels ask for the PIN. The Live TV row is always first; there is no section order setting. | `js/livetv/search/liveTvSearchRow.js` (`createLiveTvSearchMethods`) |
| HOME-04n | Missing | No On Demand in this app. |  |
| HOME-04o | Missing | A catalog that fails is left out. No "Retry" and no "Search failed" message. |  |

### HOME-05 Discover and catalog grid

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-05a | Same | "Type" picker built from the add-ons' catalog types. | `js/ui/screens/search/discoverScreenMethods-01-clear-closing-picker.js` (`updateCatalogOptions`) |
| HOME-05b | Different | Choosing works the same, but the chosen catalog is not remembered for the next visit: it starts again at movies and the first catalog. | `js/ui/screens/search/discoverScreenMethods-01-clear-closing-picker.js` (`mount`) |
| HOME-05c, HOME-05f | Same | "Genre" from the catalog's options, with "Default" first. | `js/ui/screens/search/discoverScreenMethods-01-clear-closing-picker.js` (`updateGenreOptions`) |
| HOME-05d | Same | Opens Details; holding OK opens the title menu. | `js/ui/screens/search/discoverScreenMethods-03-open-picker-menu.js` (`openPosterOptionsMenu`) |
| HOME-05e | Different | No "Load more" card: the next page loads by itself within 10 titles of the end. Discover also ignores Hide Unreleased. | `js/ui/screens/search/discoverScreenMethods-02-reload-items.js` (`shouldAutoLoadMore`) |
| HOME-05g | Missing | No "Retry": a failed page just stops further loading. |  |

### HOME-06 Saved Library and filters

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-06a, HOME-06b | Same | "Saved" and "Cloud" buttons. | `js/ui/screens/library/libraryScreenMethods-02-render-picker-groups.js` (`renderViewModeTabs`) |
| HOME-06c | Different | "Servers" is always shown, even with no server set up. It lists each server's libraries as buttons that open a grid. | `js/ui/screens/library/libraryScreenMethods-02-render-picker-groups.js` (`renderLibraryContentArea`) |
| HOME-06d, HOME-06e | Same | "List" (when there are lists) and "Type". | `js/ui/screens/library/libraryScreenMethods-02-render-picker-groups.js` (`renderPickerGroups`) |
| HOME-06f | Different | Trakt and Simkl call it "Trakt Order" (also wrong for Simkl); only MDBList says "Provider Order". | `js/ui/screens/library/libraryController.js` (`LIBRARY_SORT_OPTIONS`) |
| HOME-06g, HOME-06h, HOME-06i, HOME-06j, HOME-06k, HOME-06l | Same | Same sorts, with Released only for MDBList. | `js/ui/screens/library/libraryController.js` (`sortForState`) |
| HOME-06m, HOME-06n, HOME-06o, HOME-06p, HOME-06q | Same | Genre, Year and Watched (All, Watched, Unwatched). | `js/ui/screens/library/libraryScreenMethods-02-render-picker-groups.js` (`renderPickerGroups`) |
| HOME-06r | Same | "Manage Lists" for Trakt and MDBList. | `js/ui/screens/library/libraryScreenMethods-03-update-rendered-library-content.js` (`renderActions`) |
| HOME-06s | Check on screen | "Sync" is shown only for Trakt and MDBList, not for the local or Simkl library. The Android condition is not specific enough to compare. | `js/ui/screens/library/libraryScreenMethods-03-update-rendered-library-content.js` (`renderActions`) |
| HOME-06t | Missing | No Downloads. |  |

### HOME-07 Manage Lists, editor and delete

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-07a, HOME-07b, HOME-07c, HOME-07d, HOME-07e, HOME-07f, HOME-07g | Same | Personal lists with Create, Edit, Move Up and Down (Trakt only), Delete and Close. | `js/ui/screens/library/libraryScreenMethods-03-update-rendered-library-content.js` (`renderManageListsDialog`) |
| HOME-07h, HOME-07i, HOME-07j, HOME-07m, HOME-07n, HOME-07o | Same | Name, Description (not for MDBList) and privacy, Private by default; MDBList offers Private and Public. | `js/ui/screens/library/libraryScreenMethods-03-update-rendered-library-content.js` (`renderListEditorDialog`) |
| HOME-07k | Same | "Save" or "Saving…". | `js/ui/screens/library/libraryScreenMethods-03-update-rendered-library-content.js` (`renderListEditorDialog`) |
| HOME-07l | Same | "Delete" only; Back cancels. For MDBList the text names MDBList and the list instead of Trakt. | `js/ui/screens/library/libraryScreenMethods-03-update-rendered-library-content.js` (`renderDeleteDialog`) |

### HOME-08 Cloud Library, file and player pickers

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-08a, HOME-08b, HOME-08c, HOME-08d, HOME-08e, HOME-08f | Same | Provider and type filters; each option also shows a count. | `js/ui/screens/library/libraryController.js` (`getPickerOptions`) |
| HOME-08g, HOME-08h | Same | "Search cloud library" matches item and file names; "Clear search". | `js/ui/screens/library/libraryScreenMethods-02-render-picker-groups.js` (`renderCloudActions`) |
| HOME-08i | Different | "Refresh cloud library" is greyed while refreshing and does not change to "Syncing…". | `js/ui/screens/library/libraryScreenMethods-02-render-picker-groups.js` (`renderCloudActionButtons`) |
| HOME-08j | Same | Name, provider, type, status, size and file count; one file plays at once. | `js/ui/screens/library/libraryScreenMethods-02-render-picker-groups.js` (`renderCloudLibraryContent`) |
| HOME-08k | Different | File rows show name and size, with no "Play file" text. | `js/ui/screens/library/libraryScreenMethods-03-update-rendered-library-content.js` (`renderCloudFilePickerDialog`) |
| HOME-08l, HOME-08m | Not applicable | There is no player question: cloud files always play in the app's own player, and Android external players do not exist on these TVs. |  |

### HOME-09 Calendar: month, agenda and day panel

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-09a, HOME-09b | Same | "Month" (default) and "Agenda", remembered. | `js/ui/screens/calendar/calendarScreenMethods-03-render.js` (`renderCalendarHeader`) |
| HOME-09c, HOME-09d, HOME-09e | Same | Previous and next month within the same limits, and "Today". | `js/ui/screens/calendar/calendarScreenMethods-03-render.js` (`renderMonthView`) |
| HOME-09f | Same | Focus picks the date; OK moves into the day panel. | `js/ui/screens/calendar/calendarScreenMethods-01-lifecycle.js` (`handleCalendarFocusIn`) |
| HOME-09g | Same | Art, show, episode and status; opens that episode's show. | `js/ui/screens/calendar/calendarScreenMethods-02-data.js` (`openCalendarEpisode`) |
| HOME-09h | Same | "Next: {date}" on an empty day. | `js/ui/screens/calendar/calendarScreenMethods-03-render.js` (`renderCalendarDayPanel`) |

### HOME-10 Collection list, import, export and delete

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-10a, HOME-10b | Missing | No "Export File" or "Import". Collections can arrive only by account sync or by making them here. |  |
| HOME-10c, HOME-10d, HOME-10e, HOME-10f | Same | New Collection, reorder with Done, edit and delete. | `js/ui/screens/collection/collectionsScreen.js` (`render`) |
| HOME-10g, HOME-10h, HOME-10i, HOME-10n, HOME-10j, HOME-10o, HOME-10p, HOME-10q, HOME-10r, HOME-10k, HOME-10l | Missing | There is no import screen: no paste, file or URL import. |  |
| HOME-10s | Different | "Cancel" is there, but the dialog starts on "Delete", not on "Cancel". | `js/ui/screens/collection/collectionsScreen.js` (`confirmDelete`) |
| HOME-10m | Same | "Delete" removes the collection and its folders. | `js/ui/screens/collection/collectionsScreen.js` (`confirmDelete`) |

### HOME-11 Collection editor, folders and dismiss prompts

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-11a, HOME-11b, HOME-11c | Same | Row Title, Backdrop Image and Pin Above Catalogs (off). | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| HOME-11d | Different | The "Focus Glow" switch is saved but nothing on screen uses it. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): the highlighted card glows in Modern and Grid, in a color made from its name instead of its artwork. | `js/ui/screens/home/homeScreenHelpers-05-normalize-collection-folder-item.js` (`normalizeCollectionFolderItem`) |
| HOME-11e, HOME-11f, HOME-11g, HOME-11h | Same | Tabs (default), Rows, Follow Home Layout, and Show "All" Tab (on). | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| HOME-11i, HOME-11j, HOME-11k, HOME-11l, HOME-11m | Same | Add, edit, reorder and delete folders; Save needs a title and a folder. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| HOME-11n, HOME-11o | Same | Folder Title (blank becomes "Untitled") and no cover. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| HOME-11p | Different | Choosing Emoji sets a film-clapper emoji at once; a second button opens the emoji picker. | `js/ui/screens/collection/collectionEditorScreen.js` (`cycleCoverMode`) |
| HOME-11q, HOME-11ai, HOME-11r, HOME-11s, HOME-11t, HOME-11u, HOME-11v | Same | Image URL with preview, Focus GIF and its switch (on), hero backdrop, hero video and title logo. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| HOME-11w | Different | Poster can be chosen, but a new folder starts as Square instead of Poster. | `js/core/collections/collectionEditorModel.js` (`createEmptyFolderDraft`) |
| HOME-11x, HOME-11y, HOME-11z | Same | Wide, Square and Hide Title (off). | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| HOME-11aa, HOME-11ab, HOME-11ac, HOME-11ad, HOME-11ae, HOME-11af | Same | Add add-on catalog, TMDB source or Trakt list; edit, reorder and remove sources. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| HOME-11aj | Different | A "Back" row at the bottom instead of "Cancel" in the header; it still asks about unsaved changes. | `js/ui/screens/collection/collectionEditorScreen.js` (`requestFolderExit`) |
| HOME-11ag | Different | A folder can be saved with no sources. | `js/ui/screens/collection/collectionEditorScreen.js` (`saveFolder`) |
| HOME-11ah, HOME-11ak | Same | Unsaved prompt with Save and Cancel (discard); Back keeps editing. | `js/ui/screens/collection/collectionEditorScreen.js` (`openUnsavedDialog`) |
| HOME-11al, HOME-11am | Same | "Delete Folder?" with Delete and Cancel. It starts on Delete. | `js/ui/screens/collection/collectionEditorScreen.js` (`confirmDeleteFolder`) |

### HOME-12 Folder source pickers

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-12a | Same | Catalog rows that can be ticked on and off. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderCatalogPicker`) |
| HOME-12b | Different | "All genres" is offered even when the catalog requires a genre. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderGenrePicker`) |
| HOME-12c, HOME-12d, HOME-12e, HOME-12f, HOME-12g, HOME-12h, HOME-12i | Different | All seven modes are there, listed downwards. A typed ID and display title are kept when the mode changes, instead of being cleared. | `js/ui/screens/collection/collectionEditorScreen.js` (`activateFocused`) |
| HOME-12j, HOME-12k | Same | Display title and Trakt list fields. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTraktPicker`) |
| HOME-12l, HOME-12m, HOME-12n, HOME-12o, HOME-12p, HOME-12q, HOME-12r, HOME-12s, HOME-12t, HOME-12u, HOME-12v | Same | Movie, Series, Both (on), the six sorts (List Order first) and Ascending or Descending. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTraktPicker`) |
| HOME-12w | Different | "Search" only searches list names (an ID or URL is resolved by Add Source). Searching with nothing typed shows a TMDB studio example. | `js/ui/screens/collection/collectionEditorScreen.js` (`searchTrakt`) |
| HOME-12x, HOME-12y, HOME-12aa | Same | Add Source, Save Source, and Presets as the starting mode. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| HOME-12ab, HOME-12ac, HOME-12ad, HOME-12ae, HOME-12af, HOME-12ag, HOME-12ah, HOME-12ai, HOME-12aj, HOME-12ak, HOME-12al | Same | The same eleven presets and numbers. | `js/core/collections/collectionEditorModel.js` (`createTmdbSourceState`) |
| HOME-12am, HOME-12an, HOME-12ao, HOME-12ap, HOME-12aq, HOME-12ar, HOME-12as | Same | The same ID fields per mode, and company search. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| HOME-12at | Same | Company results show name and country. | `js/ui/screens/collection/collectionEditorScreen.js` (`addTmdbResult`) |
| HOME-12au, HOME-12av | Same | Collection search and results. | `js/ui/screens/collection/collectionEditorScreen.js` (`searchTmdb`) |
| HOME-12aw, HOME-12ax, HOME-12ay | Same | A Type row and a Both switch; Both makes a Movies and a Series source. | `js/core/collections/collectionEditorModel.js` (`buildTmdbSourcesFromState`) |
| HOME-12az, HOME-12ba, HOME-12bb, HOME-12bc, HOME-12bd | Same | The same sorts and defaults for each mode. | `js/core/collections/collectionEditorModel.js` (`tmdbSortOptionsForMode`) |
| HOME-12be, HOME-12bf, HOME-12bg, HOME-12bh, HOME-12bi, HOME-12bj, HOME-12bk, HOME-12bl, HOME-12bm, HOME-12bn, HOME-12bo, HOME-12bp, HOME-12bq, HOME-12br, HOME-12bs, HOME-12bt, HOME-12bu, HOME-12bv, HOME-12bw, HOME-12bx, HOME-12by, HOME-12bz, HOME-12ca, HOME-12cb, HOME-12cc, HOME-12cd, HOME-12ce, HOME-12cf, HOME-12cg, HOME-12ch, HOME-12ci, HOME-12cj, HOME-12ck, HOME-12cl, HOME-12cm, HOME-12cn, HOME-12co, HOME-12cp, HOME-12cq, HOME-12cr, HOME-12cs, HOME-12ct, HOME-12cu, HOME-12cv, HOME-12cw, HOME-12cx, HOME-12cy, HOME-12cz | Same | The same quick chips, values and fields in Custom. The chip groups sit together below the fields, not beside each one. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| HOME-12da, HOME-12db, HOME-12dc, HOME-12dd, HOME-12de, HOME-12df, HOME-12dg, HOME-12dh, HOME-12di, HOME-12dj, HOME-12dk, HOME-12dl, HOME-12dm, HOME-12dn | Same | Year, watch providers and watch region fields and chips. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| HOME-12do, HOME-12dp, HOME-12dq | Same | Trakt results add the list; Done and Back return to the folder. | `js/ui/screens/collection/collectionEditorScreen.js` (`addTraktResult`) |

### HOME-13 Folder browse

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| HOME-13a, HOME-13b | Same | "All" with "Combined", and source tabs with their type when the type suffix is on. | `js/ui/screens/collection/folderDetailScreenMethods-03-render.js` (`renderTabbedGrid`) |
| HOME-13c | Same | One rail per source in Rows and Follow Home Layout. | `js/ui/screens/collection/folderDetailScreenMethods-03-render.js` (`renderFollowLayout`) |
| HOME-13d | Same | Art, name, release info and watched mark; opens Details. | `js/ui/screens/collection/folderDetailScreenMethods-03-render.js` (`renderGridCard`) |
| HOME-13f | Same | Holding OK opens the title menu. | `js/ui/screens/collection/folderDetailScreenMethods-05-on-key-down.js` (`onKeyDown`) |
| HOME-13e | Check on screen | Rows have "Load More". Whether it stays available to retry after a page fails is not clear from the code. | `js/ui/screens/collection/folderDetailScreenMethods-04-load-more-follow-layout-row.js` (`loadMoreFollowLayoutRow`) |

## Still to check

- HOME-01a, HOME-01f: compare the Classic and Grid hero and the Modern Live TV row on the TVs.
- HOME-06s, HOME-13e: see the rows above.
- HOME-10 to HOME-12: typing long image addresses and IDs with the TV keyboard has not been tried on a TV.
