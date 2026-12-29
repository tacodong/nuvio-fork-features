# Player — Roku

Source `2d45650b` (`codex/page-layouts`). This page describes code only, except that the full-screen Live TV bar, Quick Channels and channel list were also seen on a Roku Ultra. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

The audio, subtitle and source rows (PLAY-01E to 01H, PLAY-03 to PLAY-05) were updated from `2f6939b8` (`main`) and seen on a Roku Ultra unless a row says otherwise. Remembering a pick for another episode (PLAY-03A, PLAY-04C) was not tried on a Roku.

### PLAY-01 Movie/episode player bar

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-01A | Different | 1680 × 6 progress track at (120, 890). Left/Right seek starts at 10 s; rapid repeated presses step up to 30, 60 and 120 s. | `components/views/PlayerScreen.xml`, `components/views/PlayerScreen.brs` (`seekStep`, `onKeyEvent`) |
| PLAY-01B | Different | The same control changes to “Resume” when paused. OK on it or Play/Pause resumes. | `components/views/PlayerScreen.brs` (`paintButtons`, `togglePlay`, `onKeyEvent`) |
| PLAY-01C | Different | “Pause” is the playing state of the same control. Play/Pause also works with the bar hidden. | `components/views/PlayerScreen.brs` (`paintButtons`, `togglePlay`, `onKeyEvent`) |
| PLAY-01D | Different | “Next episode” is in the series controls and opens the next episode. | `components/views/PlayerScreen.brs` (`buildButtons`, `activate`) |
| PLAY-01E | Different | “Subtitles” opens three columns: languages, that language’s tracks and the style settings. | `components/views/PlayerScreen.brs` (`openSubs`, `Rails_Show`), `components/views/TrackRails.brs` |
| PLAY-01F | Different | The audio button opens the audio menu; some sources offer the original link for more tracks. | `components/views/PlayerScreen.brs` (`openAudio`), `components/views/TrackRails.brs` |
| PLAY-01G | Missing | No chapter or disc-title button in the player bar. | `components/views/PlayerScreen.brs` (`buildButtons`) |
| PLAY-01H | Different | “Sources” opens the in-player source panel, marks the source that’s playing, and keeps the position when switching. | `components/views/PlayerScreen.brs` (`openSources`, `onSrcPanel`) |
| PLAY-01I | Missing | No chapter or disc-title button in the player bar. | `components/views/PlayerScreen.brs` (`buildButtons`) |
| PLAY-01J | Different | “Episodes” opens the season and episode overlay. | `components/views/PlayerScreen.brs` (`buildButtons`, `activate`), `components/views/PlayerExtras.brs` (`EpP_Open`) |
| PLAY-01K | Different | Watch Party opens its panel on eligible playback; sign-in is required to start. | `components/views/PlayerScreen.brs` (`buildButtons`, `activate`), `components/views/PartyPanel.brs` (`renderStart`) |
| PLAY-01L | Different | Screen, opening mode and sleep are direct buttons rather than an Android More sheet. | `components/views/PlayerScreen.brs` (`buildButtons`, `activate`) |

### PLAY-02 More, playback speed, picture, external player and stream info

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-02A | Missing | No playback speed selector. | `components/views/PlayerScreen.brs` (`buildButtons`, `activate`) |
| PLAY-02B | Different | “Screen” gives a Roku screen-settings hint; it does not apply an app aspect-ratio preset. Not verified: the Roku OS picture menu varies by device. | `components/views/PlayerScreen.brs` (`openScreen`) |
| PLAY-02C | Different | “Change how it opens” switches the link-opening strategy, not the player engine. | `components/views/PlayerScreen.brs` (`activate`), `components/Playback.brs` (`nextAttempt`) |
| PLAY-02D | Missing | No external player action. | `components/views/PlayerScreen.brs` (`buildButtons`, `activate`) |
| PLAY-02E | Different | The `playerStats` setting enables on-video resolution, bitrate and state. It is not a More action. | `components/views/PlayerExtras.brs` (`Ex_OnSecond_Run`, `Ex_Stats`), `components/Playback.brs` (`showPlayer`) |
| PLAY-02F, PLAY-02G | Missing | No report or disc-title picker in the player. | `components/views/PlayerScreen.brs` (`buildButtons`, `activate`) |

### PLAY-03 Audio selection and timing

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-03A | Different | Cards with language, codec and channels; the current track is checked. OK plays it, or reopens the stream with that audio. The pick is remembered for the title and its other episodes. A codec the Roku can’t play is avoided at start. | `components/views/PlayerScreen.brs` (`openAudio`, `pickAudio`, `Audio_Pick`), `components/Tracks.brs` (`Tracks_AudioCard`, `Tracks_FindAudio`) |
| PLAY-03B–PLAY-03F1 | Missing | No delay, amplification, center mix, night mode or persistence controls in the audio panel. | `components/views/PlayerScreen.brs` (`openAudio`, `choosePanel`) |

