# NuTube, Music, downloads and VPN — Samsung and LG

Source `7314b70d` (1.12.0). NuTube and Music exist on LG only (webOS 5 and later, with the helper service); Samsung hides both (`js/nutube/nutubeSettings.js`, `available`). They are a small first version: browse, search, play and sign in work, but there are no hold-OK item menus, downloads, your own files, music servers, Party or VPN. Unless a row says otherwise, NuTube and Music rows below describe LG.

### MEDIA-01 NuTube feed, search, account and item menu

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-01A | Check on screen | Top tabs are Home, Subscriptions, History, Playlists, Live, Music, Gaming, News and Sports. Signed out, Home is two rows from each topic; signed in, it is your account's Home. The Android page does not list its tabs. | `js/ui/screens/nutube/nutubeScreen.js` (`readView`, `homeShelves`) |
| MEDIA-01B | Same | A list down the left has "All" and each followed channel (favourites first, then A–Z). | `js/ui/screens/nutube/nutubeScreen.js` (`pickSide`), `js/nutube/youtubeTvPages.js` (`parseFollowed`) |
| MEDIA-01C | Different | A "Search" button opens a text field ("Videos and channels"). There are no query suggestions. | `js/ui/screens/nutube/mediaScreenBase.js` (`openSearch`, `submitSearch`) |
| MEDIA-01D | Missing | No clear button. The field opens filled with the last query. | `js/ui/screens/nutube/mediaScreenBase.js` (`searchInput`) |
| MEDIA-01E | Same | Result chips: All, Videos, Channels, Live. | `js/ui/screens/nutube/nutubeScreen.js` (`bars`), `js/nutube/youtubeClient.js` (`SEARCH_FILTERS`) |
| MEDIA-01F | Same | A "Sign in" button at the top opens the code panel. | `js/ui/screens/nutube/mediaScreenBase.js` (`topButtons`, `openSignIn`) |
| MEDIA-01G | Different | The button shows the account name (or "YouTube account") and only asks "Sign out of YouTube?". There are no account choices: one account for each profile. | `js/ui/screens/nutube/mediaScreenBase.js` (`topButtons`, `dialogWords`) |
| MEDIA-01H | Same | A "Settings" gear opens "NuTube settings" (far fewer settings; see the Music and NuTube settings page). | `js/ui/screens/nutube/mediaScreenBase.js` (`openSettings`) |
| MEDIA-01I | Missing | No pinned playlists. | - |
| MEDIA-01J | Different | No item menu. A channel opens only from a channel card (search) or the Subscriptions side list, not from a video. | `js/ui/screens/nutube/nutubeScreen.js` (`openItem`) |
| MEDIA-01K | Missing | No downloads. | - |
| MEDIA-01L | Different | No item menu; OK on a playlist card opens it. | `js/ui/screens/nutube/nutubeScreen.js` (`openItem`) |
| MEDIA-01M, MEDIA-01N, MEDIA-01O, MEDIA-01P, MEDIA-01Q, MEDIA-01R, MEDIA-01S, MEDIA-01T, MEDIA-01U, MEDIA-01V, MEDIA-01W, MEDIA-01X, MEDIA-01Y, MEDIA-01Z | Missing | There is no hold-OK card menu, so no pin, delete, subscribe, playlist editing, block channel or "Not interested". | `js/ui/screens/nutube/mediaScreenBase.js` (`onBodyKey`) |

