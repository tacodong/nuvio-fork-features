# Sports — Samsung and LG

Source `7314b70d` (1.12.0). Sports is largely there, but customising is not: no top bar menus, card style chooser, guide names or excluded titles, recording, catch-up, add-on replays or spread, and no first-visit team picker. Score alerts, goal pop-ups and pinned scores behave differently. Sports settings open only from the Sports top bar, and follows and settings stay on the one TV (nothing syncs them). Samsung and LG run the same Sports screens.

### SPORT-01 Sports hub and toolbar

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-01A | Different | OK opens My Sports. Holding OK does nothing: there is no Top bar menu. No team picker opens on the first visit. | `js/ui/screens/sports/sportsScreen.js` (`topItems, onTopKey`) |
| SPORT-01A2 | Different | OK opens the schedules. Holding OK does nothing (no shortcut menu), and the button cannot be hidden. | `js/ui/screens/sports/sportsScreen.js` (`topItems, activateTop`) |
| SPORT-01A3 | Same | League Networks opens the network list. | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`render`) |
| SPORT-01B | Different | Sport buttons pick the sport. No hold menu, so sports cannot be moved or removed from the bar. | `js/ui/screens/sports/sportsScreen.js` (`topItems, activateTop`) |
| SPORT-01B2 | Different | UFC opens the UFC page. It is always in the bar; no hold options. | `js/ui/screens/sports/sportsScreen.js` (`topItems`) |
| SPORT-01C | Same | Tables opens the standings page. | `js/ui/screens/sports/tables/sportsTables.js` (`renderTables`) |
| SPORT-01C2 | Same | Hide Scores, or Show Scores while hidden. | `js/ui/screens/sports/sportsScreen.js` (`renderTopBar`) |
| SPORT-01C3 | Same | Multiview starts Sports Multiview with the video window's channel first. | `js/ui/screens/sports/overlay/sportsOverlayExtension.js` (`press`) |
| SPORT-01C4 | Same | Follow opens Pick Your Teams. | `js/ui/screens/sports/mysports/mySportsPage.js` (`openMySports`) |
| SPORT-01C5 | Same | Sports settings opens the Sports settings drawer. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-01D | Same | Clock, then "Scores may be out of date" after 10 minutes, else the matching notice. | `js/ui/screens/sports/sportsScreen.js` (`statusText`) |

### SPORT-02 My Sports

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-02A | Different | The big card shows status, score or vs, league, title, latest scoring and channel. It cannot be highlighted or opened: the highlight starts on the first row and Up from there goes to the top bar. | `js/ui/screens/sports/mysports/mySportsPage.js` (`settleFocus, moveRow`) |
| SPORT-02B | Same | Up to five teams with streak or points; the game's and followed teams are shaded; hidden with Hide Scores. | `js/ui/screens/sports/sportsParts.js` (`spotlightTable`) |
| SPORT-02C | Different | A row per followed team, league and name, with older games to the left and a last-result pill. The combined live and upcoming row is built but dropped whenever any followed row has games; its heading reads "Live and today" although it holds up to eight days. | `js/ui/screens/sports/mysports/mySportsPage.js` (`rowsWithGames`), `js/ui/screens/sports/mysports/mySportsParts.js` (`rowHeader`) |
| SPORT-02D | Same | "Follow" on the empty page and "Follow more" below the last row. | `js/ui/screens/sports/mysports/mySportsPage.js` (`renderTop, pressControl`) |

### SPORT-03 All Events, sport and league schedules

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-03A | Same | Yesterday, Today, Tomorrow or weekday and date, 7 days each way. | `js/ui/screens/sports/sportsScreen.js` (`renderDays`) |
| SPORT-03B | Same | Live matches, This week, Upcoming events, Finished. | `js/ui/screens/sports/sportsScreen.js` (`computePage`) |
| SPORT-03C | Same | First seven Football circles; tiles for other sports. | `js/ui/screens/sports/sportsScreen.js` (`renderLeagueBar`) |
| SPORT-03C2 | Same | "See all" for Football (in the Leagues heading). | `js/ui/screens/sports/sportsScreen.js` (`renderLeagueBar`) |
| SPORT-03C3 | Same | "All leagues" for other sports. | `js/ui/screens/sports/sportsScreen.js` (`renderLeagueBar`) |
| SPORT-03D | Same | League name, sport and a Table button where there is a table. | `js/ui/screens/sports/sportsScreen.js` (`renderHub, openLeagueTable`) |