### PLAY-04 Subtitle tracks

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-04A | Different | “Off” is the first entry of the language column. | `components/views/PlayerScreen.brs` (`openSubs`), `components/views/TrackRails.brs` |
| PLAY-04B | Different | Built-in tracks are listed under their language and marked “Built-in”. | `components/views/PlayerScreen.brs` (`Player_CollectSubs`, `openSubs`), `components/Tracks.brs` (`Tracks_SubCard`) |
| PLAY-04C | Different | Add-on tracks are listed under their language with the add-on’s name. The pick is remembered for the title and its other episodes. | `components/views/PlayerScreen.brs` (`Player_CollectSubs`), `components/Tracks.brs` (`Tracks_SubCard`, `Tracks_FindSub`) |
| PLAY-04D | Different | The style settings are the third column, beside the tracks, and apply at once. | `components/views/TrackRails.brs` (`Style_Make`, `Style_Set`) |
| PLAY-04J | Different | Moving to a language shows its tracks in the next column; Right enters them. | `components/views/PlayerScreen.brs` (`openSubs`), `components/views/TrackRails.brs` (`Go_Side`) |
| PLAY-04Q | Different | Stream-provided external tracks appear in the language group and may require reopening the stream. | `components/views/PlayerScreen.brs` (`openSubsLang`, `choosePanel`) |

### PLAY-04K Subtitle Style rail

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-04K01 | Different | The delay is in the style column. It shows “-” for built-in subtitles, which a Roku can’t shift. | `components/views/TrackRails.brs`, `components/views/PlayerExtras.brs` (`Ex_DelayBadge`) |
| PLAY-04K02 | Missing | No ASS/SSA styling switch. | `components/views/PlayerScreen.brs` (`openSubStyle`) |
| PLAY-04K03 | Different | “Size” cycles small, normal, large and extra large with OK. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04K04 | Missing | No font selector. | `components/views/PlayerScreen.brs` (`openSubStyle`) |
| PLAY-04K05 | Different | “Bold” is an OK toggle. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04K06 | Different | “Text color” cycles white, yellow, cyan, green and gray. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04K07–PLAY-04K10 | Missing | No opacity or separate HDR styling controls. | `components/views/PlayerScreen.brs` (`openSubStyle`) |
| PLAY-04K11 | Different | “Background” cycles none, semi-transparent and black. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04K12–PLAY-04K15 | Missing | No independent background opacity, corner radius, outline or swatches. | `components/views/PlayerScreen.brs` (`openSubStyle`) |
| PLAY-04K16 | Different | “Edge” choices are Shadow and None. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04K17, PLAY-04K18 | Missing | No separate shadow opacity or size. | `components/views/PlayerScreen.brs` (`openSubStyle`) |
| PLAY-04K19 | Different | “Height” cycles fixed offsets: 0, 1, 2, 3, 4, 5, 6, 8 and 10. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04K20 | Missing | No reset action in the subtitle style panel. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |

### PLAY-04L Subtitles Delay

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-04L01 | Different | Timing shows earlier/later offsets for external SRT/VTT. OK changes ±100 or ±500 ms; Rewind/Fast Forward changes 500 ms. | `components/views/PlayerExtras.brs` (`Ex_SubSyncOpen`, `Ex_SubSyncKey`) |
| PLAY-04F | Different | “Reset” resets timing to zero and persists it. | `components/views/PlayerExtras.brs` (`Ex_SubSyncOpen`, `Ex_SubSyncKey`) |
| PLAY-04G | Different | “Sync Line” captures playback time and opens nearby loaded cues. | `components/views/PlayerExtras.brs` (`Ex_StartSyncLine`), `components/views/PlayerScreen.brs` (`openSyncLinePicker`) |

### PLAY-04M Sync Line

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-04H | Different | OK on a cue applies its calculated offset and returns to timing. | `components/views/PlayerScreen.brs` (`choosePanel`), `components/views/PlayerExtras.brs` (`Ex_CalcSyncDelay`) |
| PLAY-04I | Different | Picker shows time and text for nearby cues with a captured-time prompt. | `components/views/PlayerScreen.brs` (`openSyncLinePicker`), `components/views/PlayerExtras.brs` (`Ex_SyncLineWindow`) |