### MEDIA-02 NuTube video player and sheets

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-02A | Different | The channel name is shown under the title as plain text: no avatar, subscriber line or channel link. | `js/ui/screens/nutube/nutubePlayer.js` (`renderBar`) |
| MEDIA-02B, MEDIA-02C | Missing | No description sheet or Subscribe button. | `js/ui/screens/nutube/nutubePlayer.js` (`BUTTONS`) |
| MEDIA-02D | Same | "−10s" button. | `js/ui/screens/nutube/nutubePlayer.js` (`press`) |
| MEDIA-02E | Missing | No Previous. | - |
| MEDIA-02F | Same | Play/Pause. | `js/ui/screens/nutube/nutubePlayer.js` (`toggle`) |
| MEDIA-02G | Missing | No Next. The player closes when a video ends. | `js/ui/screens/nutube/nutubePlayer.js` (`handleVideo`) |
| MEDIA-02H | Same | "+30s" button. | `js/ui/screens/nutube/nutubePlayer.js` (`press`) |
| MEDIA-02I, MEDIA-02J, MEDIA-02K, MEDIA-02L, MEDIA-02M, MEDIA-02N, MEDIA-02O | Missing | No Go live button, likes, comments, live chat, save to playlist or download. | `js/ui/screens/nutube/nutubePlayer.js` (`BUTTONS`) |
| MEDIA-02P | Same | Captions button opens a list with "Off" and each track; hidden when a video has none. | `js/ui/screens/nutube/nutubePlayer.js` (`buttons`, `openSheet`) |
| MEDIA-02Q | Different | No gear. Quality and Speed are two separate buttons on the bar. | `js/ui/screens/nutube/nutubePlayer.js` (`BUTTONS`) |
| MEDIA-02R | Missing | No audio track choice; the video's original sound is picked automatically. | `js/nutube/youtubePlaylist.js` (`soundRank`) |
| MEDIA-02S | Same | "Auto" plus the video's resolutions. | `js/ui/screens/nutube/nutubePlayer.js` (`openSheet`, `setQuality`) |
| MEDIA-02T | Same | 0.25× to 2× in the same steps; 1× is called "Normal". | `js/ui/screens/nutube/nutubePlayer.js` (`SPEEDS`) |
| MEDIA-02U, MEDIA-02V | Missing | No chapters or live-chat style. | - |

### MEDIA-03 NuTube download quality and location

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-03A, MEDIA-03B, MEDIA-03C, MEDIA-03D | Missing | NuTube cannot download anything. Whether these TVs could store videos is unproven. | - |

### MEDIA-04 Full Music browser, player and source screens

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04A | Different | A featured banner plus YouTube Music's public Home, new releases and charts rows. No rows built from what you play. | `js/music/musicClient.js` (`Music.home`) |
| MEDIA-04B | Missing | No Discover tab. | `js/ui/screens/music/musicScreen.js` (`TABS`) |
| MEDIA-04C | Same | Explore: moods and genres, new releases, charts. | `js/music/musicClient.js` (`Music.explore`) |
| MEDIA-04D | Different | Library needs a YouTube sign-in and shows the account's liked songs and playlists only. | `js/ui/screens/music/musicScreen.js` (`readView`), `js/music/musicClient.js` (`Music.library`) |
| MEDIA-04E | Missing | No Local tab. | `js/ui/screens/music/musicScreen.js` (`TABS`) |
| MEDIA-04F | Same | Search tab with query box and results. | `js/ui/screens/music/musicScreen.js` (`bars`) |
| MEDIA-04G | Same | A chip with cover, title and artist sits in the top bar and opens Now Playing. | `js/ui/screens/music/musicScreen.js` (`middleButtons`) |
| MEDIA-04H, MEDIA-04I, MEDIA-04J, MEDIA-04K | Missing | No add-on sources, Navidrome, WebDAV or Integrations. | - |
| MEDIA-04L | Same | A "Settings" gear opens "Music settings". | `js/ui/screens/nutube/mediaScreenBase.js` (`openSettings`) |
| MEDIA-04M, MEDIA-04N | Missing | No downloads or music Party. | - |
| MEDIA-04O | Different | "Sign in" opens the code panel; signed in, the account button only offers sign-out. | `js/ui/screens/nutube/mediaScreenBase.js` (`topButtons`) |

### MEDIA-04HOME Home

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04HOME-01, MEDIA-04HOME-02, MEDIA-04HOME-03 | Same | The "Featured" banner has "Play" (songs) or "Open" (anything else), and "Details" for a song with an album. | `js/ui/screens/music/musicScreen.js` (`featured`, `bars`) |
| MEDIA-04HOME-04, MEDIA-04HOME-05, MEDIA-04HOME-06, MEDIA-04HOME-07, MEDIA-04HOME-08, MEDIA-04HOME-09 | Missing | No personal rows (Quick picks, Jump back in, On repeat, daily mixes, Forgotten favourites, your own playlists). No play history is kept. | `js/music/musicClient.js` (`Music.home`) |
| MEDIA-04HOME-10 | Different | Account playlists are under Library ("Your playlists"), not on Home. | `js/music/musicClient.js` (`Music.library`) |
| MEDIA-04HOME-11 | Same | YouTube Music's rows under their own names; a song plays, a collection opens. | `js/ui/screens/music/musicScreen.js` (`openItem`, `card`) |

