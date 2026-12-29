# NuTube, Music, downloads and VPN — Android TV

Source `e048e94c7`. NuTube is the app's online video browser, Music is its audio browser/player, and a virtual private network (VPN) can route selected app traffic. These are separate destinations. Android TV can compile app variants with optional media modules: the full video source is under `optional-videos/kotlin/com/nuvio/tv/`, full Music under `music-tv/kotlin/com/nuvio/tv/music/`, fallback Music under `app/src/main/java/com/nuvio/tv/mediaextras/`.

### MEDIA-01 NuTube feed, search, account and item menu

**What it's for.** Browse video feeds, open a video, and optionally manage account content.
**Opens from.** NuTube in the app navigation when available/enabled; Back closes dialogs, search or drilled-in channel/playlist before leaving the feed.
**Screenshot.** `tv-media-nutube.jpg` · `tv-media-nutube-search.jpg` · `tv-media-nutube-account.jpg` · `tv-media-nutube-menu.jpg`
**Layout.** Top bar with 124 × 36 dp logo, tab/context area, search, account and settings; context title max 360 dp. Search entry width 280 dp, radius 24 dp, 2 dp focused stroke, 20 dp horizontal and 10 dp vertical padding, inline clear 24 dp with 16 dp icon. Pinned chips gaps 10 dp; search type chips 40 dp high. Feed adds 16 dp gap when top bar hides.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-01A | Home/feed tab | Feed content | Loads chosen feed | Header |
| MEDIA-01B | Subscriptions | “All” feed and channel split | Choose entire subscription feed or specific channel | Subscription tab |
| MEDIA-01C | Search | Text field, query suggestions | Run search | Header |
| MEDIA-01D | Clear search | Close icon | Clear query | Nonempty query |
| MEDIA-01E | Filter chip | Search result type | Select result filter | Search mode |
| MEDIA-01F | Sign in | Account chip | Open sign-in panel | Account checked and not signed in |
| MEDIA-01G | Account | Account name or neutral label | Open account choices | Existing account or not yet checked |
| MEDIA-01H | NuTube settings | Gear | Open NuTube settings | Header |
| MEDIA-01I | Pinned playlist | Title chip | Open playlist | Pinned lists exist |
| MEDIA-01J | Open channel | Action | Browse channel | Channel card, or video with known channel |
| MEDIA-01K | Download | Action | Open download quality | Video is not live and has ID |
| MEDIA-01L | Open playlist | Action | Browse playlist | Playlist card |
| MEDIA-01M | Pin | Action | Pin playlist in header | Unpinned playlist |
| MEDIA-01N | Unpin | Action | Remove pin | Pinned playlist |
| MEDIA-01O | Delete playlist | Destructive action | Open confirmation | Editable playlist; enabled when not busy |
| MEDIA-01P | Subscribe | Action | Subscribe | Video or channel with known unsubscribed status |
| MEDIA-01Q | Unsubscribe | Action | End subscription | Known subscribed status |
| MEDIA-01R | Add to playlist | Action | Expand playlist rows | Video, playlists are loaded |
| MEDIA-01S | Hide playlists | Action | Collapse playlist rows | List expanded |
| MEDIA-01T | Playlist row | Title/check | Toggle video membership | Expanded list |
| MEDIA-01U | New playlist | Action | Opens name editor | Video menu |
| MEDIA-01V | Playlist name | Text field | Name new list | New playlist modal |
| MEDIA-01W | Save to new playlist | Action | Create and add item | Nonblank name and not busy |
| MEDIA-01X | Block channel | Action | Hide source channel | Known channel |
| MEDIA-01Y | Not interested | Action | Remove video recommendation | Video |
| MEDIA-01Z | Cancel | Action | Dismiss edit or delete confirmation | Child modal |

**States.** Channel lookup and playlists each have loading text; neither means there are no results. Account signed out still leaves browsing state; provider-only actions need account result. Search/report errors are rendered as text independently from feed.
**Remote.** All header/feed chips focusable; arrows move; OK opens a card or commits search, hold OK opens card menu. Back returns to the previous channel/playlist/header state; account/settings/dialog closes before feed.
**Rules.** Restore item focus by identity after a refresh. Pinning isn't a subscription or a video download. Use account status, not label shape, to enable account-only controls.
**Settings that change it.** Video/NuTube enablement; profile/account, suggestions, preview and feed customization.
**Code.** `optional-videos/.../mediaextras/VideoScreen.kt` `VideoScreen`; `optional-videos/.../youtube/YouTubeScreen.kt` `YouTubeScreen`, `Content`, `SubscriptionsSplit`, `SubsAllFeed`, `SubsChannelFeed`, `AccountChip`, `AccountsPanel`, `SignInPanel`, `SuggestionList`, `YouTubeItemMenuDialog`.

### MEDIA-02 NuTube video player and sheets

**What it's for.** Watch an online video or live broadcast; tune picture, captions and queue.
**Opens from.** Video card, history, playlist or downloads playback. Back dismisses the active player sheet before leaving.
**Screenshot.** `tv-media-nutube-player.jpg` · `tv-media-nutube-player-settings.jpg` · `tv-media-nutube-chat.jpg` · `tv-media-nutube-comments.jpg`
**Layout.** Play bar has a left channel/action group, central transport, right engagement/settings; long highlighted name moves middle group, and whole row scales down if needed. Sheets take focus from the root-managed highlight.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-02A | Channel | Avatar/name/subscriber line | Open channel details | Available channel |
| MEDIA-02B | Description | Text action | Open description sheet | Description available |
| MEDIA-02C | Subscribe | Subscribe/Subscribed | Change subscription | Subscription control available |
| MEDIA-02D | Seek back | Replay icon | Seek 10 s back | Seekable |
| MEDIA-02E | Previous | Media icon | Select previous video | Middle toolbar |
| MEDIA-02F | Play/Pause | Transport icon | Toggle playback | Middle toolbar |
| MEDIA-02G | Next | Media icon | Select next video | Middle toolbar |
| MEDIA-02H | Seek forward | Replay icon reversed | Seek 30 s ahead | Seekable |
| MEDIA-02I | Go live | Action | Seek to live edge | Live replay buffer available |
| MEDIA-02J | Like | Selected icon and optional count | Toggle like | Eligible video |
| MEDIA-02K | Dislike | Selected icon | Toggle dislike | Eligible video |
| MEDIA-02L | Comments | Action | Open comments sheet | Available comments |
| MEDIA-02M | Live chat | Selected icon | Toggle chat | Live chat eligible |
| MEDIA-02N | Save to playlist | Bookmark | Open playlist sheet | Eligible video |
| MEDIA-02O | Download | Arrow or Downloaded check | Open download sheet | Eligible non-live video |
| MEDIA-02P | Captions | Selected icon | Open caption track list | Track action enabled |
| MEDIA-02Q | Settings | Gear | Open playback choices | Player |
| MEDIA-02R | Audio | Track list with active check | Switch audio rendition | Available audio choices |
| MEDIA-02S | Quality | Available resolutions | Switch playback quality | Settings |
| MEDIA-02T | Speed | 0.25×, 0.5×, 0.75×, 1×, 1.25×, 1.5×, 1.75×, 2×; normal 1× | Set playback rate | Settings |
| MEDIA-02U | Chapters | Cue choices | Seek to chapter | Parsed chapters exist |
| MEDIA-02V | Chat style | Style choice | Apply live chat presentation | Live-chat settings |

