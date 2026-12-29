# Recordings — Android TV

Source `e048e94c7`, paths below relative to `app/src/main/java/com/nuvio/tv/livetv/` unless stated. See [Modern interface](../../modern-interface/spec.md#units-and-scale) for scale and [live recording bar](../../modern-interface/player.md#catch-up-local-timeshift-and-recordings) for player visuals. A **schedule** is one airing; a **rule** generates future schedules. Times are local app clock unless specified.

### REC-01 Record now and Record until…

**What it's for.** Capture a channel immediately and optionally choose when it stops.
**Opens from.** Channel options › Record, Guide show menu › Record, live player Record or More › Record until…; Back returns to the caller without starting.
**Screenshot.** `tv-rec-until.jpg`
**Layout.** Modern right drawer, channel name second line, red mark on active recording. See the linked play-bar look.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-01A | Record | Red dot | Starts capture; a live programme action records that airing | Live channel/show |
| REC-01B | Stop recording | Stop action | Stops ongoing capture, keeps file | Locally recording |
| REC-01C | Until the show ends | First item | Captures until calculated end | Current show has available end |
| REC-01D | 30 minutes | Timer item | Sets stop to current instant + 30 min | Record until… |
| REC-01E | 60 minutes | Timer item | Sets stop to current instant + 60 min | Record until… |
| REC-01F | 90 minutes | Timer item | Sets stop to current instant + 90 min | Record until… |
| REC-01G | 2 hours | Timer item | Sets stop to current instant + 120 min | Record until… |
| REC-01H | 3 hours | Timer item | Sets stop to current instant + 180 min | Record until… |

**States.** Starting capture may surface a notice; if nothing can be written the entry fails rather than claiming completion. A missing listing removes “Until the show ends” only. Active recording suppresses Record until… in More.
**Remote.** Open More with OK, Up/Down selects duration, OK starts and exits; Back returns to More. Classic panel supports an explicit until stopped choice, and holding the classic Record action selects manual stop.
**Rules.** Explicit durations use the selection instant, not a grid programme start. Scheduled padding is not the same as arbitrary timer duration.
**Settings that change it.** Destination, storage fallback and global pre/post padding. With no saved values, `LiveTvPreferences.buildSettings` uses `LiveTvSettings` defaults: 2 min early and 5 min after; empty storage selection starts on this device.
**Code.** `mui/MuiPlayerPanels.kt` player sheets, `ui/LiveTvGearPanel.kt` Record/recordTime, `ui/ModernGear.kt`, `record/LiveTvRecorder.kt`, `record/LiveTvRecordingScheduler.kt`.

### REC-02 Recordings route and Recorded tab

**What it's for.** Find and watch saved or in-progress captures, with related episodes together.
**Opens from.** Side menu Recordings or Tools › Recordings; Back returns to Live TV or the caller, first closing any inner menu/details.
**Screenshot.** `tv-rec-recorded.jpg` · `tv-rec-detail.jpg` · `tv-rec-show.jpg`
**Layout.** Modern header tabs have 10 dp gaps. “Recording now” strip: 14 dp radius, 16 dp horizontal/8 dp vertical padding, 12 dp gaps, 10 dp dot, 140 dp progress, two 32 dp pills. Selected details hero is 170 dp with two summary lines for series, 300 dp with up to five for single capture. Actions use 26 dp horizontal pad and 10 dp gaps; series episode rows have 4 dp gaps. Classic poster grid six columns.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-02A | Recorded | Tab | Load saved captures | Header |
| REC-02B | Scheduled | Tab with count | Show upcoming schedules | Header |
| REC-02C | Series | Tab with rule count | Show recurring rules | Header |
| REC-02D | Recording settings | Gear | Opens storage/capture settings | Header |
| REC-02E | New Recording | Plus | Opens manual channel picker | Header |
| REC-02F | Watch | Pill on red strip | Plays the writing capture | Active capture |
| REC-02G | Stop | Pill on red strip | Stops capture | Active capture |
| REC-02H | Play | Play action | Play selection | Single not partially watched and playable |
| REC-02I | Resume | Play action with saved position | Resume selection | Single has resume position |
| REC-02J | Play from beginning | Replay action | Ignore resume position | Resume exists and not failed |
| REC-02K | Play next | Next episode name beside play | Play next selected episode | Series has next episode |
| REC-02L | Series options | Tune icon | View settings for matching rule | Recorded series has rule |
| REC-02M | Backup channels | Stacked icon | Pick series alternates | A matching non-keyword rule |
| REC-02N | Move to… | Move action | Select storage target | Completed, not failed, multiple choices |
| REC-02O | Move all to… | Move action | Pick target for grouped episodes | Multiple storage options and series |
| REC-02P | Delete | Trash | Confirm single delete | Single |
| REC-02Q | Delete All | Trash | Confirm deleting all episodes | Group |
| REC-02R | Episode row | Episode label and viewing state | Open episode actions | Group |

**States.** Completely empty: “No recordings yet” / “In the Live TV guide, hold OK on a show and choose Record or Record Series. Use + New Recording to schedule by time or keyword.” Empty Recorded tab: “Nothing recorded yet. What you record shows here.” Protected groups can instead show an unlock prompt; re-hide on lock. Active strip shows recorded length once positive, otherwise starting or starting plus problem. Up to two strips then a count of more.
**Remote.** Left/Right focus tabs and selects them in Modern header; Down enters content; Left/Right move between list and detail actions; hold OK on Watch/Stop or single detail actions opens more actions. OK on an episode opens episode options. Back returns toward selected list/tab/exit.
**Rules.** Recording progress is bounded 0–1. Watch state and resume are per recording; no replacement of local files with title matching. Use recording media identifier for play position. Art may be resolved later; failed capture still has actions.
**Settings that change it.** Modern interface; PIN lock; 12/24-hour clock; storage choices determine Move.
**Code.** `record/RecordingsScreen.kt` `RecordingsScreen`, `RecordingNowCard`, `RecordedCard`, `PosterThumb`; `record/MuiRecordings.kt` `MuiRecordingsHeader`, `MuiRecordedTab`, `MuiRecordingNow`, `MuiEpisodeRow`, `recordingProgress`.

### REC-02X Classic recorded show detail

**Opens from.** Classic Recorded poster grid › series folder; **Screenshot.** `tv-rec-classic-show.jpg`.
**Layout and focus.** Backdrop glow 260 dp high; left action column 310 dp, 40 dp gap to episode list, 120 dp episode art. First action focus after 80 ms; Right enters remembered episode, Left returns to remembered action. Back closes folder, or leaves page if opened directly by a launch request. See `record/RecordingShows.kt` `RecordedShowPage`, `RecordedEpisodeRow`; `record/RecordingsScreen.kt` open-folder branch.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-02X1 | **Play %1$s** | Next playable episode label | Open next episode | Next playable episode has no resume |
| REC-02X2 | **Resume %1$s** | Next playable episode label | Resume next episode | Next playable episode has resume |
| REC-02X3 | **Mark All as Watched** | Secondary pill | Mark each episode watched | Group not entirely watched |
| REC-02X4 | **Move All to…** | Secondary pill | Open batch destination picker | More than one storage choice |
| REC-02X5 | **Delete All Episodes** | Secondary pill | Open batch delete confirmation | Folder open |
| REC-02X6 | Episode row (dynamic text) | Episode title/number, station, capture time, viewing or failure state | OK plays playable episode; hold OK opens its action dialog | Each episode in group |

### REC-03 Scheduled and manual entry

**What it's for.** See one-time schedules, schedule a repeat by clock or capture titles matching a keyword.
**Opens from.** Scheduled tab; New Recording › channel picker, or channel options › Schedule recording. Back closes day/name/keyword dialogs before channel picker or opener.
**Screenshot.** `tv-rec-scheduled.jpg` · `tv-rec-channel-picker.jpg` · `tv-rec-schedule-form.jpg` · `tv-rec-keyword.jpg`
**Layout.** Scheduled rows grouped by local day. Modern form 620 dp; rows have 14 dp corners, 18 dp horizontal/12 dp vertical pad and 150 dp label column. Rows spaced 6 dp. Custom weekdays are seven 40 dp pills with 8 dp gaps. Classic form 520 dp, scrolls above footer.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-03A | Scheduled row | Title/channel/air time | Open action dialog | A schedule exists |
| REC-03B | **Cancel Recording** | Action | Drops the selected booking | Scheduled row dialog |
| REC-03C | Fix Match | Action | Correct metadata for the title | Scheduled row dialog |
| REC-03D | Close | Action | Dismisses without deleting | Scheduled row dialog |
| REC-03E | Channel | Picker choice in header, then selected name in form | Chooses from Favorites or recent stations; Modern form shows fixed chosen channel | New Recording / schedule form |
| REC-03F | Repeat | Never initially; Every day, Weekdays, Weekends, Custom | Sets which days to schedule | Form |
| REC-03G | Day | Today/Tomorrow or local date up to 30 days forward | Chooses one-time date | Never selected |
| REC-03H | Mon | Selected/clear | Toggle Monday | Custom |
| REC-03I | Tue | Selected/clear | Toggle Tuesday | Custom |
| REC-03J | Wed | Selected/clear | Toggle Wednesday | Custom |
| REC-03K | Thu | Selected/clear | Toggle Thursday | Custom |
| REC-03L | Fri | Selected/clear | Toggle Friday | Custom |
| REC-03M | Sat | Selected/clear | Toggle Saturday | Custom |
| REC-03N | Sun | Selected/clear | Toggle Sunday | Custom |
| REC-03O | Start time | Next quarter-hour by default | Left/Right adjust by 15 min, wrapping midnight | Modern form |
| REC-03P | Length | 2 h initial | Left/Right adjust by 30 min, constrained 30 min through 8 h | Modern form |
| REC-03Q | Name | Generated from channel and start, optional override | Open editable name prompt, Set commits | Form |
| REC-03R | Schedule | Red dot | Validate and schedule | Form |
| REC-03S | Keyword Recording | Action | Enter keyword subdialog | Form |
| REC-03T | Word or phrase | Empty field | Set keyword matching programme titles on this channel | Keyword dialog |
| REC-03U | Save | Primary action | Create rule, stay open for invalid/duplicate/failure | Keyword dialog |
| REC-03V | Cancel | Action | Discard changes and dismiss | Form/keyword dialog |

**States.** Scheduled empty: “Nothing scheduled. In the guide, hold OK on a show and choose Record.” Picker empty: “No favorites or recent channels yet.” Day required: “Pick at least one day to repeat on.” Past time: “That time has already passed. Pick a later day or time.” Classic invalid time: “Couldn't read \"%1$s\" as a time. Try 8:30 PM or 20:30.” Keyword subtitle “Match a word or phrase in programme titles on this channel.” Validation “Enter a word or phrase with at least one letter or number.” Duplicate “This keyword recording already exists on this channel.” Failure “Could not save the keyword recording. Try again.” Success “Keyword recording added”.
**Remote.** Up/Down visits rows; Left/Right steps stepper; OK on name enters text editor, OK on weekday toggles; OK on Schedule validates; Back cancels deepest dialog. Classic allows both 5-minute Left/Right steps and direct time entry on OK; see REC-03KX.
**Rules.** Default rounds to the next quarter hour, including next day if after midnight. Start and computed end are shown. Weekdays Monday–Friday, weekends Saturday/Sunday; custom starts empty. One-time schedules reject a past instant; repeat finds next eligible airing. Keyword lookahead is 7 days, retry for current matching live item 5 s.
**Settings that change it.** `use24HourClock`; global pre/post padding for guide schedules, per rule overrides below.
**Code.** `record/RecordingsScreen.kt` `ScheduledByDay`, `ScheduleRow`, `RecordingsScreen`; `record/ManualRecordingDialog.kt` `ManualRecordingDialog`, `ManualRecordingChannelPicker`, `RepeatDaysPicker`, `KeywordRecordingDialog`; `mui/MuiScheduleRecording.kt` `MuiScheduleRecording`, `StepRow`, `recordingStartMs`; `record/LiveTvRecordingScheduler.kt`.

### REC-03KX Classic Schedule a Recording and its child editors

**Opens from.** Same channel picker and channel actions as REC-03 while Modern is off. **Screenshot.** `tv-rec-classic-schedule.jpg` · `tv-rec-classic-repeat.jpg`.
**Layout and focus.** 520 dp form, heading **Schedule a Recording**, subtitle “◀ ▶ change the highlighted setting”; scrollable rows, footer order **Schedule**, **Cancel**, **Keyword Recording**. Initial **Day** focus. Both layouts default next quarter-hour, **Never**, 2 h, and generated **Name**. Both show “Ends at %1$s. Your Start Early and Keep Recording After times are added.” The repeated version adds “Records every week on these days until you stop it in Recordings.”

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-03KX1 | **Never** | Initial **Repeat** value | Enables **Day** and creates one-time booking | Repeat index 0 |
| REC-03KX2 | **Every day** | **Repeat** value | Schedules all seven days | Repeat index 1 |
| REC-03KX3 | **Weekdays** | **Repeat** value | Schedules Mon–Fri | Repeat index 2 |
| REC-03KX4 | **Weekends** | **Repeat** value | Schedules Sat/Sun | Repeat index 3 |
| REC-03KX5 | **Pick days** | Custom with no days | OK opens **Repeat on**; afterward use localized selected-day summary | Repeat index 4 |
| REC-03KX6 | **Day** | **Today**, **Tomorrow**, then `EEE d MMM` | Left/Right clamp 0–7 days; OK cycles 0–7 | Never only |
| REC-03KX7 | **Start time** | `HH:mm` or `h:mm a` | Left/Right change by 5 min modulo 24 h; OK opens editor | Classic form |
| REC-03KX8 | **Set** (time editor) | Hint **20:30** or **8:30 PM** | Apply parsed time, otherwise show invalid-time copy in REC-03 | Opened from **Start time** |
| REC-03KX9 | **Length** | `%1$d min`, `%1$d h`, or `%1$d h %2$d min` | Left/Right clamp 30–480 min by 30; OK steps and wraps to 30 min | Classic form |
| REC-03KXA | **Set** (name editor) | Current name, title **Recording name** | Set custom title; blank returns to generated name | Opened from **Name** |
| REC-03KXB | **Done** | In **Repeat on**, under seven weekday toggles | Close 420 dp picker retaining changes; Back has same effect | Custom picker open |

**Remote.** Left/Right step Repeat in a five-choice loop; OK advances preset except in Custom (opens **Repeat on**, subtitle “OK ticks a day”, initial focus Mon). Classic keyword panel focuses blank text; **Save** becomes **Saving…** and blocks duplicate submission. Back dismisses current child; exiting keyword restores focus to its launcher. The **New Recording** picker is 520 dp; rows `%1$d  %2$s`, capped at 380 dp scroll height; first row focused, or **Close** when empty. Subtitle: “Your favorites and recent channels. For any other channel, long-press it in the guide and choose Schedule a Recording.”
**Code.** `record/ManualRecordingDialog.kt` `ManualRecordingDialog`, `RepeatDaysPicker`, `ManualRecordingChannelPicker`, `KeywordRecordingDialog`; `mui/MuiScheduleRecording.kt` `MuiScheduleRecording` for the same five repeat values in Modern.

### REC-04 Series, recurring and keyword rules

**What it's for.** Control future episodes rather than edit one capture.
**Opens from.** Series tab, saved series › Series options, or Guide/channel actions create a rule. Back from options restores the current rule.
**Screenshot.** `tv-rec-rules.jpg` · `tv-rec-rule-options.jpg` · `tv-rec-rule-backups.jpg` · `tv-rec-rule-padding.jpg`
**Layout.** Modern list/detail. Selected detail hero 170 dp and two description lines; tiles show values across a row. Coming Up rows are 40 dp with 2 dp gaps and 110 dp day, 80 dp time columns. Separate action dialogs list padding and retention.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-04A | Recorded episodes | Episode count | Open filtered Recorded tab | Rule has episodes |
| REC-04B | Series options | Tune action | Show rule settings | Rule |
| REC-04C | **Stop Recording Series** | Stop action | Remove the future series rule | Series rule |
| REC-04D | **Stop Repeating** | Stop action | Remove future clock repeat | Clock rule |
| REC-04E | **Record: All Episodes** | Current coverage | Switch to new-only and close | Series currently includes all episodes |
| REC-04P | **Record: New Episodes Only** | Current coverage | Switch to all episodes and close | Series currently new-only |
| REC-04Q | **Stop Keyword Recording** | Stop action | Remove future keyword bookings, not captured files | Keyword rule |
| REC-04F | **Episodes to Keep: All** or **Episodes to Keep: Last %1$d** | Current limit | Open retention dialog | Series |
| REC-04R | **Recordings to Keep: All** or **Recordings to Keep: Last %1$d** | Current limit | Open retention dialog | Keyword rule |
| REC-04G | **Start Recording Early: %1$s** | Current inherited or explicit value | Open early-start dialog | Series/keyword options |
| REC-04H | **Keep Recording After: %1$s** | Current inherited or explicit value | Open extra-time dialog | Series/keyword options |
| REC-04I | Backup channels | Automatic state or Off | Open backup dialog | Non-keyword rule |
| REC-04J | Automatic | Check if active | Permit ranked eligible alternates | Backup dialog |
| REC-04K | Off | Check if active | Disable fallback for rule | Backup dialog |
| REC-04L | Feed row | Numbered channel and playlist/check | Toggle that feed for this series | Catch-up capable alternate |
| REC-04M | Feed without catch-up | Channel and explanatory label | Show no-catch-up notice; do not toggle | Alternate can't replay |
| REC-04N | Fix Match | Action | Correct underlying title match | Non-keyword rule |
| REC-04O | Close | Action | Return to parent | Rule dialog |

**States.** Empty: “No series set to record. In the guide, hold OK on a show and choose Record Series.” A rule can exist with no upcoming matches or no archived backup copies. Do not show fictitious scheduled entries when empty.
**Remote.** Up/Down rule list; Right enters selected pane; OK on value opens options; Up/Down then OK selects options; Back returns one level. Current values marked with a check.
**Rules.** -1 inherits global pad (2 min early/5 min after by default); use zero for explicit off. Catch-up save delay 10 min, retry delay 30 min, max three tries, busy queue wait 60 s, minimum useful resume time 60 s. Do not use a non-catch-up alternate for replay-based recovery.
**Settings that change it.** `recordPreMinutes`, `recordPostMinutes`; saved rule `newOnly`, `keepLast`, `preMin`, `postMin`, `backupsOff` and per-feed exclusions.
**Code.** `record/RecordingsScreen.kt` `RecordingsScreen` rule/backup/keep/pad menus; `record/MuiRecordings.kt` `MuiSeriesTab`, `MuiRuleTile`; `record/LiveTvRecordingScheduler.kt`.

### REC-04X Episodes to Keep / Recordings to Keep

**Opens from.** Corresponding value row in rule options. **Screenshot.** `tv-rec-04x.jpg`.
**Layout and remote.** `RecordingActionDialog` 480 dp, first available row focused after 80 ms, scroll area max 340 dp; current choice ends with `  ✓`. OK saves and dismisses; Back dismisses without a change.
**State copy.** Series copy: “%1$s: older episodes are deleted as new ones are recorded.” Keyword copy: “If you set a limit, older recordings from this rule are deleted as new ones are made.”

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-04X1 | **Keep All Episodes** | Choice | Saves `0` | Series |
| REC-04X2 | **Keep All Recordings** | Choice | Saves `0` | Keyword |
| REC-04X3 | **Keep the Last 1** | Choice | Saves `1` | Both |
| REC-04X4 | **Keep the Last 3** | Choice | Saves `3` | Both |
| REC-04X5 | **Keep the Last 5** | Choice | Saves `5` | Both |
| REC-04X6 | **Keep the Last 10** | Choice | Saves `10` | Both |

**Code.** `record/RecordingsScreen.kt`, `seriesKeepMenu` or `seriesPadMenu` branch; `record/LiveTvRecordingScheduler.kt`.

### REC-04Y Start Recording Early

**Opens from.** Corresponding value row in rule options. **Screenshot.** `tv-rec-04y.jpg`.
**Layout and remote.** `RecordingActionDialog` 480 dp, first available row focused after 80 ms, scroll area max 340 dp; current choice ends with `  ✓`. OK saves and dismisses; Back dismisses without a change.
**State copy.** Series copy: “%1$s: starts this long before each episode. Episodes already set change too. Default follows Settings › Live TV & extras › Recordings & downloads.”
Keyword copy: “Applies to every match of this rule, including recordings already scheduled. Default follows the Live TV Recordings settings.”

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-04Y1 | **Default (%1$s)** | Choice | Saves `-1` (inherit global value) | Series or keyword |
| REC-04Y2 | **Off** | Choice | Saves `0` | Series or keyword |
| REC-04Y3 | **1 min** | Choice | Saves `1` | Series or keyword |
| REC-04Y4 | **2 min** | Choice | Saves `2` | Series or keyword |
| REC-04Y5 | **5 min** | Choice | Saves `5` | Series or keyword |
| REC-04Y6 | **10 min** | Choice | Saves `10` | Series or keyword |
| REC-04Y7 | **15 min** | Choice | Saves `15` | Series or keyword |
| REC-04Y8 | **30 min** | Choice | Saves `30` | Series or keyword |

**Code.** `record/RecordingsScreen.kt`, `seriesKeepMenu` or `seriesPadMenu` branch; `record/LiveTvRecordingScheduler.kt`.

### REC-04Z Keep Recording After

**Opens from.** Corresponding value row in rule options. **Screenshot.** `tv-rec-04z.jpg`.
**Layout and remote.** `RecordingActionDialog` 480 dp, first available row focused after 80 ms, scroll area max 340 dp; current choice ends with `  ✓`. OK saves and dismisses; Back dismisses without a change.
**State copy.** Series copy: “%1$s: keeps going this long after each episode, for shows that often run over. Episodes already set change too. Default follows Settings › Live TV & extras › Recordings & downloads.”
Keyword copy: “Applies to every match of this rule, including recordings already scheduled. Default follows the Live TV Recordings settings.”

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-04Z1 | **Default (%1$s)** | Choice | Saves `-1` (inherit global value) | Series or keyword |
| REC-04Z2 | **Off** | Choice | Saves `0` | Series or keyword |
| REC-04Z3 | **2 min** | Choice | Saves `2` | Series or keyword |
| REC-04Z4 | **5 min** | Choice | Saves `5` | Series or keyword |
| REC-04Z5 | **10 min** | Choice | Saves `10` | Series or keyword |
| REC-04Z6 | **15 min** | Choice | Saves `15` | Series or keyword |
| REC-04Z7 | **20 min** | Choice | Saves `20` | Series or keyword |
| REC-04Z8 | **30 min** | Choice | Saves `30` | Series or keyword |
| REC-04Z9 | **45 min** | Choice | Saves `45` | Series or keyword |
| REC-04ZA | **60 min** | Choice | Saves `60` | Series or keyword |

**Code.** `record/RecordingsScreen.kt`, `seriesKeepMenu` or `seriesPadMenu` branch; `record/LiveTvRecordingScheduler.kt`.

### REC-05 Recording actions, information, rename, delete and commercials

**What it's for.** Manage a captured asset and see diagnosis or playback state.
**Opens from.** Hold OK on a capture or open its detail/episode actions. Back closes the child before leaving the selected recording.
**Screenshot.** `tv-rec-actions.jpg` · `tv-rec-information.jpg` · `tv-rec-rename.jpg` · `tv-rec-delete.jpg`
**Layout.** `RecordingActionDialog` takes recording title and a detail/problem line followed by scrollable actions. Information is a separate dialog, not a new recording.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-05A | Play | Action | Open recording playback | Playable without resume |
| REC-05B | Resume | Action | Continue near saved time | Playable with resume |
| REC-05C | Play from beginning | Action | Start at first playable point | Resume exists |
| REC-05D | **Stop Recording** | Action | Finish writing | Locally active |
| REC-05E | Mark watched | Action | Record watched state | Finished and not watched |
| REC-05F | Mark unwatched | Action | Clear watched state | Finished and watched |
| REC-05G | Move to… | Action | Select new destination | More than one eligible choice |
| REC-05H | Keep Forever | Check when true | Exempt from ordinary retention | Finished local item |
| REC-05I | Information | Action | Show channel, capture time, length, saved-on location, provider source and problem/description if present | Item menu |
| REC-05J | **Detect commercial breaks** | Action | Queue scan and dismiss | Commercial detection enabled, local capture is DONE, no scan pending |
| REC-05K | **Rename** | Action | Open rename dialog | Not actively recording |
| REC-05L | **Fix Match** | Action | Change resolved artwork/metadata match | Not a sports recording |
| REC-05M | Delete | Action | Open confirmation | Item menu |
| REC-05N | Delete All | Destructive | Delete all grouped episodes | Group confirmation |
| REC-05O | Cancel | Action | Reject deletion | Confirmation |

**States.** “Delete \"%1$s\"?” / “This can't be undone.” Active version: “It's still recording. This stops it and deletes what's been recorded.” Group confirmation: “Delete all of \"%1$s\"?” / “This deletes all %1$d episodes. It can't be undone.” Commercial status: “Waiting to check for commercials”, “Checking for commercials…”, “Checking for commercials… %1$d%%”, “Learning channel logo… %1$d:%2$02d”, “Channel logo check paused”, “Low memory — waiting to restart check”, “Commercial check paused: %1$d%%”, “Commercial breaks: %1$d”, “No commercial breaks found”, “Couldn't check for commercials”.
**Remote.** Up/Down through applicable rows, OK activates; Back dismisses or returns to the caller. Confirm before deleting even an in-progress capture.
**Rules.** Auto-skip jumps marked breaks; rewind can watch a skipped break. Detection changes break metadata, not the original episode length. A locally unsupported detector is not evidence that the asset has no breaks.
**Settings that change it.** “Detect commercials on this device (BETA)” and “Auto-skip commercials (BETA)”; retention, PIN, destination.
**Code.** `record/RecordingsScreen.kt` `RecordingsScreen`, `RecordingActionDialog`, `RecordingInfoDialog`; `record/RecordingRenameDialog.kt`; `record/RecordingCommercialStatus.kt`, `record/RecordingCommercialDetector.kt`; `record/RecordingLaunch.kt`.

### REC-05X Information

**Opens from.** Recording actions › **Information**. **Screenshot.** `tv-rec-info-fields.jpg`.
**Layout and remote.** 520 dp; title up to two lines, optional about text up to six; 110 dp label column, values at most two lines. **Close** focused after 80 ms; OK or Back closes.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-05X1 | **Channel** | Channel name | Read-only | Always |
| REC-05X2 | **Playlist** | Source name | Read-only | Source name resolves |
| REC-05X3 | **Episode** | Episode identifier | Read-only | Metadata has episode |
| REC-05X4 | **Aired** | `EEE d MMM, h:mm a – h:mm a`; capture start instead if no valid broadcast interval | Read-only | Always |
| REC-05X5 | **Length** | Duration; **%1$s so far** while capture active, `—` if unknown | Read-only | Always |
| REC-05X6 | **Size** | Formatted bytes; **%1$s so far** while capture active, `—` if unknown | Read-only | Always |
| REC-05X7 | **Recorded** | Capture-origin state below | Read-only | Always |
| REC-05X8 | **Saved on** | Storage label or unplugged-drive state | Read-only | Always |
| REC-05X9 | **Kept** | “Forever (never deleted by age)” | Read-only | Keep Forever active |
| REC-05XA | **Note** | Capture problem | Read-only | Problem exists |
| REC-05XB | **Commercials** | Scan state listed in REC-05 | Read-only | Status available |
| REC-05XC | **Close** | Last entry | Return to recordings | Always |

**State precedence for Recorded.** Active catch-up: “Saving from catch-up now”; active remote: “Recording now, on another TV”; active local: “Recording now”; completed catch-up: “From catch-up”; completed remote: “Live, as it aired, on another TV”; otherwise “Live, as it aired”.
**Code.** `record/RecordingsScreen.kt` `RecordingInfoDialog`, `savedOnLabel`.

### REC-05Y Rename recording

**Opens from.** **Rename** action of an inactive recording. **Screenshot.** `tv-rec-rename-controls.jpg`.
**Layout and remote.** 520 dp, input then inline error and two horizontally adjacent buttons. Down from field goes to **Save**; Down from footer is blocked; Up returns to field. IME Done attempts save. Back closes unless saving.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-05Y1 | **Recording name** | Current title, same text as placeholder | Edit display title only; whitespace trimmed | Always |
| REC-05Y2 | **Save** | Primary action | Validate and persist; close only after success | Not saving |
| REC-05Y3 | **Saving…** | Busy action | Ignores repeat activation | Saving |
| REC-05Y4 | **Cancel** | Secondary action | Close without editing | No effect during save |

**States.** Validation: “Enter a recording name”, “Use 200 characters or fewer”, “Use a single line for the recording name”. Stale selection: “This recording changed. Close this dialog and try again”; unavailable local metadata: “This recording is no longer available”; failed replacement: “The recording name could not be saved”. Changes neither filenames nor series-rule title.
**Code.** `record/RecordingRenameDialog.kt` `RecordingRenameDialog`; `record/RecordingTitles.kt` `normalized`, `rename`.

### REC-06 Storage settings, folder and move dialogs

**What it's for.** Choose where to write new recordings or move existing completed files.
**Opens from.** Recording gear or Settings › Live TV › Recording; Move to… or Move all to… in recording action/detail. Back closes current picker/progress; closing progress does not imply stopping work.
**Screenshot.** `tv-rec-storage.jpg` · `tv-rec-storage-folder.jpg` · `tv-rec-network-folder.jpg` · `tv-rec-moving.jpg`
**Layout.** Storage settings rows open single-choice or folder dialogs. Move destination list shows current location, free bytes if known, target folder and whether new recordings already go there. Progress shows title, bytes moved/total, item index for batch, and network note where relevant.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-06A | Save recordings to | Selected storage | Select device, available drive/folder or configured network target | Recording settings |
| REC-06B | Drive folder | Folder and available bytes | Choose destination within device/drive access | Supported drive |
| REC-06C | Network folder | Network storage configuration | Configure shared-folder access | Recording settings |
| REC-06D | Move to… destination row | Free capacity and actual destination | Start move of one or several items | Target differs and eligible |
| REC-06E | **Stop Moving** | Action | Request cancelling active move | Moving and not already stopping |
| REC-06F | **Keep Going** | Action | Close dialog; keep operation running | Moving |
| REC-06G | Cancel | Action | Return with no move | Destination picker |

**States.** Missing drive/access can fall back to device and generate a notice. Out of space fails capture. Unknown network free space is not shown as zero; changes to captured files during a move are rejected. Check on screen: system folder-access dialog presentation differs by Android device.
**Remote.** OK opens a location/action, Up/Down selects list row, Back dismisses. Do not move ongoing recording. Active move can be inspected again.
**Rules.** Recorder checks 500 MiB free local minimum; 100 MiB network minimum, low network threshold 2 GiB. Move margin 200 MiB. Local reconnect interval 3 s; HLS no-data give-up 20 s; short recording slack 120 s. Cleanup cadence 12 h, playing grace 6 h. These are recorder constants, not selectable UI values.
**Settings that change it.** `recordingStorage`, retention days, per-recording Keep Forever, network folder, optimization selection.
**Code.** `../../ui/screens/settings/LiveTvSettingsContent.kt` Recording section; `../../ui/screens/settings/RecordingPlaceDialogs.kt` `SaveRecordingsToDialog`; `DriveFolderDialog.kt`, `NetworkFolderDialog.kt` (under settings); `record/RecordingsScreen.kt` move branch; `record/LiveTvRecorder.kt`, `record/RecordingStorage.kt`.

### REC-06X Save Recordings To / drive location submenu

**Opens from.** Recording settings › **Save Recordings To**; OK on a drive opens its submenu. **Screenshot.** `tv-rec-destination-picker.jpg` · `tv-rec-drive-location.jpg`.
**Layout and remote.** 600 dp destination dialog; headings **ON THIS BOX**, **USB DRIVES**, **NETWORK** only where their surfaces are rendered. Focus selected place or first place; choose a location with OK. “New recordings go to %1$s” describes current default, not a move. See `../../ui/screens/settings/RecordingPlaceDialogs.kt` `SaveRecordingsToDialog`, `DrivePlaceDialog`, `NetworkPlaceDialog`.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-06X1 | Device storage (dynamic label) | Free space and **In use** if selected | Set destination | Local place exists |
| REC-06X2 | Drive (dynamic label) | Free space and folder/app-folder status | Open drive location submenu | Usable drive seen |
| REC-06X3 | Unsupported drive (dynamic label) | “Can't be used · Press OK to see why” | Explain why unavailable | Drive not usable |
| REC-06X4 | **Network Folder** | “NAS or computer · Not set up” | Open setup | No network place configured |
| REC-06X5 | Network place (dynamic label) | Free space when known, **In use** if selected | Open network location submenu | Configured |
| REC-06X6 | Saved folder (dynamic label) | “A folder you picked · Other apps and computers can see it” | Set destination | Saved folder on drive |
| REC-06X7 | **App's Own Folder** | “Hidden away · Deleted if the app is uninstalled” | Set destination | Drive offers app folder |
| REC-06X8 | **Choose a Folder…** | Opens browser | Browse this drive | No user folder kept |
| REC-06X9 | **Choose a Different Folder…** | Opens browser | Browse this drive | User folder already kept |
| REC-06XA | **Forget "%1$s"** | Existing folder name | Confirm removal from offered choices; files remain | Per saved folder |
| REC-06XB | **Use the Network Folder** | “New recordings go to %1$s” and optional **In use** | Set destination | Configured subnet share |
| REC-06XC | **Change Network Folder…** | “Pick a different computer, NAS or shared folder” | Open setup | Configured network place |
| REC-06XD | **Remove Network Folder** | “Back to how it was before it was set up” | Confirm disabling; old recordings are not deleted | Configured network place |

### REC-06Y Choose a Folder

**Opens from.** Drive submenu; permission launcher may intervene. **Screenshot.** `tv-rec-drive-browser.jpg`.
**Layout and remote.** Root shows drives; after drive entry, shows **Folder: %1$s**, focusable actions then folder children. Back goes up one level, then back to drive chooser or dismisses. English invalid target: “This box won't let the app save in this folder. Try another folder, or another drive. An NTFS drive may need formatting as exFAT.” Root with no drives: “No drives found. Check the drive is plugged in and shows in the box's own Storage settings.”

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| REC-06Y1 | **Open Settings** | **Allow Access to Drives** permission prompt | Open Android permission settings | Missing required OS permission and supported settings screen |
| REC-06Y2 | **This Device (Shared Storage)** | `%1$s · %2$s free` | Enter root | Primary device storage listed |
| REC-06Y3 | Drive name (dynamic text) | `%1$s · %2$s free` | Enter root | Per connected external drive |
| REC-06Y4 | **✓  Save Recordings Here** | Current-folder action | Check access and save destination | Inside drive |
| REC-06Y5 | **＋  New Folder "Nuvio Recordings"** | Suggested folder | Create then enter it | Suggested child does not exist |
| REC-06Y6 | **‹  Back** | Up action | Go up without saving | Inside drive |
| REC-06Y7 | Child directory (dynamic label) | Folder name | Enter child | Per accessible directory |

**Code.** `../../ui/screens/settings/DriveFolderDialog.kt` `DriveFolderDialog`, `DriveFolders`.

### REC-06Z Manual Network Folder setup

**Screenshot.** `tv-recordings-network-form.jpg`. Dialog heading **Network Folder**; subtitle “A shared folder on a computer or NAS on your home network. Recordings go in it.”

| ID | Part | What it does and when |
|---|---|---|
| REC-06Z1 | **Find on Network** | First focus after 80 ms; OK starts discovery. Subtitle: “Look for computers and NAS boxes on your home network, then pick a folder.” |
| REC-06Z2 | **Home address** | Prefilled with saved path; blank initially. Path must contain host and share. The source’s literal example address is omitted from this public reference. |
| REC-06Z3 | **Away address (optional)** | Optional endpoint for same share; hint “Tailscale IP or hostname”. Only host/address, not a share path. |
| REC-06Z4 | **Username** | Prefilled if saved; hint “Leave empty for guest access”. Trim on save. |
| REC-06Z5 | **Password** | Masked; prefilled if saved; preserve characters without trimming. |
| REC-06Z6 | **Cancel** | Dismiss; disabled while checking. |
| REC-06Z7 | **Remove** | Only with existing config; clear stored configuration and notify caller, without deleting files. |
| REC-06Z8 | **Save Anyway** | Only after failed check/save; disabled while checking. Save well-formed configuration without repeating test. |
| REC-06Z9 | **Test and Save** | Primary button; disabled while checking. Validate, test writing, remember free space if reported, then persist and close. |

**Remote.** Up/Down visits visible fields and rows; OK activates or enters text; Back follows this step’s Back target and is ignored during a check.
**Code.** `../../ui/screens/settings/NetworkFolderDialog.kt`: `NetworkFolderDialog`, `back`.
**States.** “Use the computer's IP address (names often aren't found). On Windows, share the folder with Read/Write for that user and set the network to Private. If this box's VPN is on, it may need your home network let through.” Checks: “Checking the folder…” or “Letting the folder past the VPN (it reconnects), then checking…” when full-app VPN waits for reconnect (up to 20 seconds). “It works: %1$s free.” or “It works.”; successful test attempts saving. Save failure: “Couldn't save it on this device. Try again.” Invalid away: “Enter just the Away IP address or hostname.” Invalid home: “Type the computer’s address and the shared folder’s name, like [example address omitted]”. Disposing restores saved routing.

