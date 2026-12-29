# NuTube, Music and VPN — Roku

Source `2d45650b` (`codex/page-layouts`). NuTube is present in code; there is no separate Music or VPN app route. None of these surfaces was on the supplied screenshot list. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### MEDIA-01 NuTube feed, search, account and item menu

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-01A | Different | NuTube opens to a home without sign-in with “Recently watched”, “New videos from your channels” and “Channels you follow” rows when populated. Up from a row returns to the header. | `components/views/NuTubeScreen.brs` (`NuS_Home`, `onKeyEvent`) |
| MEDIA-01B | Different | Followed channels and their new videos are local Home rows, not an account Subscriptions tab. The app stores at most 40 follows. | `components/views/NuTubeScreen.brs` (`NuS_Home`), `components/NuTubeUi.brs` (`NuTube_Follow`) |
| MEDIA-01C | Different | “Search” opens the native keyboard; recent searches are chips on Home. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`, `NuS_ChipPressed`), `components/NuTubeUi.brs` (`onNuTubeEvent`, `NuTube_Keyboard`) |
| MEDIA-01D | Different | `*` can clear recent searches; no dedicated clear-query chip in search results. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/views/NuTubeScreen.brs` (`NuS_ChipList`) |
| MEDIA-01E | Different | “All”, “Videos”, “Channels”, “Playlists” and “Live” are search filters. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`) |
| MEDIA-01F, MEDIA-01G | Missing | NuTube is unsigned-in: no account chooser or sign-in action. | `components/views/NuTubeScreen.brs` (`NuS_Home`, `NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_Section`) |
| MEDIA-01H | Different | Settings controls menu visibility, H.264-only mode, history and sponsor skipping; no NuTube account settings route. | `components/NuTubeUi.brs` (`NuTube_Section`), `components/Settings.brs` (`Settings_Model`) |
| MEDIA-01I | Missing | No pinned playlists on NuTube Home. | `components/views/NuTubeScreen.brs` (`NuS_Home`) |
| MEDIA-01J | Different | `*` on a video then “Go to the channel”. OK on a channel result also opens it. | `components/NuTubeUi.brs` (`NuTube_CardSheet`, `NuTube_OpenChannel`), `components/views/NuTubeScreen.brs` (`onSelected`) |
| MEDIA-01K | Missing | No video download in the item sheet. | `components/NuTubeUi.brs` (`NuTube_CardSheet`) |
| MEDIA-01L | Different | OK on a playlist result opens its videos. The playlist page has “Play all”. | `components/views/NuTubeScreen.brs` (`onSelected`, `NuS_ChipList`) |
| MEDIA-01M–MEDIA-01O | Missing | No playlist pin, unpin or delete in NuTube. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/views/NuTubeScreen.brs` (`NuS_ChipList`) |
| MEDIA-01P | Different | “Follow on this Roku” is local, not an account subscription. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_Follow`) |
| MEDIA-01Q | Different | “Unfollow” removes that local follow. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_Follow`) |
| MEDIA-01R–MEDIA-01W | Missing | No personal playlist editor, save-to-list picker or hide-playlists action. Roku browses returned playlists only. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`, `onSelected`), `components/NuTubeUi.brs` (`NuTube_CardSheet`) |
| MEDIA-01X, MEDIA-01Y | Missing | No block-channel or Not interested action. | `components/NuTubeUi.brs` (`NuTube_CardSheet`) |
| MEDIA-01Z | Different | “Close” dismisses the `*` options sheet. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/Sheet.brs` (`Sheet_Close`) |

