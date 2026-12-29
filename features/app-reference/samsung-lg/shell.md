# Shell — Samsung and LG

Source `7314b70d` (1.12.0). The biggest differences: there is no first-time services setup and no sync-code or device linking, Back opens the side menu from Settings too, and profile copy has no Live TV choice and no matching. Paths are from the app repository root.

### SHELL-01 Launch and splash

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-01a | Different | A boot splash (wordmark, tagline "Live TV · On Demand · Streaming", launch animation) covers the app until the first screen is ready. Startup Splash is on by default and can be turned off. | `boot-guard.js` (`ready`), `js/app.js` (`bootstrapApp`) |
| SHELL-01b | Different | Order is sign-in, profile picker, experience choice, add-on prompt, Home. No first-time services step and no "Open the App On" start page. webOS can return to the last page on relaunch within 20 minutes. | `js/app.js` (`routeAfterAuthentication`, `shouldShowProfileSelection`), `js/core/profile/experienceModeRouting.js` (`resolveExperienceRoute`) |

### SHELL-02 QR and email sign-in

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-02a | Same | QR code with the same instruction line, shown when signed out. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02f | Different | "Or go to {address} and enter" followed by a "Code: {code}" line. The code is shown as the server sends it. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02g | Same | "Expires in MM:SS", updated every second. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02b | Same | Email field on a custom server that supports email sign-in; Enter moves to the password. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02h | Same | Masked password field; Enter submits. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02i | Different | "Sign In" is enabled even when a field is blank and then shows "Enter your email and password." | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02e | Same | Same sentence and a "Terms" button that opens the published terms. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02c | Different | "Refresh QR" is disabled while starting but never changes to "Please wait…". | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02j | Same | "Sign Out" when signed in, with the same confirmation. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02d | Same | "Continue without account" during first setup. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02k | Same | "Continue" when signed in during first setup; sign-in also moves on by itself. | `js/ui/screens/account/authQrSignInScreen.js`, `js/app.js` |
| SHELL-02l | Same | "Back" outside first setup. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02m, SHELL-02n, SHELL-02o, SHELL-02p | Different | The four counts are this TV's local numbers ("..." while loading) and they also show during first setup, where Android shows "Finishing sign in…". | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02q | Missing | There is no separate legacy sign-in screen; that route opens the QR screen itself. |  |

Sign-in wording also differs: the signed-out left text is "Use your phone to sign in with email/password. TV stays QR-only for faster login.", the connected pane shows the user ID as well as the email, the status while preparing reads "Generating QR…", and there are no skeleton lines while waiting for the code.

#### SHELL-02 Server options, discovery and trust

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-02r | Different | The "⋮" Server options button is always shown (there is no build switch). On a custom server with both methods it also offers "Sign in with QR" / "Sign in with email". | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02s, SHELL-02t, SHELL-02u | Same | Same three menu entries. | `js/ui/screens/account/authQrSignInScreen.js` |
| SHELL-02v | Same | Same example address; prefilled with the current custom server. | `js/ui/screens/account/serverConnectionScreen.js` |
| SHELL-02w | Different | "Cancel" lands on an in-between server page ("Connect to custom server" with its own cards and Back), not back on sign-in. | `js/ui/screens/account/serverConnectionScreen.js` |
| SHELL-02x | Same | "Check server" / "Checking…", with the same checks and error texts. | `js/ui/screens/account/serverConnectionScreen.js`, `js/core/server/serverDiscovery.js` |
| SHELL-02y | Same | "Discovered backend" and the address. | `js/ui/screens/account/serverConnectionScreen.js` |
| SHELL-02z | Different | No "Client configuration" label; shows "Publishable key discovered automatically" with a summary of the supported sign-in methods. | `js/ui/screens/account/serverConnectionScreen.js` |
| SHELL-02aa | Same | "Cancel", focused first. It returns to the in-between server page. | `js/ui/screens/account/serverConnectionScreen.js` |
| SHELL-02ab | Same | "I trust this server" / "Switching…", then the app reloads. | `js/ui/screens/account/serverConnectionScreen.js` |
| SHELL-02ac | Same | "Cancel". | `js/ui/screens/account/serverConnectionScreen.js` |
| SHELL-02ad | Same | "Use official server" / "Switching…", with the same title and body. | `js/ui/screens/account/serverConnectionScreen.js` |

