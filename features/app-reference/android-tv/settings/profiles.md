# Profiles — Android TV

Open Settings → Profiles → Manage Profiles on the primary profile to edit, protect, copy or create profiles. Back closes the active dialog or editor first; Back from Manage Profiles returns to Settings. Profile management is distinct from the sharing Profiles heading under Live TV & extras.

## Manage Profiles

**Screenshot.** `tv-settings-profiles.jpg`, `tv-settings-profiles-options.jpg`, `tv-settings-profiles-editor.jpg`, `tv-settings-profiles-pin.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PROFILE-01 | Manage Profiles | Manage user profiles for this account | Open | — | Primary profile | Opens the dedicated Manage Profiles screen. | — |
| SET-PROFILE-02 | Profile name | PRIMARY on the primary card | Select | — | Profile exists | Opens Profile Options in management mode. | — |
| SET-PROFILE-03 | Add Profile | — | Open | — | Adding a profile is allowed and fewer than six exist | Opens Create Profile. | — |
| SET-PROFILE-04 | Edit | — | Open | — | Profile Options | Opens Edit Profile. | — |
| SET-PROFILE-05 | Copy Settings | — | Open | — | More than one profile exists | Opens Copy Settings to [profile]. | — |
| SET-PROFILE-06 | Stop Matching | Matched with [profile names] | Stop | Live TV profile match group | Profile is matched with another | Stops future propagation for this profile without changing its current settings. | Live TV setup sync |
| SET-PROFILE-07 | Set PIN | — | Open | PIN state; local mirror `pin_enabled_map` | Profile is not PIN locked | Starts creating a four-digit PIN. | Account |
| SET-PROFILE-08 | Change PIN | — | Open | PIN state; local mirror `pin_enabled_map` | Profile is PIN locked | Checks the current PIN before allowing a replacement. | Account |
| SET-PROFILE-09 | Remove PIN | — | Open | PIN state; local mirror `pin_enabled_map` | Profile is PIN locked | Checks the current PIN before removing protection. | Account |
| SET-PROFILE-10 | Delete | — | Open | — | Profile is not primary | Checks the current PIN if locked, then opens the delete confirmation. | — |
| SET-PROFILE-11 | Delete Profile | — | Confirm | `profile_settings/profiles_json` and profile data | Delete Profile? dialog | Permanently deletes the profile and its data. | Account |

The page says “Select a profile to edit, switch, or create a new one” and “Select a profile to manage”; if no cards can render it says “No profiles found”. Initial focus is the active profile, else the first card. Arrows move across the profile cards to Add Profile after the final card. The Profile Options dialog is 360 dp wide and gives Edit initial focus; use Up/Down for its buttons, OK to activate and Back to dismiss. Stop Matching reports “[profile] is no longer matched. It keeps its current settings.” The 420 dp “Delete Profile?” dialog says “This will permanently delete this profile and all its data including library, watch history, and addon settings. This cannot be undone.” Its only button is Delete Profile; the dialog requests focus on it after two frames. Back dismisses without deleting.

**Code.** `ProfileSettingsContent.kt` (`ProfileSettingsContent`); `ui/screens/profile/ProfileSelectionScreen.kt` (`ProfileSelectionScreen`, `ProfileGrid`, `ProfileCard`); `ProfileSelectionViewModel.kt`; `core/profile/ProfileManager.kt`; `data/local/ProfileDataStore.kt`, `ProfileLockStateDataStore.kt`.

## Create Profile and Edit Profile

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PROFILE-12 | Profile name | — | Text, up to 20 characters; **blank when creating**, existing name when editing | `profile_settings/profiles_json`, name | Both editors | Sets the label under the profile avatar. | Account |
| SET-PROFILE-13 | Settings: Start fresh | — | **Settings: Start fresh**; Settings: [source profile] | Copy on create, not a standalone preference | Create Profile | Opens Profile Settings to choose whether to copy existing TV settings. | — |
| SET-PROFILE-14 | Choose Avatar | Custom avatar URLs can be configured from the Nuvio web panel. | Select an avatar; existing avatar when editing | `profile_settings/profiles_json`, avatar | Avatar area | Changes the picture displayed on the profile card. | Account |
| SET-PROFILE-15 | Avatar | — | **Avatar** tab | — | Edit Profile | Shows the avatar picker. | — |
| SET-PROFILE-16 | Background | — | Background tab | — | Edit Profile | Shows profile background choices. | — |
| SET-PROFILE-17 | Choose Profile Background | Custom background URLs can be configured from the Nuvio web panel. | **Normal**; Custom | `profile_settings/profiles_json`, background | Background tab | Chooses the profile background. | Account |
| SET-PROFILE-18 | Cancel | — | Dismiss | — | Both editors | Discards pending edits. | — |
| SET-PROFILE-19 | Create | — | Save | `profile_settings/profiles_json` | Create Profile, nonblank name, not creating | Adds a profile; button says “Creating…” during save. | Account |
| SET-PROFILE-20 | Save | — | Save | `profile_settings/profiles_json` | Edit Profile, nonblank name, not saving | Updates the profile; button says “Saving…” during save. | Account |

The split editor is at most 980 dp wide, with a 280 dp preview and 28 dp gap; the preview avatar is 112 dp. Focusing an avatar shows its name in place of “Focus an avatar to view its name”. The category labels are All, Supporter, Anime, Animation, Movie, TV and Gaming. Create failure says “Could not create profile. Try again.” Edit can report “Profile saved on this device, but cloud sync failed. Check your connection and try saving again.” or “Could not save the profile. Please try again.”

**Code.** `ui/screens/profile/ProfileSelectionScreen.kt` (`CreateProfileOverlay`, `EditProfileOverlay`, `ProfileNameField`), `ProfileSelectionViewModel.kt`; `core/profile/ProfileManager.kt`; `data/local/ProfileDataStore.kt`.

## Copy Settings / Profile Settings

**Screenshot.** `tv-settings-profiles-copy.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PROFILE-21 | Start Fresh | — | **Start Fresh** | Draft only | Profile Settings during creation | Creates without copying TV settings. | — |
| SET-PROFILE-22 | Copy from | — | Source profiles, with “(Primary)” after the primary name; never the target | Draft only | Copy Settings to [profile], or source list on creation without the Copy from caption | Chooses whose supported settings to read. | — |
| SET-PROFILE-23 | API Keys: Do Not Copy | — | **API Keys: Do Not Copy**; API Keys: Copy Missing Keys | Destination provider preferences | A copy source is selected | Copies only missing provider keys when enabled; existing keys are kept. | Account |
| SET-PROFILE-24 | Live TV: Copy | Live TV copies favorites, custom groups, group and channel order, hidden groups and channels, On Demand and Sports choices, Calendar shows and side-menu pages. Playlists, guides and Live TV settings are already shared by every profile. | **Live TV: Copy**; Live TV: Do Not Copy | Destination Live TV profile settings | Existing profile copy dialog | Includes or skips the profile-owned Live TV items listed in the note. | Live TV setup sync |
| SET-PROFILE-25 | Keep Matched: Off | From now on, a change on one matched profile changes them all. Name, picture, PIN, watch history, Continue Watching, library and reminders stay each profile’s own. | **Keep Matched: Off**; Keep Matched: On | Profile match group | A copy source is selected | Keeps future supported changes matched instead of copying just once. | Live TV setup sync |
| SET-PROFILE-26 | Choose settings… | Copy only some settings, in Settings › Live TV & extras › Profiles, sync & backup. | Open | — | Copy dialog opened in management mode from the primary profile with a Back route | Returns to Settings and opens per-setting copy for the selected target. | — |
| SET-PROFILE-27 | Cancel | — | Dismiss | — | Both copy dialogs outside an in-flight copy | Discards the pending choice or copy. | — |
| SET-PROFILE-28 | Apply | — | Apply | Creation draft | Profile Settings dialog | Returns the selected source and copy flags to Create Profile. | — |
| SET-PROFILE-29 | Copy Settings | — | Copy | Destination profile preferences | Existing profile copy dialog with a source | Replaces supported settings once and says “Copying…” while working. | Account / Live TV setup sync |

