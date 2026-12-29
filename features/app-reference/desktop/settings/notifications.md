# Notifications — Desktop

Desktop disables the Notifications entry and blocks the route. In the shared Settings renderer the disabled page would open from System and Back would return there. This page is for saved-show episode alerts; it is not an update-banner control and there is no rendered test action here even though the Settings entry describes one.

**Screenshot.** `desktop-settings-notifications.jpg`.


Under “ALERTS” the page lists the last error and, if permission is absent, “System notifications are disabled for Nuvio. Enable them to receive alerts and test notifications.” Duplicate messages are removed. Sports and Guide reminders belong to their own settings.

**Code.** `NotificationsSettingsPage.kt` (`notificationsSettingsContent`, `NotificationWarnings`); `EpisodeReleaseNotificationsRepository.kt` (`setEnabled`); `EpisodeReleaseNotificationsStorage.desktop.kt`; `ProfileSettingsSync.kt`; `AppFeaturePolicy.desktop.kt`.

The shared episode-release alert renderer is also disabled by Desktop build policy; it is not a Desktop-only control.

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-NOTIFY-01 | Automatic update banner |
| SET-NOTIFY-02 | Notify after automatic updates |
