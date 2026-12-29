# Parental lock — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/parental-lock.md).

Roku uses a profile Live TV PIN for groups and separately supports profile PINs.

## Parental Controls

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LOCK-01 | Different | “PIN” opens keyboard entry for 4–8 digits. Submit blank to remove. Group actions are in the Live TV * menu. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/LiveUi.brs` (`Live_GroupSheet`) |
| SET-LOCK-02 | Different | “PIN” opens keyboard entry for 4–8 digits. Submit blank to remove. Group actions are in the Live TV * menu. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/LiveUi.brs` (`Live_GroupSheet`) |
| SET-LOCK-03–SET-LOCK-04 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-LOCK-05 | Different | “PIN” opens keyboard entry for 4–8 digits. Submit blank to remove. Group actions are in the Live TV * menu. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/LiveUi.brs` (`Live_GroupSheet`) |

### PIN dialogs

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-LOCK-06 | Different | “PIN” opens keyboard entry for 4–8 digits. Submit blank to remove. Group actions are in the Live TV * menu. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/LiveUi.brs` (`Live_GroupSheet`) |
| SET-LOCK-07 | Different | “PIN” opens keyboard entry for 4–8 digits. Submit blank to remove. Group actions are in the Live TV * menu. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/LiveUi.brs` (`Live_GroupSheet`) |
| SET-LOCK-08 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
| SET-LOCK-09 | Different | “PIN” opens keyboard entry for 4–8 digits. Submit blank to remove. Group actions are in the Live TV * menu. | `components/LiveUi.brs` (`Live_Row`); `components/LiveUi.brs` (`Live_Keyboard`); `components/LiveUi.brs` (`Live_GroupSheet`) |
| SET-LOCK-10 | Missing | No corresponding Roku control in this settings section. | `components/LiveUi.brs` (`Live_Sections; Live_Row`) |
