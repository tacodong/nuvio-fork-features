# Content & Discovery — Android TV

Open **Settings → Content & Discovery** to manage the sources that populate Home, Search and the stream picker. The heading subtitle is “Add-ons, plugins, catalogs, and discovery sources”. Back from a standalone management screen returns to this category and focuses its entry (Addons if the previous entry is unavailable); Back from Media servers returns to the Media servers row. Up/Down moves through visible rows, OK opens or changes the current item. Reorder handles use Up/Down while moving, OK to place, and Back to cancel the move instead of leaving the screen. **Screenshot.** `tv-settings-content-discovery.jpg`

## Sources

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-01 | Addons | Install, remove, and order your add-ons | Open | — | Always | Opens the installed add-on list. | — |
| SET-CONT-02 | Media servers | Connect Jellyfin, Emby, Plex or Silo to browse and play your own library. | Open | — | Always | Opens the media-server list. | — |
| SET-CONT-03 | Plugins | Manage repositories and stream providers | Open | — | Advanced, and plugins enabled in the build | Opens local scraper repository management. | — |

## Home

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-04 | Reorder home catalogs | Controls catalog and collection row order on Home (Classic + Modern + Grid) | Open | — | Advanced and add-on management is not read-only | Opens the Home catalog order editor. | — |
| SET-CONT-05 | Collections | Group catalogs into folders on your home screen | Open | — | Advanced | Opens the collections manager. | — |

**Code.** `ui/screens/settings/ContentDiscoverySettingsContent.kt` → `ContentDiscoverySettingsContent`, `ContentDiscoveryHub`; `SettingsScreen.kt` → content-discovery dispatch and permission gates.

## Addons

Add-ons are manifest-based services that can provide catalogs, details, subtitles and streams. **Installed** shows a loading indicator until the first list is available, or “No addons installed. Add one to get started.” when empty. Inherited primary-profile add-ons display “Using primary profile's addons and can't be changed”.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-06 | Install addon | URL field; example URL as placeholder | **Empty**, entered manifest URL; Install | `addon_preferences` · `installed_addon_urls_ordered`, `addon_user_set_names` | Writable add-on configuration | Fetches and installs a manifest, then exposes its supported resources. | Account |
| SET-CONT-07 | Manage from phone | “Scan a QR code to manage addons, catalogs, and collections from your phone”; profiles using the primary profile's add-ons see “Scan a QR code to manage collections from your phone” | Open QR | Same stores as edited controls | Always on Addons | Opens a temporary phone editor whose allowed actions depend on the profile and experience mode, as listed below. | Same as the individual edits |
| SET-CONT-08 | Refresh Addons | Pull latest addon changes for current profile | Refresh | — | When add-on sync applies | Pulls the latest add-ons and shows “Addons refreshed just now” after activation. | Account |
| SET-CONT-09 | Reorder | Add-on name, catalog count and media types | **Manifest list order before edits**; reorder installed entries | `addon_preferences` · `installed_addon_urls_ordered` | Writable installed list | Changes add-on ordering and inherited catalog order. | Account |
| SET-CONT-10 | Enable [add-on] | “Disabled” badge while off | Off, **On** | `addon_preferences` · `installed_addon_enabled_states` | Writable installed add-on | Removes or restores the add-on's contributions without uninstalling the manifest. | Account |
| SET-CONT-11 | Delete | Trash button | No; Yes after confirmation | `addon_preferences` · installed list and per-add-on state | Writable installed add-on | Removes the manifest and its contributions. | Account |
| SET-CONT-12 | Built-in Usenet | Built-in source description; custom name if set | **Off**, On (first-use acknowledgement) | Usenet source configuration · `enabled`, `firstUseAccepted` | Built-in source listed and writable | Enables the built-in Usenet source without installing a manifest. | Live TV setup sync / Drive backup |

The install field opens the TV keyboard. Submitting trims the entry, converts `stremio://` to HTTPS, requires `http://` or `https://`, and removes a trailing `/manifest.json` and trailing slashes before fetching. Blank says “Enter a valid addon URL”; a different scheme says “Addon URL must start with http or https”. The disabled button reads “Installing” during the request and success reads “Installed [name]”. The installed URL list does not need duplicate rows for the same normalized add-on.

A tracking add-on that still needs consent opens **Tracking addon** before installation. It says: “[addon] is a tracking addon. Nuvio will send it your activity: what you play, pause and stop with the playback position, what you add to or remove from your library, and what you mark as watched or unwatched. This data leaves Nuvio and is handled by the addon's developer and the service it connects to.” The checkbox starts unchecked and focused. This consent also applies to a phone edit that adds a tracking add-on. See `ui/components/TrackingAddonConsentDialog.kt`.

A secondary profile that uses the primary profile's add-ons cannot install, remove or reorder them; its phone editor permits collections only. An independently managed profile in Essential can install or remove add-ons in the phone editor, but not change catalog order or collections there. Advanced with independent add-ons offers the full editor. The collections-only QR says “Scan with your phone to manage collections”; the other modes on the Addons screen say “Scan with your phone to manage addons, catalogs, and collections”. The QR appears above the local address, with **Close** initially focused. If startup is unavailable the screen reports “Connect to Wi-Fi or Ethernet to use this feature” or “Could not start server. All ports in use.”

**Confirm addon & catalog changes** says “The following changes were made from your phone:” and shows applicable sections in this order: **Added:** (with `+` names), **Removed:** (with `−` names), “Catalog order was changed”, **Catalogs disabled on Home:**, **Catalogs enabled on Home:**, **Home rows added**, **Home rows removed**, “Home row settings changed”, then “Collections updated” and “[count] collection(s) will replace current collections”. It falls back to an add-on URL only if no name is available. With no differences it says “No visible changes detected”. Below the scrollable summary, “Total addons: [count]” precedes “Total catalogs: [count]”. **Confirm** is focused on entry. When applying, a spinner replaces the button row. A proposal that needs tracking consent pauses there for the checkbox dialog; accepting it resumes the same proposal.