### SHELL-03 First-time services

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-03a, SHELL-03b, SHELL-03f, SHELL-03g, SHELL-03h, SHELL-03i, SHELL-03j, SHELL-03k, SHELL-03l, SHELL-03c, SHELL-03d, SHELL-03m, SHELL-03e, SHELL-03n | Missing | There is no "What do you want to set up?" hub. Playlists are added from Live TV; add-ons, debrid, media servers and tracking from Settings or the Add-ons page. |  |

#### SHELL-03 service steps

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-03o, SHELL-03p, SHELL-03q, SHELL-03r, SHELL-03s, SHELL-03t | Missing | No setup "Add your channels" step. Playlists can be added later in Live TV > Tools > Live TV settings > Playlists. |  |
| SHELL-03u, SHELL-03v, SHELL-03w, SHELL-03x, SHELL-03y, SHELL-03z, SHELL-03aa, SHELL-03ab | Missing | No setup "Add your add-ons" step. The Add-ons page only offers a phone QR code; there is no on-TV link field, install button or Reject/Confirm step. |  |
| SHELL-03ac, SHELL-03ad, SHELL-03ae, SHELL-03af, SHELL-03ag, SHELL-03ah, SHELL-03ai, SHELL-03aj, SHELL-03ak, SHELL-03al, SHELL-03bh, SHELL-03bi, SHELL-03bj, SHELL-03bk, SHELL-03bl, SHELL-03ce, SHELL-03bm, SHELL-03bn, SHELL-03bo, SHELL-03bp, SHELL-03bq, SHELL-03br, SHELL-03am, SHELL-03bs, SHELL-03bt, SHELL-03bu, SHELL-03bv, SHELL-03bw, SHELL-03bx, SHELL-03by, SHELL-03bz, SHELL-03cf, SHELL-03ca, SHELL-03cb, SHELL-03cc, SHELL-03cd | Missing | No debrid or media server setup step. Both are reached from Settings > Integrations where supported. |  |
| SHELL-03an, SHELL-03ao, SHELL-03ap | Missing | No tracking setup step. Trakt, Simkl and MDBList are connected in Settings > Tracking. |  |
| SHELL-03aq, SHELL-03ar, SHELL-03as, SHELL-03at | Missing | No setup switches for NuTube or Music. They are turned on in Settings > Layout on LG only. |  |
| SHELL-03au, SHELL-03av, SHELL-03aw, SHELL-03ax, SHELL-03ay, SHELL-03az, SHELL-03ba, SHELL-03bb, SHELL-03bc, SHELL-03bd, SHELL-03be, SHELL-03bf, SHELL-03bg | Missing | No Usenet setup step or first-use notice. |  |

### SHELL-04 Experience, add-ons prompt and Home layout

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-04a, SHELL-04d | Same | Same two cards, titles and subtitles. | `js/ui/screens/onboarding/experienceModeSelectionScreen.js` (`ExperienceModeSelectionScreen`) |
| SHELL-04b, SHELL-04e, SHELL-04f | Different | Cards read "Modern View", "Grid View" and "Classic View" with no description and no selected marker. Choosing one saves at once. | `js/ui/screens/onboarding/experienceModeSelectionScreen.js` |
| SHELL-04g | Missing | There is no "Continue" button on the layout step. |  |
| SHELL-04h, SHELL-04i | Missing | The add-on prompt has no link field and no "Install" button. |  |
| SHELL-04j | Different | The "Manage from phone" card leaves the prompt and opens the Add-ons page, where a second press shows the QR code. No "Show QR" button. | `js/ui/screens/onboarding/essentialAddonSetupScreen.js` (`finish`), `js/ui/screens/plugin/pluginScreen.js` |
| SHELL-04k | Same | "Close" closes the QR overlay. | `js/ui/screens/plugin/pluginScreen.js` |
| SHELL-04l, SHELL-04m | Missing | Phone changes are not staged on the TV, so there is no Reject or Confirm. |  |
| SHELL-04c | Different | "Continue for now" skips the prompt. Its card text repeats the page subtitle. | `js/ui/screens/onboarding/essentialAddonSetupScreen.js` (`mount`) |

