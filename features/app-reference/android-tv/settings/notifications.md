# Notifications — Android TV

Android TV has no standalone Notifications category in Settings. Open Settings → About for update notices, or Settings → Live TV & extras → TV guide → Reminders or Sports → Reminders for scheduled viewing notices. Back closes a picker first, then goes to the containing category list or rail.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-NOTIFY-01 | Automatic update banner | Same as SET-ABOUT-02 | **On**; Off | `update_settings/update_banner_enabled` | In-app updates on | Shows an automatic banner for new versions. | Live TV setup sync |
| SET-NOTIFY-02 | Notify after automatic updates | Same as SET-ABOUT-05 | **On**; Off | `update_settings/auto_install_notice_enabled` | Automatic install on | Shows a banner after the app updates itself. | Live TV setup sync |

**Code.** `SettingsCatalog.kt`, `ExtrasHubContent.kt`, `UpdateChannelSettings.kt`, full-build `updater/ui/UpdateBannerHost.kt`.
