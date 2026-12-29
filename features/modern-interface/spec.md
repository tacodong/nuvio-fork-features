# Modern Interface (Nuvio + IPTV for Android TV 1.2.0)

What Brian's Android TV app looks like and does in 1.2.0, written down so the other forks can match it. It covers Live TV, the full-screen player and Sports with every display setting that changes them, and since version 2 the ordinary pages: menu, Home, details, Search, Library, Calendar, Settings and the movie player.

| Part | File |
|---|---|
| Shared look: scale, colours, focus, controls, look settings | this file, and [tokens.json](tokens.json) |
| Guide, Channels tab, search, drawers, Live TV display | [live-tv.md](live-tv.md) |
| Full-screen bar, Quick Channels, channel browser, Backups, audio, More | [player.md](player.md) |
| My Sports, All Events, tables, networks, follow pages, game page | [sports.md](sports.md) |
| Side menu, Home, and the shared look of ordinary pages | [home.md](home.md) |
| Movie and series page, seasons, episodes, cast, choosing a source | [details.md](details.md) |
| Search, Discover, Library, See All, Calendar, On Demand | [browse.md](browse.md) |
| Settings, profiles, sign-in, first start | [settings.md](settings.md) |
| Movie and episode player | [video-player.md](video-player.md) |

**Where it comes from.** The released 1.2.0 app running on a 1920 × 1080 Android TV box on 2026-12-22, compared with the 1.2.0 source. File and line references are to `app/src/main/java/com/nuvio/tv/` in that version, mostly `livetv/mui/`. Each section says whether it was seen on the TV or comes **from source only**.

**The screenshots are not here.** Names such as `r04-top.png` are captures that show a real profile and real playlists, so they stay on the owner's drive. The text stands on its own without them. The owner's agents can find the captures in the private repository `tacodong/nuvio-reference-private`; never copy one into a public repository, issue or pull request.

This is a reference, not a checked feature: it has no fixtures, so no fork can be "checked at v1" against it.

**Pages added in version 2** were read mostly from the source, by AI agents. Every file and line they cite was checked to exist, but not every number was checked by hand. Check a size against the source or the app before relying on it, and correct the page if it is wrong. Paths starting with `music-tv/` are outside the main source folder.

**How to use it in another app.** Read the page for the screen you are building, start from its dp and sp sizes and convert them once for your canvas, then go through its "Check your page" list. If your platform can't do something, say so in the status table below instead of leaving it out silently.

## Units and scale

Get this right first. A wrong canvas makes every size on the page wrong by the same amount, which is easy to miss.

Sizes are the source's dp and sp. `MuiScale(designWidthDp)` lays a screen out as if it were that many dp wide:

```
k = min(width / design, height / (design × 9/16)) × Interface size      kept within 0.5–2.4
```

`width` and `height` are the space the page gets, **after** the side menu. A scaled page opened inside another keeps the outer page's scale unless it asks to be scaled again (`MuiKit.kt:200–225`).

| Canvas | Screens |
|---|---|
| **1280** | Live TV (Guide and Channels), channel browser over video, Backups, Multiview, Calendar, On Demand, Recordings, Downloads, the Sports game panel |
| **1200** (the default) | Sports, game page, follow pages, menus, dialogs, display panel, reminder pop-up |
| None: the TV's own dp | Full-screen play bar and zap banner |

A menu or panel opened over Live TV therefore uses Live TV's scale, not its own 1200.

Measured on the 1920 × 1080 box, which is 960 dp wide at 2 px per dp:

| Where | px per source dp | Why |
|---|---|---|
| Live TV, its menus and display panel | 1.416 | The page is 1812 px wide after the side menu: 1812 / 1280 |
| Sports | 1.51 | 1812 / 1200 |
| Channel browser over video | 1.5 | Full width: 1920 / 1280 |
| Play bar, zap banner | 2 | Not scaled |
| Backups flyout | 2 | Measured. The source asks for 1280, so 1.5 was expected; the reason is not known |

The page's own area starts 108 px (54 dp) from the left. The closed side menu paints 144 px, so it covers the first 36 px of the page. The 28 dp page margin then puts content at about x = 148–150.

## Colours

`MuiKit.kt:117–190`. "Super AMOLED" is the deepest black mode.

| Name | Normal | Super AMOLED | Used for |
|---|---|---|---|
| Bg | `#0D0D0D` (`#000000` with AMOLED on) | `#000000` | Page |
| Card | `#242424` | `#0B0B0B` with a 1 dp Line outline | Cards, idle buttons |
| Raised | `#2D2D2D` | `#1A1A1A` | Chips, tiles on a card |
| Focus | `#3C3C3C` mixed 10% to the accent | `#262626` mixed the same way | Focused fill |
| Line | `#2E2E2E` | `#2B2B2B` | Dividers |
| Track | `#444444` | `#2F2F2F` | Progress and switch track |
| Text / Dim | `#FFFFFF` / `#808080` | same | Main and secondary text |
| Live / LiveBg | `#FF5A5F` / `#3F2427` | same | LIVE tag, now line |
| Star | `#F5B041` | same | Favourites |
| Scrim / Veil | `#CC000000` / `#8C000000` | same | Behind drawers and dialogs |
| Accent, onAccent | From Settings › Appearance. White on the White theme, with black on top of it | same | Selected items, progress, focus ring |