| ID | Control | Shown or enabled when | OK action |
|---|---|---|---|
| SET-CONT-200 | I agree to share my watch activity and library with this addon | Tracking addon dialog, initially unchecked and focused | Toggles acknowledgement. |
| SET-CONT-201 | Cancel | Tracking addon dialog; first footer button | Dismisses without granting consent; Back does the same. For a phone edit this returns to the proposal. |
| SET-CONT-202 | Install | Tracking addon dialog; second button, enabled only when checked | Grants consent and continues installation or the phone proposal. |
| SET-CONT-203 | Close | QR overlay; focused unless a proposal takes focus | Stops the phone editor and returns from the QR. Back does the same. |
| SET-CONT-204 | Reject | Phone proposal when not applying; first button | Discards the current proposal. Back invokes rejection as well. |
| SET-CONT-205 | Confirm | Phone proposal when not applying; second button and initial focus | Applies the proposal after any required consent. |
| SET-CONT-206 | No | Delete addon?; first button | Dismisses without deleting. |
| SET-CONT-207 | Yes | Delete addon?; second button | Deletes and restores focus to a surviving row if there is one. |

**Delete addon?** says “Are you sure you want to delete it?”

**Code.** `ui/screens/addon/AddonManagerScreen.kt` → `AddonManagerScreen`, `AddonCardContent`, `QrCodeOverlay`, `ConfirmAddonChangesDialog`; `AddonManagerViewModel.kt` → `installAddon`, `normalizeAddonUrl`, `moveAddonDuringDrag`, `webConfigMode`; `data/local/AddonPreferences.kt`; `data/repository/AddonRepositoryImpl.kt`; `ui/screens/home/HomeViewModelCatalogPipeline.kt`.

## Media servers

The **Servers** section lists each connection as its display name, provider and user, with “Disabled”, “Sign in again” or “Server unavailable” appended to report status. Empty state: “No servers connected yet.” **Add server** offers these entries in provider order. Back from a server's detail returns to the list; Back from sign-in cancels the active request.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-13 | Jellyfin | Sign in with your server address and Jellyfin user. | Add connection | Media-server connection | Add server | Signs in to Jellyfin. | Account (server sync) |
| SET-CONT-14 | Emby | Sign in with your server address and Emby user. | Add connection | Media-server connection | Add server | Signs in to Emby. | Account (server sync) |
| SET-CONT-15 | Plex | Sign in with a code at plex.tv/link. | Add connection | Media-server connection | Add server | Links a Plex account and chooses a server/user. | Account (server sync) |
| SET-CONT-16 | Silo | Sign in with a code or your Silo account. | Add connection | Media-server connection | Add server | Connects a Silo account and selects its profile. | Account (server sync) |

**Jellyfin / Emby:** **Sign in to [provider]** says “Enter your server address and the [provider] user to sign in with. Your password is only used to sign in.” Fields: **Server address**, **Username**, **Password** (masked). **Connect** submits; “Connecting…” while running. Errors: “Enter a valid server address.”, “Incorrect username or password.”, “Could not reach the server.”, “[provider] [version] or later is required.”, “This user does not have access.”, “Could not connect to the server.” A password is not stored as a playback credential.

**Plex:** “Link this TV to your Plex account. Your Plex password is never entered here.” First “Getting a code…”, then “On your phone or computer, open [address], sign in to Plex and enter this code.”, the code, and “Waiting for the code to be entered…”. “This code has expired.” exposes **New code**. On approval: **Choose a server**, “Signed in to Plex as [user].”, “Finding your servers…” and “Checking how each server can be reached…”. “No Plex Media Server is available to this account.” if none. Each server reports “Your server” or “Shared with you” and “Home network”, “Internet”, “Plex Relay” (“Plex Relay limits video quality”) or “Offline” (“Not reachable from this TV”). **Choose a Plex Home user** asks “Who is watching on [server]?”; user rows can indicate “Admin”, “Managed user” and “PIN”. A locked user opens **PIN for [user]** with field **PIN**; wrong entry reads “Wrong PIN. Try again.”, progress “Signing in…”.

**Silo:** “Enter the address you open Silo at in a browser.” Submit the address; “Looking for Silo…”. Code flow says “Approve this TV on [server] from your phone or computer.” and “Scan the code, or open this address on a signed-in device and enter the code.” Pending: “Waiting for approval…”. Other messages ask for **New code**, show “This sign-in was declined.”, or “This server doesn't offer sign-in with a code.” **Use password** switches to a username/password form, **Use a code** returns to approval. Password messages: “Sign in with your [server] account.”, “Change your temporary password in Silo's web app first, then sign in again.”, “This server has password sign-in turned off. Use a code instead.”, “Too many attempts. Wait a moment and try again.” An invalid service gives “No Silo server answered at this address.” **Who's watching?** lists the profiles; child profiles display “Kids”.

#### Sign-in fields and actions

The sign-in dialog title stays **Sign in to [provider]** until the specific server, user or PIN steps described above. Each form starts with saved address or user where supplied for reauthentication, never with a saved password. OK activates the focused action; use Left/Right between footer buttons and Up/Down between editable fields or choice rows.

