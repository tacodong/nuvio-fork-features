# Live TV memory

Version 1. Origin: Smart TV, branch `claude/calendar-home-live` (abe9df40 and the commit "Live TV: store each guide listing in one piece").

**A playlist or guide download is let go as soon as it has been read. What stays in memory is the channels and listings themselves.**

## The problem

JavaScript engines (V8, in Chrome, webOS and Tizen) don't copy a piece cut from a long text. The piece points into the original, so one title in use keeps the whole download in memory. This applies to `slice`, `substring`, `trim`, `split` and regular-expression matches of 13 characters or more.

A 30-character piece cut from a 40 MB text held 40.0 MB in Node. Copied first, it held 0.0 MB. The same test on Java 21 held 0 MB without any fix, because Java copies.

## Rules

1. Text kept from a download is copied before it is stored.
2. Text that repeats (show titles, descriptions, icon links, group names) is stored once per download. The table used to find repeats goes away with the download.
3. A playlist's channel text is copied out only when more than a quarter of the download was skipped (movies and series). When channels are most of the file, copying them costs more than it saves: 6.1 MB against 4.6 MB for 16,000 channels.
4. JavaScript only: end a shortened description with `...`, not `…`. One character outside Latin-1 makes V8 store the whole text at two bytes a character.
5. JavaScript only: create each listing with all its usual fields at once. Fields added later are stored in a separate piece of memory.

No setting: this is always on, and nothing on screen changes except the three dots.

## Measured

Made-up data, desktop Chrome and Node, after forcing a clean-up. Real playlists will differ: the saving depends mostly on how big the guide download is.

Whole app, 16,000 channels and a 156 MB guide (384,000 listings kept), visiting each page in turn:

| JavaScript memory | Smart TV 1.8.0 | With the fix |
|---|---|---|
| Home, before Live TV | 8 MB | 8 MB |
| Live TV, guide loaded | 203 and 207 MB | 40 MB |
| Sports | 207 and 211 MB | 44 MB |
| Home again | 208 and 212 MB | 44 MB |

1.8.0 was measured twice and the fix twice, one at a time. Measuring two builds at once gave wrong, higher numbers for 1.8.0.

Guide reader alone, 181 MB guide with 104,000 listings kept: 204 MB before, 21 MB after, with no real change in reading time (about 0.55 s).

### On a real TV, with Xtream logins: almost no difference

LG OLED65G2 (Chrome 132), three Xtream logins, 16,663 channels in the open one, after forcing a clean-up. One run each:

| JavaScript memory | 1.8.0 | With the fix |
|---|---|---|
| Live TV | 49 MB | 47 MB |
| Sports | 54 MB | 53 MB |
| Home again | 55 MB | 53 MB |

Xtream guides arrive as small per-channel replies, not one big file, so there was little to let go. The fix matters for M3U playlists with a separate guide (XMLTV) link. **That case has not been measured on a TV.**

## Pictures

A picture takes width × height × 4 bytes once shown, whatever its file size, and a browser decodes all of it even for a thumbnail. Ask the picture site for a size close to the one on screen.

`images.metahub.space/background/medium/` is 1920×1080 (8 MB each); `background/small/` is 480×270 (0.5 MB). Using the small one for cards took the Smart TV Calendar's Month view from 104 MB of pictures to 30 MB. This was in new code and never released. Android and Desktop shrink pictures through their image loaders; that was not checked here.

## Which apps need it

| App | Needs the fix? | Why |
|---|---|---|
| Smart TV | Yes, done | JavaScript |
| Android TV (fork and homelessbrian) | No | Kotlin on Android copies cut text. `XmltvParser.kt` already stores repeated titles, categories, episode numbers and icon links once (`intern()`). |
| Desktop | No | Kotlin on Java copies cut text, and `XmltvParser.kt` already stores repeated guide text once (`strings.reuse`). |
| NuvioMedia/NuvioTVSmart | No Live TV today | At 1.8.1 it has no playlist or guide reader, so there is nothing to fix there. The rules apply to any large text it starts reading. |

## Sending it upstream

- **homelessbrian:** nothing to send for Android TV. The fix goes along with the Samsung and LG app when that is offered.
- **NuvioMedia/NuvioTVSmart:** nothing to send while it has no Live TV.
- **Desktop:** nothing to send.

## Checking a fork

Read a made-up guide of at least 40 MB, keep the result, let the download go, force a clean-up and compare memory. It should hold a small part of the download's size. Smart TV does this in `js/livetv/data/compactText.test.mjs`; the old code fails it by holding 38 MB of a 40 MB guide.

There are no shared fixtures: this is about memory, and the parsed result is the same apart from the three dots.
