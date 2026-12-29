# Details, sources and Downloads — Android TV reference

Source `e048e94c7`. Paths below are relative to `app/src/main/java/com/nuvio/tv/`. Sizes are dp unless stated; text sizes are sp. A stream is one playable result from a provider. An add-on can provide catalogs or streams; a plugin can provide streams. A debrid service can turn a supported remote item into a playable link; peer-to-peer (P2P) torrent playback and Usenet are separate types of source. The actual full-screen player is not the Sources screen.

### DETAIL-01 Movie and series overview

**What it's for.** Shows a title's information, actions and related content. A movie and a series are variants of the same detail route.
**Opens from.** Home, Search, Discover, Library, calendar, catalog or a related-title card (`detail`). Back returns to the calling grid/row; a request can explicitly set return-to-Home or episode refocus.
**Screenshot.** `tv-details-movie.jpg`, `tv-details-series.jpg`
**Layout.** Backdrop underneath fade and hero copy; hero baseline height 540, expands to at least screen height during trailer. Title logo normally 100 high, 60 during trailer when retained; hidden controls translate 140. Buttons sit in the hero; a text button's pad is horizontal XL, vertical 14; main icon 18 and secondary icons 22. Information and further sections scroll below; different metadata appears for series and movies.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-01a | Title logo | Logo or text title | Read-only | Metadata; text fallback on image error |
| DETAIL-01b | Play | “Play” | Starts title via current source policy | Playable movie without resume, or series without a designated episode |
| DETAIL-01x | Resume movie | “Resume” | Opens playback using saved movie progress | Playable non-series with resumable progress |
| DETAIL-01y | First episode | “Play S{season} E{episode}” | Starts designated episode | Playable series episode with no resume/next label |
| DETAIL-01z | Next episode | “Next S{season} E{episode}” | Starts computed next episode | Playable next episode or unstarted shuffle candidate |
| DETAIL-01aa | Resume episode | “Resume S{season} E{episode}” | Plays selected episode with its saved position | Playable non-complete episode with resumable progress, including selected shuffle candidate |
| DETAIL-01ab | Reopen shuffle pool | “Choose episodes” | Opens Shuffle picker | Shuffle enabled and eligible pool empty |
| DETAIL-01ac | Manual play | “Play manually” | Opens Sources with explicit manual selection | Hold on enabled Play, outside empty shuffle; effective autoplay enabled |
| DETAIL-01ad | Restart | “Start from beginning” | Starts the same target without using prior position | Hold on enabled Play, outside empty shuffle; current target is resumable |
| DETAIL-01c | Playback unavailable | “Playback unavailable” | Does not dispatch source playback | No playable target |
| DETAIL-01d | Download | Icon; accessibility label “Download movie” | Opens download-source search | Non-series, download button enabled and download callback present |
| DETAIL-01e | Add to library | Add icon, “Add to library” | Saves title | Not currently saved |
| DETAIL-01f | Remove from library | Saved icon, “Remove from library” | Removes save | Saved title |
| DETAIL-01g | Lists | List action from holding the library control | Opens membership picker | Library long press callback present |
| DETAIL-01h | Follow | Bell; “Ring the bell: new episodes on Home and in your Calendar” | Adds show to Calendar; toast “Bell on: new episodes of {title} will show on Home and in your Calendar” | Eligible series, Calendar not hidden, not followed |
| DETAIL-01ae | Unfollow | Active bell; “Turn off the bell” | Removes follow; toast “Bell turned off for {title}” | Eligible series, Calendar not hidden, followed |
| DETAIL-01i | Mark as watched | Watched action | Marks film watched | Unwatched movie |
| DETAIL-01j | Mark as unwatched | Watched action | Clears film watched | Watched movie |
| DETAIL-01k | Rate | “Rate”; accessibility “Your rating, Rate” | Opens rating panel | Rating available, no saved score |
| DETAIL-01af | Edit rating | “{score}/10”; accessibility “Your rating, {score}/10” | Opens rating panel with existing score | Rating available, saved score exists |
| DETAIL-01l | Play trailer | Icon; “Play trailer” | Plays eligible trailer | Trailer available |
| DETAIL-01m | Shuffle | Icon; “Shuffle” | Opens episode shuffle | Eligible series, shuffle disabled |
| DETAIL-01n | Stop shuffle | Stop icon; “Stop shuffle” | Stops run; no action while shuffle mutation pending | Eligible series, shuffle enabled |
| DETAIL-01o | Synopsis | Text with expand action if truncated | Opens full description | Nonblank description |
| DETAIL-01p | Production | Company roll | Opens company browse | Company data |
| DETAIL-01q | Network | Network roll | Opens network browse | Network data |
| DETAIL-01r | Cast | People portraits | Opens person detail | Cast data and section enabled |
| DETAIL-01ag | Cast tab | “Creator and Cast” | Selects the people panel | Cast section and more than one visible tab |
| DETAIL-01s | Ratings | Metadata/ratings section | Opens section when rendered as a tab | Ratings data |
| DETAIL-01t | Trailer | Trailer area | Opens trailer | Trailer data |
| DETAIL-01u | Collection | Related franchise items | Opens item details | Collection available |
| DETAIL-01v | More like this card | Poster plus section credit “Powered by TMDB”, “Powered by Trakt” or “Powered by Simkl” when attributed | Opens chosen title | Suggestions available |
| DETAIL-01ah | Similar titles tab | “More like this” | Selects recommendation panel | Recommendations and more than one visible tab |
| DETAIL-01ai | Trailer tab | “Trailer” | Selects trailer panel | Trailer section and more than one visible tab |
| DETAIL-01aj | Collection tab | Collection name, default “Collections” | Selects collection panel | Collection present and 2–3 tabs including collection; rail is separate if total exceeds 3 |
| DETAIL-01ak | Retry | “Retry” | Reloads title metadata | Metadata load error |
| DETAIL-01w | Episode rail | Seasons and episodes | Opens episode or changes season | Series |

**States.** Pending metadata shows a loading state rather than a title guessed from artwork. Failed metadata has message and retry. Artwork failure has title fallback; no-play state is independent of artwork and ratings. No empty cast/production rail should be drawn when omitted by code.
**Remote.** Play leads the hero row; in left-to-right order to its right are Download, library, bell, watched, rating, trailer and shuffle, skipping absent actions. Left/Right change action; OK invokes. Hold OK on Play opens a dialog titled with the title and subtitled with the normal play label; Play manually comes first when available, then Start from beginning. Initial focus is first button; Up/Down moves between the two, OK selects, Back dismisses. Hold OK on library opens membership actions. Down moves to lower content, including the Calendar live-action chip just below Play if available; Up returns to hero. Back closes the current overlay then returns to caller.
**Rules.** The shared panels are ordered Creator and Cast, Ratings, More like this, Trailer, then collection. Omit unavailable panels. A sole panel has no tab strip; with more than three total tabs, a nonempty collection is moved to its own rail. Store stable per-section focus, including exact season/episode or person/item ID, not only a scroll offset. When passing into player, the handoff uses backdrop without tearing down the prior visual early. Hero fallback and metadata loading are different states.
**Settings that change it.** Details sections, trailer/hero display, playback/manual selection, active tracking and calendar reminder choices.
**Code.** `ui/screens/detail/MetaDetailsScreen.kt` (`MetaDetailsScreen`, `MetaDetailsContent`, `BackdropLayer`, `PeopleSectionTabs`), `HeroSection.kt` (`HeroContentSection`, `MetaInfoRow`, `PlayButton`), `ui/screens/detail/MetaDetailsViewModel.kt` (`computeNextToWatch`), `ui/components/PlayManualOverrideDialog.kt`, `ui/components/ErrorState.kt`, `livetv/calendar/CalendarDetailExtras.kt` (`rememberCalendarBell`, `CalendarNextLine`), `ui/navigation/NuvioNavHost.kt` (`PlaybackNavHost`).

