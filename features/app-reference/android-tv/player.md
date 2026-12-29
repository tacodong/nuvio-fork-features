# Player — Android TV

Source: `e048e94c7`; paths relative to `app/src/main/java/com/nuvio/tv/`. **Live TV** has a separate player from the movie/episode player. Use the [Modern full-screen Live TV player](../../modern-interface/player.md) for its look and dimensions; do not use that document to lay out the movie player.

### PLAY-01 Movie/episode player bar

**What it's for.** Play a movie or episode, seek and open its track, source or episode lists.
**Opens from.** A title's playable source, continue/resume, On Demand, downloaded media, eligible recordings; Back first dismisses a transient panel or controls, then exits through the caller.
**Screenshot.** `tv-player-vod.jpg`
**Layout.** Title and badges sit over picture; progress bar sits above the bottom row. Actions share a left cluster and More cluster on the right. In subtitle rendering, measured controls clearance keeps subtitles above the bar when the bar is visible.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-01A | Progress bar | Elapsed/duration, buffered/seek position, thumbnails when ready | Move or commit seek; OK can toggle playback | Seekable VOD |
| PLAY-01B | Play | Play triangle | Resume | Paused |
| PLAY-01C | Pause | Pause bars | Pause | Can pause while playing |
| PLAY-01D | Next episode | Next action | Switch to next episode | Next episode prepared |
| PLAY-01E | Subtitles | Captions icon | OK opens tracks; hold toggles subtitles | Subtitle control available |
| PLAY-01F | Audio tracks | Headphone/audio icon | Open audio overlay | Audio control available |
| PLAY-01G | Chapters | Chapter icon | Open chapter side panel | Non-live with nonempty chapters |
| PLAY-01H | Sources | Source icon | Open sources side panel | Bar |
| PLAY-01I | Disc titles | Disc title icon | Open title picker | More than one disc title, engine is not MVP |
| PLAY-01J | Episodes | Series icon | Open seasons/episodes | Episode context |
| PLAY-01K | Watch Party | Party icon | Open party panel | Feature and entitlement allow it |
| PLAY-01L | More actions | Overflow | Expand additional controls | Bar |

**States.** Controls over playing or paused content are separate from the loading, error and pause-summary overlays. If a source is unavailable, do not paint a fictitious time bar. Check on screen: theme-derived margins for each TV screen-size choice.
**Remote.** Arrows enter and move between focusable controls. On progress Up hides controls; Down on bottom controls hides; focusing an action resets hide timer. Media Play/Pause toggles, Play resumes, Pause pauses, Stop exits. Media Next/Previous and Channel Up/Down enter episode navigation if the episode routing supports it; media Fast Forward/Rewind use seek actions. Captions and Audio Track buttons have their own routing. Back closes the active child before the bar.
**Rules.** While a panel owns input, player shortcuts do not steal its arrows. A loaded clip can still be buffering; distinguish from initial loading. Re-seeking uses source timeline, not buffered size.
**Settings that change it.** Playback seek increments, seek thumbnails, pause overlay, player engine and report enablement.
**Code.** `ui/screens/player/PlayerScreen.kt` `PlayerScreen`, `PlayerControlsOverlay`, `PlayerControlsProgressBarHost`; `PlayerControlFocus.kt`, `PlayerSeekThumbs.kt`, `PlayerUiState.kt` in same folder.

### PLAY-02 More, playback speed, picture, external player and stream info

**What it's for.** Change the playback presentation or hand off current media.
**Opens from.** More actions in the bottom bar; Back collapses child before More.
**Screenshot.** `tv-player-more.jpg` · `tv-player-speed.jpg` · `tv-player-stream-info.jpg` · `tv-player-disc-titles.jpg`
**Layout.** More expands buttons in the control row. Speed and disc titles have separate selection dialogs. The aspect ratio and temporary stream-source indicators overlay the picture.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-02A | Playback speed | Speed icon | Open speed selection dialog; one selected rate | More expanded |
| PLAY-02B | Aspect ratio | Aspect icon | Advance aspect mode and show indicator | More expanded |
| PLAY-02C | Switch player engine | Engine icon | Ask for confirmation then restart on alternate internal engine | More expanded |
| PLAY-02D | Open in external player | External icon | Launch external handoff, close this player only if launch succeeds | External handler callable |
| PLAY-02E | Stream info | Info icon | Open stream information overlay | More expanded |
| PLAY-02F | Report playback issue | Report icon | Send through playback issue flow | Config permits reporting |
| PLAY-02G | Disc title row | Each title | Switch selected disc title | Disc picker open |

**States.** Switching engine produces a switching overlay; failed external handoff is not a successful exit. Stream info is separate from debug stats.
**Remote.** Left/Right across expanded controls; OK activates. Use Up/Down and OK in selection dialogs. Back closes or cancels.
**Rules.** Only one external handoff at a time. Selection/dialog state is not the same as saved playback preferences. Aspect ratio changes geometry, not file.
**Settings that change it.** Chosen playback engine, aspect preferences, external-player policy, analytics/report visibility.
**Code.** `ui/screens/player/PlayerScreen.kt` `PlayerScreen`, `PlayerControlsOverlay`, `SpeedSelectionDialog`, `DiscTitlesDialog`; `PlayerAspectScaleUtils.kt`, `PlayerMediaInfo.kt`, `PlayerDebugStatsOverlay.kt`.

