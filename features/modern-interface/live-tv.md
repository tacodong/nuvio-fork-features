# Live TV

Part of the [Modern Interface reference](spec.md). Read its units, colours and focus rules first.

## Top bar and entry

**Seen on a TV:** `r04-top.png`, `r06-topbar.png`, `r07-favorites-topbar.png`, `r14-channels.png`, `r14b-channels-playing.png`.

Switch between the time grid and a channel list without leaving Live TV. The tab you are on and the control that has focus are separate states. (`MuiLiveTv.kt:1121–1151`)

| Region | Source dimensions and placement |
|---|---|
| Frame | 28 dp side margins, 27 dp fallback top; the row is 50 dp high. With floating navigation, align the row to its center and inset after its edge. Guide leaves 4 dp at the bottom; Channels leaves 28 dp. `MuiLiveTv.kt:1115–1128`, `MuiKit.kt:285–288`, `MuiKit.kt:310–328`, `MuiKit.kt:350–351` |
| Tabs | Calendar `Guide`, then TV `Channels`, 10 dp apart. Button height 44 dp, icon 20 dp; named tab has 14 dp side padding, 8 dp from icon to 16 sp regular label. Selected tab keeps its label; inactive tab shows only the icon at rest. `MuiLiveTv.kt:1141–1144`, `MuiKit.kt:1200–1225` |
| Guide trailing controls | `Search` magnifier, `Guide tools` sliders, then clock 18 dp away. All cluster on the left; leave the preview's width plus 20 dp free at the right. `MuiLiveTv.kt:1105–1113`, `MuiLiveTv.kt:1145–1169` |
| Channels trailing controls | No magnifier in the bar. A flexible spacer pushes `Tools` and the clock to the right. `MuiLiveTv.kt:1145–1171` |
| Clock and status | Dim 15 sp regular. Local weekday, day, month, ` · `, time. `MuiKit.kt:358–359` Examples: `Tue 22 Dec · 7:50 PM` / `Tue 22 Dec · 19:50`. Guide drops the date below 205 dp of clock space, or below 395 dp with active filters. Accent filter status sits 14 dp after the clock, at 14 sp regular. `MuiLiveTv.kt:1093–1095`, `MuiLiveTv.kt:1151–1171` |

- OK selects the tab; coming up from the lists targets the active tab. Down from Channels goes to the selected group rather than an arbitrary item directly below. `MuiLiveTv.kt:1121–1144`
- Entry defaults: `Guide`, `Last group`, resume the last channel in preview when available. `Last used` remembers the tab on this TV; no last tab falls back to Guide. `LiveTvModels.kt:552–555`, `LiveTvModels.kt:589–598`, `MuiLiveTv.kt:207–221`, `LiveTvViewModel.kt:2457–2465`
- Short OK on another channel normally starts preview. OK on the playing channel goes full screen. `Preview window` off or `Open full screen on select` on goes straight there. These rules apply to both tabs. `MuiLiveTv.kt:621–632`, `LiveTvModels.kt:527`, `LiveTvModels.kt:555`
- Hold OK means 500 ms on the MUI focus controls. Hold Back with playback returns to it full screen; remote Play also does this and Stop stops playback. An unattended playing preview goes full screen after roughly two minutes, unless a modal is open, the window is unfocused or playback has an error. `MuiKit.kt:191–192`, `MuiLiveTv.kt:506–517`, `MuiLiveTv.kt:531–535`, `MuiLiveTv.kt:562–581`, `MuiLiveTv.kt:1754`

### What is easy to get wrong