**States.** Current and enabled are distinct for Captions, audio, reactions and downloads; unavailable rows are not fake choices. Suggestions list loads below picture separately. Check on screen: live chat system text entry on a TV without a keyboard.
**Remote.** Player root owns focus and the highlighted button; Left/Right in full-screen seek 10 s back or 30 s forward; Fast Forward/Rewind use same distances. Active sheet handles its own selection; Back restores root highlight.
**Rules.** Previous/next changes item; seeking does not. Preserve selected sheet choice, and signal speed as multiplication rather than seconds.
**Settings that change it.** Playback speed, quality, captions and chat display in NuTube; not the IPTV channel stream type.
**Code.** `optional-videos/.../youtube/NuTubePlayBar.kt` `NuTubePlayBar`, `BarButtons`, `ThreePartRow`, `PlayerSheet`, `NuTubeChoiceSheet`, `NuTubeSettingsSheet`, `captionChoices`, `audioChoices`, `NUTUBE_SPEEDS`; player route from `YouTubeScreen.kt`.

### MEDIA-03 NuTube download quality and location

**What it's for.** Save video for later viewing.
**Opens from.** Video card or play bar › Download; Back from location returns to quality, then caller. Saved downloads appear in Downloads.
**Screenshot.** `tv-media-nutube-download.jpg` · `tv-media-nutube-download-location.jpg`
**Layout.** NuTube action sheet first lists available resolutions, then a 10 dp spacer and Save to row; location replaces quality sheet.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-03A | Quality row | Resolution and size when known | Queue a qualified format | Formats have loaded |
| MEDIA-03B | Save to | Current Downloads or own folder | Open location choices | Download sheet |
| MEDIA-03C | Same as Downloads | Shared Downloads folder label if set | Use shared destination | Location sheet |
| MEDIA-03D | Own folder | Dedicated folder | Open system folder picker | Location sheet |

**States.** Existing completed item shows saved state; existing transfer shows in-progress; while listing formats shows finding state. Failed format resolution or folder writes show explicit error notice. Check on screen: platform folder picker size and focus.
**Remote.** Up/Down resolution and storage rows; OK selects; Back returns one level.
**Rules.** Availability comes from provider formats, not a hardcoded guaranteed resolution list. Live items do not open save dialog. Video and songs can have separate folder selection.
**Settings that change it.** Video destination and quality memory (`NuTubeDownloadQuality`).
**Code.** `optional-videos/.../youtube/NuTubeDownloads.kt` `NuTubeDownloadSheet`, `youTubeDownloadChoices`, `rememberVideoDownloaded`, `VideoFolderSetting`; playlist shared Downloads `livetv/ondemand/PlaylistDownloadsScreen.kt`.

### MEDIA-04 Full Music browser, player and source screens

**What it's for.** Browse online and local music, queue tracks and play them in a full player or while browsing.
**Opens from.** Music in navigation, current item or details; Back closes overlays and then the current page.
**Screenshot.** `tv-media-music.jpg` · `tv-media-music-discover.jpg` · `tv-media-music-explore.jpg` · `tv-media-music-library.jpg` · `tv-media-music-local.jpg` · `tv-media-music-search.jpg` · `tv-media-music-now-playing.jpg` · `tv-media-music-integrations.jpg`
**Layout.** Top tabs; main view changes page. Now Playing, settings, downloads, party and account are distinct child states.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04A | Home | Music shelves | Open item or artist/album/playlist detail | Header |
| MEDIA-04B | Discover | Discovery shelves | Browse recommendations | Header |
| MEDIA-04C | Explore | Browse collections | Open selected set | Header |
| MEDIA-04D | Library | Saved personal content | Open saved playlist/item | Header |
| MEDIA-04E | Local | Local content | Open local files/download sources | Header |
| MEDIA-04F | Search | Query and results | Find online items | Header |
| MEDIA-04G | Now Playing | Current track and queue | Transport and current queue | Song available |
| MEDIA-04H | Sources | Music source list | Open enabled source | Source menu |
| MEDIA-04I | Navidrome | Music server | Open or configure server | External source |
| MEDIA-04J | WebDAV | Network folder browser | Open or configure network folder | External source |
| MEDIA-04K | Integrations | Provider setup | Configure integration | Music settings/route |
| MEDIA-04L | Settings | Music preferences | Open player settings | Action |
| MEDIA-04M | Downloads | Transfer count/list | Open Music downloads | Action |
| MEDIA-04N | Party | Sharing action | Open music listening party | Available integration |
| MEDIA-04O | Account | Account action | Open sign-in/account options | Header |

**States.** Selected tab shows its name; other tabs are icons. Now Playing appears when a song exists. Party stays accent-filled while a session runs; sign-in is independent of local audio.
**Remote.** Left/Right across tabs; Left from Home opens Nuvio navigation. Down enters the current tab; on Search it lands on the query field. OK opens. Back closes the active child surface before leaving Music.
**Rules.** Compute ordered current queue separately from UI shelf. Background playback is controlled by separate settings; Music should not stop merely because a help panel opened.
**Settings that change it.** Music enabled; Music while browsing; Music background play; integrations, quality and equalizer preferences.
**Code.** `music-tv/.../MusicScreen.kt` `MusicScreen` route dispatch; `MusicViewModel.kt` `MusicTab`, `MusicHomeState`; `MusicSettings.kt`; `app/src/main/java/com/nuvio/tv/mediaextras/MediaSettingsPages.kt` `MusicSettingsCategoryContent`.

### MEDIA-04HOME Home

**What it’s for.** Browse recommendations and resume music.
**Opens from.** Music → Home (MEDIA-04A).
**Screenshot.** `tv-media-music-home-detail.jpg`
**Layout.** Shared Music header, featured hero, then vertically ordered horizontal shelves. Dynamic provider shelves use the provider’s supplied names.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04HOME-01 | Play | Hero track | Start song | Hero has playable ID |
| MEDIA-04HOME-02 | Open | Hero navigation action | Open collection | Featured non-track item |
| MEDIA-04HOME-03 | Details | Secondary hero action | Open detail | Hero has detail target |
| MEDIA-04HOME-04 | Quick picks | New finds mixed with songs you love — fresh every day | Play selected recommendation | Picks available |
| MEDIA-04HOME-05 | Jump back in | Recent plays | Start selected recent track | History available |
| MEDIA-04HOME-06 | On repeat | Songs you've played most this month | Start frequently played track | Ranked history available |
| MEDIA-04HOME-07 | Your daily mixes | Your favourite artists, blended with music like theirs | Open personalized mix | Mixes available |
| MEDIA-04HOME-08 | Forgotten favourites | Songs you liked but haven't played in a while | Play neglected liked track | Results available |
| MEDIA-04HOME-09 | Your playlists | Local playlist cards | Open playlist | Local lists exist |
| MEDIA-04HOME-10 | From your account | Account playlist cards | Open playlist detail | Linked account provides playlists |
| MEDIA-04HOME-11 | Provider card | Art and title from provider | Open detail or play item according to type | Provider returned shelves |

**States.** “No music yet” / “The music service didn't send anything back. Check the connection and try again.”; “Building your picks from what you play and like…” while personalized picks build; “FROM YOUTUBE MUSIC” marks provider section.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Keep provider shelves distinct from local history and personalized shelves. Activating a track supplies the shelf queue, not every item on the page.
**Settings that change it.** Online availability, account and play/like history.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicHomeScreen.kt`: `MusicHomeScreen`, `MusicHomeFeed`, `MusicHero`; `MusicScreen.kt`: Home callbacks.

### MEDIA-04DISC Discover

**What it’s for.** Find music inferred from listening history.
**Opens from.** Music → Discover (MEDIA-04B).
**Screenshot.** `tv-media-music-discover-detail.jpg`
**Layout.** Heading and subtitle, then rows for tracks, releases and performers.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04DISC-01 | Discover Weekly | Your weekly mixtape of fresh music — new every week | Play a track | Weekly mix exists |
| MEDIA-04DISC-02 | Release Radar | The latest albums and singles from artists you play | Open release detail | Releases exist |
| MEDIA-04DISC-03 | Fans also like | Artists close to the ones you play, that you haven't played yet | Open related artist | Artist suggestions exist |

**States.** “Music that's new to you, picked from what you love”; empty: “Discover is still learning” / “Play and like a few songs, then come back for a weekly mix, new releases and related artists.”.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Do not substitute general Explore data for personalized results.
**Settings that change it.** Play and like history.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicDiscoverScreen.kt`: `MusicDiscoverScreen`.

