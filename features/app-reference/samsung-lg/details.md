# Details, sources and Downloads — Samsung and LG

Source `7314b70d` (1.12.0). The detail page and source list are close to Android TV. The big gaps are that there are no downloads at all, no calendar bell, no Best quality selection, no episode comments from an episode's options and no player choice.

### DETAIL-01 Movie and series overview

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-01a | Same | Logo, with the title as text if the image fails. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`bindDetailChrome`) |
| DETAIL-01b, DETAIL-01x, DETAIL-01y, DETAIL-01z, DETAIL-01aa, DETAIL-01ab | Same | Play, Resume, Play S1 E2, Next S1E2, Resume S1E2 and Choose episodes, under the same conditions. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`) |
| DETAIL-01ac | Different | Hold OK on Play offers Play manually even when auto-play is off. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`mountHeroPlayDialog`) |
| DETAIL-01ad | Different | Worded Play from Beginning. It is also a button of its own on the page whenever there is something to resume. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`), `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`mountHeroPlayDialog`) |
| DETAIL-01c | Missing | No Playback unavailable state on the main button; Play is still shown. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`) |
| DETAIL-01d | Missing | No Download button; there are no downloads. | — |
| DETAIL-01e, DETAIL-01f, DETAIL-01g | Same | Library button adds or removes; holding it opens the list picker. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`), `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`mountLibraryListDialog`) |
| DETAIL-01h, DETAIL-01ae | Missing | No bell to follow a show for the Calendar. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`) |
| DETAIL-01i, DETAIL-01j, DETAIL-01k, DETAIL-01af, DETAIL-01l | Same | Watched, rating and trailer buttons. A saved score shows as the number, without /10. Series also get a whole-show watched button. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`) |
| DETAIL-01m | Same | Shuffle button, shown when episode shuffle is turned on. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`) |
| DETAIL-01n | Different | No separate stop button: the button reads Shuffle on and opens the Shuffle dialog, which has Stop shuffle. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`), `js/ui/screens/detail/detailEpisodeShuffle.js` (`openDetailShuffle`) |
| DETAIL-01o | Same | Long descriptions open in full. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`openSynopsis`) |
| DETAIL-01p, DETAIL-01q | Same | Production and Network logos open the company or network page. | `js/ui/screens/detail/metaDetailsScreenMethods-08-render-external-ratings-row.js` (`renderCompanySections`) |
| DETAIL-01r, DETAIL-01ag, DETAIL-01s, DETAIL-01t, DETAIL-01u, DETAIL-01ai | Same | Creator and Cast, Ratings (series), Trailer and collection, shown as tabs when there is more than one. | `js/ui/screens/detail/metaDetailsScreenMethods-09-render-series-insight-section.js` (`renderSeriesInsightSection`) |
| DETAIL-01v | Different | Suggestions are credited to TMDB or Trakt only, never Simkl. | `js/ui/screens/detail/metaDetailsScreenMethods-04-fetch-more-like-this.js` |
| DETAIL-01ah | Same | More Like This tab. | `js/ui/screens/detail/metaDetailsScreenMethods-09-render-series-insight-section.js` (`renderSeriesInsightSection`) |
| DETAIL-01aj | Different | The collection is always a tab, even with more than three tabs, and its fallback name is Collection. | `js/ui/screens/detail/metaDetailsScreenMethods-09-render-series-insight-section.js` (`renderSeriesInsightSection`) |
| DETAIL-01ak | Missing | The error page shows a message and Back, with no Retry. | `js/ui/screens/detail/metaDetailsScreenMethods-21-consume-back-request.js` (`renderError`) |
| DETAIL-01w | Same | Season buttons and episode row. | `js/ui/screens/detail/metaDetailsScreenMethods-10-get-episode-card-presentation.js` (`renderEpisodeCard`) |

