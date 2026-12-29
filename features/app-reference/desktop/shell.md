# Shell — Desktop implementation

Source `3f7e7117d`. File paths without a prefix are under `composeApp/src/commonMain/kotlin/com/nuvio/app/`; `desktopMain:` is the corresponding desktop tree. Desktop page and menu differences are not changes to the Android TV reference. Geometry is dp unless marked otherwise.

### SHELL-01 Launch and splash

**Screenshot.** `desktop-shell-startup.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-01a | Different | One app gate owns loading, authentication, profile selection/edit and the main app. A cached profile load can bridge startup while remote data loads. | `AppGate.kt` (`AppGate`, `enterWithCachedProfiles`, `warmProfileBoundRepositories`) |
| SHELL-01b | Different | Unauthenticated state enters Auth unless local use is in effect. Authenticated profiles warm their repositories before the browsing surface; remembering the last profile can skip the picker when eligible. | `AppGate.kt` (`handleRememberedStartup`, `enterProfileGate`, `completeProfileSelection`); `features/profiles/ProfileRepository.kt` (`setRememberLastProfileEnabled`) |

### SHELL-02 QR and email sign-in

**Screenshot.** `desktop-shell-sign-in.jpg`, `desktop-shell-sign-up.jpg`, `desktop-shell-device-link.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-02a | Different | “Sign In with Link” starts the separate browser-approved flow only in sign-in mode and when the server advertises TV login. No QR square in the waiting card. | `features/auth/DeviceLinkAuthSection.kt (DeviceLinkAuthSection)` |
| SHELL-02f | Different | While waiting, show the code in a 16-dp-radius plate, 18-dp padding, base 26/30 sp code with 2.5 sp tracking. “Open nuvio.tv/link” launches the browser. Launch failure shows “Couldn't open the link.” | `features/auth/DeviceLinkAuthSection.kt (DeviceLinkAuthSection)` |
| SHELL-02g | Missing | There is no expiry countdown; use “Waiting for approval…” while pending, then “Signing in…” while completing. Expiry is shown when the link enters Failed. | `features/auth/DeviceLinkAuthSection.kt (DeviceLinkAuthSection)` |
| SHELL-02b | Different | Desktop placeholder “Email”. At 900 dp and up the wide brand/form layout is used; at smaller widths the form stacks. | `features/auth/AuthScreen.kt` |
| SHELL-02h | Same | “Password” starts masked; the eye action toggles whether it is visible. | `features/auth/AuthScreen.kt` |
| SHELL-02i | Different | “Sign In” submits email/password; submission requires a nonblank email and password of at least 6 characters, and no request underway. In sign-up mode, the primary action is “Create Account”. | `features/auth/AuthScreen.kt` |
| SHELL-02e | Same | “Terms” opens the published terms in the browser. | `features/auth/AuthScreen.kt` |
| SHELL-02c | Different | Failure offers “Try Again” rather than “Refresh QR”. Failure body is “This code expired.” or “Link sign-in failed.”. During the start request, disabled “Creating code…” replaces the idle link button. | `features/auth/DeviceLinkAuthSection.kt (DeviceLinkAuthSection)` |
| SHELL-02j | Missing | Successful sign-in leaves the auth form; Sign Out is in Account settings. | `features/settings/AccountSettingsPage.kt (AccountSettingsBody)` |
| SHELL-02d | Same | “Continue without account” starts local use. Sign-up does not silently use local mode. | `features/auth/AuthScreen.kt` (`AuthScreen`, local-use action); `AppGate.kt` |
| SHELL-02k | Different | Successful sign-in advances to profile/app gate automatically, without a separate named Continue button. | `AppGate.kt (AppGate)` |
| SHELL-02l | Different | Browser-link waiting shows “Cancel” until completion starts; leaving the auth screen cancels its link request. | `features/auth/DeviceLinkAuthSection.kt (DeviceLinkAuthSection)` |
| SHELL-02m | Missing | No signed-in add-on counter in the Desktop sign-in form. | `features/auth/AuthScreen.kt` |
| SHELL-02n | Missing | No signed-in plugin counter in the Desktop sign-in form. | `features/auth/AuthScreen.kt` |
| SHELL-02o | Missing | No signed-in library counter in the Desktop sign-in form. | `features/auth/AuthScreen.kt` |
| SHELL-02p | Missing | No signed-in progress counter in the Desktop sign-in form. | `features/auth/AuthScreen.kt` |
| SHELL-02q | Missing | No compatibility Sign In page containing a “Continue with QR” button. | `features/auth/AuthScreen.kt` |