### MEDIA-04EXP Explore

**What it’s for.** Browse genres, moods, new releases and charts.
**Opens from.** Music → Explore (MEDIA-04C).
**Screenshot.** `tv-media-music-explore-detail.jpg`
**Layout.** Explore heading, mood tiles and horizontal release/chart shelves. A mood opens its own detail viewport.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04EXP-01 | BROWSE | Mood card action | Open that mood or genre | Mood entries present |
| MEDIA-04EXP-02 | New releases | Provider release shelf | Open selected release | Available |
| MEDIA-04EXP-03 | Charts | Provider charts shelf | Open selected chart collection | Available |
| MEDIA-04EXP-04 | Back | Arrow in mood detail | Return to Explore | Inside mood |

**States.** “Loading new releases and charts…”; empty: “Nothing to explore” / “The music service didn't send any moods or genres.”.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Selections and new-release/chart loading are separate.
**Settings that change it.** Provider access.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicExploreScreen.kt`: `MusicExploreScreen`, `MoodList`, `MoodDetail`.

### MEDIA-04LIB Library

**What it’s for.** Open saved collections, likes, history and offline music.
**Opens from.** Music → Library (MEDIA-04D).
**Screenshot.** `tv-media-music-library-detail.jpg`
**Layout.** Filters and view controls above shortcut cards and list/grid. Playlist detail and track lists replace content below the Music header.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04LIB-01 | Playlists | Category chip | Show playlists | Library |
| MEDIA-04LIB-02 | Songs | Category chip | Show songs | Library |
| MEDIA-04LIB-03 | Albums | Category chip | Show albums | Library |
| MEDIA-04LIB-04 | Artists | Category chip | Show artists | Library |
| MEDIA-04LIB-05 | Sort | Recent activity / A–Z / Most played | Change ordering | Library |
| MEDIA-04LIB-06 | Show as list | Layout icon | Switch from grid to list | Grid active |
| MEDIA-04LIB-07 | Show as grid | Layout icon | Switch from list to grid | List active |
| MEDIA-04LIB-08 | New playlist | Add icon | Open playlist name entry | Library |
| MEDIA-04LIB-09 | Liked Songs | Pinned card with count | Open liked track list | Library |
| MEDIA-04LIB-10 | Downloaded | Pinned card with offline count | Open downloaded Music | Library |
| MEDIA-04LIB-11 | History | Pinned card | Open listening history | Library |
| MEDIA-04LIB-12 | Collection card | Title, type and origin badge | Open collection; long press uses item actions when supplied | Collection exists |
| MEDIA-04LIB-13 | Play | Playlist or song-list action | Play current list from beginning | Nonempty list |
| MEDIA-04LIB-14 | Delete playlist | Playlist action | Delete local playlist | Local playlist detail |
| MEDIA-04LIB-15 | Shuffle | Song-list action | Shuffle the visible song list and play | Nonempty list |
| MEDIA-04LIB-16 | Download all | Song-list action | Request eligible audio transfers | Nonempty list |
| MEDIA-04LIB-17 | Search in this list | Song-list action | Open text filter for this list | Liked/history list |
| MEDIA-04LIB-18 | Sort | Song-list action | Cycle Recently added, Title A–Z, Artist A–Z | Liked/history list |
| MEDIA-04LIB-19 | All | Filter | Show all songs | Liked/history list |
| MEDIA-04LIB-20 | YouTube Music | Filter | Only YouTube songs | Liked/history list |
| MEDIA-04LIB-21 | This TV | Filter | Only this-TV songs | Liked/history list |
| MEDIA-04LIB-22 | Downloaded | Filter | Only songs with a downloaded copy | Liked/history list |

**States.** “Nothing here yet. Like songs, make playlists or play some music and they show up here.”; no track match “No songs match”; empty playlist “No songs yet” / “Add songs from Now Playing → Playlist.”.
**Remote.** Up/Down changes row; Left/Right moves through chips or grid; OK activates. Back from a list/detail returns to Library.
**Rules.** Provider lists and on-device lists are labeled separately. Search/sort/filter apply to the track list before Play or Shuffle takes a queue snapshot.
**Settings that change it.** Account, library/history data, downloads.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicLibraryPage.kt`: `MusicLibraryScreen`, `SongListPage`; `MusicLibraryScreen.kt`: `MusicLocalPlaylistScreen`.

### MEDIA-04LOCAL Local

**What it’s for.** Scan and play device audio; optionally transfer it.
**Opens from.** Music → Local (MEDIA-04E).
**Screenshot.** `tv-media-music-local-detail.jpg`
**Layout.** Heading and three action buttons above notices, transfer panels and On this device rows.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04LOCAL-01 | Scan | Changes to Scanning… while busy | Scan device and attached storage | Local header |
| MEDIA-04LOCAL-02 | Allow access | Permission action | Request storage permission | Permission missing |
| MEDIA-04LOCAL-03 | Scan again | Empty-state action | Repeat scan | No files found |
| MEDIA-04LOCAL-04 | Share | Changes to Stop while sharing | Start/stop LAN sharing | Share header item |
| MEDIA-04LOCAL-05 | Share over network | Transfer panel action | Start local share session, then reveal QR/address | Sharing off and local access ready |
| MEDIA-04LOCAL-06 | Stop sharing | Transfer panel action | Stop share session | Sharing on |
| MEDIA-04LOCAL-07 | Drive | Header action; switches to Working…, Cancel or Upload | Open Google Drive transfer panel | Local header |
| MEDIA-04LOCAL-08 | Connect Google Drive | Button | Start device sign-in; display sign-in QR and approval state | Drive not connected |
| MEDIA-04LOCAL-09 | Cancel | Button | Cancel pending sign-in | Drive waiting for approval |
| MEDIA-04LOCAL-10 | Upload local music | Button | Upload local tracks; show count progress | Connected and ready |
| MEDIA-04LOCAL-11 | Disconnect | Button | Disconnect Drive integration | Connected |
| MEDIA-04LOCAL-12 | Local track | Song metadata and file-derived art when present | Play selected track in device queue | Files indexed |