| ID | Control | Shown or enabled when | Action |
|---|---|---|---|
| SET-CONT-212 | Server address | Jellyfin or Emby sign-in, first field | Edits the address shown to the sign-in request. |
| SET-CONT-213 | Username | Jellyfin or Emby sign-in, second field | Edits the username. |
| SET-CONT-214 | Password | Jellyfin or Emby sign-in, third field | Edits the masked password. Keyboard Done submits when Connect is enabled. |
| SET-CONT-215 | Cancel | Jellyfin or Emby, first button; disabled during connection | Dismisses without adding the server. |
| SET-CONT-216 | Connect | Jellyfin or Emby, second button; requires address and username and no active connection attempt | Signs in. Changes to “Connecting…” while working. Blank password is allowed through to the provider. |
| SET-CONT-217 | Cancel | Plex code step, server list, or failed step | Closes the Plex flow. |
| SET-CONT-218 | New code | Plex code step, expired; after Cancel | Requests a new link code. |
| SET-CONT-219 | Retry | Plex failed step; after Cancel | Restarts at code request. |
| SET-CONT-220 | [Plex server name] | Server list; disabled while discovering or busy and for Offline servers | Chooses the route to that server. |
| SET-CONT-221 | [Plex Home user] | User list; disabled while busy | Chooses the user, opening PIN entry if locked. |
| SET-CONT-222 | Back | Plex user list; disabled while busy | Returns to the server list. |
| SET-CONT-223 | Server address | Silo address step; “https://silo.example.com” placeholder | Edits the Silo address. |
| SET-CONT-224 | Cancel | Silo address step, first button; disabled while looking | Dismisses address entry without connecting. |
| SET-CONT-225 | Connect | Silo address step, second button; requires nonblank address and no active lookup | Looks for Silo at the entered address. |
| SET-CONT-226 | Cancel | Silo code step, first button | Cancels approval and exits. |
| SET-CONT-227 | Use password | Silo code step, after Cancel, if the server allows password sign-in | Goes to password sign-in. |
| SET-CONT-228 | New code | Silo code step, last button if code sign-in is available and the prior code was denied or expired | Requests another code. |
| SET-CONT-229 | Username | Silo password step; first field | Enters the account username. |
| SET-CONT-230 | Password | Silo password step; masked second field | Enters the password. Keyboard Done submits when Connect is enabled. |
| SET-CONT-231 | Use a code | Silo password step, first action when code sign-in is available; disabled while busy | Returns to code approval. |
| SET-CONT-232 | Back | Silo password step, first action when code sign-in is unavailable; disabled while busy | Returns to the address step. |
| SET-CONT-233 | Connect | Silo password step, second action; requires nonblank username, nonempty password and no active attempt | Signs in with password; reads “Connecting…” while busy. |
| SET-CONT-234 | [Silo profile name] | Profile step; disabled while busy | Chooses the profile, opening PIN entry if locked. |
| SET-CONT-235 | Cancel | Silo profile step; disabled while busy | Cancels Silo sign-in. |
| SET-CONT-236 | Cancel | Silo failed step; first button | Closes the sign-in flow. |
| SET-CONT-237 | Retry | Silo failed step; second button | Returns to the address step. |
| SET-CONT-238 | PIN | Plex or Silo PIN step | Masked numeric field. Other characters are discarded. Plex takes at most 4 digits; Silo takes at most 8. Wrong PIN clears the field. |
| SET-CONT-239 | Back | Plex or multi-profile Silo PIN, first action; disabled while busy | Returns to the user or profile list. |
| SET-CONT-240 | Cancel | Silo PIN for the only profile, first action; disabled while busy | Exits sign-in. |
| SET-CONT-241 | Connect | PIN, second action; requires a nonempty PIN and no active attempt | Submits the PIN. Keyboard Done does the same. Label changes to “Connecting…” while busy. |

**Code.** `ServerSignInDialog.kt`, `ServerSignInSteps.kt` → `ServerSignInCode`, `ServerSignInPin`; `PlexSignInDialog.kt`, `PlexSignInFlow.kt`; `SiloSignInDialog.kt`, `SiloSignInFlow.kt`.

### Server details

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-17 | Enabled | Show this server in Home, search, and stream results. | Off, **On** | Connection · `enabled` | Always | Includes or hides its contributions in Home, Search, and the stream picker. | Account |
| SET-CONT-18 | Use addon metadata | Titles open with your addons' details and sync like any other catalog title, with playback and watched marks still sent to [provider]. Some titles may not match or play if your addons number or identify them differently. | **Off**, On | Connection · `use_catalog_metadata` | Provider supports external ID lookup; enabled when server enabled | Replaces server-native details with add-on title metadata if matched. | Account |
| SET-CONT-19 | Import watch progress | Add titles you're watching in [provider] to Continue watching, along with its watched marks. Playback resumes from [provider] either way. | **Off**, On | Connection · `import_watch_state` | Provider supports reading user state; enabled when server enabled | Adds remote history to Continue Watching. | Account |
| SET-CONT-20 | [Library name] | — | Off, selected | Connection · library `selected` | Library exists; enabled when server enabled | Includes that library in home rows, Search and stream results. | Account |
| SET-CONT-21 | Refresh libraries | “…” while refreshing | Refresh | Connection · `libraries` | Server enabled and no refresh active | Retrieves the current libraries. | Account |
| SET-CONT-22 | Sign in again | — | Open provider sign-in | Media-server credential | Known provider | Replaces the credential for an existing connection. | Account |
| SET-CONT-23 | Remove server | — | Cancel; Remove server | Media-server connection | Always on details | Disconnects and removes this entry. | Account |

**Libraries** says “Selected libraries appear in home rows, search, and stream results.” or “No movie or series libraries are available to this user.” **Remove this server?** says “This signs you out of [name] on this device. You can add it back anytime.” **Cancel** and Back leave the entry, **Remove server** removes it and returns to the list.

**Code.** `ui/screens/settings/MediaServersSettingsScreen.kt` → `MediaServersSettingsContent`, `ServerSignInRoute`; `MediaServerSettingsScreen.kt` → `MediaServerSettingsContent`; provider sign-in dialogs; `data/mediaserver/ServerModels.kt`, `ServerSync.kt`; `core/sync/MediaServerSyncService.kt`.

## Plugins

Plugins are local stream providers installed from repositories. Read-only inherited profiles show “Using primary profile's plugins and can't be changed”. The repository count comes before the provider count; provider rows identify the version and supported types. Test output shows at most three sample results, then the remainder count.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-24 | Enable plugin providers globally | Use plugin providers during stream discovery | Off, **On** | `PluginDataStore` · `plugins_enabled` | Writable Plugins page | Adds or removes plugin results from stream discovery without uninstalling repositories. | This device only |
| SET-CONT-25 | Group plugin providers by repository | In Streams, show one provider per repository instead of one per source | **Off**, On | `PluginDataStore` · `group_streams_by_repository` | Writable Plugins page | Combines provider headings by repository in the stream list. | Account |
| SET-CONT-26 | Add Repository | URL or short code field | **Empty**, URL or short code; Add icon | `PluginDataStore` · `repositories`, `scrapers` | Writable | Downloads the repository manifest and lists its providers. | This device only |
| SET-CONT-27 | Manage from phone | Scan a QR code to add or remove repositories from your phone | Open QR | Same repository and scraper keys | Writable | Proposes repository edits from a local phone page. | This device only |
| SET-CONT-28 | Refresh | Repository row refresh icon | Refresh | `PluginDataStore` · repository and scraper metadata | Writable repository | Updates the manifest; success “Repository refreshed”, failure “Failed to refresh: [error]”. | This device only |
| SET-CONT-29 | Remove | Repository row remove icon | No; Yes after confirmation | `PluginDataStore` · repository and scraper records | Writable repository | Removes the repository and its providers. | This device only |
| SET-CONT-30 | Test | Provider row test icon | Run | — | Installed provider with visible test action | Exercises the provider and shows results and diagnostics without starting playback. | — |
| SET-CONT-31 | Enable [provider] | Provider row switch | Off, On | `PluginDataStore` · `scrapers` | Writable installed provider | Includes that provider in discovery; risky providers ask for consent before enabling. | This device only |