### REC-06N Network discovery

**Screenshot.** `tv-recordings-network-find.jpg`. Dialog heading **Network Folder**; subtitle “Computers and NAS boxes with file sharing on your home network.”

| ID | Part | What it does and when |
|---|---|---|
| REC-06N1 | **Type the Address Instead** | First focus after 80 ms; return to manual form. |
| REC-06N2 | **Back** | Return to form. |
| REC-06NA | Dynamic result label | Each discovered computer: show name and host (or host alone), open login on OK. |
| REC-06N3 | **Search Again** | Start a fresh search; disabled while searching. |

**Remote.** Up/Down visits visible fields and rows; OK activates or enters text; Back follows this step’s Back target and is ignored during a check.
**Code.** `../../ui/screens/settings/NetworkFolderDialog.kt`: `NetworkFolderDialog`, `back`.
**States, in priority order.** “This TV isn't on a home network (Wi-Fi or Ethernet), so there's nothing to search.” “Searching your home network…” “Nothing found. Check the computer or NAS is turned on, on the same network, and has file sharing turned on, then search again. Or type its address.” “Pick the computer or NAS to save recordings on.” Separate VPN hint if detected: “This box's VPN is on, so some computers may not show up. If yours isn't listed, type its address instead.”

### REC-06L Network login