**States.** “Allow storage access” / “Nuvio needs permission to read music files on this device and on USB drives.”; “Scanning the device and connected drives…”; “No music found” / “Plug in a USB drive with audio files, then press Scan.”. Share can show “Finding the TV's network address…”. Drive shows “Waiting for approval…” or “Google Drive connected”.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Keep device scanning, LAN sharing, and Drive transfer separate; neither transfer changes what an indexed song points to.
**Settings that change it.** Storage permission, local files, network/Drive readiness.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicLocalScreen.kt`: `MusicLocalScreen`, `LocalSharePanel`, `LocalDrivePanel`.

### MEDIA-04SRCH Search

**What it’s for.** Find songs, videos, albums, artists and playlists.
**Opens from.** Music → Search (MEDIA-04F).
**Screenshot.** `tv-media-music-search-detail.jpg`
**Layout.** Query field, suggestions and category chips; results show a featured top result with type sections or a filtered results list.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04SRCH-01 | Search field | Search songs, albums, artists and playlists | Enter query | Search |
| MEDIA-04SRCH-02 | Suggestion | Provider suggestion text | Replace query and run search | Suggestions available |
| MEDIA-04SRCH-03 | All | Category chip | Show grouped results | Search |
| MEDIA-04SRCH-04 | Songs | Category chip | Show songs | Search |
| MEDIA-04SRCH-05 | Videos | Category chip | Show videos | Search |
| MEDIA-04SRCH-06 | Albums | Category chip | Show albums | Search |
| MEDIA-04SRCH-07 | Artists | Category chip | Show artists | Search |
| MEDIA-04SRCH-08 | Playlists | Category chip | Show playlists | Search |
| MEDIA-04SRCH-09 | TOP RESULT | Highlighted result | Play track or Open collection | Top result present |
| MEDIA-04SRCH-10 | Show all | Section action | Select matching category | Supported result group |
| MEDIA-04SRCH-11 | Result row | Title, metadata and art | Play item or open detail | Search returned item |

**States.** Before search: “Search music” / “Find a song, an album, an artist or a playlist.”. Empty query result: “No results”; copy identifies requested query. “Results” heads populated results.
**Remote.** Down from any top-bar button on Search lands on the search field. Use keyboard/IME for typing; D-pad moves between suggestions, chips, results; OK activates.
**Rules.** Filter changes the displayed result type; do not turn an album or artist into a playable song.
**Settings that change it.** Provider availability.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicSearchScreen.kt`: `MusicSearchScreen`, `SearchTopResult`, `SearchGroupHeader`; `MusicScreen.kt`: header focus.

### MEDIA-04DET Artist, album and playlist detail

**What it’s for.** Open a browsed music collection and play or download eligible music from it.
**Opens from.** Select a collection in Home, Discover, Explore, Library or Search.
**Screenshot.** `tv-media-music-collection.jpg`
**Layout.** Art, type/title, metadata and primary actions above track and related sections.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04DET-01 | Back | Arrow | Return to origin | Detail |
| MEDIA-04DET-02 | Play | Primary action | Start collection tracks in displayed order | Playable tracks exist |
| MEDIA-04DET-03 | Download all | Download action | Request downloads for eligible tracks | None yet downloaded |
| MEDIA-04DET-04 | Download rest | Download action | Request outstanding eligible tracks | Some downloaded |
| MEDIA-04DET-05 | Downloaded | Complete state | Shows completed downloads | All eligible tracks downloaded |
| MEDIA-04DET-06 | Track | Artwork, title, artist and optional download state | Play at this index in the collection | Track exists |
| MEDIA-04DET-07 | Popular | Artist-track section | Start selected popular track | Artist detail has tracks |
| MEDIA-04DET-08 | Related collection | Artwork and metadata | Drill into selected related item | Provider returned related items |

**States.** Downloads show “Preparing…” or percentage while running. No tracks: “Nothing to play” / “This page didn't list any tracks.”.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Opening collection detail does not restart the current track. Download state is independent of queue position.
**Settings that change it.** Provider metadata and offline state.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicDetailScreen.kt`: `MusicDetailScreen`, `MusicDetailHeader`; `MusicScreen.kt`: detail callbacks.

### MEDIA-04NOW Now Playing

**What it’s for.** Control a current track, inspect lyrics and manage upcoming playback.
**Opens from.** Current track chip in Music header.
**Screenshot.** `tv-media-music-now-playing-detail.jpg`
**Layout.** Full-screen player. Header actions above art/metadata and action chips; right-side Lyrics/Up Next/Info with seek and transport below.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04NOW-01 | Close | Header action | Close player surface; retain queue | Player open |
| MEDIA-04NOW-02 | Download this track | Download state action | Start a transfer | Eligible track not downloaded |
| MEDIA-04NOW-03 | Cancel download | Transfer action | Cancel current transfer | Starting/downloading |
| MEDIA-04NOW-04 | Retry download | Transfer action | Retry transfer | Failed |
| MEDIA-04NOW-05 | Downloaded | Complete label | Indicates local copy | Completed transfer |
| MEDIA-04NOW-06 | Canvas lyrics | Header action | Expand lyrics canvas | Normal player |
| MEDIA-04NOW-07 | Exit canvas | Header action | Return to split player | Canvas active |
| MEDIA-04NOW-08 | Music settings | Header action | Open Music settings | Player open |
| MEDIA-04NOW-09 | Open artist | Artist link | Open artist detail | Resolvable artist |
| MEDIA-04NOW-10 | Open album | Album link | Open album detail | Resolvable album |
| MEDIA-04NOW-11 | Like / Liked | Heart toggle | Change liked state | Track eligible |
| MEDIA-04NOW-12 | Playlist | Action chip | Open playlist picker | Current song |
| MEDIA-04NOW-13 | Radio | Action chip | Seed radio from current track | Supported track |
| MEDIA-04NOW-14 | Shuffle / Shuffle on | Toggle | Change queue shuffle | Current queue |
| MEDIA-04NOW-15 | Repeat | Repeat Off icon state | Activate Repeat all | Repeat Off |
| MEDIA-04NOW-16 | Repeat all | Repeat-all icon state | Activate Repeat one | Repeat All |
| MEDIA-04NOW-17 | Repeat one | Repeat-one icon state | Turn repeat Off | Repeat One |
| MEDIA-04NOW-18 | Music video | Action chip | Open track’s video view | Video available |
| MEDIA-04NOW-19 | Previous | Transport action | Go to previous track | Transport visible |
| MEDIA-04NOW-20 | Play | Center transport | Resume | Paused |
| MEDIA-04NOW-21 | Pause | Center transport | Pause | Playing |
| MEDIA-04NOW-22 | Next | Transport action | Advance queue | Transport visible |
| MEDIA-04NOW-23 | Seek | 24 dp focusable bar and elapsed/total | Left/Right −/+1.5% of duration; clamp to media endpoints | Transport visible |
| MEDIA-04NOW-24 | Lyrics | Panel tab | Open lyrics | Player open |
| MEDIA-04NOW-25 | Up next | Panel tab | Open future queue | Player open |
| MEDIA-04NOW-26 | Info | Panel tab | Open metadata | Player open |

**States.** “Nothing playing” without a current track. Source line describes the playing source, not the account. Download labels reflect current item status only.
**Remote.** D-pad moves spatially among visible controls; on seek, Left/Right adjusts playback instead of leaving the bar. OK activates. Back leaves the current child panel before leaving Music.
**Rules.** Changing the surface does not destroy the player queue. Player-only timer and queue differ from saved settings.
**Settings that change it.** Music playback settings and per-track provider capabilities.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicNowPlayingScreen.kt`: `MusicNowPlayingScreen`, `NowSeekBar`, `nextNowButton`; `MusicScreen.kt`: overlay callbacks.

### MEDIA-04NOWQ Up Next

**What it’s for.** Inspect and jump within the existing queue.
**Opens from.** Now Playing → Up Next.
**Screenshot.** `tv-media-music-queue.jpg`
**Layout.** Remaining tracks in a vertical list, no previous/jumped tracks.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04NOWQ-01 | Queue track | Order, art, title and artist | Move focus to Play then jump to this index | Track lies after current queue index |