### PLAY-03 Audio selection and timing

**What it's for.** Select a track and adjust its output independently of subtitle timing.
**Opens from.** Audio control or hardware Audio Track key. The player consumes both key events, opens on release, and does not open while Audio, Subtitles, Subtitle Style, Subtitle Timing, Subtitle Delay, Chapters, Episodes, Sources, Party, Speed or Disc Titles is open.
**Screenshot.** `tv-player-audio.jpg`
**Layout.** **Audio**, bottom-start over the video. Scaffold padding 44 dp horizontally, 28 dp top, 64 dp bottom; content 724 dp wide. Track column 444 dp, 620 dp maximum list height, 6 dp between rows. Adjustment column 268 dp wide, scrolls to keep focus in view, with 10 dp between sections.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-03A | Track card | Track name; language name unless blank or `und`; optional codec, channel count in ch and sample rate as integer kHz; selected check | OK selects by track index, remembers a local selection, and closes Audio. Server track choice uses the server switch instead. | One row per server track when any exist, otherwise one per local rendition |
| PLAY-03B | Audio Delay minus | **Audio Delay**; signed seconds to three decimals (`0.000s` at zero); **Decrease** accessible name | OK subtracts 25 ms. Hold repeats in 50 ms steps after 1,000 ms; at 2,000 ms use 100 ms steps; interval 100 ms. At −60,000 ms move focus to plus. | Always visible; disabled at −60,000 ms |
| PLAY-03B1 | Audio Delay plus | **Increase** accessible name | OK adds 25 ms; same hold cadence and steps. At +60,000 ms move focus to minus. | Always visible; disabled at +60,000 ms |
| PLAY-03C | Amplification minus | **Amplification (PCM)**; integer dB; **Decrease** | OK subtracts 1 dB. At 0 dB move focus to plus. | Always visible; enabled if mpv or active ExoPlayer and above 0 dB |
| PLAY-03C1 | Amplification plus | **Increase** | OK adds 1 dB. At 10 dB move focus to minus. | Always visible; enabled if mpv or active ExoPlayer and below 10 dB |
| PLAY-03D | Center mix minus | **Downmix: Center Mix Level**; integer dB; **Decrease** | OK subtracts 1 dB. At −10 dB move focus to plus. | Always visible; enabled only when FFmpeg downmix is active, selected track has >2 channels, and value is above −10 dB |
| PLAY-03D1 | Center mix plus | **Increase** | OK adds 1 dB. At +30 dB move focus to minus. | Always visible; same downmix and track gate, and value below +30 dB |
| PLAY-03E | Night mode, Off | **Night mode: Off** | OK sets Light. Off is the default. | Active ExoPlayer, not mpv, current Off |
| PLAY-03E1 | Night mode, Light | **Night mode: Light** | OK sets Medium. | Same engine gate, current Light |
| PLAY-03E2 | Night mode, Medium | **Night mode: Medium** | OK sets Strong. | Same engine gate, current Medium |
| PLAY-03E3 | Night mode, Strong | **Night mode: Strong** | OK sets Off. | Same engine gate, current Strong |
| PLAY-03F | Persist off | **Persist between sessions: OFF** | OK turns on and saves current gain and center adjustment. Default off. | Persistence off, even if the engine currently disables both adjustment sections |
| PLAY-03F1 | Persist on | **Persist between sessions: ON** | OK turns off reuse in new sessions. Current levels stay applied for this session. | Persistence on |

**States.** Empty track list: **Default (media file)**. Delay helper: “Range: -60.00s to 60.00s”. Amplification helper: “Range: 0 dB to 10 dB”; “Range: 0 dB to 10 dB (saved)” while Persist is on; “Amplification is not available on this device” takes precedence while unavailable. Center helper: “Center Mix Level in dB relative to metadata or default (-3 dB)”; disabled: “Center mix is only available when FFmpeg downmix is active.” Default gain and center adjustment are both 0 dB; center is an adjustment to the underlying mix, not the absolute mix level.

**Remote.** On opening, scroll to selected track and request focus after 120 ms; if there is no track, after 120 ms try delay minus, delay plus, gain minus, gain plus, center minus, center plus, then the persistence card (first enabled). The track requester attaches to the selected row or to the first row when the index is negative. Up/Down traverses tracks, with held direction repeat throttled; Right from track uses the same adjustment priority. Within each adjustment, Left from minus asks for the track focus; Left from plus goes to minus if enabled, otherwise track. Right from minus goes to enabled plus. Down from delay goes to first enabled gain, then center, then Night mode if shown or Persist. Up from gain goes to first enabled delay; Down goes to first enabled center or Night mode/Persist. Center Up uses the gain-first target; Center Down goes to Night mode/Persist. Night mode Down goes to Persist; Persist Up goes to Night mode if shown. Night mode Up and Persist Up with no Night mode prefer enabled center minus/plus, gain minus/plus, then delay minus/plus. Left from Night mode or Persist prefers enabled center plus/minus, gain plus/minus, then tracks. Gain updates queue focus restoration: 80 ms, retry across two frames, then a second request after another 200 ms. Back dismisses Audio rather than exiting playback in the normal player state.

