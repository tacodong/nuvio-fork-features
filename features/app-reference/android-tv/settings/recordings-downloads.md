# Recordings & downloads

Open Settings → Live TV & extras → Recordings & downloads, then Recordings or Downloads. These pages set the destination and retention for TV recordings, and the destination and quality for saved movies, episodes, videos and songs. The gear on Downloads also opens Downloads settings. Back closes the open chooser, then returns to the previous page.

## Recordings

Screenshot: `tv-settings-recordings.jpg`. The section summary starts “Saved to” and shows the current destination or “a drive that isn't plugged in”. Up and Down move between rows; OK opens a chooser or toggles an option. Destination changes only affect new recordings. Hold OK on an existing recording and choose Move To to move that file.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-REC-01 | Save Recordings To | Where new recordings go. To move ones already recorded, hold OK on one in Recordings and choose Move To. | **This device**, mounted drives and known folders, network folder | `recording_storage`, Live TV preferences | Always | Sets the location of new recordings; missing drives fall back to this device until plugged back in. | this device only |
| SET-REC-02 | Network Folder | Each recording is saved here first; every finished part is copied to the network folder, checked, and then removed from this device. | Configure or edit share | `NetworkFolderStore` | Network folder selected or configured; disabled while switching address | Changes the network destination for buffered recording parts. | Drive backup |
| SET-REC-03 | Network Folder Location | Switch addresses for the same shared folder. | **Home**, Away | active address in `NetworkFolderStore` | An Away address is configured | Changes the address, not the intended folder on the share. | this device only |
| SET-REC-04 | Space to Use on This Device | The newest part of each recording waits here until it's copied. If the network folder can't be reached for a while, a recording stops cleanly once this fills up, keeping what it has. | 100 MB (almost straight to the network folder), 500 MB, **1 GB**, 2 GB, 4 GB | `buffer_mb`, Live TV network-folder info | Network folder selected | Caps local waiting data before stopping a recording whose network destination is unavailable. | this device only |
| SET-REC-05 | Show Skip commercials button (BETA) | Show a skip button during marked commercial breaks in finished recordings. | **Off** / On | `show_commercial_skip`, Live TV preferences | Always | Adds the skip control while playback is in a marked break. | Live TV setup sync / Drive backup |
| SET-REC-06 | Detect commercials on this device (BETA) | Check new recordings for commercial breaks when this device is idle. | **Off** / On | `detect_recording_commercials`, Live TV preferences | Always | Schedules local detection on new recordings and enables the visible Skip commercials button when switched on. | this device only |
| SET-REC-07 | Auto-skip commercials (BETA) | Jump over marked breaks during recording playback. Rewind to watch a skipped break. | **Off** / On | `auto_skip_commercials`, Live TV preferences | Always | Skips marked segments during playback and enables detection when switched on. | Live TV setup sync / Drive backup |
| SET-REC-08 | Start Recording Early | Starts this long before the show, in case it begins early. Shows already set keep their times. | Off, 1 min, **2 min**, 5 min, 10 min, 15 min | `record_pre_minutes`, Live TV preferences | Always | Schedules future recordings before the programme begins. | Live TV setup sync / Drive backup |
| SET-REC-09 | Keep Recording After | Keeps going this long after the show, in case it runs over. Shows already set keep their times. | Off, 2 min, **5 min**, 10 min, 15 min, 30 min | `record_post_minutes`, Live TV preferences | Always | Extends future recording schedules beyond the programme's end. | Live TV setup sync / Drive backup |
| SET-REC-10 | When Storage Runs Low | Recording stops (nothing is deleted); The oldest recordings on that drive are deleted to make room | **Stop recording**; Delete oldest | `recording_space_rule`, Live TV preferences | Always | Stops recording or makes room by deleting the oldest eligible recordings on the same drive. | Live TV setup sync / Drive backup |
| SET-REC-11 | Recording optimization | Compress new finished recordings on this device or USB to HEVC. This choice stays on this device. Some picture detail may be lost. Runs while the app is open and playback is stopped. The screen stays awake during conversion. Requires a supported hardware encoder and temporary free space. The original is kept if conversion is unsupported or does not save space. Shared-folder recordings stay in their original format. | **Off**, HEVC | `recording_optimization`, Live TV preferences | Always | Compresses eligible finished recordings without converting network recordings. | this device only |
| SET-REC-12 | Delete Recordings After | Recordings are kept until you delete them; Finished recordings older than this are deleted by themselves | **Never**, 3 days, 5 days, 7 days, 10 days, 14 days, 30 days | `recording_keep_days`, Live TV preferences | Always | Deletes eligible finished recordings beyond the selected age, including ones already old enough. | Live TV setup sync / Drive backup |