### Background colour

Live TV display › Look & filters › Background color. It changes the page **and tints the cards**. Default is Match Theme.

| Choice, in order | Tint | Page |
|---|---|---|
| Match Theme | The Appearance theme's colour (table below) | On the White theme: flat Bg, neutral grey cards |
| Onyx | None | Plain black, neutral grey cards |
| Original | `#6A4FD0` | Glow |
| Arctic Blue | `#2B5FB0` | Glow |
| Emerald | `#1FA58B` | Glow |
| Rose Gold | `#B05A9A` | Glow |
| Copper | `#C8773A` | Glow |
| Graphite | `#59606E` | Glow |

With a tint `t`:

- Page base is `t` mixed 95% to black.
- Top-left glow: radial from the corner, `t` at 30%, then 12%, then clear. Radius 62% of the longer side.
- Bottom-right glow: the same from that corner at 24%, 9%, clear. Radius 56%.
- Card becomes `#16161A` mixed 13% to `t`. Raised starts from `#1E1E23` and is tinted the same way. Super AMOLED keeps its own Card and Raised as the start and mixes in 0.6 of that (7.8%).

Match Theme picks: Arctic Blue and Ocean → Arctic Blue; Rose Gold and Rose → Rose Gold; Emerald and Jade → Emerald; Graphite → Graphite; Gold and Amber → Copper; Violet → Original; Crimson and a custom theme → their own colours.

**What is easy to get wrong:** leaving the cards grey over a tinted page, or drawing one glow. Both corners glow and the middle stays almost black (`MuiKit.kt:245–268`, `LiveTvComponents.kt:277–345`).

## Text

- Only text marked `strong` is bold. The source passes a `weight` to many `MuiText` calls, but `MuiText` ignores it, so titles that look bold in the code are regular on screen (`MuiKit.kt:597–625`). The play bar uses `LiveText`, which does honour weight.
- One line, cut with "…". A focused label that doesn't fit scrolls once after 1.2 seconds.

## Focus

One look everywhere (`MuiFocusBox`):

- An accent ring 2.5 dp wide, drawn **outside** the item and following its corner radius.
- On an item that is also selected (filled with the accent), a 2 dp dark gap comes first, then the ring.
- The item grows to 1.04 over 80 ms and is drawn above its neighbours. Low-memory devices skip the animation.
- Cards also get a soft glow: six rings 2.6 dp apart, from 11.5% and fading out. Sports game cards outline only the artwork and don't grow.
- Focused, selected and playing are three separate states and can all show at once.
- Holding OK for 500 ms opens the item's options. The full-screen player uses 550 ms.

## Shared controls

| Control | Size and behaviour |
|---|---|
| Top bar | Row 50 dp high, 27 dp from the top; side margin 28; 10 between buttons; 18 before the clock. Clock 15 sp Dim |
| Round top button | 44 dp, icon 20. **Shows only its icon** until it is focused or selected, then widens to a pill: 14 side padding, 8 gap, 16 sp label |
| Round action button | 40 dp, icon 18. Label (15 sp bold) only while focused. Accent fill when on |
| Pill | 50 dp high, 15 side padding, icon 17, gap 10, text 17 sp. Selected: accent fill, bold text |
| Card | 26 dp corners |
| LIVE tag | 14 sp Live on LiveBg, 6 dp corners, 9 × 3 padding |
| LIVE tag on artwork | 12 sp `#E0262D` on 68% black, fully rounded |
| NEXT tag | 13 sp Dim on Raised |
| Progress | 4 dp, Track with an accent fill |
| Playing mark | Three moving bars, 24 dp |
| Channel logo | Fitted, never cropped, **no box behind it**. Without a logo: initials, skipping country and quality words |

Drawers open from the **right edge at full height** over a Scrim: menus 420 dp (610 wide), Live TV display 620 dp. Only short dialogs are centred.

## Side menu

- Closed: a 144 px rail of icons. Open: 392 px with labels, over the page, which dims and doesn't move.
- Order on the TV: profile, Home, Search, Library, Calendar, a divider, Live TV, Sports, On Demand, then Settings near the bottom.
- The page you are on has a white icon when closed. When open it gets a grey pill; the focused row gets an accent fill.

## Settings that change the look

The full list for the guide, with defaults, is under **Live TV display** in [live-tv.md](live-tv.md). The play bar's own settings are in [player.md](player.md), Sports in [sports.md](sports.md). The ones that affect everything:

| Setting | Default | Choices |
|---|---|---|
| Interface size | Default | Compact 0.9, Default 1, Large 1.14, Extra large 1.3. Multiplies `k` above |
| Background color | Match Theme | Eight, above |
| Full screen info bar | Fade | Fade, Panel |
| Country flags on categories | On | A flag before a group that names a country. Two-letter prefixes count too, which can guess wrong: `CH` gives Switzerland |
| Appearance › Color Theme, AMOLED Mode | White, off | Sets the accent and Bg |

