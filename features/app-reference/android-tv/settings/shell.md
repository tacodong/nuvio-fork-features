# Settings shell — Android TV

Open Settings from the main navigation to change the app or find a specific control by name. The rail chooses an area and the pane beside or below it shows the options. Back closes a dialog or nested screen first, then moves from options to the rail, then leaves Settings.

## Categories

**Screenshot.** `tv-settings-shell.jpg`, `tv-settings-horizon.jpg`.

The standard rail is 220 dp wide with 10 dp between rows; the detail fills the rest. Horizon puts scrolling tabs at the top and centers the panel underneath, at most 880 dp wide. Its focus pill moves over 250 ms and fades over 200 ms. The background is blank while the experience preference is loading. Once loaded, the first available non-Search category is selected unless a saved or explicit destination takes precedence. Dividers separate groups, not titled rows. The order below includes the dividers as paragraph breaks.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SHELL-65 | Settings | — | Open | — | Main app navigation | Opens the Settings workspace; the saved or requested destination takes precedence over the initial category. | — |
| SET-SHELL-66 | Back | — | Physical Back key | Screen state | In Settings | Dismisses the active overlay, returns from a nested page or moves from detail to the rail; Back from the rail leaves Settings. | — |
| SET-SHELL-01 | Search Settings | — | Open | — | Always | Opens the settings search pane. | — |
| SET-SHELL-02 | Account | — | Open; **initial category on the primary profile** | — | Primary profile only | Opens account and sync status. | — |
| SET-SHELL-03 | Profiles | — | Open | — | Primary profile only | Opens profile management options. | — |
| SET-SHELL-04 | Watch party | — | Open | — | Party service is available | Opens Watch party settings. | — |
| SET-SHELL-05 | Appearance | — | Open | — | Always | Opens theme, settings style, launcher artwork, font and language. | — |
| SET-SHELL-06 | Layout | — | Open | — | Always | Opens Home, sidebar, poster, details and streams options; Essential uses a smaller list. | — |
| SET-SHELL-07 | Content & Discovery | — | Open | — | Always | Opens content source and discovery settings. | — |
| SET-SHELL-08 | Playback | — | Open | — | Always | Opens the Essential or full playback settings. | — |
| SET-SHELL-09 | Live TV & extras | — | Open | — | Always | Opens the list of added feature groups below. | — |
| SET-SHELL-10 | Integrations | — | Open | — | Always | Opens the integrations hub; opening it from the rail resets its subpage. | — |
| SET-SHELL-11 | Tracking | — | Open | — | Always | Opens tracking preferences and connections. | — |
| SET-SHELL-12 | Advanced | — | Open | — | Always | Opens system preferences or the switch to Advanced in Essential mode. | — |
| SET-SHELL-13 | About | — | Open | — | Always | Opens information, updates, credits and attributions. | — |
| SET-SHELL-14 | Debug | — | Open | — | Debug build in Advanced mode | Opens testing controls. | — |

**Remote and return.** On the side rail use Up/Down; on Horizon use Left/Right. A newly focused category previews its options; fast moves debounce the preview for 140 ms. OK enters that category. Right (Left in right-to-left languages) on the side rail commits the focused row and enters its options. Down from Horizon commits the focused tab and lets directional focus enter its options. Up/Down move between option rows; Left/Right also operate inline controls that consume them. At the side-pane edge toward the rail, return to the last rail category. A detail focus request waits 120 ms, retries each frame for up to 200 ms, then falls back towards the pane (Down for Horizon, otherwise toward the end side). Restoring the rail tries the last focused category immediately, scrolls it into view if entirely offscreen, then retries up to 200 ms before falling back to the rail itself. An arrow press cancels this restoration so it does not fight the viewer. There are no dedicated long-OK, digit, channel or media shortcuts in the workspace. A returning separate screen restores the pane if it was last active. The Sports gear can open Sports directly; a VPN file can open the VPN page; an incoming copy or sync request can open the matching sharing heading. Hidden categories cannot be opened by these direct requests. The Experience route is not a visible category.

**Code.** `ui/screens/settings/SettingsCatalog.kt` (`SettingsCategory`, `visibleSettingsCategories`); `SettingsScreen.kt` (`SettingsScreen`, `settingsSectionSpec`, `SettingsDetailPane`), standard and Horizon branches; English `res/values/strings.xml`.

## Live TV & extras

