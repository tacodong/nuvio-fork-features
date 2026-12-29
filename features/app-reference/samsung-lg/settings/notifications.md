# Notifications — Samsung and LG

Source `7314b70d` (1.12.0). No separate category, as on Android. The two update notices are under About.


| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-NOTIFY-01 | Same | As SET-ABOUT-02: on by default in About, where the app manages its own updates. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`), `js/core/update/updateController.js` (`setUpdateBannerEnabled`) |
| SET-NOTIFY-02 | Same | As SET-ABOUT-05: on by default, shown when automatic install is on. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`), `js/core/update/updateController.js` (`setAutoInstallNoticeEnabled`) |
