# Appearance — Android TV

Open Settings → Appearance to change colors, typography, navigation within Settings, launcher artwork and the idle artwork screen. Back cancels the open editor or picker first and then returns to the category rail.

## Color Theme

**Screenshot.** `tv-settings-appearance.jpg`, `tv-settings-appearance-custom.jpg`, `tv-settings-appearance-hex.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-01 | Color Theme | Pick the accent color used across the app | Gold; Jade; Rose Gold; Arctic Blue; Graphite; Custom; **White**; Crimson; Ocean; Violet; Emerald; Amber; Rose | Profile `theme_settings/selected_theme` | The first five show only with their respective unlocks | Changes the app palette and focus treatment; Custom opens an editor before applying. | Account (profile settings) |
| SET-APPEAR-02 | AMOLED Mode | Use pure black for app backgrounds | **Off**; On | Profile `theme_settings/amoled_mode` | Always | Replaces app backgrounds with pure black. | Account (profile settings) |
| SET-APPEAR-03 | Pure Black Surfaces | Also make cards, panels, and containers pure black | **Off**; On | Profile `theme_settings/amoled_surfaces_mode` | AMOLED Mode is on | Extends pure black to cards, panels and containers. | Account (profile settings) |

The page subtitle is “Choose your color theme, font and language”. If no preference has been saved, the first unlocked theme in Gold, Jade, Rose Gold, Arctic Blue, Graphite order wins over White; an unavailable saved choice resolves to White. The swatches scroll horizontally with 10 dp gaps and initially bring the applied theme into view. Left/Right move along them, OK selects, Down moves through the toggles. Back from Custom returns to its swatch, or to the first swatch if Custom is no longer available.

**Code.** `ui/screens/settings/ThemeSettingsScreen.kt` (`ThemeSettingsContent`, `ThemeSwatchChip`); `ThemeSettingsViewModel.kt`; `domain/model/ThemeAccess.kt` (`availableAppThemes`, `resolveAppTheme`); `data/local/ThemeDataStore.kt`; `ui/theme/Theme.kt`; `settings/sharing/SharingCatalog.kt`.

### Custom color editor

The dialog is 840 dp wide. Standard access shows “Your custom color” / “Choose a color for your theme.” Gradient access shows “Your custom gradient” / “Choose three colors for your theme. Select a color to edit it.” The sample at right reads “PREVIEW” and “Focused Item”.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-31 | Gradient | — | Selected if the saved custom colors differ | Draft until Save theme | Membership permits a gradient | Enables three editable color stops. | — |
| SET-APPEAR-32 | Single color | — | **Selected if the saved custom colors are solid** | Draft until Save theme | Membership permits a gradient | Edits the middle color and applies it as a solid accent. | — |
| SET-APPEAR-04 | Color 1 | — | **Selected first** | Draft until Save theme | Gradient access | Edits the first gradient stop. | — |
| SET-APPEAR-05 | Color 2 | — | Select | Draft until Save theme | Gradient access | Edits the second gradient stop. | — |
| SET-APPEAR-06 | Color 3 | — | Select | Draft until Save theme | Gradient access | Edits the third gradient stop. | — |
| SET-APPEAR-07 | Color swatch | Color sample | Pick a preset swatch | Draft until Save theme | Custom editor | Sets the active color and updates the preview. | — |
| SET-APPEAR-08 | Hue | — | 0–359°, step 3°, 9° on fast repeat | Draft until Save theme | Custom editor | Changes the hue of the active color. | — |
| SET-APPEAR-09 | Saturation | — | 0–100%, step 1 percentage point, 3 on fast repeat | Draft until Save theme | Custom editor | Changes color intensity. | — |
| SET-APPEAR-10 | Brightness | — | 0–100%, step 1 percentage point, 3 on fast repeat | Draft until Save theme | Custom editor | Changes color brightness. | — |
| SET-APPEAR-11 | Enter hex code | Shows the current hex code | Open | Draft until Save theme | Custom editor | Opens Hex color for exact RGB entry. | — |
| SET-APPEAR-12 | Cancel | — | Dismiss | — | Custom editor | Leaves the applied theme unchanged. | — |
| SET-APPEAR-13 | Save theme | — | Apply | Profile `theme_settings/custom_theme_colors` and `selected_theme` | Custom editor | Saves the colors and applies Custom. | Account (profile settings) |
| SET-APPEAR-14 | Hex color keypad | Choose six characters (0–9, A–F). Your first key replaces the current code. | 0, 1, 2, 3; 4, 5, 6, 7; 8, 9, A, B; C, D, E, F | Draft | Hex color dialog | Enters exactly six hexadecimal characters; later input after six is ignored. | — |
| SET-APPEAR-15 | Clear | — | Clear | Draft | Hex color dialog | Empties the code. | — |
| SET-APPEAR-16 | Delete | — | Delete | Draft | Hex color dialog | Removes the last character, or clears the preloaded code if no edits have been entered. | — |
| SET-APPEAR-17 | Cancel | — | Dismiss | — | Hex color dialog | Abandons the hex draft. | — |
| SET-APPEAR-18 | Use color | — | Apply | Outer custom-color draft | Six valid characters | Returns the exact color to the theme editor. | — |

The color controls show “← → Adjust   ·   ↑ ↓ Move   ·   Hold to adjust faster”. After six repeat events, Left/Right triple the adjustment. Hex color is 420 dp wide and focuses 0; arrows move within a four-column keypad, remote digits and hardware A–F also enter characters, and Back returns to Enter hex code. The preview retains the incoming color while the draft hex is incomplete. Cancel or Back from the outer editor does not apply.

**Code.** `CustomThemeEditor.kt` (`CustomThemeDialog`, `CustomThemeEditor`, `CustomThemeSample`); `ThemeColorPicker.kt` (`ThemeColorPicker`, `ColorChannelSlider`); `HexColorDialog.kt` (`HexColorEditor`); `ThemeSettingsViewModel.kt` (save).

## Settings Style

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-19 | Default | Standard layout with cards | **Default** | Profile `theme_settings/settings_ui_style` | Always | Uses a side rail and grouped cards. | Account (profile settings) |
| SET-APPEAR-20 | Minimal | Simple, flat layout | Minimal | Profile `theme_settings/settings_ui_style` | Always | Uses the side rail with flatter settings surfaces. | Account (profile settings) |
| SET-APPEAR-21 | Top Bar | Navigation tabs at the top | Top Bar | Profile `theme_settings/settings_ui_style` | Always | Moves Settings categories into a horizontal top bar. | Account (profile settings) |

“Choose how the settings screens are presented”. Left/Right moves across the cards. OK applies immediately and focus is restored to the selected style after recomposition.

**Code.** `ThemeSettingsScreen.kt` (`SettingsStyleOptionCard`, `ThemeSettingsContent`); `ThemeSettingsViewModel.kt`; `ThemeDataStore.kt`; `SettingsScreen.kt`.

## Launcher Artwork

**Screenshot.** `tv-settings-appearance-icon.jpg`, `tv-settings-appearance-icon-confirm.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-22 | App Icon & Banner | Change app icon and banner | **Original**; Arctic Blue; Emerald; Rose Gold; Copper; Graphite | Android launcher component; `livetv_app_icon/color` sync field | No change pending | Changes the square icon and matching TV banner after confirmation. | Live TV setup sync |
| SET-APPEAR-23 | Show "+ IPTV" on the icon | On: the Nuvio + IPTV icon and banner in your chosen color / Off: Nuvio's original icons, in your chosen color | Off; **On** | `livetv_app_icon/iptv_branding` | Picker; no change pending | Switches between Nuvio and Nuvio + IPTV art for the same color. | Live TV setup sync |
| SET-APPEAR-24 | Cancel | — | Dismiss | — | Change App Icon? | Returns to the picker without changing the icon. | — |
| SET-APPEAR-25 | OK | — | Confirm | Android launcher component | Change App Icon? | Activates the selected artwork; on success closes Nuvio. | Live TV setup sync |

