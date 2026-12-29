# Shell — Roku

Source `2d45650b` (`codex/page-layouts`). The Roku Ultra screenshots supplied as context show the side menu and its profile entry. Startup, account, profile actions and the updater are described from code only. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### SHELL-01 Launch and splash

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-01a | Different | Roku's native splash uses the manifest artwork and a 1200 ms minimum. Not verified: exact handoff timing is controlled by Roku OS. | `manifest`, `source/main.brs` (`Main`) |
| SHELL-01b | Different | QR sign-in if needed, then profile picker and Home. “Remember last profile” can skip the picker; a locked linked profile still asks for a PIN. | `components/MainScene.brs` (`init`, `Profile_Startup`), `components/Auth.brs` (`Auth_ShouldGate`, `Auth_Approved`) |

### SHELL-02 QR and email sign-in

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-02a | Different | A 324 × 324 QR inside a 360 × 360 white tile. “Scan QR, approve in browser, then return here.” | `components/views/AuthScreen.xml`, `components/Auth.brs` (`onAuthStarted`) |
| SHELL-02f | Different | “Code: ” plus the server's short code, below the QR. No separate manual address line. | `components/views/AuthScreen.brs` (`onCode`) |
| SHELL-02g | Missing | No expiry countdown on the QR screen. | `components/views/AuthScreen.brs` (`onStatus`), `components/Auth.brs` (`onAuthStarted`) |
| SHELL-02b | Different | Email, password and submit are on the phone setup page, not the TV QR screen. | `components/views/AuthScreen.brs` (`render`), `web/index-en.html` |
| SHELL-02h | Different | Email, password and submit are on the phone setup page, not the TV QR screen. | `components/views/AuthScreen.brs` (`render`), `web/index-en.html` |
| SHELL-02i | Different | Email, password and submit are on the phone setup page, not the TV QR screen. | `components/views/AuthScreen.brs` (`render`), `web/index-en.html` |
| SHELL-02e | Different | “By signing up or logging in, you agree to Nuvio's Terms.” is a label, not a button. | `components/views/AuthScreen.brs` (`render`, `onKeyEvent`) |
| SHELL-02c | Different | “Refresh QR” restarts the request; status shows “Generating QR...”. Buttons are 80 px high. | `components/views/AuthScreen.brs` (`buildButtons`), `components/Auth.brs` (`Auth_StartQr`) |
| SHELL-02j | Different | Sign out is in Account settings, not the QR panel. | `components/Settings.brs` (`Settings_Model`, `onSettingsEvent`) |
| SHELL-02d | Different | “Continue without account” skips to the profile picker and saves `authSeen`. | `components/Auth.brs` (`onAuthEvent`), `components/views/AuthScreen.brs` (`render`) |
| SHELL-02k | Missing | Approval advances automatically; no Continue button. | `components/Auth.brs` (`Auth_Approved`) |
| SHELL-02l | Same | “Back” closes the settings sign-in screen. | `components/views/AuthScreen.brs` (`render`), `components/Auth.brs` (`onAuthEvent`) |
| SHELL-02m–SHELL-02p | Missing | The QR screen closes on approval; it does not show sync counts. | `components/Auth.brs` (`Auth_Approved`), `components/views/AuthScreen.brs` (`render`) |
| SHELL-02q | Different | The Account email sign-in row opens phone setup instructions rather than a second TV sign-in screen. | `components/Settings.brs` (`Settings_Model`), `components/Menus.brs` (`menuPhone`) |
| SHELL-02r | Different | Account shows “Nuvio server”, which opens phone setup instructions. | `components/Settings.brs` (`Settings_Model`), `components/Menus.brs` (`menuPhone`) |
| SHELL-02s–SHELL-02u | Missing | No TV server picker, check dialog or trust-confirmation flow; server changes are on the phone page. | `components/views/AuthScreen.brs` (`render`), `components/Settings.brs` (`Settings_Model`), `web/index-en.html` |
| SHELL-02v | Different | The phone setup page takes a server address, not a TV dialog. | `web/index-en.html` |
| SHELL-02w–SHELL-02y | Missing | No TV server picker, check dialog or trust-confirmation flow; server changes are on the phone page. | `components/views/AuthScreen.brs` (`render`), `components/Settings.brs` (`Settings_Model`), `web/index-en.html` |
| SHELL-02z | Different | The phone page can take a client key; discovery is in the account code, not a TV review panel. | `web/index-en.html`, `components/Account.brs` (`Nuvio_Discover`) |
| SHELL-02aa–SHELL-02ad | Missing | No TV server picker, check dialog or trust-confirmation flow; server changes are on the phone page. | `components/views/AuthScreen.brs` (`render`), `components/Settings.brs` (`Settings_Model`), `web/index-en.html` |

### SHELL-03 First-time services

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-03a–SHELL-03bg | Missing | No first-time services wizard or its child controls. Sign-in opens profiles; service setup is under Settings or phone setup. | `components/Auth.brs` (`Auth_Approved`, `onAuthEvent`), `components/MainScene.brs` (`Profile_Enter`), `components/Settings.brs` (`Settings_Model`), `web/index-en.html` |