The phone overlay says “Scan with your phone to manage repositories”; **Close** exits. **Confirm repository changes** says “The following changes were made from your phone:”, then **Added:**, **Removed:** as applicable, or “No changes detected”, followed by “Total repositories: N”. **Reject** discards and **Confirm** saves. **Delete repository?** says “Are you sure you want to delete it?”; **No** cancels, **Yes** removes. **Enable provider?** asks “[provider] is known to cause crashes on some content. Enable anyway?”; **Cancel** does not enable, **Enable** enables it.

**Code.** `ui/screens/plugin/PluginScreen.kt` → `PluginScreenContent`, `RepositoryCard`, `ScraperCard`, `ConfirmRepoChangesDialog`, `ConfirmScraperEnableDialog`; `PluginViewModel.kt`; `data/local/PluginDataStore.kt`; stream discovery in `ui/screens/stream/StreamScreenViewModel.kt`.

## Reorder Home Catalogs

“This controls catalog row order on Home (Classic + Modern + Grid).” With no rows: “No home catalogs available yet.” Pinned collections say “Pinned to top”; attempting to move one says “Remove pin to top from collection to move”. Disabled rows say “Disabled on Home”; an enabled Live TV/Sports/On Demand row without results says “Nothing to show right now – hidden on Home”.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-32 | Follow addons order | Catalogs follow addon manifest order. Collections can still be moved between addons. | **Off**, On | `layout_settings` · `follow_addons_order` | Not moving a row | Groups catalogs according to add-on order rather than a manually mixed list. | Account |
| SET-CONT-33 | Add a row | Live TV channels, Sports games or On Demand titles | Open row picker | Live TV Home-row definitions | Header | Adds a generated content row at the top of Home. | Live TV setup sync / Drive backup |
| SET-CONT-34 | Playlist name in row titles | Live TV and On Demand rows from a playlist's group show which playlist it is. | Off, **On** | Live TV preferences · `home_row_playlist_names` | Header | Qualifies row names with the playlist name. | Live TV setup sync / Drive backup |
| SET-CONT-35 | Edit | — | Open row options | Live TV Home-row definitions | Existing generated row; not moving | Changes the row options rather than the underlying playlist. | Live TV setup sync / Drive backup |
| SET-CONT-36 | Enable [catalog] | Catalog name, source and media type | Off, **On** | `layout_settings` · `disabled_home_catalog_keys` | Catalog/collection/live row; not moving another row | Hides or restores an individual row on Home. | Account (catalog order sync) |
| SET-CONT-37 | Reorder | — | OK to pick up, Up/Down to move, OK to drop | `layout_settings` · `home_catalog_order_keys` | Movable row; pinned items cannot move | Changes the position of the row on Home. | Account (catalog order sync) |

**Add a row** says “It goes at the top of Home. Move it from this list like any other row.” and “Pick what the row shows.” Choices in groups:

| ID | Choice | Result |
|---|---|---|
| SET-CONT-38 | Favorites | Your favorite channels with what's on now. |
| SET-CONT-39 | Recently watched | The channels you watched last, newest first. |
| SET-CONT-40 | A playlist group | Opens “Pick a playlist group”. |
| SET-CONT-41 | One of your custom groups | Opens “Pick one of your groups”. |
| SET-CONT-42 | Live now: all sports | Games on now then games starting soon; upcoming games when none are live. |
| SET-CONT-43 | Live now: one league or sport | Opens “Pick a sport or league”, with Sports and Leagues groups. |
| SET-CONT-44 | A movie or series category | Opens “Pick a category”; if none, “No On Demand categories yet. Turn on On Demand for a playlist in Settings → Live TV & extras → Channels & playlists, or show some groups in Manage VOD Groups.” |
| SET-CONT-45 | Recently added | Opens Recently Added Movies and Recently Added Series. |
| SET-CONT-79 | Continue Watching On Demand | Movies and episodes you started, last watched first. |
| SET-CONT-80 | Downloaded | Movies and shows you've downloaded, newest first. |
| SET-CONT-81 | Recordings | Shows you've recorded from Live TV, newest first. |

**Card shape** is the last step for every choice. It says “How this row's cards look. You can change it later in the row's options.” There is no save before choosing the shape. The suggested choice is focused and marked “Recommended”. Back from shape returns to the source picker; Back from the picker restores the originating option; Back from the first list closes.

| ID | Choice | Description on screen | When recommended |
|---|---|---|---|
| SET-CONT-82 | Landscape | Wide cards: best for sports (tennis, golf, boxing and more) and channels | Sports rows |
| SET-CONT-83 | Portrait | Tall cards, like movie posters | Never |
| SET-CONT-84 | Same as your Home layout | Matches the rest of your Home rows | All other rows |

**Edit** opens a centered 640 dp dialog titled with the row's current name and the subtitle “Live TV row”, “Sports row”, “On Demand row” or “Saved row”. Row name receives focus in a 460 dp scrolling list. Up/Down moves; OK opens a nested choice or changes a switch. Changes save immediately; Back closes the nested picker or the dialog. The entries below are in screen order; storage is Live TV preferences under `home_live_rows`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-85 | Row name | — | **Group or source name**, custom text | `title` | All generated rows | Opens a text editor with “Leave empty for the group's own name” and **Save**; a blank override returns to the original name. | Live TV setup sync / Drive backup |
| SET-CONT-86 | Channels from | — | Favorites, Recently watched, available playlist and custom groups | `source` | Live TV row | Changes the group of channels without adding another row. | Live TV setup sync / Drive backup |
| SET-CONT-87 | Sports & leagues | — | Live now: all sports, available sports and leagues | `source` | Sports row | Selects which competitions supply cards. | Live TV setup sync / Drive backup |
| SET-CONT-88 | Titles from | — | Recently Added Movies, Recently Added Series, Continue Watching On Demand, available categories | `source` | On Demand row | Changes which set of films and series supplies cards. | Live TV setup sync / Drive backup |
| SET-CONT-89 | Show games starting soon | After the live games, games starting in the next half hour | Off, **On** | `startingSoon` | Sports row | Lists games starting in the next 30 minutes after live games. | Live TV setup sync / Drive backup |
| SET-CONT-90 | Pressing OK | Hold OK to play the game straight away; or Hold OK for the game page | **Opens the game page**, Plays the game | `playsGame` | Sports row | Swaps the short- and long-OK actions on a game card. | Live TV setup sync / Drive backup |
| SET-CONT-91 | Order | — | **Same as the guide**, Channel number, Ending soonest | `sort` | Live TV row | Orders channel cards by group order, channel number or when the current programme ends. | Live TV setup sync / Drive backup |
| SET-CONT-92 | Show what's on next | — | **Off**, On | `showNext` | Live TV row | Adds the next programme under the current one. | Live TV setup sync / Drive backup |
| SET-CONT-93 | Show Channel Numbers | — | Off, **On** | `showNumber` | Live TV row | Shows channel numbers on cards. | Live TV setup sync / Drive backup |
| SET-CONT-94 | Hide channels with no guide | Leaves out channels showing “No information” | **Off**, On | `hidePlaceholders` | Live TV row | Filters cards that lack programme information. | Live TV setup sync / Drive backup |
| SET-CONT-95 | Pressing OK | — | **Plays full screen**, Opens the guide | `opensGuide` | Live TV row | Opens playback directly or selects the matching channel in the guide. | Live TV setup sync / Drive backup |
| SET-CONT-96 | Card shape | — | Same as your Home layout, Portrait, Landscape; initial shape chosen during Add a row | `shape` | All generated rows | Changes the shape of cards in the row. | Live TV setup sync / Drive backup |
| SET-CONT-97 | Remove this row | — | Remove immediately | `home_live_rows` | All generated rows | Removes the row and closes the options dialog; it does not remove any content. | Live TV setup sync / Drive backup |