“Choose how Nuvio appears on your TV home screen”. The 760 dp picker is “Choose App Icon & Banner” / “Each style includes a matching square icon and TV banner”. The branding switch is above two three-column rows. Focus starts on the current artwork; arrows move through the grid. Selecting the existing card does not confirm. “Change App Icon?” says “Changing to [style] will close Nuvio. The TV banner may require a device restart before it updates. Select OK to continue.” Back from confirmation returns to the picker. Failure replaces the picker subtitle with “The icon and banner could not be changed. Please try again.”

**Code.** `AppIconPicker.kt` (`AppIconPickerDialog`, `AppIconChangeConfirmationDialog`), `ThemeSettingsScreen.kt` (confirmation callback), `livetv/branding/IptvIconResources.kt` (`IptvIconToggle`); `launcher/AppIconManager.kt`; `livetv/sync/TvSharedSettingsSync.kt`.

## Ambient Mode

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-26 | Ambient Mode | Fill the screen with backdrops after a period with no remote input | Off; **On** | Profile `ambient_mode_settings/ambient_enabled` | Always | Enables the idle artwork screen. | Account (profile settings) |
| SET-APPEAR-27 | Start After | How long to wait before Ambient Mode starts | 1 minute; 2 minutes; **5 minutes**; 10 minutes; 15 minutes; 30 minutes | Profile `ambient_mode_settings/ambient_timeout_minutes` | Ambient Mode on | Sets how long to wait without input. | Account (profile settings) |
| SET-APPEAR-28 | Catalogs | Choose up to 3 catalogs to pull artwork from | **Same as hero** (nothing explicitly selected); up to 3 named catalogs with source names | Profile `ambient_mode_settings/ambient_catalog_keys` | Ambient Mode on; enabled when catalogs exist | Changes which catalogs supply backdrop art. | Account (profile settings) |