### SPORT-04 Match cards and design chooser

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-04A | Same | PLAYING, LIVE, result, then start time. | `js/ui/screens/sports/sportsParts.js` (`matchBadge`) |
| SPORT-04B | Same | Event picture, else team crests or title. | `js/ui/screens/sports/sportsParts.js` (`matchCard`) |
| SPORT-04C | Same | Date when not today, shortened channel name, +N. | `js/ui/screens/sports/sportsParts.js` (`matchCard`) |
| SPORT-04D | Same | Bell on games with a reminder. | `js/ui/screens/sports/sportsParts.js` (`matchCard`) |
| SPORT-04E2, SPORT-04E, SPORT-04E4, SPORT-04E5, SPORT-04E3 | Missing | There is no card style chooser, at first use or later. Sports settings has only Gradient (default) and Split; Stacked and Tiles do not exist. | - |

### SPORT-05 Schedule side panel

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-05A | Same | Score band with time or state, score or vs, and league. | `js/ui/screens/sports/sportsScreen.js` (`renderSideContent`) |
| SPORT-05B | Different | "On N of your channels · Hold OK to watch it here", or TV names, table or ON YOUR CHANNELS. No "No table for cup games" line, and "Shows it at" has no 30-minute rule. | `js/ui/screens/sports/sportsScreen.js` (`renderSideContent`), `js/ui/screens/sports/sportsParts.js` (`guideLine`) |
| SPORT-05C | Same | NOW PLAYING with Latest scoring, WATCHING ON and "Also on". | `js/ui/screens/sports/sportsScreen.js` (`renderVideoSide`) |

### SPORT-06 All leagues and league options

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-06A | Same | Flag or globe and name. | `js/ui/screens/sports/sportsScreen.js` (`renderDirectory`) |
| SPORT-06B | Same | "Show all competitions" for Football. | `js/ui/screens/sports/sportsScreen.js` (`renderDirectory, directoryGroups`) |
| SPORT-06C, SPORT-06C2 | Same | Move left and Move right on a pinned or followed league. | `js/ui/screens/sports/sportsScreen.js` (`openLeagueOptions`) |
| SPORT-06C3, SPORT-06C4 | Same | Pin [league] and Unpin [league]. | `js/ui/screens/sports/sportsScreen.js` (`openLeagueOptions`) |
| SPORT-06C5 | Different | No separate "Stop following [league]" here: Unpin covers it and no "removed" notice shows. | `js/ui/screens/sports/sportsScreen.js` (`openLeagueOptions`) |
| SPORT-06C6 | Different | Says "This league is in My Sports because you follow a team in it." It does not name the league or say to unfollow the team. | `js/ui/screens/sports/sportsScreen.js` (`openLeagueOptions`) |

### SPORT-07 Tables

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-07A | Different | League discs from follows and pins (plus European cups when you follow a European team), else up to 30. Holding OK opens league options. The empty text is "No tables for your leagues yet. Follow a league or team first." | `js/ui/screens/sports/tables/sportsTables.js` (`pickerLeagues, renderTables`) |
| SPORT-07B | Same | Rank, crest, name and up to eight columns; OK opens the team card. | `js/ui/screens/sports/tables/sportsTables.js` (`standingLine, renderTables`) |

### SPORT-08 Team card

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-08A | Different | "Follow [team]" or "Stop following [team]", without the star. | `js/ui/screens/sports/tables/sportsTables.js` (`activate`) |
| SPORT-08B | Different | A "Live: title" or "Next: title · date" line opens the game; there is no "Game info" button. | `js/ui/screens/sports/tables/sportsTables.js` (`activate`) |
| SPORT-08C | Missing | No "Watch now". | - |
| SPORT-08D | Missing | No reminder on the team card. | - |
| SPORT-08E | Missing | No "All their games" list. | - |
| SPORT-08F, SPORT-08G | Missing | No player roster or athlete details on the team card. | - |
| SPORT-08H | Missing | No drill-down screens, so no Back row. | - |

