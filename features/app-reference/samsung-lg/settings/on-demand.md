# Movies & shows — On Demand — Samsung and LG

Source `7314b70d` (1.12.0). Samsung and LG have no On Demand feature: the playlist reader skips the provider's movies and series, and there is no settings page, menu page, search result or stream tab for them.

## On Demand

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-VOD-01, SET-VOD-03, SET-VOD-04, SET-VOD-05, SET-VOD-06, SET-VOD-07, SET-VOD-08 | Missing | There is nothing to import, sort, merge, filter, play or unhide, because movies and series are skipped when a playlist loads. | `js/livetv/data/m3uParser.js` (`VOD_PATH`) |
| SET-VOD-02 | Missing | No per-playlist Included / Not included switch. Live TV setup sync only carries the two saved values through unchanged for other devices. | `js/livetv/sync/liveTvSetupSync.js` (`importVod`, `vodSwitchSet`) |

### Default Sort Order picker

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-VOD-09, SET-VOD-10, SET-VOD-11, SET-VOD-12, SET-VOD-13, SET-VOD-14, SET-VOD-15, SET-VOD-16 | Missing | No Default Sort Order picker. | — |

### Show hidden categories?

There are no On Demand categories to hide or bring back.

## More On Demand / Streams List

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-VOD-17, SET-VOD-18, SET-VOD-19, SET-VOD-20 | Missing | No On Demand group cleanup, no provider tab or copy in the stream list, and so no auto-play choice for it. | — |