The older per-row card limit is not a rendered control. Loading an older row ignores its saved limit; the row shows all items.

**Code.** `ui/screens/addon/CatalogOrderScreen.kt` → `CatalogOrderScreen`, `CatalogOrderHeader`, `CatalogOrderCard`; `CatalogOrderViewModel.kt`; `data/local/LayoutPreferenceDataStore.kt`; `core/sync/HomeCatalogSettingsSyncService.kt`; `livetv/home/` → `AddHomeRowDialog`, `HomeRowOptionsDialog`, `HomeRowsSetupViewModel`; `ui/screens/home/HomeViewModelCatalogPipeline.kt`.

## Collections

Collection rows bring folders of catalogs onto Home. The empty state says “No collections yet. Create one to organize your catalogs.” The manager offers these controls above the list; each row has reorder, edit and delete icons.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-46 | Export File | “Export failed” if the write fails | Export | Downloads · collection JSON | Android 10+ and at least one collection | Writes the collection definitions to a file. | This device only (export file) |
| SET-CONT-47 | Import | — | Paste, File, URL | `CollectionsDataStore` · `collections_json` | Collection manager | Adds collections from validated JSON. | Account |
| SET-CONT-48 | New Collection | — | Open editor | `CollectionsDataStore` · `collections_json` | Collection manager | Starts a new Home collection row. | Account |
| SET-CONT-49 | Reorder | — | Move vertically; OK to place | `CollectionsDataStore` · collection order | Existing collection | Moves the collection in display order. | Account |
| SET-CONT-50 | Edit | — | Open editor | `CollectionsDataStore` · collection entry | Existing collection | Changes the selected collection. | Account |
| SET-CONT-51 | Delete | — | Cancel; Delete | `CollectionsDataStore` · collection entry | Existing collection | Removes that collection and its folders. | Account |

**Delete Collection?**: “This will permanently delete "[title]". This cannot be undone.” Buttons **Cancel**, **Delete**. **Import Collections** says “Import collections from JSON. Catalogs from addons you don't have installed will show a warning.” Cancel is in the heading; the three mode buttons are beneath the description. Up/Down moves between groups; Left/Right stays within the mode or paste-action row. Back or Cancel returns without importing.

| ID | Control | Shown when | Action or text |
|---|---|---|---|
| SET-CONT-98 | Cancel | Always | Returns to Collections without importing. |
| SET-CONT-99 | Paste JSON | Always; initially selected | Shows clipboard, manual input, and validation. |
| SET-CONT-100 | From File | Always | Shows “Reads nuvio-collections.json from the Downloads folder.” |
| SET-CONT-101 | From URL | Always | Shows a URL field and fetch action. |
| SET-CONT-102 | Paste from Clipboard | Paste JSON | Copies clipboard text into the JSON draft. |
| SET-CONT-103 | Validate | Paste JSON with nonblank text | Checks the draft without importing. |
| SET-CONT-104 | Paste collections JSON here… | Paste JSON with empty input | Placeholder for the editable JSON text. |
| SET-CONT-105 | Load File | From File | Loads the named Downloads file; displays “File loaded ([count] characters)” on read. |
| SET-CONT-106 | Fetch URL | From URL | Loads the entered address; while loading the label changes to “Fetching…”. |
| SET-CONT-107 | Confirm Import | Validated input | Saves the imported collections. The success panel reads “Valid JSON” and “[count] collection(s), [count] folder(s)”. |

Empty input: “Empty input” or, when submitting the empty paste action, “Paste a collections JSON to import”. No payload to confirm: “No data to import”. General failure: “Invalid format or empty collections”. Missing file: “File not found in Downloads.\nExport collections first to create it.” IO and request errors prepend “Failed to read file:”, “Failed to fetch: HTTP” or “Failed to fetch URL:” to the error. The validator reports:

- “Invalid format: expected an array”; “Empty array: no collections found”; “JSON parse error: [error]”.
- “Collection [index]: missing or invalid \"id\"”; “Collection \"[name]\": missing or invalid \"title\"”; “Collection \"[name]\": \"folders\" must be an array”.
- “Collection \"[name]\", folder [index]: invalid format” or “missing \"id\"”. With a folder name it instead reports “Collection \"[name]\", folder \"[folder]\": missing \"title\"”, “\"sources\" must be an array”, or “invalid tileShape \"[value]\"”.
- For a source the prefix is “Collection \"[name]\", folder \"[folder]\", source [index]:” followed by “invalid format”, “missing required fields”, “missing TMDB source type”, or “missing Trakt list ID”.

