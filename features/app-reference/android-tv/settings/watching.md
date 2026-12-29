# Watching

Use Settings → Live TV & extras → Watching → Changing channels or Picture & sound to change live channel keys, overlays, sound, captions and catch-up. Starting group, preview, and clock options are under Home & menu. Back closes the current chooser before returning to the headings. For visual layout see [Zap banner and full play bar](../../../modern-interface/player.md#zap-banner-and-full-play-bar).

## Changing channels

Screenshot: `tv-settings-changing-channels.jpg`. Up/Down moves between settings; OK toggles, cycles or opens the named chooser. Back does not undo immediately applied toggles. All saved keys below are in Live TV preferences unless noted.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-01 | Simple Live TV | — | **Off** / On | `simple_live_tv` | Always | Makes OK from bare full-screen playback open Recent Channels rather than the large bar. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-02 | OK Opens Full Screen | — | **Off** / On | `fullscreen_on_select` | Always | Plays a selected show directly in full screen rather than previewing it. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-03 | Change channel from the names list | — | **Off** / On | `browse_by_channel_name` | Always | Picking a group focuses channel names; OK plays and Right opens the schedule. | Live TV setup sync / Drive backup |
| SET-WATCH-04 | Channel list over the picture | — | Off / **On** | `overlay_mode` | Always | Left while watching opens channels over the picture; off returns to the guide group list. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-05 | Keep Lists Open When Changing Channel | — | **Off** / On | `overlay_keep_open` | Always | OK on a different channel switches the feed without closing its overlay; OK on the playing channel closes the overlay. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-06 | Show schedule beside the list | — | Off / **On** | `overlay_show_details` | Channel list over the picture on | Shows upcoming programmes beside the highlighted channel; off requires Right. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-07 | Channel Up / Down Moves Within | — | **Current group**, All Channels | `zap_mode` | Always | Restricts channel keys to the selected group or uses the whole channel list. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-08 | Channel Surfing (Browse Before Switching) | — | **Off** / On | `channel_surf` | Always | Shows the next channel's information without tuning until OK. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-09 | Reverse Channel Up / Down | — | **Off** / On | `reverse_zap` | Always | Makes Up go to the previous feed. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-10 | Quick Channels | — | **On**; Off; configure lists | `panel_row`, `panel_row_opens`, `panel_row_last`, `panel_row_lists` | Always | Configures the channel-list strip beneath the full play bar. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-11 | Backup order | — | **By source**; By quality; No headings; reorder sources, qualities and preferred groups | `backup_group_by`, `backup_group_order`, `backup_quality_order`, `backup_source_order` | Always | Applies a shared ranking to ordinary backups and game channels. | Live TV setup sync / Drive backup |
| SET-WATCH-12 | Play Bar Background | — | Lightest, **Standard**, Darkest | `panel_background` | Always | Cycles the backdrop darkness of the play bar. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-13 | Info Bar Stays For | — | 3 seconds, **5 seconds**, 8 seconds, 10 seconds, 15 seconds | `banner_seconds` | Always | Sets how long the channel-change info banner stays visible. | Live TV setup sync (Look and layout) / Drive backup |

“Channel up / down switches within” and the info-banner duration picker list the choices above; OK saves and closes.

### Quick Channels

“Shortcuts tucked under the play bar. Press Down on the bar to open them.” The first row gets focus after 80 ms. Up/Down move between rows. The heading says “Lists in the row · OK turns one on or off, the arrows move it”. Left/Right move between a list switch and its two arrow controls; OK activates the one in focus. Changes apply without a Save button. Back returns to Watching.

| ID | Option | Action |
|---|---|---|
| SET-WATCH-54 | Show Quick Channels | Switches the shortcut strip on or off. Does not delete its saved lists. |
| SET-WATCH-55 | Opens On | “The list it shows first”. OK cycles **Last one used** and First list. |
| SET-WATCH-56 | Recently Watched | Turns the built-in recent list on or off. |
| SET-WATCH-57 | Favorites | Turns the built-in favorite list on or off. |
| SET-WATCH-58 | [Group name] | Toggles an added group. A missing group shows “Group not found” / “Not in your playlists right now”; its place is retained. |
| SET-WATCH-59 | Up arrow | Moves the current list one position earlier; disabled on the first list. |
| SET-WATCH-60 | Down arrow | Moves the current list one position later; disabled on the last list. |
| SET-WATCH-61 | Add a Playlist Group… | “Any group from any playlist, your own groups too”. Opens the group picker. |
| SET-WATCH-62 | [Group name] | In **Add Playlist Groups**, each switch shows the channel count. Turning it on adds that group to the end of the lists and enables it; turning it off removes it from the lists. |
| SET-WATCH-63 | Close | In the empty group picker, closes it. The empty subtitle is “No groups yet. Add a playlist first.” |

Group rows are grouped under each playlist name or My Groups. The picker requests focus after 80 ms; Back returns to Quick Channels without undoing choices. Reordering controls which enabled list opens when Opens On is First list.

### Backup order

The dialog starts on **Group by**, requested after 80 ms. Up/Down move down the page; Left/Right move between the controls on a reorder row, and OK activates the focused control. Back steps from group search to playlist selection, then to Backup order, then to Watching. Returning from playlist selection requests focus on **Add a preferred group**.

| ID | Option | Action |
|---|---|---|
| SET-WATCH-64 | Group by | OK cycles **Playlist / add-on**, Quality, No headings, then Playlist / add-on. |
| SET-WATCH-65 | [Playlist or add-on name] | Under **Playlist & add-on order**; reorder with the arrow controls. No sources: “No playlists or add-ons yet”. |
| SET-WATCH-66 | [Quality] | Under **Quality order**; reorder with the arrow controls. |
| SET-WATCH-67 | [Preferred group] | Under **Preferred groups**; the playlist name appears below the group. Reorder with the arrow controls. |
| SET-WATCH-68 | Up arrow | Moves one earlier within the current section, disabled on the first. |
| SET-WATCH-69 | Down arrow | Moves one later within the current section, disabled on the last. |
| SET-WATCH-70 | Remove | Preferred groups only; removes that group's ranking. |
| SET-WATCH-71 | Add a preferred group | Opens **Choose a playlist**. OK on a playlist opens its group list. |
| SET-WATCH-72 | Search this playlist's groups | Filters available groups. “Loading…” before results arrive; “No groups match” when empty. OK on a group adds it. |
| SET-WATCH-73 | Back to default order | Enabled only after customization; restores default ranking and clears preferred groups. |

Code: `ui/screens/settings/LiveTvSettingsContent.kt` → `LiveTvSettingsContent` (`watching`), `ZapModeChoice`, `BannerTime`; `BackupOrderSettings.kt` → `BackupOrderDialog`, `GroupPicker`; `ChannelRowSettings.kt` → `ChannelRowDialog`, `AddRowGroupsDialog`; `livetv/model/LiveTvModels.kt` and `BackupOrder.kt`; `livetv/data/LiveTvPreferences.kt`; `livetv/sync/SyncParts.kt`.

## Picture & sound

Screenshot: `tv-settings-live-picture-sound.jpg`. Left/Right on a focused subtitle control adjusts by one step. Back dismisses the frame-rate chooser or audio-offset manager first.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-14 | Captions On by Default | — | **Off** / On | `captions_by_default` | Always | Enables captions on tuning when a channel has them. | Live TV setup sync / Drive backup |
| SET-WATCH-15 | Subtitle Size | — | 50–150% in 10 percentage-point steps; **100%** | `subtitle_size_percent` | Always | Scales live subtitle text. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-16 | Subtitle Position | — | −10% to +40% of picture height in 5 percentage-point steps; **Default (0%)** | `subtitle_vertical_offset_percent` | Always | Positive values raise subtitles; negative values lower them. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-17 | Audio Sync | — | **No saved offsets**; reset saved offsets | `channel_audio`, Live TV channel preferences | Always | Manages stored per-channel audio offsets. | Live TV setup sync / Drive backup |
| SET-WATCH-18 | Audio Passthrough | — | Off / **On** | `audio_passthrough` | Always | Sends supported encoded audio untouched instead of decoding it in the app. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-19 | Match Frame Rate | — | **Off**, On start, On start and stop | `frame_rate_mode` | Always | Switches the display to a matching refresh rate at start and optionally restores it at stop. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-20 | Pause and Rewind Live TV | — | Off / **On** | `timeshift_enabled` | Pause & Catch-Up | Buffers streams without provider catch-up when paused. | Live TV setup sync / Drive backup |
| SET-WATCH-21 | Rewind Anytime | — | **Off** / On | `rewind_always` | Pause and Rewind Live TV on | Buffers continuously in full screen so rewind works before any pause. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-22 | Keep Up To | — | **10 min**, 15 min, 30 min, 60 min, 120 min, 240 min when a non-device storage destination is selected | `timeshift_minutes` | Pause and Rewind Live TV on | Sets retained rewind time; the size estimate uses 35 MB per minute. | Live TV setup sync / Drive backup |
| SET-WATCH-23 | Faster Catch-Up Skipping | — | Off / **On** | `catchup_cache` | Pause & Catch-Up | Saves data during replay to make seeking in already downloaded portions faster. | Live TV setup sync / Drive backup |
| SET-WATCH-24 | Prefer HLS for Catch-Up | — | Off / **On** | `catchup_prefer_hls` | Pause & Catch-Up | Asks Xtream servers for HLS replays before the other format. | Live TV setup sync / Drive backup |
| SET-WATCH-25 | Buffer Size | — | None, Small, **Normal**, Large, Extra large | `buffer_size` | Connection | Trades tune time and buffering delay against resilience on slow feeds. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-26 | Adaptive Live TV Buffer | — | **Off** / On | `adaptive_live_buffer` | Connection | Uses small speed changes to build or reduce a playback cushion. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-27 | Reconnect Automatically | — | Off / **On** | `auto_reconnect` | Connection | Retries a stopped stream automatically. | Live TV setup sync / Drive backup |
| SET-WATCH-28 | Switch to a Backup Channel | — | Off / **On** | `auto_backup_channel` | Connection | Uses a matching feed when a channel fails. | Live TV setup sync / Drive backup |

Code: `LiveTvSettingsContent.kt` → `picture`, `frameRateModes`; `livetv/model/LiveTvModels.kt` → `LiveSubtitleAppearance`, `LiveTvSettings`; `livetv/player/ChannelAudioSync.kt`, `AdaptiveLiveBackupWatchdog.kt`; `LiveTvPreferences.kt`; `SyncParts.kt`.

## When Live TV opens

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-29 | Starting group | — | **Last group**, Favorites, Default group | `open_group` and legacy `remember_last_group` | Home & menu | Restores the last group or starts from the designated favorite/default group. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-30 | Starting page | — | **Guide**, Channels, Last used | `open_live_tv_tab` | Home & menu | Cycles the initial tab. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-31 | Play Last Channel in the Preview | — | Off / **On** | `resume_in_preview` | Home & menu | Starts the last watched channel in the preview when Live TV opens. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-32 | Start in Full Screen | — | **Off** / On | `auto_play_last` | Home & menu | Tunes directly to the last channel on the first Live TV visit after launch. | Live TV setup sync (Look and layout) / Drive backup |

Code: `LiveTvSettingsContent.kt` → `opens`, `OpenGroupChoice`; `livetv/model/LiveTvModels.kt`; `LiveTvPreferences.kt`.

## Home preview

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-33 | Keep Live TV playing on Home | — | **Off** / On | `keep_live_on_home` | Live TV in Nuvio | Keeps a tuned channel playing on Home. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-34 | Preview channels on Home | — | **Off** / On | `preview_home_channels` | Live TV in Nuvio | Previews highlighted Home channel cards. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-35 | Mute the Home preview | — | **Off** / On | `mute_home_preview` | Live TV in Nuvio | Mutes preview audio on Home. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-36 | Home preview timeout | — | **Never**, 5 min, 15 min, 30 min, 60 min | `home_preview_minutes` | Live TV in Nuvio | Stops Home preview after the chosen duration. | Live TV setup sync (Look and layout) / Drive backup |

Code: `LiveTvSettingsContent.kt` → `home_preview`; `LiveTvPreferences.kt`.

## Clock

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-37 | Show Clock | A clock in the corner while you watch | Always, **With player controls**, Never | `clock_mode` | Home & menu | Chooses persistent, controls-only or hidden clock. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-38 | Clock Position | Which corner of the screen | Top left, **Top right**, Bottom left, Bottom right | `clock_position` | Show Clock is Always | Positions the persistent clock. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-39 | Clock Size | How big the time is | Small, **Medium**, Large | `clock_size` | Show Clock is Always | Scales the time display. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-40 | Clock Opacity | — | 30%, 50%, **70%**, 100% | `clock_opacity` | Show Clock is Always | Sets how much picture shows through the clock. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-41 | Clock Background | — | Off / **On** | `clock_background` | Show Clock is Always | Draws a dark pill behind the time. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-42 | 24-Hour Clock | Times like 20:30 instead of 8:30 PM | **Off** / On | `clock_24h` | Always | Changes time formatting in the clock and TV guide. | Live TV setup sync (Look and layout) / Drive backup |

Code: `LiveTvSettingsContent.kt` → `clock`, `clockModes`, `clockPositions`, `clockSizes`, `ClockOpacity`; `LiveTvPreferences.kt`.

## Live TV in Nuvio

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-43 | Card Shape | Match your launcher’s row | **Wide**, Tall, Square | `launcher_card_shape` | Rows on your TV’s home screen | Chooses the shape of programme cards published to the Android launcher. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-44 | Live TV Row on the Home Screen | For this profile | Off / **On** | `home_row_hidden_profiles` | Row inside Nuvio’s Home page | Hides or shows the in-app row for the current profile. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-45 | Channels in the Row | Which channels appear: favorites, recently watched, or one of your groups | **Favorites**, Recently Watched, custom groups | `home_row_source` | Live TV Row on | Changes which channels populate the row. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-46 | Row Title | The name shown above the row | **Live TV**; free text | `home_row_title` | Live TV Row on | Changes the row heading; blank uses Live TV. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-47 | Row Order | Your order, channel number, or the shows ending soonest | **Your Order**, Channel Number, Ending Soonest | `home_row_sort` | Live TV Row on | Sorts the home row independently from the guide setting. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-48 | Hide Channels With No Listings | Leaves out channels showing only Programming or no information | Off / **On** | `home_row_hide_placeholders` | Live TV Row on | Removes placeholder programme cards. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-49 | OK Opens the Guide | Off: OK plays the channel full screen | **Off** / On | `home_row_opens_guide` | Live TV Row on | Opens the guide focused on the selected channel instead of playing full screen. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-50 | Show What's Next | A “Next: 9:00 The News” line on each card | **Off** / On | `home_row_show_next` | Live TV Row on | Adds the next programme and its time. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-51 | Compact Cards | Just the logo and the show name | **Off** / On | `home_row_compact` | Live TV Row on | Switches to a compact card. | Live TV setup sync (Look and layout) / Drive backup |
| SET-WATCH-52 | Search Results Order | — | **Live TV channels, On Demand (your provider), Nuvio movies & shows**; reorder | `search_order` | Search Results Order group | Changes the top-to-bottom placement of result sections. | Live TV setup sync / Drive backup |
| SET-WATCH-53 | Preview Channels Behind Search | OK on a channel plays it behind the results | Off / **On** | `search_preview` | Search Results Order group | Previews the result on the first activation rather than immediately opening full screen. | Live TV setup sync (Look and layout) / Drive backup |

Card Shape, Channels in the Row and Row Order open single-choice pickers. **Home row title** starts with saved text and the hint “Live TV”; **Save** trims and commits, **Cancel** or Back closes. Code: `LiveTvSettingsContent.kt` → `nuvio`, `search_streams`, `SearchOrderList`, `HomeRowSource`, `HomeRowTitle`; `LiveTvPreferences.kt`; `LiveTvModels.kt`.

## Still to check

- SET-WATCH-10, SET-WATCH-54–63 — Verify default per-list visibility and exact picked-group subtitles.
- SET-WATCH-20–23 — Verify which storage-dependent time and cache choices travel in an explicit backup.
- SET-WATCH-29 — Check the current and legacy fallback precedence, including when a saved startup group disappears.
- SET-WATCH-43–53 — Verify Home and Search readers, the row's channel-count control, and transfer eligibility.
- SET-WATCH-64–73 — Number the individual ranking options and verify the default quality order and group-search focus.
