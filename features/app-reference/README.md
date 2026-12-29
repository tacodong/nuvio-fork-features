# Nuvio+IPTV app reference

Everything the app has, screen by screen: what each control says, what it does, when it appears, its choices and defaults. Use it to build or check another version of the app, such as Rust, Web or Roku, without reading the original code.

## Start here

1. **[`android-tv/`](android-tv/) is the reference.** It describes the app we want everywhere. Edit these pages to change what every app should do.
2. **[`desktop/`](desktop/) shows how one app follows it**: the same, different on purpose, or missing. Mouse, keyboard and window behaviour is here.
3. [`samsung-lg/`](samsung-lg/) does the same for the Samsung and LG TV app. Its [overview](samsung-lg/README.md) has the totals and the biggest gaps.
4. [`roku/`](roku/) does the same for the Roku app. Its [overview](roku/README.md) has the totals.
5. **Add a folder for your app** (`rust/`, `web/`) with the same file names, and note against each number what is done, different or left out.

| Area | Android TV | Desktop | Samsung and LG | Roku |
|---|---|---|---|---|
| First run, sign-in, profiles, menus, updates | [shell](android-tv/shell.md) | [shell](desktop/shell.md) | [shell](samsung-lg/shell.md) | [shell](roku/shell.md) |
| Home, Search, Library, Calendar, collections | [home](android-tv/home.md) | [home](desktop/home.md) | [home](samsung-lg/home.md) | [home](roku/home.md) |
| Movies, shows, streams, downloads | [details](android-tv/details.md) | [details](desktop/details.md) | [details](samsung-lg/details.md) | [details](roku/details.md) |
| Live TV and On Demand | [live-tv](android-tv/live-tv.md) | [live-tv](desktop/live-tv.md) | [live-tv](samsung-lg/live-tv.md) | [live-tv](roku/live-tv.md) |
| Recordings | [recordings](android-tv/recordings.md) | [recordings](desktop/recordings.md) | [recordings](samsung-lg/recordings.md) | [recordings](roku/recordings.md) |
| Player | [player](android-tv/player.md) | [player](desktop/player.md) | [player](samsung-lg/player.md) | [player](roku/player.md) |
| Sports | [sports](android-tv/sports.md) | [sports](desktop/sports.md) | [sports](samsung-lg/sports.md) | [sports](roku/sports.md) |
| NuTube, Music, VPN | [media](android-tv/media.md) | [media](desktop/media.md) | [media](samsung-lg/media.md) | [media](roku/media.md) |
| Every setting | [settings](android-tv/settings/) | [settings](desktop/settings/) | [settings](samsung-lg/settings/) | [settings](roku/settings/) |

**What it looks like** (sizes, colors, spacing) is in [Modern interface](../modern-interface/spec.md). Use both: that one to draw a screen, this one to know every control, choice, default and rule on it. If they disagree, check the Android TV code and correct the wrong page.

## Numbers

Every part has a permanent number, such as `HOME-02c` or `SET-APPEAR-02`. The same number means the same part in every folder. A number starting with `D-` is something only Desktop has. Never reuse or renumber them.

## What to trust

- **Android TV covers every page. Desktop has gaps:** Content and discovery, Integrations, Playback, Tracking and Sync settings are only partly compared, and say so at the top. On other pages, some small Android TV options are grouped under one Desktop row.
- Written from the code: Android TV `e048e94c7`, Desktop `81c33439d`, Samsung and LG `7314b70d`, Roku `2d45650b` (December 29, 2026). Later changes to the apps aren't included until someone updates the page.
- "Check on screen" marks what the code doesn't settle.
- Lines starting with **Screenshot** name the pictures for that screen. Linked names are in `desktop/images/`: 65 Desktop pictures, taken from the released 1.1.1-beta.3.desktop.5 on a Mac with made-up movies, channels and guide listings, signed out. Sports pictures show real public fixtures, and the album covers in the Music picture are blurred. Names without a link haven't been taken yet, so use the text for those. Agents working for the owner can also use the Android TV captures in the private repository `tacodong/nuvio-reference-private` (`android-tv/1.2.0/`). Never copy one into a public repository, issue or pull request.
- A page's **Still to check** list names the controls whose exact wording, focus or conditions weren't fully confirmed.
- [App polish](../app-polish/spec.md) lists problems we already found and fixed. It is a short extra checklist, not a description of the app.

How pages are written: [TEMPLATE.md](TEMPLATE.md).