### DETAIL-02 Seasons, episode overlay and season actions

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-02a, DETAIL-02b | Same | Season n and Specials, with optional season posters. | `js/ui/screens/detail/metaDetailsScreenMethods-10-get-episode-card-presentation.js` (`renderEpisodeCard`) |
| DETAIL-02c | Different | Cards show art, number, title, IMDb score, date, watched and unavailable marks, but no rewatch mark. | `js/ui/screens/detail/metaDetailsScreenMethods-10-get-episode-card-presentation.js` (`renderEpisodeCard`) |
| DETAIL-02d, DETAIL-02g | Same | Play (reads Resume when partly watched) and Play manually. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getEpisodeHoldMenuOptions`) |
| DETAIL-02e | Missing | No Playing state in the episode options. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getEpisodeHoldMenuOptions`) |
| DETAIL-02f | Different | The card says UNAVAILABLE, but the options still offer Play. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getEpisodeHoldMenuOptions`), `js/ui/screens/detail/metaDetailsScreenMethods-10-get-episode-card-presentation.js` (`renderEpisodeCard`) |
| DETAIL-02h | Different | Worded Play from Beginning. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getEpisodeHoldMenuOptions`) |
| DETAIL-02i, DETAIL-02j, DETAIL-02k, DETAIL-02l, DETAIL-02m, DETAIL-02n, DETAIL-02o | Same | Same watched, rewatch and season actions; rewatch ones need Simkl. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getEpisodeHoldMenuOptions`) |
| DETAIL-02p | Same | Mark previous seasons as watched, from the season options. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getSeasonHoldMenuOptions`) |
| DETAIL-02q, DETAIL-02s | Same | Rate episode, or Rated n/10. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getEpisodeHoldMenuOptions`) |
| DETAIL-02r | Missing | No Open episode comments entry. | `js/ui/screens/detail/metaDetailsScreenMethods-12-get-episode-hold-menu-options.js` (`getEpisodeHoldMenuOptions`) |

### DETAIL-03 Episode shuffle and download episode choice

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-03b | Different | Unwatched episodes is hidden, not greyed out, when none are left. | `js/ui/screens/detail/detailEpisodeShuffle.js` (`openDetailShuffle`) |
| DETAIL-03a, DETAIL-03c, DETAIL-03i, DETAIL-03j | Same | All episodes, Play episode or Resume, and Shuffle again. | `js/ui/screens/detail/detailEpisodeShuffle.js` (`openDetailShuffle`) |
| DETAIL-03k | Different | The button is Choose episodes instead of Back. | `js/ui/screens/detail/detailEpisodeShuffle.js` (`openDetailShuffle`) |
| DETAIL-03l, DETAIL-03m | Different | Play manually and Play from Beginning are visible buttons on the preview, not a hold-OK menu. | `js/ui/screens/detail/detailEpisodeShuffle.js` (`openDetailShuffle`) |
| DETAIL-03d | Same | Close when there is nothing to shuffle. | `js/ui/screens/detail/detailEpisodeShuffle.js` (`openDetailShuffle`) |
| DETAIL-03e, DETAIL-03f, DETAIL-03g, DETAIL-03h | Missing | No download episode chooser; there are no downloads. | — |

### DETAIL-04 Trailers, synopsis, ratings and comments

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-04a, DETAIL-04b, DETAIL-04d | Same | Trailer overlay, Back hint and seek bar with the same seek steps. | `js/ui/screens/detail/metaDetailsScreenMethods-19-toggle-active-trailer-playback.js` (`syncTrailerDom`), `js/ui/screens/detail/metaDetailsScreenMethods-26-on-key-down.js` (`onKeyDown`) |
| DETAIL-04c | Missing | No Retry. A failed YouTube trailer moves on to another one, up to three. | `js/ui/screens/detail/metaDetailsScreenMethods-19-toggle-active-trailer-playback.js` (`playNextTrailerCandidate`) |
| DETAIL-04e | Same | Full description with Press back to close. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`openSynopsis`) |
| DETAIL-04f, DETAIL-04g, DETAIL-04h, DETAIL-04i | Same | Your rating, five stars for 1 to 10, Remove, Save and Syncs to the provider. | `js/ui/components/ratingDialog.js` (`openRatingDialog`) |
| DETAIL-04l | Same | Show reads title reviews. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`renderCommentsSection`) |
| DETAIL-04m | Different | The second button is labelled with one episode (S1E2), normally your next one. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`renderCommentsSection`), `js/ui/screens/detail/metaDetailsScreenMethods-26-on-key-down.js` (`onKeyDown`) |
| DETAIL-04n, DETAIL-04o, DETAIL-04p, DETAIL-04q | Missing | No Change Episode picker, so you cannot read reviews for a different episode. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`renderCommentsSection`), `js/ui/screens/detail/metaDetailsScreenMethods-26-on-key-down.js` (`onKeyDown`) |
| DETAIL-04r, DETAIL-04j, DETAIL-04k, DETAIL-04s | Same | Retry, review cards, full review and spoiler reveal. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`renderCommentsSection`) |
| DETAIL-04t, DETAIL-04u | Different | Left is always previous and Right next, also in right-to-left languages. | `js/ui/screens/detail/metaDetailsScreenMethods-16-render-comments-section.js` (`moveCommentOverlay`) |

### DETAIL-05 Person and credited entity browse

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-05a, DETAIL-05b, DETAIL-05c, DETAIL-05d, DETAIL-05e | Same | Biography, All / Movies / Series and filmography posters. | `js/ui/screens/cast/castDetailScreenMethods-01-get-route-state-key.js` |
| DETAIL-05f | Same | Company and network pages open titles from their rows. | `js/ui/screens/tmdb/tmdbEntityBrowseScreenMethods-01-get-route-state-key.js` (`renderRail`) |
| DETAIL-05g | Same | Retry on a failed load. | `js/ui/screens/cast/castDetailScreenMethods-01-get-route-state-key.js` (`renderError`) |

### DETAIL-06 Sources, provider filters and stream cards

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-06a, DETAIL-06l | Same | Title or logo, episode code and name, and the Resume from line. | `js/ui/screens/stream/streamScreenMethods-09-render.js` (`render`) |
| DETAIL-06m, DETAIL-06b, DETAIL-06c, DETAIL-06d, DETAIL-06e | Same | Refresh, All, provider filters, provider headings and stream cards. | `js/ui/screens/stream/streamScreenMethods-08-build-web-os-native-player-launch-parameters.js` (`buildSourceChipMarkup`), `js/ui/screens/stream/streamScreenMethods-09-render.js` (`render`) |
| DETAIL-06f, DETAIL-06g | Same | Size chip and rule-based badges. | `js/ui/screens/stream/streamScreenHelpers-03-render-image-badge-chip.js` |
| DETAIL-06h, DETAIL-06n | Same | Retry after an error; Party's source and Shared by for watch parties. | `js/ui/screens/stream/streamScreenMethods-09-render.js` (`render`) |
| DETAIL-06i | Missing | No download mode in the source list. | — |
| DETAIL-06j, DETAIL-06k | Missing | No Internal or External choice. For the LG-only Native Player hand-off, code exists but nothing opens it. | `js/ui/screens/stream/streamScreenMethods-08-build-web-os-native-player-launch-parameters.js` (`openStreamInNativePlayer`) |
| DETAIL-06o, DETAIL-06p | Same | P2P Streaming consent with the same text, Cancel and Enable P2P. | `js/ui/screens/stream/streamScreenMethods-10-play-stream.js` (`openP2pConsentDialog`) |

### DETAIL-07 Autoplay, quality and source kinds

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-07a, DETAIL-07b, DETAIL-07c | Same | Manual (default), Auto-play first source and Auto-play regex match. | `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js`, `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| DETAIL-07d | Missing | No Best quality choice. | `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js` |
| DETAIL-07e, DETAIL-07f, DETAIL-07g, DETAIL-07l, DETAIL-07m | Same | Source scope and the allowed add-on and plugin pickers. Plugin choices are hidden on TVs that cannot run plugins. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| DETAIL-07n | Same | Stream Selection Timeout with the same choices, 3 seconds by default. | `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js`, `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| DETAIL-07o, DETAIL-07o1, DETAIL-07o2, DETAIL-07o3, DETAIL-07o4, DETAIL-07o5, DETAIL-07o6, DETAIL-07o7, DETAIL-07o8, DETAIL-07o9, DETAIL-07o10, DETAIL-07o11, DETAIL-07o12, DETAIL-07o13, DETAIL-07o14, DETAIL-07o15, DETAIL-07o16, DETAIL-07o17 | Same | Regex Pattern editor with the same presets and patterns, Save, None and Cancel. An invalid pattern is refused. | `js/ui/screens/settings/settingsScreenPlaybackActions-01.js` |
| DETAIL-07p, DETAIL-07q | Missing | No Sort sources setting. The list is in the order sources send it. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| DETAIL-07r, DETAIL-07s, DETAIL-07t | Same | Fallback off by default; 3 more sources (1 to 10) and 15 seconds (5 to 45). | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`), `js/core/player/sourceFallback.js` |
| DETAIL-07u, DETAIL-07v, DETAIL-07w | Same | Preload and Reuse Last Link off by default; cache lasts 24 hours by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| DETAIL-07w1, DETAIL-07w2, DETAIL-07w3, DETAIL-07w4, DETAIL-07w5, DETAIL-07w6, DETAIL-07w7, DETAIL-07w8, DETAIL-07w9 | Different | Same nine durations, labelled short (1h, 2h, 1d, 7d). | `js/ui/screens/settings/settingsScreenHelpers-02-available-languages.js` (`formatReuseCacheDuration`) |
| DETAIL-07x, DETAIL-07y | Same | Prefer Binge Group on and Reuse Binge Group off by default. | `js/ui/screens/settings/settingsScreenPlaybackMarkup-01-general.js` (`renderPlaybackGroups`) |
| DETAIL-07h, DETAIL-07j, DETAIL-07k | Same | Direct links, debrid and Usenet are resolved on the TV. | `js/core/debrid/directDebridResolver.js`, `js/core/usenet/usenetResolver.js` |
| DETAIL-07i | Different | P2P works on LG and on Samsung TVs that can run it; some Samsung TVs show the switch greyed out. | `js/core/p2p/tizenStreamingServerResolverMethods-01-can-resolve-stream.js` (`supportsP2p`), `js/ui/screens/settings/settingsScreenPlaybackMarkup-05-p2p.js` |

