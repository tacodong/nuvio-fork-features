# Playback — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/playback.md).

Playback was listed as seen in Roku Ultra stills. The channel uses Roku’s own player; audio/subtitle language selectors are 900 px sheets.

## Player

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-01–SET-PLAY-06 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Stream Selection

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-07 | Different | “Auto stream selection” cycles Manual (default), first source, regex. No Best quality mode. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-08 | Different | “Regex pattern” opens a keyboard. “Regex presets” cycles values rather than filling an unsaved form. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-09 | Different | “Try another source” defaults off; “Sources it can try” cycles 1–5, default 2. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-10 | Different | “Try another source” defaults off; “Sources it can try” cycles 1–5, default 2. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-11 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-12 | Different | Allowed add-ons are read from the account and shown as info, not selectable on Roku. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-13 | Different | Allowed add-ons are read from the account and shown as info, not selectable on Roku. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-14 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-15 | Different | “Selection timeout” cycles Instant, 1, 2, 3, 5, 7, 10, 15, 20, 30 seconds and Unlimited; default 3. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-16 | Different | “Find sources early” fetches a minute before the next-episode prompt; default off. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-17 | Same | “Reuse last link” defaults off. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-18 | Different | Cycles 1, 3, 6, 12, 24, 48, 72, 168 hours; default 24. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-19 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-20 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-21 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-22 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-23 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-24 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-25 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-26 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-27 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-28 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-29 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-30 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-31 | Different | Comparable patterns are offered by cycling “Regex presets” in place; the list also includes HDR without Dolby Vision and a Spanish-language match. | `components/Streams.brs` (`Autoplay_Presets`) |
| SET-PLAY-32 | Different | “Regex pattern” opens a keyboard. “Regex presets” cycles values rather than filling an unsaved form. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-33 | Different | “Regex pattern” opens a keyboard. “Regex presets” cycles values rather than filling an unsaved form. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-34 | Different | “Regex pattern” opens a keyboard. “Regex presets” cycles values rather than filling an unsaved form. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |

## Up Next

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-35 | Different | “Automatic next episode” defaults off. | `components/Store.brs` (`St_PlayerDefaults`) |
| SET-PLAY-36 | Different | If the same source is unavailable, choose the first available one; default on. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-37 | Different | Percent (default) or minutes before end. Percent: 90, 95, 97, 98, 99 (default). Minutes: 1, 2 (default), 3, 5, 10. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-38 | Different | Percent (default) or minutes before end. Percent: 90, 95, 97, 98, 99 (default). Minutes: 1, 2 (default), 3, 5, 10. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-39 | Different | Percent (default) or minutes before end. Percent: 90, 95, 97, 98, 99 (default). Minutes: 1, 2 (default), 3, 5, 10. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-40 | Different | “Still watching?” defaults off; count cycles 2, 3, 4, 5, 6, 8 with default 3. | `components/Store.brs` (`St_PlayerDefaults`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-41 | Different | “Still watching?” defaults off; count cycles 2, 3, 4, 5, 6, 8 with default 3. | `components/Store.brs` (`St_PlayerDefaults`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-42 | Same | Same source next episode on; remember each series’ source off. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-43 | Same | Same source next episode on; remember each series’ source off. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-44 | Different | End recommendations default on and require TMDB; threshold 90/93/96/98%, default 96, or known credits. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-45 | Different | End recommendations default on and require TMDB; threshold 90/93/96/98%, default 96, or known credits. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |

## Skip Segments

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-46 | Different | “Skip button” on by default; uses intro and anime segment sources. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-47–SET-PLAY-48 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-49 | Same | Auto-skip switches for intro, recap, episode credits and film credits default off. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-50 | Same | Auto-skip switches for intro, recap, episode credits and film credits default off. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-51 | Same | Auto-skip switches for intro, recap, episode credits and film credits default off. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-52 | Same | Auto-skip switches for intro, recap, episode credits and film credits default off. | `components/Settings.brs` (`Settings_Model`) |

## Player Interface

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-53 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-54 | Different | Loading details, pause screen, player clock and content warnings all default on. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-55 | Different | Loading details, pause screen, player clock and content warnings all default on. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-56 | Different | Loading details, pause screen, player clock and content warnings all default on. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-57 | Different | Loading details, pause screen, player clock and content warnings all default on. | `components/Settings.brs` (`Settings_Model`) |
| SET-PLAY-58–SET-PLAY-59 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Audio

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-60 | Different | Preferred audio starts at System (also Original); secondary defaults None (also Original). Both offer catalog languages. | `components/Settings.brs` (`Set_OpenLangPicker`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-61 | Different | Preferred audio starts at System (also Original); secondary defaults None (also Original). Both offer catalog languages. | `components/Settings.brs` (`Set_OpenLangPicker`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-PLAY-62–SET-PLAY-71 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Subtitles

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SUBS-01 | Different | Preferred subtitles default System with Off available; secondary defaults Off. Both offer catalog languages. | `components/Settings.brs` (`Set_OpenLangPicker`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-02 | Different | Preferred subtitles default System with Off available; secondary defaults Off. Both offer catalog languages. | `components/Settings.brs` (`Set_OpenLangPicker`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-03–SET-SUBS-07 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-08 | Same | Forced subtitles, preferred-only and Hide SDH all default off. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-09 | Same | Forced subtitles, preferred-only and Hide SDH all default off. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-10 | Same | Forced subtitles, preferred-only and Hide SDH all default off. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-11 | Different | “Use this style” defaults on for add-on subtitles only. Embedded captions use Roku system settings. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-12–SET-SUBS-18 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Subtitle Appearance

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SUBS-19 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-20 | Different | Size Small/Normal/Large/Extra large (Normal); Bold off; color White/Yellow/Cyan/Green/Gray (White). | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-21 | Different | Size Small/Normal/Large/Extra large (Normal); Bold off; color White/Yellow/Cyan/Green/Gray (White). | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-22 | Different | Size Small/Normal/Large/Extra large (Normal); Bold off; color White/Yellow/Cyan/Green/Gray (White). | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-23 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-24 | Different | Background cycle: No background (default), translucent, black. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-25 | Different | Background cycle: No background (default), translucent, black. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-26 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-27 | Different | Edge has Shadow (default) and None; no outline/shadow sliders. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-28–SET-SUBS-29 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-30 | Different | Edge has Shadow (default) and None; no outline/shadow sliders. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-31–SET-SUBS-32 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-SUBS-33 | Different | “Height” raises captions; 0 through 6, 8 or 10; default 0. | `components/Settings.brs` (`onSettingsEvent`) |
| SET-SUBS-34–SET-SUBS-41 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Video

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-72–SET-PLAY-84 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Buffer & Network

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-85–SET-PLAY-103 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## P2P Streaming

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-104–SET-PLAY-126 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Essential Playback

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-PLAY-109–SET-PLAY-116 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
