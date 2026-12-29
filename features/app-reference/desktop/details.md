# Details, sources and Downloads — Desktop implementation

Source `3f7e7117d`. Paths are relative to `composeApp/src/commonMain/kotlin/com/nuvio/app/` unless prefixed `desktopMain:`. Measurements are dp unless marked otherwise. Desktop Details and Sources are separate destinations even when a backdrop makes the transition look continuous.

### DETAIL-01 Movie and series overview

**Screenshot.** [`desktop-details-movie.jpg`](images/desktop-details-movie.jpg), [`desktop-details-series.jpg`](images/desktop-details-series.jpg)

![Desktop: details movie](images/desktop-details-movie.jpg)

![Desktop: details series](images/desktop-details-series.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-01a | Different | Wide hero at 1000 and up: minimum height 660; copy column max 760, end pad 32 and bottom 40; logo 120 high/max 560 wide. On missing/broken logo the title is 48/52 sp, extra-bold, max three lines. The narrower branch uses `DetailHero` instead. | `features/details/MetaDetailsScreen.kt` (`MetaDetailsScreen`), `features/details/components/DesktopDetailHero.kt` (`DesktopDetailHero`) |
| DETAIL-01b | Same | Main Play control below synopsis; accessible click label comes from play state. Wide action row max 520. | `DesktopDetailHero.kt` (`DesktopDetailHero`), `features/details/components/DetailActionButtons.kt` |
| DETAIL-01x | Same | “Resume” for movie with unfinished progress; that takes precedence over watched. Without unfinished progress a watched movie uses “Watch again”. | `features/details/MetaDetailsScreen.kt` (`movieLikePlayLabel`, `onPrimaryPlayClick`) |
| DETAIL-01y | Different | Uses computed series-action label and its episode, not a separately positioned control. | `features/details/MetaDetailsScreen.kt` (`seriesAction`, `onPrimaryPlayClick`) |
| DETAIL-01z | Different | Series action selects its next episode and passes season, episode, poster/thumbnail and optional resume position. | `features/details/MetaDetailsScreen.kt` (`onPrimaryPlayClick`) |
| DETAIL-01aa | Same | Series action carries resume position and episode identity into playback. | `features/details/MetaDetailsScreen.kt` (`onPrimaryPlayClick`) |
| DETAIL-01ab | Same | “Choose episodes” remains enabled in the empty shuffle branch and reopens the shuffle sheet. | `features/details/MetaDetailsScreen.kt` (`playButtonLabel`, `onPrimaryPlayClick`) |
| DETAIL-01ac | Different | The long/secondary action on primary Play directly requests manual Sources when effective autoplay is available, video can stream and shuffle pool is not empty. | `features/details/MetaDetailsScreen.kt` (`onPrimaryPlayLongClick`); `features/details/components/DetailActionButtons.kt` |
| DETAIL-01ad | Missing | The title hero long-click invokes manual Sources, not the TV menu with restart. Shuffle preview and episode-specific actions have separate restart affordances. | `features/details/MetaDetailsScreen.kt` (`onPrimaryPlayLongClick`); `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-01c | Same | “Playback unavailable” replaces play label when primary playback disabled. Metadata load failure has a distinct Retry button and network-specific body. | `features/details/MetaDetailsScreen.kt`; `DesktopDetailHero.kt` |
| DETAIL-01d | Different | Movie download uses the configured detail/download control and download mode on Sources; common Downloads supports add-on and On Demand sources. | `features/details/MetaDetailsScreen.kt`; `MainAppContent.kt`; `features/streams/StreamsScreen.kt` |
| DETAIL-01e | Different | Add to library is a secondary action under collapsed action menu on wide hero. | `DesktopDetailHero.kt`; `features/details/components/DetailActionButtons.kt` |
| DETAIL-01f | Different | Same action changes to Remove from library when saved. | `DesktopDetailHero.kt` |
| DETAIL-01g | Same | Secondary/long action on library action can open list picker without removing the current save. | `features/details/MetaDetailsScreen.kt` (`TrackingListPickerDialog` call) |
| DETAIL-01h | Different | In the common action menu “Follow on Calendar” uses the current title as target; `DesktopDetailHero` does not include the bell in its dedicated wide menu. | `features/details/MetaDetailsScreen.kt` (`CalendarBellHost`); `features/details/components/DetailActionButtons.kt`; `features/details/components/DesktopDetailHero.kt` |
| DETAIL-01ae | Different | In common action menu, “Stop following on Calendar” replaces Follow for saved target. It is not in `DesktopDetailHero`’s wide action list. | `features/details/components/DetailActionButtons.kt`; `features/details/components/DesktopDetailHero.kt` |
| DETAIL-01i | Different | Watched action appears in secondary actions with outline-check icon. | `DesktopDetailHero.kt` |
| DETAIL-01j | Different | Watched toggle shows solid check and Mark as unwatched when on. | `DesktopDetailHero.kt` |
| DETAIL-01k | Same | User-rating sheet when an eligible tracking platform supports it. | `features/details/MetaDetailsScreen.kt`, `features/details/components/RatingSheet.kt` |
| DETAIL-01af | Same | Existing user score opens its editor; aggregate metadata score remains separate. | `features/details/MetaDetailsScreen.kt`; `features/details/components/RatingSheet.kt` |
| DETAIL-01l | Different | Trailer rails and hero trailer are separate; optional mute and full screen buttons occupy 48 circles with 24 icons, 32 top inset. | `DesktopDetailHero.kt`; `features/details/components/DetailTrailersSection.kt`, `HeroTrailerPlayerSurface.kt` |
| DETAIL-01m | Same | Shuffle starts from secondary actions when available. | `DesktopDetailHero.kt`; `features/details/MetaDetailsScreen.kt` |
| DETAIL-01n | Different | Active shuffle can pin action beside Play rather than hiding it in menu. | `DesktopDetailHero.kt` |
| DETAIL-01o | Different | Wide synopsis below metadata/genres, collapsed to 4 lines; genre displays at most 4 joined by “ • ” on one line. | `DesktopDetailHero.kt`; `features/details/components/ExpandableDescription.kt` |
| DETAIL-01p | Same | Production companies can open Entity Browse. | `features/details/components/DetailProductionSection.kt`; `MainAppContent.kt` (`entry<EntityBrowseRoute>`) |
| DETAIL-01q | Same | Network entries use the network identity in Entity Browse. | `features/details/components/DetailProductionSection.kt`; `TmdbEntityBrowseScreen.kt` |
| DETAIL-01r | Same | Cast portraits open person route and can carry source transition key. | `features/details/components/DetailCastSection.kt`; `navigation/Routes.kt` (`PersonDetailRoute`) |
| DETAIL-01ag | Different | Cast is a configured detail section, not the Android TV combined panel tab. | `features/details/MetaDetailsScreen.kt` (`ConfiguredMetaSections`); `features/details/components/DetailCastSection.kt` |
| DETAIL-01s | Different | Wide hero shows ordinary rating or active MDBList external-rating row, max 520 wide; external order comes from settings. | `DesktopDetailHero.kt` (`DesktopHeroMetaRow`); `features/details/components/DetailMetaInfo.kt` |
| DETAIL-01t | Same | Trailer rail invokes popup/inside-only trailer handling. | `features/details/components/DetailTrailersSection.kt`, `TrailerPlayerPopup.kt` |
| DETAIL-01u | Same | Franchise/collection rail opens title details. | `features/details/MetaDetailsScreen.kt` (`configuredMetaSectionItems`, `ConfiguredMetaSections`) |
| DETAIL-01v | Same | More Like This rail opens another detail route. | `features/details/MetaDetailsScreen.kt` (`ConfiguredMetaSections`), `features/details/components/DetailPosterRailSection.kt` |
| DETAIL-01ah | Different | Recommendations use a configured content section with related poster rail, not the TV panel tab. | `features/details/MetaDetailsScreen.kt` (`ConfiguredMetaSections`) |
| DETAIL-01ai | Different | Trailers are configured content plus optional hero background, not the TV panel tab. | `features/details/MetaDetailsScreen.kt` (`ConfiguredMetaSections`); `features/details/components/DetailTrailersSection.kt` |
| DETAIL-01aj | Different | Collection is a configured content section, not the TV panel tab. | `features/details/MetaDetailsScreen.kt` (`ConfiguredMetaSections`) |
| DETAIL-01ak | Same | “Retry” reloads metadata in the Details error surface. | `features/details/MetaDetailsScreen.kt` |
| DETAIL-01w | Same | Episodes section uses current season and route episode focus; a selected episode can open overlay or source list. | `features/details/MetaDetailsScreen.kt` (`rememberEpisodeFocusScroll`); `features/details/components/DetailSeriesContent.kt` |

### DETAIL-02 Seasons, episode overlay and season actions

**Screenshot.** [`desktop-details-episodes.jpg`](images/desktop-details-episodes.jpg), `desktop-details-episode-overlay.jpg`, `desktop-details-season-options.jpg`

![Desktop: details episodes](images/desktop-details-episodes.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-02a | Same | Season selection filters episode views; scrolling can restore season/episode route focus. | `features/details/MetaDetailsScreen.kt`; `features/details/SeriesSeasonSupport.kt` |
| DETAIL-02b | Same | Specials stay independent from numbered seasons. | `features/details/SeriesSeasonSupport.kt`; `features/details/components/DetailSeriesContent.kt` |
| DETAIL-02c | Different | Episode content can be horizontal or list; horizontal card metrics adapt to available width; watched badges are distinct from availability. | `features/details/components/DetailSeriesContent.kt` (`EpisodeHorizontalCard`, `EpisodeListCard`, `rememberEpisodeHorizontalCardMetrics`), `EpisodeAvailabilityBadge.kt` |
| DETAIL-02d | Same | Primary episode action starts normal play for a playable entry. | `features/details/MetaDetailsScreen.kt` |
| DETAIL-02e | Different | Current episode/source state is maintained separately from watched badges. | `features/details/MetaDetailsScreen.kt`, `features/streams/StreamCard.kt` |
| DETAIL-02f | Same | An unavailable episode cannot dispatch playback. | `features/details/MetaDetailsScreen.kt`; `features/details/components/EpisodeAvailabilityBadge.kt` |
| DETAIL-02g | Same | Manual source action bypasses automatic result selection. | `features/details/MetaDetailsScreen.kt`; `features/streams/StreamLaunchStore.kt` |
| DETAIL-02h | Same | Start from beginning passes an explicit restart intent rather than clearing history. | `features/details/MetaDetailsScreen.kt` |
| DETAIL-02i | Same | Marks watched in episode action sheet. | `features/details/components/EpisodeWatchedActionSheet.kt` (`EpisodeWatchedActionSheet`) |
| DETAIL-02j | Same | Marks unwatched when currently watched. | `EpisodeWatchedActionSheet.kt` |
| DETAIL-02k | Same | Rewatch state can be marked in active rewatch run. | `features/details/EpisodeRewatchActions.kt`; `EpisodeWatchedActionSheet.kt` |
| DETAIL-02l | Same | Rewatch mark can be cleared independently of watched. | `features/details/EpisodeRewatchActions.kt`; `EpisodeWatchedActionSheet.kt` |
| DETAIL-02m | Same | Mark season watched from its season sheet. | `EpisodeWatchedActionSheet.kt` (`SeasonWatchedActionSheet`) |
| DETAIL-02n | Same | Clears season watched state when fully watched. | `EpisodeWatchedActionSheet.kt` (`SeasonWatchedActionSheet`) |
| DETAIL-02o | Same | Bulk action for earlier episodes. | `features/details/MetaDetailsScreen.kt`; `EpisodeWatchedActionSheet.kt` |
| DETAIL-02p | Same | Bulk action for prior seasons. | `EpisodeWatchedActionSheet.kt` (`SeasonWatchedActionSheet`) |
| DETAIL-02q | Same | Rate episode opens rating UI; external episode score display is independent of user action. | `features/details/MetaDetailsScreen.kt`; `features/details/EpisodeRatingsVisibility.kt` |
| DETAIL-02s | Same | An existing score can be edited from episode actions and the rating sheet. | `features/details/MetaDetailsScreen.kt`; `features/details/components/RatingSheet.kt` |
| DETAIL-02r | Same | Episode comments open detail comments flow when available. | `features/details/MetaDetailsScreen.kt`; `features/details/components/DetailCommentsSection.kt` |

### DETAIL-03 Shuffle and download episode picker

**Screenshot.** `desktop-details-shuffle.jpg`, `desktop-details-download-episode.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-03b | Same | “Unwatched episodes” draws an unwatched candidate; disabled with no unwatched episodes. | `features/shuffle/EpisodeShuffleSheet.kt` (`EpisodeShuffleSheet`) |
| DETAIL-03a | Same | “All episodes” permits watched episodes. Click draws and opens preview. | `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-03c | Same | “Play episode” submits chosen pool and plays preview when playable. While saving, “Starting shuffle…”. | `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-03i | Same | “Resume” replaces Play episode for resumable preview. Nonplayable preview shows “Playback unavailable”. | `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-03j | Same | “Shuffle again” draws a different candidate when there is more than one. | `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-03k | Same | Back chevron returns to pool selector if not starting. | `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-03l | Different | “Play manually” is a separate full-width text button when selected episode can stream and callback is supplied. No hold required. | `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-03m | Different | “Start from beginning” is a separate preview action when resume and callback available. | `features/shuffle/EpisodeShuffleSheet.kt` |
| DETAIL-03d | Different | Shuffle uses a sheet instead of a TV centered dialog. | `features/details/MetaDetailsScreen.kt` (`EpisodeShuffleSheet` call) |
| DETAIL-03e | Different | Choose an episode is full-screen, not dialog-first; season chips scroll horizontally with 8 gap, starting at first eligible season. | `features/details/EpisodeDownloadPicker.kt` (`EpisodeDownloadPicker`) |
| DETAIL-03f | Different | Rows ≥56 high, 10 vertical padding, 12 icon/text gap; click chooses named episode and opens download sources. Episodes must have season/episode numbers and be released; duplicates by season/episode are removed. | `features/details/EpisodeDownloadPicker.kt` (`EpisodeDownloadPicker`); `MainAppContent.kt` |
| DETAIL-03g | Same | Error displays Retry triggering metadata reload. | `features/details/EpisodeDownloadPicker.kt` (`EpisodeDownloadPicker`) |
| DETAIL-03h | Different | 48 Back button in header; loading spinner and no-episodes message use remaining space. | `features/details/EpisodeDownloadPicker.kt` (`EpisodeDownloadPicker`) |

### DETAIL-04 Trailers, synopsis, ratings and comments

**Screenshot.** `desktop-details-trailer.jpg`, `desktop-details-rating.jpg`, `desktop-details-comment.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-04a | Different | Hero trailer is a background player surface; an explicitly chosen trailer uses popup and its controls. | `features/details/components/HeroTrailerPlayerSurface.kt`, `TrailerPlayerPopup.kt`; `features/trailer/TrailerPlayer.kt` |
| DETAIL-04b | Different | Dismiss via popup/navigation and controls rather than the TV persistent Back hint. | `features/details/components/TrailerPlayerPopup.kt`, `features/trailer/TrailerPlayerControls.kt` |
| DETAIL-04c | Different | Trailer playback resolves/extracts independently of main source route; failure state belongs to popup. | `features/trailer/TrailerPlaybackResolver.kt`, `TrailerPlaybackState.kt`; `desktopMain:features/trailer/TrailerExtractionPlatform.desktop.kt` |
| DETAIL-04d | Same | Trailer has its own playhead controls. | `features/trailer/TrailerPlayerControls.kt` |
| DETAIL-04e | Different | Expandable synopsis renders in detail content rather than using a TV hold-to-dismiss reading overlay. | `features/details/components/ExpandableDescription.kt` |
| DETAIL-04f | Different | User score selection uses modal sheet. | `features/details/components/RatingSheet.kt`, `RatingStars.kt` |
| DETAIL-04g | Same | Remove clears a saved score when present. | `features/details/components/RatingSheet.kt` |
| DETAIL-04h | Same | Save applies selected score to active provider. | `features/details/components/RatingSheet.kt` |
| DETAIL-04i | Same | User-rating provider is distinct from read-only aggregate ratings. | `features/details/components/RatingSheet.kt`, `DetailMetaInfo.kt` |
| DETAIL-04l | Missing | Desktop requests only title comments, with no Show mode button. | `features/details/MetaDetailsScreen.kt` (`shouldShowComments`, `getCommentsPage`); `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04m | Missing | Desktop has no Episode mode button. | `features/details/MetaDetailsScreen.kt` (`shouldShowComments`, `getCommentsPage`); `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04n | Missing | Desktop has no Change Episode action in Comments. | `features/details/MetaDetailsScreen.kt` (`shouldShowComments`, `getCommentsPage`); `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04o | Missing | No episode picker or Specials option in Desktop Comments. | `features/details/MetaDetailsScreen.kt` (`shouldShowComments`, `getCommentsPage`); `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04p | Missing | No episode picker or season option in Desktop Comments. | `features/details/MetaDetailsScreen.kt` (`shouldShowComments`, `getCommentsPage`); `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04q | Missing | No episode picker or episode selection in Desktop Comments. | `features/details/MetaDetailsScreen.kt` (`shouldShowComments`, `getCommentsPage`); `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04r | Same | “Retry” requests page 1 again with forced refresh. First fetch waits 250 ms after title metadata; requires Comments enabled, Trakt connected and movie or supported episodic type, excluding anime. Empty success can hide the entire section. | `features/details/MetaDetailsScreen.kt` (`shouldShowComments`, `getCommentsPage`); `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04j | Same | Comment card opens selected comment text. | `features/details/components/DetailCommentsSection.kt` |
| DETAIL-04k | Different | Desktop sheet rather than TV full-screen reader. Previous and Next chevrons are clickable when available; click “This comment contains spoilers and has been hidden.” to reveal the body. Body scrolls independently; author, timestamp, review marker, rating and like count are display-only. | `features/details/components/CommentDetailSheet.kt` (`CommentDetailSheet`) |
| DETAIL-04s | Different | Spoiler card reads “This comment contains spoilers.”; inside sheet click “This comment contains spoilers and has been hidden.” to reveal it. | `features/details/components/DetailCommentsSection.kt`; `CommentDetailSheet.kt` |
| DETAIL-04t | Different | Click enabled Previous chevron. Disabled without earlier review. | `features/details/components/CommentDetailSheet.kt` |
| DETAIL-04u | Different | Click enabled Next chevron; shows next available item or requests more. Appends unique IDs; rail also prefetches when within last 3 items. | `features/details/components/CommentDetailSheet.kt`; `DetailCommentsSection.kt`; `features/details/MetaDetailsScreen.kt` |

### DETAIL-05 Person and credited entity browse

**Screenshot.** `desktop-details-person.jpg`, `desktop-details-entity.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-05a | Different | Wide breakpoint 900; 392 identity sidebar, 1 divider, right content left inset 40 and rail gaps 34. Identity inset 40/36, top 72 desktop, bottom 42; 148 avatar in 162 frame. Narrow hero avatar collapses 140 → 72. Back 48 with 24 icon. | `features/details/PersonDetailScreen.kt` (`PersonDetailScreen`, `WidePersonDetailContent`, `PersonIdentitySidebar`, `HeroSection`) |
| DETAIL-05b | Different | Desktop uses populated credit rails/groups rather than the TV single All/Movies/Series filter presentation. | `features/details/PersonDetailScreen.kt` (`PersonDetailContent`) |
| DETAIL-05c | Different | Movie credits rendered under their applicable rail. | `features/details/PersonDetailScreen.kt` (`PersonDetailContent`) |
| DETAIL-05d | Different | Series credits rendered under their applicable rail. | `features/details/PersonDetailScreen.kt` (`PersonDetailContent`) |
| DETAIL-05e | Same | Click enters content detail, Back restores person route. | `MainAppContent.kt` (`entry<PersonDetailRoute>`); `features/details/PersonDetailScreen.kt` |
| DETAIL-05f | Different | Entity shares 900 breakpoint, 392 sidebar; identity logo 184 × 104 with radius 18/padding 18; related works on right or below in compact view. | `features/details/TmdbEntityBrowseScreen.kt` (`TmdbEntityBrowseScreen`, `WideEntityBrowseContent`, `EntityIdentitySidebar`) |
| DETAIL-05g | Same | Person/entity load failures have separate retry surfaces; initial identity can be shown in skeleton. | `features/details/PersonDetailScreen.kt` (`PersonDetailError`, `PersonDetailSkeleton`); `TmdbEntityBrowseScreen.kt` (`EntityBrowseError`, `EntityBrowseSkeleton`) |

### DETAIL-06 Sources and provider filters

**Screenshot.** [`desktop-details-sources.jpg`](images/desktop-details-sources.jpg), `desktop-details-download-sources.jpg`

![Desktop: details sources](images/desktop-details-sources.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-06a | Different | Split pane at viewport ≥768; wide left title logo 120 high. Right pane inset 60 top/12 end/12 bottom, radius 24, padding 16, backdrop haze 56. Back top 32 and 48 target/24 icon. Below 768 stack artwork/header and stream list; movie hero 140/80 logo, episode header 220. | `features/streams/StreamsScreen.kt` (`StreamsScreen`, `MobileStreamsLayout`, `MovieHeroBlock`, `EpisodeHeroBlock`, `ResumeBanner`); `StreamsTabletLayout.kt` (`TabletStreamsLayout`) |
| DETAIL-06l | Different | Positive percentage takes precedence over time and rounds to nearest integer percent; “Resume from {percent}%” or “Resume from {time}”. No banner if restart requested or progress explicitly not resumable. Radius 18 dp, 14 × 10 dp padding. | `features/streams/StreamsScreen.kt` (`resolveStreamResumeState`, `ResumeBanner`) |
| DETAIL-06m | Same | Refresh icon starts lookup again; selected filter does not change on hover. | `features/streams/ProviderFilterRow.kt` (`RefreshChip`) |
| DETAIL-06b | Same | All filter chip 36 high, radius 16, side pad 14; resets to all results. | `features/streams/ProviderFilterRow.kt` (`ProviderFilterRow`, `FilterChip`) |
| DETAIL-06c | Same | Provider pills align after refresh/All; gap 8, row inset 12 × 8. | `features/streams/ProviderFilterRow.kt` |
| DETAIL-06d | Different | Active scrapers block (16 × 8 pad, 6 under label, badge gap 4) and provider headings can show “Fetching…” before cards arrive. | `features/streams/StreamsTabletLayout.kt` (`ActiveScrapersStatusBlock`); `StreamsScreen.kt` (`StreamSectionHeader`, `StreamSourceHeader`) |
| DETAIL-06e | Different | Click card to select; secondary click/long selection opens actions only outside download mode and only for direct-link, browser, eligible debrid or server-preparation rows. Card radius 12 dp, minimum height 68 dp, pad 14 dp, optional provider art slot 28 dp. | `features/streams/StreamsScreen.kt` (`StreamList`); `features/streams/StreamCard.kt` |
| DETAIL-06f | Same | File-size badge enabled by default, shown only if size is present. | `features/streams/StreamBadgeSettingsRepository.kt`; `StreamCard.kt` |
| DETAIL-06g | Different | Imported rule badges can sit above/below label area; logo default off (TV on). Placement defaults Bottom; background Normal, alternate Cinematic. | `features/streams/StreamBadgeSettingsRepository.kt` (`StreamBadgePlacement`, `StreamBackgroundMode`); `StreamCard.kt` |
| DETAIL-06h | Different | Refresh icon starts a new lookup. Inline list can show failed add-on and retrying notices while other results remain visible. | `features/streams/ProviderFilterRow.kt` (`RefreshChip`), `StreamsScreen.kt` (`StreamList`) |
| DETAIL-06i | Same | “Choose a download source” heading in download mode, 12 × 6 padding. | `features/streams/StreamsScreen.kt` (`DownloadSourceHeading`) |
| DETAIL-06n | Same | A matching host source is an outlined card above provider rows for a guest, with “Shared by {host}”. Matching ordinary results are labeled “Party’s source”. Clicking the shared card does not store it for last-link reuse. | `StreamDestination.kt`; `features/streams/StreamsScreen.kt` (`StreamList`) |
| DETAIL-06j | Different | Switch to Internal option appears in right-click actions when current default is external, rather than TV's explicit picker. | `features/streams/StreamsScreen.kt` (`StreamActionsSheet`) |
| DETAIL-06k | Different | Switch to External option appears when external playback is supported and not current default. | `features/streams/StreamsScreen.kt` (`StreamActionsSheet`) |
| DETAIL-06o | Same | “Cancel” dismisses “P2P Streaming” and drops the pending stream. When it was automatic, skips that candidate and consumes pending autoplay. An unsupported torrent is a distinct path and may show a limitation toast. | `StreamDestination.kt` (`requestOrOpenP2pStream`); `features/p2p/P2pConsentDialog.kt`; `features/streams/StreamsScreen.kt` |
| DETAIL-06p | Same | “Enable P2P” saves the setting and opens the pending stream. Consent requires a torrent info hash, platform P2P support and P2P off; no prompt when P2P already enabled. Same title and legal copy as TV. | `StreamDestination.kt`; `features/p2p/P2pConsentDialog.kt` |

### DETAIL-07 Autoplay, quality and source kinds

**Screenshot.** `desktop-details-autoplay-wait.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-07a | Same | Manual policy displays Sources instead of dispatching automatically. | `features/streams/StreamAutoPlayPolicy.kt`, `StreamAutoPlayModels.kt` |
| DETAIL-07b | Same | First eligible stream policy. | `features/streams/StreamAutoPlaySelector.kt` |
| DETAIL-07d | Same | Quality Rank uses ranked candidates; independent from list “Best Quality First”. | `features/streams/StreamAutoPlaySelector.kt`, `features/streams/quality/StreamQualityRank.kt`, `features/settings/QualityRulesSettings.kt` |
| DETAIL-07c | Same | Regex policy matches candidate text; pattern is trimmed before use. | `features/streams/StreamAutoPlayPolicy.kt`, `StreamAutoPlaySelector.kt` |
| DETAIL-07e | Same | All Sources lets configured eligible providers compete. | `features/streams/StreamAutoPlayModels.kt`, `StreamAutoPlaySelector.kt` |
| DETAIL-07f | Same | Installed-add-ons scope limits provider groups. | `features/streams/StreamAutoPlaySelector.kt` |
| DETAIL-07g | Same | Enabled-plugins scope limits provider groups. | `features/streams/StreamAutoPlaySelector.kt` |
| DETAIL-07l | Same | Allowed Addons chooses a subset; Desktop includes the built-in Usenet source as an eligible add-on. | `features/settings/PlaybackStreamSettings.kt`, `PlaybackStreamDialogs.kt` |
| DETAIL-07m | Same | Allowed Plugins chooses a subset when plugins are available/enabled for that scope. | `features/settings/PlaybackStreamSettings.kt`, `PlaybackStreamDialogs.kt` |
| DETAIL-07n | Same | Timeout slider shows Instant, seconds, or Unlimited. Like TV, missing value defaults to 3 s; stored legacy 11 migrates to Unlimited. It is not the player startup watchdog. | `features/settings/PlaybackStreamSettings.kt`, `PlaybackStreamDialogs.kt` |
| DETAIL-07o | Same | Regex Pattern dialog writes the pattern for regex selection mode. | `features/settings/PlaybackStreamSettings.kt`, `PlaybackStreamDialogs.kt` |
| DETAIL-07o1 | Same | “Any 1080p+” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o2 | Same | “4K / Remux” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o3 | Same | “1080p Standard” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o4 | Same | “720p / Smaller” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o5 | Same | “WEB Sources” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o6 | Same | “BluRay Quality” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o7 | Same | “HEVC / x265” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o8 | Same | “AVC / x264” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o9 | Same | “HDR / Dolby Vision” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o10 | Same | “Dolby Atmos / DTS” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o11 | Same | “English” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o12 | Same | “No CAM/TS” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o13 | Same | “No REMUX/HDR” sets the same draft pattern and clears validation error. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o14 | Different | Blank field reads “No pattern set. Example: 4K\|2160p\|Remux”. Click edits the single-line field. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o15 | Same | “Cancel” dismisses without saving. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o16 | Different | “Clear” clears the draft and validation message without saving. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`) |
| DETAIL-07o17 | Same | “Save” trims and validates; invalid pattern leaves the dialog with “Invalid regex pattern”. Empty is valid. | `features/settings/PlaybackStreamDialogs.kt` (`StreamAutoPlayRegexDialog`); `features/settings/PlaybackStreamSettings.kt` |
| DETAIL-07p | Same | “Source order” keeps provider ordering; the choice is in Quality Rules. | `features/settings/QualityRulesSettings.kt` (`sortLabel`) |
| DETAIL-07q | Same | “Best quality first” changes the visible list independently of the autoplay policy. | `features/settings/QualityRulesSettings.kt` (`sortLabel`); `features/streams/StreamsScreen.kt` (`StreamList`) |
| DETAIL-07r | Different | Same title, description and default off. Visible outside Manual; disabled with external player on. Android engine-switch exclusion is not applied on Desktop. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07s | Different | Same title, 1–10 count and default 3. No description beneath slider. Visible with fallback on outside Manual; disabled with external player on. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07t | Different | Same title, range, step and default. No description beneath slider. Visible with fallback on outside Manual; disabled with external player on. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07u | Different | Switch lives in Up Next settings, not Stream Selection. | `features/settings/PlaybackUpNextSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07v | Same | “Reuse Last Link” defaults off when no setting has been saved. Under Stream Selection. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w | Same | “Last Link Cache Duration” appears only with reuse on. Same choices and missing-key default “1 day” (24 h). | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w1 | Same | “1 hour”; click to persist 1 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w2 | Same | “2 hours”; click to persist 2 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w3 | Same | “3 hours”; click to persist 3 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w4 | Same | “6 hours”; click to persist 6 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w5 | Same | “12 hours”; click to persist 12 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w6 | Same | “1 day”; click to persist 24 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w7 | Same | “2 days”; click to persist 48 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w8 | Same | “3 days”; click to persist 72 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07w9 | Same | “7 days”; click to persist 168 h and close. | `features/settings/PlaybackStreamSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07x | Same | Up Next switch prefers same source profile; default on. | `features/settings/PlaybackUpNextSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07y | Same | Up Next switch only with prefer group on; default off. | `features/settings/PlaybackUpNextSettings.kt`; `features/player/PlayerSettingsRepository.kt` |
| DETAIL-07h | Same | Direct source opens with its request metadata preserved. | `features/streams/StreamsScreen.kt`, `StreamParser.kt`, `StreamModels.kt` |
| DETAIL-07i | Different | Source can be a local P2P stream/download when desktop platform supports it; unsupported rows can report torrent incompatibility. | `features/streams/StreamsScreen.kt`, `features/downloads/DownloadTorrentTransfer.kt`, `features/p2p` |
| DETAIL-07j | Same | Direct or resolved service link plays only after the service resolves it. Instant service mark is metadata on supported cards. | `features/streams/StreamCard.kt` (`instantServiceLabel`); `features/debrid` |
| DETAIL-07k | Same | Usenet path resolves through its own account/service handling rather than treating the link as a playable direct file. | `features/usenet`; `features/streams/StreamParser.kt`, `StreamsScreen.kt` |

### DETAIL-08 Downloads root, queue and show page

**Screenshot.** [`desktop-details-downloads.jpg`](images/desktop-details-downloads.jpg), `desktop-details-download-show.jpg`, `desktop-details-download-progress.jpg`

![Desktop: details downloads](images/desktop-details-downloads.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-08a | Different | Folder is selected through Settings › Downloads instead of a large root Choose Download Folder action. | `features/downloads/DownloadsSettings.kt` (`downloadsSettingsContent`); `DownloadsScreen.kt` |
| DETAIL-08b | Different | Gear opens Downloads settings; Open Downloads Folder launches file-browser path separately. | `features/downloads/DownloadsScreen.kt` (`DownloadsScreen`) |
| DETAIL-08o | Different | “All” is the default when the mixed media filter row is shown. It leaves kind unrestricted and maintains separate groups. | `features/downloads/DownloadsMediaRows.kt` (`DownloadFilterChips`) |
| DETAIL-08p | Different | Gear opens Downloads settings rather than opening the folder chooser immediately. | `features/downloads/DownloadsScreen.kt` (`DownloadsScreen`, `DeleteDownloadDialog`) |
| DETAIL-08q | Missing | No bulk move action; left/top actions address transfer state or folder opening. | `features/downloads/DownloadsScreen.kt` (`DownloadsScreen`, `DeleteDownloadDialog`) |
| DETAIL-08r | Same | “Videos · {count}” selects videos when the media layer supplies a video count. | `features/downloads/DownloadsMediaRows.kt` (`DownloadFilterChips`) |
| DETAIL-08s | Same | “Music · {count}” selects downloaded songs when the media layer supplies a music count. | `features/downloads/DownloadsMediaRows.kt` (`DownloadFilterChips`) |
| DETAIL-08c | Different | “Movies & TV” filter includes movies and shows; All, Videos and Music can share root. | `features/downloads/DownloadsMediaRows.kt` (`DownloadFilterChips`); `DownloadsScreen.kt` |
| DETAIL-08d | Different | Series group rows open dedicated `DownloadShowRoute` inside Movies & TV. | `features/downloads/DownloadsScreen.kt` (`downloadedEntries`, `downloadsShowContent`); `navigation/Routes.kt` |
| DETAIL-08e | Different | Active/failed transfers card precedes saved groups; no standalone Queue tab. | `features/downloads/DownloadsScreen.kt` (`downloadsRootContent`) |
| DETAIL-08f | Same | Active row shows transfer progress/bytes/speed or failure and may include torrent status; top card radius 14, 8 gap. | `features/downloads/DownloadRows.kt` (`ActiveDownloadRow`, `activeStatusText`, `torrentStatusText`), `DownloadsMediaRows.kt` (`ActiveDownloadsCard`) |
| DETAIL-08g | Different | Pause/Resume for eligible transfers, with Pause All or Resume All at top; use Delete to remove a job after confirmation. | `features/downloads/DownloadsScreen.kt`, `DownloadsRepository.kt` (`pauseActiveDownloads`, `resumePausedDownloads`, `cancelDownload`) |
| DETAIL-08h | Same | Completed movie play action and saved-file checks; could have watched/resume state. | `features/downloads/DownloadRows.kt`, `DownloadWatchStatus.kt`; `DownloadsRepository.kt` (`playableLocalFileUri`) |
| DETAIL-08i | Same | Show group includes seasons/episodes and saved/watched summary. | `features/downloads/DownloadsScreen.kt` (`downloadsShowContent`, `downloadedEntries`) |
| DETAIL-08j | Different | Pending/failed stays in active card; failed row offers Retry. | `features/downloads/DownloadRows.kt`, `DownloadActionSheet.kt` |
| DETAIL-08k | Different | Show page exposes episode rows individually; local-file playback flows from selected row. | `features/downloads/DownloadsScreen.kt` (`downloadsShowContent`), `MainAppContent.kt` |
| DETAIL-08l | Missing | TV Move All destination flow is not on this show page. | `features/downloads/DownloadsScreen.kt` (`downloadsShowContent`) |
| DETAIL-08m | Missing | TV Remove All Show action is not on this show page. | `features/downloads/DownloadsScreen.kt` (`downloadsShowContent`) |
| DETAIL-08n | Same | Episode rows scroll by season, Specials for special season; click plays selected complete item. | `features/downloads/DownloadsScreen.kt` (`downloadsShowContent`), `DownloadRows.kt` (`DownloadedEpisodeRow`) |

### DETAIL-09 Download actions, folder and delete confirmation

**Screenshot.** `desktop-details-download-options.jpg`, `desktop-details-download-delete.jpg`, `desktop-details-download-folder.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| DETAIL-09a | Different | Download mode opens source selection and dispatches enqueue after resolving source; local folder and playlist workflows use Desktop file handling. | `features/streams/StreamsScreen.kt` (`downloadStream`, `enqueueDownload`); `features/downloads/DownloadsRepository.kt` |
| DETAIL-09b | Same | Dismissing prompt/route does not enqueue. | `features/streams/StreamsScreen.kt` |
| DETAIL-09c | Different | Options show “Play”, or “Resume” with progress, for playable completed item. | `features/downloads/DownloadActionSheet.kt` (`DownloadActionSheet`) |
| DETAIL-09d | Missing | No TV Move To action in option sheet. | `features/downloads/DownloadActionSheet.kt` |
| DETAIL-09e | Same | “Retry” starts failed transfer again. | `features/downloads/DownloadActionSheet.kt`; `DownloadsRepository.kt` (`retryDownload`) |
| DETAIL-09f | Different | “Pause” stops active transfer without deletion; “Resume” requeues paused. | `features/downloads/DownloadActionSheet.kt`, `DownloadsRepository.kt` |
| DETAIL-09g | Different | “Delete” opens named delete confirmation with size when known, otherwise generic confirmation. | `features/downloads/DownloadActionSheet.kt`; `DownloadsScreen.kt` (`DeleteDownloadDialog`) |
| DETAIL-09h | Different | “Cancel” closes delete dialog and keeps item. | `features/downloads/DownloadsScreen.kt` (`DeleteDownloadDialog`) |
| DETAIL-09i | Missing | No TV remove-all dialog in this path. | `features/downloads/DownloadsScreen.kt` |
| DETAIL-09j | Missing | No move-destination list for existing files. | `features/downloads/DownloadsScreen.kt`, `DownloadActionSheet.kt` |
| DETAIL-09k | Different | Desktop host folder picker opens from Downloads Settings. | `features/downloads/DownloadsSettings.kt`; `desktopMain:features/downloads/PlaylistDownloadFolderPicker.desktop.kt` |
| DETAIL-09q | Different | Uses the host directory chooser rather than Android’s document tree. It sets the destination for future transfers, not an existing file. | `features/downloads/DownloadsSettings.kt`; `desktopMain:features/downloads/PlaylistDownloadFolderPicker.desktop.kt` |
| DETAIL-09r | Missing | Uses the host directory chooser. No separate Android file-access step. | `features/downloads/DownloadsSettings.kt`; `desktopMain:features/downloads/PlaylistDownloadFolderPicker.desktop.kt` |
| DETAIL-09s | Missing | A mounted network folder can be picked as a host path; no special TV Network Folder row in this chooser. | `features/downloads/DownloadsSettings.kt`; `desktopMain:features/downloads/PlaylistDownloadFolderPicker.desktop.kt` |
| DETAIL-09t | Missing | No separate app-owned volume rows in the host picker. | `features/downloads/DownloadsSettings.kt`; `desktopMain:features/downloads/PlaylistDownloadFolderPicker.desktop.kt` |
| DETAIL-09l | Missing | No TV stop-move flow. | `features/downloads/DownloadsScreen.kt` |
| DETAIL-09m | Missing | No TV keep-moving action. | `features/downloads/DownloadsScreen.kt` |
| DETAIL-09n | Different | An active transfer normally offers Pause. Delete uses the standard Delete confirmation, not “Cancel download?”. | `features/downloads/DownloadsScreen.kt` (`DownloadsScreen`, `DeleteDownloadDialog`) |
| DETAIL-09o | Different | “Delete” confirms item removal in Desktop named confirmation. | `features/downloads/DownloadsScreen.kt` (`DownloadsScreen`, `DeleteDownloadDialog`) |
| DETAIL-09p | Missing | No show-wide Remove All confirmation or Keep action. | `features/downloads/DownloadsScreen.kt` (`DownloadsScreen`, `DeleteDownloadDialog`) |

## Desktop only

### D-DETAIL-01 Stream right-click actions

**What it's for.** Copies a direct result, changes the playback target for one launch, or downloads an eligible result.
**Opens from.** Secondary click on a stream card; dismiss returns to that list without launching unless an action was chosen.
**Screenshot.** [`desktop-details-stream-actions.jpg`](images/desktop-details-stream-actions.jpg)

![Desktop: details stream actions](images/desktop-details-stream-actions.jpg)

**Layout.** Modal sheet skips half-expanded state; header 16 × 14 inset, gap 4, title and subtitle max two lines each, then divider/actions, bottom safe pad 16.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-DETAIL-01a | Copy Link | Copy action | Copies playable direct link and closes | Every sheet |
| D-DETAIL-01b | Open in Internal Player | Alternate player action | Plays inside app | External is supported and default |
| D-DETAIL-01c | Open in External Player | Alternate player action | Plays outside app | External supported, internal default |
| D-DETAIL-01d | Download File | Download action | Enqueues through current route's download callback | Selected result qualifies |

**States.** Copy can succeed or report no direct link; unsupported external opener has no alternate-player row. Dismiss after each action.
**Remote / keyboard.** Right-click or secondary focus action opens sheet; primary click is normal playback. Escape/back dismisses the active layer.
**Rules.** Alternate player is per action; it isn't a persisted preference change. Some stream results do not have a direct link even though they can play after resolution.
**Settings that change it.** External player support/selection; download-enabled and result eligibility.
**Code.** `features/streams/StreamsScreen.kt` (`StreamActionsHost`, `StreamActionsSheet`, `downloadStream`).

### D-DETAIL-02 Downloads settings entry and mixed media filter

**What it's for.** Opens storage/transfer options and distinguishes titles from videos/music on one Downloads route.
**Opens from.** Downloads gear; Back to Downloads. Media filters are on Downloads root and do not navigate to settings.
**Screenshot.** `desktop-details-download-settings.jpg`, `desktop-details-download-filters.jpg`
**Layout.** Horizontal chips with 6 gaps and 4 vertical padding. Settings use stacked Where, Quality, When and Backup groups, plus one standalone toggle; choice AlertDialog rows have 4 vertical padding.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-DETAIL-02a | All | “All” | Shows all media kinds | Mixed media filter |
| D-DETAIL-02b | Movies & TV | “Movies & TV · {count}” | Shows catalog movies and shows | Mixed media filter |
| D-DETAIL-02c | Videos | “Videos · {count}” | Shows video downloads | The media layer supplies video count |
| D-DETAIL-02d | Music | “Music · {count}” | Shows music downloads | The media layer supplies song count |
| D-DETAIL-02e | Movies & TV folder | Folder label or Choose | Opens folder chooser | Platform picker exists |
| D-DETAIL-02f | Show download button | Visibility toggle | Updates detail download-affordance preference | Downloads settings |
| D-DETAIL-02g | Cancel | “Cancel” | Dismisses a choice dialog | Dialog active |

**States.** No-download card; active transfer card; failed-only card; saved-only groups. Video/music provider-specific integrations require their media layer.
**Remote / keyboard.** Click gear/filters, scroll settings, select radio option; Escape closes choice before returning.
**Rules.** A choice takes effect immediately on click; no second confirmation control. Download settings are separate from changing or deleting an existing file.
**Settings that change it.** Current profile's folder and `showDownloadButton`; media-enable preferences choose the extra quality and backup sections.
**Code.** `features/downloads/DownloadsScreen.kt` (`downloadsRootContent`), `DownloadsMediaRows.kt` (`DownloadFilterChips`), `DownloadsSettings.kt` (`DownloadsSettingsScreen`, `downloadsSettingsContent`, `DownloadChoiceRow`).

## Route and overlay check

`DetailRoute` normal and with `episodeFocus` or `chooseDownloadEpisode` → DETAIL-01–04; `PersonDetailRoute`, `EntityBrowseRoute` → DETAIL-05; `StreamRoute` playback/download launch → DETAIL-06/07/09; Downloads tab, `DownloadsRoute`, `DownloadShowRoute`, `DownloadsSettingsRoute` → DETAIL-08/09 and D-DETAIL-02. Dialog/sheet grep: episode/season watched + shuffle → DETAIL-02/03; trailer popup, comment and rating → DETAIL-04; tracking list picker → DETAIL-01; stream actions → D-DETAIL-01; download actions/delete/choice → DETAIL-09 and D-DETAIL-02. `MetaScreenSettingsRoute` is the Settings editor; `PlayerRoute` is full-screen playback. NuTube/music internals and On Demand/recording work have dedicated references.

## Still to check

- DETAIL-04 — Verify ratings/comments prompts and modal focus across Desktop inputs.
- DETAIL-06/07 — Verify remaining source-policy/badge settings defaults and compare resolver/build-gated failures; last-link reuse, cache and selection timeout were checked.
- DETAIL-09, D-DETAIL-02 — Verify Desktop folder-selection and transfer error strings, status mapping and media-specific download defaults.
