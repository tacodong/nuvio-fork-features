# NuTube, Music and VPN — Roku

Source `33844071` for NuTube search, `713d4b63` for the rest of NuTube, `7b7e942c` for Music, `2d45650b` for VPN. There is no separate VPN app route. Music was tried on a Roku Ultra; it uses YouTube Music, with the account from NuTube when there is one, and stops when you leave the app. Liking a song, saving it to a playlist and undoing both were tried there too; making a new playlist wasn't. For some seconds after a change YouTube still answers with the old playlists, so the app shows its own changes of the last ten minutes instead. NuTube was checked on a Roku Ultra, signed out and with a real account, including like, save and subscribe. “Not interested” and deleting a playlist were tried up to the last step only; the audio list was not tried. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### MEDIA-01 NuTube feed, search, account and item menu

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-01A | Different | Tabs: Home, Subscriptions, History, Playlists, Live, Music, Gaming, News and Sports. Signed in, Home is the account's own. Signed out, it has “Recently watched”, new videos from followed channels and public rows. | `components/views/NuTubeScreen.brs` (`NuS_Tab`, `NuS_Home`) |
| MEDIA-01B | Different | Signed in, Subscriptions has “All” and the channels with their pictures at the left, and four videos across beside them. The list keeps its width; Android TV’s closes to the pictures. Signed out, up to 40 channels can be followed on this Roku. | `components/views/NuTubeScreen.brs` (`NuS_Rail`), `components/views/NuTubeChannel.brs`, `components/NuTubeUi.brs` (`NuTube_Follow`) |
| MEDIA-01C | Different | “Search” opens a page with the Roku keyboard on the left and a list on the right: recent searches first, suggestions while typing. The keyboard shows Chinese as boxes, but searches with it. Voice typing was not tried. | `components/views/NuTubeFind.brs`, `components/NuTube.brs` (`Nu_Suggestions`) |
| MEDIA-01D | Different | “Clear search” beside “Search” once there is text. “Clear recent searches” is at the end of the recent searches. | `components/views/NuTubeFind.brs` |
| MEDIA-01E | Different | “All”, “Videos”, “Channels”, “Live” and “Playlists” are on a line of their own above the results. | `components/views/NuTubeScreen.brs` (`NuS_Extra`) |
| MEDIA-01F | Different | “Sign in” at the right of the top line opens a panel with a code and a QR code for a phone. One account per profile; it stays on the Roku. | `components/NuTubeUi.brs` (`NuTube_SignIn`), `components/tasks/NuTubeTask.brs` (`NuT_SignIn`) |
| MEDIA-01G | Different | The account's name replaces “Sign in”. Its menu only has “Sign out”; there is no choice between accounts. | `components/NuTubeUi.brs` (`NuTube_AccountSheet`) |
| MEDIA-01H | Different | The gear at the right of the top line opens Live TV & extras, where Music & NuTube is. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_Section`) |
| MEDIA-01I | Different | Pinned playlists are buttons under the top line, up to 12. | `components/views/NuTubeScreen.brs` (`NuS_Extra`) |
| MEDIA-01J | Different | `*` on a video then “Go to the channel”. OK on a channel result also opens it. | `components/NuTubeUi.brs` (`NuTube_CardSheet`, `NuTube_OpenChannel`), `components/views/NuTubeScreen.brs` (`onSelected`) |
| MEDIA-01K | Missing | No video download in the item sheet. | `components/NuTubeUi.brs` (`NuTube_CardSheet`) |
| MEDIA-01L | Different | OK on a playlist result opens its videos. The playlist page has “Play all”. | `components/views/NuTubeScreen.brs` (`onSelected`, `NuS_ChipList`) |
| MEDIA-01M–MEDIA-01O | Different | `*` on a playlist: “Pin to the NuTube page” or “Unpin”, kept on this Roku. “Delete playlist” is there for the account's lists and asks first. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/NuTubeStore.brs` (`NuSt_TogglePin`) |
| MEDIA-01P | Different | “Subscribe” on the channel page and in the `*` menu when signed in; “Follow on this Roku” otherwise. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_FollowItem`) |
| MEDIA-01Q | Different | “Unsubscribe”, or “Unfollow” without an account. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_FollowItem`) |
| MEDIA-01R, MEDIA-01T–MEDIA-01W | Different | `*` on a video, “Save to a playlist”: a menu of the account's lists with a check on those that have the video, and “New playlist”, which asks for a name. | `components/NuTubeUi.brs` (`NuTube_ListsSheet`, `NuTube_Do`) |
| MEDIA-01S | Missing | The lists are a menu of their own, so there is nothing to collapse. | `components/NuTubeUi.brs` (`NuTube_ListsSheet`) |
| MEDIA-01X | Different | `*`, “Don't show this channel”. Kept on this Roku; Settings can show it again. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/views/NuTubeScreen.brs` (`NuS_Blocked`) |
| MEDIA-01Y | Different | `*`, “Not interested”, on the account's own Home. YouTube sends the token only when its menu is opened, so the app asks for that menu first (`get_panel`). | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/tasks/NuTubeTask.brs` (`NuT_Do`) |
| MEDIA-01Z | Different | “Close” dismisses the `*` options sheet. | `components/NuTubeUi.brs` (`NuTube_CardSheet`), `components/Sheet.brs` (`Sheet_Close`) |

