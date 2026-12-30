# Title details, sources and downloads — Roku

Source `2d45650b` (`codex/page-layouts`). The supplied Roku Ultra screenshot list covers the title, seasons, episodes and sources surfaces. No playback or input was verified on a device. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### DETAIL-01 Movie and series overview

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-01a | Different | Logo replaces the title when loaded; text fallback is up to 1039 px wide. | `components/views/DetailsScreen.brs` (`Det_HeroLayout`, `Det_Logo`) |
| DETAIL-01b | Different | “Play” uses the wide leading action; OK runs the configured source selection. | `components/Playback.brs` (`renderDetailButtons`, `playMain`), `components/views/DetailsScreen.brs` (`buildButtons`) |
| DETAIL-01x | Different | “Resume from ” plus the saved movie time. | `components/Playback.brs` (`renderDetailButtons`, `playMain`) |
| DETAIL-01y | Different | “Play” plus the code of the first regular episode. | `components/Playback.brs` (`renderDetailButtons`, `firstEpisode`) |
| DETAIL-01z | Different | “Play” plus the next-up episode code from stored progress. | `components/Playback.brs` (`renderDetailButtons`, `playMain`) |
| DETAIL-01aa | Different | “Resume” plus the in-progress episode code. | `components/Playback.brs` (`renderDetailButtons`, `playMain`) |
| DETAIL-01ab | Missing | No persistent shuffle pool UI to reopen or stop. | `components/Playback.brs` (`Shuffle_Play`) |
| DETAIL-01ac | Different | Press `*` on Play or Restart to bypass autoplay; there is no long press. | `components/views/DetailsScreen.brs` (`onKeyEvent`), `components/Playback.brs` (`runDetailAction`) |
| DETAIL-01ad | Different | “From the start” appears when there is resumable progress, not for next-up. | `components/Playback.brs` (`renderDetailButtons`, `runDetailAction`) |
| DETAIL-01c | Different | No playable sources produces a message or empty source page after the request, rather than a disabled Play button. | `components/Playback.brs` (`noStreamsText`, `tryAutoPick`), `components/views/StreamsScreen.brs` (`updateStatus`) |
| DETAIL-01d | Missing | No title download, list chooser or separate follow/unfollow actions; only the saved toggle. | `components/Playback.brs` (`renderDetailButtons`, `runDetailAction`) |
| DETAIL-01e | Different | “My List” saves the title. | `components/Playback.brs` (`renderDetailButtons`, `runDetailAction`) |
| DETAIL-01f | Different | “In My List” removes the title. | `components/Playback.brs` (`renderDetailButtons`, `runDetailAction`) |
| DETAIL-01g–DETAIL-01ae | Missing | No title download, list chooser or separate follow/unfollow actions; only the saved toggle. | `components/Playback.brs` (`renderDetailButtons`, `runDetailAction`) |
| DETAIL-01i | Different | Mark watched is in the poster options (`*`), not a title action row. | `components/Sheet.brs` (`Options_Open`, `Watched_Toggle`) |
| DETAIL-01j | Different | Mark unwatched is in the poster options (`*`), not a title action row. | `components/Sheet.brs` (`Options_Open`, `Watched_Toggle`) |
| DETAIL-01k | Different | “Rate” opens the rating panel when a rating service is enabled. | `components/Playback.brs` (`renderDetailButtons`), `components/RatingsUi.brs` (`Rate_Open`) |
| DETAIL-01af | Different | “Your rating” plus the score opens the same panel. | `components/Playback.brs` (`renderDetailButtons`), `components/RatingsUi.brs` (`Rate_Open`) |
| DETAIL-01l | Different | Optional “Trailer” action opens a separate full-screen player. | `components/Playback.brs` (`renderDetailButtons`, `openTrailer`) |
| DETAIL-01m | Different | “Shuffle” draws and starts a released regular episode immediately, without a preview. | `components/Playback.brs` (`renderDetailButtons`, `Shuffle_Play`) |
| DETAIL-01n | Missing | No persistent shuffle pool UI to reopen or stop. | `components/Playback.brs` (`Shuffle_Play`) |
| DETAIL-01o | Different | Synopsis is shown inline on the title hero, not as a separate read-more action. | `components/Playback.brs` (`openDetails`), `components/views/DetailsScreen.xml` |
| DETAIL-01p | Different | “Production” logo cards are 280 px wide; OK opens related work if an ID is present. | `components/views/DetailsScreen.brs` (`Companies_Build`, `lowerKey`), `components/Playback.brs` (`Org_Open`) |
| DETAIL-01q | Different | “Networks” uses the same 280 px cards and opens related series. | `components/views/DetailsScreen.brs` (`Companies_Build`, `lowerKey`), `components/Playback.brs` (`Org_Open`) |
| DETAIL-01r | Different | Cast uses a horizontal card row under its tab; OK on a credited person opens related titles when metadata is available. | `components/views/DetailsScreen.brs` (`Cast_Node`, `lowerKey`), `components/Playback.brs` (`Cast_Open`) |
| DETAIL-01ag | Different | “Creator and Cast” appears only when the cast array has entries. | `components/views/DetailsScreen.brs` (`onExtra`) |
| DETAIL-01s | Different | Ratings appear in the title metadata and a separate editable rating action can show the user's score. | `components/MainScene.brs` (`Meta_Line`), `components/Playback.brs` (`renderDetailButtons`) |
| DETAIL-01t | Different | The trailer tab is tied to the Trailer action; autoplay can also display the video in the title hero. | `components/views/DetailsScreen.brs` (`onExtra`, `startTrailer`), `components/Playback.brs` (`onTrailerFound`) |
| DETAIL-01u | Different | Collection entries are poster cards in the title's related row; OK opens the selected title. | `components/views/DetailsScreen.brs` (`Poster_Node`, `lowerKey`), `components/Playback.brs` (`Related_Open`) |
| DETAIL-01v | Different | Similar titles use the same related poster row. | `components/views/DetailsScreen.brs` (`Poster_Node`, `lowerKey`), `components/Playback.brs` (`Related_Open`) |
| DETAIL-01ah | Different | “More like this” appears when related titles exist. | `components/views/DetailsScreen.brs` (`onExtra`) |
| DETAIL-01ai | Different | “Trailer” appears as a tab when the trailer button is present. | `components/views/DetailsScreen.brs` (`onExtra`, `lowerKey`) |
| DETAIL-01aj | Different | Collection tab uses the collection title with “Collection” as fallback. | `components/views/DetailsScreen.brs` (`onExtra`) |
| DETAIL-01ak | Missing | No dedicated metadata Retry action. | `components/Playback.brs` (`onDetailsMeta`, `renderDetailButtons`) |
| DETAIL-01w | Different | Down enters the season/episode region; Left/Right moves along it and OK on an episode selects it. | `components/views/DetailsScreen.brs` (`lowerKey`, `onKeyEvent`) |

