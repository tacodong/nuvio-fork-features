# Player — Samsung and LG

Source `7314b70d` (1.12.0). The movie/episode player is close to Android TV, but has no audio delay, center mix or night mode, audio boost never works on a TV, and there is no disc title picker or issue report. The Live TV player has no recording, audio sync or pause buffer; its remote keys (Up is the next channel, Left opens the channel list) match the linked [Modern full-screen Live TV player](../../modern-interface/player.md), not the key text under PLAY-06 on the Android page. Elsewhere: the Stop key only pauses a movie or episode, and there is no picture-in-picture.

### PLAY-01 Movie/episode player bar

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-01A | Different | Elapsed/total time, buffered part and a seek position; no thumbnails. Holding Left/Right previews in 10, 20, 30, then 60 second steps and seeks on release. OK plays or pauses. | `js/ui/screens/player/playerScreenMethods-32-update-ui-tick.js` (`beginSeekPreview`), `js/core/player/playerScrubRates.js` (`stepMsForKeyRepeat`) |
| PLAY-01B | Same | Play button while paused. | `js/ui/screens/player/playerScreenMethods-28-unbind-video-events.js` (`getControlDefinitions`) |
| PLAY-01C | Same | Pause button while playing. The remote Stop key also just pauses; it does not leave the player. | `js/ui/screens/player/playerScreenMethods-33-resolve-media-action.js` (`applyMediaAction`) |
| PLAY-01D | Different | Next episode button appears when the next episode has aired. The remote Next/Previous (and channel) keys jump between chapters, not episodes. | `js/ui/screens/player/playerScreenMethods-33-resolve-media-action.js` (`applyMediaAction`) |
| PLAY-01E | Same | Subtitles button; OK opens the tracks, holding OK for 500 ms turns subtitles off or back on. | `js/ui/screens/player/playerScreenMethods-74-automatic-subtitle-sync.js` (`toggleSubtitlesFromControls`) |
| PLAY-01F | Same | Audio button opens the audio window. | `js/ui/screens/player/playerScreenMethods-28-unbind-video-events.js` (`getControlDefinitions`) |
| PLAY-01G | Different | Chapters button only when the Show Chapters setting is on (off by default), there are at least two chapters and it is not live. | `js/ui/screens/player/playerScreenMethods-76-chapters-panel.js` (`toggleChaptersPanel`), `js/data/local/playerSettingsStore.js` (`DEFAULTS`) |
| PLAY-01H | Same | Sources button opens the right-side sources panel. | `js/ui/screens/player/playerScreenMethods-62-render-audio-control-item.js` (`openSourcesPanel`) |
| PLAY-01I | Missing | No disc title picker. |  |
| PLAY-01J | Same | Episodes button when the title has episodes. | `js/ui/screens/player/playerScreenMethods-28-unbind-video-events.js` (`getControlDefinitions`) |
| PLAY-01K | Same | Watch party button when the feature is available and allowed. | `js/ui/screens/player/playerParty.js` (`isPartyButtonAvailable`) |
| PLAY-01L | Same | More Actions arrow adds speed, picture, sleep timer and stream info to the row, with a Back arrow. | `js/ui/screens/player/playerScreenMethods-28-unbind-video-events.js` (`getControlDefinitions`) |

### PLAY-02 More, playback speed, picture, external player and stream info

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-02A | Different | Speed window, 0.25x to 2x with 1x shown as Normal. LG stops at 1x; LG adaptive playback without the native player, and Samsung AVPlay, have only 1x, so the button is hidden. Samsung HTML5 playback drops fast speeds the frame rate cannot keep up with. | `js/core/player/playerControllerMethods-14-get-selected-dash-audio-track-index.js` (`getSupportedPlaybackRates`), `js/ui/screens/player/playerScreenMethods-62-render-audio-control-item.js` (`openSpeedDialog`) |
| PLAY-02B | Different | Aspect Ratio button cycles the modes and shows a short notice. Samsung AVPlay has only Fit and Stretch; LG before webOS 6 has no Stretch. | `js/core/player/playerAspect.js` (`resolvePlatformAspectModeIds`) |
| PLAY-02C | Missing | Code exists but nothing opens it: the bar never offers the switch-engine action, and there is no confirmation. | `js/ui/screens/player/playerScreenMethods-70-on-pointer-activate.js` (`switchPlaybackEngine`) |
| PLAY-02D | Not applicable | Handing off to an external player app is an Android feature; these TVs have no equivalent in this app. |  |
| PLAY-02E | Same | Stream info overlay from More, or the remote Info key. | `js/ui/screens/player/streamInfoOverlay.js` (`showStreamInfo`) |
| PLAY-02F | Missing | No playback issue report. |  |
| PLAY-02G | Missing | No disc title picker. |  |

