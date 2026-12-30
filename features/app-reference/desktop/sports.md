# Sports — Desktop

Compare with [Android TV Sports](../android-tv/sports.md), whose `SPORT-` IDs also name the parts here. Desktop source: `3f7e7117d`, with the Modern Sports renderers installed. Code paths beginning `D/` mean `composeApp/src/desktopMain/kotlin/com/nuvio/app/features/livetv/`; `C/` means the same path in `commonMain`. English copy uses `composeResources/values/` and Desktop overrides in `composeApp/src/desktopMain/desktop-string-overrides.txt`. Private audit captures were checked for hub and game drawer layout only; no captured profile, channel or programme values are reproduced. This is not a new Windows or Linux screen test.

Desktop keeps the [Modern colours and layout](../../modern-interface/spec.md#desktop-what-matches-and-what-differs) but uses mouse and keyboard. Design scale is 1200 dp by default, fit against 16:9, then interface sizing, clamped .5–1.1; nested `MuiScale` inherits the outer scale. `MuiFocusBox` gives mouse click and context (secondary click for `onLong`) and key activation. Wheel converts to horizontal scroll only on a marked horizontal region; the surrounding vertical list has a Desktop scrollbar. `MuiInput` tracks mouse vs key mode; focus may move on hover without activation in controls that opt in. Esc/Back dismisses the active panel; no Desktop-specific digit or channel-up command is installed by these Sports pages. (`D/mui/MuiKit.kt::MuiScale`, `MuiFocusBox`, `MuiTopRound`; `D/mui/MuiInput.kt`; platform Back handlers.)

### SPORT-01 Sports hub and toolbar

**Screenshot.** `desktop-sports-hub.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-01 | Different | Side rail Sports item opens hub; a Sports route that has no side rail gets a left arrow **Close**. Game is overlaid, not a separate window. Initial My Sports if follows, otherwise All Events. No first-visit/style modal from this hub. Return focus by row + event ID after game dismisses; keyboard requests page opener if no card saved. App-local focus, not TV side-menu Back. | `D/mui/MuiSports.kt::MuiSportsScreen`; `C/ui/sports/SportsScreen.kt::SportsScreen`; `D/ui/sports/SportsHubRenderer.desktop.kt` |
| SPORT-01A | Same | **My Sports** activates My Sports; right-click opens Top bar toggles. Fixed left 44 dp pill, star icon. | `D/mui/MuiSports.kt::MuiSportsScreen` |
| SPORT-01A2 | Different | **All Events** always in fixed left group; right-click opens Sports settings options (SPORT-35), not Hide shortcut. | same |
| SPORT-01A3 | Different | **League Networks** opens a right drawer without changing base view; pill active while drawer open. | same |
| SPORT-01B | Same | Scroll active sports ordered by saved order then catalogue. Click chooses sport and clears search; right-click sport opens reorder. Selected sports retain names. Strip has 9 dp gaps, 9/48 dp start/end, 6 dp vertical, 40/56 dp edge fades while more remains. | same |
| SPORT-01B2 | Different | **UFC** at end unless hidden; opens filtered Fighting schedule, not TV's landing. Right-click opens Top bar toggles. | same |
| SPORT-01C | Same | **Tables** selects table route; trophy selected when open. | same |
| SPORT-01C2 | Different | **Hide Scores** switches to **Show Scores** and stays selected while hiding; the value is device-local on Desktop. | `D/mui/MuiSports.kt::MuiSportsScreen`; `C/data/SportsHideScoresSync.kt` |
| SPORT-01C3 | Same | **Multiview** clears inline preview and opens multiview on macOS and Windows; no icon on Linux (no independent pane viewport support). | `D/mui/MuiSports.kt::MuiSportsScreen` |
| SPORT-01C4 | Different | **Follow** opens a drawer on Pick Your Teams. | same |
| SPORT-01C5 | Different | **Sports settings** click opens compact settings sheet. Right-click opens options menu. | same |
| SPORT-01D | Different | Clock updates every 15 seconds while active; repository problems (for example, **Couldn't reach the scores service ([reason]). Showing what was saved.**) appear as a separate line below toolbar, up to two lines, 14 sp, not the TV's status beside time. Left group 8 dp start/9 gaps; right 10 dp gaps, 18 dp before clock. Bar 50 dp high. Spacer after bar: My 19 dp, All/UFC 24 dp, rest 12 dp. Fixed pills/utilities don't scroll when narrow; exact clipping at extreme widths: **Check on screen**. | `D/mui/MuiSports.kt::MuiSportsScreen`; `MuiKit.kt` top-bar constants |

### SPORT-02 My Sports

**Screenshot.** [`desktop-sports-my-sports.jpg`](images/desktop-sports-my-sports.jpg)

![Desktop: sports my sports](images/desktop-sports-my-sports.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-02A | Same | Spotlight changes 450 ms after highlighted card once vertical scroll stops; fallback first prepared hero, then first row anchor. Click opens game or applies live autoplay. Context opens D-SPORT-01. Spotlight 160 dp high, shared gradient score/title and optional league/network line; end inset 8 dp. | `D/mui/MuiSports.kt::MyRows`; `MuiMySports.kt::MuiMySpotlight`, `SpotlightCard` |
| SPORT-02B | Same | Inline standings cut at right, 360 dp with 18 dp gap, up to five rows. Hidden scores remove table; mini-table does not open a second view. | `D/mui/MuiMySports.kt::MuiMySpotlight`, `SpotlightTable`, `spotlightWindow` |
| SPORT-02C | Different | 12 dp vertical section gaps. **Live and today** uses live games or entries before tomorrow from combined row. **Upcoming** takes distinct PRE at/after tomorrow, earliest first, maximum 24. Followed rows open at `startAt(now)` and keep prior games to left; latest previous POST pill keeps only abbreviations when hidden. Click a named league heading to open league. Mouse wheel, horizontal scrolling, hover-revealed Earlier games/Later games 30 dp arrows, keyboard left/right. | `D/mui/MuiSports.kt::MyRows`, `GameRow`, `EarlierGamesArrows`, `LastResultPill`; `C/sports/SportsRows.kt` |
| SPORT-02D | Different | **Pick Your Teams** visible if follows empty. No separate TV empty explanation or Follow more footer in this renderer. If first prepared page has not returned the body has no My Rows yet. A preview replaces spotlight only, not rows. | `D/mui/MuiSports.kt::MyRows`; `C/sports/SportsPagePreparation.kt::prepareSportsPages` |

### SPORT-03 All Events, sport and league schedules

**Screenshot.** [`desktop-sports-all-events.jpg`](images/desktop-sports-all-events.jpg), [`desktop-sports-sport.jpg`](images/desktop-sports-sport.jpg), [`desktop-sports-league.jpg`](images/desktop-sports-league.jpg)

![Desktop: sports all events](images/desktop-sports-all-events.jpg)

![Desktop: sports sport](images/desktop-sports-sport.jpg)

![Desktop: sports league](images/desktop-sports-league.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-03A | Same | ±7 dates initially Today, Today/Yesterday/Tomorrow then short local date; pills 40 dp, 9 dp gaps, 6 dp top/bottom and 4 dp below. Scrolls only over left column. | `D/mui/MuiSports.kt::DayPills`, `Sections` |
| SPORT-03B | Different | Live matches → This week → Upcoming events → Finished, nonempty only; 24 sp section heads and 10 dp before cards, 18 dp between sections. Ready empty **No games known for the days ahead.** (resource `livetv_sports_no_games_ahead`); can show **Next match day: [date]** without changing selection. Loading doesn't paint an empty state while preparing query. 350 dp right panel plus 16 dp gap whenever featured game exists; code has no narrow breakpoint removing it. | `D/mui/MuiSports.kt::sportsDayGroups`, `Sections`, `SportsColumn`; `SportsHubPanel.kt::NextMatchDayNote`; `C/sports/SportsPagePreparation.kt::buildSportsDayPage` |
| SPORT-03C | Different | Choose a sport to get a scrollable **All** pill and 104 dp wide rounded league bubbles with 49 dp disc, 13 sp label, gap 8 dp. Click filters schedule; right-click opens league menu. No separate football league shelf on this view. | `D/mui/MuiSports.kt::Sections`, `LeagueBubble` |
| SPORT-03D | Different | Selected league's heading with 33 dp disc, 24 sp title and 9 dp gap opens a separate league route, D-SPORT-04. | `D/mui/MuiSports.kt::LeagueHeader`; `C/ui/sports/SportsLeagueScreen.kt::SportsLeagueScreen`; `D/mui/MuiSportsPanel.kt::MuiSportsLeague` |

### SPORT-04 Match cards and design chooser

**Screenshot.** `desktop-sports-card-states.jpg`, [`desktop-sports-card-design.jpg`](images/desktop-sports-card-design.jpg)

![Desktop: sports card design](images/desktop-sports-card-design.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-04A | Same | 200 × 110 dp art, radius 15; top-left at 7% art height labels **PLAYING** then **LIVE**, then final score if both known/visible, else start label; dated midnight fight omits time. Playing/reminder styles exist in `MuiMatchCard`; hub `GameRow` currently does not pass playing or reminded flags. | `D/mui/MuiSports.kt::MuiMatchCard`, `GameRow`, `finishedCardScore`; `MuiLeagueBadge.kt` constants |
| SPORT-04B | Different | Artwork is drawn, not TV's poster-first shelf. Two crests except tennis; text or tournament gradient fallback. Style math sets crest dimensions and spacing; focus moves crests outward 3 dp if animations on without resizing whole card. | `D/mui/MuiSports.kt::MuiMatchCard`, `MovingCrests`; `MuiCardMath.kt::CardLook`; `MuiCardStyles.kt::MatchCardArt` |
| SPORT-04C | Same | Caption 16 sp bold 8 dp below art; 20 dp min metadata row 4 dp below, 6 dp gaps. Local date format `EEE d MMM` except today (always for midnight fight); channel name truncated, then `+N`. Strip country wrapper/prefix, trailing quality and suffix after ` \| `; keep original when trim empties it. | `D/mui/MuiSports.kt::MuiMatchCard`, `SportsCardDates.label`, `shortChannelName` |
| SPORT-04D | Different | Bell branch is conditional on `reminded`, but hub rows don't pass it. Use drawer action to see explicit reminder state. | `D/mui/MuiSports.kt::MuiMatchCard`, `GameRow`; `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |
| SPORT-04E | Different | Settings **Match card design** picker, not auto-onboarding. Common style preview screen and Modern card painter use different style mappings. Store `cardDesign` (fresh `split`); current Modern supported styles and retired mapping come from `CardLook`, not the sample caption alone. | `C/ui/sports/SportsStylePicker.kt::SportsStylePicker`; `C/ui/LiveTvSettingsPage.kt` sports group; `D/mui/MuiCardMath.kt::CardLook` |

### SPORT-05 Schedule side panel

**Screenshot.** `desktop-sports-event-side-panel.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-05A | Different | Right panel starts 66 dp below row top; click score band opens selected game. Choose highlighted card in current sections, else first card. No rendered empty panel when there is no featured game. | `D/mui/MuiSports.kt::Sections`; `MuiSportsPanel.kt::MuiSportsSidePanel`, `PanelScoreBand` |
| SPORT-05B | Different | Score band, mini standings if known and visible, **Watch on your channels** when matches on non-POST, then **View details**. 12 dp gaps, channel card radius 16/12 dp inset/6 gap; **View details** opens selected game. | `D/mui/MuiSportsPanel.kt::MuiSportsSidePanel`, `ChannelsCard`; `SportsHubPanel.kt::ChannelsList` |
| SPORT-05C | Different | Click a channel to play full screen after permission/handoff checks, or right-click for **Watch full screen**, **Play in Sports**, **View details**. Play in Sports is conditional on video-window support and eligibility and moves to My Sports, not previewing inside this column. | `D/mui/MuiSports.kt::MuiSportsScreen` channel menu, `playChannel`; D-SPORT-01 |

### SPORT-06 All leagues and league options

**Screenshot.** `desktop-sports-leagues.jpg`, `desktop-sports-league-options.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-06A | Different | Sports options → **Leagues** opens grouped directory. Click league navigates to D-SPORT-04; no special UFC detail opened by directory renderer. Scroll for long lists. | `D/mui/MuiSports.kt::MuiSportsScreen`, `MuiLeagues`; `MuiLeagueList.kt::MuiLeagueList` |
| SPORT-06B | Same | Football expandable **Show all competitions** / **Hide all competitions**, read country/sport groupings as on TV. | `D/mui/MuiLeagueList.kt::MuiLeagueList`; `MuiFootballMenu.kt` |
| SPORT-06C | Different | Right-click league → **Follow** toggles league pin and closes; **Edit League List** closes and opens that tab. No TV Move left/Move right choices in this menu; arrangement is in Following pane. Hint **Right-click for league options**. | `D/mui/MuiSports.kt::MuiSportsScreen`, `MuiTables`; `MuiFollowPage.kt::FollowingPane` |

### SPORT-07 Tables

**Screenshot.** [`desktop-sports-tables.jpg`](images/desktop-sports-tables.jpg)

![Desktop: sports tables](images/desktop-sports-tables.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-07A | Different | Left sport-grouped league list weight .8 and right table 1.2, gap 18 dp. Sport name 22 sp; selector radius 12, short inset 11 × 7, disc 32, gap 10, title 16 sp, right-click for league options. List active leagues, not just follows. Exclude guide-only leagues and any league with a no-table response in the last 12 hours. For TheSportsDB, require a non-event league. For other leagues, require an ESPN path other than `cricket/panel`; event leagues require a whitelisted racing championship, and non-event golf, tennis, fighting, wrestling, darts and snooker are excluded. Use the first listed league if no selection survives. Hide Scores replaces body with **Show scores** action. | `D/mui/MuiSports.kt::MuiTables`, `MuiSportsScreen` |
| SPORT-07B | Different | Right league pill and each standings row open its league route (not team sheet here). Header radius 12/10 × 8 inset, 17 sp group, 13 sp labels; row radius 8/10 × 6 inset, 32 dp rank, 15 sp name, 14 sp values. Width 53 dp for streak/games behind/win percent/point differential, 40 dp otherwise. Footer season/source. No table text **No table for this competition.** (`livetv_sports_no_table`); no explicit loading row in hub table branch. | `D/mui/MuiSportsPanel.kt::MuiStandingsTable`; `D/mui/MuiSports.kt::MuiTables` |

### SPORT-08 Team card

**Screenshot.** `desktop-sports-team.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-08A | Different | Team sheet opens from league page standings row or game crest. Full-height adaptive sheet; color band with 44 dp crest, full name, league and non-hidden record. **Follow** / **Following** toggles. OS Back or outside dismisses. | `C/ui/sports/SportsGameScreen.kt::TeamSheet`; `D/mui/MuiSportsPanel.kt::MuiSportsLeague`; `D/mui/MuiGamePage.kt::GameCrest` |
| SPORT-08B | Different | Up to 600 dp high game list, starts one before first non-POST or last three if all finished. Spinner until loaded; **No games known yet.** (`iptv_sports_no_games_known`) if none. Click closes and opens/applies autoplay to event. **Players** opens D-SPORT-05. | `C/ui/sports/SportsGameScreen.kt::TeamSheet`; `C/sports/SportsRepository.kt::teamGames` |
| SPORT-08C | Different | No dedicated **▶  Watch now** button. Click the live game row to use the same game-open/autoplay policy as other team games. | `C/ui/sports/SportsGameScreen.kt::TeamSheet` |
| SPORT-08D | Missing | No reminder action on the team sheet. Open the game to use **Remind me**. | same |
| SPORT-08E | Different | No **All their games** button; the scrollable schedule is in the team sheet. | same |
| SPORT-08F | Same | **Players** opens the roster. See D-SPORT-05 for the Desktop adaptive sheet. | same |
| SPORT-08G | Same | **[player]** opens athlete detail. | `C/ui/sports/SportsPlayersUi.kt::SportsRosterContent` |
| SPORT-08H | Different | **Back** arrow returns from roster or athlete detail; Esc closes the active child. | `C/ui/sports/SportsPlayersUi.kt::SportsPlayerPageHeader`; `C/ui/sports/SportsGameScreen.kt::TeamSheet` |

### SPORT-09 Pick Your Teams and Following

**Screenshot.** `desktop-sports-pick-teams.jpg`, `desktop-sports-following.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-09 | Different | Full-height right drawer over scrim, width `min(1050 dp, available width − 44 dp)`, 12 dp inner horizontal inset plus own page frame. Header 28 sp title, 16 sp hint, 44 dp tabs and Close, 9 dp gaps, 22 dp below. Esc/click outside or Close returns to hub. After 60 ms request focus on active rail row. | `D/mui/MuiSportsPanel.kt::SportsDrawer`; `MuiFollowPage.kt::MuiFollowPage` |
| SPORT-09A | Same | 250 dp rail, 26 dp gap, 54 dp rows with 4 dp gap; **Following** first and selected initially if follows, else first sport. Sport and league counts from saved follows, independent of focus. | `D/mui/MuiFollowPage.kt::MuiFollowPage`, `RailItem` |
| SPORT-09B | Same | Select league pill (44 dp high) from sport, shown even when team list pending; switch schedules team lookup. | `D/mui/MuiFollowPage.kt::TeamsPane`, `LeaguePill` |
| SPORT-09C | Same | **Follow every game** / **Following every game** toggles whole-league follow. | `D/mui/MuiFollowPage.kt::TeamsPane` |
| SPORT-09D | Same | Four equal columns; 64 dp team cards, radius 16, 12 dp inset and 40 dp crest. Click/Enter toggles. Receives asynchronous teams; **Loading teams…** then **No teams to pick here. Follow every game instead.** if empty. | `D/mui/MuiFollowPage.kt::TeamsPane`, `teamGrid`, `TeamCard` |
| SPORT-09E | Different | Followed teams/leagues/names and suggestions; **Click to unfollow** replaces TV OK hint. **Arrange My Sports** opens row order panel. Team search field within header route replaces right pane with matching picker results when nonblank, D-SPORT-02. | `D/mui/MuiFollowPage.kt::FollowingPane`, `MuiFollowPage`; `SportsPicker.kt::SportsPicker` |
| SPORT-09F | Different | Following pane name/exclusion actions open text prompt, not entire TV list for exclusions. Details SPORT-11. | `D/mui/MuiFollowPage.kt::FollowingPane`, `MuiFollowPage` |

### SPORT-10 Edit League List and order menu

**Screenshot.** `desktop-sports-edit-leagues.jpg`, `desktop-sports-league-order.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-10A | Same | In Follow drawer click **Edit League List**, then sport rail. **Turn all on** enables that sport's leagues. | `D/mui/MuiFollowPage.kt::LeagueListPane`, `MuiFollowPage` |
| SPORT-10A2 | Same | **Turn all off** hides leagues other than those inherited from follows. **[N] of [N] on** is status, not a control. | same |
| SPORT-10B | Same | Row 58 dp radius 14 and 14 dp inset, switch 44 × 24 dp; click row to toggle only if not protected by following. **Following** and **From your guide** are state hints. | `D/mui/MuiFollowPage.kt::LeagueSwitchRow`, `MuiSwitch` |
| SPORT-10C | Different | Right-click league opens **Order in Sports**; **Move up** swaps with previous, **Move down** with next (bounds). Close returns to list. Hint **Leagues that are on show up in Sports. Right-click a league to move it.** | `D/mui/MuiFollowPage.kt::LeagueListPane`; `D/mui/MuiMenu.kt::MuiReorderMenu` |

### SPORT-11 Guide names, excluded titles and Event Listings

**Screenshot.** `desktop-sports-guide-names.jpg`, `desktop-sports-excluded-titles.jpg`, `desktop-sports-listing-source.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-11A | Different | **Follow a name** opens text prompt from Following, also titled **Follow a name**. Hint: **A player, a driver or a show: live programmes mentioning it are found in your guide.** Save nonblank input to add a followed guide name. Remove from name card in Following. | `D/mui/MuiFollowPage.kt::MuiFollowPage`, `FollowingPane`, `WordCard`; `C/sports/SportsRepository.kt::addWord` |
| SPORT-11B | Different | **Exclude a title…** opens text prompt with hint **Hide Sports listings when their TV guide title contains these words.** Save nonblank input to add exclusion. Click a saved exclusion card to remove it; no TV per-title edit menu. | `D/mui/MuiFollowPage.kt::MuiFollowPage`, `FollowingPane`; `C/sports/SportsRepository.kt::addExcludedGuideTitle` |
| SPORT-11C | Same | **Scheduled events** saves fixture-feed cards only. **Event listings** appears for guide-only with schedule alternative or existing override; helper **Your TV guide still helps find channels for scheduled events.** | `D/mui/MuiSportsPanel.kt::MuiSportsLeague`; `C/ui/sports/SportsListingSources.kt::SportsListingSourceChoices` |
| SPORT-11C2 | Same | **TV guide listings** saves guide-feed cards only. | same |
| SPORT-11C3 | Same | **Both** saves both card feeds. | same |

### SPORT-12 League Networks

**Screenshot.** `desktop-sports-networks.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-12A | Different | Right drawer, width `min(1050 dp, available − 44 dp)`, **League Networks** heading and Close. Rounded rows 16 dp, 14 × 12 inset, 46 dp initials, 14 dp gap, right **+N more**. **Not found in your playlists · Click to pick a channel**, **Now [programme] · Next: [programme]**, **Next: [programme] at [time]**, **No guide for this channel**. Mouse focus updates context; click linked row plays preview if enabled, second click full screen; unmatched opens search. | `D/mui/MuiSportsPanel.kt::SportsDrawer`; `MuiLeagueNetworks.kt::MuiLeagueNetworks`, `NetworkRow` |
| SPORT-12B | Different | Scrollbar list with 8 dp gaps; 20 dp to right pane; 16:9 live preview when assigned and enabled. Right context shows programme/times, then **Click to watch full screen** and **Right-click for other copies or to change the channel**. Close/scrim/Esc dismisses. | `D/mui/MuiLeagueNetworks.kt::MuiLeagueNetworks` |

### SPORT-13 Network options and picker

**Screenshot.** `desktop-sports-network-options.jpg`, `desktop-sports-network-picker.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-13A | Same | Right-click item → **Watch full screen** if lead; plays that station and closes. | `D/mui/MuiLeagueNetworks.kt::MuiNetworkMenu` |
| SPORT-13A2 | Same | **Other copies** is heading, not a play action. Select a copy to save its channel key and play it. | same |
| SPORT-13A3 | Same | **Pick a different channel** opens picker. | same |
| SPORT-13A4 | Same | **Back to automatic** clears saved station override; only if picked. | same |
| SPORT-13B | Same | Picker title **Pick a channel for [network]**, **Channel name** field, scrollable results and **Cancel**. Click result stores network selection and returns. | `D/mui/MuiLeagueNetworks.kt::MuiNetworkPicker`; `C/ui/sports/SportsGameScreen.kt::ChannelPickerDialog` |

### SPORT-14 Game drawer and action row

**Screenshot.** [`desktop-sports-game-upcoming.jpg`](images/desktop-sports-game-upcoming.jpg), `desktop-sports-game-live.jpg`, `desktop-sports-game-finished.jpg`

![Desktop: sports game upcoming](images/desktop-sports-game-upcoming.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-14 | Different | At actual width below 900 dp, drawer takes all available width (no shaded click-outside strip); else min available and 730 design dp, 26 dp left corners, veil click closes. Upper-right 22 dp full-screen toggle (14 icon) then 24 dp Close (15 icon), top/end 5/10 dp, gap 4. Scroll main column 28 dp horizontal, 24 dp ends (12 dp top if video), 12 dp gaps. Esc closes Sort, then delay menu if open by priority of active controls, then stops preview if playing, else closes game. Click X dismisses menu/game, not just preview. | `D/mui/MuiGamePanel.kt::MuiGameDrawer`; `MuiGamePage.kt::MuiGamePage`, `GameDetailList` |
| SPORT-14A | Same | Rich PRE band 150 dp high, 18 dp radius, 26 dp inset, 72 dp crests; TABLE/WIN/FORM if present, time/countdown/league/Last met. Standard 130 dp, radius 22, 32 dp inset and 80 dp crests. Compact beside video 64 dp. Click crest opens team sheet. Tennis/non-pair uses event or league art; fighting banner if available. | `D/mui/MuiGamePage.kt::GameHeader`, `PreTeam`, `GameCrest`; `MuiUfc.kt::MuiUfcEventPage` |
| SPORT-14B | Different | 26 sp two-line title, 17 sp venue/placements after 4 dp. Single event subtitle/about only if spoiler checks allow, no spread row. **VS** instead of hidden/missing score. | `D/mui/MuiGamePage.kt::MuiGamePage`, `GameHeader`; `C/ui/sports/SportsGameScreen.kt::safeGameTitle` |
| SPORT-14C | Different | **Remind me** / **Reminder set** on timed non-finished; setting a new reminder shows **Keep Nuvio+IPTV open (minimized is fine).** | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`; `D/mui/MuiGamePage.kt::GameActions` |
| SPORT-14C2 | Different | **Auto-switch** / **Auto-switch on** only when reminded and PRE; stores per-game preference for opening the notification, not timed forced Desktop tune. | same; `C/sports/SportsReminders.kt::fireLoaded` |
| SPORT-14D | Same | **Record** / **Recording set** timed non-finished with own channels; opens record picker or cancels. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |
| SPORT-14E | Different | **Watch from start** if not PRE and a catch-up match exists. Starts at game time source. | same; `playFromStart` |
| SPORT-14F | Same | **Score alerts** / **Score alerts on** for unfinished pair with scores visible and not covered by follows. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`; `D/mui/MuiGamePage.kt::GameActions` |
| SPORT-14G | Same | **Pin score** / **Pinned** for live score and pins not disabled. | same |
| SPORT-14H | Different | Per-side **Follow [team]** / **Following [team]** in display order; renderer adds any sides the event provides. | same |
| D-SPORT-14H2 | Different | **Watch** when offered by main watch path; use autoplay Watch rule, not always top row. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`; `C/sports/SportsAutoplay.kt::watch` |
| SPORT-14I | Different | **Fix channel** if playlist channels exist, including finished-game state. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |
| SPORT-14I2 | Different | **Watch live channel** is in Replays body, not action row. | same; `FinishedGameLiveChannel.kt::FinishedGameLiveChannelAction` |
| D-SPORT-14I3 | Different | **Preview on this page** starts or stops preview. Only on macOS/Windows, not POST, with displayed channels and either an existing preview or a candidate that passes the profile, fresh channel and parental access check and is not blocked by a playback handoff. Starts the first such row. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`, `mayPreview` |
| D-SPORT-14I4 | Different | **Open Multiview** opens when LIVE and multiview supported. | same |
| D-SPORT-14I5 | Different | **Table** opens league route if league supports table and scores are shown. | same |
| D-SPORT-14I6 | Different | Region globe label displays selected region or **All regions**; click opens **Channels from** if more than one match. | same |
| D-SPORT-14I7 | Different | **Score Delay** opens mini menu (D-SPORT-06). | `D/mui/MuiGamePage.kt::MuiGamePage` |
| SPORT-14J | Different | **Channels** or **Replays** first; then **Overview**, **Form** or **Head to Head**, **Table**, **Match Info**, **Top Players**, **Win Chance** or **Chances**, **Events**, **Stats**, **Line-ups**, **Replays & highlights**, then event-specific tabs. Remove duplicates by title; if saved title disappears use watch. 42 dp pills and 8 dp gaps, horizontal wheel, 1 dp below with 3 dp top. Arrow Left/Right changes selection and focus; entering by keyboard selects focused tab; click requests focus. Action row round icons 46 dp, gap 10, label revealed on interaction; selected accent. Related game strip after body if ≥2 games. | `D/mui/MuiGamePage.kt::MuiGamePage`, `GameActions`, `GameHorizontalRow`; `SportsGameExtras.kt::modernGameTabs`, `modernTabKinds`; `SportsGameParts.kt::GamesStrip` |

### SPORT-15 Channels tab

**Screenshot.** `desktop-sports-game-channels.jpg`, `desktop-sports-game-no-stream.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-15A | Same | **N channels · best first**/ **N channels · your order**, or **Watch on your channels** when empty. Matching spinner in sort controls and check summary when available. | `D/mui/MuiGameShared.kt::GameChannelHeader`, `ChannelCount`; `C/ui/sports/SportsGameScreen.kt` `watchOn` |
| SPORT-15B | Missing | No TV All/IPTV/Add-ons segmented filter in this Modern view. Options can set playback order across sources, not hide a source class here. | same |
| SPORT-15C | Different | **Sort · Recheck** expands controls inline (SPORT-21), not a right menu like TV. | `D/mui/MuiGameShared.kt::GameChannelHeader`; `MuiGamePage.kt::MuiGamePage` |
| SPORT-15D | Different | Consecutive source headers only when multiple source IDs. Row click starts full screen; right-click or overflow opens D-SPORT-03. Similar artwork/quality layout to TV: 14 dp rounding/14 × 10 insets, 42 dp logo, 14 dp after logo, 18 sp name, 14 sp secondary, 2 dp progress line. Dropping programme title in spoiler mode does not change channel identity. | `D/mui/MuiGameShared.kt::GameChannelRow`, `GameQualityTag`, `probeText`; `C/ui/sports/SportsGameScreen.kt` `watchOn`, `guideLine` |
| SPORT-15E | Different | Manual pick (`score ≥150`) and sports add-on rows always survive region filter. If no row survives, show original list. If some survive and others exist, an **All regions** chip expands; selected region-label chip collapses. **Channels From** game action opens selector. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`, `RegionDialog` |
| D-SPORT-15F | Different | Empty precedence: **Add a playlist in Live TV settings to watch games.** if no channels; else **Looking through your channels…** while matching; else **No matching channels yet. Open Fix channel to search your guide again or pick a channel by name.** No TV 56-hour text in this renderer. | `C/ui/sports/SportsGameScreen.kt` `watchOn`; English resources |

### SPORT-16 Replays and highlights tab

**Screenshot.** `desktop-sports-game-replays.jpg`, `desktop-sports-game-replays-empty.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-16 | Different | First watch tab becomes **Replays** on POST, same watch key if event finishes in drawer. Starts with **Watch live channel** row (SPORT-26), then replay heading with count if any. | `D/mui/MuiGamePage.kt::MuiGamePage`; `C/ui/sports/SportsGameScreen.kt` `watchOn` |
| SPORT-16A | Same | Catch-up first: **Full match replay**, channel's catch-up name and duration; click starts archive at game start. | `C/ui/sports/SportsGameScreen.kt::AgainRow`, `catchupProgram` |
| SPORT-16B | Different | Next four add-on video rows, then **Show [N] more** when more exist. Click expands once; a video row resolves the stream. Hide Scores substitutes type label rather than upstream title. For unresolved highlights: **Finding highlights…**, **No highlights for this game yet**, or **That video can't be played right now** if the highlight cannot resolve. A failed replay-row playback reports **That video can't be played right now. Try another one.** | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`, `playVideo`, `ReplayRow`; `D/mui/MuiHighlights.kt`; `C/ui/sports/SportsHubParts.kt::playGameHighlights` |
| SPORT-16C | Same | **Your recording** after videos, with recorded weekday and duration where known. Click opens recording. | `C/ui/sports/SportsGameScreen.kt::AgainRow` |
| SPORT-16D | Same | **Get Nuvio Live Sports** opens Add-ons if suggested after lookup finds no replays; no install URL here. | `C/ui/sports/SportsGameScreen.kt` `watchOn` |
| D-SPORT-16E | Different | **Shown on [N] channels** expandable row after replay area if matched rows exist; subtitle **[N] can play from the start. Right-click a channel for Watch from start.** or **Right-click a channel for more**. Click toggles feed list; menu can play live or archive. | same; `ChannelMenuSheet`; Desktop string overrides |
| D-SPORT-16F | Same | Empty branch **Looking for replays and highlights…**, **Replays and highlights come from sports add-ons that offer them (HighFly Premium, StremVerse…). None of your add-ons do yet: install one in Add-ons and they'll show here.**, or **No replay of this game in [add-ons/your sports add-ons] yet. They're often added a few hours after the game ends.** | `C/ui/sports/SportsGameScreen.kt` `watchOn`; English resources |

### SPORT-17 Overview tab and lineups

**Screenshot.** `desktop-sports-game-overview.jpg`, `desktop-sports-game-lineups.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-17A | Different | **Overview** always gets a Desktop fallback if shared overview absent. Summary can show venue, On TV, timeline teaser and form. Live/finished period and scoring data come through shared overview and delay policy; no result placeholders. | `D/mui/SportsGameExtras.kt::overviewTab`, `GameSummary`; `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`; `SportsDesktopPreGame.kt::DesktopPreGameOverview` |
| SPORT-17B | Different | Dedicated **Events** tab if incidents exist and game isn't PRE, hidden in spoilers. Rows include score, substitution, injury and tactical markers when present; don't treat unexplained score changes as incidents. See D-SPORT-07. | `D/mui/SportsGameExtras.kt::timelineTab`, `MomentLine`; `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |
| SPORT-17C | Different | Dedicated **Fight card**, **Matches**, **Leaderboard** or **Results** tab; UFC Fight card can remain but hides results with spoiler setting. Other non-team result tabs only when standings exist and scores visible. | `D/mui/SportsGameExtras.kt::modernGameTabs`, `MatchResult`; `MuiUfc.kt::MuiFightCard` |
| SPORT-17D | Different | Dedicated **Stats** tab with **Team stats** when comparison stats exist and shown. Dedicated **Line-ups** tab when lineups exist, kept in spoiler filter. No per-tab Context menu. | `D/mui/SportsGameExtras.kt::statsTab`, `lineupsTab`; `C/ui/sports/SportsExtrasUi.kt::gameExtrasTabs` |

### SPORT-18 Form and Table tabs

**Screenshot.** `desktop-sports-game-form.jpg`, `desktop-sports-game-table.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-18A | Same | **Form**/**Head to Head** uses same details renderer. Last five squares, last meeting and prior meetings if returned, standings form fallback; hidden with Hide Scores. | `D/mui/SportsGameExtras.kt::modernTabKinds`, `formTab`, `tableFor` |
| SPORT-18B | Same | **Table**, shaded game sides; **Both teams in this game are shaded**; use relevant standing groups or small event fallback, hide tab with scores. | `D/mui/SportsGameExtras.kt::tableTab`, `modernGameTabs` |
| SPORT-18C | Different | **Full table** expands; same 40 dp control becomes **Show nearby teams** to collapse. Stays in game, not league route. | `D/mui/SportsGameExtras.kt::tableTab`; `MuiGamePage.kt::MuiGamePage` |

### SPORT-19 Info tab and broadcasts

**Screenshot.** `desktop-sports-game-info.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-19A | Different | **Match Info** conditional on time, match info, broadcast names or sessions. **Kick-off** or **Starts**, **Stadium**, **Referee**, **Attendance**, **Weather** read page clock/region and extras; missing values omitted. | `D/mui/SportsGameExtras.kt::modernGameTabs`, `infoTab` |
| SPORT-19B | Missing | No spread info row or Sports settings switch for it in Desktop game page. | `D/mui/SportsGameExtras.kt::infoTab`; `C/ui/LiveTvSettingsPage.kt` sports group |
| SPORT-19C | Same | **On TV** lists known broadcast names with ` · `; **Round** uses subtitle when visible. Sessions show if available. A name isn't a playable stream. Cues can be seen in title/overview even without own channels. | `D/mui/SportsGameExtras.kt::infoTab`, `GameSummary`; `C/sports/SportsTvListings.kt` |

### SPORT-20 Top Players and Win Chance tabs

**Screenshot.** `desktop-sports-game-top-players.jpg`, `desktop-sports-game-win-chance.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-20A | Different | **Top Players** if performers or standouts exist. Categories and side labels; athlete detail if the shared player view provides a selectable player row. Hidden with spoilers. | `D/mui/SportsGameExtras.kt::modernGameTabs`, `playersTab`; `C/ui/sports/SportsTopPlayersUi.kt::SportsTopPlayers`, `SportsTopPlayersContent` |
| SPORT-20B | Same | **Win Chance**/**Chances** from extras; **Win probability** comparison and graph if history exists, left Start, right Now while live or End. Missing fields absent, hide tab in spoiler mode. | `D/mui/SportsGameExtras.kt::chanceTab`, `modernTabKinds`; `C/ui/sports/SportsExtrasUi.kt::gameExtrasTabs` |

### SPORT-21 Sort · Recheck, Channel Order and region overflow

**Screenshot.** `desktop-sports-sort-recheck.jpg`, `desktop-sports-channel-order.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-21A | Different | Inline expansion shows shared **Channel Order** shortcut when matches exist. Choose same Live TV source/group/quality order; affects game rows. Mouse click or Enter, Back closes outer panel. | `D/mui/MuiGameShared.kt::GameChannelHeader`; `C/ui/sports/SportsGameScreen.kt` `watchOn`, `GameSourceOrderButton` |
| SPORT-21B | Different | Since `1.1.1-beta.7.desktop.1`. **Recheck** sits beside **Sort sources** under **Sort · Recheck** and is greyed out while checks run. A line above the list says **18 of 20 working · Checking channels…**, then **0 of 2 working · checked just now**. Working rows gain picture size and frame rate and move up inside their source group; dead rows dim and say why, such as **Unavailable · HTTP 403**. One stream at a time, reading at most about 1.5 MB, so roughly 2 seconds each. Works before kick-off too. | `D/sports/probe/SportsProbePlatform.desktop.kt`; `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |
| SPORT-21C | Different | Region expand/collapse at bottom (SPORT-15E); sort may also expose control via reused header, but primary region change is globe action. | `C/ui/sports/SportsGameScreen.kt` `watchOn`; `D/mui/MuiGameShared.kt::GameChannelHeader` |

### SPORT-22 Fix channel

**Screenshot.** `desktop-sports-fix-channel.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-22A | Same | **Fix channel** panel: **Search your channels and TV guide for this game, or pick a channel by name.** First **Find Channels**; while active label **Finding channels…**, disabled. Success **Channel list updated for [game]** closes; empty **No channels matched this game. You can still pick one by name.**; failure **Channel search failed. Try again.** | `D/mui/MuiFixMatch.kt::MuiFixMatchPanel`; `C/ui/sports/SportsGameScreen.kt::FixChannelDialog` |
| SPORT-22B | Different | Matched own feeds after picker option; click row subtitled **Not this channel**, block event/channel pair and show **[channel] won't be used for this game**. | same |
| SPORT-22C | Same | **Pick the right channel…** opens name picker; above rejected-match rows on Desktop. | same |
| SPORT-22D | Different | Shared right-menu close/scrim/Back, no displayed TV Done action in Modern fix renderer. | `D/mui/MuiFixMatch.kt::MuiFixMatchPanel`; `MuiMenu.kt::MuiMenu` |

### SPORT-23 Channel picker and link scope

**Screenshot.** `desktop-sports-pick-channel.jpg`, `desktop-sports-link-scope.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-23A | Different | **Pick a channel for [game]** dialog, **Channel name** placeholder, list max 360 dp, each row with group · source, and **Cancel**. Search prepared off UI thread, empty below field if no results; click a permitted channel. Safe game title used when hidden. | `C/ui/sports/SportsGameScreen.kt::ChannelPickerDialog`, `FixChannelDialog`; `C/sports/ChannelPickerSearch.kt::channelPickerSearchResults` |
| SPORT-23B | Different | **Use [channel] for more games?** panel's network row names first network only but saves all event broadcast aliases. If event league: **Yes, every [league] event**. Then each team **Yes, every [team] game** and **Just this game**. Click saves and closes; Escape/Close cancels. If no scope available, save just event. | `C/ui/sports/SportsGameScreen.kt::FixChannelDialog`; `C/sports/SportsRepository.kt::pickChannel`; `D/mui/MuiFixMatch.kt::MuiFixMatchPanel` |

### SPORT-24 League region, Channels From and preferred groups

**Screenshot.** `desktop-sports-region.jpg`, `desktop-sports-channels-from.jpg`, `desktop-sports-preferred-groups.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-24A | Different | **Leagues from** region picker: **Automatic ([region])**, then catalogue regions. Click an option applies immediately and closes; Cancel/Esc don't change. Same device region fallback. | `C/ui/sports/SportsFollowing.kt::SportsRegionRow`; `C/sports/SportsCatalog.kt` region functions |
| SPORT-24B | Different | **Channels From** settings offers All regions, English-region group, named regions and supported languages. Globe game action offers All regions with count, then channels' distinct available codes plus saved selection and counts; **None for this game** for count zero. Selection stores global `channelRegion`; overflow toggle is transient per game. **Cancel** closes. | `C/ui/sports/SportsFollowing.kt::SportsChannelsFromRow`; `SportsGameScreen.kt::RegionDialog`; `C/sports/SportsChannelRegion.kt::ChannelRegions` |
| SPORT-24C | Same | **Preferred Channel Groups** checklist, select existing groups; selected normalized groups move feeds early unless explicit pick wins. Empty if no group; doesn't silently set all. | `C/ui/sports/SportsPreferredGroups.kt::SportsPreferredGroupsRow`, `SportsPreferredGroupsDialog`; `C/sports/SportsMatcher.kt::preferenceRank` |

### SPORT-25 Record this game

**Screenshot.** `desktop-sports-record-game.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-25A | Same | Modern **Record this game** 560 dp dialog. Up to six IPTV matches, first selected, preserve channel key through ranking changes. Radio/account/quality indicators match layout noted on TV; score threshold 80 for **SHOWING IT**, else **MAYBE**. | `D/mui/MuiRecordGame.kt::MuiRecordGameDialog`; `C/sports/SportsChannelRows.kt` record choices; `C/sports/SportsModels.kt::ChannelMatch.sure` |
| SPORT-25B | Different | Modern stepper still 15 minutes, clamp 30–480; starts with league duration rounded up to 30 minutes and clipped to 60–360 (football 120, NFL 210, fallback 180). | `D/mui/MuiRecordGame.kt::muiLengthLabel`, `MuiRecordGameDialog`; `C/sports/SportsRecordings.kt::defaultLength` |
| SPORT-25C | Different | **Record** submits an IPTV job; starts at least 5 minutes early or larger Live TV start padding, ends chosen minutes from start plus Live TV end padding. Show returned status plus stay-open note. | `C/sports/SportsRecordings.kt::record`; `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |
| SPORT-25C2 | Same | **Cancel**, Esc or outside dismisses before submit. Existing **Recording set** toggles scheduled job off; not delete recorded file. | `D/mui/MuiRecordGame.kt::MuiRecordGameDialog`; `C/sports/SportsRecordings.kt::cancel` |

### SPORT-26 Finished-game live channel picker

**Screenshot.** `desktop-sports-finished-live-channel.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-26A | Different | **Watch live channel** within finished watch tab, requires own channels. Opens picker with previous matching candidates when present; click tunes station without active sports game metadata. | `C/ui/sports/FinishedGameLiveChannel.kt::FinishedGameLiveChannelAction`, `FinishedGameChannelPicker` |
| SPORT-26B | Same | Manual channel search via picker, cancel/Esc keeps game. No playlist → no action, but replay search still runs. | same; `C/ui/sports/SportsGameScreen.kt::ChannelPickerDialog` |

### SPORT-27 Sports video window

**Screenshot.** `desktop-sports-preview.jpg`, `desktop-sports-game-preview.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-27A | Same | **Full screen** leaves inline video for main player. In game, video and compact banner remain above scrolling tabs, width min(330 dp, half of width after 14 dp gap), 16:9. | `D/mui/MuiMySports.kt::MuiMyNowPlaying`; `D/mui/MuiGamePage.kt::MuiGamePage`; `C/ui/sports/SportsChannelPreview.kt::SportsChannelPreview` |
| SPORT-27B | Same | My Sports **Game page** closes that preview then opens game drawer. | `D/mui/MuiSports.kt::MuiSportsScreen`; `MuiMySports.kt::MuiMyNowPlaying` |
| SPORT-27C | Same | **Stop** on My Sports, game preview Close or Esc stops inline; pending handoff waits for check and preview releases. | `D/mui/MuiMySports.kt::MuiMyNowPlaying`; `C/ui/sports/SportsChannelPreview.kt::stopSportsChannelPreview`; `SportsGameScreen.kt` handoff |
| SPORT-27D | Different | Click a game channel row starts main player; **Preview on this page** or right-click options explicitly start game preview. Hub right-click **Play in Sports** goes My Sports and replaces spotlight. Not TV OK twice for game rows. Network click/second click uses the network preview/full screen path. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen`, `ChannelMenuSheet`; `D/mui/MuiSports.kt::MuiSportsScreen`; `MuiLeagueNetworks.kt::MuiLeagueNetworks` |

### SPORT-28 Game Autoplay and finding/checking overlay

**Screenshot.** `desktop-sports-autoplay-finding.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-28A | Same | **Off** default: clicking game opens game; right-click still gives details and playable actions. Watch chooses last-played for same event/profile first, otherwise top row, if not in checking mode. | `C/sports/SportsAutoplay.kt::selectGame`, `watch`; `SportsGameChannels.kt::first`; `D/mui/MuiSports.kt::MuiSportsScreen` |
| SPORT-28B | Different | **Play immediately**: on LIVE, exclude official video rows, deduplicate by channel key, drop rows disallowed for the active profile or during an active playback handoff, and try the last-played channel for this event first, then the first remaining ranked row. Recheck profile before handoff. | `C/sports/SportsAutoplay.kt::start` |
| SPORT-28C | Different | Since `1.1.1-beta.7.desktop.1`. **Check streams first** checks the first **Streams to Check** permitted rows (last-played channel first) and plays the highest-ranked one that works, stopping as soon as that is known. A stream works only after real video frames decode. If none is confirmed, a toast asks you to pick and the game page opens. The checking message is a toast; there is no TV Back overlay. With no candidate use D-SPORT-28E. | `C/sports/SportsAutoplay.kt::start`, `checkFirst`; `D/sports/probe/SportsProbePlatform.desktop.kt` |
| SPORT-28D | Same | **Streams to Check** values 1–5, default 3; only in Check mode. Select radio in settings. | `C/ui/LiveTvSettingsPage.kt` Sports autoplay pickers; `C/sports/SportsAutoplay.kt::checkCount` |
| D-SPORT-28E | Different | If no candidates from card click, open game and toast **Looking for a channel for this game. It plays as soon as one is found.** Wait up to 10 minutes; only play when game remains open and profile matches. New autoplay job cancels old. Multiview-specific no-stream notice is **No stream for this game right now. Press and hold it to see its broadcasts.** | `C/sports/SportsAutoplay.kt::start`; `C/sports/SportsWatchController.kt`; Desktop string override |

### SPORT-29 Game reminder dialog

**Screenshot.** `desktop-sports-reminder.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-29 | Different | System notification, not 480 dp TV dialog. Needs running Desktop app to deliver. Heading **Starting now**, **Starting in a minute** or **Starting in [N] minutes**; body joins title, **On [channel]** or **On [channel] · Open plays it**, league, clock. | `C/sports/SportsReminders.kt::fireLoaded`; `D/record/RecordingPlatform.desktop.kt::notifyReminder`, `scheduleAlarm` |
| SPORT-29A | Different | Notification open action opens game if known, otherwise Sports. No separately focused **Watch on [channel]** radio. | `C/sports/SportsReminders.kt::fireLoaded` |
| SPORT-29B | Different | With effective open-on-reminder enabled and sure match, Open deep-links to channel instead. Does not tune on its own. | same; `C/sports/SportsRepository.kt::switchesFor` |
| SPORT-29C | Missing | No **Don't switch to it** while waiting; no pending automatic tune to cancel. | same |
| SPORT-29D | Different | Notification's open action replaces TV-specific Open in Sports row. | same |
| SPORT-29E | Different | System dismissal, no focus trap; explicit reminder removed after notification delivery. | same |
| SPORT-29F | Missing | No **Close (it still switches)**. | same |
| D-SPORT-29G | Different | Arm after 2 second settings/feed debounce, up to 40 reminders within 3 days. Time `max(start − lead, now + 1 s)`. Wait up to 4 seconds for game lookup on alarm; skip after 10 minutes past start, dedupe event ID, retain saved reminders across profile changes until fired. Separate score kick-off alarm lane also caps 40 in 3 days. | `C/sports/SportsReminders.kt::start`, `due`, `rearm`, `rearmKickOffs`, `fireTime`, `fireLoaded` |

### SPORT-30 Auto-switch countdown

**Screenshot.** None. Desktop uses the notification in SPORT-29 instead of a countdown.

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-30A | Missing | No 10 second countdown or **Switch now** button; only the notification user action can tune. | `C/sports/SportsReminders.kt::fireLoaded` |
| SPORT-30B | Missing | No countdown **Cancel** button. A saved reminder can be toggled off from its game before firing. | same; `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |

### SPORT-31 Score alerts, goal pop-ups and player score panels

**Screenshot.** `desktop-sports-score-alert.jpg`, `desktop-sports-goal-popup.jpg`, `desktop-sports-pinned-score.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-31A | Different | App scoring alert is OS notification, no TV top-right corner card; **Goal · [team]**, **Run · [team]**, **Score · [team]**, **Full time** or **Final**, with short score/status. Suppress current watched game and hidden scores; Open notification goes to game. | `C/sports/SportsReminders.kt::start`, `noticeScore`; `D/record/RecordingPlatform.desktop.kt::notifyReminder` |
| SPORT-31B | Different | **Goals in the game you're watching** affects *that game*, not TV other-game pops. Baseline first two numeric scores, trigger when one goes up in live low-scoring sport, only with overlay enabled and no open game panel. Render max 300 dp card, black .78, 1 dp accent outline, 12 dp padding, scorer/status/score and projected place when found. **Click for the game panel**; left click opens it. Clears with panel, or after 8 seconds once place lookup finishes. | `C/ui/LiveTvPlayerOverlay.kt` goal effect, `GoalPopup`; `C/sports/SportsModels.kt::Sport.fewScores`; desktop string override |
| SPORT-31C | Different | **Live scores on channels** shows matched game's score on Live TV channel rows. Another switch controls corner card; not the same as TV `scoreOnInfoBar` even though Desktop inherits it if unset. | `C/sports/SportsModels.kt::scoresOnChannels`; `C/ui/sports/PlaybackScores.kt::PlaybackScores`; `C/ui/LiveTvSettingsPage.kt` |
| SPORT-31D | Different | **Game corner card** in the Compose overlay needs enabled, visible Live TV controls, no open game panel or active goal card, Sports in the sidebar, **Live scores on channels** on, and `cornerCard` not false. A prior game selection matching the tuned key or unambiguous channel evidence must resolve a current event. The native overlay instead gates on `scoreOnInfoBar` and suppresses the score payload under **Hide scores**. | `C/ui/LiveTvPlayerOverlay.kt`; `C/ui/LiveTvSettingsPage.kt` sports group |
| SPORT-31E | Same | Up to three pinned live games in playback; per-profile and not synced. Hidden removes spoiler layers, score actions and pin displays; no provider-title privacy guarantee. | `C/sports/ScorePins.kt`, `SportsLiveWatch.kt`; `C/ui/sports/PlaybackScores.kt`; `C/ui/sports/SportsGameScreen.kt::safeGameTitle` |

### SPORT-32 UFC landing

**Screenshot.** `desktop-sports-ufc.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-32 | Different | Header **UFC** selects the same ±7-day section view with fixed `mma/ufc` filter. Same schedule paging and right details as SPORT-03/05. | `D/mui/MuiSports.kt::MuiSportsScreen`, `Sections` |
| SPORT-32A | Missing | No standalone hero Watch button. | same |
| SPORT-32B | Missing | No TV Trailers and highlights row on UFC shortcut route. Play found videos from game drawer. | same; `C/ui/sports/SportsGameScreen.kt` |
| SPORT-32C | Different | Ordinary 200 × 110 event cards and day sections instead of full season poster strip. | `D/mui/MuiSports.kt::Sections`, `MuiMatchCard` |

### SPORT-33 UFC event page

**Screenshot.** `desktop-sports-ufc-event.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-33 | Different | Regular game drawer with UFC event art header and **Fight card** tab, not dedicated TV event page. If event banner present show it, else 2:3 poster/fallback. Fight card shows available bout rows with order/name/detail and hides outcome detail when scores hidden. | `D/mui/MuiGamePage.kt::GameHeader`; `MuiUfc.kt::MuiUfcEventPage`, `MuiFightCard`; `SportsGameExtras.kt::modernGameTabs` |
| SPORT-33A | Different | Regular game **Watch** action when the event is not POST and has at least one channel match. | `C/ui/sports/SportsGameScreen.kt::SportsGameScreen` |
| SPORT-33B | Different | **Remind me** / **Reminder set** through normal game actions. | same |
| SPORT-33C | Different | Use **Channels** for before/during matches. | same |
| SPORT-33D | Different | Use **Replays** after finish; no separate UFC replay section. | same |

### SPORT-34 Highlights & recaps shelf

**Screenshot.** None. Desktop Modern schedules have no league clips shelf.

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-34A | Missing | No league clips shelf in Modern `Sections`. A finished game with Show Highlights on gets **Watch highlights** in context; game drawer has found replay rows. | `D/mui/MuiSports.kt::Sections`, `MuiSportsScreen`; `C/ui/sports/SportsHubParts.kt::playGameHighlights` |

### SPORT-35 Top bar options and sport reorder

**Screenshot.** `desktop-sports-top-bar-options.jpg`, `desktop-sports-sport-reorder.jpg`, [`desktop-sports-options.jpg`](images/desktop-sports-options.jpg)

![Desktop: sports options](images/desktop-sports-options.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SPORT-35A | Missing | Cannot hide All Events from Top bar. | `D/mui/MuiSports.kt::MuiSportsScreen` |
| SPORT-35B | Same | **UFC** toggles shortcut; hiding while selected returns My Sports. | same |
| SPORT-35C | Same | Each active sport toggle; removing selected sport clears filter. **Click a button to show or hide it. Right-click a sport in the bar to move it.** | same |
| SPORT-35D | Different | Close button or Back instead of Done row in Top bar menu. | same; `MuiMenu.kt::MuiMenu` |
| SPORT-35E | Same | **Move left** in **Order in the top bar**, enabled unless first. | `D/mui/MuiSports.kt::MuiSportsScreen` |
| SPORT-35F | Same | **Move right**, enabled unless last. | same |
| SPORT-35G | Same | **Remove sport** hides it and closes menu. `order` and `hidden` stored in profile-local `modern-sports` store; these do not alter league visibility. | same |
| SPORT-35H | Same | **Edit League List** first item in **Sports settings** options (right-click gear or All Events); open follow drawer directly on league list. | same |
| SPORT-35I | Missing | No **Remove from the top bar** row for All Events; UFC toggle is the Top bar path. | same |
| D-SPORT-35J | Different | **Leagues** opens directory. | same |
| D-SPORT-35K | Different | **Search** opens query field; D-SPORT-02. | same |
| D-SPORT-35L | Different | **Refresh** invokes repository `refreshNow()` and closes. | same |
| D-SPORT-35M | Different | **Hide scores** / **Show scores** toggles and closes; same setting as eye. | same |
| D-SPORT-35N | Same | **Open Multiview** when supported. | same |

### SPORT-36 Sports settings

**Screenshot.** `desktop-sports-quick-settings.jpg`, `desktop-sports-settings.jpg`, `desktop-sports-channel-checks.jpg`, `desktop-sports-autoplay-settings.jpg`

The **Sports settings** gear opens the compact sheet. Its order is **Hide scores** → **Only games on my channels** → **Include hidden groups** → **Leagues from** → **Channels from** → **Preferred Channel Groups** → **Game Alerts** → **Forget channel fixes**. Full Settings → Live TV & extras → Sports has the order below; shortcut labels and default values are the same where repeated. Click/Enter changes a switch or opens a chooser; outside/Esc closes the chooser first. Setting values are per profile unless specified.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| SPORT-36C | Same | **Leagues from** (`region`, blank = device region). Opens SPORT-24A. | `C/ui/LiveTvSettingsPage.kt` Sports block; `C/ui/sports/SportsFollowing.kt::SportsRegionRow` |
| SPORT-36R | Same | **Game Autoplay**, **What happens when you click a live game.** Opens choice dialog below. | `C/ui/LiveTvSettingsPage.kt` Sports block; Desktop override |
| SPORT-36R1 | Same | **Off**, default. **Open the game and choose Watch or a channel.** | `C/sports/SportsModels.kt::gameAutoplay` |
| SPORT-36R2 | Same | **Play immediately**. **Play the top-ranked source.** | same |
| SPORT-36R3 | Same | **Check streams first**. The picker says **Play the best working source. If a check can’t confirm a stream, choose from the game’s channels.** Checks streams since `1.1.1-beta.7.desktop.1`; see SPORT-28C. | `C/sports/SportsAutoplay.kt::start`; `D/sports/probe/SportsProbePlatform.desktop.kt` |
| SPORT-36S | Same | **Streams to Check** appears after selecting **Check streams first**. Its helper says **Maximum number of streams autoplay checks before picking a source.** Takes effect since `1.1.1-beta.7.desktop.1`. | `C/ui/LiveTvSettingsPage.kt` Sports block; `C/sports/SportsAutoplay.kt::checkFirst` |
| SPORT-36S1 | Same | **1** checks at most 1 stream. | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsAutoplay.kt::checkFirst` |
| SPORT-36S2 | Same | **2** checks at most 2 streams. | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsAutoplay.kt::checkFirst` |
| SPORT-36S3 | Same | **3** (default) checks at most 3 streams. | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsAutoplay.kt::checkFirst` |
| SPORT-36S4 | Same | **4** checks at most 4 streams. | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsAutoplay.kt::checkFirst` |
| SPORT-36S5 | Same | **5** checks at most 5 streams. | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsAutoplay.kt::checkFirst` |
| SPORT-36D | Different | **Hide scores** (`hideScores`, off), spoiler setting local to Desktop for network sync. | `C/data/SportsHideScoresSync.kt`; SPORT-38 |
| SPORT-36E | Same | **Score Delay** when scores visible; same seven choice rows and default as D-SPORT-06; changes `scoreDelaySeconds`. “IPTV runs behind the live game. Scores, game clocks, results and scoring alerts wait this long so they don't show before you see it”. | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsScoreDelay.kt` |
| SPORT-36G | Different | **Live scores on channels**, `phoneChannelScores` (defaults to TV `scoreOnInfoBar`, true). “The score of the game a channel is showing, on its row in the channel list”. | `C/sports/SportsModels.kt::scoresOnChannels` |
| SPORT-36J | Different | **Goals in the game you're watching**, `phoneGoalPopups` (defaults to TV `goalPopups`, true). Only when scores visible. “A short card in the corner when the game you are watching scores, with the live table; tap it for the game panel”. | `C/sports/SportsModels.kt::goalsWhileWatching`; SPORT-31B |
| SPORT-36H | Different | **Game corner card**, `cornerCard` (on unless false), only when live scores on channels is on. “Show the current game when Live TV controls are open.” | `C/ui/LiveTvSettingsPage.kt` Sports block |
| SPORT-36I | Same | **Pinned Scoreboards**, `pinnedScores` (on unless false). “Pin up to three live games from their game pages during playback.” | same |
| SPORT-36F | Different | **Match Card Design**, `cardDesign` (`split`). “Choose how team colours appear behind games.” Opens preview selector (rows below). The shared preview and Modern tiles use different mappings: `split` shows Split; `color_fade`, `stacked` and `tiles` fall back to Modern Gradient. Old `ghost` and `studio` also show Modern Gradient. | `C/ui/sports/SportsStylePicker.kt`; `D/mui/MuiCardMath.kt` |
| SPORT-36F2 | Same | **Split** selects `split` in preview; default. | `C/ui/sports/SportsStylePicker.kt::SportsStylePicker` |
| SPORT-36F1 | Different | **Gradient** selects `color_fade` in preview; Modern painter uses Gradient fallback. | same; `D/mui/MuiCardMath.kt::CardStyle.of` |
| SPORT-36F3 | Different | **Stacked** selects `stacked` in preview; Modern painter uses Gradient fallback. | same |
| SPORT-36F4 | Different | **Tiles** selects `tiles` in preview; Modern painter uses Gradient fallback. | same |
| D-SPORT-36F5 | Same | **Show scores** updates visibility immediately; it is not staged with the style. | `C/ui/sports/SportsStylePicker.kt::SportsStylePicker` |
| D-SPORT-36F6 | Different | **Done** saves selected style. Escape/outside keeps prior style, not prior spoiler value. Dialog title **Pick your game card style** and body **You can change this anytime in Sports settings.** | same |
| SPORT-36O | Same | **Only games on my channels**, `onlyOnMyChannels` (off). “Leave out games none of your channels show (your teams' games always show)”. | `C/ui/sports/SportsFollowing.kt::SportsOnlyMyChannelsRow` |
| SPORT-36P | Same | **Include hidden groups**, `includeHiddenGroups` (off). “Channels in groups you hid from Live TV also count for games. Hidden channels and playlists stay out”. Manual fixes still subject to playlist and parental restrictions. | `C/ui/sports/SportsFollowing.kt::SportsHiddenGroupsRow`; `C/sports/SportsRepository.kt::matchingChannels` |
| SPORT-36Q | Same | **Best Channel First**, `bestChannelFirst` (on). “List each feed by resolution and frame rate when you open a game.” | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsMatcher.kt` |
| SPORT-36T | Different | **Game Alerts** opens D-SPORT-08; starting, lead, notification open and scoring have separate rows there. | `C/ui/sports/GameAlertsUi.kt::GameAlertsRow`, `GameAlertsSheet` |
| SPORT-36Z | Same | **Channels from**, `channelRegion` (blank = all). Opens SPORT-24B. | `C/ui/sports/SportsFollowing.kt::SportsChannelsFromRow` |
| SPORT-36AA | Same | **Preferred Channel Groups**, `preferredGroups` (empty). “Move matching channels from these groups to the top. Other groups remain available.” Opens SPORT-24C. | `C/ui/sports/SportsPreferredGroups.kt::SportsPreferredGroupsRow` |
| SPORT-36AD | Different | **Channel Checks** is shown since `1.1.1-beta.7.desktop.1`. Opens the three choices below, with Desktop's own wording. Automatic checks wait during a recording and stop when playback starts. | `C/ui/LiveTvSettingsPage.kt` Sports block |
| SPORT-36AD1 | Same | **Off**, default. “Skip automatic checks.” `autoCheckChannels=false`, `checkChannelsDuringPlayback=false`. | same |
| SPORT-36AD2 | Different | **Only when idle**. “Check on the open game page when video isn’t playing.” `true`, `false`. | same |
| SPORT-36AD3 | Different | **Allow with preview**. “Also check during a game preview. Uses a second stream connection.” `true`, `true`. | same |
| SPORT-36AE | Same | **Show highlights**, `showHighlights` (on). “A finished game's page lists highlights, recaps and big plays. Off: only replays of the whole game (and condensed games, if they're on)”. | same |
| SPORT-36AF | Same | **Show condensed games**, `showCondensed` (on). “A finished game's page lists condensed games: the whole game cut down to the action”. | same |
| SPORT-36A | Missing | No separate full Settings row for follows. Use hub Follow. | `C/ui/LiveTvSettingsPage.kt`; `D/mui/MuiSports.kt::MuiSportsScreen` |
| SPORT-36B | Different | **Arrange My Sports** in Following when more than one row; absent from full Settings. | `D/mui/MuiFollowPage.kt::FollowingPane` |
| SPORT-36K | Missing | No dedicated **Video Window in Sports** toggle in this Desktop group. Existing shared `videoWindow` default true still gates preview. | `C/ui/LiveTvSettingsPage.kt`; `C/sports/SportsModels.kt`; `D/mui/MuiSports.kt::MuiSportsScreen` |
| SPORT-36L | Missing | No simple game cards switch. | `C/ui/LiveTvSettingsPage.kt` |
| SPORT-36M | Missing | No Jump Between Cards switch. | same |
| SPORT-36N | Missing | No Show Spread switch. | same |
| SPORT-36X | Different | Shared Live TV Channel Order settings and SPORT-21 shortcut, no Sports settings duplicate. | same; `C/ui/sports/SportsGameScreen.kt` |
| SPORT-36Y | Different | Use **Refresh** in right-click Sports options or **Find Channels** for one game. | `D/mui/MuiSports.kt::MuiSportsScreen`; `C/ui/sports/SportsGameScreen.kt::FixChannelDialog` |
| SPORT-36AB | Missing | No saved-link inventory. | `C/ui/LiveTvSettingsPage.kt`; `C/ui/sports/SportsFollowing.kt::SportsSettingsSheet` |
| SPORT-36AC | Different | Quick sheet **Forget channel fixes** opens SPORT-37. “Clears every channel you picked or ruled out for games, networks and teams”. | `C/ui/sports/SportsFollowing.kt::SportsClearFixesRow` |
| SPORT-36AG | Missing | No TV disabled-sports entry in this Settings section; sidebar visibility not the same as globally disabling Sports. | `C/sports/SportsModels.kt::SportsSettings`; `C/ui/LiveTvSettingsPage.kt` |

### SPORT-37 Channel links and forget confirmation

**Screenshot.** `desktop-sports-forget-fixes.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| SPORT-37A | Missing | Does not offer per-link inventory/remove. League Networks → **Back to automatic** removes only that selection. | `C/ui/sports/SportsFollowing.kt::SportsSettingsSheet`; `D/mui/MuiLeagueNetworks.kt::MuiNetworkMenu` |
| SPORT-37B | Different | **Forget channel fixes** in quick sheet, not an action at bottom of links list. | `C/ui/sports/SportsFollowing.kt::SportsClearFixesRow` |
| SPORT-37C | Different | Quick reset callback clears fixes then dismisses sheet; no TV confirmation in this callback. Does not clear League Networks override. | `C/ui/sports/SportsFollowing.kt::SportsClearFixesRow`; `C/sports/SportsRepository.kt::clearFixes` |
| SPORT-37D | Missing | No separate cancel button for reset. Esc closes sheet before selecting row. | `C/ui/sports/SportsFollowing.kt::SportsSettingsSheet` |

### SPORT-38 Shared data, matching, refresh and sync

**Screenshot.** `desktop-sports-refresh-status.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| SPORT-38A | Different | ESPN schedule/score data, supported alternate schedules, guide-only games and broadcast listings are separate inputs. Schedule days cover ±7 days, past league lookback 45 days, season up to 12 months. Wake every 10 seconds with a viewer or explicit match-centre request, otherwise every 30 seconds, or immediately on a repository kick. Index max age is 1 minute while viewed, requested or playing, 5 minutes otherwise. Fetch only due leagues (thresholds below); keep prior good feed on error. Load pending non-priority leagues 180 seconds after initial home load or 240 seconds fallback. An apparent live overrun extends 15 minutes; safety round every 4 hours. | `C/sports/SportsRepository.kt::updateLoop`, `updateOnce`, `otherLeagueEvery`, `matchingInputEvents` |
| SPORT-38B | Different | Restore per-event IPTV keys and evidence from last valid match cache, then replace with current match and prune missing keys. Force search for a game can precede the regular horizon. Full work minimum 10 minutes apart; quick 2 minutes; broad rounds wait while player open unless Sports is viewed, then wait 5 seconds after playback if still not viewed. Up to 40 rows published per game. Manual picks, region/group priority, confidence, quality/resolution/fps and user Channel Order are separate from verification. Candidate identity is channel key and event ID. | `C/sports/SportsRepository.kt::awaitNotWatching`, `restoreMatches`, `matchingChannels`, `findChannelsForGame`, `runMatch`; `SportsMatcher.kt::sortMatches` |
| SPORT-38C | Different | Early add-on warm: pointed card after 250 ms, up to four relevant games near start (15-minute lead), two requests at once; result fresh 60 seconds, repeated prefetch 5 minutes. Game drawer shares in-flight lookups. Player asks every 60 seconds, repository throttles same game to 3 minutes and does not duplicate open-game lookup. Retain temporarily empty results rather than replacing an active stream. | `C/sports/SportsAddonAhead.kt`; `SportsRepository.kt::openGame`, `lookForLiveStreams`; `C/ui/LiveTvPlayerOverlay.kt` |
| SPORT-38D | Same | Videos cache nonempty 30 minutes, empty 5 minutes; game VOD cache 10 minutes. Lookups use installed/enabled resources. Resolve on selection, retaining same feed identity if a playable link expires. Replays, recaps, condensed edits, catch-up and recording are different rows, with separate setting gates. | `C/sports/SportsRepository.kt::lookForVideos`, `lookForVod`; `SportsAddonSource.kt`; `C/ui/sports/SportsGameScreen.kt` |
| D-SPORT-38E | Different | Drive/cloud transfer: omit outgoing local `hideScores` (preserve peer field when overwriting), keep Desktop value when applying inbound settings. Explicit local file export can include value; importing a deliberate local backup can apply it. Strip neither other spoiler controls nor follows. Retain nullable `phoneChannelScores`, `phoneGoalPopups`, `phoneReminderPlays` separately from TV fields. | `C/data/SportsHideScoresSync.kt`; `C/sync/LiveTvDriveSync.kt`, `LiveTvCloudSync.kt`; `C/sports/SportsModels.kt::SportsSettings` |
| D-SPORT-38F | Same | Follow merge includes stable team/league/name and per-event reminder/alert IDs, order and listing choices. Caches, in-flight checks, local notifications and video aren't follows. Last played for profile/game stays local. | `C/sync/SportsFollowsSync.kt`; `C/sports/SportsGameChannels.kt`, `SportsReminders.kt` |

Desktop score-fetch age, first condition wins (`C/sports/SportsRepository.kt::updateOnce`): explicitly requested league 20 seconds; forced refresh 15 seconds; viewing and live/near-now or visible/followed/playing league 30 seconds live, 5 minutes not live; pinned or playing with channel scores enabled 60 seconds; followed live 45 seconds with scoring alerts, 90 seconds without; followed idle 30 minutes; other league with no data 6 hours; remaining leagues 45 minutes. Live eligibility includes PRE from 15 minutes before now to 10 minutes ahead; near-now means ±6 hours. Prioritize explicitly requested, then playing/followed, then live, then within ±1 hour, then visible, then others. Four concurrent league fetches. Failure waits 1 minute, or 15 minutes for a provider 400/404. Separate slow lane runs listed fixtures and team colours every 12 hours, broadcast listings every 4 hours; does not block scoreboard polling.

Open-game add-on retry (`C/sports/SportsAddonRetry.kt`, `SportsRepository.kt::openGame`): more than 2 hours early → 15 minutes; more than 30 minutes early → 5 minutes; nearer → 90 seconds. Found rows make pre- or early-live retry at least 5 minutes apart. At/after 30 minutes past start or with no real start, stop if a stream exists or 20 rounds ran, otherwise retry after 90 seconds. No live retry for POST. Separate pending add-ons can populate results independently.

### SPORT-39 Games strip over playback

**Screenshot.** `desktop-sports-multiview-picker.jpg`, `desktop-sports-multiview-streams.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| SPORT-39 | Different | Sports entry starts Multiview in this bottom panel, only on macOS/Windows. Height capped by window, 224 dp compact or 320 dp otherwise, plus 40 dp for filters in Games mode. Headers 48 dp and 44 dp. | `C/multiview/MultiviewScreen.kt::MultiviewScreen`; `C/ui/sports/MobileSportsGameStrip.kt::MobileSportsGameStrip` |
| SPORT-39C | Different | **Pane** numbered chips select destination, close alternate streams and leave audio/playback untouched until a choice. | same |
| SPORT-39A | Same | **Add pane**, enabled below four panes, adds new layout slot and targets it. | same |
| SPORT-39B | Same | **Remove selected pane**, enabled above one, removes target and shifts higher pane assignments down. | same |
| SPORT-39E | Different | **Close Sports controls** closes panel. Esc closes streams first, then panel. | same |
| D-SPORT-39H | Different | **Games** returns from stream list without tuning. | same |
| SPORT-39D | Same | **Channels** opens plain channels picker for target. | same |
| D-SPORT-39I | Different | Filter chips show available Sports rows, only in Games view. Selection resets vertical scroll to first row. | same; `C/sports/SportsWatchController.kt` |
| SPORT-39F | Different | Click game tunes top permitted stream into target pane. Long press opens alternatives if lookup accepted; hint **Click a game to play it · press and hold for other streams**. No-stream toast **No stream for this game right now. Press and hold it to see its broadcasts.** Rejected alternate request **No available broadcast for this game right now.** Secondary-click equivalence: **Check on screen**. | same; Desktop string overrides |
| SPORT-39G | Same | Click a stream to tune by key; existing stream marked **PLAYING**. Enter activates focused control. First stream view scrolls to current stream if it is in the list, otherwise its first row. | `C/ui/sports/MobileSportsGameStrip.kt::MobileSportsStreamCard`, `MobileSportsGameStrip` |
| D-SPORT-39J | Different | Empty games **No live games available** — **Your Sports rows appear here when games are live or about to start.** Empty streams **No streams available yet** — **Choose another game or check its broadcasts on the Sports page.** | `C/ui/sports/MobileSportsGameStrip.kt::EmptySportsPicker` |

## Desktop only

### D-SPORT-01 Game and side-channel context menus

**What it's for.** Choose an explicit action without the card's autoplay.
**Opens from.** Secondary click on a game card or a channel in schedule side panel. Escape, outside, or Close dismisses.
**Screenshot.** `desktop-sports-game-context.jpg`, `desktop-sports-side-channel-context.jpg`
**Layout.** Right menu over scrim with action rows. Game title uses spoiler-safe formatter.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-01A | Game details | **View details** | Opens drawer, ignoring autoplay | Game menu |
| D-SPORT-01B | Game inline play | **Play in Sports** | Plays first previewable match in My Sports | LIVE, preview enabled and permitted candidate |
| D-SPORT-01C | Game full screen | **Watch full screen** | Plays matched channel in main player | LIVE with matches |
| D-SPORT-01D | Highlights | **Watch highlights** | Looks for clip and plays if found | POST and `showHighlights` |
| D-SPORT-01E | Reminder | **Remind me** or **Reminder set** | Toggles explicit reminder | Timed non-POST |
| D-SPORT-01F | Channel full screen | **Watch full screen** | Plays selected channel | Side channel menu |
| D-SPORT-01G | Channel inline play | **Play in Sports** | Preview selected feed in My Sports | Preview permitted for channel |
| D-SPORT-01H | Channel game details | **View details** | Opens selected game | Side channel menu |
| D-SPORT-01I | Dismiss | **Close** | Closes only the menu | Either menu |

**States.** No disabled placeholders for absent actions. Playback/lookup outcomes use SPORT-16 and SPORT-28.
**Remote.** Secondary mouse click opens. Up/Down walks rows, Enter acts, Esc returns to opener. No digit/channel keys. Menu-key parity: **Check on screen**.
**Rules.** Playback still validates permissions and waits for preview release; right-click alone never plays.
**Settings that change it.** `showHighlights` on, `videoWindow` on; game autoplay does not remove View details.
**Code.** `D/mui/MuiSports.kt::MuiSportsScreen`; `D/mui/MuiMenu.kt::MuiMenu`; `C/ui/sports/SportsHubParts.kt::playGameHighlights`.

### D-SPORT-02 Sports searches

**What it's for.** Find leagues and known teams, or follow guide names, without navigating every date or league.
**Opens from.** Sports options → Search, or search field in Pick Your Teams drawer.
**Screenshot.** `desktop-sports-search.jpg`, `desktop-sports-follow-search.jpg`
**Layout.** Inline input above hub body; Follow drawer keeps header and replaces results pane while query is nonblank.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-02A | Hub query | **Search games, teams, leagues…** | Types query | Search invoked |
| D-SPORT-02B | Follow phrase | Entered phrase above **Follow a name** | Saves phrase for guide matching | Trimmed query ≥3 characters, not already followed ignoring case |
| D-SPORT-02F | League result | League and sport, **click to browse teams** hint on team leagues | Opens team picker for scheduled team league, otherwise league route | League match; query ≥2 characters |
| D-SPORT-02G | League star | Follow indicator | Toggles league pin | League result |
| D-SPORT-02H | Team result | Team and league | Toggles team follow | Known matching team |
| D-SPORT-02C | Follow query | **Search games, teams, leagues…** | Searches teams independently of current rail; this picker does not return games | Pick Your Teams tab |
| D-SPORT-02D | Follow result | Team name with selected style | Toggles chosen team follow | Matching team; three equal columns |
| D-SPORT-02E | Clear | **Clear search** | Clears search input; shows original pane | Nonempty query |
| D-SPORT-02I | Sport expansion | Sport name and catalogue count | Shows that sport's league rows | Hub query has fewer than two trimmed characters but is not blank |

**States.** Hub results groups **Leagues** and **Teams** only if nonempty; **Browse by sport** for a one-character query. No settled no-results message. Follow drawer shows blank results until search replies; it does not replace the field with a loading or empty label.
**Remote.** Type into field, Tab to controls and Enter to act; Esc on hub clears search and returns to active section. Number keys enter text while in field. Cross-field focus recovery: **Check on screen**.
**Rules.** Hub league search compares name, short name and guide terms, at most 20 leagues. It does not return game cards despite the placeholder. Follow query normalizes, requires two characters, waits 350 ms before search, deduplicates national groups, and scrolls results to start for each change.
**Settings that change it.** League visibility and follows affect the underlying hub; no saved query.
**Code.** `D/mui/MuiSports.kt::MuiSportsScreen`, `SportsPicker.kt::SportsPicker`, `MuiFollowPage.kt::MuiFollowPage`.

### D-SPORT-03 Game channel context menu

**What it's for.** Play, preview, recover archive, or correct a match.
**Opens from.** Secondary click channel, or channel overflow in drawer. Esc returns to drawer.
**Screenshot.** `desktop-sports-channel-context.jpg`
**Layout.** Adaptive sheet/right menu labelled for chosen channel.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-03A | Play | **Play** | Opens selected stream | Non-POST play path |
| D-SPORT-03B | Live station | **Watch live channel** | Tunes live station, not archive | POST |
| D-SPORT-03C | Preview | **Preview on this page** | Starts inline stream | Non-POST and permitted spare preview lane |
| D-SPORT-03D | Archive | **Watch from start** | Opens catch-up at event start | Catch-up match, not PRE |
| D-SPORT-03E | Confirm | **This is the right channel** | Saves a correction, possibly asks scope | Own IPTV |
| D-SPORT-03F | Reject | **Not this channel** | Excludes event/channel pair and closes | Own IPTV |

**States.** Hidden action is omitted, not disabled. Missing archive does not hide live play.
**Remote.** Up/Down, Enter, Esc; callback closes sheet before play or opens next dialog. No channel/digit commands at this surface.
**Rules.** Add-on feeds cannot be saved as playlist match corrections.
**Settings that change it.** Preview capability, source permissions and catch-up availability gate actions.
**Code.** `C/ui/sports/SportsGameScreen.kt::ChannelMenuSheet`, `SportsGameScreen`; `D/mui/MuiGameShared.kt::GameChannelRow`.

### D-SPORT-04 League page

**What it's for.** Show a single league's schedule and table.
**Opens from.** League directory, league header, Tables league/table row, or game Table action. Back returns to the previous route.
**Screenshot.** `desktop-sports-league-page.jpg`, `desktop-sports-league-table.jpg`
**Layout.** League crest/name header, scrollable tabs, then table or card rows. Standings dimensions in SPORT-07.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-04A | Table | **Table** | Shows standings for the selected league/division/conference group | Table support and scores shown |
| D-SPORT-04B | Schedule | **Games** | Shows events | League loaded |
| D-SPORT-04C | Division | **Division** | Restricts table to divisions | Available grouping |
| D-SPORT-04D | Conference | **Conference** | Restricts table to conferences | Available grouping |
| D-SPORT-04E | Overall | **League** | Shows combined league table | Available grouping |
| D-SPORT-04F | Standing row | Team, rank and columns | Opens team sheet | Table has rows |
| D-SPORT-04G | Game card | Event/date/channel excerpt | Opens game or uses autoplay | Schedule has event |
| D-SPORT-04H | Listings | **Event Listings** | Opens source chooser | League can switch listing mode, or has saved override |

**States.** No table: **No table for this competition.** Pending schedule does not show a settled result. Empty schedule: **No games known for the days ahead.**
**Remote.** Enter/click switches tab; arrow/wheel in horizontal strips and scroll in list. Team sheet Back returns to league. No digit/channel actions.
**Rules.** Filter Games to no more than three days back, take up to 80. Hide Scores removes result table, not games.
**Settings that change it.** `hideScores` off; source defaults automatic.
**Code.** `D/mui/MuiSportsPanel.kt::MuiSportsLeague`, `MuiStandingsTable`; `C/ui/sports/SportsLeagueScreen.kt::SportsLeagueScreen`.

### D-SPORT-05 Team roster and athlete detail

**What it's for.** Desktop's adaptive-sheet implementation of the team roster and athlete profile also documented for TV at SPORT-08.
**Opens from.** Team sheet → Players → athlete row. Back unwinds one sheet at a time.
**Screenshot.** `desktop-sports-team-roster.jpg`, `desktop-sports-athlete.jpg`
**Layout.** Adaptive sheet, grouped scroll list; athlete sheet header and source-provided facts.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-05A | Roster opener | **Players** | Loads team roster | Team sheet offers roster |
| D-SPORT-05B | Player row | Position group, jersey, player name and art when available | Opens athlete lookup | Loaded roster |
| D-SPORT-05C | Back | Sheet dismissal | Returns to roster, then team | Child sheet open |

**States.** Spinner precedes results; settled empty **No player roster is available for this team right now.** Rows without a position appear under **Other players**. Athlete header **Player profile**. Missing images/attributes omitted; nested focus recovery: **Check on screen**.
**Remote.** Scroll vertically; select focused player via Enter or click. Escape closes top sheet. No transport/digit actions.
**Rules.** Use league/team/player IDs for lookups; duplicate names are not identities.
**Settings that change it.** Roster metadata is not a score; active profile affects Follow, not athlete facts.
**Code.** `C/ui/sports/SportsGameScreen.kt::TeamSheet`; `SportsPlayersUi.kt` roster and athlete sheets; `C/sports/SportsRepository.kt` roster loading.

### D-SPORT-06 Score Delay shortcut

**What it's for.** Align score display with delayed video.
**Opens from.** Drawer **Score Delay** action; also a full Settings chooser. Back closes chooser without change.
**Screenshot.** `desktop-sports-score-delay.jpg`
**Layout.** Inline mini menu in drawer; full Settings uses modal dialog. Selected row marked.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-06A | Zero | **Off** | 0 second delay | Selector open |
| D-SPORT-06B | 15 | **15 seconds** | 15-second delay | Selector open |
| D-SPORT-06C | 30 | **30 seconds** | 30-second delay (default) | Selector open |
| D-SPORT-06D | 60 | **1 minute** | 60-second delay | Selector open |
| D-SPORT-06E | 120 | **2 minutes** | 120-second delay | Selector open |
| D-SPORT-06F | 180 | **3 minutes** | 180-second delay | Selector open |
| D-SPORT-06G | 300 | **5 minutes** | 300-second delay | Selector open |

**States.** Action not shown when scores hidden. No spinner, not a network write.
**Remote.** Click/Enter saves selected value and closes menu. Up/Down moves focus; Esc closes menu first. Digits aren't a shortcut.
**Rules.** Store per profile; applies to presentation, not underlying event/record/reminder start time.
**Settings that change it.** `scoreDelaySeconds` 30; `hideScores` off.
**Code.** `D/mui/MuiGamePage.kt::MuiGamePage`; `C/sports/SportsScoreDelay.kt`; `C/ui/LiveTvSettingsPage.kt` Sports block.

### D-SPORT-07 Extra game tabs

**What it's for.** Show separate sections instead of folding all extras into Overview.
**Opens from.** Desktop game drawer tab strip. Esc closes drawer; click a neighbour changes tab.
**Screenshot.** `desktop-sports-game-timeline.jpg`, `desktop-sports-game-stats.jpg`, `desktop-sports-game-videos.jpg`
**Layout.** Channel drawer's standard content inset and scrollbar, tabs after Win Chance; result tabs after known tabs.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-07A | Timeline | **Events** | Shows provider moments in match order, side and time | Non-PRE with incidents and visible scores |
| D-SPORT-07B | Stats | **Stats** | Compares sides under **Team stats** | Comparisons available, visible scores |
| D-SPORT-07C | Lineups | **Line-ups** | Shows names and player roles by side | Lineups available |
| D-SPORT-07D | Videos | **Replays & highlights** | Opens the video list; click a row to resolve playback | Non-POST in the Modern game renderer with at least one replay/video row after **Show highlights** and **Show condensed games** filtering. If scores are hidden, show the video kind rather than the original title. |
| D-SPORT-07E | Fight card | **Fight card** | Lists bouts | UFC |
| D-SPORT-07F | Matches | **Matches** | Shows event entries | Tennis standings, visible scores |
| D-SPORT-07G | Leaderboard | **Leaderboard** | Shows ordered entries | Golf standings, visible scores |
| D-SPORT-07H | Results | **Results** | Shows event entries | Other result standings, visible scores |

**States.** Unavailable extras omit tab rather than showing empty results. UFC Fight card remains accessible, without hidden outcome details.
**Remote.** Click tab or focus with arrows; tab participates in horizontal scrolling. Click/Enter on video row plays it. Esc returns from video via main player, then from drawer.
**Rules.** Tab label changes can invalidate saved selection; use Watch as fallback. Replays are not the same source as event extras videos.
**Settings that change it.** Hide Scores, default off.
**Code.** `D/mui/SportsGameExtras.kt::modernGameTabs`, `modernTabKinds`, `timelineTab`, `statsTab`, `lineupsTab`; `C/ui/sports/SportsExtrasUi.kt::gameExtrasTabs`.

### D-SPORT-08 Game Alerts and first-follow offer

**What it's for.** Set notification preferences and explain when OS delivery is blocked.
**Opens from.** Quick or full settings → Game Alerts. Offer comes from first qualifying team follow on client. Back closes lead chooser or offer first, then sheet.
**Screenshot.** `desktop-sports-game-alerts.jpg`, `desktop-sports-alert-lead.jpg`, `desktop-sports-alert-offer.jpg`
**Layout.** **Game Alerts** title, optional permission block, settings group; 12 dp group gaps, lead choices in separate dialog with 6 dp row gaps.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SPORT-08A | Permission | **Turn on** next to “Notifications are off for Nuvio + IPTV, so game alerts can't show.” | Calls platform notification settings | Permission status false |
| D-SPORT-08B | Starting | **Remind Me About My Teams** | Toggles `remindMyTeams`. “A notification before each game of a team or league you follow (games you tap Remind me on always get one)” | Sheet open |
| D-SPORT-08C | Lead | **How early** | Opens lead chooser | Sheet open |
| D-SPORT-08C1 | Lead 0 | **At the start** | Save 0 minutes | Lead chooser |
| D-SPORT-08C2 | Lead 5 | **5 minutes before** | Save 5 minutes | Lead chooser |
| D-SPORT-08C3 | Lead 10 | **10 minutes before** | Save 10 minutes | Lead chooser |
| D-SPORT-08C4 | Lead 15 | **15 minutes before** | Save 15 minutes (default) | Lead chooser |
| D-SPORT-08C5 | Lead 30 | **30 minutes before** | Save 30 minutes | Lead chooser |
| D-SPORT-08C6 | Lead 60 | **60 minutes before** | Save 60 minutes | Lead chooser |
| D-SPORT-08C7 | Dismiss lead | **Cancel** | Closes without change | Lead chooser |
| D-SPORT-08D | Notification open | **Open the game from the reminder** | Toggles effective play-on-open. “Tapping a reminder plays the channel showing the game straight away (when one is sure), instead of opening the game's page” | Sheet open |
| D-SPORT-08E | Scoring | **Scoring Alerts** | Toggles `scoringAlerts`. “A notification when a team you follow scores and when the game ends, and the live score at the top of your screen while they play. Leagues you follow get scoring alerts too. For leagues in high-scoring sports like basketball, only the final score.” | Sheet open and scores visible |
| D-SPORT-08E1 | Scoring blocked | **Scoring Alerts** with “Scores are hidden (Sports settings), so there are no score alerts” | Disabled; does not overwrite saved setting | Scores hidden |
| D-SPORT-08F | Offer dismiss | **Not now** | Declines one-time offer | Offer present |
| D-SPORT-08G | Offer accept | **Turn on** | Accepts offer and requests notifications | Offer present |

**States.** Offer title **Get alerts for [team]?** Body **A notification before each game, and when they score, with the live score at the top of your screen while they play.** The shared **Alerts on time** permission row is not rendered: Desktop reports exact scheduling available, with app running. Native OS presentation and notification click interaction by platform: **Check on screen**.
**Remote.** Tab/arrows move focus; Enter activates; Esc dismisses, equivalent to Not now on offer. No shortcut digits.
**Rules.** Lead radio saves and closes. Score visibility gates alerts; an explicit game reminder still schedules with **Remind Me About My Teams** off; it needs a real start time and the alarm still drops an event more than 10 minutes past start.
**Settings that change it.** `remindMyTeams` on, `remindMinutes` 15 minutes, `scoringAlerts` off, `phoneReminderPlays` absent → `autoSwitch` off.
**Code.** `C/ui/sports/GameAlertsUi.kt::GameAlertsRow`, `GameAlertsSheet`, `GameAlertsOffer`; `C/sports/GameAlerts.kt`; `D/record/RecordingPlatform.desktop.kt::canScheduleExact`, `notifyReminder`.

## Route, panel and dialog inventory

| Entry family | Reachable Sports surfaces | IDs |
|---|---|---|
| Sports navigation | My Sports, All Events, day/sport/UFC filters, game and league context, spotlight, event side panel, top-bar toggles/order, Sports options, Search | SPORT-01–05, SPORT-32, SPORT-35, D-SPORT-01–02 |
| League navigation | League directory, Tables, league games/table/group selector, team sheet, Players and athlete sheet | SPORT-06–08, D-SPORT-04–05 |
| Follow | Pick Your Teams, Following/search, Arrange My Sports, Edit League List/order, add name/exclusion prompts, Event Listings | SPORT-09–11, D-SPORT-02 |
| League Networks | Drawer, programme preview, options/copies and station picker | SPORT-12–13 |
| Game | Drawer, channel/replay tabs and empty states, Overview, Form, Table, Match Info, Top Players, Chances, extra tabs, related games, preview and UFC banner | SPORT-14–20, SPORT-27, SPORT-33, D-SPORT-07 |
| Game channel/recording | Sort/recheck, Channel Order entry, context, Fix channel, channel picker, save scope, region, preferred groups, recording setup, finished-game station picker | SPORT-21–26, D-SPORT-03 |
| Playback | Autoplay/finding, notification open, goal popup, score pins, channel score/corner card, Sports Multiview games and streams | SPORT-28–31, SPORT-39 |
| Sports settings | Quick settings, full settings, match design, region, score delay, autoplay count, channel checks, Game Alerts/lead/offer, clear fixes | SPORT-36–38, D-SPORT-06, D-SPORT-08 |

TV-only landing/shelf, countdown, and saved-link inventory are marked missing above. General Add-ons, Live TV, player, recording library and Multiview surfaces are destinations, not duplicated in this Sports reference.
