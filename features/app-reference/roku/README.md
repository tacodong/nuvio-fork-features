# Roku app compared with Android TV

Source: Roku `2d45650b` (`codex/page-layouts`), compared with the [Android TV reference](../android-tv/). Pages describe the BrightScript and SceneGraph code. English labels come from `locale/en.json`; sizes are on a 1920 × 1080 px canvas.

Roku Ultra stills were reported for the Guide with groups, Channels, Options and Tools, the full-screen banner and button bar, Quick Channels, the channel browser with details and groups, Sports All Events and game drawer, Follow, and Account, Appearance and Playback settings. The loaded guide with programs was seen there too. The picture and sound of a playing video were not.

Use the directional pad and OK. Most screens do not use long press or key repeat; `*` opens options. Up from the first guide row goes to the top bar rather than wrapping. In full-screen Live TV, Up advances a channel by default. Many settings cycle on OK or open a Roku keyboard or drawer instead of an Android dialog.

## Added since these pages were written

Roku 0.1.1 ([changelog](https://github.com/tacodong-forks/NuvioPlusIPTV-Roku/blob/main/fork/CHANGELOG.md)) adds the parts below. The tables and totals don't count them yet, so check the code before treating one as missing.

- **Tracking**: its own page for Trakt, Simkl and MDBList, and personal lists
- **Library and title pages**: genre and year filters, a collection editor, actor pages, episode comments, saved shuffle
- **Live TV**: a playlist editor, hidden and custom groups, picking several favorites, flags, a clock
- **On Demand**: sorting and hiding, direct play, an adult lock
- **Profiles**: PIN, avatar and background, copying settings, menu order, a setup guide
- **NuTube and Music**: several accounts, Shorts, previews, DeArrow, daily mixes, a sleep timer, local playlists

Not possible or left out on Roku: recordings, downloads, VPN, pausing live TV, Multiview, audio effects and crossfade, a font picker, remote button changes.

A lesson for other forks on Roku: it empties `cachefs:/` while the app runs when a large guide needs the room. Keep a second copy of My List, progress and unsent changes in `tmp:/`.

## Totals

| Area | Same | Different | Missing | Not verified |
|---|---:|---:|---:|---:|
| [First run, sign-in, profiles, menus](shell.md) | 10 | 44 | 162 | 0 |
| [Home, Search, Library, Calendar, collections](home.md) | 6 | 102 | 188 | 0 |
| [Movies, shows, streams](details.md) | 1 | 107 | 95 | 0 |
| [Live TV and On Demand](live-tv.md) | 12 | 110 | 91 | 0 |
| [Recordings](recordings.md) | 0 | 0 | 192 | 0 |
| [Player](player.md) | 1 | 68 | 59 | 0 |
| [Sports](sports.md) | 5 | 99 | 199 | 0 |
| [NuTube, Music, VPN](media.md) | 0 | 116 | 202 | 0 |
| [Every setting](settings/) | 73 | 359 | 1,074 | 33 |
| **All** | **108** | **1,005** | **2,262** | **33** |

These count numbered parts, not features. "Different" is strict: another size, label or key is enough, even when the page looks and works much like Android TV's. Recordings, downloads, VPN and remote button changes don't exist on Roku and make up much of the Missing column.