### MEDIA-04DISC Discover

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04DISC-01, MEDIA-04DISC-02, MEDIA-04DISC-03 | Missing | No Discover page. | `js/ui/screens/music/musicScreen.js` (`TABS`) |

### MEDIA-04EXP Explore

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04EXP-01 | Same | Mood tiles with "BROWSE" open the mood. | `js/ui/screens/music/musicScreen.js` (`card`, `openItem`) |
| MEDIA-04EXP-02, MEDIA-04EXP-03 | Same | New release and chart rows from YouTube Music. | `js/music/musicClient.js` (`Music.explore`) |
| MEDIA-04EXP-04 | Same | Round Back button inside a mood. | `js/ui/screens/music/musicScreen.js` (`bars`) |

### MEDIA-04LIB Library

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04LIB-01, MEDIA-04LIB-02, MEDIA-04LIB-03, MEDIA-04LIB-04, MEDIA-04LIB-05, MEDIA-04LIB-06, MEDIA-04LIB-07, MEDIA-04LIB-08 | Missing | No category chips, sort, list/grid switch or new playlist. | `js/ui/screens/music/musicScreen.js` (`bars`) |
| MEDIA-04LIB-09 | Different | An "All liked songs" card in a "Liked songs" row, from the signed-in account, without a count. | `js/music/musicClient.js` (`Music.library`) |
| MEDIA-04LIB-10, MEDIA-04LIB-11 | Missing | No Downloaded or History cards. | - |
| MEDIA-04LIB-12 | Different | Account playlist cards only; no origin badge and no hold-OK actions. | `js/music/musicClient.js` (`Music.library`), `js/ui/screens/music/musicScreen.js` (`card`) |
| MEDIA-04LIB-13 | Same | "Play" on a playlist or liked list. | `js/ui/screens/music/musicScreen.js` (`playAll`) |
| MEDIA-04LIB-14 | Missing | Playlists cannot be deleted. | - |
| MEDIA-04LIB-15 | Same | "Shuffle" shuffles the list and plays. | `js/ui/screens/music/musicScreen.js` (`playAll`) |
| MEDIA-04LIB-16, MEDIA-04LIB-17, MEDIA-04LIB-18, MEDIA-04LIB-19, MEDIA-04LIB-20, MEDIA-04LIB-21, MEDIA-04LIB-22 | Missing | No download all, search in list, sort or filters. | `js/ui/screens/music/musicScreen.js` (`bars`) |

### MEDIA-04LOCAL Local

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04LOCAL-01 | Missing | No USB or device music scan. | - |
| MEDIA-04LOCAL-02 | Not applicable | This is Android's storage permission prompt. | - |
| MEDIA-04LOCAL-03, MEDIA-04LOCAL-04, MEDIA-04LOCAL-05, MEDIA-04LOCAL-06, MEDIA-04LOCAL-07, MEDIA-04LOCAL-08, MEDIA-04LOCAL-09, MEDIA-04LOCAL-10, MEDIA-04LOCAL-11, MEDIA-04LOCAL-12 | Missing | No local files, network sharing or Google Drive for music. | `js/ui/screens/music/musicScreen.js` (`TABS`) |

### MEDIA-04SRCH Search

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04SRCH-01 | Same | "Search songs, albums, artists and playlists". | `js/ui/screens/music/musicScreen.js` (`bars`) |
| MEDIA-04SRCH-02 | Missing | No suggestions. | - |
| MEDIA-04SRCH-03, MEDIA-04SRCH-04, MEDIA-04SRCH-06, MEDIA-04SRCH-07, MEDIA-04SRCH-08 | Same | Chips All, Songs, Albums, Artists, Playlists. | `js/music/musicClient.js` (`MUSIC_FILTERS`) |
| MEDIA-04SRCH-05 | Missing | No Videos chip. | `js/music/musicClient.js` (`MUSIC_FILTERS`) |
| MEDIA-04SRCH-09 | Different | The top result is just the first line of one plain list, with no "TOP RESULT" highlight. | `js/music/musicParse.js` (`parseMusicItems`) |
| MEDIA-04SRCH-10 | Missing | No grouped sections or "Show all". | `js/music/musicClient.js` (`Music.search`) |
| MEDIA-04SRCH-11 | Same | Lines with art, title, artist, album and length. | `js/ui/screens/music/musicScreen.js` (`card`) |

