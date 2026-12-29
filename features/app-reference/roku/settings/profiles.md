# Profiles — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/profiles.md).

Profile management lives in Profiles & sync.

## Manage Profiles

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PROFILE-01 | Same | Manage Profiles lists profiles; the active one is marked “In use”. | `components/Settings.brs` (`Settings_Model`) |
| SET-PROFILE-02 | Same | Manage Profiles lists profiles; the active one is marked “In use”. | `components/Settings.brs` (`Settings_Model`) |
| SET-PROFILE-03 | Different | “New profile” opens a name keyboard directly instead of an Android create form. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-PROFILE-04 | Different | Profile menu has “Change name” and “Delete profile”; no combined Android edit form. | `components/Menus.brs` (`menuProfile`) |
| SET-PROFILE-05–SET-PROFILE-09 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-PROFILE-10 | Different | Profile menu has “Change name” and “Delete profile”; no combined Android edit form. | `components/Menus.brs` (`menuProfile`) |
| SET-PROFILE-11 | Different | Profile menu has “Change name” and “Delete profile”; no combined Android edit form. | `components/Menus.brs` (`menuProfile`) |

## Create Profile and Edit Profile

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PROFILE-12 | Different | “New profile” opens a name keyboard directly instead of an Android create form. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-PROFILE-13–SET-PROFILE-15 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-PROFILE-16 | Different | “Profile color” cycles a background color for the profile circle and profile screen. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PROFILE-17 | Different | “Profile color” cycles a background color for the profile circle and profile screen. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PROFILE-18 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-PROFILE-19 | Different | “New profile” opens a name keyboard directly instead of an Android create form. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-PROFILE-20 | Different | Profile menu has “Change name” and “Delete profile”; no combined Android edit form. | `components/Menus.brs` (`menuProfile`) |

## Copy Settings / Profile Settings

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PROFILE-21–SET-PROFILE-29 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## PIN overlays

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PROFILE-30 | Different | Profile chooser can open a PIN pad for an account-backed locked profile. | `components/MainScene.brs` (`onProfileChosen`); `components/MainScene.brs` (`Pin_Open`); `components/MainScene.brs` (`onPinEntered`) |