### PLAY-04N Subtitle sync

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-04N01 | Different | “Close”, Back or `*` closes the timing panel. | `components/views/PlayerExtras.brs` (`Ex_SubSyncOpen`, `Ex_SubSyncKey`) |
| PLAY-04N02–PLAY-04N05 | Missing | No automatic sync controls; the app uses manual offsets or a selected cue. | `components/views/PlayerExtras.brs` (`Ex_SubSyncOpen`, `Ex_SubSyncKey`) |

### PLAY-04P Compact Subtitle Style panel

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-04P01 | Missing | No compact ASS/SSA setting. | `components/views/PlayerScreen.brs` (`openSubStyle`) |
| PLAY-04P02 | Different | The one Roku Style panel cycles four sizes; no second compact panel. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04P03 | Different | Style has a Bold toggle, not a weight list. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04P04 | Different | Style has five text colors; no separate HDR selection. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04P05, PLAY-04P06 | Missing | No HDR brightness or Outline action; Edge only switches Shadow/None. | `components/views/PlayerScreen.brs` (`openSubStyle`) |
| PLAY-04P07 | Different | Style uses the same cycling Height action for bottom offset. | `components/views/PlayerScreen.brs` (`openSubStyle`, `choosePanel`) |
| PLAY-04P08 | Missing | No Defaults/Reset action in Style. | `components/views/PlayerScreen.brs` (`openSubStyle`) |

### PLAY-05 Chapters, episodes, sources, skip and post-play

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-05A | Missing | No chapter list in this player. | `components/views/PlayerScreen.brs` (`buildButtons`) |
| PLAY-05B | Different | “Episodes” opens the overlay; Left/Right moves season chips and Down enters the episode list. | `components/views/PlayerExtras.brs` (`EpP_Open`, `EpP_Chips`, `EpP_Key`) |
| PLAY-05C | Different | Up/Down selects a row; OK picks that episode. | `components/views/PlayerExtras.brs` (`EpP_List`, `EpP_Key`) |
| PLAY-05D | Different | Episode selection returns through the scene's source selection, not a second inline list. | `components/views/PlayerExtras.brs` (`EpP_Key`), `components/Playback.brs` (`pickEpisodeById`, `fetchStreams`) |
| PLAY-05E | Different | “Reload” asks the add-ons again without leaving the video. Up from the list reaches it. | `components/views/SourcesPanel.brs` (`Chips_Build`, `onKeyEvent`) |
| PLAY-05F | Different | A chip per add-on, on the same line as “Reload”. | `components/views/SourcesPanel.brs` (`Chips_Build`, `Apply_Filter`) |
| PLAY-05G | Different | OK on another source switches at the current settled position. | `components/views/PlayerScreen.brs` (`onSrcPanel`, `choosePanel`) |
| PLAY-05H | Different | “Skip Intro” appears when a segment is known; OK skips it. Recap and credits have separate labels. | `components/views/PlayerExtras.brs` (`Ex_SegLabel`, `Ex_Skip`, `Ex_OverlayKey`) |
| PLAY-05I | Different | Next episode overlay shows a countdown; OK starts it and Back dismisses the prompt. | `components/views/PlayerExtras.brs` (`Ex_Next`, `Ex_PaintNext`, `Ex_OverlayKey`) |
| PLAY-05J | Different | Post-play recommendations rotate every 10 seconds; “Details” opens the selected title. | `components/views/PlayerExtras.brs` (`Ex_ShowPost`, `Ex_PostButtons`, `Ex_PostKey`) |

