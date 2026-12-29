# Settings, profiles and first start

## Settings

**Seen on a TV:** `r90-settings-sports.png`, `r91-appearance.png`.

These are ordinary app pages, not the Live TV `MuiScale` canvas. At the captured 1080p density, 1 dp is 2 px. The Settings rail is 220 dp (440 px) wide and sits to the left of the detail pane (`ui/screens/settings/SettingsScreen.kt:825–835`). The rail restores its previous focus when re-entered (`SettingsScreen.kt:838–845`).

In the captures, the Settings surface begins around x=172, y=48 and ends around x=1856, y=1032. The rail pills run approximately x=212–652; detail content starts at x=684. The selected section has an outlined pill. The focused Sports action has a heavier outline. The rail and detail content scroll independently; the rail displays up/down indicators when needed. These observations are from the captures, not dimensions established in source.

## Settings shell details

**Seen on a TV:** `r90-settings-sports.png`, `r91-appearance.png`.

| Element | Source size / behavior |
|---|---|
| Outer container | 28 dp corner radius (`ui/theme/ComponentTokens.kt:158`); capture approximately 1684 × 984 px. |
| Rail | 220 dp wide; each rail pill at least 56 dp high, 18 dp horizontal content inset (`SettingsScreen.kt:825–835`, `SettingsDesignSystem.kt:383–388,425–435`, `ComponentTokens.kt:160`). |
| Detail group | 18 dp radius, 14 dp internal padding and 10 dp spacing (`ComponentTokens.kt:159`, `SettingsDesignSystem.kt:707–718`). |
| Action and switch | At least 62 dp high with 18 dp horizontal inset; disabled controls cannot receive focus and use 40% content alpha. Action has optional icon, value and chevron; switch has a trailing toggle (`SettingsDesignSystem.kt:740–786,831–877`). |
| Default focus | Idle action uses page background; focus adds a ring, without scale animation. Selected rail pill has a thin ring and card background; focused rail gets a stronger ring (`SettingsDesignSystem.kt:164–188,401–424`). |
| Search | Activating the search row opens a text dialog. Confirm trims the query. Search is case-insensitive, matches words in title and context, ranks exact titles first, then prefixes, title matches and context matches; results sort by rank and title. Empty results show a note (`MainSettingsSearch.kt:112–163,167–183`). Selecting a result jumps to the target and requests focus if enabled (`MainSettingsSearch.kt:83–100`). |

Settings Style is a profile preference. Default is **Default** (internal `CLASSIC`), including when an invalid saved value is encountered (`data/local/ThemeDataStore.kt:70–76`; English labels `res/values/strings.xml:421–426`).

| Choice | Appearance |
|---|---|
| Default | Rounded cards and pill-shaped rows. |
| Minimal | Flat rows with 12 dp rounded corners. |
| Top Bar | Navigation tabs at top; flat rows with 10 dp rounded corners. |

The alternative row shapes and focus treatments are in `SettingsDesignSystem.kt:108–110,134–155,164–188`. Style option cards have 18 dp corners, a selected ring, a stronger focus ring, and 10 dp gaps (`ThemeSettingsScreen.kt:270–284,505–542`).

## Settings sections in rail order

`SettingsScreen.kt:176–202,1030–1240` maps the rail to the inline panels. `SettingsCatalog.kt:12–57` defines order and visibility. Account is primary-profile only; Watch party is conditional; NuTube depends on build availability; Debug is debug-only and absent in Essential. The separate Profiles and Experience entries are never shown. An em dash means no saved value or no Android-only dependency, depending on the column. Other than the two captured panels, rows are from source only.

### Search Settings
| English label | Control | Default | Android only |
|---|---|---|---|
| Search Settings | Text dialog; results are action rows | Empty query (`MainSettingsSearch.kt:112–163`) | — |

### Account
| English label | Control | Default | Android only |
|---|---|---|---|
| Sign In with QR / Sign In | Action; second label for email/password builds | Signed out (`AccountSettingsContent.kt:108–136`) | — |
| Watch Stats | Action under sign-in; also shown when signed in | — (`AccountSettingsContent.kt:136,174,209`) | — |
| Signed in; Sync Overview; Sign Out | Status, conditional overview, confirmation action; signed in only | — (`AccountSettingsContent.kt:167–200`) | — |

### Profiles & Sync
| English label | Control | Default | Android only |
|---|---|---|---|
| Profiles › Manage Profiles; Copy Settings | Expand, then actions; management primary only, copy disabled on secondary | Closed (`SharingSettingsContent.kt:77–80,231–242`) | — |
| Sync to your other devices | Expand; signed-in setup sync or Google Drive backup controls, depending on service availability | Closed (`SharingSettingsContent.kt:244–331`) | — |
| Backups | Expand; save on this TV, restore on this TV, or use a phone | Closed (`SharingSettingsContent.kt:335–354`) | Local storage and picker depend on Android |
| Choices for each setting | Expand; category and individual sharing-scope choices | Closed (`SharingSettingsContent.kt:356–391`) | — |

