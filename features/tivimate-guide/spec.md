# TiviMate-style TV guide

**Status:** on hold since 2026-12-23. It shipped on Samsung/LG in 1.7.1 (Smart TV `livetv-tivimate-grid`, f1ddb06c); all three forks now show Android TV's Modern guide. The branches named here are kept for when it comes back. Smart TV's title mark tests still read these fixtures (Smart TV PR #2, 2fefb5620). Android TV's own `titleMarks` is checked against `title-marks.json` (Android TV PR #3) and agrees with every case since Android TV PR #5, which joins runs of spaces after removing "(NEW)".
**Owner fork:** `tacodong/NuvioPlusIPTV-SmartTV`.
**Sources:**
- `js/ui/screens/livetv/liveTvScreen.js` and `css/livetv.css` on `codex/live-tv-phase1` (8a9123f0): Brian's guide screen (side menu, header card, group column, keys, Back order) around TiviMate's grid.
- `js/ui/screens/livetv/liveTvScreen.js` on `livetv-tivimate-guide` (1d7bce8a): the earlier TiviMate-only screen. Its differences are listed under [Earlier TiviMate-only layout](#earlier-tivimate-only-layout).
- `js/livetv/data/liveTvGuideDisplay.js`: the guide display options.
- `js/livetv/data/titleMarks.js`, `js/livetv/data/xtreamClient.js` `decodeBase64Text`.

Each fork builds its own screen from this spec. The pure parts are in the Kotlin library (`kotlin/…/livetv/`) and pinned by the fixtures here.

## Where it lives in each fork

The guide is an alternative layout behind one setting:

| Setting | Key | Values | Default |
|---|---|---|---|
| Guide layout | `guideLayout` | `nuvio`, `tivimate` | `nuvio`. No fork offers the setting today: all three show only Android TV's [Modern guide](../modern-interface/live-tv.md). Smart TV had only `tivimate` up to 1.7.1 |

Strings: `tivimate_guide_layout`, `tivimate_guide_layout_nuvio`, `tivimate_guide_layout_tivimate`, `tivimate_guide_layout_description`.

With `nuvio` selected, the fork's existing guide is untouched. With `tivimate`, the fork shows the screen below. Store the setting next to the fork's other Live TV settings and sync it the same way.

## Screen

On a 1920 × 1080 canvas, top to bottom:

1. **Header card** (`heroHeight` 256, rounded 32): about the highlighted programme. From left: poster or channel logo (144 × 212); channel logo and name, tags (red `LIVE`, `NEW`), title, start–end time with time left, progress bar (520 wide), two-line description; on the right, round buttons (68) for Search and the gear. *Smaller top* shrinks it to 184 with no poster or description; *Show info panel* off leaves only the round buttons (68 high, transparent).
2. **Time ruler** (52 high, 8 under it, 2 px line `#313336`): the current date and time at the left in the accent colour (TiviMate light blue `#90caf9` when the theme's accent is white or grey), then the half-hour times centred on their position. Labels that would overlap the date (first 330 px) or the right edge are left out. Times on another day read "Tomorrow 01:00" or "Tue 01:00" ("Today", "Tomorrow", "Yesterday", then the weekday).
3. **Channel rows**: as many whole rows as fit (see [Rows that fit](#rows-that-fit)). Each row is the channel column (number, logo, name) and the programme area: flat blocks, 4 px radius, 6 px apart, title in one line with "…". A thin "now" line with a dot crosses the rows.
4. **Group column** (slides in from the left while it has the focus): Search on top, then "All channels" and the playlist's groups with channel counts.

Nuvio's side menu stays at the far left as on every other screen.

### Rows, blocks and highlight

- The highlighted row's channel number and name are bold in the accent colour; its blocks are lighter (`focusedRowCell`). The highlighted block is the focus colour at 82% with dark text.
- The channel that was playing last has a red number (`#ef5350`).
- Programmes that ended are dimmer (`cellPastText`).
- A block narrower than 80 px shows no title; one narrower than 4 px is not drawn.
- A row with no listings in the window is one blank block across the area ("Loading…" while the focused row's guide loads).
- When nothing in the focused row is on in the window, the highlight sits on the row's first block.

## Timeline

All in `GuideWindow` (Kotlin) and `guide-window.json`.

- The window is always **120 minutes**, starting on a half hour **of the local clock**: `floorHalfHour(now, utcOffsetMinutes)`. Zones with a 45-minute offset (Nepal, Chatham) floor differently from plain epoch arithmetic, which the Android TV guide's `floorSlot` uses today.
- Pixels per minute = programme area width ÷ 120. The area width is measured; 1200 until it is.
- **Right** moves to the next programme. When it starts within 15 minutes of the window's end, the window moves on 30 minutes at a time (`scrollForward`).
- **Left** moves to the previous programme, but never before now. If the highlight is on what's on now (or the first programme), Left opens the group column instead. The window moves back 30 minutes at a time while the highlight is before it, never before the current half hour (`scrollBack`).
- Opening the groups or choosing a group resets the highlight to now.

## Rows that fit

`rowsThatFit(room, size) = max(3, floor((room + gap) / pitch))`, where `room = screen height − 28 (top) − header card height − 16 (gap) − 60 (ruler and its margin)` and `pitch = row height + gap`. Before the page is measured, 9.

| Size | Row | Gap | Pitch | Channel column | Number | Logo (+ margin) | Text |
|---|---|---|---|---|---|---|---|
| Compact | 60 | 6 | 66 | 400 | 64 | 84 (+16) | 24 |
| Standard | 72 | 6 | 78 | 440 | 72 | 96 (+20) | 28 |
| Large | 88 | 8 | 96 | 520 | 84 | 112 (+24) | 32 |

With channel names hidden, the column is just number + logo (+ margin) + 16, or 0 when both are hidden too (`channelColumnWidth`).

## Keys

| Where | Key | Does |
|---|---|---|
| Grid | Up / Down | Previous / next channel. A single press goes round the ends; a held key stops at them. |
| Grid | Up held on the first row | Moves to the header card's buttons. |
| Grid | Page Up / Down, Channel + / − | A page (rows on screen − 1). |
| Grid | Left / Right | Previous / next programme (see Timeline). Left from now opens the groups. |
| Grid | OK | Plays the channel. |
| Grid | 0–9 | Types a channel number (up to 5 digits, shown top right); jumps 1.2 s after the last digit. |
| Groups | Up / Down | Moves through Search, All channels and groups; the channels of a group show after 350 ms. |
| Groups | Up on Search | Header card. |
| Groups | Right / OK | Opens the group (Right on Search closes the column; OK on Search opens search). |
| Groups | Left | Jumps to the first group, then to the side menu. |
| Header card | OK on the gear | Opens Guide display. Down returns to where you came from. Left goes to the side menu. |
| Anywhere | Back | In order: closes the on-screen keyboard; closes the gear; clears typed digits; in the grid while browsing later shows, returns to now; in the grid or header card, opens the groups; in the groups, goes to the side menu; in the side menu, asks to leave the app. |

Key repeat is throttled to one move per 120 ms horizontally and 70 ms vertically. Desktop maps these to arrow keys, Page Up/Down, Enter and Escape (Back). For mouse and touch, Desktop should add: click a block to highlight it, click the highlighted block (or double-click) to play, wheel to scroll rows, shift-wheel to move in time. That part is not built anywhere yet.

## Guide display (the gear)

From `liveTvGuideDisplay.js`, after Brian's Android `GuideGearPanel.kt` and `LiveTvSettings` defaults. Stored as one object; unknown values fall back to the defaults.

| Option | Key | Values | Default | String |
|---|---|---|---|---|
| Show info panel | `showInfo` | true / false | true | `tivimate_guide_show_info` |
| Info parts hidden | `hiddenParts` | any of `channel`, `tags`, `title`, `time`, `left`, `progress`, `description` | none | `tivimate_guide_part_*` |
| Smaller top | `smallHeader` | true / false | false | `tivimate_guide_small_header` |
| 24-hour clock | `use24HourClock` | true / false / null (device setting) | null | `tivimate_guide_clock_24` |
| Guide size | `size` | `compact`, `standard`, `large` | `standard` | `tivimate_guide_size_*` |
| Guide darkness | `darkness` | `standard` (Lightest, 62%), `darker` (Standard, 84%), `solid` (Darkest, 100%) | `darker` | `tivimate_guide_darkness_*` |
| Channel numbers | `showNumbers` | true / false | true | `tivimate_guide_channel_numbers` |
| Channel logos | `showLogos` | true / false | true | `tivimate_guide_channel_logos` |
| Channel names | `showNames` | true / false | true | `tivimate_guide_channel_names` |

The panel's sections are Info panel, Layout, Channels, then a link to Playlists. The darkness keys keep Android's stored names; only the labels changed.

## Title marks

`TitleMarksRules.titleMarks(title)` (Kotlin), `titleMarks(title)` (Smart TV). Cases: `fixtures/title-marks.json`.

- `LIVE:`, `LIVE -`, `LIVE –`, `LIVE |` at the start → `live`, removed.
- `NEW:` (and the same separators) at the start, and `(NEW)` or `[NEW]` anywhere → `isNew`, **all** removed, then runs of spaces become one.
- Small raised or small-capital letters ("ᴸᶦᵛᵉ", "ʟɪᴠᴇ", "ᴺᴱᵂ") read as plain words; `live` and `new` count as the marks above and are removed. Runs separated only by spaces read as one word ("ᴴᴰ ᴸᴵⱽᴱ" is "hdlive", not a LIVE mark), as Android has it.
- Unicode spaces (no-break and others) count as spaces.
- If nothing is left, the title stays as it was.
- The LIVE tag is red `#e53935` on every theme.

Shown titles come from `titleMarks(...).title`; search matches `withoutSmallMarks`. Callers cache results (titles repeat on every redraw); the library does not.

## Guide text from Xtream

`GuideText.decodeBase64Text(value)` (Kotlin), `decodeBase64Text` (Smart TV). Cases: `fixtures/base64-text.json`.

Xtream `get_short_epg` and `get_simple_data_table` send titles and descriptions in base64, but some providers send plain text, and words such as "Business" are valid base64. Decode only when the trimmed text is a multiple of 4 long, matches `^[A-Za-z0-9+/]+={0,2}$`, decodes to valid UTF-8, and the result has no control characters or U+FFFD. Otherwise keep the text as it came.

## Units

Sizes in `tokens.json` are pixels on the 1920 × 1080 canvas.

- **Smart TV:** CSS pixels as they are (the app renders at 1920 × 1080).
- **Android TV:** multiply by `screenWidthDp / 1920` (0.5 on the usual 960 × 540 dp TV screen) to get dp; text sizes the same way to sp.
- **Desktop:** multiply by the guide's width ÷ 1920 for a full-window guide, or use 0.5 × the window's density scale as a starting point and let the window size drive rows-that-fit.

Colours named after theme roles (`focus`, `secondary`, `onSecondary`) use the fork's theme.

## Shared pieces

| Piece | Path |
|---|---|
| Pure logic | `kotlin/src/commonMain/kotlin/nuvio/forkfeatures/livetv/` (`TitleMarks.kt`, `GuideText.kt`, `GuideWindow.kt`) |
| Fixtures | `fixtures/title-marks.json`, `fixtures/base64-text.json`, `fixtures/guide-window.json` |
| Design values | `tokens.json` |
| Strings | `tivimate_guide_*` in `strings/values/strings.xml` (English only so far) |
| Assets | none yet; the screen uses the apps' own Search and gear icons |

## Earlier TiviMate-only layout

`livetv-tivimate-guide` (1d7bce8a) was a pure TiviMate screen before Brian's surroundings were added:

- 8 rows, grid 1380 wide, channel column 540, 320 px per 30 minutes, so the window was `floor(1380 ÷ (320/30))` = 129 minutes rather than 120.
- No side-menu, header-card buttons or group column search; Left opened the groups, OK watched.
- No guide display options and no sizes.

The fixtures and library follow `codex/live-tv-phase1`. A fork that wants the bare TiviMate look can hide the header card's extras through the display options instead.

## Not shared

Rendering, focus handling, scrolling animation, image loading, theme lookup, and where the setting is stored stay in each fork.