### PLAY-03 Audio selection and timing

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-03A | Different | Track cards with name, language, details and a check mark. OK selects and remembers the track but the Audio window stays open. | `js/ui/screens/player/playerScreenMethods-61-apply-audio-track.js` (`applyAudioTrack`), `js/ui/screens/player/playerScreenMethods-62-render-audio-control-item.js` (`handleAudioDialogKey`) |
| PLAY-03B, PLAY-03B1 | Missing | No manual audio delay. Only a delay sent with a stream by its add-on is applied (HLS). | `js/core/player/hlsAudioDelay.js` (`createDelayedAudioStreamController`) |
| PLAY-03C, PLAY-03C1 | Different | Amplification (PCM) 0 to 10 dB is shown, but boost is switched off on every TV, so it reads Amplification is not available on this device and cannot be changed. | `js/ui/screens/player/playerScreenHelpers-10-format-subtitle-track-display.js` (`supportsTvWebAudioAmplification`) |
| PLAY-03D, PLAY-03D1 | Missing | No center mix level. |  |
| PLAY-03E, PLAY-03E1, PLAY-03E2, PLAY-03E3 | Missing | No night mode. |  |
| PLAY-03F, PLAY-03F1 | Different | Persist between sessions: OFF/ON card, off by default. It can be switched, but it only saves the boost level, which cannot be changed on a TV. | `js/ui/screens/player/playerScreenMethods-60-get-audio-entries.js` (`togglePersistAudioAmplification`) |

### PLAY-04 Subtitle tracks

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-04A | Same | None is first in Languages and turns subtitles off. | `js/ui/screens/player/playerScreenMethods-59-handle-subtitle-dialog-key.js` (`handleSubtitleDialogKey`) |
| PLAY-04B | Same | Track name or language, Built in, Forced and a format badge. | `js/ui/screens/player/playerScreenMethods-49-collect-subtitle-option-items.js` (`collectSubtitleOptionItems`) |
| PLAY-04C | Same | Add-on subtitle with its label, add-on name and format badge. | `js/ui/screens/player/playerScreenMethods-49-collect-subtitle-option-items.js` (`collectSubtitleOptionItems`) |
| PLAY-04D | Same | Third column, shown when a subtitle language is selected. | `js/ui/screens/player/playerScreenMethods-58-capture-subtitle-auto-sync-time.js` (`renderSubtitleDialog`) |
| PLAY-04J | Different | Languages with track counts, preferred ones first, Unknown last. Moving through languages does not show their tracks: the middle column stays on the selected language, and OK on a language turns on its first track at once. | `js/ui/screens/player/playerScreenMethods-59-handle-subtitle-dialog-key.js` (`handleSubtitleDialogKey`), `js/ui/screens/player/playerScreenMethods-49-collect-subtitle-option-items.js` (`selectFirstSubtitleOptionForLanguage`) |
| PLAY-04Q | Different | Subtitles sent with the stream are listed among add-on subtitles under the add-on's name (or Stream), not Built in. | `js/ui/screens/player/playerScreenMethods-12-normalize-embedded-audio-tracks.js` (`collectStreamSidecarSubtitles`) |

