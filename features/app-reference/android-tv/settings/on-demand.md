# Movies & shows — On Demand

Open Settings → Live TV & extras → Movies & shows → On Demand to import and browse your IPTV provider’s movies and series. Back closes the picker in use, then returns to the Settings headings. Sources, Seek Thumbnails and Watch Stats are separate destinations, not provider-catalog options. The On Demand feature’s menu visibility is also controlled from Menu & Features.

## On Demand

Screenshot: `tv-settings-on-demand.jpg`. The opening note reads “Movies and series from Xtream logins with movies & series switched on below.” During import the page uses the job’s status message, or “Importing movies and series…” if there is none. The empty summary is “Nothing imported yet”; the loaded summary is “Movies & series imported”, with “ · switched off” when the feature is off or “ · in the side menu” when enabled and on the menu. Up/Down moves between rows, OK invokes each action or toggle, and Back dismisses pickers without changing the highlighted value.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-VOD-01 | Update Movies & Series Now | Job message; otherwise “Imported. Updates once a day by itself.” or “Nothing imported yet” | Run now | No setting | Providers | Requests an import now rather than waiting for the daily refresh. | this device only |
| SET-VOD-02 | Movies & Series from [playlist] | Included; Not included. Switch on to import this provider's movies and series. | Off (existing untouched logins); On (newly added with movies & series selected) | `importVod`, `vodSwitchSet` on playlist in Live TV database | One per playlist with provider VOD | Includes this provider's catalog in the next import or removes it from browsing. | Live TV setup sync / Drive backup |
| SET-VOD-03 | Default Sort Order | How each group is sorted, unless you pick a sort for it in See all or Manage VOD Groups | **Provider's Order**, A–Z, Z–A, Newest Release, Oldest Release, Recently Added, Highest Rated, Shuffle | `vod_default_sort`, Live TV preferences | Browsing | Supplies the sort only where a group has no explicit choice. | Live TV setup sync / Drive backup |
| SET-VOD-04 | Merge Duplicates | Shows each movie or series once, even when your provider lists several copies (other qualities, categories or providers). Play lets you pick the version. | Off / **On** | `vod_merge_duplicates`, Live TV preferences | Browsing | Groups copies of a title into one entry without dropping the playable versions. | Live TV setup sync / Drive backup |
| SET-VOD-05 | Hide Non-English Titles | Leaves out movies and series made in another language (checked with TMDB, plus your provider's own language groups and labels). Hidden titles are never loaded or looked up. | **Off** / On | `vod_hide_non_english`, Live TV preferences | Browsing | Excludes other-language titles before populating catalog results. | Live TV setup sync / Drive backup |
| SET-VOD-06 | Play Straight from My Provider | Play on a title opened from On Demand starts your provider's copy right away. Off: Play shows every source, with your provider's as On Demand. Hold Play to see every source either way. | **Off** / On | `on_demand_play_direct`, Live TV preferences | Browsing | Short-press Play on a provider-origin detail page can skip the full stream chooser. | Live TV setup sync / Drive backup |
| SET-VOD-07 | Use Posters from My Addons | Your addons' posters where they have the title. Off: the provider's images only. | Off / **On** | `on_demand_addon_posters`, Live TV preferences | Browsing | Prefers a matching add-on poster over the provider image. | Live TV setup sync / Drive backup |
| SET-VOD-08 | Show Hidden Categories | Brings back every On Demand category you hid | Confirm with Show | VOD hidden categories, Live TV user preferences | Browsing; displays the hidden-category count | Clears the hidden categories, exposing them again. | Live TV setup sync / Drive backup |

Code: `ui/screens/settings/LiveTvSettingsContent.kt` → `LiveTvSettingsContent` (`on_demand`); `livetv/data/LiveTvPreferences.kt`; `livetv/ondemand/OnDemandRepository.kt`; `livetv/sync/SyncParts.kt`.

### Default Sort Order picker

The dialog title is “Default Sort Order”. The selected row gets the check and initial focus (requested after 80 ms). OK saves and closes; Back dismisses. Width 480 dp; scrolling list max height 420 dp. There is no extra default/reset entry here.

| ID | Option | Text below option |
|---|---|---|
| SET-VOD-09 | Provider's Order | The order your provider sends |
| SET-VOD-10 | A–Z | Numbers and symbols first, then A to Z |
| SET-VOD-11 | Z–A | Z to A, then numbers and symbols |
| SET-VOD-12 | Newest Release | By release year, newest first |
| SET-VOD-13 | Oldest Release | By release year, oldest first |
| SET-VOD-14 | Recently Added | What your provider added most recently |
| SET-VOD-15 | Highest Rated | By your provider's rating, best first |
| SET-VOD-16 | Shuffle | A new random order each time you pick it |

Code: `livetv/ondemand/VodSortPicker.kt` → `VodSortPicker`, `vodSortLabelResource`, `vodSortHintResource`.

### Show hidden categories?

“Every On Demand category you hid comes back.” **Cancel** and Back leave the list unchanged. **Show** restores all categories and closes the confirmation. Code: `LiveTvSettingsContent.kt` → `LiveTvSettingsContent`, `ConfirmDeleteDialog`.

## More On Demand / Streams List

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-VOD-17 | Clean On Demand group names | Use the same cleanup words for movie and series groups. Your custom names stay as you set them. | **Off** / On | `clean_vod_group_names`, Live TV preferences | On Demand page | Applies channel-name cleanup words to provider group labels, without changing manually assigned names. | Live TV setup sync / Drive backup |
| SET-VOD-18 | On Demand in Streams | Your provider's copy offered with your addon streams for movies and episodes | Off / **On** | `on_demand_in_streams`, Live TV preferences | Streams List | Adds the provider's matching stream to the film or episode's source list. | Live TV setup sync / Drive backup |
| SET-VOD-19 | On Demand Tab Position | Where its tab goes in the stream list, left to right after All | First, After the first addon, **Last** | `on_demand_streams_position`, Live TV preferences | Streams List | Places the provider tab immediately after All, after the first add-on, or after all add-ons. | Live TV setup sync / Drive backup |
| SET-VOD-20 | Let Auto-Play Pick On Demand | Only when its tab is first (and auto-play is set to use all sources) | **Off** / On | `on_demand_auto_play`, Live TV preferences | Streams List; switch still shown at other tab positions | Allows the player's automatic source choice to pick the provider only under the stated conditions. | Live TV setup sync / Drive backup |

“On Demand tab position” opens with the current value selected. From top to bottom **First**, **After the first addon**, **Last** each saves its named position on OK. Back cancels. Code: `LiveTvSettingsContent.kt` → `LiveTvSettingsContent` (`on_demand_more`), `streamsPositionLabel`; `OnDemandRepository.kt` (preference collector that sets `OnDemandStreams.autoPlayAllowed` and `tabPosition`); `SyncParts.kt`.

## Still to check

- SET-VOD-01, SET-VOD-02 — Verify exact progress, failure and empty copy, and the per-source import fallback.
- SET-VOD-07, SET-VOD-08 — Verify artwork and hidden-category transfer, and the restore confirmation or immediate action.
- SET-VOD-18–20 — Verify the visible choice/focus behavior for every tab-position state and the already-watching exception.