There is no classic look to switch back to. The stored `modernInterface` setting still exists and defaults to off, but 1.2.0 ignores it (`ModernLook.kt:21–33`).

**Don't copy the captures as defaults.** The box they come from had these changed: Background Original, Detailed rows on, Two-line names on, Group icons off, Channel counts off, Channel numbers off, Number 1, 2, 3… on, Playlist name off.

With Group icons on, a group whose name already starts with a flag emoji shows two flags. That is how 1.2.0 behaves, not something to match on purpose.

## Android TV after 1.2.0

This reference stays on the released 1.2.0. Android TV's `dev` has moved on (45b9e19be, with homelessbrian's `dev` up to 8a4084a5b). From source only, the changes to these screens so far:

| Where | Change |
|---|---|
| Guide | **Visible time slots**: Auto (default), 6, 5, 4 or 3 half hours. **Two-line programme titles**, off by default |
| Guide | The preview is always the larger size, `(header height + 94 dp) × 16/9`, with or without artwork |
| Guide | The favourite star and the catch-up icon can each be turned off (both on by default), and the channel name gets the free space |
| My Sports | "Live and today" shows only today's games; "Upcoming" starts after them |
| Sports | All Events opens on the leading game, and Back opens the side menu. **Jump Between Cards** (off by default) moves the highlight in one step |

These are not part of version 1. Adding them here means checking them on a TV, updating these files and raising the version.

## Desktop: what matches and what differs

Checked against `desktop` at 03c384f70. Its Modern screens are in `composeApp/src/desktopMain/kotlin/com/nuvio/app/features/livetv/mui/`. PR #70 and #71 compared the running macOS app with captures of the TV app.

**Matches:** the 1280 canvas for Live TV, the display panel with its three tabs, the guide's top, group column, ruler and now line, the three Channels panels, My Sports, the game drawer, and the Sports toolbar and All Events sections.

**Different on purpose:**

- Pages grow to at most 1.1 (`MuiKit.kt:218`), which suits a desk.
- Mouse controls in the guide's top bar for day, now and paging, a groups button, scrollbars, right-click menus, and Desktop's own font.
- The guide opens without the side menu, and its group list stays open, so fewer hours fit.
- League Networks opens as a drawer; on TV it is a page.

**Since then:** PR #75 (15a5e6153, merged 2026-12-28) lets the arrow keys reach items inside scrolling lists: sport icons, day pills, games, groups and channels. It isn't in a release yet.

**Not there yet:** the full-screen player. [player.md](player.md) hasn't been ported; Desktop keeps its own controls.

Not checked: Windows and Linux, a live game in the running app, and the picture inside the preview window.

## Samsung and LG: what matches and what differs

Checked against `main` at 5411f51f. The port shipped in 1.8.0 (PR #7), with fixes in PR #8 and #10. Each ported screen was compared with the 1.2.0 app in a desktop browser, and most were tried on an LG OLED G2.

**Matches:** the scales above (`css/mui.css`), the background glow and tinted cards (`js/ui/mui/muiLook.js`), right-hand drawers, the play bar, the channel list over the video, Backups and More, and Sports.

**Different:**

- One playlist at a time in the guide, and one live picture at a time in Multiview on most TVs.
- Until the 24-hour clock switch is used, the clock follows the TV's own setting. Android starts on 12-hour.
- The player has no Record button and no audio delay, because these TVs don't offer either to apps.
- Two of the five game card designs (Gradient and Split).
- Search by what's on only knows listings the TV has already loaded.

The fork's `docs/iptv/android-1.2.0.md` has the full list.

On a 2019 Samsung (Tizen 5.0), Live TV and Sports games have been used in the window and full screen. Its screens haven't been compared with Android's.

Not checked on any TV: Game Autoplay, two channels at once in Multiview, and the player's Backups list.

## Status of the ordinary pages by app

How close each app is to home.md, details.md, browse.md, settings.md and video-player.md. Add your app's column when you compare it.

| Page | Roku (`codex/page-layouts` at 2d45650b, 2026-12-29, read from source; "seen" means on a Roku Ultra) |
|---|---|
| Side menu | **Close, seen:** same order, white focus, a line above Live TV, Settings at the bottom. The order saved with the profile isn't used. No Recordings, Downloads or Music. |
| Home | **Close, seen:** same structure. Smaller cards, content starts further left, three description lines instead of four, no Live TV row above. |
| Details | **Close, seen:** same button order and larger episode cards. A person opens a list instead of a page. |
| Search | **Close, seen:** wide field above the results. The Roku keyboard is used for typing. |
| Library | **Close:** grid with filters and sorting. Only seen empty. |
| Calendar | **Close, seen:** month and list views. |
| On Demand | **Has a page**, not seen: the test playlist had no movies or series. |
| Settings | **Close, seen:** sections in groups with a search. Many settings change on OK instead of opening a list. |
| Movie player | **Differs:** OK opens the controls instead of pausing. Back closes the pause screen first, which appears after 5 s, and "still watching" is off, as on Android TV. |