**States.** “The queue starts over when this ends.” in Repeat All when no future entries; otherwise “This is the last track in the queue.”.
**Remote.** Up/Down moves through future rows. Down from last row returns to Play; OK jumps.
**Rules.** Key rows by track plus absolute queue position so duplicates and index shifts remain distinct.
**Settings that change it.** Queue and repeat mode.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicNowPlayingScreen.kt`: `QueuePanel`, `UpNextRow`.

### MEDIA-04NOWL Lyrics and canvas

**What it’s for.** Follow timed lyrics or read plain lyrics.
**Opens from.** Now Playing → Lyrics or Canvas lyrics.
**Screenshot.** `tv-media-music-lyrics.jpg`
**Layout.** Lyrics in right panel or expanded canvas; active timed line highlighted.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04NOWL-01 | Timed line | Cue text | Read-only; follow the line matching playback position | Synchronized lyrics |
| MEDIA-04NOWL-02 | Plain lyrics | Text without cue times | Read without seeking | Plain lyrics result |
| MEDIA-04NOWL-03 | Exit canvas | Header action | Return to normal player | Canvas expanded |

**States.** “Play a track to see its lyrics.”, “No lyrics found for this track.”, or “Lyrics aren't time-synced for this track.”. Loading is separate from no lyrics.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Highlight uses the last cue at or before playback position. It scrolls the active line into view, centered in canvas. Word timings drive the left-to-right reveal; otherwise the sweep ends at the sung end, next cue, or four seconds after the cue. Lyrics are not seek controls.
**Settings that change it.** Current track, lyric availability, playback speed.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicNowPlayingScreen.kt`: `LyricsPanel`.

### MEDIA-04NOWI Info

**What it’s for.** Read current track metadata.
**Opens from.** Now Playing → Info.
**Screenshot.** `tv-media-music-track-info.jpg`
**Layout.** Label/value rows at right.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04NOWI-01 | Album | Album or Single | Read metadata | Info panel |
| MEDIA-04NOWI-02 | Artist | Artist or Unknown artist | Read metadata | Info panel |
| MEDIA-04NOWI-03 | Duration | Duration or dash | Read metadata | Info panel |
| MEDIA-04NOWI-04 | Source | Playback origin | Read metadata | Info panel |
| MEDIA-04NOWI-05 | Format | Audio/video origin type | Read metadata | Info panel |
| MEDIA-04NOWI-06 | Library | Liked / Not liked | Read library state | Info panel |

**States.** Missing metadata has fallbacks, not selectable rows.
**Remote.** D-pad returns to tabs/transport; the label/value list does not activate.
**Rules.** Do not infer a source account or quality from the format label.
**Settings that change it.** Track and liked state.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicNowPlayingScreen.kt`: `NowInfoPanel`.

### MEDIA-04PL Add to playlist

**What it’s for.** Save current track to a local collection.
**Opens from.** Playlist in Now Playing.
**Screenshot.** `tv-media-music-playlist-picker.jpg`
**Layout.** Overlay with New playlist, existing playlists and Cancel.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04PL-01 | New playlist | Creation action | Open name entry and add track to new list | Picker open |
| MEDIA-04PL-02 | Playlist | Existing name and cover | Add track to selected list | Local list available |
| MEDIA-04PL-03 | Cancel | Dismiss action | Return without adding | Picker open |

**States.** No existing playlists does not remove creation action.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Saving does not alter the running playback queue.
**Settings that change it.** Local library.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicNowPlayingScreen.kt`: `PlaylistPickerOverlay`; `MusicScreen.kt`: playlist callbacks.

### MEDIA-04VID Music video

**What it’s for.** Watch the song’s video while retaining Music queue context.
**Opens from.** Music video in Now Playing.
**Screenshot.** `tv-media-music-video.jpg`
**Layout.** Video with transport and optional Up Next overlay.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04VID-01 | Back to Now Playing | Header button | Return to audio player | Video open |
| MEDIA-04VID-02 | Previous track | Transport | Previous track | Controls open |
| MEDIA-04VID-03 | Back 10 seconds | Transport | Seek −10 seconds | Controls open |
| MEDIA-04VID-04 | Play | Center action | Resume video | Paused |
| MEDIA-04VID-05 | Pause | Center action | Pause video | Playing |
| MEDIA-04VID-06 | Forward 10 seconds | Transport | Seek +10 seconds | Controls open |
| MEDIA-04VID-07 | Next track | Transport | Next track | Controls open |
| MEDIA-04VID-08 | Shuffle / Shuffle on | State toggle | Shuffle music queue | Controls open |
| MEDIA-04VID-09 | Repeat / Repeat all / Repeat one | State toggle | Cycle Off → All → One → Off | Controls open |
| MEDIA-04VID-10 | Up next | Queue action | Open queued tracks | Queue available |
| MEDIA-04VID-11 | Close | Queue close button | Close Up Next | Queue panel open |
| MEDIA-04VID-12 | Switch to audio | Transport | Resume song as audio | Controls open |
| MEDIA-04VID-13 | Back to song | Recovery button | Return to audio | Video failed |

**States.** “MUSIC VIDEO”; “Back resumes the song”; errors “Video unavailable”, “This music video couldn't be loaded.”, “This music video couldn't be played.”.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Back resumes the song rather than ending the Music queue.
**Settings that change it.** Music track with video, queue, shuffle and repeat.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicVideoPlayerScreen.kt`: `MusicVideoPlayerScreen`, video controls and queue.

### MEDIA-04SET Music settings

**What it’s for.** Adjust Music playback, sound, download quality and sleep timer.
**Opens from.** Music settings from Music header or Now Playing.
**Screenshot.** `tv-media-music-settings.jpg`
**Layout.** Drawer sections in order: Playback, Sound, Downloads, Timer; browsing switches and Integrations are separate rows.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04SET-01 | Audio quality | Low / Medium / High | Ceilings 96 / 192 / 320 kbps; default High | Playback |
| MEDIA-04SET-02 | Autoplay | Off / On | Start radio when queue ends; default On | Playback |
| MEDIA-04SET-03 | Track transition | Gapless / Fade 2 seconds / Fade 4 seconds | Set fade length; default Gapless | Playback |
| MEDIA-04SET-04 | Skip silence | Off / On | Skip long silence; default Off | Playback |
| MEDIA-04SET-05 | Playback speed | 0.75x / 1x / 1.25x / 1.5x / 2x | Change music speed; default 1x | Sound |
| MEDIA-04SET-06 | Equalizer | Off / Flat / Bass / Vocal / Rock | Apply preset; default Off | Sound |
| MEDIA-04SET-07 | Download quality | Low / Medium / High | Download ceiling 96 / 192 / 320 kbps; default High | Downloads |
| MEDIA-04SET-08 | Sleep timer | Off / 15 / 30 / 45 / 60 / 90 minutes | Schedule pause; default Off | Exactly when runtime is attached |
| MEDIA-04SET-09 | Keep playing while browsing | Switch | Continue across browsing until video playback interrupts | Drawer browsing section |
| MEDIA-04SET-10 | Background play | Switch | Allow background play | Drawer browsing section |
| MEDIA-04SET-11 | Integrations | Navigation row | Open provider integrations | Drawer |

**States.** “Playback, sound, downloads and timers”; equalizer either “Applied to the music player.” or “Not supported on this device; the choice is remembered.”; timer shows time until pause.
**Remote.** Up/Down between rows. Left/Right changes choice; OK on navigation opens child. Back closes drawer.
**Rules.** Saved choices are Music preferences; they do not change video settings. Music settings are also editable before a runtime exists, except the unsaved sleep timer.
**Settings that change it.** Profile/sharing policy and runtime equalizer availability.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicSettingsScreen.kt`: `MusicSettingsScreen`, `MusicSettingsBody`, `MusicBrowseSwitches`; `MusicSettings.kt`: `MusicSettingsStore`.

### MEDIA-04INT Music integrations