### PLAY-04K Subtitle Style rail

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-04K01 | Same | Delay row with the signed value; opens the delay panel. | `js/ui/screens/player/playerScreenMethods-52-apply-startup-audio-fallback.js` (`getSubtitleStyleControls`) |
| PLAY-04K02 | Missing | No switch to override ASS/SSA styling. Styled tracks keep their look and the rows say ASS/SSA styles are preserved. | `js/core/player/subtitlePresentationCapabilities.js` (`resolveSubtitleStyleControlAvailability`) |
| PLAY-04K03 | Same | 10 point steps, 50 to 200%, default 100%. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K04 | Same | Default, Serif, Monospace and imported fonts, wrapping both ways. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K05 | Same | Off/On, default Off. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K06 | Different | Same six colors and default, but stepped one at a time with minus/plus (no swatches, no wrap). | `js/ui/screens/player/playerScreenHelpers-02-language-code-aliases.js` (`SUBTITLE_TEXT_COLORS`) |
| PLAY-04K07 | Same | 10 point steps, 0 to 100%. Unavailable with LG native subtitles. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K08 | Different | While HDR plays with the HDR style on, the Text Color row turns into HDR Text Color and edits it, with the same minus/plus stepping. | `js/ui/screens/player/playerScreenMethods-52-apply-startup-audio-fallback.js` (`getSubtitleStyleControls`) |
| PLAY-04K09 | Missing | No separate HDR text opacity; the opacity row edits the normal value. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K10 | Same | HDR Brightness, default 40, steps of 10, only while editing the HDR style. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K11 | Different | Same five colors and 75% starting opacity, but stepped with minus/plus instead of swatches. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K12 | Same | Background Opacity, 10 point steps, starts at 0%. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K13 | Same | 0 to 24 in steps of 2, default 0. Not dimmed at zero opacity; unavailable with LG native subtitles. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K14 | Same | Off/On, default On. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K15 | Different | Same four colors stepped with minus/plus; choosing one does not turn the outline on. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K16 | Same | Off/On, default Off. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K17, PLAY-04K18 | Different | Same ranges and defaults (75%, size 2), but changing them does not turn the shadow on, and they are not dimmed while it is off. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K19 | Same | 5 point steps, -20 to 50%, default 5%. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |
| PLAY-04K20 | Different | Button reads Defaults. It also resets the subtitle delay to 0 and Strip SDH. | `js/ui/screens/player/playerScreenMethods-53-render-subtitle-style-control-in-place.js` (`adjustSubtitleStyleControl`) |

### PLAY-04L Subtitles Delay

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-04L01 | Same | -180 to +180 s, Left/Right in 100 ms steps. The panel also closes by itself after 20 seconds. | `js/ui/screens/player/playerScreenMethods-57-render-subtitle-delay-overlay.js` (`handleSubtitleDelayOverlayKey`) |
| PLAY-04F | Same | Reset returns the delay to 0. | `js/ui/screens/player/playerScreenMethods-57-render-subtitle-delay-overlay.js` (`handleSubtitleDelayOverlayKey`) |
| PLAY-04G | Same | Sync Line button. | `js/ui/screens/player/playerScreenMethods-57-render-subtitle-delay-overlay.js` (`openSubtitleTimingDialog`) |

### PLAY-04M Sync Line

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-04H | Same | Same prompt and Sync button; captures the playback position. | `js/ui/screens/player/playerScreenMethods-58-capture-subtitle-auto-sync-time.js` (`captureSubtitleAutoSyncTime`) |
| PLAY-04I | Same | Time and cleaned text; OK aligns the line, then returns to the delay panel rather than closing. | `js/ui/screens/player/playerScreenMethods-58-capture-subtitle-auto-sync-time.js` (`applySubtitleAutoSyncCue`) |

### PLAY-04N Subtitle sync

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-04N01 | Same | Close in the panel header. The panel opens by holding OK on the selected add-on subtitle with auto sync on. | `js/ui/screens/player/playerScreenMethods-74-automatic-subtitle-sync.js` (`openSubtitleSyncPanel`) |
| PLAY-04N02, PLAY-04N03 | Check on screen | Same wording and rules are coded, but they need audio fallback on and the TV letting the app sample video sound. | `js/ui/screens/player/playerScreenMethods-74-automatic-subtitle-sync.js` (`getSubtitleSyncPanelActions`), `js/core/player/subtitleAudioSync.js` (`isAvailable`) |
| PLAY-04N04, PLAY-04N05 | Same | Turn off auto sync and Turn on auto sync with the same descriptions. | `js/ui/screens/player/playerScreenMethods-74-automatic-subtitle-sync.js` (`subtitleSyncActionCopy`) |

