# Movies & shows — On Demand

Open Settings → Live TV & extras → Movies & shows → On Demand. Click to open options or a choice; Escape closes the dialog, then the settings back button returns to the headings. Screenshot: `desktop-settings-on-demand.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-VOD-01 | On Demand Options | Choose where to search | Open dialog | No setting | First row | Opens browsing and search preferences. | this device only |
| SET-VOD-02 | Import movies & series · [playlist] | Browse this playlist's movies and series in On Demand | Off / On | `importVod`, `vodSwitchSet` on playlist | Every playlist; disabled when that playlist is off | Includes it in On Demand. | Live TV setup sync / Drive backup |
| SET-VOD-01 | Update On Demand now | Import the latest movies and series from your playlists; replaced by import status when present | Run update | No setting | Enabled when no update is loading and at least one enabled playlist imports VOD | Fetches fresh provider catalog data; a spinner appears while loading. | this device only |
| SET-VOD-03 | Default Sort Order | How groups are sorted unless you pick a sort for one | **Provider's order**, A–Z, Z–A, Newest release, Oldest release, Recently added, Highest rated, Shuffle | `vod_default_sort`, Live TV preferences | Always | Supplies the sort when the group has no override. | Live TV setup sync / Drive backup |
| SET-VOD-04 | Merge duplicates | Show each title once, even when the provider lists several copies | Off / **On** | `vod_merge_duplicates`, Live TV preferences | Always | Shows one item with multiple playable copies. | Live TV setup sync / Drive backup |
| SET-VOD-05 | Hide Non-English Titles | Leaves out movies and series made in another language (checked with TMDB, plus your provider’s own language groups and labels). Hidden titles are never loaded or looked up. | **Off** / On | `vod_hide_non_english`, Live TV preferences | Always | Filters other-language titles. | Live TV setup sync / Drive backup |
| SET-VOD-17 | Clean On Demand group names | Use the same cleanup words for movie and series groups. Your custom names stay as you set them. | **Off** / On | `clean_vod_group_names`, Live TV preferences | Always | Applies cleanup words to provider category names. | Live TV setup sync / Drive backup |
| SET-VOD-18 | On Demand in streams | Your provider's copy offered with your addon streams for movies and episodes | Off / **On** | `on_demand_in_streams`, Live TV preferences | Always | Includes provider results in the stream list. | Live TV setup sync / Drive backup |
| SET-VOD-19 | On Demand tab position | Where its tab goes in the stream list | First, After the first addon, **Last** | `on_demand_streams_position`, Live TV preferences | Always | Places the provider tab within stream results. | Live TV setup sync / Drive backup |
| SET-VOD-20 | Let auto-play pick On Demand | Only when its tab is first. Otherwise auto-play skips your provider's copy, except to carry on a show you are already watching from it | **Off** / On | `on_demand_auto_play`, `on_demand_streams_position`, Live TV preferences | Always | Turning it on also moves the provider to First; switching off does not undo the position. | Live TV setup sync / Drive backup |

### Default Sort Order

Click an option to save it and close. The current option is selected on opening; Escape closes without changing it.

| ID | Option | Order applied |
|---|---|---|
| SET-VOD-09 | **Provider's order** | Retains the provider's order. |
| SET-VOD-10 | A–Z | Normalized title ascending. |
| SET-VOD-11 | Z–A | Normalized title descending. |
| SET-VOD-12 | Newest release | Newest release year first; unknown years go last. |
| SET-VOD-13 | Oldest release | Oldest release year first; unknown years go last. |
| SET-VOD-14 | Recently added | Most recently added first. |
| SET-VOD-15 | Highest rated | Highest numeric rating first; unrated titles go last. |
| SET-VOD-16 | Shuffle | Applies a seeded mixed order. |

### On Demand Options

The scrolling dialog is limited to 640 dp height and ends with **Done**, which closes it. Switches save as changed. The main Settings entry does not pass a Manage groups action.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-VOD-02 | Tidy View | Browse your available titles by popularity, genre and director. | **Off** / On | `vod_tidy`, Live TV user preferences | On Demand Options | Uses the app's organized catalog view instead of raw groups. | Live TV setup sync / Drive backup |
| D-SET-VOD-06 | Trending | — | Off / **On** | `vod_tidy_hidden` → `part:trend`, Live TV user preferences | Tidy View on | Shows Trending in Tidy View. | Live TV setup sync / Drive backup |
| D-SET-VOD-07 | Popular | — | Off / **On** | `vod_tidy_hidden` → `part:popular`, Live TV user preferences | Tidy View on | Shows Popular in Tidy View. | Live TV setup sync / Drive backup |
| D-SET-VOD-08 | Top Rated | — | Off / **On** | `vod_tidy_hidden` → `part:top`, Live TV user preferences | Tidy View on | Shows Top Rated in Tidy View. | Live TV setup sync / Drive backup |
| D-SET-VOD-09 | Genres | — | Off / **On** | `vod_tidy_hidden` → `part:genres`, Live TV user preferences | Tidy View on | Shows genre folders. | Live TV setup sync / Drive backup |
| D-SET-VOD-10 | Directors | — | Off / **On** | `vod_tidy_hidden` → `part:directors`, Live TV user preferences | Tidy View on | Shows director folders. | Live TV setup sync / Drive backup |
| D-SET-VOD-11 | Show hidden folders | — | Restore | `vod_tidy_hidden`, Live TV user preferences | Tidy View on with individually hidden folders | Restores hidden individual folders without re-enabling hidden Tidy View sections. | Live TV setup sync / Drive backup |
| SET-VOD-06 | Play straight from my provider | Off: choose from available sources when you press Play. | Off / **On** | `on_demand_play_direct`, Live TV preferences | On Demand Options | Directly starts the provider copy when selected from On Demand. | Live TV setup sync / Drive backup |
| SET-VOD-07 | Artwork | Current source | **TMDB**, My addons, Provider | `phone_ondemand_artwork_source`, Live TV preferences | On Demand Options | Chooses how to find artwork for provider titles. | Drive backup |
| D-SET-VOD-03 | Live TV channels and guide | — | **Off** / On | `vod_search_live` | On Demand Options | Includes live channels and listings when searching from On Demand. | Live TV setup sync / Drive backup |
| D-SET-VOD-04 | Installed addons and media servers | — | **Off** / On | `vod_search_catalog` | On Demand Options | Includes catalog results from installed sources in that search. | Live TV setup sync / Drive backup |
| D-SET-VOD-05 | My provider movies and series | — | Off / **On** | `vod_search_ondemand` | On Demand Options | Includes provider catalog results in that search. | Live TV setup sync / Drive backup |

Code: `commonMain/.../livetv/ui/LiveTvSettingsPage.kt` → `ExtrasHeading.OnDemand`, `VodDefaultSort`, `VodTabPosition`; `OnDemandOptions.kt` → `OnDemandOptionsRow`, `OnDemandOptionsDialog`; `livetv/ondemand/OnDemandModels.kt`, `OnDemandRepository.kt`; `LiveTvPreferences.kt`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-VOD-08 | Show Hidden Categories | No single action to reveal all categories; Tidy View offers individual folder restoration. |

## Still to check

- SET-VOD-01, SET-VOD-02 — Verify disabled-source fallbacks and full failure and import-status labels.
- SET-VOD-07 — Number the artwork source choices and confirm their descriptions and export eligibility.
- D-SET-VOD-02, D-SET-VOD-06–11 — Finish hidden-folder restore and exact empty-state copy.