### DETAIL-02 Seasons, episode overlay and season actions

**What it's for.** Selects a series episode and offers playback, watched, ratings and comments controls for the episode.
**Opens from.** Series detail; a route can focus a season/episode from Calendar or prior playback. Holding OK on a season opens season actions. Back from episode/season overlay returns to the origin card or season.
**Screenshot.** `tv-details-episodes.jpg`, `tv-details-episode-options.jpg`, `tv-details-season-options.jpg`
**Layout.** Season chips use 20 radius and 20 × 10 padding, or 150-high season posters with radius 6. Episode card metrics by row-size choice are 400 × 263, 360 × 235, 320 × 207 and 280 × 179; art sits behind inset text and badges. Overlay regular outer pad 64 × 48, inner gap 72, actions width 360; compact art mode 32 × 24, gap 40, actions width 320.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-02a | Season | “Season {n}” | Switches episode row | Numbered season |
| DETAIL-02b | Specials | “Specials” | Switches episode row | Season zero |
| DETAIL-02c | Episode | Art, season/episode code, name, optionally IMDb score, availability, watched/rewatch mark | Opens playback or episode options under route/prefs | Episode exists |
| DETAIL-02d | Play | “Play” | Starts with source policy | Playable episode not already playing |
| DETAIL-02e | Playing | “Playing” | Indicates current playback | Current item |
| DETAIL-02f | Unavailable | “Playback unavailable” | Prevents invalid play | Episode not playable |
| DETAIL-02g | Play manually | “Play manually” | Opens Sources without automatic selection | Available manual callback |
| DETAIL-02h | Start from beginning | “Start from beginning” | Treats progress as starting at zero for selected play | Resume exists and restart allowed |
| DETAIL-02i | Mark as watched | “Mark as watched” | Marks episode watched | Eligible, not watched |
| DETAIL-02j | Mark as unwatched | “Mark as unwatched” | Clears watched flag | Eligible, already watched |
| DETAIL-02k | Mark as rewatched | “Mark as rewatched” | Marks current rewatch run position complete | Rewatch eligible, not marked |
| DETAIL-02l | Mark as not rewatched | “Mark as not rewatched” | Clears rewatch flag | Rewatch eligible, marked |
| DETAIL-02m | Mark season as watched | “Mark season as watched” | Marks eligible season episodes watched | Season not fully watched |
| DETAIL-02n | Mark season as unwatched | “Mark season as unwatched” | Clears watched flags in season | Fully watched season |
| DETAIL-02o | Mark previous in this season as watched | “Mark previous in this season as watched” | Marks earlier episodes of this season | Earlier eligible episodes |
| DETAIL-02p | Mark previous seasons as watched | “Mark previous seasons as watched” | Marks earlier seasons | Seasons eligible before this one |
| DETAIL-02q | Rate episode | “Rate episode” | Opens episode rating | Rating available and not yet rated |
| DETAIL-02s | Edit rating | “Rated {score}/10” | Opens episode rating with existing value | Rating available and already rated |
| DETAIL-02r | Open episode comments | “Open episode comments” | Opens comments for episode | Comment callback |

**States.** Episode overlay title is localized episode name; subtitle is season/episode code, “Episode {n}” when no season, otherwise “Episode actions”. Overlay order: rewatch toggle if watched and in an active rewatch, original watched toggle if no recorded rewatch, season watched toggle, mark previous episodes, rating, Play/current/unavailable state, optional Live TV actions, episode comments, Play manually, Start from beginning. Season action dialog title is “Specials” or “Season {n}”; subtitle “Season actions”; season watched toggle first, then Mark previous seasons as watched only for a numbered season with prior seasons. Compact backdrop overlay applies below 1,200 dp width or 700 dp height; None style uses regular layout and no artwork. Play/Playing/Playback unavailable are mutually exclusive; Playing and unavailable are disabled.
**Remote.** Season row Left/Right moves seasons; OK selects a season or episode; hold OK on season opens season actions. In episode overlay first enabled action gets focus. Up/Down navigate actions and description scroll area; OK on a focused action requires a fresh press after the opening hold. Left/Right selects adjacent episode when that callback exists, reversed under RTL. Back exits rating page back to its trigger, or closes episode overlay and restores episode focus. In season dialog Up/Down moves its two actions when present, OK invokes, Back dismisses without changing state.
**Rules.** Specials are season zero; do not coalesce with Season 1. Only expose original watched toggle after clearing a recorded rewatch. Watched changes can be pending, and starting playback does not directly set watched status. Start from beginning is present for playable episode with progress; manual source action requires playback and caller enabling it. Season and episode watched flags are separate from rating/availability.
**Settings that change it.** Episode card and overlay style, season posters, blur unwatched, episode rating visibility, manual source behavior.
**Code.** `ui/screens/detail/EpisodesSection.kt` (`SeasonTabs`, `EpisodesRow`, `EpisodeCard`, `SeasonOptionsDialog`, `rememberEpisodeCardMetrics`), `EpisodeOptionsOverlay.kt` (`EpisodeOptionsOverlay`, `episodeStepForKey`, `adjacentEpisode`), `MetaDetailsScreen.kt`.

### DETAIL-03 Episode shuffle and download episode choice

**What it's for.** Selects a random playable episode or picks one specific episode to download.
**Opens from.** Hero shuffle, or any Download Episodes action setting `chooseDownloadEpisode`. Back closes the chooser and returns to the caller.
**Screenshot.** `tv-details-shuffle.jpg`, `tv-details-download-season.jpg`, `tv-details-download-episode.jpg`
**Layout.** Shuffle dialog 420 wide. Download chooser list max 320 high; if several seasons exist, show seasons before the episode rows.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-03b | Unwatched | “Unwatched episodes” | Draws one eligible unwatched episode and opens preview | Shuffle selector; disabled if none unwatched |
| DETAIL-03a | All | “All episodes” | Draws one eligible episode including watched and opens preview | Shuffle selector and at least one playable episode |
| DETAIL-03c | Play preview | “Play episode” | Persists enabled shuffle with chosen pool; starts previewed episode after save succeeds | Preview without resumable progress; no duplicate start |
| DETAIL-03i | Resume preview | “Resume” | Persists enabled shuffle and resumes previewed episode after save succeeds | Preview has resumable progress |
| DETAIL-03j | New draw | “Shuffle again” | Picks another eligible episode | More than one candidate in chosen pool |
| DETAIL-03k | Preview Back | “Back” | Returns to pool selection without starting playback | Preview; ignore while starting |
| DETAIL-03l | Preview manual | “Play manually” | Saves shuffle then opens manual Sources for this episode | Play long-press menu when manual enabled |
| DETAIL-03m | Preview restart | “Start from beginning” | Saves shuffle then restarts this episode | Play long-press menu when resumable |
| DETAIL-03d | Close | “Close” | Leaves dialog | Empty shuffle |
| DETAIL-03e | Choose a season | “Season {n}” | Opens that season’s episode list | Several eligible seasons, none picked |
| DETAIL-03f | Choose an episode | Episode title or episode code; code shown underneath when title exists | Opens download Sources | An eligible season is active |
| DETAIL-03g | Retry | “Retry” | Refetches episode metadata | Load error |
| DETAIL-03h | Back | “Back” | Dismisses empty chooser | No eligible episodes |