**What it’s for.** Configure optional servers, scrobbling and add-on sources.
**Opens from.** Music settings → Integrations.
**Screenshot.** `tv-media-music-integrations-detail.jpg`
**Layout.** Separate scrollable cards for Navidrome, Last.fm, Sources and WebDAV.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04INT-01 | Link Navidrome | Action | Open Navidrome setup | Not configured |
| MEDIA-04INT-02 | Open Navidrome | Action | Open connected library | Configured |
| MEDIA-04INT-03 | Username | Last.fm field | Enter account username | Last.fm available and signed out |
| MEDIA-04INT-04 | Password | Last.fm field | Enter masked password | Last.fm available and signed out |
| MEDIA-04INT-05 | Log in | Last.fm action | Request sign-in | Last.fm available and signed out |
| MEDIA-04INT-06 | Link with phone | Last.fm action | Open local phone setup | Supported and signed out |
| MEDIA-04INT-07 | Turn scrobbling on | Action | Start scrobbling | Linked, disabled |
| MEDIA-04INT-08 | Turn scrobbling off | Action | Stop scrobbling | Linked, enabled |
| MEDIA-04INT-09 | Sign out | Action | End Last.fm session | Linked |
| MEDIA-04INT-10 | Add a source | Action | Open Sources | No add-ons |
| MEDIA-04INT-11 | Manage sources | Action | Open Sources | One or more add-ons |
| MEDIA-04INT-12 | Set up WebDAV | Action | Open WebDAV setup | Not configured |
| MEDIA-04INT-13 | Open WebDAV | Action | Browse WebDAV | Configured |

**States.** Last.fm unavailable uses “Last.fm sign-in isn't configured in this build.”; linked services indicate connected state without replacing setup controls.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Last.fm scrobbling does not supply the music stream. Navidrome, WebDAV and add-on source settings are separate.
**Settings that change it.** Provider configuration and availability.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicIntegrationsScreen.kt`: `MusicIntegrationsScreen`, `IntegrationCard`.

### MEDIA-04ACCT YouTube Music account

**What it’s for.** Link, switch or remove a Music login.
**Opens from.** Account icon in Music header.
**Screenshot.** `tv-media-music-account.jpg`
**Layout.** Account header and signed-out card, code panel, or account list.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04ACCT-01 | Sign in with a TV code | Signed-out action | Request TV code | Signed out |
| MEDIA-04ACCT-02 | Add another account | Account-list action | Request code for another account | Signed in |
| MEDIA-04ACCT-03 | Account row | Name/avatar and current marker | Select account | Stored account list |
| MEDIA-04ACCT-04 | Applies to | Scope action | Change/browse profile scope | Signed in |
| MEDIA-04ACCT-05 | Sign out of YouTube Music | Account action | Sign out from YouTube Music | Signed in |
| MEDIA-04ACCT-06 | Cancel | Code-panel action | Cancel pending sign-in | Code displayed |

**States.** “Not signed in”, “Waiting for sign-in approval”, code and sign-in instructions, then current-account state. Do not publish an actual QR, address, code or account identity.
**Remote.** D-pad moves among visible sections and shelves; OK opens or plays the focused item; Back returns to the parent page.
**Rules.** Account selection changes provider-backed data; local files do not require sign-in.
**Settings that change it.** Profile/sharing policy and sign-in availability.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/`: `MusicAccountScreen.kt`: `MusicAccountScreen`, `SignInCodePanel`, `AccountsPanel`, `SignedOutPanel`.

### MEDIA-04SRC Sources

**What it’s for.** Add, test and configure an optional music playback source.
**Opens from.** Integrations → Add source or Manage sources. Back closes.
**Screenshot.** `tv-media-music-sources.jpg`
**Layout.** Add an addon card, Prefer addon playback card, then one card per source.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04SRC01 | Addon URL | Text field | Enter an addon endpoint | Always |
| MEDIA-04SRC02 | Test & add | “Checking...” during validation | Validate and add accepted manifest | Add card |
| MEDIA-04SRC03 | Prefer addon playback | Off / On | Try enabled matching sources before YouTube audio; default Off | Always |
| MEDIA-04SRC04 | Quality | Provider-supplied quality name | Cycle provider values, wrap at end | Source offers multiple values |
| MEDIA-04SRC05 | Test | Button | Check installed source; report manifest name/version or failure | Each source; disable all tests while in progress |
| MEDIA-04SRC06 | Turn off | Button | Skip source in search/playback | Enabled source |
| MEDIA-04SRC07 | Turn on | Button | Restore source availability | Disabled source |
| MEDIA-04SRC08 | Remove | Button | Remove source from registry | Installed source |

**States.** “No sources yet”; “The addon didn't answer.” on fallback test failure; disabled rows say “This source is skipped in search and playback.” Test errors from the source take precedence over generic error.
**Remote.** Up/Down across cards, Left/Right across each action row, OK activates; Back returns to Integrations.
**Rules.** Preference applies to matching tracks, not to replacing the online catalog; disabled providers cannot win. Do not assume all providers expose the same qualities.
**Settings that change it.** Prefer addon playback and active Music profile/sharing.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/MusicSourcesScreen.kt`: `MusicSourcesScreen`, `SourceCard`, `SourcePill`; `MusicAddonRegistry`.

### MEDIA-04NAV Navidrome

**What it’s for.** Browse and play from a compatible music server.
**Opens from.** Integrations → Navidrome. Unconfigured opens setup; configured opens library.
**Screenshot.** `tv-media-music-navidrome.jpg` · `tv-media-music-navidrome-setup.jpg` · `tv-media-music-navidrome-album.jpg` · `tv-media-music-navidrome-playlist.jpg`
**Layout.** Header and server actions; setup has separate QR and manual cards. Library switches between Albums and Playlists; detail is a child view with cover and tracks.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04NAV01 | Refresh | Header button | Reload linked library | Configured |
| MEDIA-04NAV02 | Server | Header button | Open connection editor | Configured |
| MEDIA-04NAV03 | Link with phone | QR and status | Start or use phone setup | Setup |
| MEDIA-04NAV04 | Show new QR | Button | Refresh setup link | Setup with QR state |
| MEDIA-04NAV05 | Server URL | Manual entry | Set server address | Setup |
| MEDIA-04NAV06 | Username | Manual entry | Set login name | Setup |
| MEDIA-04NAV07 | Password | Masked entry | Set login password | Setup |
| MEDIA-04NAV08 | Connect | “Connecting…” while busy | Verify/save server connection | Setup |
| MEDIA-04NAV09 | Cancel | Button | Leave editing | Existing server being edited |
| MEDIA-04NAV10 | Albums | Filter | List albums | Configured library |
| MEDIA-04NAV11 | Playlists | Filter | List provider playlists | Configured library |
| MEDIA-04NAV12 | Album | Cover/title/artist | Open album detail | Album list |
| MEDIA-04NAV13 | Playlist | Name and owner if available | Open playlist detail | Playlist list |
| MEDIA-04NAV14 | Play album | Button | Start track list | Album detail |
| MEDIA-04NAV15 | Play | Button | Start playlist | Playlist detail |
| MEDIA-04NAV16 | Save to Library | Button | Save a library copy/reference from source playlist | Playlist detail |
| MEDIA-04NAV17 | Track | Track row | Play at this position | Nonempty detail |

**States.** Loading and connection failures are distinct from no albums, no playlists or empty collection. Phone panel shows waiting-for-phone state and masks secrets. Screenshots must use dummy state, never an actual QR/address.
**Remote.** D-pad across header/setup and down into list; OK opens item, text field or action. Back closes detail before leaving the server.
**Rules.** Server changes do not imply changing the YouTube Music account. Play uses the active collection and selected start index.
**Settings that change it.** Server configuration and profile sharing.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/MusicNavidromeScreen.kt`: `MusicNavidromeScreen`, `NavidromeSetupContent`, `NavidromePhoneCard`, `NavidromeManualCard`, `MusicLibraryContent`, `AlbumDetailContent`, `PlaylistDetailContent`.