### MEDIA-04DET Artist, album and playlist detail

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04DET-01, MEDIA-04DET-02 | Same | Back and Play above the list. | `js/ui/screens/music/musicScreen.js` (`bars`, `playAll`) |
| MEDIA-04DET-03, MEDIA-04DET-04, MEDIA-04DET-05 | Missing | No downloads. | - |
| MEDIA-04DET-06 | Same | OK on a track plays the list from there (no download state). | `js/ui/screens/music/musicScreen.js` (`openItem`, `playList`) |
| MEDIA-04DET-07 | Same | An artist page shows YouTube Music's song row, with Play and Shuffle. | `js/ui/screens/music/musicScreen.js` (`playable`) |
| MEDIA-04DET-08 | Different | Artist pages show related rows; album and playlist pages show tracks only. | `js/music/musicClient.js` (`Music.artist`, `Music.list`) |

### MEDIA-04NOW Now Playing

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04NOW-01 | Same | "Close" keeps the music playing. | `js/ui/screens/music/musicNowPlaying.js` (`press`) |
| MEDIA-04NOW-02, MEDIA-04NOW-03, MEDIA-04NOW-04, MEDIA-04NOW-05 | Missing | No song downloads. | - |
| MEDIA-04NOW-06, MEDIA-04NOW-07, MEDIA-04NOW-08 | Same | "Canvas lyrics", "Exit canvas" and "Music settings" buttons. | `js/ui/screens/music/musicNowPlaying.js` (`lines`) |
| MEDIA-04NOW-09, MEDIA-04NOW-10 | Same | Artist and album names open their pages when YouTube gives a link. | `js/ui/screens/music/musicNowPlaying.js` (`render`) |
| MEDIA-04NOW-11, MEDIA-04NOW-12 | Missing | No Like or Add to playlist. | `js/ui/screens/music/musicNowPlaying.js` (`lines`) |
| MEDIA-04NOW-13, MEDIA-04NOW-14, MEDIA-04NOW-15, MEDIA-04NOW-16, MEDIA-04NOW-17 | Same | Radio, Shuffle, and Repeat cycling Off, All, One. | `js/music/musicPlayer.js` (`radio`, `toggleShuffle`, `cycleRepeat`) |
| MEDIA-04NOW-18 | Missing | No music video view. | - |
| MEDIA-04NOW-19 | Different | Previous restarts the song if more than 4 seconds in, otherwise goes back one. The Android page does not give a restart rule. | `js/music/musicPlayer.js` (`previous`) |
| MEDIA-04NOW-20, MEDIA-04NOW-21, MEDIA-04NOW-22 | Same | Play, Pause, Next. | `js/ui/screens/music/musicNowPlaying.js` (`press`) |
| MEDIA-04NOW-23 | Different | Left/Right on the seek bar jumps a fixed 10 seconds, not 1.5% of the song. | `js/ui/screens/music/musicNowPlaying.js` (`onKeyDown`) |
| MEDIA-04NOW-24, MEDIA-04NOW-25, MEDIA-04NOW-26 | Same | Lyrics, Up next and Info tabs. | `js/ui/screens/music/musicNowPlaying.js` (`PANELS`) |

### MEDIA-04NOWQ Up Next

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04NOWQ-01 | Same | Only upcoming songs (three on screen); OK jumps to one. | `js/ui/screens/music/musicNowPlaying.js` (`panelMarkup`, `upNext`) |

### MEDIA-04NOWL Lyrics and canvas

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04NOWL-01 | Same | Timed lines from LRCLIB; the current line fills left to right. | `js/music/musicLyrics.js` (`timedLyrics`), `js/ui/screens/music/musicNowPlaying.js` (`fillLine`) |
| MEDIA-04NOWL-02 | Same | Plain lyrics from YouTube Music, scrolled with Up/Down. | `js/ui/screens/music/musicNowPlaying.js` (`wordsMarkup`) |
| MEDIA-04NOWL-03 | Same | "Exit canvas" or Back. | `js/ui/screens/music/musicNowPlaying.js` (`onBack`) |