### SHELL-04 Experience, add-ons prompt and Home layout

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-04a–SHELL-04c | Missing | No first-run experience, layout or add-on prompt. Home layouts and add-ons are managed later in Settings. | `components/MainScene.brs` (`Profile_Enter`), `components/Pages.brs` (`Home_Mode`), `components/Settings.brs` (`Settings_Model`) |

### SHELL-05 Profile picker and management

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-05a | Different | Picker opens at startup unless the last profile is remembered; the side menu profile opens it again. | `components/MainScene.brs` (`Profile_Startup`, `onNavChosen`) |
| SHELL-05b | Different | “Manage Profiles” in “Profiles & Sync” lists the profiles; the phone page also manages them. | `components/Settings.brs` (`Settings_Model`), `components/Menus.brs` (`menuProfile`), `web/index-en.html` |
| SHELL-05c | Different | A circle up to 220 px wide with avatar or initial and a lock badge when set. Left/Right moves; OK selects. | `components/views/ProfilePicker.brs` (`build`, `onKeyEvent`) |
| SHELL-05d | Different | “Add” in the picker (under eight entries), or “New profile” in Settings, opens the Roku keyboard. | `components/views/ProfilePicker.brs` (`build`), `components/MainScene.brs` (`onProfileChosen`), `components/Settings.brs` (`Settings_Model`) |
| SHELL-05e | Different | “Rename” opens a keyboard; profile color is a separate Settings row. | `components/Menus.brs` (`menuProfile`, `runAction`), `components/Settings.brs` (`Settings_Model`) |
| SHELL-05f–SHELL-05j | Missing | No copy, matching or PIN-management actions. Roku can verify an existing linked PIN. | `components/Menus.brs` (`menuProfile`), `components/MainScene.brs` (`onPinEntered`) |
| SHELL-05k | Different | “Delete profile” in the profile menu deletes directly if allowed. The phone page asks first. | `components/Menus.brs` (`menuProfile`, `runAction`), `web/index-en.html` |

### SHELL-06 Create, edit, avatar and background

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-06a | Different | “Profile name” opens a native keyboard, not a profile editor. | `components/MainScene.brs` (`onProfileChosen`, `showKeyboard`), `components/Menus.brs` (`handleKeyboard`) |
| SHELL-06e | Different | Back dismisses the native keyboard without creating a profile. | `components/MainScene.brs` (`showKeyboard`, `onDialogClosed`) |
| SHELL-06f | Different | Keyboard submit creates the profile; the phone page uses “Create”. | `components/Menus.brs` (`handleKeyboard`), `web/index-en.html` |
| SHELL-06g | Different | Submit the “New name” keyboard to save a rename. | `components/Menus.brs` (`runAction`, `handleKeyboard`) |
| SHELL-06h | Different | Back dismisses the rename keyboard. | `components/MainScene.brs` (`showKeyboard`, `onDialogClosed`) |
| SHELL-06b–SHELL-06d | Missing | No avatar, background or starting-settings picker. Synced avatar art is displayed and “Profile color” cycles a color separately. | `components/MainScene.brs` (`applyTheme`), `components/views/ProfilePicker.brs` (`build`), `components/Settings.brs` (`Settings_Model`) |

### SHELL-07 Copy and delete confirmations

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-07c–SHELL-07k | Missing | No profile-copy flow. | `components/Menus.brs` (`menuProfile`), `components/Settings.brs` (`Settings_Model`) |
| SHELL-07b | Different | No TV confirmation; the phone page asks “Delete this profile and its history?” | `components/Menus.brs` (`runAction`), `web/index-en.html` |

### SHELL-08 Profile PIN

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-08a | Different | Four-digit on-screen pad; OK enters a digit and the fourth submits. Replay/Rewind deletes; verification uses the linked account. | `components/views/ProfilePin.brs` (`padPress`, `onKeyEvent`), `components/MainScene.brs` (`onPinEntered`, `onPinVerified`) |
| SHELL-08b–SHELL-08g | Missing | No set, change, remove or delete-PIN flow on Roku. | `components/Menus.brs` (`menuProfile`), `components/MainScene.brs` (`onPinEntered`) |
| SHELL-08d | Different | Back or the pad's back key cancels. | `components/views/ProfilePin.brs` (`padPress`, `onKeyEvent`) |
| SHELL-08h | Missing | The pad reports errors or lockout, not a PIN recovery action. | `components/views/ProfilePin.brs` (`paintSupport`), `components/MainScene.brs` (`onPinVerified`) |

### SHELL-09 Account, sign-out and linked devices

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-09a | Different | Account has “Sign in with QR” and separate phone help for email sign-in. | `components/Settings.brs` (`Settings_Model`), `components/Auth.brs` (`Auth_Open`) |
| SHELL-09b | Different | Account shows connection state and “Sync now” with last sync, not per-item counts. | `components/Settings.brs` (`Settings_Model`) |
| SHELL-09c | Different | “Sign out” clears local session fields immediately and leaves local data. | `components/Settings.brs` (`onSettingsEvent`) |
| SHELL-09f–SHELL-09e | Missing | No sign-out confirmation, device-link list or sync-code menu. Playlist sync uses the account, not a transfer code. | `components/Settings.brs` (`Settings_Model`), `components/SetupSyncUi.brs` (`SSync_Rows`) |