**States.** Shuffle title “Shuffle”; subtitle “Choose which episodes to shuffle.” Loading “Loading episodes…”; empty “No episodes are available to shuffle.” and Close; caught-up “You have watched every episode. Choose All episodes to watch again.” Preview “Your episode” plus episode code, name, overview and watched status. Single candidate “This is the only episode in your selection.” While starting, preview Play label “Starting shuffle…” and duplicate play/draw blocked. Download chooser: central spinner during metadata load; error with Retry; “No episodes available to download” and Back if there is no usable episode. Title “Choose a season” or “Choose an episode”, subtitle the series name when loaded.
**Remote.** Shuffle selector Up/Down navigates pool options, focus follows saved include-watched unless no unwatched episodes (focus All); OK draws and previews, Back closes. Preview initially focuses Play; Up goes to Back, Down blocked, Left/Right switches Play and Shuffle again when present. OK plays/draws, hold OK on Play opens manual/restart when available; Back leaves this menu, restores Play, or returns preview to pool selection. Download chooser Up/Down scrolls rows; initial focus first season/episode, or scroll and restore previous episode ID. OK on season clears prior episode selection; OK on episode opens Sources. Back from episode list with multiple seasons returns to season chooser; else dismisses. No numeric or channel shortcuts.
**Rules.** Changing pool does not persist until playback starts via a successful settings write. Rebuild picker when metadata, progress or watched state changes and inherit draw history. Download chooser requires season and episode numbers, excludes explicitly unavailable or known-unreleased entries, deduplicates by video ID and sorts ascending by season then episode. A single season skips season selection. The downloader does not start ordinary playback.
**Settings that change it.** Series shuffle enabled/include-watched; blur unwatched; manual-play availability; current tracked progress.
**Code.** `ui/screens/detail/EpisodeShuffleDialog.kt` (`EpisodeShuffleDialog`), `EpisodeShufflePreview.kt` (`EpisodeShufflePreview`), `DetailEpisodeShuffle.kt`, `EpisodeDownloadChooser.kt` (`EpisodeDownloadChooser`), `ui/components/PlayManualOverrideDialog.kt`; `ui/navigation/Screen.kt` (`catalogDownloadRoute`).

### DETAIL-04 Trailers, synopsis, ratings and comments

**What it's for.** Plays supplemental videos and provides focused reading/rating panels.
**Opens from.** Hero or lower sections, and episode actions for rating/comments. Back exits trailer or current panel before leaving Details.
**Screenshot.** `tv-details-trailer.jpg`, `tv-details-rating.jpg`, `tv-details-comments.jpg`, `tv-details-synopsis.jpg`
**Layout.** Trailer overlay uses 6-gap support stack and a 6-high, 3-radius seek bar when visible. Rating dialog width 560; star/score area has 24 side padding, 20 gap to next area and action buttons 10 apart. Synopsis expands separately from scrolling the underlying page.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-04a | Trailer surface | Video or playback indicator | Displays trailer, not main program | Trailer playing/loading |
| DETAIL-04b | Exit hint | “Press back to exit trailer” | Explains Back | Trailer overlay |
| DETAIL-04c | Retry | “Retry” | Restarts trailer attempt | Trailer error |
| DETAIL-04d | Seek bar | Timeline and times | Changes trailer playhead | Seek-controls layer active |
| DETAIL-04e | Synopsis | Full text and dismiss hint | Reads title description | Expanded synopsis |
| DETAIL-04f | Your Rating | Rating selection | Changes pending score | Rating dialog |
| DETAIL-04g | Remove | “Remove” | Clears saved score | Prior rating exists |
| DETAIL-04h | Save | “Save” | Submits chosen score | Valid pending score |
| DETAIL-04i | Sync note | “Syncs to {provider}” | Explains where score syncs | Rating panel |
| DETAIL-04l | Title comments | “Show” | Selects title review mode | Series with episodes in current season |
| DETAIL-04m | Enter episode mode | “Episode” | Selects episode review mode | Series with episodes in current season; title review mode |
| DETAIL-04n | Change episode | “Change Episode ({episode code})” | Opens episode picker | Episode review mode with selected episode and available episode list |
| DETAIL-04o | Specials | “Specials” | Selects season zero in picker | Specials exist; placed after numbered seasons |
| DETAIL-04p | Season | “Season {n}” | Changes picker list to that season | Numbered season exists; ascending order |
| DETAIL-04q | Episode | Episode code and title | Dismisses picker and loads that episode’s reviews | Episode in picker’s selected season |
| DETAIL-04r | Retry comments | “Retry” | Retries current title or episode comments | Comments request failed |
| DETAIL-04j | Comment card | Author/date and comment content | Opens full comment | Comments present |
| DETAIL-04k | Comment detail | Full text and metadata | Reads selected comment | Comment opened |
| DETAIL-04s | Reveal spoiler | “Spoiler review. Press OK to reveal.” and hint “Press OK to reveal spoiler.” | OK reveals comment body | Spoiler hidden in reader |
| DETAIL-04t | Previous comment | Previous review from current rail | Moves reader one loaded comment backward via Left in LTR, Right in RTL | Earlier comment exists |
| DETAIL-04u | Next comment | Next review from current rail | Moves reader one forward via Right in LTR, Left in RTL; requests next page if needed | Later comment or page available |

**States.** Trailer loading draws spinner; returned error appears with “Retry”. On a valid video the top hint is “Press back to exit trailer”. Changing trailer media, loading or error clears pause and hides the seek layer. Rating headline “Your rating”, title and optional subtitle; score is “–/10” until selected, then “{score}/10”. Provider label “Syncs to {provider}”. Save enabled for 1–10, changed from current saved rating, and not saving; Remove only if currently rated, disabled saving. Comments header “Comments”; subtitle “Reviews from Trakt” at title scope or “Reviews from Trakt for S{season}E{episode}” at episode scope. Loading draws skeleton cards; empty “No Trakt reviews available yet.”. Failure shows supplied error (fallback “Couldn’t load Trakt reviews right now.”) and Retry. Episode picker title “Choose Episode”; subtitle “Pick an episode to view its Trakt reviews”. Clicked review opens gradient reading overlay with “Click back to close”. Spoiler text “Spoiler review. Press OK to reveal.” and hint “Press OK to reveal spoiler.”
**Remote.** Trailer owns focus. Back/Escape dismiss; OK/Enter/keypad Enter or media play/pause toggles pause and exposes timeline; discrete media Pause/Play sets state. Left/Right seek backward/forward 3 s per press, escalating to 5 s at repeat 2, 8 s at repeat 6 and 12 s at repeat 12. Up shows and Down hides timeline; auto-hide 3 s after becoming visible or seek repetition. Rating initially focuses the star strip. Left/Right adjust by one, clamped 1–10 and direction reversed for RTL; digits 1–9 jump to score, 0 selects 10. Fresh OK/Enter down arms save, matching release confirms if enabled. Down to Remove/Save; Left/Right switch footer actions; Back dismisses. Comments mode buttons Left/Right traverse Show and Episode with RTL reversal; Up returns to above section, Down enters comment rail or Retry, OK selects mode. In episode picker select season horizontally, move Up/Down through episode rows, OK on row commits; initially scroll to and focus selected episode if present, else first row. Back dismisses picker without changing selected episode. In comment rail Left/Right move cards; OK opens. Comment reader Left/Right previous/next (RTL reversed), Up/Down scrolls; next request is ignored while it loads. OK reveals spoiler; Back returns to the comment card.
**Rules.** User rating initializes rounded from provider score or unset; clicking Remove submits null. Track only one mutation at once. Ratings and comments are independent of metadata and primary playback. Keep a failed trailer attempt local; no change to main source policy. Full-screen trailer keys do not alter episode playback. Spoiler concealment is separate from review pagination. Review rail loads more at `lastVisible >= totalItems − 3` when another page exists and no load/error is active. Changing episode or mode resets scroll-window identity; focus recovery uses comment ID.
**Settings that change it.** Hero/trailer policy, enabled ratings, active tracking account, comments support.
**Code.** `ui/screens/detail/SharedTrailerOverlay.kt` (`SharedTrailerOverlay`, `TrailerSeekOverlayHost`, `TrailerSeekOverlay`), `RatingPanel.kt` (`RatingDialog`, `RatingPanel`, `trackingProviderNameRes`), `CommentsSection.kt`, `HeroSection.kt`, `MetaDetailsScreen.kt`.