“Profile Settings”: “Start fresh or copy TV settings from another profile once.” “Copy Settings to [profile]”: “Choose a source profile. Its supported TV settings will replace this profile’s settings once.” Creation shows “OAuth, addons, plugins, home layout, PIN, history, library, downloads, and device-specific settings stay unchanged.” Existing profile copy prepends “Existing API keys are kept.” Success is “Settings copied from [source] to [target].”; failure is “Could not copy settings. Check your connection and try again.” After creation the matching messages are “Profile created with settings from [source].” and “Profile created, but settings could not be copied. You can retry from Profile Options.”

**Code.** `ui/screens/profile/ProfileSettingsCopyDialogs.kt` (`ProfileSettingsSourceDialog`, `CopyProfileSettingsDialog`); `ProfileSelectionScreen.kt` (copy callbacks); `ProfileSelectionViewModel.kt` (profile copy and create).

## PIN overlays

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PROFILE-30 | Enter 4-digit PIN | See state text below | **Empty**; exactly four digits | PIN server state; `pin_enabled_map` locally | Set, confirm, unlock or security check | Submits the entry as soon as the fourth digit is entered. | Account |

| State | Heading | Support text |
|---|---|---|
| Unlock | Enter your PIN to access [profile]. | Use your remote or keyboard to enter 4 digits. |
| Set | Create a 4-digit PIN for [profile]. | This PIN will be required before opening this profile. |
| Confirm | Confirm your new PIN. | Re-enter the same 4 digits to finish setup. |
| Change check | Enter current PIN to change PIN for [profile]. | Enter the current 4-digit PIN before setting a new one. |
| Remove check | Enter current PIN to remove lock for [profile]. | Enter the current 4-digit PIN to remove this lock. |
| Delete check | Enter current PIN to delete [profile]. | Enter the current 4-digit PIN before deleting this profile. |

Use number keys or a keyboard; Back cancels (“Press back to cancel”). During single-entry verification the support text is “Verifying…”; during save “Saving…”. A mismatched confirmation resets setup: “PINs did not match. Enter a new PIN again.” Verification can report “Invalid PIN. Try again.”, “Current PIN is incorrect.”, “Profile is locked. Try again in [seconds]s.”, or “Could not verify PIN. Try again.” Setup can report “Could not save PIN. Try again.” Reminders in the overlay include “Forgot PIN? Reset it from your Nuvio account on nuvio website.” The normal digit boxes are 118 dp square with 14 dp gaps; keyboard-visible compact boxes are 90 dp with 10 dp gaps.

**Code.** `ui/screens/profile/ProfileSelectionScreen.kt` (`ProfilePinOverlay`, `ProfilePinBoxes`, `ProfileUnlockDialog`); `ProfileSelectionViewModel.kt`; `data/local/ProfileLockStateDataStore.kt`.

## Still to check

- SET-PROFILE-14–17 — Split the avatar filters and background options into rows and verify focus transfer between filter, grid, and form.
- SET-PROFILE-21–29 — Verify initial and restored focus when leaving the copy dialogs, especially through Choose settings….
- SET-PROFILE-30 — Check individual keypad actions and any variable PIN error or retry messages not listed above.