### DETAIL-02 Seasons, episode overlay and season actions

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-02a | Different | 200 px-wide season poster cards; Left/Right switches the displayed episodes directly. | `components/views/DetailsScreen.brs` (`Season_PosterNode`, `lowerKey`) |
| DETAIL-02b | Different | Season zero gets a separate “Specials” card when present. | `components/Playback.brs` (`groupSeasons`), `components/views/DetailsScreen.brs` (`Season_PosterNode`) |
| DETAIL-02c | Different | Horizontal episode cards show artwork, synopsis and progress; `*` opens full-screen episode actions. | `components/views/DetailsScreen.brs` (`Det_NewEpisode`, `Det_PaintEpisodes`, `lowerKey`) |
| DETAIL-02d | Different | OK on the episode or “Play” in its `*` menu selects it. | `components/views/DetailsScreen.brs` (`lowerKey`, `Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02e | Missing | No Playing action inside the title episode options. | `components/views/DetailsScreen.brs` (`Opts_Build`) |
| DETAIL-02f | Different | Missing playable streams are handled after selection, not with an episode overlay action. | `components/Playback.brs` (`noStreamsText`, `tryAutoPick`) |
| DETAIL-02g | Different | `*` then “Play manually” bypasses autoplay for that episode. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02h | Different | `*` then “From the start” starts the episode without resuming. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02i | Different | `*` then “Mark as watched”. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02j | Different | `*` then “Mark as unwatched”. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02k, DETAIL-02l | Missing | No separate rewatched state actions. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02m | Different | “Mark season as watched” in the episode options updates that season. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02n | Different | “Mark season as unwatched” in the episode options clears that season. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02o | Different | “Mark previous in this season as watched” updates earlier episodes in this season only. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02p | Missing | No previous-seasons action. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/Playback.brs` (`EpAct_Run`) |
| DETAIL-02q | Different | “Rate episode” in `*` options when rating is enabled. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/RatingsUi.brs` (`Rate_Open`) |
| DETAIL-02s | Different | Existing episode rating changes the option to “Your rating”. | `components/views/DetailsScreen.brs` (`Opts_Build`), `components/RatingsUi.brs` (`Rate_Open`) |
| DETAIL-02r | Missing | No episode comments route; the comment rail is for the title. | `components/views/DetailsScreen.brs` (`Opts_Build`, `onExtra`), `components/Playback.brs` (`Comment_Open`) |

### DETAIL-03 Episode shuffle and download episode choice

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-03b–DETAIL-03h | Missing | Shuffle starts a draw directly. There is no shuffle preview, pool picker or download episode chooser. | `components/Playback.brs` (`Shuffle_Play`, `renderDetailButtons`), `components/views/DetailsScreen.brs` (`Opts_Build`) |

### DETAIL-04 Trailers, synopsis, ratings and comments

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-04a | Different | Full-screen native Video or optional autoplay in the title hero, where the first arrow key also does its normal job, and Back or OK only stops the video. | `components/Playback.brs` (`openTrailer`, `onTrailerFound`), `components/views/TrailerPlayer.brs` (`onTrailer`), `components/views/DetailsScreen.brs` (`startTrailer`) |
| DETAIL-04b | Different | Back closes the full-screen trailer. | `components/views/TrailerPlayer.brs` (`onKeyEvent`), `components/Playback.brs` (`onTrailerEvent`) |
| DETAIL-04c, DETAIL-04d | Missing | No trailer retry or custom seek bar controls in the trailer surface. | `components/views/TrailerPlayer.brs` (`onState`, `onKeyEvent`), `components/views/TrailerPlayer.xml` |
| DETAIL-04e | Missing | No separate synopsis dialog; description is inline. | `components/views/DetailsScreen.xml`, `components/Playback.brs` (`openDetails`) |
| DETAIL-04f | Different | “Your rating” opens a dedicated score panel. | `components/RatingsUi.brs` (`Rate_Open`), `components/views/RatePanel.xml` |
| DETAIL-04g | Different | Rating panel has a remove action for an existing rating. | `components/RatingsUi.brs` (`onRatePanel`, `Rate_Choose`) |
| DETAIL-04h | Different | Rating panel submits the selected score to the linked service. | `components/RatingsUi.brs` (`onRatePanel`, `Rate_Choose`) |
| DETAIL-04i | Missing | No separate rating sync note in this panel. | `components/RatingsUi.brs` (`Rate_Open`), `components/views/RatePanel.xml` |
| DETAIL-04l | Different | “Comments” is a horizontal title rail, not a comments screen. | `components/views/DetailsScreen.brs` (`onExtra`, `lowerKey`) |
| DETAIL-04m–DETAIL-04r | Missing | No episode-comment mode, episode pickers or retry control in the title comment rail. | `components/views/DetailsScreen.brs` (`onExtra`, `lowerKey`), `components/Playback.brs` (`onDetailsComments`) |
| DETAIL-04j | Different | Comment card can show likes, translation and a spoiler warning. | `components/views/DetailsScreen.brs` (`Comment_Node`) |
| DETAIL-04k | Different | OK opens a message with full text up to 1,400 characters; short translated comments can also show their original. | `components/Playback.brs` (`Comment_Open`), `components/views/DetailsScreen.brs` (`lowerKey`) |
| DETAIL-04s | Different | A spoiler card says “This comment has spoilers. Press OK to read it.”; OK opens the same message dialog. | `components/views/DetailsScreen.brs` (`Comment_Node`, `lowerKey`), `components/Playback.brs` (`Comment_Open`) |
| DETAIL-04t, DETAIL-04u | Missing | No previous/next in the open comment message; Back to the card rail to change comment. | `components/Playback.brs` (`Comment_Open`), `components/MainScene.brs` (`showMessage`) |

### DETAIL-05 Person and credited entity browse

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-05a–DETAIL-05d | Missing | No dedicated person bio or All/Movies/Series controls; a person opens a shared folder browse. | `components/Playback.brs` (`Cast_Open`), `components/MainScene.brs` (`Folder_Load`) |
| DETAIL-05e | Different | Select a cast card to open a movies-and-series folder if metadata is available. | `components/views/DetailsScreen.brs` (`lowerKey`), `components/Playback.brs` (`Cast_Open`) |
| DETAIL-05f | Different | Production cards open movie and series rows; network cards open series only. | `components/Playback.brs` (`Org_Open`), `components/MainScene.brs` (`Folder_Load`) |
| DETAIL-05g | Missing | No dedicated Retry in that folder browse. | `components/MainScene.brs` (`onFolderLoaded`) |

### DETAIL-06 Sources, provider filters and stream cards

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-06a | Different | Left column at x=110 has a 520 × 170 logo, fallback title and episode code/name. Sources start at x=700. | `components/views/StreamsScreen.xml`, `components/views/StreamsScreen.brs` (`onInfo`) |
| DETAIL-06l | Different | “Resume from ” time and “From the start” chips appear above sources when progress exists. | `components/views/StreamsScreen.brs` (`buildChips`, `activateChip`) |
| DETAIL-06m | Different | An unlabeled reload icon is the first source chip. OK forces a new manual fetch. | `components/Playback.brs` (`onStreamsEvent`), `components/views/StreamsScreen.brs` (`buildChips`, `activateChip`) |
| DETAIL-06b | Different | “All” chip is the default filter. Up from the list reaches filters. | `components/views/StreamsScreen.brs` (`buildChips`, `onKeyEvent`) |
| DETAIL-06c | Different | One chip per returned add-on, showing its result count. | `components/views/StreamsScreen.brs` (`buildChips`, `makeChip`) |
| DETAIL-06d | Missing | No separate provider heading in the scrolling source list: each card carries its own label. | `components/views/StreamsScreen.brs` (`buildGrid`), `components/views/StreamCard.xml` |
| DETAIL-06e | Different | One-column grid, three 1110 × 236 cards with 22 px spacing. OK plays the selected source. | `components/views/StreamsScreen.xml`, `components/views/StreamsScreen.brs` (`buildGrid`, `playIndex`) |
| DETAIL-06f | Different | Size is parsed from source text/hints and can appear as a badge. | `components/Streams.brs` (`Stream_Build`, `Stream_Size`) |
| DETAIL-06g | Different | Fusion rules and built-in quality/audio detection produce badges. | `components/Streams.brs` (`Stream_Build`, `Stream_Chips`, `Stream_Fusion`) |
| DETAIL-06h | Different | No labeled Retry button; use the reload chip on the source page. | `components/views/StreamsScreen.brs` (`updateStatus`, `buildChips`, `activateChip`) |
| DETAIL-06i | Missing | No download-mode source picker. | `components/Playback.brs` (`openStreams`), `components/views/StreamsScreen.brs` (`onInfo`) |
| DETAIL-06n | Different | Party filename can guide automatic selection; no dedicated party source control here. | `components/Playback.brs` (`autoplayOptions`), `components/Streams.brs` (`Autoplay_Pick`) |
| DETAIL-06j | Different | Selecting a source starts the internal player directly; there is no player picker. | `components/views/StreamsScreen.brs` (`playIndex`), `components/Playback.brs` (`playStream`) |
| DETAIL-06k–DETAIL-06p | Missing | No external player or P2P consent buttons. Unplayable external and torrent links are skipped. | `components/Playback.brs` (`noStreamsText`, `openStreams`), `components/views/StreamsScreen.brs` (`buildChips`) |

### DETAIL-07 Autoplay, quality and source kinds

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-07a | Different | “Manual” is one setting value; preference for the previous episode's source or reusable link can also affect selection. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`autoplayOptions`, `reusableLink`) |
| DETAIL-07b | Different | “First source” is one setting value, subject to compatibility and source preferences. | `components/Settings.brs` (`Settings_Model`), `components/Streams.brs` (`Autoplay_Pick`) |
| DETAIL-07d | Missing | No Ranked selection setting; device/audio and binge preferences still affect the picker. | `components/Settings.brs` (`Settings_Model`), `components/Streams.brs` (`Autoplay_Pick`, `Audio_Rank`) |
| DETAIL-07c | Different | “Regex match” matches source metadata and URL with a case-insensitive regex. | `components/Settings.brs` (`Settings_Model`), `components/Streams.brs` (`Autoplay_Pick`, `Stream_SearchText`) |
| DETAIL-07e | Different | No All sources choice on the TV; unless restricted by synced settings, all eligible add-ons can compete. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`autoplayOptions`), `components/Streams.brs` (`Autoplay_Pick`) |
| DETAIL-07f | Different | Installed add-on scope can come from synced settings; Roku does not show the Android scope picker. | `components/Account.brs` (`Nuvio_PullSettings`), `components/Playback.brs` (`autoplayOptions`), `components/Streams.brs` (`Autoplay_Pick`) |
| DETAIL-07g | Missing | No enabled-plugin source scope. | `components/Settings.brs` (`Settings_Model`), `components/Streams.brs` (`Autoplay_Pick`) |
| DETAIL-07l | Different | “Allowed addons” is read-only in Settings and comes from the account. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`autoplayOptions`) |
| DETAIL-07m | Missing | No plugin allow-list control. | `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07n | Different | “Selection timeout” cycles 0, 1, 2, 3, 5, 7, 10, 15, 20, 30 seconds and wait-for-all. Default 3 seconds. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`autoplayOptions`) |
| DETAIL-07o | Different | “Regex pattern” shows the saved pattern or “No pattern” and opens the native keyboard. | `components/Settings.brs` (`Settings_Model`), `components/Menus.brs` (`handleKeyboard`) |
| DETAIL-07o1 | Different | “1080p or higher” is a cycling preset; choosing it saves immediately. | `components/Streams.brs` (`Autoplay_Presets`), `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07o2 | Different | “4K / Remux” is a cycling preset; choosing it saves immediately. | `components/Streams.brs` (`Autoplay_Presets`), `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07o3 | Different | “Standard 1080p” is a cycling preset; choosing it saves immediately. | `components/Streams.brs` (`Autoplay_Presets`), `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07o4 | Different | “720p or smaller” is a cycling preset; choosing it saves immediately. | `components/Streams.brs` (`Autoplay_Presets`), `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07o5 | Different | “WEB sources” also matches a bare `web` word. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o6 | Different | “BluRay” matches bluray, blu-ray, bdrip or brrip, not remux alone. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o7 | Different | “HEVC / x265” also accepts `h265` without a dot. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o8 | Different | “AVC / x264” also accepts `h264` without a dot. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o9 | Different | “HDR / Dolby Vision” saves immediately from the preset cycle. Roku adds a separate HDR-without-Dolby-Vision preset. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o10 | Different | “Atmos / DTS” matches atmos, standalone dts or truehd. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o11 | Different | “English” is a cycling preset; choosing it saves immediately. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o12 | Different | “No CAM/TS” is a cycling preset; choosing it saves immediately. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o13 | Different | “No REMUX/HDR” excludes remux, hdr, dv and Dolby Vision. | `components/Streams.brs` (`Autoplay_Presets`) |
| DETAIL-07o14 | Different | Native keyboard opens with the saved pattern; there is no inline draft field. | `components/MainScene.brs` (`showKeyboard`), `components/Menus.brs` (`handleKeyboard`) |
| DETAIL-07o15 | Different | Back dismisses the keyboard without saving. | `components/MainScene.brs` (`onDialogClosed`) |
| DETAIL-07o16 | Missing | No separate None action; empty the keyboard field and submit to remove the pattern. | `components/Menus.brs` (`handleKeyboard`) |
| DETAIL-07o17 | Different | Keyboard submit validates and saves; a nonempty pattern also selects Regex match mode. | `components/Menus.brs` (`handleKeyboard`) |
| DETAIL-07p | Different | Arrival, compatibility and audio ranking can affect the order; no Android source-order picker. | `components/Playback.brs` (`mergeStreams`, `syncStreams`), `components/Streams.brs` (`Streams_AudioOrder`) |
| DETAIL-07q | Missing | No best-quality list sort control. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`syncStreams`) |
| DETAIL-07r | Different | “Try another source” is off by default. It can try an untried compatible source after an opening failure. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`Failover_Next`) |
| DETAIL-07s | Different | “Sources it can try” cycles 1–5, default 2. | `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07t, DETAIL-07u | Missing | No startup limit or preload setting in the autoplay section. | `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07v | Different | “Reuse last link” can play the cached working link directly; off by default. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w | Different | “Keep the link for” cycles durations; default 24 hours. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w1 | Different | 1 hour in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w2 | Missing | No 2-hour choice in the duration cycle. | `components/Settings.brs` (`Settings_Model`) |
| DETAIL-07w3 | Different | 3 hours in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w4 | Different | 6 hours in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w5 | Different | 12 hours in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w6 | Different | 24 hours in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w7 | Different | 48 hours in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w8 | Different | 72 hours in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07w9 | Different | 168 hours in the duration cycle. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`reusableLink`) |
| DETAIL-07x | Different | “Same source for next episode” prefers the previous add-on and quality, on by default. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`autoplayOptions`) |
| DETAIL-07y | Different | “Remember each show's source” also prefers it on return to a title, off by default. | `components/Settings.brs` (`Settings_Model`), `components/Playback.brs` (`autoplayOptions`) |
| DETAIL-07h | Same | A supported direct video link goes to the internal player. | `components/Playback.brs` (`playStream`, `launchAttempt`) |
| DETAIL-07i | Missing | Raw P2P links are skipped; no torrent engine. | `components/Playback.brs` (`noStreamsText`, `tryAutoPick`) |
| DETAIL-07j | Different | Resolvable links can be turned into a playable URL by the linked service. | `components/Playback.brs` (`playStream`), `components/Debrid.brs` |
| DETAIL-07k | Different | Cloud browsing can play existing Usenet files; there is no separate native Usenet player. Not verified: acceptance of every Usenet source shape from add-ons. | `components/CloudUi.brs` (`Cloud_TypeName`, `Cloud_Play`), `components/Playback.brs` (`playStream`) |

### DETAIL-08 Downloads root, queue and show page

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-08a–DETAIL-08n | Missing | No TV download root, job queue or saved download browser. | `components/views/NavRail.brs` (`Nav_Build`), `components/Playback.brs` (`renderDetailButtons`), `components/CloudUi.brs` (`Cloud_Menu`) |

### DETAIL-09 Download confirmation, options, remove and move

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| DETAIL-09a–DETAIL-09p | Missing | No on-device download confirmation, storage picker or download move/remove dialogs. | `components/Playback.brs` (`renderDetailButtons`, `openStreams`), `components/views/NavRail.brs` (`Nav_Build`) |