### Watch party
| English label | Control | Default | Android only |
|---|---|---|---|
| Current party title; Join a watch party | Resume active party if any; join action requires sign-in | No party on first use (`PartySettingsContent.kt:29–61`) | — |

### Appearance
**Seen on a TV:** `r91-appearance.png`. See [Home](home.md) for the theme itself.

| English label | Control | Default | Android only |
|---|---|---|---|
| Color Theme | Horizontal card choice (`ThemeSettingsScreen.kt:192–241`) | White | — |
| AMOLED Mode | Switch (`ThemeSettingsScreen.kt:244–249`) | Off (`ThemeDataStore.kt:57–61`) | — |
| Pure Black Surfaces | Switch; only when AMOLED Mode is on (`ThemeSettingsScreen.kt:251–260`) | Off (`ThemeDataStore.kt:63–67`) | — |
| Settings Style | Three choice cards (`ThemeSettingsScreen.kt:267–290`) | Default (`ThemeDataStore.kt:70–76`) | — |
| App Icon & Banner | Picker (`ThemeSettingsScreen.kt:294–308`) | Original | Android launcher artwork |
| Ambient Mode; Start After; Catalogs | Switch, timeout choice, catalog picker (`ThemeSettingsScreen.kt:311`; `AmbientModeSettings.kt:30–51`) | On; 5 min (`AmbientModeDataStore.kt:37–38`; `AmbientModeSettings.kt:9`) | — |
| App Font; App Language | Pickers (`ThemeSettingsScreen.kt:313–328`) | Inter (`ThemeDataStore.kt:47–53`); System default | System locale override |

### Layout
`LayoutSettingsModel.kt:18–32` defines the hub order. Each row opens a panel; its entry itself has no saved value.

| English label | Control | Default inside the panel | Android only |
|---|---|---|---|
| Home Layout | Panel: layout choice, Fullscreen Hero Backdrop, Focused Item Gradient, Show Hero Section, hero catalog selection (`LayoutHomeSettings.kt:52–129`) | Hero section on (`LayoutPreferenceDataStore.kt:266–267`) | — |
| Home Content | Panel: Show Poster Labels, Show Addon Name, Show Catalog Type, Hide Unreleased Content, Overall Ratings, Auto-scroll Descriptions (`LayoutHomeSettings.kt:145–217`) | Classic poster labels on; Hide Unreleased Content and Auto-scroll Descriptions off (`LayoutPreferenceDataStore.kt:286–287,388–389,459–460`) | — |
| Sidebar & Navigation | Panel: Modern Sidebar, Modern Sidebar Blur, Hide Floating Pill / Collapse Sidebar, Discover controls (`LayoutHomeSettings.kt:221–253,375–405`) | Modern, blur, and collapse off; Discover in Search (`LayoutPreferenceDataStore.kt:246–272`) | — |
| Continue Watching | Panel: Show Continue Watching, card style, episode thumbnails, blur, furthest episode, unaired episodes, premieres, On Select, Sort Order (`LayoutCardSettings.kt:88–176`) | On; card; On Select opens streams; default sort (`LayoutPreferenceDataStore.kt:179–185,439–448`) | — |
| Focused Poster | Panel: Expand Focused Poster to Backdrop, Backdrop Expand Delay, trailer toggle and target, Play Trailer Muted, Continue Trailer in Details (`LayoutCardSettings.kt:222–278`) | Expand on, trailers off, muted on (`LayoutPreferenceDataStore.kt:306–321`) | — |
| Poster Card | Panel: Width, Corner Radius, Landscape Poster Mode, Always Backdrop with Logo for Landscape Posters, Show “In Library” Badge (`LayoutCardSettings.kt:316–345`) | Width and radius use stored layout constants (`LayoutPreferenceDataStore.kt:336–345`) | — |
| Card Depth Effect | Panel: Enable depth effect, Edge glow, Top sheen, Edge coverage, Fine-tune and surface switches (`LayoutCardSettings.kt:694–732`) | Per-surface defaults are in `LayoutPreferenceDataStore.kt:349–363` | Rendering capability varies |
| Custom Posters | Panel: Configure via Phone, Clear, destination switches (`LayoutCardSettings.kt:414–441`) | No pattern configured (`LayoutPreferenceDataStore.kt:474–498`) | — |
| Detail Page | Panel: Episode Options Overlay, Shuffle, Season Posters, Blur Unwatched Episodes, Episode Ratings, Auto-play Trailers and dependent controls, 4K Trailers, Trailer Subtitles, Show Trailer Button, Prefer meta from external addon, Show full release date (`LayoutDetailSettings.kt:30–142`) | Season Posters off; episode ratings Show All; trailer button on (`LayoutPreferenceDataStore.kt:369–370,404–405,451–452`) | — |
| Streams | Panel: Size badges, Badge position, Fusion badge URLs, Show in player, Player badges, Addon logo (`LayoutDetailSettings.kt:182–219`) | Per-profile stream badge preferences | — |