#### SHELL-02 Server options, discovery and trust

**Screenshot.** `desktop-shell-server-menu.jpg`, `desktop-shell-server-connect.jpg`, `desktop-shell-server-trust.jpg`, `desktop-shell-server-official.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-02r | Different | “Server options” overflow at top-end, 8 dp from end, 4 dp beyond top status inset. Click opens anchored Menu. | `features/auth/ServerConnectionDialogs.kt` (`ServerConnectionMenu`) |
| SHELL-02s | Different | “Use official server” is first in both backends, disabled when official active instead of hidden. | `features/auth/ServerConnectionDialogs.kt` (`ServerConnectionMenu`) |
| SHELL-02t | Same | “Connect to custom server” opens discovery when official active. | `features/auth/ServerConnectionDialogs.kt` (`ServerConnectionMenu`) |
| SHELL-02u | Same | “Connect to another server” opens discovery when custom active. | `features/auth/ServerConnectionDialogs.kt` (`ServerConnectionMenu`) |
| SHELL-02v | Different | URI field starts blank and disables during check. The surface is a fully expanded modal sheet with drag handle. | `features/auth/ServerConnectionDialogs.kt` (`ServerConnectionSheet`) |
| SHELL-02w | Different | No Cancel row in the input sheet; dismiss it to clear discovery. | `features/auth/ServerConnectionDialogs.kt` (`ServerConnectionSheet`) |
| SHELL-02x | Different | Full-width 56 dp “Check server”; checking shows spinner and “Checking…”. | `features/auth/ServerConnectionDialogs.kt` (`ServerConnectionSheet`) |
| SHELL-02y | Same | Review displays “Discovered backend” with resolved URL in a read-only detail block. | `features/auth/ServerConnectionDialogs.kt` (`ServerTrustDialog`) |
| SHELL-02z | Same | “Client configuration” identifies automatically discovered publishable key without showing its value. | `features/auth/ServerConnectionDialogs.kt` (`ServerTrustDialog`) |
| SHELL-02aa | Same | “Cancel” dismisses trust review, disabled switching. | `features/auth/ServerConnectionDialogs.kt` (`ServerTrustDialog, DialogActions`) |
| SHELL-02ab | Same | “I trust this server” starts switch and shows “Switching…” while busy, preventing dismissal. | `features/auth/ServerConnectionDialogs.kt` (`ServerTrustDialog, DialogActions`) |
| SHELL-02ac | Same | “Cancel” dismisses official confirmation, disabled switching. | `features/auth/ServerConnectionDialogs.kt` (`OfficialServerDialog, DialogActions`) |
| SHELL-02ad | Same | “Use official server” confirms and shows “Switching…” while busy. | `features/auth/ServerConnectionDialogs.kt` (`OfficialServerDialog, DialogActions`) |

Review, trust-warning and official headings/bodies use the same text and HTTPS/public decision order as TV. Discovery errors appear inline under the URL, not a toast. No backend switch from only checking the URL.

### SHELL-03 First-time services

**Screenshot.** None; the TV hub is absent from this desktop app gate.

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-03a | Missing | No dedicated welcome-back service restoration step; startup warms profiles instead. | `AppGate.kt` (`AppGate`) |
| SHELL-03b | Missing | No first-run IPTV tile. | `AppGate.kt (AppGate)` |
| SHELL-03f | Missing | No first-run Add-ons tile. | `AppGate.kt (AppGate)` |
| SHELL-03g | Missing | No first-run Debrid tile. | `AppGate.kt (AppGate)` |
| SHELL-03h | Missing | No first-run Media server tile. | `AppGate.kt (AppGate)` |
| SHELL-03i | Missing | No first-run NuTube tile. | `AppGate.kt (AppGate)` |
| SHELL-03j | Missing | No first-run Music tile. | `AppGate.kt (AppGate)` |
| SHELL-03k | Missing | No first-run Tracking tile. | `AppGate.kt (AppGate)` |
| SHELL-03l | Missing | No first-run Usenet tile. | `AppGate.kt (AppGate)` |
| SHELL-03c | Missing | No setup tile badges. | `AppGate.kt` (`AppGate`) |
| SHELL-03d | Missing | The local/auth choice is the exit from the startup form, not a service-hub Continue. | `AppGate.kt`; `features/auth/AuthScreen.kt` |
| SHELL-03m | Missing | No first-run “Skip for now” hub footer. | `AppGate.kt (AppGate)` |
| SHELL-03e | Missing | Services are configured after startup through their own Settings destinations. | `navigation/Routes.kt`; `MainAppContent.kt` |
| SHELL-03n | Missing | No first-run service-step “Done” footer. | `AppGate.kt (AppGate)` |

#### SHELL-03 service steps

**Screenshot.** None; no onboarding service-step routes in this gate.

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-03o | Missing | No IPTV phone QR control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03p | Missing | No M3U control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03q | Missing | No Xtream control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03r | Missing | No Stalker control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03s | Missing | No Add-on channels control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03t | Missing | No Remove failed playlist control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03u | Missing | No Add-on phone QR control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03v | Missing | No Add-on link input control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03w | Missing | No Install action control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03x | Missing | No Reject phone changes control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03y | Missing | No Confirm phone changes control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03z | Missing | No Tracking consent checkbox control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03aa | Missing | No Cancel tracking consent control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ab | Missing | No Install tracking add-on control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ac | Missing | No Torbox control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ad | Missing | No Premiumize control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ae | Missing | No Plex control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03af | Missing | No Jellyfin control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ag | Missing | No Emby control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ah | Missing | No Silo control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ai | Missing | No Server address control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03aj | Missing | No Username control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ak | Missing | No Password control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03al | Missing | No Server login control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03bh | Missing | No first-run Media server step; no plex server control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bi | Missing | No first-run Media server step; no cancel server choice control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bj | Missing | No first-run Media server step; no plex home user control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bk | Missing | No first-run Media server step; no back from plex users control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bl | Missing | No first-run Media server step; no plex home pin control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03ce | Missing | No first-run Media server step; no Plex PIN submit control in this gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bm | Missing | No first-run Media server step; no back from plex pin control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bn | Missing | No first-run Media server step; no cancel plex failure control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bo | Missing | No first-run Media server step; no retry plex failure control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bp | Missing | No first-run Media server step; no silo address control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bq | Missing | No first-run Media server step; no cancel address control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03br | Missing | No first-run Media server step; no discover silo control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03am | Missing | No Silo password alternative control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03bs | Missing | No first-run Media server step; no silo username control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bt | Missing | No first-run Media server step; no silo password control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bu | Missing | No first-run Media server step; no return to silo code control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bv | Missing | No first-run Media server step; no back to silo address control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bw | Missing | No first-run Media server step; no silo password login control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bx | Missing | No first-run Media server step; no silo profile control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03by | Missing | No first-run Media server step; no cancel silo profiles control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03bz | Missing | No first-run Media server step; no silo profile pin control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03cf | Missing | No first-run Media server step; no Silo PIN submit control in this gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03ca | Missing | No first-run Media server step; no cancel silo pin control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03cb | Missing | No first-run Media server step; no back from silo pin control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03cc | Missing | No first-run Media server step; no cancel silo failure control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03cd | Missing | No first-run Media server step; no retry silo failure control in the startup gate. | `AppGate.kt` (`AppGate`) |
| SHELL-03an | Missing | No Trakt control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ao | Missing | No Simkl control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ap | Missing | No MDBList control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03aq | Missing | No NuTube enable control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ar | Missing | No Music enable control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03as | Missing | No Code retry control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03at | Missing | No Replace displayed code control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03au | Missing | No Usenet provider server control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03av | Missing | No Usenet provider port control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03aw | Missing | No Usenet provider username control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ax | Missing | No Usenet provider password control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ay | Missing | No Usenet connections control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03az | Missing | No Indexer name control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03ba | Missing | No Indexer address control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03bb | Missing | No Indexer credential control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03bc | Missing | No Validate and save Usenet control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03bd | Missing | No Usenet phone setup control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03be | Missing | No Close Usenet phone setup control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03bf | Missing | No Decline first use control inside a first-run service step. | `AppGate.kt` (`AppGate`) |
| SHELL-03bg | Missing | No Accept first use control inside a first-run service step. | `AppGate.kt` (`AppGate`) |

### SHELL-04 Experience, add-ons prompt and Home layout

**Screenshot.** None for the TV startup choices.

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-04a | Missing | No Essential choice or corresponding startup layout write. | `AppGate.kt`; `navigation/Routes.kt` |
| SHELL-04d | Missing | No Advanced choice or mode-dependent onboarding branch. | `AppGate.kt`; `navigation/Routes.kt` |
| SHELL-04b | Missing | No Modern View preview card on Desktop startup. | `AppGate.kt`; `navigation/Routes.kt` |
| SHELL-04e | Missing | No Grid View preview card on Desktop startup. | `AppGate.kt`; `navigation/Routes.kt` |
| SHELL-04f | Missing | No Classic View preview card on Desktop startup. | `AppGate.kt`; `navigation/Routes.kt` |
| SHELL-04g | Missing | No apply button for a pre-Home layout picker. Window navigation and Home options live in Settings. | `AppGate.kt`; `features/settings/LayoutSettingsPage.kt` |
| SHELL-04h | Missing | No startup add-on input; the normal Add-ons page provides installation. | `AppGate.kt`; `features/settings/SettingsFullScreenPages.kt` (`AddonsSettingsScreen`) |
| SHELL-04i | Different | No Essentials-only Install control. Installation is in regular add-on management. | `AppGate.kt`; `features/settings/SettingsFullScreenPages.kt` (`AddonsSettingsScreen`) |
| SHELL-04j | Missing | No Show QR button from an Essentials gate. | `AppGate.kt` |
| SHELL-04k | Missing | No Essentials-specific QR Close. | `AppGate.kt` |
| SHELL-04l | Missing | No Essentials-specific phone edit Reject. | `AppGate.kt` |
| SHELL-04m | Missing | No Essentials-specific phone edit Confirm. | `AppGate.kt` |
| SHELL-04c | Missing | No Essentials-specific “Continue for now” transition. | `AppGate.kt` |

### SHELL-05 Profile picker and management

**Screenshot.** `desktop-shell-profiles.jpg`, `desktop-shell-sidebar-profiles.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-05a | Same | “Who's watching?” at 30 sp. At 768 wide use the wide arrangement; narrow grid wraps rows. Card gap 20; avatar 100 with 110 ring/slot and 8 card padding. Click selects or opens PIN. | `features/profiles/ProfileSelectionScreen.kt` (`ProfileSelectionScreen`, profile tile) |
| SHELL-05b | Different | “Manage Profiles” toggles editing from the same picker. Desktop can also open profile controls from the navigation avatar. | `ProfileSelectionScreen.kt`; `features/profiles/ProfileSwitcherTab.kt` |
| SHELL-05c | Different | Circle avatar or initials at 38 sp; name 16 sp; small lock/edit overlay changes with mode. | `features/profiles/ProfileSelectionScreen.kt` (profile tile) |
| SHELL-05d | Same | Add-profile tile uses 100 circle/110 slot and 40 icon; max six profiles. | `ProfileSelectionScreen.kt` (add tile); `features/profiles/ProfileModels.kt` (`MAX_PROFILES`), `ProfileRepository.kt` (`createProfile`) |
| SHELL-05e | Different | Click a profile in management mode to enter its editor; no 360-dp TV Options panel. | `features/profiles/ProfileSelectionScreen.kt`, `AppGate.kt` |
| SHELL-05f | Different | Copy Settings is an inline card on an existing profile editor when there is another source profile. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-05g | Different | “Stop Matching” is in the inline Copy Settings card when the group includes another existing profile. Leaves current values in place. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-05h | Different | “Set PIN Lock” is in the Security card when no PIN is set. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-05i | Missing | Security card shows either Set PIN Lock or Remove PIN Lock; no separate Change PIN button in this editor. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-05j | Different | “Remove PIN Lock” in Security opens the current-PIN removal prompt. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-05k | Different | “Delete Profile” below save opens confirmation only for a profile with index above 1. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |

### SHELL-06 Create, edit, avatar and background

**Screenshot.** [`desktop-shell-profile-editor.jpg`](images/desktop-shell-profile-editor.jpg), `desktop-shell-profile-avatar.jpg`, `desktop-shell-profile-background.jpg`

![Desktop: shell profile editor](images/desktop-shell-profile-editor.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-06a | Different | “Profile name” is a regular text field; editor writes typed text to the draft without TV's 20-character key-entry guard. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06e | Different | Use Back in the screen header instead of the TV Create header's separate Cancel button. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06f | Different | “Create Profile” is the main lower-page button; disabled if name is blank, custom avatar URL is invalid, or saving is underway. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06g | Different | “Save Changes” is the main lower-page button, with the same enablement conditions as Create Profile. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06h | Different | Use header Back instead of an inline Cancel below the name. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06b | Different | Avatar choices are inline in the editor, not an Avatar tab. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06i | Same | Click a catalog avatar to preview it. A new profile defaults to the first catalog choice if there is no custom URL or prior selection. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06c | Different | Inline background picker for editing an existing profile with member access; absent in creation. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06j | Different | Background choices are inline in the editor, not exposed through a Background tab. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-06d | Different | The inline Profile Settings card appears on creation when another profile exists, rather than in a popup. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |

### SHELL-07 Copy and delete confirmations

**Screenshot.** `desktop-shell-profile-delete.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-07c | Same | “Start Fresh” clears draft source and both credential/matching switches; default for a new profile. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07a | Different | Click one inline source row. Existing copy excludes target; default primary when eligible, otherwise first remaining source. New profile defaults Start Fresh. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07d | Different | “Copy API Keys” switch starts off. In new profile it is shown only after a source is selected. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07e | Different | “Copy Live TV Choices” starts on in existing-profile copy; matching forces it on and disables it. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07f | Different | “Keep Matched” switch starts off; new-profile editor shows it only once a source is selected. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07g | Missing | The inline card has no Choose settings shortcut. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07h | Missing | No new-profile source dialog; leaving the whole editor discards the draft. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07i | Missing | No Apply intermediate step; Create Profile itself applies source choices after creation. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07j | Missing | No existing-profile copy dialog to close or cancel; Copy Settings is an inline card. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07k | Different | “Copy Settings” runs from the inline card after source choice, disables itself while copying, and shows success in a modal or failure inline. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |
| SHELL-07b | Different | “Delete Profile” confirmation has a “Delete” button and a “Cancel” button; on confirm it deletes and leaves the editor. | `features/profiles/ProfileEditScreen.kt` (`ProfileEditScreen`) |

### SHELL-08 Profile PIN

**Screenshot.** `desktop-shell-profile-pin.jpg`, `desktop-shell-sidebar-pin.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-08a | Different | Four 16-dp dots with 16 gaps sit above keypad; keypad has 64-dp keys and 12 gaps; click digits or use keyboard. Backspace/Delete remove input. Sidebar can show compact PIN inline. | `features/profiles/PinEntryDialog.kt` (`PinEntryDialog`, `PinDot`, `PinKeypad`), `ProfileSwitcherTab.kt` (`SidebarCompactPinEntry`, `SidebarCompactPinKeypad`) |
| SHELL-08b | Different | “Enter new PIN” verifies the write after one four-digit entry; supplying the current PIN is required only when replacing an existing lock. | `features/profiles/ProfileEditScreen.kt (PinSetupDialog)` |
| SHELL-08e | Missing | The new PIN is written after one entry; no repeat-confirmation step. | `features/profiles/ProfileEditScreen.kt (PinSetupDialog)` |
| SHELL-08c | Same | “Enter current PIN” precedes the new-PIN input when replacing an existing lock. | `features/profiles/ProfileEditScreen.kt (PinSetupDialog)` |
| SHELL-08f | Same | Current PIN is verified through the remove operation before the lock clears. | `features/profiles/ProfileEditScreen.kt (ProfileEditScreen)` |
| SHELL-08g | Different | No distinct TV-style current-PIN prompt inside the delete confirmation; access to editing a protected profile is gated earlier. | `AppGate.kt (AppGate); features/profiles/ProfileEditScreen.kt (ProfileEditScreen)` |
| SHELL-08d | Different | Desktop uses its modal dismiss action rather than the TV “Press back to cancel” hint. | `features/profiles/PinEntryDialog.kt (PinEntryDialog)` |
| SHELL-08h | Different | No TV website hint in the keypad. Account-password recovery is a separate locked-profile action. | `features/profiles/ProfileRepository.kt (clearPinWithPassword)` |

### SHELL-09 Account and sign-out

**Screenshot.** `desktop-shell-account.jpg`, `desktop-shell-sign-out.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-09a | Different | Auth gate hosts normal sign-in, plus a backend control and saved-account actions described below. | `AppGate.kt`; `features/auth/AuthScreen.kt` |
| SHELL-09b | Different | Account information is presented in Settings, not TV's compatibility device-linking page. | `features/settings/AccountSettingsPage.kt` (`AccountSettingsBody`, `AccountInfoRow`) |
| SHELL-09c | Same | “Sign Out” opens the confirmation. Title “Sign Out?”; message “You will be returned to the login screen.” | `features/settings/AccountSettingsPage.kt (AccountSettingsBody)` |
| SHELL-09f | Same | “Cancel” closes the confirmation without signing out. | `features/settings/AccountSettingsPage.kt (AccountSettingsBody)` |
| SHELL-09g | Same | “Sign Out” closes the confirmation and signs out the current session. | `features/settings/AccountSettingsPage.kt (AccountSettingsBody)` |
| SHELL-09d | Missing | No TV linked-devices list route. | `navigation/Routes.kt` |
| SHELL-09e | Missing | No TV account action cards for legacy sync codes. | `navigation/Routes.kt` |

### SHELL-10 Generate and claim a sync code

**Screenshot.** None; not a Desktop route.

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-10a | Missing | No account sync-code generation page. | `navigation/Routes.kt` |
| SHELL-10c | Missing | No corresponding legacy control to request code on Desktop. | `navigation/Routes.kt` |
| SHELL-10d | Missing | No corresponding legacy control to show generated code on Desktop. | `navigation/Routes.kt` |
| SHELL-10e | Missing | No corresponding legacy control to finish generation on Desktop. | `navigation/Routes.kt` |
| SHELL-10b | Missing | No account sync-code claim page; device sign-in is part of Auth. | `navigation/Routes.kt`; `features/auth/AuthScreen.kt` |
| SHELL-10f | Missing | No corresponding legacy control to enter legacy claim PIN on Desktop. | `navigation/Routes.kt` |
| SHELL-10g | Missing | No corresponding legacy control to submit legacy claim on Desktop. | `navigation/Routes.kt` |
| SHELL-10h | Missing | No corresponding legacy control to finish claim on Desktop. | `navigation/Routes.kt` |

### SHELL-11 Sidebar and top bar

**Screenshot.** `desktop-shell-menu-rail.jpg`, [`desktop-shell-menu-hover.jpg`](images/desktop-shell-menu-hover.jpg), `desktop-shell-top-bar.jpg`, `desktop-shell-navigation-choice.jpg`

![Desktop: shell menu hover](images/desktop-shell-menu-hover.jpg)

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-11a | Different | Profile trigger at top, inset 18 plus system status inset. Click opens profile stack (156 wide); Nav shifts down to leave room. Rows are normally 56 high, compact to 44 and scroll when short; stack can take half remaining height in a short window. | `AppShellComponents.kt` (`DesktopHoverSidebar`, `DesktopSidebarProfileTrigger`); `features/profiles/ProfileSwitcherTab.kt` |
| SHELL-11b | Different | “Home” is fixed first, not removable via the saved TV hidden-page setting. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11e | Missing | Discover is embedded in Search at blank query and not a separate nav item. | `features/search/SearchScreen.kt (SearchScreen); DesktopMenu.kt (pages)` |
| SHELL-11f | Different | “Search” is always allowed in Desktop navigation; TV hidden flag is ignored. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11g | Different | “Library” is always allowed in Desktop navigation; TV hidden flag is ignored. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11h | Same | “Calendar” requires it not be hidden and a follow, calendar episode, or Calendar-in-menu setting. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11i | Same | “Live TV” appears when the Live TV sidebar flag is on. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11j | Same | “Sports” appears when the Sports sidebar flag is on. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11k | Different | “On Demand” requires enable and sidebar flags, plus imported content OR an enabled playlist configured to import video on demand. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11l | Same | “Recordings” requires enabled Live TV sidebar, its menu flag, no hidden flag, and a recording, schedule or series rule. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11m | Different | “Downloads” requires no hidden flag and a record in title or media downloads. The media layer can make the item visible without a title download. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11n | Same | “NuTube” requires video support in the build and the video enable flag. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11o | Different | “Music” requires media support in the build as well as the music enable flag. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11p | Same | “Settings” is always visible and last, outside normalized user order. | `DesktopMenu.kt (pages); PhoneMenu.kt (rememberVisibleMenuPages)` |
| SHELL-11c | Different | Selected navigation item is distinct from hovered/focused; no TV divider/recording-dot guarantee. Captured sidebar uses icon-only cells at rest; no personal page data used. | `AppShellComponents.kt` (`DesktopSidebarItem`), `DesktopMenu.kt` |
| SHELL-11d | Different | Sidebar is 68 at rest, 192 when hovered/open. At widths below 768 the Desktop falls back to Top Bar; explicitly selecting Top Bar also uses it at wider widths. Top bar side inset 16; default pad 10 top/8 bottom; icons 26 below 800, 28 normally, 30 above 1600; track h = icon + 20. Label expansion starts at 64 and measures longest label, capped by available width; top chrome reserves status inset + 48 + 64. Click route; keyboard/controller focus can keep nav active. Player/destination routes don't retain root navigation. | `AppShellComponents.kt`, `MainTabsDestination.kt` (`DesktopHoverSidebarHost`, `MainTabsDestination`), `core/ui/DesktopNavigationBar.kt` (`DesktopNavigationBar`, `desktopNavigationLabelFraction`), `features/settings/DesktopNavigationLayout.kt` (`Default`: Sidebar) |

### SHELL-12 Theme and shell notices

**Screenshot.** `desktop-shell-notices.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-12a | Different | Common text: `#F5F7F8` primary, `#B8BEC5` secondary, `#969CA3` muted, `#111111` inverse. Border default `#252A2A`; strong `#3A4040`. Success `#66BB6A`, warning `#FFC857`, info `#42A5F5`. Surface/card/accent/focus come from the palette. Type/line height sp: label XS 11/14, S 12/15; body S 13/18, M 14/20, app 15/22, L 16/22; title S 18/22, M 22/26, L 28/32; headline 26/30; display S 32/36, page 38/42, M 48/52. | `core/ui/Tokens.kt` (`defaultNuvioThemeTokens`, `Type`, `LineHeight`), `core/ui/AppTheme.kt` |
| SHELL-12b | Different | AMOLED forces background black; surface and card are still read from palette. Native window chrome separately uses base `#0D0D0D` and text `#F5F7F8`. | `core/ui/Tokens.kt`; `desktopMain:features/player/desktop/DesktopWindowChrome.kt` |
| SHELL-12c | Different | App feedback uses Compose overlays/banners and desktop system tray notifications; no Android toast back-to-exit requirement. | `MainAppContent.kt`; `desktopMain:features/menubar/DesktopMenuBarMode.kt` (`explainOnce`); `desktopMain:Main.kt` |
| SHELL-12d | Different | Native shortcuts and operating-system window commands are detailed below. | `desktopMain:DesktopAppNavigationShortcuts.kt`; `desktopMain:Main.kt` |

### SHELL-13 Update banner and dialogs

**Screenshot.** `desktop-shell-update.jpg`, `desktop-shell-release-notes.jpg`

| ID | Same, different or missing | How Desktop does it (layout, mouse, right-click, hover, keyboard, narrow window) | Code |
|---|---|---|---|
| SHELL-13a | Different | Banner minimum 68 high, 8 vertical and standard screen horizontal padding, 8 gap, 24 icon; app update state supplies title and status. | `features/updater/AppUpdaterBanner.kt` (`AppUpdaterHost`, `AppUpdateBanner`), `MainAppContent.kt` |
| SHELL-13c | Same | Release notes opens via 40-dp icon control; scrollable body max 420. | `features/updater/AppUpdaterBanner.kt` (`ReleaseNotesDialog`) |
| SHELL-13b | Different | “Update” (rather than “Download”) starts the update transfer. Primary button minimum 40 dp high and 12 × 8 dp padding. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |
| SHELL-13f | Different | The primary action is hidden while downloading; transfer feedback is in the status area. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |
| SHELL-13g | Same | “Retry” for an update error with no downloaded file and update still available. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |
| SHELL-13h | Same | “Install” invokes native update installation after the file is downloaded. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |
| SHELL-13i | Different | 40 dp close icon, hidden while transferring. No automatically-installed pause-ring control. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |
| SHELL-13j | Different | Scrollable Release notes surface max 420 dp with its own close icon. | `features/updater/AppUpdaterBanner.kt` (`ReleaseNotesDialog`) |
| SHELL-13d | Missing | No Android installer-without-optimization branch in native Desktop update. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |
| SHELL-13k | Missing | No Android optimization confirmation. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |
| SHELL-13e | Missing | Desktop is not an APK installer; the shared Android permissions dialog is not Desktop updater behavior. | `features/updater/AppUpdaterBanner.kt` (`AppUpdaterHost`, `UnknownSourcesDialog`) |
| SHELL-13l | Missing | No app-install permission prompt in native Desktop update. | `features/updater/AppUpdaterBanner.kt` (`AppUpdateBanner`) |

## Desktop only

### D-SHELL-01 Saved account switcher

**What it's for.** Changes the active login without confusing account and profile.
**Opens from.** Auth, profile picker, or desktop sidebar profile stack. Outside click/dismiss closes popover; a successful switch relaunches the app.
**Screenshot.** `desktop-shell-account-switcher.jpg`
**Layout.** Sidebar rows height 40, horizontal pad 8, row gap 4, 26 avatar, 10 avatar/text gap and selected avatar border 1.5. Popover uses compact card with 4 elevation.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SHELL-01a | Account trigger | Account label/avatar | Opens account list | Auth/profile gate position |
| D-SHELL-01b | Saved account | Label and current mark | Switches account, then relaunches | Saved account exists |
| D-SHELL-01c | Add account | Add-account action | Starts a fresh account slot and relaunches | Account switcher |
| D-SHELL-01d | Error | Inline switch error | Leaves app in existing account | Switch operation fails |

**States.** Current, another saved account, add and switch failure are distinct. Never use a real identity in screenshot slots.
**Remote / keyboard.** Click or keyboard activation opens/selects; Escape/dismiss leaves current account. Mouse row tooltip may show the longer label.
**Rules.** Switch at login scope; no profile write on selecting a different account. Relaunch request is observed by the existing native app process.
**Settings that change it.** Saved local account slots.
**Code.** `desktopMain:features/auth/PlatformAccountSwitcher.desktop.kt` (`DesktopAccountSwitcher`, `PlatformProfilePickerAccountSwitcher`, `PlatformSidebarAccountSwitcher`, `SidebarAccountRow`, `switchAndRelaunch`, `addAndRelaunch`), `desktopMain:core/storage/DesktopAccounts.kt`, `desktopMain:Main.kt`.

### D-SHELL-03 Native window, shortcuts, tray and quit confirmation

**What it's for.** Keeps normal desktop geometry and allows the UI to close without necessarily stopping background work.
**Opens from.** Main window, native window menu/buttons, tray or next application launch. Back at browse root is in-app navigation, not the window close command.
**Screenshot.** `desktop-shell-window.jpg`, `desktop-shell-quit-recording.jpg`
**Layout.** Initial window size 1280 × 820, platform default position, saved geometry when usable. macOS starts floating by default; non-macOS maximizes in absence of saved usable geometry/maximize choice. Native quit confirmation is always on top.

| ID | Part | What it shows | What it does | Shown when |
|---|---|---|---|---|
| D-SHELL-03a | Search shortcut | Cmd+F (macOS), Ctrl+F (others) | Opens Search/focuses query | Root app accepts navigation and main window focused |
| D-SHELL-03b | Settings shortcut | Cmd+, (macOS), Ctrl+, (others) | Opens Settings | Same gate; macOS preferences handler also dispatches |
| D-SHELL-03c | Fullscreen | F11 or macOS-style Ctrl+Cmd+F | Toggles native/app full-screen state | App window |
| D-SHELL-03d | Close window | Native Close, Cmd+W or Alt+F4 | Hides to tray when policy and tray allow, otherwise requests quit | Window open |
| D-SHELL-03e | Restore window | Tray Open, notification, forwarded launch | Recreates/restores window, brings it forward | Hidden/minimized or second launch |
| D-SHELL-03f | Quit | Native Quit or tray Quit | Stops app, with active-recording confirmation | Quit request |
| D-SHELL-03g | Keep recording | “Keep recording” | Cancels quit | Active recording confirmation, default |

**States.** “A recording is in progress. Quitting stops it and saves what's been recorded so far.” Plural substitutes count and “recordings … stops them”. No tray or tray-add failure falls back to quit. OS shutdown bypasses/answers the confirmation.
**Remote / keyboard.** Native shortcuts above; app navigation shortcuts accept exact modifier set and focused main window, so Ctrl+Cmd+F is not Cmd+F search.
**Rules.** Store non-minimized floating position/size only (`window_x`, `window_y`, `window_width`, `window_height`), `was_fullscreen`, and non-Mac `was_maximized`. Ignore stored dimensions below usable 200. Windows implements fullscreen outside Compose placement. Tray mode keeps background jobs alive; restore does not itself re-enqueue work.
**Settings that change it.** Resident/menu-bar mode and persisted window state.
**Code.** `desktopMain:Main.kt` (`main`), `DesktopAppNavigationShortcuts.kt` (`desktopNavigationShortcut`, `installDesktopAppNavigationShortcuts`), `features/player/desktop/DesktopAppFullscreen.kt` (`installDesktopAppFullscreenShortcuts`, `DesktopAppFullscreenController`), `DesktopWindowModeStorage.kt`, `features/menubar/DesktopMenuBarMode.kt` (`onCloseRequested`, `openWindow`, `requestQuit`, `confirmQuit`).

## Route and overlay check

`AppGate` (`Auth`, `ProfileSelection`, `ProfileEdit`, `Loading`) → SHELL-01/02/05/06; `TabsRoute`, `AccountSettingsRoute`, desktop navigation layout sheet → SHELL-09/11; `PinEntryDialog`, compact sidebar PIN and `PinSetupDialog` → SHELL-08; account confirmation → SHELL-09; account popover → D-SHELL-01; custom/official server flows → SHELL-02; launcher/quit → D-SHELL-03; updater notes/permission common code → SHELL-13. Player-specific keys and settings leaf controls are in their owning files.

## Still to check

- SHELL-03 — No first-run hub; exact regular Settings service-step parity is not covered here.
- SHELL-06–08, SHELL-11–12 — Full persistence/migration audit for profile and shell appearance defaults not completed.
- D-SHELL-03 — Check on screen: native focus restoration after tray restore and close/quit on each supported OS.
