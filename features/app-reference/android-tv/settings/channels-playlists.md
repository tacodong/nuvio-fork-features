# Channels & playlists

Open Settings → Live TV & extras → Channels & playlists. Use Playlists & Guides to manage sources, Channels for cleanup and resets, and Groups for the list and numbering in the guide. Back closes the current form, then returns to the headings. See [Group column](../../../modern-interface/live-tv.md#group-column) for the guide layout.

## Playlists & Guides

Screenshot: `tv-settings-playlists-guides.jpg`. Up and Down move between rows, OK opens the selected action. While updating, the source section shows the job message or “Updating…”, otherwise it shows playlist and guide counts. The source row opens actions, not the edit form directly.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SOURCE-01 | Add from Your Phone | Scan the QR code, then paste your playlist from your phone. | Scan and submit | `playlists`, `epg_sources` | Playlists | Opens a temporary local form for submitting a source from a phone. | Live TV setup sync / Drive backup |
| SET-SOURCE-02 | [Playlist name] | Source status, channel count, and expiry if available | Open actions | `playlists`, `playlist_accounts` | One per configured source | Manages that source and its channels. | Live TV setup sync / Drive backup |
| SET-SOURCE-03 | Add M3U Playlist | A channel list from the M3U link your provider gave you | Open form | `playlists` | Playlists | Imports a playlist URL, optionally including its embedded guide and movies/series. | Live TV setup sync / Drive backup |
| SET-SOURCE-04 | Add Xtream Codes Login | Sign in with the server, username and password | Open form | `playlists`, `playlist_accounts` | Playlists | Imports an authenticated Xtream source. | Live TV setup sync / Drive backup |
| SET-SOURCE-05 | Add Stalker / Ministra Portal | Use the portal URL and MAC address supplied by your provider | Open form | `playlists` | Playlists | Imports a portal source. | Live TV setup sync / Drive backup |
| SET-SOURCE-06 | Add from Add-on | — | Choose installed add-on | `playlists` | Playlists | Uses the selected add-on as a live channel provider. | Live TV setup sync / Drive backup |
| SET-SOURCE-07 | [Guide name] | Source status and listing count | Open actions | `epg_sources` | One per configured guide | Manages that guide and its listings. | Live TV setup sync / Drive backup |
| SET-SOURCE-08 | Add EPG Source | Extra TV listings from an XMLTV link ending in .xml or .xml.gz | Open form | `epg_sources` | TV Guides (EPG) | Adds a listings feed independent of the playlist's built-in guide. | Live TV setup sync / Drive backup |
| SET-SOURCE-09 | Update Everything Now | Downloads the latest channels and listings instead of waiting for the next update | Run now | No setting | Updates | Queues refresh for current sources. | this device only |
| SET-SOURCE-10 | Check Playlists for Updates Every | How often channel lists are downloaded again from your sources | 3 hours, 6 hours, 12 hours, **1 day**, 2 days, 3 days, 7 days | `playlist_refresh_hours` | Updates | Sets playlist refresh frequency. | Live TV setup sync / Drive backup |
| SET-SOURCE-11 | Check Guides for Updates Every | How often TV listings are downloaded again | 3 hours, 6 hours, **12 hours**, 1 day, 2 days, 3 days, 7 days | `epg_refresh_hours` | Updates | Sets guide refresh frequency. | Live TV setup sync / Drive backup |
| SET-SOURCE-12 | Show Update Banners | Show playlist, EPG and On Demand update progress | Off / **On** | `show_import_progress` | Updates | Controls passive in-app progress banners without stopping imports. | Live TV setup sync (Look and layout) / Drive backup |

Code: `ui/screens/settings/LiveTvSettingsContent.kt` → `sources`, `sourceStatus`, `PlaylistRefresh`, `EpgRefresh`; `livetv/ui/LiveTvSettingsViewModel.kt`; `livetv/data/LiveTvPreferences.kt`; `livetv/sync/SyncParts.kt`.

### Playlist actions

| ID | Option | Action | Shown when |
|---|---|---|---|
| SET-SOURCE-13 | Edit | Opens source form, with PIN gate for locked logins. | Always |
| SET-SOURCE-14 | Channel lineup | Sets the optional Xtream lineup URL; invalid values do not save. | Xtream only, behind login PIN if locked |
| SET-SOURCE-15 | Update Now | Refreshes this playlist. | Always |
| SET-SOURCE-16 | Sports Only | Toggles whether this live source is offered only for Sports. | Source imports live channels |
| SET-SOURCE-17 | Disable | Turns off imports and viewing from the source without deleting it. | Enabled source |
| SET-SOURCE-18 | Enable | Activates the source. | Disabled source |
| SET-SOURCE-19 | Delete Playlist | Asks for confirmation before deleting the source. | Always |
| SET-SOURCE-20 | Guide matching | Switches matching guide entries by channel name on or off. | Add-on source |
| SET-SOURCE-21 | Logos | Switches preference between guide logos and playlist logos. | Always |
| SET-SOURCE-22 | Stream format | Cycles prescribed source format: default Auto (Xtream) or As in playlist (M3U), TS, HLS (m3u8). | Not Stalker or add-on |
| SET-SOURCE-23 | Catch-up time zone | Picks automatic detection or an explicit time zone for provider replay requests. | Not Stalker or add-on |
| SET-SOURCE-24 | Catch-up format | Cycles Automatic, Always HLS, Always TS. | Not Stalker or add-on |
| SET-SOURCE-25 | Guides | Opens guide assignments for this playlist. | Live channel import with eligible guide choices |
| SET-SOURCE-26 | Guide time shift | Off or a per-source signed offset; applies to grid schedule times. | Live source |
| SET-SOURCE-27 | Catch-up time shift | Changes the time sent in requests for this source's catch-up shows. | Live, not Stalker or add-on |
| SET-SOURCE-28 | Show on profiles | Toggles presence per profile. | Multiple profiles |
| SET-SOURCE-29 | Move up | Moves the playlist one position earlier. | Always |
| SET-SOURCE-30 | Move down | Moves the playlist one position later. | Always |

### Guide actions

The dialog title is the guide name. The action list is scrollable up to 380 dp tall. It requests focus on **Edit** after 80 ms. Up/Down move through the list; OK performs the focused action; Back returns without making a change. The delete dialog requests focus on Cancel after 80 ms.

| ID | Option | Action | Shown when |
|---|---|---|---|
| SET-SOURCE-57 | Edit | Open Edit EPG source after the playlist login gate. | Always |
| SET-SOURCE-58 | Update now | Save the latest source and refresh it, then close. | Always |
| SET-SOURCE-59 | Time shift: [offset] | Open the guide's signed time offset picker. | Always |
| SET-SOURCE-60 | Disable | Stop using this guide and close. | Guide enabled |
| SET-SOURCE-61 | Enable | Start using this guide and close. | Guide disabled |
| SET-SOURCE-62 | Delete EPG source | Open confirmation; Cancel leaves the source, Delete removes it. | Always |

### Add or edit provider forms

Forms have a 620 dp dialog with up to 300 dp of vertically scrolling fields; Cancel and Save stay outside that scroll. The form requests focus on its first field after 80 ms. Up/Down move between fields, OK enters the field or toggles the focused switch, and Left/Right choose between Cancel and Save on the button row. Back or Cancel drops the form draft. Save trims text unless a field preserves whitespace; M3U/Xtream addresses without a scheme get the default HTTP prefix. A blank required address shows “Enter the address first.” without closing the form. A form opened through the locked-login edit flow keeps protected password fields masked.

The add and edit forms begin with these fields, in the order shown. New text fields start empty; placeholder text does not count as input. Edit forms start with saved values.

| ID | Field | Form | Effect or validation |
|---|---|---|---|
| SET-SOURCE-63 | Name | Add/Edit M3U, Xtream, Stalker, EPG; edit add-on | Display name. Add M3U/Xtream/Stalker placeholder is “My provider”; Add EPG uses “Guide”. Blank on edit keeps the source's existing name. Editing an add-on offers only this field. |
| SET-SOURCE-64 | Playlist URL | Add/Edit M3U | Required link. Add placeholder: “…/playlist.m3u”. |
| SET-SOURCE-65 | Server | Add/Edit Xtream | Required server address. Add placeholder: “host:port”. |
| SET-SOURCE-66 | Username | Add/Edit Xtream | Provider login name. |
| SET-SOURCE-67 | Password | Add/Edit Xtream | Provider password; masked on edit while the login lock protects it. |
| SET-SOURCE-68 | Portal URL | Add/Edit Stalker | Requires HTTP/HTTPS, a host, and no credentials inside the URL. Failure: “Enter the full HTTP or HTTPS portal URL supplied by your provider.” |
| SET-SOURCE-69 | Provider-issued MAC address | Add/Edit Stalker | Requires six hexadecimal byte pairs with colon or hyphen separators. Failure: “Enter the MAC address supplied by your provider.” |
| SET-SOURCE-70 | Guide (EPG) link (optional) | Add M3U, Xtream or Stalker, after address or credentials | Explicit guide feed associated with the source. Placeholder: “http://…/epg.xml.gz”. |
| SET-SOURCE-71 | XMLTV URL | Add/Edit EPG | Required guide address. Add placeholder: “http://…/epg.xml.gz”. |
| SET-SOURCE-72 | User-Agent (optional) | Add/Edit M3U, Edit Xtream, Add/Edit EPG | Custom request identifier. Add M3U placeholder: “Leave empty for default”. |
| SET-SOURCE-73 | Backup hosts | Add/Edit Xtream | Validates a comma-separated list against the primary address; a parse failure keeps the form open. |
| SET-SOURCE-74 | Advanced provider settings | Add/Edit Stalker | **Off** / On. “Only enter values supplied by your provider”. Reveals the next nine fields. |
| SET-SOURCE-75 | Username (optional) | Expanded Stalker | Provider username; preserves whitespace. |
| SET-SOURCE-76 | Password (optional) | Expanded Stalker | Provider password; preserves whitespace. |
| SET-SOURCE-77 | Box type | Expanded Stalker | MAG200, MAG245, **MAG250**, MAG254, MAG255, MAG256, MAG257, MAG260, MAG270, MAG275, MAG322, MAG324, MAG349, MAG351, MAG352, MAG410, MAG420, MAG424, MAG520, MAG522, MAG524. Opens a list that marks the selected item with a check. OK chooses it; Back closes only the list. |
| SET-SOURCE-78 | Serial number (optional) | Expanded Stalker | Provider serial; preserves whitespace. |
| SET-SOURCE-79 | Device ID (optional) | Expanded Stalker | First provider device ID; preserves whitespace. |
| SET-SOURCE-80 | Device ID 2 (optional) | Expanded Stalker | Second provider device ID; preserves whitespace. |
| SET-SOURCE-81 | Signature (optional) | Expanded Stalker | Provider signature; preserves whitespace. |
| SET-SOURCE-82 | Provider time zone | Expanded Stalker | **UTC** if blank. |
| SET-SOURCE-83 | Language | Expanded Stalker | **en** if blank. |

After the text fields, provider import forms show the applicable switches in this order. All values save with their source in Live TV preferences; Cancel or Back does not apply them.

| ID | Control | Description on screen | Default and condition |
|---|---|---|---|
| SET-SOURCE-84 | Include TV channels | Adds the provider's live channels to the TV guide | **On** on add; Xtream and Stalker only. |
| SET-SOURCE-85 | Sports Only | Hide these channels from Live TV. Sports Hub can still find and play them. | **Off** on add; shown when live channels are included, including M3U. |
| SET-SOURCE-86 | Load built-in guide | — | **On** when adding Stalker. Shown for Stalker and Edit Xtream with TV channels included. |
| SET-SOURCE-87 | Load guide linked in playlist | — | Edit M3U only; opens with the saved state. |
| SET-SOURCE-88 | Include movies & series (On Demand) | Adds the provider's movies and series to On Demand and to Nuvio's stream list | **On** on add; independent of the live-channel toggle. |
| SET-SOURCE-89 | Cancel | — | Closes without saving. |
| SET-SOURCE-90 | Save | — | On validation failure leaves the form open with the error below its fields; otherwise applies the source change and closes. |

Code: `LiveTvSettingsContent.kt` → `PlaylistActions`, `EpgActions`, `AddPlaylistDialog`, `AddFromPhoneDialog`, `StalkerSourceDialog`, `SourceFormDialog`, `PlaylistGuidesDialog`, `PlaylistProfilesDialog`; `livetv/model/XtreamBackupHosts.kt`, `stalker/StalkerModels.kt` → `StalkerBoxTypes`; `LiveTvSettingsViewModel.kt`.

## Channels

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SOURCE-31 | Channel Name Cleanup | Words to take off the start or end of channel names | **Off**; comma-separated words | `name_removals` | Channel Names | Strips matching prefixes or suffixes from displayed channel names. | Live TV setup sync / Drive backup |
| SET-SOURCE-32 | Auto-Clean Channel Names | — | **Off** / On | `clean_channel_names` | Channel Names | Removes recognized country prefixes from channel names. | Live TV setup sync (Look and layout) / Drive backup |
| SET-SOURCE-33 | Also Clean Group Names | Take the same words off group names too | **Off** / On | `clean_group_names` | Channel Names | Applies cleanup to group labels. | Live TV setup sync / Drive backup |
| SET-SOURCE-34 | Add Common Prefixes & Suffixes | Fills in the common terms | Apply | `name_removals` | No cleanup terms | Populates the field with example cleanup terms. | Live TV setup sync / Drive backup |
| SET-SOURCE-35 | Hide Stray Entries | — | Off / **On** | `hide_stray_entries` | Hidden & Your Groups | Leaves stray episode-shaped entries out of Live TV when the source distinguishes content by link paths. | Live TV setup sync / Drive backup |
| SET-SOURCE-36 | Hidden Channels | Channels you hid. Select one to show it again. | **None**; choose a channel | `hidden_channels` | Hidden & Your Groups | Restores a channel's visibility. | Live TV setup sync / Drive backup |
| SET-SOURCE-37 | Hidden Groups | Groups you hid. Select one to show it again. | **None**; choose a group | `hidden_groups` | Hidden & Your Groups | Restores a group's visibility. | Live TV setup sync / Drive backup |
| SET-SOURCE-38 | My Groups | Groups you created. Select one to delete it. | **None**; choose a group | `custom_groups` | Hidden & Your Groups | Removes a custom group rather than deleting its source channels. | Live TV setup sync / Drive backup |
| SET-SOURCE-39 | Clear Favorites | Removes every channel from Favorites | Confirm Clear | `favorites` | Clear & Reset | Empties Favorites. | Live TV setup sync / Drive backup |
| SET-SOURCE-40 | Clear Recently Watched | Empties the Recently Watched group | Confirm Clear | `recent` | Clear & Reset | Empties the local recently watched list. | this device only |
| SET-SOURCE-41 | Reset Channel Names & Numbers | Puts back the names and numbers from your playlists | Confirm Reset | `channel_names`, `channel_numbers` | Clear & Reset | Discards channel rename and renumber overrides. | Live TV setup sync / Drive backup |
| SET-SOURCE-42 | Reset Group Names & Order | Puts back the group names and order from your playlists | Confirm Reset | `group_names`, `group_order` | Clear & Reset | Discards custom group labels and order overrides. | Live TV setup sync / Drive backup |
| SET-SOURCE-43 | Reset Channel Order | Undoes Reorder Channels in every group | Confirm Reset | `channel_order` | Clear & Reset | Restores normal ordering in each group. | Live TV setup sync / Drive backup |
| SET-SOURCE-44 | Remove Copied Channels | Takes out every channel you copied into another group | Confirm Remove | `channel_copies` | Clear & Reset | Deletes group copies, not the original feeds. | Live TV setup sync / Drive backup |
| SET-SOURCE-45 | Reset EPG Assignments | Channels you assigned a guide to go back to automatic matching | Confirm Reset | `epg_overrides` | Clear & Reset | Drops manual listing assignments. | Live TV setup sync / Drive backup |

Code: `LiveTvSettingsContent.kt` → `channels`, `NameEditor`, `UnhideDialog`, `ConfirmDeleteDialog`; `livetv/model/ChannelNameEditor.kt`; `LiveTvSettingsViewModel.kt`; `LiveTvPreferences.kt`; `SyncParts.kt`.

## Groups

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SOURCE-46 | Show Favorites | The group of channels you've marked as favorites | Off / **On** | `show_favorites_group` | Built-in Groups | Hides or shows the group without deleting favorites. | Live TV setup sync (Look and layout) / Drive backup |
| SET-SOURCE-47 | Show Recently Watched | The group of channels you watched last | Off / **On** | `show_recent_group` | Built-in Groups | Hides or shows the group without erasing history. | Live TV setup sync (Look and layout) / Drive backup |
| SET-SOURCE-48 | Show All Channels | The group with every channel in it | Off / **On** | `show_all_group` | Built-in Groups | Hides or shows the combined channel group. | Live TV setup sync (Look and layout) / Drive backup |
| SET-SOURCE-49 | Group by Playlist | With more than one playlist, each playlist's groups go under its heading | Off / **On** | `group_playlist_headings` | The List | Puts provider groups below collapsible playlist headings. | Live TV setup sync (Look and layout) / Drive backup |
| SET-SOURCE-50 | Group icons | — | Off / **On** | `group_icons` | The List | Shows the flag or icon before each group. | Live TV setup sync (Look and layout) / Drive backup |
| SET-SOURCE-51 | Show Channel Counts | The number of channels next to each group | Off / **On** | `show_group_counts` | The List | Adds the count beside each group. | Live TV setup sync (Look and layout) / Drive backup |
| SET-SOURCE-52 | Group Order | — | **Your Order**, Playlist Order, Name (A–Z) | `group_sort` | The List | Cycles manual, provider, and alphabetical order. | Live TV setup sync / Drive backup |
| SET-SOURCE-53 | Group Duplicate Channels | — | **Off** / On | `group_duplicate_channels` | Channels in a Group | Shows a preferred feed for each station and puts alternate feeds behind it. | Live TV setup sync / Drive backup |
| SET-SOURCE-54 | Channel Checks | Checks channel availability, resolution and FPS. | **Off**, Auto when idle, Auto with preview | `sports` → `autoCheckChannels`, `checkChannelsDuringPlayback` | Group Duplicate Channels on | Shares the Sports Channel Checks policy (`SET-SPORT-20`). | Live TV setup sync / Drive backup |
| SET-SOURCE-55 | Channel Order | — | **Playlist Order**, Channel Number, Name | `channel_sort` | Channels in a Group | Sets the base order within groups. | Live TV setup sync / Drive backup |
| SET-SOURCE-56 | Number Channels 1, 2, 3 in Each Group | — | **Off** / On | `sequential_numbers` | Channels in a Group | Numbers channels by row position rather than provider numbers. | Live TV setup sync (Look and layout) / Drive backup |

Code: `LiveTvSettingsContent.kt` → `groups`, `SortChoice`; `SportsSettingsContent.kt` → `ChannelChecksSetting`; `LiveTvModels.kt` → `LiveTvSettings`; `LiveTvPreferences.kt`; `SyncParts.kt`.

## Still to check

- SET-SOURCE-23 — Complete the timezone choices and the automatic-detection fallback.
- SET-SOURCE-25 — Verify guide-assignment selection states, focus on return, and exact empty text.
- SET-SOURCE-26, SET-SOURCE-27, SET-SOURCE-59 — Verify each shift increment, display label, default, and range.
- SET-SOURCE-63–90 — Complete the provider-specific validation messages and separately number the remaining picker choices.
