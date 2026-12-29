# Channels & playlists

Open Settings → Live TV & extras → Channels & playlists. Click Playlists & Guides, Channels or Groups. Clicking a source opens its actions, not its edit form; Escape closes dialogs and the settings back button returns to headings. Screenshot: [`desktop-settings-playlists-guides.jpg`](../images/desktop-settings-playlists-guides.jpg).

![Desktop: settings playlists guides](../images/desktop-settings-playlists-guides.jpg)

## Playlists & Guides

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SOURCE-02 | [Playlist] | Channel and account status, including if hidden here | Open actions | `playlists`, `playlist_accounts` | One row per source | Manages the selected source and its per-profile visibility. | Live TV setup sync / Drive backup |
| SET-SOURCE-03 | Add M3U playlist | — | Open form | `playlists` | Playlists | Adds a URL source. | Live TV setup sync / Drive backup |
| SET-SOURCE-04 | Add Xtream Codes login | — | Open form | `playlists` | Playlists | Adds an authenticated Xtream source. | Live TV setup sync / Drive backup |
| SET-SOURCE-05 | Add Stalker / Ministra portal | — | Open form | `playlists` | Playlists | Adds a portal source. | Live TV setup sync / Drive backup |
| SET-SOURCE-06 | Add from add-on | — | Choose add-on | `playlists` | Playlists | Adds a live source from an installed add-on. | Live TV setup sync / Drive backup |
| SET-SOURCE-07 | [Guide] | Guide status and listings | Open actions | `epg_sources` | One per guide | Manages that guide. | Live TV setup sync / Drive backup |
| SET-SOURCE-08 | Add EPG source | — | Open form | `epg_sources` | Guides | Adds a listings source from a link or supported local file. | Live TV setup sync / Drive backup |
| SET-SOURCE-09 | Update everything now | — | Run now | No setting | General | Refreshes provider channel and guide lists. | this device only |
| SET-SOURCE-10 | Check playlists for updates every | — | 3, 6, 12 hours; **1 day**, 2 days, 3 days, 7 days | `playlist_refresh_hours` | General | Sets update interval. | Live TV setup sync / Drive backup |
| SET-SOURCE-11 | Check guides for updates every | — | 3, 6, **12 hours**; 1 day, 2 days, 3 days, 7 days | `epg_refresh_hours` | General | Sets guide refresh interval. | Live TV setup sync / Drive backup |
| SET-SOURCE-12 | Show update banners | — | Off / **On** | `show_import_progress` | General | Controls visibility of import activity. | Drive backup |

Desktop has no Add from Your Phone row here. Clicking an existing source opens a menu titled with its name and status. These options are in Desktop screen order; this differs from Android TV.

### Playlist actions

