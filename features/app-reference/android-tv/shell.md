# Shell — Android TV reference

Source `e048e94c7`. Paths below are relative to `app/src/main/java/com/nuvio/tv/`, except the full-build updater under `app/src/full/java/`. English strings are from `app/src/main/res/values/`. Sizes are dp; text sizes are sp. For the separately scaled Live TV look see [Modern Interface: Units and scale](../../modern-interface/spec.md#units-and-scale), [Colours](../../modern-interface/spec.md#colours), [Shared controls](../../modern-interface/spec.md#shared-controls) and [Side menu](../../modern-interface/spec.md#side-menu). That document describes release 1.2.0, not every option at this commit.

### SHELL-01 Launch and splash

**What it's for.** Establishes account and profile state before showing a page.
**Opens from.** App launch; profile switch can replay the loading layer. Back isn't swallowed by the intro key guard.
**Screenshot.** `tv-shell-startup.jpg`
**Layout.** Full Activity surface; splash is an overlay, not a navigation entry. A pending profile's backdrop, accent and theme may be preloaded while focus is still on the picker.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-01a | Startup surface | Background, then startup art or destination | Keeps the same outer surface through the swap | Auth and onboarding flags are resolved first |
| SHELL-01b | Destination | Sign-in, setup, profile picker or app | Opens the first eligible destination | Conditional |

**States.** Auth loading has no page text. When intro is playing and Guide isn't ready, the outer surface consumes non-Back keys.
**Remote.** After startup, focus belongs to the destination, not the overlay.
**Rules.** First unseen auth page is skipped for an existing full account. On first account Continue, pull profiles up to three times with 1 s between failed attempts, then continue even if that pull failed. A remembered profile alone doesn't bypass the picker if the active profile has a PIN.
**Settings that change it.** Startup splash and “Open the App On”; the latter is read once for the active profile and can replace Home after layout choice.
**Code.** `MainActivity.kt` (`onCreate`, `StartupSplashOverlay`, `startAppContent`), `ui/components/StartupLoadingPolicy.kt`, `livetv/startup/StartPage`.

### SHELL-02 QR and email sign-in

**What it's for.** Signs in to sync with an account or, on the first launch, starts without one.
**Opens from.** First launch and Account; `auth_qr_sign_in`. The compatibility route `auth_sign_in` shows the title, TV sign-in note and QR button instead of a sign-up form. First-launch Back exits; Account Back returns.
**Screenshot.** `tv-shell-sign-in.jpg`
**Layout.** Two panels with 56 dp outside margins; brand wordmark 60 high and tagline 40/45 on the left. Login panel 460 wide; 28 outer padding and 32 × 16 inside the pane. QR square is 40% of pane height clamped 148–206, on an 8-radius white plate with 8 padding. Manual six-character code is 24 sp with 3 sp spacing; otherwise 14 sp.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-02a | QR image | “Scan the QR code or enter the short code in your browser.” above a scannable square | Supplies the sign-in URL to a second device; not focusable | Signed out on QR backend; square contains placeholders until bitmap arrives |
| SHELL-02f | Manual short code | “Or go to {verification address} and enter”, then `{ABC-DEF}` for a 6-character code | Uses the same pending sign-in in a browser; read-only | Both verification address and code present; prefers user code to device code |
| SHELL-02g | Expiry | “Expires in {duration}” | Updates every 1 s; clamps displayed remaining time to zero | Manual code visible and expiry exists |
| SHELL-02b | Email field | “Email address” | Edits email; keyboard Next advances to Password | Signed out on a self-hosted email/password backend |
| SHELL-02h | Password field | “Password” | Edits masked password; keyboard Done submits when the form is valid | Email form |
| SHELL-02i | Submit | “Sign In”; “Signing in…” while submitting | Submits trimmed email and unmodified password | Email form; enabled only when both are nonblank and the request is idle |
| SHELL-02e | Terms | “By signing up / logging in, I agree to the” followed by “Terms” | Opens the published terms outside the app | Either signed-out form, after its inputs |
| SHELL-02c | Refresh | “Refresh QR”; disabled “Please wait…” while busy | Cancels/replaces the pending code and starts again | Signed out, QR backend |
| SHELL-02j | Sign out | “Sign Out” | Opens the sign-out confirmation in SHELL-09 | Signed in; disabled while loading |
| SHELL-02d | Continue without account | “Continue without account” | Clears the pending session, signs out, and advances setup in local use | Signed out, onboarding |
| SHELL-02k | Continue | “Continue” | Clears the pending session and advances setup | Signed in, onboarding; the screen also advances automatically once signed in |
| SHELL-02l | Back | “Back” | Clears the pending session and returns to the caller | Not onboarding |
| SHELL-02m | Add-on count | “addons” plus count | Read-only | Signed in outside onboarding |
| SHELL-02n | Plugin count | “plugins” plus count | Read-only | Signed in outside onboarding |
| SHELL-02o | Library count | “library” plus count | Read-only | Signed in outside onboarding |
| SHELL-02p | Progress count | “progress” plus count | Read-only | Signed in outside onboarding |
| SHELL-02q | Compatibility sign-in | “Continue with QR” | Opens the QR sign-in route | Legacy Sign In screen |

**States.** The left brand panel reads “Watch your library, anywhere”. On the email backend while signed out it adds “Sign in directly with the account on your self-hosted server.” The email form heading reads “Enter your email and password to continue.” Before a QR bitmap is ready, the square reads “Generating QR…” when busy and “QR unavailable. Refresh to retry.” when idle. While waiting for the URL/code, the manual-code area uses three unlabeled skeleton lines. QR status beneath Terms is “Preparing QR login...” at start, “Scan QR and sign in on your phone” once the code is issued, “Waiting for approval on your phone…” while pending, “Login approved. Finishing sign in…” on approval, “Signing you in…” during exchange, “Signed in successfully” on success, or “QR login expired. Generate a new code.” on expiry. Other poll states display “Status: {server status}”. Failure displays the returned user-facing error in place of status; start and exchange set fallback status “Failed to start QR login” and “Could not complete QR sign in”. Connected left panel reads “Your account is connected on this TV.” with account identity fields. Right pane reads “Your synced data”, then counts (“...” until loaded, 0 items if no stats exist) outside onboarding, or “Finishing sign in…” during onboarding. Compatibility page title “Sign In”, body “Email/password entry on TV is disabled. Continue with QR sign in.”

**Remote.** After 3 frames the initial target is Email on the signed-out self-hosted form, otherwise Refresh QR/Sign Out when enabled, otherwise the footer. Up/Down navigate the email fields, submit action, Terms and footer by position; Left/Right move between footer buttons when on the same line. OK edits a text field via the keyboard or invokes a focused action; hold OK has no separate app action here. Keyboard Next moves from email to password; Done attempts submit from password. Back dismisses the input keyboard first, then clears sign-in state and leaves this route; first-launch Back exits instead of continuing setup. No play/pause, number, channel or colour key bindings besides ordinary keyboard entry.

**Rules.** QR starts only after auth state resolves, when signed out, with no pending code, no error and no request already loading. Poll at the interval returned by the server, clamped to at least 2 s. Stop polling on approval, expiry, used/cancelled state or request failure; approval starts one exchange at a time. Refresh starts a new session. Closing the route or completing sign-in clears the pending code. Success advances onboarding once; entry from Account stays on the connected pane. Do not persist the pairing code as a credential.
**Settings that change it.** Full account vs local-only; self-hosted backend changes the form.
**Code.** `ui/screens/account/AuthQrSignInScreen.kt` (`AuthQrSignInScreen`, `AuthQrLoginPane`, `AuthEmailLoginForm`, `AuthQrManualCodeDetails`, `AuthQrExpiresText`), `AuthSignInScreen.kt` (`AuthSignInScreen`), `AccountViewModel.kt`.

#### SHELL-02 Server options, discovery and trust

**What it's for.** Chooses the auth backend before sign-in. Discovering a server is not accepting it.
**Opens from.** Sign-in > Server options. Back closes the menu, discovery dialog or confirmation one layer at a time; switching locks the confirmation.
**Screenshot.** `tv-shell-server-menu.jpg`, `tv-shell-server-connect.jpg`, `tv-shell-server-trust.jpg`, `tv-shell-server-official.jpg`
**Layout.** Top start at 28 dp inset. Overflow target 48 dp, glyph 24 dp, focus scale 1.12×. Dropdown 320 dp wide with 14 dp rounding and 12 dp vertical offset. Review dialog 620 dp wide, detail rows, warning, then two equal-width actions.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-02r | Server options | Overflow icon: “Server options” | Opens backend menu | Custom server feature enabled |
| SHELL-02s | Official menu action | “Use official server” | Opens reset confirmation | Active custom backend; first menu option |
| SHELL-02t | Custom menu action | “Connect to custom server” | Opens discovery input | Active official backend |
| SHELL-02u | Alternate custom menu action | “Connect to another server” | Opens discovery input | Active custom backend |
| SHELL-02v | Backend URL | Backend URL field, example placeholder | Edits URI; keyboard Done triggers check when valid | Discovery input |
| SHELL-02w | Cancel check | “Cancel” | Cancels active discovery and clears transient result/error | Discovery input |
| SHELL-02x | Check server | “Check server” / “Checking…” | Requests and validates discovery document | Disabled while loading or URL blank |
| SHELL-02y | Discovered backend | “Discovered backend” and resolved URL | Read-only | Trust review |
| SHELL-02z | Client configuration | “Client configuration” / “Publishable key discovered automatically” | Explains client configuration without exposing value | Trust review |
| SHELL-02aa | Cancel trust | “Cancel” | Discards discovered backend without changing session | Trust review; disabled switching |
| SHELL-02ab | Trust | “I trust this server” / “Switching…” | Clears current session, saves selected backend and restarts | Trust review; disabled switching |
| SHELL-02ac | Cancel official | “Cancel” | Leaves current custom server active | Official confirmation; disabled switching |
| SHELL-02ad | Confirm official | “Use official server” / “Switching…” | Clears current session, selects official backend and restarts | Official confirmation; disabled switching |

**States.** Input dialog “Connect to custom server” / “Enter the Backend URL provided by your server administrator.” Review “Review custom server” / “The discovery document is valid. Connecting will sign you out of the current server and restart the app. Confirm that this is a server you own or trust.” Warning heading “Only connect to a server you trust”. Body by host/transport:

- Public HTTPS: “This server uses a public hostname. The app cannot verify who owns or operates it.”
- Private HTTP: “This server is on a private network, but HTTP traffic is not encrypted. Other devices on the network may be able to read it.”
- Public HTTP: “This server uses a public hostname and unencrypted HTTP. Credentials and synced data may be exposed in transit.”
- Private HTTPS: “This appears to be a private-network server, but the app still cannot verify who controls it.”

All four add “The server operator can receive your account credentials and access data you sync through this server.” Official confirmation “Use official server?” / “You will be signed out of the custom server and the app will restart with the official service.”

Discovery errors: “Enter a valid HTTP or HTTPS Backend URL.”; “{official hostname} is the official server and is already selected.” or “{official hostname} is the official server. Close this dialog and choose Use official server to switch back.”; “Could not reach the discovery endpoint. Check the URL and server availability.”; “The discovery endpoint returned HTTP {status}.”; “The discovery document is larger than allowed.”; “The server returned an invalid discovery document.”; “This discovery document version is not supported.”; “The discovery document is not for this app.”; “The discovery document does not identify a self-hosted server.”; “The discovery document is missing a valid Backend URL or publishable key.”; “The server does not advertise a supported sign-in method.” Switching errors: “Could not safely clear the current session. The server was not changed.”; “Could not save the server configuration.”; “The server was saved, but the app could not restart automatically. Restart it manually.”

**Remote.** OK opens overflow, first visible item requested after 3 frames; retry up to 3 times at 32 ms intervals, reassert after 48 ms when focus succeeds. Up/Down traverses items, OK selects, Back closes menu. Discovery opens with URL focused; Down to footer, Left/Right Cancel and Check; keyboard Done submits only if nonblank and idle. Confirmations focus Cancel; Left/Right switches action, OK invokes, Back cancels if not switching. No extra numeric, coloured or transport keys.
**Rules.** Reopen discovery with prefilled current custom discovery address minus endpoint suffix, else blank. Only one discovery/switch runs at a time. Validate discovery document size (64 KiB max), format, version, service, self-hosted identity, backend configuration and supported auth. No account/session change until explicit trust or official confirmation. Abort on session-clear failure; save before restart, with distinct saved-but-restart-failed state. Dismiss cancels discovery and clears its result/error but cannot interrupt switching.
**Settings that change it.** Custom-server build flag; active backend configuration and sign-in capabilities.
**Code.** `ui/screens/account/ServerConnectionDialogs.kt` (`ServerOptionsMenuHost`, `ServerConnectionDialog`, `ServerTrustConfirmationDialog`, `ServerWarning`, `OfficialServerConfirmationDialog`), `ServerConnectionViewModel.kt` (`discover`, `resetDiscovery`, `switchServer`, `discoveryErrorMessage`), `data/remote/ServerDiscovery.kt` (`ServerDiscoveryService`).

### SHELL-03 First-time services

**What it's for.** Sets up a source of content before opening the app. An add-on is a provider of catalogs or playback sources; a debrid service resolves supported links; Usenet needs a configured news server.
**Opens from.** First run after account step when playlist setup is not marked done. Back from a service returns to the hub; leaving the hub ends setup.
**Screenshot.** `tv-shell-service-setup.jpg`
**Layout.** Hub 64 side, 36 top, 32 bottom. Wordmark 287 × 58; title 34 and subtitle 18. Four columns, two rows when all eight services are present, with 18 gaps. Tile 170 high, padding 22, icon 30. Service page 64 sides, 48 top, 36 bottom; 40 icon, options and companion pane with 24 gap; footer actions 14 apart.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-03a | Wait | “Checking your account…” while checking; “Welcome back” above “Bringing back your setup…” during restore | Resolves existing setup; progress indicator is not focusable | Signed-in account check/restore |
| SHELL-03b | IPTV | “IPTV”; “Live TV from M3U, Xtream, Stalker or an add-on” | Opens “Add your channels” | Hub, first tile |
| SHELL-03f | Add-ons | “Add-ons”; “Movies and shows from your add-ons” | Opens “Add your add-ons” | Hub |
| SHELL-03g | Debrid | “Debrid”; “Torbox or Premiumize” | Opens “Connect your debrid service” | Hub |
| SHELL-03h | Media server | “Media server”; “Plex, Jellyfin, Emby or Silo” | Opens “Connect your media server” | Hub |
| SHELL-03i | NuTube | “NuTube”; “YouTube videos inside the app” | Opens the video enable/sign-in step | Hub, first tile on row 2 |
| SHELL-03j | Music | “Music”; “Songs, albums and playlists” | Opens the music enable/sign-in step | Hub |
| SHELL-03k | Tracking | “Tracking”; “Trakt, Simkl or MDBList” | Opens “Track what you watch” | Hub |
| SHELL-03l | Usenet | “Usenet”; “Your provider and indexer” | Opens “Add your Usenet services” | Hub |
| SHELL-03c | Service status | Read-only tile badges, with precedence below | Indicates configured or unfinished service | When a badge predicate below matches |
| SHELL-03d | Continue | “Continue” | Leaves the hub and advances startup | At least one tile has a badge, including unfinished IPTV |
| SHELL-03m | Skip | “Skip for now” | Advances without enabling any service | No tile has a badge |
| SHELL-03e | Step return | “Back” | Returns to the choice hub | Service step without completion flag |
| SHELL-03n | Step done | “Done” | Returns to the choice hub | Service step with completion flag |

**States.** Hub title “What do you want to set up?”; body “Pick what you use. Anything you skip can be added later in Settings.” Waiting/restoring uses a 280 × 6 dp progress bar. Start and finish phases render no text. Badges: IPTV has none with no playlists. If any playlist never loaded, show “Check the login” before considering the loading state; otherwise show “Loading channels…” if a live-enabled playlist hasn't updated yet or still has zero channels while loading; otherwise show “Connected”. Add-ons shows “Added” when the user has added at least one add-on. Debrid shows “Connected” when a selectable service is configured; Media server when at least one connection exists; Tracking when Trakt, Simkl or MDBList is connected; Usenet when its provider and indexer configuration is complete. NuTube and Music each show “On” only when individually enabled. Tiles not meeting their condition have no badge.
**Remote.** Initial hub focus is IPTV. Left/Right traverse the row; Up/Down move by the grid position or to the footer when leaving the bottom row. OK opens the focused step or continues/skips from the footer. Returning from a step with a badge on its tile moves focus to Continue, including if the badge appears after hub return; without a badge, focus returns to the tile. Step Back closes the step and returns to the hub; when a text keyboard/dialog owns Back, dismiss that layer first. No playback, colour or channel actions on the hub.
**Rules.** Skip the hub immediately if an experience mode or layout was already chosen, a playlist exists, at least one own add-on exists, or a Debrid credential is configured. Otherwise wait up to 3 s for auth to resolve. With a full account, wait up to 8 s for initial account pull and Live TV sync check; if prior setup is found, finish without offering the hub. If prior setup syncs in late, close the hub only if no tile has been opened. Opening the first tile marks the hub in use. Service setup saves as it connects, not when Continue is clicked. NuTube and Music are independent.
**Settings that change it.** Existing account, add-ons and services change ready badges and choice phase.
**Code.** `ui/screens/setup/FirstTimeSetupScreen.kt` (`FirstTimeSetupScreen`, `SetupChoices`, `SetupHub`, `SetupTile`, `SetupStepPage`, `SetupOption`), `SetupViewModel.kt` (`decide`, `begin`, `setNuTube`, `setMusic`), `MainActivity.kt`.

#### SHELL-03 service steps

**What it's for.** Each tile opens a separate step. The common step header has a 40 dp service icon, 18 dp gaps and a 168 × 34 dp wordmark. The body uses 26 dp top/bottom padding and 24 dp between columns. A panel has 16 dp radius and 26 dp padding. Code/provider steps split the available width 1:2; provider cards are 12 dp apart, 14 dp radius and 22 × 15 dp padding. Phone/remote panels of IPTV and Add-ons have weight 1.5:1. Usenet provider/indexer panels have weight 1.3:1. Step footer ends with “Back” or “Done” as specified above.

**Screenshot.** `tv-shell-setup-iptv.jpg`, `tv-shell-setup-addons.jpg`, `tv-shell-setup-debrid.jpg`, `tv-shell-setup-server.jpg`, `tv-shell-setup-tracking.jpg`, `tv-shell-setup-nutube.jpg`, `tv-shell-setup-music.jpg`, `tv-shell-setup-usenet.jpg`, `tv-shell-setup-usenet-notice.jpg`

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-03o | IPTV phone QR | “Scan with your phone” and a setup QR | Supplies a same-network phone setup page; not focusable | IPTV if phone setup has network |
| SHELL-03p | M3U | “Add M3U Playlist” | Opens playlist editor with M3U selected | IPTV, under “Or type it with the remote”; initial action |
| SHELL-03q | Xtream | “Add Xtream Codes Login” | Opens playlist editor with Xtream selected | IPTV |
| SHELL-03r | Stalker | “Add Stalker / Ministra Portal” | Opens playlist editor with Stalker selected | IPTV |
| SHELL-03s | Add-on channels | “Add channels from an add-on” | Opens add-on channel source chooser | IPTV |
| SHELL-03t | Remove failed playlist | “Remove it and try again” | Removes the first never-loaded playlist, drops prior phone additions from the step status, and clears the pending Live TV notice | IPTV after a playlist never loaded |
| SHELL-03u | Add-on phone QR | “Scan with your phone” and setup QR | Supplies phone install/remove page; not focusable | Add-ons |
| SHELL-03v | Add-on link input | “Add-on link” | Edits install address with URL keyboard | Add-ons, under “Or type it with the remote”; initial action |
| SHELL-03w | Install action | “Install”; “Installing” while pending | Installs the typed add-on; ignores OK while already installing | Add-ons |
| SHELL-03x | Reject phone changes | “Reject” | Discards pending changes | Add-on confirmation |
| SHELL-03y | Confirm phone changes | “Confirm” | Applies pending changes subject to tracking consent | Add-on confirmation |
| SHELL-03z | Tracking consent checkbox | “I agree to share my watch activity and library with this addon” | Toggles consent; initial unchecked | Tracking add-on consent |
| SHELL-03aa | Cancel tracking consent | “Cancel” | Dismisses consent without giving permission | Tracking add-on consent |
| SHELL-03ab | Install tracking add-on | “Install” | Continues installation with consent | Tracking add-on consent; enabled only when checked |
| SHELL-03ac | Torbox | “Torbox”; “Connect with a code” | Selects Torbox code flow | Debrid; default selected and initially focused |
| SHELL-03ad | Premiumize | “Premiumize”; “Connect with a code” | Selects Premiumize code flow | Debrid |
| SHELL-03ae | Plex | “Plex”; “Connect with a code” | Selects Plex code flow including server and user selection after successful code | Media server; default selected and initially focused |
| SHELL-03af | Jellyfin | “Jellyfin”; “Server address and login” | Selects manual login panel | Media server |
| SHELL-03ag | Emby | “Emby”; “Server address and login” | Selects manual login panel | Media server |
| SHELL-03ah | Silo | “Silo”; “Connect with a code” | Selects Silo code flow | Media server |
| SHELL-03ai | Server address | “Server address” | Edits the server URL | Jellyfin or Emby selected and not already connected |
| SHELL-03aj | Username | “Username” | Edits the account name | Same manual panel, below server address |
| SHELL-03ak | Password | “Password” | Edits a masked password | Same manual panel, beside username |
| SHELL-03al | Server login | “Connect”; “Connecting…” during request | Connects when address and username are nonblank; password may be blank. Does nothing when already connecting | Same manual panel |
| SHELL-03bh | Plex server | Server name; “Your server” or “Shared with you”; reachability “Home network”, “Internet”, “Plex Relay” or “Offline” | Selects that server | Server list; disabled while checking, busy or Offline |
| SHELL-03bi | Cancel server choice | “Cancel” | Starts a fresh Plex code | Plex server list, including no available servers |
| SHELL-03bj | Plex Home user | User name; “Admin”, “Managed user” and “PIN” markers as applicable | Selects Plex Home user | Plex user list; disabled while busy |
| SHELL-03bk | Back from Plex users | “Back” | Returns to server choices | Plex user list; disabled while busy |
| SHELL-03bl | Plex Home PIN | “PIN for {user}”; “PIN” input | Enters masked digits, maximum four | Selected Plex user requires it; disabled while busy |
| SHELL-03ce | Connect Plex Home user | “Connect”; “Connecting…” when busy | Submits PIN for the selected user; keyboard Done does the same | PIN step; enabled for nonblank input and not busy |
| SHELL-03bm | Back from Plex PIN | “Back” | Back to Plex user choice | Plex PIN step; disabled while busy |
| SHELL-03bn | Cancel Plex failure | “Cancel” | Starts a fresh code | Plex terminal error |
| SHELL-03bo | Retry Plex failure | “Retry” | Starts a fresh code | Plex terminal error |
| SHELL-03bp | Silo address | “Server address”; “https://silo.example.com” placeholder | Edits the address used for Silo discovery | Silo address step |
| SHELL-03bq | Cancel address | “Cancel” | Returns to address step | Silo address step, not while finding |
| SHELL-03br | Discover Silo | “Connect” | Finds server and learns code/password capabilities | Silo address nonblank and not finding |
| SHELL-03am | Silo password alternative | “Use password” | Changes Silo from the code to password path | Server advertises password sign-in and Silo code panel shown |
| SHELL-03bs | Silo username | “Username” | Edits user name; keyboard Next moves to password | Silo password step |
| SHELL-03bt | Silo password | “Password” | Edits masked password; Done submits when enabled | Silo password step |
| SHELL-03bu | Return to Silo code | “Use a code” | Requests code | Password form, server advertises code sign-in and not busy |
| SHELL-03bv | Back to Silo address | “Back” | Returns to address | Password form, server does not advertise code sign-in and not busy |
| SHELL-03bw | Silo password login | “Connect”; “Connecting…” while busy | Submits address, username and password | Password form; nonblank username, nonempty password, not busy |
| SHELL-03bx | Silo profile | Profile name; “Kids” and “PIN” markers when applicable | Selects profile or opens PIN step | Silo profiles list; not busy |
| SHELL-03by | Cancel Silo profiles | “Cancel” | Returns to address | Silo profiles list; not busy |
| SHELL-03bz | Silo profile PIN | “PIN for {profile}”; “PIN” input | Enters masked digits, maximum eight | Selected profile requires it; not busy |
| SHELL-03cf | Connect Silo profile | “Connect”; “Connecting…” when busy | Submits PIN for the selected profile; keyboard Done does the same | PIN step; enabled for nonblank input and not busy |
| SHELL-03ca | Cancel Silo PIN | “Cancel” | Returns to address | PIN step, only one profile; not busy |
| SHELL-03cb | Back from Silo PIN | “Back” | Returns to profile choice | PIN step, more than one profile; not busy |
| SHELL-03cc | Cancel Silo failure | “Cancel” | Returns to address | Silo terminal error |
| SHELL-03cd | Retry Silo failure | “Retry” | Returns to address | Silo terminal error |
| SHELL-03an | Trakt | “Trakt”; “Connect with a code” | Selects Trakt and starts code request if not connected | Tracking; default selected and initially focused |
| SHELL-03ao | Simkl | “Simkl”; “Connect with a code” | Selects Simkl and starts code request if not connected | Tracking |
| SHELL-03ap | MDBList | “MDBList”; “Connect with a code” | Selects MDBList and starts code request if not connected | Tracking |
| SHELL-03aq | NuTube enable | “NuTube”; “Adds NuTube to the menu” | Toggles NuTube and starts loading the optional Google account pane when enabled | NuTube step; starts focused |
| SHELL-03ar | Music enable | “Music”; “Adds Music to the menu” | Toggles Music and starts loading the optional Google account pane when enabled | Music step; starts focused |
| SHELL-03as | Code retry | “Retry” | Requests another code | Shared sign-in panel: failure, no code visible, restart action available |
| SHELL-03at | Replace displayed code | “New code” | Replaces unusable code | Shared sign-in panel: error with an old code visible, restart action available |
| SHELL-03au | Usenet provider server | “Server” | Edits provider hostname | Usenet, Provider panel; initial focus |
| SHELL-03av | Usenet provider port | “Port” | Edits port number | Usenet, beside Server; default port 563 |
| SHELL-03aw | Usenet provider username | “Username” | Edits optional username | Usenet, Provider panel |
| SHELL-03ax | Usenet provider password | “Password” | Edits masked password | Usenet, beside Username |
| SHELL-03ay | Usenet connections | “Max Connections” | Edits simultaneous provider connection limit | Usenet, Provider panel; default 20 connections |
| SHELL-03az | Indexer name | “Name” | Edits display name; blank derives a name from indexer host | Usenet, Indexer panel |
| SHELL-03ba | Indexer address | “Address” | Edits indexer URL | Usenet, Indexer panel |
| SHELL-03bb | Indexer credential | “API key” | Edits indexer credential | Usenet, Indexer panel |
| SHELL-03bc | Validate and save Usenet | “Check and save”; “Checking…” when busy | Tests both provider and indexer; writes only when both work | Usenet footer; enabled after configuration loads and both host and address are nonblank |
| SHELL-03bd | Usenet phone setup | “Set up from phone” | Opens same-network QR setup overlay when idle | Usenet footer |
| SHELL-03be | Close Usenet phone setup | QR overlay close control | Stops phone server; if saved configuration is complete, continues to first-use gate | Usenet phone overlay |
| SHELL-03bf | Decline first use | “Cancel” | Closes notice and returns to hub without enabling Usenet | Built-in Usenet first-use notice |
| SHELL-03bg | Accept first use | “Turn on” | Enables Usenet, saves acceptance and returns to hub | Built-in Usenet first-use notice |

**States.** IPTV title “Add your channels”; subtitle “Your channels load while you finish setting up.” No network: “Connect this TV to your home Wi-Fi or network to add playlists from your phone.” Otherwise the phone panel reads “1. Put your phone on the same Wi-Fi as this TV.
2. Scan the code with your phone's camera.
3. Paste your playlist link, Xtream login, Stalker portal or EPG link and tap Send to TV.” While no playlists exist, show “Waiting for your phone… you can add more than one.” or “Added: {items}” when phone activity exists. With playlists, show up to two lines with playlist title plus load status: “Updating…”, “Movies & series only (TV channels off)”, a singular/plural channel count, or a mapped error. First show the first playlist with a load error and no successful update, then newest remaining playlists until there are two. For each, show first-load error first; otherwise if live channels are off, show movies/series-only; otherwise show channel count only after a successful update when count is positive or loading has stopped. All other rows show Updating.

Add-ons title “Add your add-ons”; subtitle “Movies and shows from your add-ons”; phone panel “Scan with your phone to install or remove add-ons” and “Waiting for your phone… you can add more than one.” Confirmation title “Confirm addon & catalog changes”; subtitle “The following changes were made from your phone:”. The body prints the applicable “Added:”, “Removed:”, “Catalog order was changed”, “Catalogs disabled on Home:”, “Catalogs enabled on Home:”, or “No visible changes detected”, and counts “Total addons: {count}” and “Total catalogs: {count}”. Tracking consent title “Tracking addon”; body “{addon} is a tracking addon. Nuvio will send it your activity: what you play, pause and stop with the playback position, what you add to or remove from your library, and what you mark as watched or unwatched. This data leaves Nuvio and is handled by the addon's developer and the service it connects to.” Checkbox accessibility state: “Checked” or “Not checked”.

Debrid title “Connect your debrid service”; subtitle “Torbox or Premiumize”. Beneath choices, “Using Real-Debrid? Set it up inside your add-on.” Real-Debrid is not selectable. Tracking title “Track what you watch”; subtitle “Brings in your watch history and lists.” For either type the selected provider's right panel says “Connect {provider}” until connected. Media server title “Connect your media server”; subtitle “Plex, Jellyfin, Emby or Silo”. Manual pane “Sign in to {provider}” above fields; help “Enter your server address and the {provider} user to sign in with. Your password is only used to sign in.” Request failure replaces help with a provider-specific error. Silo code failures include “This server doesn't offer sign-in with a code.”, “This sign-in was declined.” and “This code has expired.”; unavailable does not offer code restart. An already-connected provider instead shows its name, “Connected” and optional connection/account display name.

Plex starts with “Sign in to Plex”. After code approval, “Choose a server” shows “Finding your servers…” while the list is empty and loading; “Checking how each server can be reached…” beneath loaded rows during checks; “No Plex Media Server is available to this account.” if empty after load. Relay subtitle “Plex Relay limits video quality”; Offline subtitle “Not reachable from this TV”. Focus the first non-Offline server after reachability checks. Then “Choose a Plex Home user” if there is a user choice. If a selected user needs a PIN, “PIN for {user}” and “Wrong PIN. Try again.” on rejection; signing in says “Signing in…”. Failure gives the returned error and Cancel/Retry. Plex code expiry hides the displayed PIN and shows “This code has expired.” with “Retry”.

Silo starts with “Sign in to Silo”, empty server address and “Looking for Silo…” during discovery. The shared phone panel can show the password alternative only when the server advertises it. Discovery/password errors can include “No Silo server answered at this address.”, “Change your temporary password in Silo's web app first, then sign in again.”, “This server has password sign-in turned off. Use a code instead.” and “Too many attempts. Wait a moment and try again.” The profile list title is “Who's watching?”. The PIN, signing-in and failure surfaces follow the rows above; wrong PIN clears the input. A Silo code is visible only while awaiting approval. Denial says “This sign-in was declined.”; expiry says “This code has expired.”; unavailable says “This server doesn't offer sign-in with a code.” and suppresses the code retry action. Manual Jellyfin/Emby failures map to “Incorrect username or password.”, “Enter a valid server address.”, “Could not reach the server.”, “{provider} {version} or later is required.”, “This user does not have access.”, or “Could not connect to the server.”

Shared code panel: no error/code shows “Getting a code…”. Code shows “Scan with your phone and sign in. If it asks for a code, enter this one:” plus code and optional browser address. Normal note “This page moves on by itself once you’re connected.” Error replaces note or replaces the QR row entirely if no code exists. Code type 44 sp, or 34 sp after 9 characters, with 2 sp tracking. NuTube title “Turn on NuTube”; subtitle “YouTube videos inside the app”; left note “Signing in brings your subscriptions, playlists and history.” Music title “Turn on Music”; subtitle “Songs, albums and playlists”; left note “Signing in brings your liked songs and playlists.” Right title for both “Sign in with Google (optional)”; note “Skip this to use it without an account.”

Usenet title “Add your Usenet services”; subtitle “You need both: the provider downloads the files, the indexer finds them.” Provider test errors: “Could not connect. Check the host, port and TLS setting.”; “Secure connection failed. Check the TLS setting and port (usually 563 with TLS, 119 without).”; “Sign-in failed. Check the username and password.”; “The provider refused the connection. It may have reached its connection limit, or the account may be inactive.”; “This is a local network address. Enable Allow self-hosted servers to use it.” Indexer failure: “Could not connect. Check the API URL, key and indexer limits.” QR instructions: “Scan this QR code with a phone on the same network to edit Usenet sources, the addon name and result labels.” Status after phone save: “Saved from phone: {names}”. First-use dialog title “Built-in Usenet”, body:

> Nuvio connects to your indexers and Usenet providers directly from this device, with your own accounts. Nothing goes through a Nuvio or shared server.
>
> • Your indexers and providers see this device's IP address, like any other app you use at home.
> • API keys and logins are saved in this profile and sync, encrypted, with your playlists.
> • Every search uses API hits on each enabled indexer. For indexers with low limits, give them a lower priority and turn on Search lower priorities only as fallback.
> • Each indexer and provider still applies its own rules and limits.

**Remote.** In IPTV, focus M3U until the playlist count exceeds its entry count, then focus Done; re-evaluate when the first never-loaded playlist appears/disappears. Add-ons initially focuses the link field; after an add-on is saved, focus moves to Done, but not during confirmation. In service-selector steps, initial focus is first provider; Up/Down selects the next focus target without changing provider until OK. Right/Left switches between provider column and selectable controls in its panel by position, then Down can reach the footer. NuTube/Music start on their switches; Usenet starts at Server and restores that input when its phone overlay closes. OK on fields opens the appropriate keyboard; OK on buttons invokes their action; Back returns one layer at a time. In Usenet first-use notice, Left/Right change footer focus, OK chooses, Up/Down scroll the body by 60% of its viewport while it has room to scroll. No hold-OK or coloured/channel/playback key actions on the step itself. Check on screen: spatial focus into Plex/Silo's secondary choices and the phone QR close target.

**Rules.** Add-ons starts a fresh phone page as the last one closes, up to 20 start attempts in a step visit, and shuts it down on exit. Tracking cancels a still-unconnected code flow when leaving or changing provider; a newly completed flow after displaying a code returns to the hub. Optional Google accounts resolve separately for NuTube and Music; a successful new approval after showing a code moves back, but an existing signed-in account simply displays Connected. Usenet tests provider then indexer even if the first test fails; preserve existing provider TLS when port is unchanged, otherwise default to TLS except on port 119. Missing scheme defaults to HTTPS for the indexer; unparseable connection count falls back to 20 connections. Successful setup saves before showing the one-time consent. Declining preserves saved configuration but leaves an unaccepted Usenet source disabled. The screen does not copy account credentials or show them in captures.

**Settings that change it.** Existing profile service configuration; locally available network; per-profile video/music enable. The two media switches write `videosEnabled` and `musicEnabled` in the Live TV preferences, respectively.
**Code.** `ui/screens/setup/SetupMediaSteps.kt` (`IptvStep`, `loadText`, `AddonsStep`), `SetupConnectSteps.kt` (`DebridStep`, `ServerStep`, `LoginPanel`, `PlexPanel`, `SiloPanel`, `TrackingStep`, `TrackerPanel`, `GoogleStep`, `GooglePanel`, `UsenetStep`), `SetupLook.kt` (`SetupConnected`, `SignInCodePanel`, `SetupPanel`), `ui/screens/settings/BuiltInUsenetNoticeDialog.kt` (`BuiltInUsenetNoticeDialog`), `core/debrid/DebridProvider.kt` (`DebridProviders.visible`); `ui/screens/settings/PlexSignInDialog.kt` (`PlexStep`); `ui/screens/settings/SiloSignInDialog.kt` (`SiloStep`).

### SHELL-04 Experience, add-ons prompt and Home layout

**What it's for.** Chooses how much configuration the app exposes and which Home design to use.
**Opens from.** Fresh preferences with no saved experience/layout; `experience_mode_selection` and `layout_selection`. Essential with no installed add-ons and no saved skip can show the add-ons setup screen before regular browsing.
**Screenshot.** `tv-shell-experience.jpg`, `tv-shell-layout.jpg`, `tv-shell-essential-addons.jpg`
**Layout.** Experience: centred title and subtitle, 64 side padding, then 36 gap and two 210-high cards 20 apart. Layout: 80 side padding, layout cards and a 200-wide Continue control.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-04a | Essential | “Essential”; “Focused setup, add-ons, playback basics, Trakt, and account settings.” | Saves Essential and Modern layout; replaces experience route with Home, subject to add-on gate | No effective mode; initial focus |
| SHELL-04d | Advanced | “Advanced”; “Full settings, layout controls, catalog order, collections, plug-ins, and diagnostics.” | Saves Advanced and replaces this route with the layout picker | No effective mode |
| SHELL-04b | Modern | “Modern View”; “Fixed hero with a single active row for faster browsing” | Selects Modern in local draft | Layout picker; first card, selected by default on unset layout |
| SHELL-04e | Grid | “Grid View”; “Browse everything in a vertical grid with a hero section” | Selects Grid in local draft | Layout picker; second card |
| SHELL-04f | Classic | “Classic View”; “Scroll through categories horizontally” | Selects Classic in local draft | Layout picker; third card |
| SHELL-04g | Continue | “Continue” | Saves the drafted layout and replaces route with Home | Layout picker; initial focus even before a card is selected |
| SHELL-04h | Add-on URL | “Install addon”; blank field example “https://example.com” | Edits URI; keyboard Done invokes install and hides keyboard | Essentials add-on gate |
| SHELL-04i | Install | “Install” | Trims/validates URL, fetches manifest and installs supported add-on | Essentials add-on gate; disabled while request pending as “Installing” |
| SHELL-04j | Phone setup | “Show QR” | Starts add-on-only phone server and opens QR overlay | “Manage from phone” card at Essentials gate |
| SHELL-04k | Close QR | “Close” | Stops phone server and exits QR overlay | QR overlay without pending-change layer |
| SHELL-04l | Reject | “Reject” | Rejects staged phone changes | Confirmation, not applying |
| SHELL-04m | Confirm | “Confirm” | Applies staged phone changes | Confirmation, not applying; initial focus when not awaiting tracking consent |
| SHELL-04c | Skip Essentials add-ons | “Continue for now” | Sets add-on setup skipped; leaves gate without installing | Essentials add-on gate |

**States.** Experience “Choose your Nuvio experience” / “Start simple or unlock every customization. You can switch anytime.” Layout “Welcome to Nuvio” / “Choose your home screen layout”; card has selected marker when it equals draft. Add-on gate “Set up add-ons” / “Install one add-on to start streaming. You can add more later from Addons.” Left card URL and Install; right card “Manage from phone” / “Scan a QR code to install or remove add-ons from your phone”. Blank URL error “Enter a valid addon URL”; invalid/unsupported scheme “Addon URL must start with http or https”; download failures show returned error under Install. QR “Scan with your phone to install or remove add-ons” and server address when assigned; QR itself is 220 dp square. Phone edit confirmation “Confirm addon & catalog changes” / “The following changes were made from your phone:” plus change summary and totals. Pending apply replaces Reject and Confirm with a 36 dp indicator. Account tracking add-on consent is a separate step if the manifest needs it.
**Remote.** Experience starts on Essential; Right moves to Advanced, Left back; OK saves and navigates. Layout initially focuses Continue; Up enters layout cards, Left/Right traverse, OK selects draft, Down returns to Continue, then OK saves. At Essentials gate move across install and phone cards; OK on field enters editing, OK on Install or Show QR dispatches. QR focuses Close when no pending changes; OK or Back closes. Phone changes take focus above QR; Confirm initially focused when able, Left reaches Reject, Right returns, OK acts, Back calls Reject. Neither chooser binds digits, channel, playback or colour keys. Check on screen: Back chaining after skipping Essentials from a fresh install.
**Rules.** Layout/mode/add-on data must be loaded before gating. A saved layout but no mode is treated as Advanced without writing mode. Choose Essential writes mode then Modern, whereas Advanced routes to layout picker. First-time service setup precedes this gate; if it offered add-ons, it can mark add-on setup skipped. Otherwise only Essential, zero installed add-ons and skipped=false show this extra gate. Successful installation clears URL and causes installed-add-on gate predicate to become false. Stop phone server on screen disposal.
**Settings that change it.** Profile `experience_settings/mode` absent by default; `experience_settings/addon_setup_skipped` false; `selected_layout` has Modern fallback but unset and saved Modern are distinct gate states.
**Code.** `ui/screens/ExperienceModeSelectionScreen.kt` (`ExperienceModeSelectionScreen`, `ExperienceModeSelectionViewModel.choose`), `ui/screens/LayoutSelectionScreen.kt` (`LayoutSelectionContent`, `LayoutOptions`), `ui/screens/addon/EssentialAddonSetupScreen.kt`, `AddonManagerViewModel.kt` (`installAddon`), `AddonManagerScreen.kt` (`QrCodeOverlay`, `ConfirmAddonChangesDialog`), `MainActivity.kt`, `ui/navigation/NuvioNavHost.kt`, `data/local/ExperienceModeDataStore.kt`, `LayoutPreferenceDataStore.kt`.

### SHELL-05 Profile picker and management

**What it's for.** Selects a profile or manages the profiles behind the current account/app.
**Opens from.** Startup if multiple profiles or an active lock; profile row in the menu; Settings > Manage Profiles (`manage_profiles`, `profile_selection`). Back from management returns to its entry; from an overlay returns to this grid.
**Screenshot.** `tv-shell-profiles.jpg`, `tv-shell-profile-options.jpg`
**Layout.** Background, 44-high logo, gap 28, heading/subheading, centred profile grid. Regular cards 152 wide, 28 gap, avatar 96 → 102 on focus (outer ring 114 → 122). Compact cards 128 wide, avatar 82 → 88 (outer 98 → 104). Avatars sit in 126/104-high slots; names and badges sit below.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-05a | Watch picker | “Who's watching?” / “Select a profile to continue” | OK picks; locked entry opens PIN first | Normal selection |
| SHELL-05b | Management | “Manage Profiles” / “Select a profile to edit, switch, or create a new one” | Opens profile actions | Management route |
| SHELL-05c | Profile tile | Avatar or generated fallback, name, optional “PRIMARY” or lock mark | Opens or manages profile | Existing profile |
| SHELL-05d | Add | “Add Profile” with plus | Opens Create Profile | Below six |
| SHELL-05e | Edit | “Edit” | Closes “Profile Options” and opens Edit Profile | Options; first action and initial focus |
| SHELL-05f | Copy settings | “Copy Settings” | Closes Options and opens existing-profile copy dialog | Options when more than one profile exists |
| SHELL-05g | Stop matching | “Matched with {names}”; “Stop Matching” | Stops matching this profile without restoring older settings | Options when another existing profile is matched with it |
| SHELL-05h | Set PIN | “Set PIN” | Opens new PIN entry | Options for a profile not reported locked |
| SHELL-05i | Change PIN | “Change PIN” | Opens current-PIN verification, then new PIN entry | Options for a locked profile |
| SHELL-05j | Remove PIN | “Remove PIN” | Opens current-PIN verification before removing lock | Options for a locked profile |
| SHELL-05k | Delete | “Delete” | Opens confirmation if unlocked; verifies current PIN before confirmation if locked | Options for any non-primary profile |

**States.** “No profiles found”; locked profile verifies before selection. Failed switch removes the startup splash trigger. Action results may be remote-saved, local-only or failed.
**Remote.** Left/Right move between tiles; Up/Down move between grid rows. In the watch picker, OK selects an unlocked tile or opens PIN on a locked tile; hold OK opens “Profile Options” (“Hold to manage profile”). In Manage Profiles, OK on the existing tile opens Options (“Select a profile to manage”). Edit initially focuses after 2 frames. In the 360 dp Options dialog, Up/Down follow the visible actions in table order and OK opens the matching layer. Back dismisses Options before leaving the grid. The release of a long press is suppressed so it does not also invoke Edit.
**Rules.** Maximum six, primary ID 1, secondary ID range 2–6. Profile is distinct from account; changing it switches profile-scoped settings and data, not the login.
**Settings that change it.** Profile appearance/theme, avatar, background, and PIN.
**Code.** `ui/screens/profile/ProfileSelectionScreen.kt` (`ProfileSelectionScreen`, `ProfileSelectionMainContent`, `ProfileGrid`, `ProfileCard`, `AddProfileCard`), `ProfileSelectionViewModel.kt`, `core/profile/ProfileManager.kt`.

### SHELL-06 Create, edit, avatar and background

**What it's for.** Sets a profile name and art, optionally starting from another profile's settings.
**Opens from.** Add Profile or Edit in Profile Options. Cancel/Back returns to the picker.
**Screenshot.** `tv-shell-profile-editor.jpg`, `tv-shell-profile-avatar.jpg`, `tv-shell-profile-background.jpg`
**Layout.** Centred panel max 980, 20-radius, minimum editor body 360 high. Left preview 280 wide with 112 avatar, vertical divider 320 high with 18 on each side; right avatar/background picker. Avatar section caps at 320 high in Create, 280 in Edit. No catalog: 160-high placeholder with radius 18.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-06a | Name field | “Profile name” when empty | Edits name; rejects changes beyond 20 characters | Create and Edit |
| SHELL-06e | Cancel creation | “Cancel” | Closes editor without creating profile | Create header; disabled while creating |
| SHELL-06f | Create profile | “Create”; “Creating…” when busy | Creates profile with chosen fields; then optionally copies settings | Create header with nonblank name; disabled while busy |
| SHELL-06g | Save profile | “Save”; “Saving…” when busy | Saves current name, avatar and background | Edit header with nonblank name; disabled while busy |
| SHELL-06h | Cancel edit | “Cancel” | Closes editor without applying edits | Edit left pane below name |
| SHELL-06b | Avatar tab | Avatar pane with “Choose Avatar” | Switches art pane to avatars; defaults to this pane | Edit; Create displays avatar pane without tab switching |
| SHELL-06i | Avatar choice | One catalog avatar; focused one shows its name | Updates preview and selection | Nonempty catalog in Avatar pane |
| SHELL-06c | Background tab | Background pane with “Choose Background” | Switches art pane to profile backgrounds | Edit when profile has background access |
| SHELL-06j | Background choice | One profile background | Updates preview and selection | Edit with Background tab active |
| SHELL-06d | Starting settings | “Settings: Start fresh” or “Settings: {profile}” | Opens the source picker in SHELL-07 | Create; disabled while creating |

**States.** Create title “Create Profile”; edit title “Edit Profile” above the current name. Avatar note “Custom avatar URLs can be configured from the Nuvio web panel.” When no avatar has focus, show “Focus an avatar to view its name”; the selected/fallback preview remains if the catalog is absent. Background note “Custom background URLs can be configured from the Nuvio web panel.” Create failure “Could not create profile. Try again.” A successful local-only update with cloud failure reports “Profile saved on this device, but cloud sync failed. Check your connection and try saving again.” Other save failures show “Could not save the profile. Please try again.”
**Remote.** OK on name opens keyboard; D-pad moves between picker, fields, and actions. Back closes keyboard before leaving the editor.
**Rules.** Copying settings isn't copying an account. Asset identifier and profile appearance persist; not all profile data are copied.
**Settings that change it.** Member access, profile data and avatar catalog.
**Code.** `ui/screens/profile/ProfileSelectionScreen.kt` (`CreateProfileOverlay`, `EditProfileOverlay`, `ProfileNameField`), `ui/components/ProfileEditorTabs.kt`, `ProfileBackgroundPicker.kt`; `ProfileSelectionViewModel.kt` (`createProfile`, `updateProfile`, `loadAvatarCatalog`).

### SHELL-07 Copy and delete confirmations

**What it's for.** Applies another profile's settings, or removes a secondary profile.
**Opens from.** Profile Options or the create editor's source row; Back cancels to its caller.
**Screenshot.** `tv-shell-profile-copy.jpg`, `tv-shell-profile-delete.jpg`
**Layout.** TV dialog frame; source choices occupy a stacked list. Standard dialog max 720, padding 24, radius 16 and action gap 12 unless overridden.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-07c | Start fresh | “Start Fresh” | Clears pending source, API-key copy and matching | New-profile source dialog; default |
| SHELL-07a | Source profile | “{name}” or “{name} (Primary)” | Selects one source, not a profile switch | Source dialog; existing-profile copy excludes the target |
| SHELL-07d | Copy missing credentials | “API Keys: Do Not Copy” or “API Keys: Copy Missing Keys” | Toggles filling only missing keys | Existing-profile copy; new-profile source dialog only after selecting a profile. Default off |
| SHELL-07e | Copy Live TV | “Live TV: Copy” or “Live TV: Do Not Copy” | Toggles inclusion of Live TV choices | Existing-profile copy; default on. Forced on/disabled while Keep Matched is on |
| SHELL-07f | Keep matched | “Keep Matched: Off” or “Keep Matched: On” | Toggles continued copying between matched profiles | Existing-profile copy; new-profile source dialog only after selecting a profile. Default off |
| SHELL-07g | Choose settings | “Choose settings…” | Closes the dialog and opens the sharing copy screen preset to the target | Existing-profile copy entered through Manage Profiles, with a Back callback and active profile ID 1 |
| SHELL-07h | Leave source picker | “Cancel” | Discards pending source choices | New-profile source dialog |
| SHELL-07i | Apply source choice | “Apply” | Saves the pending choices to the Create Profile draft, without copying yet | New-profile source dialog |
| SHELL-07j | Cancel existing copy | “Cancel” | Closes without copying | Existing-profile copy, disabled while copying |
| SHELL-07k | Copy to existing profile | “Copy Settings”; “Copying…” while busy | Copies from selected source to target | Existing-profile copy; enabled only with source and no copy underway |
| SHELL-07b | Confirm deletion | “Delete Profile” | Removes the profile and closes confirmation | Deletable profile; verifies current PIN before showing confirmation if locked |

**States.** New-profile dialog title “Profile Settings”; subtitle “Start fresh or copy TV settings from another profile once.” Exclusions: “OAuth, addons, plugins, home layout, PIN, history, library, downloads, and device-specific settings stay unchanged.” Existing-profile copy title “Copy Settings to {profile}”; subtitle “Choose a source profile. Its supported TV settings will replace this profile’s settings once.” Source heading “Copy from”. Its two notes: “Live TV copies favorites, custom groups, group and channel order, hidden groups and channels, On Demand and Sports choices, Calendar shows and side-menu pages. Playlists, guides and Live TV settings are already shared by every profile.” and “Existing API keys are kept. OAuth, addons, plugins, home layout, PIN, history, library, downloads, and device-specific settings stay unchanged.” The Choose settings summary says “Copy only some settings, in Settings › Live TV & extras › Profiles, sync & backup.” With matching on, both dialogs add “From now on, a change on one matched profile changes them all. Name, picture, PIN, watch history, Continue Watching, library and reminders stay each profile's own.” Existing-copy success “Settings copied from {source} to {target}.” Failure, shown above buttons “Could not copy settings. Check your connection and try again.” New-profile copy success “Profile created with settings from {source}.” Partial failure “Profile created, but settings could not be copied. You can retry from Profile Options.” Stop Matching feedback “{profile} is no longer matched. It keeps its current settings.”

Delete title “Delete Profile?”; body “This will permanently delete this profile and all its data including library, watch history, and addon settings. This cannot be undone.” The confirmation has only the “Delete Profile” button; there is no displayed Cancel button.

**Remote.** New-profile source dialog (520 dp wide) focuses previously selected source, or Start Fresh. Existing-profile copy (560 dp wide) focuses primary source if eligible, otherwise first remaining source. Up/Down navigate and scroll source/toggle list; Left/Right choose between paired footer actions. OK on source or toggle changes pending selection without submitting. Back discards draft dialog changes; existing-profile copy ignores Back while busy. Delete dialog (420 dp wide) focuses its only button after 2 frames; OK commits, Back cancels. No channel, number, colour or play bindings.
**Rules.** Primary cannot be deleted. The copy source never changes. Existing-profile matching forces Live TV copy even when prior independent toggle was off; switching matching off returns to that independent toggle value. Start Fresh clears the pending flags. One-time copy does not start a durable match unless requested. Stop Matching leaves already applied values unchanged.
**Settings that change it.** Source profile contents, PIN, matching state.
**Code.** `ui/screens/profile/ProfileSettingsCopyDialogs.kt`; `ProfileSelectionScreen.kt` (`ProfileSelectionScreen`, `CreateProfileOverlay`); `ProfileSelectionViewModel.kt` (`copyProfileSettings`, `copyLiveTvChoices`, `stopMatching`, `deleteProfile`); `ui/theme/ComponentTokens.kt`.

### SHELL-08 Profile PIN

**What it's for.** Verifies profile access and protects PIN change, removal or profile deletion.
**Opens from.** Locked selection, or the lock actions on the profile options. Back cancels and returns to the caller.
**Screenshot.** `tv-shell-profile-pin.jpg`
**Layout.** Centred heading, four boxes 118 × 118 with 14 gaps; compact with keyboard 90 × 90 and 10 gaps. Heading-to-boxes 42, boxes-to-support 26 in regular; support max 720. Bottom safe area 28 plus keyboard when shown.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-08a | Unlock PIN entry | “Enter your PIN to access {profile}.” | Verifies after the fourth digit; success selects the profile | Opening a protected profile |
| SHELL-08b | New PIN entry | “Create a 4-digit PIN for {profile}.” | After four digits, advances to confirmation without saving | Set PIN; also after successful current-PIN verification for change |
| SHELL-08e | Confirm PIN entry | “Confirm your new PIN.” | Saves on the fourth digit if it matches; otherwise clears both entries and returns to new PIN | Second stage of Set PIN |
| SHELL-08c | Change verification | “Enter current PIN to change PIN for {profile}.” | On correct PIN, opens new PIN entry | Change PIN |
| SHELL-08f | Remove verification | “Enter current PIN to remove lock for {profile}.” | On correct PIN, removes the lock | Remove PIN |
| SHELL-08g | Delete verification | “Enter current PIN to delete {profile}.” | On correct PIN, opens delete confirmation | Deleting a locked profile |
| SHELL-08d | Back hint | “Press back to cancel” | Read-only reminder; Back dismisses | Every PIN overlay |
| SHELL-08h | Recovery hint | “Forgot PIN? Reset it from your Nuvio account on nuvio website.” | Read-only; no link in the overlay | Unlock and current-PIN verification |

**States.** Unlock support: “Use your remote or keyboard to enter 4 digits.” Change verification: “Enter the current 4-digit PIN before setting a new one.” Remove verification: “Enter the current 4-digit PIN to remove this lock.” Delete verification: “Enter the current 4-digit PIN before deleting this profile.” New PIN: “This PIN will be required before opening this profile.” Confirmation: “Re-enter the same 4 digits to finish setup.” Support text is replaced by “Verifying…” during a single-entry RPC or “Saving…” during a PIN write. Errors replace support text and shake the digit boxes: “PINs did not match. Enter a new PIN again.”, “Invalid PIN. Try again.”, “Current PIN is incorrect.”, “Could not verify PIN. Try again.”, “Could not save PIN. Try again.”, or “Profile is locked. Try again in {seconds}s.” If the server reports another PIN already exists when saving without verified current PIN, display “This profile already has a PIN. Enter the current PIN to change it.” Successful writes can show “PIN saved for {profile}.” or “PIN lock removed for {profile}.” in the caller.

**Remote.** The hidden numeric field is the only focusable element; request focus after 2 frames and open the keyboard. D-pad Up/Down/Left/Right do not move between the four decorative boxes. OK, Enter and numeric-keypad Enter refocus the field and show the keyboard. Numeric row and keypad keys append digits; Delete/Clear removes the last digit. Entry and deletion ignore edits while working; typing after error clears the error. Back first closes the open input keyboard; when the overlay gets Back or Escape it cancels. Hold OK has no separate command. No colour, channel or playback bindings.

**Rules.** Fourth digit submits automatically; clear the typed digits before sending the request so completion cannot resubmit the same PIN. Creating/changing requires two matching 4-digit entries. PIN formatting is masked; never display the entered number in visible state text. Verification does not itself switch accounts.
**Settings that change it.** Profile's remote PIN-enabled state.
**Code.** `ui/screens/profile/ProfileSelectionScreen.kt` (`ProfileUnlockDialog`, `ProfilePinOverlay`, `ProfilePinBoxes`, `keyCodeToDigit`); `ProfileSelectionViewModel.kt` (`refreshProfilePinStates`, `verifyProfilePin`, `setProfilePin`, `clearProfilePin`).

### SHELL-09 Account, sign-out and linked devices

**What it's for.** Shows account status and sync counts, and changes account by signing out and signing in again.
**Opens from.** Settings > Account; compatibility `account` route exposes device-link and sync-code cards. Back returns to Settings or the previous caller.
**Screenshot.** `tv-shell-account.jpg`, `tv-shell-sign-out.jpg`
**Layout.** Settings side detail column has 6–8 gaps, status and note above actions. Counts card has 10 padding, total row then profile rows; profile avatars 22. Compatibility Account uses a heading and action cards with 28 icons.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-09a | Sign in | “Sign In with QR” or “Sign In”; compatibility “Sign In / Create Account” | Opens sign-in pane | Signed out |
| SHELL-09b | Sync overview | Totals and rows for add-ons, plugins, library, progress, watched | Read-only | Signed in; loading card pending counts |
| SHELL-09c | Sign Out | “Sign Out” | Opens confirmation; does not yet sign out | Signed in |
| SHELL-09f | Cancel sign-out | “Cancel” | Closes confirmation and keeps account | Confirmation open; initially focused |
| SHELL-09g | Confirm sign-out | “Sign Out” | Signs out and closes confirmation | Confirmation open |
| SHELL-09d | Device links | “Linked Devices”, count, “Unlink” | Unlinks the selected device | Compatibility Account |
| SHELL-09e | Codes | “Generate Sync Code” and “Link Device” | Starts legacy device linking | Compatibility Account; availability depends on auth state |

**States.** Sign-out confirmation title: “Sign out?” Body: “You will need to sign in again to sync library, watch progress, addons, and plugins on this device.” Buttons in order: “Cancel”, “Sign Out”. Account loading, signed-out, signed-in, loading sync data, and no linked devices are distinct. Never put a real identity or device name into a reference capture.
**Remote.** OK on “Sign Out” opens confirmation with focus on “Cancel”. Right moves to “Sign Out”; Left moves to “Cancel”; OK invokes the focused action. Back dismisses confirmation before leaving Account.
**Rules.** Distinguish changing profiles from changing accounts; the latter is sign out then sign in. Account sync and compatibility device linking are separate.
**Settings that change it.** Remote backend and account state.
**Code.** `ui/screens/account/AccountSettingsContent.kt` (`AccountSettingsContent`, `SignedInAccountSettingsContent`, `SyncOverviewCard`), `AccountScreen.kt` (`AccountScreen`, `LinkedDevicesSection`), `AccountSignOutConfirmationDialog.kt`, `AccountViewModel.kt`.

### SHELL-10 Generate and claim a sync code

**What it's for.** Links a second device using a generated code and a chosen PIN; this is not the profile PIN.
**Opens from.** Account device linking (`sync_code_generate`, `sync_code_claim`); Done/Back returns to Account.
**Screenshot.** `tv-shell-sync-generate.jpg`, `tv-shell-sync-claim.jpg`
**Layout.** Centred card with 20-radius; generated-code and success callouts padded 20; headed form above the action.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-10a | Generate PIN | “Choose a PIN (4-8 characters)”; placeholder “Enter PIN” | Edits a masked numeric-password input; only accepts updates of at most 8 characters | Generate form |
| SHELL-10c | Generate code action | “Generate Code”; busy “Generating…” | Requests code after pushing local sync data | Generate form; button enabled with 4–8 characters and no request underway |
| SHELL-10d | Generated code | “Your Sync Code” and the code | Exposes generated code for entry on another device; read-only | Successful generate |
| SHELL-10e | Generate done | “Done” | Clears generated code and returns to Account | Successful generate |
| SHELL-10b | Claim code | “Sync Code”; placeholder `XXXX-XXXX-XXXX-XXXX-XXXX` | Uppercases typed code | Claim form |
| SHELL-10f | Claim PIN | “PIN”; placeholder “Enter PIN” | Edits masked numeric-password input; only accepts updates of at most 8 characters | Claim form |
| SHELL-10g | Claim action | “Link Device”; busy “Linking…” | Sends typed code and PIN | Claim form; button enabled with a nonblank code, 4–8 PIN characters and no request underway |
| SHELL-10h | Claim done | “Done” | Clears success flag and returns to Account | Successful claim |

**States.** Generate title “Generate Sync Code”; body “Create a PIN to protect your sync code. Share the code with your other devices.” Success adds “Enter this code and your PIN on your other device to link them.” Claim title “Link Device”; body “Enter the sync code and PIN from your other device to link this device.” Success replaces the form with “Device linked successfully! Your addons and plugins will now sync.” If either route has no authenticated session, submitting displays “Sign in with an account first.” Otherwise errors use user-facing result text from the request.
**Remote.** Up/Down follow the column: generation PIN → Generate Code, or claim code → claim PIN → Link Device, reversed with Up. OK on a field opens the keyboard; OK on an enabled action invokes it. Keyboard Next on claim code moves to claim PIN; keyboard Done hides the keyboard and attempts submission when fields meet length/nonblank requirements. Back dismisses the keyboard before leaving the page; Done returns to Account from either success page. No other app shortcuts in either form.
**Rules.** Legacy linking PIN is 4–8 characters and distinct from the four-digit profile lock. Generate pushes existing local sync data before requesting code. Claim success refreshes effective owner and pulls remote data; pull failure doesn't convert a successful claim to an error. A failed claim request signs out non-explicitly and displays the error.
**Settings that change it.** Account availability; no saved appearance control local to these forms.
**Code.** `ui/screens/account/SyncCodeGenerateScreen.kt` (`SyncCodeGenerateScreen`), `SyncCodeClaimScreen.kt` (`SyncCodeClaimScreen`), `ui/navigation/NuvioNavHost.kt` (`PlaybackNavHost`).

### SHELL-11 Side menu and top chrome

**What it's for.** Routes between main pages and identifies the active profile/page.
**Opens from.** Visible on root pages; Back from root content opens it. Detail/stream/player leaf routes don't keep it. In-page Live TV full screen suppresses it, including while that transition is pending.
**Screenshot.** `tv-shell-menu-rail.jpg`, `tv-shell-menu-open.jpg`, `tv-shell-menu-pill.jpg`
**Layout.** Legacy rail 72 closed / 196 expanded, 148 item width; collapse-by-default can reserve zero. Modern floating pill and panel use 184 / 230 width tokens, 30-radius panel, 52-high rows, 22 icon, 34 leading visual, 14 content gap. Settings pinned at bottom. Built-in headers suppress when Modern Sidebar is on **and** start-collapsed is off; Live TV and Sports use their own tool bars, see [Live TV: Top bar and entry](../../modern-interface/live-tv.md#top-bar-and-entry) and [Sports: Top bar](../../modern-interface/sports.md#top-bar).

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-11a | Profile / brand | Active profile and its avatar, or brand treatment | Opens profile selection | Profile entry when enabled and named |
| SHELL-11b | Home | “Home” | Opens Home | Unless Home is hidden AND a different valid open-on-start route exists |
| SHELL-11e | Discover | “Discover” | Opens Discover | Discover location is In Sidebar |
| SHELL-11f | Search | “Search” | Opens Search | `search` not in `side_menu_hidden` |
| SHELL-11g | Library | “Library” | Opens Library | `library` not in `side_menu_hidden` |
| SHELL-11h | Calendar | “Calendar” | Opens Calendar | Not hidden and at least one followed show, a known episode from watched/saved shows, or Calendar set to show in menu |
| SHELL-11i | Live TV | “Live TV” | Opens Live TV | Live TV Show in Sidebar enabled |
| SHELL-11j | Sports | “Sports” | Opens Sports | Sports Show in Sidebar enabled |
| SHELL-11k | On Demand | “On Demand” | Opens On Demand | On Demand enabled, its menu flag set, and imported provider movies or series exist |
| SHELL-11l | Recordings | “Recordings” | Opens Recordings | Recordings sidebar flag set, Live TV in sidebar, AND at least one recording, schedule or series rule exists |
| SHELL-11m | Downloads | “Downloads” | Opens Downloads | Current profile has a download or ongoing transfer and `downloads` not hidden |
| SHELL-11n | NuTube | “NuTube” | Opens NuTube | Build supplies videos and videos enabled |
| SHELL-11o | Music | “Music” | Opens Music | Music enabled |
| SHELL-11p | Settings | “Settings” | Opens Settings | Always; apart from saved order, pinned at bottom |
| SHELL-11c | Section line and recording dot | Line before first visible Live TV family page that isn't first; activity dot | Indicates grouping and current recording | Line setting; dot on Recordings or Live TV if Recordings item absent |
| SHELL-11d | Modern pill | Current page icon and transient label | Opens menu / receives focus | Modern, root route; closed pill absent when start-collapsed |

**States.** Selected, focused and recording are independent. Recordings entered from the guide selects Live TV, as does Recordings without its own menu item. When no visible item matches, the pill uses the first visible item. Hidden Home redirects attempted Home navigation to the configured start page. Legacy closed background can fade away when Home hero art extends beneath it.
**Remote.** Back from content opens menu; Back again calls exit. Horizontal direction returns to content (mirrored for right-to-left); D-pad up/down moves rows. On root navigation the menu closes. With exit confirmation, first exit attempt shows “Press back again to exit”; second within 2 s exits.
**Rules.** Saved comma order drops unknowns and duplicates, inserting missing items after their usual predecessor. Modern label auto-collapses to icon after 3 s. Modern pending collapse waits 95 ms; panel visibility animation opens in 400 ms or closes in 300 ms. Glass is disabled below Android 12.
**Settings that change it.** `sidebar_collapsed_by_default` false, `modern_sidebar_enabled` false (with legacy fallback), `modern_sidebar_glass` DARK. Menu & Features writes `side_menu_order` (empty string defaults to table order), `side_menu_hidden` (empty string hides no listed pages), and `side_menu_line` (true). Exit confirmation is profile scope.
**Code.** `MainActivity.kt` (`LegacySidebarScaffold`, `ModernSidebarScaffold`, `CollapsedSidebarPill`, `FloatingPillAutoCollapseEffect`, `navigateToDrawerRoute`, `dispatchKeyEvent`); `ui/theme/ComponentTokens.kt`; `livetv/calendar/CalendarModels.kt` (`SideMenuPages.order`); `data/local/LayoutPreferenceDataStore.kt`.

### SHELL-12 Theme, input and shell notices

**What it's for.** Supplies shared styles and short app-level feedback.
**Opens from.** Always active; appearance settings are described in the Settings reference. This is a full-screen Android Activity, not a resizable desktop window.
**Screenshot.** `tv-shell-notices.jpg`
**Layout.** `buildNuvioTypography` type size/line-height in sp: display L/M/S 48/56, 36/44, 28/36; headline M/S 24/32, 20/28; title M/S 16/24, 14/20; body L/M/S 16/24, 14/20, 12/16; label L/M/S 14/20, 12/16, 10/14. See [Modern Interface: Text](../../modern-interface/spec.md#text) for the distinct `MuiText` implementation.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-12a | Theme | Palette background and accents; white primary text, secondary/tertiary neutrals; focus ring is palette-specific | Applies a profile appearance | Always |
| SHELL-12b | Black modes | AMOLED forces page black; AMOLED surfaces also force elevated, card, surface, variant, panel, field, menu and modal black | Changes background layers, not all overlay/accent roles | Appearance toggles |
| SHELL-12c | Notices | Exit, account logout and add-on install/result notices are native toasts | Time out without taking focus | Matching event |
| SHELL-12d | Key dispatcher | Back release/hold guard and per-page bindings | Routes key to active UI, prevents a held Back from being reused after navigation | Activity |

**States.** Themes don't by themselves alter loading, offline or signed-out logic. Player overlays and Live TV have their own colors and key handling.
**Remote.** D-pad and OK are not a global keyboard-shortcut palette; use page handlers. Back has page, menu and exit layers.
**Rules.** Don't copy a fixed white/black palette to every theme: `NuvioColorScheme` maps palette plus OLED flags. Use exact Live TV accent, gradient and focus tokens from linked Modern Interface sections for its scaled surfaces.
**Settings that change it.** Appearance theme, font, AMOLED Mode and AMOLED surfaces; confirm exit.
**Code.** `ui/theme/Theme.kt` (`NuvioTheme`), `Color.kt` (`NuvioColorScheme`), `Type.kt` (`getFontFamily`, `buildNuvioTypography`, `buildNuvioTextStyles`), `MainActivity.kt` (`dispatchKeyEvent`, `onCreate`).

### SHELL-13 Updater banner and release/install dialogs

**What it's for.** Announces, downloads and installs an Android package in builds with the full updater.
**Opens from.** Update check or release notification; details open from the banner. Close/Back dismisses the active layer.
**Screenshot.** `tv-shell-update.jpg`, `tv-shell-release-notes.jpg`, `tv-shell-install.jpg`, `tv-shell-unknown-sources.jpg`
**Layout.** Top banner minimum 76 high, 32 × 10 padding, columns 12 apart; 44 icon buttons. Release Notes dialog 680 wide, scroll body max 420 with 3-wide thumb. Optimized installation max 600 minus narrow-screen constraint; permission dialog 560.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| SHELL-13a | Banner status | Release tag or “Return to Stable {tag}”; package size when supplied | Read-only subtitle and progress | Update notice; hidden on ordinary player and both multiview routes |
| SHELL-13c | Release notes | Info icon, accessible label “Release notes” | Opens notes reader | Banner; disabled if release notes blank |
| SHELL-13b | Start download | “Download” | Downloads update | Available, no downloaded package and no error |
| SHELL-13f | Downloading | “Downloading…” | No action while already downloading | During transfer; remains a focusable button |
| SHELL-13g | Retry download | “Retry” | Starts a new download request | Error, no package, no transfer and update remains available |
| SHELL-13h | Request install | “Install” | Starts installer flow for downloaded package | Downloaded package, not currently downloading |
| SHELL-13i | Close banner | X; accessible label “Close” | Dismisses banner | Not downloading; automatic-update message uses timed ring |
| SHELL-13j | Notes reader | “Release notes”; release title and release Markdown | Scrolls notes | Release-notes dialog |
| SHELL-13d | Use system installer | “Use Android installer without optimization” | Starts standard Android install instead | Optimized install dialog |
| SHELL-13k | Confirm optimized install | “Install” | Starts optimized install | Optimized install dialog; initial focus |
| SHELL-13e | Open permission settings | “Open Settings” | Opens system install permissions | Unknown-sources dialog; initial focus |
| SHELL-13l | Close permission dialog | “Close” | Dismisses permission prompt | Unknown-sources dialog |

**States.** Banner subtitle precedence, highest first: “Updated automatically while the device was idle”; returned error message; “Downloading {integer}%” if a fraction is known; “Preparing download” otherwise while transferring; then one of the downloaded texts below; otherwise “Update available”. Standard download completion: “Download complete. Ready to install.” Optimized completion on Android 10 or later: “Download complete. The app closes while the update installs, which can take a minute. Open it again afterwards.” On Android 9 or earlier: “Download complete. The app closes while the update installs and opens again by itself, which can take a minute.” The notes reader has fallback “No release notes were provided.” if data becomes blank. Optimized dialog title “The app closes during this update”. On Android 10 or later, body “With optimized installs on, the app closes while Android installs and optimizes the update, and it can't be opened until that finishes. This can take about a minute. This is normal: wait, then open the app again.” On earlier Android, final sentence instead reads “This is normal: the app opens again by itself when it is done.” Permission title “App Update”; body “Allow installs from unknown sources to continue.”
**Remote.** Home's Live TV row allows Up to pass to the banner. Left/Right traverse enabled banner actions in visual order; OK acts, except for Downloading. Notes reader is initial focus in its dialog; Up/Down scroll by 160 px per press while possible; Back closes to the banner. Optimized dialog starts focused on Install, then Left or Up reaches the standard-installer button depending on whether it wraps; Up/Down scroll the body by 60% of its viewport when it still has room to scroll. Permission dialog starts on Open Settings; Right reaches Close, Left returns. OK invokes selected action; Back closes the active dialog. No hold-OK, playback, colour or channel bindings.
**Rules.** Package download and installation are separate. Auto-installed banners have no download/install button or file size; ring starts with 20 s and pauses when banner is focused or notes open, resuming with remaining time. While transferring hide Close, animate fill over 180 ms and clamp progress to 0–100%.
**Settings that change it.** Update channel and installer choices; see Settings reference.
**Code.** Full build `updater/ui/UpdateBanner.kt` (`UpdateBanner`, `AutoDismissCloseButton`), `UpdateDialogs.kt` (`UpdateReleaseNotesDialog`, `UpdateOptimizedInstallDialog`, `UpdateUnknownSourcesDialog`), `MainActivity.kt` (`UpdateBannerHost` call).

## Route and overlay check

`Screen.kt` and `NuvioNavHost.kt`: `experience_mode_selection`, `layout_selection`, `profile_selection`, `manage_profiles`, `account`, `auth_sign_in`, `auth_qr_sign_in`, `sync_code_generate`, `sync_code_claim` → SHELL-02/04/05/09/10. `MainActivity.kt` pre-navigation overlays → SHELL-01/03/05; Essentials QR/confirmation → SHELL-04; profile options/create/edit/copy/delete/unlock → SHELL-05–08; sign-out → SHELL-09; exit and notices → SHELL-11/12; update notes/install/permissions → SHELL-13. Settings pages, internal feature dialogs and full-screen player routes belong to their owning references.

## Still to check

- SHELL-03p–s — Shared playlist and add-on channel dialogs: field-by-field parity and validation remain in the Live TV reference.
- SHELL-03bh–cf, SHELL-04 — Check on screen: spatial D-pad handoff into secondary Plex/Silo choices and QR Close.
- SHELL-06–08, SHELL-11–12 — Full persistence/migration audit for profile draft defaults and shell theme/nav defaults not completed.