### Menu & Features
| English label | Control | Default | Android only |
|---|---|---|---|
| Open the App On | Choice (`SideMenuSettingsContent.kt:169–201`) | Home (`LiveTvModels.kt:618–623`) | — |
| Home; Search; Library; Discover; Calendar; Live TV; Sports; On Demand; Recordings; Downloads; Music; NuTube | Page switches or choices, with reorder arrows; uses configured menu order; hides unavailable NuTube (`SideMenuSettingsContent.kt:78,97–165,204–229`) | No user-hidden pages, usual order; Discover inside Search; Calendar Automatic; Live TV, Sports, On Demand and Recordings on; Music and NuTube off (`LiveTvModels.kt:651–674`; `SportsModels.kt:348`; `LayoutPreferenceDataStore.kt:270–272`) | — |
| Keep playing while browsing; Background play | Music switches when enabled (`SideMenuSettingsContent.kt:232–244`) | On; off (`LiveTvModels.kt:672–674`) | Background play outside the app needs OS support |
| Line Above Live TV; Shrink the Menu to Fit | Switches (`SideMenuSettingsContent.kt:248–262`) | On; on (`LiveTvModels.kt:675–677`) | — |
| Put Back the Usual Order | Reset action (`SideMenuSettingsContent.kt:266–272`) | — | — |

### Content & Discovery
| English label | Control | Default | Android only |
|---|---|---|---|
| Addons; Media servers; Plugins | Open management pages in this order (`ContentDiscoverySettingsContent.kt:146–173`) | No value on the entry rows | Plugin runtime depends on build |
| Reorder home catalogs; Collections | Open management pages, under Home (`ContentDiscoverySettingsContent.kt:175–196`) | No value on the entry rows | — |

### Playback
Advanced uses a hub, not one long set of switches (`PlaybackSettingsModel.kt:24–51`). Buffer & Network is available for ExoPlayer and Auto only. `PlayerSettingsDataStore.kt:332–425,1090–1320` owns playback defaults.

| English label | Control | Default inside the panel | Android only |
|---|---|---|---|
| Set up for this TV | Device assessment panel | No assessment until opened | Android device, decoder and display checks |
| Player | Player choice, internal engine choice, error fallback switch | Internal; ExoPlayer; off (`PlayerSettingsDataStore.kt:332–334`) | Engine and external player intents |
| Stream Selection | Selection and source choices; quality rules and sorting | Manual; all sources; source order (`PlayerSettingsDataStore.kt:390–398`) | — |
| Up Next | Next-episode and post-play controls | Next episode autoplay off; recommendations on (`PlayerSettingsDataStore.kt:399–401`) | — |
| Skip Segments | Skip button and segment auto-skip choices | Button on; no auto-skip types (`PlayerSettingsDataStore.kt:363–365`) | — |
| Player Interface | Loading, pause, clock, and content warning controls | Loading overlay, status, pause overlay, OSD clock and parental guide on (`PlayerSettingsDataStore.kt:358–365`) | — |
| Seek Thumbnails | Thumbnail settings panel | See seek thumbnail preferences in `PlayerSettingsDataStore.kt` | Engine support varies |
| Audio | Languages, decoder and output controls | Device language; no secondary; decoder priority 1; downmix off (`PlayerSettingsDataStore.kt:343–357`) | Decoder modes and passthrough depend on engine/OS |
| Subtitles | Language and subtitle appearance/render controls | Forced on; size 100, vertical offset 5, bold off; outline on (`PlayerSettingsDataStore.kt:1293–1307`) | libass render modes depend on the player |
| Video | Display mode matching and HDR controls | Frame rate and resolution matching off (`PlayerSettingsDataStore.kt:368–388`) | Android display modes, engine and Dolby Vision conversion controls |
| Buffer & Network | Buffer and transfer controls | Minimum 15 s, maximum 45 s, playback 5 s, rebuffer 3 s, target 50 MB, back buffer 0 (`PlayerSettingsDataStore.kt:247–261`) | ExoPlayer settings |
| P2P Streaming | P2P settings panel | See below for Essential entry | Build-dependent backend |

Essential shows these rows directly (`EssentialPlaybackSettingsContent.kt:53–163`):