### SHELL-05 Profile picker and management

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-05a | Same | Same heading and subheading; a locked profile asks for the PIN. | `js/core/profile/profileSelectionScreenMethods-01-mount.js`, `js/core/profile/profileSelectionScreenMethods-07-activate-focused-node.js` (`activateFocusedNode`) |
| SHELL-05b | Same | Same management heading and subheading. | `js/core/profile/profileSelectionScreenMethods-01-mount.js` |
| SHELL-05c | Different | Avatar, name and "PRIMARY" with a star. No lock mark on a protected profile. | `js/core/profile/profileSelectionScreenMethods-01-mount.js` |
| SHELL-05d | Same | "Add Profile" shown below six profiles. | `js/core/profile/profileSelectionScreenMethods-01-mount.js` |
| SHELL-05e | Same | "Edit", first in "Profile Options". | `js/core/profile/profileSelectionScreenMethods-05-sync-editor-preview.js` (`openOptionsDialog`) |
| SHELL-05f | Same | "Copy Settings" when more than one profile exists. | `js/core/profile/profileSelectionScreenMethods-05-sync-editor-preview.js` |
| SHELL-05g | Missing | Profiles cannot be matched, so there is no "Stop Matching". |  |
| SHELL-05h, SHELL-05i, SHELL-05j | Same | "Set PIN", or "Change PIN" and "Remove PIN" for a locked profile. | `js/core/profile/profileSelectionScreenMethods-05-sync-editor-preview.js` |
| SHELL-05k | Same | "Delete" for any non-primary profile; a locked one verifies the PIN first. | `js/core/profile/profileSelectionScreenMethods-05-sync-editor-preview.js` |

No "No profiles found" state exists. Hold OK (650 ms) opens Profile Options, as on Android.

### SHELL-06 Create, edit, avatar and background

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-06a | Same | "Profile name", up to 20 characters. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SHELL-06e | Same | "Cancel" closes the editor. It sits in the left pane. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SHELL-06f | Different | "Create". No "Creating…" state: the editor closes at once, and no "Could not create profile" message was found. | `js/core/profile/profileSelectionScreenMethods-06-submit-completed-pin.js` (`submitEditor`) |
| SHELL-06g | Different | "Save". No "Saving…" state and no cloud-sync failure message. | `js/core/profile/profileSelectionScreenMethods-06-submit-completed-pin.js` (`submitEditor`) |
| SHELL-06h | Same | "Cancel" in the left pane. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SHELL-06b | Different | Avatar and Background tabs appear in Create as well as Edit, when the background perk is active. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SHELL-06i | Same | Choosing an avatar updates the preview; the focused one shows its name. No "custom avatar URLs" web-panel note. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SHELL-06c | Different | Background tab in both Create and Edit, with the note "Supporter backgrounds are available with an active membership." | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SHELL-06j | Same | Normal, Custom or a catalog background. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SHELL-06d | Different | A "Copy settings from" button showing "Start fresh" or the source name. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |

The edit heading is "Edit" with the profile name, not "Edit Profile".

