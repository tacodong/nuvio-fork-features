# NuTube, Music and VPN — Roku

Source `138f8e39` for NuTube, `2d45650b` for the rest. There is no separate Music or VPN app route. Signed-out NuTube was checked on a Roku Ultra. The sign-in shows its code there, but the account's pages and actions haven't been tried with a real account. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### MEDIA-01 NuTube feed, search, account and item menu

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-01A | Different | Tabs: Home, Subscriptions, History, Playlists, Live, Music, Gaming, News and Sports. Signed in, Home is the account's own. Signed out, it has “Recently watched”, new videos from followed channels and public rows. | `components/views/NuTubeScreen.brs` (`NuS_Tab`, `NuS_Home`) |
| MEDIA-01B | Different | Signed in, the Subscriptions tab has a row of channels above the newest videos; there is no split view. Signed out, up to 40 channels can be followed on this Roku. | `components/views/NuTubeScreen.brs` (`NuS_Home`), `components/NuTubeUi.brs` (`NuTube_Follow`) |
| MEDIA-01C | Different | “Search” lists recent searches, then opens the Roku keyboard. No suggestions while typing. The keyboard shows Chinese as boxes, but searches with it. | `components/NuTubeUi.brs` (`NuTube_SearchSheet`, `NuTube_Keyboard`) |
| MEDIA-01D | Different | “Clear recent searches” is in the search menu; there is no clear button for the text. | `components/NuTubeUi.brs` (`NuTube_SearchSheet`) |
| MEDIA-01E | Different | “All”, “Videos”, “Channels”, “Playlists” and “Live” are search filters. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`) |
| MEDIA-01F | Different | “Sign in” at the end of the tabs opens a panel with a code and a QR code for a phone. One account per profile; it stays on the Roku. | `components/NuTubeUi.brs` (`NuTube_SignIn`), `components/tasks/NuTubeTask.brs` (`NuT_SignIn`) |
| MEDIA-01G | Different | The account's name replaces “Sign in”. Its menu only has “Sign out”; there is no choice between accounts. | `components/NuTubeUi.brs` (`NuTube_AccountSheet`) |
| MEDIA-01H | Different | “Settings” at the end of the tabs opens Live TV & extras, where Music & NuTube is. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_Section`) |
| MEDIA-01I | Missing | No pinned playlists on NuTube Home. | `components/views/NuTubeScreen.brs` (`NuS_Home`) |
| MEDIA-01J | Different | `*` on a video then “Go to the channel”. OK on a channel result also opens it. | `components/NuTubeUi.brs` (`NuTube_CardSheet`, `NuTube_OpenChannel`), `components/views/NuTubeScreen.brs` (`onSelected`) |
| MEDIA-01K | Missing | No video download in the item sheet. | `components/NuTubeUi.brs` (`NuTube_CardSheet`) |
| MEDIA-01L | Different | OK on a playlist result opens its videos. The playlist page has “Play all”. | `components/views/NuTubeScreen.brs` (`onSelected`, `NuS_ChipList`) |
| MEDIA-01M–MEDIA-01O | Missing | No playlist pin, unpin or delete in NuTube. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/views/NuTubeScreen.brs` (`NuS_ChipList`) |
| MEDIA-01P | Different | “Subscribe” on the channel page and in the `*` menu when signed in; “Follow on this Roku” otherwise. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_FollowItem`) |
| MEDIA-01Q | Different | “Unsubscribe”, or “Unfollow” without an account. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_FollowItem`) |
| MEDIA-01R, MEDIA-01T–MEDIA-01W | Different | `*` on a video, “Save to a playlist”: a menu of the account's lists with a check on those that have the video, and “New playlist”, which asks for a name. | `components/NuTubeUi.brs` (`NuTube_ListsSheet`, `NuTube_Do`) |
| MEDIA-01S | Missing | The lists are a menu of their own, so there is nothing to collapse. | `components/NuTubeUi.brs` (`NuTube_ListsSheet`) |
| MEDIA-01X | Different | `*`, “Don't show this channel”. Kept on this Roku; Settings can show it again. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/views/NuTubeScreen.brs` (`NuS_Blocked`) |
| MEDIA-01Y | Missing | No “Not interested” action. | `components/NuTubeUi.brs` (`NuTube_CardSheet`) |
| MEDIA-01Z | Different | “Close” dismisses the `*` options sheet. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/Sheet.brs` (`Sheet_Close`) |

### MEDIA-02 NuTube video player and sheets

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-02A | Different | Channel name under the video title. Up opens the options, with “Go to the channel”. Roku keeps `*` for its own menu during a full-screen video. | `components/views/NuTubePlayer.brs` (`NuP_Names`, `onKeyEvent`), `components/NuTubeUi.brs` (`NuTube_PlayerSheet`) |
| MEDIA-02B, MEDIA-02C | Different | “Description” opens a panel on the right while the video goes on. “Subscribe” is in the same options, or “Follow” without an account. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`), `components/views/NuTubePlayer.brs` (`NuP_OpenText`) |
| MEDIA-02D | Different | Left or Replay seeks back 10 s; Rewind seeks back 60 s. | `components/views/NuTubePlayer.brs` (`onKeyEvent`, `NuP_Move`) |
| MEDIA-02E | Different | “Previous video” in the options, once another one was watched. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`), `components/views/NuTubePlayer.brs` (`NuP_Remember`) |
| MEDIA-02F | Different | OK or Play toggles playback when not confirming a seek or retry. There is no focusable Play/Pause button. | `components/views/NuTubePlayer.brs` (`onKeyEvent`) |
| MEDIA-02G | Different | Down opens Up next or Related; OK picks a video. Queue advances when a video ends. | `components/views/NuTubePlayer.brs` (`NuP_OpenList`, `onListSelected`, `NuP_Ended`) |
| MEDIA-02H | Different | Right moves forward 30 s; Fast Forward moves 60 s. | `components/views/NuTubePlayer.brs` (`onKeyEvent`, `NuP_Move`) |
| MEDIA-02I, MEDIA-02M, MEDIA-02O | Missing | No go-live, live chat or download. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`) |
| MEDIA-02J, MEDIA-02K | Different | “Like”, “Dislike” and “Remove my rating” when signed in. No counts, and the current rating isn't marked. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`) |
| MEDIA-02L | Different | “Comments” opens the top comments as text in a panel on the right. | `components/views/NuTubePlayer.brs` (`NuP_OpenText`) |
| MEDIA-02N | Different | “Save to a playlist” when signed in. | `components/NuTubeUi.brs` (`NuTube_ListsSheet`) |
| MEDIA-02P | Different | Up → “Subtitles” shows Off and available captions; custom caption text is up to 1500 px wide and three lines. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`, `NuTube_CaptionSheet`), `components/views/NuTubePlayer.xml` |
| MEDIA-02Q | Different | Up opens an options sheet, including sponsor skip and a retry with another video version. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`), `components/views/NuTubePlayer.brs` (`onKeyEvent`) |
| MEDIA-02R | Different | “Audio” when a video has more than one sound. The original is the default. | `components/NuTubeUi.brs` (`NuTube_Sheet`), `components/NuTubeAccount.brs` (`Nu_Versions`) |
| MEDIA-02S | Different | Automatic, or at most 2160p down to 360p. A choice reopens the video in its place and is kept for the next ones. | `components/NuTubeUi.brs` (`NuTube_QualitySheet`) |
| MEDIA-02T, MEDIA-02V | Missing | No speed or chat style. | `components/NuTubeUi.brs` (`NuTube_PlayerSheet`) |
| MEDIA-02U | Different | “Chapters”, read from the times in the description. | `components/NuTubeUi.brs` (`NuTube_Sheet`), `components/NuTubeAccount.brs` (`Nu_Chapters`) |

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