### MEDIA-02 NuTube video player and sheets

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-02A | Different | The title, channel, views and age are at the top left, live and quality at the top right. The channel’s picture is the first button and opens the channel. | `components/views/NuTubeBar.brs` (`NuB_Names`, `NuB_List`) |
| MEDIA-02B, MEDIA-02C | Different | “Description” and “Subscribe” are buttons at the left of the bar when signed in. “Details & comments” is in the gear. | `components/views/NuTubeBar.brs` (`NuB_List`), `components/views/NuTubeDrawer.brs` (`NuK_Details`) |
| MEDIA-02D | Different | Button on the bar. Left with the bar hidden, Rewind and Replay do the same. Presses add up in a tag at the right. | `components/views/NuTubeBar.brs` (`NuB_List`, `NuB_Tag`), `components/views/NuTubePlayer.brs` (`NuP_Jump`) |
| MEDIA-02E | Different | Button on the bar once another video was watched. | `components/views/NuTubeBar.brs` (`NuB_List`) |
| MEDIA-02F | Different | First button on the bar. The remote's Play key works everywhere in the player. | `components/views/NuTubeBar.brs` (`NuB_List`), `components/views/NuTubePlayer.brs` (`NuP_Toggle`) |
| MEDIA-02G | Different | Button on the bar: the rest of a playlist, else a related video. Down opens a strip of the next videos. A card counts down the last 12 s; “Play the next video” in Settings turns that off for related videos. | `components/views/NuTubeBar.brs` (`NuB_Suggestions`, `NuB_Coming`), `components/views/NuTubePlayer.brs` (`NuP_NextItem`) |
| MEDIA-02H | Different | Button on the bar. Right with the bar hidden and Fast Forward do the same. | `components/views/NuTubePlayer.brs` (`NuP_Jump`) |
| MEDIA-02I, MEDIA-02O | Missing | No go-live or download. | `components/views/NuTubeBar.brs` (`NuB_List`) |
| MEDIA-02M | Different | “Live chat” on the bar of a live video. The messages are over the picture and move aside for the bar. | `components/views/NuTubeChat.brs`, `components/tasks/NuTubeTask.brs` (`NuT_Chat`) |
| MEDIA-02J, MEDIA-02K | Different | Buttons at the right of the bar when signed in; the chosen one has the accent color. The number of likes is in the button’s name. | `components/views/NuTubeBar.brs` (`NuB_List`) |
| MEDIA-02L | Different | Button on the bar: top or newest, more while scrolling, OK opens the replies. A comment can’t be liked. | `components/views/NuTubeDrawer.brs` (`NuK_Comments`, `NuK_Replies`), `components/NuTubeWatch.brs` (`Nu_Thread`) |
| MEDIA-02N | Different | Button on the bar when signed in, with checks and “New playlist”. | `components/views/NuTubeDrawer.brs` (`NuK_Lists`) |
| MEDIA-02P | Different | Button on the bar opens a drawer: Off, then the app's language, English and the rest. Custom caption text is up to 1500 px wide and three lines. | `components/views/NuTubeDrawer.brs` (`NuK_Captions`) |
| MEDIA-02Q | Different | The gear has Quality, Speed, Audio, Chapters and Loop, each with its current value; Back returns to it. | `components/views/NuTubeDrawer.brs` (`NuK_Settings`, `NuK_SetItems`) |
| MEDIA-02R | Different | In the gear when a video has more than one sound. The original is the default. | `components/views/NuTubeDrawer.brs` (`NuK_Audio`) |
| MEDIA-02S | Different | In the gear: Automatic, or at most what the video has, down to 360p. A choice reopens the video in its place and is kept for the next ones. | `components/views/NuTubeDrawer.brs` (`NuK_Quality`) |
| MEDIA-02T | Different | In the gear, with the same speeds. The Roku only takes a speed before a video starts, so it reopens in its place. | `components/views/NuTubeDrawer.brs` (`NuK_Speed`), `components/views/NuTubePlayer.brs` (`NuP_Open`) |
| MEDIA-02V | Different | In the gear of a live video: position, size, text and name color, background. | `components/views/NuTubeDrawer.brs` (`NuK_ChatItems`) |
| MEDIA-02U | Different | In the gear, YouTube’s own or read from the description. They also show as gaps on the line. | `components/views/NuTubeDrawer.brs` (`NuK_Chapters`), `components/NuTubeWatch.brs` (`Nu_ChapterList`) |