**Rules.** Delay is clamped to ±60,000 ms and starts at 0 ms before device and stream offsets. The displayed value combines device and applicable stream offsets. A change while a nonzero stream offset applies updates only that stream’s session tweak; switching streams drops the tweak. For original audio where a language-scoped stream offset does not apply, the change edits device delay instead. Save the device value per output route only when **Remember audio delay per device** is on (default) and the route is known; never write a stream offset into it. Night mode saves `night_mode` immediately. `persist_audio_amplification` controls whether `audio_amplification_db` and `center_mix_level_db` are saved and reused for a new session.

**Code.** `PlayerScreen.kt`: hardware key and `handleBackPress`, `AudioSelectionOverlay` wiring; `AudioSelectionOverlay.kt`: `AudioTracksContent`, `AudioTrackCard`, `AudioControlsContent`, `AdjustmentSection`, `StepCard`; `PlayerRuntimeControllerPlaybackEvents.kt`: `AudioDelayParts`, `applyAudioDelay`, `updateAudioControlAvailability`, playback events; `PlayerRuntimeControllerAudioDelayRoutes.kt`: route load/save; `PlayerSettingsDataStore.kt`: defaults and keys.

### PLAY-04 Subtitle tracks

**What it’s for.** Switch captions off or choose a track offered for the current movie or episode.
**Opens from.** Subtitles on the player bar or the remote Captions key. Back closes the overlay and restores player focus.
**Screenshot.** `tv-player-subtitles.jpg`
**Layout.** Bottom-aligned rails: Languages (200 dp), Subtitles (300 dp), Subtitle Style (280 dp). 14 dp between rails; list height capped at 720 dp. The current language and selected track are marked independently of focus.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-04A | None | Disable option at the head of Languages | Turns captions off and leaves no track choices in the second rail | Always |
| PLAY-04B | Embedded track | Track name, language, format if known, “Forced” if flagged | Selects an in-file track | Track belongs to browsed language |
| PLAY-04C | Add-on subtitle | Name, provider and format if known | Loads a fetched subtitle | Provider returned a match for that language |
| PLAY-04D | Subtitle Style | Third rail, separate from selecting a track | Adjusts current subtitle appearance; see PLAY-04K | Options are open and a selection exists, or style has been revealed |
| PLAY-04J | Language | Localized language label and result count; “Unknown” when unknown | Browsing moves within languages; OK or D-pad toward options enters matching tracks | Each available language; optionally filtered |
| PLAY-04Q | Stream-provided subtitle | Track label and “Built in” source | Selects a subtitle supplied alongside this stream | Stream includes a matching subtitle file |

**States.** “None” for the disabled language entry; “No subtitles found” for an empty result once loading stops. A loading indicator is distinct from empty. Within each language show embedded tracks first, then stream-provided files, then fetched add-ons. Preferred language order precedes remaining languages; do not stop fetching when a built-in subtitle is present.
**Remote.** Up/Down within a rail; Left/Right between rails (mirrored in RTL); OK selects. Subtitles long press on the bar toggles captions off/restores the previous choice. Entering another rail restores a still-valid focus target rather than necessarily jumping to the first item.
**Rules.** Language browsing is not track selection. Selection and load result must still belong to the current movie/episode and selected stream.
**Settings that change it.** Device language for the default preferred language, optional secondary language (unset by default), forced subtitles (on), show only preferred languages (off; effective only with a concrete preference), strip SDH (off when `subtitleStripSdhKey` is absent; does not remove sound descriptions by default). See `PlayerSettingsDataStore.kt`: subtitle preference read.
**Code.** `ui/screens/player/SubtitleSelectionOverlay.kt`: `SubtitleSelectionOverlay`, `buildSubtitleLanguageRailItems`, `buildSubtitleOptionRailItems`, `SubtitleLanguageCard`; `data/local/PlayerSettingsDataStore.kt`: `SubtitleStyleSettings`.

### PLAY-04K Subtitle Style rail

