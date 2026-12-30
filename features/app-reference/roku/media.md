# NuTube, Music and VPN — Roku

Source `33844071` for NuTube search, `713d4b63` for the rest of NuTube, `2d45650b` for Music and VPN. There is no separate Music or VPN app route. NuTube was checked on a Roku Ultra, signed out and with a real account, including like, save and subscribe. “Not interested” and deleting a playlist were tried up to the last step only; the audio list was not tried. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### MEDIA-01 NuTube feed, search, account and item menu

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-01A | Different | Tabs: Home, Subscriptions, History, Playlists, Live, Music, Gaming, News and Sports. Signed in, Home is the account's own. Signed out, it has “Recently watched”, new videos from followed channels and public rows. | `components/views/NuTubeScreen.brs` (`NuS_Tab`, `NuS_Home`) |
| MEDIA-01B | Different | Signed in, the Subscriptions tab has a row of channels above the newest videos; there is no split view. Signed out, up to 40 channels can be followed on this Roku. | `components/views/NuTubeScreen.brs` (`NuS_Home`), `components/NuTubeUi.brs` (`NuTube_Follow`) |
| MEDIA-01C | Different | “Search” opens a page with the Roku keyboard on the left and a list on the right: recent searches first, suggestions while typing. The keyboard shows Chinese as boxes, but searches with it. Voice typing was not tried. | `components/views/NuTubeFind.brs`, `components/NuTube.brs` (`Nu_Suggestions`) |
| MEDIA-01D | Different | “Clear recent searches” is at the end of the recent searches; there is no clear button for the text. | `components/views/NuTubeFind.brs` |
| MEDIA-01E | Different | “All”, “Videos”, “Channels”, “Playlists” and “Live” are search filters. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`) |
| MEDIA-01F | Different | “Sign in” at the end of the tabs opens a panel with a code and a QR code for a phone. One account per profile; it stays on the Roku. | `components/NuTubeUi.brs` (`NuTube_SignIn`), `components/tasks/NuTubeTask.brs` (`NuT_SignIn`) |
| MEDIA-01G | Different | The account's name replaces “Sign in”. Its menu only has “Sign out”; there is no choice between accounts. | `components/NuTubeUi.brs` (`NuTube_AccountSheet`) |
| MEDIA-01H | Different | “Settings” at the end of the tabs opens Live TV & extras, where Music & NuTube is. | `components/views/NuTubeScreen.brs` (`NuS_ChipList`), `components/NuTubeUi.brs` (`NuTube_Section`) |
| MEDIA-01I | Different | A “Pinned” row at the top of NuTube Home, up to 12 playlists. | `components/views/NuTubeScreen.brs` (`NuS_Home`) |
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
| MEDIA-02A | Different | The bar has the channel's picture, the title, and channel, views and age. “Go to the channel” is in Details. | `components/views/NuTubeBar.brs` (`NuB_Names`), `components/views/NuTubeDrawer.brs` (`NuK_DetailItems`) |
| MEDIA-02B, MEDIA-02C | Different | Down, or “Details & comments” on the bar, opens a drawer at the right. It has “Description” and “Subscribe”, or “Follow on this Roku” without an account. | `components/views/NuTubeDrawer.brs` (`NuK_Details`, `NuK_About`) |
| MEDIA-02D | Different | Button on the bar. Left with the bar hidden, Rewind and Replay do the same. Presses add up in a tag at the right. | `components/views/NuTubeBar.brs` (`NuB_List`, `NuB_Tag`), `components/views/NuTubePlayer.brs` (`NuP_Jump`) |
| MEDIA-02E | Different | “Previous video” in Details, once another one was watched. | `components/views/NuTubeDrawer.brs` (`NuK_PickDetail`) |
| MEDIA-02F | Different | First button on the bar. The remote's Play key works everywhere in the player. | `components/views/NuTubeBar.brs` (`NuB_List`), `components/views/NuTubePlayer.brs` (`NuP_Toggle`) |
| MEDIA-02G | Different | Button on the bar: the rest of a playlist, else a related video. A card counts down the last 12 s; “Play the next video” in Settings turns that off for related videos. | `components/views/NuTubePlayer.brs` (`NuP_NextItem`, `NuP_Ended`), `components/views/NuTubeBar.brs` (`NuB_Coming`) |
| MEDIA-02H | Different | Button on the bar. Right with the bar hidden and Fast Forward do the same. | `components/views/NuTubePlayer.brs` (`NuP_Jump`) |
| MEDIA-02I, MEDIA-02O | Missing | No go-live or download. | `components/views/NuTubeBar.brs` (`NuB_List`) |
| MEDIA-02M | Different | “Live chat” on the bar of a live video. The messages are over the picture and move aside for the bar. | `components/views/NuTubeChat.brs`, `components/tasks/NuTubeTask.brs` (`NuT_Chat`) |
| MEDIA-02J, MEDIA-02K | Different | In Details when signed in, with the number of likes and a check on the current one. | `components/views/NuTubeDrawer.brs` (`NuK_DetailItems`, `NuK_Did`) |
| MEDIA-02L | Different | “Comments” in Details: top or newest, more while scrolling, OK opens the replies. A comment can't be liked. | `components/views/NuTubeDrawer.brs` (`NuK_Comments`, `NuK_Replies`), `components/NuTubeWatch.brs` (`Nu_Thread`) |
| MEDIA-02N | Different | “Save to playlist” in Details when signed in, with checks and “New playlist”. | `components/views/NuTubeDrawer.brs` (`NuK_Lists`) |
| MEDIA-02P | Different | Button on the bar opens a drawer: Off, then the app's language, English and the rest. Custom caption text is up to 1500 px wide and three lines. | `components/views/NuTubeDrawer.brs` (`NuK_Captions`) |
| MEDIA-02Q | Different | No gear: each choice has its own button on the bar. Sponsor skip is in Details, and the retry with another video version in Quality. | `components/views/NuTubeBar.brs` (`NuB_List`) |
| MEDIA-02R | Different | Button on the bar when a video has more than one sound. The original is the default. | `components/views/NuTubeDrawer.brs` (`NuK_Audio`) |
| MEDIA-02S | Different | Button on the bar: Automatic, or at most what the video has, down to 360p. A choice reopens the video in its place and is kept for the next ones. | `components/views/NuTubeDrawer.brs` (`NuK_Quality`) |
| MEDIA-02T | Different | Button on the bar with the same speeds. The Roku only takes a speed before a video starts, so it reopens in its place. | `components/views/NuTubeDrawer.brs` (`NuK_Speed`), `components/views/NuTubePlayer.brs` (`NuP_Open`) |
| MEDIA-02V | Different | “Chat appearance” on the bar: position, size, text and name color, background. | `components/views/NuTubeDrawer.brs` (`NuK_ChatItems`) |
| MEDIA-02U | Different | “Chapters” in Details, YouTube's own or read from the description. They also show as gaps on the line. | `components/views/NuTubeDrawer.brs` (`NuK_Chapters`), `components/NuTubeWatch.brs` (`Nu_ChapterList`) |

### MEDIA-03 NuTube download quality and location

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| MEDIA-03A–MEDIA-03D | Missing | No NuTube download quality or save-folder actions. | `components/NuTubeUi.brs` (`NuTube_CardSheet`) |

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