| ID | Option | Action | Shown when |
|---|---|---|---|
| SET-SOURCE-16 | Use live channels only in Sports Hub | Hides the channels from Live TV while keeping Sports matches; asks for the PIN if logins are locked. | Live channels included and not Sports-only |
| D-SET-SOURCE-01 | Show channels in Live TV again | Reverses Sports-only with the same gate. | Live channels are Sports-only |
| SET-SOURCE-13 | Edit | Opens the source form after the login gate. | M3U, Xtream or Stalker; absent for add-on sources |
| SET-SOURCE-14 | Channel lineup · Xtream / Channel lineup · M3U | Edits the optional lineup URL after the login gate. | Xtream; the label shows the current lineup source |
| SET-SOURCE-15 | Update now | Refreshes this playlist. For an enabled Xtream or Stalker with VOD on and Live off, also refreshes On Demand. | Always |
| SET-SOURCE-21 | Logos: prefer guide / Logos: prefer playlist | Switches priority to the other logo source, then closes. | Live channels included; label shows the current priority |
| SET-SOURCE-22 | Stream format: [format] | Opens a chooser for this source only. | Xtream only |
| SET-SOURCE-23 | Catch-up time zone: [zone] | Selects automatic or a named zone; each named option shows the current local clock in that zone. | M3U or Xtream |
| SET-SOURCE-24 | Catch-up format: [format] | Cycles Automatic → Always HLS → Always TS → Automatic and clears learned format for this source. | M3U or Xtream |
| SET-SOURCE-20 | Guide matching: On / Guide matching: Off | Switches whether listings match by channel name, then closes. | Add-on only |
| SET-SOURCE-26 | Guide time shift: [offset] | Selects an offset for the playlist's built-in guide. | Live channels included |
| SET-SOURCE-27 | Catch-up time shift: [offset] | Selects an offset for provider replay requests. | Live channels included, M3U or Xtream |
| SET-SOURCE-25 | Guides: [count] | Choose guides this playlist can use. | Live channels included and at least one guide can be assigned |
| SET-SOURCE-29 | Move [name] up | Moves up one position and closes. | Not first |
| SET-SOURCE-30 | Move [name] down | Moves down one position and closes. | Not last |
| D-SET-SOURCE-02 | Show on this profile | Restores this source on the only profile. | Only one profile and the source is hidden here |
| SET-SOURCE-28 | Show on Profiles: All / Show on Profiles: [count] of [total] | Opens the per-profile visibility switches. Off hides channels, On Demand and Sports for the selected profile without deleting the source. | At least two profiles |
| SET-SOURCE-17 | Disable | Turns off the source without deleting it, then closes. | Source enabled |
| SET-SOURCE-18 | Enable | Turns on the source, then closes. | Source disabled |
| SET-SOURCE-19 | Delete | Opens **Delete "[name]"?** | Always |

Delete says “Its channels and listings are removed from Live TV. You can add it again later.” **Cancel** leaves the source; **Delete** removes it. The **Channel lineup** form says “Use the M3U channel names, groups, and order while playing through this Xtream login. Unmatched entries are skipped. Leave blank to use the Xtream lineup. Add the XMLTV link separately under Guides.” It has **M3U playlist URL (optional)**; invalid input says “Enter a valid HTTP or HTTPS playlist URL.” Empty input selects Xtream. Code: `LiveTvSettingsPage.kt` → `PlaylistActions`, `DeletePlaylist`, `XtreamLineup`, `PlaylistGuidesDialog`, `PlaylistProfilesDialog`; `LiveTvRepository.kt`; `LiveTvPreferences.kt`.

### Guide actions and form

| ID | Option | Action | Shown when |
|---|---|---|---|
| SET-SOURCE-57 | Edit | Open guide form after the login gate. | Always |
| SET-SOURCE-58 | Update now | Refresh this guide and close. | Always |
| SET-SOURCE-59 | Time shift: [offset] | Choose the offset for the guide's listings. | Always |
| SET-SOURCE-60 | Disable | Stop using the guide and close. | Enabled |
| SET-SOURCE-61 | Enable | Start using the guide and close. | Disabled |
| SET-SOURCE-62 | Delete | Open the same Delete confirmation used for a playlist. | Always |

**Add EPG source** and **Edit** have **Name**; for a link, **XMLTV URL** then **User agent (optional)**. On Add, **Or choose a guide file (.xml or .xml.gz)** opens the local picker. A saved local file hides the two link fields and shows **Choose a newer guide file** instead. Selecting a readable file says “Guide file ready: save to use it”; failure says “That file isn’t a TV guide (XMLTV), or couldn’t be read in full”. Cancel doesn't change the saved guide; Save requires a nonblank URL or selected file. A guide file chosen on another device shows “This guide uses a file picked on another device. Edit it here and choose the file on this computer too.” Code: `LiveTvSettingsPage.kt` → `EpgActions`, `DeleteEpg`, `EpgForm`; `LiveTvRepository.kt`; `desktopMain/desktop-string-overrides.txt`.

### Add or edit playlist

Add titles are **Add M3U playlist**, **Add Xtream login**, and **Add Stalker portal**; existing sources use **Edit**. Desktop uses text placeholders rather than the TV form's labels above each field. New text fields start empty unless specified. **Cancel** closes the draft; **Save** saves valid values and closes.

