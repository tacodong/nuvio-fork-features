# Home, Search, Library, Calendar and collections — Roku

Source `2d45650b` (`codex/page-layouts`); the saved Library (HOME-06) from `33844071`, seen on a Roku Ultra with a full list. The supplied Roku Ultra screenshot list covers Home, Search, empty Library and Calendar month and agenda. Behavior and other states below are from code only. The collection editor is in the Spanish phone setup page; since `33844071` also in the English and Portuguese pages, not tried on a phone. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### HOME-01 Home: Classic, Grid and Modern

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-01a | Different | Home supports Classic, Grid and Modern; hero card mode uses a 1600 × 500 card in a 560 px row. Hero selection and carousel are separate from the row layout. | `components/Pages.brs` (`Home_Mode`, `Home_HeroState`, `applyRowSizes`, `onCarouselTimer`) |
| HOME-01b | Different | “Continue Watching” is built before the catalog rows. Landscape cards are 400 × 225; poster mode is 200 × 300. | `components/Content.brs` (`Content_ContinueRows`), `components/Pages.brs` (`applyRowSizes`) |
| HOME-01c | Different | Collection folders form a row of tiles, square 240 × 240 by default; the first folder sets row shape. | `components/HomeBuild.brs` (`Collections_Rows`), `components/Pages.brs` (`applyRowSizes`) |
| HOME-01d | Different | Catalog title is name plus media type unless renamed. Grid wraps to 7 poster, 6 square or 4 wide cards across. | `components/HomeBuild.brs` (`Home_Build`), `components/Pages.brs` (`Grid_Cols`, `Grid_Split`) |
| HOME-01e | Different | “See all” replaces the final slot of the third grid row if more items exist; OK opens the full cached grid. | `components/Pages.brs` (`Grid_Split`, `Grid_SeeAll`), `components/MainScene.brs` (`onRowSelected`) |
| HOME-01f | Different | Live TV can add channel folders to Home; OK enters the Live TV route. Channel folder options use `*`. | `components/MainScene.brs` (`onRowSelected`), `components/Sheet.brs` (`Options_Open`) |
| HOME-01g | Missing | NuTube has its own route, not a Home rail. | `components/HomeBuild.brs` (`Home_Build`), `components/NuTubeUi.brs` (`NuTube_ShowPage`) |
| HOME-01h | Different | “Upcoming” is an upcoming Continue Watching row driven by release dates, not a Library premieres rail. | `components/Content.brs` (`Content_ContinueRows`, `Cw_Upcoming`) |
| HOME-01i | Missing | Home has a catalog error/empty state but no Retry control in it. | `components/MainScene.brs` (`showEmptyState`) |

### HOME-02 Continue Watching and options

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-02a | Different | OK plays or opens details according to `cwOpen`. Card status shows time left or “Resume”. | `components/Content.brs` (`Cw_Status`, `Cw_Row`), `components/MainScene.brs` (`Cw_Select`) |
| HOME-02b | Different | Roku keeps an explicit next-up flag and video ID; upcoming items can use a separate row. | `components/Content.brs` (`Content_ContinueRows`, `Cw_Row`), `components/MainScene.brs` (`Continue_Play`) |
| HOME-02c | Different | `*` then “Go to details”. | `components/Sheet.brs` (`Options_Open`, `Options_RunContinue`) |
| HOME-02f–HOME-02h | Missing | No download or snooze in Continue Watching options. | `components/Sheet.brs` (`Options_Open`) |
| HOME-02i | Different | `*` then “Play manually” when autoplay is not Manual or link reuse is enabled. | `components/Sheet.brs` (`Options_Open`, `Options_RunContinue`) |
| HOME-02j | Different | `*` then “Start from beginning”. | `components/Sheet.brs` (`Options_Open`, `Options_RunContinue`) |
| HOME-02e | Different | `*` then “Mark as watched”. | `components/Sheet.brs` (`Options_Open`, `Cw_MarkWatched`) |
| HOME-02d | Different | `*` then “Remove” removes the progress entry from this row. | `components/Sheet.brs` (`Options_Open`, `Options_RunContinue`) |