### MEDIA-02 NuTube video player and sheets

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-02A | Different | Channel name on a 1100 px label under the video title; `*` offers “Go to the channel”. | `components/views/NuTubePlayer.brs` (`NuP_Names`), `components/views/NuTubePlayer.xml`, `components/NuTubeUi.brs` (`NuTube_PlayerSheet`) |
| MEDIA-02B, MEDIA-02C | Missing | No description or Subscribe in the video player; local follow is on the channel page. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`), `components/views/NuTubeScreen.brs` (`NuS_ChipList`) |
| MEDIA-02D | Different | Left or Replay seeks back 10 s; Rewind seeks back 60 s. | `components/views/NuTubePlayer.brs` (`onKeyEvent`, `NuP_Move`) |
| MEDIA-02E | Missing | No Previous control in the video player. | `components/views/NuTubePlayer.brs` (`onKeyEvent`) |
| MEDIA-02F | Different | OK or Play toggles playback when not confirming a seek or retry. There is no focusable Play/Pause button. | `components/views/NuTubePlayer.brs` (`onKeyEvent`) |
| MEDIA-02G | Different | Down opens Up next or Related; OK picks a video. Queue advances when a video ends. | `components/views/NuTubePlayer.brs` (`NuP_OpenList`, `onListSelected`, `NuP_Ended`) |
| MEDIA-02H | Different | Right moves forward 30 s; Fast Forward moves 60 s. | `components/views/NuTubePlayer.brs` (`onKeyEvent`, `NuP_Move`) |
| MEDIA-02I–MEDIA-02O | Missing | No Go live, reaction, comments, chat, playlist-save or download controls in the video player. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`), `components/views/NuTubePlayer.brs` (`onKeyEvent`, `NuP_Names`) |
| MEDIA-02P | Different | `*` → “Subtitles” shows Off and available captions; custom caption text is up to 1500 px wide and three lines. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`, `NuTube_CaptionSheet`), `components/views/NuTubePlayer.xml` |
| MEDIA-02Q | Different | `*` opens a short options sheet, including sponsor skip and a retry with another video version. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`), `components/views/NuTubePlayer.brs` (`onKeyEvent`) |
| MEDIA-02R–MEDIA-02V | Missing | No player audio, manual quality, speed, chapter or chat style picker. H.264-only is a separate Settings option. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`, `NuTube_Section`) |

### MEDIA-03 NuTube download quality and location

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-03A–MEDIA-03D | Missing | No NuTube download quality or save-folder actions. | `components/NuTubeUi.brs` (`NuTube_CardSheet`, `NuTube_PlayerSheet`) |

### MEDIA-04 Full Music browser, player and source screens

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04A–MEDIA-04O | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04HOME Home

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04HOME-01–MEDIA-04HOME-11 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04DISC Discover

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04DISC-01–MEDIA-04DISC-03 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04EXP Explore

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04EXP-01–MEDIA-04EXP-04 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04LIB Library

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04LIB-01–MEDIA-04LIB-22 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04LOCAL Local

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04LOCAL-01–MEDIA-04LOCAL-12 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04SRCH Search

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04SRCH-01–MEDIA-04SRCH-11 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04DET Artist, album and playlist detail

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04DET-01–MEDIA-04DET-08 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04NOW Now Playing

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOW-01–MEDIA-04NOW-26 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04NOWQ Up Next

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOWQ-01 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04NOWL Lyrics and canvas

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOWL-01–MEDIA-04NOWL-03 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04NOWI Info

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOWI-01–MEDIA-04NOWI-06 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04PL Add to playlist

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04PL-01–MEDIA-04PL-03 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04VID Music video

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04VID-01–MEDIA-04VID-13 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04SET Music settings

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04SET-01–MEDIA-04SET-11 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04INT Music integrations

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04INT-01–MEDIA-04INT-13 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04ACCT YouTube Music account

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04ACCT-01–MEDIA-04ACCT-06 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04SRC Sources

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04SRC01–MEDIA-04SRC08 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04NAV Navidrome

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NAV01–MEDIA-04NAV17 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04DAV WebDAV

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04DAV01–MEDIA-04DAV13 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-04PTY Music Party

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04PTY01–MEDIA-04PTY11 | Missing | No full Music browser, player, downloads, Party, account or music sources. “Music and NuTube” settings lead only to NuTube controls. | `components/Settings.brs` (`Settings_Model`), `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-05 Basic Music files, queue, playlists and connection dialogs

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-05A–MEDIA-05AA | Missing | No basic Music browser or audio queue controls. | `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-06 Music Downloads

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-06A–MEDIA-06H | Missing | No Music Downloads route or job controls. | `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### MEDIA-07 VPN profiles, routing, credentials and import

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-07A–MEDIA-07N | Missing | No in-app VPN profile, import, credential or routing controls. | `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |
