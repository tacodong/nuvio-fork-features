# Roku app compared with Android TV

Source: Roku `2d45650b` (`codex/page-layouts`), compared with the [Android TV reference](../android-tv/). Pages describe the BrightScript and SceneGraph code. English labels come from `locale/en.json`; sizes are on a 1920 × 1080 px canvas.

Roku Ultra stills were reported for the Guide with groups, Channels, Options and Tools, the full-screen banner and button bar, Quick Channels, the channel browser with details and groups, Sports All Events and game drawer, Follow, and Account, Appearance and Playback settings. The loaded guide with programs was seen there too. The picture and sound of a playing video were not.

Use the directional pad and OK. Most screens do not use long press or key repeat; `*` opens options. Up from the first guide row goes to the top bar rather than wrapping. In full-screen Live TV, Up advances a channel by default. Many settings cycle on OK or open a Roku keyboard or drawer instead of an Android dialog.

## Totals

| Area | Same | Different | Missing | Not verified |
|---|---:|---:|---:|---:|
| [First run, sign-in, profiles, menus](shell.md) | 10 | 43 | 163 | 0 |
| [Home, Search, Library, Calendar, collections](home.md) | 6 | 102 | 188 | 0 |
| [Movies, shows, streams](details.md) | 1 | 107 | 95 | 0 |
| [Live TV and On Demand](live-tv.md) | 12 | 110 | 91 | 0 |
| [Recordings](recordings.md) | 0 | 0 | 192 | 0 |
| [Player](player.md) | 1 | 68 | 59 | 0 |
| [Sports](sports.md) | 5 | 99 | 199 | 0 |
| [NuTube, Music, VPN](media.md) | 0 | 18 | 300 | 0 |
| [Every setting](settings/) | 73 | 352 | 1,081 | 33 |
| **All** | **108** | **899** | **2,368** | **33** |

These count numbered parts, not features. "Different" is strict: another size, label or key is enough, even when the page looks and works much like Android TV's. Recordings, downloads, Music, VPN and remote button changes don't exist on Roku and make up much of the Missing column.