**What it’s for.** Change subtitle appearance live, without opening global Playback settings.
**Opens from.** Move from Subtitles to Subtitle Style. Moving back toward Subtitles returns to the track list.
**Screenshot.** `tv-player-subtitle-style.jpg`
**Layout.** 280 dp scrolling third rail; 40 dp step buttons with display between them. Reset is last.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-04K01 | Delay | Current signed offset | Opens PLAY-04L | Track-style rail |
| PLAY-04K02 | Customize ASS/SSA styling | Off / On | Enable overriding file styling; default Off | Engine supports ASS overrides and track uses that styling |
| PLAY-04K03 | Font Size | Percent | −/+10 percentage points; 50–200%; 100% with no saved setting for both plain text and ASS | Style rail |
| PLAY-04K04 | Font | Current face, rendered in that face | Cycles Default, Serif, Monospace, then installed imports; both ends wrap | Style rail; this is not the import screen |
| PLAY-04K05 | Bold | Off / On | Toggles weight; default Off | Style rail |
| PLAY-04K06 | Text Color | Six swatches | Select white, `#D9D9D9`, `#FFD700`, `#00E5FF`, `#FF5C5C`, `#00FF88`, in that order; default white | SDR or HDR override not in effect |
| PLAY-04K07 | Text Opacity | Percent | −/+10 points, 0–100%; default 100% | SDR or HDR override not in effect |
| PLAY-04K08 | Text Color (HDR) | Same ordered swatches | Edits HDR text color separately; default white | HDR/Dolby Vision video and HDR subtitle override enabled |
| PLAY-04K09 | Text Opacity (HDR) | Percent | −/+10 points, 0–100%; default 100%; edits HDR color alpha | HDR override in effect |
| PLAY-04K10 | Brightness (HDR) | 0–100; default 40 | −/+10; maps to 30–100% of full brightness, not 0–100% luminance | HDR override in effect |
| PLAY-04K11 | Background | Five swatches | Select black, `#3A3A3A`, white, `#FFD700`, `#1E3A8A`, in that order; keeps nonzero opacity or starts at 75% | Style rail |
| PLAY-04K12 | Opacity (Background) | Percent; starts at zero | −/+10 points, 0–100% | Style rail |
| PLAY-04K13 | Corner Roundness | Current radius; default 0 | −/+2, clamp 0–24; dims while opacity is zero | Style rail |
| PLAY-04K14 | Outline | Off / On; default On for plain text | Toggles outline | Style rail |
| PLAY-04K15 | Outline swatches | Black, white, `#00E5FF`, `#FF5C5C` | Set outline color and turn outline on if needed; default black | Style rail |
| PLAY-04K16 | Drop Shadow | Off / On; default Off | Toggles shadow | Style rail |
| PLAY-04K17 | Opacity (Drop Shadow) | Percent, default 75% | −/+10 points, 0–100%; adjusting enables shadow | Style rail; dimmed until shadow enabled |
| PLAY-04K18 | Size (Drop Shadow) | 1–8, default 2 | −/+1; adjusting enables shadow | Style rail; dimmed until shadow enabled |
| PLAY-04K19 | Bottom Offset | Percent from bottom; default 5% for plain text | −/+5 points, clamp −20% to 50% | Style rail |
| PLAY-04K20 | Reset Defaults | Action at bottom | Resets appearance for the active styling context; not a timing reset | Style rail |

**States.** ASS/SSA with file styling retained prevents unsupported appearance edits. There is no outline-width button in this rail; global appearance settings have width 1–5, default 2. Missing custom fonts render as Default. The plain-text initialization reads `subtitleSizeKey` with a 100% fallback; ASS reads `assSubtitleSizeKey` with `ASS_SIZE_DEFAULT` = 100%. See `PlayerSettingsDataStore.kt`: subtitle preference read and `withAssSubtitleStyle`. Font import is in global Playback settings: “Import from Phone” accepts `.ttf`/`.otf` up to 10 MB and stores the font on this TV.
**Remote.** Up/Down changes sections and scrolls; Left/Right navigates steps or swatches. OK applies immediately; first control in a section can return toward tracks without losing the remembered style focus target.
**Rules.** Save plain-text and ASS customization independently. HDR text color/opacity are shared HDR settings, not replacements for normal text; HDR dimming of player controls also requires its own toggle. Reset appearance does not disable captions or delete imported fonts.
**Settings that change it.** Global Playback subtitle appearance, HDR override, dim player controls on HDR, ASS/SSA customization, locally installed fonts.
**Code.** `ui/screens/player/SubtitleSelectionOverlay.kt`: `SubtitleStyleRail`; `SubtitleStyleRailCards.kt`: `SubtitleFontStyleCard`, `SubtitleBackgroundStyleCard`, `SubtitleShadowStyleCard`; `SubtitleColorPresets.kt`; `data/local/PlayerSettingsDataStore.kt`: subtitle setters and `SubtitleStyleSettings`; `ui/screens/settings/SubtitleFontPicker.kt`.

### PLAY-04L Subtitles Delay

**What it’s for.** Move captions earlier or later, independently of audio delay.
**Opens from.** Delay in PLAY-04K or the player’s subtitle timing action. Back closes the popup.
**Screenshot.** `tv-player-subtitle-delay.jpg`
**Layout.** Bottom translucent panel, signed offset and tick scale, then Reset and Sync Line.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-04L01 | Delay scale | Current timing against a −180 to +180 s scale | Left/Right subtract/add 100 ms; zero means no manual shift | Popup open |
| PLAY-04F | Reset | Button | Return manual delay to 0 | Popup open |
| PLAY-04G | Sync Line | Button | Open PLAY-04M | Popup open |