### SHELL-07 Copy and delete confirmations

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-07c | Same | "Start Fresh" for a new profile. | `js/core/profile/profileSelectionScreen.js` (`renderCopySettingsDialog`) |
| SHELL-07a | Different | Source profiles listed by name only, with no "(Primary)" suffix. | `js/core/profile/profileSelectionScreen.js` (`renderCopySettingsDialog`) |
| SHELL-07d | Same | "API Keys: Do Not Copy" / "API Keys: Copy Missing Keys", off by default. | `js/core/profile/profileSelectionScreen.js` |
| SHELL-07e, SHELL-07f, SHELL-07g | Missing | No "Live TV: Copy" toggle, no "Keep Matched" and no "Choose settings…". |  |
| SHELL-07h, SHELL-07i, SHELL-07j | Same | "Cancel" and "Apply". | `js/core/profile/profileSelectionScreen.js` |
| SHELL-07k | Different | The action is labelled "Apply", not "Copy Settings". No "Copy from" heading and no exclusion notes. | `js/core/profile/profileSelectionScreen.js` (`openProfileCopySourceDialog`), `js/core/profile/profileSettingsCopyService.js` |
| SHELL-07b | Same | "Delete Profile?" with the same body and one "Delete Profile" button. | `js/core/profile/profileSelectionScreen.js` |

Success reads "Settings copied from X to Y."; there is no "Profile created with settings from…" message.

### SHELL-08 Profile PIN

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-08a, SHELL-08b, SHELL-08e, SHELL-08c, SHELL-08f, SHELL-08g, SHELL-08d | Same | Same headings and support lines, four digits, submits on the fourth. An on-screen number pad replaces the TV keyboard; number keys also work. | `js/core/profile/profileSelectionScreen.js` (`PROFILE_PIN_TEXT`), `js/core/profile/profileSelectionScreenMethods-06-submit-completed-pin.js` |
| SHELL-08h | Different | Reads "Forgot PIN? Reset it from your Nuvio account page." | `js/core/profile/profileSelectionScreen.js` (`PROFILE_PIN_TEXT`) |

The PIN texts are fixed English and are not translated. There is no "This profile already has a PIN" message.

### SHELL-09 Account, sign-out and linked devices

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-09a | Different | Only "Sign In with QR", also on a custom server with email sign-in (the next screen then shows the email form). | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` (`renderAccountSection`) |
| SHELL-09b | Same | Total and one row per profile with add-ons, plugins, library, progress and watched. | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` (`renderAccountSyncOverview`) |
| SHELL-09c | Same | "Sign Out" opens a confirmation. | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` |
| SHELL-09f, SHELL-09g | Same | "Cancel" (focused first) and "Sign Out", with the same title and body. | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` |
| SHELL-09d, SHELL-09e | Missing | No linked-devices list and no code generate or link actions. |  |

### SHELL-10 Generate and claim a sync code

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-10a, SHELL-10c, SHELL-10d, SHELL-10e, SHELL-10b, SHELL-10f, SHELL-10g, SHELL-10h | Missing | No server sync codes. `js/ui/screens/account/syncCodeScreen.js` only stores a typed code on the TV, and that code exists but nothing opens it. |  |

