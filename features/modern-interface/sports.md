# Sports

Part of the [Modern Interface reference](spec.md). Read its units, colours and focus rules first.

## Top bar

**Seen on a TV:** `r21-mysports-top.png`, `r28-sport-racing.png`, `r29-sport-fighting.png`, `r30-topbar-focus-right.png`, `r34-sport-basketball.png`, `r60-mysports-scores-hidden.png`, `r61-mysports-eye-focus.png`.

| Region | Design size and placement | Source |
|---|---|---|
| Bar | 50 dp high; nominal top inset 27 dp; follows the reserved navigation area. Leave 24 dp after it. | `MuiSports.kt:415–419,456–462,520` |
| Fixed left | 8 dp start; 9 dp gaps. Star **My Sports**, clock **All Events**, antenna **League Networks**. | `MuiSports.kt:467–479` |
| Scrolling middle | Takes remaining width. 9 dp gap; 9/48 dp start/end padding, 6 dp vertical. Fade 40 dp on the left and 56 dp on the right, only where there is more to scroll. | `MuiSports.kt:481–495` |
| Fixed right | **Tables**, **Hide Scores** / **Show Scores**, **Multiview**, **Follow**, **Sports settings**, then the clock. Buttons have 10 dp gaps. | `MuiSports.kt:497–518`; `MuiKit.kt:353` |
| Sport/utility icon | Base 44 dp; 20 dp icon. An expanded button adds 14 dp inset on either side, 8 dp between icon and regular 16 sp label. | `MuiKit.kt:288,1199–1224` |

- Left/right moves focus; OK selects. Only the sports strip scrolls. Active sports come from the enabled catalogue, with custom order first and the region's order for the rest. The **UFC** shortcut is at the end. The selected sport stays named even when focus moves down. Utility buttons only expand while focused; e.g. outlined **Tables** in r30 is not yet the active page. Held Up repeats are swallowed at the bar. `MuiSports.kt:394–400,456–495`; `MuiKit.kt:1211–1224`
- Initial page is **My Sports** if there are follows, otherwise **All Events**; first visit can open the follow picker. The date starts on today. The eye is a toggle, not a page. The clock follows the app time format. The note before it appears while finding channels or when scores are over 10 minutes old; stale takes precedence. `MuiSports.kt:225–259,499–518`
- Back from the game drawer restores its opener. A held Back with a running Sports window and no drawer or picker goes to full screen (500 ms on release for remotes that do not repeat). Media Play/Pause controls that window. `MuiSports.kt:420–450,582–588`