**States.** Delay clamps at the ends. This scale is a display and D-pad control, not a list of time presets.
**Remote.** D-pad changes time or moves down into the action row; OK activates focused action. Back dismisses without resetting.
**Rules.** Manual offset can coexist with automatic sync. Do not route these changes to the audio timing or Guide offsets.
**Settings that change it.** Current subtitle track and its existing timing adjustment.
**Code.** `ui/screens/player/PlayerScreen.kt`: `SubtitleDelayOverlay` and key handler; `SubtitleDelayConfig.kt`; `PlayerRuntimeControllerSubtitleTiming.kt`.

### PLAY-04M Sync Line

**What it’s for.** Match a line the viewer just heard to a line in a subtitle file.
**Opens from.** Sync Line in PLAY-04L. Back cancels.
**Screenshot.** `tv-player-subtitle-line.jpg`
**Layout.** Centered modal, initially one prompt/button, then a timestamp and cue list (360 dp viewport). Cue timestamp column is 72 dp.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-04H | Sync | “Press Sync when you hear a dialog line.” | Capture current playback position and enter cue picking | Initial prompt |
| PLAY-04I | Cue row | Start time and sanitized cue text | Align cue start to captured playback time and close | Matching cues parsed |

**States.** “Capturing…”, “Captured at {time}”, “Select an addon subtitle track first.”, “Loading subtitle lines…”, “No subtitle lines were found around this moment.”, “No subtitle lines were found in this file.”, “Failed to load subtitle lines.”; footer “Press Back to cancel”.
**Remote.** Initial focus on Sync after 120 ms. After cue scroll settles, focus the target cue (50 ms); Up/Down chooses another, OK commits, Back cancels.
**Rules.** Capture the playback position, not clock time. Ignore a delayed load result for a no-longer-selected subtitle. Apply the resulting manual offset within PLAY-04L limits.
**Settings that change it.** An eligible selected add-on subtitle is required for cue extraction.
**Code.** `ui/screens/player/SubtitleTimingDialog.kt`: `SubtitleTimingDialog`, `SyncPromptPanel`, `CueSelectionPanel`, `selectAutoSyncVisibleCues`; `PlayerRuntimeControllerSubtitleTiming.kt`.

### PLAY-04N Subtitle sync

**What it’s for.** Inspect or override automatic alignment of the current add-on subtitle.
**Opens from.** Subtitle sync action in playback. Requires enabled auto sync and an add-on track. Close or Back returns to the player; choosing an override also closes it.
**Screenshot.** `tv-player-subtitle-sync.jpg`
**Layout.** 520 dp full-height side panel, Close on header, Auto Sync Status, applicable metrics, then vertically stacked actions in the order shown.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-04N01 | Close | Button | Dismiss | Always |
| PLAY-04N02 | Sync to audio | “Ignore the embedded subtitles and match this subtitle to the dialogue” | Override reference to audio | Audio eligible, no existing audio override, and embedded result is Synced, Partially synced or Not needed |
| PLAY-04N03 | Sync to embedded subtitles | “Go back to the timing matched with the subtitles in the video” | Remove audio override | Audio override and an embedded result exists |
| PLAY-04N04 | Turn off auto sync | “Show this subtitle with its original timing” | Disable auto alignment for this subtitle without zeroing manual delay | Not overridden to Disabled |
| PLAY-04N05 | Turn on auto sync | “Sync this subtitle again” | Remove Disabled override | Disabled override; only sync action in this state |

**States.** “Auto Sync Status”: “Synced”, “Partially synced”, “Not needed”, “In progress”, “May not match”, “No embedded subtitles”, “Failed”, or “Turned off”; only for the matching current subtitle. Metrics, when available, are “Synced to” (Embedded subtitles/Audio), “Current shift” or “Measured shift (not applied)”, “Speed correction” (signed percent with two decimals), “Parts with different shifts”, “Matched lines” (percent), and “Your delay” (signed time).
**Remote.** First action requests focus after 32 ms; header Close remains reachable. Focus is trapped while open. A select key held while opening cannot trigger the first action on release.
**Rules.** Overrides are keyed by subtitle URL in the current player session. Cancel old alignment on change; mpv reloads the selected track, libass restores the original eligible track before retry, sidecar restores original timing on disable. Do not substitute audio reference for unsupported engines or track types.
**Settings that change it.** Auto Sync Subtitles, tolerance, thorough auto sync search, audio fallback and audio sampling mode.
**Code.** `ui/screens/player/SubtitleSyncSidePanel.kt`: `SubtitleSyncSidePanel`, `SubtitleSyncStats`; `PlayerRuntimeControllerSubtitleSyncPanel.kt`: `subtitleSyncActions`, `openSubtitleSyncPanel`, `applySubtitleSyncAction`; `autosync/AutoSyncSyncedLabel.kt`: `AutoSyncStatusIndicator`.

### PLAY-04P Compact Subtitle Style panel

