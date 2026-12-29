# Desktop recordings

Desktop source `3f7e7117d`. References below to `RecordingsScreen.kt` and related UI files are in `composeApp/src/commonMain/kotlin/com/nuvio/app/features/livetv/ui/`; Desktop actuals are in `desktopMain` under `features/livetv/record/`. The [TV page](../android-tv/recordings.md) supplies the corresponding IDs. Live controls are also covered in [Desktop player](player.md#play-07-live-more-tracks-sync-and-timers).

### REC-01 Record now and Record until

**Screenshot.** [`desktop-recordings-live.jpg`](images/desktop-recordings-live.jpg) · `desktop-recordings-until.jpg`

![Desktop: recordings live](images/desktop-recordings-live.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-01A | Same | Record starts a capture of the active eligible feed with its current headers. Guide scheduling concerns the selected airing instead. | `NativeLiveTvOverlay.desktop.kt`: `record`; `RecordingSchedule` |
| REC-01B | Same | Plain Record action on active recording stops it; duration action extends it. | `NativeLiveTvOverlay.desktop.kt`: `record` |
| REC-01C | Different | Always present when Record until submenu is shown; uses future guide end or 60-minute fallback. | `player-ui/live-tv.js`: `drawPanel`; `NativeLiveTvOverlay.desktop.kt`: `record` |
| REC-01D | Same | 30 minutes from now. | `live-tv.js`: `drawPanel` |
| REC-01E | Same | 60 minutes from now. | `live-tv.js`: `drawPanel` |
| REC-01F | Missing | No 90-minute choice in this live submenu. | `live-tv.js`: `drawPanel` |
| REC-01G | Same | 120 minutes from now. | `live-tv.js`: `drawPanel` |
| REC-01H | Missing | No 180-minute choice in this live submenu. | `live-tv.js`: `drawPanel` |

Desktop also offers **15 min**. Other live duration labels are **Until the end of the show**, **30 min**, **60 min**, and **120 min**. Click a duration or focus it and press Enter; Escape backs out. The same native stop time path starts or extends an active recording, never toggles off on a duration pick.

### REC-02 Recorded tab

**Screenshot.** [`desktop-recordings-recorded.jpg`](images/desktop-recordings-recorded.jpg) · `desktop-recordings-active.jpg` · `desktop-recordings-group.jpg`

![Desktop: recordings recorded](images/desktop-recordings-recorded.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-02A | Same | Recorded tab; show local recordings; network library is unavailable. | `RecordingsScreen.kt`: `RecordingsScreen` |
| REC-02B | Same | Scheduled tab counts upcoming schedules. | `RecordingsScreen.kt`: `RecordingsScreen` |
| REC-02C | Different | Label “Rules”; counts series and clock repeats. | `RecordingsScreen.kt`: `RecordingsScreen` |
| REC-02D | Different | Use recording settings page for storage controls, not a TV red-strip gear action. | `RecordingStorageDialogs.kt`; `RecordingsScreen.kt` |
| REC-02E | Different | Open a manual recording form from channel-specific recording actions. | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-02F | Different | Click active-recording row to play while writing. | `RecordingsScreen.kt`: `RecordingRow`, `recordingNow` |
| REC-02G | Different | Active recording context sheet contains Stop recording. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-02H | Same | Click recording row or Play in sheet. | `RecordingsScreen.kt`: `RecordingRow`, `RecordingSheet` |
| REC-02I | Different | Sheet label is “Play”; resume is resolved by playback flow rather than a separate Resume action here. | `RecordingsScreen.kt`: `RecordingSheet`, `play` |
| REC-02J | Missing | No separate Play from beginning menu action in `RecordingSheet`. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-02K | Different | Group opens its episode collection; its summary offers **Play · %1$s** for the first episode, not next unwatched. | `RecordingShows.kt`; `RecordingsScreen.kt`: `openShowKey` |
| REC-02L | Different | Find matching rule in Rules; rule sheet contains settings. | `RecordingsScreen.kt`: `SeriesSheet` |
| REC-02M | Different | Candidate list sits within matching rule sheet. | `RecordingsScreen.kt`: `SeriesBackupSection` |
| REC-02N | Same | Move eligible completed local recording to another location. | `RecordingsScreen.kt`: `RecordingSheet`; `RecordingStorageDialogs.kt` |
| REC-02O | Different | Grouped action applies only to finished local entries without pending uploads. | `RecordingShows.kt`; `RecordingStorageDialogs.kt` |
| REC-02P | Same | Delete opens destructive confirmation. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-02Q | Same | Group delete operates on displayed group. | `RecordingShows.kt`; `RecordingsScreen.kt` |
| REC-02R | Same | Click plays row; right-click or long click on a recording opens actions. | `RecordingsScreen.kt`: `RecordingRow` |

A row keeps title, episode, capture status and play progress. Desktop stores position per recording; a group is not an independent playback item. Use the adaptive grid/scroll area rather than fixed TV columns; no hover required to reach row actions.

### REC-03 Scheduled and manual recording

**Screenshot.** [`desktop-recordings-scheduled.jpg`](images/desktop-recordings-scheduled.jpg) · [`desktop-recordings-manual.jpg`](images/desktop-recordings-manual.jpg) · `desktop-recordings-keyword.jpg`

![Desktop: recordings manual](images/desktop-recordings-manual.jpg)

![Desktop: recordings scheduled](images/desktop-recordings-scheduled.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-03A | Same | Click schedule to open sheet with channel and time. | `RecordingsScreen.kt`: `ScheduleRow`, `ScheduleSheet` |
| REC-03B | Same | Cancel booking, not captured file. | `RecordingsScreen.kt`: `ScheduleSheet` |
| REC-03C | Same | Fix Match precedes cancel for non-sports booking. | `RecordingsScreen.kt`: `ScheduleSheet` |
| REC-03D | Different | Dismiss sheet via Escape or backdrop. | `RecordingsScreen.kt`: `ScheduleSheet` |
| REC-03E | Different | Manual form receives channel from caller and does not edit it. | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-03F | Different | Once (default), Every day, Weekdays, Weekends, Pick days. Repeat selects next future matching day; hides date toggle and turns off Start now. | `RecordingsScreen.kt`: `ManualRecordingDialog`, `nextAiring` |
| REC-03G | Different | Today (initial schedule date) or Tomorrow; Record now only if form was not opened schedule-only. | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-03H | Same | Toggle Monday. | `ManualRecordingDialog`: weekday chips |
| REC-03I | Same | Toggle Tuesday. | `ManualRecordingDialog`: weekday chips |
| REC-03J | Same | Toggle Wednesday. | `ManualRecordingDialog`: weekday chips |
| REC-03K | Same | Toggle Thursday. | `ManualRecordingDialog`: weekday chips |
| REC-03L | Same | Toggle Friday. | `ManualRecordingDialog`: weekday chips |
| REC-03M | Same | Toggle Saturday. | `ManualRecordingDialog`: weekday chips |
| REC-03N | Same | Toggle Sunday. | `ManualRecordingDialog`: weekday chips |
| REC-03O | Different | Type time in the initially blank field **Start time, like 20:30 or 8:30 pm**. Accept 24-hour or AM/PM and colon or dot separator, with exactly two minute digits. Invalid time disables the submit button; one-off times up to but not including 60 seconds past are accepted by `parseTime`. Repeating times must be strictly in the future. | `RecordingsScreen.kt`: `parseMinuteOfDay`, `parseTime`, `nextAiring` |
| REC-03P | Different | 30, 60 (default), 90, 120, 180, 240 minutes, as chips. | `RecordingsScreen.kt`: `DURATIONS_MIN`, `ManualRecordingDialog` |
| REC-03Q | Different | **Title** field, initially the channel name; trims on submit. | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-03R | Same | Schedule a valid window; in now mode label “Record now”. | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-03S | Different | “By time” and “Keyword” tabs share one dialog when schedule-only and recording available. | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-03T | Same | Blank input with hint **E.g. College Football**, and “Record upcoming shows on %1$s whose guide title contains this phrase.” | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-03U | Different | **Add rule**; disabled while saving or without a letter/digit. Success dismisses and shows “Keyword recording rule added” followed by “Keep Nuvio+IPTV open (minimized is fine).” Duplicate stays open: “This channel already has a rule for that phrase.” Invalid: “Enter a phrase that contains a letter or number.” | `RecordingsScreen.kt`: `ManualRecordingDialog` |
| REC-03V | Same | Cancel returns without changes. | `RecordingsScreen.kt`: `ManualRecordingDialog` |

Mouse click chips, Tab to fields and buttons, type in focused field. Weekday and repeat chip rows scroll horizontally instead of requiring all choices fit. Backdrop/Escape dismisses. By-time and keyword validation are separate; don't create a one-time schedule for a keyword rule.

### REC-04 Rules

**Screenshot.** `desktop-recordings-rules.jpg` · `desktop-recordings-series-rule.jpg` · `desktop-recordings-repeat-rule.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-04A | Different | Browse recorded groups in Recorded tab rather than TV filtered shortcut in rule sheet. | `RecordingsScreen.kt`: `SeriesSheet`, `RecordingsScreen` |
| REC-04B | Same | Click series/keyword rule for settings. | `RecordingsScreen.kt`: `SeriesSheet` |
| REC-04C | Same | **Stop recording this series** removes the future series rule and closes. | `RecordingsScreen.kt`: `SeriesSheet` |
| REC-04D | Same | **Stop repeating** removes the future clock rule and closes. | `RecordingsScreen.kt`: `RepeatSheet` |
| REC-04E | Same | **All episodes** or **New episodes only**; clicking changed coverage dismisses the sheet. Not for keyword. | `RecordingsScreen.kt`: `SeriesSheet` |
| REC-04F | Same | Inline **Keep all**, **1**, **2**, **3**, **5**, **10**, **20** chips; see REC-04X. Clicking a chip saves without closing. | `RecordingsScreen.kt`: `SeriesSheet` |
| REC-04G | Same | Before chips default, none, 1, 2, 5, 10, 15, 30 min. Default sentinel −1 resolves global setting. | `RecordingsScreen.kt`: `SeriesSheet`, `PadChips` |
| REC-04H | Same | After chips default, none, 2, 5, 10, 15, 20, 30, 45, 60 min. | `RecordingsScreen.kt`: `SeriesSheet`, `PadChips` |
| REC-04I | Different | **Backup Channels** expands its section in a series sheet, never a keyword sheet. State values: **Automatic** while loading, **Off** if disabled, **None found** if no usable included feed, **Automatic (%1$d)** otherwise. | `RecordingsScreen.kt`: `SeriesBackupSection` |
| REC-04J | Same | Automatic allows eligible alternates. | `RecordingsScreen.kt`: `SeriesBackupSection` |
| REC-04K | Same | Off disables series backup replay. | `RecordingsScreen.kt`: `SeriesBackupSection` |
| REC-04L | Same | Numbered feed name with checked state; click/focused Enter includes or skips it for this rule without changing the active channel. | `RecordingsScreen.kt`: `SeriesBackupSection` |
| REC-04M | Different | **%1$s · no catch-up, can’t be used** is disabled; left-click/keyboard does not toggle. Empty result: “No copies of this channel in your other playlists”. | `RecordingsScreen.kt`: `SeriesBackupSection` |
| REC-04N | Same | **Fix match** only for non-keyword, non-sports rules; click/focused Enter closes sheet and opens matching. | `RecordingsScreen.kt`: `SeriesSheet` |
| REC-04O | Different | Dismiss native sheet via Escape or backdrop. | `RecordingsScreen.kt`: `SeriesSheet` |

### REC-05 Recording actions

**Screenshot.** [`desktop-recordings-actions.jpg`](images/desktop-recordings-actions.jpg) · `desktop-recordings-rename.jpg` · `desktop-recordings-delete.jpg`

![Desktop: recordings actions](images/desktop-recordings-actions.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-05A | Same | **Play** for non-failed item. Shared code also tests for ready offline copy, but Desktop supplies none. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05B | Different | Play uses resume without a separate Resume row. | `RecordingsScreen.kt`: `RecordingSheet`, `play` |
| REC-05C | Missing | No separate Play from beginning in Desktop sheet. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05D | Same | Stop active local recording. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05E | Different | Mark watched for finished non-active item unless explicitly watched. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05F | Different | Mark unwatched when a spot already exists, including partial progress. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05G | Same | Move completed local recording not pending network upload. | `RecordingsScreen.kt`: `RecordingSheet`; `RecordingStorageDialogs.kt` |
| REC-05H | Same | Keep forever / Kept forever toggles retention exemption; handle stale-file/copying/location failures. | `RecordingsScreen.kt`: `RecordingSheet`; `RecordingRename` |
| REC-05I | Different | Sheet displays item metadata/status without separate TV Information action. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05J | Missing | Local scan unavailable. Desktop actual returns false; its failure text is "Commercial detection is unavailable on this platform". This does not discard markers present on an existing recording. | `RecordingCommercialPlatform.desktop.kt`: `available`, scan actual; `RecordingCommercialActions.kt` |
| REC-05K | Same | **Rename** applies to eligible local recordings only on Desktop; capture the file and state and verify they did not change during edit. | `RecordingSheet`; `RenameRecordingDialog.kt` |
| REC-05L | Same | Fix Match for non-sports item. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05M | Same | **Delete** opens confirmation if no local move is active. Desktop network deletion is unavailable. | `RecordingsScreen.kt`: `RecordingSheet` |
| REC-05N | Same | Group deletion requires confirmation. | `RecordingShows.kt`; `RecordingsScreen.kt` |
| REC-05O | Same | Cancel closes confirmation, no deletion. | `RecordingsScreen.kt`: `RecordingSheet` |

Local recording conversion is not available: Desktop returns `SKIPPED` with “Recording conversion is not available on this device”. A shared sheet row for pending or failed conversion does not make the Desktop converter operational.

### REC-06 Storage and moves

**Screenshot.** `desktop-recordings-storage.jpg` · `desktop-recordings-folder.jpg` · `desktop-recordings-move.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06A | Different | **Save new recordings to** opens a 320 dp-capped list. Defaults to **This device** for an empty selection. Lists **This device** and writable mounted managed volumes on macOS or **Home folder** on other Desktop hosts. Free space shown under each; select by click/focused Enter to save for current profile. | `RecordingStorageDialogs.kt`: `RecordingStorageSettingsRow`; `DesktopRecordingStorage.kt`: `desktopRecordingChoices` |
| REC-06B | Missing | No arbitrary-folder picker. Desktop recording document picker returns null; storage roots are app-managed. | `RecordingDocumentPicker.desktop.kt`; `DesktopRecordingStorage.kt` |
| REC-06C | Missing | Settings hides **Network folder** because Desktop `NetworkLibraryPlatform.available` is false. Shared storage dialog conditionally lists a legacy/imported config, but cannot make the Desktop network library operational. | `LiveTvSettingsPage.kt`; `RecordingStorageDialogs.kt`; `NetworkLibraryPlatform.desktop.kt` |
| REC-06D | Different | **Move to another location** opens **Move recordings to**. Each target outside current managed root shows free bytes; click/focused Enter starts if validated. Empty: “No other managed storage is available.” | `RecordingStorageDialogs.kt`: `RecordingMoveAction`; `DesktopRecordingMove.kt` |
| REC-06E | Same | **Stop moving** requests cancellation when active; available in progress panel and sheet. A finished move stays moved, uncommitted originals remain. | `RecordingStorageDialogs.kt`: `RecordingMoveProgress`; `DesktopRecordingMove.kt` |
| REC-06F | Missing | No **Keep Going** choice while progress is shown inline. Leaving the owning recording screen or changing profile cancels the move. | `RecordingStorageDialogs.kt`: `RememberRecordingStorageScreen`, `RecordingMoveProgress` |
| REC-06G | Same | **Cancel** closes destination chooser without moving. Escape or outside click also dismisses. | `RecordingStorageDialogs.kt`: `RecordingMoveAction` |

## Desktop only

### D-REC-01 Network recording actions

**Screenshot.** None; this UI is unavailable on Desktop. There is no reachable network recording action sheet on Desktop. The offline-copy rows are not reachable on Desktop: `OfflineRecordings.desktop.kt` sets `available = false` and implements the transfer methods as no-ops. Separately, `NetworkLibraryPlatform.available = false` prevents shared network playback, rename and deletion. The shared Compose rows are not evidence of Desktop support.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| D-REC-01A | Missing | **Save for offline** is gated out. | `RecordingsScreen.kt`: `RecordingSheet`; `OfflineRecordings.desktop.kt` |
| D-REC-01B | Missing | **Retry download** is gated out. | `RecordingsScreen.kt`: `RecordingSheet`; `OfflineRecordings.desktop.kt` |
| D-REC-01C | Missing | **Cancel download** is gated out. | `RecordingsScreen.kt`: `RecordingSheet`; `OfflineRecordings.desktop.kt` |
| D-REC-01D | Missing | **Remove download** is gated out. | `RecordingsScreen.kt`: `RecordingSheet`; `OfflineRecordings.desktop.kt` |
| D-REC-01E | Missing | **Delete from network folder** exists in shared code, but is not reachable on Desktop: the network library never starts. Local deletion remains supported. | `RecordingsScreen.kt`: `RecordingSheet`; `NetworkLibrary.kt`: `start`; `NetworkLibraryPlatform.desktop.kt` |

### REC-02X Recorded-series detail on Desktop

**Screenshot.** `desktop-recordings-series-detail.jpg`. Desktop uses the shared recordings page and a grouped show detail, not the fixed Classic Android TV pane.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-02X1 | Different | **Play · %1$s** plays first listed episode, not necessarily next unwatched; see the summary card. | `RecordingsScreen.kt: RecordingRow` |
| REC-02X2 | Different | No Classic TV next-episode Resume button; episode playback resolves its saved spot. | `RecordingsScreen.kt: RecordingRow` |
| REC-02X3 | Different | No **Mark All as Watched** action on this show page. | `RecordingShows.kt` |
| REC-02X4 | Different | Uses batch Move action rather than Classic TV pane button. | `RecordingStorageDialogs.kt: RecordingMoveAction` |
| REC-02X5 | Different | **Delete all episodes** after list; opens group confirmation if deletion is enabled. | `RecordingShows.kt` |
| REC-02X6 | Same | Click plays; right-click opens recording sheet. | `RecordingsScreen.kt: RecordingRow` |

### REC-03KX Desktop manual recording choices

**Screenshot.** `desktop-recordings-manual-options.jpg`. Click or focused Enter selects a chip; Tab moves to inputs; no right-click action. No Classic TV editors; repeat/day/time/name controls are all in one form. Pick days retains currently selected days when entered from a preset, and starts from empty if entered from Once.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-03KX1 | Different | **Once** — One-time booking, selected initially. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX2 | Different | **Every day** — Use all seven days. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX3 | Different | **Weekdays** — Use Monday through Friday. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX4 | Different | **Weekends** — Use Saturday and Sunday. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX5 | Different | **Pick days** — Keep existing selected days and show individual toggles. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX6 | Different | **Today** — Date chip unless repeating; Tomorrow is separate below. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX7 | Different | **Start time, like 20:30 or 8:30 pm** — Inline time field, not an editor. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX8 | Different | No separate Set button. Submit uses current typed time. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KX9 | Different | Length chips listed below. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KXA | Different | **Title** — Inline title; no separate Set button. | `RecordingsScreen.kt: ManualRecordingDialog` |
| REC-03KXB | Different | No separate Done button for weekdays. | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-01 | Desktop choice | **Record now** — Alternate date-mode chip when not schedule-only or repeating; initially selected in this mode. | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-02 | Desktop choice | **Tomorrow** — Set date offset 1 day; only when not repeating. | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-03 | Desktop choice | **30 min** — Select 30-minute duration. | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-04 | Desktop choice | **1 h** — Select 60-minute duration (default). | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-05 | Desktop choice | **90 min** — Select 90-minute duration. | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-06 | Desktop choice | **2 h** — Select 120-minute duration. | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-07 | Desktop choice | **3 h** — Select 180-minute duration. | `RecordingsScreen.kt: ManualRecordingDialog` |
| D-REC-03-08 | Desktop choice | **4 h** — Select 240-minute duration. | `RecordingsScreen.kt: ManualRecordingDialog` |

### REC-04X Retention chips

**Screenshot.** `desktop-recordings-retention.jpg`. Series and keyword share the same inline chips: click or focused Enter saves without closing. Chip for saved value is selected. No secondary action.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-04P | Different | **New episodes only** — Non-keyword; saves new-only then closes if it was off. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04Q | Different | **Stop keyword recording** — Keyword only; remove rule then close. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04R | Different | **Keep all** — Same inline retention for keyword and series. See value chips. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04X1 | Different | **Keep all** — Save unlimited series retention. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04X2 | Different | **Keep all** — Same chip for keyword retention. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04X3 | Different | **1** — Keep last 1 captures. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04X4 | Different | **3** — Keep last 3 captures. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04X5 | Different | **5** — Keep last 5 captures. | `RecordingsScreen.kt: SeriesSheet` |
| REC-04X6 | Different | **10** — Keep last 10 captures. | `RecordingsScreen.kt: SeriesSheet` |
| D-REC-04XA | Extra chip | **2** — Keep last 2 captures; between 1 and 3. | `RecordingsScreen.kt: SeriesSheet` |
| D-REC-04XB | Extra chip | **20** — Keep last 20 captures; after 10. | `RecordingsScreen.kt: SeriesSheet` |

### REC-04Y Start early

**Screenshot.** `desktop-recordings-padding-y.jpg`. Inline chips for series and keyword. Click or focused Enter saves and stays open, right-click does nothing. Saved choice highlighted. Caption: “Just for this series. Episodes already set change too.”

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-04Y1 | Different | **Default (%1$s)** — Save -1 (use current global value). | `RecordingsScreen.kt: PadChips` |
| REC-04Y2 | Different | **None** — Save 0 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Y3 | Different | **1 minute** — Save 1 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Y4 | Different | **2 minutes** — Save 2 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Y5 | Different | **5 minutes** — Save 5 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Y6 | Different | **10 minutes** — Save 10 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Y7 | Different | **15 minutes** — Save 15 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Y8 | Different | **30 minutes** — Save 30 minute override. | `RecordingsScreen.kt: PadChips` |

### REC-04Z Keep recording after

**Screenshot.** `desktop-recordings-padding-z.jpg`. Inline chips for series and keyword. Click or focused Enter saves and stays open, right-click does nothing. Saved choice highlighted. Caption: “Just for this series. Episodes already set change too.”

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-04Z1 | Different | **Default (%1$s)** — Save -1 (use current global value). | `RecordingsScreen.kt: PadChips` |
| REC-04Z2 | Different | **None** — Save 0 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Z3 | Different | **2 minutes** — Save 2 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Z4 | Different | **5 minutes** — Save 5 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Z5 | Different | **10 minutes** — Save 10 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Z6 | Different | **15 minutes** — Save 15 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Z7 | Different | **20 minutes** — Save 20 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Z8 | Different | **30 minutes** — Save 30 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04Z9 | Different | **45 minutes** — Save 45 minute override. | `RecordingsScreen.kt: PadChips` |
| REC-04ZA | Different | **60 minutes** — Save 60 minute override. | `RecordingsScreen.kt: PadChips` |

### REC-05X Information fields

**Screenshot.** `desktop-recordings-sheet-info.jpg`. No separate Information dialog: read-only title, channel, start, optional end and size appear on the action sheet, followed by an optional synopsis (160 dp scroll cap).

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-05X1 | Different | Unlabeled channel name in metadata line. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X2 | Missing | No corresponding labeled field in Desktop action sheet. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X3 | Missing | No corresponding labeled field in Desktop action sheet. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X4 | Different | Unlabeled start date/time and end clock if known. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X5 | Missing | No corresponding labeled field in Desktop action sheet. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X6 | Different | Unlabeled size only when positive. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X7 | Missing | No corresponding labeled field in Desktop action sheet. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X8 | Missing | No corresponding labeled field in Desktop action sheet. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05X9 | Different | Separate local retention toggle, not an info field. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05XA | Missing | No corresponding labeled field in Desktop action sheet. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05XB | Missing | No corresponding labeled field in Desktop action sheet. | `RecordingsScreen.kt: RecordingSheet` |
| REC-05XC | Different | Escape or click outside; no Info Close row. | `RecordingsScreen.kt: RecordingSheet` |

### REC-06X Android recording-place counterparts

**Screenshot.** `desktop-recordings-location-controls.jpg`. Android’s drive submenus do not transfer to Desktop. See REC-06 for managed local destinations; network configuration is unavailable.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06X1 | Different | Uses Desktop local storage preference, no Android ON THIS BOX subsection. | `DesktopRecordingStorage.kt` |
| REC-06X2 | Missing | No Android USB drive place submenu. | `DesktopRecordingStorage.kt` |
| REC-06X3 | Missing | No Android unsupported drive explanation row. | `DesktopRecordingStorage.kt` |
| REC-06X4 | Missing | Desktop network setup is gated out. | `RecordingStorageDialogs.kt` |
| REC-06X5 | Missing | Desktop network library unavailable. | `RecordingStorageDialogs.kt` |
| REC-06X6 | Missing | Desktop uses enumerated managed storage, not an Android saved-folder list. | `DesktopRecordingStorage.kt` |
| REC-06X7 | Missing | No Android app-owned external drive folder choice. | `DesktopRecordingStorage.kt` |
| REC-06X8 | Different | Select an available managed storage row; no arbitrary folder chooser. | `DesktopRecordingStorage.kt` |
| REC-06X9 | Different | Reopen **Save new recordings to** to select another listed managed storage. | `DesktopRecordingStorage.kt` |
| REC-06XA | Missing | No Android per-folder Forget dialog. | `DesktopRecordingStorage.kt` |
| REC-06XB | Missing | No supported network-folder destination. | `RecordingStorageDialogs.kt` |
| REC-06XC | Missing | Network setup settings are hidden. | `RecordingStorageDialogs.kt` |
| REC-06XD | Missing | No network removal control is exposed. | `RecordingStorageDialogs.kt` |

### REC-06Y Android drive browser

Desktop has neither this Android browser nor a Desktop recording-folder picker. `rememberRecordingDocumentPicker` returns null, so it lists managed destinations only.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06Y1 | Missing | No counterpart to this Android browser row in Desktop recording storage. | `DesktopRecordingStorage.kt` |
| REC-06Y2 | Missing | No counterpart to this Android browser row in Desktop recording storage. | `DesktopRecordingStorage.kt` |
| REC-06Y3 | Missing | No counterpart to this Android browser row in Desktop recording storage. | `DesktopRecordingStorage.kt` |
| REC-06Y4 | Missing | No counterpart to this Android browser row in Desktop recording storage. | `DesktopRecordingStorage.kt` |
| REC-06Y5 | Missing | No counterpart to this Android browser row in Desktop recording storage. | `DesktopRecordingStorage.kt` |
| REC-06Y6 | Missing | No counterpart to this Android browser row in Desktop recording storage. | `DesktopRecordingStorage.kt` |
| REC-06Y7 | Missing | No counterpart to this Android browser row in Desktop recording storage. | `DesktopRecordingStorage.kt` |

### REC-05Y Rename recording

**Screenshot.** `desktop-recordings-rename-dialog.jpg`. Click or Tab to edit; click or focused keyboard activation for footer actions, no right-click action. Escape or outside click dismisses only while not saving. Title: **Rename recording**. Hint: “Changes only this recording's title. Series rules and future recordings stay the same.” No shared-recording hint on Desktop because the network library is unavailable.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-05Y1 | Different | **Title** input placeholder; initialized from recording title. Invalid: “Enter a title of 1–200 characters without line breaks.” | `RenameRecordingDialog.kt`: `RenameRecordingDialog` |
| REC-05Y4 | Same | **Cancel** first in footer; dismiss without change, disabled while saving. | `RenameRecordingDialog.kt`: `RenameRecordingDialog` |
| REC-05Y2 | Same | **Save** second in footer; enabled for valid title while idle; persists and dismisses on success. | `RenameRecordingDialog.kt`: `RenameRecordingDialog` |
| REC-05Y3 | Same | **Saving…** replaces Save and shows busy state; disabled. | `RenameRecordingDialog.kt`: `RenameRecordingDialog` |

Save exception: “Couldn't rename this recording. Please try again.” Changed item: “This recording changed. Reopen its options and try again”.

### REC-06Z Network Folder — Manual setup

Desktop hides the route. Shared `NetworkFolderForm` is not reached from Desktop’s normal settings. No Desktop click, right-click, keyboard or focus path exists for these rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06Z1 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z2 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z3 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z4 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z5 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z6 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z7 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z8 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06Z9 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |

### REC-06N Network Folder — Discovery

Desktop hides the route. Shared `NetworkFolderForm` is not reached from Desktop’s normal settings. No Desktop click, right-click, keyboard or focus path exists for these rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06N1 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06N2 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06NA | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06N3 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |

### REC-06L Network Folder — Login

Desktop hides the route. Shared `NetworkFolderForm` is not reached from Desktop’s normal settings. No Desktop click, right-click, keyboard or focus path exists for these rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06L1 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06L2 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06L3 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06L4 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |

### REC-06S Network Folder — Shared folders

Desktop hides the route. Shared `NetworkFolderForm` is not reached from Desktop’s normal settings. No Desktop click, right-click, keyboard or focus path exists for these rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06S1 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06SA | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06S2 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |

### REC-06F Network Folder — Browse folders

Desktop hides the route. Shared `NetworkFolderForm` is not reached from Desktop’s normal settings. No Desktop click, right-click, keyboard or focus path exists for these rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06F1 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06F2 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06FA | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06F3 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |

### REC-06C Network Folder — Create folder

Desktop hides the route. Shared `NetworkFolderForm` is not reached from Desktop’s normal settings. No Desktop click, right-click, keyboard or focus path exists for these rows.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| REC-06C1 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06C2 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |
| REC-06C3 | Missing | No Desktop action; network recording library is unavailable. | `NetworkLibraryPlatform.desktop.kt`: `available`; `LiveTvSettingsPage.kt`: recording settings gate |

## Still to check

- `REC-02–REC-04` — Verify exact empty/busy/failed tab copy and narrow list/detail keyboard focus; expand repeat and backup child actions.
- `REC-05` — Verify local delete confirmation and pending/error states by individual row.
- `REC-06` — Verify all move result messages and managed-drive appearance/cancellation on screen.
- `REC-06X` — Check managed-volume list and fallback notice on each supported Desktop OS; no arbitrary folder picker or supported network library.