| English label | Control | Default | Android only |
|---|---|---|---|
| Stream selection | Choice | Manual (`PlayerSettingsDataStore.kt:390`) | — |
| Auto-play next episode; Post-play Recommendations; P2P streams | Switches | Off; on (`PlayerSettingsDataStore.kt:399–401`); P2P depends on build | P2P backend |
| Subtitle language; Use Forced Subtitles; Audio language; Decoder Priority | Choice, switch, choice, choice | Device; on; device; priority 1 (`PlayerSettingsDataStore.kt:343,356,1290–1296`) | Decoder Priority |

### Remote buttons
| English label | Control | Default | Android only |
|---|---|---|---|
| Remote diagram; button and shortcut rows | Choose a button to inspect/edit; list reflects current remote bindings (`RemoteButtonsSettings.kt:412–492`) | Built-in mappings before edits | Android key events and detected keys |
| Find a button; Add another button | Listen for a physical button (`RemoteButtonsSettings.kt:437–453,525–552`) | — | Android key events |
| Check buttons and shortcuts; Put all buttons back to normal | Review; reset (`RemoteButtonsSettings.kt:495–514`) | — | Android bindings |

### Live TV
The hub has Setup, Guide, Playback, Recordings and Integration tabs (`LiveTvSettingsContent.kt:112–119,450–451`). Its ordinary settings pane is not scaled. [Live TV](live-tv.md) and [Player](player.md) describe the equivalent in-page controls; the following lists the settings groups in order.

| English rows in order | Control | Defaults | Android only |
|---|---|---|---|
| Sync & backups; Add From Your Phone; configured playlists; Add M3U Playlist; Add Xtream Codes Login; Add Stalker / Ministra Portal; Add channels from an add-on; configured guides; Add EPG Source; Update Everything Now; Check Playlists for Updates Every; Check Guides for Updates Every; Show update banners; DNS | Setup › actions, timers, switch, DNS picker (`LiveTvSettingsContent.kt:476–603`) | No configured lists; 24 h, 12 h, banners on (`LiveTvModels.kt:557–558,862`) | — |
| Channel Name Cleanup; Automatic channel name cleanup; Also Clean Group Names; Clean On Demand group names; Add Common Prefixes & Suffixes; Hide Stray Entries; Reset Channel Names & Numbers; Reset Channel Order; Remove Copied Channels; Reset EPG Assignments | Setup › text/action and switches (`LiveTvSettingsContent.kt:608–695`) | No custom words; group cleanup off; hide stray entries on (`LiveTvModels.kt:565–570,722–725`) | — |
| Show Favorites; Show Recently Watched; Show All Channels; Group by Playlist; Show Channel Counts; Group icons; Group Order; Group duplicate channels; Channel Order; Number Channels 1, 2, 3… in Each Group | Setup › switches and sort choices (`LiveTvSettingsContent.kt:705–782`) | On, on, on, on, on, on, custom, off, playlist, off (`LiveTvModels.kt:533–534,573,588–608,721,804`) | — |
| Interface size; Full screen info bar; Country flags on categories; Show Info Panel; Show Preview Window; Smaller Info Panel & Preview; Show Posters; Show Playlist Name in Info Panel; Show Channel Name & Logo; Show LIVE & Catch-up Tags; Show Title; Show Start & End Time; Show Time Left; Show Category; Show Progress Bar; Show Description; Show Channel Names; Detailed Rows; Two-Line Channel Names; Show Channel Numbers; Show Channel Logos; Outline the Playing Channel; Show Times in the Guide; Show Episode Numbers; Show the “Now” Line; Quality Badges; Frame Rate on the Info Bar; Guide & Sports Background; 24-Hour Clock | Guide › choices and switches (`LiveTvSettingsContent.kt:881–1119`) | Default interface size, Fade, flags on; TV preview on, smaller off, posters on; detailed and two-line rows off, numbers/logos/names on, times off, episode numbers on; 24-hour off (`LiveTvModels.kt:518–541,561,598,641–644,746–753`); see [Live TV](live-tv.md) for the display inventory | — |
| Open Live TV On; Open Live TV on tab; Play Last Channel in the Preview; Start in Full Screen; home preview controls; Simple Live TV; OK Opens Full Screen; Land on Channel Names (Like a Cable Box); Overlay Mode; Keep Lists Open When Changing Channel; Overlay: Show Schedule and Details Beside the List; Channel Up / Down Moves Within; Channel Surfing (Browse Before Switching); Reverse Channel Up / Down; Quick Channels; Channel Order; Play Bar Background; Info Bar Stays For | Playback › choices, switches, subpanels (`LiveTvSettingsContent.kt:1125–1282`) | Last group, Guide, preview resume on, start full screen off, OK full screen off, overlay on/keep open off/details on, within group, reverse off, info 5 s (`LiveTvModels.kt:549–556,589–596,609–614`) | — |
| Show Clock; Clock Position; Clock Size; Clock Opacity; Clock Background; Captions On by Default; Subtitle Size; Subtitle Position; Audio sync per channel; Audio Passthrough; Match Frame Rate; Pause and Rewind Live TV; Rewind Anytime; Keep Up To; Faster Catch-Up Skipping; Prefer HLS for Catch-Up; Buffer Size; Adaptive Live TV Buffer; Reconnect Automatically; Switch to a Backup Channel; Days Ahead; Past Shows Kept; Clear Posters and Show Info | Playback › switches, choices and action (`LiveTvSettingsContent.kt:1285–1483`) | Passthrough on, frame rate off, pause/rewind on, keep 10 min, fast catch-up on, HLS on, Normal buffer, adaptive off, reconnect and backup on, 3 days ahead and 24 h past (`LiveTvModels.kt:557–564,572,629,649,751,799–808`) | Display mode, audio output and local timeshift implementation |
| Save Recordings To; Network Folder; Network Folder Location; Space to Use on This Device; Show Skip commercials button (BETA); Detect commercials on this device (BETA); Auto-skip commercials (BETA); Start Recording Early; Keep Recording After; When Storage Runs Low; Recording optimization; Delete Recordings After | Recordings › pickers, switches, conditional settings (`LiveTvSettingsContent.kt:1765–1924`) | This device, commercial switches off, 2 min early/5 min after, stop when full, optimization off, never delete (`LiveTvModels.kt:762–775`) | Android 11+ folder selection, storage access, device hardware HEVC encoding |
| Home Screen & Nuvio; Search & Streams; Parental Controls; Reminders | Integration › launcher and in-app home row, search/stream choices, parental PIN and upcoming reminder actions (`LiveTvSettingsContent.kt:1495–1725`); groups are also used elsewhere in the hub; follow actual tab visibility | App row on, Favorites, 20, hide placeholders on, opens guide off, next/compact off; search preview and On Demand in Streams on; position last, autoplay off; parental PIN empty (`LiveTvModels.kt:635–640,697–707,776–798`) | Launcher channels use Android system integration |

