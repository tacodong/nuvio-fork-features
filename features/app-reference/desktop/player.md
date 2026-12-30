# Desktop player

Desktop source: `3f7e7117d`. `player-ui/` below means `composeApp/src/desktopMain/resources/player-ui/`; Kotlin player files are under `composeApp/src/{commonMain,desktopMain}/kotlin/com/nuvio/app/features/player/`. The HTML chrome is not the Compose player surface. The native bridge supplies capabilities, state and translated labels, and validates actions. See the [TV player](../android-tv/player.md) for reference behavior and [Modern player](../../modern-interface/player.md) for visual baseline only.

### PLAY-01 Movie and episode controls

**Screenshot.** [`desktop-player-movie.jpg`](images/desktop-player-movie.jpg) · `desktop-player-episode.jpg` · `desktop-player-opening.jpg`

![Desktop: player movie](images/desktop-player-movie.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-01A | Different | A range input 0–1000 maps to the seekable duration. Click or drag, or focus the slider and use keyboard. Elapsed/duration at right; click the time label to toggle remaining time. | `player-ui/controls.html`: `seek`, `timeLabel`; `controls.js`: range/time events |
| PLAY-01B | Same | Play is the first bottom action. Click, or Space/K with player focus. | `controls.html`: `toggle`; `controls.js`: keydown |
| PLAY-01C | Same | Same button changes to Pause for playing media. | `controls.js`: state/application and keydown |
| PLAY-01D | Same | Next episode button beside transport when available. Shift+N invokes next episode. | `controls.html`: `nextEpisodeButton`; `controls.js`: keydown |
| PLAY-01E | Different | “Subs” opens the WebView subtitle rails; S toggles panel and V toggles subtitle visibility/restores selection. | `controls.html`: `subtitleModal`; `controls.js`: keydown |
| PLAY-01F | Different | Audio (or A) opens the track rail. B cycles tracks without opening it. | `controls.html`: `audioModal`; `controls.js`: keydown |
| PLAY-01G | Same | Chapters button only when provided; opens right-side list. | `controls.html`: `chaptersModal`; `controls.js`: chapter rendering |
| PLAY-01H | Same | Sources opens a right panel; Q toggles it. | `controls.html`: `sourceModal`; `controls.js`: keydown |
| PLAY-01I | Missing | No Disc titles button in the WebView action row. | `controls.html`: bottom actions |
| PLAY-01J | Same | Episodes panel includes a nested Streams screen. E toggles Episodes. | `controls.html`: `episodesModal`; `controls.js`: keydown |
| PLAY-01K | Same | Header party icon and active floating party pill. | `controls.html`: `partyButton`, `partyPill`; `party.js`: `renderPartyChrome` |
| PLAY-01L | Different | Standard VOD bar exposes speed/aspect/tracks on bottom and settings/external/PiP/window actions on top, not in the TV More overflow. | `controls.html`: header and footer |

Footer order: Play/Pause → Next episode (conditional) → aspect → speed → Subs → Audio → Sources → Episodes → Chapters → Stream info, then the volume/time region. Metadata above it shows current title, episode, stream/provider, badges and chapter when supplied. Opening cover uses art/logo/title, message/spinner/progress, Fullscreen and Close; it is separate from midstream Buffering. Mouse activity reveals chrome; autohide after 3500 ms of inactivity, activity throttle 300 ms. Hover tooltips identify icon actions; right click is not the transport activator. At smaller widths, lower-priority elements compress/hide according to `controls.css`, not a forced TV-style page.

### PLAY-02 Speed, picture, external player and stream info

**Screenshot.** [`desktop-player-speed.jpg`](images/desktop-player-speed.jpg) · `desktop-player-stream-info.jpg` · `desktop-player-video-settings.jpg`

![Desktop: player speed](images/desktop-player-speed.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-02A | Different | Direct footer action or Backquote. Choices 0.25x, 0.5x, 0.75x, 1x (default), 1.25x, 1.5x, 1.75x, 2x; nearest match within 0.05. Click commits/closes after 120 ms; keyboard arrows wrap and apply pending after 1000 ms. Shift+Comma/Period step; Slash resets 1x. | `controls.js`: speed options and keyboard dispatcher |
| PLAY-02B | Different | Direct resize control starts with “Fit” before runtime state; activates next resize mode. | `controls.html`: `resizeLabel`; `PlayerScreenRuntimeUi.kt`: native controls events |
| PLAY-02C | Different | Not the Android TV engine-confirm button in the HTML More menu. A distinct Video settings command hands off to native settings. | `controls.html`: `videoSettingsButton`; `PlayerScreenRuntimeUi.kt`: controls event dispatch |
| PLAY-02D | Same | “Open in external player” in right header when native state exposes it. | `controls.html`: `externalPlayerButton`; `PlayerScreenRuntimeUi.kt`: external controls event |
| PLAY-02E | Different | Direct “Stream info” button, metadata rows and playback stats toggle; Shift+I toggles stats. | `controls.html`: `streamInfoModal`; `controls.js`: stats paths |
| PLAY-02F | Missing | No issue-report action in the WebView bar. | `controls.html`: player header and footer |
| PLAY-02G | Missing | No WebView disc chooser. | `controls.html`: modal inventory |

### PLAY-03 Audio

**Screenshot.** [`desktop-player-audio.jpg`](images/desktop-player-audio.jpg)

![Desktop: player audio](images/desktop-player-audio.jpg)

The WebView Audio rail selects tracks only; the native **Audio Tracks** panel is separate. Native opens from the Compose Audio control or the runtime Audio action/command. It is not a submenu inside the WebView track rail. Modern Live More also has its own audio sync choices (D-PLAY-07). `PlayerScreenRuntimeUi.kt`: `RenderPlayerRuntimeUi`.

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-03A | Different | WebView: click track or activate with keyboard, then closes after 120 ms. Arrow selection wraps; **A** toggles the rail, **B** cycles the track. Native: **Audio Tracks**, with selected check; choose server track if server list is present, else persist local track preference and switch by index; closes after 200 ms. | `controls.js`: audio render/key handler; `PlayerScreenRuntimeUi.kt`: audio callbacks; `AudioTrackModal.kt`: `AudioTrackRow` |
| PLAY-03B | Different | Native **Audio Delay** minus subtracts 25 ms. Display is signed seconds to three decimals (`0.000s` at zero); default 0 ms, range ±60,000 ms. Only if controller supports delay. | `AudioTrackModal.kt`: `AudioDelaySection`; `SubtitleAudioModels.kt`; `PlayerScreenRuntimeUi.kt` |
| PLAY-03B1 | Different | Native **Audio Delay** plus adds 25 ms. Hold either button to repeat after 500 ms in 50 ms steps every 100 ms; at 2,000 ms switch to 100 ms steps. Releasing after a repeat does not add a tap. | `AudioTrackModal.kt`: `AudioDelaySection`; `SubtitleStylePanel.kt`: `SubtitleStepperButton` |
| PLAY-03C | Different | Native **Amplification** minus subtracts 1 dB. Default 0 dB, range 0–10 dB. Section shown only if controller supports amplification. | `AudioTrackModal.kt`: `AudioAmplificationSection`; `PlayerScreenRuntimeAudioAmplification.kt`: `setAudioAmplification` |
| PLAY-03C1 | Different | Native **Amplification** plus adds 1 dB. Values clamp to 0–10 dB. | `AudioTrackModal.kt`: `AudioAmplificationSection`; `PlayerScreenRuntimeAudioAmplification.kt`: `setAudioAmplification` |
| PLAY-03D | Different | Native **Center Mix Level** minus subtracts 1 dB. Default 0 dB, range −10 to +30 dB. Shown when controller reports active center mix at panel open. | `AudioTrackModal.kt`: `CenterMixSection`; `PlayerScreenRuntimeAudioAmplification.kt`: `BindAudioAmplificationEffects`, `setCenterMixLevel` |
| PLAY-03D1 | Different | Native **Center Mix Level** plus adds 1 dB. Values clamp to −10 to +30 dB. | `AudioTrackModal.kt`: `CenterMixSection`; `PlayerScreenRuntimeAudioAmplification.kt`: `setCenterMixLevel` |
| PLAY-03E | Different | Native **Off** radio chip turns Night Mode off. Default; shown if controller supports Night Mode. | `AudioTrackModal.kt`: `NightModeSection`; `PlayerScreenRuntimeUi.kt` |
| PLAY-03E1 | Different | Native **Light** radio chip selects Light directly. | `AudioTrackModal.kt`: `NightModeSection` |
| PLAY-03E2 | Different | Native **Medium** radio chip selects Medium directly. | `AudioTrackModal.kt`: `NightModeSection` |
| PLAY-03E3 | Different | Native **Strong** radio chip selects Strong directly. | `AudioTrackModal.kt`: `NightModeSection` |
| PLAY-03F | Different | Native **Keep for next videos** chip turns saving on and saves current gain and center mix; shown with Amplification. Default off. | `AudioTrackModal.kt`: `AudioAmplificationSection`; `PlayerScreenRuntimeAudioAmplification.kt`: `setKeepAudioAmplification` |
| PLAY-03F1 | Different | Same checked chip turns reuse off. Next session starts at 0 dB for both adjustments. | `PlayerScreenRuntimeAudioAmplification.kt`: `setKeepAudioAmplification`, `BindAudioAmplificationEffects` |
| D-PLAY-03AR1 | Additional action | **Reset** after Audio Delay plus; sets 0 ms; disabled at zero. | `AudioTrackModal.kt`: `AudioDelaySection` |
| D-PLAY-03AR2 | Additional action | **Reset** after Center Mix Level plus; sets 0 dB; disabled at zero. | `AudioTrackModal.kt`: `CenterMixSection` |

Native input uses primary activation, with no right-click action for these controls. No custom TV-style focus graph; stepper buttons are 40 dp. Without adjustments, use one track rail at bottom-start, width up to 444 dp, height capped at 620 dp with a 120 dp minimum for its cap calculation. With adjustments and content width ≥760 dp, use two columns, each `min((width − 32 dp) / 2, 444 dp)`, separated by 32 dp, with scrollable adjustments on the right. Below 760 dp, put tracks and adjustments in a single scrolling rail. Native empty copy: **No audio tracks available**. See `AudioTrackModal.kt` and `SubtitleStylePanel.kt`.

### PLAY-04 Subtitle tracks

**Screenshot.** [`desktop-player-subtitles.jpg`](images/desktop-player-subtitles.jpg)

![Desktop: player subtitles](images/desktop-player-subtitles.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-04A | Same | “None” disables captions. V is a visibility toggle and can restore them. | `controls.js`: subtitle rails and keydown |
| PLAY-04B | Same | Embedded track row selected by index; refresh native enumeration when missing before selecting. | `controls.js`: subtitle option rows; `PlayerScreenRuntimeUi.kt`: `selectBuiltInSubtitleTrack` |
| PLAY-04C | Same | Add-on row selects the matching visible provider result. | `PlayerScreenRuntimeUi.kt`: `selectAddonSubtitle` |
| PLAY-04D | Different | Style is a third WebView rail; a click or key focus changes active rail; scroll regions are independent. | `controls.html`: `subtitleModal`; `controls.js`: subtitle rails |
| PLAY-04J | Different | Language rail filters mixed results with count and current/selected state; keyboard arrows shift among eligible modal controls. | `controls.js`: subtitle language handling |
| PLAY-04Q | Same | Stream-provided tracks appear with built-in choices when native state provides them. | `PlayerScreenRuntimeUi.kt`: subtitle payload; `controls.js`: normalize/render subtitles |

### PLAY-04K Subtitle Style

**Screenshot.** `desktop-player-subtitle-style.jpg` · `desktop-player-subtitle-font.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-04K01 | Different | Inline Delay decrease/increase and Reset, not TV popup. | `controls.html`: `subtitleDelayMinus`, `subtitleDelayPlus`, `subtitleDelayReset` |
| PLAY-04K02 | Same | Off/On ASS/SSA customization; only active styled ASS track and capable controller can change it. | `PlayerScreenRuntimeUi.kt`: `subtitleCustomStyleToggle` |
| PLAY-04K03 | Different | Font size −/+2 sp, 6–40 sp; default 18 sp from the repository’s absent-value fallback for plain and ASS styles, not percentage. | `controls.js`: size handlers; `PlayerSettingsRepository.kt`: saved style read; `SubtitleAppearance.kt`: `decodeAssSubtitleStyle`; `SubtitleAudioModels.kt`: `SubtitleStyleState.DEFAULT` |
| PLAY-04K04 | Different | Font opens a modal: choose built-in or installed face, Import font opens native chooser, installed entries can be removed, Done returns. | `controls.html`: `subtitleFontModal`; `PlayerScreenRuntimeUi.kt`: font events |
| PLAY-04K05 | Same | Bold Off/On, default Off. | `PlayerScreenRuntimeUi.kt`: `subtitleBoldToggle` |
| PLAY-04K06 | Different | Choose swatch; preserve existing text alpha. Default white. | `PlayerScreenRuntimeUi.kt`: `subtitleTextColor` |
| PLAY-04K07 | Different | Text opacity −/+5 percentage points, 0–100%, default 100%. | `controls.js`: opacity events; `PlayerScreenRuntimeUi.kt`: `subtitleTextOpacity` |
| PLAY-04K08 | Missing | No separate HDR text palette in this WebView. | `controls.html`: style rail |
| PLAY-04K09 | Missing | No HDR text opacity control. | `controls.html`: style rail |
| PLAY-04K10 | Missing | No HDR brightness control. | `controls.html`: style rail |
| PLAY-04K11 | Different | Background swatch keeps existing alpha, including zero. Default transparent. | `PlayerScreenRuntimeUi.kt`: `subtitleBackgroundColor`; `SubtitleAudioModels.kt` |
| PLAY-04K12 | Different | Background opacity −/+5 points, default 0%. | `controls.js`: background opacity events; `PlayerScreenRuntimeUi.kt`: `subtitleBackgroundOpacity` |
| PLAY-04K13 | Missing | No Corner Roundness action in the style rail. | `controls.html`: style rail |
| PLAY-04K14 | Same | Outline Off/On, default On. | `PlayerScreenRuntimeUi.kt`: `subtitleOutlineToggle`; `SubtitleAudioModels.kt` |
| PLAY-04K15 | Different | Select outline swatch, separately from Outline toggle. Width has its own −/+1 buttons, 1–5, default 2. | `PlayerScreenRuntimeUi.kt`: `subtitleOutlineColor`, `subtitleOutlineWidthDelta` |
| PLAY-04K16 | Same | Shadow Off/On, default Off. | `PlayerScreenRuntimeUi.kt`: `subtitleShadowToggle` |
| PLAY-04K17 | Different | −/+5 opacity points, clamp 0–100%; default 75%. | `controls.js`: shadow opacity handler; `PlayerScreenRuntimeUi.kt`: `subtitleShadowOpacityDelta` |
| PLAY-04K18 | Same | −/+1 shadow size, clamp 1–8; default 2. | `PlayerScreenRuntimeUi.kt`: `subtitleShadowSizeDelta` |
| PLAY-04K19 | Different | Bottom offset −/+5, clamp 0–200, default 20; not the TV bottom percentage. | `PlayerScreenRuntimeUi.kt`: `subtitleBottomOffsetDelta`; `SubtitleAudioModels.kt` |
| PLAY-04K20 | Different | “Reset appearance” resets active profile’s plain/ASS appearance, not manual delay. | `controls.html`: `subtitleStyleReset`; `PlayerScreenRuntimeUi.kt`: `updateActiveSubtitleStyle` |

### PLAY-04L Subtitles Delay

**Screenshot.** `desktop-player-subtitle-delay.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-04L01 | Different | Inline signed delay, separate − and + buttons. G/H change by 100 ms when keyboard is not editing text. | `controls.js`: keydown and delay events |
| PLAY-04F | Same | Reset sets 0 ms. | `PlayerScreenRuntimeUi.kt`: `subtitleDelayReset` |
| PLAY-04G | Different | No Sync Line popup; Capture and cue choices below Style. | `controls.html`: `autoSyncCapture`, `autoSyncCueList` |

### PLAY-04M Sync Line

**Screenshot.** `desktop-player-subtitle-cues.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-04H | Different | “Capture” records current play position. “Reload” forces cue re-read. Both disabled without selected add-on subtitle. | `controls.js`: auto-sync rendering/events; `PlayerScreenRuntimeUi.kt`: `subtitleAutoSyncCapture`, `subtitleAutoSyncReload` |
| PLAY-04I | Same | Click/focus a cue row to align that cue against the captured position. Loading, empty, no selected track and load failure are separate status lines. | `controls.js`: `autoSyncCueList`; `PlayerScreenRuntimeUi.kt`: `subtitleAutoSyncCue` |

### PLAY-04N Subtitle sync

**Screenshot.** `desktop-player-subtitle-sync.jpg` (inline style state)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-04N01 | Different | Escape dismisses whole subtitle modal; sync is not an independent WebView overlay. | `controls.js`: modal keydown |
| PLAY-04N02 | Missing | No Sync to audio button in this WebView. | `controls.html`: `autoSyncLabel` block |
| PLAY-04N03 | Missing | No return-to-embedded action in this WebView. | `controls.html`: `autoSyncLabel` block |
| PLAY-04N04 | Missing | No per-track disable action in this WebView. | `controls.html`: `autoSyncLabel` block |
| PLAY-04N05 | Missing | No per-track enable action in this WebView. | `controls.html`: `autoSyncLabel` block |

### PLAY-04P Compact Subtitle Style

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-04P01 | Different | ASS customization uses PLAY-04K02. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |
| PLAY-04P02 | Different | Font size uses PLAY-04K03. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |
| PLAY-04P03 | Different | Bold uses PLAY-04K05. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |
| PLAY-04P04 | Different | Text color and opacity use PLAY-04K06–07. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |
| PLAY-04P05 | Different | No separate HDR brightness action in the WebView. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |
| PLAY-04P06 | Different | Outline and its swatches use PLAY-04K14–15. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |
| PLAY-04P07 | Different | Bottom offset uses PLAY-04K19. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |
| PLAY-04P08 | Different | Reset appearance uses PLAY-04K20. | `controls.html`: `subtitleModal`; `SubtitleStylePanel.kt`: `SubtitleStylePanel` |

### PLAY-05 Chapters, episodes, sources, skip and post-play

**Screenshot.** `desktop-player-chapters.jpg` · `desktop-player-episodes.jpg` · `desktop-player-episode-streams.jpg` · [`desktop-player-sources.jpg`](images/desktop-player-sources.jpg) · `desktop-player-skip.jpg` · `desktop-player-next.jpg` · `desktop-player-recommendation.jpg`

![Desktop: player sources](images/desktop-player-sources.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-05A | Same | Click chapter title/time, seek; Close or Escape dismisses. | `controls.html`: `chaptersModal`; `controls.js`: chapter render/events |
| PLAY-05B | Same | Season chips filter episodes. | `controls.html`: `episodeSeasonList`; `controls.js`: episodes rendering |
| PLAY-05C | Same | Select episode from right panel; nested stream list stays under episodes context. | `controls.js`: episodes rendering |
| PLAY-05D | Same | Select alternate episode stream; if P2P consent required, show its separate modal. | `controls.html`: episode Streams and consent modals; `PlayerScreenRuntimeUi.kt`: episode events |
| PLAY-05E | Same | Reload fresh provider results: separate buttons in current Sources and nested episode Streams. | `controls.html`: `sourceReloadButton`, `episodeReloadButton` |
| PLAY-05F | Same | Filter provider chips; Left/Right wraps focused chip group. | `controls.js`: modal filter keys |
| PLAY-05G | Same | Click source to switch active stream. | `controls.js`: source render/event |
| PLAY-05H | Same | Timed skip prompt and progress; click or Enter when app has root focus. | `controls.html`: `skipPrompt`; `controls.js`: keydown |
| PLAY-05I | Same | Next card starts prepared episode; dismiss without starting. | `controls.html`: `nextEpisodeCard`; `PlayerScreenRuntimeUi.kt`: next card controls |
| PLAY-05J | Same | Movie recommendation opens title detail; companion dismiss action closes recommendation. | `controls.html`: `movieRecommendationDetails`, `movieRecommendationDismiss` |

### PLAY-06 Live bar

**Screenshot.** [`desktop-player-live.jpg`](images/desktop-player-live.jpg) · [`desktop-player-live-guide.jpg`](images/desktop-player-live-guide.jpg) · `desktop-player-live-numbers.jpg`

![Desktop: player live](images/desktop-player-live.jpg)

![Desktop: player live guide](images/desktop-player-live-guide.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-06A | Different | Modern live state can expose live controls over the HTML player. A non-timeshift live stream does not use Left/Right as video seek. | `live-tv.js`; `live-tv-keys.js`: `liveChannelKeyAction` |
| PLAY-06B | Different | Modern live Guide overlay is mouse/keyboard navigable over video. Close button and Escape dismiss; narrow widths can overflow actions into More. | `live-tv.js`: `drawPanel`; `live-tv.css`; `NativeLiveTvOverlay.desktop.kt` |
| PLAY-06C | Same | Channels overlay tunes a selected station; Keep overlay open preference controls dismissal after tune. | `live-tv.js`; `NativeLiveTvOverlay.desktop.kt`: `tune` |
| PLAY-06D | Same | Backups lists alternate feeds, not channel-zap history. | `live-tv.js`: `drawPanel`; `NativeLiveTvOverlay.desktop.kt` |
| PLAY-06E | Different | Modern desktop channel list uses Android-like overlay content but HTML input and panels; do not infer TV hardware shortcuts. | `live-tv.js`: overlay renderer |
| PLAY-06F | Different | More receives actions not fitting the player bar, dedupes them against native actions, then adds overlay style and WebView control actions. | `live-tv.js`: `drawPanel` |
| PLAY-06G | Different | Digits max 5, Enter or 1300 ms idle commits; Escape clears before other Escape actions. Backspace tunes previous station when history exists. No repeat digits; blocked during editing/other modal, with modifier keys or composition. | `live-tv-keys.js`: `createLiveChannelNumberEntry`; `controls.js`: keyboard dispatcher |
| PLAY-06H | Different | PageUp/PageDown zap ±1 even with timeshift. In live without timeshift, Up/Down zap and Left/Right are consumed; seek keys work in seekable video. Batch non-repeat zaps for 200 ms. Up and PageUp go to the previous channel in the list, the reverse of TV. Since `1.1.1-beta.7.desktop.1` the list is the group the channel was opened from, or All channels, in guide order with wrap; tuning from the player's channel panel moves to that group. A channel opened elsewhere uses its own group. Never step through Recently watched: it reorders on every change, so the keys only swap the last two channels. | `live-tv-keys.js`: `liveChannelKeyAction`, `createLiveChannelKeyDebounce`; `SteppingChannels.kt`: `steppingChannels` |

### PLAY-07 Live More, tracks, sync and timers

**Screenshot.** [`desktop-player-live-more.jpg`](images/desktop-player-live-more.jpg) · `desktop-player-live-record-until.jpg` · `desktop-player-live-sleep.jpg` · `desktop-player-live-sync.jpg` · `desktop-player-live-backups.jpg`

![Desktop: player live more](images/desktop-player-live-more.jpg)

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-07A | Same | Record starts only for eligible current feed; take its active URL/headers, guide title and stop time or one-hour fallback. | `NativeLiveTvOverlay.desktop.kt`: `record` |
| PLAY-07B | Same | Plain Record toggles active capture off; duration command instead extends. | `NativeLiveTvOverlay.desktop.kt`: `record` |
| PLAY-07C | Different | Audio opens standard track rail. | `live-tv.js`: `runAction`; `controls.js`: audio modal |
| PLAY-07D | Different | Subtitles opens standard rails. | `live-tv.js`: `runAction`; `controls.js`: subtitle modal |
| PLAY-07E | Same | Favourite toggles for current eligible channel. | `NativeLiveTvOverlay.desktop.kt`: Favorite |
| PLAY-07F | Same | Starts current programme when replay/time-shift supports start and channel passes current access checks. | `NativeLiveTvOverlay.desktop.kt`: StartOver |
| PLAY-07G | Same | Dispatches Multiview if provided. | `NativeLiveTvOverlay.desktop.kt`: Multiview |
| PLAY-07H | Different | Until the show ends, 15, 30, 60, 120 minutes. No 90/180-minute choices. Until end uses future guide end or a 60-minute fallback. | `live-tv.js`: `drawPanel`; `NativeLiveTvOverlay.desktop.kt`: RecordUntil, `record` |
| PLAY-07I | Different | Off, 15, 30, 60, 120 minutes; More shows On when running. No 45 or 90. | `live-tv.js`: `drawPanel`; `NativeLiveTvOverlay.desktop.kt`: Sleep |
| PLAY-07J | Same | Prior channel action and Backspace; native checks active list membership and PIN. | `NativeLiveTvOverlay.desktop.kt`: PreviousChannel |
| PLAY-07K | Different | Audio delay submenu only for controller reporting support. | `NativeLiveTvOverlay.desktop.kt`: Sync |
| PLAY-07L | Different | Stream info comes from WebView built-in action rather than TV's stream information sheet. | `controls.html`: `streamInfoModal`; `live-tv.js`: `api.menu()` |
| PLAY-07M | Same | Reload live URL without changing channel. | `NativeLiveTvOverlay.desktop.kt`: Reload |
| PLAY-07N | Same | Toggle hidden state of admitted current channel. | `NativeLiveTvOverlay.desktop.kt`: Hide |
| PLAY-07O | Different | WebView options action opens channel-specific submenu and sends tokenized edit/reorder actions back to native host. | `live-tv.js`: `optionContent`; `NativeLiveTvOverlay.desktop.kt`: Options |
| PLAY-07P | Different | Modern live More is for live; replay uses seek/transport behavior, not a copied TV More list. | `live-tv.js`: `drawPanel`; `controls.html`: standard bar |
| PLAY-07Q | Different | Standard playback action path handles video rather than the native live Reload verb. | `controls.js`; `PlayerScreenRuntimeUi.kt` |
| PLAY-07R | Same | None in subtitle rails. | `controls.js`: subtitle rail |
| PLAY-07S | Same | Click selected caption row, or use keyboard focus and Enter. | `controls.js`: subtitle rail |
| PLAY-07T | Different | Earlier subtracts 50 ms. | `NativeLiveTvOverlay.desktop.kt`: Sync |
| PLAY-07U | Different | Later adds 50 ms. | `NativeLiveTvOverlay.desktop.kt`: Sync |
| PLAY-07V | Same | Reset sets 0 ms. | `NativeLiveTvOverlay.desktop.kt`: Sync |
| PLAY-07W | Same | Select another feed; no source/playlist change is implied by viewing it. | `live-tv.js`: backups rendering |
| PLAY-07X | Different | Mouse and keyboard operate channel-list rows, no TV D-pad-only shortcut. | `live-tv.js`: list and key handlers |

More native action order: Previous channel → Record/active stop → Audio → Subtitles → Favourite → Start over → Multiview → Record until → Sleep → Audio sync → Reload → Hide → Channel options. Then remaining unrepresented overflow actions, style switch Panel/Fade and WebView actions. When a panel is open Escape closes; Tab/Shift+Tab cycle controls, Space activates, arrow navigation stays within available rows. The bridge revalidates profile generation, source and access before applying stale UI actions.

### PLAY-08 Watch Party, opening, errors and PiP

**Screenshot.** `desktop-player-party-start.jpg` · `desktop-player-party-active.jpg` · `desktop-player-error.jpg` · `desktop-player-pip.jpg`

| ID | Same, different or missing | How Desktop does it | Code |
|---|---|---|---|
| PLAY-08A | Same | Start from party button and party start content, only when offered by supplied state. | `party.js`: `buildPartyStart` |
| PLAY-08B | Different | Switch target prompts confirmation. | `party.js`: `buildPartyContent`, `showPartyConfirm` |
| PLAY-08C | Same | Watch with party opens party’s current title and closes panel. | `party.js`: `buildPartyContent` |
| PLAY-08D | Same | Catch up is shown in behind state and closes panel on action. | `party.js`: `buildPartyContent` |
| PLAY-08E | Same | Leave closes panel and sends leave. | `party.js`: `closeAndSendParty` |
| PLAY-08F | Different | End is host-only and confirmed before sending. | `party.js`: `showPartyConfirm` |
| PLAY-08G | Different | Host removes member via confirmation. | `party.js`: `confirmPartyRemoval` |
| PLAY-08H | Same | Limit controls to host; update accessible switch immediately and reconcile after 1500 ms. Guest sees restriction note. | `party.js`: `buildPartySwitch`, `buildPartyHostSettings` |
| PLAY-08I | Same | Host sharing switch; optional explanatory note. | `party.js`: `buildPartyHostSettings` |
| PLAY-08J | Same | Close dismisses sheet without leaving party. | `controls.html`: `partyCloseButton`; `party.js`: close |

Opening has Fullscreen and Close even before normal chrome. Playback error has title, native detail and Go back. Parental Guide is separate from error; playback stats is nonmodal. PiP uses header action/P, and Escape exits PiP before fullscreen or Back. Opening, buffering, pause metadata and playback error must not share one generic state.

## Desktop only

### D-PLAY-01 Window, volume and keyboard controls

**What it’s for.** Operate playback with desktop window, mouse and keyboard.
**Opens from.** Hover/move pointer or Tab in WebView. Escape resolves innermost consumer before closing playback.
**Screenshot.** `desktop-player-window-controls.jpg`
**Layout.** Window actions at right of top bar; volume and time at right of bottom bar. Hover and focus reveal available affordances.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-PLAY-01A | Video settings | Header icon | Open native video controls | Standard chrome |
| D-PLAY-01B | Lock player controls | Lock state | Lock controls; unlock via lock badge | PiP/control lock applicable |
| D-PLAY-01C | Fullscreen | Enter/exit icon | Toggle fullscreen; F11, Control+Command+F or plain F | Player |
| D-PLAY-01D | Close player | X | Back to caller | Opening or standard chrome |
| D-PLAY-01E | Mute | Speaker icon | Toggle mute and restore prior volume; M | Footer |
| D-PLAY-01F | Volume | Range 0–200 (initial 100) | Drag/change level; Up/Down unless live consumes arrows | Footer |
| D-PLAY-01G | Time | Elapsed / total or remaining toggle | Switch display mode | Footer |
| D-PLAY-01H | Opacity | Player toast when changed | O toggles 50%/prior above 50%; I reduces by 10 points | Keyboard player focus |
| D-PLAY-01I | Seek | Seek position | J/Left backwards, L/Right forwards; Shift is fine seek | Seekable media |
| D-PLAY-01J | Play / held boost | Playback state | Space tap toggles play, hold ≥220 ms boosts speed when eligible; K toggles without boost | Player keyboard focus |

**States.** Toast remains 1400 ms. Modal transition 240 ms, or 1 ms with reduced motion. PiP lock hides normal controls until unlocked.
**Keyboard.** Modern live panel consumes modal navigation first; live digits then get Escape/Enter; party confirmation precedes generic escape. Generic Escape closes modal, then exits PiP, then fullscreen, otherwise Back. Input fields and composition block conflicting shortcuts. Tab reveals chrome.
**Rules.** Fullscreen is window state, not resize mode. Volume is not subtitle/audio timing. Right-click is not a substitute for menu actions.
**Settings that change it.** Playback window state, keyboard focus, PiP, selected engine capabilities and reduced-motion preference.
**Code.** `player-ui/controls.js`: document keydown, volume, fullscreen, modal lifecycle; `live-tv-keys.js`; `controls.css`.

### D-PLAY-02 Submit timestamps

**What it’s for.** Supply segment positions without leaving video.
**Opens from.** Header Submit intro when offered by player state. Close, Cancel or Escape dismisses.
**Screenshot.** `desktop-player-submit-timestamps.jpg`
**Layout.** Modal with segment tabs, two editable time values with Capture buttons and footer actions.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-PLAY-02A | Intro | Initially selected type | Set intro segment | Modal |
| D-PLAY-02B | Recap | Type | Set recap segment | Modal |
| D-PLAY-02C | Outro | Type | Set outro segment | Modal |
| D-PLAY-02D | Start | Time entry | Edit start position | Modal |
| D-PLAY-02E | Capture (start) | Button | Fill start from player position | Modal |
| D-PLAY-02F | End | Time entry | Edit end position | Modal |
| D-PLAY-02G | Capture (end) | Button | Fill end from player position | Modal |
| D-PLAY-02H | Close | Header button | Dismiss | Modal |
| D-PLAY-02I | Cancel | Footer button | Dismiss | Modal |
| D-PLAY-02J | Submit | Primary footer button | Send segment and timestamps | Valid form |

**States.** End must be after start; show submission result distinct from playback error.
**Keyboard.** Tab/arrows navigate buttons; text inputs retain editing keys. Escape cancels modal.
**Rules.** Capture uses playback position, not wall time; submitting doesn't force an immediate skip.
**Settings that change it.** Segment service availability and current episode/media context.
**Code.** `controls.html`: `submitIntroModal`; `controls.js`: segment/capture/submit events; `PlayerScreenRuntimeUi.kt`: controls dispatch.

### D-PLAY-03 Party Chat

**What it’s for.** Read and send Watch Party messages.
**Opens from.** Watch Party → Chat while active and not in PiP. Party tab goes back to participant settings.
**Screenshot.** `desktop-player-party-chat.jpg`
**Layout.** Party/Chat tabs, scrolling messages, unread jump affordance and composer at bottom.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-PLAY-03A | Party | Tab | Switch to member/session view | Active party |
| D-PLAY-03B | Chat | Tab and unread badge | Open chat | Active party |
| D-PLAY-03C | New messages | Jump button | Scroll to newest | New messages below viewport |
| D-PLAY-03D | Composer | Input up to 500 characters | Compose message | Chat visible |
| D-PLAY-03E | Send | Arrow, disabled before valid text | Send message | Chat visible |

**States.** Unread counts only for active party. Joining/replacing a party resets chat list identity; incoming messages do not pull a viewer away from older text unless already near bottom.
**Keyboard.** Tab to composer/Send; typing retains text focus; Escape returns or closes panel according to current modal state.
**Rules.** Bottom threshold 24 px, scroll settle 300 ms, invite copy notice 1800 ms, party message notice 2500 ms.
**Settings that change it.** Active party and visibility; entering PiP hides chat.
**Code.** `controls.html`: `partyModal`; `party.js`: `syncPartyChatRows`, `syncPartyChatVisible`, `sendPartyChatMessage`.

### D-PLAY-04 P2P consent before switching

**What it’s for.** Opt in before changing to a selected P2P stream.
**Opens from.** Eligible current or episode source when P2P needs enablement. Close/Cancel leave previous playback selected.
**Screenshot.** `desktop-player-p2p-consent.jpg`
**Layout.** Modal heading, consent message, Cancel and Enable P2P.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-PLAY-04A | Cancel (header) | Dismiss | Clear pending source | Modal |
| D-PLAY-04B | Cancel (footer) | Same action | Clear pending source | Modal |
| D-PLAY-04C | Enable P2P | Primary action | Enable and apply pending stream switch | Modal |

**States.** Prompt exists only with pending source consent; not a playback error.
**Keyboard.** Escape cancels, Tab reaches two footer choices and header dismiss.
**Rules.** Selection alone does not authorize changing the P2P setting.
**Settings that change it.** P2P streaming enabled and selected source type.
**Code.** `controls.html`: `p2pConsentModal`; `PlayerScreenRuntimeUi.kt`: `enableP2pForPlayerControls`, `cancelP2pForPlayerControls`.

### D-PLAY-05 Standard and opening WebView button order

Revision note: at pinned `3f7e7117d`, opening artwork/logo/title come from the player item. Newer `81c33439d` uses the newly selected channel name/logo while a channel switch is opening. No button order or shortcut changes in that commit.

**Screenshot.** `desktop-player-webview-controls.jpg`. This inventory follows `controls.html` order within each surface, including gated buttons. **Tooltip** means the WebView sets a `title` or draws a tooltip; an accessible name alone is not a tooltip. “Same” means the tooltip mirrors the label in that row. “—” means no separate global shortcut here, not that a focused button can't be activated. The `<input>` seek and volume sliders and clickable elapsed/remaining time label are not buttons (PLAY-01A and D-PLAY-01). Click activates; right-click isn't a second action. Focused-button keys apply when the root shortcut/modal does not intercept them. Dynamic lists (speed, audio, subtitle tracks and swatches, font options, provider filters, chapters, episode/stream results and Party actions) are rendered separately; see their named sections.

#### Opening and standard chrome

| ID | Element | Label or accessible name | Tooltip | Dedicated key | Action and gate |
|---|---|---|---|---|---|
| D-PLAY-05-01 | `pipLockBadge` | **Unlock player controls** | same | — | Unlock controls from the badge when playback controls are locked. |
| D-PLAY-05-02 | `openingFullscreenButton` | **Enter fullscreen / Exit fullscreen** | none | F / F11 / Control+Command+F | Toggle fullscreen when on the opening surface. |
| D-PLAY-05-03 | `openingBackButton` | **Close player** | none | Escape chain | Close from opening surface. |
| D-PLAY-05-04 | `submitIntroButton` | **Submit Intro** | none | — | Open timestamps only when `showSubmitIntro`. |
| D-PLAY-05-05 | `partyButton` | **Watch party** | same | — | Open Party when it reports `available`; highlight if active. |
| D-PLAY-05-06 | `videoSettingsButton` | **Video settings** | none | — | Open native settings when `showVideoSettings`. |
| D-PLAY-05-07 | `pipLockButton` | **Lock player controls / Unlock player controls** | same | — | Toggle lock; label follows lock state. |
| D-PLAY-05-08 | `externalPlayerButton` | **Open in external player** | same | — | Hand off stream when `showExternalPlayer`. |
| D-PLAY-05-09 | `pipButton` | **Picture in picture** | same | P | Toggle PiP when shown; hidden if native PiP label is blank. |
| D-PLAY-05-10 | `fullscreenButton` | **Enter fullscreen / Exit fullscreen** | none | F / F11 / Control+Command+F | Toggle fullscreen; label follows state. |
| D-PLAY-05-11 | `backButton` | **Close player** | none | Escape chain | Close player; Escape first resolves modal, PiP, and fullscreen. |
| D-PLAY-05-12 | `partyPill` | **(Current party status)** | none | Not tab-focusable | Open Party from the active floating status pill. |
| D-PLAY-05-13 | `playbackErrorAction` | **Go back** | none | Escape chain | Go back from playback-error card. |
| D-PLAY-05-14 | `skipPrompt` | **Skip (dynamic segment label)** | none | Enter while visible | Activate current marker/segment skip. |
| D-PLAY-05-15 | `nextEpisodeCard` | **(Next episode title and status)** | none | Shift+N for next playback | Play suggested episode when the auto-next card is visible. |
| D-PLAY-05-16 | `movieRecommendationDetails` | **View details** | none | — | Open recommended movie’s title page when recommendation card is visible. |
| D-PLAY-05-17 | `movieRecommendationDismiss` | **Close player (accessible name only)** | none | — | Dismiss recommendation, not the player. |
| D-PLAY-05-18 | `toggle` | **Play / Pause** | none | Space / K | Toggle playback; label tracks playing state. |
| D-PLAY-05-19 | `nextEpisodeButton` | **Next episode** | same | Shift+N | Play next episode; shown only when `nextEpisodePlayable`. |
| D-PLAY-05-20 | `resize` | **Fit (current resize label)** | same | — | Cycle picture resize mode. |
| D-PLAY-05-21 | `speed` | **1x (current speed label)** | same | Backquote | Open speed rail; Shift+Comma/Period step; Slash resets. |
| D-PLAY-05-22 | `subtitles` | **Subs** | same | S | Open or close subtitle rails; V toggles visibility separately. |
| D-PLAY-05-23 | `audio` | **Audio** | same | A | Open or close audio tracks; B cycles separately. |
| D-PLAY-05-24 | `sourcesButton` | **Sources** | same | Q | Open Sources when `showSources`. |
| D-PLAY-05-25 | `episodesButton` | **Episodes** | same | E | Open Episodes when `showEpisodes`. |
| D-PLAY-05-26 | `chaptersButton` | **Chapters** | same | — | Open Chapters when at least one chapter exists. |
| D-PLAY-05-27 | `streamInfoButton` | **Stream info** | same | — | Open Stream info; Shift+I toggles stats, not this panel. |
| D-PLAY-05-28 | `volumeButton` | **Mute / Unmute** | same | M | Mute, or restore previous nonzero volume. |
#### Subtitle settings rail

| ID | Element | Label or accessible name | Tooltip | Dedicated key | Action and gate |
|---|---|---|---|---|---|
| D-PLAY-05-29 | `subtitleDelayMinus` | **-** | none | G | Move subtitle delay earlier by 100 ms. |
| D-PLAY-05-30 | `subtitleDelayPlus` | **+** | none | H | Move subtitle delay later by 100 ms. |
| D-PLAY-05-31 | `subtitleDelayReset` | **Reset** | none | — | Clear manual delay. |
| D-PLAY-05-32 | `customSubtitleStyleToggle` | **Off / On** | none | — | Enable or disable appearance overrides for selected ASS/SSA track when supported. |
| D-PLAY-05-33 | `subtitleFontRow` | **Default (or selected font name)** | none | — | Open font chooser. |
| D-PLAY-05-34 | `fontSizeMinus` | **-** | none | — | Decrease font size by 2 sp. |
| D-PLAY-05-35 | `fontSizePlus` | **+** | none | — | Increase font size by 2 sp. |
| D-PLAY-05-36 | `boldToggle` | **Off / On** | none | — | Toggle Bold. |
| D-PLAY-05-37 | `textOpacityMinus` | **-** | none | — | Decrease text opacity by 5 points. |
| D-PLAY-05-38 | `textOpacityPlus` | **+** | none | — | Increase text opacity by 5 points. |
| D-PLAY-05-39 | `backgroundOpacityMinus` | **-** | none | — | Decrease background opacity by 5 points. |
| D-PLAY-05-40 | `backgroundOpacityPlus` | **+** | none | — | Increase background opacity by 5 points. |
| D-PLAY-05-41 | `outlineToggle` | **Off / On** | none | — | Toggle Outline. |
| D-PLAY-05-42 | `outlineWidthMinus` | **-** | none | — | Decrease outline width by 1. |
| D-PLAY-05-43 | `outlineWidthPlus` | **+** | none | — | Increase outline width by 1. |
| D-PLAY-05-44 | `shadowToggle` | **Off / On** | none | — | Toggle Shadow. |
| D-PLAY-05-45 | `shadowOpacityMinus` | **-** | none | — | Decrease shadow opacity by 5 points. |
| D-PLAY-05-46 | `shadowOpacityPlus` | **+** | none | — | Increase shadow opacity by 5 points. |
| D-PLAY-05-47 | `shadowSizeMinus` | **-** | none | — | Decrease shadow size by 1. |
| D-PLAY-05-48 | `shadowSizePlus` | **+** | none | — | Increase shadow size by 1. |
| D-PLAY-05-49 | `bottomOffsetMinus` | **-** | none | — | Decrease bottom offset by 5. |
| D-PLAY-05-50 | `bottomOffsetPlus` | **+** | none | — | Increase bottom offset by 5. |
| D-PLAY-05-51 | `autoSyncReload` | **Reload** | none | — | Reload lines from selected add-on track. |
| D-PLAY-05-52 | `autoSyncCapture` | **Capture** | none | — | Capture current playback position for line alignment. |
| D-PLAY-05-53 | `subtitleStyleReset` | **Reset appearance** | none | — | Reset current appearance profile only. |
#### Sources, Stream info, Font, Chapters and Episodes

| ID | Element | Label or accessible name | Tooltip | Dedicated key | Action and gate |
|---|---|---|---|---|---|
| D-PLAY-05-54 | `sourceReloadButton` | **Reload** | none | — | Refresh the source list. |
| D-PLAY-05-55 | `sourceCloseButton` | **Close** | none | Escape | Close Sources. |
| D-PLAY-05-56 | `playbackStatsToggle` | **Show playback stats / Hide playback stats** | none | Shift+I | Toggle the statistics overlay from Stream info. |
| D-PLAY-05-57 | `subtitleFontImport` | **Import font** | none | — | Open native subtitle-font picker. |
| D-PLAY-05-58 | `subtitleFontDone` | **Done** | none | Escape | Return from font picker. |
| D-PLAY-05-59 | `chaptersCloseButton` | **Close** | none | Escape | Close Chapters. |
| D-PLAY-05-60 | `episodesCloseButton` | **Close** | none | Escape | Close the Episodes list. |
| D-PLAY-05-61 | `episodeStreamsCloseButton` | **Close** | none | Escape | Close the nested Streams view. |
| D-PLAY-05-62 | `episodeBackButton` | **Back** | none | Left from eligible Streams context | Return from Streams to Episodes. |
| D-PLAY-05-63 | `episodeReloadButton` | **Reload** | none | — | Refresh streams for selected episode. |
#### Submit timestamps, Watch Party and P2P consent

| ID | Element | Label or accessible name | Tooltip | Dedicated key | Action and gate |
|---|---|---|---|---|---|
| D-PLAY-05-64 | `submitIntroCloseButton` | **Close** | none | Escape | Dismiss timestamp dialog. |
| D-PLAY-05-65 | `segmentIntroButton` | **Intro** | none | — | Select Intro segment type; initial choice. |
| D-PLAY-05-66 | `segmentRecapButton` | **Recap** | none | — | Select Recap segment type. |
| D-PLAY-05-67 | `segmentOutroButton` | **Outro** | none | — | Select Outro segment type. |
| D-PLAY-05-68 | `captureStartButton` | **Capture** | none | — | Capture start at current position. |
| D-PLAY-05-69 | `captureEndButton` | **Capture** | none | — | Capture end at current position. |
| D-PLAY-05-70 | `submitIntroCancelButton` | **Cancel** | none | Escape | Dismiss without submitting. |
| D-PLAY-05-71 | `submitIntroSubmitButton` | **Submit / Submitting…** | none | — | Submit segment; disabled while submitting. |
| D-PLAY-05-72 | `partyCloseButton` | **Close** | none | Escape | Dismiss Party panel. |
| D-PLAY-05-73 | `partyTabParty` | **Party** | none | — | Switch to Party tab. |
| D-PLAY-05-74 | `partyTabChat` | **Chat** | none | — | Switch to Chat and show its optional unread badge. |
| D-PLAY-05-75 | `partyChatNew` | **New messages** | none | — | Scroll to latest message when unseen messages are below. |
| D-PLAY-05-76 | `partyChatSend` | **Send** | same | Enter from composer | Send trimmed text if nonblank. |
| D-PLAY-05-77 | `partyConfirmCancel` | **Cancel** | none | Escape | Dismiss confirmation only. |
| D-PLAY-05-78 | `partyConfirmAccept` | **(Confirmation-specific action)** | none | — | Confirm current Party action. |
| D-PLAY-05-79 | `p2pConsentCloseButton` | **Cancel** | none | Escape | Dismiss consent from header. |
| D-PLAY-05-80 | `p2pConsentCancelButton` | **Cancel** | none | Escape | Dismiss consent from footer. |
| D-PLAY-05-81 | `p2pConsentEnableButton` | **Enable P2P** | none | — | Enable P2P and continue the pending eligible operation. |

**Code.** `player-ui/controls.html`; `controls.js`: state application, modal rendering and keyboard dispatch; `party.js`: `renderPartyChrome`, Chat renderer; `PlayerScreenRuntimeUi.kt`: native string/state payload.

### D-PLAY-06 Modern live WebView ordered controls

**Screenshot.** `desktop-player-live-webview-controls.jpg`. Bar below timeline, volume at right; width fitting moves trailing actions (except More) into More while retaining their order. Labels below are icon tooltips and accessible names. Click activates; right-click has no alternate verb. Left/Right in bar move button focus; Up/Down are left to live zap handling. In a panel, arrows move focus (Up/Down within virtual channel list), Tab/Shift+Tab wrap, Space activates focused button, Escape closes. Text fields keep their usual editing keys. Source: `player-ui/live-tv.js` `order`, `button`, `fitActions`, `runAction`, `key` and `NativeLiveTvOverlay.desktop.kt` `actions`, `labels`.

| ID | WebView action | Tooltip / label | Condition and click action |
|---|---|---|---|
| D-PLAY-06-01 | `channels` | **Channels** | Categories exist; open Channels panel. |
| D-PLAY-06-02 | `favorite` | **Add to favorites / Remove from favorites** | Current channel exists; add/remove favorite. |
| D-PLAY-06-03 | `audio` | **Audio** | Audio tracks exist; open track rail. A toggles it. |
| D-PLAY-06-04 | `guide` | **Guide** | Categories exist; open Guide panel. |
| D-PLAY-06-05 | `seekBack` | **Back 30 seconds** | Seekable live timeshift or replay; seek backward via existing player step. |
| D-PLAY-06-06 | `play` | **Play / Pause** | Always; toggle playback (Space/K when root owns input). |
| D-PLAY-06-07 | `seekForward` | **Forward 30 seconds** | Seekable live timeshift or replay; seek forward via existing player step. |
| D-PLAY-06-08 | `goLive` | **Go live** | Current channel and playing catch-up or Go Live callback exists; return to live edge. |
| D-PLAY-06-09 | `startOver` | **Watch from the beginning** | `canStart`; restart selected live programme. |
| D-PLAY-06-10 | `backups` | **Backups** | At least one backup feed; open backup list. |
| D-PLAY-06-11 | `remind` | **Remind me / Reminder cancelled** | Upcoming listing and current channel; toggle reminder. Existing reminder uses the unusual literal indicated here. |
| D-PLAY-06-12 | `record` | **Record now / Stop recording** | Current and an active capture or eligible to record; toggle capture. |
| D-PLAY-06-13 | `subtitles` | **Subtitles** | Built-in or add-on tracks exist; open subtitle rail (S). |
| D-PLAY-06-14 | `multiview` | **Multiview** | Current and callback available; invoke Multiview. |
| D-PLAY-06-15 | `recent` | **Recently Watched Channels** | Recent list is nonempty; open it. |
| D-PLAY-06-16 | `more` | **More controls** | Always; open More panel. |

### D-PLAY-07 Modern live WebView More menu and submenus

**Screenshot.** `desktop-player-live-webview-more.jpg`. Menu rows display text, not hover-only tooltips. Each standard entry appears when present in the native `actions` set; then overflow appends not-yet-listed bar controls, then bar style, then exposed native/player header commands. Sync/duration entries open a submenu; ordinary actions close More before dispatch. Sleep appends ` · On` when active. Click/keyboard are as D-PLAY-06. Source: `live-tv.js` `drawPanel`; `NativeLiveTvOverlay.desktop.kt` `actions` and command handler.

| ID | WebView action | Label | Condition and click action |
|---|---|---|---|
| D-PLAY-07-01 | `previousChannel` | **Previous channel** | Previous eligible channel exists; return to it (Backspace at player root). |
| D-PLAY-07-02 | `record` | **Record now / Stop recording** | Current and an active capture or eligible to record; toggle capture. |
| D-PLAY-07-03 | `audio` | **Audio** | Audio tracks exist; open track rail. A toggles it. |
| D-PLAY-07-04 | `subtitles` | **Subtitles** | Built-in or add-on tracks exist; open subtitle rail (S). |
| D-PLAY-07-05 | `favorite` | **Add to favorites / Remove from favorites** | Current channel exists; add/remove favorite. |
| D-PLAY-07-06 | `startOver` | **Watch from the beginning** | `canStart`; restart selected live programme. |
| D-PLAY-07-07 | `multiview` | **Multiview** | Current and callback available; invoke Multiview. |
| D-PLAY-07-08 | `recordUntil` | **Record until** | Current and active capture or eligible to record; open duration choices below. |
| D-PLAY-07-09 | `sleep` | **Sleep timer** | Current channel; open sleep choices below. |
| D-PLAY-07-10 | `sync` | **Audio Delay** | Controller supports audio delay; open delay choices below. |
| D-PLAY-07-11 | `reload` | **Reload stream** | Current channel; reload stream. |
| D-PLAY-07-12 | `hide` | **Hide channel / Show channel** | Current channel; toggle hidden state. |
| D-PLAY-07-13 | `options` | **Channel options** | `mayShowOptions`; open channel options. |
| D-PLAY-07-14 | `style` | **Playback bar style · Fade / Playback bar style · Panel** | Always; toggle and persist bar style. |
| D-PLAY-07-15 | `sleep:0` | **Off** | Sleep submenu; clear timer. |
| D-PLAY-07-16 | `sleep:15` | **15 min** | Sleep submenu; stop playback in 15 minutes. |
| D-PLAY-07-17 | `sleep:30` | **30 min** | Sleep submenu; stop playback in 30 minutes. |
| D-PLAY-07-18 | `sleep:60` | **60 min** | Sleep submenu; stop playback in 60 minutes. |
| D-PLAY-07-19 | `sleep:120` | **120 min** | Sleep submenu; stop playback in 120 minutes. |
| D-PLAY-07-20 | `recordUntil:0` | **Until the end of the show** | Recording submenu; use programme end, or 60 minutes fallback. |
| D-PLAY-07-21 | `recordUntil:15` | **15 min** | Recording submenu; set capture stop 15 minutes from now. |
| D-PLAY-07-22 | `recordUntil:30` | **30 min** | Recording submenu; set capture stop 30 minutes from now. |
| D-PLAY-07-23 | `recordUntil:60` | **60 min** | Recording submenu; set capture stop 60 minutes from now. |
| D-PLAY-07-24 | `recordUntil:120` | **120 min** | Recording submenu; set capture stop 120 minutes from now. |
| D-PLAY-07-25 | `sync:0` | **50 ms earlier** | Audio Delay submenu; shift −50 ms. |
| D-PLAY-07-26 | `sync:1` | **50 ms later** | Audio Delay submenu; shift +50 ms. |
| D-PLAY-07-27 | `sync:2` | **Reset audio delay** | Audio Delay submenu; reset to 0 ms. |

Timer and sync choices dispatch, return to the parent panel and focus its first button. **Close** is first in each panel header.

## Still to check

- `PLAY-03` — Check which capability-driven native audio sections appear on each Desktop engine and narrow-window keyboard focus.
- `PLAY-04K` — Verify every dynamic swatch/installed-font item and tooltip; check native font dialog on screen.
- `PLAY-05` — Verify exact dynamic rows and empty/busy/error states for Chapters, Episodes, Sources and post-play.
- `PLAY-08` — Verify engine-specific player errors, PiP and Party states on screen.
- `D-PLAY-05` — Verify generated WebView rows independently; static DOM button order is already checked.
- `D-PLAY-06–D-PLAY-07` — Enumerate dynamic live option edit controls, group/row/page actions and generated headers; verify focus at narrow widths.