Header: “Live TV & extras” / “Everything added to Nuvio, in one place”. Select a group to see its headings. A group with one heading goes straight to the options without drawing a heading strip. Each multi-heading strip scrolls horizontally with 8 dp gaps, 18 dp horizontal and 9 dp vertical chip padding. Moving focus between headings selects them; Down takes focus to their options and coming Up selects the current heading rather than a nearby unselected one. Back from options returns to the group list and restores the last group (unless the visit began from Search). See [Modern Interface: Units and scale](../../../modern-interface/spec.md#units-and-scale) for the separate TV interface canvases; that scale is not the Settings rail width.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SHELL-15 | Channels & playlists | — | Open | — | Always | Opens Playlists & Guides first. | — |
| SET-SHELL-16 | Playlists & Guides | — | **First heading** | — | Channels & playlists | Shows playlist and EPG source setup. | — |
| SET-SHELL-17 | Channels | — | Select heading | — | Channels & playlists | Shows channel and Quick Channels setup. | — |
| SET-SHELL-18 | Groups | — | Select heading | — | Channels & playlists | Shows channel group setup. | — |
| SET-SHELL-19 | TV guide | — | Open | — | Always | Opens Guide Layout first. | — |
| SET-SHELL-20 | Guide Layout | — | **First heading** | — | TV guide | Shows guide display choices. | — |
| SET-SHELL-21 | Guide Listings | — | Select heading | — | TV guide | Shows listing retention and lookahead choices. | — |
| SET-SHELL-22 | Reminders | — | Select heading | — | TV guide | Shows programme reminder choices. | — |
| SET-SHELL-23 | Watching | — | Open | — | Always | Opens Changing channels first. | — |
| SET-SHELL-24 | Changing channels | — | **First heading** | — | Watching | Shows Live TV tuning choices. | — |
| SET-SHELL-25 | Picture & Sound | — | Select heading | — | Watching | Shows Live TV picture and sound choices. | — |
| SET-SHELL-26 | Remote buttons | — | Select heading | — | Watching | Opens remote button bindings. | — |
| SET-SHELL-27 | Sports | — | Open | — | Always | Opens Your Teams first. | — |
| SET-SHELL-28 | Your Teams | — | **First heading** | — | Sports | Opens teams and following options. | — |
| SET-SHELL-29 | Watching | — | Select heading | — | Sports | Opens sports watching options. | — |
| SET-SHELL-30 | Reminders | — | Select heading | — | Sports | Opens sports reminders. | — |
| SET-SHELL-31 | Channels | — | Select heading | — | Sports | Opens sports channel matching options. | — |
| SET-SHELL-32 | Replays | — | Select heading | — | Sports | Opens replay options and information. | — |
| SET-SHELL-33 | Movies & shows | — | Open | — | Always | Opens On Demand first. | — |
| SET-SHELL-34 | On Demand | — | **First heading** | — | Movies & shows | Opens On Demand and More on demand. | — |
| SET-SHELL-35 | Sources | — | Select heading | — | Movies & shows | Opens source rules and sorting. | — |
| SET-SHELL-36 | Seek Thumbnails | — | Select heading | — | Movies & shows | Opens seek thumbnail preferences. | — |
| SET-SHELL-37 | Watch Stats | — | Select heading | — | Movies & shows | Opens watch statistics. | — |
| SET-SHELL-38 | Recordings & downloads | — | Open | — | Always | Opens Recordings first. | — |
| SET-SHELL-39 | Recordings | — | **First heading** | — | Recordings & downloads | Shows recording choices. | — |
| SET-SHELL-40 | Downloads | — | Select heading | — | Recordings & downloads | Shows download choices. | — |
| SET-SHELL-41 | Music & NuTube | — | Open | — | Always | Opens Music first. | — |
| SET-SHELL-42 | Music | — | **First heading** | — | Music & NuTube | Shows music preferences. | — |
| SET-SHELL-43 | NuTube | — | Select heading | — | Music & NuTube when videos are available in this build | Shows video preferences. | — |
| SET-SHELL-44 | Home & menu | — | Open | — | Always | Opens Menu & Features first. | — |
| SET-SHELL-45 | Menu & Features | — | **First heading** | — | Home & menu | Shows feature visibility, startup page and menu order. | — |
| SET-SHELL-46 | When Live TV opens | — | Select heading | — | Home & menu | Shows Live TV startup behavior. | — |
| SET-SHELL-47 | Live TV around Nuvio | — | Select heading | — | Home & menu | Shows preview, integration and search settings. | — |
| SET-SHELL-48 | Clock | — | Select heading | — | Home & menu | Shows clock settings. | — |
| SET-SHELL-49 | Calendar | — | Select heading | — | Home & menu | Shows calendar settings. | — |
| SET-SHELL-50 | Parental lock | — | Open | — | Always | Opens the parental lock controls directly. | — |
| SET-SHELL-51 | Internet & app | — | Open | — | Always | Opens VPN profiles first. | — |
| SET-SHELL-52 | VPN profiles | — | **First heading** | — | Internet & app | Opens VPN profile controls. | — |
| SET-SHELL-53 | Connection & help | — | Select heading | — | Internet & app | Opens Live TV connection and help options. | — |
| SET-SHELL-54 | Set up for this TV | — | Select heading | — | Internet & app | Opens device-specific Live TV setup. | — |
| SET-SHELL-55 | Webhooks | — | Select heading | — | Internet & app | Opens webhook preferences. | — |
| SET-SHELL-56 | Profiles, sync & backup | — | Open | — | Always | Opens sharing Profiles first. | — |
| SET-SHELL-57 | Profiles | — | **First heading** | — | Profiles, sync & backup | Opens the sharing controls for profiles. | — |
| SET-SHELL-58 | Sync | — | Select heading | — | Profiles, sync & backup | Opens sync controls. | — |
| SET-SHELL-59 | Backups | — | Select heading | — | Profiles, sync & backup | Opens backup controls. | — |

**Code.** `ui/screens/settings/ExtrasHubContent.kt` (`EXTRAS_GROUPS`, `ExtrasHubContent`, `ExtrasPaneHost`, `HeadingRow`); `SettingsScreen.kt` (`showPage`, detail Back handler).

## Search

**Screenshot.** `tv-settings-search.jpg`, `tv-settings-search-text.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SHELL-60 | Search Settings | Enter a setting name or keyword | Open | — | Always in Search | Opens the text dialog; once submitted the row shows the query as its subtitle. | — |
| SET-SHELL-61 | Setting or category name | Breadcrumb; description if the breadcrumb is blank | Open result | — | Query matches an entry | Opens its area and, for a specific setting, the containing group and target row. | — |
| SET-SHELL-62 | Enter a setting name or keyword | Empty-field hint | Single-line text, **empty** on first visit | Query in saved screen state, not preferences | Search Settings dialog | Edits the draft; the old results stay until submission. | This device only |
| SET-SHELL-63 | Search | — | Submit | — | Search Settings dialog | Trims the draft and updates results; keyboard Done does the same. | — |
| SET-SHELL-64 | Cancel | — | Dismiss | — | Search Settings dialog | Keeps the last submitted query. | — |

Blank queries have no results or message. A nonblank unmatched query shows “No settings found.” Query changes scroll back to the first row. Match case-insensitively in this order: exact title or former title; title or former-title prefix; all words in title or all words in former title; each word somewhere in current title, breadcrumb or description. Ties sort by title, then breadcrumb. Opening a match tries to scroll the target into view and focus it only if enabled. The search jump is abandoned after 2,500 ms if it has not landed; the destination stays open and ordinary pane focus resumes. Back goes to the preserved query and Search row.

**Dialog remote.** “Search Settings” is the dialog title. The window waits up to 1,000 ms for focus then another 80 ms before focusing the text field and opening the keyboard. OK on the field summons the keyboard again. Down goes straight to Search; move along the buttons to Cancel. Back dismisses the keyboard or dialog; Cancel cannot steal focus directly from the field. The keyboard uses text, not a PIN or numeric input.

**Code.** `ui/screens/settings/MainSettingsSearch.kt` (`MainSettingsSearch`, `findSettings`, `rememberSettingsSearchListState`, `settingsSearchTarget`); `SettingsSearchCatalogue.kt` (search destinations); `livetv/ui/LiveTvGuideScreen.kt` (`TextInputDialog`, `LiveTextField`); `SettingsScreen.kt` (`openSearchResult`, `searchJump` effect, Back handler).

## Still to check

- SET-SHELL-15–59 — Check the exact focus return for each Extras heading after closing a nested page.
- SET-SHELL-60–64 — Check remote keyboard dismissal and highlight restoration when a search target has become unavailable.