| ID | Field or switch | Shown and ordered | Default, validation or effect |
|---|---|---|---|
| SET-SOURCE-63 | Name | First, all three forms | Empty on add. Uses the source's current name when editing, or its default when saved blank. |
| SET-SOURCE-64 | Playlist URL | M3U after Name | Required for Save. |
| SET-SOURCE-65 | Server (http://host:port) | Xtream after Name | Provider server address. |
| SET-SOURCE-73 | Backup servers (optional, comma-separated) | Xtream after Server; Desktop supports this field | Invalid list shows “Enter up to five HTTP or HTTPS server addresses without logins or query parameters.” and disables Save. |
| SET-SOURCE-66 | Username | Xtream after backup servers | Provider login. |
| SET-SOURCE-67 | Password | Xtream after Username | Masked if the parental login lock protects logins. |
| SET-SOURCE-68 | Portal URL | Stalker after Name | Save requires HTTP or HTTPS with a host and no embedded username/password. |
| SET-SOURCE-69 | Registered MAC address | Stalker after Portal URL | Save requires six hexadecimal byte pairs; trims, changes hyphens to colons and uppercases. |
| SET-SOURCE-72 | User agent (optional) | M3U after URL; Xtream after Password | Optional provider request header. |
| SET-SOURCE-70 | Guide link (optional) | Add only, after main fields | Associates an explicit EPG link. |
| SET-SOURCE-87 | Load guide linked in playlist | M3U/Xtream after text fields | **On** on add; shows the saved guide setting on edit. |
| SET-SOURCE-86 | Load built-in guide | Stalker after the main fields | **On** on add. |
| SET-SOURCE-84 | Include TV channels | Xtream/Stalker after guide switch | **On** on add; controls importing live channels. |
| SET-SOURCE-88 | Include movies & series (On Demand) | All three after other import controls | **On** on add; independent of Include TV channels. |
| SET-SOURCE-74 | Provider device options | Stalker after import options | **Collapsed**. “Only enter identity details supplied by your provider.” Click to expand or close. |
| SET-SOURCE-75 | Username | Stalker expanded under “Provider login (optional)” | Optional provider login. |
| SET-SOURCE-76 | Password | Stalker expanded after Username | Optional and masked. |
| SET-SOURCE-78 | Serial number (optional) | Stalker expanded after Password | Provider identity serial. |
| SET-SOURCE-79 | Device ID (optional) | Stalker expanded after serial | Masked provider identity. |
| SET-SOURCE-80 | Device ID 2 (optional) | Stalker expanded after Device ID | Masked additional provider identity. |
| SET-SOURCE-81 | Signature (optional) | Stalker expanded after Device ID 2 | Masked provider signature. |
| SET-SOURCE-82 | Portal time zone (for example, Europe/London) | Stalker expanded after Signature | **UTC**. |
| SET-SOURCE-83 | Language code | Stalker expanded after time zone | **en**. |

Unlike TV, there is no Stalker Box type chooser and no Sports Only switch in the three forms; manage Sports-only from the playlist menu. Code: `commonMain/.../livetv/ui/LiveTvSettingsPage.kt` → `PlaylistsGuides`, `M3uForm`, `XtreamForm`, `StalkerForm`; `LiveTvPreferences.kt`; `LiveTvRepository.kt`.

## Channels

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SOURCE-32 | Auto-clean channel names | — | **Off** / On | `clean_channel_names` | Channels | Removes recognised country prefixes. | Drive backup |
| SET-SOURCE-31 | Channel name cleanup | — | **No words**; comma-separated list | `name_removals` | Channels | Removes chosen matching name parts. | Live TV setup sync / Drive backup |
| SET-SOURCE-33 | Clean group names | — | **Off** / On | `clean_group_names` | Channels | Applies the terms to group names. | Live TV setup sync / Drive backup |
| SET-GUIDE-22 | Channel logos | — | Off / **On** | Desktop/mobile `phone_channel_logos` | Channels | Shows channel logos; cannot switch off the last enabled identity field. | Drive backup |
| SET-GUIDE-18 | Channel names | — | Off / **On** | Desktop/mobile `phone_channel_names` | Channels | Shows channel names; cannot switch off the last enabled identity field. | Drive backup |
| SET-GUIDE-21 | Channel numbers | — | Off / **On** | Desktop/mobile `phone_channel_numbers` | Channels | Shows channel numbers; cannot switch off the last enabled identity field. | Drive backup |
| SET-SOURCE-53 | Group duplicate channels | — | **Off** / On | `group_duplicate_channels` | Channels | Groups alternate feeds of the same station. | Live TV setup sync / Drive backup |
| SET-SOURCE-55 | Channel order | — | **Playlist order**, Channel number, Name | `channel_sort` | Channels | Sets the base order within groups. | Live TV setup sync / Drive backup |
| SET-SOURCE-56 | Number channels in each group | — | **Off** / On | `sequential_numbers` | Channels | Numbers rows sequentially. | Drive backup |
| SET-SOURCE-35 | Hide stray entries | — | Off / **On** | `hide_stray_entries` | Channels | Leaves out episode-like stray entries. | Live TV setup sync / Drive backup |

The Android TV hidden-item, clear-history and reset rows are not rendered in this Channels settings body. Code: `LiveTvSettingsPage.kt` → `Channels`, `CleanupTerms`, `ChannelSort`; `LiveTvModels.kt` → `LiveTvSettings`; `LiveTvPreferences.kt`.

## Groups

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SOURCE-46 | Show Favorites | — | Off / **On** | `show_favorites_group` | Groups | Toggles Favorites without clearing it. | Drive backup |
| SET-SOURCE-47 | Show Recently Watched | — | Off / **On** | `show_recent_group` | Groups | Toggles the recent group without clearing it. | Drive backup |
| SET-SOURCE-51 | Show channel counts | — | Off / **On** | `show_group_counts` | Groups | Adds channel counts beside names. | Drive backup |
| SET-SOURCE-50 | Group icons | — | Off / **On** | `group_icons` | Groups | Displays flags or icons before groups. | Drive backup |
| SET-SOURCE-48 | Show All Channels | — | Off / **On** | `show_all_group` | Groups | Toggles the combined channel group. | Drive backup |
| SET-SOURCE-52 | Group order | — | **Your order**, Playlist order, Name (A–Z) | `group_sort` | Groups | Opens a chooser rather than cycling. | Live TV setup sync / Drive backup |
| SET-SOURCE-49 | Group by playlist | — | Off / **On** | `group_playlist_headings` | Group order Name and more than one playlist | Splits alphabetically sorted groups into collapsible source sections. | Drive backup |

Code: `LiveTvSettingsPage.kt` → `Groups`, `GroupSort`; `LiveTvModels.kt`; `LiveTvPreferences.kt`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-SOURCE-01 | Add from Your Phone | No phone transfer entry in Playlists & Guides; enter a source directly or import a backup. |
| SET-SOURCE-36 | Hidden Channels | No hidden-channel manager in Channels settings. |
| SET-SOURCE-37 | Hidden Groups | No hidden-group manager in Channels settings. |
| SET-SOURCE-38 | My Groups | No My Groups row in Channels settings. |
| SET-SOURCE-39 | Clear Favorites | No bulk clear action in Channels settings. |
| SET-SOURCE-40 | Clear Recently Watched | No bulk clear action in Channels settings. |
| SET-SOURCE-41 | Reset Channel Names & Numbers | No bulk reset in Channels settings. |
| SET-SOURCE-42 | Reset Group Names & Order | No bulk reset in Channels settings. |
| SET-SOURCE-43 | Reset Channel Order | No bulk reset in Channels settings. |
| SET-SOURCE-44 | Remove Copied Channels | No bulk removal in Channels settings. |
| SET-SOURCE-45 | Reset EPG Assignments | No bulk reset in Channels settings. |

## Still to check

- SET-SOURCE-23, SET-SOURCE-26, SET-SOURCE-27, SET-SOURCE-59 — Verify the full timezone and offset choice lists, defaults and current-value formatting.
- SET-SOURCE-25, SET-SOURCE-28 — Verify list loading, empty state and restoration of keyboard focus on close.
- SET-SOURCE-71, SET-SOURCE-77, SET-SOURCE-89, SET-SOURCE-90 — Assign the TV IDs to the Desktop form fields/actions that match and verify exact labels and display order.
