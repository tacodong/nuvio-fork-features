# Movie and episode player

**From source only throughout.** This player uses ordinary dp/sp, not `MuiScale`. The reference 1080p box is 960 dp wide; no movie/episode player capture was found in the 1.2.0 capture index. The similarly named play-bar capture is Live TV. Live TV pages can use `MuiScale` (`MuiLiveTv.kt:478–490`); do not borrow those dimensions here.

## Controls

Default: full-screen video. The controls are an overlay, not a permanent bar. Colours below use the default White palette: `Secondary` #F5F5F5, `OnSecondary` #111111, `FocusRing` #FFFFFF, `FocusBackground` #303030, `BackgroundElevated` #1A1A1A and `BackgroundCard` #222222. These values change with Appearance; literal white/black in the controls do not (`Theme.kt:44–57`; `ThemeColors.kt:8–26,84–92`; `PrimitiveTokens.kt:8–24`).

| Region | Size and appearance, top to bottom |
|---|---|
| Gradients | Top 150 dp, black #000000 at 70% to clear; bottom 200 dp, clear to black at 80% (`PlayerScreen.kt:3065–3100`). |
| Clock | Top end, 28 dp from edge, 24 dp down. Current time 13 sp semibold, 96% white; `Ends at …` 10 sp, 78% white. End time uses remaining media time divided by speed; unknown duration gives `--:--` for the end estimate (`PlayerScreen.kt:1590–1615,3957–4004`; `strings.xml:2026–2029`). |
| Title block | Bottom column inset 32 dp sides, 24 dp vertically. Movie title or series name, 24 sp semibold white; below, `S1 E2 • [episode title]` when available, 16 sp medium, 90% white. Both ellipsize on one line. Optional badges/year follow; year 14 sp, 68% white. Hide this block while an active skip interval exists (`PlayerScreen.kt:3105–3187`; `Type.kt:94–113,129–134`; `SpacingTokens.kt:60–69`). |
| Timeline | 12 dp after title block; full width within the inset, always left to right. Optional chapter name above. Bar 8 dp high, 12 dp focused, 3 dp radius. White track at 30% idle/45% focused; buffered portion uses Secondary, played portion uses accent brush; chapter marks 2 dp black at 60% (`PlayerScreen.kt:3187–3223,3833–3878`). |
| Actions and time | 16 dp below bar. Left-to-right row, 4 dp gaps, circular 48 dp controls with 28 dp icons. Transparent idle; focused white circle with black icon. Elapsed / duration at right, 14 sp regular at 90% white (`PlayerScreen.kt:3221–3236,3446–3448,3550–3561,3620–3680`; `SpacingTokens.kt:60–69`). |

| Main button order (English accessibility labels) | Show condition |
|---|---|
| Play / Pause | Always; Pause while playing or buffering with play intent (`PlayerScreen.kt:3245–3257`). |
| Next Episode | Aired next episode; not while its card is searching or counting down (`PlayerScreen.kt:3240–3243,3258–3267`). |
| Subtitles | Embedded or addon tracks exist; hold OK toggles subtitles (`PlayerScreen.kt:3238,3268–3279`). |
| Audio tracks | Audio tracks exist (`PlayerScreen.kt:3239,3280–3290`). |
| Chapters | Chapters exist (`PlayerScreen.kt:3293–3302`). |
| Sources | Always (`PlayerScreen.kt:3304–3312`). |
| Disc titles | More than one disc title and not using `MVP_PLAYER` (`PlayerScreen.kt:3314–3324`). |
| Episodes | Current season and episode known (`PlayerScreen.kt:3237,3326–3336`). |
| Watch party | Callback available; active party icon uses Secondary when unfocused (`PlayerScreen.kt:3338–3347`; `strings_party.xml:2`). |
| More actions / Close more actions | Always, last. When expanded, items insert **before** the close arrow: Playback speed → Aspect ratio → Switch player engine → Open in external player (callback available) → Stream info → Report Issue (reporting enabled) (`PlayerScreen.kt:3350–3443`; `strings.xml:2031–2041,2744–2760,3675`). |

First focus is Play/Pause on a normal reveal; panel and More return can restore focus. Focus/activity refreshes the hide timer. Hide after 3 seconds when playing and no blocking menu or panel is open; this timer does not hide paused controls. Clock is on by default, and hidden during loading, pause, errors, More and the listed other overlays. Reporting is off by default (`PlayerScreen.kt:1590–1604,1629–1660,3658–3660`; `PlayerRuntimeControllerPlaybackEvents.kt:1646–1662`; `PlayerSettingsDataStore.kt:1147–1151`).