Code: `ui/screens/settings/LiveTvSettingsContent.kt` → `LiveTvSettingsContent` (`recordings`), `padLabel`, `RecordPre`, `RecordPost`; `livetv/record/RecordingStorage.kt`, `NetworkFolderStore.kt`; `livetv/data/LiveTvPreferences.kt`; `livetv/sync/SyncParts.kt`.

### Recording choosers and confirmation

**Save Recordings To** is a 600 dp dialog with the subtitle “New recordings go to [destination]”. Its groups are **ON THIS BOX**, **USB DRIVES**, and **NETWORK**. The current usable destination displays “In use”; a usable drive shows free space and its current folder. An unusable drive shows “Can't be used · Press OK to see why”. Up/Down move between destinations, OK opens the destination's actions, and Back closes the current chooser. When the saved drive is absent, recordings use this device until it returns. The footer under **Drive Not Listed?** says “Recordings you already have stay where they are. Use Move To in Recordings to move them.”

| ID | Option | Description on screen | Action and condition |
|---|---|---|---|
| SET-REC-13 | [Saved folder] | A folder you picked · Other apps and computers can see it; In use on the active folder | In the drive dialog, selects the previously chosen folder. |
| SET-REC-14 | App's Own Folder | Hidden away · Deleted if the app is uninstalled | Selects the drive's app-managed folder. |
| SET-REC-15 | Choose a Folder… | — | No remembered folders; opens the folder picker. |
| SET-REC-16 | Choose a Different Folder… | — | A remembered folder exists; opens the folder picker. |
| SET-REC-17 | Forget "[folder]" | — | Removes the remembered folder from the chooser. |
| SET-REC-18 | Network Folder | NAS or computer · Not set up | No share configured; opens the setup form. |
| SET-REC-19 | Use the Network Folder | New recordings go to [share] | A share is configured; sends new recordings there. |
| SET-REC-20 | Change Network Folder… | Pick a different computer, NAS or shared folder | Opens the setup form for a configured share. |
| SET-REC-21 | Remove Network Folder | Back to how it was before it was set up | Removes the configuration; if it was in use, recordings return to This device. |
| SET-REC-22 | ✓  Save Recordings Here | — | In a drive folder; selects it only after a successful write check. |
| SET-REC-23 | ＋  New Folder "[name]" | — | In a drive folder, creates the suggested subfolder and opens it. |
| SET-REC-24 | ‹  Back | — | In the folder browser, goes up to the parent; from the drive root goes back to the drive list. |

The folder browser starts at **Choose a Folder**. Its no-drive state reads “No drives found. Check the drive is plugged in and shows in the box's own Storage settings.” A failed write says “This box won't let the app save in this folder. Try another folder, or another drive. An NTFS drive may need formatting as exFAT.” The 560 dp drive and network dialogs request focus after 80 ms. Selecting a new destination doesn't move existing recordings.

The manual **Network Folder** form opens with the controls below. **Test and Save** checks access and writeability before choosing the destination. While it checks, the form says “Checking the folder…” and disables its action buttons. A failed write to local preferences says “Couldn't save it on this device. Try again.”

| ID | Option | Action and condition |
|---|---|---|
| SET-REC-25 | Find on Network | Opens network discovery instead of typing an address. |
| SET-REC-26 | Home address | Required shared-folder address, used on the home network. |
| SET-REC-27 | Away address (optional) | Alternate address for the same shared folder. |
| SET-REC-28 | Username | Share username; may be left empty for guest access. |
| SET-REC-29 | Password | Share password, masked. |
| SET-REC-30 | Cancel | Leaves the form without saving. |
| SET-REC-31 | Remove | Removes the saved share; shown only when editing an existing share. |
| SET-REC-32 | Save Anyway | Keeps a valid configuration after a connection test failed. |
| SET-REC-33 | Test and Save | Tests the entered share and saves it on success. |

**Find on Network** starts discovery immediately. Its status reads “Searching your home network…” until results arrive. With results it says “Pick the computer or NAS to save recordings on.” With no network it says “This TV isn't on a home network (Wi-Fi or Ethernet), so there's nothing to search.” An empty completed scan displays “Nothing found. Check the computer or NAS is turned on, on the same network, and has file sharing turned on, then search again. Or type its address.” If the VPN can interfere, it adds “This box's VPN is on, so some computers may not show up. If yours isn't listed, type its address instead.”