**Screenshot.** `tv-recordings-network-login.jpg`. Dialog heading **Network Folder**; subtitle “Sign in to %1$s.”

| ID | Part | What it does and when |
|---|---|---|
| REC-06L1 | **Username** | First focus after 80 ms. Hint “Leave empty for guest access”. Existing login is restored when reselecting same saved host. |
| REC-06L2 | **Password** | Masked; use same login or blank for guest. |
| REC-06L3 | **Back** | Return to results; disabled while checking. |
| REC-06L4 | **Show Shared Folders** | Primary; disabled while checking. Attempt sign-in then list shares or display error. |

**Remote.** Up/Down visits visible fields and rows; OK activates or enters text; Back follows this step’s Back target and is ignored during a check.
**Code.** `../../ui/screens/settings/NetworkFolderDialog.kt`: `NetworkFolderDialog`, `back`.
**State copy.** “Use the account you sign in to that computer or NAS with. Leave both empty for guest access.” Busy: “Signing in…”

### REC-06S Shared folders

**Screenshot.** `tv-recordings-network-shares.jpg`. Dialog heading **Network Folder**; subtitle “Shared folders on %1$s.”

| ID | Part | What it does and when |
|---|---|---|
| REC-06S1 | **Type the Address Instead** | Only if empty; first focus. Return to manual form with selected host prefilled. |
| REC-06SA | Dynamic result label | Each shared folder: show share name and nonblank remark; enter share root on OK. Initial focus is first share. |
| REC-06S2 | **Back** | Return to login. |

