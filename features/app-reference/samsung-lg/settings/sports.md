# Sports settings — Samsung and LG

Source `7314b70d` (1.12.0). These settings open only from the gear in the Sports top bar, not from Settings → Live TV & extras, and are kept on the one TV: none of them syncs or is backed up. Several choices step in place with OK, Left or Right instead of opening a chooser, and there is no screen for turning Sports off or on.

## Your Teams

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SPORT-01 | Different | Shows the first four names then "…" (leagues as a count, followed names left out), not six and the remaining count. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-02 | Same | "Arrange My Sports" with the same description opens an up and down ordering dialog. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/mysports/mySportsEditor.js` (`openArrange`) |
| SET-SPORT-03 | Different | Named "Your Region". The default reads "[region] (this TV)" and OK steps to the next value. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |

## Watching

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SPORT-04 | Same | Hide Scores, off. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-05 | Different | Same choices and 30 second default, but stepped in place and still listed when Hide Scores is on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-06 | Different | Only Gradient and Split, default Gradient. Described as "The look of cards with two team crests". | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/sportsParts.js` (`matchCard`) |
| SET-SPORT-07 | Same | Score on the Info Bar, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-08 | Different | Same text and default, but listed even when Score on the Info Bar is off. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-09 | Different | On by default. The text says pins come from a game's page only, although the player has its own Pin with a separate list. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-10 | Different | Same name, opposite behaviour: the pop-up is for the game you are watching full screen, not other games. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/overlay/sportsPlayerOverlay.js` (`tick`) |
| SET-SPORT-11 | Same | Video Window in Sports, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-12, SET-SPORT-13, SET-SPORT-14 | Missing | No Simple game cards, Jump Between Cards or Point Spread. | - |
| SET-SPORT-15 | Different | Shown and saved, but nothing reads it: games none of your channels show are not left out. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): works like Android. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-16 | Different | Off by default; the text reads "Find channels in hidden Live TV groups. Hidden channels are still excluded." | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-17 | Same | Best Channel First, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-18 | Different | Off (default), Play immediately, "Check first". Described as "What happens when you open a live game's page"; OK steps through. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-19 | Different | 1 to 5, default 3, shown as bare numbers and described as "How many streams to check before playing". | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-20 | Different | No Channel Checks row. Only "Check channels automatically" On/Off inside Channel Order. | `js/ui/screens/sports/channels/channelDialogs.js` (`orderRows`) |

### Game Autoplay and Channel Checks

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SPORT-21, SET-SPORT-22 | Different | The choice exists but there is no chooser and no line describing it. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-23 | Different | Labelled "Check first", with no description. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-24, SET-SPORT-25 | Different | Covered by "Check channels automatically" Off and On in Channel Order; no descriptions or "Idle only". | `js/ui/screens/sports/channels/channelDialogs.js` (`orderRows`) |
| SET-SPORT-26 | Missing | No checking while video plays. | - |

## Reminders

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SPORT-27 | Same | Remind Me About My Teams, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-28 | Different | Same six values and 15 minute default, stepped in place with no "Remind me" chooser. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-29 | Same | Switch to the Game Automatically, off. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-30 | Different | "Scoring Alerts for My Teams", off. Followed leagues get no alerts and there is no final-score-only rule for basketball. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/livetv/sports/sportsAlerts.js` (`scoringAlerts`) |

## Channels

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SPORT-31 | Different | "Channel Order" is a Sports-only order (playlist and add-on, quality, groups), not the Live TV backup order, with no group-by choice. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/channels/channelDialogs.js` (`orderRows`) |
| SET-SPORT-32 | Different | Find Channels Again shows "Updating Sports…" and is never greyed out. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |
| SET-SPORT-33 | Different | Described as "Filter game channels by region or language". Offers only the regions and languages your channels carry. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/livetv/sports/sportsChannelRegion.js` (`regionChoicesFor`) |
| SET-SPORT-34 | Different | Opens the Channel Order dialog, where groups are added and moved one at a time; no tick list or channel counts. | `js/ui/screens/sports/channels/channelDialogs.js` (`groupPickerRows, orderRows`) |
| SET-SPORT-35 | Different | Shows a count, then a list of internal codes rather than names and channels. OK removes a line at once; no "Forget all fixes" there. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`showLinks, linkEntries`) |
| SET-SPORT-36 | Different | No count and always selectable. The confirm offers "Keep my fixes" and "Forget fixes", and also clears League Networks picks. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`) |

## Replays

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-SPORT-37 | Same | Show Highlights, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`rowsFor`) |
| SET-SPORT-38 | Same | Show Condensed Games, on. | `js/ui/screens/sports/mysports/mySportsSettings.js` (`sportsSettingsRows`), `js/ui/screens/sports/replays/sportsReplaysExtension.js` (`rowsFor`) |
