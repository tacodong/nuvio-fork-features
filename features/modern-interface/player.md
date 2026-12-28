# Full-screen Live TV player

Part of the [Modern Interface reference](spec.md). Read its units, colours and focus rules first.

## Watching with the controls hidden

**From source only.** Video fills the screen. The player sits over the same playback surface when opened from the guide. The setting for picture size starts at `ORIGINAL` (`LiveTvPlayerScreen.kt:1318–1328`; `LiveTvGuideScreen.kt:3074–3100`; `LiveTvModels.kt:599–600`).

Use `LiveTvPlayerScreen` → `LiveTvPlayerPanel` → `ModernPlayBar` for the captured player. `MuiPlayer.kt:143–163,190–229,350–383` and its `MuiPlayerPanels` sheets describe a different composition: their 4.5-second timer, top clock, and transport order do **not** match this route (`LiveTvGuideScreen.kt:3074`; `LiveTvPlayerPanel.kt:305–318`; `MuiPlayer.kt:457–466`).

| Key | Default with nothing over live video |
|---|---|
| OK / Enter | Opens the full play bar on Play/Pause. In a terminal error state retries instead. Simple Live TV can make this open Recent Channels when eligible; default off (`LiveTvPlayerScreen.kt:1173–1206,282–283`; `LiveTvModels.kt:851–854`). |
| Hold OK | Opens More at 550 ms, or on the first repeat; the release must not also activate a control (`LiveTvPlayerScreen.kt:1173–1206`; `LiveTvGuideScreen.kt:5517`; `LiveTvGearPanel.kt:170–183`). |
| Up / CH+ | Next channel in list order. Wraps (`LiveTvPlayerScreen.kt:1223–1224`; `LiveTvViewModel.kt:2353–2367`). |
| Down / CH− | Previous channel in list order. Wraps (`LiveTvPlayerScreen.kt:1226–1227`; `LiveTvViewModel.kt:2353–2367`). |
| Left | Opens Channels over the picture. With Overlay mode off, Modern opens the full bar on Play/Pause instead (`LiveTvPlayerScreen.kt:1229–1243`; `LiveTvModels.kt:609–610`). |
| Right | Shows the zap banner. Twice within 400 ms opens Backups, or shows a notice if none. Hold ≥600 ms (repeat required) for the previous channel. With Overlay mode off, Modern opens the full bar instead (`LiveTvPlayerScreen.kt:99,1246–1291`). |
| Info / Menu | Info shows just the banner; Menu opens More (`LiveTvPlayerScreen.kt:1293–1294`). |
| Play, Pause, Play/Pause | All toggle pause in the player handler (`LiveTvPlayerScreen.kt:1295–1297`; `LiveTvPlaybackController.kt:2024–2039`). |
| Stop | Stops playback and leaves. Fast-forward/rewind and skip forward/back act only on an eligible replay or seekable buffer (`LiveTvPlayerScreen.kt:925–944`; `LiveTvGuideScreen.kt:3070–3076`). |
| Last Channel / digits | Last Channel tunes the previous channel. Digits collect up to 5, wait 1.3 seconds after the last change, then try the selected group first, then all visible channels. Number display: top right, 28 dp inset, 10 dp radius, black 70%, 22 × 10 dp padding, bold 40 sp (`LiveTvPlayerScreen.kt:565–570,1298–1304,1781–1792`; `LiveTvViewModel.kt:2370–2373`). |
| Back | Leaves full screen. If the only thing showing is the banner, hides it first (`LiveTvPlayerScreen.kt:1306–1314`). |

Zap scope defaults to the current group (`GROUP`), with all channels used if that group is empty. Reverse zapping and Channel surfing both default off. Surfing moves a candidate on the banner without changing the picture. OK tunes the candidate; Back abandons it. The candidate's detailed data settles after 450 ms (`LiveTvModels.kt:549–556,853–854`; `LiveTvViewModel.kt:2353–2367`; `LiveTvPlayerScreen.kt:798–807,898–920,1386–1476`).

Recording or Modern highlights: D-pad Up opens on the timeline, Down on Play/Pause; dedicated CH keys do not zap. Recordings also suppress Last Channel and number tuning (`LiveTvPlayerScreen.kt:1212–1222`).

**What is easy to get wrong:** D-pad Up is next, not previous. This is for the bare player; Up and Down mean something different once the full bar has focus (`LiveTvPlayerScreen.kt:1113–1128,1223–1227`).

## Zap banner and full play bar

**Seen on a TV:** `r46-zap-banner.png` (banner plus loading), `r44-playbar.png` (full bar, transport focus), `r47-bar-backups-focus.png` (same bar, Backups focused). The banner identifies the channel and current programme without putting a control row on the screen. It shows on entry, on channel change, and on Info. The full bar adds controls and the Quick Channels hint. A user pause keeps the full bar up and, outside catch-up, puts **Paused** at top left, 32 dp in and 24 dp down (`LiveTvPlayerScreen.kt:163,547–559,1293,1363–1371,1493–1501,1640–1644`; `ModernPlayBar.kt:248–301`).

### Position and sizes

The dimensions below are the dp/sp written in the Kotlin. The captured bar measures about **2 px per source dp**, because the bar is drawn in the TV's own dp with no `MuiScale`: 72 × 108 dp poster → 144 × 216 px; 40 dp content inset → 80 px. So the bar is sized against a 960 dp wide screen. The channel overlay is not: it explicitly runs a 1280-wide design (`ModernPlayBar.kt:142–179,304–312`; `LiveTvOverlayMode.kt:509–511`; `MuiKit.kt:200–225`).