### PLAY-04P Compact Subtitle Style panel

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-04P01, PLAY-04P02, PLAY-04P03, PLAY-04P04, PLAY-04P05, PLAY-04P06, PLAY-04P07, PLAY-04P08 | Missing | No separate compact style panel or Subtitle Style action; style is changed only in the third column of the subtitle window (and in settings). | `js/ui/screens/player/playerScreenMethods-28-unbind-video-events.js` (`getControlDefinitions`) |

### PLAY-05 Chapters, episodes, sources, skip and post-play

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-05A | Same | Chapter list with titles and times; OK jumps. | `js/ui/screens/player/playerScreenMethods-76-chapters-panel.js` (`toggleChaptersPanel`) |
| PLAY-05B | Same | Season tabs when there is more than one season. | `js/ui/screens/player/playerScreenMethods-67-render-episode-streams-view.js` (`renderEpisodePanel`) |
| PLAY-05C | Same | OK lists the episode's sources, or plays at once when stream auto-play is not Manual. | `js/ui/screens/player/playerScreenMethods-67-render-episode-streams-view.js` (`playEpisodeFromPanel`) |
| PLAY-05D | Same | Source list with add-on filters inside the episode panel. | `js/ui/screens/player/playerScreenMethods-66-get-filtered-episode-panel-streams.js` (`openEpisodeStreamsView`) |
| PLAY-05E | Same | Reload in the sources panel and in the episode sources view. | `js/ui/screens/player/playerScreenMethods-62-render-audio-control-item.js` (`openSourcesPanel`) |
| PLAY-05F | Same | All plus one filter per add-on. | `js/ui/screens/player/playerScreenMethods-62-render-audio-control-item.js` (`getSourceFilters`) |
| PLAY-05G | Same | Source cards with badges; the current one is marked Playing. | `js/ui/screens/player/playerScreenMethods-63-get-source-request-key.js` (`renderSourcesPanel`) |
| PLAY-05H | Same | Skip Intro, Skip Recap, Skip Outro or credits button for a timed segment; optional auto-skip. | `js/ui/screens/player/playerScreenMethods-09-render-skip-intro-button.js` (`renderSkipIntroButton`) |
| PLAY-05I | Same | Next episode card and post-play auto-play. | `js/ui/screens/player/playerScreenMethods-22-should-show-next-episode-card.js` (`isNextEpisodeCardVisible`) |
| PLAY-05J | Same | Post-play recommendation: a series opens its details, a movie plays. | `js/ui/screens/player/playerScreenMethods-05-schedule-post-play-long-press.js` (`invokePostPlayAction`) |

### PLAY-06 Live TV bar and input

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-06A | Different | Play/Pause pauses the stream and shows Paused. There is no pause buffer or time shift to seek in. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`togglePause`) |
| PLAY-06B | Check on screen | TV Guide leaves full screen for the Guide screen; no grid over the video. The Modern player page says Android does the same, unlike this row. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`guide`) |
| PLAY-06C | Same | Channels opens groups, channels, details and schedule over the video. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`open`) |
| PLAY-06D | Same | Backups button when another copy exists; list is Backups with a count. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderSheet`) |
| PLAY-06E | Different | No button: Down from the bar opens Quick Channels with Recently Watched and Favorites. No other group lists can be added. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderQuick`) |
| PLAY-06F | Same | More button (dots); the remote Menu key or holding OK also opens More. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`onKeyDown`) |
| PLAY-06G | Same | Up to five digits, tuned after 1.3 seconds, current group first. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`commitDigits`) |
| PLAY-06H | Different | A live channel has no timeline to scrub. Catch-up replays open in the movie/episode player with its progress bar, not the Live TV bar. | `js/livetv/data/catchUpAction.js` (`catchUpAction`) |