### MEDIA-04DAV WebDAV

**What it’s for.** Browse folders and play audio files from a WebDAV server.
**Opens from.** Integrations → WebDAV. Back closes setup, moves up from a subfolder, or returns to the parent surface.
**Screenshot.** `tv-media-music-webdav.jpg` · `tv-media-music-webdav-setup.jpg`
**Layout.** Header above connection form or breadcrumb/folder list with folder and file entries.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04DAV01 | Refresh | Header button | Reload current folder | Configured browser |
| MEDIA-04DAV02 | Server | Header button | Edit connection | Configured browser |
| MEDIA-04DAV03 | Link with phone | Header button | Open phone setup | Offered by host route |
| MEDIA-04DAV04 | Server URL | Required field | Enter endpoint | Setup |
| MEDIA-04DAV05 | Username | Optional field | Enter credentials | Setup |
| MEDIA-04DAV06 | Password | Optional masked field | Enter credentials | Setup |
| MEDIA-04DAV07 | Connect | Button | Save validated configuration | New server |
| MEDIA-04DAV08 | Save changes | Button | Update connection | Editing |
| MEDIA-04DAV09 | Cancel | Button | Close edit form without applying changes | Editing |
| MEDIA-04DAV10 | Back | Breadcrumb action | Move to parent | Nested folder |
| MEDIA-04DAV11 | Play folder | Button | Play available audio in current folder | Playable files present |
| MEDIA-04DAV12 | Folder | Name, Folder subtitle | Descend into folder | Folder result |
| MEDIA-04DAV13 | Audio file | Name and size | Start playback at selected file | File result |

