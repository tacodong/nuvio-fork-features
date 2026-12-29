# Appearance — Samsung and LG

Source `7314b70d` (1.12.0). Themes, settings styles, fonts, languages and Ambient Mode match closely. The custom color editor is much simpler (typed hex codes only), and the app icon choice does not change the icon on the TV's home screen.

## Color Theme

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-APPEAR-01 | Different | Same themes in the same order, but with nothing saved the app always starts on White, even when a supporter theme is unlocked. | `js/data/local/themeStore.js`, `js/ui/theme/themeAccess.js` (`availableThemeIds`) |
| SET-APPEAR-02 | Same | AMOLED Mode, off by default. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAppearanceSection`) |
| SET-APPEAR-03 | Same | Pure Black Surfaces, off by default, shown when AMOLED Mode is on. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAppearanceSection`) |

### Custom color editor

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-APPEAR-31, SET-APPEAR-32 | Different | One row, Mode: Gradient or Mode: Single color, that toggles each time you press it. Shown only to members. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-04, SET-APPEAR-05, SET-APPEAR-06 | Different | Rows showing the name and hex code; pressing one opens Hex color. In single color mode the only row is labelled Color 2. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-07, SET-APPEAR-08, SET-APPEAR-09, SET-APPEAR-10 | Missing | No color swatches and no Hue, Saturation or Brightness sliders. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-11 | Different | No separate Enter hex code row; each color row opens the hex entry. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-12, SET-APPEAR-13 | Same | Cancel leaves the theme alone; Save theme applies Custom. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-14 | Different | A text field used with the TV's keyboard, not a 16-key hex pad. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-15 | Missing | No Clear button. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-16 | Different | Deleting is done with the TV keyboard. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-17 | Same | Cancel drops the hex entry and returns to the editor. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |
| SET-APPEAR-18 | Different | Use color can always be pressed; an invalid code shows an error instead. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`showCustomThemeEditorDialog`) |

## Settings Style

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-APPEAR-19, SET-APPEAR-20, SET-APPEAR-21 | Same | Default, Minimal and Top Bar with the same descriptions; Default is preselected. | `js/ui/screens/settings/settingsScreenMethods-05-render-advanced-section.js` (`renderAppearanceSection`) |

## Launcher Artwork

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-APPEAR-22 | Different | Same row and six choices, but the choice only recolors the app's launch animation. The icon and banner on the TV home screen do not change, and the choice is not synced. | `js/data/local/appIconSettings.js` (`setAppIconOption`), `boot-guard.js` (`LAUNCH_ARTWORK`) |
| SET-APPEAR-23 | Not applicable | The home screen icon is fixed inside the installed app package, so there is nothing to switch; the launch animation always shows "+ IPTV". | — |
| SET-APPEAR-24, SET-APPEAR-25 | Not applicable | No confirmation, because picking a choice does not change the installed icon or close the app. | — |

## Ambient Mode

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-APPEAR-26 | Same | Ambient Mode, on by default. | `js/ui/screens/settings/settingsAmbientSection.js` (`renderAmbientSection`), `js/data/local/ambientModeStore.js` |
| SET-APPEAR-27 | Same | Start After: 1, 2, 5, 10, 15 or 30 minutes; 5 by default. | `js/ui/screens/settings/settingsAmbientSection.js` (`renderAmbientSection`) |
| SET-APPEAR-28 | Different | Same choices and limit of 3, but each tick saves at once instead of waiting for you to accept the picker. | `js/ui/screens/settings/settingsAmbientSection.js` (`renderAmbientSection`) |

## Font and Language

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-APPEAR-29 | Same | Inter (default), DM Sans and Open Sans; saved per profile and synced. | `js/core/profile/profileSettingsSyncFeature-theme-settings.js` (`theme_settings`) |
| SET-APPEAR-30 | Different | Same choices, applied straight away without a restart, but the choice stays on this TV; Android TV shares it through Live TV setup sync. | `js/ui/screens/settings/settingsScreenHelpers-01-settings-ui-state-key.js` (`LANGUAGE_OPTIONS`), `js/i18n/index.js` (`SUPPORTED_LOCALES`) |

## Still to check

- SET-APPEAR-04 to SET-APPEAR-18: how the hex field behaves with each TV's on-screen keyboard.
