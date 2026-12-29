# Storage — Android TV

Android TV does not have a standalone Storage settings page. For storage used by Recordings or Downloads, go to Settings → Live TV & extras → Recordings & downloads; for the Continue Watching cache, go to Settings → Advanced. Back returns to the group list from Live TV & extras, or to the rail from Advanced.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-STORAGE-01 | Clear Continue Watching Cache | Same as SET-ADV-22 | Clear | Active profile enrichment cache and calendar cache | Advanced mode | Removes Continue Watching enrichment and expires the calendar cache. | This device only |

**Code.** `SettingsCatalog.kt`, `ExtrasHubContent.kt`, `NetworkSettingsScreen.kt` (`AdvancedSettingsContent`).
