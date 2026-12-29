# Sports

Open Settings → Live TV & extras → Sports, then pick Teams & leagues, Watching, Alerts, Channels, or Replays. The settings back arrow returns to Sports headings; Escape dismisses an open picker without applying an unchosen value. The sports cards themselves are specified in [Modern Interface: Sports](../../../modern-interface/sports.md). Screenshot slot: [`desktop-settings-sports.jpg`](../images/desktop-settings-sports.jpg).

![Desktop: settings sports](../images/desktop-settings-sports.jpg)

## Teams & leagues

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-03 | Leagues from | Current region name | **Automatic ([detected region])**, then supported regions | `region` in `sports`, Live TV preferences | Always | Changes the default mix of leagues; an explicit choice overrides the device region. | Live TV setup sync / Drive backup |

This heading contains only Leagues from. Choose a region to save and close, or **Cancel**. There are no Teams and Leagues I Follow or Arrange My Sports rows here. Code: `LiveTvSettingsPage.kt` → `SportsTeams`; `SportsFollowing.kt` → `SportsRegionRow`; `SportsCatalog` → `regionOf` and `regions`.

## Watching

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-18 | Game Autoplay | What happens when you tap a live game. | **Off**, Play immediately, Check streams first | `gameAutoplay` in `sports`, Live TV preferences | Always | Selects whether and how a source opens without an extra click. | Live TV setup sync / Drive backup |
| SET-SPORT-19 | Streams to Check | Maximum number of streams autoplay checks before picking a source. | 1, 2, **3**, 4, 5 streams | `gameAutoplayChecks` in `sports` | Autoplay is Check streams first | Limits the candidates checked for autoplay. | Live TV setup sync / Drive backup |
| SET-SPORT-04 | Hide scores | No scores or results anywhere in Sports (for watching later) | **Off** / On | `hideScores` in `sports` | Always | Hides scoring UI and disables scoring alerts. | Live TV setup sync / Drive backup |
| SET-SPORT-05 | Score Delay | IPTV runs behind the live game. Scores, game clocks, results and scoring alerts wait this long so they don't show before you see it | Off, 15 seconds, **30 seconds**, 1 minute, 2 minutes, 3 minutes, 5 minutes | `scoreDelaySeconds` in `sports` | Hide scores is off | Delays score updates to match a delayed feed. | Live TV setup sync / Drive backup |
| SET-SPORT-07 | Live scores on channels | The score of the game a channel is showing, on its row in the channel list | Off / **On** | `phoneChannelScores`, falls back to `scoreOnInfoBar` in `sports` | Always | Puts the current game's score in the channel list. | Live TV setup sync / Drive backup |
| SET-SPORT-10 | Goals in the game you're watching | A short card in the corner when the game you are watching scores, with the live table; tap it for the game panel | Off / **On** | `phoneGoalPopups`, falls back to `goalPopups` in `sports` | Hide scores is off | Shows goals for the stream being watched, not the Android TV other-game goal alerts. | Live TV setup sync / Drive backup |
| SET-SPORT-08 | Game corner card | Show the current game when Live TV controls are open. | Off / **On** | `cornerCard` in `sports` | Live scores on channels is on | Shows the current game with the playback controls. | Live TV setup sync / Drive backup |
| SET-SPORT-09 | Pinned Scoreboards | Pin up to three live games from their game pages during playback. | Off / **On** | `pinnedScores` in `sports` | Always | Enables pinned scoreboards. | Live TV setup sync / Drive backup |
| SET-SPORT-06 | Match Card Design | Choose how team colours appear behind games. | **Split**, Gradient, Stacked, Tiles | `cardDesign` in `sports` | Always | Changes game-card color treatment. | Live TV setup sync / Drive backup |
| SET-SPORT-17 | Best Channel First | List each feed by resolution and frame rate when you open a game. | Off / **On** | `bestChannelFirst` in `sports` | Always | Prefers higher-resolution/higher-frame-rate feeds. | Live TV setup sync / Drive backup |

**Game Autoplay** options save immediately. Off is displayed before any explicit mode is saved.

| ID | Choice | Description on screen | Action |
|---|---|---|---|
| SET-SPORT-21 | Off | Open the game and choose Watch or a channel. | Does not autoplay. |
| SET-SPORT-22 | Play immediately | Play the top-ranked source. | Opens the best-ranked listed source without checks. |
| SET-SPORT-23 | Check streams first | Play the best working source. If a check can’t confirm a stream, choose from the game’s channels. | Checks up to the configured maximum. |

Code: `LiveTvSettingsPage.kt` → `SportsWatching`, `GameAutoplay`, `GameAutoplayChecks`, `ScoreDelay`, `CardDesign`; `SportsModels.kt` → `SportsSettings`; `SportsRepository.kt`.

