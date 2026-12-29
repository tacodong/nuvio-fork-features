# Player — Web

NuvioWeb, branch `codex/preact-livetv-module` at `3b408323`. Paths are under `js/modules/livetv/`. Only the live player is compared so far; movies, episodes and past shows use the app's main player.

### PLAY-06 Live TV bar and input

| ID | Same, different or missing | How Web does it | Code |
|---|---|---|---|
| PLAY-06A | Same | Space also toggles. **Go live** appears when the picture is over 15 seconds behind | `livePlayback.js` |
| PLAY-06B | Same | Closes the player and opens TV Guide; G does the same. Opened from Sports, it returns to Sports | `live.js` |
| PLAY-06C | Different | A panel on the right with one group picker. Draws only the rows around the current channel | `live.js`: `ChannelList` |
| PLAY-06D | Different | From Sports, the list holds the game's channels. Elsewhere missing: the server doesn't list copies of a channel | `game.js` |
| PLAY-06E | Missing on purpose | The channel list has Recents and Favorites | `live.js` |
| PLAY-06F | Same | | `live.js` |
| PLAY-06G | Same | Up to 5 digits, 1.3 seconds or Enter; shows the name if the channel is in the current list | `liveKeys.js` |
| PLAY-06H | Missing on purpose | Past shows open in the main player, which has a seek bar | `view.js` |

Web also has buttons for channel up and down, volume, picture in picture and full screen, for a mouse and for touch. Up and Down change channel even after a bar button was clicked. The bar hides after 5 seconds.

### PLAY-07 Live TV More, tracks, sync and timers

| ID | Same, different or missing | How Web does it | Code |
|---|---|---|---|
| PLAY-07A, B, H | Missing on purpose | The web server doesn't record | |
| PLAY-07C, D, R, S | Same | Only tracks the stream carries. Audio is hidden when there is one track | `livePlayback.js` |
| PLAY-07E | Same | | `live.js` |
| PLAY-07F | Same | Opens in the main player | `live.js` |
| PLAY-07G | Missing on purpose | One stream per account | |
| PLAY-07I | Same | | `live.js` |
| PLAY-07J | Same | Also Backspace | `live.js` |
| PLAY-07K, T, U, V | Missing on purpose | Web doesn't shift a live stream's sound | |
| PLAY-07L | Different | Quality and frame rate are on the bar | `liveKeys.js`: `qualityTag` |
| PLAY-07M | Same | | `live.js` |
| PLAY-07N, O | Missing | Web reads Desktop's hidden channels and names but doesn't change them | |
| PLAY-07W, X | Different | See PLAY-06D and PLAY-06E | |

A stream the server ended because another device started watching isn't reopened by itself.

## Still to check

- Full screen, picture in picture, captions and extra audio tracks on real channels.
- Safari and iPhone.