### SPORT-09 Pick Your Teams and Following

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-09A | Same | Following, then each sport, with counts. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`railHtml`) |
| SPORT-09B | Same | League pills. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`rightHtml`) |
| SPORT-09C | Same | Follow every game or Following every game. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`rightHtml`) |
| SPORT-09D | Same | Crest and name grid with star or plus. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`teamCard`) |
| SPORT-09E | Same | TEAMS, LEAGUES, NAMES and SUGGESTED FROM YOUR LEAGUES. Names can only be removed (see 09F). | `js/ui/screens/sports/mysports/mySportsEditor.js` (`following`) |
| SPORT-09F | Missing | No "Follow a name". The code that adds a name exists (`addWord` in the follows model) but nothing calls it. | - |
| SPORT-09F2 | Missing | No "Exclude titles…". | - |
| SPORT-09F3, SPORT-09F4, SPORT-09F5 | Same | Pick Your Teams, Edit League List and a close button in the header. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`renderEditor`) |

### SPORT-10 Edit League List and order menu

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-10A, SPORT-10A2, SPORT-10A3 | Same | Turn all on, Turn all off (followed leagues stay on) and "N of M on". | `js/ui/screens/sports/mysports/mySportsEditor.js` (`rightHtml, press`) |
| SPORT-10B | Different | Switch per league with "Following" under followed ones. No "From your guide" label. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`rightHtml`) |
| SPORT-10C | Same | Hold OK: "Order in Sports", Move up, Move down. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`MOVE_DIALOG`) |

### SPORT-11 Guide names, excluded titles and Event Listings

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-11A, SPORT-11A2, SPORT-11A4, SPORT-11A5 | Missing | No "Follow a name" prompt. The add function exists but nothing opens it. | - |
| SPORT-11A3 | Different | A saved name would show under NAMES and OK removes it, but this app has no way to save one. | `js/ui/screens/sports/mysports/mySportsEditor.js` (`following, press`) |
| SPORT-11B, SPORT-11B2, SPORT-11B3, SPORT-11B4, SPORT-11B5, SPORT-11B6, SPORT-11B7, SPORT-11B8 | Missing | No excluded-titles screens. The listings code reads an exclusion list that nothing on screen can fill. | - |
| SPORT-11C, SPORT-11C2, SPORT-11C3 | Missing | No Event Listings choice. The listings code reads a per-league choice that nothing on screen can set. | - |

### SPORT-12 League Networks

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-12A | Different | Same rows and guide lines, but copies read "+N more" instead of "+N copies". | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`networkRows`) |
| SPORT-12B | Same | Black preview until the picture starts, PLAYING tag and programme details. | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`networkDetails`) |

### SPORT-13 Network options and picker

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-13A | Same | Watch full screen. | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`renderMenu`) |
| SPORT-13A2 | Different | Copies sit in an "Other copies" submenu instead of being listed in the menu. | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`renderMenu`) |
| SPORT-13A3 | Same | Pick a different channel. | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`renderMenu`) |
| SPORT-13A4 | Same | Back to automatic. | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`renderMenu`) |
| SPORT-13B | Different | The field reads "Search channels…", a blank search lists every channel, group names match too and no result reads "No channels found." | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`startSearch`) |