### MEDIA-04NOWI Info

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04NOWI-01 | Same | Album, or "Single". | `js/ui/screens/music/musicNowPlaying.js` (`infoMarkup`) |
| MEDIA-04NOWI-02, MEDIA-04NOWI-03 | Different | A missing artist or duration drops the row instead of showing "Unknown artist" or a dash. | `js/ui/screens/music/musicNowPlaying.js` (`infoMarkup`) |
| MEDIA-04NOWI-04 | Same | "Source: Streaming" (the only source here). | `js/ui/screens/music/musicNowPlaying.js` (`infoMarkup`) |
| MEDIA-04NOWI-05, MEDIA-04NOWI-06 | Missing | No Format or Library rows. | `js/ui/screens/music/musicNowPlaying.js` (`infoMarkup`) |

### MEDIA-04PL Add to playlist

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04PL-01, MEDIA-04PL-02, MEDIA-04PL-03 | Missing | No playlist picker. | - |

### MEDIA-04VID Music video

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04VID-01, MEDIA-04VID-02, MEDIA-04VID-03, MEDIA-04VID-04, MEDIA-04VID-05, MEDIA-04VID-06, MEDIA-04VID-07, MEDIA-04VID-08, MEDIA-04VID-09, MEDIA-04VID-10, MEDIA-04VID-11, MEDIA-04VID-12, MEDIA-04VID-13 | Missing | Music only plays sound; there is no video view. | `js/music/musicPlayer.js` (`soundOf`) |

### MEDIA-04SET Music settings

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04SET-01 | Different | "Sound": Best (default) or Save data, instead of Low/Medium/High. | `js/ui/screens/music/musicScreen.js` (`settingRows`), `js/music/musicSound.js` (`soundOnlyPlaylist`) |
| MEDIA-04SET-02 | Different | Called "Keep going with similar songs"; On by default. | `js/music/musicSettings.js` (`normalize`) |
| MEDIA-04SET-03, MEDIA-04SET-04, MEDIA-04SET-05, MEDIA-04SET-06, MEDIA-04SET-07, MEDIA-04SET-08 | Missing | No transition, skip silence, speed, equalizer, download quality or sleep timer for Music. | `js/ui/screens/music/musicScreen.js` (`settingRows`) |
| MEDIA-04SET-09 | Missing | No switch. Music always keeps playing while you browse, and stops for a video. | `js/music/musicPlayer.js` (`tick`, `onOtherVideo`) |
| MEDIA-04SET-10 | Missing | No switch; music pauses when the app is hidden. Whether these TVs allow background play is unproven. | `js/music/musicPlayer.js` (`onHidden`) |
| MEDIA-04SET-11 | Missing | No Integrations page. | - |

### MEDIA-04INT Music integrations

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04INT-01, MEDIA-04INT-02, MEDIA-04INT-03, MEDIA-04INT-04, MEDIA-04INT-05, MEDIA-04INT-06, MEDIA-04INT-07, MEDIA-04INT-08, MEDIA-04INT-09, MEDIA-04INT-10, MEDIA-04INT-11, MEDIA-04INT-12, MEDIA-04INT-13 | Missing | No Navidrome, Last.fm, add-on sources or WebDAV. | - |

### MEDIA-04ACCT YouTube Music account

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04ACCT-01 | Different | The button says "Sign in" (or "Sign in to YouTube Music" on Library) and shows a QR code, address and code. | `js/ui/screens/nutube/mediaScreenBase.js` (`openSignIn`, `dialogWords`) |
| MEDIA-04ACCT-02, MEDIA-04ACCT-03, MEDIA-04ACCT-04 | Missing | One account for each profile; no account list or "Applies to". | `js/nutube/youtubeAccount.js` (`YouTubeAccount`) |
| MEDIA-04ACCT-05 | Different | "Sign out" asks "Sign out of YouTube?". One sign-in is shared by Music and NuTube. | `js/ui/screens/nutube/mediaScreenBase.js` (`dialogWords`, `signOut`) |
| MEDIA-04ACCT-06 | Same | "Cancel" stops the pending code. | `js/ui/screens/nutube/mediaScreenBase.js` (`closeDialog`) |

### MEDIA-04SRC Sources

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04SRC01, MEDIA-04SRC02, MEDIA-04SRC03, MEDIA-04SRC04, MEDIA-04SRC05, MEDIA-04SRC06, MEDIA-04SRC07, MEDIA-04SRC08 | Missing | No music add-on sources. | - |