**What it’s for.** Separate in-player style editor used by the player’s standalone style action, not the third rail.
**Opens from.** Player’s Subtitle Style action. Back closes it.
**Screenshot.** `tv-player-subtitle-style-compact.jpg`
**Layout.** 760 × 330 dp bottom panel with 220 × 102 dp cards, except the taller text-color card (140 dp).

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-04P01 | Customize ASS/SSA styling | Off / On | Overrides original ASS styling | Supported styled track |
| PLAY-04P02 | Font Size | Percent | Uses the PLAY-04K03 range and steps | Panel open |
| PLAY-04P03 | Bold / Weight | Off / On | Same setting as PLAY-04K05 | Panel open |
| PLAY-04P04 | Text Color / Text Color (HDR) | Swatches and opacity | Uses PLAY-04K06–09; opacity sits inside color card | Panel open |
| PLAY-04P05 | Brightness (HDR) | Current brightness | Same as PLAY-04K10 | HDR override in effect |
| PLAY-04P06 | Outline | Toggle and Color swatches | Same as PLAY-04K14–15 | Panel open |
| PLAY-04P07 | Bottom Offset | Current offset | Same as PLAY-04K19 | Panel open |
| PLAY-04P08 | Defaults → Reset | Reset button | Resets appearance in active context | Panel open |

**States.** Inherited ASS styling dims blocked cards. No font import, background, shadow, or outline-width control in this compact panel.
**Remote.** D-pad moves among the card controls, OK applies, Back returns to playback.
**Rules.** This edits the same settings as the corresponding controls in PLAY-04K; do not create a separate preset.
**Settings that change it.** ASS/SSA renderer and HDR override, as in PLAY-04K.
**Code.** `ui/screens/player/SubtitleStyleSidePanel.kt`: `SubtitleStyleSidePanel`, `SubtitleStyleStepperButton`, `SubtitleStyleToggleButton`.

### PLAY-05 Chapters, episodes, sources, skip and post-play

**What it's for.** Navigate the current title and continue to other content without manually rebuilding a queue.
**Opens from.** Bar buttons or contextual overlays near a seek marker/time boundary; Back dismisses the opened panel first.
**Screenshot.** `tv-player-chapters.jpg` · `tv-player-episodes.jpg` · `tv-player-sources.jpg` · `tv-player-skip.jpg` · `tv-player-up-next.jpg`
**Layout.** Chapters, Episodes and Sources are right-side peers with full-window overlay bounds. Post-play, skip and seek-preview overlays attach to picture, not a side-panel row.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-05A | Chapter row | Chapter titles/times | Jump to selected chapter | Non-live chapter list |
| PLAY-05B | Season selection | Series season | Reload displayed episode list | Episode panel |
| PLAY-05C | Episode row | Episode number/title | Choose episode / list its sources | Episode panel |
| PLAY-05D | Episode source | Source list, add-on filters | Select source for the chosen episode | Episode stream sub-view |
| PLAY-05E | Reload | Action | Reload source provider results in target view | Source/current episode list |
| PLAY-05F | Source filter | Add-on selection | Filter currently listed sources | Source/current episode list |
| PLAY-05G | Source row | Stream and provenance | Switch source | Source panel |
| PLAY-05H | Skip Intro | Timed skip action | Seek beyond intro | Valid active skip interval |
| PLAY-05I | Next episode | Next item | Start next prepared episode | Episode post-play |
| PLAY-05J | Recommendation details | Recommendation | Open title detail | Post-play recommendations active |

**States.** Initial loading, partial provider results, no compatible sources and fatal playback failure are different states. If source panel closes while no current stream URL exists, leave playback rather than show an unplayable player. No next episode at series end.
**Remote.** Use Up/Down for panel list, Left/Right for tab/filter movement, OK chooses, Back from episode streams returns to episodes before dismissing. Contextual buttons can receive arrows while bar is hidden; hardware stop exits.
**Rules.** Skip and next are separate: a skip marker seeks in the same asset, next opens a new one. Source retry or stream switch does not manufacture a new episode.
**Settings that change it.** Skip markers, next-episode behavior, post-play recommendations, source filters, Still Watching behavior.
**Code.** `ui/screens/player/PlayerScreen.kt` calls `ChaptersSidePanel`, `EpisodesSidePanel`, `StreamSourcesSidePanel`; `PlayerRuntimeControllerChapters.kt`, `PlayerRuntimeControllerStreams.kt`, `PlayerContentEndPolicy.kt`, `PostPlayRecommendationController.kt`, `PlayerRuntimeControllerStillWatching.kt`.

### PLAY-06 Live TV bar and input