### SPORT-14 Game drawer and action row

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-14A | Same | Rich pre-game header (table place, win chance, form, countdown, last meeting) or a plain one; event art for single events. | `js/ui/screens/sports/gametabs/gameHeader.js` (`gameHeading`) |
| SPORT-14B | Different | Match name, venue and table places, but never a spread. | `js/ui/screens/sports/gametabs/gameHeader.js` (`gameHeading`) |
| SPORT-14C | Same | Remind me or Reminder on. | `js/ui/screens/sports/mysports/mySportsActions.js` |
| SPORT-14C2 | Same | Auto-switch or Auto-switch on, with the same two notices. | `js/ui/screens/sports/mysports/mySportsActions.js` |
| SPORT-14D | Missing | No Record button; this app has no recording. | - |
| SPORT-14E | Missing | No "From the start" (no catch-up play from Sports). | - |
| SPORT-14F | Same | Score alerts or Score alerts on. | `js/ui/screens/sports/mysports/mySportsActions.js` |
| SPORT-14G | Different | Pin score or Pinned, but this list of pins is separate from the one used by Pin in the player. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): one list, shared with the player. | `js/ui/screens/sports/mysports/mySportsActions.js` |
| SPORT-14H | Same | Follow [team] or Following [team]. | `js/ui/screens/sports/mysports/mySportsActions.js` |
| SPORT-14I | Same | Watch live channel on finished games. | `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`WATCH_DIALOG`) |
| SPORT-14I2 | Different | Fix channel also shows on finished games. | `js/ui/screens/sports/channels/sportsChannels.js` (`openChannelOptions`), `js/ui/screens/sports/sportsScreen.js` (`actionButtons`) |
| SPORT-14J, SPORT-14J2 | Same | Channels tab before and during a game, Replays tab first after it. | `js/ui/screens/sports/sportsScreen.js` (`gameTabs`) |
| SPORT-14J3 | Same | Overview when there is something to show. | `js/ui/screens/sports/gametabs/gameTabs.js` (`makeTab`) |
| SPORT-14J4 | Different | Form shows only the game feed's form and meetings; there is no fallback from the table's form. | `js/ui/screens/sports/gametabs/gamePanels.js` (`formHtml`) |
| SPORT-14J5 | Same | Table for leagues with a standings feed, hidden with Hide Scores. | `js/ui/screens/sports/tables/sportsTables.js` (`available`) |
| SPORT-14J6, SPORT-14J7, SPORT-14J8 | Same | Info, Top Players and Win Chance. | `js/ui/screens/sports/gametabs/gameTabs.js` (`makeTab`) |

### SPORT-15 Channels tab

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-15A | Same | "N CHANNELS · BEST FIRST" or "YOUR ORDER"; "CHANNELS" when empty. | `js/ui/screens/sports/sportsScreen.js` (`renderWatchOn`) |
| SPORT-15B, SPORT-15B2, SPORT-15B3 | Missing | No All, IPTV or Add-ons filter. Add-on feeds are mixed into the one list. | - |
| SPORT-15C | Same | Sort · Recheck button. | `js/ui/screens/sports/sportsScreen.js` (`renderWatchOn`) |
| SPORT-15D | Different | Logo, name, guide line, progress and PLAYING, MAYBE, BEST and quality tags. A working check shows no "Working" word, only problems do. | `js/ui/screens/sports/channels/gameChannelRows.js` (`feedRow`) |
| SPORT-15E | Different | "+ N from other regions" and "Only X channels" are inside the Sort · Recheck menu, not under the list. | `js/ui/screens/sports/channels/sportsChannels.js` (`openChannelOptions`) |

### SPORT-16 Replays and highlights tab

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-16A | Missing | No full match replay from catch-up. | - |
| SPORT-16B | Missing | No add-on replay rows: add-on replays are looked up but nothing lists them. The rows that do show come from ESPN and MLB (see L-SPORT-01). | - |
| SPORT-16C | Missing | No recordings. | - |
| SPORT-16D | Missing | No "Get Nuvio Live Sports" row. | - |

### SPORT-17 Overview tab and lineups

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-17A | Same | Per-period table. | `js/ui/screens/sports/gametabs/gamePanels.js` (`periodTable, overviewHtml`) |
| SPORT-17B | Same | "WHAT'S HAPPENED" list. | `js/ui/screens/sports/gametabs/gamePanels.js` (`overviewHtml`) |
| SPORT-17C | Same | Matches, Fight card, Results, Leaderboard, Final leaderboard or Running order. | `js/ui/screens/sports/gametabs/gamePanels.js` (`overviewHtml`) |
| SPORT-17D | Same | Lineups and Hide lineups. | `js/ui/screens/sports/gametabs/gamePanels.js` (`overviewHtml`) |
| SPORT-17D2 | Same | Team stats side by side. | `js/ui/screens/sports/gametabs/gamePanels.js` (`overviewHtml`) |

### SPORT-18 Form and Table tabs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-18A | Different | "FORM · LAST FIVE" and "LAST MEETINGS" (not "Last meeting: …"); no table-form fallback. | `js/ui/screens/sports/gametabs/gamePanels.js` (`formHtml`) |
| SPORT-18B | Different | Short cut of the table with the two teams marked, but no "Both teams in this game are shaded" line. | `js/ui/screens/sports/tables/sportsTables.js` (`render`) |
| SPORT-18C | Different | "OK: full table" leaves the game for the Tables page instead of expanding in place. | `js/ui/screens/sports/tables/sportsTables.js` (`onOk`) |

### SPORT-19 Info tab and broadcasts

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-19A, SPORT-19A2, SPORT-19A3, SPORT-19A4, SPORT-19A5, SPORT-19A6 | Same | Kick-off or Starts, Stadium, Referee, Attendance and Weather. | `js/ui/screens/sports/gametabs/gamePanels.js` (`infoHtml`) |
| SPORT-19B, SPORT-19B2, SPORT-19B3 | Missing | No Spread, Opening Spread or Against the Spread, and no Show Spread setting. | - |
| SPORT-19C, SPORT-19C2 | Same | On TV and Round. | `js/ui/screens/sports/gametabs/gamePanels.js` (`infoHtml`) |

### SPORT-20 Top Players and Win Chance tabs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-20A | Same | Leading performers with stats. OK also opens a player card here (see L-SPORT-05). | `js/ui/screens/sports/gametabs/gameTabs.js` (`makeTab`) |
| SPORT-20B | Same | Win probability with history or odds. | `js/ui/screens/sports/gametabs/gamePanels.js` (`chanceBar`) |

### SPORT-21 Sort · Recheck, Channel Order and region overflow

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-21A | Different | "Channel order" opens a Sports-only order (playlist and add-on, quality, groups). It is not shared with Live TV and has no group-by choice. | `js/ui/screens/sports/channels/channelDialogs.js` (`orderRows`) |
| SPORT-21B | Same | Recheck, its notices and the working count. | `js/ui/screens/sports/channels/sportsChannels.js` (`openChannelOptions`), `js/livetv/sports/sportsProbe.js` (`checkSummary`) |
| SPORT-21C | Different | The other-regions choice is a line in this menu only. | `js/ui/screens/sports/channels/sportsChannels.js` (`openChannelOptions`) |

### SPORT-22 Fix channel

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-22A | Same | Find Channels and Finding channels…, with the same results text. | `js/ui/screens/sports/channels/channelDialogs.js` (`fixRows, startFind`) |
| SPORT-22B | Different | "Not this channel" rows include add-on feeds too, and a notice says the channel won't be used. | `js/ui/screens/sports/channels/channelDialogs.js` (`fixRows`) |
| SPORT-22C, SPORT-22D | Same | Pick the right channel… and Done. | `js/ui/screens/sports/channels/channelDialogs.js` (`fixRows`) |

### SPORT-23 Channel picker and link scope

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-23A | Same | "Type part of the channel's name". | `js/ui/screens/sports/channels/channelDialogs.js` (`pickerHead`) |
| SPORT-23A2 | Different | Results show playlist and group, not picture quality. | `js/ui/screens/sports/channels/channelDialogs.js` (`pickerRows`) |
| SPORT-23B, SPORT-23B2, SPORT-23B3, SPORT-23B4 | Same | Every network, every league event, every team, or Just this game, with the same notices. | `js/ui/screens/sports/channels/channelDialogs.js` (`fixPicker, scopeRows`) |

### SPORT-24 League region, Channels From and preferred groups

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-24A | Different | The row is "Your Region"; OK, Left or Right step through values in place with no picker. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-24A1, SPORT-24A2, SPORT-24A3, SPORT-24A4, SPORT-24A5, SPORT-24A6, SPORT-24A7 | Same | The same seven choices; the first is "[region] (this TV)". | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-24B | Same | Channels From opens a single-choice list. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-24B1 | Same | All regions. | `js/livetv/sports/sportsChannelRegion.js` (`ALL_CHANNEL_REGIONS`) |
| SPORT-24B2, SPORT-24B3, SPORT-24B4, SPORT-24B5, SPORT-24B6, SPORT-24B7, SPORT-24B8, SPORT-24B9, SPORT-24B10, SPORT-24B11, SPORT-24B12, SPORT-24B13, SPORT-24B14, SPORT-24B15, SPORT-24B16, SPORT-24B17 | Different | A region or language is offered only when your channels carry it, ordered by channel count. English appears only when there is a mix. | `js/livetv/sports/sportsChannelRegion.js` (`regionChoicesFor`) |
| SPORT-24C | Different | Opens the Channel Order dialog where groups are added and moved one at a time, not a tick list. | `js/ui/screens/sports/channels/channelDialogs.js` (`orderRows, groupPickerRows`) |

### SPORT-25 Record this game

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-25A, SPORT-25B, SPORT-25B2, SPORT-25B3, SPORT-25C, SPORT-25C2 | Missing | No recording anywhere in this app. | - |

### SPORT-26 Finished-game live channel picker

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-26A | Different | Lists matched and known-broadcaster playlist channels under "Watch live channel". Add-on feeds are never listed here. | `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`matchingChannels`) |
| SPORT-26B | Different | A "Search channels" field in the same dialog; no result reads "No matching channels." | `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`WATCH_DIALOG, channelRows`) |

### SPORT-27 Sports video window

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-27A, SPORT-27B, SPORT-27C | Same | Full screen, Game page and Stop. | `js/ui/screens/sports/sportsScreen.js` (`renderVideoSide, activateVideoSide`) |
| SPORT-27D | Same | OK again on the playing channel goes full screen. | `js/ui/screens/sports/sportsScreen.js` (`watchGame`) |

### SPORT-28 Game Autoplay and finding/checking overlay

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-28A | Same | Off (default): OK opens the game; holding OK plays the best channel in the window or full screen. | `js/ui/screens/sports/sportsScreen.js` (`selectGame, watchGame`) |
| SPORT-28B | Different | Play immediately plays the top allowed channel, but holding OK still plays instead of opening the game page. With the video window off there is then no way to open a matched live game from the schedule. | `js/ui/screens/sports/sportsScreen.js` (`selectGame, watchGame`) |
| SPORT-28C | Different | Labelled "Check first", with no description. Holding OK plays instead of opening the game page, as above. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/sportsScreen.js` (`autoplayGame`) |
| SPORT-28D | Same | 1 to 5, default 3, shown only with checking on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`gameAutoplayChecks`) |

