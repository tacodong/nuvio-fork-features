# Appearance — Desktop

Open Settings → Look → Appearance for themes, display, the app icon and the language. Escape dismisses an open picker, then returns to Look. Navigation styles moved to [Layout](layout.md); the Android TV launcher aliases, app font and Ambient Mode are not on this page.

**Screenshot.** [`desktop-settings-appearance.jpg`](../images/desktop-settings-appearance.jpg), `desktop-settings-custom-theme.jpg`, `desktop-settings-app-icon.jpg`, `desktop-settings-language.jpg`.

![Desktop: settings appearance](../images/desktop-settings-appearance.jpg)

## Theme

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-01 | Theme | THEME | **White** for nonmembers; Custom; Crimson; Ocean; Violet; Emerald; Amber; Rose; plus Gold, Jade, Rose Gold, Arctic Blue and Graphite with their entitlements | Profile `nuvio_theme_settings/selected_theme` | The member colors are shown only if entitled | Different on Desktop. Changes the shell’s palette. With no saved choice the first entitled theme wins in the order listed above; a saved but unavailable choice resolves to White. | Account |
| SET-APPEAR-31 | Gradient | — | Selected if the saved custom colors differ | Editor draft | Custom editor; member tier present | Same option; Desktop presents it as a chip in the sheet. Enables three editable color stops. | — |
| SET-APPEAR-32 | Single color | — | **Selected if the saved custom colors are solid** | Editor draft | Custom editor; member tier present | Same option; Desktop presents it as a chip in the sheet. The middle color becomes the solid accent. | — |
| SET-APPEAR-11 | Hex color | Invalid input: Enter six characters (0–9, A–F), with or without #. | Text field | Editor draft | Custom editor | Different — type hex directly without a TV keypad. Valid input updates the preview; invalid hex disables Save theme. | — |
| SET-APPEAR-13 | Save theme | — | Save theme | Profile theme and colors | Custom editor; valid hex | Same result; Desktop applies and closes the sheet. | Account |

The grid prefers four columns wide and three in narrow mode; it shrinks the count to keep cells at least 92 or 78 dp respectively. The editor opens a sheet. Single-color mode says “Choose a color for your theme.” Gradient mode says “Choose three colors for your theme. Select a color to edit it.”

**Code.** `AppearanceThemePicker.kt` (`AppearanceThemePicker`, `ThemeChip`); `ThemeAccess.kt` (`availableAppThemes`, `resolveAppTheme`, `resolveCustomThemeColors`); `CustomThemeEditor.kt`; `ThemeSettingsRepository.kt`; `ThemeSettingsStorage.desktop.kt`.

## Display

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-02 | AMOLED Black | Use pure black backgrounds for OLED screens. | **Off**; On | Profile `nuvio_theme_settings/amoled_enabled` | Always | Different — one Desktop AMOLED Black switch, not TV’s additional surface switch. Makes eligible dark backgrounds pure black. | Account |
| SET-APPEAR-22 | App Icon | Current icon’s name and thumbnail | **Original**; Gold; Arctic Blue; Emerald; Rose Gold; Copper; Graphite | `nuvio_app_icon/selected_icon_key`, `selected_icon` | Supported platform; Gold requires its entitlement; disabled during a pending change | Different — selects the computer icon, not an Android launcher banner. Requests the computer’s Nuvio icon change. | This device only |
| SET-APPEAR-30 | App Language | Current language | **Device language**; Arabic; Bengali; Bulgarian; Croatian; Czech; Dutch; English; French; German; Greek; Hebrew; Hungarian; Indonesian; Italian; Polish; Portuguese (Brazil); Portuguese (Portugal); Romanian; Russian; Slovak; Slovenian; Spanish; Tamil; Turkish; Ukrainian; Urdu; Norwegian; Japanese; Vietnamese; Chinese; Traditional Chinese | `nuvio_theme_settings/selected_app_language` | Always | Different — desktop locale changes without TV activity recreation. Changes the app locale and closes the picker after selection; Desktop does not show the iOS-only “Restart required” prompt. With no saved code the matching system locale may appear selected. | This device only |