**What is easy to get wrong:** The main icons do not have persistent text captions. More is an expansion within the row, not a replacement menu.

**Check your page:** Reveal on a movie; verify first focus; compare an episode title; open More and check order; watch controls hide during play but not by this timer when paused; disable the clock and reveal controls again.

## Remote keys

| Key | Controls hidden | Controls shown |
|---|---|---|
| OK | Toggle playback on bare video; a focused skip/card action takes precedence. | Activate focus; on timeline, toggle playback once, ignoring held repeats (`PlayerScreen.kt:979–987,3213–3216,3751–3777`). |
| Left / Right | Preview seek on press and commit on release; if skip and autoplay coexist, let focus move between them. | Move along buttons; scrub on timeline (`PlayerScreen.kt:947–957,989–1006,3751–3823`). |
| Up / Down | Show controls. | Up from buttons to timeline; Down from timeline to Play/Pause. Down from a button hides controls. Up from timeline goes to an available skip/card target or hides controls (`PlayerScreen.kt:1008–1041,3211–3215,3637–3653,3782–3804`). |
| Play/Pause; separate Play, Pause, Stop | Toggle; resume, pause or exit respectively. | Same outside modals. Fast-forward/Rewind seek directly; Next/Previous and Channel Up/Down skip chapters when present (`PlayerScreen.kt:1042–1092`). |
| Back | Dismiss eligible skip/card before exit. | Close active overlay first; otherwise hide controls. Episode streams go back to episode list, Sources without a current stream exits, end prompt goes to details, Still Watching exits (`PlayerScreen.kt:388–454`). |

**What is easy to get wrong:** The panel owns directional keys while open; do not pass them to the underlying seek bar (`PlayerScreen.kt:934–945`).

**Check your page:** Press OK on bare video; reveal with Up; move Up and Down between buttons and bar; hold OK on the bar; Back out of a panel, then hide controls, then exit.

## Seeking

| Detail | Size or timing |
|---|---|
| Left / Right | 10 s per event initially; 20 s at repeat 3, 30 s at 8, 60 s at 15 (`PlayerScrubRates.kt:11–31`). |
| Bare-video preview | Bottom strip inset 32 dp horizontally and 24 dp vertically; same bar and optional chapter title, 12 dp gap to right-aligned elapsed / duration (`PlayerScreen.kt:3883–3933`; `SpacingTokens.kt:60–68`). |
| Optional picture | 192 × 108 dp, 7 dp radius, 14 dp above bar, 18 dp time row; lingers 1.5 s. Seek thumbnails are off by default in separate settings (`SeekThumbPreview.kt:60–111`; `SeekThumbSettings.kt:22,49`; `PlayerScreen.kt:3517–3545`). |

Preview updates the displayed target, clamped to zero and known duration. Left/Right release commits once to closest sync point; it is not a debounce timer. Dedicated Fast-forward/Rewind use the same repeat ladder but seek directly (`PlayerRuntimeControllerPlaybackEvents.kt:1892–1926`; `PlayerScreen.kt:947–953,1072–1092,3751–3757`).

**What is easy to get wrong:** A preview time is not yet the decoder position, and a picture is not promised for every stream.

**Check your page:** Tap Left; hold Right; watch the pending time; release once; repeat with timeline focus; enable pictures and try a compatible source.

## Loading

| Region | Size and appearance |
|---|---|
| Backdrop | Full-screen black with available backdrop behind central content (`LoadingOverlay.kt:116–140`). |
| Identity | Center logo up to 320 × 180 dp or title if missing/failed. Logo pulses when indeterminate; known progress clips a bright logo over a 25%-opacity copy (`LoadingOverlay.kt:66–88,145–215`). |
| Activity and status | 180 dp animation area only when neither logo nor title is available; message below, offset 120 dp with identity or 86 dp without. White at 72%; 240 × 4 dp progress bar only without a logo, 20% white track/85% fill (`LoadingOverlay.kt:220–286`; `SpacingTokens.kt:62`). |
| Rebuffer | Separate centered indicator after startup; torrent stats may add a 200 × 3 dp bar (`PlayerScreen.kt:4993–5035`). |