### Collection editor

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-52 | Row Title | Collection name | **Empty** for new collection; text | `collections_json` · `title` | Editor | Names the Home row. | Account |
| SET-CONT-53 | Backdrop Image | Backdrop image URL (optional) | **Empty** or URL | `collections_json` · collection backdrop | Editor | Uses the supplied row image. | Account |
| SET-CONT-54 | Pin Above Catalogs | Show this collection above all regular home catalogs. Multiple pinned collections follow collection creation order. | **Off**, On | `collections_json` · `pinToTop` | Editor | Moves it above normal catalog rows. | Account |
| SET-CONT-55 | Focus Glow | Use the native TV glow on this collection's home-screen custom catalog cards | Off, **On** | `collections_json` · `focusGlowEnabled` | Editor | Draws the TV focus glow on collection cards. | Account |
| SET-CONT-56 | View Mode | — | **Tabs**, Rows, Follow Home Layout | `collections_json` · `viewMode` | Editor | Chooses a tabbed grid, rows, or the current Home presentation. | Account |
| SET-CONT-57 | Show "All" Tab | Combine all catalogs into one tab | Off, **On** | `collections_json` · `showAllTab` | Tabbed view | Adds a combined tab ahead of individual sources. | Account |
| SET-CONT-58 | Add Folder | — | Open folder editor | `collections_json` · `folders` | Editor | Adds another folder tile to the collection. | Account |
| SET-CONT-59 | Reorder folder | — | Up/Down, OK to place | `collections_json` · folder order | Existing folder | Moves the folder tile within the collection. | Account |
| SET-CONT-60 | Edit folder | — | Open | `collections_json` · folder | Existing folder | Edits the selected tile and its sources. | Account |
| SET-CONT-61 | Delete folder | — | Cancel; Delete | `collections_json` · folder | Existing folder | Removes the folder once confirmed. | Account |
| SET-CONT-62 | Save | — | Save | `collections_json` | Valid draft | Commits the collection edit. | Account |

Back from a changed collection opens **Save changes?** / “You have unsaved changes to this collection.” If the draft cannot be saved it says **Unsaved changes** and “Enter a title and add at least one folder to save this collection.”, “Enter a collection title to save your changes.”, or “Add at least one folder to save this collection.” according to what is missing.

**Edit Folder** has **Cancel** and **Save** at the top. Focus starts on Save when at least one source exists, otherwise on Cancel. A blank folder title saves as “Untitled”; the collection itself needs a nonblank Row Title and at least one folder. When trying to leave a changed folder with no source, the prompt says **Unsaved folder changes** / “Add at least one source to save this folder.” Otherwise it says **Save folder changes?** / “You have unsaved changes to this folder.” Saving a folder returns to the collection draft; it does not commit the collection.

| ID | Control | Shown or enabled when | OK action |
|---|---|---|---|
| SET-CONT-208 | Cancel | Top of Edit Folder; disabled while moving a source | Closes an unchanged folder or opens its unsaved-changes confirmation. |
| SET-CONT-209 | Save | Top of Edit Folder; enabled with at least one source and no active move | Writes the folder into the parent collection draft. |
| SET-CONT-210 | Cancel | First button in either unsaved-changes confirmation; initial focus if nothing can be saved | Discards the current scope's draft and leaves it. Despite the label, this does not return to the draft. |
| SET-CONT-211 | Save | Second and initially focused button when that draft can be saved | Saves the current scope; folder changes go into the collection draft, collection changes go to the store. |

In the confirmation, Left/Right chooses a button and OK activates it. Back closes the confirmation and keeps editing. The collection confirmation cannot be dismissed while a write is in progress. See `CollectionEditorControls.kt` → `UnsavedChangesDialog`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-63 | Folder Title | Folder name | **Empty** or text | Folder · `title` | Folder editor | Names the tile. | Account |
| SET-CONT-64 | Cover | — | **None**, Emoji, Image URL | Folder · cover emoji/image URL | Folder editor | Specifies what appears on the tile. | Account |
| SET-CONT-65 | Focus GIF | Animated GIF URL (plays only while focused) | **Empty** or URL | Folder · `focusGifUrl` | Folder editor | Supplies a focus-only animation. | Account |
| SET-CONT-66 | Play GIF | — | Off, **On** | Folder · `focusGifEnabled` | GIF set | Enables the focus animation. | Account |
| SET-CONT-67 | Hero Backdrop | Custom hero backdrop URL (optional) | **Empty** or URL | Folder · `heroBackdropUrl` | Folder editor | Supplies a custom hero image. | Account |
| SET-CONT-68 | Hero Video | Custom hero video URL (optional) | **Empty** or URL | Folder · `heroVideoUrl` | Folder editor | Supplies a custom hero video. | Account |
| SET-CONT-69 | Title Logo | Custom title logo URL (optional) | **Empty** or URL | Folder · `titleLogoUrl` | Folder editor | Supplies artwork in place of the title. | Account |
| SET-CONT-70 | Tile Shape | — | Poster, Wide, **Square** | Folder · `tileShape` | Folder editor | Changes tile aspect ratio. | Account |
| SET-CONT-71 | Hide Title | — | **Off**, On | Folder · `hideTitle` | Folder editor | Suppresses the title on the tile. | Account |
| SET-CONT-72 | Add Catalog | — | Installed catalog, genre where offered | Folder · `sources` | Folder editor | Adds a source from an add-on's catalog. | Account |
| SET-CONT-73 | Add TMDB Source | — | TMDB source selection | Folder · `sources` | Folder editor | Adds a dynamic TMDB list. | Account |
| SET-CONT-74 | Add Trakt List | — | Trakt list selection | Folder · `sources` | Folder editor | Adds titles from a Trakt list. | Account |
| SET-CONT-75 | Choose Genre | All Genres or a selected genre | **All Genres**, supported genre names from the catalog | Folder source · genre filter | Catalog declares a genre filter | Limits that catalog's titles to the selected genre. | Account |
| SET-CONT-76 | Reorder source | — | Move and place | Folder · source order | Existing movable source | Changes source order inside the folder. | Account |
| SET-CONT-77 | Edit source | — | Open source picker | Folder · `sources` | Existing editable source | Changes the selected source without adding another entry. | Account |
| SET-CONT-78 | Remove | — | Remove source | Folder · `sources` | Existing source | Drops the source from the folder draft. | Account |

**Select Catalogs** lists compatible installed catalogs. A card shows the catalog name and “[type] - [addon]”; a catalog with a compulsory genre adds “Genre required”, otherwise one with supported genres adds “Genre filter available”. OK on a card adds or removes the source in the folder draft; the icon changes between plus and X. Focus starts on the first catalog, or **Done** when empty. Done and Back return to the folder draft. The collection itself still needs Save.

**TMDB Sources** opens with **Presets** active for a new source. The mode buttons are horizontally scrollable and restore the last focused mode on re-entry. The form places its current help immediately below the modes. **Back** leaves the picker; when editing, the submit button reads **Save Source** rather than **Add Source**.

| ID | Mode | Description on screen | Controls in form |
|---|---|---|---|
| SET-CONT-108 | Presets | Pick a ready-made source. You can edit or remove it after adding. | OK on a preset adds it directly. |
| SET-CONT-109 | Public List | Paste a public TMDB list URL or only the number from the URL. | Public TMDB list, Display title, Sort, Add Source. |
| SET-CONT-110 | Production | Search by studio name, or paste a TMDB company ID/URL and add it directly. | Production company name, ID, or URL; Display title; Type; Sort; Search; Add Source. OK on a result adds it with the selected type and sort. |
| SET-CONT-111 | Network | Enter a network ID. Common networks are available in Presets and quick filters. | Network ID, Display title, Sort, Add Source. Series only. |
| SET-CONT-112 | TMDB Collection | Search a movie collection name or paste the collection ID from TMDB. | Collection ID, Display title, Sort, Search, Add Source; OK on a result adds it. Movies only. |
| SET-CONT-113 | Person | Enter a TMDB person ID or URL to build a row from cast credits. | Person ID, Display title, Type, Sort, Add Source. |
| SET-CONT-114 | Director | Enter a TMDB person ID or URL to build a row from director credits. | Person ID, Display title, Type, Sort, Add Source. |
| SET-CONT-115 | Custom | Build a live TMDB row using optional filters. Leave fields empty when you do not need that filter. | Display title, Type, Sort, and TMDB Discover filters. |

Display title is optional (“Shown as the row/tab name. If blank, Nuvio creates one from the source.”). Type offers **Movie**, Series, Both where rendered; Both creates separate movie and series sources with type suffixes. Sort always offers Top Rated, Most Voted and Recent. Public List and TMDB Collection prepend Original; the other forms prepend Popular. Saving a non-Custom mode requires an ID or a URL containing an ID; entering searchable text in the Production or TMDB Collection field requires selecting a result rather than directly submitting the text. Public List and TMDB Collection load source metadata before adding and leave the picker open on a load error.

Custom filter fields start blank for a new source. Non-numeric entries in numeric fields clear the draft value. Entering an ID list or using a quick chip fills its target filter without submitting the form. The **Add Source** button is after the last field; there is no **Search** button in this mode. Values are stored in the collection folder source's `filters` after saving the collection.

| ID | Field | Description on screen | Saved as |
|---|---|---|---|
| SET-CONT-125 | Genre IDs | Use TMDB genre numbers. Separate multiple with commas for AND, or pipes for OR. | `withGenres` |
| SET-CONT-126 | Excluded genre IDs | Exclude titles matching these TMDB genre numbers. | `withoutGenres` |
| SET-CONT-127 | Release or air date from | Use YYYY-MM-DD, for example 2024-01-01. | `releaseDateGte` |
| SET-CONT-128 | Release or air date to | Use YYYY-MM-DD, for example 2024-01-01. | `releaseDateLte` |
| SET-CONT-129 | Minimum rating | TMDB rating from 0 to 10. Example: 7.0. | `voteAverageGte` |
| SET-CONT-130 | Maximum rating | TMDB rating from 0 to 10. Example: 7.0. | `voteAverageLte` |
| SET-CONT-131 | Minimum votes | Use this to avoid obscure low-vote titles. Example: 100. | `voteCountGte` |
| SET-CONT-132 | Original language | Use two-letter language codes, for example en, ko, ja, hi. | `withOriginalLanguage` |
| SET-CONT-133 | Origin country | Use two-letter country codes, for example US, KR, JP, IN. | `withOriginCountry` |
| SET-CONT-134 | Keyword IDs | Use TMDB keyword numbers. Quick chips fill common examples. | `withKeywords` |
| SET-CONT-135 | Excluded keyword IDs | Exclude titles matching these TMDB keyword numbers. | `withoutKeywords` |
| SET-CONT-136 | Company IDs | Use studio/company IDs. Quick chips fill common examples. | `withCompanies` |
| SET-CONT-137 | Excluded company IDs | Exclude titles associated with these TMDB company numbers. | `withoutCompanies` |
| SET-CONT-138 | Network IDs | For series only. Use network IDs like Netflix 213 or HBO 49. | `withNetworks` |
| SET-CONT-139 | Year | Use a four-digit year, for example 2024. | `year` |
| SET-CONT-140 | Watch provider IDs | Use TMDB watch provider IDs. Separate multiple with commas for AND, or pipes for OR. | `withWatchProviders` |
| SET-CONT-141 | Excluded watch provider IDs | Exclude titles available from these TMDB watch provider numbers in the selected region. | `withoutWatchProviders` |
| SET-CONT-142 | Watch region | ISO 3166-1 country code where the title is available. Example: US, GB. | `watchRegion` |

Quick-chip rows come immediately before their target field. Focus enters each row on the first chip, Left/Right moves within it, Up/Down leaves the row, and OK replaces the whole target value without submitting the source. They are not accumulating multi-selects. Quick genres uses the current media type (the underlying Movie or Series selection even when Both is selected). The Network IDs row is still visible for Movie, but network filtering applies to series.