### DETAIL-05 Person and credited entity browse

**What it's for.** Lists cast credits and browses works of a production company or network.
**Opens from.** Cast/crew, company or network rail (`cast_detail`, TMDB entity route). Back restores focus to original card.
**Screenshot.** `tv-details-person.jpg`, `tv-details-entity.jpg`
**Layout.** Person hero uses a 160 × 240 photo beside name, life facts and biography; photo placeholder same size. Below, Filmography header, media filter and 112 × 168 posters. Entity browse uses its identity and title rails, not a person biography.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-05a | Biography | Name, born/died/age and biography | Expands truncated biography | Person data |
| DETAIL-05b | All | “All” | Shows all filmography titles | Filmography filter |
| DETAIL-05c | Movies | “Movies” | Filters movies | Filmography filter |
| DETAIL-05d | Series | “Series” | Filters series | Filmography filter |
| DETAIL-05e | Credit | Poster and title | Opens Details | Matching credit |
| DETAIL-05f | Entity work | Entity result poster | Opens title | Company/network browse |
| DETAIL-05g | Retry | “Retry” | Reloads person data | Fetch failure |

**States.** Person skeleton reuses selected name while loading; failed retrieval has error and retry. Empty credits do not create placeholder title cards. Missing photo/bio leaves the identity shell usable.
**Remote.** Move from hero to tabs and rail; OK switches filter or opens title. Back returns to original detail; Back also dismisses expanded biography first.
**Rules.** Person route can prefer crew credits. Keep the selected filter across detail navigation. Company/network type is separate from person ID.
**Settings that change it.** Metadata source, language and whether the caller offers cast/studio/network sections.
**Code.** `ui/screens/cast/CastDetailScreen.kt` (`CastDetailScreen`, `CastDetailContent`, `HeroSection`, `FilmographyFilterTabs`, `FilmographyRow`, `CastDetailSkeleton`, `CastDetailError`); `ui/screens/tmdb/TmdbEntityBrowseScreen.kt`, `ui/navigation/Screen.kt`.

### DETAIL-06 Sources, provider filters and stream cards

**What it's for.** Selects one playback or download result, after Title/Episode selection. Providers return content at different times.
**Opens from.** Play, Play manually, a resume action, or a download request (`stream`). Back returns according to caller flags (detail or Home) and never starts another source by itself.
**Screenshot.** `tv-details-sources.jpg`, `tv-details-download-sources.jpg`, `tv-details-player-choice.jpg`, `tv-details-p2p-consent.jpg`
**Layout.** Split 40% title art/metadata and 60% streams; left title logo up to 120 high. Right column padding uses XXXL; chips above scrolling list. Download heading 36 high with 20 radius. Player choice 400 wide. Backdrop uses its own gradient and remains behind both columns.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-06a | Title header | Title or logo; `S{season} E{episode}` then episode name for episode | Read-only context | All launches; logo load failure uses title text |
| DETAIL-06l | Resume | “Resume from {time}” if position is known; otherwise “Resume from {percent}%” | Read-only context | Playback launch supplies a resume position or fraction; hidden in download mode |
| DETAIL-06m | Refresh | Refresh icon before All | Clears active provider and visible rows, marks loading and forces a new fetch | Source filter strip visible |
| DETAIL-06b | All providers | All filter | Clears provider filter | Provider chips present |
| DETAIL-06c | Provider chip | Provider name | Filters only that provider and resets list scroll | Provider discovered |
| DETAIL-06d | Provider heading | Provider label | Separates source groups | Grouped list |
| DETAIL-06e | Stream card | Name, wrapped description, optional provider logo | Opens or resolves source | Eligible stream |
| DETAIL-06f | File size | Size chip | Read-only metadata | Size badge enabled and size supplied |
| DETAIL-06g | Matched badges | Text/image chips from rules | Read-only metadata | Custom rules match source |
| DETAIL-06h | Retry | “Retry” | Restarts source fetch | Error state |
| DETAIL-06i | Download heading | “Choose a download source” | Read-only context; replaces resume pill | Download mode |
| DETAIL-06n | Party source | “Party's source”; “Shared by {host}” | Resolves the host's shared source without writing it as last link | Watch party supplied a shared stream |
| DETAIL-06j | Internal | “Internal” | Uses app player | “What player should be used?” dialog |
| DETAIL-06k | External | “External” | Invokes external player when resolved result has a URL or is a torrent | Player choice dialog |
| DETAIL-06o | Decline P2P | “Cancel” | Closes consent, drops pending torrent and returns to manual list | “P2P Streaming” dialog; initially focused |
| DETAIL-06p | Enable P2P | “Enable P2P” | Persists P2P enabled and re-dispatches the pending source | “P2P Streaming” dialog |

**States.** Autoplay can show “Finding stream source”. When no party source exists, body precedence is loading skeletons, then error plus “Retry”, then the appropriate empty message. Playback empty title “No streams found”, body “Try installing more addons to find streams”. Download empty title “No downloadable sources found”, body “Downloads require a direct video file or a supported debrid source.” If only On Demand responds and providers are retried, show “Add-ons didn't answer, so only On Demand is listed. Trying them again…”; following failure show “Add-ons didn't answer, so only On Demand is listed. Press Refresh to try again.” A shared stream renders above provider results even if provider body would otherwise be empty or loading. Missing stream title uses “Unknown Stream”. File size chip is “SIZE {value}”.

The player choice title is “What player should be used?” and its buttons are “Internal” followed by “External”. The P2P dialog is 520 dp wide and titled “P2P Streaming”; its body is:

> This stream uses peer-to-peer (P2P) technology. By enabling P2P, you acknowledge and agree that:
>
> • Your IP address will be visible to other peers in the network
> • You are solely responsible for the content you access
> • You confirm you have the legal right to stream this content in your jurisdiction
> • Nuvio does not host, distribute, or control any P2P content
> • Nuvio bears no liability for any legal consequences arising from your use of P2P streaming
>
> You use this feature entirely at your own risk. P2P can be disabled anytime in Settings.

**Remote.** Left/Right change filter selection while traversing provider chips, except focusing Refresh does not change it. OK on Refresh starts a new fetch. Down moves into results; Up from first card goes to the selected strip chip. In result list, Up/Down traverse rows, Left/Right move to previous/next provider filter without needing to move back to strip first (reversed for RTL; clamped at first/last; never triggers Refresh). Both strips throttle repeated navigation key events to 112 ms. OK on a stream resolves/opens it; hold OK requests the per-launch player picker in playback mode unless source forces its route. In download mode hold OK has no separate action. Picker focuses Internal; Right reaches External, Left returns; it ignores the opening held OK until a fresh, non-repeated key-down. P2P consent focuses Cancel; Right reaches Enable P2P, Left returns. Up can focus the consent body, and Up/Down scroll it by 100 px if scrollable. Back dismisses the active dialog; closing the player picker drops pending Usenet playback. No colour, channel or playback bindings in these dialogs.

