# Sports — Android TV

Reference for `e048e94c7`. Kotlin paths below are relative to `app/src/main/java/com/nuvio/tv/`; English resources are `app/src/main/res/values/`. A **guide** is the electronic programme guide (EPG). **IPTV** here means channels in the viewer's Live TV playlists. An **add-on** can supply live streams or on-demand video independently of IPTV. A **follow** saves interest in a team, league or name; it is not the same as enabling a league in the schedule. **Catch-up** is the playlist's archive, not a local recording.

Use the existing [scale, fonts, colours and focus reference](../../modern-interface/spec.md#units-and-scale), [design tokens](../../modern-interface/tokens.json) and [Sports visual reference](../../modern-interface/sports.md). Those describe the 1.2.0 captures, not every branch below. Follow this page for newer behaviour. Dimensions are design dp and sp, not physical pixels. Use the [Live TV guide](../../modern-interface/live-tv.md#guide) and [player](../../modern-interface/player.md#scores-and-game-information) specs for the surrounding playback controls.

### SPORT-01 Sports hub and toolbar

**What it's for.** Enter Sports and choose a view without changing the list on mere focus.

**Opens from.** Sports navigation item, or an app entry carrying an event and optional source (e.g. Calendar, Home, Live TV or On Demand). The first visit opens the team picker; a direct game entry opens the event. Back closes the active child first. At the hub Back opens the side menu; returning from a game restores the opener when available.

**Screenshot.** `tv-sports-hub.jpg`

**Layout.** Use the [Sports top bar](../../modern-interface/sports.md#top-bar): fixed left and right, scrollable sport icons in the middle, app clock at the end.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-01A | My Sports | **My Sports** | OK opens followed rows; hold OK opens **Top bar** | Always |
| SPORT-01A2 | All Events | **All Events** | OK clears sport/league filters and opens schedules; hold OK opens its shortcut menu | Shortcut not hidden |
| SPORT-01A3 | Network browse | **League Networks** | OK opens the network list | Always |
| SPORT-01B | Sport | Localized sport name when selected; sport icon | OK selects sport and resets league; hold OK opens its reorder menu | Sport active and not hidden |
| SPORT-01B2 | UFC | **UFC** | OK opens UFC landing; hold OK opens shortcut options | UFC shortcut visible |
| SPORT-01C | Tables | **Tables** | OK replaces main body with standings | Toolbar |
| SPORT-01C2 | Spoilers | **Hide Scores**; **Show Scores** while hidden | OK toggles spoiler state | Toolbar |
| SPORT-01C3 | Multiview | **Multiview** | OK prepares Sports candidates and opens Live TV Multiview | Toolbar |
| SPORT-01C4 | Follow | **Follow** | OK opens Pick Your Teams | Toolbar |
| SPORT-01C5 | Settings | **Sports settings** | OK opens full Sports Settings | Toolbar |
| SPORT-01D | Clock and notice | Local app time; stale scores or matching notice | Status only | Stale notice takes priority over matching |

**States.** Default to My Sports when follows exist, otherwise All Events. Initial day is Today. Keep the previous prepared page only for the same profile and compatible query. No separate Sports sign-in screen. Playlist connection and locks affect play, not the score catalogue.

**Remote.** Left/right, OK; only middle scrolls. Hold Back with active in-page video and no child to go full screen. Media Play/Pause controls the Sports window. Back from direct game entry can return to the invoking route.

**Rules.** Use stable event IDs; a selected card may move sections as its state changes. Score freshness warning at 10 minutes; preserve return IDs for game and replay, not row numbers.

**Settings that change it.** `showInSidebar` on; `hideScores` off; toolbar order and hidden items local (`MuiOrder`); app clock format and interface size.

**Code.** `livetv/mui/MuiSports.kt::MuiSportsScreen`, `latestCopy`, `MuiOrder`, `ReturnFocusTo`; `livetv/sports/SportsScreen.kt::SportsLaunch`; `livetv/sports/SportsHost.kt::SportsHost`.

### SPORT-02 My Sports

**What it's for.** A spotlight and schedule for things the viewer follows.

**Opens from.** My Sports pill or initial hub view with follows. Back follows SPORT-01.

**Screenshot.** `tv-sports-my-sports.jpg`

**Layout.** [My Sports geometry](../../modern-interface/sports.md#my-sports). The hero and optional table share the top, then horizontal rows in a vertical list. The first row is **Live and today** when nonempty; **Upcoming** starts after today's games. Followed rows and the follow action follow.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-02A | Spotlight | Status, score or VS, league, title, latest scoring and broadcast/match hint | Opens that game | A hero exists and no replacing preview |
| SPORT-02B | Mini table | Relevant group cut, up to five teams, relevant stat (e.g. streak); shade game/followed teams | Context, not the full table picker | Table data exists and scores visible |
| SPORT-02C | Schedules | Current/next game initially; older games to its left; last-result pill in heading | Select game, or league shortcut where offered | Nonempty rows |
| SPORT-02D | Follow | **Follow more**; first-use follow affordance | Open Pick Your Teams | As appropriate |

**States.** **Follow teams and leagues to build My Sports** and **Their games, results and tables show up here.** when empty of follows. Missing data leaves out the affected table, card, row or hint. While playing, the spotlight can become SPORT-27. Spoiler hiding removes scores/table; result pills retain abbreviations only.

**Remote.** Up/down between rows, left/right within a row. Back from earlier games restores live/next position before leaving the row. OK opens; hold OK opens details on LIVE if **Game Autoplay** is not **Off**. Otherwise it tries the highest-score match: open details if no match or POST; use full screen if **Video Window in Sports** is off; otherwise use the window.

**Rules.** Let the spotlight settle 450 ms after focus when scrolling stops. Keep team/league row identity and current scroll on updates. The spotlight uses one banner and a separate five-team standings cut only when table data exists and scores are visible. A playing preview replaces the spotlight; the game shelves stay below it. Don't replace Today with the next match day.

**Settings that change it.** Follows and `order` in `sports_mine`, `hideScores` off, `videoWindow` on, `plainGameRows` and `jumpBetweenCards` off.

**Code.** `livetv/mui/MuiSports.kt::MyRows`, `LastResultPill`, `SportsHighlight`, `useGameStrip`; `MuiMySports.kt` spotlight/table composables; `livetv/sports/SportsRows.kt` row construction.

### SPORT-03 All Events, sport and league schedules

**What it's for.** Browse a date across leagues, one sport, or one competition.

**Opens from.** All Events, sport icon, league tile, My Sports league or directory. Table link selects the league in Tables. Back closes children, then follows SPORT-01.

**Screenshot.** `tv-sports-all-events.jpg`

**Layout.** [Schedule and side column](../../modern-interface/sports.md#all-events-and-sport-pages), [league heading](../../modern-interface/sports.md#league-page-and-all-leagues). The date strip sits above the games, not above the right panel. Football can place league circles before games; other sports can put Highlights & recaps and league tiles below.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-03A | Dates | **Yesterday**, **Today**, **Tomorrow**, or **[short weekday/date]** | Set local calendar day | Always; −7 to +7 inclusive |
| SPORT-03B | Sections | **Live matches**, **This week**, **Upcoming events**, **Finished** | Browse event cards | Nonempty groups only |
| SPORT-03C | League entry | **[league]** | Opens that league | No league selected and the page has leagues; first seven circles for Football, tiles for other sports |
| SPORT-03C2 | Directory | **See all** | Opens league directory | Football circles, after the last league |
| SPORT-03C3 | Directory | **All leagues** | Opens league directory | Non-Football **Leagues** section, above the tiles |
| SPORT-03D | League heading | Name, sport, optional Table | Open table picker on that league | League-specific view |

**States.** When no rows and the selected league is still pending, **Loading scores…** (up to 20 seconds). If settled and a sport is selected, **No [sport or league] matches** above the selected date written `EEEE d MMMM`. Otherwise use the feed problem (for example, **Couldn't reach the scores service ([reason]). Showing what was saved.**), or **No [league] matches** on a league view, or **Nothing on for this day**. Keep saved scores through a failed fetch.

**Remote.** Focus enters on leading game when available; dates select with OK. Left/right stops at a row end; Jump Between Cards changes movement to a single jump. Focus updates the details after settle; OK can invoke live autoplay and hold OK can play in the window. No match or a finished game: details instead.

**Rules.** Upcoming soonest first; exclude a timed event still marked upcoming more than 3 hours after start. Filter by sport/league and local day; Fighting uses start day. Only Games on My Channels does not remove followed teams. No silent date switch on an empty league day.

**Settings that change it.** `region` automatic, `hiddenLeagues` and `leagueOrder` empty, `onlyOnMyChannels` off, `jumpBetweenCards` off; listing-source choices SPORT-11.

**Code.** `livetv/mui/MuiSports.kt::Sections`, `DayPills`, `LeagueHeader`, `sportsHoldTarget`, `useGameStrip`; `livetv/sports/SportsRepository.kt::dayStart`, `activeLeagues`.

### SPORT-04 Match cards and design chooser

**What it's for.** Identify a game at a glance and pick the artwork style.

**Opens from.** Rows on SPORT-02/03; design prompt once per profile after first follow picker or on later hub entry, unless returning to/opening a game. Back or close dismisses chooser; card activation opens or plays the game.

**Screenshot.** `tv-sports-card-states.jpg`, `tv-sports-card-design.jpg`

**Layout.** [Match cards, colours and art](../../modern-interface/sports.md#match-cards). 200 × 110 artwork with radius 15, then one-line caption and metadata. Same display order for crests, title and score: home first for football, rugby, cricket, Australian rules and handball; otherwise away first. Use the sport's actual order, not provider field order.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-04A | Badge | PLAYING, LIVE, result or start label | Gives state, not a separate button | In that priority; both results must exist and be visible |
| SPORT-04B | Artwork | Event image if available, else team art or league/tournament art with text | Opens card; art-only focus ring | Always; initials fallback, tennis uses names |
| SPORT-04C | Footer | Date when not today, shortened first matched channel, +N | Metadata only | Each field independently optional |
| SPORT-04D | Reminder mark | Bell | Indicator only | Event has explicit reminder |
| SPORT-04E2 | Style choice | **Split** | Focus previews; OK saves `split` and closes; fresh default | Style chooser; first |
| SPORT-04E | Style choice | **Gradient** | Focus previews; OK saves `color_fade` and closes | Style chooser; second |
| SPORT-04E4 | Style choice | **Stacked** | Focus previews; OK saves `stacked` and closes | Style chooser; third |
| SPORT-04E5 | Style choice | **Tiles** | Focus previews; OK saves `tiles` and closes | Style chooser; fourth |
| SPORT-04E3 | Spoilers | **Show Scores** | OK immediately toggles score visibility in Sports and the samples | Style chooser; lower right |

**Style dialog.** **Pick your game card style** — **You can change this anytime in Sports settings.** The 1040 dp dialog has four 232 dp examples (radius 20 dp, inset 11 dp, art height 115 dp, 19 sp labels); 20 dp below is the **Foxes at Tridents** sample with an 18 dp gap to the 190 dp **Show Scores** switch. Initial focus is the active style; Left/Right changes preview, OK saves, Down moves to Show Scores, Back keeps the previous design. Closing onboarding marks it shown, even on Back. Old `gradient`, `ghost`, `studio` and unknown IDs display Split; the current Gradient ID is `color_fade`. The released visual reference calls **Gradient** the default; in this revision, the default is **Split**. `MuiStylePicker.kt::MuiStylePicker`; `MuiCardMath.kt::CardStyle.of`; `MuiSports.kt::MuiSportsScreen`.

**States.** PRE = not started; LIVE = on now; POST = finished; OFF = cancelled/postponed/etc. A fight whose only time is midnight keeps its date, omits the time badge. A missing/hidden POST score never produces a zero; use the start label fallback. The current branch also has `finishedCardLabel` for no-score events. No separate art error tile.

**Remote.** Card OK opens details unless LIVE and autoplay is on. Hold OK on LIVE with autoplay on opens details; otherwise it starts the highest-score match in the window (full screen if the window is off), or opens details for POST or when no match exists. D-pad cycles choices in picker and OK applies; Back marks the prompt answered without changing style.

**Rules.** Current `SportsSettings.cardDesign` default is `split`, unlike the published 1.2.0 design notes. Read persisted styles through `CardLook`; retired and unknown IDs are not chooser options. Keep spoiler mode consistent across badges, event artwork and captions; title/feed text that is not structurally tagged as a score is not necessarily spoiler-free.

**Settings that change it.** `cardDesign` split, `hideScores` off, `plainGameRows` off; `sports_mine.cardStyleAsked` initially false.

**Code.** `livetv/mui/MuiSports.kt::MuiMatchCard`, `finishedCardScore`, `finishedCardLabel`, `shortChannelName`; `MuiCardMath.kt::CardLook`; `MuiSports.kt::MuiSportsScreen` style handlers; `livetv/sports/SportsModels.kt::Sport.homeFirst`.

### SPORT-05 Schedule side panel

**What it's for.** See details without opening the full game drawer.

**Opens from.** Focus a card on SPORT-03; follows that selection. Back stays with the schedule unless a child or full player is active.

**Screenshot.** `tv-sports-event-side-panel.jpg`

**Layout.** [Right details column](../../modern-interface/sports.md#all-events-and-sport-pages) and `MuiSportsPanel`: gradient score band above title/status and broadcasts or playable rows.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-05A | Score band | Time, LIVE or final state, score or VS, league | Context | Event selected |
| SPORT-05B | Context | On N of your channels · Hold OK to watch it here; or TV names, table/ON YOUR CHANNELS | Shows what hold OK will do | When data exists |
| SPORT-05C | Playback | Latest scoring, Watching on, alternate feeds | See/change current video | Window playing this game; score line obeys hide setting |

**States.** **Move over a game to see it here.** with no focusable game. **No table for cup games, so the channels show here instead.** appears below the matching-channel card when the table is absent, scores are visible, the league is known and fails the table test, and at least one feed is matched. This copy is not limited to football. A pregame channel line says **Shows it at [time]** when the feed has matching evidence or no current programme or its programme starts at most 30 minutes before the event; otherwise **Something else on now: [programme]**. Preview remains black or absent until attached; not a no-stream error.

**Remote.** Left column controls selection; hold OK triggers play subject to eligibility. Back exits preview/child before leaving Sports.

**Rules.** First game is fallback before highlighting; keep wall-clock data and score display delay separate. A match is an estimate until checked.

**Settings that change it.** `videoWindow` on, `hideScores` off, `scoreDelaySeconds` 30.

**Code.** `livetv/mui/MuiSports.kt::Sections`, `holdPlay`; `MuiSportsPanel.kt::MuiSportsSidePanel`, `PanelScoreBand`.

### SPORT-06 All leagues and league options

**What it's for.** Browse competitions; pin/reorder follows without conflating this directory with Edit League List.

**Opens from.** All leagues / See all from a sport or league route. Hold OK on a league for options. Back dismisses the menu before the directory.

**Screenshot.** `tv-sports-leagues.jpg`, `tv-sports-league-options.jpg`

**Layout.** [Directory layout](../../modern-interface/sports.md#league-page-and-all-leagues). Football groups by top, cups, domestic, women's, then expandable all competitions. Outside Football, the directory uses the selected sport’s league groups and omits empty groups.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-06A | League row | Flag/globe and name | Open league; UFC opens UFC route | In catalogue group |
| SPORT-06B | All competitions | **Show all competitions** | Expand lists by country without repeated featured items | Football |
| SPORT-06C | Previous position | **Move left** | Moves selected league one earlier in My Sports | League options; not first |
| SPORT-06C2 | Next position | **Move right** | Moves selected league one later in My Sports | League options; not last |
| SPORT-06C3 | Pin | **Pin [league]** | Adds whole-league row without changing team follows | Not pinned and not already followed as a whole |
| SPORT-06C4 | Unpin | **Unpin [league]** | Removes league pin | Pinned |
| SPORT-06C5 | Stop following | **Stop following [league]** | Removes whole-league follow and shows [league] removed | Whole-league follow, not just a team from it |
| SPORT-06C6 | Inherited league | [league] comes from a team you follow · Unfollow the team to remove it | No change on OK | Not pinned or followed as a whole, but already present from followed team |

**States.** Omit empty groups. Inherited leagues stay because a team is followed. No auth gate for the directory.

**Remote.** OK opens, hold OK for options. Up/down group traversal. Move actions have edge limits.

**Rules.** Use stable league IDs and row keys, not localized labels. Keep pin distinct from hidden/on state.

**Settings that change it.** `region`, `hiddenLeagues`, `leagueOrder`; follow `pins`, `leagues`, `order`.

**Code.** `livetv/mui/MuiLeagueList.kt` directory and football group functions, `MuiFootballMenu.kt`; `MuiSports.kt::MuiSportsScreen`, `moveLeagueRow`.

### SPORT-07 Tables

**What it's for.** Browse standings for competitions.

**Opens from.** Trophy utility or league Table link. Back closes team card first, then returns to the Sports hub/side navigation.

**Screenshot.** `tv-sports-tables.jpg`

**Layout.** [Tables geometry](../../modern-interface/sports.md#tables). League selector first; name, group label, column headers and rounded team rows; zone stripe and crest when available.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-07A | Selectors | League badge and selected state | Select a table; hold opens league options | Leagues from followed teams, pins and followed leagues that pass the table test below; when none, up to 30 active leagues that pass it; an explicitly requested known league is prepended if absent |
| SPORT-07B | Team row | Rank, crest/name, up to eight feed-selected columns | Opens team card | Standings rows |

**States.** **Follow a team or a league and its table shows here.** if no choices. **Getting the [league] table…** while request pending. **Couldn't get this table right now. It'll try again when you come back.** if request settled without data but the league passes the table test; otherwise **No table for [league]**. Suppress standings with **Hide Scores**.

**Remote.** Left/right on league selector, OK selects; up/down through rows, OK opens team. Focus is not selection.

**Rules.** Use the currently selected league if it is in the displayed list, otherwise the first item. Followed/pinned list comes first, with fallback at most 30 active leagues. Reject a league with a recent no-table response, a negative support cache, or guide-only listings. TheSportsDB leagues must not be event-only; ESPN leagues need a path other than `cricket/panel`. Event leagues require a supported racing table. Non-event golf, tennis, fighting, wrestling, darts and snooker are excluded. Use the feed’s column order and group names. Table-support cache: positive 30 days, negative 7 days, a current null table can suppress attempts for 12 hours.

**Settings that change it.** `hideScores` off, active leagues and follows.

**Code.** `livetv/mui/MuiSports.kt::tableChoices`, `MuiTables`; `livetv/sports/SportsRepository.kt::mayHaveTable`, `standings`, `loadTableSupport`.

### SPORT-08 Team card

**What it's for.** See a team's rank/form and get to its live or next game.

**Opens from.** A standings row. Back closes the card; selecting its game replaces it with the game drawer.

**Screenshot.** `tv-sports-team.jpg`

**Layout.** Team identity followed by available table/form and game pieces. The dialog is 560 dp wide. Its 72 dp gradient header has 16 dp side padding, a 46 dp crest and 12 dp gap. Back from an athlete profile returns to the roster, Back from the roster returns to the team card.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-08A | Follow | **☆  Follow**, or **★  Following** | Toggles the team follow | Main team card |
| SPORT-08B | Game detail | **Game info** | Opens the first live game, otherwise the earliest upcoming game | Either game exists |
| SPORT-08C | Live play | **▶  Watch now** | Plays the live game through the caller | First live game has a match |
| SPORT-08D | Reminder | **🔔  Remind me**, or **🔔  Reminder set** | Toggles explicit reminder | No live game with a match, and the earliest upcoming game has a real time |
| SPORT-08E | Schedule | **All their games** | Replaces team summary with the game list | At least one supplied game |
| SPORT-08F | Roster | **Players** | Replaces team summary with roster | Roster returned |
| SPORT-08G | Athlete | **[player]** | Opens athlete detail | Roster row |
| SPORT-08H | Drill-down back | **‹  Back** | Returns from player detail to roster, roster to team, or all games to team | One row per drill-down screen |

**States.** **Getting their games…** until response; **No games of theirs known right now.** when response has no live, past or upcoming game. **NOW** heads the first live game; **LAST [N]** heads at most three newest completed games, only when scores are visible; **NEXT** heads the earliest upcoming game. Reminder notice **We'll remind you before it starts** or **Reminder cancelled**. Omit standings stats when hidden or unavailable.

**Remote.** Up/Down through the summary and action area; Left/Right between adjacent actions; OK activates. After 120 ms focus goes to the first action, prioritizing **▶  Watch now** or the reminder, then follow. In roster, OK on a player opens detail. System Back closes athlete detail or roster before the team card; from all games, use **‹  Back** to return to the card (system Back dismisses the dialog).

**Rules.** Resolve by table league/team, then reuse the same follow state and game ID as elsewhere.

**Settings that change it.** `sports_mine.teams`; `hideScores` off.

**Code.** `livetv/mui/MuiSports.kt::MuiSportsScreen` (`tableTeam`), `MuiTables`; `livetv/sports/SportsRepository.kt::teamFor`; `livetv/sports` `TeamCard`.

### SPORT-09 Pick Your Teams and Following

**What it's for.** Follow individual teams, a whole competition or a name looked for in your guide.

**Opens from.** Follow utility, first visit, empty My Sports or Teams and Leagues I Follow settings. Close/Back returns to caller; closing first visit marks setup done.

**Screenshot.** `tv-sports-pick-teams.jpg`, `tv-sports-following.jpg`

**Layout.** [Follow pane geometry](../../modern-interface/sports.md#pick-your-teams-and-edit-league-list). Header tabs/close, 250 dp rail, 26 dp gap, right pane; 4 team columns at normal width.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-09A | Rail | **Following**, then **[sport]**, with counts | Change scope | Always |
| SPORT-09B | Leagues | 44 dp pills | Pick league to see teams | Sport picked |
| SPORT-09C | Whole league | **Follow every game** or **Following every game** | Toggle whole-league follow | League selected |
| SPORT-09D | Team grid | Crests, team names, star or plus | Toggle corresponding team | Teams loaded |
| SPORT-09E | Following groups | TEAMS · N; LEAGUES · N; NAMES · N; SUGGESTED FROM YOUR LEAGUES | Unfollow or add a suggestion | Nonempty groups |
| SPORT-09F | Guide name | **Follow a name** | Opens name input | Following or event/guide league |
| SPORT-09F2 | Exclusions | **Exclude titles…** | Opens excluded titles menu | Following pane or the name/title row in an event or guide-only league |
| SPORT-09F3 | Switch to team picker | **Pick Your Teams** | Selects picker tab | Header |
| SPORT-09F4 | Switch to league editor | **Edit League List** | Selects visibility tab | Header |
| SPORT-09F5 | Dismiss | **Close** | Closes follow page | Header |

**States.** **You don't follow anything yet. Pick a sport on the left, then a league and its teams.**; **Loading teams…**; **No teams to pick here. Follow every game instead.**

**Remote.** Rail then right pane, arrows through grid, OK toggles. Removing an item transfers focus to next valid item; Back dismisses the child before the follow page.

**Rules.** Wait 300 ms before replacing league team data. Following team can bring in related competitions; a league enabled for schedules isn't followed just for being on. Follow state supplies My Sports and Calendar.

**Settings that change it.** `sports_mine.teams`, `pins`, `leagues`, `words`, `setUp`, all initially empty/false; `region` automatic.

**Code.** `livetv/mui/MuiFollowPage.kt::MuiFollowPage`, `TeamsPane`, `FollowingPane`, `FollowingList`, `toggleWhole`; `livetv/sports/SportsRepository.kt::toggleTeam`, `activeLeagues`.

### SPORT-10 Edit League List and order menu

**What it's for.** Choose which leagues appear and in what order, without discarding follows.

**Opens from.** Follow header tab, All Events hold menu, or Arrange My Sports from Settings as wired by its caller. Back closes reorder menu, then follow pane.

**Screenshot.** `tv-sports-edit-leagues.jpg`, `tv-sports-league-order.jpg`

**Layout.** Same follow rail. [Edit League List](../../modern-interface/sports.md#pick-your-teams-and-edit-league-list) gives the 58 dp rows and switch geometry.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-10A | Enable all | **Turn all on** | Enable each league in this sport | Sport selected |
| SPORT-10A2 | Disable all | **Turn all off** | Disable leagues except those kept by follows | Sport selected |
| SPORT-10A3 | Status | **[N] of [N] on** | Counts enabled, not selectable | Sport selected |
| SPORT-10B | League switch | **[league]**; **Following** when the league is included through a follow; otherwise **From your guide** for a guide-only league | Toggle inclusion | Followed leagues protected from bulk off |
| SPORT-10C | Reorder | **Order in Sports**: **Move up** or **Move down** | Move one slot, bounded by list ends | Hold league row |

**States.** **Leagues that are on show up in Sports. Hold OK to move one.**; no made-up leagues when none available.

**Remote.** OK toggles; hold for reorder, Back restores list.

**Rules.** Hiding doesn't erase a feed or player match; it changes Sports catalogue visibility. Saved order sorts the leagues within a sport in Edit League List; moving a My Sports row changes the separate My Sports row order.

**Settings that change it.** `hiddenLeagues` and `leagueOrder` initially empty; followed leagues remain on.

**Code.** `livetv/mui/MuiFollowPage.kt::LeagueListPane`, `LeagueSwitchRow`, `MuiSwitch`; `livetv/sports/SportsCatalog.kt::shown`; `livetv/sports/SportsRepository.kt::activeLeagues`.

### SPORT-11 Guide names, excluded titles and Event Listings

**What it's for.** Let a viewer find programmes by name, suppress unwanted guide titles, and decide which feed makes a league's cards.

**Opens from.** Following pane, or a league’s name/title row in Pick Your Teams for event and guide-only leagues. Back closes the editor or input first.

**Screenshot.** `tv-sports-guide-names.jpg`, `tv-sports-excluded-titles.jpg`, `tv-sports-listing-source.jpg`

**Layout.** Right pane's names/title buttons open a child over the pane. Event Listings choices are an inline row under the selected league.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-11A | Guide name opener | **Follow a name** | Opens text prompt | Following or event/guide league |
| SPORT-11A2 | Guide name field | **A player, driver, fighter or team** | Types match phrase | Follow a name prompt |
| SPORT-11A4 | Submit name | **OK** | Saves a nonblank name and closes prompt | Name prompt |
| SPORT-11A5 | Cancel name | **Cancel** | Closes without adding | Name prompt |
| SPORT-11A3 | Saved name | The saved phrase | Press OK in Following to remove it | Followed phrase exists |
| SPORT-11B | Exclusion opener | **Exclude titles…** | Opens Excluded guide titles menu | Following or event/guide league |
| SPORT-11B2 | Add | **Add a title…** | Opens Exclude a title prompt | Excluded guide titles menu; first row |
| SPORT-11B3 | Saved title | The saved phrase | Opens this title's options | One row per saved phrase, after Add a title… |
| SPORT-11B4 | Edit | **Edit** | Opens Edit excluded title with current phrase | Selected title menu; first row |
| SPORT-11B5 | Remove | **Remove** | Removes the current phrase; returns to list | Selected title menu; second row |
| SPORT-11B6 | Phrase entry | **Programme title or phrase** | Edits candidate phrase | Add or Edit prompt |
| SPORT-11B7 | Submit exclusion | **OK** | Stores replacement or addition | Add or Edit prompt |
| SPORT-11B8 | Cancel exclusion | **Cancel** | Closes input without editing phrase | Add or Edit prompt |
| SPORT-11C | Schedule | **Scheduled events** | Save schedule-only cards | Event Listings visible |
| SPORT-11C2 | Guide | **TV guide listings** | Save guide-only cards | Event Listings visible |
| SPORT-11C3 | Both | **Both** | Save both card feeds | Event Listings visible |

**States.** **Excluded guide titles** — **Hide Sports Hub listings whose guide title contains one of these phrases.** With no saved exclusions, only **Add a title…** is listed. **Event Listings** — **Choose the event cards shown for this league. Scheduled events come from the sports feeds; TV guide listings are extra events found in your guide. Your guide still helps find channels for scheduled events. Names you follow remain included.** No explicit override uses the league default; names you follow remain included after choosing any of the three modes. Input cannot save empty text. The exclusion editor suppresses guide titles, not fixture-feed scores.

**Remote.** OK opens input/toggles, Back cancels or closes, focus returns to triggering row.

**Rules.** Keep original display text and normalized matching separate. Saved choice affects the card feed, not whether a game can look up a channel. Keep broadcast details from matched feeds where available.

**Settings that change it.** `sports_mine.words`, `excludedGuideTitles`, `listingSources`, initially empty.

**Code.** `livetv/mui/MuiFollowPage.kt::NamesAndTitles`, `ExcludedTitles`, `ListingSourceRow`, `FollowingList`; `livetv/sports/SportsEventListings.kt`, `SportsGuideTitleExclusions.kt`.

### SPORT-12 League Networks

**What it's for.** Browse recurring sports networks rather than individual events.

**Opens from.** League Networks in the toolbar. Back closes its picker/menu then returns to Sports.

**Screenshot.** `tv-sports-networks.jpg`

**Layout.** [Network list and preview](../../modern-interface/sports.md#league-networks): 560 dp list with preview or 760 without; 28 dp to details, 16:9 preview, 8 dp row gaps.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-12A | Network row | Initials, network name, current/next programme, +N copies | Preview, full screen if already playing/preview disabled, or manual picker if unmatched | Catalogue tile |
| SPORT-12B | Right preview | Black until video, PLAYING indicator, programme context | View the selected feed | Video window enabled |

**States.** **Now [programme] · Next: [programme]**, **Next: [programme] at [time]**, **No guide for this channel**, **Not found in your playlists · OK to pick a channel**. An unlinked network isn't hidden. Hide inaccessible channels from play choices.

**Remote.** Focus changes details; OK plays here, OK again full screen. Hold opens SPORT-13. Back returns without assigning an unchosen channel.

**Rules.** Keep picked channel if still available; automatic alternatives are channel copies, not scheduled games.

**Settings that change it.** `videoWindow` on, `leagueNetworkChannels` empty.

**Code.** `livetv/mui/MuiLeagueNetworks.kt::MuiLeagueNetworks`; `livetv/sports/SportsRepository.kt::leagueNetworks` and network selection functions.

### SPORT-13 Network options and picker

**What it's for.** Choose a copy, override the channel, or return to automatic matching.

**Opens from.** Hold a network or OK on an unmatched one. Back closes picker, then options/page as appropriate.

**Screenshot.** `tv-sports-network-options.jpg`, `tv-sports-network-picker.jpg`

**Layout.** [Network menus](../../modern-interface/sports.md#league-networks); menu title and rows, picker search then scrollable channels.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-13A | Full screen | **Watch full screen** | Play lead station | Linked lead present |
| SPORT-13A2 | Copy | Channel name below Other copies | Save that copy and play | One row per alternative copy |
| SPORT-13A3 | Manual picker | **Pick a different channel** | Opens name picker | Network options |
| SPORT-13A4 | Automatic | **Back to automatic** | Clear picked station for this single network | Saved station override |
| SPORT-13B | Search | **Type part of the channel's name** | Save chosen channel for this network | In picker |

**States.** Not linked: OK opens **Pick the channel for [network]** rather than trying to play. Field hint **Type part of the channel's name**. A settled query of at least two trimmed characters with no results reads **No channel names match.** No results are listed for a blank network query.

**Remote.** OK selects; Back cancels. Hold hint: **Hold OK: other copies · pick a channel · automatic**.

**Rules.** Picked copy is persistent and separate from a Fix Channel network alias.

**Settings that change it.** `leagueNetworkChannels`, empty.

**Code.** `livetv/mui/MuiLeagueNetworks.kt::MuiNetworkMenu`, `MuiNetworkPicker`; `livetv/sports/SportsScreen.kt::ChannelPickerDialog`.

### SPORT-14 Game drawer and action row

**What it's for.** View a game and pick a feed, replay or detail tab.

**Opens from.** Card selection, standings team card, Sports-linked Calendar/Home/Live TV/On Demand entry, or reminder. Back closes top child, then returns focus to opener; after a replay restore its row when still present.

**Screenshot.** `tv-sports-game-upcoming.jpg`, `tv-sports-game-live.jpg`, `tv-sports-game-finished.jpg`

**Layout.** [Game drawer](../../modern-interface/sports.md#game-drawer). Full-height 730 dp right sheet, 26 dp left radii, veil; lazy list with 28 dp sides, 24 dp ends and 12 dp gap. Art, title, horizontal actions and tabs scroll with body. Only attached video and its compact header stay outside that list.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-14A | Header | Crests, status, score or VS, league; pregame start/countdown/table place/chance/form/last meeting; event art for non-pair | Identify event | Rich pregame if data and no spoilers; plain fallback |
| SPORT-14B | Title/context | Match name, optional spread, venue/table places; single-event subtitle/about | Context | Data available; table places hidden with scores |
| SPORT-14C | Reminder | **Remind me**; **Reminder on** if saved | Toggle per-game reminder | Timed PRE |
| SPORT-14C2 | Auto-switch | **Auto-switch**; **Auto-switch on** if armed | Toggle per-event auto-switch. Toast when disabled: It'll ask before switching. When enabled: It'll switch to the game a minute before it starts | Timed PRE and already reminded |
| SPORT-14D | **Record** / **Recording set** | Scheduled state | Open SPORT-25 or cancel saved job | Timed non-finished with own channels |
| SPORT-14E | **From the start** | Catch-up action | Play from event start | LIVE with catch-up match |
| SPORT-14F | **Score alerts** / **Score alerts on** | Per-event alert | Toggle | Two sides, not finished or hidden, not already covered by follows |
| SPORT-14G | **Pin score** / **Pinned** | Player overlay | Toggle pin | LIVE with visible score and pins enabled |
| SPORT-14H | **Follow [team]** / **Following [team]** | Side follow state | Toggle side follow | Two sides, display order |
| SPORT-14I | Live station | **Watch live channel** | Opens SPORT-26, not replay | POST |
| SPORT-14I2 | Match repair | **Fix channel** | Opens SPORT-22 | Not POST |
| SPORT-14J | Channels tab | **Channels** | Shows channel candidates | Not POST; first tab |
| SPORT-14J2 | Replays tab | **Replays** | Shows archive and replay choices | POST; first tab |
| SPORT-14J3 | Summary tab | **Overview** | Shows available period, incident, event-entry, lineups or statistics content | Event has about text or sessions, or scores are visible and there are standings entries, scoring plays, a scored two-side event with period data, moments, incidents, stats or lineups |
| SPORT-14J4 | Form tab | **Form** | Shows last results/meetings | Scores visible and extras form/meetings or table form exists |
| SPORT-14J5 | Standings tab | **Table** | Shows relevant standings | Scores visible and relevant table or event table rows exist |
| SPORT-14J6 | Context tab | **Info** | Shows heading and available facts/broadcasts | Always |
| SPORT-14J7 | Performer tab | **Top Players** | Shows performers | Scores visible and performers present |
| SPORT-14J8 | Chances tab | **Win Chance** | Shows probability and history | Scores visible and history has at least two samples or odds are present |

**States.** Live score requires both values; pre/post/off labels come from event; no missing value rendered as 0. A timed pregame with a saved reminder says **I'll remind you [when], [N] min before it starts.** for positive lead, or **I'll remind you [when], when it starts.** for zero. `[when]` is **today at [time]** on the same calendar day, otherwise **[day] at [time]**. Hide Scores removes form, table, leaders and chance tabs and replaces result with VS. No separate sign-in state; channel list can be empty.

**Remote.** Initial focus can be first channel/replay or first meaningful action. Focus enters the tab row on selected tab; left/right selects another. OK on the already-playing feed opens full screen. Back closes child first.

**Rules.** Open/close the repository watch on event ID and on transition to finished. First tab always available, selected if an optional tab disappears. Do not keep focus on a missing tab.

**Settings that change it.** `hideScores` off, `scoreDelaySeconds` 30, `videoWindow` on, `pinnedScores` on, `showSpread` off, per-event reminder and alert.

**Code.** `livetv/mui/MuiGamePage.kt::MuiGamePage`, `GameHeader`, `PreTeam`, `ReminderLine`, `GamePageColumn`; `livetv/mui/MuiSports.kt::MuiSportsScreen`, `latestCopy`.

### SPORT-15 Channels tab

**What it's for.** Pick an IPTV match or add-on live feed. Feed name and guide match are not a guarantee it works.

**Opens from.** Default tab on unfinished game. Back closes drawer or child menu; OK on row plays here or full screen.

**Screenshot.** `tv-sports-game-channels.jpg`, `tv-sports-game-no-stream.jpg`

**Layout.** [Channels rows, sort and checks](../../modern-interface/sports.md#channels-sort-and-checks). Header count/order, optional source pills and Sort · Recheck, status below, then source runs and rows. Source pills fit inline only if the header can fit; see `sourcePillsX`.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-15A | Count/order | N channels · best first or your order; Channels if empty | Status | Always |
| SPORT-15B | Both sources | **All** | Show IPTV matches and add-on rows; default | Mixed IPTV and add-on feeds |
| SPORT-15B2 | Own sources | **IPTV** | Show playlist matches only | Mixed IPTV and add-on feeds |
| SPORT-15B3 | Add-on sources | **Add-ons** | Show installed add-on rows only | Mixed IPTV and add-on feeds |
| SPORT-15C | **Sort · Recheck** | Menu trigger | Open SPORT-21 | Always |
| SPORT-15D | Feed | Logo, name, current programme/source, optional progress; PLAYING, MAYBE, BEST, quality/fps, check result | Play selected feed | Matched row; inaccessible playback not allowed |
| SPORT-15E | Region overflow | **+[N] from other regions** or **Only [region] channels** | Expand/collapse | Region selected, local and other rows exist |

**States.** Precedence: **Looking through your channels…**; beyond 56 h **Your channels are checked for this game from [time]. To search now, open Fix channel and choose Find Channels.**; live **Not found in your channels yet. It's checked again every minute while this page is open.**; otherwise **Not in your channels' guides right now. Guides update during the day, so check back closer to the start.** Last two append **Know where it's on? Pick a channel and it's remembered.** Show **On TV · [names]** when broadcasts exist. If no match survives the selected region, show the full list and **None of your [region] channels list this game, so here are all of them.** No result doesn't imply no broadcast.

**Remote.** OK on a feed starts the inline window when **Video Window in Sports** is on and the game is not finished. If the selected feed is already playing there, or the window is off, OK opens full screen. D-pad through pills and list. Back dismisses menu before leaving game.

**Rules.** Label consecutive source runs without regrouping ranked rows. Copy grouping when custom order is off; separate rows when on. Keep verified/unverified and measured/reported quality distinct. Status choices: Waiting, Checking…, Working, Unavailable, Unverified, Protected, On hold, Not checked. Progress is from guide, not probe. Remember source filter per game/profile through `GameSourceChoice`; it doesn't edit matches.

**Settings that change it.** `bestChannelFirst` on, `channelRegion` all, `preferredGroups` empty, `autoCheckChannels` and `checkChannelsDuringPlayback` off, Live TV Channel Order.

**Code.** `livetv/mui/MuiGamePage.kt::MuiGamePage`, `channelsTab`, `GameChannelHeader`, `ChannelRow`, `probeText`; `livetv/sports/GameSourceFilter.kt::GameSourceChoice`; `SportsMatcher.kt::groupCopies`.

### SPORT-16 Replays and highlights tab

**What it's for.** Play a finished event from catch-up, installed add-ons or a local recording.

**Opens from.** Default tab after POST. Back from video restores game and the selected replay when possible. A separate Watch live channel action still exists (SPORT-26).

**Screenshot.** `tv-sports-game-replays.jpg`, `tv-sports-game-replays-empty.jpg`

**Layout.** [Replays and highlights](../../modern-interface/sports.md#replays-and-highlights): Watch it again heading and channel-like rows with 72 × 40 dp play tile.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-16A | Catch-up | Full match replay, [channel] catch-up, FULL | Play from start via archive | A retained matching programme has usable catch-up |
| SPORT-16B | Add-on rows | FULL, CONDENSED, RECAP, HIGHLIGHTS or CLIP | Resolve and play selected video | Fitting video found; apply visibility settings |
| SPORT-16C | Recording | Your recording; Recorded [date], RECORDED | Open local recording | Matching recording exists |
| SPORT-16D | Add-on hint | **Get Nuvio Live Sports** | Open add-on flow | Suggestion gate, not a required dependency |

**States.** **Looking for replays and highlights…**; **No replay of this game in [add-ons] yet.** or **No replay of this game in your sports add-ons yet.** followed by **They're often added a few hours after the game ends.** If no installed add-on can offer replays: **Replays and highlights come from sports add-ons that offer them (HighFly Premium, StremVerse…). None of your add-ons do yet: install one in Add-ons and they'll show here.** Suggestion: **Nothing to watch again in your playlists. The Nuvio Live Sports add-on has replays for many games.** No install link in this reference.

**Remote.** OK chooses row/action; Back restores the last replay row if present.

**Rules.** Catch-up first, found videos next, recording after. Catch-up must still be in the provider's archive. Show Highlights and Show Condensed Games do not hide full replay or recording. Hide Scores substitutes safe labels where implemented; do not treat an upstream video title as guaranteed safe.

**Settings that change it.** `showHighlights` on, `showCondensed` on, `hideScores` off.

**Code.** `livetv/mui/MuiGamePage.kt::replaysTab`, `playFromStart`; `livetv/sports/SportsRepository.kt::lookForVideos`, `lookInAddons`; `SportsAddonSource.kt::vodFor`.

### SPORT-17 Overview tab and lineups

**What it's for.** Read game state, incidents, entries, lineups and stats together.

**Opens from.** The **Overview** tab when the game has about text/sessions, or visible scores and at least one standings/scoring/period/moments/incidents/stats/lineups block. Lineups expands in the same tab. Back closes game or active child as usual.

**Screenshot.** `tv-sports-game-overview.jpg`, `tv-sports-game-lineups.jpg`

**Layout.** [Overview visual structure](../../modern-interface/sports.md#tabs-left-to-right). 12 dp main list gaps; readable blocks with period matrix, timeline, entries, lineup toggle and stats.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-17A | By period | Side and per-period figures, T total | Read | Valid period breakdown, visible scores |
| SPORT-17B | What's happened | Time, incident/goal/card, text and score | Read | Plays/incidents exist, visible scores |
| SPORT-17C | Event entries | Matches, Fight card, Results, Leaderboard, Final leaderboard or Running order | Read entries for non-team event | Feed data and spoiler gate permit |
| SPORT-17D | Lineups | **Lineups** | Toggles team lists | Lineups exist |
| SPORT-17D2 | Comparison | **Team stats** | Reads side-by-side statistics; no activation | Comparative stats exist and spoilers visible |

**States.** Missing blocks omitted rather than faking values. Hidden score changes content and can remove the tab. If available, align timeline times to their widest text + 14 dp within 62–150 dp.

**Remote.** D-pad scroll and select Lineups; tab focus switches body.

**Rules.** Trim scoring plays to delayed game clock; don't leak future scores from timeline when score delay is active. Period breakdown must reconcile with feed totals where supported.

**Settings that change it.** `hideScores` off, `scoreDelaySeconds` 30.

**Code.** `livetv/mui/MuiGamePage.kt::overviewHasContent`, `overviewTab`, `MomentLine`, `playTimeColumnWidth`, `EventLine`; `livetv/sports/SportsScoreDelay.kt::playsUpTo`.

### SPORT-18 Form and Table tabs

**What it's for.** Compare recent results and see each side in standings context.

**Opens from.** Form or Table; Full table expands inline. Back is game Back, not a new Tables route.

**Screenshot.** `tv-sports-game-form.jpg`, `tv-sports-game-table.jpg`

**Layout.** [Game tabs](../../modern-interface/sports.md#tabs-left-to-right). Form uses team rows with result squares and meeting text. Table uses standings groups or compact fallback rows; shade the matchup teams.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-18A | Form | Last five for each side, **Last meeting: …**, other meetings | Read | Feed form/meetings, or standings form fallback |
| SPORT-18B | Table | Relevant groups/cuts, **Both teams in this game are shaded** | Read | Standings or game-extra table |
| SPORT-18C | **Full table** | Expand shortcut | Reveal rows; focus a newly added row | Cut not already complete |

**States.** Omit an empty tab; both absent with Hide Scores. Full table preserves position across reveal rather than focusing a removed button.

**Remote.** OK on Full table, then up/down the revealed rows. Tab selection as SPORT-14.

**Rules.** Match sides by team ID/name; use standing form only if extras form missing. Cut relevant groups rather than implying a cross-group rank.

**Settings that change it.** `hideScores` off.

**Code.** `livetv/mui/MuiGamePage.kt::formTab`, `tableFor`, `tableTab`, `shownTableRows`, `fullTableReveal`.

### SPORT-19 Info tab and broadcasts

**What it's for.** Display scheduled time, venue, officials, weather, line and broadcast facts without requiring a playlist.

**Opens from.** Info on every game. Back returns from the drawer.

**Screenshot.** `tv-sports-game-info.jpg`

**Layout.** Dim 150 dp key column, value fills remaining width (two lines), 16 sp text, 6 dp vertical inset per row.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-19A | Football time | **Kick-off** | Reads local weekday/day/month and clock | Football event has a scheduled time |
| SPORT-19A2 | Other start | **Starts** | Reads local weekday/day/month and clock | Non-football event has a scheduled time |
| SPORT-19A3 | Venue | **Stadium** | Reads venue | Venue present |
| SPORT-19A4 | Official | **Referee** | Reads official | Referee present |
| SPORT-19A5 | Crowd | **Attendance** | Reads attendance | Attendance present and visible |
| SPORT-19A6 | Conditions | **Weather** | Reads weather | Weather present |
| SPORT-19B | Current line | **Spread** | Reads current points handicap | Show Spread on and value present |
| SPORT-19B2 | Initial line | **Opening Spread** | Reads original handicap | Show Spread on and value present |
| SPORT-19B3 | Spread result | **Against the Spread** | Reads whether the favourite is covering, even with the spread, or not covering | Show Spread on and value present; result concealed when scores hidden |
| SPORT-19C | Broadcasters | **On TV** | Reads known broadcast names joined by ` · ` | Broadcast names available |
| SPORT-19C2 | Stage | **Round** | Reads relevant subtitle | Visible subtitle exists |

**States.** Missing fields omitted; if all absent use state/start label. Weather uses Fahrenheit only with US Sports region, else round to Celsius. Language filter for playable feeds does not translate broadcaster names.

**Remote.** Move through tabs; no play action on a metadata value.

**Rules.** Separate broadcast metadata from channel matching. Region used for catalogue/weather isn't Channels From.

**Settings that change it.** `region` automatic, `showSpread` off, `hideScores` off, global time format.

**Code.** `livetv/mui/MuiGamePage.kt::infoTab`, `MuiGamePage` title block, `spreadRows`; `livetv/sports/SportsTvListings.kt` and `SportsRepository.kt::updateTv`.

### SPORT-20 Top Players and Win Chance tabs

**What it's for.** Show available leading performers and win/draw chances.

**Opens from.** Relevant game tabs. Back exits game after active child.

**Screenshot.** `tv-sports-game-top-players.jpg`, `tv-sports-game-win-chance.jpg`

**Layout.** [Game tab structure](../../modern-interface/sports.md#tabs-left-to-right). Players grouped by feed stat category and side; chances include colored comparison/history and odds where available.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-20A | Top Players | Player, team context, measured stat/value | Read | Performers available, scores visible |
| SPORT-20B | Win Chance | Win/draw percentages or odds; history graph | Read | At least two history samples or odds; graph requires samples |

**States.** Omit unavailable rows/tabs and both tabs with hidden scores. No default probabilities filled in.

**Remote.** Left/right on tabs; vertical scroll if several categories.

**Rules.** Keep side ordering/colors aligned with header, and preserve provider percentages rather than treating past performance as a new calculation.

**Settings that change it.** `hideScores` off.

**Code.** `livetv/mui/MuiGamePage.kt::playersTab`, `chanceTab`, `sideColors`, `MuiGamePage` tab construction.

### SPORT-21 Sort · Recheck, Channel Order and region overflow

**What it's for.** Set ordering or verify availability without treating a probe as an EPG match.

**Opens from.** Channels tab or shared Channel Order settings. Back closes ordering child, then menu/game.

**Screenshot.** `tv-sports-sort-recheck.jpg`, `tv-sports-channel-order.jpg`

**Layout.** [Sort and checks](../../modern-interface/sports.md#channels-sort-and-checks). Menu titled **Channels for this game**, subtitle **Put them in your order, or check them again**.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-21A | **Channel order** | Shared groups/quality/source order | Open Live TV order dialog | Live settings and playlists available |
| SPORT-21B | **Recheck** | Action and availability | Probe displayed channel keys not already protected by playback, recording or connection limits; update badges and summary | Menu; unavailable notice if no due candidates |
| SPORT-21C | Other regions | **+[N] from other regions** or **Only [region] channels** | Toggles local display | Both groups exist under active filter |

**States.** **No channels are ready to check.**, **Checks paused during playback or recording**, `N working · checking...` or `N of M working · checking...`. Active check results can coexist with scheduled matches that remain unverified.

**Remote.** OK opens/toggles. Successful Recheck closes menu; blocked Recheck leaves menu available. Back cancels menu, not necessarily a shared running check.

**Rules.** Shared [Backups ordering](../../modern-interface/player.md#backups) applies to feeds, not game dates. Only measured fields get verified style. Do not probe when playback/recording/account protects connections. Explicit picks beat automatic matches; custom order and probe results reorder only the rows admitted by the current source and region filters.

**Settings that change it.** `bestChannelFirst` on; `autoCheckChannels` off, `checkChannelsDuringPlayback` off. `live/backup_group_by`, `live/backup_group_order`, `live/backup_quality_order`, `live/backup_source_order` shared with Live TV.

**Code.** `livetv/mui/MuiGamePage.kt::MuiGamePage`, `GameChannelHeader`, `channelsTab`; `livetv/sports/SportsChannelSort.kt`; `livetv/sports/probe` channel checks; shared `BackupOrderDialog`.

### SPORT-22 Fix channel

**What it's for.** Search now, reject wrong matches, or pick a channel manually.

**Opens from.** Fix channel action on unfinished game. Back/Done returns to drawer.

**Screenshot.** `tv-sports-fix-channel.jpg`

**Layout.** 560 dp Sports dialog, header bands, 18 sp title and 12 sp hint; Find Channels, 260 dp max scroll region with 2 dp gaps, then pick and Done.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-22A | Find Channels | **Find Channels**; **Finding channels…** while pending | Force per-game guide search now, even far ahead | Always |
| SPORT-22B | Reject row | **[channel]** and **Not this channel** | Block this event/channel combination | Matched IPTV only |
| SPORT-22C | **Pick the right channel…** | Picker action | Open SPORT-23 | Always |
| SPORT-22D | **Done** | Dismiss action | Close dialog | Always |

**States.** **Channel list updated for [game]** on success and close; **No channels matched this game. You can still pick one by name.** or **Channel search failed. Try again.** inline. Already rejected entries can drop from the list.

**Remote.** Focus Find Channels after 80 ms; OK applies; Back dismisses. Focus during held up/down stays within the list as configured.

**Rules.** Manual reject doesn't delete the IPTV channel or ban it for other games. No add-on link override in this list.

**Settings that change it.** `blocked`, empty; `hideScores` off; the repository’s current channel list, excluding disabled or hidden playlists and channels disallowed by parental controls.

**Code.** `livetv/sports/SportsScreen.kt::FixChannelDialog`; `SportsRepository.kt::findChannelsForGame`, `blockChannel`.

### SPORT-23 Channel picker and link scope

**What it's for.** Search permitted playlist channel names and tell Sports how broadly to reuse the choice.

**Opens from.** Pick the right channel… or related picker caller. Back cancels the current dialog.

**Screenshot.** `tv-sports-pick-channel.jpg`, `tv-sports-link-scope.jpg`

**Layout.** Centered 640 dp channel picker, 18 sp title, optional 12 sp hint, 10 dp before input, 8 dp after, and a 330 dp max results list with 2 dp gaps. The scope dialog is 520 dp wide.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-23A | Query field | **Type part of the channel's name** | Types name fragment | Pick the channel for [game] dialog |
| SPORT-23A2 | Result | Channel name, quality/group when known | Selects a channel then opens scope or saves this game | Channel name matches entered fragment and channel passes playlist/parental access rules |
| SPORT-23B | Network | **Yes, every [network] game** | Saves network alias and this event | Up to six distinct networks, in event order |
| SPORT-23B2 | Competition | **Yes, every [league] event** | Saves competition and this event | Event league only |
| SPORT-23B3 | Team | **Yes, every [team] game** | Saves team family and this event | One row per side, display order |
| SPORT-23B4 | Event only | **Just this game** | Saves this event only | Last choice in scope list |

**States.** No network, sides or event league: save only this game immediately. **No channel names match.** when there are no search results. Notices: **Saved: [game] on [channel]** for this game only; **Saved: [network or team] games use [channel]** for network or team scope; **Saved: [league] events use [channel]** for event-league scope. These are saved preferences, not check results.

**Remote.** Initial focus after 80 ms is first suggestion for blank query with any suggestions, otherwise the field. OK edits or selects the focused row. Keyboard Done hides keyboard and moves to first result immediately, or after the active query finishes. Up/Down walks field/results; holding Up/Down preserves a focus anchor while scrolling. Back cancels rather than saving a partially chosen scope.

**Rules.** Up to six distinct broadcast network options, event league option only for event leagues, then teams in card order and Just this game. Game pick stores channel and start; old game picks pruned after three days. Team mapping uses the team family across related league IDs.

**Settings that change it.** `networkChannels`, `eventChannels`, `teamChannels`, `leagueChannels`, initially empty.

**Code.** `livetv/sports/SportsScreen.kt::ChannelPickerDialog`, `FixChannelDialog`; `SportsRepository.kt::pickChannel`; `SportsMatcher.kt::networkKey`, `teamChannelKey`.

### SPORT-24 League region, Channels From and preferred groups

**What it's for.** Choose catalogue region separately from stream language/region and group preference.

**Opens from.** Sports settings rows. Back cancels unsaved choice or closes a toggle list.

**Screenshot.** `tv-sports-region.jpg`, `tv-sports-channels-from.jpg`, `tv-sports-preferred-groups.jpg`

**Layout.** Settings option pickers; single-choice radios for region, multi-select checklist for channel groups.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-24A | Open choices | **Leagues from** | Opens the single-select picker | Settings |
| SPORT-24A1 | Option | **[region] (this TV)** | Saves `region` = blank (default) and closes the picker | Leagues from chooser |
| SPORT-24A2 | Option | **United States** | Saves `region` = US and closes the picker | Leagues from chooser |
| SPORT-24A3 | Option | **United Kingdom** | Saves `region` = UK and closes the picker | Leagues from chooser |
| SPORT-24A4 | Option | **Ireland** | Saves `region` = IE and closes the picker | Leagues from chooser |
| SPORT-24A5 | Option | **Canada** | Saves `region` = CA and closes the picker | Leagues from chooser |
| SPORT-24A6 | Option | **Australia & New Zealand** | Saves `region` = AU and closes the picker | Leagues from chooser |
| SPORT-24A7 | Option | **Somewhere else** | Saves `region` = Other and closes the picker | Leagues from chooser |
| SPORT-24B | Open choices | **Channels From** | Opens the single-select picker | Settings |
| SPORT-24B1 | Option | **All regions** | Saves `channelRegion` = blank (default) and closes the picker | Channels From chooser |
| SPORT-24B2 | Option | **English (UK, US, Ireland, Canada, Australia)** | Saves `channelRegion` = EN and closes the picker | Channels From chooser |
| SPORT-24B3 | Option | **United Kingdom** | Saves `channelRegion` = UK and closes the picker | Channels From chooser |
| SPORT-24B4 | Option | **United States** | Saves `channelRegion` = US and closes the picker | Channels From chooser |
| SPORT-24B5 | Option | **Ireland** | Saves `channelRegion` = IE and closes the picker | Channels From chooser |
| SPORT-24B6 | Option | **Canada** | Saves `channelRegion` = CA and closes the picker | Channels From chooser |
| SPORT-24B7 | Option | **Australia & New Zealand** | Saves `channelRegion` = AU and closes the picker | Channels From chooser |
| SPORT-24B8 | Option | **Spanish** | Saves `channelRegion` = lang:es and closes the picker | Channels From chooser |
| SPORT-24B9 | Option | **French** | Saves `channelRegion` = lang:fr and closes the picker | Channels From chooser |
| SPORT-24B10 | Option | **German** | Saves `channelRegion` = lang:de and closes the picker | Channels From chooser |
| SPORT-24B11 | Option | **Italian** | Saves `channelRegion` = lang:it and closes the picker | Channels From chooser |
| SPORT-24B12 | Option | **Portuguese** | Saves `channelRegion` = lang:pt and closes the picker | Channels From chooser |
| SPORT-24B13 | Option | **Dutch** | Saves `channelRegion` = lang:nl and closes the picker | Channels From chooser |
| SPORT-24B14 | Option | **Polish** | Saves `channelRegion` = lang:pl and closes the picker | Channels From chooser |
| SPORT-24B15 | Option | **Turkish** | Saves `channelRegion` = lang:tr and closes the picker | Channels From chooser |
| SPORT-24B16 | Option | **Arabic** | Saves `channelRegion` = lang:ar and closes the picker | Channels From chooser |
| SPORT-24B17 | Option | **Russian** | Saves `channelRegion` = lang:ru and closes the picker | Channels From chooser |
| SPORT-24C | **Preferred Channel Groups** | Active playlist groups and ticks | Prioritize feeds from selected groups | Settings |

**States.** **No groups yet. Add a playlist first.** when none. In-region list empty falls back rather than hiding all other feeds. No language choice changes the player's audio track.

**Remote.** OK chooses radio or toggles group; Back closes. Multiple groups can stay checked.

**Rules.** Channel language/region inferred from channel name/group, not claimed audio track. `EN` matches English-region codes, `lang:xx` matches language. Explicit channel picks still outrank preferred groups. Region choice does not re-run guide matching for the page filter; guide-language matching has its own name derivation.

**Settings that change it.** `region=""`, `channelRegion=""`, `preferredGroups=[]`; group names stored normalized.

**Code.** `ui/screens/settings/SportsSettingsContent.kt` choice handlers and group dialog; `livetv/sports/SportsChannelRegion.kt::ChannelRegions`; `SportsMatcher.kt::channelRegionCode`, `channelLanguage`, `chooseLanguages`, `preferenceRank`.

### SPORT-25 Record this game

**What it's for.** Start or schedule local recording of an IPTV showing.

**Opens from.** Record on the timed non-finished game, or associated Calendar action. Back/Cancel doesn't schedule; Recording set on game cancels the existing job.

**Screenshot.** `tv-sports-record-game.jpg`

**Layout.** [Record dialog](../../modern-interface/sports.md#game-drawer). Centered 560 dp. CHANNEL heading, up to six radio rows (radius 16, 8 dp gaps, 22 dp radio and 40 dp logo), 18 dp to Record for, 44 dp minus/plus and 120 dp value, 22 dp to buttons.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-25A | Radio rows | Channel, quality, SHOWING IT or MAYBE | Select recording channel by key | IPTV match; first selected |
| SPORT-25B | Duration value | Record for: [length] | Displays selected length in hours and minutes | Record picker |
| SPORT-25B2 | Decrease | **−** | Shortens by 15 minutes; cannot move below 30 minutes | Record picker |
| SPORT-25B3 | Increase | **+** | Extends by 15 minutes; cannot move above 480 minutes | Record picker |
| SPORT-25C | Submit | **Record** | Queues/starts recording with chosen feed and length | Record picker |
| SPORT-25C2 | Dismiss | **Cancel** | Closes without creating a recording | Record picker |

**States.** Wrong/suspect matches can still be explicitly chosen; no action in game when no own channel. Record notices come from recorder; cancel from game reports **Recording cancelled**. Recording jobs and files belong to Live TV, not cloud Sports follows.

**Remote.** First radio focused on open; OK selects radio, stepper or action. Back cancels.

**Rules.** Game drawer initial length uses league's minutes, fallback 180, clamped to limits. Keep a selected channel stable when new matches arrive. Only channel playback recording, not a sports add-on replay download.

**Settings that change it.** Live TV recording settings and permission/storage state; no Sports length preference.

**Code.** `livetv/mui/MuiRecordGame.kt::MuiRecordGameDialog`, `muiLengthLabel`; `MuiGamePage.kt::MuiGamePage`; `livetv/sports/SportsViewModel.kt` `record`/`cancelRecording`.

### SPORT-26 Finished-game live channel picker

**What it's for.** Check a live channel when the score feed marks a game finished but the TV broadcast may still be on.

**Opens from.** Watch live channel in finished drawer. Back returns to Replays/game.

**Screenshot.** `tv-sports-finished-live-channel.jpg`

**Layout.** Sports dialog with event header, explanation, candidate channels and picker action.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-26A | Candidate channels | Prior matches/current live station candidates | Tune as live TV without treating it as a replay | Candidate found |
| SPORT-26B | Manual pick | Channel picker action | Browse permitted channels | No suitable one, or to choose another |

**States.** Heading **Watch live channel**. First matching state wins: **Tune the current broadcast. Coverage may have moved on.** when suggestions exist; **Looking for live broadcasts. You can also search your playlist channels.** while the add-on lookup is pending; **No live channels available.** when nothing can be searched; otherwise **No matching broadcast found. Search for a channel to watch it live.** A non-permitted or expired selection reports **That channel is no longer available**. The query uses **Type part of the channel's name** and settled no-match copy **No channel names match.**

**Remote.** OK tunes/picks, Back closes.

**Rules.** Don't reopen the game as live or pin its score just because a station is playing. Preserve return routing to the ended game.

**Settings that change it.** Current channel set and restriction checks; no separate preference.

**Code.** `livetv/sports/SportsScreen.kt::EndedGameChannelsDialog`, `SportsLaunch.openedLiveChannelFromEndedGame`; `livetv/mui/MuiGamePage.kt::MuiGamePage`.

### SPORT-27 Sports video window

**What it's for.** Keep a live feed visible on Sports without leaving the schedule or game.

**Opens from.** Hold a game, select a channel in game details, or select a linked network with preview enabled. Leave via Stop, full screen, or the page's Back handling.

**Screenshot.** `tv-sports-preview.jpg`

**Layout.** [My Sports preview](../../modern-interface/sports.md#my-sports) replaces the spotlight; [schedule preview](../../modern-interface/sports.md#all-events-and-sport-pages) in right panel. Game drawer video stays above list, beside compact header, 330 dp maximum wide, 16:9, with 14 dp gap.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-27A | Full screen | **Full screen** | Hand current feed to full player | Video active on My Sports |
| SPORT-27B | Game page | **Game page** | Open connected event | Video associated with event |
| SPORT-27C | Stop | **Stop** | Release window playback | Window active |
| SPORT-27D | Playing row | **PLAYING** | Select again for full screen | Same feed already playing |

**States.** **Now playing**, **Watching on**, **Also on [channel]**, **OK again on the channel for full screen**, and **Playing above** apply to the matching display locations. Do not show these for a different game merely sharing a station key. No window if disabled; use full screen.

**Remote.** Up/down to controls, OK activates; on a feed OK again hands off; held Back on uncovered Sports hub and Media Play/Pause as SPORT-01.

**Rules.** Player attachment must not follow list composition; resizing/scrolling or switching tabs must not destroy it. Release/check connection budget before tuning. Keep event identity separate from channel identity for player return.

**Settings that change it.** `videoWindow` on, `hideScores` off, connection limits and parental controls.

**Code.** `livetv/mui/MuiSports.kt::holdPlay`, `backToFullscreen`; `MuiMySports.kt` now-playing composable; `MuiGamePage.kt::MuiGamePage`, `playingKeyForPage`; `livetv/sports/SportsScreen.kt::SportsLaunch`.

### SPORT-28 Game Autoplay and finding/checking overlay

**What it's for.** On live-game selection, optionally find and play a channel allowed by playlist and parental rules without opening details first.

**Opens from.** OK on LIVE game when Game Autoplay isn't Off. Back cancels and leaves the original list. If cancelled by lifecycle pause, do not auto-start on return.

**Screenshot.** `tv-sports-autoplay-checking.jpg`

**Layout.** Transient covering status; choosing a mode uses the Settings radio picker. Final playback is full screen, not a second inline window.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-28A | **Off** | Open the game and choose Watch or a channel. | OK opens detail; hold tries best preview or full screen if window off | Default mode |
| SPORT-28B | **Play immediately** | Open the top-ranked source in full screen. | Choose the top allowed IPTV/add-on match, without testing its stream | Selected mode, LIVE |
| SPORT-28C | **Check streams first** | Open the best working source in full screen. If a check can’t confirm a stream, choose from the game’s channels. | Check the first configured count of allowed IPTV/add-on matches; select the highest-ranked confirmed working stream | Selected mode, LIVE |
| SPORT-28D | **Streams to Check** | 1, 2, 3, 4, 5 | Maximum candidates to check | Check streams first; 3 default |

**States.** **Finding channels… Press Back to cancel.**; **Checking streams… Press Back to cancel.**; failure opens game and, when no source chosen, **Choose a stream from the channels for this game.** Non-live stays in details. IPTV locks, fails and active account connections must not be bypassed.

**Remote.** OK starts according to mode. Hold OK opens details when autoplay enabled. Back cancels before handoff. On mode choices Up/Down then OK.

**Rules.** Without matches, request fast matching and wait at most 6 seconds. Deduplicate by channel key. Check at most `min(20 s, 7 s × chosen count + 1 s)`. Prefer a verified manual pick; otherwise confirmed working and not failed-over, sorted by probe rank and custom order. Never silently treat unverified as working.

**Settings that change it.** `gameAutoplay` absent on fresh profile (effective Off); `gameAutoplayChecks=3`. Stored only when a choice is made; legacy count outside choices normalizes to 3.

**Code.** `livetv/mui/MuiSports.kt::openGame`, `holdGame`, autoplay effects; `livetv/sports/SportsAutoplay.kt::checkCount`, `checkWindow`, `candidates`, `pick`; `SportsViewModel.kt` autoplay handoff; `ui/screens/settings/SportsSettingsContent.kt`.

### SPORT-29 Game reminder dialog

**What it's for.** Notify the viewer that a followed or explicitly selected game is about to start.

**Opens from.** Automatic host on active app; the game action sets explicit reminders. Dismiss or Back closes; if armed, dismissal alone does not cancel switch.

**Screenshot.** `tv-sports-reminder.jpg`

**Layout.** 480 dp dialog; two team bands without scores; countdown badge, 8 dp to league/broadcaster, optional notice at +6 dp; 10 dp to rows, 2 dp gaps.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-29A | **Watch on [channel]** | Best matched feed | Tune now | Match exists and not armed |
| SPORT-29B | **Watch on [channel] now** | Best matched feed | Tune now and disarm | Match exists and armed |
| SPORT-29C | **Don't switch to it** | Cancel scheduled tuning | Disarm and dismiss | Armed |
| SPORT-29D | **Open in Sports** | Game action | Drop reminder, disarm and open game with route back | Always |
| SPORT-29E | **Dismiss** | Close | Dismiss and drop reminder | Not armed |
| SPORT-29F | **Close (it still switches)** | Close | Dismiss but keep armed reminder | Armed |

**States.** Badge uses **STARTING**, **STARTING IN A MINUTE** or **STARTING IN [N] MINUTES**. Armed adds **Switches to [channel] by itself at [time].** Without a match omit Watch, but keep Open in Sports.

**Remote.** Match row focused after 80 ms or Open in Sports if none. Up/Down, OK; Back dismisses; no channel digits in dialog.

**Rules.** Check every 15 seconds. Scheduled due boundary uses lead time minus 30 seconds tolerance; saved reminders with missing feed have a time fallback through 10 minutes after start. Only one active dialog; don't repeat shown event in session; dismiss after 120 seconds. Auto follow reminders omit guide-only events, require timed PRE, and consider followed teams/leagues and pinned event leagues. Other profiles' explicit reminders can show, but cannot alone arm the current profile's auto-switch. Remove reminders more than 3 hours old.

**Settings that change it.** `remindMyTeams` on, `remindMinutes=15`; choices At start, 5, 10, 15, 30 or 60 minutes before; `autoSwitch` off, nullable per-event `autoSwitch` inherits.

**Code.** `livetv/sports/SportsHost.kt::SportsHost`, `ReminderDialog`; `SportsRepository.kt::toggleReminder`, `othersReminders`, `dropReminder`, `bestChannel`; `SportsSwitches`.

### SPORT-30 Auto-switch countdown

**What it's for.** Give time to cancel before a reminder changes the channel.

**Opens from.** Armed reminder with a sure match and still-valid event. Back cancels rather than hiding an active countdown.

**Screenshot.** `tv-sports-auto-switch.jpg`

**Layout.** 480 dp spoiler-safe dialog, badge and channel, then two rows 2 dp apart, 10 dp below badge row.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-30A | **Switch now** | Tune action | Open full-screen Live TV immediately | Countdown |
| SPORT-30B | Cancel | **Cancel** | Disarm, close, drop reminder | Countdown |

**States.** **SWITCHING IN [N]** starts at 10, changes every 1 second, reaches tune at zero. Postponed/finished/late event is disarmed instead.

**Remote.** Switch now first after 80 ms; Up/Down, OK; Back equals Cancel.

**Rules.** Choose earliest armed start. Tune for `max(start − 60 s, now + 10 s)` with countdown 10 seconds before tune. Sure match means score at least 80; keep existing parental restrictions. Scope to reminder owner.

**Settings that change it.** `autoSwitch` off, explicit event override; `videoWindow` doesn't make automatic tune inline.

**Code.** `livetv/sports/SportsHost.kt::SportsHost`, `SwitchCountdown`; `SportsRepository.kt::bestChannel`, `switchesFor`; `SportsModels.kt::ChannelMatch.sure`.

### SPORT-31 Score alerts, goal pop-ups and player score panels

**What it's for.** Show score changes and final results without interrupting navigation or playback.

**Opens from.** Alert host, player info and corner overlay; pin or Score alerts action on game sets state. Closing player hides player-owned layers; toast doesn't capture Back.

**Screenshot.** `tv-sports-score-alert.jpg`, `tv-sports-goal-popup.jpg`, `tv-sports-pinned-score.jpg`

**Layout.** [Player score layers](../../modern-interface/player.md#scores-and-game-information). App alert at top right, insets top 28/end 32 dp, width 300 dp, header 12 × 7 dp inset, then two 40 dp team bands (28 dp logo, 13 sp name, 20 sp score); dim trailing side unless tied.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-31A | App score alert | [TEAM] SCORES!, or Full time / Final, clock and score | Passive | Follow rule or explicit alert produces event |
| SPORT-31B | Goal pop-up | Other live game's score change | Passive | Full-screen Live TV with **Goal Pop-ups While Watching** on, **Hide Scores** off, and a score-change event for a different game |
| SPORT-31C | Score on info bar | Abbreviations, score, clock/status; spread if enabled | Passive | Reliable live game match for playing feed |
| SPORT-31D | Game card on info panel | Team band and game details | Read / surrounding player open-game action | Score panel enabled and live game recognized |
| SPORT-31E | Pinned boards | Up to 3 live games | Read while watching | Pinned Scores setting and score visibility |

**States.** A regular update does not pretend that an unknown score is a goal. App alert lives 7 seconds; football and handball final badge **Full time**, other sports **Final**. Followed-league alerts in basketball, handball, netball and Australian rules are final-only. Don't duplicate watched-game alert across pop-up paths. Hide Scores removes these sports score layers.

**Remote.** Overlay does not focus. Use the surrounding player [info controls](../../modern-interface/player.md#buttons-left-to-right); pin comes from game action. Back belongs to the current page/player.

**Rules.** Alert generation uses deltas after initial baseline, not a first-load score. Keep explicit alert game leagues hot up to 12 hours after start. Hide Scores suppresses displays and score-driven actions, not underlying event updates. Score Delay delays score/time state, not channel start time. Don't assume text baked into provider images/titles has been sanitized.

**Settings that change it.** `scoringAlerts` off, `goalPopups` on, `scoreOnInfoBar` on, `cornerCard` on, `pinnedScores` on, `hideScores` off, `scoreDelaySeconds=30`.

**Code.** `livetv/sports/SportsHost.kt::ScoringAlertCard`, `SportsScoreTag`, `SportsCornerCard`, `rememberLiveGameOn`; `SportsRepository.kt` alert publishing and `SportsLive` pin/queue; `livetv/ui/LiveTvPlayerScreen.kt` goal overlay; `SportsScoreDelay.kt::apply`.

### SPORT-32 UFC landing

**What it's for.** Browse UFC upcoming events, trailers and previous events.

**Opens from.** UFC shortcut or Fighting UFC league. Back returns to Sports; backing from an event restores hero/poster origin.

**Screenshot.** `tv-sports-ufc.jpg`

**Layout.** [UFC geometry](../../modern-interface/sports.md#ufc): 236 dp hero, then 16:9 video shelf and 2:3 event posters.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-32A | **Watch** | NEXT EVENT or LIVE hero, event title/subtitle | Open event/watch entry | Upcoming/live featured event |
| SPORT-32B | **Trailers and highlights** | **[event] · Official trailer** before finish, **[event] · Highlights** for POST | Play clip | First eight events from the landing’s shown list, in that order |
| SPORT-32C | Events | Posters, featured accent border, live/today/next/replay status | Open event | At most 14, upcoming first then past newest first |

**States.** **No UFC events in the feed yet.**, **No video for this event yet**. Fallback poster instead of blank image.

**Remote.** Left/right within shelf, Up/Down between shelves, OK activates, Back restores origin.

**Rules.** Midnight placeholder is not a timed event for display. Keep event selection by ID, not poster index.

**Settings that change it.** `hideScores`, `showHighlights`, `showCondensed`; toolbar UFC visibility.

**Code.** `livetv/mui/MuiUfc.kt::MuiUfcPage`, `UfcPoster`, `hasRealTime`, `ufcEventsIndex`; `MuiSports.kt::MuiSportsScreen` UFC wiring.

### SPORT-33 UFC event page

**What it's for.** Dedicated full event details for the fighting promotion.

**Opens from.** UFC hero/poster. Back restores that card, or hero if opened there.

**Screenshot.** `tv-sports-ufc-event.jpg`

**Layout.** [UFC event page geometry](../../modern-interface/sports.md#ufc): 210 dp poster/28 dp gap/scrolling details; date and title above description and actions.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-33A | **Watch** | Main watch control | Play available live source | Not finished |
| SPORT-33B | **Remind me** / **Reminder on** | Event reminder | Toggle | Before event with real time |
| SPORT-33C | **Where to watch** | Available matching rows | Play chosen live feed | Before/during |
| SPORT-33D | **Replays and highlights** | Found video rows | Play chosen replay/highlight | After event |

**States.** **None of your channels show this yet**, **Looking for videos…**; if lookup settled with nothing, **No replay of this game in your sports add-ons yet. They're often added a few hours after the game ends.** Midnight is not a real start time.

**Remote.** OK activates Watch, reminder or feed; vertical focus through rows, Back returns landing.

**Rules.** Not the normal game drawer. Use event ID and state transitions to update live/replay path; show only available rows.

**Settings that change it.** `showHighlights` on, `showCondensed` on, `hideScores` off; reminder state.

**Code.** `livetv/mui/MuiUfc.kt::MuiUfcEventPage`, `hasRealTime`; `MuiSports.kt::MuiSportsScreen` UFC events.

### SPORT-34 Highlights & recaps shelf

**What it's for.** Play available league clips directly from a schedule.

**Opens from.** Nonempty shelf on sport/league schedule. Back from player restores caller.

**Screenshot.** `tv-sports-highlights-shelf.jpg`

**Layout.** [Highlights shelf](../../modern-interface/sports.md#replays-and-highlights): 218 dp 16:9 tile, radius 16, 18 dp gap, 42 dp play disc, up to two lines of caption.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-34A | Clip tile | Type, title and source; **Shorts** for a short clip and duration when the provider supplies it | Resolve and play video | Returned clip |

**States.** Omit an empty shelf. Art failure retains fallback/tile. Clip resolver can fail without disabling schedule navigation.

**Remote.** Left/right and OK; Up/Down to adjacent shelves; Back through player return.

**Rules.** Not the Replays tab or UFC trailer shelf. Filter result-sensitive clips as the spoiler mode path specifies.

**Settings that change it.** `showHighlights` on; `hideScores` off.

**Code.** `livetv/mui/MuiHighlights.kt` highlights shelf/video rows; `MuiSports.kt::Sections`; `livetv/sports/SportsRepository.kt` highlights lookup.

### SPORT-35 Top bar options and sport reorder

**What it's for.** Hide or rearrange navigation items locally.

**Opens from.** Hold OK on My Sports for Top bar; hold sport for reorder; hold All Events, UFC or Tables for its options when wired. Back dismisses.

**Screenshot.** `tv-sports-top-bar-options.jpg`, `tv-sports-sport-reorder.jpg`, `tv-sports-pill-options.jpg`

**Layout.** Right menus in the [shared menu frame](../../modern-interface/live-tv.md#right-menu-frame-and-tools); title/hint then actions in order.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-35A | **All Events** | In the bar / Not in the bar | Toggle that shortcut | Top bar menu |
| SPORT-35B | **UFC** | In the bar / Not in the bar | Toggle UFC | Top bar menu |
| SPORT-35C | Sport | Name and presence hint | Toggle that sport; clear current sport/league filter if removing it | Each active sport in Top bar menu |
| SPORT-35D | **Done** | Done | Dismiss | Last in Top bar or shortcut options |
| SPORT-35E | **Move left** | Move left | Swap with previous visible sport | Sport reorder; not first |
| SPORT-35F | **Move right** | Move right | Swap with next visible sport | Sport reorder; not last |
| SPORT-35G | **Remove sport** | Take it out of the top bar. Bring it back with the Sports button. | Hide sport and close | Sport reorder |
| SPORT-35H | **Edit League List** | Edit League List | Open league editor | All Events shortcut options only |
| SPORT-35I | **Remove from the top bar** | Remove from the top bar | Hide corresponding shortcut | Shortcut options |

**States.** Top bar hint **OK puts a button in the bar or takes it out. Hold OK on a sport in the bar to move it.** Sport reorder subtitle **Order in the top bar**. No stored override means active sports, All Events and UFC visible.

**Remote.** Hold OK opens; menu Up/Down and OK; Back closes without moving an item. Reorder limits are enforced even if navigation can land on a disabled row.

**Rules.** Saving visibility does not turn off the league, remove a follow or change sync state. Reorder visible IDs and preserve the rest after them.

**Settings that change it.** `MuiOrder` saved order and hidden lists, initially empty.

**Code.** `livetv/mui/MuiSports.kt::MuiSportsScreen` (`moveSport`, `manageOpen`, `pillMenu`), `MuiOrder`.

### SPORT-36 Sports settings

**What it's for.** Change Sports catalogue, playback, spoiler, reminders and replay behaviour.

**Opens from.** Sports gear or Settings Sports. Back closes active choice first, then returns to prior route.

**Screenshot.** `tv-sports-settings.jpg`

**Layout.** Settings groups in screen order: Your Teams (36A–C); Watching (36D–S, including match, autoplay and display switches); Reminders (36T–W); Channels (36X–AC); Replays & Highlights (36AE–AF). The Channel Checks control may also appear in the shared settings surfaces that call `SportsChannelChecksRow`. [Sports settings look](../../modern-interface/sports.md#options-and-sports-settings).

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-36A | **Teams and Leagues I Follow** | Follow list summary, first six names, then **and [N] more** when more than six | Open SPORT-09 | Sports on |
| SPORT-36B | **Arrange My Sports** | Ordering action — **The order of your teams' and leagues' rows on My Sports** | Arrange game rows/leagues | Sports on |
| SPORT-36C | **Leagues from** | Region name — **All Events shows your region's leagues, plus anything you follow** | Open SPORT-24 | Sports on |
| SPORT-36D | **Hide Scores** | Switch off by default — **For when you're watching on catch-up or later. Games show who's playing and when, but not the score** | Hide scores, result parts and alert display | Sports on |
| SPORT-36E | **Open choice** | Score Delay — **IPTV runs behind the live game. Scores, game clocks, results and scoring alerts wait this long so they don't show before you see it** | Opens choice dialog | Scores visible |
| SPORT-36E1 | Option | **Off** | Sets `scoreDelaySeconds` to 0 seconds | Score Delay chooser |
| SPORT-36E2 | Option | **15 seconds** | Sets `scoreDelaySeconds` to 15 seconds | Score Delay chooser |
| SPORT-36E3 | Option | **30 seconds** | Sets `scoreDelaySeconds` to 30 seconds (default) | Score Delay chooser |
| SPORT-36E4 | Option | **1 minute** | Sets `scoreDelaySeconds` to 60 seconds | Score Delay chooser |
| SPORT-36E5 | Option | **2 minutes** | Sets `scoreDelaySeconds` to 120 seconds | Score Delay chooser |
| SPORT-36E6 | Option | **3 minutes** | Sets `scoreDelaySeconds` to 180 seconds | Score Delay chooser |
| SPORT-36E7 | Option | **5 minutes** | Sets `scoreDelaySeconds` to 300 seconds | Score Delay chooser |
| SPORT-36F | **Open choice** | Match Card Design — **The look of the game cards on the Sports page** | Opens choice dialog | Sports on |
| SPORT-36F2 | Option | **Split** | Sets `cardDesign` to `split` (default) | Match Card Design chooser; first |
| SPORT-36F1 | Option | **Gradient** | Sets `cardDesign` to `color_fade` | Match Card Design chooser; second |
| SPORT-36F3 | Option | **Stacked** | Sets `cardDesign` to `stacked` | Match Card Design chooser; third |
| SPORT-36F4 | Option | **Tiles** | Sets `cardDesign` to `tiles` | Match Card Design chooser; fourth |
| SPORT-36G | **Score on the Info Bar** | On — **Shows the live score on Live TV's info bar while you watch a game** | Toggle player live score | Sports on |
| SPORT-36H | **Game Card on the Info Panel** | On — **Shows the game's card in the top right corner when you press OK while watching. Off: only the small score on the info bar** | Toggle corner/player panel | Score on the Info Bar on |
| SPORT-36I | **Pinned Scoreboards** | On — **Pin up to 3 live games (from the info bar or a game's page) and their scores stay in the top-left corner while you watch. Off: the pin button is hidden** | Allow pinned player boards | Sports on |
| SPORT-36J | **Goal Pop-ups While Watching** | On — **Show score changes from other games during full-screen Live TV. The game you are watching stays silent.** | Toggle other-game scoring pop-ups | Sports on |
| SPORT-36K | **Video Window in Sports** | On — **Games play in a window on the Sports page while you browse. Off: games open full screen, and the page uses the whole width** | Enable inline live video | Sports on |
| SPORT-36L | **Simple game cards** | Off — **Flat cards with team names and scores, no logos or artwork. Scrolls the most smoothly** | Change to simple card rows | Sports on |
| SPORT-36M | **Jump Between Cards** | Off — **The highlight moves in one step instead of the cards sliding** | Move highlight in one step | Sports on |
| SPORT-36N | **Show Spread** | Off — **Shows the favorite and the betting line on games, like KC -3.5. During and after a game, ✓ means the favorite is covering and ✗ that it isn't. Lines come from ESPN, which has none for some leagues and for games more than a few days away** | Show line and available spread state | Sports on |
| SPORT-36O | **Only Games on My Channels** | Off — **Leaves out games none of your channels show. Games of teams you follow always show** | Hide unmatched except followed teams | Sports on |
| SPORT-36P | **Include Hidden Groups** | Off — **Channels in groups you hid from Live TV also count for games. Hidden channels and playlists stay out** | Include group-hidden channels in matching, not hidden channels or sources | Sports on |
| SPORT-36Q | **Best Channel First** | On — **Sorts by resolution, then FPS. With checks on, working feeds come first.** | Prefer confidence/quality sort | Sports on |
| SPORT-36R | **Mode picker** | Game Autoplay — **What happens when you select a live game.** | Opens picker; asks what happens on OK on a live game | Sports on |
| SPORT-36R1 | No automatic play | **Off** | Opens game page on OK; default | Game Autoplay picker |
| SPORT-36R2 | Immediate play | **Play immediately** | Plays the top match allowed by the current playlist and parental rules | Game Autoplay picker |
| SPORT-36R3 | Verified play | **Check streams first** | Checks ordered candidates before selecting | Game Autoplay picker |
| SPORT-36S | **Open choice** | Streams to Check — **Maximum number of streams autoplay checks before picking a source.** | Opens choice dialog | Check streams first selected |
| SPORT-36S1 | Option | **1** | Sets `gameAutoplayChecks` to 1 stream | Streams to Check chooser |
| SPORT-36S2 | Option | **2** | Sets `gameAutoplayChecks` to 2 streams | Streams to Check chooser |
| SPORT-36S3 | Option | **3** | Sets `gameAutoplayChecks` to 3 streams (default) | Streams to Check chooser |
| SPORT-36S4 | Option | **4** | Sets `gameAutoplayChecks` to 4 streams | Streams to Check chooser |
| SPORT-36S5 | Option | **5** | Sets `gameAutoplayChecks` to 5 streams | Streams to Check chooser |
| SPORT-36T | **Remind Me About My Teams** | On — **A message before your teams play, with a button to watch. Games you set a reminder on are always reminded** | Toggle automatic follow reminders | Sports on |
| SPORT-36U | **Open choice** | How Early — **When the reminder comes up** | Opens choice dialog | Sports on |
| SPORT-36U1 | Option | **When it starts** | Sets `remindMinutes` to 0 minutes | How Early chooser |
| SPORT-36U2 | Option | **5 minutes before** | Sets `remindMinutes` to 5 minutes | How Early chooser |
| SPORT-36U3 | Option | **10 minutes before** | Sets `remindMinutes` to 10 minutes | How Early chooser |
| SPORT-36U4 | Option | **15 minutes before** | Sets `remindMinutes` to 15 minutes (default) | How Early chooser |
| SPORT-36U5 | Option | **30 minutes before** | Sets `remindMinutes` to 30 minutes | How Early chooser |
| SPORT-36U6 | Option | **60 minutes before** | Sets `remindMinutes` to 60 minutes | How Early chooser |
| SPORT-36V | **Switch to the Game Automatically** | Off — **When a reminder goes off, Nuvio switches to the game a minute before it starts (with 10 seconds to cancel). Only while Nuvio is open. Each game's own choice on its page comes first** | Default reminder tune behaviour | Sports on |
| SPORT-36W | **Scoring Alerts** | Off — **A small card in the corner when one of your teams scores, and the final score when the game ends, wherever you are in the app. Leagues you follow get scoring alerts too. For leagues in high-scoring sports like basketball, only the final score.** | Alert for followed teams/leagues | Sports on |
| SPORT-36X | **Backup order** | Live TV order summary — **How Backups, Quick Channels and Sports game pages sort a channel's feeds, and which one Sports picks** | Open SPORT-21 | Sports on |
| SPORT-36Y | **Find Channels Again** | Looks through your channels and guide for today's games now | Refresh matching | Sports on |
| SPORT-36Z | **Channels From** | All regions default — **Each game lists only this region's (or language's) channels, with the others one click away. Also on each game's page** | Open SPORT-24 | Sports on |
| SPORT-36AA | **Preferred Channel Groups** | None or count — **Channels in these groups go to the top of every game's list (your UK sports channels, say). Without any, channels from your region come first** | Open SPORT-24 | Sports on |
| SPORT-36AB | **Your Channel Links** | None or count — **Channels you picked with Fix Channel for a network, a team, a league or one game. See them, or remove one** | Open SPORT-37 | Sports on |
| SPORT-36AC | **Forget My Channel Fixes** | None or count — **All channels you picked (or took off) with Fix Channel, including the ones used for whole networks** | Open confirmation SPORT-37 | Sports on |
| SPORT-36AD | **Open choice** | Channel Checks | Opens choice dialog | Sports on |
| SPORT-36AD1 | Option | **Off** | Sets `autoCheckChannels / checkChannelsDuringPlayback` to false / false (default) | Channel Checks chooser |
| SPORT-36AD2 | Option | **Auto when idle** | Sets `autoCheckChannels / checkChannelsDuringPlayback` to true / false | Channel Checks chooser |
| SPORT-36AD3 | Option | **Auto with preview** | Sets `autoCheckChannels / checkChannelsDuringPlayback` to true / true | Channel Checks chooser |
| SPORT-36AE | **Show Highlights** | On — **A finished game's page lists highlights, recaps and big plays. Off: only replays of the whole game (and condensed games, if they're on)** | Include clips and recaps in finished game | Sports on |
| SPORT-36AF | **Show Condensed Games** | On — **A finished game's page lists condensed games: the whole game cut down to the action** | Include condensed cuts | Sports on |
| SPORT-36AG | Enable | **Turn On** | Enables Sports | Sports Is Turned Off |
| SPORT-36AH | Data credit | Scores, schedules, team logos and colors come from ESPN's free public feed. Some event dates come from sporting-events.org, and the wrestling schedule and logos from TheSportsDB. Darts, snooker, rugby and other sports they don't cover are found in your own TV guide. | Read only; no link | Footer when the About section is displayed |

**States.** Heading **Sports**, subtitle **Scores and schedules, and which of your channels show each game**. Disabled heading **Sports Is Turned Off**; body **The Sports page, game reminders and scores on the info bar are off. It's switched on and off in Settings → Live TV & extras → Home & menu.** **Turn On** enables it. Empty follows summary: **Nothing yet. Follow teams and leagues to see them on My Sports.** **Updating Sports…** for manual refresh notice. Channel Checks explains **Checks channel availability, resolution and FPS.** The picker explains **Checks run on game pages and on grouped stations in the TV guide.** Off: **Skip automatic checks.** Auto when idle: **Check when no stream is open.** Auto with preview: **Check while live video plays if that IPTV login has a spare connection.**

**Remote.** Up/Down, OK toggles/opens; Back closes inner selector. No auto commit on focus. Numeric-looking choices take OK, not number keys.

**Rules.** Toolbar eye writes the same setting as Hide Scores. Changing display delay doesn't change EPG time. Don't require an add-on or account to read scores. Auto-check is independent of autoplay's verification.

**Settings that change it.** Sports model fields are stored in `sports` JSON; sidebar separately; defaults in table. Names by row: `hideScores`, `scoreDelaySeconds`, `cardDesign`, `scoreOnInfoBar`, `cornerCard`, `pinnedScores`, `goalPopups`, `videoWindow`, `plainGameRows`, `jumpBetweenCards`, `showSpread`, `onlyOnMyChannels`, `includeHiddenGroups`, `bestChannelFirst`, `gameAutoplay`, `gameAutoplayChecks`, `remindMyTeams`, `remindMinutes`, `autoSwitch`, `scoringAlerts`, `channelRegion`, `preferredGroups`, `autoCheckChannels`, `checkChannelsDuringPlayback`, `showHighlights`, `showCondensed`. Channel order uses separate Live TV keys (SPORT-21).

**Code.** `ui/screens/settings/SportsSettingsContent.kt` settings groups, picker branches, `SportsChannelChecksRow`; `livetv/sports/SportsModels.kt::SportsSettings`, `fromJson`, `toJson`; `SportsScoreDelay.kt::CHOICES`.

### SPORT-37 Channel links and forget confirmation

**What it's for.** Inspect and undo manual Sports fixes without affecting team follows or playlists.

**Opens from.** Your Channel Links or Forget My Channel Fixes in SPORT-36. Back closes confirmation then links/settings.

**Screenshot.** `tv-sports-channel-links.jpg`, `tv-sports-forget-fixes.jpg`

**Layout.** Scrollable links list (label and selected channel); separate two-action confirmation.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-37A | Saved link | Link label and channel, or channel gone | Remove exact link | Existing game/team/network/league link |
| SPORT-37B | **Forget All Channel Fixes** | Reset action | Open confirmation | Links dialog |
| SPORT-37C | **Forget Them** | Confirm | Clear game/network/team/league links and rejected matches | Confirmation |
| SPORT-37D | **Cancel** | Dismiss | Keep links/fixes | Confirmation |

**States.** Links title **Your channel links**, helper **OK removes a link. Its games go back to finding their channel by themselves.** Confirm with **Forget your channel fixes?** and **Sports goes back to finding channels by itself. Your teams and settings stay.** **No links yet. On a game, hold OK → Fix Channel, pick the right channel, then choose a network or a team to keep using it.** when no links. Removal notice: **Removed: [label]**. League Networks override is separate from this reset.

**Remote.** Up/Down, OK; Back cancels. Confirm is not activated by merely focusing it.

**Rules.** Clear `networkChannels`, `eventChannels`, `blocked`, `teamChannels`, `leagueChannels` only. Don't wipe `leagueNetworkChannels`, follows, region or ordering.

**Settings that change it.** All named link containers start empty.

**Code.** `ui/screens/settings/SportsSettingsContent.kt` links and forget branches; `livetv/sports/SportsRepository.kt::removeLink`, `clearFixes`.

### SPORT-38 Shared data, matching, refresh and sync

**What it's for.** Keep scores independent of stream discovery and avoid loading the same data on every row or frame.

**Opens from.** Background for hub, game, follow/table picker and player. Manual entry points: Find Channels Again, Fix channel → Find Channels, reopening game and starting playback. No separate data screen. Back cancels owning visible requests when specified, not the repository service shared by other pages.

**Screenshot.** `tv-sports-refresh-status.jpg`

**Layout.** Status appears in caller: hub notice, game channels/replays or transient autoplay overlay. There is no raw provider information shown.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-38A | Score lane | Schedules, live score, events and results | Read cache, refresh due leagues, emit partial results | Foreground and Sports enabled or viewed |
| SPORT-38B | IPTV lane | EPG/name/network candidates | Match independently of score state and add-on availability | A playlist not disabled or hidden supplies a channel admitted by parental rules, and the guide/name/manual evidence matches the event |
| SPORT-38C | Add-on live lane | Installed sports add-on stream candidates | Warm/discover/refresh only from configured add-ons | An installed, enabled sports add-on can search the opened or warmed game; POST uses the replay path, not live retry |
| SPORT-38D | Replay lane | Catch-up, replay types and clips | Query when finished, resolve on play | Game state and sources permit |

**States.** Keep prior good scores through failed feed rounds; don't clear an event list because one league failed. Hub notices when stale/matching; game copy and priorities in SPORT-15/16/22/28. **No streams available** is not the same as **Not in your channels' guides right now.** A stream check result doesn't prove a broadcast match and a match doesn't prove stream availability.

**Remote.** No focus or independent D-pad. Cancel per-game search via dialog Back. Manual refresh is an action, not a toggle.

**Rules.**

| Process | Rebuild rule | Code |
|---|---|---|
| Feed identity and windows | ESPN scoreboards/schedules and shared score cache; alternate team/event fixtures, TheSportsDB for supported gaps, guide-created events, regional broadcast data; merge by provider event identity and match equivalent events, retaining schedules/metadata. Day strip ±7 days; league past 45 days and season window up to 12 months for appropriate browse data. Don't swap broadcaster name for playlist identity. | `livetv/sports/SportsRepository.kt::updateOnce`, `updateWeek`, `updateAhead`, `updatePast`, `updateTsdb`, `updateFixtures`, `matchingInputEvents`; `SportsFeeds.kt`, `SportsEventListings.kt` |
| Loop vs fetch age | Wake every 10 seconds when looking without video, 20 seconds when looking with video, 30 seconds with no viewers; requests still obey age. Live or −15/+10 min fast leagues: around 30 seconds when viewed; non-live fast: 5 minutes. League of the current game, with live scores enabled, refreshes after 60 seconds. Followed live: 45 seconds with alerts, 90 seconds without; followed idle: 30 minutes. On-demand playback only keeps required scores: live 45 seconds, others 5 minutes. | `SportsRepository.kt::updateLoop`, `updateOnce` |
| Background and foreground | Shared index ages to 1 minute while scores watched, otherwise 5 minutes. Other-league age buckets: nearby live 45 minutes, no results 6 hours, all finished/off 4 hours, otherwise 2 hours; low-memory floor 3 hours. Delay non-priority league work after home load (180 s / 240 s fallback); failed league waits at least 1 minute before ordinary retry. | `SportsRepository.kt::scoresWatched`, `otherLeagueEvery`, `updateOnce` |
| Slow lanes | TV listings every 4 hours, team colours/fixtures every 12 hours; week/ahead, non-league and roster work independent of live rounds. Do not postpone live scores behind full-season data. Speculation waits while on-demand video plays; low-memory runs lanes serially. Typical concurrency 4 for score rounds, 3 for wide schedule lanes, 1 in serial mode. | `SportsRepository.kt::updateLoop`, `updateOnce`, `updateWeek`, `updatePast`, `updateSchedules` |
| Summary cache | Store up to 50 summaries; live same-signature answer 25 seconds, other 30 minutes; delay displayed incidents with score state. | `SportsRepository.kt::loadSummary`, `SUMMARY_CACHE_SIZE`; `SportsScoreDelay.kt::apply`, `playsUpTo` |
| IPTV eligibility | Use enabled, visible playlists and channels allowed by parental controls; group-hidden allowed only by switch; channel-hidden/playlist-hidden/locked not usable without permission. Consider manual links, matched guide slots and names; compare time, aliases for sides/league and localized guide terms. Exclude filler, wrong game and expired links. Normal upcoming match horizon 56 hours; forced query can look earlier. | `SportsRepository.kt::matchChannels`, `runMatch`, `findChannelsForGame`; `SportsMatcher.kt::match`, `termsFor`, `termsInGuideLanguages`, `fillerOrLoop`, `AHEAD_MS` |
| Match confidence, normal order | Manual band ≥150 first; group/region preference next; normal confidence bands ≥80, ≥55 and lower; reported resolution, fps, raw score, then shorter channel name. Without Best Channel First: manual, preference, score, channel number. Move doubtful last. National guide threshold 62, regional 52, lone-team 58. User's Channel Order can change the result set/order; don't group across that custom sort. | `SportsMatcher.kt::orderedMatches`, `capMatches`, `preferenceRank`, `match`; `SportsChannelSort.kt` |
| Scheduled match work | Minimum gap 10 minutes for full re-match, 2 minutes for quick round; scheduled refresh 15 minutes and local midnight +1 minute, with guide changes, picks and manual actions able to wake work. Open-game local searches revisit absent match on minute-scale. Save ranked matches and prune invalid channels on playlist change. | `SportsRepository.kt::matchLoop`, `matchOrDefer`, `runMatch`, `openGame`, `restoreMatches`, `dropMatchesOf` |
| Add-on lookup | Installed/enabled add-ons with appropriate live or replay catalogue resources only. Rank catalogues by sport/league/date; inspect at most six primary catalogues, first two efficiently, try distinct live entries (up to three per resolver pass), cap stream rows to 12 per add-on. Replay lookup also examines up to two highlight lists, six distinct hit IDs, and up to ten pages in deep search. Candidate score uses team/opponent/name/time; filter notice/nonplayable links, deduplicate URLs. Add-on match baseline 100 does not mean verified stream. | `SportsAddonSource.kt::find`, `liveFor`, `vodFor`, `deepLook`, `streamsOf`, `gameScore` |
| Early loading | Warm focused game after 600 ms; abort or share duplicate request work instead of spawning per scroll item. Live add-on catalog TTL 90 seconds; finished replay catalogue 10 minutes recent, 60 minutes old. Video cache 30 minutes for results, 5 minutes for empty; game VOD freshness 10 minutes; live-player live look 3 minutes. | `SportsRepository.kt::warmGame`, `openGame`, `lookForVideos`, `lookForLiveStreams`; `SportsAddonSource.kt::vodTtl` |
| Retry and row stability | New open non-finished lookup: >2 h before start retry 15 min, >30 min retry 5 min, nearer 90 s. With any feeds, no faster than 5 min before +30 min. After +30 min or without a time, stop if found or after 20 rounds; otherwise 90 s. POST does not run live retry loop. Add-ons answer independently; keep prior same-add-on rows until replacement or 30 min expiry after empty lookup, except playing. Removed/disabled add-ons drop, ordered results stay stable. | `SportsAddonRetry.kt::nextDelayMs`, `merge`, `update`; `SportsRepository.kt::lookInAddons` |
| Play-time verification | Refresh expired link to the same position/name or a unique matching name; never silently switch to a different feed. Wait for preview/manual check to yield the connection before real playback. Use region/permissions at playback as well as UI. | `SportsAddonRetry.kt::sameStream`; `SportsAddonSource.kt::renew`; `SportsViewModel.kt` play/preview handoff; `SportsAutoplay.kt::pick` |
| Score delay | Queue state, score, period/clock, incidents and finish state changes for the selected lag. Use raw time for scheduling/live match search; don't shift the actual event start to match an IPTV delay. With delay off use incoming score now. | `SportsScoreDelay.kt::apply`, `playsUpTo`; `SportsRepository.kt::events` |
| Profile sync | Shared Sports bundle includes `sports` and `sports_mine` when Sports part selected. `SportsFollowsSync` uses last synced base: merge additions/removals by identity (team league/id; reminder/alert event ID); migrate old leagues into pins; local reorder wins only if changed from base; OR onboarding flags; merge per-league listing source; keep unknown future fields. Retain profile boundaries. Top bar order/hides, cached data, active player/pins and recording files are not the `sports_mine` follows bundle. | `livetv/sync/SportsFollowsSync.kt::merge`; `SyncParts.kt` SPORTS_KEYS; `livetv/data/LiveTvPreferences.kt` profile key wiring; `livetv/mui/MuiSports.kt::MuiOrder` |

**Settings that change it.** Relevant keys/defaults in SPORT-36; automatic listing choice when no saved per-league override. Prefer one cache and background scheduler per app/profile context. Cache payloads and private stream identities are not exported in this reference.

**Code.** Function-level sources in table. TV reads were at `e048e94c7`; older screenshots don't prove current defaults or runtime performance.

### SPORT-39 Games strip over playback

**What it's for.** Change games or sources without leaving Live TV playback.

**Opens from.** The player's Sports Games action, with the existing stream in one pane. Back closes alternate streams first, then the strip. The general Multiview layout is documented separately.

**Screenshot.** `tv-sports-player-games.jpg`, `tv-sports-player-other-streams.jpg`

**Layout.** Bottom-centred strip. Header shows active row title and row position, or event title and **Other streams**; control row above game/stream cards, contextual remote hint below. One active game shelf at a time; focused card determines content, not a static pane index.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SPORT-39A | **Add pane** | Add pane | Passes current live channel/event into two-pane Sports Multiview | Single-player strip, enabled below four panes |
| SPORT-39B | **Remove pane** | Remove pane | Removes selected pane and renumbers results | Disabled in single-player strip; enabled when a caller has multiple panes |
| SPORT-39C | **Pane target** | Pane [N] | Chooses destination, resets alternate list | One control per pane when pane targeting is shown |
| SPORT-39D | **Channels** | Channels | Opens generic channel picker | Caller supplied a channels action; not single player |
| SPORT-39E | **Dismiss** | Close | Closes Sports strip | Always |
| SPORT-39F | Game | Ordered teams, status, matched channel or broadcast names | OK chooses a stream; hold OK opens alternatives without tuning; focus warms streams | Game list |
| SPORT-39G | Alternative | Channel and match evidence | OK tunes this specific key | Other streams list |

**States.** **No live games available** — **Your Sports games appear here when they are live or about to start.** when no rows. **No streams available** when selected alternatives have none. Its body is **Choose a game for this pane first.** if no game is selected or **No matched streams remain for [game].** if a game is selected. Hide Scores masks score text, not channel selection.

**Remote.** Left/Right traverses control, game or stream row; in game rows Up/Down changes shelf and Up from the top returns to controls; Down from controls enters content. At strip ends arrows stop. Hold OK on a game opens streams; Back from alternatives restores game list. No digit shortcut in strip. A match is per event/channel key and rechecked for permission before tune.

**Rules.** Live TV preserves active channel's Sports event identity when opening two-pane mode. Don't reopen a previous game's score merely because it used the same station. Focus warm-up is independent of selection. Only one active player viewing lease for this strip.

**Settings that change it.** `hideScores` off; player `panelBackground`; current profile's permitted channels.

**Code.** `livetv/sports/SportsGameStrip.kt::SportsGameStrip`, `StripGameCard`, `StripStreamCard`; `livetv/ui/LiveTvPlayerScreen.kt` `sportsGamesOpen` branch; `livetv/sports/SportsWatchLaunch.kt`.

## Route, panel and dialog inventory

| Route/panel/dialog family found | Sections |
|---|---|
| Hub, My Sports, All Events, sport filter, league page, cards, style chooser, side details | SPORT-01–05 |
| All leagues, league context/reorder, Tables, team card | SPORT-06–08 |
| Follow, Following, Pick Your Teams, Edit League List, order, guide names, excluded titles, source selection | SPORT-09–11 |
| League Networks, network options, copies, channel override picker | SPORT-12–13 |
| Game drawer/embedded video, actions, Channels, Replays, Overview/Lineups, Form, Table, Info, Top Players, Win Chance | SPORT-14–20, SPORT-27 |
| Sort/recheck, shared Channel Order, fix, channel picker, scope, region/language/groups, record, finished game tuner | SPORT-21–26 |
| Autoplay and cancel, reminder, switch countdown, score alerts/goal and pins/player info | SPORT-28–31 |
| UFC landing/event, league clips, top bar options/reorder | SPORT-32–35 |
| Sports settings, choices, saved links and clear confirmation, cache/refresh/sync | SPORT-36–38 |
| Player games/other streams and Sports-to-Multiview entry | SPORT-39 |

General player, account, guide editor, recording library and the Multiview layout are not Sports-owned screens. This reference describes their Sports entry points; it does not replace those screen references. The older non-modern route bodies in `livetv/sports/SportsScreen.kt` are not a second selectable interface; their shared dialogs are cited where called by Modern.