### SPORT-29 Game reminder dialog

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-29A, SPORT-29B | Same | Watch on [channel], with "now" when armed. | `js/ui/screens/sports/mysports/mySportsAlerts.js` (`showReminder`) |
| SPORT-29C | Same | Don't switch to it. | `js/ui/screens/sports/mysports/mySportsAlerts.js` (`showReminder`) |
| SPORT-29D | Same | Open in Sports. | `js/ui/screens/sports/mysports/mySportsAlerts.js` (`showReminder`) |
| SPORT-29E, SPORT-29F | Same | Dismiss, or Close (it still switches). | `js/ui/screens/sports/mysports/mySportsAlerts.js` (`showReminder`) |

### SPORT-30 Auto-switch countdown

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-30A, SPORT-30B | Same | "Switching in N" from 10, with Switch now and Cancel. | `js/ui/screens/sports/mysports/mySportsAlerts.js` (`showCountdown`) |

### SPORT-31 Score alerts, goal pop-ups and pins

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-31A | Different | Alerts only for followed teams and games you asked for: followed leagues get none, and basketball alerts on every score. These alerts also ignore Score Delay. | `js/livetv/sports/sportsAlerts.js` (`scoringAlerts, alertGamesOn`), `js/ui/screens/sports/mysports/mySportsAlerts.js` (`events`) |
| SPORT-31B | Different | The reverse of Android: the pop-up is for the game you are watching, not other games, and only in low-scoring sports. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`tick`), `js/livetv/sports/sportsLive.js` (`goalPopupAllowed`) |
| SPORT-31C | Different | Abbreviations, score and clock, never a spread. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`renderScoreTag`) |
| SPORT-31D | Same | Game card in the top right while the controls are up. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`render`) |
| SPORT-31E | Different | Two separate pin lists of up to three each (game page and player), drawn by different code. A game pinned on its page does not show as pinned in the player. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): one list of up to three, drawn by the player. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`togglePin, render`), `js/ui/screens/sports/mysports/mySportsAlerts.js` (`drawPins`) |