**Rules.** Results attach to the requested video ID and episode metadata; reject stale emissions after route replacement. Provider filter changes reset the result slice to the first 100 results, with growth in 100-result pages on reaching the end. Refresh forces a new lookup; Retry is a normal lookup. Imported badge rules reserve space while results are pending; previous badges merge onto otherwise matching updated cards and are not erased by fresh provider emissions. A browser-only result leaves to the browser first. Otherwise an internal-only source takes precedence over hold-OK or the saved player preference. A torrent with P2P off prompts before dispatch. Enabling P2P repeats routing with the same per-launch player choice; Cancel consumes automatic selection and gives manual control. A download-mode result uses the current profile only and dispatches the On Demand match first, otherwise an eligible catalog download.
**Settings that change it.** File-size badges on; provider logo on; badge placement Bottom with Top alternative; player-overlay badges off; selected badge source empty. `stream_list_sort`: Source Order default; Best Quality First ranks by Quality rules.
**Code.** `ui/screens/stream/StreamScreen.kt` (`StreamScreen`, `LeftContentSection`, `RightStreamSection`, `StreamsList`, `StreamCard`, `PlayerChoiceDialog`, `LoadingState`, `EmptyState`, `ErrorState`); `ui/screens/player/StreamComponents.kt` (`AddonFilterChips`), `ui/screens/stream/StreamScreenViewModel.kt` (`filterByAddon`, `onEvent`, `expandFilteredStreamsIfNeeded`), `ui/components/P2pConsentDialog.kt` (`P2pConsentDialog`); `core/streams/StreamBadgeSettings.kt`, `StreamBadgePresentation.kt`; `data/local/PlayerSettingsDataStore.kt`.

### DETAIL-07 Autoplay, quality and source kinds

**What it's for.** Explains when Sources opens a result automatically, and what remote content needs before playback. It doesn't replace the on-screen provider filter.
**Opens from.** Playback preferences, then a Play/next-episode route. Manual selection or download mode keeps the list instead of invoking autoplay.
**Screenshot.** `tv-details-autoplay-wait.jpg`
**Layout.** Uses Sources layout; automatic lookup progress can cover the list until it either dispatches playback or falls back to available rows.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-07a | Manual | “Manual (choose stream)”; “Always show source list and let me choose.” | Disables normal automatic result selection; saved binge group and last link are separate rules below | Default policy |
| DETAIL-07b | First source | “Auto-play first source”; “Play the first available source automatically.” | Selects first eligible source | Policy chosen |
| DETAIL-07d | Ranked selection | “Best quality”; “Play the best source by your Quality rules: resolution, source, trusted release groups, HDR and audio.” | Uses quality rules to select | Policy chosen |
| DETAIL-07c | Regex match | “Auto-play regex match”; “Play first source whose text matches your regex pattern.” | Restricts automatic selection to the first matching source | Policy chosen |
| DETAIL-07e | All sources | “All sources”; “Auto-play can use both installed addons and enabled plugins.” | Considers eligible results from both provider groups | Default source scope |
| DETAIL-07f | Installed add-ons | “Installed addons only”; “Auto-play only considers streams coming from your installed addons.” | Restricts eligible results to installed add-ons and any selected subset | Scope selected |
| DETAIL-07g | Enabled plugins | “Enabled plugins only”; “Auto-play only considers streams coming from enabled plugins.” | Restricts eligible results to enabled plugins and any selected subset | Scope selected |
| DETAIL-07l | Allow add-ons selector | “Allowed Addons”; “All installed addons” with no subset, otherwise “{count} selected” | Chooses allowed add-ons without changing on-screen list filters | Non-Manual and scope is not Enabled Plugins only |
| DETAIL-07m | Allow plugins selector | “Allowed Plugins”; “All enabled plugins” with no subset, otherwise “{count} selected” | Chooses allowed plugins without changing on-screen list filters | Non-Manual; plugins enabled by app policy; scope is not Installed Addons only |
| DETAIL-07n | Stream selection timeout | “Stream Selection Timeout”; “Wait time for addons before selecting.” | Sets how long normal automatic selection waits | Autoplay settings; default 3 s |
| DETAIL-07o | Regex pattern | “Regex Pattern”; unset “No pattern set. Example: 4K\|2160p\|Remux” | Stores pattern for automatic match over name, title, description, add-on and URL | Regex mode |
| DETAIL-07o1 | Preset | “Any 1080p+” | Replaces draft with `(2160p\|4k\|1080p)`; clears validation error | Regex Pattern editor |
| DETAIL-07o2 | Preset | “4K / Remux” | Replaces draft with `(2160p\|4k\|remux)`; clears validation error | Regex Pattern editor |
| DETAIL-07o3 | Preset | “1080p Standard” | Replaces draft with `(1080p\|full\s*hd)`; clears validation error | Regex Pattern editor |
| DETAIL-07o4 | Preset | “720p / Smaller” | Replaces draft with `(720p\|webrip\|web-dl)`; clears validation error | Regex Pattern editor |
| DETAIL-07o5 | Preset | “WEB Sources” | Replaces draft with `(web[-\s]?dl\|webrip)`; clears validation error | Regex Pattern editor |
| DETAIL-07o6 | Preset | “BluRay Quality” | Replaces draft with `(bluray\|b[dr]rip\|remux)`; clears validation error | Regex Pattern editor |
| DETAIL-07o7 | Preset | “HEVC / x265” | Replaces draft with `(hevc\|x265\|h\.265)`; clears validation error | Regex Pattern editor |
| DETAIL-07o8 | Preset | “AVC / x264” | Replaces draft with `(x264\|h\.264\|avc)`; clears validation error | Regex Pattern editor |
| DETAIL-07o9 | Preset | “HDR / Dolby Vision” | Replaces draft with `(hdr\|hdr10\+?\|dv\|dolby\s*vision)`; clears validation error | Regex Pattern editor |
| DETAIL-07o10 | Preset | “Dolby Atmos / DTS” | Replaces draft with `(atmos\|truehd\|dts[-\s]?hd\|dtsx?)`; clears validation error | Regex Pattern editor |
| DETAIL-07o11 | Preset | “English” | Replaces draft with `(\beng\b\|english)`; clears validation error | Regex Pattern editor |
| DETAIL-07o12 | Preset | “No CAM/TS” | Replaces draft with `^(?!.*\b(cam\|hdcam\|ts\|telesync)\b).*$`; clears validation error | Regex Pattern editor |
| DETAIL-07o13 | Preset | “No REMUX/HDR” | Replaces draft with `(?is)^(?!.*\b(hdr\|hdr10\|dv\|dolby\|vision\|hevc\|remux\|2160p)\b).+$`; clears validation error | Regex Pattern editor |
| DETAIL-07o14 | Pattern field | “4K\|2160p\|Remux” when blank | Edits local single-line draft; hides keyboard on IME Done without saving | Regex Pattern editor; initially focused |
| DETAIL-07o15 | Cancel | “Cancel” | Closes without saving | Regex Pattern editor |
| DETAIL-07o16 | Clear draft | “None” | Empties draft and clears error; does not save | Regex Pattern editor |
| DETAIL-07o17 | Persist pattern | “Save” | Trims, validates nonblank regex case-insensitively, writes and dismisses; empty is valid | Regex Pattern editor; invalid input keeps dialog open |
| DETAIL-07p | Source order | “Source order”; “As each source sends them.” | Uses source response order in visible list | Sort sources, default |
| DETAIL-07q | Best quality list sort | “Best quality first”; “Ranked by your Quality rules. Links the rules leave out aren't listed.” | Orders visible results using quality rules, independent of autoplay choice | Sort sources |
| DETAIL-07r | Fallback | “Fallback to next matching source on failure”; “If the auto-selected source fails or does not start in time, quietly try the next matching sources.” | Toggles another attempt on startup failure; default off | Non-Manual. External default disables. If engine-switch-on-error is on and fallback is off, disabled with “Turn off auto-switch engine on startup error to use this.” |
| DETAIL-07s | Attempt limit | “Sources to try on failure”; “How many more matching sources to try before showing the error.” | Sets 1–10 additional candidates in steps of 1; default 3 | Fallback on and non-Manual; disabled for External |
| DETAIL-07t | Startup limit | “Time for a source to start”; “How long to wait for a source to start before trying the next one.” | Sets 5–45 s in steps of 5 s; default 15 s | Fallback on and non-Manual; disabled for External |
| DETAIL-07u | Preload | “Preload Next Episode Sources”; “Start searching for sources in the background before the next episode button appears.” | Toggles background source lookup; default off | Stream selection settings, including Manual |
| DETAIL-07v | Reuse last | “Reuse Last Link”; “Auto-play your last working stream for this same movie/episode when cache is still valid” | Allows reuse of the last working stream for the same movie or episode before cache expiry; default off | Stream selection settings, including Manual |
| DETAIL-07w | Cache duration | “Last Link Cache Duration”; selected duration | Opens a single-choice picker | Reuse Last Link on; default “1 day” (24 h) |
| DETAIL-07w1 | Duration | “1 hour” | Persists 1 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w2 | Duration | “2 hours” | Persists 2 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w3 | Duration | “3 hours” | Persists 3 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w4 | Duration | “6 hours” | Persists 6 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w5 | Duration | “12 hours” | Persists 12 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w6 | Duration | “1 day” | Persists 24 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w7 | Duration | “2 days” | Persists 48 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w8 | Duration | “3 days” | Persists 72 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07w9 | Duration | “7 days” | Persists 168 h and closes picker | Last Link Cache Duration open; selected option marked |
| DETAIL-07x | Prefer previous group | “Prefer Binge Group (Next Episode)”; “Try the same source profile first (same addon/quality group) before normal auto-play rules.” | Toggles preference for same source group before normal selection; default on | Up Next section |
| DETAIL-07y | Reuse previous group | “Reuse Binge Group”; “Remember and reuse the last binge group across sessions (Continue Watching, Details, etc.).” | Toggles persistence and reuse of group across launches; default off | Prefer Binge Group on |
| DETAIL-07h | Direct | Direct media stream | Plays link without torrent resolution | Provider supplies playable direct link |
| DETAIL-07i | P2P | Torrent result | Uses supported torrent/debrid handling before playback | Result carries torrent data |
| DETAIL-07j | Debrid | Resolvable service result | Resolves service link/account access | Supported provider and service configured |
| DETAIL-07k | Usenet | Usenet result | Resolves via configured service/server | Provider and server support it |