### PLAY-07 Live TV More, tracks, sync and timers

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-07A, PLAY-07B | Missing | No recording. |  |
| PLAY-07C | Different | Audio is a button on the bar, not in More. It always opens the list and does not announce that there are no other languages. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderSheet`) |
| PLAY-07D | Different | More has Subtitles with no On/Off value; it opens the movie player's three-column subtitle window. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderSheet`) |
| PLAY-07E | Different | Favorite is a star button on the bar, not in More; the bar stays open. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderActions`) |
| PLAY-07F | Different | From the start appears only when the provider offers catch-up for the current show; there is no local buffer. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderSheet`) |
| PLAY-07G | Different | Add to Multiview opens the Multiview screen with two panes right away instead of queuing the channel. | `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`openMultiview`) |
| PLAY-07H | Missing | No Record until. |  |
| PLAY-07I | Same | Off, 15, 30, 45 minutes, 1, 1.5 and 2 hours. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderSheet`) |
| PLAY-07J | Different | Row reads Last channel, without the channel name, and is always listed; with none it says No previous channel. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`lastChannel`) |
| PLAY-07K | Missing | No per-channel audio sync. |  |
| PLAY-07L | Different | Stream info opens the movie player's overlay (source, file, video, audio, subtitles), not a channel list of values. | `js/ui/screens/player/streamInfoOverlay.js` (`renderStreamInfo`) |
| PLAY-07M | Same | Reload stream restarts the channel. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`tune`) |
| PLAY-07N | Different | Hide channel… asks first, then hides and leaves the player, with no notice. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderSheet`) |
| PLAY-07O | Missing | No Channel options action in the player. |  |
| PLAY-07P, PLAY-07Q | Missing | No Replay video or Reload video actions. |  |
| PLAY-07R, PLAY-07S | Different | Off (shown as None) and track rows are in the three-column subtitle window, grouped by language. | `js/ui/screens/player/playerScreenMethods-58-capture-subtitle-auto-sync-time.js` (`renderSubtitleDialog`) |
| PLAY-07T, PLAY-07U, PLAY-07V | Missing | No audio sync sheet. |  |
| PLAY-07W | Same | Backup rows show playlist, quality and the playing feed; OK switches. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderSheet`) |
| PLAY-07X | Same | Quick Channels cards with logo and current show; OK tunes and closes. | `js/ui/screens/livetv/player/livePlayerOverlay.js` (`renderQuick`) |

### PLAY-08 Watch Party, waiting, errors and picture-in-picture

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| PLAY-08A | Same | Start watch party. | `js/ui/screens/player/playerParty.js` (`renderPartyPanelStart`) |
| PLAY-08B, PLAY-08C, PLAY-08D | Same | Switch (host), Watch with the party and Catch up. | `js/ui/screens/player/playerParty.js` (`renderPartyPanelParty`) |
| PLAY-08E, PLAY-08F | Same | Leave party; End for everyone for the host once someone else has joined. | `js/ui/screens/party/partyUi.js` (`partyActionsMarkup`) |
| PLAY-08G | Same | Host can remove a member, after a confirmation. | `js/ui/screens/player/playerParty.js` (`activatePartyPanelAction`) |
| PLAY-08H, PLAY-08I | Same | Host-only control and stream sharing switches for the host. | `js/ui/screens/party/partyUi.js` (`hostSettingsMarkup`) |
| PLAY-08J | Same | Close leaves the party running. | `js/ui/screens/player/playerParty.js` (`renderPartyPanel`) |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-PLAY-01 | Samsung and LG only | Sleep timer in the movie/episode More row; OK cycles Off, 15 minutes to 2 hours. | `js/ui/screens/player/playerSleepTimer.js` (`cycleSleepTimer`) |
| L-PLAY-02 | Samsung and LG only | Outline Width and Strip SDH subtitles rows in the in-player subtitle style column. | `js/ui/screens/player/playerScreenMethods-52-apply-startup-audio-fallback.js` (`getSubtitleStyleControls`) |

## Still to check

- Whether Sync to audio ever appears on a real Samsung or LG TV (PLAY-04N02, PLAY-04N03).
- PLAY-06 and PLAY-07 compare against the Android page rows. Where those rows disagree with the Modern full-screen Live TV player page, check which Android player is in use before changing this app.
