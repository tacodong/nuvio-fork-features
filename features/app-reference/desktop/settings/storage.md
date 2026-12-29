# Storage — Desktop

There is no top-level Storage destination in this Desktop Settings tree. Open Settings → Live TV & extras → Recordings for recorder storage and Downloads settings, or Settings → System → Advanced for the Continue Watching cache. Back returns to the containing category or page.

**Screenshot.** `desktop-settings-storage-entry.jpg`.


**Code.** `SettingsModels.kt` (`SettingsPage`); `SettingsRootPage.kt` (`settingsRootContent`); `ExtrasSettings.kt` (`ExtrasHeading`, `extrasPageContent`); `LiveTvSettingsPage.kt` (`LiveTvSettingsBody`); `AdvancedSettingsPage.kt` (`advancedSettingsContent`).

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-STORAGE-01 | Clear Continue Watching Cache | Remove cached Continue Watching data, refresh watch progress and check the calendar schedules again | Clear | Active profile cache | System → Advanced | Same route purpose. Different: Desktop also expires Calendar data and forces a watch-progress snapshot refresh. See [Advanced](advanced.md). | This device only; account data is reread |

## Not on Desktop

| TV ID | TV control |
|---|---|
| — | None. |