Loading overlay and status are both on by default. Status is dynamic: `Preparing stream…`, `Detecting stream format…`, `Fetching subtitles…`, `Building player…`, `Starting stream…`, `Buffering…` and more specific progress or recovery messages. Next episode source search suppresses determinate progress. Torrent status can appear even when regular status is off; terminal errors replace loading (`PlayerSettingsDataStore.kt:1147–1148`; `PlayerScreen.kt:1355–1369,1454–1478`; `strings.xml:1986–1997`).

**What is easy to get wrong:** Do not draw both a filled logo and the horizontal startup meter for the same progress.

**Check your page:** Start with artwork; try without a logo; try without any artwork; compare indeterminate and known progress; disable status; check ordinary rebuffering does not recreate the whole startup page.

## Pause screen

| Region | Size and appearance |
|---|---|
| Scaffold | 34% black tint plus a start-to-end gradient (88% black to clear) and top gradient (60%, 40%, 20%, clear). 250 ms in/200 ms out (`PlayerOverlayScaffold.kt:39–47,105–126`). |
| Text block and clock | Bottom-aligned with content inset 56 dp sides, 40 dp top, 120 dp bottom. Clock at top end, 34 sp. Logo if available, 96 dp tall; otherwise title (`PauseOverlay.kt:78–119,124–144,150–217`; `SpacingTokens.kt:69`). |
| Cast | `Cast` below metadata/synopsis if available. Chips 14 dp apart, inset 18 × 10 dp. Cast detail: 160 × 240 dp photo and `Back to details` (`PauseOverlay.kt:241–299,307–375`; `strings.xml:2171–2174`). |

After first frame, a manual pause schedules it for 5 seconds later. It replaces controls if still paused, with no error or conflicting panel. `You're watching` precedes the identity and available episode, year/type and synopsis. Clock and pause overlay default on. OK or Play/Pause resumes in one press when handled by the pause surface; an actionable cast chip handles its own OK. Back dismisses the pause overlay, not the player (`PlayerRuntimeController.kt:746`; `PlayerRuntimeControllerPlaybackEvents.kt:1753–1771`; `PlayerSettingsDataStore.kt:1150–1151`; `PlayerScreen.kt:412–413,960–977`; `PauseOverlay.kt:150–299`).

**What is easy to get wrong:** The pause overlay darkens the paused picture with the shared scaffold. Do not treat the five-second pause delay as the playing controls timeout.

**Check your page:** Pause after first frame; wait five seconds; check title fallback; open a cast chip and return; dismiss with Back without exiting; reopen and resume with Play/Pause.

## Skip button

| Region | Size and appearance |
|---|---|
| Placement | Bottom **start**, 32 dp inset. 30 dp from bottom normally, 122 dp with controls (`PlayerScreen.kt:1492–1496,1540–1546`). |
| Card | 18 dp horizontal/12 dp vertical padding, 20 dp icon, 8 dp icon gap, 14 sp label, theme medium radius. White text on dark translucent idle; Secondary/OnSecondary focused. 4 dp timeout track (`SkipIntroButton.kt:215–260`; `SpacingTokens.kt:62–65`). |

`Skip Intro`, `Skip Ending`, `Skip to Post-Credits`, `Skip Credits`, `Skip Recap` or `Skip` depend on segment/target. OK seeks to the segment target. Back can dismiss; when controls are hidden the card auto-hides after ten seconds. Opening controls pauses its countdown and can reveal an auto-hidden button, but does not restart its timer. Skip enabled by default; auto-skip types default empty. Next card has initial focus when both coexist; subtitle menu keeps its own focus (`SkipIntroButton.kt:99–138,269–275`; `SkipIntroVisibilityRules.kt:5`; `PlayerScreen.kt:438–450,1498–1538`; `PlayerSettingsDataStore.kt:1152–1157`; `strings.xml:823–824,2204–2207`).

**What is easy to get wrong:** Skip ending and skip to a post-credits scene are different targets; the button is at start, not end.

**Check your page:** Enter an intro; wait for auto-hide; reveal controls again; skip a recap with OK; try Back on a segment; try an ending with post-credits.

## Next episode and post-play

