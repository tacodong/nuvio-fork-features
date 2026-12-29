# App polish checklist

**For everything the app has, see the [app reference](../app-reference/README.md).** This page is only a short list of problems to check for.

What a full look through every Desktop page turned up in December 2026, written so another app can check for the same problems without repeating the search. It is meant first for **NuvioWeb** and the **Rust desktop app** (`NuvioDesktop-rs`).

**How to use it.** Go through the items in order. Each has a *check* that takes a minute or two in the running app, the *rule* to follow and what went wrong on Desktop. Record the result in [Status by app](#status-by-app).

**Android TV is the reference** for which pages, buttons and rules exist. Desktop is the reference for mouse, keyboard and window behaviour, because Android TV has none. For the look of Live TV, the player and Sports, see [modern-interface](../modern-interface/spec.md).

**Apps used with a remote** (Roku and other TV apps): use P1, P2, P4, P5, F1, L1, L3, L5, L6 and all V items. Skip P3, L2, L4 and all K items, which are about a mouse, a keyboard or a window. For L5 and L6, pick keys the remote really has. In V3, say "TV" and "press" or "select".

Desktop file names are in `tacodong/NuvioPlusIPTV-Desktop`, branch `desktop`, under `composeApp/src/commonMain/kotlin/com/nuvio/app/` unless another path is given.

## Pages and menu

### P1. Every Android TV page is in the menu

- **Check:** with a playlist that has movies, one recording and one download, the menu shows all twelve pages.
- **Rule:** Home is first and Settings last. Between them, in this default order: Search, Library, Calendar, Live TV, Sports, On Demand, Recordings, Downloads, NuTube, Music. A synced order (`sideMenuOrder`) wins. A page missing from it goes after the page that usually comes before it. NuTube's saved name is `videos`.

| Page | Shown when |
|---|---|
| Calendar | It has something to show or `calendarInMenu` is on, and it isn't hidden |
| On Demand | A playlist's movies or series are imported and `onDemandInSidebar` is on |
| Recordings | There is a recording, schedule or series rule, `recordingsInSidebar` is on, and it isn't hidden |
| Downloads | There is a download, and it isn't hidden |

- **On Desktop:** Calendar, On Demand, Recordings and Downloads could only be reached through other pages, so they looked missing. `DesktopMenu.kt`.

### P2. The menu stays on every page

- **Check:** open each page from the menu. The menu is still there and marks that page.
- **On Desktop:** it disappeared on pages opened as separate screens instead of tabs.

### P3. The menu doesn't cover the page

- **Check:** at the smallest window size (try 900 × 560), choose a page and leave the pointer where it is. The page's left edge and first buttons are visible.
- **Rule:** the page keeps a fixed inset as wide as the closed menu. Hovering opens the menu over the page and never moves it. Choosing a page closes the menu until the pointer leaves and returns, or the keyboard or controller moves into it. Opening the profile list keeps it open.
- **On Desktop:** the open menu stayed over Settings' own list, and two pages slid sideways with it. `MainTabsDestination.kt`.

### P4. Icons match Android TV

- **Rule:** On Demand is a video library, NuTube is a film frame, Music is a music library. Use one icon table for the menu and for Live TV's tools menu.
- **On Desktop:** all three had the same icon in the tools menu.

### P5. Page names fit

- **Check:** small window, all pages on, longest language. No name is cut.
- **Rule:** size the bar from the measured text plus its padding, not from a guess per letter.

## First run

### F1. "Continue without account" works on a clean install

- **Check:** delete all app data, start the app and choose it. The app opens with "Profile 1", and still does after a restart.
- **Rule:** when there are no profiles, create profile 1 locally, with or without an account. Never replace existing profiles.
- **On Desktop:** only accounts got the first profile, so everyone else was stuck on an empty profile picker. Existing installs never show this. Test it with no data. `features/profiles/ProfileRepository.kt`.

## Live TV player

### L1. The control bar appears on a live channel

- **Check:** play a live channel with optional features such as subtitle sync and VPN both on and off. Channel list, guide, record, sleep timer and go live are there each time.
- **On Desktop:** the bar looked for one exact player type. Another feature wrapped the player, so the bar was never shown and nothing failed. Ask the player what it can do instead of checking its type.

### L2. Double-clicking a channel opens it once

- **Check:** double-click a channel, then press Escape once. The player closes.
- **Rule:** ignore a second open of the same channel within 1 second while the player is on top.

### L3. Mute and the title follow the channel

- **Check:** mute, then change channel with the arrow keys. It stays muted, and the title changes with the channel.
- **Rule:** mute belongs to the player session, not the stream. Unmuting returns to the earlier volume.

### L4. Up and Down still change channel after clicking the bar

- **Check:** click any bar button, then press Down.
- **On Desktop:** the clicked button kept the focus and swallowed the key.

### L5. Previous channel

- **Rule:** switches between the last two different channels. It isn't offered until there is one. Desktop uses Backspace and an entry in More controls.

### L6. Typing a channel number

- **Rule:** up to 5 digits, shown on screen with the matching channel's name. It tunes 1.3 seconds after the last digit. Enter tunes at once and Escape cancels. Look for the shown number in the current group first, then in all visible channels. An unknown number says "No channel N" and leaves the channel playing.
- Off while typing in a text field, while a panel is open, and for movies and episodes.
- Locked channels take the same path as Up and Down, so the PIN is always asked for. `features/livetv/player/LiveChannelNumber.kt`.

## Mouse, keyboard and windows

### K1. Settings and search shortcuts

- **Rule:** Cmd+, (Ctrl+, on Windows and Linux) opens Settings. Cmd+F or Ctrl+F opens Search with the text field ready. Neither works over the player. On a Mac, Settings is also in the app menu.
- **Web:** the browser owns both combinations. Decide on purpose: Ctrl+F inside an installed web app is reasonable to take; Cmd+, usually belongs to the browser.

### K2. Pop-ups fit a small window

- **Check:** at 900 × 560, open a program in the guide. Every button can be reached.
- **Rule:** buttons wrap, the text scrolls and the bottom row stays in view.

### K3. Hover cards go away

- **Check:** hover a poster on Home until its card opens, then change page, open a title or scroll. The card closes each time.
- **On Desktop:** Home stays alive behind other pages, so the card did too.

## Look and wording

### V1. No black text or icons on dark pages

- **Check:** Live TV results in Search, icons on Downloads and any small icon button.
- **Rule:** set the default text and icon color once at the top of the app. Fixing single buttons lets the next one through.
- **On Desktop:** Compose's default is black outside a `Surface`. `core/ui/Theme.kt`. On the web, look for SVG icons without `currentColor`.

### V2. Missing posters show the title

- **Check:** a saved title whose image address is empty, and one whose address no longer works.
- **Rule:** try the fallback image, then show the title on a plain card. Treat an empty address and a failed load like a missing one.

### V3. Wording fits the device

- **Rule:** "this computer", not "this phone"; "click", not "tap". Write "right-click" only where it works.
- **Find them:** search the English texts for `phone`, `tap`, `swipe`, `long-press` and `hold`. Desktop had about 60.

### V4. Settings that do nothing are hidden

- **Rule:** hide a setting, on its page and in settings search, when nothing on that platform reads it. Follow the value in the code first; the name isn't proof.

## Checking an app

- **Look at the running app.** Most of these passed every test, because the code was there and only the screen was wrong.
- **Use three window sizes:** smallest, medium and full.
- **Use a clean install once.** An account that has been signed in for months hides F1.
- **Use sample channels** to test playback, recording and channel changes without changing someone's real history.
- **Test with optional features on and off** (L1).
- **"It's missing" is often "it's hidden".** Search the code before building a page again.

## Status by app

Read from each app's source on 2026-12-29, not seen on screen. Update a row when an item is fixed or checked on screen.

- **Rust:** `NuvioDesktop-rs`, the unreleased full port (`prototype/full-port` at `116766d`). The public `main` has no Live TV yet. Paths are under `apps/desktop-gpui/src/`.
- **Web:** `NuvioWeb`, `web` at `8e3f8b2b`, and for Live TV the branch `codex/preact-livetv-module` at `839f566f`, where Live TV is off by default. The L rows are from `3b408323` and K2, K3, V2 and V3 from `c516d7a2`, run in a browser with sample data. Paths are under `js/` unless another folder is given.
- **Roku:** `NuvioPlusIPTV-Roku`, `main` at `e2d57a57`; P1 and P4 read again at `2d45650b`. Paths are under `components/`. It has no mouse, keyboard or window, so P3, L2, L4 and K1–K3 don't apply.

| Item | Rust | Web | Roku |
|---|---|---|---|
| P1 pages | **Missing:** Calendar, On Demand, Recordings, Downloads and the synced order. `desktop/topbar.rs` | **Missing:** has four main pages; the Live TV branch adds Live TV and Sports. `ui/components/desktopNavigation.js` | **Missing:** Recordings, Downloads and the synced order. `views/NavRail.brs` |
| P2 menu stays | **Fix:** Calendar and separate library pages hide it. `desktop/view.rs` | OK | OK for the main pages |
| P3 menu covers page | **Fix:** choosing a page doesn't close it. `desktop/shell.rs` | **Look:** does the sidebar fold after a click? `css/desktop.css` | Doesn't apply |
| P4 icons | **Fix:** no shared icon table; On Demand has a movie icon. `desktop/topbar.rs`, `desktop/live_tv/top.rs` | Not yet: none of the three pages is in the menu | **Look:** On Demand has a play icon. There is no Music. `views/NavRail.brs` |
| P5 names fit | **Fix:** labels are cut at a fixed width. `desktop/topbar.rs`, `desktop/shell.rs` | **Look:** try the longest language | **Fix:** the name box has a fixed width. `views/NavRail.brs` |
| F1 no account | **Fix:** same empty picker as Desktop had. `desktop.rs:login`, `crates/nuvio-sync/src/profiles.rs` | OK | **Fix:** the first profile is called Main, not Profile 1. `Store.brs` |
| L1 control bar | **Fix:** channel guide and sleep timer only in full screen. `hud.rs` | Fixed: live channels have their own player and bar. No record button; the web server can't record. `modules/livetv/live.js` |
| L2 double-click | **Fix:** each click starts a lookup. `desktop/live_tv.rs` | OK, checked in a browser: a double-click opens one stream and Escape closes it. `modules/livetv/view.js` |
| L3 mute and title | **Fix:** changing channel loses mute; the title is fine. `shortcuts.rs`, `main.rs` | Fixed. `modules/livetv/livePlayback.js` |
| L4 Up and Down | **Fix:** only work in full screen at the live point. `desktop/live_tv/watched.rs` | Fixed. `modules/livetv/liveKeys.js` |
| L5 previous channel | **Fix:** has it, but not on Backspace. `desktop/live_tv/watched.rs` | Fixed: Backspace and More. `modules/livetv/live.js` |
| L6 channel number | **Fix:** uses 6 digits and 1.5 seconds, and shows no name. `desktop/live_tv/watched.rs` | Fixed. `modules/livetv/liveKeys.js` |
| K1 shortcuts | **Missing:** Settings has none; Search is on Cmd/Ctrl+K. `desktop/spatial/input.rs` | Leaves them to the browser. Decide whether the installed app should differ | Doesn't apply |
| K2 pop-ups | **Fix:** buttons wrap, but scroll away with the text. `desktop/live_tv/top.rs` | Fixed: the text scrolls and the buttons wrap below it. `modules/livetv/modern.js` | Doesn't apply |
| K3 hover cards | **Look:** does scrolling Home close the card? `desktop/poster_preview.rs` | Fixed: closes on a scroll, a key, a click elsewhere or Back. `ui/components/desktopMediaHoverPreview.js` | Doesn't apply |
| V1 default color | OK | OK | **Look:** Live TV search results. `views/LiveSearchUi.brs` |
| V2 posters | **Fix:** a failed address shows nothing. `desktop/poster_card.rs` | Fixed on Library, Home, Search and See all; Library was checked in a browser. `ui/components/posterArt.js` | **Look:** has a fallback; failed images weren't seen on screen. `views/PosterItem.brs` |
| V3 wording | **Fix:** "Tap to retry" remains. `assets/i18n/en.json`, and texts inside the Rust files | Fixed in English. Phone-only steps, such as adding the app to an iPhone, still say "tap". `res/values/strings.xml` | OK in English |
| V4 dead settings | **Fix:** search on a Mac lists controller settings the page hides. `desktop/settings/search.rs` | **Look:** the visible settings weren't all traced | **Look:** the settings weren't all traced |

**Desktop:** all items are fixed in code. P1, P2, P5 and L1–L4 were also checked on screen on a Mac. The rest is being checked on screen before release `desktop.5`; if that changes a rule, it is corrected here. The code is in PR #95 (merged) and PR #97.