**Regex editor.** “Regex Pattern”; “Matches against stream name/title/description/addon/url. Example: 4K|2160p|Remux”. “Presets” above the preset rail, then field, then footer actions in table order. Invalid save shows “Invalid regex pattern” below field. Any input edit, preset click or None clears that error. Focus starts in field; Up enters presets, Left/Right scrolls along them, OK replaces draft, Down returns toward editor/footer. In footer Left/Right changes action, OK invokes and Back dismisses. Keyboard Done hides keyboard without applying a pattern. Mode chooser order is Manual, First, Best quality, Regex. Desktop orders Regex before Best quality.

**States.** Manual list remains available when no eligible automatic selection wins. Lookup, source resolution and player startup are separate operations; a source failure does not imply missing metadata. Download requests exclude unsupported results.
**Remote.** Back returns while lookup is pending; once in manual list use DETAIL-06 controls. Holding Play is the manual override when offered.
**Rules.** Manual-selection launches and download mode bypass automatic selection. Normal Manual can still run the persisted binge-group path if Prefer Binge Group and Reuse Binge Group are both active and a stored group exists. A missing/invalid regex disables direct automatic selection. A valid last-link cache is evaluated before new provider results if reuse is enabled. Persisted binge-group matching can win on any result emission: try group plus stored filename adjusted to episode, then group plus matching torrent info hash, then group alone under the selection rules. If none wins, evaluate eligible non-embedded results before fallback embedded results; embedded candidates are only considered after sources finish, or on finite timeout when no torrent cache check remains. The normal bounded choice waits for all sources or the configured timeout, and doesn't force an early choice while direct Debrid results are still needed. `Instant` is 0 s, bounded choices are 1 s through 10 s in 1 s steps plus 15 s, 20 s, 25 s, and 30 s; `Unlimited` has no configured bounded wait. Legacy stored value 11 migrates to Unlimited. The direct flow then has a 60 s watchdog after the bounded wait (or without a bounded wait for Unlimited); it drops a still-stuck foreground overlay into manual results. It must not kill a healthy external player in the background. Best-quality list ranking debounces bursts by 150 ms and can remove results omitted by rules; it does not enable autoplay. Normal selection, playback preparation and player startup remain separate stages.
**Settings that change it.** `stream_auto_play_mode` MANUAL; `stream_auto_play_source` ALL_SOURCES; selected add-on/plugin string sets empty; `stream_auto_play_regex` empty; `stream_auto_play_timeout_seconds` 3 s; `stream_auto_play_next_episode_enabled` false; `stream_auto_play_next_episode_fallback_enabled` true; `stream_auto_play_fallback_on_failure` false; `stream_auto_play_prefer_bingegroup_next_episode` true; `stream_auto_play_reuse_binge_group` false; `stream_reuse_last_link_enabled` false; `stream_reuse_last_link_cache_hours` 24 h; `preload_next_episode_sources` false; `stream_auto_play_fallback_max_sources` 3; `stream_auto_play_fallback_startup_timeout_seconds` 15 s.
**Code.** `data/local/PlayerSettingsDataStore.kt` (`PlayerSettings`, `StreamAutoPlayMode`, `StreamAutoPlaySource`, `StreamListSort`), `ui/screens/stream/StreamScreen.kt` (`routePlayback`, `openStream`, `routeAutoPlay`), `ui/screens/stream/StreamScreenViewModel.kt` (`loadStreams`, `scheduleListOrder`, `resolveStreamForPlayback`); `ui/screens/settings/PlaybackAutoPlaySettings.kt` (`PlaybackStreamSelectionSection`, `PlaybackUpNextSection`, `StreamReuseLastLinkCacheDurationDialog`); `core/streams/` and `core/usenet/` source resolvers.

### DETAIL-08 Downloads root, queue and show page