| Surface | Layout |
|---|---|
| Next Episode card | Bottom end, 26 dp from edge and 30/122 dp from bottom (controls hidden/shown). Width 420 dp, radius 14 dp, #191919 at 89% opacity; 112 × 64 dp image, 9 dp radius. Kicker 11 sp, episode 14 sp, action 12 sp. Focus ring, no growth (`PlayerScreen.kt:1548–1563`; `PostPlayOverlay.kt:112–140,174–246,394–413`). |
| End confirmation | Center on 90% black; 78% screen-width column, 32 dp side padding, 16 dp gaps. `Continue watching?`, `Do you want to play the next episode?`, `Next Episode`, episode, then `Yes` and `No, return to details` (`NextEpisodeEndPromptOverlay.kt:55–129`; `strings.xml:2181–2184`). |
| Recommendation | Artwork/gradients behind summary at bottom start, 52% width. Logo 92 dp high, 60 dp while trailer plays. Current video shrinks to the top end, 32% width, 32 dp inset, 12 dp radius and 1 dp white border at 20% (`PostPlayRecommendationOverlay.kt:144–154,283–321`; `PlayerScreen.kt:1115–1133,1182–1188`). |

- Card: `Next Episode`, episode code/title, then `Finding source…` or `Playing via [source] in [n]s` where applicable; `Play` or `Unaired`. At ordinary reveal it takes focus with controls hidden. Defaults: 99% threshold (minutes alternative 2), next autoplay off, countdown setting 10 s, preload off, fallback and prefer binge group on; outro and post-credits markers can alter timing (`PostPlayOverlay.kt:131–140,174–246`; `PlayerSettingsDataStore.kt:399–414,1199–1228,1229–1245`; `PlayerNextEpisodeRules.kt:39–129`; `strings.xml:2177–2195`).
- End confirmation: natural end, eligible aired next episode, no error, next autoplay off, and source autoplay non-manual or prefer binge group on. First focus Yes. No or Back returns to details (`PlayerScreen.kt:319–339,395–396`; `NextEpisodeEndPromptOverlay.kt:55–58,114–129`).
- Recommendations default on; movie threshold 96% (80–100%); credits and post-credit scenes can change the trigger. Episode timing is separate and follows the episode threshold rules. `Because you watched …` or `Recommended for you`; `Play` or details, conditional `Trailer`/`Trailer in …`/`Trailer playing`, previous/next recommendation. Back can restore unfinished video; otherwise exits (`PlayerSettingsDataStore.kt:482–487,1193–1198`; `PostPlayRecommendationTiming.kt:37–129`; `PostPlayRecommendationOverlay.kt:318–429,510–512,704–709`; `PlayerScreen.kt:390–396`; `strings.xml:2185–2193`).

**What is easy to get wrong:** Next card, end-confirmation dialog and recommendation takeover are three surfaces with separate triggers.

**Check your page:** Approach the end of an episode with autoplay off; try Yes and Back; enable autoplay and watch source/countdown states; check a movie near credits; enter and leave the video window; try a trailer recommendation.

## Still watching

| Region | Layout |
|---|---|
| Card | Same bottom-end 420 dp card and 112 × 64 dp thumbnail. Kicker 11 sp, next episode line 14 sp; action labels 12 sp, 6 dp gap (`PostPlayOverlay.kt:112–129,253–330,362–386,410–413`). |

Default off, threshold 3 (range 2–6). Requires next autoplay on, an aired next episode and enough consecutive autoplays. Pauses playback, hides controls and shows `Are you still watching?`, next episode, `Stopping in [n]`, `Play` then `Exit`. Play starts focused, resets count and starts the next episode; Exit, Back or a 60-second timeout exits (`PlayerRuntimeControllerStillWatching.kt:8–49,60–75`; `PlayerScreen.kt:449–450`; `PostPlayOverlay.kt:253–330`; `PlayerSettingsDataStore.kt:482–484,1222–1228`; `strings.xml:2196–2199`).

**What is easy to get wrong:** Play continues to the next episode; it does not merely unpause the old one.

**Check your page:** Confirm off on fresh settings; enable with autoplay; wait through threshold; verify Play focus; try Back; let the timer reach zero.

## Audio

| Region | Layout |
|---|---|
| Audio | 724 dp wide; 444 dp track rail and 268 dp control rail, 12 dp gap. Track rows 6 dp apart, 12 × 8 dp inset. Selected uses Secondary/OnSecondary; focus ring is separate (`AudioSelectionOverlay.kt:176–216,272–273,301–358`). |

