# Settings shell — Desktop

Open Settings from the app navigation. A wide Settings pane uses a category rail and inline detail; under 960 dp it uses the single-column Settings screen. Back or Escape leaves the active subpage or closes the search, before the surrounding app handles Back. This is not the Android TV Horizon tab-and-detail shell.

**Screenshot.** [`desktop-settings-shell.jpg`](../images/desktop-settings-shell.jpg), [`desktop-settings-search.jpg`](../images/desktop-settings-search.jpg).

![Desktop: settings shell](../images/desktop-settings-shell.jpg)

![Desktop: settings search](../images/desktop-settings-search.jpg)

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-SHELL-65 | Settings | — | Open | — | App navigation | Same destination; wide mode puts category selection beside its content. | — |
| D-SHELL-01 | You | — | Account; Switch Profile; Watch Party | Screen state | Switch Profile requires a handler; Watch Party is feature-gated | Opens account and profile actions in a single group. | — |
| D-SHELL-02 | Look | — | Appearance; Layout | Screen state | Always | Opens visual, language, home, card, stream and navigation settings. | — |
| D-SHELL-03 | Media | — | Content and Discovery; Playback | Screen state | Always | Opens sources and playback pages. | — |
| SET-SHELL-09 | Live TV & extras | — | Channels; Guide; Watching; Sports; Movies; Recordings; Media; Home & menu; Parental; Internet; Sync | Screen state | Individual headings depend on platform and session | Different on Desktop. Wide mode opens the Extras category directly, while the single-column workspace lists it as an entry. | — |
| D-SHELL-05 | Services | — | Integrations; Tracking | Screen state | Always | Opens integrations and watch tracking. | — |
| D-SHELL-06 | System | — | Notifications; Advanced; About | Screen state | Notifications is disabled in this Desktop build | Opens computer and app-wide settings. | — |
| SET-SHELL-61 | Search settings... | RESULTS; No settings found. | Enter text; select a result; clear the query | Screen state | Results appear for nonblank input | Different on Desktop. Trims and lowercases the query, splits it on whitespace and shows entries whose searchable text contains every term, in catalog order; no TV-style ranking. Clicking clears field focus and opens the result’s page or row. | — |
| D-SHELL-10 | Controller entry focus | — | Arrow keys and Return after focus is seeded | — | Settings active and selected, controller navigation active, no registered interactive content | After 200 ms clears focus, requests the content entry, and moves to the next focusable item if that request fails. | — |
| SET-SHELL-66 | Back | — | Escape; header Back where present | — | Subpage or active search | Different — Escape clears active search first; otherwise it returns to the parent or delegates to app history. In local navigation a row-targeted page returns to Settings root. | — |

**Code.** `SettingsScreen.kt` (`SettingsScreen`, `MobileSettingsScreen`, `TabletSettingsScreen`, `navigateBack`); `SettingsModels.kt` (`SettingsCategory`, `SettingsPage`); `SettingsRootPage.kt` (`settingsRootContent`); `SettingsSearch.kt` (`settingsSearchRootContent`, `settingsSearchResults`); `ExtrasSettings.kt` (`extrasHubContent`).

## Shared routes and search

