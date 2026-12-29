# Watching

Open Settings → Live TV & extras → Watching. Click Changing channels or Picture & sound. For initial group, Home preview and clock format go to Home & menu. Escape dismisses the open sheet; click the settings back arrow to return to headings. Screenshot: [`desktop-settings-watching.jpg`](../images/desktop-settings-watching.jpg).

![Desktop: settings watching](../images/desktop-settings-watching.jpg)

## Changing channels and Picture & sound

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-11 | Backup order | Group backups and set the playlist and add-on order for Sports Hub game channels | Reorder sources, qualities and preferred groups | `backup_group_by`, `backup_group_order`, `backup_quality_order`, `backup_source_order`, Live TV preferences | Changing channels | Uses the Desktop ranking dialog with clickable reorder actions. | Live TV setup sync / Drive backup |
| SET-WATCH-15 | Subtitle size | Adjust subtitle size for Live TV channels and catch-up | 50–150% in 10 percentage-point steps; **100%** | `subtitle_size_percent`, Live TV preferences | Picture & sound | Scales live captions. | Drive backup |
| SET-WATCH-16 | Subtitle position | Raise or lower Live TV subtitles | −10% to +40% in 5 percentage-point steps; **0%** | `subtitle_vertical_offset_percent`, Live TV preferences | Picture & sound | Raises or lowers live captions. | Drive backup |
| SET-WATCH-14 | Captions On by Default | Enable closed captions when the channel provides them | **Off** / On | `captions_by_default`, Live TV preferences | Picture & sound | Turns on available captions on tuning. | Live TV setup sync / Drive backup |
| SET-WATCH-17 | Audio sync per channel | Set while a channel plays: the player’s Audio › Audio delay. Kept for each channel on this device | **None set**; [count] channels · Reset all | `channel_audio_sync`, Live TV device store | Picture & sound | Clicking with saved offsets clears them immediately; clicking with none does nothing. | this device only |
| D-SET-WATCH-01 | Remember audio track | The audio track you pick on a channel is used again the next time it plays | Off / **On** | `phone_remember_audio`, Live TV preferences | Picture & sound | Keeps the selected audio track for that channel. | Drive backup |
| SET-WATCH-20 | Pause and rewind live TV | Keep recent live TV in memory so you can pause and rewind. Applies the next time you start a channel. | **Off** / On | `phone_timeshift_enabled`, Live TV preferences | Picture & sound | Enables memory buffering when the next channel starts. | Explicit device-settings backup only; no Setup Sync |
| SET-WATCH-21 | Rewind Anytime | Keep recent live TV in memory while watching, so you can rewind without pausing first. | **Off** / On | `phone_rewind_always`, Live TV preferences | Disabled when pause and rewind is off | Starts a rolling buffer without waiting for Pause. | Explicit device-settings backup only; no Setup Sync |
| SET-WATCH-22 | Keep Up To | Uses about 32 MB of memory per minute. The available rewind time also depends on stream quality. | 1, 2, 5, **10**, 15, 20, 30 minutes | `phone_timeshift_minutes`, Live TV preferences | Disabled when pause and rewind is off | Sets duration of the memory buffer. | Explicit device-settings backup only; no Setup Sync |
| D-SET-WATCH-02 | Stream format | For Xtream logins: what the provider allows (Auto), MPEG-TS or HLS | **Auto**, MPEG-TS, HLS (m3u8) | `streamFormat` on each Xtream playlist | Picture & sound | Updates Xtream sources, not M3U or Stalker sources. | Live TV setup sync / Drive backup |
| SET-WATCH-27 | Reconnect automatically | Try the stream again if it disconnects or stops unexpectedly. | Off / **On** | `auto_reconnect`, Live TV preferences | Picture & sound | Retries playback if the stream stops. | Live TV setup sync / Drive backup |
| SET-WATCH-28 | Switch to a backup channel | If a channel won't play, switch to another channel with the same name from another group or playlist (like "ESPN" and "ESPN Backup") | Off / **On** | `auto_backup_channel`, Live TV preferences | Picture & sound | Uses matching fallback feeds after failure. | Live TV setup sync / Drive backup |
| SET-WATCH-24 | Prefer HLS for catch-up | Asks Xtream providers for replays as HLS (m3u8) first, so the seek bar works. Falls back to TS if the provider doesn't offer it. | Off / **On** | `catchup_prefer_hls`, Live TV preferences | Picture & sound | Prefers HLS for provider replay; turning on discards learned HLS exceptions. | Live TV setup sync / Drive backup |