| ID | Row and condition | Chip | Value written to the draft |
|---|---|---|---|
| SET-CONT-143 | Quick genres · Movie | Action | Genre IDs `28` |
| SET-CONT-144 | Quick genres · Movie | Adventure | Genre IDs `12` |
| SET-CONT-145 | Quick genres · Movie | Animation | Genre IDs `16` |
| SET-CONT-146 | Quick genres · Movie | Comedy | Genre IDs `35` |
| SET-CONT-147 | Quick genres · Movie | Horror | Genre IDs `27` |
| SET-CONT-148 | Quick genres · Movie | Sci-Fi | Genre IDs `878` |
| SET-CONT-149 | Quick genres · Series | Drama | Genre IDs `18` |
| SET-CONT-150 | Quick genres · Series | Comedy | Genre IDs `35` |
| SET-CONT-151 | Quick genres · Series | Animation | Genre IDs `16` |
| SET-CONT-152 | Quick genres · Series | Crime | Genre IDs `80` |
| SET-CONT-153 | Quick genres · Series | Sci-Fi | Genre IDs `10765` |
| SET-CONT-154 | Quick genres · Series | Reality | Genre IDs `10764` |
| SET-CONT-155 | Quick languages | English | Original language `en` |
| SET-CONT-156 | Quick languages | Korean | Original language `ko` |
| SET-CONT-157 | Quick languages | Japanese | Original language `ja` |
| SET-CONT-158 | Quick languages | Hindi | Original language `hi` |
| SET-CONT-159 | Quick languages | Spanish | Original language `es` |
| SET-CONT-160 | Quick countries | United States | Origin country `US` |
| SET-CONT-161 | Quick countries | Korea | Origin country `KR` |
| SET-CONT-162 | Quick countries | Japan | Origin country `JP` |
| SET-CONT-163 | Quick countries | India | Origin country `IN` |
| SET-CONT-164 | Quick countries | United Kingdom | Origin country `GB` |
| SET-CONT-165 | Quick keywords | Superhero | Keyword IDs `9715` |
| SET-CONT-166 | Quick keywords | Based on Novel | Keyword IDs `818` |
| SET-CONT-167 | Quick keywords | Time Travel | Keyword IDs `4379` |
| SET-CONT-168 | Quick keywords | Space | Keyword IDs `9882` |
| SET-CONT-169 | Quick studios | Marvel | Company IDs `420` |
| SET-CONT-170 | Quick studios | Disney | Company IDs `2` |
| SET-CONT-171 | Quick studios | Pixar | Company IDs `3` |
| SET-CONT-172 | Quick studios | Lucasfilm | Company IDs `1` |
| SET-CONT-173 | Quick studios | Warner Bros. | Company IDs `174` |
| SET-CONT-174 | Quick networks | Netflix | Network IDs `213` |
| SET-CONT-175 | Quick networks | HBO | Network IDs `49` |
| SET-CONT-176 | Quick networks | Disney+ | Network IDs `2739` |
| SET-CONT-177 | Quick networks | Prime Video | Network IDs `1024` |
| SET-CONT-178 | Quick networks | Hulu | Network IDs `453` |
| SET-CONT-179 | Quick watch providers | Netflix | Watch provider IDs `8` |
| SET-CONT-180 | Quick watch providers | Prime Video | Watch provider IDs `119` |
| SET-CONT-181 | Quick watch providers | Disney+ | Watch provider IDs `337` |
| SET-CONT-182 | Quick watch providers | Apple TV+ | Watch provider IDs `350` |
| SET-CONT-183 | Quick watch providers | Hulu | Watch provider IDs `15` |
| SET-CONT-184 | Quick watch regions | United States | Watch region `US` |
| SET-CONT-185 | Quick watch regions | United Kingdom | Watch region `GB` |
| SET-CONT-186 | Quick watch regions | Canada | Watch region `CA` |
| SET-CONT-187 | Quick watch regions | Australia | Watch region `AU` |
| SET-CONT-188 | Quick watch regions | Germany | Watch region `DE` |

**Presets** shows the following list in order. OK appends a source with the preset's own title, type and ID; it does not populate a form for later submission. The source is still a draft until the folder and collection are saved. Back leaves without applying a preset.

| ID | Preset | Media type | Source |
|---|---|---|---|
| SET-CONT-189 | Marvel Studios | Movie | Production company `420` |
| SET-CONT-190 | Walt Disney Pictures | Movie | Production company `2` |
| SET-CONT-191 | Pixar | Movie | Production company `3` |
| SET-CONT-192 | Lucasfilm | Movie | Production company `1` |
| SET-CONT-193 | Warner Bros. | Movie | Production company `174` |
| SET-CONT-194 | Netflix | Series | Network `213` |
| SET-CONT-195 | HBO | Series | Network `49` |
| SET-CONT-196 | Disney+ | Series | Network `2739` |
| SET-CONT-197 | Prime Video | Series | Network `1024` |
| SET-CONT-198 | Hulu | Series | Network `453` |
| SET-CONT-199 | Apple TV+ | Series | Network `2552` |

Submit errors include “Enter a valid TMDB ID or URL” and “Could not load TMDB source”.

**Trakt Lists** opens with no query and no display title. Search results, Trending lists, and Popular lists appear in that order when their respective requests return items. OK on a result adds it with the current Type, Sort and Direction. Search and direct Add Source are separate: Search looks up titles, while adding accepts a public list ID or URL. The picker stays open on “Enter a Trakt list ID or URL” or “Could not load Trakt list”, or the returned error message. When editing, the title is **Edit Trakt List** and the submit button reads **Save Source**.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-CONT-116 | Back | — | Back | — | Trakt picker | Returns to the folder without adding a source. | — |
| SET-CONT-117 | Trakt list | Search title, Trakt URL, or list ID | **Blank** or search term, public list URL or ID | Folder source · `traktListId` after resolution | Trakt picker | Selects which public list supplies items. | Account (after collection save) |
| SET-CONT-118 | Display title | Weekend Watch, Award Winners | **Blank**, custom title | Folder source · `title` | Trakt picker | Overrides the resolved list title. | Account (after collection save) |
| SET-CONT-119 | Type | — | Movie, Series, **Both** | Folder source · `mediaType` | Trakt picker | Limits to one media type or creates separate movie and series sources. | Account (after collection save) |
| SET-CONT-120 | Sort | — | **List Order**, Recently Added, Title, Released, Popular, Votes | Folder source · `sortBy` | Trakt picker | Selects the list's sorting criterion. | Account (after collection save) |
| SET-CONT-121 | Direction | — | **Ascending**, Descending | Folder source · `sortHow` | Trakt picker | Reverses or preserves the direction of the chosen sort. | Account (after collection save) |
| SET-CONT-122 | Search | — | Search | — | Trakt picker | Populates the Search results group; it does not add a source. | — |
| SET-CONT-123 | Add Source | — | Add | Folder · `sources` | New Trakt source | Resolves the ID or URL, then inserts the source in the draft. | Account (after collection save) |
| SET-CONT-124 | Save Source | — | Save | Folder · `sources` | Existing Trakt source | Replaces the source in the draft rather than appending it. | Account (after collection save) |

**Code.** `ui/screens/collection/CollectionManagementScreen.kt` → `CollectionManagementScreen`, `ImportContent`; `CollectionManagementViewModel.kt`; `CollectionEditorScreen.kt`, `CollectionEditorFolderContent.kt`, `CollectionEditorCatalogPicker.kt`, `CollectionEditorTmdbPicker.kt`, `CollectionEditorTraktPicker.kt`, `CollectionEditorGenreEmojiPickers.kt`; `data/local/CollectionsDataStore.kt`; `ui/screens/home/HomeViewModelCatalogPipeline.kt`.

## Still to check

- SET-CONT-06–31 — remaining plugin, QR transfer, installed-addon and media-server dialog states and option IDs.
- SET-CONT-32–49, 85–116 — remaining catalog order and generated Home picker options, focus and back paths.
- SET-CONT-52–84, 117–241 — remaining collection cover, genre and emoji option inventory, exact dialog copy and focus.