- **Use the source dp and measure the capture separately.** `MuiScale` defaults to a 1200-wide canvas, but this Live TV screen asks for 1280. Scale also depends on the incoming bounds and Interface size. The captures give **1.416 px/dp** (see [spec.md](spec.md#units-and-scale)): 44 dp controls occupy 62 px and a 420 dp menu occupies 595 px. Do not reinterpret the source constants as 1200-canvas sizes. `MuiLiveTv.kt:490`, `MuiKit.kt:200–219`, `MuiKit.kt:288`, `MuiMenus.kt:184`
- On these captures the bar starts near x=148 px, the controls at y=43 px, and the right content edge is x=1880 px. The host rail is outside the browse layout; don't apply the 28 dp left inset after x=148 again. (`r04-top.png`, `r14-channels.png`; `MuiLiveTv.kt:1115–1128`)
- `MuiText(weight = …)` does not make the text bold. Look for `strong = true`; most labels in this section are regular. `MuiKit.kt:597–620`

## Guide

**Seen on a TV:** `r02-guide-moved.png`, `r03-guide-left.png`, `r04-top.png`, `r07-favorites-topbar.png`, with Tools over it in `r01-guide.png`.

The upper panel describes the highlighted listing. The preview plays the tuned channel. The grid below aligns every channel to a single horizontally moving time axis. `MuiGuide.kt:811–876`, `MuiGuide.kt:1170–1187`, `MuiGuide.kt:1864–1957`

### Information panel and preview

| Region | Source dimensions and placement |
|---|---|
| Header | 8 dp below the top bar. Info area 156 dp tall, or 104 dp with `Smaller top`. Parts separated by 20 dp, or 14 dp small. Leave 6 dp below it. If both info and preview are off, use only 4 dp. `MuiLiveTv.kt:1173`, `MuiGuide.kt:1818–1827`, `MuiGuide.kt:1962` |
| Left artwork | 2:3, fills the header height; 12 dp corners, Raised fallback. About 147×221 px in `r04-top.png`, consistent with 104×156 dp. Use the programme poster where available, then the listing image; use the channel logo or initials if absent or failed. Logo fallback is 54 dp tall, 40 small. `MuiGuide.kt:1828–1854`, `MuiKit.kt:887–917` |
| Text stack | 5 dp gaps, 3 small. Uppercase channel context: 22 dp logo, 8 dp gap, 13 sp Dim text. Order: optional number, channel, state (`ON NOW`, `EARLIER`, `LATER` or a day), optional playlist. Skip this separate line in small mode. `MuiGuide.kt:1857–1887`, `MuiGuide.kt:2213–2223` |
| Title and tags | 26 sp **bold**, 21 small. Show name, or channel name with no listing. To its right: `LIVE`, `NEW`, `CATCH-UP`, category when present and enabled; 11 sp regular, 5 dp corners, 7×2 dp padding. Normal tag gap 6 dp. In small mode tags are gone. `MuiGuide.kt:1889–1911` |
| Details and progress | Middle line: optional episode, time range, live `n min left`, category, small-mode channel and playlist, then available extra metadata. Use 15 sp, 14 small, Text at 82%. Live progress is 300×4 dp with 2 dp space above. `MuiGuide.kt:1912–1926` |
| Description | Last, Dim 14 sp or 13 small. Use all remaining whole lines at 1.3 times the type size; long text scrolls for reading. A continuous channel can have an about/description even without listings. `MuiGuide.kt:1928–1940` |
| Right preview | Black 16:9, 14 dp corners. Align its **bottom** to the info area; let the larger preview rise into the top bar. Width = `(header height + 36 dp) × 16/9` with artwork, or `(header height + 50 + 8 dp) × 16/9` without it. Normal with artwork: about 341×192 dp. `MuiLiveTv.kt:1101–1113`, `MuiGuide.kt:1944–1950` |

- `r04-top.png`: preview approximately x=1397–1880, y=69–341 px, or 483×272 px. The poster starts at y≈120 px and shares that bottom edge. The hero text describes a future listing in `r02-guide-moved.png` while the preview keeps playing. `MuiGuide.kt:1864–1874`, `MuiGuide.kt:1944–1957`
- Without a selection the panel can say `Move over a show to see it here`. Source can put a 12 sp `number channel · Playing` label at bottom-left of the normal preview; it is not apparent over the live picture in the captures. `MuiGuide.kt:1857–1862`, `MuiGuide.kt:1952–1957`, `MuiLiveTv.kt:641–660`
- `Smaller top` is not literally just one line. It removes the separate channel line and tags, shrinks the title and preview, and still allows metadata and description. `MuiGuide.kt:1821–1827`, `MuiGuide.kt:1877–1940`

### Ruler and row count

| Part | Source dimensions and placement |
|---|---|
| Ruler | 46 dp high, 42 small. Day name is anchored over the channel column; 14 dp leading, 40 dp trailing allowance, 6 dp bottom. `Today` or a date, **bold** 15 sp normally; tighter dates can shorten, wrap or shrink to 9 sp. `MuiGuide.kt:778`, `MuiGuide.kt:818–825`, `MuiGuide.kt:2184–2208` |
| Tick labels | Every 30 minutes. Dim 15 sp, offset 22 dp before the time coordinate and 8 dp up from the bottom; hide normal labels within 40 dp of now. Midnight has its own 13 sp label in an 8 dp Focus/accent capsule. `MuiGuide.kt:116`, `MuiGuide.kt:840–867` |
| Now | Actual clock text, not `NOW`. White 15 sp regular on Live, 8 dp radius, 10×2 dp padding; begins 28 dp before now's snapped minute coordinate. A separate 2 dp Live line covers the listings viewport at the fractional-minute coordinate. `Show now line` defaults on and affects the line, not the clock pill. `MuiGuide.kt:811`, `MuiGuide.kt:870–873`, `MuiGuide.kt:1198–1203`, `LiveTvModels.kt:737` |
| Time scale | Use `(measured Guide width − channel column) / 195` dp per minute, clamped to 3.4–6.5. Fallback 5.5 dp/min. About 3 h 15 min across when the groups are closed; the open groups take space away from the visible timeline without compressing all the cells. `MuiGuide.kt:116–119`, `MuiGuide.kt:195–211`, `MuiGuide.kt:773–811` |
| Rows | 64 dp pitch, with 4 dp top/bottom inside each cell. Keep rendering to the bottom, including the partial next row and edge fades. `MuiGuide.kt:119`, `MuiGuide.kt:881–884`, `MuiGuide.kt:1694–1696`, `MuiGuide.kt:2226–2250` |

- Measured: `r04-top.png` first full row starts at y=420 px; next at y=511 px. The fill is 79 px tall (56 dp), pitch 91 px (64 dp). There are **7 complete rows plus part of the eighth**. `r03-guide-left.png` has the same 91 px pitch, but its grid is 6 px higher in this capture. `MuiGuide.kt:119`, `MuiGuide.kt:881–884`, `MuiGuide.kt:1695`
- Row count is a result of height, not an item limit. At the measured scale, 52 dp less header and 4 dp less ruler for `Smaller top` add about 79 px: expect **8 complete rows** at comparable framing. With both info and preview off, about **9 complete rows**; more may fit at other sizes. These alternate counts are computed, not captured. `MuiGuide.kt:778`, `MuiGuide.kt:1818–1826`, `MuiGuide.kt:1962`
- In `r04-top.png` half-hour labels are spaced about 176 px (≈124 dp). The short flat now pill and the line can appear slightly off-center from each other. Don't shift each row independently to make those centers match. `MuiGuide.kt:848–873`, `MuiGuide.kt:1198–1203`

### Group column

| Part | Source dimensions and treatment |
|---|---|
| Width | Find longest group name at 17 sp, plus 56 dp and optional 39 dp for icons/46 dp for counts. Clamp to 210–330 dp, ignoring the search entry. Animate to/from zero in 220 ms; leave 10 dp at the right inside the column. `MuiGuide.kt:753–775`, `MuiGuide.kt:1997–2002` |
| Search | `Search...` is at the ruler's height. 40 dp high, 14 dp corners/side padding, 20 dp magnifier, 10 dp gap, 16 sp Dim or Text. `MuiGuide.kt:2021–2035` |
| Group tile | 64 dp pitch, 4 dp vertical and 2 dp horizontal inset, 14 dp corners and horizontal padding. Sheer at rest, accent tinted for selected, Focus when focused. Selected and focus are not interchangeable. `MuiGuide.kt:2088–2114` |
| Tile contents | Icon or flag in 24 dp slot with 15 dp gap, name 17 sp, optional Dim lock at 15 dp and count 16 sp. Built-ins use star/history/grid. Countries may use flags; otherwise use the category icon. `MuiGuide.kt:2117–2142`, `MuiLiveTv.kt:1400–1413`, `MuiFlags.kt:27–132` |
| Playlist heading | Same pitch. Chevron, 10 dp gap, uppercase 14 sp regular name, then Dim count or `•` when collapsed over the selected group. Transparent at rest. `MuiGuide.kt:2159–2173` |

- Order: `Search...`, `Favorites`, `Recents`, `All channels` when enabled, then playlist headings and groups as applicable. Favorites/Recents/All are on by default, as are icons, counts and grouping by playlist. Counts and icons are not visible on the plain group tiles in `r03-guide-left.png` even though the playlist heading still has a count; don't use that capture to infer defaults. `MuiGuide.kt:2021–2065`, `MuiLiveTv.kt:1701–1713`, `LiveTvModels.kt:533–534`, `LiveTvModels.kt:588–594`, `LiveTvModels.kt:721`
- Right returns to listings. Left from a group goes up to Search first; Left from Search goes toward app navigation. OK picks a group; on a playlist heading it collapses/expands it. Hold OK opens the corresponding options. A 350 ms focus dwell previews an eligible group; locked groups need intentional selection and PIN. `MuiGuide.kt:1997–2024`, `MuiGuide.kt:2046–2073`, `MuiGuide.kt:2088–2099`, `MuiLiveTv.kt:617–620`, `MuiLiveTv.kt:724–734`
- `r03-guide-left.png`: Search x=148–578 px, group fill about x=151–575, channel starts x=592. This fits a 313 dp group allocation at the captured scale. The group list stays accessible when the grid has settled empty. `MuiGuide.kt:755–775`, `MuiGuide.kt:2000–2025`

### Channel column

| Part | Source dimensions and treatment |
|---|---|
| Width | 26% of the whole measured Guide, clamped 190–330 dp. Detailed: 34%, clamped 230–420 dp. Fallback 313 dp. Names off: build width from enabled slots (30 dp base, 56 number, 92 logo, 44 markers, 52 quality), min 90 dp. `MuiGuide.kt:118`, `MuiGuide.kt:195–211`, `MuiGuide.kt:1392–1396` |
| Row | 12 dp clearance at right, 14 dp corners, inner padding 8 dp left/10 right. Transparent at rest; Card behind the channel of the selected listing. Focus fill when on the name itself. The playing channel has a separate accent outline if enabled (default on), unless the name itself is focused. `MuiGuide.kt:1320–1340`, `LiveTvModels.kt:524–525` |
| Number/logo/name | Named rows: 66×44 dp logo, 13 dp gap, 17 sp name and optional 15 sp number below. Two-line names use 16 sp with number in a 46 dp side slot. Names off: 92×46 dp logo, optional 56 dp number slot. Fit the logo, don't crop; missing art uses initials. `MuiGuide.kt:1343–1366`, `MuiGuide.kt:1392–1393`, `MuiKit.kt:887–917` |
| Detailed row | Same pitch. Use 16 sp main line and 13 sp Dim subline. A recognized numbered feed can put the matchup above the feed label; a trailing parenthesized station moves onto the subline. Append number to subline with ` · ` when enabled. An unrecognized name is left alone. `MuiGuide.kt:1353–1359`, `LiveTvGuideScreen.kt:3110–3118` |
| Right markers | Fixed slots: Star for favorite, history for catch-up (16 dp each plus 6 dp), then quality (46 dp plus 6 dp). Badge is 12 sp regular, 5 dp corners, 1 dp outline; Text on selected row, otherwise Dim. Known playback quality takes precedence over a hint from name/group. `MuiGuide.kt:1370–1406`, `MuiLiveTv.kt:1547–1554` |

- Default is names, logos, numbers and quality on; detailed and two-line names off. The screenshots show detailed formatting, no channel numbers and a roughly 572 px painted channel row, consistent with the wider detailed column minus its right clearance. `LiveTvModels.kt:519–526`, `LiveTvModels.kt:642`, `MuiGuide.kt:198–209`, `MuiGuide.kt:1324`, `r03-guide-left.png`, `r04-top.png`

### Programme cells and moving in time

| State | Look and action |
|---|---|
| Any real listing | Position by start time. Width = clipped whole minutes × scale minus 4 dp, min 28 dp. Then inset 3 dp on each side, 4 dp vertically. 14 dp corners, 16 dp text inset, 17 sp regular title. `MuiGuide.kt:1144–1148`, `MuiGuide.kt:1694–1716`, `MuiGuide.kt:1731–1747` |
| Current | Accent at 14% over the backdrop if not focused. Bottom progress 3 dp in accent, stopping at the now line. OK tunes the channel. `MuiGuide.kt:1150–1166`, `MuiGuide.kt:1179–1187`, `MuiGuide.kt:1708–1729` |
| Future | Sheer, Text title. OK opens show menu; focus alone doesn't tune or move the player. `MuiGuide.kt:1170–1187`, `MuiGuide.kt:1708–1709`, `MuiGuide.kt:1745–1747` |
| Finished | Sheer, Dim title, no progress. If replayable, 16 dp replay icon before title, OK plays the archive. Otherwise OK opens the menu. Hold OK opens the show menu either way. `MuiGuide.kt:1150–1152`, `MuiGuide.kt:1179–1187`, `MuiGuide.kt:1738–1747` |
| Tags and second line | Title markers become `LIVE`, then `NEW`, as applicable. Live marks can appear on **future** cells; they aren't the same as currently airing. 11 sp tags in tinted 5 dp chips; title yields space to tags. Optional range is 13 sp Dim only above 64 dp width. The `Show program times` model default is off, but ranges are visible in the captures. `MuiGuide.kt:1153–1163`, `MuiGuide.kt:1648–1654`, `MuiGuide.kt:1745–1764`, `LiveTvModels.kt:535–539` |
| Focus | Focus fill plus standard ring and leading emphasis. Unfocused labels ellipsize. A clipped title shifts right to remain readable up to its available room. Focused marquee waits 1.2 s; held Left suppresses it while moving. `MuiGuide.kt:1694–1705`, `MuiGuide.kt:1718–1729`, `MuiGuide.kt:1734–1764` |
| No data | Whole empty row: one viewport-spanning cell with the channel name, usually Dim; continuous channels keep normal text. OK tunes, hold OK opens channel options. Interior gaps longer than a minute: separate dim `No information` blocks (label only above 90 dp, skip block at ≤8 dp). `MuiGuide.kt:1110–1140`, `MuiGuide.kt:1659–1666` |
| Channel-name schedule | Synthesized event listing uses its schedule note, not real guide times/tags or replay/progress. OK tunes; menu can't record or remind from this synthetic listing. `MuiGuide.kt:1149–1163`, `MuiGuide.kt:1179–1187`, `MuiGuide.kt:1234–1239`, `MuiGuide.kt:1262–1286` |

- Enter near the current listing's start, snapped to its half hour. Cap the lookback at two hours and try to leave at least 15 minutes to now's right. A different day opens at local midnight. `GuideTimeline.kt:11–23`, `MuiGuide.kt:212–231`
- Up/Down carry a time anchor across channels, preferring the listing covering that time, otherwise the nearest. Do not slide time sideways merely because the next programme starts at another time. Tap at either row-list end wraps. A hold stops at the end; staying on the first row for over 400 ms of held repeats goes up to tabs. CH+/CH− and Page Up/Down jump eight channels. `MuiGuide.kt:917–945`, `MuiGuide.kt:985–1033`
- Left/Right choose adjacent listings; scroll as needed to expose focus. FF/Rewind jump about two hours. A tap Left from live goes toward groups; holding Left can enter a replayable past and starts at a 250 ms repeat pace from live. `Browse by channel name` (off) inserts a channel-name focus stop before groups. Past bounds use kept guide hours and replay availability; defaults are 24 h kept and 3 days ahead. `MuiGuide.kt:904–915`, `MuiGuide.kt:945–983`, `MuiGuide.kt:1439–1474`, `MuiGuide.kt:1514–1534`, `GuideTimeline.kt:81–94`, `LiveTvModels.kt:559–560`, `LiveTvModels.kt:733`
- Back from another day or distant time returns to live on that row. Back again from live opens groups. With name browsing on, Back can go to the channel name first. `MuiGuide.kt:718–752`

### What is easy to get wrong

- `r02-guide-moved.png` shows a **focus move within the viewport**, not a new timeline page: compare ruler and now-line positions with `r04-top.png`. `r07-favorites-topbar.png` shows real horizontal clipping on the first cell. Do not recenter on every Right. `MuiGuide.kt:878–880`, `MuiGuide.kt:973–981`, `MuiGuide.kt:1748–1758`
- Keep playing, highlighted channel, highlighted programme, on-now, title `LIVE`, and archive availability separate. The highlighted listing can be future while playback stays live. `MuiGuide.kt:1150–1187`, `MuiGuide.kt:1320–1337`, `MuiGuide.kt:1864–1874`
- The no-data bars in `r03-guide-left.png` look square at the left where they hit the viewport. The source still builds a rounded cell; the long cell is clipped, not a separate square tile design. `MuiGuide.kt:1080–1082`, `MuiGuide.kt:1110–1127`, `MuiGuide.kt:1694–1717`

## Channels

**Seen on a TV:** `r14-channels.png`, `r14b-channels-playing.png`.

Browse categories and channels without a time grid. The right card is about the **playing** channel, not the focused row. `MuiLiveTv.kt:1206–1367`

| Part | Source dimensions and treatment |
|---|---|
| Three panels | Start 29 dp below bar, finish at 28 dp bottom margin. Left/middle/right weights 260:458:387, nominal 17 dp gaps, Card radius 26 dp. Measured x spans: 148–544, 568–1266, 1290–1880 px; y≈150–1040 px. `MuiLiveTv.kt:1117`, `MuiLiveTv.kt:1173`, `MuiLiveTv.kt:1206–1219`, `MuiLiveTv.kt:1255–1257`, `MuiLiveTv.kt:1361–1368`, `MuiKit.kt:271` |
| Left | `Search...`, built-in groups, playlist headings, groups. List inset 8 dp sides, 7 top, 40 bottom; 48 dp tiles with 5 dp gaps and 14 dp corners. Selected tint and leading accent stay when focus leaves. Name 17 sp; count 16 sp Dim. `MuiLiveTv.kt:975–977`, `MuiLiveTv.kt:1217–1251`, `MuiLiveTv.kt:1428–1474` |
| Middle | 8 dp sides, 6 top, 40 bottom; 52 dp tiles with 3 dp gaps, 14 dp corners and horizontal inset. Channel number 16 sp in 57 dp, logo 42 dp with 15 dp gap, name 17 sp, on-now name 15 sp Dim. Current-show `LIVE`/`NEW` follow the title. A Dim history icon sits by catch-up channels; right edge can show Star, playing bars, then quality. `MuiLiveTv.kt:1331–1358`, `MuiLiveTv.kt:1495–1554` |
| Right video | 12 dp card inset; black 16:9 well, 14 dp corners. Source adds a top-left LIVE tag and bottom-right resolution when available; not apparent over the video in the captures. Measured video x≈1307–1863, y≈167–480. `MuiLiveTv.kt:1568–1578`, `MuiLiveTv.kt:641–660` |
| Right on now/next | 14 dp below video. Start time 15 sp in 75 dp left slot, then `LIVE` or `NEXT`. Title 17 sp; category/channel or category alone at 14 sp Dim. Now has 4 dp progress and `n min left`. Next is Dim and separated by a 1 dp Line beginning under the title column with 14 dp space each side. These titles are **not** bold. `MuiLiveTv.kt:1586–1631` |
| Footer | Bottom-aligned `Hold OK for channel options`, optional `Past shows · n days`, then `Options`. Action pills 42 dp high, with 12 dp gaps. Days clamped to 1–14. The hint can be severely truncated when both pills fit, as in `r14b-channels-playing.png`. `MuiLiveTv.kt:1633–1643` |

- Left from channels targets the current category and centers it; OK on a category enters its channels. Up/Down wrap on a tap at an end; Up held at first row for over 400 ms of repeats moves to tabs. CH+/CH− and Page Up/Down move eight channels. `MuiLiveTv.kt:1210–1247`, `MuiLiveTv.kt:1255–1322`
- Focus is not playing: a playing row has tinted fill and animated bars; the highlighted row has Focus and leading emphasis. Hold OK on a row opens its options; the right-card `Options` is for the playing channel. `MuiLiveTv.kt:1341–1353`, `MuiLiveTv.kt:1363–1367`, `MuiLiveTv.kt:1495–1542`
- No playing channel: `Pick a channel to watch`, then `OK plays it here. OK again opens it full screen.` No footer. Tuned without data: channel name, then `No guide for this channel`; keep footer. If next exists but current does not, keep the next section. `MuiLiveTv.kt:1578–1634`

### What is easy to get wrong

- `Detailed rows` only changes Guide rows. On Channels, hiding names promotes the on-now title to the first line (or falls back to the name if no listing). `Two-line names` wraps only where there is no current title. `MuiGuide.kt:1353–1366`, `MuiLiveTv.kt:1522–1537`
- The code reserves the right card and its black video well even with `Preview window` off; that setting changes video placement and what OK does, not the three-panel weights. `MuiLiveTv.kt:621–624`, `MuiLiveTv.kt:642–660`, `MuiLiveTv.kt:1361–1368`, `MuiLiveTv.kt:1568–1577`

## Search

### Search channels

**Seen on a TV:** `r13-search-dialog.png`.

| Part | Source dimensions and treatment |
|---|---|
| Modal | Centered Panel over Scrim, 520 dp wide, 22 dp corners and 28 dp padding. `Search channels` is 22 sp regular. The capture shows the card about 736 px wide, centered over the content, with the Android TV keyboard overlapping its lower half. `MuiMenus.kt:306–320`, `MuiLiveTv.kt:737–745` |
| Field and buttons | 16 dp below title; Card field, 14 dp corners, 16 dp inset. Single line, white text/cursor at 20 sp. 18 dp after field, then `OK`, `Cancel`, 12 dp apart. `MuiMenus.kt:320–340` |

- Open from Guide's top magnifier or either list's `Search...` row. Field starts focused, with current query if any. Keyboard Done or OK applies; blank clears search. Cancel/Back dismisses without applying. Channels jumps to the search group on submit. `MuiLiveTv.kt:605`, `MuiLiveTv.kt:737–745`, `MuiLiveTv.kt:1145–1148`, `MuiLiveTv.kt:1241–1246`, `MuiGuide.kt:2021–2035`, `MuiMenus.kt:306–340`
- **What is easy to get wrong:** the Android keyboard and its `Press and hold … to speak` message are not an app-drawn search screen. A mouse/keyboard port can use native text input without cloning that IME. `MuiMenus.kt:322–334`; `r13-search-dialog.png`.

### App search from Live TV

**From source only.** Tools `Search...` and the remote Search key open app-wide Search with Guide as the origin; they do not open the channel prompt. The starting tab is `Live TV` by default for this origin. `MuiLiveTv.kt:537–541`, `MuiLiveTv.kt:838–842`, `MuiSearch.kt:62–91`

- Search can offer `Live TV`, `Movies & Series`, `On Demand` subject to enabled features; its own gear opens `Search settings`. The settings include `Search from the guide opens on`, `Search from On Demand opens on`, `Live TV results look` (`Posters`, `Cards`, `List`), `Search Results Order`, and `Preview Channels Behind Search`. These are not Live TV display tiles. `MuiSearch.kt:69–91`, `MuiSearch.kt:151–194`, `MuiSearch.kt:263–299`
- **What is easy to get wrong:** two entry points with the same magnifying-glass icon can go to different searches. Preserve the distinction. `MuiLiveTv.kt:537–541`, `MuiLiveTv.kt:737–745`, `MuiLiveTv.kt:838–842`

## Drawers and menus

### App side menu

**Seen on a TV:** `r12-sidemenu.png`.

The app navigation rail is on the left, not in the right Tools drawer. On the capture it is 144 px collapsed, 392 px expanded, and overlays/dims the Guide without pushing or reflowing the grid. The visible order is profile slot, `Home`, `Search`, `Library`, `Calendar`, divider, `Live TV`, `Sports`, `On Dema...` (truncated `On Demand`), `Settings` near the bottom. The active `Live TV` row stays marked. Menu membership/order are configurable; this is the capture's order, not a hard-coded list. `MainActivity.kt:2586–2587`, `LiveTvModels.kt:650–675`

Short Back in browse opens app navigation when available; Guide consumes Back first to return to now or groups. Left from Guide Search can also reach the menu. `MuiLiveTv.kt:379`, `MuiGuide.kt:732–752`, `MuiGuide.kt:2008–2017`

**What is easy to get wrong:** the selected page remains visible underneath; do not replace the Guide with a second full-page list. The host rail does not share the Live TV dp scale. (`r12-sidemenu.png`; `MainActivity.kt:2586–2587`, `MuiLiveTv.kt:490`)

### Right menu frame and Tools

**Seen on a TV:** `r01-guide.png`, `r06-topbar.png`, `r08-tools.png`.

| Part | Source dimensions and treatment |
|---|---|
| Drawer | Full-height right Panel over Scrim. Menu 420 dp, wide variant 610 dp; 22 dp side padding, 30 dp top/bottom. Measured Tools x=1325–1920 px. `MuiMenus.kt:175–188` |
| Header | 6 dp extra side inset, optional 48 dp logo with 18 dp gap, 22 sp title and 16 sp Dim subtitle, 46 dp close target, 18 dp gap before list. `MuiMenus.kt:189–206` |
| Actions | Vertically stacked with no inter-row gap, 14 dp corners; 18 dp horizontal/13 vertical padding. 19 sp label, 14 sp Dim hint; optional 22 dp icon with 20 dp gap. Normal row clear, Focus/Raised treatment when highlighted; check marks indicate selected actions. `MuiMenus.kt:208–263` |

`Live TV` / `Tools` list, in order (`MuiLiveTv.kt:831–849`):

1. `Search...` — `Channels, shows and On Demand`
2. `Live TV display` — `Groups, channels, guide and look`
3. `Live TV settings`
4. `Recordings`
5. `Multiview`
6. `Refresh playlists and guide`

OK invokes a row; Back or × closes and restores Tools focus. Focus starts on the first action unless another initial action is requested. **What is easy to get wrong:** `r01-guide.png` is a Tools capture, not an unobstructed first Guide frame. `MuiMenus.kt:143–184`, `MuiLiveTv.kt:831–849`

### Show menu

**Seen on a TV:** `r02-guide-moved.png` shows the underlying future selection; `r05-show-menu.png` shows its open drawer.

The header is the clean show title, then `channel · start – end` with day before start when applicable. Open by holding OK on a listing, or with short OK on a future or non-replayable past listing. Use the shared menu frame. `MuiGuide.kt:1179–1187`, `MuiGuide.kt:1233–1248`

| Order | Conditional label and action |
|---|---|
| 1–2 | `Watch now` for live/no listing, then `Watch from the start` if the feed can restart/replay. Replay failures can say `This channel can’t replay that`. `MuiGuide.kt:1233–1259` |
| 3–4 | `Program info`, then `Fix Match` for a matchable real listing. `MuiGuide.kt:1262–1266` |
| 5–7 | `Record` or `Cancel recording` if not ended; `Record series` or `Stop recording series` for a real non-placeholder; `Record new episodes only` if no series rule. `MuiGuide.kt:1267–1279` |
| 8–9 | `Remind me` / `Cancel reminder` for a future listing; contextual Calendar bell row, e.g. `Ring the bell: follow this show` with `Off` when not followed. `MuiGuide.kt:1281–1289`; `r05-show-menu.png` |
| Last | `Channel options`. `MuiGuide.kt:1291` |

**What is easy to get wrong:** the future sample starts at `Program info`, not `Watch now`. Back restores the cell; opening a child hands focus to it instead of flashing focus back on the grid. `MuiGuide.kt:1230–1265`, `MuiLiveTv.kt:755–771`

### Channel options

**Seen on a TV:** `r15-channel-options.png`. Use the shared right menu with channel title, optional logo and `Channel n` subtitle. Open by holding OK on a channel row or empty Guide cell, from the show menu, via Menu/Info on remote, or via the Channels preview footer. `MuiMenus.kt:431–437`, `MuiGuide.kt:1127`, `MuiGuide.kt:1291`, `MuiLiveTv.kt:543–549`, `MuiLiveTv.kt:1352–1367`

| Order | Labels (omit inapplicable rows) |
|---|---|
| Favorites and recording | `Add to favorites` / `Remove from favorites`; `Remind me` / `Cancel reminder` with upcoming title if one exists; `Add to Multiview`; `Record`; `Schedule a recording…` / `Pick a time, once or on repeat`; restart action when supported. `MuiMenus.kt:439–454` |
| Watch | `Watch full screen`; `Choose stream` if multiple feeds; `Past shows` for catch-up (`Replay a show that already aired`). `MuiMenus.kt:457–466` |
| Programme | `Program info`; `Find and stream in Nuvio`; `Fix Match` if supported; contextual Calendar/record-series actions including `Record series` / `Stop recording series` and `Record new episodes only`; `Schedule a recording` if there is an upcoming show. `MuiMenus.kt:468–495` |
| Manage | `Remove from recently watched`, `Remove from this group`, `Copy to group`, `Copy several to group`, `Remove copy from this group`, `Hide channel`, `Hide group “…”`, `Manage visibility` (`Choose which channels of this category show`), as applicable. `MuiMenus.kt:498–515` |
| Order and metadata | `Move channel up`, `Move channel down`, `Move to the top`, `Move to the bottom`, `Sort by name (A–Z)` where applicable. `Rename`, `Assign EPG` (`Pick the guide for this channel`), `Change logo`, `Change channel number`, `Reset EPG` (`Back to the automatic match`), `Update playlists and EPG` / `Updating playlists and guide…`, `Live TV settings`. `MuiMenus.kt:516–532` |

**What is easy to get wrong:** passing a listing from the show menu can change which show the actions are about. Otherwise use the present non-placeholder listing or the upcoming one. Closing restores channel focus. `MuiMenus.kt:468–475`, `MuiLiveTv.kt:714–722`

### Group and playlist options

**From source only.** Hold OK on a group for the shared drawer titled with the group and subtitled `Category options`. Hold OK on a playlist heading for its own drawer. `MuiGuide.kt:2046–2062`, `MuiLiveTv.kt:1230–1246`, `MuiCategoryOptions.kt:181–185`, `MuiLiveTv.kt:799–827`

| Order | Group drawer labels (conditional) |
|---|---|
| First | `Clear recently watched` in Recents; `Add to favorite categories` / `Remove from favorite categories` for ordinary groups; `Pick favorites` (`Star several channels at once`); `Rename category`. `MuiCategoryOptions.kt:186–197` |
| Order | `Move category up`, `Move category down`, `Move to the top`, `Move to the bottom`, then `Sort categories`. Move actions stay open. Hints can say `Position n of n`, `Already first`, `Already last`. `MuiCategoryOptions.kt:177–179`, `MuiCategoryOptions.kt:198–209` |
| Manage | `Copy channels to group` (`All channels of this category`), `New group`, `Manage visibility` (`Choose which categories show`), `Group duplicate channels` (`On`/`Off`, default Off), `Remove parental lock` / `Lock with PIN` when parental controls are available, `Hide category`, `Delete group` for custom groups. `MuiCategoryOptions.kt:210–226`, `LiveTvModels.kt:602`, `LiveTvModels.kt:635–638` |

Playlist options start with `Rename playlist`; add-on playlists also offer `Guide matching: On` / `Guide matching: Off` and `Update now`. **What is easy to get wrong:** do not put playlist heading actions on ordinary categories, or treat `Delete group` as deletion of its channels from playlists. `MuiLiveTv.kt:799–827`, `MuiCategoryOptions.kt:137–142`

### Programme information

**From source only.** There are two paths with the same row label.

- **Show menu → `Program info`:** a 640 dp `LiveDialog` with a 24 sp regular title (two lines max), 12 dp gaps, 16 sp readable description (up to ten lines), then `Close` initially focused. Up/Down scroll the description in 56 dp steps. Missing text: `No description available.` `MuiLiveTv.kt:767–769`, `MuiGuide.kt:1297–1312`, `LiveTvComponents.kt:680–707`
- **Channel options → `Program info`:** a 680 dp `MuiDialogFrame` (22 dp corners, 28 dp inset, 22 sp title with 15 sp Dim subtitle). Tags can include `LIVE`, `CATCH-UP`, category and time; description 16 sp, people 14 sp Dim. No listing: `No information`, then `Close`. `MuiMenus.kt:550–560`, `MuiProgramInfoDialog.kt:66–99`, `MuiDialogs.kt:57–80`
- Its action row uses 46 dp pills in a wrapping row with 10 dp gaps: `Watch` if not past; restart where allowed; `Play from archive` when available; `Remind me` / `Cancel reminder` for upcoming; `Record`, `Record series` / `Stop recording series`, `Record new episodes only` where applicable; `Find & stream in Nuvio`; `Close`. `MuiProgramInfoDialog.kt:100–132`
- **What is easy to get wrong:** the Guide description dialog is not the rich channel-info dialog. Don't add playback or recording buttons to the former. `MuiLiveTv.kt:755–769`, `MuiGuide.kt:1303–1309`, `MuiMenus.kt:553–560`

### Past shows

**From source only.** Open via catch-up Channel options or `Past shows · n days` in Channels. The replay drawer is 560 dp; title `Past shows`, subtitle channel name and `catch-up n days`. The body owns its own scrolling. `MuiLiveTv.kt:747–752`, `MuiLiveTv.kt:1636–1640`, `MuiMenus.kt:465–466`, `MuiChannelExtras.kt:94–110`

| Part | Source dimensions and treatment |
|---|---|
| Day strip | `Today`, `Yesterday`, or date. 34 dp pills, 6 dp gaps, selected day emphasized. `MuiChannelExtras.kt:73–82`, `MuiChannelExtras.kt:111–122` |
| Entries | 54 dp high, 12 dp corners, 14 dp side inset, 4 dp vertical gap. Time 14 sp Dim in an 80 dp slot; then title, optional `NEW`, duration and replay icon. `MuiChannelExtras.kt:124–143`, `MuiChannelExtras.kt:169–193` |

`Loading past shows…` while fetching; `No past shows to replay` if empty. Footer: `OK: play it from the start · Hold OK: record or find it · ▲ / ▼ through the days`. Hold opens `Watch from the start`, `Record`, `Find in Nuvio` where offered. Back closes the current layer. **What is easy to get wrong:** history is limited to replays the feed can provide, not every finished grid cell. `MuiChannelExtras.kt:57–69`, `MuiChannelExtras.kt:103–111`, `MuiChannelExtras.kt:131–163`

### Fix Match

**From source only.** Correct the title associated with a programme, not which EPG is assigned to the channel. From Guide it goes through `GuideFixMatch` and uses the Modern picker; channel options also uses the match dialog. `MuiLiveTv.kt:770–771`, `LiveTvGuideScreen.kt:6046–6063`, `MuiMenus.kt:478`, `FixMatchDialog.kt:56–73`

| Part | Source dimensions and treatment |
|---|---|
| Frame and fields | 640 dp `Fix match` panel. Scope/current-title context, then `Name, IMDb ID (tt…) or TMDB link`, `Year` (110 dp, at most four digits), 10 dp apart. 14 dp Card field corners; 16×13 dp inset. `MuiFixMatch.kt:90–102`, `MuiFixMatch.kt:164–182` |
| Type and submit | `All`, `Shows`, `Movies`, `Search`; 38 dp pills, 8 dp apart. Search/keyboard Done submits. `MuiFixMatch.kt:99–112` |
| Results | 470 dp list with 8 dp gaps. Card/Focus with radius 14 dp, 10 dp padding, 48×72 dp poster with radius 6 dp, 14 dp gap to text. `Show`/`Movie` metadata and `Current` if already matched. `MuiFixMatch.kt:119–150` |
| Footer | `Back to Automatic` only if a fix exists, then `Cancel`; 42 dp pills and 10 dp gap. `MuiFixMatch.kt:154–157` |

- Starts from the current fix or cleaned title. A strong type hint can preselect Shows or Movies; for a series no year is prefilled. OK on result saves it, then returns. `Back to Automatic` removes the fix; Cancel/Back does neither. `LiveTvGuideScreen.kt:6046–6063`, `MuiFixMatch.kt:123–157`
- States: `Searching…`; `Nothing found. Try a shorter name, change All / Shows / Movies, clear the year, or paste the IMDb ID.` **What is easy to get wrong:** don't silently replace metadata as the focus moves. Commit only on picking a result. `MuiFixMatch.kt:113–127`

## Live TV display

**Seen on a TV:** Guide page in `r09-display1.png`, `Groups & channels` in `r10-display-groups.png` and `r10b-display-groups-all-on.png`, `Look & filters` in `r11-display-look.png` with every background in `r11-background-*.png`. **From source only:** the two subpages.

`Live TV display` / `Changes show behind as you go`. Open from Tools. This is a 620 dp wide full-height Panel; the capture measures 878 px, starting at x=1042. No Apply step. It opens on Guide from Guide, Groups & channels from Channels. `MuiGuideDisplay.kt:193–217`, `MuiLiveTv.kt:773–775`, `MuiLiveTv.kt:843`

| Part | Source dimensions and treatment |
|---|---|
| Frame | 22 dp horizontal, 28 dp vertical padding; header extra 6 dp sideways, title 22 sp, note 16 sp Dim, close 46 dp. 16 dp below header with 6 dp extra scroller room. `MuiGearPanel.kt:58–84` |
| Tabs | `Groups & channels`, `Guide`, `Look & filters`. 36 dp high, gaps 6 dp, then 10 dp below. Selected text is bold; other tab labels regular. `MuiGuideDisplay.kt:238–247`, `MuiKit.kt:819–861` |
| Tiles | Two equal columns, 8 dp gaps both ways, 58 dp tall, 12 dp corners and horizontal padding. Raised at 70%, standard focus. Label 14 sp; note 12 Dim; choice 13 sp and `›`. All regular. Screenshot tile height ≈82 px. `MuiGuideDisplay.kt:54–90`, `MuiGuideDisplay.kt:168–180` |
| Switch | 40×22 dp, 16 dp thumb inset 3 dp. Accent/onAccent when on, Track/Text when off. `MuiGuideDisplay.kt:65–70` |
| Dropdown | Match anchor width; Card, max height 300 dp, 14 dp corners. 42 dp options, 8 dp corners, 15 sp regular; focus/check the current choice. Back/selection closes and restores anchor focus after 100 ms. `MuiGuideDisplay.kt:96–162` |

### Shared opening row (first on Groups & channels and Guide)

| Label | Default | What changes |
|---|---|---|
| `Open Live TV on tab` | `Guide` | OK cycles `Guide` → `Channels` → `Last used`. Does not switch the current tab. `MuiGuideDisplay.kt:248–256`, `LiveTvModels.kt:595–596`, `MuiLiveTv.kt:207–221` |
| `Open on group` | `Last group` | OK cycles `Last group` → `Favorites` → `Default group`. Chooses the group on entry. `MuiGuideDisplay.kt:250–264`, `LiveTvModels.kt:453`, `LiveTvModels.kt:552–554` |

### Groups & channels

| Order / label | Default | What changes |
|---|---|---|
| **GROUP LIST · both tabs** | | `MuiGuideDisplay.kt:267–277` |
| `Group icons` — `Flags and icons on the left` | On | Show or remove group icon/flag slots. Does not remove the playlist chevron. `MuiGuideDisplay.kt:269`, `LiveTvModels.kt:593–594`, `MuiGuide.kt:2117–2134` |
| `Channel counts` — `The number beside each group` | On | Show group counts at the end of group rows. Playlist headings have a separate count/marker. `MuiGuideDisplay.kt:270`, `LiveTvModels.kt:591–592`, `MuiGuide.kt:2141–2142`, `MuiGuide.kt:2173` |
| `Group by playlist` — `When you have several` | On | Organize groups under collapsible playlist headings; Off flattens them. `MuiGuideDisplay.kt:276`, `LiveTvModels.kt:721`, `MuiLiveTv.kt:1701–1713` |
| `Built-in groups` | `Favorites, Recents, All` | Open subpage. Its switches are `Favorites`, `Recents`, `All channels`, all On. Show/hide each built-in group. `MuiGuideDisplay.kt:219–224`, `MuiGuideDisplay.kt:271–277`, `LiveTvModels.kt:533–534`, `LiveTvModels.kt:588` |
| **CHANNEL ROWS · both tabs** | | `MuiGuideDisplay.kt:278–284` |
| `Channel numbers` | On | Show number under/beside Guide name as layout permits; leading slot on Channels. Also adds number to large info header. `MuiGuideDisplay.kt:279`, `LiveTvModels.kt:523`, `MuiGuide.kt:1343–1365`, `MuiGuide.kt:1877–1882`, `MuiLiveTv.kt:1517` |
| `Number 1, 2, 3…` — `In each group's order` | Off | Use sequential group order instead of source/assigned numbers. Does not turn on the number label itself. `MuiGuideDisplay.kt:280`, `LiveTvModels.kt:607–608` |
| `Channel logos` | On | Show logos/initials in lists, and the small logo in the info header. `MuiGuideDisplay.kt:281`, `LiveTvModels.kt:526`, `MuiGuide.kt:1347–1352`, `MuiGuide.kt:1885`, `MuiLiveTv.kt:1518–1520` |
| `Channel names` — `Off: numbers and logos` | On | Guide names off narrows column and expands logo slot. Channels promotes current programme title, with channel-name fallback. `MuiGuideDisplay.kt:282`, `LiveTvModels.kt:519`, `MuiGuide.kt:198–209`, `MuiGuide.kt:1347–1369`, `MuiLiveTv.kt:1522–1537` |
| `Two-line names` — `Long names wrap` | Off | Guide wraps regular names and moves number aside; detailed mode wins. Channels wraps only when there is no on-now listing. `MuiGuideDisplay.kt:283`, `LiveTvModels.kt:520–522`, `MuiGuide.kt:1343–1365`, `MuiLiveTv.kt:1525` |
| `Quality badges` — `FHD, 4K, 50fps` | On | Show badges on channel rows. The subtitle is an example, not a guarantee of frame-rate text in each badge. `MuiGuideDisplay.kt:284`, `LiveTvModels.kt:642–644`, `MuiLiveTv.kt:591–592`, `MuiGuide.kt:1385–1406` |

### Guide

| Order / label | Default | What changes |
|---|---|---|
| **INFO PANEL** | | `MuiGuideDisplay.kt:286–295` |
| `Show info panel` — `Off: more channels fit` | On | Hide Guide artwork and text. If preview remains on, the header can still take space; switch both off to reclaim the whole band. `MuiGuideDisplay.kt:288`, `LiveTvModels.kt:532`, `MuiGuide.kt:1818–1827`, `MuiGuide.kt:1943–1950` |
| `Info panel artwork` — `Turn off for a larger preview` | On | Removes entire art slot when off, not just programme posters; video can extend upward further. `MuiGuideDisplay.kt:289`, `LiveTvModels.kt:858`, `MuiLiveTv.kt:1105–1113`, `MuiGuide.kt:1828–1854` |
| `24-hour clock` | Off | Switch 12 h with AM/PM to 24 h on bar, ruler, programme times and Channels now/next. `MuiGuideDisplay.kt:290`, `LiveTvModels.kt:561`, `MuiLiveTv.kt:1093–1095`, `MuiLiveTv.kt:1595–1620`, `MuiGuide.kt:849–873` |
| `Poster` — `Off: channel logo` | On | Use a poster inside the art slot. Off keeps the slot and uses logo/initials. `MuiGuideDisplay.kt:291`, `LiveTvModels.kt:753`, `MuiGuide.kt:1828–1854` |
| `Smaller top` — `One-line info panel` | Off | Shrink header from 156 to 104 dp and ruler from 46 to 42 dp. Reflow metadata as described above. `MuiGuideDisplay.kt:294`, `LiveTvModels.kt:597–598`, `MuiGuide.kt:778`, `MuiGuide.kt:1821–1827`, `MuiGuide.kt:1912–1926` |
| `Info panel parts` | `All 8` | Open subpage; the tile displays `n / 8` after hiding a part. `MuiGuideDisplay.kt:226–235`, `MuiGuideDisplay.kt:292–295`, `LiveTvModels.kt:858` |
| **LAYOUT** | | `MuiGuideDisplay.kt:296–300` |
| `Preview window` — `Guide and Channels tab` | On | Show tuned video while browsing. Off removes Guide preview, stops drawing video into the Channels well, and makes OK open full screen. `MuiGuideDisplay.kt:297`, `LiveTvModels.kt:527`, `MuiGuide.kt:1944–1951`, `MuiLiveTv.kt:621–632`, `MuiLiveTv.kt:642–660` |
| `Detailed rows` — `Matchup above the feed name` | Off | Wider Guide name column and split feed label, no row-height change. On in capture. `MuiGuideDisplay.kt:298`, `LiveTvModels.kt:522`, `MuiGuide.kt:198–209`, `MuiGuide.kt:1353–1359` |
| `Episode numbers` — `S2 E5` | On | Include episode label in Guide header metadata if present; not a mandatory tag on every programme cell. `MuiGuideDisplay.kt:299`, `LiveTvModels.kt:538–539`, `MuiGuide.kt:1912–1925` |
| `Playlist name` | On | Append playlist to channel context; with smaller top, goes in metadata. Off in capture. `MuiGuideDisplay.kt:300`, `LiveTvModels.kt:735`, `MuiGuide.kt:1875–1886`, `MuiGuide.kt:1920–1922` |

`Info panel parts`, in order left to right then down; all On. Hiding a part is persistent. `MuiGuideDisplay.kt:200–211`, `MuiGuideDisplay.kt:226–235`, `LiveTvModels.kt:858`

| Switch | Removes from info panel |
|---|---|
| `Channel name & logo` | Channel context line (or small-mode channel/playlist metadata). `MuiGuide.kt:1875–1887`, `MuiGuide.kt:1920–1922` |
| `Tags` — `Live, catch-up` | Title-side tags, including `NEW` and the category chip. Not the cell tags. `MuiGuide.kt:1889–1911` |
| `Show title` | Main title; permitted tags can stay on their own. `MuiGuide.kt:1907–1911` |
| `Start – end time` | The time range, not the clock in the top bar or ruler. `MuiGuide.kt:1914–1918` |
| `Time left` | Live `n min left` metadata. `MuiGuide.kt:1912–1918` |
| `Category` | Category chip and the category in the metadata line. `MuiGuide.kt:1892–1897`, `MuiGuide.kt:1919` |
| `Progress bar` | Live meter in the header, not the cell's bottom progress. `MuiGuide.kt:1926`, `MuiGuide.kt:1727–1729` |
| `Description` | Final description / continuous-channel about block. `MuiGuide.kt:1928–1940` |

### Look & filters

| Order / label | Default | What changes |
|---|---|---|
| **LOOK · both tabs** | | `MuiGuideDisplay.kt:302–307` |
| `Background color` | `Match Theme` | Cycle `Match Theme`, `Onyx`, `Original`, `Arctic Blue`, `Emerald`, `Rose Gold`, `Copper`, `Graphite`. Sets the browse backdrop. No `Darkness` tile here. `MuiGuideDisplay.kt:303–307`, `LiveTvModels.kt:829`, `LiveTvComponents.kt:277–307`, `MuiLiveTv.kt:490–493` |
| **CHANNEL FILTERS · both tabs** | | `MuiGuideDisplay.kt:308–325` |
| `Language` | `All` | Dropdown: `All`, `Unknown language`, then available languages sorted by display name. Filter on playlist/feed labels; Guide can prefer English event titles where applicable. `MuiGuideDisplay.kt:309–318`, `GuideFiltersPanel.kt:133–139`, `LiveTvModels.kt:603–605`, `MuiGuide.kt:1142–1155` |
| `Provider listings` | `All` | Dropdown: `All`, `Has listings`, `No listings`, `Channel name or placeholder only`. Filters by coverage in the next 24 h. Checking/unavailable status is separate from a true no-match result. `MuiGuideDisplay.kt:319–320`, `GuideFiltersPanel.kt:140–145`, `GuideChannelFilters.kt:23`, `LiveTvModels.kt:606` |
| `Include unknown languages` — `Channels with no language` | On | Include unlabeled feeds alongside a selected language; not the same as selecting the `Unknown language` filter alone. `MuiGuideDisplay.kt:322–324`, `LiveTvModels.kt:603–605` |
| `Clear filters` | Inactive (value blank) | Clears language and listings and puts Include unknown back On. It reads `On` when filters are active. `MuiGuideDisplay.kt:325`, `GuideChannelFilters.kt:23–42` |
| `All Live TV settings` | Action | Full-width; closes panel before opening all settings. `MuiGuideDisplay.kt:326–327` |

### What is easy to get wrong

- These are saved settings, not draft edits: the picture behind the panel changes immediately. Back or × from a subpage goes up first; Back or × on the main page closes. `MuiGuideDisplay.kt:187–217`
- `r09-display1.png` is not factory defaults: `Detailed rows` is on there although the model says Off; `Playlist name` is off although the model says On. Do not ship the screenshot settings as defaults. `LiveTvModels.kt:522`, `LiveTvModels.kt:735`
- `MuiGuideDisplay` has its own tiles. Don't substitute the generic settings row's minimum height or left/right chevrons for this panel's fixed height and trailing `›`. `MuiGuideDisplay.kt:54–89`, `MuiSettingRows.kt:58–76`, `MuiSettingRows.kt:133–158`

## Loading, empty and error

**Seen on a TV:** no-listing rows in `r03-guide-left.png` and `r04-top.png`. **From source only:** empty and loading screens, filter errors, empty preview, and replay failure.

| Condition | On screen |
|---|---|
| No sources | `Add a playlist in Live TV settings`. `MuiLiveTv.kt:1761–1766` |
| Sources, loading, no rows | Loader's status message or `Loading…`, then `Large playlists and guides can take several minutes the first time. It keeps going if you leave this screen, and next time it opens straight away.` `MuiLiveTv.kt:1767` |
| Active filters exclude all | Status such as `Checking provider listings…`, `Provider listings are unavailable`, or `No channels match these filters`. Then `Change or clear Channel filters in the guide's ⚙ menu to show more channels.` For a selected known language with unknown excluded, instead `Turn on Include unknown languages in Channel filters to show feeds without a language label.` `MuiLiveTv.kt:1154–1167`, `MuiLiveTv.kt:1768–1771`, `GuideFiltersPanel.kt:147–173` |
| Query with no rows | `No channels match "…"`. Suppressed while show search is still running. `MuiLiveTv.kt:1325–1329`, `MuiLiveTv.kt:1772`, `MuiGuide.kt:1037–1043` |
| Settled empty group | `No channels here`. Empty Guide keeps available groups open; an empty Channels middle card keeps its width. Both put the message at 24 dp inset, 17 sp Dim, up to six lines. `MuiGuide.kt:769–775`, `MuiGuide.kt:1037–1043`, `MuiLiveTv.kt:1324–1329`, `MuiLiveTv.kt:1773` |
| Rows exist, guide absent | Still show the channel; don't use the empty-group message. In Guide, a wide placeholder uses the name. In Channels with playing video, show `No guide for this channel`. `MuiGuide.kt:1110–1127`, `MuiLiveTv.kt:1586–1605` |
| Replay fails | `This channel can’t replay that`. Don't enter playback on failure. A dedicated browse-card playback error message was not found in these two preview layouts. `MuiGuide.kt:1179–1187`, `MuiGuide.kt:1251–1259`, `MuiLiveTv.kt:1568–1594` |

**What is easy to get wrong:** empty sources, empty group, no programme data and missing video are different states. `MuiTitleHero` is for Modern Recordings/Downloads details, not the Guide hero. Use `GuideInfoPanel` for Live TV. `MuiLiveTv.kt:1761–1774`, `MuiGuide.kt:1805–1827`, `MuiTitleHero.kt:21–35`