With more than one Xtream source the picker is titled **Use for all Xtream playlists**. If the choice differs from the current shared value, the confirmation says “This changes all Xtream playlists, even ones you set separately. To change just one, click it in the playlist list.” **Save** applies it; **Cancel** closes. With a single Xtream source, clicking a different value saves without a confirmation. Adaptive Live TV Buffer and Faster Catch-Up Skipping are not rendered on Desktop. Android TV's other Changing channels controls are absent from this Desktop heading. Code: `commonMain/.../livetv/ui/LiveTvSettingsPage.kt` → `ChangingChannels`, `PictureSound`, `StreamFormat`, `StreamFormatForAll`, `RewindMinutes`; `LiveTvPreferences.kt`; `desktopMain/desktop-string-overrides.txt`.

## Home & menu

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-WATCH-29 | Remember guide group | Reopen the last channel group you selected. | Off / **On** | `remember_group`, `open_group`, Live TV preferences | When Live TV opens | Switches between Last and Default group without a Favorites choice. | Drive backup |
| D-SET-WATCH-03 | Search options | Choose guide search sources and result order. If all sources are off, search uses available sources. | Open dialog | Search preferences below | Live TV around Nuvio | Opens search options. | this device only |
| SET-WATCH-34 | Preview Home channels on long press | Hold a channel to preview it. With this off, use Preview channel in its menu. | **Off** / On | `preview_home_channels`, Live TV preferences | Desktop multiview playback available | Adds the hold-to-preview shortcut, without removing the menu action when off. | Drive backup |
| SET-WATCH-35 | Mute the Home preview | You can change the sound in the preview. | Off / **On** | `mute_home_preview`, Live TV preferences | Desktop multiview playback available | Mutes preview audio by default. | Drive backup |
| SET-WATCH-36 | Home previews · No timer / Stop Home previews after [minutes] min | — | **No timer**, 1 min, 5 min, 10 min, 15 min, 30 min | `home_preview_minutes`, Live TV preferences | Desktop multiview playback available | Click cycles the timeouts and returns to No timer after 30 minutes. | Drive backup |
| SET-WATCH-42 | 24-Hour Clock | Times like 20:30 instead of 8:30 PM | **Off** / On | `clock_24h`, Live TV preferences | Clock | Changes time formatting. | Drive backup |

There are no permanent-clock position, size, opacity, or background rows here. Code: `LiveTvSettingsPage.kt` → `WhenLiveTvOpens`, `LiveInNuvio`, `HomePreviewDuration`, `Clock`; `LiveTvModels.kt`; `LiveTvPreferences.kt`.

### Search options

The **Search options** dialog scrolls within a 640 dp maximum height. **Done** closes it. Choices apply immediately and Escape does not undo already changed values.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-WATCH-04 | Live TV channels and guide | — | Off / **On** | `guide_search_live`, Live TV preferences | Searching from the TV guide | Includes Live TV sources in guide search and resets Start from guide to Use switches. | Live TV setup sync / Drive backup |
| D-SET-WATCH-05 | My provider movies and series | — | **Off** / On | `guide_search_ondemand`, Live TV preferences | Searching from the TV guide | Includes On Demand sources in guide search and resets Start from guide to Use switches. | Live TV setup sync / Drive backup |
| D-SET-WATCH-06 | Installed addons and media servers | — | **Off** / On | `guide_search_catalog`, Live TV preferences | Searching from the TV guide | Includes the installed catalog in guide search and resets Start from guide to Use switches. | Live TV setup sync / Drive backup |
| SET-WATCH-52 | Result order | — | **Live TV channels and guide → On Demand → Installed addons and media servers**; reorder with arrow buttons | `search_order`, Live TV preferences | Search options | Moves one result section at a time; the first cannot move up and the last cannot move down. | Live TV setup sync / Drive backup |
| D-SET-WATCH-07 | Start from guide | — | **Use switches**, Everything, Live TV, On demand, Catalog | `search_start_guide`, Live TV preferences | Search options; Live TV requires its sidebar feature, On demand requires On Demand enabled | Chooses initial search scope from the guide. | Live TV setup sync / Drive backup |
| D-SET-WATCH-08 | Start from on demand | — | **Use switches**, Everything, Live TV, On demand, Catalog | `search_start_on_demand`, Live TV preferences | Same source conditions as Start from guide | Chooses initial search scope from On Demand. | Live TV setup sync / Drive backup |
| D-SET-WATCH-09 | IPTV results | — | **Cards**, Posters, List | `search_results_view`, Live TV preferences | Search options | Changes the initial presentation of IPTV results. | Drive backup |