**What it's for.** Zap channels, inspect a listing and quickly change a live stream.
**Opens from.** Channel/Guide tune to full-screen; backup, catch-up, sports video or recording can enter a related screen. Back removes focused scrub state, then bar, then returns to origin.
**Screenshot.** `tv-player-live.jpg` · `tv-player-live-zap.jpg` · `tv-player-live-number.jpg`
**Layout.** Use [Watching hidden](../../modern-interface/player.md#watching-with-the-controls-hidden) and [Bar sizes](../../modern-interface/player.md#position-and-sizes). A loading ring is 46 dp with 4 dp stroke; centered error title 22 sp and hint 15 sp.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-06A | Play/pause | Current play state | Toggle live pause/time-shift | Live bar |
| PLAY-06B | Guide | Guide icon | Open grid over video | Live available |
| PLAY-06C | Channels | Channel browser icon | Browse groups and stations over video | Live available |
| PLAY-06D | Backups | Copy count/choice | Open alternate feeds | Equivalent streams exist |
| PLAY-06E | Quick Channels | Quick list | Choose recent/favorite/source list according to preference | Quick Channels control |
| PLAY-06F | More | Gear | Open actions | Bar |
| PLAY-06G | Number entry | Typed digits | Resolve exact station number then tune | Numeric remote input |
| PLAY-06H | Video scrub | Position marker | Seek through recorded/replay/video content | Seekable video |

**States.** Center message “This channel isn’t playing” / “Press Up or Down for another channel” when error and not buffering; buffering alone uses a ring. Error and archive possibility need independent tests. Previous channel exists only after another eligible station.
**Remote.** Up/Channel Up zaps to the next channel in the list and Down/Channel Down to the previous one, with wrap (`LiveTvPlayerScreen.kt`, `zap(1)` on Up). Left/Right starts at first available action, then steps within ends. OK activates selected action, or leaves full screen if no action selected in `MuiPlayer`; held/repeated OK is ignored by that branch. In video mode Up focuses timeline, Down toggles scrub focus, Left/Right when scrubbing seeks ±10 s; OK exits scrub or reveals controls. Media Play/Pause/Play/Pause all call toggle in this Modern player branch. Other full-screen Live TV has its own root/key dispatch; do not apply this branch to the movie player.
**Rules.** Seek clamps to [0, duration]. Keep previous station separate from alternate feed. Digit input in Live TV accumulates for station-number lookup, not elapsed time. See [channel browser geometry](../../modern-interface/player.md#channel-browser-over-video) and [guide overlay geometry](../../modern-interface/player.md#guide-over-video).
**Settings that change it.** Bar style (floating panel/full/gradient in `MuiPlayer`), zap group, quick channel source, live timeshift.
**Code.** `livetv/mui/MuiPlayer.kt` `MuiPlayer`, `BarBody`, `MuiKeyRepeat`; `livetv/ui/LiveTvPlayerScreen.kt` full-screen UI and player key dispatch; `livetv/mui/MuiLiveTv.kt` browser number handling.

### PLAY-07 Live TV More, tracks, sync and timers

**What it's for.** Change live audio/subtitles, retry, record or return to a prior channel.
**Opens from.** More on live bar. Back from a child returns to More; Back from More restores the bar.
**Screenshot.** `tv-player-live-more.jpg` · `tv-player-live-audio.jpg` · `tv-player-live-subtitles.jpg` · `tv-player-live-sleep.jpg` · `tv-player-live-backups.jpg` · `tv-player-live-info.jpg`
**Layout.** [More and track panel geometry](../../modern-interface/player.md#more-audio-subtitles-and-sleep-timer); tiles first, then list. Stream Info is a list of diagnostic values, not selectable options except Close.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-07A | Record | Record action | Start live recording | Not recording, live feed |
| PLAY-07B | Stop recording | Active state | Stop this capture | Recording |
| PLAY-07C | Audio | Selected stream language | Open audio choices or announce no other languages | More |
| PLAY-07D | Subtitles | On / Off | Open subtitle picker | More |
| PLAY-07E | Favorite | Star, Added state | Toggle station favorite and close | Live feed |
| PLAY-07F | Watch from the start | Restart action | Start using archive/local buffer | Restart possible |
| PLAY-07G | Add to Multiview | Grid action | Queue channel | Live feed |
| PLAY-07H | Record until… | Timer action | Open [record duration choices](recordings.md#rec-01-record-now-and-record-until) | Not recording, live feed |
| PLAY-07I | Sleep timer | Off or current duration | Open Off, 15, 30, 45, 60, 90 or 120 min choices | More |
| PLAY-07J | Previous channel | Channel name | Switch back to prior channel | Prior channel exists |
| PLAY-07K | Audio sync | Offset if not zero | Open adjustment sheet | Live feed |
| PLAY-07L | Stream info | Action | Read available channel, resolution, audio and captions rows | Live feed |
| PLAY-07M | Reload stream | Reload action | Retry and close | Live feed |
| PLAY-07N | Hide channel | Visibility action | Hide, show notice, close | Live feed |
| PLAY-07O | Channel options | Action | Hand off to channel drawer | Live feed |
| PLAY-07P | Replay video | Replay action | Restart video | Video instead of live |
| PLAY-07Q | Reload video | Reload action | Retry video and close | Video instead of live |
| PLAY-07R | Off | Subtitle option | Disable selected subtitles | Subtitle track list nonempty |
| PLAY-07S | Subtitle row | Caption name/check | Select track | Subtitle track exists |
| PLAY-07T | Earlier | Sync action | Subtract `STEP_MS` from this channel's saved offset | Audio sync |
| PLAY-07U | Later | Sync action | Add `STEP_MS` | Audio sync |
| PLAY-07V | Reset | Sync action | Set zero milliseconds | Audio sync |
| PLAY-07W | Feed row | Active/alternate quality and playlist | Switch stream | Backups list has two or more feeds |
| PLAY-07X | Quick Channels row | Channel/logo/show | Tune and close | Quick list nonempty |

**States.** No subtitles renders an informational header, no phantom Off row. Fewer than two feeds renders no-backups header. Empty Quick Channels renders no-quick header. Sleep choice sets or clears timer and shows notice; no change if Back.
**Remote.** Up/Down through actions, Left/Right across tile row; OK activates; Back returns using `PlayerSheet.parent`. Audio and caption choices do not move the browse focus. Reminder popup and Multiview belong to [Live TV](live-tv.md).
**Rules.** Audio sync is per channel, not one global offset; none defaults to zero. Survival of these offsets across profile/account changes is controlled by live preference storage. Backups tune a feed for this station; Quick Channels zaps a different station.
**Settings that change it.** Audio/caption selection, previous channel, timeshift, favorites, stream retry policy and sleep timer.
**Code.** `livetv/mui/MuiPlayerPanels.kt` `PlayerSheet`, `parent`, live panel dispatch and stream info rows; `livetv/mui/MuiBackups.kt`; `livetv/ui/LiveTvPlayerScreen.kt`; `livetv/mui/MuiReminderPopup.kt`.

### PLAY-08 Watch Party, waiting, errors and picture-in-picture

**What it's for.** Synchronize movie/episode playback with peers, or recover/leave when playback is interrupted.
**Opens from.** Watch Party control when available; errors/loading appear automatically. Back closes party panel before player. External player handoff is separate from Party.
**Screenshot.** `tv-player-party.jpg` · `tv-player-loading.jpg` · `tv-player-error.jpg`
**Layout.** Party has side-panel content and independent status pill over video. Buffering/engine change/load/error overlays are not source filters.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| PLAY-08A | Start | Party action | Start party for this media | Eligible, not in party |
| PLAY-08B | Switch party | Party action | Switch party target | Party applies to different media |
| PLAY-08C | Watch with party | Party action | Open selected party media | Current media differs |
| PLAY-08D | Catch up | Party action | Seek into sync | Guest behind |
| PLAY-08E | Leave | Party action | Leave session | Member |
| PLAY-08F | End | Host action | End party | Host |
| PLAY-08G | Remove member | Host row action | Remove selected participant | Host and participant eligible |
| PLAY-08H | Host only | Host toggle | Limit control to host | Host choice |
| PLAY-08I | Sharing | Sharing toggle | Update party sharing | Allowed party configuration |
| PLAY-08J | Close | Panel action | Dismiss without leaving | Panel |

**States.** Pill distinguishes reconnecting, waiting for named members, waiting generally, paused for you, and behind by a formatted duration. Errors are backend-specific; do not replace with No results. No explicit PiP button in `PlayerControlsOverlay`; system PiP exposure for current TV hardware: Check on screen.
**Remote.** OK selects or toggles party action, Back closes; hardware controls remain subject to group ownership. Dismissing panel does not leave party.
**Rules.** Party availability and permission are different. Remote play/pause state is not local unauthenticated play. A guest behind can catch up without changing everyone else's intended position.
**Settings that change it.** Watch Party feature/authentication, sharing and host-only flags, external and internal engine choices.
**Code.** `ui/screens/player/PlayerScreen.kt` calls `PartyPanel`, `PartyStatusPill`, engine-switch and buffering overlays; `PlayerRuntimeControllerParty.kt`, `PlayerRuntimeControllerRemote.kt`, `PlayerRuntimeControllerErrorRecovery.kt`, `PlayerRuntimeControllerEngineFailover.kt`.

**Coverage check.** Movie/episode bar PLAY-01; speed/picture/engine/external/disc/info PLAY-02; audio PLAY-03; subtitle selection/style/delay/sync/cue PLAY-04; chapters/episodes/sources/skip/next/recommendation PLAY-05; live bar/keys/number/scrub PLAY-06; live More/backups/quick/record/sleep/sync PLAY-07; Party and failure/status PLAY-08. Full Live TV browsing and recordings have separate pages; TV layout references are linked above.

## Still to check

- `PLAY-01` — Check control focus under loaded, opening, paused and error states on screen; verify legacy button predicates.
- `PLAY-02` — Split speed, picture, external player and disc-title options into individual rows.
- `PLAY-04K` — Split swatches and style actions into individual rows and verify inherited font/display units.
- `PLAY-05` — Verify adaptive seek/skip and Chapters, Sources, Episodes and post-play child panel states.
- `PLAY-06` — Verify Classic full-screen key and on-screen bar routing independently of MuiPlayer.
- `PLAY-07` — Verify Classic Live TV gear and More children: exact subtitles, sync, stretch and restart options.
- `PLAY-08` — Verify all Party wait/action/error labels and PiP transition behavior; check OS PiP layout on screen.
