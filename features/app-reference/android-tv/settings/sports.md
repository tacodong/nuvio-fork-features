# Sports

Open Settings → Live TV & extras → Sports, then Your Teams, Watching, Reminders, Channels or Replays. These options control followed teams, game cards and scores, reminders, and how the app finds a channel for each game. Back closes the open chooser, then returns to the Settings headings. The visual reference is [Options and Sports settings](../../../modern-interface/sports.md#options-and-sports-settings).

Screenshot: `tv-settings-sports.jpg`. Subtitle: “Scores and schedules, and which of your channels show each game”. When disabled, “Sports Is Turned Off” tells you “The Sports page, game reminders and scores on the info bar are off. It's switched on and off in Settings → Live TV & extras → Home & menu.” **Turn on** re-enables it. Up/Down move between rows; OK opens or changes the row; Back dismisses open dialogs. Except where indicated, saved keys below are fields in the `sports` JSON value in Live TV preferences and travel with the Sports part of Live TV setup sync and in Drive backup.

## Your Teams

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-01 | Teams and Leagues I Follow | Nothing yet. Follow teams and leagues to see them on My Sports. Otherwise shows the first 6 names and remaining count. | **Nothing followed**; select teams, leagues or search words | `sports_mine`, Live TV preferences | Always | Adds matches and rows to My Sports for followed entries. | Live TV setup sync / Drive backup |
| SET-SPORT-02 | Arrange My Sports | The order of your teams' and leagues' rows on My Sports | **Built-in order**; arrange the followed rows | Sports follows and league order in Live TV preferences | Always | Changes which followed rows appear first. | Live TV setup sync / Drive backup |
| SET-SPORT-03 | Leagues from | All Events shows your region's leagues, plus anything you follow | **Same as this TV ([region])**, United States, United Kingdom, Ireland, Canada, Australia & New Zealand, Somewhere else | `region` | Always | Sets the default regional league list without dropping followed leagues. | Live TV setup sync / Drive backup |

Following opens the full-screen team picker; Back closes and marks Sports set up. Arrange My Sports opens the arranging dialog. Leagues from opens the options in the order shown; OK chooses immediately and Back leaves the current selection. Code: `ui/screens/settings/SportsSettingsContent.kt` → `SportsSettingsContent`, `teams`, `arrange`, `region`; `livetv/sports/SportsCatalog.kt` → `regions`, `shown`; `livetv/sync/SportsFollowsSync.kt`.

## Watching

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-04 | Hide Scores | For when you're watching on catch-up or later. Games show who's playing and when, but not the score | **Off** / On | `hideScores` | Always | Suppresses score spoilers while keeping matchup and time. | Live TV setup sync / Drive backup |
| SET-SPORT-05 | Score Delay | IPTV runs behind the live game. Scores, game clocks, results and scoring alerts wait this long so they don't show before you see it | Off, 15 seconds, **30 seconds**, 1 minute, 2 minutes, 3 minutes, 5 minutes | `scoreDelaySeconds` | Hide Scores off | Delays score and game-clock state relative to the live feed. | Live TV setup sync / Drive backup |
| SET-SPORT-06 | Match Card Design | The look of the game cards on the Sports page | **Split**, Gradient, Stacked, Tiles | `cardDesign` | Always | Cycles the four card designs; legacy unsupported designs fall back to Split. | Live TV setup sync / Drive backup |
| SET-SPORT-07 | Score on the Info Bar | Shows the live score on Live TV's info bar while you watch a game | Off / **On** | `scoreOnInfoBar` | Always | Adds the matched game's score to the playback info bar. | Live TV setup sync / Drive backup |
| SET-SPORT-08 | Game Card on the Info Panel | Shows the game's card in the top right corner when you press OK while watching. Off: only the small score on the info bar | Off / **On** | `cornerCard` | Score on the Info Bar on | Adds the larger game card to the fully open info panel. | Live TV setup sync / Drive backup |
| SET-SPORT-09 | Pinned Scoreboards | Pin up to 3 live games (from the info bar or a game's page) and their scores stay in the top-left corner while you watch. Off: the pin button is hidden | Off / **On** | `pinnedScores` | Always | Allows up to three scores pinned over the picture. | Live TV setup sync / Drive backup |
| SET-SPORT-10 | Goal Pop-ups While Watching | Show score changes from other games during full-screen Live TV. The game you are watching stays silent. | Off / **On** | `goalPopups` | Always | Allows other-game goal pop-ups in full-screen Live TV. | Live TV setup sync / Drive backup |
| SET-SPORT-11 | Video Window in Sports | Games play in a window on the Sports page while you browse. Off: games open full screen, and the page uses the whole width | Off / **On** | `videoWindow` | Always | Uses a preview panel rather than switching to full screen. | Live TV setup sync / Drive backup |
| SET-SPORT-12 | Simple game cards | Flat cards with team names and scores, no logos or artwork. Scrolls the most smoothly | **Off** / On | `plainGameRows` | Always | Replaces artwork-heavy cards with text-first cards. | Live TV setup sync / Drive backup |
| SET-SPORT-13 | Jump Between Cards | The highlight moves in one step instead of the cards sliding | **Off** / On | `jumpBetweenCards` | Always | Moves between focused games without the sliding transition. | Live TV setup sync / Drive backup |
| SET-SPORT-14 | Point Spread | Shows the favorite and the betting line on games, like KC -3.5. During and after a game, ✓ means the favorite is covering and ✗ that it isn't. Lines come from ESPN, which has none for some leagues and for games more than a few days away | **Off** / On | `showSpread` | Always | Displays available spread data and refreshes it when switched on. | Live TV setup sync / Drive backup |
| SET-SPORT-15 | Only Games on My Channels | Leaves out games none of your channels show. Games of teams you follow always show | **Off** / On | `onlyMyChannels` | Always | Filters unmatched games but preserves games of followed teams. | Live TV setup sync / Drive backup |
| SET-SPORT-16 | Include Hidden Groups | Channels in groups you hid from Live TV also count for games. Hidden channels and playlists stay out | **Off** / On | `includeHiddenGroups` | Always | Expands matching to hidden groups without restoring individually hidden channels or playlists. | Live TV setup sync / Drive backup |
| SET-SPORT-17 | Best Channel First | Sorts by resolution, then FPS. With checks on, working feeds come first. | Off / **On** | `bestChannelFirst` | Always | Ranks working feeds first when checked, then quality and frame rate. | Live TV setup sync / Drive backup |
| SET-SPORT-18 | Game Autoplay | What happens when you select a live game. | **Off**, Play immediately, Check streams first | `gameAutoplay` | Always | Opens game details, opens the top-ranked stream, or checks for a working source first. | Live TV setup sync / Drive backup; unset mode remains unset until explicitly chosen |
| SET-SPORT-19 | Streams to Check | Maximum number of streams autoplay checks before picking a source. | 1, 2, **3**, 4, 5 streams | `gameAutoplayChecks` | Game Autoplay is Check streams first | Caps connection attempts while choosing a source. | Live TV setup sync / Drive backup |
| SET-SPORT-20 | Channel Checks | Checks channel availability, resolution and FPS. | **Off**, Auto when idle, Auto with preview | `autoCheckChannels`, `checkChannelsDuringPlayback` | Always | Shares the automatic-check policy between game pages and grouped guide stations. | Live TV setup sync / Drive backup |

Code: `SportsSettingsContent.kt` → `SportsSettingsContent` (`watching`), `ChannelChecksSetting`; `livetv/sports/SportsModels.kt` → `SportsSettings.toJson`; `SportsScoreDelay.kt`, `SportsAutoplay.kt`, `SportsRepository.kt`; `livetv/mui/MuiCardMath.kt` → `CardStyle.offered`.

### Game Autoplay and Channel Checks

| ID | Dialog | Option | Description and action |
|---|---|---|---|
| SET-SPORT-21 | Game Autoplay | Off | Open the game and choose Watch or a channel. |
| SET-SPORT-22 | Game Autoplay | Play immediately | Open the top-ranked source in full screen. |
| SET-SPORT-23 | Game Autoplay | Check streams first | Open the best working source in full screen. If a check can’t confirm a stream, choose from the game’s channels. |
| SET-SPORT-24 | Channel Checks | Off | Skip automatic checks. |
| SET-SPORT-25 | Channel Checks | Auto when idle | Check when no stream is open. The row shows “Idle only”. |
| SET-SPORT-26 | Channel Checks | Auto with preview | Check while live video plays if that IPTV login has a spare connection. The row shows “With preview”. |

Channel Checks adds “Checks run on game pages and on grouped stations in the TV guide.” Each single-choice dialog focuses the current value, OK saves and closes, and Back cancels. Score Delay and Streams to Check use their names and the ordered choices above. Code: `SportsSettingsContent.kt` → `ChannelChecksSetting`, `gameAutoplay`, `gameAutoplayChecks`, `scoreDelay`.

## Reminders

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-27 | Remind Me About My Teams | A message before your teams play, with a button to watch. Games you set a reminder on are always reminded | Off / **On** | `remindMyTeams` | Always | Adds automatic reminders for followed teams without removing individually marked games when off. | Live TV setup sync / Drive backup |
| SET-SPORT-28 | How Early | When the reminder comes up | When it starts, 5 minutes before, 10 minutes before, **15 minutes before**, 30 minutes before, 60 minutes before | `remindMinutes` | Always | Sets the lead time before the match. | Live TV setup sync / Drive backup |
| SET-SPORT-29 | Switch to the Game Automatically | When a reminder goes off, Nuvio switches to the game a minute before it starts (with 10 seconds to cancel). Only while Nuvio is open. Each game's own choice on its page comes first | **Off** / On | `autoSwitch` | Always | Starts the game automatically if not cancelled and not overridden for that game. | Live TV setup sync / Drive backup |
| SET-SPORT-30 | Scoring Alerts | A small card in the corner when one of your teams scores, and the final score when the game ends, wherever you are in the app. Leagues you follow get scoring alerts too. For leagues in high-scoring sports like basketball, only the final score. | **Off** / On | `scoringAlerts` | Always | Enables app-wide notifications for followed games. | Live TV setup sync / Drive backup |

How Early opens “Remind me” with the six values shown. OK saves and closes, Back cancels. Code: `SportsSettingsContent.kt` → `remindLabel`, `remind`, `reminders`; `SportsModels.kt` → `SportsSettings`.

## Channels

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-31 | Backup order | Opens the same ranking controls as Changing channels. | See [Changing channels](watching.md#changing-channels). | `backup_group_by`, `backup_group_order`, `backup_quality_order`, `backup_source_order`, Live TV preferences | Always | Changes the backup feeds' grouping and rank for games and ordinary TV. | Live TV setup sync / Drive backup |
| SET-SPORT-32 | Find Channels Again | Looks through your channels and guide for today's games now | Run now | No setting | Disabled during refresh | Rebuilds the game/channel matches from current data. | this device only |
| SET-SPORT-33 | Channels From | Each game lists only this region's (or language's) channels, with the others one click away. Also on each game's page | **All regions**, English (UK, US, Ireland, Canada, Australia), United Kingdom, United States, Ireland, Canada, Australia & New Zealand, Spanish, French, German, Italian, Portuguese, Dutch, Polish, Turkish, Arabic, Russian | `channelRegion` | Always | Filters game channels and gives the chosen region or commentary language priority. | Live TV setup sync / Drive backup |
| SET-SPORT-34 | Preferred Channel Groups | Channels in these groups go to the top of every game's list (your UK sports channels, say). Without any, channels from your region come first | **None**; toggle any listed group | `preferredGroups` | Always | Prioritizes selected groups after channels explicitly fixed by the user. | Live TV setup sync / Drive backup |
| SET-SPORT-35 | Your Channel Links | Channels you picked with Fix Channel for a network, a team, a league or one game. See them, or remove one | **None**; remove a listed link | `networkChannels`, `teamChannels`, `leagueChannels`, `eventChannels` | Always | Removes a manual choice and lets automatic matching take over for it. | Live TV setup sync / Drive backup |
| SET-SPORT-36 | Forget My Channel Fixes | All channels you picked (or took off) with Fix Channel, including the ones used for whole networks | Confirm with Forget Them | Manual links and blocked matches in `sports` | Enabled when fixes exist | Resets manually forced and blocked matches without changing followed teams. | Live TV setup sync / Drive backup |

**Preferred Channel Groups** is 620 dp wide with a list up to 420 dp high. “OK ticks a group. Its channels go to the top of each game's list, above channels from elsewhere. Channels you picked with Fix Channel still come first.” Groups containing “sport” appear first, then alphabetically within each partition. Each row shows a check and channel count; OK saves immediately. **Your Channel Links** uses the same dimensions, groups links by kind, shows their chosen channel or missing-channel status, and removes the focused link immediately on OK. Focus goes to the replacement row, the last remaining row, or **Forget all fixes** when none remain. **Forget your channel fixes?** reads “Sports goes back to finding channels by itself. Your teams and settings stay.” **Forget Them** (initial focus after 80 ms) clears fixes; **Cancel** or Back leaves them. Code: `SportsSettingsContent.kt` → `GroupsDialog`, `LinksDialog`, `clear`, `channelRegion`, `channelOrder`; `SportsChannelRegion.kt` → `ChannelRegions`; `SportsRepository.kt` → `channelLinks`, `removeLink`, `clearFixes`.

## Replays

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-37 | Show Highlights | A finished game's page lists highlights, recaps and big plays. Off: only replays of the whole game (and condensed games, if they're on) | Off / **On** | `showHighlights` | Always | Includes highlight-length videos on finished game pages. | Live TV setup sync / Drive backup |
| SET-SPORT-38 | Show Condensed Games | A finished game's page lists condensed games: the whole game cut down to the action | Off / **On** | `showCondensed` | Always | Includes condensed games separately from full replays and highlights. | Live TV setup sync / Drive backup |

The footnote reads “Scores, schedules, team logos and colors come from ESPN's free public feed. Some event dates come from sporting-events.org, and the wrestling schedule and logos from TheSportsDB. Darts, snooker, rugby and other sports they don't cover are found in your own TV guide.” Code: `SportsSettingsContent.kt` → `replays`, `about`; `SportsModels.kt` → `SportsSettings`.

## Still to check

- SET-SPORT-01, SET-SPORT-02 — Finish the ordered picker and reorder actions, empty states, and remote focus.
- SET-SPORT-03, SET-SPORT-33 — Verify exact region labels, order, and the automatic region fallback on an unset device.
- SET-SPORT-27–30 — Verify notification permission prompts, alert timing, and exceptions for games with a manual reminder.
- SET-SPORT-34–36 — Enumerate per-link correction actions and their confirmation or empty copy.