### SHELL-10 Generate and claim a sync code

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-10a–SHELL-10h | Missing | No sync-code generation or claim screen. Account QR and Watch Party codes do different jobs. | `components/Settings.brs` (`Settings_Model`), `components/Auth.brs` (`Auth_StartQr`), `components/Party.brs` (`Party_Join`) |

### SHELL-11 Side menu and top chrome

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-11a | Different | The top rail row shows a 60 × 60 avatar or initial; OK opens the profile picker. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`) |
| SHELL-11b | Same | “Home” selects Home. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`) |
| SHELL-11e | Different | “Discover” is in the rail only when its location is set to the side menu. | `components/views/NavRail.brs` (`Nav_Build`), `components/Discover.brs` (`Disc_Location`) |
| SHELL-11f | Same | “Search” selects Search. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`) |
| SHELL-11g | Same | “Library” selects Library. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`) |
| SHELL-11h | Same | “Calendar” selects Calendar when enabled. | `components/views/NavRail.brs` (`Nav_Build`), `components/CalendarUi.brs` (`Cal_ShowPage`) |
| SHELL-11i | Same | “Live TV” selects Live TV when enabled. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`) |
| SHELL-11j | Same | “Sports” selects Sports when enabled. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`) |
| SHELL-11k | Same | “On Demand” selects On Demand when enabled. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`) |
| SHELL-11l, SHELL-11m | Missing | No rail entry for Recordings, Downloads or Music. | `components/views/NavRail.brs` (`Nav_Build`) |
| SHELL-11n | Same | “NuTube” selects NuTube when enabled. | `components/views/NavRail.brs` (`Nav_Build`), `components/NuTubeUi.brs` (`NuTube_ShowPage`) |
| SHELL-11o | Missing | No rail entry for Recordings, Downloads or Music. | `components/views/NavRail.brs` (`Nav_Build`) |
| SHELL-11p | Same | “Settings” opens Settings; `*` on the rail also opens it. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`, `onKeyEvent`) |
| SHELL-11c | Different | Separating line is 244 px wide expanded, 44 px collapsed; no recording dot. | `components/views/NavRail.brs` (`Nav_Build`, `paint`) |
| SHELL-11d | Different | Modern rail has a floating 64 px indicator that widens to fit the label. It can be hidden. | `components/views/NavRail.brs` (`Nav_Pill`, `paint`), `components/Settings.brs` (`Settings_Model`) |

### SHELL-12 Theme, input and shell notices

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-12a | Different | Profile accent plus modern, blur and collapsed rail preferences; no Android theme picker on the shell. | `components/MainScene.brs` (`applyTheme`), `components/Settings.brs` (`Settings_Model`) |
| SHELL-12b | Missing | No shell-wide black mode selector. | `components/MainScene.brs` (`applyTheme`), `components/Settings.brs` (`Settings_Model`) |
| SHELL-12c | Different | Scene toast notices and message dialogs; no Android notification surface. | `components/MainScene.brs` (`Toast_Show`, `showMessage`) |
| SHELL-12d | Different | `*` opens options. Home Back goes first to the row's first card, then the rail; Back in the rail leaves the app. Most screens act on presses only. | `components/MainScene.brs` (`onKeyEvent`, `Home_RowStart`), `components/views/NavRail.brs` (`onKeyEvent`), `source/main.brs` (`Main`) |

### SHELL-13 Updater banner and release/install dialogs

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SHELL-13a | Different | Home can show a modal “Update available” or a store What's New modal, not an inline status banner. | `components/MainScene.brs` (`Update_Start`, `onUpdateTimer`), `components/views/UpdatePrompt.brs` (`onInfo`) |
| SHELL-13c | Different | “What's new” appears in the modal, with version and notes. | `components/views/UpdatePrompt.brs` (`init`, `onInfo`) |
| SHELL-13b–SHELL-13h | Missing | No in-app download, progress, retry or install. The modal can show a QR for download elsewhere. | `components/views/UpdatePrompt.brs` (`onInfo`, `onKeyEvent`) |
| SHELL-13i | Different | OK or Back dismisses the modal. | `components/views/UpdatePrompt.brs` (`onKeyEvent`), `components/MainScene.brs` (`onUpdateEvent`) |
| SHELL-13j | Different | Focus goes to the notes area when the modal opens. | `components/views/UpdatePrompt.brs` (`onFocus`), `components/views/UpdatePrompt.xml` |
| SHELL-13d–SHELL-13l | Missing | No Android installer, optimized install or permission dialogs. | `components/views/UpdatePrompt.brs` (`onKeyEvent`), `components/MainScene.brs` (`onUpdateEvent`) |