### MEDIA-04NAV Navidrome

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04NAV01, MEDIA-04NAV02, MEDIA-04NAV03, MEDIA-04NAV04, MEDIA-04NAV05, MEDIA-04NAV06, MEDIA-04NAV07, MEDIA-04NAV08, MEDIA-04NAV09, MEDIA-04NAV10, MEDIA-04NAV11, MEDIA-04NAV12, MEDIA-04NAV13, MEDIA-04NAV14, MEDIA-04NAV15, MEDIA-04NAV16, MEDIA-04NAV17 | Missing | No Navidrome. | - |

### MEDIA-04DAV WebDAV

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04DAV01, MEDIA-04DAV02, MEDIA-04DAV03, MEDIA-04DAV04, MEDIA-04DAV05, MEDIA-04DAV06, MEDIA-04DAV07, MEDIA-04DAV08, MEDIA-04DAV09, MEDIA-04DAV10, MEDIA-04DAV11, MEDIA-04DAV12, MEDIA-04DAV13 | Missing | No WebDAV. | - |

### MEDIA-04PTY Music Party

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-04PTY01, MEDIA-04PTY02, MEDIA-04PTY03, MEDIA-04PTY04, MEDIA-04PTY05, MEDIA-04PTY06, MEDIA-04PTY07, MEDIA-04PTY08, MEDIA-04PTY09, MEDIA-04PTY10, MEDIA-04PTY11 | Missing | No music Party. | - |

### MEDIA-05 Basic Music files, queue, playlists and connection dialogs

Samsung and LG have no separate "basic" Music screen. Each part is compared with the nearest thing in the one Music screen.

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-05A | Same | Back pops one page. | `js/ui/screens/nutube/mediaScreenBase.js` (`consumeBackRequest`) |
| MEDIA-05B | Missing | No "On this TV" or USB files. | - |
| MEDIA-05C, MEDIA-05D, MEDIA-05E, MEDIA-05F, MEDIA-05G | Different | Previous, Pause, Play, Next and the queue are on Now Playing, not on the list page (remote media keys work everywhere). | `js/ui/screens/music/musicNowPlaying.js` (`lines`), `js/music/musicPlayer.js` (`onKey`) |
| MEDIA-05H | Not applicable | This is Android's system file picker. | - |
| MEDIA-05I | Missing | Search is online only; there is no Find for your own tracks. | - |
| MEDIA-05J, MEDIA-05K, MEDIA-05L, MEDIA-05M, MEDIA-05N | Same | Shuffle and Repeat states, on Now Playing. | `js/music/musicPlayer.js` (`toggleShuffle`, `cycleRepeat`) |
| MEDIA-05O, MEDIA-05P | Different | No buttons; Left/Right on the seek bar jumps 10 seconds. | `js/ui/screens/music/musicNowPlaying.js` (`onKeyDown`) |
| MEDIA-05Q, MEDIA-05R, MEDIA-05S, MEDIA-05T, MEDIA-05U, MEDIA-05V, MEDIA-05W, MEDIA-05X, MEDIA-05Y, MEDIA-05Z, MEDIA-05AA | Missing | No saved playlists, track options, favorites, refresh or music server form. | - |

### MEDIA-06 Music Downloads

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-06A, MEDIA-06B, MEDIA-06C, MEDIA-06D, MEDIA-06E, MEDIA-06F, MEDIA-06G, MEDIA-06H | Missing | No Music downloads or offline playback. | `js/ui/screens/music/musicScreen.js` (`TABS`) |

### MEDIA-07 VPN profiles, routing, credentials and import

There is no VPN anywhere in the app. Web apps on these TVs get no system VPN, so anything like it would have to be a proxy in the app's background service; that has not been tried.

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| MEDIA-07A, MEDIA-07B, MEDIA-07C, MEDIA-07D, MEDIA-07E, MEDIA-07F, MEDIA-07G, MEDIA-07H, MEDIA-07I, MEDIA-07J, MEDIA-07K, MEDIA-07L, MEDIA-07M, MEDIA-07N | Missing | No VPN import, profiles, routing or credentials. | - |

## Still to check

- MEDIA-01A: which tabs Android TV shows, and whether the pages match on screen.
- MEDIA-07: whether a VPN-like proxy is possible on LG or Samsung at all.
- Whether NuTube and Music play correctly on each LG model and webOS version (this pass read code only).