Focus starts on tracks when available, otherwise controls. Left/right move between rails. Track selection and controls are separate: `Audio Delay`, `Amplification (PCM)`, `Downmix: Center Mix Level`, `Night Mode`, with availability and help text depending on the active route. Night levels Off, Light, Medium, Strong. Remember per-device delay defaults on; persist amplification off (`AudioSelectionOverlay.kt:126–167,486–565,602–710,885–888`; `PlayerSettingsDataStore.kt:1140–1146`; `strings.xml:2101–2119`).

**What is easy to get wrong:** A selected track is not necessarily focused; do not offer effective PCM gain on an incompatible route.

**Check your page:** Open on a multitrack source; identify the current track; switch it; move right to delay; compare PCM and passthrough options; Back to controls.

## Subtitles

| Region | Layout |
|---|---|
| Subtitles | Bottom-aligned scaffold content, inset 52 dp sides, 36 dp top, 76 dp bottom; white 24 sp semibold heading. Rails `Languages`, `Subtitles`, `Subtitle Style`: 200, 300, 280 dp wide, 14 dp gaps (`SubtitleSelectionOverlay.kt:423–428,500–508,708–712,790–808,877–884`; `Type.kt:94–102`; `strings.xml:2126,2135,2150`). |

Start on the current option with its language selected when possible; otherwise enter the language rail. Right enters options and can reveal style; left returns to the prior option/language. `Off` disables subtitles. `None` and `No subtitles found` are distinct states. Embedded and addon options depend on content; subtitle timing/sync is a nested surface, Back closes it before closing Subtitles. Hold OK on the main Subtitles icon toggles tracks on/off without opening this page (`SubtitleSelectionOverlay.kt:413–451,708–810`; `PlayerScreen.kt:399–402,3268–3279`; `strings.xml:2126–2149`).

**What is easy to get wrong:** Do not give focus to the underlying skip button while choosing subtitles.

**Check your page:** Enter without a current track; choose a language; choose an option and reopen; move right to style and then left; select Off; open sync and Back out in two steps.

## Subtitle style

| Layout | Geometry |
|---|---|
| Style rail | 280 dp inside Subtitles, with Delay as well as style. Incompatible libass styling dims affected items to 35% and removes their focus (`SubtitleSelectionOverlay.kt:847–924`). |
| Separate style surface | Top panel 760 × 330 dp, 20 dp bottom corners; 16 dp side, 22 dp top, 10 dp bottom inset. Cards 220 × 102 dp, 14 dp corners; 30 dp colour swatches (`SubtitleStyleSidePanel.kt:67–113,373–375,477–505`; `SpacingTokens.kt:65`). |

Separate panel order by columns: `Font Size`, `Bold` and applicable `Weight`; `Text Color`/`Text Opacity` or HDR equivalents and `Brightness (HDR)`, then `Outline`; `Bottom Offset`, `Defaults` with `Reset`. `Customize ASS/SSA styling` only where supported. OK changes a value/toggle; focus starts at the first item in the separate panel. Defaults: size 100, offset 5, bold off, white #FFFFFF text, transparent background, black #000000 outline on (width 2), HDR override off (`SubtitleStyleSidePanel.kt:93–113,125–355`; `PlayerSettingsDataStore.kt:222,1298–1318`; `strings.xml:2150–2167`).

**What is easy to get wrong:** Offset 5 is a stored setting, not a 5 dp padding spec. HDR and ASS controls are conditional.

**Check your page:** Change size; toggle bold and outline; move offset; reset; try an HDR stream; verify unsupported style controls cannot get focus.

## Playback speed

| Region | Layout |
|---|---|
| Playback Speed | Centered 300 dp dialog in BackgroundElevated; theme extra-large radius, 24 dp padding, 16 dp after heading, 8 dp row gaps (`PlayerScreen.kt:4646–4677`; `SpacingTokens.kt:60–69`). |

More → `Playback speed` opens `Playback Speed`. Options in order: 0.25×, 0.5×, 0.75×, 1×, 1.25×, 1.5×, 1.75×, 2×. Runtime starts at 1×. Focus starts at closest current speed, not always first; OK selects, Back dismisses (`PlayerUiState.kt:89,478`; `PlayerScreen.kt:2269–2272,3366–3375,4632–4677`; `strings.xml:2047,2755`).

**What is easy to get wrong:** Speed is not stream bitrate; the estimated end clock changes with speed.

**Check your page:** Open from More; verify 1× focus on fresh playback; choose 1.5×; check estimated end; reopen on the current value; Back without changing speed.

## Sources panel