### PLAY-06 Live TV bar and input

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-06A | Missing | Live TV has no pause or time-shift. Play or `*` opens channel options. | `components/views/LiveWatch.brs` (`Watch_Key`) |
| PLAY-06B | Different | “Guide” is the first button on the bar. It leaves full screen for the guide page; there is no guide over the video. | `components/views/LiveBar.brs` (`Bar_List`, `Bar_Do`) |
| PLAY-06C | Different | “Channels” on the bar, or Left without the bar, opens the channel list over the video: 540 px list, 495 px details card, and a 375 px groups column with Left again. OK tunes. The details card has no buttons of its own. | `components/views/LiveBar.brs` (`Bar_Do`, `Overlay_Card`), `components/views/LiveWatch.brs` (`Overlay_Show`, `Overlay_Key`), `components/views/LiveGroups.brs` (`Groups_Place`) |
| PLAY-06D | Different | “Backups” on the bar opens a list at the right when the channel has more than one stream. Rewind and Fast Forward also step through them. | `components/views/LiveBar.brs` (`Bar_List`, `Bar_Backup`), `components/views/LiveWatch.brs` (`Watch_Key`) |
| PLAY-06E | Different | Down from the bar opens it: Guide first, then recently watched channels, four at a time. There are no other lists to switch to. | `components/views/LiveBar.brs` (`Bar_Key`, `Quick_List`, `Quick_Paint`) |
| PLAY-06F | Different | The gear button at the end of the bar opens channel options at the right, as `*` does. | `components/views/LiveBar.brs` (`Bar_Do`), `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-06G, PLAY-06H | Missing | Roku remotes have no number keys. Live video can't be scrubbed; Up from the buttons and then Left/Right looks at other programs instead. | `components/views/LiveBar.brs` (`Bar_Key`), `components/views/LiveWatch.brs` (`Watch_Browse`) |

### PLAY-07 Live TV More, tracks, sync and timers

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-07A, PLAY-07B | Missing | No recording action in channel options. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07C | Different | “Audio” appears on the bar and under `*` if more than one track is available. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07D | Different | “Subtitles” on the bar or under `*` opens a track sheet. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07E | Different | “Add to favorites” or “Remove from favorites” on the bar or under `*`. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07F | Different | “Watch from the beginning” on the bar or under `*` needs catch-up and current programme data. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07G, PLAY-07H | Missing | No multiview or timed recording actions. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07I | Different | “Sleep timer” is under `*` while watching. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/Sleep.brs` (`Sleep_Open`) |
| PLAY-07J | Different | “Previous channel” appears when a previous channel is known; Replay also has a previous-channel path. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/views/LiveWatch.brs` (`Watch_Key`, `Watch_Previous`) |
| PLAY-07K, PLAY-07L | Missing | No audio offset or stream-info row in Live TV options. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07M | Missing | “Refresh channels and guide” refreshes lineup data; it is not a dedicated stream reload action. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07N | Different | “Hide channel” is in the `*` sheet. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07O | Different | One `*` sheet contains channel and playback actions. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/views/LiveWatch.brs` (`Watch_Key`) |
| PLAY-07P, PLAY-07Q | Missing | No dedicated Replay video / Reload video controls in the live option sheet. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/views/LiveWatch.brs` (`Watch_Key`) |
| PLAY-07R | Different | “Off” is the first row of the live subtitle sheet. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07S | Different | The subtitle sheet lists available tracks, or a generic Enabled row if none were reported. | `components/LiveUi.brs` (`Live_OptionsSheet`) |
| PLAY-07T–PLAY-07W | Missing | No live timing adjustments or dedicated backup-feed row. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/views/LiveWatch.brs` (`Watch_Key`) |
| PLAY-07X | Different | Left overlay rows tune with OK; Rewind/Fast Forward pages through them when the overlay is open. | `components/views/LiveWatch.brs` (`Overlay_Key`) |

### PLAY-08 Watch Party, waiting, errors and picture-in-picture

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| PLAY-08A | Different | “Start watch party” opens from the in-player panel for a signed-in viewer. | `components/views/PartyPanel.brs` (`renderStart`), `components/Party.brs` (`Party_Create`) |
| PLAY-08B | Missing | No dedicated Switch party action in the panel. | `components/views/PartyPanel.brs` (`renderParty`), `components/Party.brs` (`onPartyPanelEvent`) |
| PLAY-08C | Different | The scene can follow party media automatically; no separate Watch with party row. | `components/Party.brs` (`Party_Follow`, `Party_Open`) |
| PLAY-08D | Different | Party sync can seek the viewer into line automatically, not through a Catch up button. | `components/Party.brs` (`Party_Sync`), `components/views/PartyPanel.brs` (`renderParty`) |
| PLAY-08E | Different | “Leave party” sends leave, then closes the panel. | `components/views/PartyPanel.brs` (`renderParty`), `components/Party.brs` (`onPartyPanelEvent`) |
| PLAY-08F | Different | Host chooses “End for everyone” and confirms in a second sheet. | `components/views/PartyPanel.brs` (`renderParty`), `components/Party.brs` (`onPartyPanelEvent`, `Party_RunMenu`) |
| PLAY-08G | Missing | No remove-member action in the participant list. | `components/views/PartyPanel.brs` (`renderParty`), `components/Party.brs` (`onPartyPanelEvent`) |
| PLAY-08H | Different | “Only I can control playback” is the host toggle; others may still pause or rewind for themselves. | `components/views/PartyPanel.brs` (`renderParty`), `components/Party.brs` (`onPartyPanelEvent`) |
| PLAY-08I | Different | “Invite a friend” shows a QR and join code, not a sharing toggle. | `components/views/PartyPanel.brs` (`renderInvite`), `components/Party.brs` (`onPartyPanelEvent`) |
| PLAY-08J | Same | “Close” dismisses the panel without leaving the party. | `components/views/PartyPanel.brs` (`onKeyEvent`), `components/Party.brs` (`Party_PanelClose`) |