| Style | Placement and background |
|---|---|
| **Fade** (default) | Bottom edge to edge. Inner padding left/right 40, top 30, bottom 14; 9 between rows. Theme background gradient: clear at top, glass alpha minus .14 halfway, glass alpha plus .18 at bottom, clamped. 160 ms in/out if motion is on; otherwise instant (`LiveTvModels.kt:740–745`; `ModernPlayBar.kt:154–180,322–325`; `ModernKit.kt:154–164`). |
| **Panel** | 18 left/right/bottom inset. Radius 20. Glass fill, 1 dp white at 10% edge. Inner padding left/right 18, top/bottom 14, 9 between rows. Instant. The poster may extend above the top edge (`ModernPlayBar.kt:142–180,304–325`; `ModernKit.kt:154–164`). |
| **Full width** (legacy stored value `full`) | Not offered as a third choice: the settings row treats it as Fade and cycles Fade/Panel. The preference adapter normalizes old `full` to `fade`, so it uses Fade geometry and the same motion. `ModernPlayBar` has no distinct full-width panel branch (`LiveTvSettingsContent.kt:898–899`; `ModernKit.kt:106–114,154–164`; `ModernPlayBar.kt:142–179`). |

| Region | Spec |
|---|---|
| Poster | 72 × 108, radius 10, Card, 1 dp white 14% edge. Align its bottom with the description/next row, or the header if neither exists. Offset above the body as needed. Main text reserves 86 dp for it. No poster space without poster art or a game; if an offered image fails, use the 34 dp logo in its place. A game card can replace the poster for matched live playback, not surfing (`ModernPlayBar.kt:137–165,183–184,224–227,304–319`). |
| Identity | Logo only with a nonblank URL and Channel name & logo enabled. Its tray is 44 × 32, radius 7, white 10%; logo 26; next gap 12. Title is channel number (when enabled) and channel name, bold 15 sp, one line. If identity is off, the programme title moves up. Second line: programme title as applicable, range for live, then metadata, joined with `·`, Secondary 12 sp with marquee (`ModernPlayBar.kt:183–202`; `LiveTvPlayerScreen.kt:1644–1653,1678`). |
| Programme metadata | Episode if enabled, category, available channel-about line and year moved out of the description. No current listing means channel-name fallback and no live timeline. Description is optional, Secondary 12 sp, scrolls in one line. **Up next** is live-only, on the right, Tertiary 11 sp, 12 dp gap, 260 dp maximum; shows start time then title (`LiveTvPlayerScreen.kt:1514–1516,1608–1618,1644–1655,1678–1680`; `ModernPlayBar.kt:127–132,224–235`). |
| Tags and clock | After 10 dp: **● LIVE** in red for live (not surfing), or **CATCH UP**/**RECORDING** for replay. Shift has no leading live/replay tag. Then sports score when available, **NEW** if title marks it, quality, audio, **CATCH-UP** if offered on live. Optional chips have 6 dp gaps. Clock at far right after 12 dp, Secondary semibold 13 sp (`ModernPlayBar.kt:203–222,357–380`). |
| Picture quality | Present after video height is known: **4K** ≥2000, **FHD** ≥1000, **HD** ≥700, else **SD**. Append rounded ` · N FPS` if frame rate is known and enabled. This differs from the decoder's raw `1080p` text (`ModernPlayBar.kt:357–366`; `LiveTvPlayerScreen.kt:1672–1677`). |
| Audio tag | From current decoded format, not a language selector: **MONO**, **STEREO**, **5.1**, **7.1**, or **NCH**. **ATMOS** overrides; **DD+**, **DOLBY**, **AC-4**, **DTS** appear alone when channels are unknown or with a multichannel count. No chip when format is unknown (`LiveTvPlaybackController.kt:2221–2245`). |
| Progress | Labels 11 sp, 10 dp gap around an 18 dp-high lane. Track 5 dp, radius 3; white 16% unplayed, white 30% ready/recorded, TextPrimary 85% played. Live is a 2 dp red marker on a seekable timeline; an ordinary live programme simply fills with elapsed time and has time left. If hidden during ordinary live, range and status remain as text. No progress without a timeline (`ModernPlayBar.kt:127,238–246,407–443,494–514`; `LiveTvPlayerScreen.kt:1608–1618`). |

In `r44`/`r47`, the poster spans x=80–224 and y=660–876. The line is about 10 px tall around y=912. The controls are about 60 px high at y=948–1008. In `r46` the poster is still 144 × 216 px, but ends around y=998 because the action and hint rows are absent. In `r45` it lifts to y≈498–714 to make room for the expanded row (`ModernPlayBar.kt:145–159,239–301,389–398,422–429`).

### Buttons, left to right

Space them by 7 dp. Pills are 30 dp high; icons 15 dp, 6 dp to 11 sp labels. Start with all allowed labels. If the row does not fit, unfocused buttons lose their labels; if still too wide, shrink the row as a unit. Play/Pause and More are always icon-only. Go live keeps its text. The selected button uses Focus; it is not a separate row (`ModernPlayBar.kt:248–284,334–353,383–399`).

| Order | English label | When it exists and what it does |
|---|---|---|
| 1 | Go live | Shift or catch-up, not playing a recording; returns to live (`LiveTvPlayerPanel.kt:169–170`; `LiveTvPlayerScreen.kt:1132–1140`). |
| 2 | Play / Pause | Always; icon reflects user pause; toggles transport (`LiveTvPlayerPanel.kt:171`; `ModernPlayBar.kt:259–262`; `LiveTvPlayerScreen.kt:1132–1140`). |
| 3 | TV Guide | Always on channel/recording bar; leaves full screen for TV Guide (`LiveTvPlayerPanel.kt:172`; `LiveTvPlayerScreen.kt:1163`; `LiveTvGuideScreen.kt:3079–3087`). |
| 4 | Channels | Omitted for recordings; opens the channel browser (`LiveTvPlayerPanel.kt:173`; `LiveTvPlayerScreen.kt:1162`). |
| 5 | Game | A matched live game, and Hide scores off; opens its game drawer (`LiveTvPlayerPanel.kt:174`; `LiveTvPlayerScreen.kt:652–660,1153`). |
| 6 | Backups | Other eligible copies or game feeds; opens the right flyout (`LiveTvPlayerPanel.kt:175`; `LiveTvPlayerScreen.kt:749,1158,1710–1736`). |
| 7 | Favorite | Omitted for recordings; filled star if already saved. OK toggles it (`LiveTvPlayerPanel.kt:176`; `ModernPlayBar.kt:269`; `LiveTvPlayerScreen.kt:1164`). |
| 8 | Audio or current track label | Always; label truncated to 14 characters from the player's short label. Opens Audio even with only one track (`LiveTvPlayerPanel.kt:177`; `ModernPlayBar.kt:270`; `LiveTvPlayerScreen.kt:1149`; `LiveTvPlaybackController.kt:2248–2251`). |
| 9 | Record / Recording | Not in catch-up mode; dot is red when active; toggles recording (`LiveTvPlayerPanel.kt:178`; `ModernPlayBar.kt:271–275`; `LiveTvPlayerScreen.kt:1165,1632–1634`). |
| 10 | Multiview | Any live channel, not catch-up/recording; opens Multiview on this channel (`LiveTvPlayerPanel.kt:179`; `LiveTvPlayerScreen.kt:616–626,1159`). |
| 11 | Pin score | Pinnable game, not catch-up; filled when pinned; toggles corner score (`LiveTvPlayerPanel.kt:180`; `ModernPlayBar.kt:278`; `LiveTvPlayerScreen.kt:603–604,1154–1157,1705`). |
| 12 | Remind me | Only when Calendar bell is available and enabled in layout. Rings/unrings for the current title. Known unmatched titles (e.g. news) and a hidden Calendar page suppress it. While title matching runs the bell can be offered provisionally (`LiveTvPlayerPanel.kt:181`; `LiveTvPlayerScreen.kt:598–602,1152`; `CalendarLiveBell.kt:37–77`). |
| 13 | More | Always, ellipsis; opens More (`LiveTvPlayerPanel.kt:182`; `ModernPlayBar.kt:280`; `LiveTvPlayerScreen.kt:1160`). |

For a highlight/trailer, use only Play/Pause → Audio → Quality (if qualities exist) → More. The seek line is a focus target, not a button. No 30-second buttons on the Modern bar. Left/Right move through controls without wrapping. Up grabs a seekable line; Down opens Quick Channels when enabled. Back closes the bar, then leaves full screen. A paused bar can still remain visible without button focus (`LiveTvPlayerPanel.kt:153–184`; `LiveTvPlayerScreen.kt:1050–1128,1493–1501,1640–1664`).

### Bar settings and defaults

| Setting | Default and effect |
|---|---|
| Info bar stays for | **5 seconds**. On the banner its timer restarts when called; full bar counts key inactivity unless user-paused or a dialog is open. Runtime minimum 2 seconds. More cycles 3, 5, 8, 10, 15, 30 (`LiveTvModels.kt:556`; `LiveTvPlayerScreen.kt:217,547–559,1363–1371`; `ModernGear.kt:71,161–169`). |
| Bar darkness | **Standard** in More, stored `darker`. Order **Light**, **Standard**, **Dark**, glass alpha .74/.86/.97. More and related drawers use Panel at .88/.96/1 respectively. Changing darkness does not change geometry (`LiveTvModels.kt:824–827`; `LiveTvPlayerPanel.kt:205–208`; `ModernGear.kt:152–159`; `LiveTvPlayerScreen.kt:2015–2018`; `LiveTvComponents.kt:660–661`). |
| Play bar layout | In order: **Poster**, **Channel name & logo**, **Tags**, **Description**, **Progress bar**, **Clock**, **Up next**, **Down for Quick Channels**, **Remind me**, **Reset to default**. Every listed switch defaults on. Group name is off by default in the shared model and is not in the Modern list. Reset clears layout overrides, not unrelated settings (`LiveTvPlayerPanel.kt:107–149`; `LiveTvModels.kt:855–856`; `LiveTvGearPanel.kt:488–525`; `LiveTvPlayerScreen.kt:2020–2025`). |
| Show posters / episode numbers / channel numbers / frame rate | All on by default. Poster switch governs data/art as well as independent bar visibility. Episode and channel numbers are separate settings. Frame rate only adds the FPS suffix; the bar's quality tag does not use the guide's quality-badges switch (`LiveTvModels.kt:523–526,538–539,641–644,752–753`; `LiveTvPlayerScreen.kt:1644–1678`). |
| Clock | **Panel** only by default; 12-hour clock by default. **Never** removes the bar clock. **Always** adds a corner clock while controls are clear: default top right, medium, 70%, backing on. Four corners, 36 × 28 dp insets, sizes 16/22/30 sp semibold, 10–100% alpha; optional black 55% backing, radius 10, 12 × 5 padding. It nudges 6 × 4 dp in a four-position loop every 3 minutes (`LiveTvModels.kt:561,814–823`; `OnScreenClock.kt:31–73`; `LiveTvPlayerScreen.kt:1381–1385,1671`). |
| Interface and motion | The Modern look is always on in 1.2.0, whatever the stored `modernInterface` value says (`ModernLook.kt:21–33`). Interface size defaults to `default`; size multipliers are .9/1/1.14/1.3 for compact/default/large/xlarge on scaled Modern surfaces. Stored motion defaults to `smooth`; the runtime picks `light` on low-memory devices and `smooth` otherwise. Only Fade animates on this player, and only when runtime motion is not off (`LiveTvModels.kt:738–749`; `ModernKit.kt:82–114,154–164`). |

**What is easy to get wrong:** the banner is the same body minus the controls, not a centered pop-up. The clock is in that body, not the top date/time from `MuiPlayer.kt`. The pause rule is user intent, not decoder buffering. Use actual `LiveText` weights: it passes `weight` to `fontWeight`; `MuiText` does not unless `strong = true` (`LiveTvPlayerScreen.kt:1363–1371`; `LiveTvComponents.kt:100–136`; `MuiKit.kt:597–625`).

## Quick Channels

**Seen on a TV:** `r45-quick-channels.png`. A shelf inside the same bar background, not an additional floating card. Down from the controls swaps the hint for the shelf and moves the rest of the bar up (`ModernPlayBar.kt:286–301`; `LiveTvPlayerScreen.kt:1122–1128`).

| Region | Spec |
|---|---|
| Closed | Centered down chevron 13 dp, 4 dp gap, **Down for Quick Channels** 10 sp Tertiary (`ModernPlayBar.kt:296–301`). |
| Open heading | 4 dp above, **QUICK CHANNELS** 10 sp bold, 10 dp gap to list pills. Pills 24 high, radius 12, 6 apart, 11 sp semibold; selected list uses Secondary. 8 dp below to cards (`ModernPlayBar.kt:289–295,542–576`). |
| Cards | 50 dp high, radius 12, 9 dp between, padding 11 horizontally. **TV Guide** is first, 96 dp wide, 15 dp icon and 11 sp semibold. Each channel 168 dp wide, 16 dp logo, 6 dp gap, 12 sp bold title/number and 10 sp programme. The tuned channel has Secondary tint and **Playing · [title]**. **Clear** is last, only for Recently Watched; **No channels here yet** when empty (`ModernPlayBar.kt:579–595,614–669`). |

Pixel check: r45 shows ~192 × 100 px guide tile, ~336 × 100 px channel tiles and 18 px gaps. The white selected list pill and the focus on a channel tile are two distinct states (`ModernPlayBar.kt:564–572,580–595,619–646`).

Down initially lands on current channel, otherwise first, or TV Guide when empty. Left/Right traverse. OK tunes and dismisses or activates the tile. Up goes to list pills if there is more than one list, otherwise to controls. On the pills Left/Right switches lists; OK or Down enters; Up or Back collapses. Down on the cards cycles across lists; Back tucks the shelf away before it closes the bar (`LiveTvPlayerScreen.kt:946–1044,1122–1128`).

Enabled by default, **Recently Watched** on, **Favorites** off. **Show Quick Channels** is a separate master switch from the play bar layout switch. The settings page allows list order, on/off per list, adding allowed groups and choosing **Last used** (default) or **First list**. A known game can append its league's games list. Saved recordings do not show the shelf (`LiveTvModels.kt:830–842,1011–1041`; `LiveTvGearPanel.kt:800–878`; `LiveTvPlayerScreen.kt:259–312`).

**What is easy to get wrong:** Quick Channels is not Simple Live TV's **Recent Channels** overlay. The latter is an alternate hidden-player OK action. The shelf's `TV Guide` uses the same guide destination as the bar button (`LiveTvPlayerScreen.kt:588–594,965–973,1199–1204,1739–1762`).

## Channel browser over video

**Seen on a TV:** `r41-overlay-list.png`, `r42-overlay-details.png`, `r43-overlay-groups.png`. The picture keeps playing. This overlay explicitly uses `MuiScale(1280)`, so its default screenshot ratio is **1.5 px per source dp**. Interface size affects it. Guide Size is for classic, not the Modern overlay. The Simple Live TV version scales text and row heights to at least 1.2× (`LiveTvOverlayMode.kt:94–107,503–511`).

| Region | Spec |
|---|---|
| Backdrop | Black horizontal gradient: 72% left, 40% at 45%, clear at 80%. Panels start 20 dp from the left or preceding panel, 20 top/bottom, radius 18, Panel 92% (`LiveTvOverlayMode.kt:503–504,1236–1238`). |
| Channel list | 360 dp wide, 12 inner padding. Header: optional playlist chip → `›` → group chip → count. Header labels 13 sp semibold, count 12 Dim. Rows 64 dp pitch, 2 dp vertical inset, radius 12, 10 dp horizontal inset; 36 dp logo plus 10 gap, name 15 sp (semibold while focused or playing), programme/range 12 sp. Recording dot 8, catch-up history icon 13, favorite star 12 Rating. **PLAYING** 10 sp bold accent. Progress 3 dp after 4 dp gap; absent for **No program information** (`LiveTvOverlayMode.kt:1247–1335`). |
| List footer | 11 sp Dim: **Left: groups · Right: details and schedule** at left; **Hold OK: more** at right (`LiveTvOverlayMode.kt:1339–1344`). |
| Groups column | 250 dp wide. Top pad 20 plus lazy list pad 12. Ordinary rows 44 dp pitch, radius 8, outer 12 × 2 dp, inner horizontal 12, names 16 sp, counts 12 sp and optional lock 14 dp. Built-ins: **Favorites**, **Recently watched**, **All channels** when enabled. Playlist headings have fold triangles and uppercase bold 12 sp names; 34 dp height, 11 sp count (`LiveTvOverlayMode.kt:965–1051`; `LiveTvModels.kt:533–534,588–594,721`). |
| Details card | To the right of channels; max 330 dp wide, 20 dp gaps at start/top/end, radius 18, Panel 92%, padding 16, content gap 10. Poster 70 × 105, radius 10, Raised, fallback logo 44; 12 dp to text. `CHANNEL · ON NOW` or air date is 11 sp bold Dim, title 18 sp bold up to two lines. Episode, time range, time left 13 sp; progress 3 dp for live only. Description 13 sp at 65% Text, four lines. With no listing, use channel-about data if found, otherwise channel name (`LiveTvOverlayMode.kt:1372–1428`). |
| Details actions | **Watch now**, **Record** (with current show), **From the start** (if restartable), **Backups** (multiple feeds), **Find in Nuvio** (with a show). One line of controls; only focused label kept in compact form. Icon 16 dp, Record `#FF5A5F`, text 13 sp semibold. Below 1 dp Line, up to two following shows; times Dim 13 sp, title 13 sp; 10 dp gap. When on actions, Dim 11 sp footer **Down: full schedule · Up: channels** (`LiveTvOverlayMode.kt:403–415,522–529,1429–1478`). |

Pixel check: r41/r42 list x=30–570 and y=30–1050, details x=600–1095; poster ~105 × 158 px. r43 group column x=30–405 and list x=435–975. Row pitch ~96 px for channels and 66 px for groups. This matches 1280-wide scaling (`LiveTvOverlayMode.kt:511,992–1038,1271–1295,1402–1410`).

Up/Down wraps channels. Page or CH keys jump eight and stop at the ends. Left opens groups. Up/Down there moves the selection; the list changes after 500 ms of rest, or immediately on Right/OK/Back. OK on a playlist heading collapses/expands it. Left in groups jumps to the top. Right in channels enters details actions. Up/Back or Left past the first action returns to channels; Down opens the schedule. Back in channels closes. The details preview follows focus after 200 ms; ordinary browser closes after 15 seconds without keys when no secondary menu has priority (`LiveTvOverlayMode.kt:224–241,326–357,444–478`).

Tap OK on a channel to tune and close. **Keep list open** (default off) tunes and stays on a different channel; OK on current closes. **Show details** (default on) shows the details preview beside the list without Right. Hold OK (550 ms) opens recording options for the current show, or the stream picker when there is no show but multiple station copies. Numbers/logos, group counts, playlist headings and posters default on (group duplicate channels off). Channel grouping and tuning use the guide model (`LiveTvOverlayMode.kt:360–390,515–529`; `LiveTvGuideScreen.kt:5517`; `LiveTvModels.kt:523–526,588–614,721,752–753`).

**What is easy to get wrong:** list focus, playing row and chosen group are different states. r41 already shows the details card; r42 moves focus there and exposes the focused action label and footer. r43 removes the details card and shifts the channel list right, rather than replacing it (`LiveTvOverlayMode.kt:513–531,1320–1333,1436–1478`).

## Guide over video

**From source only** for the over-video schedule. **Seen on a TV:** `r52-guide-from-bar.png` for the main **TV Guide** destination, with a small live preview at top right rather than full-screen video behind the grid. Show preview defaults on (`MuiGuide.kt:1818–1820,1945–1954`; `LiveTvModels.kt:527`).

The browser has a per-channel schedule over the picture: Right to details, then Down. This is not the **TV Guide** button on the bar or on Quick Channels, which leaves full screen for the main guide. Simple Live TV's recent picker has its own guide action that enters the overlay with no auto-close (`LiveTvOverlayMode.kt:103–107,465–487`; `LiveTvPlayerScreen.kt:969–973,1163,1753–1769`; `LiveTvGuideScreen.kt:3079–3087`).

| Region | Spec |
|---|---|
| Schedule | 460 dp panel at left with the ordinary overlay frame. 56 dp header, 28 dp logo then 10 gap; channel 16 sp semibold plus group 12 sp. Day headings 14 sp semibold; programme rows 40 dp pitch, radius 8, text 14 sp. Time minimum 40 dp in 24-hour or 60 dp in 12-hour. Live row is bold, marked **LIVE**. No listings uses a dedicated empty message (`LiveTvOverlayMode.kt:860–868,1111–1189,1236–1238`). |
| Dates and details | Date column 100 dp wide, top padding 56, day rows 64 dp pitch with 13 sp text. Programme detail card as above, no action row or upcoming list. Live has progress; past/future do not (`LiveTvOverlayMode.kt:533–541,1200–1228,1385–1428`). |

Up/Down move programme; Page/CH jump eight. Right enters date selection; Up/Down there moves day and jumps the schedule; Left/OK/Back exits date focus. Back/Left from programmes returns to details actions. OK on live tunes; on finished, starts catch-up only if supported; on future, opens a programme menu with Find, reminder, watch-this-channel-now and Close actions. Hold OK opens the recording/programme options (`LiveTvOverlayMode.kt:295–323,369–390,481–493,651–686,707–747`).

**What is easy to get wrong:** the schedule is a new panel arrangement, not extra rows under the preview's two upcoming shows. A past show without catch-up does nothing on short OK (`LiveTvOverlayMode.kt:313–323,533–541`).

## Backups

**Seen on a TV:** `r48-backups.png` for the flyout; `r47-bar-backups-focus.png` for the button before opening. Backups merges eligible copies of the current channel with available feeds of the same game. Open from the bar, or Right twice from clear live playback with default overlay settings. The details card's Backups opens a station picker for the highlighted row instead (`LiveTvPlayerScreen.kt:1158,1246–1274,1710–1736`; `LiveTvOverlayMode.kt:394–414,1549–1557`).

| Region | Spec |
|---|---|
| Flyout | Bottom right at 1280 design width; 28 dp from right, 150 dp from bottom, width 380, height capped at 66% of available. Radius 18, Panel 96%, padding 10 × 12, gap 4 (`MuiBackups.kt:60–74`). |
| Heading | **Backups · N** 16 sp strong, channel 12 Dim, optional **Edit order** on the focused 34 dp edit pill. Optional accent game line 12 strong. Source sections may show **ADD-ON** and counts (`MuiBackups.kt:75–111,117–131`). |
| Row | Radius 10, padding 10 × 6 with 1 dp vertical outside, 2 dp between lines. Name 15 sp, strong when focused or playing. Quality 10 strong; accent ▶ for playing. Game-status line if supplied. Only the focused row expands to source/group, **Same channel** / **Playing now** as relevant, programme or **No program information**, and 3 dp live progress. Probe status can appear (`MuiBackups.kt:150–187`). |

In r48 the flyout spans x≈1104–1864 and y≈67–780: 760 px wide, 56 from the right, 300 from the bottom, matching 2 px per source dp in this capture rather than 1.5. `MuiScale` does not rescale an already-scaled parent unless forced. Which parent scale was active for this capture was not found. It shows quality grouping, not the factory Source default (`MuiBackups.kt:60–72`; `MuiKit.kt:200–219`; `LiveTvModels.kt:843–844`).

Starts on the first feed not playing; Up/Down skips headings and wraps, with edit control above the first row when available. OK switches on release. Hold OK opens options for a channel feed, not an add-on stream. Left/Back closes. Auto-close after 15 seconds of inactivity, except while a menu is open. Keep list open applies here too (`LiveTvOverlayMode.kt:1567–1645`; `LiveTvPlayerScreen.kt:732–737,1720–1736`).

Default grouping is by **Source** (playlist or add-on); **Quality** and no headings are alternatives. Custom source order, quality order, and preferred group order start empty (app order, best quality first, no preferred groups). Automatic same-channel backup defaults on, independent of manual selection (`LiveTvModels.kt:562–564,843–850`).

**What is easy to get wrong:** this is a bottom-right flyout, not centered on the Backups button. Do not generate a fake logo column: the mounted `MuiBackupRow` paints name, quality and detail, even though a logo flag is passed (`MuiBackups.kt:63–72,138–187`; `LiveTvOverlayMode.kt:1651–1669`).

## More, Audio, Subtitles and Sleep timer

**Seen on a TV:** `r49-more.png`, `r49b-more-bottom.png`, `r50-playbar-layout.png`, `r51-audio-panel.png`. **From source only** for Subtitles and Sleep timer.

More is a full-height right drawer over video, not a centered menu. Hold OK / Menu can open it directly; if the bar was hidden, the drawer brings it up for a live preview of layout changes, then hides it on exit (`LiveTvPlayerScreen.kt:236–257,1173–1197,1294`).

| Region | Spec |
|---|---|
| Drawer | Width 470, full height, flush right, scrollable; no added scrim. Inner padding 20 × 26. Panel uses the bar darkness levels; **More** heading 20 sp semibold and channel 14 sp Dim. First control gets focus after 60 ms. OK is guarded for 900 ms and a release from before opening is swallowed (`LiveTvGearPanel.kt:160–209`; `LiveTvComponents.kt:660–661`). |
| Tile grid | Four columns, 8 dp gaps, 76 dp high, radius 14; pad 4 × 8; icon 20 and 5 dp gap. Labels 11 sp semibold, value 10 sp Secondary (`ModernGear.kt:133–145,189–204`). |
| Settings rows | **PLAY BAR** section, 11 sp bold Dim; rows 42 dp, label 15 sp, value 13 sp. In order **Play bar layout**, **Quick Channels**, **Bar darkness**, **Info bar stays for**. After the separator **Hide channel…**, **All Live TV settings**. Hide asks first (`ModernGear.kt:63–67,148–176,208–212`; `LiveTvGearPanel.kt:565–584`). |

The capture shows the drawer at x≈980–1920, width 940 px, with about 40 px inner side padding. The first tile row is about 152 px tall with 16 px gaps. In r49b the heading has scrolled away; it is not sticky. In r50 the page heading is **‹ Play bar layout**, hint **The bar changes as you go**. Subpages use 22 sp bold heading and 14 sp Dim hint; rows have radius 12, padding 10 × 7 and 8 dp between contents (`LiveTvGearPanel.kt:186–209,488–516,590–603,1015–1020`; `ModernGear.kt:133–145,189–204`).

Tile order: context action if available (**Stop watching**, **Back to live**, restart label, or **Go live**), **Subtitles**, **Screen size**, **Sleep timer**, **Quality** if offered, **Record…** or **Stop recording** when not in archive, **Stream info**, **Reload stream**, **Last channel**, **Add to Multiview** outside archive, **Find in Nuvio** when there is a programme, and **Remind me** only when eligible but hidden from the bar. Hold **Record…** to start without a stop time; short OK opens recording choices. Back from a subpage returns to its parent; Back from More closes (`ModernGear.kt:105–131`; `LiveTvPlayerScreen.kt:1950–1969,2026–2069`; `LiveTvGearPanel.kt:158–168,332–377`).

| Subpage | Content and behaviour |
|---|---|
| **Audio** | **‹ Audio**, **Applies to this channel**, then **AUDIO** and ordered stream tracks with ✓ on selected. Opens focused there or on the first. **No tracks available** if empty. OK applies and closes. **Audio sync** adjusts the channel in 50 ms steps from −5000 to +5000 ms; 0 reads **In sync**, knob centered (as in r51). Reset action only when offset is nonzero (`LiveTvGearPanel.kt:250–278`; `LiveTvPlayerScreen.kt:1971–1977`; `ChannelAudioSync.kt:15–17`). |
| **Subtitles** | Optional availability note, **Off**, normal tracks, then **SUBTITLE STYLE** → size and position, then **More caption tracks** if offered, initially expanded when a secondary track is selected. Choosing track/Off closes. Choices can be remembered per channel. Captions by default off; size 100%, range 50–150%, step 10; position 0%, range −10 to +40%, step 5 (positive raises text) (`LiveTvGearPanel.kt:280–319`; `LiveTvPlayerScreen.kt:1978–1982`; `LiveTvModels.kt:499–514,811–813`; `LiveTvPlaybackController.kt:2074–2086`). |
| **Sleep timer** | **Stops playback after**. Order: **Off**, **15 minutes**, **30 minutes**, **45 minutes**, **1 hour**, **1.5 hours**, **2 hours**. Focus starts on Off. Picking sets/cancels and closes; remaining minutes appear in More. Off by default. Expiry stops playback and exits full screen, not a TV power-off command (`LiveTvGearPanel.kt:225–238,326–330`; `LiveTvPlayerScreen.kt:433–436,1983–1988,2007`; `LiveTvPlaybackController.kt:1688–1704`). |

**What is easy to get wrong:** Audio opens directly from the bar, not as a permanent More tile. The layout clock toggle and the global corner-clock setting are separate. The timer drawer is not the old centered sleep dialog (`LiveTvPlayerScreen.kt:1149,1983–2009`; `ModernGear.kt:108–131`).

## Reminder pop-up

**From source only.** A due TV reminder can appear over playback. This is separate from the Calendar-follow bell in the play bar (`LiveTvReminderHost.kt:72–116`; `CalendarLiveBell.kt:37–77`).

| Region | Spec |
|---|---|
| Card | Centered on 1200-wide `MuiScale`. Width 560, radius 26, padding 28, column gap 4. 68 dp channel logo, then 18 dp gap (`MuiReminderPopup.kt:64–74`). |
| Copy and actions | Accent bell 18 dp, 8 dp to **Starting in [countdown]** or **Starting now**. Title 26 sp up to two lines, **not strong**. Time and channel 17 sp Dim. After 20 dp gap, **Watch**, **Dismiss**: 48 dp high, 12 dp apart (`MuiReminderPopup.kt:75–103`; `MuiKit.kt:597–625`). |

Host checks every 10 seconds, eligible from one minute before through just under 10 minutes after start. Countdown updates every second. Watch gets focus after 80 ms, actions are guarded for the first 700 ms. Watch tunes if the channel still exists; Dismiss, Back, or 120 seconds remove the one-shot reminder. The time uses the device's format (`LiveTvReminderHost.kt:82–116`; `MuiReminderPopup.kt:53–64,92–101`).

**What is easy to get wrong:** the popup is centered and interrupts focus. It is not the quiet banner or a persistent pin. A Channel schedule reminder and the Calendar bell are not interchangeable (`LiveTvReminderHost.kt:93–116`; `CalendarLiveBell.kt:55–77`).

## Multiview

**From source only.** The bar button starts Multiview with the current channel as primary. **Add to Multiview** in More puts the channel in the queue instead. Up to four panes. Sound follows the focused pane; zooming a pane does not mean leaving Multiview (`LiveTvPlayerScreen.kt:616–626,2059–2062`; `LiveTvGuideScreen.kt:328–333`; `MultiviewSessionCore.kt:9–17`; `MultiviewScreen.kt:449–453,605–605,685–689`).

| Region | Spec |
|---|---|
| Panes | 6 dp outside the pane layout, 4 dp per pane; neither when zoomed. Pane radius 12. Empty pane: **Add a channel**, then **OK to pick a channel** or **OK to pick a game**. Loading and failed panes have **Loading…** / **Stream unavailable**, and error retry/replacement copy. Focused current audio pane shows **Sound** and a volume icon; the label overlay has channel logo/name. Overlay hint is **Hold OK: full screen** or **Back: all panes** (`MultiviewScreen.kt:559–603`; `MultiviewDesign.kt:79,190–200,245–327`). |
| Floating controls | Top center. **MULTIVIEW**, layout selector, **Streams**, **Full screen** / **All panes**, **Exit**, and **Sound: Pn** / **Paused**. Controls and pane labels fade after 5 seconds of inactivity unless bar focus or picker keeps them up (`MultiviewScreen.kt:432–447,662–728`; `MultiviewUiPolicy.kt:115–118`). |
| Picker | Modern picker uses `MuiMultiview` pieces. Folded source header rows 38 dp; group 44; channel/stream 58; option 60; game 64. Channel number slot 30 and logo 36; optional live progress 3; playing triangle 20 (`MuiMultiview.kt:42–60,127–241`). |

Layout choices, in order: **1 screen · Full screen**; **2 screens · Side by side**; **2 screens · Stacked**; **3 screens · 2 on top, 1 wide below**; **3 screens · 1 wide on top, 2 below**; **3 screens · 1 big on the left, 2 right**; **4 screens · 2 × 2**; **4 screens · 1 wide on top, 3 below** (`MultiviewPicker.kt:1090–1100`).

Arrows move by pane geometry. Up at the edge moves to Streams; Down at the edge opens the focused pane picker. OK opens channel/game selection, or tries the next candidate for a failed game stream when available. Hold OK on occupied/failed pane zooms it. When zoomed, Left/Right cycle populated/failed panes, Up goes to controls, Down opens its picker, and Back returns to all panes (`MultiviewScreen.kt:465–473,605–655`; `MultiviewUiPolicy.kt:74–114`).

**What is easy to get wrong:** layout count and active audio are separate; opening a chooser must not make the release of the original OK zoom the pane underneath (`MultiviewScreen.kt:455–473,685–689`).

## Catch-up, local timeshift and recordings

**From source only.** Catch-up is a provider replay of a programme. Timeshift is a local pause/rewind buffer, or the stream's own rewind window for some sports feeds. A saved recording is not live, even though it uses the same player (`LiveTvOverlayMode.kt:313–323`; `LiveTvModels.kt:571–572,628–629,805–810`; `LiveTvPlayerScreen.kt:1504–1513,1529–1606`; `LiveTvPlaybackController.kt:2024–2039`).

| Mode | Timeline and controls |
|---|---|
| Ordinary live | Schedule start/end and minutes left; 5-second refresh while visible. No seek target unless the playback path can seek. Pause can switch the programme to the buffer path (`LiveTvPlayerScreen.kt:1517–1527,1608–1618,1663–1664`; `LiveTvPlaybackController.kt:2024–2039`). |
| Provider catch-up | Programme start/end, position and duration. A restart of a programme still airing marks the live point and stops the ready tint at the aired point. For finished programmes, no live marker. Refresh 1 second. **Go live** available; no Record control. Faster Catch-Up Skipping cache on, prefer HLS on by default (`LiveTvPlayerScreen.kt:1521–1556`; `LiveTvPlayerPanel.kt:166–179`; `LiveTvModels.kt:571–572,628–629`). |
| Local timeshift | Show scale still covers the whole programme, where possible, not just the buffer. At the live point the right label reads **Live**; behind live, it changes to the lag. A seekable full bar adds **Up to seek** beside the status. Red live marker, ready and played layers, `N behind live` when over 20 seconds behind. Default timeshift on, 10 minutes, **Rewind anytime** off; default playback buffer `normal`, adaptive live buffer off. Own-timeline live streams use their supplied rewind window; own-timeline replays use zero to duration (`LiveTvModels.kt:799–810`; `LiveTvPlayerScreen.kt:1559–1606`; `ModernPlayBar.kt:411–442,494–514`). |
| Saved recording | Elapsed labels from zero and duration, no live marker for a completed recording. Cast as **RECORDING**, not catch-up; hides Go live, Channels, Favorite, Multiview and Quick Channels. Detected breaks can be marked; Show/Detect/Auto-skip commercials default off (`LiveTvPlayerScreen.kt:279–284,1538–1556`; `ModernPlayBar.kt:206–210,238–243,430–432`; `LiveTvPlayerPanel.kt:169–179`; `LiveTvModels.kt:768–770`). |

Up from buttons grabs the seek line if eligible. Marker 16 dp when grabbed, 12 dp when just behind live. The 204 dp preview card is clamped to the lane, radius 12, 6 dp padding, thumbnail when available after the marker rests for 120 ms, timestamp and programme/status. **Left / Right to move · OK to jump there · Back to stay**. Left/Right are 10 s taps, then 30/60/120 s for repeats above 2/8/20. A long own-timeline replay can step 5/10 minutes above 40/60 repeats. OK commits, or toggles pause if the marker did not move. Back or Down cancels and returns focus to Play/Pause (`ModernPlayBar.kt:437–496`; `LiveTvPlayerScreen.kt:532–544,1060–1109`).

Outside the grabbed timeline, catch-up Left/Right and media skip schedule an actual jump after 700 ms without new seek input. A seekable shift instead moves by 10 s per arrow tap (repeat multiplier up to 12); Left when the banner is up or behind live, Right only behind live. Media skip moves a seekable shift by 30 s (`LiveTvPlayerScreen.kt:521–544,931–942,1229–1251`).

**What is easy to get wrong:** time left in a live programme is not a seek position. Turning off Progress bar cannot remove the seek line in replay/shift or while paused. Moving the marker on the Modern seek line is not yet seeking (`ModernPlayBar.kt:127,238–246`; `LiveTvPlayerScreen.kt:1078–1106`).

## Scores and game information

**From source only.** A confirmed game can use a game card in the poster slot, a score tag in the live header, a top-right score card while the full bar is open, a pinned strip while watching, and the **Game** drawer for details (`ModernPlayBar.kt:137–139,213,304–318`; `LiveTvPlayerScreen.kt:652–660,1373–1380,1480–1491,1899–1914`; `SportsPins.kt:49–112`).

| Layer | Spec |
|---|---|
| Inline score | 6 dp gap, Sports Card, radius 6; colour bands with abbreviations 10 sp black weight, score 11, period/status 10 sp bold, 1 × 14 dp divider. Requires matched event and scores not hidden (`SportsHost.kt:327–356`). |
| Corner card | 28 dp top and 36 dp right, width 330, height 80 for two sides or 64 otherwise. Status column 112 wide; team logo 26, name 12, score 19. Slides in/out with fade. It is not the pinned score (`LiveTvPlayerScreen.kt:1480–1491`; `SportsHost.kt:367–398`). |
| Game drawer | 1280-wide scale. Right, inset 24, width 470, radius 20, Panel 94%, padding 18, gap 12. Header radius 14, team logos 38, names 15 strong, score or `vs`. Tab pills 34 high, scrollable body, **Open full game page** button 40 high, navigation hint. Separate bottom-left pill says `[channel] · video keeps playing` (`SportsGamePanel.kt:213–235`; `MuiGamePanel.kt:59–132`). |

**Game** closes the play bar before opening the drawer. Tabs depend on actual data: **Live table** and **Events** where present, then available sport-specific panels. The empty area can say game details are loading or no more data. Left/Right switch tabs, Down/Up step among tabs, scroll body and full-page action; OK on that action leaves for the full game page. Back closes. **Pin score** is a toggle; pins are hidden while the full bar, browser, Sports strip or dialog covers the video. Hide scores defaults off; it suppresses the Game control and score reveal (`SportsGamePanel.kt:147–163,190–235`; `LiveTvPlayerScreen.kt:652–660,1153–1157,1373–1380,1899–1914`; `SportsModels.kt:351`).

**What is easy to get wrong:** do not show a generic score on every sports channel. The top-right card, pinned strip and game drawer have different availability and lifetimes (`SportsHost.kt:327–339,367–378`; `LiveTvPlayerScreen.kt:652–653,1373–1380,1480–1491`).

## Loading, buffering and errors

**Seen on a TV:** `r46-zap-banner.png` for **Loading…**. **From source only** for failure and no-channel states. Keep the status signal independent of the bar; r46 shows both at once (`LiveTvPlayerScreen.kt:1331–1361,1497–1502`).

| State | Spec |
|---|---|
| Initial/ongoing buffering | Do not show **Loading…** before buffering lasts 1.2 seconds. Clears when no longer buffering. Centered 18 sp regular, black 60%, radius 10, padding horizontal 18/vertical 10. Screenshot pill about 240 × 84 px, centered at x=960/y=540. Same treatment for **Nothing playing** and recording-start notice (`LiveTvPlayerScreen.kt:1331–1360`; `LiveTvComponents.kt:910–922`). |
| Reconnecting / exhausted | Center card: **Reconnecting… (attempt N)** while attempt ≤8; **Stream unavailable · press OK to retry** beyond that. Recording error: **Couldn't play this recording · press OK to try again**. Keep available reason underneath. Max width 760, outer pad 32, radius 12, black 65%, inner 20 × 12, 4 dp gap. Title white 18 sp semibold; reason white 80%, 15 sp up to six lines. OK retries in terminal/recording error. Auto reconnect and automatic backup default on (`LiveTvPlayerScreen.kt:1198–1203,1341–1349`; `LiveTvComponents.kt:1036–1069`; `LiveTvModels.kt:562–564`). |

**What is easy to get wrong:** the active Modern path has a delayed text pill, not the 46 dp accent spinner in `MuiPlayer.kt:340–346`. Loading does not imply user pause, and a video frame can remain visible under the status (`LiveTvPlayerScreen.kt:1331–1371`; `r46-zap-banner.png`).
