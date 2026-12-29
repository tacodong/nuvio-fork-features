# Recordings and Downloads

Open Settings → Live TV & extras → Recordings for scheduled Live TV files. Downloads for Desktop media has its own settings; the shared Downloads preferences function also supplies the common Show Download button row. Click a row to open a picker. Escape leaves a picker without changing an unchosen option; the settings back arrow returns to headings. Screenshot slots: [`desktop-settings-recordings.jpg`](../images/desktop-settings-recordings.jpg), `desktop-settings-downloads.jpg`.

![Desktop: settings recordings](../images/desktop-settings-recordings.jpg)

## Recordings

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-REC-01 | Save Recordings To | Current destination | **Device storage**, detected storage choices | `phone_recording_storage`, device Live TV preferences | Always | Uses the chosen volume for new recordings. | this device only |
| SET-REC-08 | Start Recording Early | Recordings start this long before the show | 0, 1, **2**, 3, 5, 10, 15, 30 minutes | `record_pre_minutes`, Live TV preferences | Always | Pads the scheduled start. | Live TV setup sync / Drive backup |
| SET-REC-09 | Keep Recording After | Recordings keep going this long after the show | 0, 1, 2, 3, **5**, 10, 15, 30 minutes | `record_post_minutes`, Live TV preferences | Always | Pads the scheduled end. | Live TV setup sync / Drive backup |
| D-SET-REC-01 | Series episodes to keep | New series recordings keep only the newest episodes; older ones are deleted | **Keep all**, 1, 2, 3, 5, 10, 20 episodes | `record_series_keep`, Live TV preferences | Always | Limits completed episodes kept for a recording series. | Live TV setup sync / Drive backup |
| SET-REC-12 | Delete recordings after | Only on this computer, after you choose a limit. Keeps protected, unfinished and partially watched recordings; shared recordings are never removed. | **Never**, 3, 5, 7, 10, 14, or 30 days | `phone_recording_keep_days`, device Live TV preferences | Always | Runs age-based retention on finished and eligible local recordings. | this device only |
| SET-REC-10 | When storage runs low | Below 500 MB free, stop recording or make room | **Stop recording**, Delete the oldest recordings | `recording_space_rule`, Live TV preferences | Always | Deletes eligible older files to make room, or stops the recording instead. | Drive backup |
| SET-REC-11 | Recording optimization | Default help, or the current reason conversion is unavailable | **Off**, HEVC | `recording_optimization`, device Live TV preferences | Always; a missing encoder can prevent optimization later | Converts eligible new recordings to HEVC. | this device only |
| SET-GUIDE-07 | Show posters | — | Off / **On** | `show_posters`, Live TV preferences | Recordings, rather than Guide settings | Shows programme artwork where available. | Drive backup |

Save Recordings To shows each detected choice with free space, in a list up to 320 dp high. Click a choice to save, close and refresh storage. **Cancel** closes without changing it. The network and Android document-tree choices are not offered in normal Desktop setup. Network Folder, Network Folder Location and Space to Use on This Device are not Desktop recorder rows because the platform reports network recording unavailable. The three Android TV commercial rows are also absent: `RecordingCommercialPlatform.available()` returns false on Desktop. Code: `LiveTvSettingsPage.kt` → `Recordings`, `RecordPre`, `RecordPost`, `RecordKeep`, `RecordRetentionDays`, `RecordOptimization`, `RecordSpaceRule`; `RecordingStorageDialogs.kt` → `RecordingStorageSettingsRow`; `RecordingPlatform.desktop.kt`, `NetworkLibraryPlatform.desktop.kt`, `RecordingCommercialPlatform.desktop.kt`; `RecordingRetention.kt`.

## Downloads

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-DL-06 | Show Download button | — | Off / **On** | `show_download_button`, Live TV preferences | Shared Downloads settings | Shows the download action on eligible items. | Drive backup |
| SET-DL-03 | Music | Default music folder on this PC, or chosen folder | **Default music folder on this PC**; Choose folder; Use default | Music library destination, Desktop music shelf | Desktop media destination dialog; Use default appears after choosing a folder | Sets where new Music downloads go without moving old files. | this device only |
| SET-DL-05 | Online Music download quality | Audio bitrate used when saving tracks from online Music | Low (~96 kbps), Medium (~192 kbps), **High (Best available)** | `music_download_quality_[profile]`, Desktop media preferences | Music destination options | Selects a bitrate before saving an online track. | this device only |
| D-SET-DL-01 | Wi-Fi / unmetered downloads only | — | **Off** / On | `music_wifi_only_downloads_[profile]`, Desktop media preferences | Music destination options | Prevents online Music downloads on an ineligible connection. | this device only |
| D-SET-DL-02 | Navidrome download quality | New Navidrome downloads use the selected quality | Original, Low · 96 kbps, Medium · 192 kbps, High · 320 kbps | Music library quality, Desktop music shelf | Music destination options | Selects the transcode requested for new server downloads. | this device only |

The Music folder picker uses the system folder dialog. Cancel leaves the folder as-is; failure reports “Could not open the folder picker” and gives **Dismiss**. Android's folder, quality, connection and Drive backup injections into `downloadsSettingsContent` are not installed on Desktop; the common playlist download picker returns null. This does not remove the separate Desktop media destination controls. Code: `DownloadsSettings.kt` → `downloadsSettingsContent`; `PlaylistDownloadFolderPicker.desktop.kt`; `WindowsDownloads.kt` → `MusicDestination`, `LibraryMessage`; `DeskSettings.kt`; `WindowsOnlineMusicDownloads.kt`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-REC-02 | Network Folder | The network recording backend is unavailable; neither setup nor its child screens appear (SET-REC-18–21, SET-REC-25–47). |
| SET-REC-03 | Network Folder Location | No Home/Away address switch in Recordings settings. |
| SET-REC-04 | Space to Use on This Device | No corresponding disk-space cap picker. |
| SET-REC-05 | Show Skip commercials button (BETA) | Commercial detection is unavailable; the row is hidden. |
| SET-REC-06 | Detect commercials on this device (BETA) | Commercial detection is unavailable; the row is hidden. |
| SET-REC-07 | Auto-skip commercials (BETA) | Commercial detection is unavailable; the row is hidden. |
| SET-REC-13 | [Saved folder] | Desktop uses a volume picker, not the Android per-drive folder browser (SET-REC-13–17, SET-REC-22–24). |
| SET-DL-01 | Movies & TV | The Android destination row does not render through Desktop's download settings hook. |
| SET-DL-02 | NuTube videos | No Android-style NuTube destination override in the Desktop Downloads heading. |
| SET-DL-04 | NuTube video quality | No Android video-download quality row in Desktop Downloads. |
| SET-DL-07 | Google Drive | No Music Local upload shortcut in Desktop Downloads. |
| SET-DL-08 | Choose folder | No Android folder chooser or its drive/permission alternatives in Desktop Downloads (SET-DL-08–12). |

## Still to check

- SET-REC-01 — Verify volume picker labels and write failures by platform.
- SET-REC-08–12, D-SET-REC-01 — Number padding and retention choices; verify explicit backup and confirmed-retention rules.
- SET-DL-03, SET-DL-05, D-SET-DL-01, D-SET-DL-02 — Verify the rendered options, Windows-only conditions, and both download-quality store fallbacks.