| Region | Layout |
|---|---|
| Sources | Full-height end panel, 520 dp wide; 16 dp start-edge corners; 24 dp padding. Header with `Close`; optional episode context, addon filters, then a scrolling list with 8 dp card gaps (`StreamSourcesSidePanel.kt:275–340,345–429`; `SpacingTokens.kt:63–68`). |

Opening can focus a requested stream; fallback is the All filter if there are addon chips, otherwise Close. OK on a chip filters; on a stream it switches playback. Distinguish loading from empty `No streams found`. Back closes if there is a current stream, otherwise exits (`StreamSourcesSidePanel.kt:169–181,233–235,345–429`; `PlayerScreen.kt:424–429`; `strings.xml:2078–2082`).

**What is easy to get wrong:** A pending request is not an empty result, and changing the filter must not itself switch video.

**Check your page:** Open on a multi-addon item; check initial focus; filter; choose a different source; try an empty result; Back out while a source is playing.

## Episodes panel

| Region | Layout |
|---|---|
| Episodes / Streams | Full-height end panel, 520 dp wide, 16 dp start corners, 24 dp padding. Season chips 12 dp apart; cards 12 dp apart, 130 × 90 dp image and 14 dp gap to text (`EpisodesSidePanel.kt:129–152,612–642,724–765,876–895`; `SpacingTokens.kt:64–67`). |

`Episodes`, `Close`; season tabs `Specials` (zero) or `Season [n]`, then episode list with current marker. Enter on the current season/list when available. Picking an episode can show nested `Streams`, `Back`, filters and source cards; Back returns to the episodes list before closing the panel. Distinguish loading from `No episodes available` and `No streams found`. Unwatched artwork may be blurred (`EpisodesSidePanel.kt:105–152,321–429,558–642,765,784–806,929–937`; `PlayerScreen.kt:432–437`; `strings.xml:2084–2093`).

**What is easy to get wrong:** Back from an episode’s streams should not drop the season/episode context.

**Check your page:** Open on a later season; move to another tab; try Specials; pick an episode; Back from Streams; try an item with no episodes.

## Chapters panel

| Region | Layout |
|---|---|
| Chapters | Full-height end panel, 520 dp wide, 16 dp start corners, 24 dp padding, 8 dp row spacing. Cards use BackgroundCard/FocusBackground; inset 14 × 12 dp; current row has a 4 dp progress line, 2 dp radius (`ChaptersSidePanel.kt:75–105,143–212`; `SpacingTokens.kt:63–67`). |

`Chapters (n)`, `Close`, then title and start time per chapter; fallback `Chapter [n]`; current shows `[time] left` where calculable. Initial focus/scroll are based on the chapter at opening; the current marker continues to update. OK seeks to the chapter start; Back closes. Exo chapter reading defaults off, chapter title above bar defaults on when chapters exist (`ChaptersSidePanel.kt:60–71,108–128,155–212`; `PlayerRuntimeControllerPlaybackEvents.kt:1958–1966`; `PlayerSettingsDataStore.kt:1168–1169`; `strings.xml:2751–2754`).

**What is easy to get wrong:** Initial focus and live current marker are not the same state.

**Check your page:** Start a chaptered source; check title and marks; open mid-chapter; watch time-left update; choose a different chapter; Back closes the panel.

## Errors

| Region | Layout |
|---|---|
| Error | Center stack on 90% black; 16 dp spacing. White 24 sp semibold heading; 70%-white body (16 sp), centered with 32 dp horizontal padding. Red #FF8A80 for report failure; Secondary for report success (`PlayerScreen.kt:4433–4499`; `Type.kt:94–113`; `SpacingTokens.kt:65–67`). |

`Playback Error`, supplied failure text, then conditional actions in order: `Play anyway without audio`, `Switch to MPV Player`, `Report Issue`, `Go Back`. First focus prefers audio-less playback, then switch engine, then Go Back. Reporting disabled by default; when available shows `Sending...`, `Report Sent` and corresponding details/failure. Back exits the error instead of hiding the controls (`PlayerScreen.kt:397–398,1464–1478,4404–4430,4475–4561`; `PlayerSettingsDataStore.kt:1149`; `strings.xml:2031–2041`).

**What is easy to get wrong:** A terminal error is not an endless buffering state. Do not focus a conditional action that is absent.

**Check your page:** Fail a source; verify focus with only Go Back; try an audio-init failure; check the engine fallback action if offered; enable reporting and check feedback; Back exits.