### On Demand
| English label | Control | Default | Android only |
|---|---|---|---|
| Update Movies & Series Now; Movies & Series from [playlist] | Update/exported per-playlist choices as available (`LiveTvSettingsContent.kt:788–826`) | No playlist rows on a clean install | — |
| Default Sort Order | Choice (`LiveTvSettingsContent.kt:830–843`) | Default (`LiveTvModels.kt:761`) | — |
| Merge Duplicates; Hide Non-English Titles; Play Straight from My Provider; Use Posters from My Addons | Switches (`LiveTvSettingsContent.kt:846–867`) | On; off; off; on (`LiveTvModels.kt:703,719,755–757`) | — |
| Show Hidden Categories | Action (`LiveTvSettingsContent.kt:870–876`) | No hidden categories (`LiveTvModels.kt:903–905`) | — |

### Downloads
| English label | Control | Default | Android only |
|---|---|---|---|
| Movies & TV; NuTube videos; Music | Folder choices for active profile; latter two require their feature (`DownloadsSettingsContent.kt:59–92`) | Movies folder not chosen | Android storage picker |
| NuTube video quality; Song quality | Choice dialogs; shown when their feature is active and music has a session (`DownloadsSettingsContent.kt:95–147`) | NuTube default not found in the extracted source (`NuTubeDownloadQuality` is called but its declaration is absent); Song quality High (`music-tv/…/MusicSettings.kt:80`) | — |
| Google Drive | Opens music backup/local page; requires music session (`DownloadsSettingsContent.kt:150–159`) | — | — |

### Sports
**Seen on a TV:** `r90-settings-sports.png`. Defaults below are the saved model's fallbacks, not the capture's setup (`SportsModels.kt:347–413,459–495`).

| English rows in order | Control | Default | Android only |
|---|---|---|---|
| Teams and Leagues I Follow; Arrange My Sports; Your Region | Two actions and a picker (`SportsSettingsContent.kt:153–175`) | None followed; no custom arrangement; TV country | — |
| Hide Scores; Score Delay; Match Card Design | Switch, picker (only if scores shown), cycle (`SportsSettingsContent.kt:180–205`) | Off; 30 s; Gradient (other choice: Split) | — |
| Score on the Info Bar; Game Card on the Info Panel; Pinned Scoreboards; Goal Pop-ups While Watching; Video Window in Sports; Only Games on My Channels; Include Hidden Groups; Best Channel First | Switches; second only when first is on (`SportsSettingsContent.kt:207–255`) | On; on; on; on; on; off; off; on | — |
| Game Autoplay; Streams to Check; Channel Checks | Pickers; Streams to Check only for check mode (`SportsSettingsContent.kt:66–102,257–271`) | Off; 3 (`SportsAutoplay.kt:10–14`); Off | — |
| Remind Me About My Teams; How Early; Switch to the Game Automatically; Scoring Alerts for My Teams | Switch, picker, two switches (`SportsSettingsContent.kt:275–301`) | On; 15 min; off; off | — |
| Channel Order; Find Channels Again; Channels From; Preferred Channel Groups; Your Channel Links; Forget My Channel Fixes | Order and filtering dialogs plus actions; last disabled if no fixes (`SportsSettingsContent.kt:304–346`) | All regions; none preferred; no links/fixes | — |
| Show Highlights; Show Condensed Games | Switches (`SportsSettingsContent.kt:351–363`) | On; on | — |

