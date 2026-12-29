# Desktop NuTube, Music and VPN

Desktop source `3f7e7117d`; corresponding IDs are in the [TV media reference](../android-tv/media.md). Media UI files are under `composeApp/src/desktopMain/kotlin/com/nuvio/app/tv/`, including its `music/` subpackage. Classes with `Windows` in their names are not evidence of a Windows-only Compose page. In particular, VPN helper availability is tested independently of whether Extras renders its VPN page.

### MEDIA-01 NuTube browse, account and item actions

**Screenshot.** [`desktop-media-nutube-home.jpg`](images/desktop-media-nutube-home.jpg) · `desktop-media-nutube-search.jpg` · `desktop-media-nutube-sign-in.jpg` · `desktop-media-nutube-card-actions.jpg`

![Desktop: media nutube home](images/desktop-media-nutube-home.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-01A | Different | Clicking a feed opens the native catalog. Home shelves scroll horizontally; page is vertically scrollable. Default browse columns: 5. `DeskSettings.readNuTubeColumns` uses 5 when no saved column count is valid. | `DesktopMedia.kt`: `Videos`; `EmbeddedMedia.kt`: `EmbeddedMedia`, `NuTubeBrowseOptions`; `WindowsNuTubeHome.kt` |
| MEDIA-01B | Different | Subscription content is a provider catalog page; not evidence of the same TV split/focus behavior. | `EmbeddedMedia.kt`: NuTube browse; `MediaCatalog.kt` |
| MEDIA-01C | Different | Type query in Desktop input, then use provider suggestions/results. | `EmbeddedMedia.kt`, `MediaCatalog.kt` |
| MEDIA-01D | Same | Clear the active query, not history. | `EmbeddedMedia.kt`: search controls |
| MEDIA-01E | Same | Filter available provider results by selected chip. | `EmbeddedMedia.kt`: navigation/results |
| MEDIA-01F | Different | Signed-out action opens TV-code sign-in dialog accessible by click. | `EmbeddedMedia.kt`; `TvYouTubeAuth.kt` |
| MEDIA-01G | Same | Open linked-account picker/options. | `EmbeddedMedia.kt`; `YouTubeAccountOptions.kt` |
| MEDIA-01H | Same | Open Desktop NuTube settings sheet. | `EmbeddedMedia.kt`: `NuTubeSettingsSheet`; `NuTubeSettings.kt`: `NuTubeParityOptions` |
| MEDIA-01I | Same | Pinned playlist chip in playlists feed opens selected list. | `EmbeddedMedia.kt`: `pinnedPlaylists` |
| MEDIA-01J | Same | Channel opens provider page, not playback. | `MediaCatalog.kt`; `EmbeddedMedia.kt`: card actions |
| MEDIA-01K | Different | Download icon / card action opens Desktop Download video picker. | `EmbeddedMedia.kt`: card `download`; `NuTubeDownloadDialog.kt` |
| MEDIA-01L | Same | Open selected list. | `MediaCatalog.kt`; `EmbeddedMedia.kt` |
| MEDIA-01M | Same | Pin playlist from card menu. | `EmbeddedMedia.kt`: `pinMenu` |
| MEDIA-01N | Same | Unpin playlist from same menu. | `EmbeddedMedia.kt`: `pinMenu` |
| MEDIA-01O | Different | Editable list actions are provided by the account/catalog action host, not the pin menu. | `EmbeddedMedia.kt`: card action host; `MediaCatalog.kt` |
| MEDIA-01P | Different | Use eligible provider card actions; no blanket subscribe button on every card. | `EmbeddedMedia.kt`: card action host; `MediaCatalog.kt` |
| MEDIA-01Q | Different | Use provider action when known subscribed. | `MediaCatalog.kt`; `EmbeddedMedia.kt` |
| MEDIA-01R | Different | Use item actions, separate from the pin dropdown. | `EmbeddedMedia.kt`: card actions; `MediaCatalog.kt` |
| MEDIA-01S | Different | Close nested provider list/action, not the pin dropdown. | `EmbeddedMedia.kt`: card action host |
| MEDIA-01T | Different | Provider action membership and local pins are independent. | `MediaCatalog.kt`; `NuTubeSettings.kt` |
| MEDIA-01U | Different | Provider list creation is not a download action. | `MediaCatalog.kt`; `EmbeddedMedia.kt` |
| MEDIA-01V | Different | Enter playlist text in the active dialog, not via a TV keyboard overlay. | `EmbeddedMedia.kt`: card action host |
| MEDIA-01W | Different | Confirm provider playlist creation in active child flow. | `MediaCatalog.kt`; `EmbeddedMedia.kt` |
| MEDIA-01X | Different | Channel exclusions are a NuTube policy; provider browse settings also expose filter management. | `NuTubeSettings.kt`: `NuTubeFilterOptions`; `EmbeddedMedia.kt` |
| MEDIA-01Y | Different | A provider recommendation action applies to selected item, not the same as blocking channel. | `MediaCatalog.kt`; `EmbeddedMedia.kt` |
| MEDIA-01Z | Same | Escape or dismissal closes the active modal before leaving NuTube. | `DesktopMedia.kt`: `Videos`; `EmbeddedMedia.kt` |

Mouse and keyboard can target individual cards. Context key routes playlist to pin menu, actionable items to actions, and a playable non-Music card without actions to Download. Hover icon visibility does not imply a distinct context action. Back returns within catalog before closing page.

### MEDIA-02 NuTube playback

**Screenshot.** `desktop-media-nutube-player.jpg` · `desktop-media-nutube-captions.jpg` · `desktop-media-nutube-quality.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-02A | Different | Catalog navigation offers channel pages; native player uses standard WebView header rather than TV channel Avatar button arrangement. | `EmbeddedMedia.kt`; `NativeNuTubePlayer.kt` |
| MEDIA-02B | Different | Not a standard player bar action. Use NuTube catalog/media action host where offered. | `NativeNuTubePlayer.kt`; `MediaCatalog.kt` |
| MEDIA-02C | Different | Subscription stays separate from the shared native playback controls. | `NativeNuTubePlayer.kt`; `MediaCatalog.kt` |
| MEDIA-02D | Different | Shared WebView seek: keyboard J/Left and mouse scrub; do not assume the TV −10 s button. | `NativeNuTubePlayer.kt`; `player-ui/controls.js` |
| MEDIA-02E | Missing | No TV NuTube Previous button in the native WebView footer. | `NativeNuTubePlayer.kt`; `player-ui/controls.html` |
| MEDIA-02F | Same | WebView play/pause state drives transport. | `NativeNuTubePlayer.kt`; `player-ui/controls.js` |
| MEDIA-02G | Different | Media browser owns autoplay/advancement; no same TV NuTube Next control in shared WebView footer. | `EmbeddedMedia.kt`; `NativeNuTubePlayer.kt` |
| MEDIA-02H | Different | Shared seek: L/Right and mouse scrub; not TV +30 s button. | `player-ui/controls.js`; `NativeNuTubePlayer.kt` |
| MEDIA-02I | Missing | No equivalent TV Go live button verified in NuTube native WebView. | `NativeNuTubePlayer.kt`: controls state |
| MEDIA-02J | Different | Not a Like button in shared WebView chrome. | `NativeNuTubePlayer.kt`; `MediaCatalog.kt` |
| MEDIA-02K | Different | Not a Dislike button in shared WebView chrome. | `NativeNuTubePlayer.kt`; `MediaCatalog.kt` |
| MEDIA-02L | Different | No Comments in standard WebView footer. | `NativeNuTubePlayer.kt`; `player-ui/controls.html` |
| MEDIA-02M | Different | NuTube-specific chat is separate from player Watch Party chat. | `NuTubeLiveChat.kt`; `NativeNuTubePlayer.kt` |
| MEDIA-02N | Different | Use provider card/item actions; no bookmark control in shared WebView. | `EmbeddedMedia.kt`; `NativeNuTubePlayer.kt` |
| MEDIA-02O | Different | Open Download video from eligible catalog card; do not expect TV in-player arrow. | `EmbeddedMedia.kt`; `NuTubeDownloadDialog.kt` |
| MEDIA-02P | Different | Subs web rail mixes caption file choices and embedded tracks; off clears external subtitle and selects native none index. | `NativeNuTubePlayer.kt`: `selectBuiltInSubtitleTrack` |
| MEDIA-02Q | Different | NuTube options sheet is separate from standard WebView video chrome. | `EmbeddedMedia.kt`: `NuTubeSettingsSheet`; `NuTubeParityOptions` |
| MEDIA-02R | Same | Audio WebView rail maps ID to track index and switches. | `NativeNuTubePlayer.kt`: `selectAudioTrack` |
| MEDIA-02S | Different | Preferred playback resolution in NuTube settings feeds native extractor; choices Auto/source, 360/480/720/1080/1440/2160p. | `NuTubeSettings.kt`: `qualityChoices`; `NativeNuTubePlayer.kt` |
| MEDIA-02T | Same | 0.25x–2x eight preset WebView speed choices, including normal 1x. | `NuTubeSettings.kt`: `speedChoices`; `NativeNuTubePlayer.kt`: `setPlaybackSpeed` |
| MEDIA-02U | Different | Check on screen: whether native NuTube supplies chapters into the common WebView chapter rail. | `NativeNuTubePlayer.kt`: controls state |
| MEDIA-02V | Different | Chat appearance is a NuTube preference, separate from film subtitle styling. | `NuTubeSettings.kt`: `NuTubeChatAppearance`; `NuTubeLiveChat.kt` |

Resize advances native mode; Back releases the native player before returning to browser; fullscreen uses ordinary desktop window toggle. Captions supplied by the source are assigned synthetic IDs starting at 100000 to keep them distinct from embedded track indices. Source errors can trigger native recovery without resetting the browse query.

### MEDIA-03 NuTube Download video

**Screenshot.** `desktop-media-nutube-download.jpg` · `desktop-media-nutube-download-result.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-03A | Different | Choices Best available, 2160p, 1440p, 1080p, 720p, 480p, 360p; these request preferred height rather than listing resolved format sizes. Click queues app download and replaces choices with result. | `NuTubeDownloadDialog.kt`: `NuTubeDownloadDialog`; `NuTubeSettings.kt`: `qualityChoices` |
| MEDIA-03B | Missing | No destination row inside this quality dialog. | `NuTubeDownloadDialog.kt` |
| MEDIA-03C | Different | Reuses Downloads repository with `folder = null`; do not render a TV shared-location selector. | `NuTubeDownloadDialog.kt`: enqueue |
| MEDIA-03D | Missing | No dedicated folder picker within this sheet. | `NuTubeDownloadDialog.kt` |

Close/Escape dismisses. A repeated download identity is `nutube:` plus media ID, not a movie from the browse catalog. Separate media tracks may require combine work in the download flow; requesting a resolution is not a guarantee it exists.

### MEDIA-04 Music navigation

**Screenshot.** `desktop-media-music-top-bar.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04A | Same | Click Home for featured and shelf browser. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab` |
| MEDIA-04B | Same | Click Discover for personalized rows. | `UnifiedDiscoverTab` |
| MEDIA-04C | Same | Click Explore for mood/release/chart browse. | `UnifiedExploreTab` |
| MEDIA-04D | Different | Unified Library holds saved online items and offline items; local/server collections also have a Local entry. | `UnifiedLibraryTab`, `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04E | Different | Local & servers exposes Add local files and local library instead of Android storage scan. | `UnifiedMusicScreen`: `localTabContent` |
| MEDIA-04F | Same | Search starts typed queries and browses filtered results. | `UnifiedSearchTab` |
| MEDIA-04G | Same | Now Playing top chip when current queue belongs to this profile. | `DesktopMedia.kt`: `Music`; `NowPlayingTopChip` |
| MEDIA-04H | Different | Add-on source options in Desktop Music settings. | `MediaControls.kt`: `MusicPreferences`; `WindowsMusicAddonOptions.kt` |
| MEDIA-04I | Same | Navidrome server route via desktop Music library/integrations. | `MusicServerPage.kt`; `WindowsMusicIntegrations.kt` |
| MEDIA-04J | Same | WebDAV browser under local/server hosting. | `MusicWebDavPage.kt`; `WindowsMusicIntegrations.kt` |
| MEDIA-04K | Different | Desktop preferences can link integrations via dedicated panels. | `WindowsMusicIntegrations.kt`; `MediaControls.kt` |
| MEDIA-04L | Different | Desktop settings choices use scrollable buttons, toggles and step controls. | `MediaControls.kt`: `MusicPreferences`, `WindowsMediaOptions` |
| MEDIA-04M | Different | Online track transfers use `WindowsOnlineMusicDownloads`; local library jobs and background transfer ownership are separate. | `UnifiedMusicScreen.kt`, `MusicTransferTray.kt` |
| MEDIA-04N | Same | Music Party opens a separate host dialog; 520–680 dp body and 640 dp max height. | `UnifiedMusicScreen.kt`: Party dialog; `MusicPartyPage.kt` |
| MEDIA-04O | Different | Desktop sign-in and account picker are separate dialogs. | `UnifiedMusicScreen.kt`: routing; `TvYouTubeAuth.kt` |

### MEDIA-04HOME Home

**Screenshot.** [`desktop-media-music-home.jpg`](images/desktop-media-music-home.jpg)

![Desktop: media music home](images/desktop-media-music-home.jpg)

Click featured Play or Details; wheel over shelves or use horizontal scroll. Search and current-track controls remain in separate header.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04HOME-01 | Different | **Play** appears when the hero item has a video ID. Primary activation delegates to the first item of the featured shelf; without a shelf it starts Quick Picks at index 0. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-02 | Different | **Open** replaces **Play** when the hero has no video ID; it delegates to the featured shelf item. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-03 | Different | **Details** follows the primary hero action and is shown only with a nonblank browse ID. Opens item details. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-04 | Different | **Quick Picks** appears for nonempty recommendations. Subtitle: “Picked from your listening and fresh radio tracks”. Select a card to play from its index. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-05 | Different | **Jump back in** appears for nonempty recent curation. Subtitle: “Your recent listens”. Select a card to play from its index. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-06 | Different | **On Repeat** appears for nonempty repeat curation. Subtitle: “Songs you can't stop playing”. Select a card to play from its index. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-07 | Different | **Daily Mixes** appears when mixes exist. Subtitle: “Tailored playlists refreshed every day”. Select a mix to play it. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-08 | Different | **Forgotten favorites** appears when tracks exist. Subtitle: “Tracks you loved a while back”. Select a card to play from its index. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-09 | Missing | No fixed **Your playlists** shelf in Desktop Home. Use Library; account shelves on Home are provider data. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-10 | Different | **FROM YOUR ACCOUNT** labels nonempty account shelves. The heading is inert. Selecting a card uses the same rules as a provider card. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |
| MEDIA-04HOME-11 | Different | Provider cards appear under **YOUTUBE MUSIC** when provider shelves exist. With a browse ID and either no video ID or an album, artist, or playlist type, opens detail. Otherwise plays from the first matching video ID among playable shelf items; nonplayable items with browse IDs fall back to detail. | `music/UnifiedMusicScreen.kt`: `UnifiedHomeTab`, `MusicHeroBanner` |


**Home states.** Initial loading shows a spinner when no provider or personal content is available. Error: **Couldn't load YouTube Music**, provider error text, **Try again**, **Open Local music**. Empty: **No music shelves yet**, “Play a song or open Local music to get started.”, **Refresh**, **Local music**. When the last visible item is within the final three and a continuation exists, Home requests more. The pagination spinner is 24 dp with 2 dp stroke. See `UnifiedHomeTab`.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-MEDIA-04H1 | Additional action | **Try again** retries the feed after an error. | `UnifiedMusicScreen.kt`: `UnifiedHomeTab` |
| D-MEDIA-04H2 | Additional action | **Open Local music** opens Local from the error state. | `UnifiedMusicScreen.kt`: `UnifiedHomeTab` |
| D-MEDIA-04H3 | Additional action | **Refresh** reloads the empty feed. | `UnifiedMusicScreen.kt`: `UnifiedHomeTab` |
| D-MEDIA-04H4 | Additional action | **Local music** opens Local from the empty state. | `UnifiedMusicScreen.kt`: `UnifiedHomeTab` |

### MEDIA-04DISC Discover

**Screenshot.** `desktop-media-music-discover.jpg`

Click weekly track, release or artist; recommendation-empty does not remove Explore.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04DISC-01 | Different | **Discover Weekly** appears only with curated tracks; a card starts playback at its index. | `music/UnifiedMusicScreen.kt`: `UnifiedDiscoverTab` |
| MEDIA-04DISC-02 | Different | **Release Radar** appears only with releases; a card opens the release. | `music/UnifiedMusicScreen.kt`: `UnifiedDiscoverTab` |
| MEDIA-04DISC-03 | Different | **Fans also like** appears only with related artists; a card opens the artist. | `music/UnifiedMusicScreen.kt`: `UnifiedDiscoverTab` |


**Discover states.** If loading with no Discover shelves, show a spinner. If settled with no Discover shelves: **Learning your taste** and “Play a few songs from Home or Search and Discover Weekly, Release Radar, and Fans also like will build automatically.” The local-discovery content follows the online section. See `UnifiedDiscoverTab`.

### MEDIA-04EXP Explore

**Screenshot.** `desktop-media-music-explore.jpg`

Click a mood tile, release or charts collection. Scroll horizontally within shelves.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04EXP-01 | Different | Click the tile labeled with the mood or genre title to open its detail. Category section titles appear only if there is more than one section and that title is nonblank. | `music/UnifiedMusicScreen.kt`: `UnifiedExploreTab`, `MoodGenreTile` |
| MEDIA-04EXP-02 | Different | **New Releases** appears only when nonempty; selecting a card uses the provider shelf-card rules in MEDIA-04HOME-11. | `music/UnifiedMusicScreen.kt`: `UnifiedExploreTab`, `MoodGenreTile` |
| MEDIA-04EXP-03 | Different | **Charts** appears only when nonempty; selecting a card uses the provider shelf-card rules in MEDIA-04HOME-11. | `music/UnifiedMusicScreen.kt`: `UnifiedExploreTab`, `MoodGenreTile` |
| MEDIA-04EXP-04 | Different | **Back** is the accessible name of the arrow on mood detail; returns to Explore. | `music/UnifiedMusicScreen.kt`: `UnifiedExploreTab`, `MoodGenreTile` |


**Explore states.** No loaded sections, releases or charts: show spinner during load or **Couldn't load Explore** with provider error on failure. A selected mood gets its own loading/error states; error heading is **Couldn't load {mood title}**. See `UnifiedExploreTab`.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-MEDIA-04E1 | Additional action | **Try again** retries Explore after its main load errors. | `UnifiedMusicScreen.kt`: `UnifiedExploreTab` |
| D-MEDIA-04E2 | Additional action | **Try again** reopens the selected mood after its load errors. | `UnifiedMusicScreen.kt`: `UnifiedExploreTab` |

### MEDIA-04LIB Library

**Screenshot.** `desktop-media-music-library.jpg`

Desktop distinguishes local library host from online shelf grid; TV pane order and exact filter chips are not guaranteed.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04LIB-01 | Different | Playlists: Show playlists. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-02 | Different | Songs: Show songs. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-03 | Different | Albums: Show albums. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-04 | Different | Artists: Show artists. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-05 | Different | Sort: Change ordering. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-06 | Different | Show as list: Switch from grid to list. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-07 | Different | Show as grid: Switch from list to grid. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-08 | Different | New playlist: Open playlist name entry. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-09 | Different | Liked Songs: Open liked track list. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-10 | Different | Downloaded: Open downloaded Music. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-11 | Different | History: Open listening history. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-12 | Different | Collection card: Open collection; long press uses item actions when supplied. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-13 | Different | Play: Play current list from beginning. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-14 | Different | Delete playlist: Delete local playlist. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-15 | Different | Shuffle: Shuffle the visible song list and play. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-16 | Different | Download all: Request eligible audio transfers. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-17 | Different | Search in this list: Open text filter for this list. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-18 | Different | Sort: Cycle Recently added, Title A–Z, Artist A–Z. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-19 | Different | All: Show all songs. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-20 | Different | YouTube Music: Only YouTube songs. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-21 | Different | This TV: Only this-TV songs. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LIB-22 | Different | Downloaded: Only songs with a downloaded copy. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `MusicBrowser` |

### MEDIA-04LOCAL Local

**Screenshot.** `desktop-media-music-local.jpg`

Use Add local files to select files; local/server categorization and transfers are Desktop-native.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04LOCAL-01 | Different | Use Add local files to choose audio rather than Android device scanning. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-02 | Different | Use Add local files to choose audio rather than Android device scanning. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-03 | Different | Use Add local files to choose audio rather than Android device scanning. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-04 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-05 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-06 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-07 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-08 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-09 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-10 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-11 | Missing | No same LAN/Drive control in the verified Local tab; Desktop transfer and export use separate flows. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |
| MEDIA-04LOCAL-12 | Different | Click an indexed local track to play it. | `music/UnifiedMusicScreen.kt`: `localTabContent`; `MusicPages.kt`: `MusicBrowser` |

### MEDIA-04SRCH Search

**Screenshot.** `desktop-media-music-search.jpg`

Click the field and type; activate result or category with mouse/keyboard. Empty results stay on Search.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04SRCH-01 | Different | Field hint: **Search songs, artists, albums, playlists…**. Click and type or Tab to focus. The text field’s Search action submits the query. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-02 | Different | A chip for each returned suggestion appears when suggestions exist. Selecting it submits that text. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-03 | Different | **All** is the default filter and requests all result categories. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-04 | Different | **Songs** requests songs. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-05 | Different | **Videos** requests videos and changes the track section heading to **Videos**. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-06 | Different | **Albums** requests albums. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-07 | Different | **Artists** requests artists. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-08 | Different | **Playlists** requests playlists. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-09 | Different | **TOP RESULT** badge and card appear for the first top track. The card starts that track followed by the other track results. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-10 | Missing | No **Show all** category shortcut; the separate **Show more** button loads the current result continuation. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |
| MEDIA-04SRCH-11 | Different | Select a numbered song or video row to start playback at its index. An artist, album or playlist card opens its details. | `music/UnifiedMusicScreen.kt`: `UnifiedSearchTab`, `OnlineTrackRow` |


**Search states.** Loading shows a spinner in a 160 dp-high region. Error uses provider error text. A nonblank query with no rows shows `No results for "{query}".`. **Songs & Videos** and **Albums, Artists & Playlists** group ordinary tracks and collections. Search trims before submitting. Selecting a filter submits the current query with that filter. See `UnifiedSearchTab`, `submitSearch` and `YtMusicModels.kt`: `SearchFilter`.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-MEDIA-04S1 | Additional action | **Clear search** icon appears while the query is nonempty; clears text, results, suggestions, continuation and error. | `UnifiedMusicScreen.kt`: `UnifiedSearchTab` |
| D-MEDIA-04S2 | Additional action | **Search** is disabled for a blank query; submits text. | `UnifiedMusicScreen.kt`: `UnifiedSearchTab` |
| D-MEDIA-04S3 | Additional action | **Play** on the top-result card starts the top track then the other track results. | `UnifiedMusicScreen.kt`: `UnifiedSearchTab` |
| D-MEDIA-04S4 | Additional action | Download icon on the top-result card submits the same track action as in MEDIA-06; its state follows that track. | `UnifiedMusicScreen.kt`: `UnifiedSearchTab` |
| D-MEDIA-04S5 | Additional action | **Show more** is shown only with a continuation; replaced by a spinner during pagination. | `UnifiedMusicScreen.kt`: `UnifiedSearchTab` |

### MEDIA-04DET Artist, album and playlist detail

**Screenshot.** `desktop-media-music-collection.jpg`

Scroll the collection overlay and click tracks. Per-track download button follows that item’s state; bulk action submits each eligible song.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04DET-01 | Different | **Back** is the accessible name of the arrow and returns to the originating view. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |
| MEDIA-04DET-02 | Different | **Play all** starts the displayed tracks at index 0. Shown only when the collection has tracks. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |
| MEDIA-04DET-03 | Different | **Download all** submits the collection tracks to the download controller. Shown only when the collection has tracks. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |
| MEDIA-04DET-04 | Missing | No separate **Download rest** button. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |
| MEDIA-04DET-05 | Different | **Downloaded** is a per-track status icon rather than a bulk action. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |
| MEDIA-04DET-06 | Different | Click a numbered row with art, title, artist and optional duration to start playback at its index. The download icon is a separate target. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |
| MEDIA-04DET-07 | Different | **Top Songs** is a heading for an artist with tracks; other collections show **Tracks**. Selection is on the tracks, not the heading. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |
| MEDIA-04DET-08 | Different | Select a related shelf card to apply the provider shelf-card rules in MEDIA-04HOME-11. | `music/UnifiedMusicScreen.kt`: `MusicDetailOverlay`, `OnlineTrackRow` |


**Detail states.** Uses the collection title with its optional subtitle and description; loading shows a spinner, errors use provider error text. Track count is displayed under **Top Songs** or **Tracks** as “{count} tracks”. See `MusicDetailOverlay`.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-MEDIA-04D1 | Additional action | **Shuffle**, between **Play all** and **Download all**, starts a shuffled copy of the displayed tracks at index 0. Shown only when tracks exist. | `UnifiedMusicScreen.kt`: `MusicDetailOverlay` |

### MEDIA-04NOW Now Playing

**Screenshot.** `desktop-media-music-now-playing.jpg`

Desktop composes a separate Now Playing surface with resizable window; uses art/metadata, transport and right panel. Closing surface does not clear audio queue.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04NOW-01 | Different | Close: Close player surface; retain queue. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-02 | Different | Download this track: Start a transfer. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-03 | Different | Cancel download: Cancel current transfer. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-04 | Different | Retry download: Retry transfer. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-05 | Different | Downloaded: Indicates local copy. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-06 | Different | Canvas lyrics: Expand lyrics canvas. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-07 | Different | Exit canvas: Return to split player. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-08 | Different | Music settings: Open Music settings. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-09 | Different | Open artist: Open artist detail. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-10 | Different | Open album: Open album detail. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-11 | Different | Like / Liked: Change liked state. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-12 | Different | Playlist: Open playlist picker. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-13 | Different | Radio: Seed radio from current track. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-14 | Different | Shuffle / Shuffle on: Change queue shuffle. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-15 | Different | Repeat: Activate Repeat all. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-16 | Different | Repeat all: Activate Repeat one. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-17 | Different | Repeat one: Turn repeat Off. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-18 | Different | Music video: Open track’s video view. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-19 | Different | Previous: Go to previous track. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-20 | Different | Play: Resume. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-21 | Different | Pause: Pause. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-22 | Different | Next: Advance queue. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-23 | Different | Seek: Left/Right −/+1.5% of duration; clamp to media endpoints. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-24 | Different | Lyrics: Open lyrics. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-25 | Different | Up next: Open future queue. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |
| MEDIA-04NOW-26 | Different | Info: Open metadata. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicNowPlaying.kt`: `MusicNowPlaying`, `MusicNowPlayingLayout` |

### MEDIA-04NOWQ Up Next

**Screenshot.** `desktop-media-music-queue.jpg`. The header shows `1 track` or `%1$d tracks`. Rows are spaced 4 dp; opening or changing playback scrolls the current row into view if needed. Click or keyboard-activate buttons; no secondary-click command is set here.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-MEDIA-04Q1 | Additional action | **Clear upcoming** if queue has more than one track; clear upcoming queue, not current playback. | `MusicNowPlaying.kt`: `MusicPlayingQueue` |
| MEDIA-04NOWQ-01 | Different | Track row (title/artist, current row selected) plays that exact entry when clicked or activated; no separate Play focus target. | `MusicNowPlaying.kt`: `MusicPlayingQueue` |
| D-MEDIA-04Q2 | Additional action | **Move %1$s up**, accessible icon name; only non-current item with index above 0; move one earlier. | `MusicNowPlaying.kt`: `MusicPlayingQueue` |
| D-MEDIA-04Q3 | Additional action | **Move %1$s down**, accessible icon name; only non-current item before last; move one later. | `MusicNowPlaying.kt`: `MusicPlayingQueue` |
| D-MEDIA-04Q4 | Additional action | **Remove %1$s from queue**, accessible icon name; only non-current item; remove it. | `MusicNowPlaying.kt`: `MusicPlayingQueue` |

### MEDIA-04NOWL Lyrics and canvas

**Screenshot.** `desktop-media-music-lyrics.jpg`. Use local sidecar first, online match otherwise. Online tracks start automatic lookup. Active line is bold and accent-colored. Compact scrolls when the active line leaves view; canvas centers the active line. Compact lyric text is 20 sp active/15 sp other, expanded 36 sp active/22 sp other. Paired labels below are separate controls/states; no secondary-click handler.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04NOWL-01 | Different | Timed lyric text seeks to its start when clicked or keyboard-activated, but only with active playback and a known positive duration. Otherwise read-only. | `MusicNowPlaying.kt`: `MusicPlayingLyrics`, `MusicNowPlaying` |
| MEDIA-04NOWL-02 | Same | Plain lyric text has no start time; no click, focus or seek action. | `MusicNowPlaying.kt`: `MusicPlayingLyrics` |
| MEDIA-04NOWL-03 | Different | **Exit Canvas Lyrics** accessible icon name while expanded; click/focused activation returns to normal player. | `MusicNowPlaying.kt`: `MusicNowPlaying` |
| D-MEDIA-04L1 | Present | **Canvas Lyrics** accessible icon name while not expanded; activate to expand and select Lyrics. | `MusicNowPlaying.kt`: `MusicNowPlaying` |
| D-MEDIA-04L2 | Present | **Find lyrics online** when lookup hasn't already started, sidecar read finished, no lyrics are present and title/artist are nonblank. Activating starts lookup; “Online lookup sends the title, artist and duration to LRCLIB.” | `MusicNowPlaying.kt`: `MusicPlayingLyrics` |

**State precedence without lines.** Provider unavailable: “Lyrics lookup is unavailable.” Provider missing: “No matching lyrics found.” Search running or sidecar not read yet: “Looking up lyrics…”; otherwise “No lyrics available for this track.”

### MEDIA-04NOWI Info

**Screenshot.** `desktop-media-music-info.jpg`. Scroll-only; no click, context or activation actions. Omit each field whose value is blank; display headings in uppercase. Column gap 10 dp, heading 10 sp with 1.2 sp letter spacing.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-MEDIA-04I1 | Additional field | **TITLE** — track title. | `MusicNowPlaying.kt`: `MusicPlayingInfo` |
| MEDIA-04NOWI-02 | Same | **ARTIST** — track artist. | `MusicNowPlaying.kt`: `MusicPlayingInfo` |
| MEDIA-04NOWI-01 | Same | **ALBUM** — track album. | `MusicNowPlaying.kt`: `MusicPlayingInfo` |
| MEDIA-04NOWI-03 | Same | **DURATION** — formatted duration when positive. | `MusicNowPlaying.kt`: `MusicPlayingInfo` |
| MEDIA-04NOWI-04 | Different | **SOURCE** — **YouTube Music** for online song, **Navidrome** for server, **WebDAV** for WebDAV source, **This PC** otherwise. | `MusicNowPlaying.kt`: `MusicPlayingInfo` |
| MEDIA-04NOWI-05 | Different | **FORMAT** — uppercase remote suffix, else file extension, else **VIDEO** or **STREAM** for online item. | `MusicNowPlaying.kt`: `MusicPlayingInfo` |
| MEDIA-04NOWI-06 | Same | **LIBRARY** — **Liked** when true, **In Library** when false, omitted if unknown. | `MusicNowPlaying.kt`: `MusicPlayingInfo` |

### MEDIA-04PL Add to playlist

**Screenshot.** `desktop-media-music-playlist-picker.jpg`

Click local playlist; Escape dismisses picker without queue change.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04PL-01 | Different | New playlist: Open name entry and add track to new list. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicPages.kt`: `MusicPlaylistPicker` |
| MEDIA-04PL-02 | Different | Playlist: Add track to selected list. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicPages.kt`: `MusicPlaylistPicker` |
| MEDIA-04PL-03 | Different | Cancel: Return without adding. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `MusicPages.kt`: `MusicPlaylistPicker` |

### MEDIA-04VID Music video

**Screenshot.** `desktop-media-music-music-video.jpg`

A separate native media surface renders video; do not use TV Music video controls as WebView inventory.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04VID-01 | Different | Back to Now Playing: Return to audio player. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-02 | Different | Previous track: Previous track. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-03 | Different | Back 10 seconds: Seek −10 seconds. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-04 | Different | Play: Resume video. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-05 | Different | Pause: Pause video. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-06 | Different | Forward 10 seconds: Seek +10 seconds. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-07 | Different | Next track: Next track. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-08 | Different | Shuffle / Shuffle on: Shuffle music queue. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-09 | Different | Repeat / Repeat all / Repeat one: Cycle Off → All → One → Off. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-10 | Different | Up next: Open queued tracks. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-11 | Different | Close: Close Up Next. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-12 | Different | Switch to audio: Resume song as audio. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |
| MEDIA-04VID-13 | Different | Back to song: Return to audio. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `NativeOnlinePlayback.kt`; `MusicNowPlaying.kt`: `MusicNowPlayingPreviewSurface` |

### MEDIA-04SET Music settings

**Screenshot.** `desktop-media-music-settings.jpg`

Desktop preferences distinguish online quality and Navidrome server transcode. Horizontal choices scroll when they do not fit.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04SET-01 | Different | **Audio quality**, three choices below. Default **High (Best available)**. “Preferred stream bitrate for online YouTube Music playback.” | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-02 | Different | **Play the next local track**, default on when `autoplay` is absent. Advances local tracks; not TV’s queue-end radio. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-03 | Different | **Track transitions**, three choices below. Default **Gapless**. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-04 | Different | **Skip silence**, default off. The sound filter removes silence beyond 1 second under −55 dB. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-05 | Different | **Speed   ·   %1$s×**, default 1×, range 0.5–2×. Separate slower and faster actions below. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-06 | Different | **Equalizer**, six choices below. Default **Flat**, not Off. Flat and Off both apply no band filter. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-07 | Different | Download quality appears in the Downloads host, not in **Playback**. The same online quality enum is used, with High as the absent/invalid saved-value fallback. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-08 | Different | **Sleep timer** when off (default); while armed: “Sleep timer · %1$s min left”. If there is no current track, show “Start playing music to arm the sleep timer.” instead of chips. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-09 | Different | Music while browsing controls whether audio continues while Media pages change; video playback makes it give way. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-10 | Different | Desktop music background permission controls pause on window hiding and separate tray-work handling. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |
| MEDIA-04SET-11 | Different | Integration pages route from Music options. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`, `WindowsMediaOptions` |


**Desktop choices.** In source order below. Select by primary click or focused activation. Server quality choices follow the transition chips and show “Applies to the next track on Navidrome/Subsonic servers that support conversion. Other sources keep their original quality.” **Play the next local track** follows the server choices. **Skip silence** follows equalizer and precedes speed. The timer only exposes choices while a track exists; its state is not a saved Music preference.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-MEDIA-04SET-Q1 | Desktop choice | **Low (~96 kbps)** — 110 kbps ceiling. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-Q2 | Desktop choice | **Medium (~192 kbps)** — 210 kbps ceiling. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-Q3 | Desktop choice | **High (Best available)** — Uncapped; default. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-F1 | Desktop choice | **Gapless** — 0 seconds; default. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-F2 | Desktop choice | **Fade 2s** — 2-second fade. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-F3 | Desktop choice | **Fade 4s** — 4-second fade. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-R1 | Desktop choice | **Best available** — No conversion limit; default. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-R2 | Desktop choice | **Low · 96 kbps** — 96 kbps conversion request. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-R3 | Desktop choice | **Medium · 192 kbps** — 192 kbps conversion request. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-R4 | Desktop choice | **High · 320 kbps** — 320 kbps conversion request. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-T1 | Desktop choice | **Off** — No band filter. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-T2 | Desktop choice | **Flat** — No band filter; default. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-T3 | Desktop choice | **Bass boost** — Bass preset. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-T4 | Desktop choice | **Vocals** — Vocal preset. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-T5 | Desktop choice | **Treble boost** — Treble preset. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-T6 | Desktop choice | **Rock** — Rock preset. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-S1 | Desktop choice | **Slower** — Subtract 0.25×, clamped to 0.5×. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-S2 | Desktop choice | **Faster** — Add 0.25×, clamped to 2×. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-L0 | Desktop choice | **Off** — Cancel the timer; default. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-L1 | Desktop choice | **15m** — Arm for 15 minutes. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-L2 | Desktop choice | **30m** — Arm for 30 minutes. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-L3 | Desktop choice | **45m** — Arm for 45 minutes. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-L4 | Desktop choice | **60m** — Arm for 60 minutes. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |
| D-MEDIA-04SET-L5 | Desktop choice | **90m** — Arm for 90 minutes. | `MediaControls.kt`: `MusicPreferences`, `MusicSleepTimerOptions`; `DeskSettings.kt`: preference reads |

### MEDIA-04INT Music integrations

**Screenshot.** `desktop-media-music-integrations.jpg`

Open service-specific forms from Music options. Last.fm scrobbling does not source the track.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04INT-01 | Different | Link Navidrome: Open Navidrome setup. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-02 | Different | Open Navidrome: Open connected library. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-03 | Different | Username: Enter account username. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-04 | Different | Password: Enter masked password. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-05 | Different | Log in: Request sign-in. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-06 | Different | Link with phone: Open local phone setup. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-07 | Different | Turn scrobbling on: Start scrobbling. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-08 | Different | Turn scrobbling off: Stop scrobbling. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-09 | Different | Sign out: End Last.fm session. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-10 | Different | Add a source: Open Sources. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-11 | Different | Manage sources: Open Sources. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-12 | Different | Set up WebDAV: Open WebDAV setup. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |
| MEDIA-04INT-13 | Different | Open WebDAV: Browse WebDAV. Use the Desktop equivalent by click/focus rather than the TV D-pad path. | `WindowsMusicIntegrations.kt`; `MediaControls.kt`: `WindowsMediaOptions` |

### MEDIA-04ACCT YouTube Music account

**Screenshot.** `desktop-media-music-account.jpg`

Standalone TV-code and account picker dialogs; not an inline TV account pane. Escape closes active dialog.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04ACCT-01 | Different | Sign in with a TV code: Request TV code. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: account dispatch; `TvYouTubeAuth.kt`; `YouTubeAccountOptions.kt` |
| MEDIA-04ACCT-02 | Different | Add another account: Request code for another account. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: account dispatch; `TvYouTubeAuth.kt`; `YouTubeAccountOptions.kt` |
| MEDIA-04ACCT-03 | Different | Account row: Select account. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: account dispatch; `TvYouTubeAuth.kt`; `YouTubeAccountOptions.kt` |
| MEDIA-04ACCT-04 | Different | Applies to: Change/browse profile scope. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: account dispatch; `TvYouTubeAuth.kt`; `YouTubeAccountOptions.kt` |
| MEDIA-04ACCT-05 | Different | Sign out of YouTube Music: Sign out from YouTube Music. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: account dispatch; `TvYouTubeAuth.kt`; `YouTubeAccountOptions.kt` |
| MEDIA-04ACCT-06 | Different | Cancel: Cancel pending sign-in. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `music/UnifiedMusicScreen.kt`: account dispatch; `TvYouTubeAuth.kt`; `YouTubeAccountOptions.kt` |

### MEDIA-04SRC Sources

**Screenshot.** `desktop-media-music-sources.jpg`

Configure optional music sources in Desktop options; local servers are separate.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04SRC01 | Different | Addon URL: Enter an addon endpoint. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |
| MEDIA-04SRC02 | Different | Test & add: Validate and add accepted manifest. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |
| MEDIA-04SRC03 | Different | **Prefer matching add-on recordings** toggles lookup of enabled matching add-on recordings before YouTube audio. Default off: `WindowsMusicAddons.enabled` only returns true for the stored string `true`. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |
| MEDIA-04SRC04 | Different | Quality: Cycle provider values, wrap at end. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |
| MEDIA-04SRC05 | Different | Test: Check installed source; report manifest name/version or failure. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |
| MEDIA-04SRC06 | Different | Turn off: Skip source in search/playback. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |
| MEDIA-04SRC07 | Different | Turn on: Restore source availability. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |
| MEDIA-04SRC08 | Different | Remove: Remove source from registry. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `WindowsMusicAddonOptions.kt`; `WindowsMusicAddons.kt` |

### MEDIA-04NAV Navidrome

**Screenshot.** `desktop-media-music-navidrome.jpg`

Connect/browse a server inside Desktop Music; click albums/playlists and audio rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04NAV01 | Different | Refresh: Reload linked library. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV02 | Different | Server: Open connection editor. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV03 | Different | Link with phone: Start or use phone setup. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV04 | Different | Show new QR: Refresh setup link. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV05 | Different | Server URL: Set server address. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV06 | Different | Username: Set login name. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV07 | Different | Password: Set login password. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV08 | Different | Connect: Verify/save server connection. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV09 | Different | Cancel: Leave editing. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV10 | Different | Albums: List albums. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV11 | Different | Playlists: List provider playlists. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV12 | Different | Album: Open album detail. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV13 | Different | Playlist: Open playlist detail. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV14 | Different | Play album: Start track list. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV15 | Different | Play: Start playlist. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV16 | Different | Save to Library: Save a library copy/reference from source playlist. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |
| MEDIA-04NAV17 | Different | Track: Play at this position. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicServerPage.kt`; `MusicServer.kt` |

### MEDIA-04DAV WebDAV

**Screenshot.** `desktop-media-music-webdav.jpg`

Server/folder browser; click folder to enter or file to play. Server clients and local files are separate.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04DAV01 | Different | Refresh: Reload current folder. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV02 | Different | Server: Edit connection. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV03 | Different | Link with phone: Open phone setup. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV04 | Different | Server URL: Enter endpoint. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV05 | Different | Username: Enter credentials. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV06 | Different | Password: Enter credentials. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV07 | Different | Connect: Save validated configuration. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV08 | Different | Save changes: Update connection. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV09 | Different | Cancel: Close edit form without applying changes. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV10 | Different | Back: Move to parent. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV11 | Different | Play folder: Play available audio in current folder. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV12 | Different | Folder: Descend into folder. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |
| MEDIA-04DAV13 | Different | Audio file: Start playback at selected file. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicWebDavPage.kt`; `MusicWebDav.kt` |

### MEDIA-04PTY Music Party

**Screenshot.** `desktop-media-music-party.jpg`

Music Party is a queue-submission host dialog, not Watch Party or synchronized guest playback.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-04PTY01 | Different | Start party: Open guest queue session. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY02 | Different | Approval: Off: Require approval for additions. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY03 | Different | Approval: On: Turn off approval requirement. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY04 | Different | Lock: Stop new additions. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY05 | Different | Unlock: Reopen additions. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY06 | Different | Skip: Advance current song. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY07 | Different | Clear up next: Empty future queue. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY08 | Different | Approve {title}: Admit request to queue. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY09 | Different | Decline {title}: Dismiss request. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY10 | Different | Remove queue entry: Remove one future song. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |
| MEDIA-04PTY11 | Different | End party: Stop guest session. Desktop layout is the native surface described above; its exact action/order needs verification where no matching control is cited. | `MusicPartyPage.kt`; `MusicParty.kt` |

### MEDIA-05 Basic Music files, queue, playlists and connection dialogs

**Screenshot.** `desktop-media-music-local-files.jpg`

No separate Android basic module surface. Desktop Local/servers contains local browser and provider pages.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-05A | Different | No standalone Android Basic Music route; Back belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05B | Different | No standalone Android Basic Music route; On this TV belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05C | Different | No standalone Android Basic Music route; Previous belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05D | Different | No standalone Android Basic Music route; Pause belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05E | Different | No standalone Android Basic Music route; Play belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05F | Different | No standalone Android Basic Music route; Next belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05G | Different | No standalone Android Basic Music route; Queue belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05H | Different | No standalone Android Basic Music route; Choose files belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05I | Different | No standalone Android Basic Music route; Find belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05J | Different | No standalone Android Basic Music route; Shuffle off belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05K | Different | No standalone Android Basic Music route; Shuffle on belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05L | Different | No standalone Android Basic Music route; Repeat off belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05M | Different | No standalone Android Basic Music route; Repeat all belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05N | Different | No standalone Android Basic Music route; Repeat one belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05O | Different | No standalone Android Basic Music route; −10 s belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05P | Different | No standalone Android Basic Music route; +10 s belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05Q | Different | No standalone Android Basic Music route; Save playlist belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05R | Different | No standalone Android Basic Music route; Clear search belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05S | Different | No standalone Android Basic Music route; Options belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05T | Different | No standalone Android Basic Music route; Remove playlist belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05U | Different | No standalone Android Basic Music route; Refresh belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05V | Different | No standalone Android Basic Music route; Add to queue belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05W | Different | No standalone Android Basic Music route; Add to favorites belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05X | Different | No standalone Android Basic Music route; Remove from favorites belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05Y | Different | No standalone Android Basic Music route; Connect belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05Z | Different | No standalone Android Basic Music route; Disconnect belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |
| MEDIA-05AA | Different | No standalone Android Basic Music route; Cancel belongs to the Desktop Local & servers or transfer host if exposed. | `MusicPages.kt`: `MusicBrowser`; `MusicServerPage.kt`; `MusicWebDavPage.kt` |

### MEDIA-06 Music Downloads

**Screenshot.** `desktop-media-music-downloads.jpg`. Saved catalog tracks appear under **Downloaded Tracks** within Library when there is at least one. Local copy progress is shown by `TransferRow` separately. A 36 dp catalog track icon changes per state; progress ring is determinate when progress is known and positive during active work, otherwise spins in a 1100 ms loop. No right-click action on this icon. Click or keyboard-activate a focused button; disabled controls ignore activation.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-06A | Missing | No separate TV-style Downloads route to close; use Library navigation. | `UnifiedMusicScreen.kt`: `UnifiedLibraryTab` |
| MEDIA-06B | Missing | No **Pause all** on Library's downloaded catalog shelf or the local transfer rows. | `UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `TransferRow` |
| MEDIA-06C | Missing | No **Resume all** button in these rows; network-triggered resume is not a user control. | `WindowsOnlineMusicDownloads.kt`: `resumeAllIfUnmetered`; `MusicPages.kt`: `TransferRow` |
| MEDIA-06D | Missing | No **Clear Finished** button in these surfaces. | `UnifiedMusicScreen.kt`: `UnifiedLibraryTab`; `MusicPages.kt`: `TransferRow` |
| MEDIA-06E | Different | Completed icon says **Downloaded** and does not remove the saved track when activated. | `MusicAuroraAndVinyl.kt`: `DownloadProgressRingButton`; `UnifiedMusicScreen.kt`: `onDownloadSong` |
| MEDIA-06F | Same | **Retry download** for failed catalog job; activation retries by video ID. | `UnifiedMusicScreen.kt`: `onDownloadSong`; `MusicAuroraAndVinyl.kt`: `DownloadProgressRingButton` |
| MEDIA-06G | Same | **Cancel download** for queued, downloading or paused catalog job; activation cancels by video ID. | `UnifiedMusicScreen.kt`: `onDownloadSong`; `MusicAuroraAndVinyl.kt`: `DownloadProgressRingButton` |
| MEDIA-06H | Same | Activate completed catalog track row (not the download icon) to play from its index within saved songs. | `UnifiedMusicScreen.kt`: `UnifiedLibraryTab`, `OnlineTrackRow` |
| D-MEDIA-06A | Present | **Download track** on catalog track with no stored job; activate to enqueue. | `UnifiedMusicScreen.kt`: `onDownloadSong`; `MusicAuroraAndVinyl.kt`: `DownloadProgressRingButton` |
| D-MEDIA-06B | Local transfer | **Pause** for queued or saving row; pause this job. | `MusicPages.kt`: `TransferRow` |
| D-MEDIA-06C | Local transfer | **Resume** for paused row; restart this track. | `MusicPages.kt`: `TransferRow` |
| D-MEDIA-06D | Local transfer | **Retry** for failed row; restart this track. | `MusicPages.kt`: `TransferRow` |
| D-MEDIA-06E | Local transfer | **Cancel** after Pause/Resume/Retry in all local transfer states; cancel job. | `MusicPages.kt`: `TransferRow` |

**Local status copy.** “Queued”; “Saving” without progress or “Saving   ·   %1$s%” with progress; “Paused   ·   Resume restarts this track”; “Failed. Check the format, connection and folder.”

### MEDIA-07 VPN profiles and protection

**Screenshot.** `desktop-media-vpn-profiles.jpg` · `desktop-media-vpn-protection.jpg` · `desktop-media-vpn-profile.jpg` · `desktop-media-vpn-service-login.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| MEDIA-07A | Different | Import profile opens OS picker for `.conf`/`.ovpn`; `.conf` selects WireGuard. | `PlatformVpnProfilesRow.desktop.kt`: `chooseWindowsVpnFile`, `WindowsVpnProfilesDialog` |
| MEDIA-07B | Different | Same chooser; `.ovpn` selects OpenVPN. Runtime requires helper plus OpenVPN library for this protocol. | `chooseWindowsVpnFile`; `WindowsVpnSession.kt`: `bundledExecutable` |
| MEDIA-07C | Different | Playback protection chooses Off, HTTP only, HTTP and HTTPS, Playback, playlists and guides, or Playback and app web requests. The last choice applies to app HTTP requests, not an OS-wide VPN. | `WindowsVpnProfilesDialog`, `scopeLabel`; `WindowsPlaybackVpn.kt` |
| MEDIA-07D | Different | “Use for every profile” on selected VPN profile edit; not protection mode. | `WindowsVpnProfilesDialog` |
| MEDIA-07E | Missing | No Android Allow LAN access toggle in Desktop dialog. External apps, network shares and local automation are excluded from app web routing by design. | `WindowsVpnProfilesDialog` |
| MEDIA-07F | Missing | No Android Live TV around VPN cycle in this dialog. | `WindowsVpnProfilesDialog` |
| MEDIA-07G | Missing | No Android Trailers outside VPN switch in this dialog. | `WindowsVpnProfilesDialog` |
| MEDIA-07H | Same | Click saved row to inspect protocol, selected profile and actions. | `WindowsVpnProfilesDialog` |
| MEDIA-07I | Different | Edit name, possibly enable every profile, then Save selection. | `WindowsVpnProfilesDialog` |
| MEDIA-07J | Different | Off changes routing without deleting profile. Do not treat this as deleting saved selection. | `WindowsVpnProfilesDialog`, `WindowsPlaybackVpn.kt` |
| MEDIA-07K | Same | OpenVPN service credentials route for eligible selected OpenVPN profile, distinct from the app account. | `WindowsVpnProfilesDialog` |
| MEDIA-07L | Same | Remove opens destructive confirmation with Keep profile and Remove. | `WindowsVpnProfilesDialog` |
| MEDIA-07M | Same | Save credentials from separate username/password fields capped at 1024 characters; never echo values in documentation. | `WindowsVpnProfilesDialog` |
| MEDIA-07N | Different | Back returns to profile from editing; Close dismisses top-level. Busy operation suppresses dismiss. | `WindowsVpnProfilesDialog` |

Settings → Extras → VPN is visible under the shared non-iOS gate. A visible Desktop page does not imply a usable tunnel: scope/diagnostics check bundled runtime for selected protocol, including required regular files in packaged resources. The helper is app-local, not a global host routing change. Use click or Tab and Enter; Escape unwinds scope, credentials or profile selection, unless a busy operation owns it.

## Desktop only

### D-MEDIA-01 VPN profile verification

**What it’s for.** Verify whether a selected profile can establish a tunneled connection without changing playback routing.
**Opens from.** VPN profiles → select a supported profile → Verify VPN profile. Back returns to list.
**Screenshot.** `desktop-media-vpn-verify.jpg`
**Layout.** Profile details and Verify row, then diagnostic line and buttons.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-MEDIA-01A | Verify VPN profile | Connection-check action | Test selected profile with available helper | Supported protocol |
| D-MEDIA-01B | Back | Footer action | Return to list without changing selection | Profile edit |
| D-MEDIA-01C | Save selection | Primary action | Apply selection separately from verification | Profile edit |

**States.** Separate verification success, failure to verify tunneling, and inability to start diagnostic. Verification must not change the chosen playback routing scope.
**Keyboard.** Tab to row/button and Enter; busy state temporarily blocks dismissal/action repetition.
**Rules.** Desktop bundled helper availability is resolved per protocol, not inferred from file extension alone; OpenVPN may require configured service credentials.
**Settings that change it.** Selected profile, protocol, runtime availability and credentials presence.
**Code.** `features/settings/PlatformVpnProfilesRow.desktop.kt`: `WindowsVpnProfilesDialog`; `features/vpn/WindowsVpnSession.kt`: `bundledExecutable`.

## Still to check

- `MEDIA-02U` — Verify whether provider chapters are ever passed to the native NuTube WebView state; do not assume common HTML presence means support.
- `MEDIA-01–MEDIA-03` — Verify account/download/caption exact copy, per-provider gates and native picker focus.
- `MEDIA-04LIB–MEDIA-04LOCAL` — Verify actual Desktop shelf, filter, sort, list and grid actions; do not reuse TV-only labels.
- `MEDIA-04NOW–MEDIA-04VID` — Verify Now Playing transport, playlist picker and music video actions against their separate hosts.
- `MEDIA-04SET-07` — Verify exact Downloads host placement and option labels for online transfer quality.
- `MEDIA-04INT–MEDIA-04PTY` — Verify exact service forms and redirects, profile scope, validation and failure copy.
- `MEDIA-05` — Verify local collection and transfer terminology; avoid conflating Basic Music and full Music.
- `MEDIA-07–D-MEDIA-01` — Verify per-protocol helper capabilities and native OS prompts on screen.