### SPORT-32 UFC landing

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-32A | Different | The hero always says "NEXT EVENT", also while the event is live. | `js/ui/screens/sports/sportsScreen.js` (`renderGameCard`) |
| SPORT-32B | Different | "Trailers and highlights" lists only ESPN highlight and recap clips; no official trailers before an event. | `js/ui/screens/sports/sportsScreen.js` (`renderUfcClips`), `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`shelfClips`) |
| SPORT-32C | Different | Up to 14 posters tagged TODAY, NEXT or REPLAY; no live tag. | `js/ui/screens/sports/sportsScreen.js` (`renderGameCard`), `js/livetv/sports/sportsCurated.js` (`ufcPageData`) |

### SPORT-33 UFC event page

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-33A | Same | Watch while the event is not over. | `js/ui/screens/sports/sportsScreen.js` (`renderUfcDetail`) |
| SPORT-33B | Different | Remind me shows before any upcoming event, even one without a real start time. | `js/ui/screens/sports/sportsScreen.js` (`renderUfcDetail`) |
| SPORT-33C | Same | Where to watch lists up to eight channels. | `js/ui/screens/sports/sportsScreen.js` (`renderUfcDetail`) |
| SPORT-33D | Different | Shows ESPN clips, else a "Game replays" button; no add-on replays and no "Looking for videos…". | `js/ui/screens/sports/sportsScreen.js` (`renderUfcDetail`) |

### SPORT-34 Highlights & recaps shelf

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-34A | Check on screen | Clip tiles with type, title, source and length on sport and league schedules. The code does not filter them for Hide Scores; check whether titles give away results. | `js/ui/screens/sports/sportsScreen.js` (`renderHighlights`), `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`highlightTile`) |