**What is easy to get wrong:** Do not scroll all the pills together, or switch pages on focus. On the captures, the round utilities span about 66 px with about 81 px pitch; that is 44 and 54 dp at the 1.51 px/dp of the Sports pages (see [spec.md](spec.md#units-and-scale)). Use source dp, not the measured pixels as layout constants. `MuiKit.kt:199–220,288,353`

## My Sports

**Seen on a TV:** `r21-mysports-top.png`, `r22-mysports-game.png`, `r60-mysports-scores-hidden.png`, `r61-mysports-eye-focus.png`. This is the home for games from followed teams and leagues, not a date-filtered page. `MuiSports.kt:540–556,1634–1698`

| Region | Design geometry and type | Source |
|---|---|---|
| Spotlight and mini table | 160 dp high, gap 18, end inset 48. Table is 360 dp wide when present; spotlight takes the rest. Radius 20 on both. | `MuiSports.kt:1685–1697`; `MuiMySports.kt:59,74–77,110,163` |
| Spotlight left | Horizontal/vertical insets 24/14; 24 gap to text column. Two 66 dp crests with 16 dp gaps around regular 38 sp score or `vs`. | `MuiMySports.kt:96–121` |
| Spotlight right | 5 dp vertical gaps. Status and league chips separated by 10. League chip 13 sp bold, `#80000000` with 10/4 inset. Match title 22 sp bold. Secondary lines 14 sp `#CFD5DF`, one line each. | `MuiMySports.kt:121–148` |
| Mini table | Card with 16/8 insets and 1 dp row gaps. Uppercase `[league or group] TABLE`, 12 sp bold `#8F98A8`; up to five rows. Row radius 8, inset 8/2, rank column 26, text 14 sp. | `MuiMySports.kt:152–176` |
| Row headings and result | Heading 20 sp bold. Last result starts 14 dp after heading; Raised chip with 6/12 start/end, 4 vertical. 16 dp left chevron, then 2 dp and 15 sp Dim text. | `MuiSports.kt:1032–1037,1119–1130,1745–1751` |

- Focus any match to change spotlight after 450 ms; wait for vertical scrolling to stop. At rest use the first game when no game has been selected. The live spotlight can show `LIVE · [period/clock]`, the score, last scoring text and `On [channel] · +N more`. Otherwise show start/status, league and broadcast details when known. Hide Scores removes the score, scoring text and mini table; the spotlight grows into the freed width. r60 has scores hidden: the button reads **Show Scores**, the spotlight shows `VS` at full width with no table, and result chips keep only the two abbreviations. r61 has them visible, with the button reading **Hide Scores**. `MuiSports.kt:1399–1419,1692–1697`; `SportsMyTeams.kt:118`; `ModernHomeModels.kt:33`; `MuiMySports.kt:82–144`
- Mini table uses the relevant standings group and a five-row cut around a matchup team. Shade matchup and followed rows in accent at 16%; bold those names and the right-hand value. Do not hard-code this value as points: the source chooses a useful column, e.g. streak in US leagues. `MuiMySports.kt:152–175`
- Each followed team or league has a horizontal row. Start on the live or next game, keep finished games scrollable to its left, and remember the last focus in the row. Back within the browsed row returns to its live/next anchor before leaving the row. Latest past result in the heading uses away abbreviation, away score, en dash, home score, home abbreviation; abbreviations alone when scores are hidden/unavailable. It is a hint, not an extra focus stop. `MuiSports.kt:1119–1130,1740–1805`
- The rows may fit two per viewport. Use half the available height per row only if the viewport can afford two times `80 + 56 + 46 × fontScale` dp; shrink artwork, not the caption/badges. The final **Follow more** item opens the picker. `MuiSports.kt:1700–1707,1810–1816,1886–1889`
- No follows: **Follow teams and leagues to build My Sports**, then **Their games, results and tables show up here.**, then the follow action. Where available there is a **Live and today** row. When playing, replace the spotlight with the in-page window plus **NOW PLAYING** and **Full screen**, **Game page** where relevant, **Stop**, in that order. `MuiSports.kt:1682–1690,1714–1738`; `MuiMySports.kt:211–284`

**What is easy to get wrong:** r21/r22 show the same shelves and selected page but different spotlight contents. The screenshot artwork is about 302 × 166 px and its pitch is 329 px; the spotlight/table are about 242 px high, with a 544 px table and 27 px gap. Those agree with the 1.51 px/dp of the Sports pages. Do not freeze the spotlight to the first visible card. `MuiSports.kt:178–182,1692–1697`; `MuiMySports.kt:59,74–77`

## Match cards

**Seen on a TV:** `r21-mysports-top.png`, `r22-mysports-game.png`, `r26-allevents.png`, `r27-allevents-game.png`, `r34-sport-basketball.png`, `r35-sport-basketball-game.png`. These captures show Gradient; Split, Ghost, Studio, and playing badges are **From source only**. `r60-mysports-scores-hidden.png` shows live/upcoming cards with spoilers hidden; a hidden final badge is **From source only**.

| Part | Design geometry | Source |
|---|---|---|
| Artwork | 200 × 110 dp normally, radius 15, gap 18 between cards. Focus outlines the artwork only and does not scale it. | `MuiSports.kt:178–182,1886–1889` |
| Crest boxes, all four designs | Each side is 58% of artwork height (63.8 dp normally). Centres at 27% and 73% of width, 55.5% down. Fit the image into its box. Use the code, not the conflicting percentages in nearby comments. | `MuiCardMath.kt:51–57`; `MuiSports.kt:1937–1946,961–1002` |
| Crest unavailable | A fallback circle/initials rather than a broken-image icon. Crest halo uses the alpha of its design; use the image's silhouette for the shadow when available. | `MuiSports.kt:961–1002`; `MuiCrestMasks.kt:377–425` |
| Top left | 7% of artwork height from top and left. Regular 12 sp time/score, white on `#AD000000`, 8/2 dp inset; **LIVE** uses Live. **PLAYING** uses accent/onAccent. | `MuiSports.kt:1928–1932` |
| Top middle/right | League mark square 19% of height; centre at x=50%, y=17%. Fallback 13 sp abbreviation, top at 17% minus 9 dp. Reminder bell top-right: 7% inset, 14% size. | `MuiLeagueBadge.kt:68,87–112`; `MuiSports.kt:1933–1934` |
| Caption and metadata | Caption 8 dp below artwork, centred, one ellipsized line, 16 sp bold. Next row starts 4 dp below caption, is 20 dp high and has 6 dp gaps. Date 13 sp Dim, channel 12 sp regular, `+N` 13 sp Dim. Channel uses Raised, radius 5 and 6/1 dp inset. | `MuiSports.kt:1962–1967` |

- Use sport order for both crests and score. Home-first sports write `vs`; away-first sports write `at`. The priority at top left is **PLAYING**, then **LIVE**, then the two final scores if both exist and Hide Scores is off, then start label. With hidden or missing final scores it falls back to the start label, not a made-up result. A timed fight with a midnight placeholder has no time badge; keep its date. Other dates appear below the caption only when not today. `MuiSports.kt:1320–1349,1825–1830,1860–1881,1928–1933`
- The channel pill is the leading matched channel's shortened name, and `+N` is remaining matches, shown outside the pill only when positive. Date comes first and gets its space before the channel is ellipsized. A card can have neither. `MuiSports.kt:1008–1030,1962–1967`
- Poster/card art takes precedence when available: crop to fill, use top-centre for a tall poster, and lay a 46 dp top shade from `#B3000000` to transparent. On image error return to drawn art. Tennis and events without a crest pair use league colour and its companion, not a two-crest design. Two text names with `vs` are 16/12/16 sp; a single event uses 17 sp title and 13 sp subtitle with 14 dp horizontal and 28 dp top insets. Do not show a temporary league abbreviation while its mark is loading. `MuiSports.kt:1860–1872,1893–1926,1934–1957`; `MuiLeagueBadge.kt:95–112`

### Team colour and layered art

- Take a measured override by team name first. Then apply `TeamColors` real-colour lookup; keep real feed paint, not its deterministic stand-in. Try the selected primary/alternate card paint. If not present, sample the original feed logo's dominant colour (cached only while scrolling) and fall back to `teamColor`. Displayed logo selection is separate from colour sampling. `MuiTheme.kt:776–801`; `TeamColors.kt:20–30,100–122`; `MuiSports.kt:946–958`
- Convert each sRGB input to OKLCH; remap L from clamped `[.18,.86]` to style bounds and give yellow a lift (hue 98°, radius 56°, add `.08w` to min and `.13w` to max). Boost C with the style's vivid multiplier, using `.12` minimum input and capping output at `.25`. If hues are within 26° and both C > .04, lift the lighter L by .05 and lower the darker by .06. Gamut-map by reducing chroma, not by clipping channels independently. `MuiCardMath.kt:85–174`

| Style | Vivid / L bounds / halo | Actual layers, back to front |
|---|---|---|
| **Gradient** (default) | `1.30 / .35–.70 / .30` | 108° linear base; 15 stops along a quadratic OKLab bridge. Blend `.55`, depth `.35`. Dim the centre; damp opposing red/green and yellow/blue mixes. Add two team-tinted elliptical blooms; glow `.58`, 6 stops each. Centre x `50 ± 34 sin(angle)`, centre y `54 ∓ 20 cos(angle)` (%); radii interpolate `72→118% W`, `114→162% H` using `(blend−.15)/.85`. `MuiCardMath.kt:39–57,182–230` |
| **Split** | `1.20 / .42–.63 / .26` | Two clipped half-gradients 210°/150°, shade `.21`, stops at 0/.52/1. Seam from `(54%,0)` to `(46%,100%)`, with .28 percentage points of overlap. Edge stroke `#F2B705`, 2.2 dp. `MuiCardMath.kt:55,235–265`; `MuiCardStyles.kt:83–100` |
| **Ghost** (retired) | `1.24 / .42–.63 / .26` | Split geometry at 155°/205°, shade `.17`. Two dark 125° ribbons at 44–66% and 28–52%, opacity `.22` and `.242`. Clip crest ghosts per half, 1.3× card height, outward offset 28% W, box width 1.5× its height, dark paint tinted to its half. Nominal opacity `.10` is rendered as `.12` for alpha contour, `.30` on dark halves, `.20` otherwise. Gold line last. `MuiCardMath.kt:56,246–266`; `MuiCardStyles.kt:118–178` |
| **Studio** (retired) | `1.08 / .42–.64 / .40` | Clipped halves at 165°/195°, stops at 0/.48/1; lean toward 226° cool or 68° warm with boost `.20`. Zigzag seam shifts ±2.1 percentage points at 35% and 66% height around the Split slope; right clip overlaps `.28` points. 128° beams: white at 20–32%, black at 55–70%, opacity `.11` and `.0858`. No gold stroke. `MuiCardMath.kt:57,272–311` |

- Ghost masks use a silhouette or, for bitmap art, Sobel on alpha and luminance. If edge coverage is above 45% or below 3%, use an alpha contour instead. No required provider for this retired mode: the external silhouette lookup is disabled in this source. `MuiCrestMasks.kt:39,76–127,141–165`; `MuiCardStyles.kt:154–178`
- Reproduce CSS-angle geometry in Canvas, not a line from corner to corner. `MuiCardStyles.kt:71–99` projects onto `(sin(a),−cos(a))` through the centre, with length `|W sin(a)| + |H cos(a)|`; elliptical layers use percentage dimensions. The alternate `sportsGradient` on hero, side panel, and crestless cards is not `CardLook.GRADIENT`: it vivifies HSV inputs, separates close hues and darkens the middle on the short hue arc. `MuiSports.kt:1006,1893–1895`; `MuiTheme.kt:589–644,669–678`

**What is easy to get wrong:** Live shelf cards do not show the score in the middle. The right panel or spotlight does. In r27 the final result is in the top-left badge on the finished cards. Only Gradient and Split are selectable; saved Ghost, Studio or unknown IDs render Gradient. `MuiSports.kt:1825–1830,1928–1946`; `MuiCardMath.kt:24–35`; `SportsSettingsContent.kt:196–205`

## All Events and sport pages

**Seen on a TV:** `r26-allevents.png`, `r27-allevents-game.png`, `r28-sport-racing.png`, `r29-sport-fighting.png`, `r34-sport-basketball.png`, `r35-sport-basketball-game.png`.

| Region | Design geometry and text | Source |
|---|---|---|
| Date strip | Above only the game column. Horizontal pills run from seven days back through seven ahead. Label `Yesterday`, `Today`, `Tomorrow`, or abbreviated weekday and day number. Pill height 40 dp, gap 9, vertical padding 6, bottom spacing 10. Selected date is centred when possible and receives focus on entry. Fade 40/56 dp on sides with more dates. | `MuiSports.kt:540–542,792–829`; `SportsRepository.kt:4129–4135` |
| Game column | Flexible width; 18 dp vertical section gaps, 60 dp bottom space, 28 dp left glow room. Section title 24 sp bold. Cards scroll horizontally; fade at right with more content, and at bottom with more sections. | `MuiSports.kt:1032–1037,1070–1090,1212–1222,1250–1280` |
| Right details | 20 dp inter-column gap; reserve 370 dp including 40 dp right inset. Top inset 4 dp. Band height 104, radius 16, 20 horizontal inset; 56 dp crests. The centre stacks status at 12 sp, score 32 sp or start time 28 sp or `vs` 24 sp, and league chip 13 sp bold. | `MuiSports.kt:713–714,1304–1309`; `MuiSportsPanel.kt:172–204` |
| League tiles | **Leagues** with **All leagues** at right; 10 dp before tiles. Tiles 182 × 74, radius 18, 16 dp gaps. Real league gradient/mark, or short text at 22 sp, regular. | `MuiSports.kt:1053–1065,1286–1297` |
| Footer | `OK: game info · Hold OK: watch it in the window · ◀ ▶ through a row`, 13 sp Dim, inset 6 top and 10 bottom. | `MuiSports.kt:1313` |

- Nonempty groups only, in order: **Live matches**, **This week**, **Upcoming events**, **Finished**. Upcoming is soonest first; omit timed events that never went live and whose start is more than three hours ago. League and sport filters keep only their own events; Fighting uses the selected start day, not merely overlapping days. `MuiSports.kt:1173–1195`
- Tabs and dates select with OK. Up/down takes you between rows; left/right browses the current row, and focus stops at its last item. When vertical scrolling stops focus lands on a card and updates details after the shared 450 ms delay. Short OK opens the game by default (Game Autoplay can override live games); hold OK picks the strongest match and uses the window, or full screen when the window is off. With no matching channel or on a finished game, hold OK opens the drawer. `MuiSports.kt:337–391,792–829,1390–1419,1462–1602`
- Details follow card focus, with the first event as fallback. **On N of your channels · Hold OK to watch it here** when matched and not finished; otherwise broadcast names when known. Then the mini table, or the **ON YOUR CHANNELS** card if applicable. With a stream, the right panel can show video, **Latest scoring**, **Watching on**, and alternate feeds. `MuiSports.kt:1304–1309`; `MuiSportsPanel.kt:70–150,218–246`
- No focusable game: **Move over a game to see it here.** No game that day: **No [sport/league] matches**, then the full date (`EEEE d MMMM`); general page **Nothing on for this day** or the feed problem. Empty pending league: **Loading scores…** for at most 20 seconds before using the empty state. Initial no data shows **Loading scores…**, problem text when available, or **Loading…**. `MuiSports.kt:273–286,545–547,1209,1236–1249,2234`; `MuiSportsPanel.kt:131–137`
- Football puts up to seven league circles and **See all** above the schedule instead of rectangular tiles below. Circle size 99 dp in 136 dp cells. Other sports can show **Highlights & recaps** before league tiles; all are conditional on available data. `MuiSports.kt:183–184,1228–1234,1281–1299`; `MuiHighlights.kt:45–55`

**What is easy to get wrong:** The date strip must not run across the right panel. In r26 the score band begins at x=1361, y=252 and is about 499 × 157 px; r28/r29 tiles measure about 275 × 112 px. Both sets agree with the ~1.51 px/dp measured scale. Do not hide league tiles just because the selected day is empty. `MuiSports.kt:542,1053–1059,1286–1309`; `MuiSportsPanel.kt:180–181`

## League page and All leagues

**From source only.** Open a competition from a sport tile/circle, a followed league shortcut or the directory. UFC is a special destination. `MuiSports.kt:522–539,555–567,1295–1296,1812–1816`

| Region | Design geometry and text | Source |
|---|---|---|
| League header | 96 dp league disc, 22 dp gap, 38 sp bold league name above 20 sp Dim sport name; end inset 48. **Table** at right only if supported. | `MuiSports.kt:1039–1048,1223–1226` |
| All leagues heading | Sport name or `All [sport] leagues`, 28 sp bold. At first heading, 16 sp Dim **Hold OK on a league for its options**. 48 dp end inset. | `MuiLeagueList.kt:180–196` |

- The league page keeps the date, left sections and right details. It will not quietly replace an empty selected day with the next match day. It can show the selected league's highlights. **Table** opens Tables with this league preselected. `MuiSports.kt:542,567,1177–1194,1223–1249,1281–1285`
- Directory has flag/globe and name rows, grouped by sport; other sports split **Men's competitions** and **Women's competitions** when relevant. Football order is **Top leagues**, **International and continental cups** (with **Club cups**, then **National team tournaments**), **Top domestic leagues and cups**, **Women's football**, **Show all competitions**. Toggle expands **All men's competitions** and **All women's competitions** by country, omitting repeats. `MuiLeagueList.kt:69–175,198–241`; `MuiFootballMenu.kt:8–44`
- OK opens; hold OK opens league options. The league menu is **Order in My Sports**, with **Move left**, **Move right**, and relevant **Unpin [league]**, **Stop following [league]**, or **Pin [league]**; a league inherited from a followed team explains that link instead. `MuiLeagueList.kt:110–136`; `MuiSports.kt:663–681`

**What is easy to get wrong:** **All leagues** browses competitions; **Edit League List** changes what appears in Sports. They are not two labels for the same page. `MuiSports.kt:537–539,640–645`; `MuiFollowPage.kt:468–510`

## Tables

**Seen on a TV:** `r31-tables.png`. Opens standings for followed/pinned leagues, with a fallback to up to 30 active leagues that may have a table. The first eligible league is selected if the requested one is absent. `MuiSports.kt:2070–2091`

| Region | Design geometry and type | Source |
|---|---|---|
| League selector | 14 dp gaps, 4/48 dp start/end; 12 dp below. 56 dp focus box with a 52 dp league disc. League name 20 sp regular; 8 dp below. | `MuiSports.kt:913–928,2083–2098` |
| Group and header | Group title 15 sp Dim with 10/2 top/bottom inset. Header 12 sp Dim; 58 dp per stat. Up to 8 columns in feed order. | `MuiSports.kt:2101–2110` |
| Team row | 46 dp height, radius 12, gap 4, inset 14. Rank width 36, crest 28, gap 12; 15 sp rank/name and 14 sp stats. Card/Raised when unfocused/focused; zone stripe 4 dp if present. | `MuiSports.kt:2102–2131` |

- Change league with OK; hold on a league for its options. OK on a team opens its team card with rank, form, current/next game and follow/game actions. The possible empty text is **No tables for your leagues yet. Follow a league or team first.**; while fetching, **Loading the table…**; after a null result, **No table for [league].** `MuiSports.kt:2078–2131,685–707`

**What is easy to get wrong:** League selection and remote focus are independent. Use columns from the feed (r31 shows `W L T PCT GB STRK`). The measured rows are 69 px with 6 px gaps, matching 46/4 dp at the capture scale. `MuiSports.kt:2083–2131`

## League Networks

**Seen on a TV:** `r33-networks.png`. This is a list of recurring network channels, not a list of games. `MuiLeagueNetworks.kt:71–105`

| Region | Design geometry and type | Source |
|---|---|---|
| List and preview | List 560 dp with video enabled, 760 without. 8 dp row gaps, 4 dp inner side insets, 28 dp to right column. Preview is black until playing, 16:9, radius 18. | `MuiLeagueNetworks.kt:107–124,255–285` |
| Network row | Card, radius 16, inset 14/12; 46 dp coloured initials disc, then 14 dp gap. Initials 13 sp bold; name 19 sp bold; secondary line and `+N more` Dim. Live dot 7 dp with 7 dp gap. | `MuiLeagueNetworks.kt:171–210` |

- Subline: **Now [programme] · Next: [programme]**, **Next: [programme] at [time]**, **No guide for this channel**, or **Not found in your playlists · OK to pick a channel**. Focus updates right details. If linked, OK plays here first (when video is enabled), then OK again opens full screen. No linked channel opens the picker. The selected playing row shows **PLAYING**. `MuiLeagueNetworks.kt:96–145,171–210`
- Hold OK for **Watch full screen**, **Other copies**, **Pick a different channel**, **Back to automatic** (last one only when overridden). Choosing a copy or a picker result remembers it. Hints: **OK plays it here · OK again for full screen**, **OK full screen**, **Hold OK: other copies · pick a channel · automatic**. `MuiLeagueNetworks.kt:125–162,219–248`

**What is easy to get wrong:** The large black rectangle on r33 is the idle video box, not an error panel. Its measured width is about 822 px, height about 462 px; the media box stays 16:9. `MuiLeagueNetworks.kt:107–138,283–285`

## Pick Your Teams and Edit League List

**Seen on a TV:** `r32-follow.png` and `r32b-follow-team-focus.png` for **Pick Your Teams**; `r62-edit-league-list.png` for **Edit League List**. **From source only:** the selected sport's team pane in Pick Your Teams.

| Region | Size and layout | Source |
|---|---|---|
| Header | Title and hint at left; **Pick Your Teams**, **Edit League List**, then close at right. Gap below 22 dp. | `MuiFollowPage.kt:85–134` |
| Rail | 250 dp wide, with 4 dp gaps and insets. Then 26 dp to the detail pane. Items height 54, radius 16, 16 dp inset. Icon 20, 14 dp gap, text 18 sp, bold when selected. Selected accent bar width 4, from 22% to 78% of height. | `MuiFollowPage.kt:134–166,206–224` |
| Team cards | Four columns with 12 dp gaps, vertical gap 10; cards 64 dp high, radius 16 and horizontal inset 12. Crests 40 dp and then 12 dp gap; star or plus 20 dp. | `MuiFollowPage.kt:279–324,380–417` |
| League list | Toggle rows 58 high, radius 14, 14 inset. Logo in 34 dp disc. Switch 44 × 24, thumb 18 at inset 3, moves 20 dp when on. | `MuiFollowPage.kt:488–550` |

- **Followed teams and leagues fill My Sports and the Calendar.** Default **Following** rail item above sports, with counts when nonzero. Right order: **TEAMS · N**, **LEAGUES · N**, **NAMES · N** where applicable, **SUGGESTED FROM YOUR LEAGUES**. Existing cards use an accent wash and star, suggestions are outlined with plus. **OK stops following** applies to followed items; OK adds suggestions. Empty: **You don't follow anything yet. Pick a sport on the left, then a league and its teams.** `MuiFollowPage.kt:106–165,358–460`
- Select a sport, then a league pill (44 dp high, selected label bold at 16 sp). Heading offers **Follow every game** / **Following every game**. Wait 300 ms before replacing teams with the selected league's data. Show **Loading teams…** or **No teams to pick here. Follow every game instead.** OK toggles a team. `MuiFollowPage.kt:230–349`
- **Edit League List**: **Leagues that are on show up in Sports. Hold OK to move one.** Pick sport; right header shows `[N] of [N] on`, then **Turn all on**, **Turn all off**. The rail shows `on/total` per sport. Each row shows its name and may show **Following** or **From your guide**. OK switches visibility except on followed leagues, which stay on even with **Turn all off**. Hold OK opens **Order in Sports**, **Move up**, **Move down**. Defaults: regional leagues on, no stored visibility overrides and no custom order. `MuiFollowPage.kt:108–180,468–551`; `SportsCatalog.kt:526–563`; `SportsModels.kt:381–384`
- Back or close leaves the picker. Entry requests focus after 60 ms. In the header, choosing the already open tab does not change its meaning. `MuiFollowPage.kt:99–134`

**What is easy to get wrong:** Becoming a follower is not the same as enabling a league in the schedule. In r32b a team card takes focus but the Following rail stays selected. In r62 the header tab has focus but the selected sport and switch values stay visible. `MuiFollowPage.kt:206–224,230–264,468–551`

## Game drawer

**Seen on a TV:** `r23-game-live.png`, `r24-game-upcoming.png`, `r25-game-upcoming-nfl.png`, `r36-game-channels-groups.png`, `r37-game-top.png`, `r38-game-info.png`, `r38-game-overview.png`, `r38-game-table.png`, `r39-game-action-focus.png`. Finished state and its Replays tab are **From source only**.

| Region | Design geometry and type | Source |
|---|---|---|
| Sheet | 730 dp at screen right, full height, Card, 26 dp left radii only. Veil and keep the previous page in place. Scroll the content as one list: 28 dp side insets, 24 dp top/bottom, 12 dp gaps. | `MuiGamePage.kt:198,389–398,620–637`; `MuiSports.kt:449–453` |
| Before start, with stats | 150 dp high, radius 18, inset 26. 72 dp crests, then 14 dp gap. Per side `TABLE`, `WIN`, `FORM` (10 sp), values 17 sp, last five in 12 dp squares radius 3, gap 3. Centre regular 26 sp clock (20 sp no-time label), 14 sp countdown, 12 sp league, optional 11 sp `Last met …`. | `MuiGamePage.kt:655–738`; `SportsPreGame.kt:26–49` |
| Standard header | 130 dp high, radius 22, 32 dp horizontal inset, 80 dp crests. If playing preview is kept, compact header is 186 high with 64 dp crests beside 330 × 186 dp video (14 dp gap). | `MuiGamePage.kt:399–421,683–703` |
| Title / actions / tabs | Title 26 sp bold, two lines max; subtitle 17 sp Dim after 4 dp. Actions 46 dp high, gap 10. Tabs 42 dp high, gap 8; horizontal scroll, with 1 dp Line beneath, after 8 dp. | `MuiGamePage.kt:428–445,515–529` |

- Live header shows **LIVE** plus status/clock as supplied, then regular 46 sp score or regular 30 sp `vs`, then league mark/name. Finished shows uppercase end status above the score; hide scores swaps in `vs` and suppresses table placement. Pregame uses the rich header only if there are pregame details and scores aren't hidden; otherwise show start label above `vs`. Non-two-team events use event art. `MuiGamePage.kt:425–435,644–703`; `SportsUi.kt:54–62`
- Actions in order as available: **Remind me** / **Reminder on**, then **Auto-switch** / **Auto-switch on** when reminded; **Record** / **Recording set**; **From the start**; **Score alerts** / **Score alerts on**; **Pin score** / **Pinned**; **Follow [team]** / **Following [team]** for each side in display order; **Watch live channel** where offered; **Fix channel**. Start-time reminder only for timed upcoming games; auto-switch is about one minute before the start. Pins require live and the setting, and spoiler mode can suppress score-related controls. `MuiGamePage.kt:438–509,741–755`; `SportsModels.kt:351–369`
- Upcoming game can start focus at its reminder; live/list cases can start on the first row or tab, not always at screen top. Channel OK starts playback; an already-playing selection can take it full screen. Back closes the active child menu before the drawer and returns to the original card. `MuiGamePage.kt:338–387,418–419,530–549,877–883`; `MuiSports.kt:582–588`
- **Record this game** opens a 560 dp dialog with **CHANNEL** (first six matches, first selected), **Record for**, minus/plus, **Record**, **Cancel**. Step 15 minutes, clamp 30–480; initial length is the event-dependent recording default, not a constant. `MuiRecordGame.kt:45–82,119–131`; `MuiGamePage.kt:573–578`

**What is easy to get wrong:** r37 measures x=818 to the right edge (1102 px) and a 42 px inside inset; r24's pregame band is 227 px high. That matches 730/28/150 dp at the measured scale. r23 starts below its header, r37 shows the full header, and r38 Overview/Table show the banner scrolled to the top edge. Do not pin the header or infer that live has no header. `MuiGamePage.kt:389–427,620–637`

### Tabs, left to right

| Tab | Contents and conditions | Source |
|---|---|---|
| **Channels** / **Replays** | First/default tab. Replays replaces Channels on finished games, even with nothing to play. | `MuiGamePage.kt:319–336,533–558` |
| **Overview** | Only with content. **BY PERIOD** with a numbered breakdown and `T`; **WHAT'S HAPPENED** with clock, incident tag, text and score; then event entries, **Lineups** action and **STATS** if present. Event entries use **Matches**, **Fight card**, **Results**, **Leaderboard**, **Final leaderboard** or **Running order**, by sport/state. Don't fill absent data with dummy rows. | `MuiGamePage.kt:1113–1264,1310–1323` |
| **Form** | Last five results and recent meetings; can use the standings form if game extras have none. **Last meeting: …** and more meetings when present. Not with hidden scores. | `MuiGamePage.kt:328–329,1347–1386` |
| **Table** | Relevant groups/rows, with both teams shaded; choose **Full table** to expand. Alternate small fallback table if only game data has a table. Not with hidden scores. | `MuiGamePage.kt:330,1338–1343,1389–1460` |
| **Info** | Always a tab. Omit missing fields. Order: **Kick-off** for football or **Starts**, **Stadium**, **Referee**, **Attendance**, **Weather**, **On TV**, **Round**. Dim keys and light values. | `MuiGamePage.kt:331,1464–1490` |
| **Top Players** | Conditional leader categories with stat lines; not with hidden scores. | `MuiGamePage.kt:332,1495–1524` |
| **Win Chance** | History graph when at least two samples, and available win/draw percentages or odds; not with hidden scores. | `MuiGamePage.kt:333,1527–1590` |

**What is easy to get wrong:** The set of tabs changes when extras arrive. r37 shows fewer than r38; r24/r25 clip **Top Players** on the right. Selecting a tab can scroll the strip far enough to clip **Channels** at left, as in r38 Info. There is no permanent blank slot for an unavailable tab. `MuiGamePage.kt:321–336,515–529`

### Channels, sort and checks

**Seen on a TV:** `r23-game-live.png`, `r24-game-upcoming.png`, `r25-game-upcoming-nfl.png`, `r36-game-channels-groups.png`, `r37-game-top.png`. **From source only:** the Sort · Recheck menu itself.

| Part | Design geometry and type | Source |
|---|---|---|
| Header | `N CHANNELS · BEST FIRST` or `N CHANNELS · YOUR ORDER`, bare `CHANNELS` if empty; **Sort · Recheck** 38 dp high. Check summary below with 7 dp dot, 7 dp gap. | `MuiGamePage.kt:776–779,885–889,917–930` |
| Feed | Full width, radius 14, Raised at .55 alpha or Focus. Insets 14/10. Logo slot 42, gap 14, 18 sp bold name and 14 sp secondary line after 2 dp, then 10 dp to badges with 5 dp gaps. Current guide progress is a 2 dp accent line along bottom inset 10. | `MuiGamePage.kt:823–856,975–1004` |
| Quality | `4K`, `FHD`, `HD`, `SD`, `50fps` etc., 12 sp bold, radius 5, inset 6/2. Measured resolution solid, measured fps solid outline. Unmeasured dashed 1 dp stroke with 3/2 dash/gap. 4K accent, FHD `#E6E9F0`/`#141821`, HD white at .24 on fill, other text `#C9CCD6`. | `MuiGamePage.kt:794–818`; `SportsRowQuality.kt:39–71` |

- Group label is uppercase playlist/source name, e.g. **PLAYLIST A**. Label each consecutive run when there is more than one source. Do not regroup a sorted list into one block per playlist. Channel Order enabled keeps feeds as separate rows; otherwise equivalent copies may collapse and appear as `+N` or extra distinct quality labels. `MuiGamePage.kt:276–282,948–960,986–991`
- Badge order is **▶ PLAYING** or **MAYBE** (uncertain live match), then **BEST** where selected, then tier and frame rate. Only measured properties use the measured style. Keep channel/guide text and progress separate from verification. An unavailable row dims, drops BEST and progress, and shows `Unavailable · [reason]` in `#FF9B95`; unverified/protected/deferred account notices use `#F0C36A`. `MuiGamePage.kt:869–875,975–1028`
- Check status may read **Waiting**, **Checking…**, **Working**, **Unavailable**, **Unverified**, **Protected**, **On hold**, **Not checked**. The summary above the rows can say `N working · checking...` or `N of M working · checking...`. These checks are separate from looking for schedule matches; by default auto checks are off, as are checks during playback. `MuiGamePage.kt:296–307,537–544,920–925,1008–1028`; `SportsModels.kt:407–410`
- **Channels for this game** / **Put them in your order, or check them again**: **Channel order** when available, **Recheck** or **No channels are ready to check.**, then **+ N from other regions** / **Only [region] channels** when applicable. Recheck runs if at least one eligible feed is due and no check is running; otherwise show the notice. Paused: **Checks paused during playback or recording**. `MuiGamePage.kt:304,537–543,587–606,963–966`
- Empty lookup text (in precedence order): **Looking through your channels…**; **Your channels are checked for this game from [time]. To search now, open Fix channel and choose Find Channels.**; live **Not found in your channels yet. It's checked again every minute while this page is open.**; upcoming **Not in your channels' guides right now. Guides update during the day, so check back closer to the start.** The latter two append **Know where it's on? Pick a channel and it's remembered.** `MuiGamePage.kt:932–946`

**What is easy to get wrong:** An EPG listing that has ended is not the same as an unavailable stream; r36 shows still selectable rows and varied quality chip styles. r37 shows a dim error row between two sourced runs and a checking summary at the same time. `MuiGamePage.kt:948–960,975–1004`; `SportsGameParts.kt:76–116`

## Replays and highlights

**From source only.** Finished games collect playable versions in one list. Sports and league pages can also show league clips without opening a game. `MuiGamePage.kt:319–326,1033–1106`; `MuiSports.kt:1281–1285`

| Region | Layout and visible order | Source |
|---|---|---|
| **Replays** tab | **WATCH IT AGAIN**. Catch-up **Full match replay** (`FULL`), then add-on video rows (`FULL`, `CONDENSED`, `RECAP`, `HIGHLIGHTS`, `CLIP` by type), then **Your recording** (`RECORDED`). Same row as Channels, but a 72 × 40 dp play tile with radius 8. | `MuiGamePage.kt:823–854,1049–1084` |
| League clip shelf | **Highlights & recaps** (24 sp bold). Gap 18, art width 218 at 16:9, radius 16. Type, Shorts and duration overlays when present; centre play disc 42 with 24 dp icon. Caption 14 sp up to two lines, source 12 sp Dim. | `MuiHighlights.kt:45–84` |

- The matching add-on names, availability and source durations are data, not fixed copy. While searching show **Looking for replays and highlights…**; empty distinguishes no replay-capable add-ons from **No replay of this game in your sports add-ons yet. They're often added a few hours after the game ends.** A separate card can offer **Get Nuvio Live Sports** after **Nothing to watch again in your playlists. The Nuvio Live Sports add-on has replays for many games.** OK plays the chosen version or follows the add-on action. `MuiGamePage.kt:1033–1106`
- **Show Highlights** and **Show Condensed Games** default on. The finished game treats full replays and personal recordings separately from those opt-outs. `SportsModels.kt:401–404`; `MuiGamePage.kt:308–319,1049–1085`

**What is easy to get wrong:** Do not equate **Replays** with catch-up alone. A highlight or recording can be present even when a full-game replay is absent. `MuiGamePage.kt:1049–1095`

## UFC

**From source only:** UFC landing and event page. The UFC tile that leads there is **Seen on a TV** in `r29-sport-fighting.png`. Open via that Fighting league tile or the scrollable **UFC** shortcut. `MuiSports.kt:492–495,522–535`

| Region | Geometry and type | Source |
|---|---|---|
| Landing hero | At top for first upcoming/live event, 236 dp high, radius 24, end inset 48. Poster and 24 dp gap; 36 sp bold title, 17 sp subtitle, then **Watch**. | `MuiUfc.kt:132–182` |
| **Trailers and highlights** | Up to eight cards; 218 dp at 16:9, radius 16, 18 dp gaps. Centre play disc 42. Caption 16 sp and either ` · Official trailer` or ` · Highlights`. | `MuiUfc.kt:141–145,190–221` |
| **Events** | Up to 14 posters, upcoming first then past newest first. Gap 16; 2:3 ratio and radius 14. Normal width 112, featured 132 with 3 dp accent border. Title 16 sp bold only on featured. | `MuiUfc.kt:132–135,225–246` |
| Event page | 210 dp wide 2:3 poster; 28 dp gap; scrollable details; 48 dp end inset. Date chip 15 sp, title 34 sp bold, description 17 sp Dim. | `MuiUfc.kt:320–337` |

- Landing empty: **No UFC events in the feed yet.** Trailer press plays inside the app or shows **No video for this event yet**. Missing art retains a fallback, not an empty image slot. OK on an event opens the details. `MuiUfc.kt:129–150,193–219,225–281`
- Details show date and known time, **Watch** on non-finished events, **Remind me** / **Reminder on** before the event, **Where to watch** before/during, **Replays and highlights** after. **None of your channels show this yet** and **Looking for videos…** are the empty texts. Back returns to the UFC landing. `MuiSports.kt:528–535`; `MuiUfc.kt:295–370`

**What is easy to get wrong:** The UFC landing and event detail are not the ordinary league page and match drawer. Midnight placeholder times are not real start times. `MuiSports.kt:522–535`; `MuiUfc.kt:77–84,324–365`

## Options and Sports settings

**Seen on a TV:** `r90-settings-sports.png` (top of the **Sports** settings category). Hold-OK menus and options below the fold are **From source only**.

- Hold OK on **My Sports**: **Top bar**, then **All Events**, **UFC**, active sports in catalogue order, **Done**. Rows say **In the bar** or **Not in the bar**. All Events and UFC are enabled with a fresh hidden list. Hold a sport for **Order in the top bar**, **Move left**, **Move right**, and remove. Hold **All Events** for **Edit League List**, **Remove from the top bar**, **Done**; **UFC** has the latter two. `MuiSports.kt:394–409,467–495,591–654,718–734`
- Select the gear to open **Sports settings**. In Settings the heading is **Sports**, then **Scores and schedules, and which of your channels show each game**. **Your Teams**, **Watching**, **Reminders**, **Channels**, **Replays & Highlights** are in that order. The capture shows a category list at left and settings groups at right, with focus on the first team row. This is the shared Settings layout, not the Sports drawer. `MuiSports.kt:505`; `SportsSettingsContent.kt:133–136,153–368`

| Group, visible order | Initial value and effect | Source |
|---|---|---|
| Your Teams: **Teams and Leagues I Follow**; **Arrange My Sports**; **Your Region** | Follow chooser; row reordering; region defaults to TV country. All Events also includes what you follow. | `SportsSettingsContent.kt:153–176`; `SportsModels.kt:347–350`; `MuiSports.kt:252–256` |
| Watching: **Hide Scores** | Off. Changes scores and result-related details, not the event list itself. | `SportsSettingsContent.kt:180–186`; `SportsModels.kt:351`; `MuiGamePage.kt:325–333` |
| **Score Delay** | 30 seconds. Delays visible scores, clocks and results; 0 disables it. | `SportsSettingsContent.kt:187–194,428–433`; `SportsModels.kt:352–353` |
| **Match Card Design** | **Gradient**; OK cycles to **Split** and back. Applies to crest-pair artwork, not every hero. | `SportsSettingsContent.kt:196–205`; `SportsLookPrefs.kt:12–16`; `MuiSports.kt:1882–1909` |
| **Score on the Info Bar**; **Game Card on the Info Panel** | Both on. The second is the corner card in the full Live TV info panel. | `SportsSettingsContent.kt:207–220`; `SportsModels.kt:354–356` |
| **Pinned Scoreboards**; **Goal Pop-ups While Watching** | Both on. Allows pinned corner boards and scoring pop-ups in full-screen Live TV. | `SportsSettingsContent.kt:221–232`; `SportsModels.kt:357–360` |
| **Video Window in Sports** | On; off routes hold-to-watch to full screen and expands the network list. | `SportsSettingsContent.kt:233–238`; `SportsModels.kt:375–376`; `MuiSports.kt:381–390`; `MuiLeagueNetworks.kt:107–110` |
| **Only Games on My Channels**; **Include Hidden Groups** | Both off. Followed teams still show with the first enabled. The second includes channels in hidden groups, not hidden channels/playlists. | `SportsSettingsContent.kt:239–250`; `SportsModels.kt:371–374` |
| **Best Channel First**; **Game Autoplay**; **Streams to Check** | Best first on. Game Autoplay off on TV; can play immediately or check first. Streams to Check defaults to 3 when offered. | `SportsSettingsContent.kt:251–272,378–397`; `SportsModels.kt:361–364,413`; `SportsAutoplay.kt:10–14` |
| Reminders: **Remind Me About My Teams**; **How Early**; **Switch to the Game Automatically**; **Scoring Alerts for My Teams** | On; 15 minutes; off; off. How Early options: at start, 5, 10, 15, 30, 60 minutes. | `SportsSettingsContent.kt:59,275–300,445–447`; `SportsModels.kt:365–370` |
| Channels: **Channel Order**; **Find Channels Again**; **Channels From**; **Preferred Channel Groups**; **Your Channel Links**; **Forget My Channel Fixes** | Shared channel order; action to refresh matches; all regions; no preferred groups; no saved links; no fixes initially. | `SportsSettingsContent.kt:304–348`; `SportsModels.kt:385–400` |
| Replays & Highlights: **Show Highlights**; **Show Condensed Games** | Both on. | `SportsSettingsContent.kt:351–364`; `SportsModels.kt:401–404` |

- Logo provider preference defaults to `auto`; stored IDs include `tsdb`, `footballlogos`, `sdv` and `espn` with fallback discovery. A visible logo-provider row in the Sports settings screen is not found. Auto stream checks and checks during playback default off; do not treat r23/r37's checking in progress as proof of the defaults. `SportsLookPrefs.kt:12–16`; `SportsModels.kt:379–380,407–410`; `SportsSettingsContent.kt:153–368`
- Global Live TV **Interface size** also affects Sports because it changes `MuiScale`: default factor 1; Compact .90, Large 1.14, Extra Large 1.30. Clock labels use the app's time format, not a setting local to Sports. `MuiKit.kt:199–220`; `ModernKit.kt:101`; `MuiSports.kt:517,825,1879`

**What is easy to get wrong:** The eye and Settings control the same Hide Scores setting. Score Delay is not Hide Scores. Retired card IDs are not choices, and a capture with a selected region, checked streams or followed items does not establish a default. `MuiSports.kt:499–505`; `SportsSettingsContent.kt:180–205`; `MuiCardMath.kt:31–35`; `SportsModels.kt:347–410`