### MEDIA-03 NuTube download quality and location

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-03A–MEDIA-03D | Missing | No NuTube download quality or save-folder actions. | `components/NuTubeUi.brs` (`NuTube_CardSheet`) |

### MEDIA-04 Full Music browser, player and source screens

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04A | Different | YouTube Music’s own rows, under a featured item with its record. | `components/views/MusicScreen.brs` |
| MEDIA-04F, MEDIA-04G | Different | Search and Now Playing, for YouTube Music only. | `components/views/MusicScreen.brs`, `components/views/MusicNow.brs` |
| MEDIA-04L | Different | The gear opens the app’s Settings at Live TV & extras. | `components/MusicUi.brs` |
| MEDIA-04C | Different | Moods, genres, new releases and charts of YouTube Music. | `components/views/MusicBrowseUi.brs` |
| MEDIA-04D | Different | Needs the NuTube sign-in; without it, the page offers to sign in. | `components/views/MusicBrowseUi.brs` |
| MEDIA-04O | Different | Music has no account of its own: it uses NuTube’s. | `components/MusicUi.brs` |
| MEDIA-04B, MEDIA-04E, MEDIA-04H, MEDIA-04I, MEDIA-04J, MEDIA-04K, MEDIA-04M, MEDIA-04N | Missing | No Discover, local files, other sources, downloads or Party. | `components/MusicUi.brs` |

### MEDIA-04HOME Home

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04HOME-01–MEDIA-04HOME-03 | Different | One featured item from the first row, with “Play” or “Open”, and “Details” for a song with an album. | `components/views/MusicScreen.brs` |
| MEDIA-04HOME-05 | Different | Up to 24 songs, albums and playlists, for this profile on this Roku. | `components/MusicStore.brs` |
| MEDIA-04HOME-11 | Different | YouTube Music’s rows as cards. | `components/views/MusicScreen.brs` |
| MEDIA-04HOME-04, MEDIA-04HOME-06–MEDIA-04HOME-10 | Missing | No picks or mixes; your playlists are in Library. | `components/views/MusicScreen.brs` |

### MEDIA-04DISC Discover

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04DISC-01–MEDIA-04DISC-03 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04EXP Explore

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04EXP-01 | Different | Tiles in YouTube’s color, darkened so the name can be read, four to a row. | `components/views/MusicBrowseUi.brs` |
| MEDIA-04EXP-02, MEDIA-04EXP-03 | Different | Rows below the moods and genres. | `components/views/MusicBrowseUi.brs` |
| MEDIA-04EXP-04 | Different | The remote’s Back; no arrow. | `components/views/MusicScreen.brs` |

### MEDIA-04LIB Library

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04LIB-01–MEDIA-04LIB-04 | Different | The same four tabs, from the YouTube account. | `components/views/MusicBrowseUi.brs` |
| MEDIA-04LIB-09 | Different | “Liked Music”, first in Playlists, without a count. | `components/views/MusicBrowseUi.brs` |
| MEDIA-04LIB-12, MEDIA-04LIB-13, MEDIA-04LIB-15 | Different | A card opens the list, which has “Play” and “Shuffle”. | `components/views/MusicScreen.brs` |
| MEDIA-04LIB-05–MEDIA-04LIB-08, MEDIA-04LIB-10, MEDIA-04LIB-11, MEDIA-04LIB-14, MEDIA-04LIB-16–MEDIA-04LIB-22 | Missing | No sorting, list view, history, downloads, filters or deleting. A new playlist is made from a song’s menu. | `components/views/MusicBrowseUi.brs` |

### MEDIA-04LOCAL Local

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04LOCAL-01–MEDIA-04LOCAL-12 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04SRCH Search

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04SRCH-01, MEDIA-04SRCH-02 | Different | A page with the Roku keyboard at the left, recent searches and suggestions at the right. | `components/views/NuTubeFind.brs` |
| MEDIA-04SRCH-03–MEDIA-04SRCH-09, MEDIA-04SRCH-11 | Different | The same filters; songs are lines and the rest are cards. | `components/views/MusicScreen.brs` |
| MEDIA-04SRCH-10 | Missing | No “Show all”; the filters do the same. | `components/views/MusicScreen.brs` |