**What it's for.** Opens files stored by the app, grouped by movies, series and unfinished jobs.
**Opens from.** `downloads` menu, `playlist_downloads` legacy route, and Library/On Demand. Back from a show returns to Downloads; root Back opens menu when it is the menu page.
**Screenshot.** `tv-details-downloads.jpg`, `tv-details-download-queue.jpg`, `tv-details-download-show.jpg`
**Layout.** Modern page frame; classic insets 56 start, 48 end, 32 top and 30-sp title. Heading/folder status above active transfers, then tabs. Modern heading gap 18; classic 20. Tile grid gaps 16 × 18; top 4/bottom 40. Queue gap 8 with same top/bottom. Move progress panel bottom/end 28/48, width 340, 16 padding.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-08a | Choose Download Folder | Folder action | Opens storage permission/folder picker | No folder selected |
| DETAIL-08b | Change Folder | “Change Folder” | Opens folder picker for future jobs | Classic with folder selected |
| DETAIL-08o | All | “All” | Shows title rows across movies, series and videos, newest first | Modern; default unless deep-linked to show or only songs are saved |
| DETAIL-08p | Download settings | Gear with name “Download settings” on highlight | Opens folder picker for future jobs | Modern with folder selected |
| DETAIL-08q | Move All downloads | Move icon with name “Move All” | Opens destination selection for completed jobs, or asks to stop an ongoing move | Modern header when move action enabled |
| DETAIL-08r | Videos | “Videos” | Shows saved NuTube entries | Modern and at least one video download exists |
| DETAIL-08s | Music | “Music” | Shows saved music | Modern, music subsystem available and at least one song download exists |
| DETAIL-08c | Movies | “Movies”; count in Classic | Shows movies only; Classic excludes unfinished movies | Modern or populated Classic tab strip |
| DETAIL-08d | Series | “Series”; count in Classic | Shows episode jobs grouped by show | Modern or populated Classic tab strip |
| DETAIL-08e | Queue | “Queue” and count | Shows all non-complete jobs | Classic only |
| DETAIL-08f | Active job | Title, bytes/percentage, movie/episode label | Shows progress | Transfer running |
| DETAIL-08g | Cancel | “Cancel” | Opens cancellation confirmation for active job | Active job summary |
| DETAIL-08h | Saved movie | Poster, saved bytes / drive status | Plays file or opens available options | Movies tab |
| DETAIL-08i | Show folder | Poster, episode count and active/failed counts | Opens Download Show Page | Series tab |
| DETAIL-08j | Queue entry | Queued/waiting, downloading progress or failure reason | Acts on queue item; failed OK can retry | Queue tab |
| DETAIL-08k | Play first saved episode | “Play {episode number}” or “Play first episode” | Opens first complete episode, checking file accessibility on play | Show with at least one complete episode |
| DETAIL-08l | Move All | Group action | Opens destination choice for all eligible files | Show can be moved |
| DETAIL-08m | Remove All | Group action | Opens remove-all confirmation | Show page |
| DETAIL-08n | Episode | Season grouping, thumbnail and status | Plays or acts on one episode | Show page |

**States.** Root title “Downloads”. Chosen folder status “Saving to {folder}”; include “ · {size} free” only when size is known. Empty title “No downloads yet”; body “Choose a download folder, then download movies and episodes from On Demand.” if no folder, otherwise “Movies and episodes you download from On Demand appear here.” Movies empty “No movies saved yet.” Series empty “No episodes downloaded yet.” Classic Queue empty “Nothing waiting. Downloads that are waiting or didn't finish show here.” Active summary shows “{size} of {total size} · {percent}%” if total is known, otherwise current size; waiting counter “Waiting in Queue: {count}”. Row statuses “Queued” with “Waiting”; “Downloading · {percent}%” when total is known or “Downloading · {size}” otherwise; “Saved · {size}” for finished; actual failure or “Download failed” with “OK to retry”; inaccessible completed file “Not connected · plug in {folder}”. Progress percentages truncate and clamp 0–100%.
**Remote.** Left/Right move among tabs and intervening top-bar controls. In Modern, focusing a tab selects it immediately; in Classic the strip focuses current tab when entered and OK selects. Down reaches first item or grid; Up returns through the area above it. OK on complete plays, failed retries, queued/downloading opens options; OK on series tile opens show. Hold OK on a row opens options. Show page focuses Play first completed episode after 80 ms, or Remove All when no episode is complete; focus stays inside the show until Back. Left enters the show action column from the list; Right enters episodes. After playback from the Modern board, restore the matching row/episode when it is present. Back leaves the show before returning to the root menu. Check on screen: traversal where the selected Modern title has both action buttons and a season list.
**Rules.** Classic defaults Movies if any completed movie, else Series if any show, else Queue. Modern defaults All, Series for show deep-link, or Music if only songs are saved and Music is enabled; if a selected media tab disappears revert to All. Modern movie, show and video entries are sorted by descending recency. Folder change only applies to future downloads; each existing entry retains destination, with disconnect rechecked every 5 s. Group episodes into shows and then by season. A source going offline does not make its completed row a failed transfer.
**Settings that change it.** Selected download folder, Downloads menu visibility and display style.
**Code.** `livetv/ondemand/PlaylistDownloadsScreen.kt` (`PlaylistDownloadsScreen`, `DownloadShowPage`, `DownloadingNowCard`, `DownloadPosterCard`, `DownloadRow`, `downloadStatusLabel`), `livetv/ondemand/MuiDownloads.kt` (`MuiDownloadsHeader`, `MuiDownloadsTab`), `ui/navigation/NuvioNavHost.kt` (`playDownload`, `PlaybackNavHost`).

### DETAIL-09 Download confirmation, options, remove and move

**What it's for.** Enqueues media and manages existing files, transfers and storage destinations without confusing these actions with playback.
**Opens from.** Download in Details/Home or On Demand, then chooser/confirmation; from a saved row by hold OK. Back dismisses the active dialog and retains the original item.
**Screenshot.** `tv-details-download-confirm.jpg`, `tv-details-download-options.jpg`, `tv-details-download-remove.jpg`, `tv-details-download-move.jpg`, `tv-details-download-stop-move.jpg`
**Layout.** Centered Modern Guide dialog with title, summary and stacked actions; progress badge stays on Downloads while moving. Confirmation shows size above actions and initially focuses Cancel.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| DETAIL-09a | Download | “Download” | Enqueues selected stream or matched On Demand version | “Download?” confirmation; disabled while checking size |
| DETAIL-09b | Cancel | “Cancel” | Dismisses enqueue confirmation | Confirmation |
| DETAIL-09c | Play saved | “Play saved” | Checks file and plays; if absent stays in options and shows reconnect hint | Completed entry |
| DETAIL-09d | Move To | “Move To” | Chooses different location | File eligible for move |
| DETAIL-09e | Retry download | Retry download action | Requeues failed job | Failed row |
| DETAIL-09f | Cancel download | Cancel transfer action | Opens/commits active job cancellation | Active/queued job |
| DETAIL-09g | Remove download | “Remove download” | Opens/commits removing existing job/file | Non-active download |
| DETAIL-09h | Keep | Keep action | Leaves file/job unchanged | Remove/cancel confirmation |
| DETAIL-09i | Remove All | Group removal action | Removes selected show's saved jobs/files | Remove-all confirmation |
| DETAIL-09j | Move destination | Folder row, including future-download marker if applicable | Moves selected files to that location | Move chooser |
| DETAIL-09k | Choose folder | Folder picker action | Adds a destination | Move chooser |
| DETAIL-09q | System folder picker | “Choose folder” | Launches Android’s local document tree; requests persistent read/write access on selection | Folder picker, disabled while testing or saving |
| DETAIL-09r | Attached storage | “Browse drives”; “Internal storage, SD card or USB drive” | Opens drive browser if accessible; otherwise asks Android to open file-access settings | Drive-folder browsing supported; disabled while saving |
| DETAIL-09s | Network Folder | Configured folder label; “Use your Network Folder for downloads. Set it up under Live TV & extras › Recordings & downloads.” | Tests network folder and forwards to move, or saves as future download folder | Configured network destination available; disabled while saving |
| DETAIL-09t | App-owned folder | Drive label and free space; “Hidden away · Deleted if the app is uninstalled” | Tests app-owned folder on selected volume and forwards to move, or saves as future destination | One row per available app-owned device/drive folder; disabled while saving |
| DETAIL-09l | Stop moving | “Stop Moving” | Requests cancellation after preserving files already moved | Move ongoing and confirmation opened |
| DETAIL-09m | Keep going | “Keep Going” | Closes confirmation without interrupting move | Move ongoing and confirmation opened |
| DETAIL-09n | Confirm cancel | “Cancel download” | Removes queued/running job and dismisses on success | “Cancel download?” confirmation |
| DETAIL-09o | Confirm removal | “Remove download” | Removes the selected job/file and dismisses on success | “Remove download?” confirmation |
| DETAIL-09p | Keep all | “Keep” | Dismisses show-wide confirmation without modifying files | “Remove all of {show}?” dialog |