“Choose App Icon” uses a dialog in the wide layout and a sheet in the narrow layout. Clicking the current choice does nothing. A different selection opens “Change App Icon?” with “Changing to [name] may restart Nuvio.” Cancel dismisses, OK requests the change. A failure reads “The icon could not be changed. Please try again.” “Choose Language” lists languages with a check on the selected one; dismissal without selection keeps it unchanged.

**Code.** `AppearanceSettingsPage.kt` (`appearanceSettingsContent`, `AppearanceLanguageBottomSheet`); `AppIconPicker.kt`, `AppIconRepository.kt`, `AppIconPlatform.desktop.kt`, `AppIconOption.kt`; `AppLanguage.kt`; `ThemeSettingsStorage.desktop.kt` (`loadSelectedAppLanguage`, `applySelectedAppLanguage`).

### Custom editor controls and icon confirmation

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-APPEAR-04 | Color 1 | — | Select | Editor draft | Gradient mode | Different on Desktop. Sends color edits to the first stop. | Account when saved |
| SET-APPEAR-05 | Color 2 | — | Select | Editor draft | Gradient mode | Different on Desktop. Sends color edits to the middle stop. | Account when saved |
| SET-APPEAR-06 | Color 3 | — | Select | Editor draft | Gradient mode | Different on Desktop. Sends color edits to the final stop. | Account when saved |
| SET-APPEAR-07 | Color swatch | Its hex value is the accessible name | #FF6B6B, #FFB37A, #FFD45C, #22D37C, #4DE3FF, #3185F5, #B75AFF, #EC70A9, #FFFFFF | Editor draft | Custom editor | Same palette; Desktop wraps the nine swatches as the sheet narrows. | — |
| SET-APPEAR-08 | Hue | — | 0–359°, continuous | Editor draft | Custom editor | Different — a continuous slider rather than TV’s 3° key steps. Changes the color wheel angle for the selected stop. | Account when saved |
| SET-APPEAR-09 | Saturation | — | 0–100%, continuous | Editor draft | Custom editor | Different — a continuous slider rather than TV’s whole percentage-point key steps. Changes saturation for the selected stop. | Account when saved |
| SET-APPEAR-10 | Brightness | — | 0–100%, continuous | Editor draft | Custom editor | Different — a continuous slider rather than TV’s whole percentage-point key steps. Changes brightness for the selected stop. | Account when saved |
| SET-APPEAR-12 | Cancel | — | Dismiss | — | Custom editor | Different on Desktop. Closes the sheet without applying the draft. | — |
| SET-APPEAR-24 | Cancel | — | Dismiss | — | Change App Icon? | Different on Desktop. Keeps the current icon, returning to the picker. | — |
| SET-APPEAR-25 | OK | Changing to [name] may restart Nuvio. | Confirm | `nuvio_app_icon/selected_icon_key`, `selected_icon` | Change App Icon? | Different on Desktop. Requests the chosen icon. | This device only |

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-APPEAR-03 | Pure Black Surfaces |
| SET-APPEAR-14 | Hex color keypad |
| SET-APPEAR-15 | Clear |
| SET-APPEAR-16 | Delete |
| SET-APPEAR-17 | Cancel |
| SET-APPEAR-18 | Use color |
| SET-APPEAR-19 | Default |
| SET-APPEAR-20 | Minimal |
| SET-APPEAR-21 | Top Bar |
| SET-APPEAR-23 | Show "+ IPTV" on the icon |
| SET-APPEAR-26 | Ambient Mode |
| SET-APPEAR-27 | Start After |
| SET-APPEAR-28 | Catalogs |
| SET-APPEAR-29 | App Font |

## Still to check

- SET-APPEAR-01, SET-APPEAR-07 — Mirror individual theme and preset-swatch choices after they have TV IDs.
- SET-APPEAR-22, SET-APPEAR-30 — Split icon and language options and verify the conditions under which a restored icon or language is reapplied.
- SET-APPEAR-04–13 — Check actual keyboard traversal inside the sheet, including whether invalid hex prevents leaving the field or only Save theme.