### HOME-03 Home title options, list picker and tracking removal

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-03a | Different | `*` then “Go to details”. | `components/Sheet.brs` (`Options_Open`, `Options_RunPoster_Run`) |
| HOME-03b | Missing | No per-title hide action in the poster menu. | `components/Sheet.brs` (`Options_Open`) |
| HOME-03c | Different | Only on a Continue Watching card: `*` then “Remove”. | `components/Sheet.brs` (`Options_Open`, `Options_RunContinue`) |
| HOME-03d, HOME-03e | Missing | No download actions in title options. | `components/Sheet.brs` (`Options_Open`) |
| HOME-03f | Different | `*` then “Add to library” toggles the saved flag and shows “Added to My List.”. | `components/Sheet.brs` (`Options_Open`, `Options_RunPoster_Run`) |
| HOME-03g | Different | `*` then “Remove from library” toggles the saved flag off and shows “Removed from My List.”. | `components/Sheet.brs` (`Options_Open`, `Options_RunPoster_Run`) |
| HOME-03h | Missing | No title list picker, source choice or save step; there is one library toggle. | `components/Sheet.brs` (`Options_Open`, `Options_RunPoster_Run`) |
| HOME-03i | Different | `*` then “Mark as watched” for an unwatched movie or series. | `components/Sheet.brs` (`Options_Open`, `Watched_Toggle`) |
| HOME-03j | Different | `*` then “Mark as unwatched” for a watched movie or series. | `components/Sheet.brs` (`Options_Open`, `Watched_Toggle`) |
| HOME-03m–HOME-03n | Missing | No title list picker, source choice or save step; there is one library toggle. | `components/Sheet.brs` (`Options_Open`, `Options_RunPoster_Run`) |
| HOME-03l, HOME-03o | Missing | The progress removal is direct; there is no tracking removal confirmation. | `components/Sheet.brs` (`Options_RunContinue`) |

### HOME-04 Search, keyboard and recent searches

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-04a | Different | “Search movies & series” when add-ons are installed; OK opens the in-page Roku keyboard. Search starts at two characters. | `components/BrowseSearch.brs` (`BrowseSearch_Paint`, `searchKey`), `components/Pages.brs` (`onSearchText`) |
| HOME-04b | Different | “Search channels, shows & On Demand” when both Live TV and On Demand are available without add-ons. | `components/BrowseSearch.brs` (`BrowseSearch_Paint`) |
| HOME-04c | Different | “Search channels and programs” when only Live TV is available; OK opens the same keyboard. | `components/BrowseSearch.brs` (`BrowseSearch_Paint`, `searchKey`) |
| HOME-04d | Different | “Search On Demand” when On Demand is available without add-ons or Live TV. | `components/BrowseSearch.brs` (`BrowseSearch_Paint`) |
| HOME-04e | Different | Right from nonempty field focuses the 90 px clear slot; OK empties the field. | `components/BrowseSearch.brs` (`BrowseSearch_Paint`, `searchKey`) |
| HOME-04f | Missing | No in-app mic or voice language controls in Search. | `components/BrowseSearch.brs` (`BrowseSearch_Paint`, `searchKey`) |
| HOME-04g | Different | Optional Discover button in a 90 px slot left of the search field, or a separate side-menu entry. | `components/BrowseSearch.brs` (`BrowseSearch_Paint`, `searchKey`), `components/Discover.brs` (`Disc_Location`) |
| HOME-04h | Missing | No typed suggestions UI; Recent Searches shows for a blank query. | `components/Discover.brs` (`Recent_Refresh`), `components/BrowseSearch.brs` (`BrowseSearch_Idle`) |
| HOME-04i | Different | “Recent searches” rows show on blank Search; OK repeats the search. | `components/views/RecentSearches.brs` (`init`, `onKeyEvent`), `components/Discover.brs` (`onRecentEvent`) |
| HOME-04j | Different | `*` on a recent query removes it. | `components/views/RecentSearches.brs` (`onKeyEvent`), `components/Discover.brs` (`onRecentEvent`) |
| HOME-04k | Different | “Clear history” clears saved queries. | `components/views/RecentSearches.brs` (`init`, `onKeyEvent`), `components/Discover.brs` (`onRecentEvent`) |
| HOME-04l | Different | Catalog results arrive in rows as searches finish. OK on a title opens details. | `components/Pages.brs` (`runSearch`, `onSearchRow`), `components/MainScene.brs` (`onRowSelected`) |
| HOME-04m | Different | Channels and programmes can be returned in the combined Search page. | `components/Pages.brs` (`runSearch`, `onSearchRow`), `components/LiveSearchMain.brs` (`LiveSearch_Start`) |
| HOME-04n | Different | On Demand results share Search with add-on and Live TV results. | `components/Pages.brs` (`runSearch`, `onSearchRow`) |
| HOME-04o | Missing | No dedicated Retry button; edit or rerun the query. | `components/Pages.brs` (`onSearchDone`), `components/BrowseSearch.brs` (`searchKey`) |

