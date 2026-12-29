# Parental lock — Samsung and LG

Source `7314b70d` (1.12.0). A 4-digit Live TV PIN locks chosen groups and channels. There is no adult auto-lock, no login lock and no Change PIN, and locked channels still appear in All channels and search.

## Parental Controls

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LOCK-01 | Different | "Set Live TV PIN" in Live TV settings; exactly 4 digits. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`), `js/ui/screens/livetv/liveTvScreen.js` (`choosePin`) |
| SET-LOCK-02 | Missing | Remove the PIN, then set a new one. | |
| SET-LOCK-03, SET-LOCK-04 | Missing | No automatic adult lock and no playlist login lock. | |
| SET-LOCK-05 | Different | "Remove Live TV PIN" asks for the PIN; locks are remembered. No count shown. | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`), `js/livetv/data/liveTvLock.js` (`clearPin`) |

### PIN dialogs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-LOCK-06 | Different | On-screen keypad, "Choose a 4-digit Live TV PIN", then "Enter the new PIN again"; 4 digits submit by themselves. | `js/ui/screens/livetv/liveTvScreen.js` (`choosePin`), `js/ui/screens/livetv/liveTvPinPrompt.js` (`promptLiveTvPin`) |
| SET-LOCK-07, SET-LOCK-08 | Missing | No Change PIN or adult lock. | |
| SET-LOCK-09 | Different | "Enter PIN to remove parental controls"; a wrong PIN shows "Incorrect PIN. Try again in a moment." | `js/ui/screens/livetv/liveTvScreen.js` (`openLiveTvSettings`), `js/ui/screens/livetv/liveTvPinPrompt.js` (`promptLiveTvPin`) |
| SET-LOCK-10 | Missing | No login lock. | |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-LOCK-01 | Samsung and LG only | Single channels can be locked from channel options, as well as groups. | `js/ui/screens/livetv/liveTvScreen.js` (`openChannelOptions`) |
| L-LOCK-02 | Samsung and LG only | After three wrong PINs there is a growing wait of up to 30 seconds. | `js/livetv/data/liveTvLock.js` |