Code: `LiveTvSearchOptions.kt` → `LiveTvSearchOptionsRow`, `LiveTvSearchOptionsDialog`, `SearchChoices`; `LiveTvSearchPolicy.kt` → `parseLiveTvSearchOrder`; `LiveTvModels.kt`; `LiveTvPreferences.kt`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-WATCH-01 | Simple Live TV | No corresponding Changing channels switch. |
| SET-WATCH-02 | OK Opens Full Screen | No corresponding Changing channels switch. |
| SET-WATCH-03 | Change channel from the names list | No corresponding Changing channels switch. |
| SET-WATCH-04 | Channel list over the picture | No corresponding Changing channels switch. |
| SET-WATCH-05 | Keep Lists Open When Changing Channel | No corresponding Changing channels switch. |
| SET-WATCH-06 | Show schedule beside the list | No corresponding Changing channels switch. |
| SET-WATCH-07 | Channel Up / Down Moves Within | No corresponding Changing channels picker. |
| SET-WATCH-08 | Channel Surfing (Browse Before Switching) | No corresponding Changing channels switch. |
| SET-WATCH-09 | Reverse Channel Up / Down | No corresponding Changing channels switch. |
| SET-WATCH-10 | Quick Channels | No TV shortcut-strip settings dialog or its list controls (SET-WATCH-54–63). |
| SET-WATCH-12 | Play Bar Background | No corresponding Changing channels picker. |
| SET-WATCH-13 | Info Bar Stays For | No corresponding Changing channels picker. |
| SET-WATCH-18 | Audio Passthrough | No corresponding Live TV Picture & sound switch. |
| SET-WATCH-19 | Match Frame Rate | No corresponding Live TV Picture & sound picker. |
| SET-WATCH-23 | Faster Catch-Up Skipping | The local catch-up cache control is not rendered. |
| SET-WATCH-25 | Buffer Size | No corresponding Live TV Picture & sound picker. |
| SET-WATCH-26 | Adaptive Live TV Buffer | Not rendered on Desktop. |
| SET-WATCH-30 | Starting page | No corresponding Live TV settings picker. |
| SET-WATCH-31 | Play Last Channel in the Preview | No corresponding Live TV settings switch. |
| SET-WATCH-32 | Start in Full Screen | No corresponding Live TV settings switch. |
| SET-WATCH-33 | Keep Live TV playing on Home | No corresponding Live TV settings switch. |
| SET-WATCH-37 | Show Clock | No corresponding clock-visibility picker in this section. |
| SET-WATCH-38 | Clock Position | No corresponding clock-placement picker. |
| SET-WATCH-39 | Clock Size | No corresponding clock-size picker. |
| SET-WATCH-40 | Clock Opacity | No corresponding opacity picker. |
| SET-WATCH-41 | Clock Background | No corresponding background switch. |
| SET-WATCH-43 | Card Shape | No equivalent launcher-row choice; IPTV search result layout is separate. |
| SET-WATCH-44 | Live TV Row on the Home Screen | No TV launcher-row switch. |
| SET-WATCH-45 | Channels in the Row | No TV launcher-row source picker. |
| SET-WATCH-46 | Row Title | No TV launcher-row title field. |
| SET-WATCH-47 | Row Order | No TV launcher-row order picker. |
| SET-WATCH-48 | Hide Channels With No Listings | No equivalent TV launcher-row switch. |
| SET-WATCH-49 | OK Opens the Guide | No equivalent TV launcher-row action switch. |
| SET-WATCH-50 | Show What's Next | No equivalent TV launcher-row switch. |
| SET-WATCH-51 | Compact Cards | No equivalent TV launcher-row switch. |
| SET-WATCH-53 | Preview Channels Behind Search | No corresponding switch in Desktop Search options. |

## Still to check

- SET-WATCH-11, SET-WATCH-64–73 — Map Desktop's ranking controls to the TV child IDs and verify drag and keyboard behavior.
- SET-WATCH-17 — Verify the audio offset reset confirmation and empty state.
- SET-WATCH-36, SET-WATCH-52, D-SET-WATCH-04–09 — Number the remaining picker options and verify fallback precedence for Home and search entry points.