### SPORT-35 Top bar options and sport reorder

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-35A, SPORT-35B, SPORT-35C, SPORT-35D, SPORT-35E, SPORT-35F, SPORT-35G, SPORT-35H, SPORT-35I | Missing | No top bar menus at all: nothing can be hidden, moved or removed. | - |

### SPORT-36 Sports settings

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-36A | Different | First four names then "…", not six and a count of the rest. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36B | Same | Arrange My Sports. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/mysports/mySportsEditor.js` (`openArrange`) |
| SPORT-36C | Different | Named "Your Region", changed in place. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36D | Same | Hide Scores, off. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36E | Different | Score Delay steps in place and stays listed with scores hidden. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36E1, SPORT-36E2, SPORT-36E3, SPORT-36E4, SPORT-36E5, SPORT-36E6, SPORT-36E7 | Same | Off, 15 and 30 seconds (default), 1, 2, 3 and 5 minutes. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36F | Different | Steps in place; described as "The look of cards with two team crests". | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36F2 | Different | Split is offered but is not the default. | `js/ui/screens/sports/sportsParts.js` (`matchCard`) |
| SPORT-36F1 | Different | Gradient is the default here. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36F3, SPORT-36F4 | Missing | No Stacked or Tiles. | - |
| SPORT-36G | Same | Score on the Info Bar, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36H | Different | Listed even when Score on the Info Bar is off. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36I | Different | Text says pins come from a game's page only; the player has its own Pin too. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36J | Different | Same name, opposite behaviour: it pops up for the game you are watching. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`tick`) |
| SPORT-36K | Same | Video Window in Sports, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36L, SPORT-36M, SPORT-36N | Missing | No Simple game cards, Jump Between Cards or Show Spread. | - |
| SPORT-36O | Different | The switch is shown and saved but nothing reads it, so it does nothing. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36P | Same | Include Hidden Groups, off. | `js/livetv/sports/sportsRepository.js` (`sportsChannels`) |
| SPORT-36Q | Same | Best Channel First, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36R | Different | Steps in place; described as "What happens when you open a live game's page". | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36R1, SPORT-36R2 | Same | Off (default) and Play immediately. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`gameAutoplay`) |
| SPORT-36R3 | Different | Labelled "Check first". | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36S | Different | Steps in place; values show as bare numbers. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36S1, SPORT-36S2, SPORT-36S3, SPORT-36S4, SPORT-36S5 | Same | 1 to 5, default 3. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`gameAutoplayChecks`) |
| SPORT-36T | Same | Remind Me About My Teams, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36U | Different | How Early steps in place with no picker. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36U1, SPORT-36U2, SPORT-36U3, SPORT-36U4, SPORT-36U5, SPORT-36U6 | Same | When it starts, 5, 10, 15 (default), 30 and 60 minutes before. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36V | Same | Switch to the Game Automatically, off. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36W | Different | Named "Scoring Alerts for My Teams"; no alerts for followed leagues and no final-only rule. | `js/livetv/sports/sportsAlerts.js` (`scoringAlerts`) |
| SPORT-36X | Different | Named "Channel Order" and is Sports only, not the Live TV backup order. | `js/ui/screens/sports/channels/channelDialogs.js` (`orderRows`) |
| SPORT-36Y | Same | Find Channels Again. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36Z | Different | "Filter game channels by region or language"; only choices your channels carry. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36AA | Different | Opens the Channel Order dialog instead of a tick list. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36AB | Different | Count of links, then a list that shows internal codes instead of names. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`showLinks, linkEntries`) |
| SPORT-36AC | Different | No count, always selectable, and it also clears League Networks picks. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SPORT-36AD, SPORT-36AD1, SPORT-36AD2 | Different | No Channel Checks choice. "Check channels automatically" On/Off in Channel Order covers Off and Auto when idle. | `js/ui/screens/sports/channels/channelDialogs.js` (`orderRows`) |
| SPORT-36AD3 | Missing | No checking while video plays. | - |
| SPORT-36AE, SPORT-36AF | Same | Show Highlights and Show Condensed Games, on. | `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`rowsFor`) |
| SPORT-36AG | Missing | No "Sports Is Turned Off" screen and no setting anywhere to turn Sports off. | - |
| SPORT-36AH | Missing | No data credit line. | - |