### Music
| English label | Control | Default | Android only |
|---|---|---|---|
| Music; Keep playing while browsing; Background play | Switches; last two require Music on (`MediaSettingsPages.kt:50–70`) | Off; on; off (`LiveTvModels.kt:671–674`) | Background play outside the app depends on OS |
| Audio quality; Autoplay; Track transition; Skip silence; Playback speed; Equalizer; Sleep timer | Cycle choices when a session is available; timer needs a live player (`music-tv/…/MusicSettingsScreen.kt:130–213`) | High; on; Gapless; off; 1×; off; timer off. Song download quality High (`music-tv/…/MusicSettings.kt:61–80`) | Equalizer needs device support |
| Music integrations | Opens service management for music sources, Last.fm and server (`MediaSettingsPages.kt:93–104`) | — | — |

### NuTube
| English label | Control | Default | Android only |
|---|---|---|---|
| NuTube | Feature switch (`MediaSettingsPages.kt:111–120`) | Off (`LiveTvModels.kt:670`) | — |
| Sign in; Default quality; Hide Shorts | Device sign-in, quality and Shorts controls listed by search (`SettingsSearchCatalogue.kt:255–260`) | Actual order and defaults not found: `MediaSettingsPages.kt` calls `NuTubeSettingsInline`, which is not defined by a Kotlin source file in this extract | — |

### Calendar
| English label | Control | Default | Android only |
|---|---|---|---|
| New Episode Cards; Your Shows in the Upcoming Row | Switches (`SideMenuSettingsContent.kt:404–417`) | On; on (`LiveTvModels.kt:678–681`) | — |
| Games for Teams You Follow; Hide Spoilers | Switches (`SideMenuSettingsContent.kt:421–432`) | On; on (`LiveTvModels.kt:682–683,689`) | — |
| Opens In; Picking an Episode in Your Guide; Saved Channels; Your Country; Airing Today: Leave Out News and Talk Shows | Cycle choice, two-way choice, dialog action, cycle choice, switch (`SideMenuSettingsContent.kt:434–471`) | Agenda; Live TV options; no saved channels; United States; on (`LiveTvModels.kt:684–693`; `LiveTvPreferences.kt:903–911`) | — |
| Look Up All Shows Again | Refresh action (`SideMenuSettingsContent.kt:476–490`) | — | — |

### VPN
| English label | Control | Default | Android only |
|---|---|---|---|
| Active connection/status; WireGuard; OpenVPN; scope; apply; allow LAN; saved profile names | Status/action, two imports, scope and apply pickers, switch, saved profile actions (`VpnSettingsContent.kt:157–274`) | No current profile means LAN switch is off; exact module labels and other defaults not found in the app extract: the panel imports `com.nuvio.vpn.android.R` (`SettingsScreen.kt:188`; `VpnSettingsContent.kt:231–236`) | Android VPN service and file import |

### Integrations
Each row opens a provider panel; there is no saved value on the hub rows (`SettingsScreen.kt:1386–1459`).

| English label | Control | Default | Android only |
|---|---|---|---|
| Connected Services | Debrid providers and connections | No value on entry | — |
| Usenet | Usenet services, sources and diagnostics | No value on entry | Backend depends on build |
| TMDB | Metadata and artwork settings | No value on entry | — |
| MDBList Ratings | Rating sources | No value on entry | — |
| Anime-Skip | Anime skip service settings | No value on entry | — |
| Playback webhooks | Webhook configuration | No value on entry | — |

### Tracking
| English label | Control | Default | Android only |
|---|---|---|---|
| Trakt; Simkl; MDBList | Provider connection panels (`TrackingSettingsScreen.kt:597–636`) | No connections on first use | — |
| Library Source; Watch Progress; More Like This source; Ratings | Source pickers (`TrackingSettingsScreen.kt:640–687`) | Available choices depend on connected services; see `TrackingSettingsScreen.kt:359–468` | — |
| Continue Watching Window; Comments | Trakt choice and switch (`TrackingSettingsScreen.kt:691–717`) | Window enabled for Trakt watch progress only | — |
| Anime ID preference; Watched threshold; Track Rewatches | Simkl choices (`TrackingSettingsScreen.kt:724–765`) | Provider-specific panel | — |
| Library lists; Watched threshold | MDBList picker and threshold (`TrackingSettingsScreen.kt:769–798`) | Provider-specific panel | — |

