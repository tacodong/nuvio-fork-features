# Recordings — Roku

Source `2d45650b` (`codex/page-layouts`). Roku has Live TV, guide and catch-up code but no DVR or Recordings route at this revision. This page is based on code only. Code paths are relative to the Roku repository. Sizes use a 1920 × 1080 px canvas. ID ranges follow the order in the matching Android TV page.

### REC-01 Record now and Record until…

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-01A–REC-01H | Missing | The Live TV watch options do not expose recording, stop or timed recording. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/views/LiveWatch.brs` (`Watch_Key`) |

### REC-02 Recordings route and Recorded tab

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-02A–REC-02R | Missing | There is no Recordings route, recording browser, or recorded-show detail. Catch-up is a separate Live TV action. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`), `components/LiveUi.brs` (`Live_OptionsSheet`) |

### REC-02X Classic recorded show detail

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-02X1–REC-02X6 | Missing | There is no Recordings route, recording browser, or recorded-show detail. Catch-up is a separate Live TV action. | `components/views/NavRail.brs` (`Nav_Build`), `components/MainScene.brs` (`onNavChosen`), `components/LiveUi.brs` (`Live_OptionsSheet`) |

### REC-03 Scheduled and manual entry

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-03A–REC-03V | Missing | There is no recording scheduler or manual/keyword recording editor. Guide reminders do not schedule recordings. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/views/LiveWatch.brs` (`Watch_RemindKey`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-03KX Classic Schedule a Recording and its child editors

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-03KX1–REC-03KXB | Missing | There is no recording scheduler or manual/keyword recording editor. Guide reminders do not schedule recordings. | `components/LiveUi.brs` (`Live_OptionsSheet`), `components/views/LiveWatch.brs` (`Watch_RemindKey`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-04 Series, recurring and keyword rules

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-04A–REC-04O | Missing | There are no series, recurring or keyword recording rules, or retention and padding controls. | `components/LiveUi.brs` (`Live_OptionsSheet`, `Live_Sections`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-04X Episodes to Keep / Recordings to Keep

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-04X1–REC-04X6 | Missing | There are no series, recurring or keyword recording rules, or retention and padding controls. | `components/LiveUi.brs` (`Live_OptionsSheet`, `Live_Sections`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-04Y Start Recording Early

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-04Y1–REC-04Y8 | Missing | There are no series, recurring or keyword recording rules, or retention and padding controls. | `components/LiveUi.brs` (`Live_OptionsSheet`, `Live_Sections`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-04Z Keep Recording After

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-04Z1–REC-04ZA | Missing | There are no series, recurring or keyword recording rules, or retention and padding controls. | `components/LiveUi.brs` (`Live_OptionsSheet`, `Live_Sections`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-05 Recording actions, information, rename, delete and commercials

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-05A–REC-05O | Missing | No recording items, so there is no recording actions menu, information panel, rename or commercial scan. | `components/views/NavRail.brs` (`Nav_Build`), `components/LiveUi.brs` (`Live_OptionsSheet`) |

### REC-05X Information

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-05X1–REC-05XC | Missing | No recording items, so there is no recording actions menu, information panel, rename or commercial scan. | `components/views/NavRail.brs` (`Nav_Build`), `components/LiveUi.brs` (`Live_OptionsSheet`) |

### REC-05Y Rename recording

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-05Y1–REC-05Y4 | Missing | No recording items, so there is no recording actions menu, information panel, rename or commercial scan. | `components/views/NavRail.brs` (`Nav_Build`), `components/LiveUi.brs` (`Live_OptionsSheet`) |

### REC-06 Storage settings, folder and move dialogs

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06A–REC-06G | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06X Save Recordings To / drive location submenu

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06X1–REC-06XD | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06Y Choose a Folder

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06Y1–REC-06Y7 | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06Z Manual Network Folder setup

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06Z1–REC-06Z9 | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06N Network discovery

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06N1–REC-06N3 | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06L Network login

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06L1–REC-06L4 | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06S Shared folders

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06S1–REC-06S2 | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06F Browse network folders

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06F1–REC-06F3 | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |

### REC-06C Create network folder

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| REC-06C1–REC-06C3 | Missing | No recording destination, move, folder chooser or network storage setup for recordings. | `components/LiveUi.brs` (`Live_Sections`), `components/Settings.brs` (`Settings_Model`), `components/views/NavRail.brs` (`Nav_Build`) |
