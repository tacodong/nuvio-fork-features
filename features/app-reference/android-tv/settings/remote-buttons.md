# Remote buttons — Android TV

Open Settings → Live TV & extras → Watching → Remote buttons to read or change what individual remote button presses do on this TV. Back cancels a listening or editing sheet first, then returns to Live TV & extras. “What each button does on this TV. Pick where, then press OK on a button to change it.”

## Buttons and where they work

**Screenshot.** `tv-settings-remote-buttons.jpg`, `tv-settings-remote-find.jpg`, `tv-settings-remote-add.jpg`, `tv-settings-remote-action.jpg`, `tv-settings-remote-review.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-REMOTE-01 | Watching Live TV | — | **Initial tab** | Screen state | Always | Shows bindings while watching full-screen Live TV. | — |
| SET-REMOTE-02 | TV Guide | — | Select | Screen state | Always | Shows guide bindings. | — |
| SET-REMOTE-03 | Sports | — | Select | Screen state | Always | Shows Sports bindings. | — |
| SET-REMOTE-04 | Multi-view | — | Select | Screen state | Always | Shows Multi-view bindings. | — |
| SET-REMOTE-05 | Watching a movie | — | Select | Screen state | Always | Shows movie/episode playback bindings. | — |
| SET-REMOTE-06 | Find a button | — | Listen | — | Store loaded and not busy | Locates a physical button without changing its action. | This device only |
| SET-REMOTE-07 | Add another button | Colour, number and app buttons (Netflix, YouTube, music…) | Listen | Live TV preferences `remote_buttons_v1`, extra button | Store loaded and not busy | Adds an identified button without assigning an action. | Explicit device backup only |
| SET-REMOTE-08 | Undo last change | — | Undo | Live TV preferences `remote_buttons_v1` | Store exposes one undo | Reverts the last saved mutation. | Explicit device backup only |
| SET-REMOTE-09 | Press once | Normal, Fixed, Changed, or current action | **Original**; action from the active tab | Live TV preferences `remote_buttons_v1` | Editable button and store ready | Changes its tap action in that context. | Explicit device backup only |
| SET-REMOTE-10 | Press and hold | Normal, Fixed, Changed, or current action | **Original**; action from the active tab | Live TV preferences `remote_buttons_v1` | Editable button and store ready | Changes its hold action independently of the tap. | Explicit device backup only |
| SET-REMOTE-11 | Check buttons and shortcuts | — | Open | — | Under More | Lists empty presses and features without a shortcut. | — |
| SET-REMOTE-12 | Put all buttons back to normal | This removes the changes to button actions on this TV. Your extra buttons stay in the guide. Other settings are kept. | Open | — | Under More | Opens reset confirmation. | — |

The three column headings are Button, Press once, Press and hold; widths are 30%, 35%, 35%. Standard rows: Up, Down, Left, Right, OK, Back, Guide, Menu, Info, Rewind, Play/Pause, Fast Forward, Channel Up, Channel Down, followed by added buttons. Left/Right changes tab or moves between press cells; Up/Down changes row; OK opens an editable cell. Focusing a tab selects it. Home, power, sleep, wake, app switch, assistant and volume are not assignable; Back stays protected; arrows and select keys are protected in TV Guide, Sports and Multi-view, but not in full-screen Live TV or movies. A fixed cell does not open a picker. Original behavior can depend on the current host; the guide uses that host's current default list, not a universal remote preset.

Live TV examples: Left = channel browser, Right = programme info (hold 600 ms = last channel), Up/Down and Channel Up/Down tune, OK = controls (hold 550 ms = playback options), Menu = options, Info = info, playback media keys seek or toggle, Back = return. TV Guide: OK opens the current item (hold 550 ms = channel options), Menu and Info open options, Channel Up/Down page, Play/Pause returns to fullscreen, hold Back 500 ms returns to fullscreen, arrows navigate. Sports: OK shows game details; hold OK watches the game; hold Back 500 ms returns to fullscreen. Multi-view: OK or Menu opens the pane's channel picker; hold OK expands it. Movies: OK and Play/Pause toggle playback; dedicated Play and Pause stay distinct, Channel Up/Down change chapter, Left/Right/Rewind/Fast Forward seek, Up/Down show controls, Info shows stream information, Back returns.

**Code.** `remote/ui/RemoteButtonsSettings.kt` (`RemoteButtonsSettingsContent`, `RemoteScreenTab`, `PressCell`); `remote/RemoteCatalog.kt` (`standardButtons`, `isProtected`, `supportedActions`, defaults); `remote/host/RemoteHostDefaults.kt`; `remote/RemoteInputRouter.kt`; `remote/RemoteControlStore.kt`; `livetv/data/LiveTvPreferences.kt`.

## Listening, editing and resetting

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-REMOTE-13 | Cancel | — | Dismiss | — | Listening or editing sheet | Cancels the pending action or capture. | — |
| SET-REMOTE-14 | Add to your guide | — | Add | `remote_buttons_v1` | An unlisted button was found | Adds the identified button without rebinding it. | Explicit device backup only |
| SET-REMOTE-15 | Use on every screen where it works | Also sets this press on the other screens that have this action, unless that would leave a feature without a button. | **Off**; On | Draft | Action picker | Extends compatible changes to other contexts without removing their last shortcuts. | — |
| SET-REMOTE-16 | Put back to normal | Original action name or Original behavior | Restore | `remote_buttons_v1` | Action cell has changed | Removes the override. | Explicit device backup only |
| SET-REMOTE-17 | Action name | The action description; current and original markers where applicable | Select an action from the list below | `remote_buttons_v1` | Editable action picker | Applies directly unless a required shortcut would be lost. | Explicit device backup only |
| SET-REMOTE-18 | Rename this button | — | Open | — | Editable name for an added button | Opens Name this button. | — |
| SET-REMOTE-19 | Use a name you recognize | — | Text up to 48 characters; current label | Draft | Name this button | Edits the display name. | — |
| SET-REMOTE-20 | Save name | — | Save | `remote_buttons_v1` | Name is not blank and store not busy | Saves the trimmed label. | Explicit device backup only |
| SET-REMOTE-21 | Choose another button | — | Listen | Draft | Review lists a shortcut that would be lost | Captures a replacement physical button. | — |
| SET-REMOTE-22 | Keep it as it is | — | Dismiss | — | Change [button]? review sheet | Drops the pending override. | — |
| SET-REMOTE-23 | Save change | — | Confirm | `remote_buttons_v1` | Review without missing shortcuts | Applies the revised bindings. | Explicit device backup only |
| SET-REMOTE-24 | Save without those shortcuts | — | Confirm | `remote_buttons_v1` | Review leaves shortcuts unassigned | Applies changes despite those shortcut losses. | Explicit device backup only |
| SET-REMOTE-25 | Put all buttons back to normal | — | Confirm | `remote_buttons_v1` | Put all buttons back to normal? | Clears overridden actions but keeps extra buttons. | Explicit device backup only |


Find says “Press a button on your remote” / “See what the button does without changing your settings. Press Back to cancel.” After 12 seconds: “Still listening for a button. Your settings have not changed. Press Back to cancel.” A known button says “That is [button].” and focuses its tap cell; an unknown one asks “Add [button] to your guide?” / “This button is not in your guide yet. Add it to see its options. Its action will stay as it is until you choose and save a change.” Add says “Press the extra button once” / “Press it on your remote, not on the picture. Back cancels.” After 12 seconds: “Still listening. Press Back to cancel.” Status: “[button] added. Its action has not changed.” or “[button] is already in your guide.” Ambiguous: “This button sends more than one command. Try a different button, or Cancel.” Unsupported: “This button could not be identified. Try a different button, or Cancel.”

The 680 dp picker asks “What should [button] do?” and identifies press and context. The review asks “Change [button]?”, compares “Now” and “After saving”, and warns “These features will lose their button shortcut:”. Replacement capture says “Press another button for [action]”; the edited button itself and protected keys are rejected. Review notes “Arrows, OK and Back keep their usual controls in menus.” Rename shows “Enter a name for this button.” when blank. Reset confirmation repeats the reset message. Successful reset says “Button actions restored to their original settings.” Undo says “Last change undone.” A stale write says “The button settings changed while you were editing. Review them again before saving.” A failed write says “The change could not be saved. Your buttons have not changed. Try again.” A read failure says “Saved buttons could not be read. Original controls are active. Try reopening this guide.”

**Code.** `remote/ui/RemoteButtonsSettings.kt` (`startCapture`, `chooseAction`, `saveDraft`, `closePane`); `RemoteGuideOverlays.kt` (`RemoteGuideOverlays`, `RemoteFindConfirmation`); `remote/RemoteCatalog.kt` (`supportedActions`, `lostActions`); `remote/RemoteControlStore.kt` (`applyConfiguration`, `addButton`, `renameButton`, `reset`, `undo`).

## Check buttons and shortcuts

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-REMOTE-26 | Done | — | Close | — | First and last action in the check sheet | Dismisses the sheet; the upper Done receives initial focus. | — |
| SET-REMOTE-27 | [Button] · [press] | These presses on your checked buttons are set to do nothing in this screen. | Open edit | `remote_buttons_v1` on save | Buttons with nothing set; disabled during replacement capture | Opens the action picker for the selected unassigned press. | Explicit device backup only |
| SET-REMOTE-28 | [Feature name] | These features have no shortcut on your checked buttons. Add another button to check more of your remote. | Capture replacement | `remote_buttons_v1` on save | Features without a button shortcut; disabled during capture | Starts listening for a button that can perform the selected feature. | Explicit device backup only |
| SET-REMOTE-29 | Cancel | — | End capture | — | Listening for a replacement | Stops listening without closing the entire check sheet. | — |
| SET-REMOTE-30 | [Button] · [press] | These presses have not been changed. Their original behavior is kept. | Open edit | `remote_buttons_v1` on save | Original actions not described; disabled during capture | Opens the action picker for a confirmed press whose original effect the app cannot describe. | Explicit device backup only |

Only confirmed buttons count; displaying a standard button or restoring a configuration does not prove that the physical remote sends that key. “Buttons with nothing set” appears first and says “None of your checked button presses are set to do nothing.” when empty. “Features without a button shortcut” comes next and says “All described features have a shortcut on your checked buttons.” when empty. “Original actions not described” is omitted when none are unknown. Missing features follow the context’s supported action order. Starting replacement capture scrolls to its prompt and retries focusing Cancel every 80 ms after a frame until it succeeds or capture ends.

When returning from a sheet, the guide tries restoring the invoking action or the matching button cell up to 12 times, scrolling the corresponding row into view and waiting 60 ms between failures. If the cell cannot be focused, it tries Find a button. An app key intercepted by the TV reports “Your TV doesn't let apps use that button, so it keeps doing what it normally does.” on return. The rename field handles Down by going to Save name when valid and Cancel otherwise; Up on Save returns to the field. Review disables saving during replacement capture and displays “Saving…” during the write.

**Code.** `RemoteGuideChecks.kt` (`RemoteGuideChecks`); `RemoteGuideOverlays.kt` (review and rename branches); `RemoteButtonsSettings.kt` (focus restoration, `handleResume`).

### Action options by context

The numbers in the context column are positions among action choices, after the all-screens and restore rows. The picker initially focuses the effective action if it is offered, otherwise the first offered action. “Now” marks the effective action and “Original” marks a different default action. OK on the effective action leaves that press unchanged. Up/Down moves through choices and scrolling brings the focused row into view; Back cancels. All options below write `remote_buttons_v1` on a successful save. Automatic Setup Sync excludes these bindings; an explicit device backup can carry them and validates restored mappings. Contexts: Live = Watching Live TV; Guide = TV Guide; Movie = Watching a movie.

| ID | Choice | Description on screen | Context and position |
|---|---|---|---|
| SET-REMOTE-31 | Open the TV Guide | Open the guide to browse channels and their schedule. | Live 1 |
| SET-REMOTE-32 | Show your channel list | See other channels while the current channel keeps playing. Use Up or Down to choose a channel, then OK to watch it. | Live 2 |
| SET-REMOTE-33 | Open recent channels | Open your recently watched channels. TV Guide is highlighted. Press OK to open it over the playing channel, or move down to pick a recent channel. | Live 3 |
| SET-REMOTE-34 | Show channel information | Show a small banner with the channel and current programme while Live TV keeps playing. | Live 4 |
| SET-REMOTE-35 | Show playback controls | Show the play bar and the available playback controls. | Live 5; Movie 9 |
| SET-REMOTE-36 | Next channel | Move to the next channel in the current channel list. | Live 6 |
| SET-REMOTE-37 | Previous channel in the list | Move to the previous channel in the current channel list. | Live 7 |
| SET-REMOTE-38 | Return to the last channel watched | While watching a channel, use this button to return to the last channel you watched. | Live 8; Guide 7 |
| SET-REMOTE-39 | Look at the next channel | Show information about the next channel while the current channel keeps playing. Press OK to watch it. | Live 9 |
| SET-REMOTE-40 | Look at the previous channel | Show information about the previous channel while the current channel keeps playing. Press OK to watch it. | Live 10 |
| SET-REMOTE-41 | Play or pause | Pause what is playing, or resume it. Live TV needs pause / rewind to be available. | Live 11; Sports 4 |
| SET-REMOTE-42 | Open playback options | Open the menu for audio, subtitles, picture and playback options. | Live 12; Multi-view 4; Movie 10 |
| SET-REMOTE-43 | Choose audio | Open the available audio tracks for what is playing. | Live 13; Movie 11 |
| SET-REMOTE-44 | Choose subtitles | Open the available subtitles for what is playing. | Live 14; Movie 12 |
| SET-REMOTE-45 | Open Multi-view | Open Multi-view to watch more than one channel. | Live 15 |
| SET-REMOTE-46 | Skip back | Move back in the video when seeking is available. | Live 16; Movie 6 |
| SET-REMOTE-47 | Skip forward | Move forward in the video when seeking is available. | Live 17; Movie 7 |
| SET-REMOTE-48 | Go back | Return to the previous screen. | Live 18; Movie 13 |
| SET-REMOTE-49 | Open game panel | Show the live table, events, stats and line-ups over the live game while it keeps playing. | Live 19 |
| SET-REMOTE-50 | Add to / remove from Favorites | Add the channel to Favorites, or take it out if it's already there. In the guide, it's the highlighted channel. | Live 20; Guide 8 |
| SET-REMOTE-51 | Stop playback | Stop what's playing and leave the player. Unlike Back, nothing keeps playing in the guide's preview. | Live 21; Guide 9; Movie 14 |
| SET-REMOTE-52 | Do nothing | This press has no action in the selected screen. | Live 22; Guide 10; Sports 5; Multi-view 5; Movie 15 |
| SET-REMOTE-53 | Open the selected item | Use the arrows to choose an item, then use this button to open it. | Guide 1 |
| SET-REMOTE-54 | Open channel options | Show the available actions for the highlighted channel or game. | Guide 2 |
| SET-REMOTE-55 | Return to full screen | Expand the channel already playing in the preview. | Guide 3; Sports 3 |
| SET-REMOTE-56 | Search | Open search in this screen. | Guide 4 |
| SET-REMOTE-57 | Previous page | Move up through the channel list by a page. | Guide 5 |
| SET-REMOTE-58 | Next page | Move down through the channel list by a page. | Guide 6 |
| SET-REMOTE-59 | Show game details | Show the highlighted game, its channels and available actions. | Sports 1 |
| SET-REMOTE-60 | Watch the highlighted game | Start the highlighted game in the video preview, or return it to full screen. | Sports 2 |
| SET-REMOTE-61 | Change the selected channel | Open the channel picker for the selected picture in Multi-view. | Multi-view 1 |
| SET-REMOTE-62 | Watch the selected picture full screen | Expand the selected Multi-view picture to full screen. | Multi-view 2 |
| SET-REMOTE-63 | Switch sound to another picture | Move sound to the next picture in Multi-view. | Multi-view 3 |
| SET-REMOTE-64 | Play or pause | Pause the movie or episode, or resume it. | Movie 1 |
| SET-REMOTE-65 | Play | Start or resume the video. | Movie 2 |
| SET-REMOTE-66 | Pause | Pause the video. Live TV needs pause / rewind to be available. | Movie 3 |
| SET-REMOTE-67 | Next chapter | Go to the next chapter when the video has chapters. | Movie 4 |
| SET-REMOTE-68 | Previous chapter | Go to the previous chapter when the video has chapters. | Movie 5 |
| SET-REMOTE-69 | Show stream information | Show technical details about the video, audio and codecs in Nuvio’s built-in player. | Movie 8 |

**Code.** `RemoteCatalog.kt` (`supportedActions`); `RemoteGuideOverlays.kt` (action picker); `RemoteGuideText.kt` (`titleRes`, `helpRes`).

## Still to check

- SET-REMOTE-06–07, SET-REMOTE-28–30 — Check which hardware keys the TV intercepts before they reach capture and where focus returns after replacement on that remote.
