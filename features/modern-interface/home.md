# Android TV 1.2.0: shared look, side menu and Home

## Colours

**Seen on a TV:** `r91-appearance.png`, `r40-home.png`. Ordinary pages such as Home and Settings, and the app side menu, use native dp. The 1920 × 1080 capture is 960 × 540 dp (2 px per dp). Do not use the `MuiScale` canvas for those pages. The redesigned Live TV guide and related screens, Sports and Calendar have their own scale and surfaces; see [spec.md](spec.md#units-and-scale).

| Role | White theme | Source |
|---|---|---|
| Background / BackgroundElevated / BackgroundCard | `#0D0D0D` / `#1A1A1A` / `#222222` | `ThemeColors.kt:16–18,84–92`; `PrimitiveTokens.kt:9–14` |
| Surface / SurfaceVariant / Panel | `#1E1E1E` / `#2D2D2D` / `#1A1A1A` | `ThemeColors.kt:19–21`; `PrimitiveTokens.kt:11–15` |
| Field / Menu / Modal | `#222222` / `#1E1E1E` / `#1A1A1A` | `ThemeColors.kt:23–25`; `PrimitiveTokens.kt:11–13` |
| TextPrimary / Secondary / Tertiary / Disabled | `#FFFFFF` / `#B3B3B3` / `#808080` / `#4D4D4D` | `Color.kt:131–135`; `PrimitiveTokens.kt:8,17–21` |
| Accent (`Secondary`) / variant / on-accent | `#F5F5F5` / `#E0E0E0` / `#111111` | `ThemeColors.kt:84–89`; `PrimitiveTokens.kt:10,22–23` |
| FocusRing / FocusBackground / FocusContent | `#FFFFFF` / `#303030` / `#FFFFFF` | `ThemeColors.kt:89–90`; `Color.kt:137–140` |
| Divider / Overlay / PlayerOverlay | `#333333` / black at 85% / black at 80% | `Color.kt:116–121`; `ThemeColors.kt:22–26`; `PrimitiveTokens.kt:16` |
| Rating / IMDb / Error | `#FFD700` / `#F5C518` / `#CF6679` | `PrimitiveTokens.kt:42–43,51` |

White is the fallback in `MainActivity.kt:698,867`; the per-profile store leaves an unset theme null (`ThemeDataStore.kt:25–42`). The first appearance swatches are White, Crimson `#E53935`, Ocean `#1E88E5`, Violet `#8E24AA`, Emerald `#43A047` (`ThemeColors.kt:28–64,84–92`; `PrimitiveTokens.kt:23–35`). AMOLED Mode is off; on, it turns the background pure black. The separate AMOLED surfaces switch is off too; surfaces turn black only when both are on (`ThemeDataStore.kt:58–67`; `Color.kt:107–119`).

## Text

Default **Inter** (bundled variable font); **DM Sans** and **Open Sans** are selectable. Missing or invalid font falls back to Inter (`ThemeDataStore.kt:47–55`; `Type.kt:17–51`). Ordinary pages use the selected family. Do not infer ordinary page weights from the Live TV text implementation.

| Style | Size / line height (sp) | Weight | Letter spacing (sp) | Source |
|---|---:|---|---:|---|
| Display large / medium | 48/56 · 36/44 | Bold | −0.5 · 0 | `Type.kt:72–86` |
| Headline large / medium | 28/36 · 24/32 | SemiBold | 0 · 0 | `Type.kt:87–100` |
| Title large / medium / small | 20/28 · 16/24 · 14/20 | Medium | 0 · 0.15 · 0.1 | `Type.kt:101–121` |
| Body large / medium / small | 16/24 · 14/20 · 12/16 | Normal | 0.5 · 0.25 · 0.4 | `Type.kt:122–142` |
| Label large / medium / small | 14/20 · 12/16 · 10/14 | Medium | 0.1 · 0.5 · 0.5 | `Type.kt:143–163` |

Some components override those styles. For example, Home row headings use Title medium with SemiBold (`ModernHomeRows.kt:595–602`).

## Focus

- White draws a **white** ring, not the off-white accent. A theme supplies the focus ring; it is a solid brush for one colour or a linear gradient for several, not an independent on/off Home setting (`ThemeColors.kt:84–91`; `FocusRingStyle.kt:11–44`).
- Modern Home artwork normally uses a **2 dp** shape-following ring, without a general scale-up or glow; a collection folder can use an artwork-based glow. Labels below the image are outside the ring (`ModernHomeRows.kt:1328–1351,1588–1628`; `ContinueWatchingSection.kt:705–715`; `SpacingTokens.kt:59–64`; `LightweightCard.kt:79–98`).
- The classic side menu uses a filled pill, not the Home ring. Current page, focus and pressed state are not interchangeable (`MainActivity.kt:2410–2469`). Settings' category focus in `r91-appearance.png` is a white outline, while a checked swatch indicates selection.

## Shapes and spacing

| Token or use | dp | Source |
|---|---:|---|
| Corner steps | 0, 2, 4, 8, 12, 14, 16, 20, 28, full | `ShapeTokens.kt:46–55` |
| Poster / ordinary button / badge | 12 / 12 / 4 | `ShapeTokens.kt:61–68` |
| Backdrop / dialog / floating sidebar | 16 / 16 / 30 | `ShapeTokens.kt:61–71`; `NuvioDialog.kt:48–57` |
| Basic spacing steps | 0, 1, 2, 4, 8, 12, 16, 24, 32, 48, 56 | `SpacingTokens.kt:57–69` |
| Screen horizontal / vertical; compact | 48 / 24; 32 / 16 | `SpacingTokens.kt:70–77` |
| Rail row gap / item gap / header gap | 24 / 12 / 14 | `SpacingTokens.kt:78–85` |
| Standard dialog | 520 wide; 24 inside; 16 between blocks; 1 outline | `NuvioDialog.kt:44–85,99–125` |

### Appearance

**Seen on a TV:** `r91-appearance.png`. The Default settings look has a category column and a detail pane. The capture has **Appearance** focused in the category column and **Settings** current in the app rail. The category list is already scrolled.

| Region, top to bottom | Source size or measured bounds |
|---|---|
| Outer settings panel | 28 dp corners, 1 dp outline, 20 dp inner pad (`ComponentTokens.kt:157–160`; `SettingsDesignSystem.kt:335–356`). Measured x=172–1855, y=48–1031 px |
| Category column | 220 dp, then 16 dp gap (`SettingsScreen.kt:826–834`). Measured x=212–652; details start x=684 px |
| Title, then subtitle | **Appearance**, **Choose your color theme, font and language**; visible ink starts near y=97 and 164 px (`ThemeSettingsScreen.kt:183–188`) |
| First group | **Color Theme**, **Pick the accent color used across the app**. About x=684–1815, y=220–717 px; swatches start x=720, y=364 px |
| Swatches | 96 dp wide, 18 dp corners, 10 dp gaps, 40 dp circle, 20 dp check. Label medium (`ThemeSettingsScreen.kt:192–202,437–497`). In the image White is checked |
| Switch under swatches | **AMOLED Mode**, **Use pure black for app backgrounds**. About x=712–1788, y=565–690 px; switch off. Surfaces option is conditional (`ThemeSettingsScreen.kt:244–263`) |
| Next group | **Settings Style**, **Choose how the settings screens are presented**. Starts at x=684, y=745 px. **Default**, **Minimal**, **Top Bar** from left to right; Default is checked (`ThemeSettingsScreen.kt:267–288,583–592`; `strings.xml:421–425`) |

Default is `CLASSIC` in `ThemeDataStore.kt:70–77`. **Launcher Artwork** and **Font and Language** controls are further down (`ThemeSettingsScreen.kt:296–325`), outside the capture. The default settings style is independent of the Home and side menu styles.

#### What is easy to get wrong

Do not turn AMOLED on just because the reference looks dark. Do not use the swatch's check as the focus indicator, or copy the scrolled category list as the opening state.

#### Check your page

1. Start with White, Inter, Default settings style and AMOLED off.
2. Check the dark grey panel against the darker page and rail.
3. Move focus away from Appearance; the White swatch should stay checked.
4. Confirm the colour picker scrolls horizontally and the detail pane vertically.
5. Toggle AMOLED and check that black surfaces are a separate choice.
6. Change font and confirm that ordinary text follows it.

## Side menu

**Seen on a TV:** `r40-home.png` (closed), `r12b-sidemenu-home.png` (open over Home), `r12-sidemenu.png` (open over Live TV). These show **Classic**, the default. **Modern Sidebar**, **blur** and **collapsed by default** all read false when unset (`LayoutPreferenceDataStore.kt:247–255`; branch in `MainActivity.kt:1551–1592`).

### Classic rail, from top to bottom

| Region | dp and reference pixels | Source |
|---|---|---|
| Rail | Closed 72 dp / 144 px; open 196 dp / 392 px, full height; Background. Root inset is only 54 dp / 108 px and does not change on opening | `ComponentTokens.kt:134–135`; `MainActivity.kt:2021–2024,2108–2123,2305–2324`; `LayoutMediaTokens.kt:37` |
| Profile | Only when open and multiple profiles exist; otherwise wordmark (42 dp high). In the capture, avatar about 34 dp / 68 px, centre (118,136); text starts x≈168 px | `MainActivity.kt:1567,1592,2146–2205` |
| Main list | 92 dp top padding inside the 12 dp outer pad, plus 4 dp scroll padding. Rows 42 dp high, 4 dp apart; open base width 148 dp, full-pill corners, 22 dp icons. First icon centre around (96,258) px; subsequent standard centres 92 px apart | `MainActivity.kt:2256–2290,2450–2459`; `ComponentTokens.kt:139–140`; `SpacingTokens.kt:86–91` |
| Focused row | 1.1× scale; the grey pill in the open capture is about x=33–359 and 92 px tall. Labels start around x=155–157 px | `MainActivity.kt:2413–2459` |
| Divider | 1 dp white at 14%, 5 dp vertical and 12 dp horizontal padding. Measured x=72–320 open and x=72–120 closed, y≈594–596 px | `MainActivity.kt:2216–2223` |
| Settings | Pinned below scrolling pages, not just the next row. Gear centre (96,998) px in all four captures | `MainActivity.kt:1470–1476,2262–2299` |

Closed: accent on the current icon, TextTertiary on the rest. Open: focus wins with FocusBackground and white content; an unfocused current page instead gets Secondary fill and OnSecondary content; other items use TextSecondary (`MainActivity.kt:2413–2442`). Opening dims and covers the page without shifting it. The classic scrim is supplied by `ModalNavigationDrawer`; its numeric opacity is not set at the call site (`MainActivity.kt:2108–2123`).

### Order and availability

Base order: **Home → Discover → Search → Library → Calendar → Live TV → Sports → On Demand → Recordings → Downloads → NuTube → Music**. **Settings** is separate and last. A saved comma-separated order wins; discard unknown and duplicate IDs and insert each missing page after its nearest preceding default neighbour. `videos` is the saved ID for NuTube. The optional divider goes above the first visible Live TV, Sports, On Demand or Recordings entry, unless it is already first. There is no active Live TV submenu in this release (`CalendarModels.kt:321–361`; `MainActivity.kt:1376–1384,1461–1477`).

| Page | Visibility |
|---|---|
| Home | Can hide only with another valid startup route; Home navigation then redirects there (`MainActivity.kt:1353–1374`) |
| Discover | Only in the rail when its location is **In Sidebar**; default is in Search (`MainActivity.kt:1444–1447`; `LayoutPreferenceDataStore.kt:270–285`) |
| Search, Library | Unless hidden (`MainActivity.kt:1448–1449`) |
| Calendar | Not hidden, and follows or shows exist, or **Calendar in menu** is on (`MainActivity.kt:1344–1352`) |
| Live TV, Sports | Each has its own sidebar switch; both default on (`LiveTvModels.kt:518`; `SportsModels.kt:348`; `MainActivity.kt:1306,1341–1343,1452–1454`) |
| On Demand | Imported movies or series and both On Demand and its sidebar switch enabled (`MainActivity.kt:1307–1311`) |
| Recordings | Sidebar on, Live TV in sidebar, recording/schedule/rule exists, not hidden. Recording dot goes here, or to Live TV when this entry is absent (`MainActivity.kt:1312–1332,1451–1453`) |
| Downloads | At least one download and not hidden (`MainActivity.kt:1333–1337`) |
| NuTube, Music | Feature enabled; NuTube also needs build availability. Both off by default; labels may be changed (`MainActivity.kt:1383–1384,1456–1457`; `LiveTvModels.kt:670–671`) |

Menu order and hidden list default empty, Calendar override off, separator on, On Demand and Recordings sidebar switches on (`LiveTvModels.kt:650–675`; `LiveTvPreferences.kt:894–901`). Capture order is Home, Search, Library, Calendar, divider, Live TV, Sports, On Demand, Settings. Icons are house, magnifier, library box, calendar, TV, trophy, video library and gear respectively (`MainActivity.kt:1443–1475`).

### Remote and alternate style

- Left opens when there is no further content focus to the left; Right closes. Up/Down follow visible items and cross the gap to Settings. OK opens the page and closes the drawer; OK on the current page transfers focus back. The profile entry opens the profile picker (`MainActivity.kt:2125–2136,2153–2196,2240–2255,2358–2375`). Directions mirror for right-to-left locales.
- Back on an ordinary root page opens the drawer if closed, unless the page handles Back first. Hold Back can bypass Home's return-to-start action. Back again with the drawer open takes the app exit path (`MainActivity.kt:2037–2045,2330–2354`).
- **Modern Sidebar — from source only.** Uses a floating current-page pill when closed, instead of the classic icon column; Search suppresses that pill. Open panel is 230 dp wide, rounded 30 dp, with inset 14 dp at its leading edge and 16 dp at top. The 184 dp collapsed sizing token is not the painted pill width (`ComponentTokens.kt:136–137`; `ShapeTokens.kt:70`; `MainActivity.kt:2586–2587,2899–2910,3030–3059`). It retains the profile/wordmark, divider and pinned Settings pattern (`ModernSidebarBlurPanel.kt:160–195,211–275`).
- Floating panel: `#161618` at 97% without blur; with blur at 65%. Black surfaces use black. Blur ramps after 34% of opening, up to 26 dp with 0.66 input scale and up to 0.04 noise (`ModernSidebarBlurPanel.kt:103–137`; `StrokeElevationEffectTokens.kt:72`). The pill reports its right, bottom and centre pixels for Live TV and Sports, not a Home layout scale (`NavChrome.kt:5–16`).
- Modern uses the same edge-arrow and Back entry (including hold Back). When the floating pill is allowed to shorten, Down makes it icon-only and Up widens it. The expanded surface fades in 280 ms and out in 200 ms (`MainActivity.kt:2640–2648,2693–2696,2812–2874,2974–2983`).
- `SidebarLabels.kt:29–85` measures one-line text and shares the smallest fitting size, rounding down to half-sp with an 11 sp floor. The source still permits ellipsis; the capture visibly cuts **On Demand**. Do not use that cut as the label.

### What is easy to get wrong

Opening the classic menu is not a layout change. Its width and the inset reserved for it are deliberately different. The grey pill marks focus, not necessarily the selected page. The classic rail is the default even though Modern Home is the default.

### Check your page

1. On Home, compare the closed rail and open overlay at 1080p.
2. Open over Live TV and check that only the dimming and overlay change.
3. Move Up/Down from the current page and distinguish focus from selection.
4. With several pages hidden, move Down from the last page to Settings.
5. Change the order and confirm the divider follows the first eligible page.
6. Try one profile and then two: wordmark versus profile picker entry.
7. Check Left, Right, OK, Back and hold Back on Home.
8. Enable Modern Sidebar and verify that it replaces the rail, not Home's layout.

## Home

**Seen on a TV:** `r40-home.png` (first Continue Watching card focused) and `r12b-sidemenu-home.png` (catalogue cards, menu open). **Modern** is the unset Home layout (`LayoutPreferenceDataStore.kt:171–175`; `HomeScreen.kt:428–460`).

### Hero and row layout

| Region | Source size and type | Capture check |
|---|---|---|
| Root and content | 54 dp root inset; hero text and row start another 52 dp inside (`LayoutMediaTokens.kt:37`; `ModernHomeContent.kt:764–765,1136–1141`; `ModernHomeRows.kt:599–602,714`) | First text and card x≈212 px |
| Default hero art | Top-end, 72% page width, offset 56 dp towards end; height = screen height minus row viewport plus title line height plus 14 dp. Row viewport is 52% in portrait catalogue mode, 49% in landscape. Optional full-screen art fills the entire Home area (`ModernHomeModels.kt:30–34`; `ModernHomeContent.kt:1040–1084`; `SpacingTokens.kt:69`) | `r40` shows art well behind the first row. This is the full-height look, not the unset short hero |
| Hero text block | 42% width after padding; bottom aligned above row viewport with another 16 dp gap (`ModernHomeModels.kt:30`; `ModernHomeContent.kt:1136–1141`) | Title, meta, highlight, description share a left edge |
| Logo / fallback title | Fit, not crop, 100 dp high, 100–220 dp wide. Fallback Headline large 28 sp SemiBold, at 92% in portrait mode, up to two lines; nominal 8 dp vertical spacing also scaled with title (`ModernHomeHero.kt:694–762`) | Visible logo ink about x=212–653, y=105–200 px in `r40`; not the image box |
| Meta block | Label medium 12 sp, TextSecondary. Type or episode info, first genre, runtime and release/year when available; dot separators; optional second line for highlight, age/status, IMDb and other ratings. IMDb can sit on the primary line for movies without secondary badges (`ModernHomeHero.kt:767–954`) | Meta y≈274; white remaining time y≈319 px in `r40` |
| Description | Body medium 14/20 sp, scaled to 90% in portrait; up to 4 lines, text direction follows description. Optional auto-scroll (`ModernHomeHero.kt:694–735,959–970`) | Four lines y≈366–512 px in `r40` |
| Row headers and gaps | Title medium 16/24 sp SemiBold; 14 dp to artwork; 12 dp card gap and 24 dp gap between row blocks (`ModernHomeRows.kt:595–602,954–964`; `ModernHomeRowsList.kt:404,522`; `SpacingTokens.kt:64–66`) | `r40`: heading y≈560, art y≈621; 24 px gap; next heading y≈913, art y≈973 |

Hero uses focused-item information, not a permanent banner. Backdrop art crops to fill (`ModernHomeHero.kt:456,475`). Art gets a leading-side gradient from solid Background to clear over 45% of short art or 65% of full art. At 22%, 46%, 76% of that fade the short alphas are .86, .56, .16; full .90, .80, .42. Bottom starts at 82% of short art (stops at 0/.25/.65/1 at 0/40/75/100%) or 64% of full art (0/.35/.75/1 at 0/30/60/100%). RTL reverses the horizontal fade (`ModernHomeHero.kt:549–623`).

### Rows and artwork

Continue Watching if enabled and populated, optional **Upcoming** if split, then visible catalogue and collection rows in the configured content order. Loading catalogue placeholders keep a row slot. Usual catalogue header is the capitalized catalogue name, optional addon attribution, then ` - Movie` or ` - Series` when the type suffix is on (`ModernHomePresentation.kt:31–127,155–178,227–369`; `ModernHomeModels.kt:680–693`; `strings.xml:139,1224`). The second heading in `r40` is a catalogue heading, not the fixed Upcoming label.

| Artwork | Size using the default 126 × 189 dp base | Rules |
|---|---|---|
| Portrait catalogue | 114.3 × 171.5 dp (≈229 × 343 px), both axes ×0.84×1.08 | Default. 12 dp corners. Metadata labels are off by default (`ModernHomeContent.kt:722–729,764`; `LayoutPreferenceDataStore.kt:259,291,337–345`) |
| Landscape catalogue | 209.4 × 118.3 dp (≈419 × 237 px), width ×1.24×1.34 then height ÷1.77 | Optional. `r12b` shows artwork ≈419 × 238 px with text underneath. The title is scaled Title small, one line; subtitle (often year) Label small with 2 dp gap; title sits 8 dp below art, 4 dp inset (`ModernHomeRows.kt:1352–1356,1598–1628`) |
| Continue Watching **Card** | 209.4 × 118.3 dp (≈419 × 237 px) | Default. `r40` art at x≈212–631, y≈621–858; its 2 dp focus ring extends around the edge, not around the heading (`ModernHomeContent.kt:730–742`; `ContinueWatchingSection.kt:705–715`) |
| Continue Watching **Poster** / **Wide** | Same as portrait catalogue / 264.6 × 105.8 dp (≈529 × 212 px) | Poster has text below; Wide has a portrait art strip beside the text. Width is base ×2.1, height ×0.4 (`ModernHomeContent.kt:102,730–742`; `ContinueWatchingSection.kt:126–136,919–953,964–1012`) |

Default CW Card: crop episode artwork when available, with artwork fallback; shade the lower part (fade starts at 45% height). Bottom left: episode code, title, episode title, in Label medium / Title small / Body small; text inset 12 dp. Top right: badge at 8 dp inset with 8 × 4 dp padding; Label small, Background at 80% except New Episode `#1D4ED8`, New Season `#B45309`, Premiere `#7C3AED`. Remaining-time formats include **17m left**, **1h 5m left**, **Resume**, and a percentage if duration is unavailable. Next-up badges can instead show **Next Up**, **New Episode**, **New Season**, **Premiere**, **Upcoming** or the air date. Progress uses a 3 dp rounded track, black at 30%, accent fill, 10 dp side inset; not on unstarted Next Up cards (`ContinueWatchingSection.kt:102–104,360–422,504–560,608–615,653–660,799–819,842–913,1129–1163`; `strings.xml:140–172`).

**Live TV pill.** Not a focusable button or a route to the guide. Press **Up** on the top row to reveal the hidden Live TV row above it; going down into ordinary rows hides it again. The indicator goes beside Continue Watching or the first row title if there is no CW. Size: 12 dp leading gap; 1 dp white 18% border, white 10% fill; 7 dp red `#E24B4A` dot, **Live TV** at 12 sp Medium and 14 dp up chevron. In `r40` the pill is about x=530–708, y=553–594 px. Requires Live TV sidebar enabled, a profile that hasn't hidden the row and available content (`LiveTvHomeRow.kt:79–155,180–194`; `ModernHomeRowsList.kt:319–333,419–422,492–495`).

### Focus, navigation and states

- Initial ordinary focus is item zero in the first non-live row; saved row/item keys and scroll anchors restore when possible. Left/Right scroll items, Up/Down scroll row blocks. Focused row header is brought toward a 40 dp inset in the row viewport; fast movement delays artwork work. Image prefetch waits 150 ms horizontally, pending placeholder rows 240 ms vertically (`ModernHomeContent.kt:510–569,665–716,1051–1062`; `ModernHomeRows.kt:714–744,865–936`; `ModernHomeRowsList.kt:244–255,351–388`).
- For a catalogue that supports paging, start loading more when the last visible index reaches total minus four. Do not request the same total again while still at the end (`ModernHomeRows.kt:659–665,676–709`).
- Back stops a full-screen trailer first; on a later item in a row it returns to the first item; otherwise the root can open the menu. Hold Back opens the menu directly (`ModernHomeContent.kt:283–295`; `MainActivity.kt:2329–2354`). OK on a catalogue card opens details; default CW OK opens stream selection or resume (`ModernHomeRows.kt:177–212,234–287`; `LayoutPreferenceDataStore.kt:445–448`; `strings.xml:1216–1223`).
- A steady focused portrait catalogue item can expand to its existing height ×16/9, springing wider in the row. The default wait is 3 seconds with 150 ms minimum. Scroll, navigation and opening the menu cancel or reset it; hold OK is not a reset key. Landscape normally doesn't widen; its expanded-card trailer can replace art at the same size. Trailer autoplay uses the same steady-focus flow, is off by default, starts muted if enabled, and defaults to Hero Media rather than Expanded Card. During active live preview, catalogue trailers do not start (`ModernHomeContent.kt:195–212,360–388,924–945`; `ModernHomeRows.kt:1140–1182,1638–1655`; `LayoutPreferenceDataStore.kt:307–334`).
- At startup, wait for preferences and stable content; stable-content gate has a 5 s timeout, and the first reveal fades and rises for 320 ms. The startup loader can be the shared splash; later placeholder rows shimmer rather than clearing all of Home (`HomeScreen.kt:83,252–272,304–328,398–425`; `ModernHomePresentation.kt:274–321`).
- No-source, no-catalogue and request failures are different. No-source title is **No content sources**; empty hints include **No addons installed. Add one to get started.**, **No catalog addons installed. Install a catalog addon to see content.**, and **No home catalogs available**. Other errors show the supplied message or **An error occurred**. A videos-only Home can render instead of empty (`HomeScreen.kt:283–284,329–394`; `strings.xml:19,99–103,2733–2734`; `strings_servers.xml:55`).

### Hold OK actions

Both cards use the Android system long-press timeout, not the fixed Live TV hold timing. A remote Menu key also invokes options. The centred `NuvioDialog` eats the release that opened it; fresh OK selects, Back dismisses (`LongPressKeyTracker.kt:11–51`; `ModernHomeRows.kt:1376–1419`; `ContinueWatchingSection.kt:666–703`; `NuvioDialog.kt:70–96`). The conditional entries below stay in order.

| Card | Subtitle and ordered entries |
|---|---|
| Continue Watching | **Choose what you want to do with this item.** → **Go to details** → **Download episode** or **Download movie** (eligible) → **Not today (back on Home tomorrow)** (calendar release alert) → **Play manually** (when offered and playable) → **Start from beginning** (playable in-progress) → **Mark as watched** (eligible) → **Remove** (`ContinueWatchingSection.kt:1190–1293`; `strings.xml:174–177,192,215`; `strings_home_download_actions.xml:3–5`) |
| Catalogue | **Title actions** → **Go to details** → **Remove from Home** (eligible On Demand item) → **Download episodes** or **Download movie** (eligible) → **Add to library** or **Remove from library** → **Manage Lists** → **Mark as watched** or **Mark as unwatched**. First focus is Go to details (`HomeScreen.kt:520–546,873–985`; `strings.xml:174,178,189–192,2318`; `strings_iptv_home_remove.xml:4`) |

### Saved layout defaults

| Setting | Unset value and source |
|---|---|
| Home layout | **Modern**. **Classic** uses its separate hero/row layout; **Grid** uses a grid instead of the Modern carousel (`LayoutPreferenceDataStore.kt:171–175`; `HomeScreen.kt:428–460,597–715`) |
| Hero / landscape / full-screen art | Hero section on; landscape and full-screen art off (`LayoutPreferenceDataStore.kt:259–268`) |
| Card labels and row titles | Ordinary poster labels on; Modern poster labels off; addon name and type suffix on; classic focus gradient off (`LayoutPreferenceDataStore.kt:287–303`) |
| Card geometry / depth | 126 × 189 dp base, 12 dp radius; depth off (`LayoutPreferenceDataStore.kt:60–63,336–361`) |
| Expand / trailer | Expand on, 3 s. Focused trailer off, muted on, target Hero Media; continue trailer in details off (`LayoutPreferenceDataStore.kt:63,307–334`). Separate trailer settings (enabled, 7 s, background off, pause on scroll on) are not the Modern Home expansion timer (`TrailerSettingsDataStore.kt:41–46`) |
| Hero description / ratings | Auto-scroll off; home IMDb Show All; full release date on; hide unreleased off; always show landscape clearlogo off (`LayoutPreferenceDataStore.kt:385–401,460–464`) |
| CW | On, Card; episode thumbnails, unaired Next Up, premieres and furthest episode on; blur unwatched Next Up off; Default recency sort; Open Stream on select (`LayoutPreferenceDataStore.kt:179–188,412–448`; `strings.xml:1208–1223`) |
| Navigation and loading | Memory-only vertical scroll and smooth bring-into-view on; fast horizontal navigation and follow addons order off; startup splash on (`LayoutPreferenceDataStore.kt:381,468–480`) |
| Live TV row | No profiles hidden at first. Its visibility is still gated by Live TV in sidebar and available row content (`LiveTvModels.kt:518,780`; `LiveTvPreferences.kt:963–964`; `LiveTvHomeRow.kt:99–104,127–134`) |

### What is easy to get wrong

The captures combine non-default art or label settings with the default classic menu. Use the actual Modern dimensions, not generic backdrop or Continue Watching tokens. The focused catalogue card can widen while the ordinary CW Card never does. The live pill is a hint for Up, not an OK action. Keep the captured titles and rows out of the layout rules.

### Check your page

1. Start on the first Continue Watching card; remove CW and check the first catalogue card takes focus.
2. Move across the row and check the hero and the remaining-time badge change with the item.
3. Compare portrait, landscape and CW Card at the default size; check the measured x and gaps at 1080p.
4. With a live row available, press Up at the pill and then Down; check reveal and tuck-away.
5. Wait three seconds on a catalogue poster, then move; check expansion and collapse without autoplay by default.
6. Hold OK on a catalogue card and on a CW card; compare action order and check that releasing OK does not select.
7. From the fourth card press Back, then Back again; check row start, then menu.
8. Try a slow source, an empty configuration and a failed request; verify the three states are distinguishable.