## Alerts

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-SPORT-01 | Game Alerts | Notifications when your teams' games start and when they score. Leagues you follow get scoring alerts too. | Open sheet | No setting | Always | Shows the alert settings below. | this device only |
| SET-SPORT-27 | Remind Me About My Teams | A notification before each game of a team or league you follow (games you tap Remind me on always get one) | Off / **On** | `remindMyTeams` in `sports` | Game Alerts | Schedules alerts for followed teams or leagues. | Live TV setup sync / Drive backup |
| SET-SPORT-28 | How early | Selected interval | At the start, 5 minutes, 10 minutes, **15 minutes**, 30 minutes, 60 minutes | `remindMinutes` in `sports` | Game Alerts | Sets the lead time. | Live TV setup sync / Drive backup |
| SET-SPORT-29 | Open the game from the reminder | Tapping a reminder plays the channel showing the game straight away (when one is sure), instead of opening the game's page | **Off** / On | `phoneReminderPlays` in `sports` | Game Alerts | Uses the reminder click to play a confirmed match. Does not switch a running stream unprompted. | Live TV setup sync / Drive backup |
| SET-SPORT-30 | Scoring Alerts | A notification when a team you follow scores and when the game ends, and the live score at the top of your screen while they play. Leagues you follow get scoring alerts too. For leagues in high-scoring sports like basketball, only the final score. | **Off** / On | `scoringAlerts` in `sports` | Disabled when Hide scores is on | Schedules score and final alerts. | Live TV setup sync / Drive backup |

With scores hidden, the description reads “Scores are hidden (Sports settings), so there are no score alerts”; the switch displays off without erasing the saved choice. The notification status rechecks every 2 seconds. If unavailable, the sheet says “Notifications are off for Nuvio + IPTV, so game alerts can't show.” with a **Turn on** button. Desktop reports exact alarms available, so **Alerts on time** is not rendered. The How early picker saves on click; **Cancel** leaves the old time. Code: `GameAlertsUi.kt` → `GameAlertsRow`, `GameAlertsSheet`; `RecordingPlatform.desktop.kt`; `SportsModels.kt`.

## Channels and replays

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SPORT-33 | Channels from | Current region name | **All**, then channel regions | `channelRegion` in `sports` | Channels | Narrows match-feed suggestions by origin. | Live TV setup sync / Drive backup |
| SET-SPORT-34 | Preferred Channel Groups | [count] selected. Matching channels from these groups appear first. | **None**; select multiple groups | `preferredGroups` in `sports` | Channels | Promotes matches from selected groups but leaves other matches available. | Live TV setup sync / Drive backup |
| SET-SPORT-20 | Channel checks | Check suggested channels for availability, resolution, and FPS. | **Off**, Only when idle, Allow with preview | `autoCheckChannels`, `checkChannelsDuringPlayback` in `sports` | Channel probe available | Grades suggested feeds; in preview mode this uses a second connection. | Live TV setup sync / Drive backup |
| SET-SPORT-36 | Forget My Channel Fixes | — | Clear | Sports channel correction maps | Channels | Clears manual matches and exclusions immediately. | Live TV setup sync / Drive backup |
| SET-SPORT-37 | Show highlights | A finished game's page lists highlights, recaps and big plays. Off: only replays of the whole game (and condensed games, if they're on) | Off / **On** | `showHighlights` in `sports` | Replays | Shows shorter replay items. | Live TV setup sync / Drive backup |
| SET-SPORT-38 | Show condensed games | A finished game's page lists condensed games: the whole game cut down to the action | Off / **On** | `showCondensed` in `sports` | Replays | Shows condensed-game items. | Live TV setup sync / Drive backup |

In Preferred Channel Groups, **Search groups** narrows the options; a group shows “Channels: [count]”. Empty: “No channel groups found.” An unavailable selected group says “Not in your current channel list. This saved preference is kept.” There are no separate Backup order, Find Channels Again, or Your Channel Links rows in these headings. Code: `SportsFollowing.kt` → `SportsChannelsFromRow`, `SportsPreferredGroupsRow`, `SportsClearFixesRow`; `LiveTvSettingsPage.kt` → `SportsChannels`, `SportsReplays`, `SportsChannelChecks`; `SportsRepository.kt`.

### Channel checks

The selected option is marked on open. Clicking a different option saves both check switches and closes; Cancel and Escape do not change them.

| ID | Option | Description on screen |
|---|---|---|
| SET-SPORT-24 | **Off** | Skip automatic checks. |
| SET-SPORT-25 | Only when idle | Check on the open game page when video isn’t playing. |
| SET-SPORT-26 | Allow with preview | Also check during a game preview. Uses a second stream connection. |
| D-SET-SPORT-02 | Cancel | — |

## On another Desktop page

| TV ID | TV control | On Desktop |
|---|---|---|
| SET-SPORT-31 | Backup order | SET-WATCH-11 on [Watching](watching.md) |

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-SPORT-01 | Teams and Leagues I Follow | The Desktop Teams & leagues settings heading has only Leagues from. |
| SET-SPORT-02 | Arrange My Sports | No ordering action in the Desktop Teams & leagues settings heading. |
| SET-SPORT-11 | Video Window in Sports | No corresponding Sports Watching switch. |
| SET-SPORT-12 | Simple game cards | No corresponding Sports Watching switch. |
| SET-SPORT-13 | Jump Between Cards | No corresponding remote-navigation switch. |
| SET-SPORT-14 | Point Spread | No corresponding Sports Watching switch. |
| SET-SPORT-15 | Only Games on My Channels | No corresponding setting in these Sports headings. |
| SET-SPORT-16 | Include Hidden Groups | No corresponding setting in these Sports headings. |
| SET-SPORT-32 | Find Channels Again | No corresponding action in Sports Channels settings. |
| SET-SPORT-35 | Your Channel Links | No corresponding list in Sports Channels settings. |

## Still to check

- SET-SPORT-03, SET-SPORT-33 — List exact region choices and verify the source of the detected-region label.
- SET-SPORT-27–30 — Verify reminder fallback from older TV copies, all unavailable-notification states, and transfer eligibility.
- SET-SPORT-34, SET-SPORT-36 — Verify group picker selection states and whether clearing corrections asks for confirmation.