**States.** Invalid URL is reported separately from network failure and an empty directory. Empty folder is not a sign-out. No real server data in screenshots.
**Remote.** D-pad changes focused field or row, OK opens directory or plays an audio result, Back closes child state or returns toward root.
**Rules.** Do not navigate above configured root. Do not include directories in audio queue.
**Settings that change it.** WebDAV config and availability.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/MusicWebDavScreen.kt`: `MusicWebDavScreen`, `WebDavConnectForm`, `WebDavBrowser`, `WebDavRow`.

### MEDIA-04PTY Music Party

**What it’s for.** Let nearby guests submit songs to the host’s Music queue. This is not the film/TV Watch Party.
**Opens from.** Party in Music header. Back closes the page; End party stops the session.
**Screenshot.** `tv-media-music-party-start.jpg` · `tv-media-music-party-active.jpg`
**Layout.** Intro and Start party before activation. Active screen shows join QR/status, host actions, current track and progress, requests and Up Next.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-04PTY01 | Start party | Primary button | Open guest queue session | Inactive |
| MEDIA-04PTY02 | Approval: Off | Host toggle | Require approval for additions | Active, approval off |
| MEDIA-04PTY03 | Approval: On | Host toggle | Turn off approval requirement | Active, approval on |
| MEDIA-04PTY04 | Lock | Host button | Stop new additions | Additions unlocked |
| MEDIA-04PTY05 | Unlock | Host button | Reopen additions | Additions locked |
| MEDIA-04PTY06 | Skip | Host transport | Advance current song | Active |
| MEDIA-04PTY07 | Clear up next | Host action | Empty future queue | Active, queue available |
| MEDIA-04PTY08 | Approve {title} | Request action | Admit request to queue | Request waiting |
| MEDIA-04PTY09 | Decline {title} | Request action | Dismiss request | Request waiting |
| MEDIA-04PTY10 | Remove queue entry | Trash action | Remove one future song | Queued entry |
| MEDIA-04PTY11 | End party | Host button | Stop guest session | Active |

**States.** Join card shows a QR/address when reachable and a network warning otherwise. Up to three requests shown plus count for remaining requests. “Waiting for the first song.” or “Nothing queued. Guests can add the next one.” according to playback/queue state. Do not include a live join QR or address in reference screenshots.
**Remote.** D-pad across host buttons and into Requests or Up Next; OK activates selected action. Back returns to Music without selecting any host action.
**Rules.** Lock prevents additions; approval gates admissions; neither substitutes for End party. Queue mutations operate on the host’s next tracks, not a synchronized guest playback timeline.
**Settings that change it.** Network availability, approval and lock state.
**Code.** `music-tv/kotlin/com/nuvio/tv/music/MusicPartyScreen.kt`: `MusicPartyScreen`, `PartyStartContent`, `PartyActiveContent`, `PartyPendingRow`, `PartyQueueRow`.

### MEDIA-05 Basic Music files, queue, playlists and connection dialogs

**What it's for.** Browse local files and servers in the lightweight Music experience.
**Opens from.** Basic Music surface, then select device, network source or saved collection. Back removes one history entry or dismisses modal.
**Screenshot.** `tv-media-music-basic.jpg` · `tv-media-music-basic-queue.jpg` · `tv-media-music-basic-server.jpg`
**Layout.** Media page title/subtitle, top action row, then list. Song row with weighted title/artist column and Options separated by 12 dp. Option modal gaps 10 dp; server form gaps 12 dp, last action row 10 dp.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-05A | Back | Action | Pop one library page | Inside library page |
| MEDIA-05B | On this TV | Action | Ask permission or open On this TV and USB | Top-level |
| MEDIA-05C | Previous | Action | Previous queue item | Playing track exists |
| MEDIA-05D | Pause | Action | Pause | Playing |
| MEDIA-05E | Play | Action | Resume | Paused |
| MEDIA-05F | Next | Action | Next queue item | Current track exists |
| MEDIA-05G | Queue | Action | Open Up next | Current track exists and not already in queue |
| MEDIA-05H | Choose files | Action | Launch multiple-audio-document picker | Top-level, no current track |
| MEDIA-05I | Find | Action | Open Find a track (Artist or title) | Tracks available |
| MEDIA-05J | Shuffle off | Action | Turn shuffle on | Nonempty queue, off |
| MEDIA-05K | Shuffle on | Action | Turn shuffle off | Nonempty queue, on |
| MEDIA-05L | Repeat off | Action | Advance repeat mode | Nonempty queue, off |
| MEDIA-05M | Repeat all | Action | Advance repeat mode | Nonempty queue, all |
| MEDIA-05N | Repeat one | Action | Advance repeat mode | Nonempty queue, one |
| MEDIA-05O | −10 s | Action | Seek backwards 10 seconds | Nonempty queue |
| MEDIA-05P | +10 s | Action | Seek forward 10 seconds | Nonempty queue |
| MEDIA-05Q | Save playlist | Action | Open playlist-name prompt | Nonempty queue |
| MEDIA-05R | Clear search | Current filter as detail | Clear text filter | Nonblank filter |
| MEDIA-05S | Options | Action | Open current track actions | Track row |
| MEDIA-05T | Remove playlist | “Your files will be kept.” | Remove list, not file | Saved-list page |
| MEDIA-05U | Refresh | Action | Reload current listing | Not saved list/queue |
| MEDIA-05V | Add to queue | Action | Append track | Track options |
| MEDIA-05W | Add to favorites | Action | Append to Favorites | Not favorite |
| MEDIA-05X | Remove from favorites | Action | Remove from Favorites | Favorite |
| MEDIA-05Y | Connect | Action | Test/save connection if URL nonblank | Server form |
| MEDIA-05Z | Disconnect | Action | Remove connection | Previously connected |
| MEDIA-05AA | Cancel | Action | Dismiss | Server or track modal |

**States.** “Audio access was declined. You can select individual files instead.”, “This TV has no system file picker. Try On this TV.”, “Opening library…”, “Loading…”, “No music found here.”, “Could not load this music. Check the source and try again.”, “Playback failed. Check your file or server and try again.” Server: “Checking server…”, “Disconnected.”, “Connected.”, “Connection failed. Check the HTTPS address and sign-in details.” Playlist duplicate or blank: “Choose a new playlist name.”
**Remote.** Up/Down for list, Left/Right for inline actions, OK plays/opens. Select files uses Android system UI. Back returns to previous history item. Server focuses address first after a frame.
**Rules.** Find compares case-insensitive title or artist and clears on page/refresh. Queue plays the currently shown list starting at chosen item. Store read access for chosen files if platform grants it. Server form fields are address, Username, Password (masked); no credential values in fixtures.
**Settings that change it.** Source configuration and current Music session/collection state.
**Code.** `app/src/main/java/com/nuvio/tv/mediaextras/MusicScreen.kt` `MusicScreen`, `ServerDialog`, `browse`; `MusicSession.kt`, `FullMusicScreen.kt` in same package.

### MEDIA-06 Music Downloads

**What it's for.** Monitor audio transfers and play completed audio offline.
**Opens from.** Music › Downloads and eligible download actions. Back dismisses route.
**Screenshot.** `tv-media-music-downloads.jpg`
**Layout.** Downloads header, transfer controls, optional Wi-Fi banner, then preparing, downloading, needs attention and on-device groups.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-06A | Back | Header action | Close downloads | Route |
| MEDIA-06B | Pause all | Action | Pause queue | Transfer queue control, not paused |
| MEDIA-06C | Resume all | Action | Resume queue | Paused queue |
| MEDIA-06D | Clear Finished | Action | Clear completed/failed entries using Downloads service | Completed or failed entries |
| MEDIA-06E | Remove download | Trash row action | Remove download entry/file | Completed or failed item |
| MEDIA-06F | Retry | Failed row primary action | Retry transfer | Failed transfer |
| MEDIA-06G | Active download | Progress row | Cancel transfer | Queued, downloading or paused |
| MEDIA-06H | Downloaded track | Title, artist, status and size | Play completed tracks starting at selection | Completed item |

**States.** “Preparing {count} tracks…”, “Waiting”, “Downloading · {percent}%” or “Downloading · {percent}% of {size}”, “Paused · {percent}%”, “Downloaded · plays offline”, “Download failed · choose to retry”. Unmetered hold: “Waiting for Wi-Fi. Downloads resume on an unmetered network.” Empty: “No downloads yet” / “Choose Download on an album, playlist or track to keep it offline.”
**Remote.** Arrows visit header actions and item rows; OK handles selected action; Back closes.
**Rules.** Percentage is transfer progress, not audio play position. This screen groups by transfer state; completed items form the offline playback queue. Do not include failed/currently transferring items.
**Settings that change it.** Wi-Fi-only download policy, quality and location.
**Code.** `music-tv/.../MusicDownloadsScreen.kt` `MusicDownloadsScreen`, `statusLabel`; `MusicDownloads.kt`, `MusicLocalDownloads.kt`.

### MEDIA-07 VPN profiles, routing, credentials and import

**What it's for.** Import provider config and select what the app routes through it.
**Opens from.** Settings VPN profiles; Back from picker/confirmation restores the specific row.
**Screenshot.** `tv-media-vpn.jpg` · `tv-media-vpn-scope.jpg` · `tv-media-vpn-profile.jpg` · `tv-media-vpn-credentials.jpg`
**Layout.** Settings surface: status card if connected; Import group, Automatic protection/scope group, Saved profiles group. Native picker opens over settings, with fallback help dialog if unavailable.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| MEDIA-07A | WireGuard | Configuration file action | Open WireGuard import picker | Import group |
| MEDIA-07B | OpenVPN | Configuration file action | Open OpenVPN import picker | Import group |
| MEDIA-07C | Automatic protection | Current mode and description | Open Off / HTTP streams only / HTTP + HTTPS streams / Full app selection | Scope group |
| MEDIA-07D | Apply VPN settings to | All profiles or Only this profile | Save shared vs override policy | Scope group |
| MEDIA-07E | Allow LAN access | Switch | Allow local network access around VPN | Scope group |
| MEDIA-07F | Live TV around VPN | Current preference | Cycle automatic fallback / Off according to controller | Scope group |
| MEDIA-07G | Trailers outside VPN | Switch | Route trailer traffic directly | Scope group |
| MEDIA-07H | Saved profile | Name, kind, selected marker and login status | Open profile menu | Profile exists |
| MEDIA-07I | Select | Menu action | Select this profile | Readable and not selected |
| MEDIA-07J | Clear selection | Menu action | Clear current profile | Readable and selected |
| MEDIA-07K | Service credentials | Menu action | Open provider username/password prompt | Profile calls for credentials |
| MEDIA-07L | Remove | Menu action | Open remove confirmation | Profile exists |
| MEDIA-07M | Save credentials | Primary action | Save entered service credentials | Credential dialog |
| MEDIA-07N | Cancel | Action | Dismiss without mutation | Confirmation or credential dialog |

**States.** Initial no config: “No saved profiles. Import a configuration to get started.” Without selection: “Choose a VPN profile first. The VPN stays off until one is chosen.” Import note: “Import a self-contained OpenVPN or WireGuard profile. OpenVPN providers may require separate service credentials.” Do not report a selected profile as connected until status confirms. Check on screen: device system consent UI.
**Remote.** Up/Down rows, OK opens selection; Back returns to initiating row. Native picker cancellation leaves unchanged settings.
**Rules.** Off disables protection. HTTP streams only covers HTTP playback and playlist/guide updates; HTTPS stays normal. HTTP + HTTPS streams also covers HTTPS playback/playlist/guide updates but not other app traffic. Full app protects app internet traffic. All profiles shares default; Only this profile isolates override. Store configs and credentials locally; never display raw config.
**Settings that change it.** Saved profile selection, scope, shared settings, LAN and trailer/Live TV fallback choices.
**Code.** `app/src/main/java/com/nuvio/tv/ui/screens/settings/VpnSettingsContent.kt` `VpnSettingsContent`, `modeTitle`, `modeDetail`; `VpnSettingsController`.

**Coverage check.** NuTube browsing/feed/search/account/channel/playlist/card menu MEDIA-01, player and sheet destinations MEDIA-02, download/location MEDIA-03. Music online tabs/detail/source/player/settings/account/party MEDIA-04, basic local/server/queue/options MEDIA-05, downloads MEDIA-06. VPN import/scope/selection/credentials/removal MEDIA-07. Field-by-field full Music and NuTube setup detail and the exact remaining provider-specific errors are not exhausted here.

## Still to check

- `MEDIA-01` — Verify all account, search and item-menu states including provider errors.
- `MEDIA-02` — Separate optional NuTube player menus and caption-specific controls; verify missing/disabled choices in code and appearance on screen.
- `MEDIA-03` — Verify format lookup, cancellation, retry and free-space messages.
- `MEDIA-04HOME–MEDIA-04DET` — Verify each browse route’s focus, empty/error text and continuation states.
- `MEDIA-04NOW–MEDIA-04VID` — Verify queue, lyrics/video focus return and individual option rows.
- `MEDIA-04SET` — Separate each quality, transition, speed, equalizer and sleep choice into its own row.
- `MEDIA-04INT–MEDIA-04PTY` — Verify source forms, authentication and party state copy for every failure/empty result.
- `MEDIA-05` — Verify Basic Music file picker and connection-dialog controls separately from Full Music.
- `MEDIA-06` — Verify Music download permissions, destination and provider errors.
- `MEDIA-07` — Verify protocol-specific save/import credential errors and check the OS VPN prompt on screen.