### Advanced
| English label | Control | Default | Android only |
|---|---|---|---|
| Switch to Essential / Switch to Advanced | Confirmation action; Essential only sees the latter (`NetworkSettingsScreen.kt:441–456`; `SettingsScreen.kt:1257–1279`) | Current experience | — |
| Fast Horizontal Navigation; Nuvio Focus Scrolling; RGB565 image decoding; Hardware image decoding | Switches (`NetworkSettingsScreen.kt:460–509`) | Off; on (`LayoutPreferenceDataStore.kt:471–477`); on; off (`AdvancedSettingsViewModel.kt:29–30,65–69`) | The two decoding controls use Android image decode options |
| Startup Splash; Remember Last Profile; Full exit on close | Switches (`NetworkSettingsScreen.kt:516–559`) | On; off; off (`ProfileDataStore.kt:64–74`) | Exit behavior depends on OS |
| Sentry crash reports; Playback issue reports; Playback stats overlay | Switches (`NetworkSettingsScreen.kt:564–595`) | On; off; off (`AdvancedSettingsViewModel.kt:27–31,84–100`) | Stats data depends on engine |
| Network tests; Clear Continue Watching Cache; Conversion mode | Test actions, clear action, DV diagnostic setting (`NetworkSettingsScreen.kt:602–648,778–795,830–854`) | No results before tests; conversion uses player mode | Conversion depends on player engine |

### About
| English label | Control | Default | Android only |
|---|---|---|---|
| Version | Static text, under centered wordmark (`AboutScreen.kt:123–140`) | Installed build | — |
| Update channel; Automatic update banner; Optimize updates during install; Install updates automatically; Notify after automatic updates; Check for updates | Conditional updater section, choice, switches, action (`AboutScreen.kt:144–146`; `UpdateChannelSettings.kt:40–98`) | Depends on distribution and update settings | Android installer and distribution policy |
| Privacy Policy; Support Nuvio; Licenses & Attribution | External link; conditional support page; credits/licenses page (`AboutScreen.kt:148–186`) | — | Android-specific licenses only |

### Debug
| English label | Control | Default | Android only |
|---|---|---|---|
| Playback Error Screen; progress indicator preview; Account Tab; Sync Code Features; member tier; Compose Highlighter; Enable BUFFER Logs | Debug actions, choices and switches (`DebugSettingsScreen.kt:96–168`) | Buffer logs off; hidden outside debug and in Essential (`SettingsCatalog.kt:53`) | Compose highlighter, engine logs and diagnostics |

### What is easy to get wrong
The rail outline is not always the focus ring. With focus in the details the selected pill stays outlined. Don't apply the Live TV display scale to the Settings rail. Don't copy profile-specific values from the captures as fresh defaults.

## Profiles
**From source only.** “Who's watching?”, “Select a profile to continue”, “Hold to manage profile” (`strings.xml:2553–2555`). Left/Right moves across profiles, followed by **Add Profile** until there are six. Initial focus is the active profile or the first item; OK selects; hold OK opens **Profile Options** (`ProfileSelectionScreen.kt:1044–1124`; `ProfileManager.kt:53,112`). **Manage Profiles** is also reachable through Profiles & Sync on the primary profile.

| Region | Size and focus |
|---|---|
| Profile card | 152 dp wide, 28 dp gap; 128 dp compact cards when the row no longer fits. Avatar container 126 dp or 104 dp compact (`ProfileSelectionScreen.kt:138–155,1071–1090`). |
| Editor | 92% width capped at 980 dp; 20 dp outer corners, 280 dp preview with 112 dp avatar, 28 dp panel gap and 14 dp name field radius (`ProfileSelectionScreen.kt:160–167,1536–1543,1894–1904`). |
| Avatar grid | Adaptive 88 dp minimum cell width; **All** first, **Supporter** only if present, then known categories that have avatars, then the rest alphabetized (`AvatarPickerGrid.kt:84–107,165–199`). |
| PIN | Four boxes each 118 dp square, 14 dp apart (`ProfileSelectionScreen.kt:168–182`). |