### DETAIL-08 Downloads root, queue and show page

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-08a, DETAIL-08b, DETAIL-08o, DETAIL-08p, DETAIL-08q, DETAIL-08r, DETAIL-08s, DETAIL-08c, DETAIL-08d, DETAIL-08e, DETAIL-08f, DETAIL-08g, DETAIL-08h, DETAIL-08i, DETAIL-08j, DETAIL-08k, DETAIL-08l, DETAIL-08m, DETAIL-08n | Missing | There is no Downloads page, menu entry or queue. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`ROOT_SIDEBAR_ITEMS`) |

### DETAIL-09 Download confirmation, options, remove and move

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| DETAIL-09a, DETAIL-09b, DETAIL-09c, DETAIL-09d, DETAIL-09e, DETAIL-09f, DETAIL-09g, DETAIL-09h, DETAIL-09i, DETAIL-09j, DETAIL-09k | Missing | No downloads to confirm, play, move or remove. | — |
| DETAIL-09q | Not applicable | This is Android's own folder picker. | — |
| DETAIL-09r, DETAIL-09s, DETAIL-09t, DETAIL-09l, DETAIL-09m, DETAIL-09n, DETAIL-09o, DETAIL-09p | Missing | No download storage choices, moving or removal. | — |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-DETAIL-01 | Samsung and LG only | A globe button switches the title between Show in original language and Show in display language (not on the Android TV page). | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderHeroSection`) |
| L-DETAIL-02 | Samsung and LG only | A Resume available line under the buttons shows percent watched, episode and time left. | `js/ui/screens/detail/metaDetailsScreenMethods-07-merge-stream-items.js` (`renderResumeIndicator`) |

## Still to check

- DETAIL-01v: whether Simkl suggestions can appear on any TV path.
- DETAIL-06: hold OK and Left/Right behaviour in the source list on real Samsung and LG remotes.
- DETAIL-07h to DETAIL-07k: which debrid, Usenet and P2P paths work on each TV model.