### MEDIA-04DET Artist, album and playlist detail

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04DET-01 | Different | The remote’s Back; no arrow. | `components/views/MusicScreen.brs` |
| MEDIA-04DET-02, MEDIA-04DET-06–MEDIA-04DET-08 | Different | “Play” and “Shuffle”, numbered songs, and an artist’s rows. Right on a song opens its menu, because Roku keeps `*` for itself while music plays. | `components/views/MusicScreen.brs` |
| MEDIA-04DET-03–MEDIA-04DET-05 | Missing | No downloads: Roku apps can’t keep media files. | `components/views/MusicScreen.brs` |

### MEDIA-04NOW Now Playing

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOW-01, MEDIA-04NOW-09, MEDIA-04NOW-10 | Different | Back closes it and the music goes on. Artist and album are links. | `components/views/MusicNow.brs` |
| MEDIA-04NOW-14–MEDIA-04NOW-17, MEDIA-04NOW-19–MEDIA-04NOW-22 | Different | The same buttons. The remote’s Play works on every page; fast forward and rewind change the song inside Music. | `components/views/MusicNow.brs`, `components/views/MusicPlayer.brs` |
| MEDIA-04NOW-23 | Different | Left and Right move 10 seconds. A jump takes the Roku a few seconds. | `components/views/MusicPlayer.brs` |
| MEDIA-04NOW-25, MEDIA-04NOW-26 | Different | Two tabs under the buttons. | `components/views/MusicNow.brs` |
| MEDIA-04NOW-06, MEDIA-04NOW-07 | Different | “Expand lyrics” beside the tabs; Back returns. | `components/views/MusicNowLyrics.brs` |
| MEDIA-04NOW-11 | Different | A button beside Shuffle and Loop, filled when liked. Needs the NuTube sign-in. | `components/views/MusicNow.brs` |
| MEDIA-04NOW-24 | Different | The first tab. | `components/views/MusicNowLyrics.brs` |
| MEDIA-04NOW-02–MEDIA-04NOW-05, MEDIA-04NOW-08, MEDIA-04NOW-12, MEDIA-04NOW-13, MEDIA-04NOW-18 | Missing | No downloads, Settings, Radio button or music video. “Save to playlist” is in a song’s menu on the other pages. Similar songs follow by themselves when the queue ends. | `components/views/MusicNow.brs` |

### MEDIA-04NOWQ Up Next

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOWQ-01 | Different | OK plays it from there; Right opens its menu. | `components/views/MusicNext.brs` |

### MEDIA-04NOWL Lyrics and canvas

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOWL-01, MEDIA-04NOWL-02 | Different | LRCLIB’s when the length and artist match, else YouTube Music’s own text. Roku’s font has no Korean or Japanese, and Lite has no Chinese: those lines are left out, or a message says so when most of the song is. | `components/views/MusicNowLyrics.brs`, `components/views/MusicLyricPanel.brs`, `components/MusicLyrics.brs` |
| MEDIA-04NOWL-03 | Different | The remote’s Back. | `components/views/MusicNowLyrics.brs` |

### MEDIA-04NOWI Info

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NOWI-01–MEDIA-04NOWI-05 | Different | Artist, album, length, song or video, place in the queue and source. | `components/views/MusicNow.brs` (`MuN_Info`) |
| MEDIA-04NOWI-06 | Missing | The Like button shows it. | `components/views/MusicNow.brs` |

### MEDIA-04PL Add to playlist

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04PL-01–MEDIA-04PL-03 | Different | “Save to playlist” in a song’s menu: the account’s playlists with a check, and “New playlist”. | `components/MusicUi.brs` |

### MEDIA-04VID Music video

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04VID-01–MEDIA-04VID-13 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04SET Music settings

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04SET-01–MEDIA-04SET-11 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04INT Music integrations

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04INT-01–MEDIA-04INT-13 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04ACCT YouTube Music account

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04ACCT-01, MEDIA-04ACCT-05, MEDIA-04ACCT-06 | Different | In NuTube: one account per profile for both. | `components/NuTubeUi.brs` (`NuTube_SignIn`, `NuTube_AccountSheet`) |
| MEDIA-04ACCT-02–MEDIA-04ACCT-04 | Missing | No second account or choice of profiles. | `components/NuTubeUi.brs` (`NuTube_AccountSheet`) |

### MEDIA-04SRC Sources

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04SRC01–MEDIA-04SRC08 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04NAV Navidrome

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04NAV01–MEDIA-04NAV17 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04DAV WebDAV

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04DAV01–MEDIA-04DAV13 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

### MEDIA-04PTY Music Party

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-04PTY01–MEDIA-04PTY11 | Missing | Not in Music on Roku yet. | `components/MusicUi.brs` |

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
