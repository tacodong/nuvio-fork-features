# How this reference is written

There are two sets of pages with the same file names.

- **`android-tv/`** is the reference: what the app has, how it looks and how it behaves. Edit these pages to change what we want. The other apps follow them.
- **`desktop/`** says how our Desktop app does each numbered part: the same, different on purpose, or missing.

Later apps (Rust, Web, Roku) can add their own folder in the same way.

Every part has a short permanent number, such as `HOME-12`. Numbers are never reused or renumbered, so an edit to one part can be pointed at from any app. Every statement comes from the code, with file and function. If the code doesn't settle something, write "Check on screen". If a rule was decided by a person rather than found in code, mark it **Decided** with the date.

## `android-tv/` page: one section per screen, panel and dialog, in the order a person meets them

### <ID> <Screen name>

**What it's for.** One or two sentences.
**Opens from.** Every way in, and where Back goes.
**Screenshot.** `tv-<area>-<screen>[-state].jpg` (a slot; pictures are added later)
**Layout.** Regions top to bottom and left to right, with real sizes, gaps and columns.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|

**States.** Loading, empty, error, offline, locked, signed out, one item, very many. Exact English text.
**Remote.** Focus order, each key, long press, Back.
**Rules.** Order, limits, timings, defaults, what is saved and what syncs.
**Settings that change it.** Name, saved key, default.
**Code.** Files and functions, and the logic worth copying.

## `desktop/` page: the same screens, in the same order

**Screenshot.** `desktop-<area>-<screen>[-state].jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|

Then **Desktop only**: screens and controls Android TV doesn't have, described in full as above, with IDs that start with `D-`.