- **Add Profile** opens **Create Profile**. **Cancel** and **Create** are in the header. The left panel shows the preview, **Profile name** (20-character maximum), then **Settings: Start fresh** or **Settings: [profile]**. On the right, **Choose Avatar** shows the grid when available. Focus an avatar to see its name; OK selects it; OK again clears it. Custom avatar URLs are configured in the web panel (`ProfileSelectionScreen.kt:1545–1574,1595–1709`; `strings.xml:1769–1782,1806–1807`).
- In **Profile Options**, **Edit** comes first, then **Copy Settings** if more than one profile exists, the stop-matching control if applicable, **Set PIN** or **Change PIN**, **Remove PIN** if locked, and **Delete** only for a non-primary profile (`ProfileSelectionScreen.kt:661–790`). **Edit Profile** has **Save**, a preview and **Profile name** (20 characters), **Cancel**, and **Avatar** then **Background** tabs. Save is disabled for a blank name or while saving. Returning to the standard background clears the saved custom choice (`ProfileSelectionScreen.kt:1915–1946,1960–2015,2031–2149`).
- When choosing **Set PIN**, enter four digits, then **Confirm your new PIN.** Unlock, Change PIN, Remove PIN and protected Delete each start by asking for the existing PIN. Incorrect PIN, retry delay and mismatched confirmation have distinct error states. Back cancels the overlay. After any required verification, **Delete Profile?** has the destructive **Delete Profile** confirmation (`ProfileSelectionScreen.kt:437–505,733–790,848–868,2376–2491`; `strings.xml:1826–1851,2559–2561`).

### What is easy to get wrong
Focus starts on the active profile, not always the first. The primary profile cannot be deleted. The four-digit profile PIN is a separate flow from Live TV parental controls.

## Account sign-in
**From source only.** Two columns: brand and onboarding context at left, login at right. Outer horizontal inset 56 dp; brand pane 460 dp; login inner horizontal inset 48 dp (`AuthQrSignInScreen.kt:188–196,318–332`). The QR square is 206 dp with 8 dp corners and padding on white; placeholder while generating or unavailable, then manual address/code and expiry, terms, and a status or red error pill underneath (`AuthQrSignInScreen.kt:518–575,590–660`). The alternative email/password form uses Email, Password and a full-width Sign In button; it trims email and only enables submit once both fields are nonblank and not loading (`AuthQrSignInScreen.kt:439–509`).

The QR action is **Refresh QR**, or **Please wait** while loading, or **Sign Out** when signed in. The next action is **Continue without account**, **Continue** when signed in, or **Back** outside onboarding. The back/continue handler clears the QR session; continuing without an account also signs out before continuing (`AuthQrSignInScreen.kt:109–129,375–432`; `strings.xml:2467–2483`).

### What is easy to get wrong
Don't make QR the only sign-in method. The label and action after signing in differ from the signed-out skip.

## First start
**From source only.**

1. Wait for auth state and the stored first-launch flag. Show sign-in if onboarding has not been seen, no full account is signed in, and onboarding hasn't completed this session. Continue persists the flag. For a full account the first continue attempts up to three profile pulls (1 s between failures) before proceeding (`MainActivity.kt:927–975`).
2. A clean local install has **Profile 1** (`ProfileDataStore.kt:140–151`; `strings.xml:1758–1765`). The picker appears only if nobody has selected a profile in this session and there is more than one profile or the active profile has a PIN. **Remember Last Profile** can bypass the picker for a previously selected, unlocked profile; it does not bypass PIN (`MainActivity.kt:627–643,979–1009`).
3. Wait for layout, experience and add-ons to load. If no stored experience but layout was previously chosen, treat it as Advanced. If Essential has no installed add-ons and setup has not been skipped, show Essential Add-on Setup; Skip marks it skipped (`MainActivity.kt:1012–1021,1060–1068`).
4. Otherwise show Experience Selection if no effective mode, Layout Selection if layout is unchosen, or the chosen start page/Home. On Experience Selection, **Essential**, then **Advanced**; each card is 210 dp high with a 20 dp gap and 64 dp horizontal padding. Essential navigates to Home (the add-on gate can still intervene); Advanced opens Layout Selection. Its card images are 200 dp high, horizontal inset 80 dp, and **Continue** is 200 dp wide and navigates to Home (`MainActivity.kt:1076–1084`; `ExperienceModeSelectionScreen.kt:87–121,142`; `LayoutSelectionScreen.kt:80–105,129–139,208`; `NuvioNavHost.kt:285–306`).

### What is easy to get wrong
Do not force the picker on a clean install with a single unlocked profile, or force Layout Selection on Essential. Existing installs with a saved layout need not choose their experience again.

## Check your page
1. In Default style, press Right into a section. Confirm the selected rail pill stays outlined and the active detail row has a separate, heavier ring.
2. Scroll past the visible settings sections and rows. Return Left and confirm the rail returns to the section you left.
3. Search for an exact label, choose its result with OK, and check both the destination and focused row.
4. Turn AMOLED Mode on, check that Pure Black Surfaces appears, then turn it off again.
5. Turn Hide Scores on and confirm Score Delay disappears; turn it off and check that the previous delay returns.
6. With test profiles, hold OK for Profile Options, add and edit a profile, and verify that Add Profile is hidden at six and the primary has no Delete.
7. Set a PIN on a test profile. Restart to check that an active locked profile still requires the four digits.
8. On a clean install, choose Continue without account. Check that the single unlocked profile doesn't force a picker, and that Advanced and Essential take different setup paths.
