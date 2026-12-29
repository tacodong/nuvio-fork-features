# Sports — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/sports.md).

Sports settings has one “Sports options” row; the hub opens the same sheet.

## Your Teams

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SPORT-01 | Different | “Teams, leagues and names I follow”. | `components/SportsFollowUi.brs` (`Sf_Options`) |
| SET-SPORT-02–SET-SPORT-03 | Missing | No corresponding Roku control in this settings section. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsFollowUi.brs` (`Sf_Options`) |

## Watching

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SPORT-04 | Same | “Hide scores” and “Only games on my channels” are both off by default. | `components/SportsUi.brs` (`Sports_OptionsSheet`) |
| SET-SPORT-05–SET-SPORT-14 | Missing | No corresponding Roku control in this settings section. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsFollowUi.brs` (`Sf_Options`) |
| SET-SPORT-15 | Same | “Hide scores” and “Only games on my channels” are both off by default. | `components/SportsUi.brs` (`Sports_OptionsSheet`) |
| SET-SPORT-16–SET-SPORT-17 | Missing | No corresponding Roku control in this settings section. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsFollowUi.brs` (`Sf_Options`) |
| SET-SPORT-18 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-19 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-20 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |

### Game Autoplay and Channel Checks

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SPORT-21 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-22 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-23 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-24 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-25 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-26 | Different | “Check whether channels work” is an off-by-default switch. No mode, count or check timing picker. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |

## Reminders

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SPORT-27 | Different | “Tell me when what I follow starts” and “Tell me when my teams score”. Both default off. | `components/SportsFollowUi.brs` (`Sf_AlertItems`) |
| SET-SPORT-28–SET-SPORT-29 | Missing | No corresponding Roku control in this settings section. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsFollowUi.brs` (`Sf_Options`) |
| SET-SPORT-30 | Different | “Tell me when what I follow starts” and “Tell me when my teams score”. Both default off. | `components/SportsFollowUi.brs` (`Sf_AlertItems`) |

## Channels

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SPORT-31 | Missing | No corresponding Roku control in this settings section. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsFollowUi.brs` (`Sf_Options`) |
| SET-SPORT-32 | Different | “Refresh” reloads Sports. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsUi.brs` (`Sports_Sheet`) |
| SET-SPORT-33–SET-SPORT-35 | Missing | No corresponding Roku control in this settings section. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsFollowUi.brs` (`Sf_Options`) |
| SET-SPORT-36 | Different | “Go back to automatic” is per game, in Fix channel. | `components/SportsFixUi.brs` (`Sfix_MainSheet`); `components/SportsFixUi.brs` (`Sfix_Sheet`) |

## Replays

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-SPORT-37–SET-SPORT-38 | Missing | No corresponding Roku control in this settings section. | `components/SportsUi.brs` (`Sports_OptionsSheet`); `components/SportsFollowUi.brs` (`Sf_Options`) |