### SHELL-11 Side menu and top chrome

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-11a | Same | Active profile entry that opens the profile picker. | `js/ui/components/sidebarNavigationHelpers-02-get-sidebar-avatar-catalog.js` |
| SHELL-11b | Different | "Home" is always shown; it cannot be hidden. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`sidebarItems`) |
| SHELL-11e | Same | "Discover" when its location is In Sidebar. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`sidebarItems`) |
| SHELL-11f, SHELL-11g | Different | "Search" and "Library" are always shown; they cannot be hidden. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`ROOT_SIDEBAR_ITEMS`) |
| SHELL-11h | Different | "Calendar" shows unless hidden, even with no followed or saved shows. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`sidebarItems`) |
| SHELL-11i, SHELL-11j | Different | "Live TV" and "Sports" are always shown; there is no switch to hide them. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`ROOT_SIDEBAR_ITEMS`) |
| SHELL-11k, SHELL-11l, SHELL-11m | Missing | No "On Demand", "Recordings" or "Downloads" menu entry. |  |
| SHELL-11n | Different | "NuTube" on LG only, off until turned on; never on Samsung. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`NUTUBE_SIDEBAR_ITEM`) |
| SHELL-11o | Different | "Music" on LG only, off until turned on; never on Samsung. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` (`MUSIC_SIDEBAR_ITEM`) |
| SHELL-11p | Same | "Settings", last. | `js/ui/components/sidebarNavigationHelpers-01-root-sidebar-items.js` |
| SHELL-11c | Missing | No section line and no recording dot. |  |
| SHELL-11d | Check on screen | A modern pill exists when Modern Sidebar is on (off by default); its timing and hiding rules need a look on screen. | `js/ui/components/sidebarNavigationHelpers-03-render-root-sidebar.js` |

There is no saved menu order. Back from a root page opens the menu and Back again leaves the app, with "Press back again to exit" when the confirm setting is on.

### SHELL-12 Theme, input and shell notices

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-12a | Check on screen | Palette themes exist; colours and type sizes need comparing on screen. | `js/ui/theme/themeManager.js` |
| SHELL-12b | Same | AMOLED Mode and AMOLED surfaces, both off by default. | `js/ui/theme/themeManager.js`, `js/data/local/themeStore.js` |
| SHELL-12c | Check on screen | The exit notice is a toast; account sign-out and add-on install notices were not traced. | `js/ui/navigation/appExit.js` (`requestAppExit`) |
| SHELL-12d | Same | A held or repeated Back counts once. | `js/ui/navigation/focusEngine.js` (`handleBack`, `handleKey`) |

### SHELL-13 Updater banner and release/install dialogs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SHELL-13a | Different | Banner with tag and size. No "Return to Stable" case. On LG without the direct updater or Homebrew Channel, a one-time "App Update" dialog appears instead of a banner. | `js/ui/components/updateBanner.js` (`renderBannerMarkup`), `js/app.js` (`checkRelease`) |
| SHELL-13c | Same | "Release notes" info button, disabled when there are no notes. | `js/ui/components/updateBanner.js` |
| SHELL-13b | Different | "Download" on Samsung; LG shows "Install", which downloads and installs in one step. | `js/ui/components/updateBanner.js`, `js/core/update/updateController.js` (`downloadUpdate`) |
| SHELL-13f, SHELL-13g | Different | "Downloading…" and "Retry" as on Android, but the button is disabled while downloading. | `js/ui/components/updateBanner.js` (`renderBannerMarkup`) |
| SHELL-13h | Different | Samsung: "Install" reloads the app with the downloaded version. LG: no separate step. | `js/core/update/updateController.js` (`installUpdate`) |
| SHELL-13i | Same | Close button, hidden while downloading; the automatic-update notice closes itself after 20 seconds. | `js/ui/components/updateBanner.js` (`syncAutoDismiss`) |
| SHELL-13j | Same | Release notes reader. | `js/ui/components/updateBanner.js` |
| SHELL-13d, SHELL-13k, SHELL-13e, SHELL-13l | Not applicable | Android installer and unknown-sources permission dialogs; Samsung and LG have no APK installer. |  |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-SHELL-01 | Samsung and LG only | An on-screen number pad for profile PINs. | `js/core/profile/profileSelectionScreen.js` |
| L-SHELL-02 | Samsung and LG only | When an update cannot install on the TV, a note says to use Nuvio TV Installer. | `js/ui/components/appUpdatePrompt.js` (`showAppUpdatePrompt`) |

## Still to check

- SHELL-11d, SHELL-12a, SHELL-12c — needs a look on a TV.
- SHELL-06f, SHELL-06g — what the viewer sees when saving a profile fails.