| TV ID | TV name | Same / Different |
|---|---|---|
| SET-SHELL-01 | Search Settings | Different — search is embedded in the Desktop workspace, with no separate opener row. |
| SET-SHELL-02 | Account | Different — You → Account. |
| SET-SHELL-03 | Profiles | Different — You → Switch Profile opens the profile chooser. |
| SET-SHELL-04 | Watch party | Different — optional You → Watch Party row. |
| SET-SHELL-05 | Appearance | Different — Look → Appearance. |
| SET-SHELL-06 | Layout | Different — Look → Layout. |
| SET-SHELL-07 | Content & Discovery | Different — Media → Content and Discovery. |
| SET-SHELL-08 | Playback | Different — Media → Playback. |
| SET-SHELL-10 | Integrations | Different — Services → Integrations. |
| SET-SHELL-11 | Tracking | Different — Services → Tracking. |
| SET-SHELL-12 | Advanced | Different — System → Advanced. |
| SET-SHELL-13 | About | Different — System → About. |
| SET-SHELL-15 | Channels & playlists | Different — Extras → Channels. |
| SET-SHELL-16 | Playlists & Guides | Same heading — Playlists & Guides. |
| SET-SHELL-17 | Channels | Different — the Channel list heading opens channel options. |
| SET-SHELL-18 | Groups | Same heading — Groups. |
| SET-SHELL-19 | TV guide | Different — Extras → Guide. |
| SET-SHELL-20 | Guide Layout | Same heading — Guide Layout. |
| SET-SHELL-21 | Guide Listings | Same heading — Guide Listings. |
| SET-SHELL-22 | Reminders | Same heading — Reminders. |
| SET-SHELL-23 | Watching | Same category — Watching. |
| SET-SHELL-24 | Changing channels | Same heading — Changing channels. |
| SET-SHELL-25 | Picture & Sound | Same heading — Picture & Sound. |
| SET-SHELL-27 | Sports | Same category — Sports. |
| SET-SHELL-28 | Your Teams | Same heading — Your Teams. |
| SET-SHELL-29 | Watching | Same heading — Watching. |
| SET-SHELL-30 | Reminders | Different — the Sports alerts heading. |
| SET-SHELL-31 | Channels | Different — the Sports channel list heading. |
| SET-SHELL-32 | Replays | Same heading — Replays. |
| SET-SHELL-33 | Movies & shows | Different — Extras → Movies. |
| SET-SHELL-34 | On Demand | Same heading — On Demand. |
| SET-SHELL-35 | Sources | Same heading — Sources. |
| SET-SHELL-36 | Seek Thumbnails | Same heading — Seek Thumbnails. |
| SET-SHELL-37 | Watch Stats | Same heading — Watch Stats; requires an authenticated session. |
| SET-SHELL-38 | Recordings & downloads | Different — Extras → Recordings. |
| SET-SHELL-39 | Recordings | Same heading — Recordings. |
| SET-SHELL-40 | Downloads | Same heading — Downloads. |
| SET-SHELL-41 | Music & NuTube | Different — Extras → Media. |
| SET-SHELL-42 | Music | Same heading — Music; available when the platform provides Media pages. |
| SET-SHELL-43 | NuTube | Same heading — NuTube; available when the platform provides videos. |
| SET-SHELL-44 | Home & menu | Same category — Home & menu. |
| SET-SHELL-45 | Menu & Features | Different — Menu & Features has only Live TV and Sports switches, not an editor. |
| SET-SHELL-46 | When Live TV opens | Different — When Live opens. |
| SET-SHELL-47 | Live TV around Nuvio | Different — Live in Nuvio. |
| SET-SHELL-48 | Clock | Same heading — Clock. |
| SET-SHELL-49 | Calendar | Same heading — Calendar. |
| SET-SHELL-50 | Parental lock | Different — Extras → Parental, then the Parental heading. |
| SET-SHELL-51 | Internet & app | Different — Extras → Internet. |
| SET-SHELL-52 | VPN profiles | Same destination — VPN profiles. |
| SET-SHELL-53 | Connection & help | Same destination — Connection & help. |
| SET-SHELL-56 | Profiles, sync & backup | Different — Extras → Sync opens the sharing workspace. |
| SET-SHELL-57 | Profiles | Different — use You → Switch Profile for profile management. |
| SET-SHELL-58 | Sync | Different — Extras → Sync. |
| SET-SHELL-59 | Backups | Different — expand Backups under Extras → Sync for file import or export. |
| SET-SHELL-60 | Search Settings | Different — search results replace Settings content without a separate TV-style pane. |

When search is hidden and the Settings root is at offset zero, 28 dp of unconsumed downward scroll reveals it. A 240 ms reveal starts; the haptic request is delayed 90 ms. Selecting a row result clears field focus and opens its destination. The destination brings the exact matching row title into view and highlights it with a 14% primary-color background; this is a scroll target, not a forced focus target. If no matching row lays out, the attempted scroll restores the original index and offset.

**Code.** `SettingsScreen.kt` (`rememberSettingsRootSearchRevealConnection`); `SettingsSearchLanding.kt` (`SettingsSearchLanding`, `settingsSearchRow`); `SharingSettingsContent.kt` (Backups panel).

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-SHELL-14 | Debug |
| SET-SHELL-26 | Remote buttons |
| SET-SHELL-54 | Set up for this TV |
| SET-SHELL-55 | Webhooks |
| SET-SHELL-62 | Enter a setting name or keyword |
| SET-SHELL-63 | Search |
| SET-SHELL-64 | Cancel |

## Still to check

- SET-SHELL-61 — Check keyboard traversal from the inline field to the first result and back after opening a result in wide and narrow windows.
- SET-SHELL-65–66 — Check which rail or detail control actually receives focus after Escape at the wide/narrow breakpoint.