**Remote.** Up/Down visits visible fields and rows; OK activates or enters text; Back follows this step’s Back target and is ignored during a check.
**Code.** `../../ui/screens/settings/NetworkFolderDialog.kt`: `NetworkFolderDialog`, `back`.
**Empty.** “No shared folders were found. Share a folder on that computer or NAS, or type its address and the shared folder's name.”

### REC-06F Browse network folders

**Screenshot.** `tv-recordings-network-folders.jpg`. Dialog heading **Network Folder**; subtitle “Pick where recordings go. Open a folder to go inside it.”

| ID | Part | What it does and when |
|---|---|---|
| REC-06F1 | **Use This Folder** | First focus after 80 ms. Shows current folder name; return to form and test/save selected location. |
| REC-06F2 | **New Folder…** | Open blank new-folder editor; disabled while loading listing or checking. |
| REC-06FA | Dynamic result label | Each child directory: skip hidden dot names, sort case-insensitively. OK enters it. |
| REC-06F3 | **Back** | Go to parent; from share root return to shared folder list. |

**Remote.** Up/Down visits visible fields and rows; OK activates or enters text; Back follows this step’s Back target and is ignored during a check.
**Code.** `../../ui/screens/settings/NetworkFolderDialog.kt`: `NetworkFolderDialog`, `back`.
**Loading.** “Loading folders…” Failed listing keeps **Use This Folder** present and shows mapped error.

