# Profiles — Desktop

Open Settings → You → Switch Profile to leave the workspace for the profile chooser. The app navigation’s profile control is another entry point. The editor returns to the chooser; Back from an in-app chooser returns to the active profile. This is not a primary-profile-only Settings rail item as on TV.

**Screenshot.** `desktop-settings-profile-picker.jpg`, `desktop-settings-profile-editor.jpg`, `desktop-settings-profile-pin.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-PROF-01 | Switch Profile | Change to a different profile. | Choose a profile | `nuvio_profiles/profiles` for local active selection | Settings has a switch handler | Opens “Who’s watching?”; a different unlocked selection loads its profile; an already-active choice shows feedback. | This device only for active selection |
| SET-PROFILE-01 | Manage Profiles | — | Normal mode; Manage Profiles | Screen state | Profile picker | Different on Desktop. Turns profile tiles into edit actions, rather than selecting a viewing profile. | — |
| SET-PROFILE-03 | Add Profile | — | Open editor | — | Manage mode with fewer than six profiles | Different on Desktop. Opens a blank editor; creation uses the first free profile index. | Account when saved |
| SET-PROFILE-12 | Profile name | Profile name field | Text, **blank** on new profile | `nuvio_profiles/profiles` | New or existing profile; Save requires a nonblank name | Different on Desktop. Sets the name shown in the chooser. | Account |
| SET-PROFILE-14 | Profile avatar | Color or artwork preview | Color; available avatars; supported custom avatar | Profile record | Editor | Different — Desktop puts avatar choices inline, without the TV Avatar tab. Invalid avatar URL disables Save. | Account |
| SET-PROFILE-17 | Choose Profile Background | Custom background URLs can be configured from the Nuvio web panel. | **Normal**; Custom if already configured; one tile per catalog background | Profile record, background ID and URL | Editing an existing profile with the profile-background entitlement | Different — Desktop renders this panel inline rather than behind the TV Background tab. The built-in color tile is first, then an existing custom image, then the catalog. Save applies the draft. | Account |
| D-PROF-06 | Use primary profile addons | — | Off; On | Profile record | Applicable secondary profile | Uses the primary profile’s addon setup instead of maintaining an independent list. | Account |
| SET-PROFILE-05 | Copy Settings | — | Inline panel | — | Editing an existing profile with another profile or a saved match | Different — Desktop renders the panel in the editor instead of opening the TV copy dialog. The affected choices are below. | — |
| SET-PROFILE-06 | Stop Matching | — | Stop Matching | Profile matching state | A saved matching relationship exists | Different on Desktop. Stops future matching with the shown profile. | Account |
| SET-PROFILE-20 | Save | — | Save | `nuvio_profiles/profiles` and profile service | Nonblank name, valid avatar URL and no save in progress | Different on Desktop. Creates or updates the profile and returns after success. | Account |
| SET-PROFILE-11 | Delete Profile | — | Cancel; Delete | Profile record | Removable existing profile | Different on Desktop. Confirms deletion with the profile’s name and removes that profile rather than the account. | Account |
| SET-PROFILE-07 | Set PIN Lock | — | Enter new PIN | Profile security state; `nuvio_profile_pin_cache/profile_pin_[index]` for local verification cache | Existing profile without a PIN | Different on Desktop. Requires verification before selecting the locked profile; the picker can open this gate for the remembered startup profile. | Account for security state; local cache this device only |
| SET-PROFILE-09 | Remove PIN Lock | — | Enter current PIN | Profile security state | Existing PIN-enabled profile | Different on Desktop. Removes the lock only after verification succeeds. | Account |
| D-PROF-13 | Switch account | Signed-in identity and account action | Current account; another account; add another account | Desktop account index | Desktop account picker available | Changes the whole account and relaunches instead of switching a profile inside that account. | This device only |

**Code.** `AppGate.kt` (profile selection and edit branches); `ProfileSelectionScreen.kt`, `ProfileSelectionRouting.kt`; `ProfileEditScreen.kt` (`ProfileEditScreen`, `PinSetupDialog`, `PinEntryDialog`); `ProfileRepository.kt`; `ProfileStorage.desktop.kt`, `ProfilePinCacheStorage.desktop.kt`, `PlatformAccountSwitcher.desktop.kt`.

### Profile chooser, editor and copy actions

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-PROFILE-02 | Profile tile | — | Select | — | Manage mode | Different on Desktop. Opens the editor directly instead of opening TV Profile Options. | — |
| SET-PROFILE-04 | Edit | — | Open | — | Select a tile in Manage mode | Different on Desktop. Desktop uses the tile for this action rather than a separate Edit item. | — |
| SET-PROFILE-10 | Delete Profile | — | Request deletion | — | Existing removable profile | Different on Desktop. Opens the deletion prompt from the editor. | — |
| SET-PROFILE-18 | Cancel / Back | — | Dismiss | — | Editor | Different on Desktop. Leaves pending edits unsaved. | — |
| SET-PROFILE-19 | Create Profile | — | Create | `nuvio_profiles/profiles` and profile service | New profile with nonblank name, valid avatar and no save in progress | Different on Desktop. Creates a profile and reports any copy result separately. | Account |
| SET-PROFILE-21 | Start Fresh | — | **Start Fresh** | Draft | New profile copy setup | Different on Desktop. Does not copy another profile’s settings. | — |
| SET-PROFILE-22 | Copy from | — | Eligible source profiles | Draft | Copy panel | Different on Desktop. Chooses the source; existing-profile copy excludes the target. | — |
| SET-PROFILE-23 | Copy API Keys | Copies keys this profile doesn't have yet. Keys it already has are kept. | **Off**; On | Destination provider settings | Copy source selected | Different on Desktop. Includes missing keys without overwriting existing ones. | Account where the provider syncs the key |
| SET-PROFILE-24 | Copy Live TV Choices | Favorites, custom groups, group and channel order, hidden groups and channels, On Demand and Sports choices, Calendar shows and menu pages. Playlists, guides and Live TV settings are already shared by every profile. | Off; **On** | Destination Live TV profile settings | Existing profile copy | Different on Desktop. Includes or skips profile-specific Live TV choices. | Live TV setup sync |
| SET-PROFILE-25 | Keep Matched | From now on, a change on one matched profile changes them all. Name, picture, PIN, watch history, Continue Watching, library and reminders stay each profile's own. | **Off**; On | Matching state | Copy source selected | Different on Desktop. Keeps supported settings matched after the initial copy. | Live TV setup sync |
| SET-PROFILE-29 | Copy Settings | — | Copy Settings | Destination profile settings | Existing profile with copy source | Different on Desktop. Confirms inline; reads “Copying…” while working. | Account and Live TV setup sync where applicable |
| SET-PROFILE-30 | PIN entry | — | Four digits; dismiss | Screen state | Locked profile selected, PIN setup or removal | Different on Desktop. Verifies the entered PIN or saves a new PIN in setup. | Local entry; account-backed lock |

The “Delete Profile” prompt says “All data for "[profile]" will be permanently deleted.” “Cancel” dismisses it; “Delete” removes the profile. Security shows “This profile is protected with a PIN.” for a locked profile and “Add a PIN if you want this profile locked before switching into it.” otherwise. The chooser’s “Enter PIN” dialog focuses its input container on open. Use digit keys or click the number pad; Backspace or Delete erases one digit, and Escape dismisses. Verification starts on the fourth digit, and the dialog ignores further digits while verification runs. A wrong PIN shows “Incorrect PIN”. An unprimed offline cache shows “This PIN can't be verified offline on this device yet. Connect once and unlock it online first.” A changed PIN shows “This profile PIN changed. Connect once to refresh the lock on this device.” “Set PIN Lock” asks “Enter new PIN”. The existing-PIN editor offers “Remove PIN Lock”, not “Change PIN”.

**Code.** `ProfileBackgroundPicker.kt` (`ProfileBackgroundPicker`); `ProfileEditScreen.kt` (`ProfileEditScreen`, delete modal and Security panel); `PinEntryDialog.kt` (`PinEntryDialog`).

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-PROFILE-08 | Change PIN |
| SET-PROFILE-13 | Settings: Start fresh |
| SET-PROFILE-15 | Avatar |
| SET-PROFILE-16 | Background |
| SET-PROFILE-26 | Choose settings… |
| SET-PROFILE-27 | Cancel |
| SET-PROFILE-28 | Apply |

## Still to check

- SET-PROFILE-14, SET-PROFILE-17 — Check the full avatar and background picker control order for an entitled account.
- SET-PROFILE-21–25, SET-PROFILE-29 — Check exact copy/create success and failure messages and enumerate retry or dismissal actions.
- SET-PROFILE-30 — Check focus and complete prompt copy in setup, confirmation and removal, separately from the chooser unlock.
