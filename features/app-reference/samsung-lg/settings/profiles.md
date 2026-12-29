# Profiles — Samsung and LG

Source `7314b70d` (1.12.0). Profile management matches closely. Profile copy has no Live TV toggle, matching or settings chooser, and the PIN screen uses an on-screen number pad.

## Manage Profiles

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PROFILE-01 | Different | "Manage Profiles" row with no subtitle. | `js/ui/screens/settings/settingsScreenMethods-04-render-collapsible-row.js` (`renderProfilesSection`) |
| SET-PROFILE-02 | Same | Card with name and "PRIMARY"; select opens Profile Options. | `js/core/profile/profileSelectionScreenMethods-01-mount.js` |
| SET-PROFILE-03 | Same | "Add Profile" below six. | `js/core/profile/profileSelectionScreenMethods-01-mount.js` |
| SET-PROFILE-04, SET-PROFILE-05 | Same | "Edit" and "Copy Settings" in Profile Options. | `js/core/profile/profileSelectionScreenMethods-05-sync-editor-preview.js` (`openOptionsDialog`) |
| SET-PROFILE-06 | Missing | No profile matching, so no "Stop Matching". |  |
| SET-PROFILE-07, SET-PROFILE-08, SET-PROFILE-09 | Same | "Set PIN", "Change PIN", "Remove PIN" by lock state. | `js/core/profile/profileSelectionScreenMethods-05-sync-editor-preview.js` |
| SET-PROFILE-10 | Same | "Delete" for non-primary profiles; verifies the PIN first when locked. | `js/core/profile/profileSelectionScreenMethods-05-sync-editor-preview.js` |
| SET-PROFILE-11 | Same | "Delete Profile?" with the same body and one "Delete Profile" button. | `js/core/profile/profileSelectionScreen.js` |

## Create Profile and Edit Profile

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PROFILE-12 | Same | Name up to 20 characters. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SET-PROFILE-13 | Different | "Copy settings from" button with "Start fresh" or the source name. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SET-PROFILE-14 | Different | Avatar picker with the same categories; no web-panel note about custom avatar URLs. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SET-PROFILE-15, SET-PROFILE-16 | Different | The tabs appear in Create as well as Edit, only with the background perk. | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SET-PROFILE-17 | Different | Normal, Custom or catalog backgrounds, with the note "Supporter backgrounds are available with an active membership." | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SET-PROFILE-18 | Same | "Cancel". | `js/core/profile/profileSelectionScreenMethods-02-render-editor-overlay.js` |
| SET-PROFILE-19 | Different | "Create". No "Creating…" state; the editor closes at once and no create-failure message was found. | `js/core/profile/profileSelectionScreenMethods-06-submit-completed-pin.js` (`submitEditor`) |
| SET-PROFILE-20 | Different | "Save". No "Saving…" state or cloud-sync failure message. | `js/core/profile/profileSelectionScreenMethods-06-submit-completed-pin.js` (`submitEditor`) |

## Copy Settings / Profile Settings

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PROFILE-21 | Same | "Start Fresh". | `js/core/profile/profileSelectionScreen.js` (`renderCopySettingsDialog`) |
| SET-PROFILE-22 | Different | Source names without "(Primary)" and no "Copy from" caption. | `js/core/profile/profileSelectionScreen.js` (`renderCopySettingsDialog`) |
| SET-PROFILE-23 | Same | "API Keys: Do Not Copy" (default) or "API Keys: Copy Missing Keys". | `js/core/profile/profileSelectionScreen.js` (`renderCopySettingsDialog`) |
| SET-PROFILE-24, SET-PROFILE-25, SET-PROFILE-26 | Missing | No "Live TV: Copy", "Keep Matched" or "Choose settings…". |  |
| SET-PROFILE-27, SET-PROFILE-28 | Same | "Cancel" and "Apply". | `js/core/profile/profileSelectionScreen.js` (`renderCopySettingsDialog`) |
| SET-PROFILE-29 | Different | The action on an existing profile is labelled "Apply". Success says "Settings copied from X to Y."; no exclusion notes are shown. | `js/core/profile/profileSelectionScreen.js` (`openProfileCopySourceDialog`), `js/core/profile/profileSettingsCopyService.js` |

## PIN overlays

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-PROFILE-30 | Different | Same headings and four digits, entered on an on-screen number pad or with number keys. The recovery line reads "Forgot PIN? Reset it from your Nuvio account page." PIN texts are not translated. | `js/core/profile/profileSelectionScreen.js` (`PROFILE_PIN_TEXT`), `js/core/profile/profileSelectionScreenMethods-06-submit-completed-pin.js` |