### HOME-05 Discover and catalog grid

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-05a | Different | “Type” opens a sheet built from available catalog types. | `components/Discover.brs` (`Disc_Kinds`, `Disc_Pick`) |
| HOME-05b | Different | “Catalog” opens a sheet showing each catalog with its add-on. | `components/Discover.brs` (`Disc_Chips`, `Disc_Pick`) |
| HOME-05c | Different | The extra filter can be “Genre” or “Year”, depending on the catalog. | `components/Discover.brs` (`Disc_FilterLabel`, `Disc_Pick`) |
| HOME-05f | Different | “Default” clears the extra filter where supported. | `components/Discover.brs` (`Disc_Pick`, `Disc_Chosen`) |
| HOME-05d | Different | OK on a result in the Discover grid opens details. | `components/Discover.brs` (`Disc_Append`), `components/MainScene.brs` (`onRowSelected`) |
| HOME-05e | Different | Loads another page when focus enters the final two rows and more results are known. | `components/Discover.brs` (`onDiscoverFocused`, `Disc_Load`) |
| HOME-05g | Missing | No Retry control in the Discover empty state. | `components/Discover.brs` (`onDiscoverResult`) |

### HOME-06 Saved Library and filters

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-06a | Different | “Saved” is the 228 px initial tab. Saved results use six 252 × 378 tiles with 24 px gaps. | `components/BrowseLibrary.brs` (`BrowseLib_Render`) |
| HOME-06b | Different | “Cloud library” is a 300 px button only when cloud is linked; it opens a list screen. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/CloudUi.brs` (`Cloud_Open`) |
| HOME-06c | Different | “Your servers” is a 280 px tab only when there are server tiles. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/Pages.brs` (`Srv_LibraryTiles`) |
| HOME-06d | Different | “List” selector is 360 px wide and appears only when there are multiple lists. All selectors sit in one line and open the app's side menu. | `components/BrowseLibrary.brs` (`BrowseLib_Render`, `BrowseLib_Selector`) |
| HOME-06e | Different | “Type” selector is 320 px wide and appears only when types are present. | `components/BrowseLibrary.brs` (`BrowseLib_Render`) |
| HOME-06f | Different | “Provider order” is the default for a linked list; local lists use added order. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06g | Different | “Added ↓” is the local default, not an option for linked lists. In the menu it reads “Last added first”. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06h | Different | “Added ↑” is local only. In the menu it reads “First added first”. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06i, HOME-06j | Missing | No release-date sort. | `components/BrowseLibrary.brs` (`BrowseLib_Render`) |
| HOME-06k | Same | “Title A–Z” sorts by ascending title. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06l | Same | “Title Z–A” sorts by descending title. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06m, HOME-06n | Missing | No genre or year filter in Saved. | `components/BrowseLibrary.brs` (`BrowseLib_Render`) |
| HOME-06o | Same | “All” leaves both watch states visible. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06p | Same | “Watched” keeps watched titles. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06q | Same | “Unwatched” keeps unwatched titles. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/BrowseLibraryData.brs` (`BrowseLib_Filter`) |
| HOME-06r–HOME-06t | Missing | No list manager, Sync or Downloads in the Library header; account sync is in Settings. | `components/BrowseLibrary.brs` (`BrowseLib_Render`), `components/Settings.brs` (`Settings_Model`) |

### HOME-07 Manage Lists, editor and delete

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-07a–HOME-07l | Missing | Roku can display saved lists but has no personal list editor, reorder, privacy or delete dialogs. | `components/BrowseLibrary.brs` (`BrowseLib_Render`, `BrowseLib_Sheet`), `components/Sheet.brs` (`Options_Open`) |

### HOME-08 Cloud Library, file and player pickers

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-08a | Different | “Provider” cycles the available accounts and All in the list; no tab strip. | `components/CloudUi.brs` (`Cloud_Menu`, `Cloud_Action`) |
| HOME-08b | Different | “All” is one value of the cycling Type row. | `components/CloudUi.brs` (`Cloud_TypeName`, `Cloud_Action`) |
| HOME-08c | Different | “Torrents” is one value of the cycling Type row. | `components/CloudUi.brs` (`Cloud_TypeName`, `Cloud_Action`) |
| HOME-08d | Different | “Usenet” is one value of the cycling Type row. | `components/CloudUi.brs` (`Cloud_TypeName`, `Cloud_Action`) |
| HOME-08e | Different | “Web” is one value of the cycling Type row. | `components/CloudUi.brs` (`Cloud_TypeName`, `Cloud_Action`) |
| HOME-08f | Different | “Files” is one value of the cycling Type row. | `components/CloudUi.brs` (`Cloud_TypeName`, `Cloud_Action`) |
| HOME-08g | Different | “Search cloud library” opens a native keyboard and filters the loaded list by name. | `components/CloudUi.brs` (`Cloud_Menu`, `Cloud_Keyboard`) |
| HOME-08h | Different | Clear the query in the same keyboard and submit; no separate clear button. | `components/CloudUi.brs` (`Cloud_Menu`, `Cloud_Keyboard`) |
| HOME-08i | Different | “Refresh cloud library” rereads the accounts from a list action. | `components/CloudUi.brs` (`Cloud_Menu`, `Cloud_Action`) |
| HOME-08j | Different | Cloud items are list entries with playable file counts, not tiles. | `components/CloudUi.brs` (`Cloud_Menu`, `Cloud_FileLine`) |
| HOME-08k | Different | “Choose a file to play” lists files when an item has multiple playable videos. | `components/CloudUi.brs` (`Cloud_Menu`, `Cloud_PickItem`) |
| HOME-08l | Different | Selecting a file starts the internal player directly. | `components/CloudUi.brs` (`Cloud_Play`) |
| HOME-08m | Missing | No external player choice. | `components/CloudUi.brs` (`Cloud_Menu`, `Cloud_Play`) |

### HOME-09 Calendar: month, agenda and day panel

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-09a | Different | “Month” opens the month grid from the header. Agenda is the initial tab. | `components/views/CalendarScreen.brs` (`init`, `onKeyEvent`) |
| HOME-09b | Different | “Agenda” shows up to eight rows at once; Rewind/Fast Forward jumps eight rows. | `components/views/CalendarScreen.brs` (`init`, `Cal_PaintAgenda`, `onKeyEvent`) |
| HOME-09c | Different | 51 × 51 ‹ button; OK moves back a month within the loaded date bounds. | `components/views/CalendarScreen.brs` (`init`, `Cal_MonthKey`) |
| HOME-09d | Different | 51 × 51 › button; OK moves forward a month within those bounds. | `components/views/CalendarScreen.brs` (`init`, `Cal_MonthKey`) |
| HOME-09e | Different | 150 × 51 “Today” returns to today and focuses the grid. | `components/views/CalendarScreen.brs` (`init`, `Cal_MonthKey`) |
| HOME-09f | Different | Seven columns of 173 × 114 day cells with up to three small posters. OK or Right from the last column can enter the day panel. | `components/views/CalendarScreen.brs` (`init`, `Cal_PaintMonth`, `Cal_MonthKey`) |
| HOME-09g | Different | Day panel or agenda row shows episode code, date and release/watch tags; OK opens the title. | `components/views/CalendarScreen.brs` (`Cal_Row`, `Cal_Open`, `Cal_MonthKey`) |
| HOME-09h | Different | 440 × 51 “Next: {date}” button in the day panel jumps to the next airing date. | `components/views/CalendarScreen.brs` (`init`, `Cal_PaintPanel`, `Cal_MonthKey`) |

### HOME-10 Collection list, import, export and delete

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-10a | Missing | No collection export action. | `components/Account.brs` (`Coll_Edit`), `components/Settings.brs` (`Settings_Model`), `web/index.html` (`renderCollections`) |
| HOME-10b | Different | “Import collection” is in Content settings; the keyboard takes a JSON address for an add-on collection. | `components/Settings.brs` (`Settings_Model`), `components/MainScene.brs` (`startImport`) |
| HOME-10c | Different | Create a Home collection from the Spanish phone setup page; title required, up to 60 characters. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-10d | Different | Spanish phone page arrows move the collection in the saved order. | `components/Account.brs` (`Coll_Edit`, `Coll_Move`), `web/index.html` (`renderCollections`) |
| HOME-10e | Different | Spanish phone page editor renames or pins the collection; changes save per action. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-10f | Different | Spanish phone page delete removes the entry; no TV editor. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-10g, HOME-10h | Missing | No paste, file or staged validation/confirmation dialog in address import. | `components/Settings.brs` (`Settings_Model`), `components/MainScene.brs` (`startImport`, `onImportDone`) |
| HOME-10i | Different | Only address import on TV; goes straight to the native keyboard. | `components/Settings.brs` (`Settings_Model`), `components/MainScene.brs` (`startImport`) |
| HOME-10n–HOME-10p | Missing | No paste, file or staged validation/confirmation dialog in address import. | `components/Settings.brs` (`Settings_Model`), `components/MainScene.brs` (`startImport`, `onImportDone`) |
| HOME-10q | Different | “Collection .json address” native keyboard, prefilled with a scheme. | `components/Settings.brs` (`Settings_Model`), `components/Menus.brs` (`handleKeyboard`) |
| HOME-10r | Different | Submitting the keyboard starts import; no separate Fetch button. | `components/Menus.brs` (`handleKeyboard`), `components/MainScene.brs` (`startImport`, `onImportDone`) |
| HOME-10k | Missing | No paste, file or staged validation/confirmation dialog in address import. | `components/Settings.brs` (`Settings_Model`), `components/MainScene.brs` (`startImport`, `onImportDone`) |
| HOME-10l | Different | Back dismisses the keyboard without submitting. | `components/MainScene.brs` (`showKeyboard`, `onDialogClosed`) |
| HOME-10s | Different | Cancel the phone browser's confirmation to keep the collection. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-10m | Different | Confirm in the phone browser; no TV confirmation panel. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |

### HOME-11 Collection editor, folders and dismiss prompts

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-11a | Different | Rename on the phone; names are limited to 60 characters. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11b | Missing | No editor controls for these fields; some artwork and presentation fields are read back from synced collections. | `components/Account.brs` (`Coll_Edit`, `Coll_Convert`), `components/HomeBuild.brs` (`Collections_Rows`) |
| HOME-11c | Different | Pin on the phone; pinned collection rows sort above normal catalog rows. | `components/Account.brs` (`Coll_Edit`), `components/HomeBuild.brs` (`Collections_Rows`, `Rows_Sort`) |
| HOME-11d–HOME-11h | Missing | No editor controls for these fields; some artwork and presentation fields are read back from synced collections. | `components/Account.brs` (`Coll_Edit`, `Coll_Convert`), `components/HomeBuild.brs` (`Collections_Rows`) |
| HOME-11i | Different | Add a named folder from phone setup. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11j | Different | Phone setup edits name, image, emoji, shape and hidden title. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11k | Different | Phone arrows move folders within the collection. | `components/Account.brs` (`Coll_Edit`, `Coll_Move`), `web/index.html` (`renderCollections`) |
| HOME-11l | Different | Delete folder on the phone, not on TV. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11m | Missing | No equivalent control in the phone editor; it saves by action and does not open a staged TV editor. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11n | Different | Phone folder title is required and capped at 60 characters. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11o | Different | Clear the image and emoji fields in Spanish phone setup; there is no None chip. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11p | Different | Spanish phone setup accepts emoji as text, not a picker. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11q | Different | Spanish phone setup has a cover image field, not a separate URL mode. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11ai | Different | Phone image field sets cover artwork; cover falls back to the collection backdrop. | `components/Account.brs` (`Coll_Edit`), `components/HomeBuild.brs` (`Collections_Rows`) |
| HOME-11r–HOME-11v | Missing | No editor controls for these fields; some artwork and presentation fields are read back from synced collections. | `components/Account.brs` (`Coll_Edit`, `Coll_Convert`), `components/HomeBuild.brs` (`Collections_Rows`) |
| HOME-11w | Different | Phone editor can save square; square cards are 240 × 240. | `components/Account.brs` (`Coll_Edit`), `components/Pages.brs` (`applyRowSizes`), `web/index.html` (`renderCollections`) |
| HOME-11x | Different | Phone editor can save poster; cards are 200 × 300. | `components/Account.brs` (`Coll_Edit`), `components/Pages.brs` (`applyRowSizes`), `web/index.html` (`renderCollections`) |
| HOME-11y | Different | Phone editor can save landscape; cards are 356 × 200. | `components/Account.brs` (`Coll_Edit`), `components/Pages.brs` (`applyRowSizes`), `web/index.html` (`renderCollections`) |
| HOME-11z | Different | Phone editor saves a Hide Title flag per folder. | `components/Account.brs` (`Coll_Edit`), `components/HomeBuild.brs` (`Collections_Rows`) |
| HOME-11aa | Different | The phone editor adds an add-on catalog from a single select control. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11ab–HOME-11ae | Missing | Phone editor only adds or removes add-on sources; it cannot create other source types, edit a source or move one. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11af | Different | Phone editor removes a source by its position in the folder. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11aj | Missing | No equivalent control in the phone editor; it saves by action and does not open a staged TV editor. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11ag | Different | Phone editor saves folder changes directly, not through a TV editor. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11ah, HOME-11ak | Missing | No equivalent control in the phone editor; it saves by action and does not open a staged TV editor. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11al | Different | Cancel the phone browser confirmation to keep the folder. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-11am | Different | Confirm folder deletion in the phone browser. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |

### HOME-12 Folder source pickers

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-12a | Different | Phone uses one catalog select, not a hierarchy of TV pickers. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-12b–HOME-12w | Missing | No nested catalog or genre picker, provider source editor, or advanced source fields. The phone editor accepts an add-on catalog only; synced sources can be read separately. | `components/Account.brs` (`Coll_Edit`, `Coll_Convert`), `web/index.html` (`renderCollections`) |
| HOME-12x | Different | Phone Add action saves the chosen catalog directly, rejects duplicates and sets no genre. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-12y–HOME-12do | Missing | No nested catalog or genre picker, provider source editor, or advanced source fields. The phone editor accepts an add-on catalog only; synced sources can be read separately. | `components/Account.brs` (`Coll_Edit`, `Coll_Convert`), `web/index.html` (`renderCollections`) |
| HOME-12dp | Different | Phone catalog selection is applied by its Add action. | `components/Account.brs` (`Coll_Edit`), `web/index.html` (`renderCollections`) |
| HOME-12dq | Missing | No nested catalog or genre picker, provider source editor, or advanced source fields. The phone editor accepts an add-on catalog only; synced sources can be read separately. | `components/Account.brs` (`Coll_Edit`, `Coll_Convert`), `web/index.html` (`renderCollections`) |

### HOME-13 Folder browse

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| HOME-13a, HOME-13b | Missing | No All or source tabs; folder results are rows. | `components/MainScene.brs` (`Folder_Load`, `onFolderLoaded`) |
| HOME-13c | Different | Folder task fills separate rows for its sources. | `components/MainScene.brs` (`Folder_Load`, `onFolderLoaded`) |
| HOME-13d | Same | OK on a title opens details. | `components/MainScene.brs` (`onRowSelected`, `onFolderLoaded`) |
| HOME-13f | Different | `*` opens the ordinary title actions. | `components/MainScene.brs` (`onKeyEvent`), `components/Sheet.brs` (`Options_Open`) |
| HOME-13e | Missing | No Load More control on folder browse. | `components/MainScene.brs` (`onFolderLoaded`) |