| ID | Option | Action and condition |
|---|---|---|
| SET-REC-34 | Type the Address Instead | First discovery row; returns to the manual form. Also shown when share listing is empty, in which case the discovered computer's address is prefilled. |
| SET-REC-35 | [Computer or NAS] | Opens sign-in. Uses the computer name when known, with address below it; otherwise uses the address as the title. Reopening the saved computer reuses its saved sign-in fields. |
| SET-REC-36 | Back | Goes to the previous step. In subfolders goes up one level; in the drive root goes back to shared folders. Ignored while a check is running. |
| SET-REC-37 | Search Again | Runs discovery again; disabled during a scan. |
| SET-REC-38 | Username | In discovered-computer sign-in; edits the username. |
| SET-REC-39 | Password | In discovered-computer sign-in; edits the masked password. |
| SET-REC-40 | Show Shared Folders | Signs in and reads shares; says “Signing in…” until done. A successful empty list says “No shared folders were found. Share a folder on that computer or NAS, or type its address and the shared folder's name.” |
| SET-REC-41 | [Shared folder] | Shows the share's remark if provided. OK browses that share's root. |
| SET-REC-42 | Use This Folder | Shows the current folder beneath the label. Returns to the manual form with its address and starts Test and Save. |
| SET-REC-43 | New Folder… | Enables once folder loading is done; opens an empty name field. |
| SET-REC-44 | [Subfolder] | Opens the named folder. Hidden names starting with a dot are omitted; the remainder are sorted without regard to case. Shows “Loading folders…” while loading. |
| SET-REC-45 | New Folder Name | Text field above “It's made inside [folder].” |
| SET-REC-46 | Cancel | Closes the new-folder form without creating; returns to the current folder. |
| SET-REC-47 | Create | Trims whitespace and leading/trailing slashes, rejects empty names, `.` and `..`, or forbidden characters. Invalid names show “Type a folder name without \\ / : * ? \" < > or &#124;”. Success enters the new folder; a server error stays in the form. |