### REC-06C Create network folder

**Screenshot.** `tv-recordings-network-new-folder.jpg`. Dialog heading **Network Folder**; subtitle “Pick where recordings go. Open a folder to go inside it.”

| ID | Part | What it does and when |
|---|---|---|
| REC-06C1 | **New Folder Name** | Blank, first focus after 80 ms; copy: “It's made inside %1$s.” |
| REC-06C2 | **Cancel** | Close editor without creating; disabled while creating. |
| REC-06C3 | **Create** | Primary; trim spaces and leading/trailing slashes. Reject blank, dot entries or invalid punctuation. On success enter new folder; otherwise show error. |

**Remote.** Up/Down visits visible fields and rows; OK activates or enters text; Back follows this step’s Back target and is ignored during a check.
**Code.** `../../ui/screens/settings/NetworkFolderDialog.kt`: `NetworkFolderDialog`, `back`.
**Invalid.** “Type a folder name without \\ / : * ? " < > or &#124;”

**Coverage check.** Immediate/start-until REC-01; Recordings tabs and targets REC-02; scheduled menu, channel/time/day/name/keyword entry REC-03; recurring/series/keyword rule, keep/pad/backups REC-04; action/info/rename/metadata/commercial/delete/playback REC-05; storage/drive/network/move REC-06. [Sports](sports.md) owns game selection and [player](player.md) owns generic playback controls.

## Still to check

- `REC-02` — Verify exact Modern and Classic empty, active and failed capture copy and focus.
- `REC-03` — Separate Modern repeat/form choices, keyword actions and booking cancellation into individual ordered rows.
- `REC-04` — Verify exact backup feed/rule options and repeat-removal confirm copy.
- `REC-05` — Verify item deletion, commercial-scan errors and action order across active/local/shared captures.
- `REC-06` — Verify move confirmation copy and runtime drive attach, permission and free-space states.
- `REC-06Z–REC-06C` — Enumerate the setup, discovery, authentication and share/folder failure text for each result.
