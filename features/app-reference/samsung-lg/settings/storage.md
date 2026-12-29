# Storage — Samsung and LG

Source `7314b70d` (1.12.0). No Storage page, as on Android. The cache action is under Advanced.


| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-STORAGE-01 | Same | "Clear Continue Watching Cache" in Advanced; it also expires the calendar data. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAdvancedSection`) |