Group subtitle: “Show artwork from your catalogs while the TV sits idle”. The Start After single-choice picker saves immediately with OK. The Catalogs picker is 620 dp wide, at most 460 dp high, and says “Choose up to 3 catalogs”; it stages selections until accepted. The row shows the number chosen as “[count] of 3” or “Same as hero”.

**Code.** `AmbientModeSettings.kt` (`AmbientModeSettingsCard`), `AmbientModeSettingsViewModel.kt`, `domain/model/AmbientModeSettings.kt`, `data/local/AmbientModeDataStore.kt`, `ui/screens/ambient/AmbientModeHost.kt`.

## Font and Language

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-29 | App Font | Choose your preferred font | **Inter**; DM Sans; Open Sans | Profile `theme_settings/selected_font` | Always | Changes the app typography immediately. | Account (profile settings) |
| SET-APPEAR-30 | App Language | Override system language | **System default**; Arabic; Bengali; Bosnian; Bulgarian; Chinese (China); Chinese (Taiwan); Croatian; Czech; Danish; Dutch; English; French; German; Greek; Hebrew; Hindi; Hungarian; Indonesian; Italian; Japanese; Lithuanian; Norwegian; Polish; Portuguese (Brazil); Portuguese (Portugal); Romanian; Russian; Serbian (Latin); Slovak; Slovenian; Spanish; Spanish (Latin America); Swedish; Tamil; Turkish; Ukrainian; Vietnamese; Albanian | Shared preferences `app_locale/locale_tag` | Always | Changes app copy and direction for the selected locale, recreating the Activity after the picker closes. | Live TV setup sync |

“Choose the typeface and locale used throughout the app”. “Choose Font” and “Choose Language” are both 400 dp wide, maximum list height 280 dp. Font labels preview themselves; language labels are the device locale library’s self-language names, sorted by that text after System default. Use Up/Down and OK; Back keeps the previous value. Selecting an unchanged language does not recreate the Activity. A changed language waits 150 ms after closing the picker; if the Activity is unavailable, it says “Restart the app to apply the language change.”

**Code.** `ThemeSettingsScreen.kt` (`ThemeSettingsContent`, dialog callbacks); `ThemeSettingsViewModel.kt`; `ThemeDataStore.kt`; `domain/model/AppFont.kt`; `settings/sharing/SharingCatalog.kt`.

## Still to check

- SET-APPEAR-01, SET-APPEAR-07 — Give each theme and custom swatch a row, with the exact entitlement or accessible label.
- SET-APPEAR-14 — Give the sixteen hex keys individual rows and check vertical focus from the keypad to the footer actions.
- SET-APPEAR-22, SET-APPEAR-27–30 — Split icon, timeout, font and language choices; check Catalogs confirmation/cancel copy and focus.