**States.** Enqueue title “Download?” with selected movie or episode as subtitle. Size has four mutually exclusive messages: “Checking download size…”, “Size · {size}”, “Estimated size · {size}”, and “Size unavailable”. Actions “Download”, then “Cancel”. Success toast “Added to Downloads”. Known input failures include “This title is unavailable for download.”, “This playlist version doesn't include that episode.”, “Couldn't open this playlist item for download.” and “Couldn't open the download folder.”

Entry options title is the entry name; body is its status or “Reconnect {folder} and check that the saved file is still there.” after unsuccessful play. Available options in order: completed “Play saved”, then “Move To”; failed “Retry download”; last action is “Cancel download” when queued/running, otherwise “Remove download”. The next layer title matches “Cancel download?” or “Remove download?”; subtitle is entry name. Buttons “Keep”, then matching confirm. Failed removal toast “Reconnect {folder} and try again.” Show-wide title “Remove all of {show}?”; body “Episodes: {count}, with their saved files”; buttons “Keep”, “Remove All”. Partial failure “Some files couldn't be removed. Reconnect the drive and try again.”

Move destination title “Move to”; body “{count} saved · {size} · now on {source folders}” or “No other folders are plugged in. Choose a folder on a USB stick or drive.” The current new-download destination has “Where new downloads go” beneath its folder name. Final option “Choose a Different Folder”; subtitle “A folder on a USB stick or drive you've plugged in”. While copying, progress card “Moving downloads”, “To {folder} · {index} of {count}”, and “{size} / {total size} · To stop, choose Move To again”; when stopping the title is “Stopping” and the final line “Stopping…”. Stop confirmation title “Downloads are being moved”; subtitle is the moving item's title.

**Folder errors.** The chooser replaces the subtitle with “Couldn't write to this folder. Reconnect the drive or choose another folder.” on a failed write test; denied persistent tree permission gives “The device didn't grant access. Choose a writable folder.”; no tree picker gives “Use Browse drives on this TV.” if the drive browser is supported, otherwise “This TV does not provide a folder picker.”; failure to launch settings shows “This TV didn't open file access settings.”; returning without permission shows “Allow file access to browse attached drives.”. Back from Android’s picker leaves the app chooser open without committing. Choosing a move destination only tests it; changing the later-download destination requires the ordinary download-folder flow.

**Move preflight and completion.** Run checks in this order. If active profile no longer matches: “Switch back to the original profile.” If a move already started: “Downloads are already being moved. Wait for that to finish or stop it first.” Keep only selected COMPLETE entries with a nonempty file extension and a different destination; no matches: “Nothing to move: these are already on {target}.” If destination write test fails: “{target} isn't connected or can't be written to.” Ignore entries without a readable source or size; if none remain: “The saved files can't be found. Reconnect {source folder} and try again.” When free space is known, require copy total plus 64 MiB; otherwise no space preflight. Failure: “Not enough space: this needs {copy size} but {target} has {free size} free.” For a size-limited target reject files at or above 4 GiB minus 1 byte: “"{title}" is too big for {target}. This drive (FAT32) can't hold files of 4 GB or more.” or “{count} of these are too big for {target}. This drive (FAT32) can't hold files of 4 GB or more.”

Serialize file operations by download ID. Copy into a temporary file; recheck the limit during copying, verify byte count and publish before changing the library destination. Missing source during move: “The saved file for "{title}" can't be found.”; failed verification: “The copy of "{title}" didn't match the original, so it was left where it was.”; unclassified exception without message: “Transfer interrupted. Check the connection, free space, and drive, then retry.” A move error stops the batch: “Couldn't finish moving: {problem} Moved {moved} of {total}.” A stop cleans the in-progress temporary copy and reports “Stopped moving. Nothing was moved.” or “Stopped moving. Moved {moved} of {total} to {target}; the rest are where they were.” Success reports “Moved "{title}" to {target}.” for a single move or “Moved {count} downloads to {target}.” A stop or later error does not roll back earlier moves. If the entry was removed or changed before destination commit, remove the new copy; if old-copy cleanup fails after commit, keep the new destination and log the failure only.

**Remote.** Enqueue opens on Cancel; Up focuses Download only after size checking finishes, Down returns to Cancel. OK invokes; Back dismisses. Up/Down navigate options and confirmations in table order; OK executes the focused action. Back in move folder chooser returns to destination options, and Back there doesn't start a move. Choosing Move To while a move is ongoing opens Stop Moving/Keep Going; Back acts like Keep Going. No other playback/channel/number/colour keys in the dialog.
**Rules.** Downloads require a direct video or supported debrid or the On Demand matched path. Download stays disabled during the initial size probe; an unknown size after the probe is not an error. Folder picker precedes enqueue if no usable destination. Classic cancel and remove call the same repository removal but use different text; failed removal leaves confirmation open. Move only complete entries, computes source labels without duplicates and never changes the configured destination for future jobs. A file stays in place until its destination copy is verified. Stopping does not undo verified moves.
**Settings that change it.** Download folder, available storage and source type.
**Code.** `livetv/ondemand/PlaylistDownloadActions.kt` (`rememberMatchedDownloadAction`, `rememberPlaylistDownloadAction`, `rememberCatalogDownloadAction`, `VodDownloadConfirmation`), `PlaylistDownloadsScreen.kt` (`PlaylistDownloadsScreen`, `DownloadShowPage`), `PlaylistDownloadFolderPicker.kt`; `VodDownloads.kt` (`startMove`, `stopMove`, `runMove`, `moveOne`).

## Route and overlay check

`detail` → DETAIL-01–04 (including episode focus and `chooseDownloadEpisode`); `cast_detail` and TMDB entity browse → DETAIL-05; `stream` → DETAIL-06/07 (`downloadMode` → DETAIL-09); `downloads`/`playlist_downloads` and internal show page → DETAIL-08/09. `Dialog`/`Sheet` grep: title list picker → HOME-03; episode/season options → DETAIL-02; shuffle and download chooser → DETAIL-03; trailer/seek, synopsis, rating, comments → DETAIL-04; player choice → DETAIL-06; download/remove-all/cancel/move/stop-move/folder picker → DETAIL-09. Full-screen playback, IPTV program details and media-specific downloads are owned by their own references.

## Still to check

- DETAIL-02/03 — Verify remaining watched/rewatch and shuffle eligibility predicates per episode action.
- DETAIL-06/07 — Verify remaining source-policy/badge settings defaults and resolver error mappings; last-link reuse, cache and selection timeout were checked.
- DETAIL-08/09 — Verify exact Modern transfer error presentation and nested drive-browser focus on device; move preflight and copy outcomes were traced.