Each step and the new-folder form request first-item focus after 80 ms. Connection and folder failures stay in the dialog with a status error. While testing an existing VPN route, the dialog can say “Letting the folder past the VPN (it reconnects), then checking…”; it waits up to 20 seconds for the VPN. Successful manual tests say “It works: [size] free.” or “It works.” before saving. Closing without saving restores the VPN's handling of the saved folder.
- **Network Folder Location:** The **Home** and **Away** rows show the configured address under each; OK requests that address, then closes the list. Failed save shows a notice and does not advance the selected value.
- **Start recording early**, **Keep recording after**, **Space to Use on This Device**, **Recording optimization**, and **Delete Recordings After:** The named choices above are in display order; OK stores the selected value, Back dismisses. Recording optimization repeats the explanatory text under the title. Delete Recordings After adds “Recordings already older than this are deleted straight away. Ones marked Keep Forever (in a recording's menu), partly watched or still recording are never deleted.”
- **Delete Old Recordings?** Opens only when changing from Stop recording to Delete oldest. “When space runs low, the oldest recordings on that drive will be deleted to make room for new ones.” **Turn on** changes the rule, **Cancel** or Back leaves it unchanged. Changing back to Stop recording doesn't ask.

Code: `LiveTvSettingsContent.kt` → recording child dialogs; `ui/screens/settings/RecordingPlaceDialogs.kt`, `NetworkFolderDialog.kt`, `DriveFolderDialog.kt`.

## Downloads

Screenshot: `tv-settings-downloads.jpg`. Subtitle: “Where every download is saved, and its quality”. The “Where they save” group requires an active download profile for its rows. “Quality” appears for enabled NuTube or for enabled Music with a Music session. OK opens the focused picker. Back dismisses without saving, except when a choice has already been committed.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-DL-01 | Movies & TV | On Demand, add-ons and debrid | **Not chosen yet**; select a writable folder | Movie download folder, `VodDownloads` by profile | Download profile available | Changes where new film and episode downloads are written. | this device only |
| SET-DL-02 | NuTube videos | Same as Movies & TV unless you pick a folder | **Same as Downloads**, Own folder | Video folder override, `VodDownloads` by profile | Download profile and NuTube enabled in a build with video support | Sends new video files to a separate directory or the shared download directory. | this device only |
| SET-DL-03 | Music | Albums get their own folder: Artist - Album | **Same as Downloads**, Own folder | Song folder override, `VodDownloads` by profile | Download profile and Music enabled | Changes the destination for new song and album files. | this device only |
| SET-DL-04 | NuTube video quality | Ask each time shows the sizes before saving | **Ask each time**, Up to 2160p, Up to 1440p, Up to 1080p, Up to 720p, Up to 480p, Up to 360p | `height`, `nutube_downloads` | NuTube enabled in a build with video support | Either opens the quality-and-size chooser or picks the highest available resolution at or below the cap. | this device only |
| SET-DL-05 | Song quality | Higher uses more space · for new downloads | Low · about 96 kbps, Medium · about 192 kbps, **High · best available** | `download_quality`, `MusicSettingsStore` | Music enabled and a Music session available | Sets requested quality for new downloads, not existing audio. | Music settings sharing / Drive backup |
| SET-DL-06 | Show Download button | On a movie's page. Turn it off so nobody starts a download by accident | Off / **On** | `show_download_button`, Live TV preferences | Always | Hides or shows the download button on movie details. | Drive backup |
| SET-DL-07 | Google Drive | Upload downloaded songs from Music › Local | Open Music Local | No setting | Music enabled and a Music session available | Opens the local library, where song uploads are managed. | this device only |

Code: `DownloadsSettingsContent.kt` → `DownloadsSettingsContent`; `livetv/ondemand/PlaylistDownloadFolderPicker.kt` → `PlaylistDownloadFolderPicker`; `livetv/ondemand/VodDownloads.kt`; `optional-videos/kotlin/com/nuvio/tv/youtube/NuTubeDownloads.kt` → `VideoFolderSetting`, `NuTubeDownloadQuality.pick`; `music-tv/kotlin/com/nuvio/tv/music/MusicSettings.kt` → `MusicSettingsStore`.

### Download destination dialogs

The video and song destination dialogs show the common folder name next to the first choice and the current override next to the second. Picking the first clears the override, but asks for the common folder if it hasn't been set. The second opens a folder picker and updates the override only after the chosen directory passes the write test.

**Download folder** says “Choose where to save new movies and episodes.” The same chooser is reused with different title and subtitle for folder overrides. Back dismisses the chooser; Back from the built-in drive list returns to its menu. Choices are disabled while being saved.

| ID | Option | Description on screen | Action and condition |
|---|---|---|---|
| SET-DL-08 | Choose folder | — | Opens Android's local-only folder chooser. On selection, keeps the granted read and write permissions and checks the folder before saving. Exiting Android's chooser without selecting leaves the prior destination. |
| SET-DL-09 | Browse drives | Internal storage, SD card or USB drive | Only on a supported device. Opens the built-in drive list. If file access isn't granted, opens Android settings and checks when the app resumes. |
| SET-DL-10 | [Network folder] | Use your Network Folder for downloads. Set it up under Live TV & extras › Recordings & downloads. | Only when a configured share is available. Tests and saves the network destination. |
| SET-DL-11 | [Drive name and free space] | Hidden away · Deleted if the app is uninstalled | Per usable local drive. Selects its app-managed folder without requiring a system folder permission. |
| SET-DL-12 | Save downloads here | — | In the drive browser; uses the displayed folder after a successful write check. |

No Android picker: “Use Browse drives on this TV.” when the built-in browser is supported, otherwise “This TV does not provide a folder picker.” No permission after selection: “The device didn't grant access. Choose a writable folder.” No file access after returning from settings: “Allow file access to browse attached drives.” Can't open settings: “This TV didn't open file access settings.” Failed destination write check: “Couldn't write to this folder. Reconnect the drive or choose another folder.” These errors replace the menu subtitle and leave the prior destination unchanged. Code: `PlaylistDownloadFolderPicker.kt` → `PlaylistDownloadFolderPicker`, `save`; `DriveFolderDialog.kt`; `NuTubeDownloads.kt` → `VideoFolderSetting`.

## Still to check

- SET-REC-02–04 — Verify every address and storage validation message, then trace the buffer size fallback and backup exporter.
- SET-REC-08–12 — Number the choices individually and verify the retention confirmation focus.
- SET-REC-26, SET-REC-27, SET-REC-33 — Verify address-field hints, invalid-address copy, and mapped share errors.
- SET-DL-02–05 — Verify exact override actions, quality labels, and focus for each renderer.