### SPORT-37 Channel links and forget confirmation

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-37A | Different | Each line is the internal key (a game, team, network or league code), not a label and channel. OK removes it at once with no notice. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`showLinks`) |
| SPORT-37B | Missing | No "Forget All Channel Fixes" in the links list; use the settings row. | - |
| SPORT-37C, SPORT-37D | Different | "Forget fixes" and "Keep my fixes" under the title "Forget My Channel Fixes", with no explanation. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |

### SPORT-38 Shared data, matching, refresh and sync

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-38A | Same | Scores load apart from channels, keep earlier results on a failed round and refresh live games. | `js/livetv/sports/sportsRepository.js` (`events`) |
| SPORT-38B | Same | Playlist channels are matched by guide, name, network and your picks, up to 56 hours ahead. | `js/livetv/sports/sportsMatcher.js` (`inMatchWindow`) |
| SPORT-38C | Same | Installed sports add-ons are searched for the opened game and their live feeds join the list. | `js/livetv/sports/sportsAddonSource.js` (`findAddonMatches`) |
| SPORT-38D | Different | Replays come from ESPN and MLB clips only; no catch-up and no add-on replays on screen. | `js/livetv/sports/sportsReplays.js` (`fetchReplays`) |

### SPORT-39 Games strip over playback

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SPORT-39A, SPORT-39B | Same | Add pane; Remove pane is greyed out with one picture. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`stripControls, pressControl`) |
| SPORT-39C | Same | One "P1" pane button. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`stripControls`) |
| SPORT-39D | Same | No Channels button in single-picture playback. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`stripControls`) |
| SPORT-39E | Same | Close. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`pressControl`) |
| SPORT-39F | Different | A game with no matched channel reads "No matched channel" instead of its broadcaster names. | `js/ui/screens/sports/overlay/sportsOverlayParts.js` (`gameCard`) |
| SPORT-39G | Same | Other streams with channel, group and why it matched. | `js/ui/screens/sports/overlay/sportsOverlayParts.js` (`streamCard`) |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-SPORT-01 | Samsung and LG only | Replay and highlight rows from ESPN and MLB (Replay, Condensed game, Recap, Highlights, Play). Android's page lists add-on, catch-up and recording rows instead. | `js/livetv/sports/sportsReplays.js` (`fetchReplays, replayDetail`) |
| L-SPORT-02 | Samsung and LG only | Colour keys during Live TV: red Game panel, green Games strip, yellow Pin score, blue Multiview. The strip also has Game and Pin buttons, and Down opens it when the channel was started from Sports. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`onKeyDown, keyHint, stripControls`) |
| L-SPORT-03 | Samsung and LG only | Holding OK on a channel row in a game opens Watch channel, Full screen and Fix channel. | `js/ui/screens/sports/channels/sportsChannels.js` (`openChannelOptions`) |
| L-SPORT-04 | Samsung and LG only | A Multiview button on the game page when the game has channels. | `js/ui/screens/sports/overlay/sportsOverlayExtension.js` (`buttons`) |
| L-SPORT-05 | Samsung and LG only | OK on a player in Top Players opens a player card with "THIS GAME". | `js/ui/screens/sports/gametabs/gameTabs.js` (`openPlayer`) |
| L-SPORT-06 | Samsung and LG only | League Networks options can also use a channel for matching broadcasts or for a whole league's games. | `js/ui/screens/sports/tables/sportsLeagueNetworks.js` (`renderMenu`) |

## Still to check

- Whether highlight clip titles give away results while Hide Scores is on (SPORT-34A).
- Card sizes, focus movement and the video window on a real Samsung and LG TV; this page is from the code only.
