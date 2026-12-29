# Appearance — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/appearance.md).

Appearance was listed as seen in Roku Ultra stills.

## Color Theme

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-APPEAR-01 | Different | “Color theme” opens a 760 px accent sheet with named color swatches and a custom option. | `components/Settings.brs` (`Accent_Open`) |
| SET-APPEAR-02–SET-APPEAR-03 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Custom color editor

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-APPEAR-31–SET-APPEAR-06 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-APPEAR-07 | Different | “Color theme” opens a 760 px accent sheet with named color swatches and a custom option. | `components/Settings.brs` (`Accent_Open`) |
| SET-APPEAR-08–SET-APPEAR-10 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-APPEAR-11 | Different | “Type the color code...” opens text entry from a 760 px custom-color sheet, not a hex keypad. | `components/Settings.brs` (`Accent_Custom`) |
| SET-APPEAR-12–SET-APPEAR-13 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-APPEAR-14 | Different | “Type the color code...” opens text entry from a 760 px custom-color sheet, not a hex keypad. | `components/Settings.brs` (`Accent_Custom`) |
| SET-APPEAR-15–SET-APPEAR-18 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Settings Style

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-APPEAR-19–SET-APPEAR-21 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Launcher Artwork

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-APPEAR-22–SET-APPEAR-25 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Ambient Mode

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-APPEAR-26 | Different | “Ambient mode” is off by default; any button dismisses it. | `components/Settings.brs` (`Settings_Model`) |
| SET-APPEAR-27 | Different | “Start after” cycles 1, 2, 5, 10, 15, 30 minutes; default 5. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-APPEAR-28 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Font and Language

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-APPEAR-29 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-APPEAR-30 | Different | “App Language” opens a 760 px card picker; Automatic follows Roku. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
