# Content & Discovery — Samsung and LG

Source `7314b70d` (1.12.0). The TV cannot install, switch off or delete add-ons: the Addons screen only offers a QR code to the account website, add-on order and refresh. Media servers are Jellyfin and Emby only (no Plex or Silo), collections cannot be imported or exported, and Home rows have no On Demand choices and far fewer row options.

## Sources

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-01 | Different | Row label and description match. It opens a phone-management screen (Manage from phone, Add-on order, Refresh Addons, a count and sync status) with no list of installed add-ons. | `js/ui/screens/plugin/pluginScreen.js` (`PluginScreen.render`) |
| SET-CONT-02 | Different | Description says “Connect Jellyfin or Emby to browse and play your own library.” Only those two providers. | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderContentDiscoverySection`) |
| SET-CONT-03 | Same | Shown outside Essential when plugins are supported. On Samsung it is hidden on Tizen older than 5.0; LG always shows it. | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderContentDiscoverySection`); `js/platform/tizen/tizenCapabilities.js` (`canUsePlugins`) |

## Home

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-04 | Same | Outside Essential and only when add-ons are not read-only. | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderContentDiscoverySection`) |
| SET-CONT-05 | Same | Outside Essential. | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderContentDiscoverySection`) |

## Addons

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-06 | Missing | No install field on the TV. Add-ons arrive through the account (website on a phone). | — |
| SET-CONT-07 | Different | The QR code and printed address point to the account website (nuvio.tv), not a local editor on the TV. Same title and descriptions; Essential wording is used in Essential. A secondary profile using the primary profile’s add-ons gets the full wording, not collections-only. | `js/ui/screens/plugin/pluginScreen.js` (`openQrOverlay`, `getPhoneManagerUrl`) |
| SET-CONT-08 | Different | Always shown, including signed out. No “Addons refreshed just now”; a status line shows “Syncing addons...”, “Addons are up to date.” and similar instead. | `js/ui/screens/plugin/pluginScreen.js` (`refreshAddons`, `buildSyncStatusText`) |
| SET-CONT-09 | Different | A separate “Add-on order” screen (“Controls which add-on is asked for sources first.”). Rows show name and version, not catalog count and types. Hidden in Essential. On a read-only profile the reorder button does nothing. | `js/ui/screens/plugin/addonOrderScreen.js` (`AddonOrderScreen`) |
| SET-CONT-10 | Missing | No switch. Enabled states synced from the account are honoured but cannot be changed on the TV. | — |
| SET-CONT-11 | Missing | No delete button. | — |
| SET-CONT-12 | Missing | Built-in Usenet is not listed with the add-ons. Its switch is only under Integrations, Usenet. | — |

The inherited-profile notice “Using primary profile’s addons and can’t be changed” is not shown.

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-200, SET-CONT-201, SET-CONT-202 | Missing | No tracking consent on the TV. Code exists but nothing opens it: it is in a browser-only add-on page that needs `?addonsRemote=1` in the address. | `js/bootstrap/renderAddonRemotePage.js` (`renderTrackingConsent`) |
| SET-CONT-203 | Same | Close is focused; OK or Back closes the QR. | `js/ui/screens/plugin/pluginScreen.js` (`closeQrOverlay`, `onKeyDown`) |
| SET-CONT-204, SET-CONT-205, SET-CONT-206, SET-CONT-207 | Missing | No phone proposal to confirm or reject, and no delete confirmation. | — |

## Media servers

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-13, SET-CONT-14 | Different | One “Add server” row opens a single form with a Jellyfin/Emby chooser. No per-provider description, “Sign in to …” title or explanation about the password. The server list has no “Servers” heading, empty-state text, or Disabled / Sign in again / Server unavailable status. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-15, SET-CONT-16 | Missing | No Plex or Silo. Plex and Silo connections synced from Android TV are kept untouched but not shown. | — |

### Sign-in fields and actions

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-212, SET-CONT-213 | Same | Server address (hint “http://192.168.1.10:8096”) and Username rows open a text entry box. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-214 | Different | Masked, but finishing the keyboard only fills the field; you then choose Connect. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-215 | Different | A “Back” row at the top (or the Back key) leaves the form. It does not cancel a sign-in already running: if it succeeds the server is still added. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`); `js/data/mediaserver/mediaServerRepository.js` (`connect`) |
| SET-CONT-216 | Different | Connect is always enabled; a blank address gives “Enter a valid server address.” The “Connecting…” label is not drawn, because the screen only redraws after sign-in finishes. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-217, SET-CONT-218, SET-CONT-219, SET-CONT-220, SET-CONT-221, SET-CONT-222 | Missing | No Plex sign-in. | — |
| SET-CONT-223, SET-CONT-224, SET-CONT-225, SET-CONT-226, SET-CONT-227, SET-CONT-228, SET-CONT-229, SET-CONT-230, SET-CONT-231, SET-CONT-232, SET-CONT-233, SET-CONT-234, SET-CONT-235, SET-CONT-236, SET-CONT-237 | Missing | No Silo sign-in. | — |
| SET-CONT-238, SET-CONT-239, SET-CONT-240, SET-CONT-241 | Missing | No PIN step (it belongs to Plex and Silo). | — |

### Server details

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-17 | Same | Same label, description and default On. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-18 | Different | Same text and default Off, but it can still be changed while the server is disabled. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-19 | Different | Same text and default Off, but it can still be changed while the server is disabled. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-20 | Different | One “Libraries” row lists the selected names and opens a multi-choice box, instead of a switch per library. New libraries start selected. No text for a user with no libraries. Works while the server is disabled. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-21 | Same | “Refresh libraries”; a failure shows “Could not reach the server.” | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-22 | Same | Opens the form filled with the address and user, password blank. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |
| SET-CONT-23 | Same | “Remove this server?” with Cancel selected. | `js/ui/screens/settings/settingsMediaServersSection.js` (`renderMediaServersSection`) |

## Plugins

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-24 | Same | Default On, kept on this TV only. | `js/ui/screens/plugin/pluginsScreen.js` (`PluginsScreen.render`); `js/core/player/pluginManager.js` (`setPluginsEnabled`) |
| SET-CONT-25 | Same | Default Off, follows the account. | `js/ui/screens/plugin/pluginsScreen.js` (`PluginsScreen.render`); `js/core/player/pluginManager.js` (`setGroupStreamsByRepository`) |
| SET-CONT-26 | Different | Same field (“URL or short code”) with an Add button. The repository list syncs with the account, not this TV only (the Android TV code appears to do the same). | `js/ui/screens/plugin/pluginsScreen.js` (`PluginsScreen.render`); `js/core/profile/pluginSyncService.js` (`pushProfile`) |
| SET-CONT-27 | Missing | No QR or phone page for repositories. | — |
| SET-CONT-28 | Different | “Refresh repository” button. Success “Repository refreshed.”; a failure shows the error text without “Failed to refresh:”. | `js/ui/screens/plugin/pluginsScreenMethods-04-refresh-repository.js` (`refreshRepository`) |
| SET-CONT-29 | Same | “Delete repository?” with No selected, then Yes. | `js/ui/screens/plugin/pluginsScreen.js` (`activateTarget`) |
| SET-CONT-30 | Same | Test shows up to three results, the rest counted, plus expandable diagnostics. | `js/ui/screens/plugin/pluginsScreenMethods-02-provider-rows.js` (`providerRows`) |
| SET-CONT-31 | Same | Same crash-risk question before enabling such a provider. CloudStream and legacy sources are listed but never run. | `js/ui/screens/plugin/pluginsScreen.js` (`activateTarget`) |

## Reorder Home Catalogs

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-32 | Missing | No “Follow addons order” switch. | — |
| SET-CONT-33 | Different | The button reads “Add a Live TV or Sports row”. No On Demand titles. | `js/ui/screens/plugin/catalogOrderScreen.js` (`CatalogOrderScreen.render`) |
| SET-CONT-34 | Missing | No “Playlist name in row titles” switch. | — |
| SET-CONT-35 | Same | Edit on each added row. | `js/ui/screens/plugin/catalogOrderScreen.js` (`CatalogOrderScreen.render`) |
| SET-CONT-36 | Same | An Enable / Disable button on each row; “Disabled on Home” is shown, and an empty live row says it is hidden. | `js/ui/screens/plugin/catalogOrderScreen.js` (`CatalogOrderScreen.render`) |
| SET-CONT-37 | Same | OK picks up, Up/Down moves, OK drops, Back cancels. Pinned collections are locked with the same notice. | `js/ui/screens/plugin/catalogOrderScreen.js` (`CatalogOrderScreen.render`) |

Add a row choices:

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-38, SET-CONT-39 | Same | Favorites and Recently watched, with the same descriptions. Offered only when a playlist is active. | `js/livetv/home/homeLiveRowsDialog.js` (`openAddLiveRow`) |
| SET-CONT-40 | Same | “A playlist group”, then “Pick a playlist group”. | `js/livetv/home/homeLiveRowsDialog.js` (`openAddLiveRow`) |
| SET-CONT-41 | Different | No separate choice: your custom groups are listed first inside “A playlist group”. | `js/livetv/home/homeLiveRowsDialog.js` (`groupOptions`) |
| SET-CONT-42 | Different | “Live now: all sports”, described “On now, then starting soon”. With nothing live it shows games in the next week. | `js/livetv/home/homeLiveRowsDialog.js` (`openAddLiveRow`); `js/livetv/home/homeLiveRowsModel.js` (`rowGames`) |
| SET-CONT-43 | Different | Same label and picker title; one list of sports then leagues, without Sports and Leagues headings. | `js/livetv/home/homeLiveRowsDialog.js` (`sportOptions`) |
| SET-CONT-44, SET-CONT-45, SET-CONT-79, SET-CONT-80, SET-CONT-81 | Missing | No On Demand, Continue Watching On Demand, Downloaded or Recordings rows (the app has none of those libraries). | — |

Card shape:

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-82, SET-CONT-83, SET-CONT-84 | Missing | No card shape step; the row is added as soon as the source is picked. | — |

Row options:

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-85 | Different | Rename box with “Save” and “Use its own name”; no “Leave empty…” text. | `js/livetv/home/homeLiveRowsDialog.js` (`openEditLiveRow`) |
| SET-CONT-86, SET-CONT-87, SET-CONT-88 | Missing | A row’s source cannot be changed; remove it and add another. There are no On Demand rows. | — |
| SET-CONT-89 | Missing | No switch. Sports rows show live games, or the coming week’s games when none are live. | — |
| SET-CONT-90 | Missing | No setting; OK on a game card opens the game page. | — |
| SET-CONT-91 | Different | Same three choices and default, stepped through with OK. Not offered for a Recently watched row left in its default order. | `js/livetv/home/homeLiveRowsDialog.js` (`openEditLiveRow`) |
| SET-CONT-92 | Different | Default is On (Android TV: Off). | `js/livetv/home/homeLiveRowsDialog.js` (`openEditLiveRow`); `js/livetv/home/homeLiveRowsStore.js` (`normalizeRow`) |
| SET-CONT-93 | Missing | No Show Channel Numbers switch. | — |
| SET-CONT-94 | Same | Default Off. | `js/livetv/home/homeLiveRowsDialog.js` (`openEditLiveRow`) |
| SET-CONT-95 | Missing | No setting; OK on a channel card plays it. | — |
| SET-CONT-96 | Missing | No card shape option. | — |
| SET-CONT-97 | Same | “Remove this row” removes it at once. | `js/livetv/home/homeLiveRowsDialog.js` (`openEditLiveRow`) |

## Collections

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-46 | Missing | No Export File. | — |
| SET-CONT-47 | Missing | No Import button. Collections come from the account or are built here. | — |
| SET-CONT-48 | Same | “New Collection”. | `js/ui/screens/collection/collectionsScreen.js` (`CollectionsScreen.render`) |
| SET-CONT-49 | Same | Pick up, Up/Down, Done; Back cancels. | `js/ui/screens/collection/collectionsScreen.js` (`CollectionsScreen.render`) |
| SET-CONT-50 | Same | Edit button. | `js/ui/screens/collection/collectionsScreen.js` (`CollectionsScreen.render`) |
| SET-CONT-51 | Different | Same title and message, but the buttons are Delete then Cancel and Delete is focused first. | `js/ui/screens/collection/collectionsScreen.js` (`confirmDelete`) |

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-98, SET-CONT-99, SET-CONT-100, SET-CONT-101, SET-CONT-102, SET-CONT-103, SET-CONT-104, SET-CONT-105, SET-CONT-106, SET-CONT-107 | Missing | No import screen (Paste, File or URL). | — |

### Collection editor

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-52 | Same | Row Title. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-53 | Same | Backdrop Image URL. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-54 | Same | Default Off. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-55 | Same | Default On. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-56 | Same | Tabs (default), Rows, Follow Home Layout; OK steps to the next. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-57 | Same | Default On, shown for Tabs. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-58 | Same | Add Folder. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-59, SET-CONT-60 | Same | Reorder and Edit buttons on each folder. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderMainEditor`) |
| SET-CONT-61 | Different | Delete is focused first in the confirmation. | `js/ui/screens/collection/collectionEditorScreen.js` (`confirmDeleteFolder`) |
| SET-CONT-62 | Same | Save row at the bottom; needs a title and one folder. | `js/ui/screens/collection/collectionEditorScreen.js` (`saveCollection`) |
| SET-CONT-208 | Different | The button is “Back”, at the bottom of Edit Folder; unchanged folders close, changed ones ask. | `js/ui/screens/collection/collectionEditorScreen.js` (`requestFolderExit`) |
| SET-CONT-209 | Different | Save is at the bottom and works with no source, so an empty folder can be saved. | `js/ui/screens/collection/collectionEditorScreen.js` (`saveFolder`) |
| SET-CONT-210 | Same | Cancel discards the changes and leaves. | `js/ui/screens/collection/collectionEditorScreen.js` (`openUnsavedDialog`) |
| SET-CONT-211 | Same | Save is focused and saves the current level (it sits before Cancel). | `js/ui/screens/collection/collectionEditorScreen.js` (`openUnsavedDialog`) |

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-63 | Same | Folder Title; blank saves as “Untitled”. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| SET-CONT-64 | Different | None, Emoji, Image URL. The emoji picker is one short list with a type-your-own row, without categories. | `js/ui/screens/collection/collectionEditorScreen.js` (`cycleCoverMode`, `renderEmojiPicker`) |
| SET-CONT-65 | Same | Focus GIF URL. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| SET-CONT-66 | Different | “Play GIF on Focus” is shown even when no GIF is set. Default On. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| SET-CONT-67, SET-CONT-68, SET-CONT-69 | Same | Hero Backdrop, Hero Video and Title Logo URLs. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| SET-CONT-70 | Same | Square (default), Poster, Wide. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| SET-CONT-71 | Same | Default Off. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| SET-CONT-72 | Same | Add Catalog opens Select Catalogs; OK adds or removes, Done returns. Cards do not say whether a genre is required or available. | `js/ui/screens/collection/collectionEditorScreen.js` (`openCatalogPicker`, `collectCatalogEntries`) |
| SET-CONT-73, SET-CONT-74 | Same | Add TMDB Source and Add Trakt List. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |
| SET-CONT-75 | Same | All genres or one of the catalog’s genres; a catalog that requires a genre starts on its first. | `js/ui/screens/collection/collectionEditorScreen.js` (`openGenrePicker`, `selectGenre`) |
| SET-CONT-76, SET-CONT-77, SET-CONT-78 | Same | Reorder, edit and remove buttons on each source. An add-on source has Edit only when it has genres. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderFolderEditor`) |

TMDB Sources (opens on Presets):

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-108 | Different | Presets add on OK, but the help line is not shown. This applies to every mode. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| SET-CONT-109 | Different | No help line. Fields match. A pasted address takes the last number in it, so a list address whose name contains digits can give the wrong ID. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`); `js/core/collections/collectionEditorModel.js` (`parseNumericSourceId`) |
| SET-CONT-110 | Different | No help line. Both is a separate switch beside Type. Empty or unsuccessful searches show the “Examples: …” help text as the error. Typed text containing digits is taken as an ID. | `js/ui/screens/collection/collectionEditorScreen.js` (`searchTmdb`) |
| SET-CONT-111 | Different | No help line. Network ID, Display title, Sort, Add Source; series only. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| SET-CONT-112 | Different | No help line. Same fields, with the same empty-search error text as Production. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| SET-CONT-113, SET-CONT-114 | Different | No help line. Person ID, Display title, Type (plus Both switch), Sort. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |
| SET-CONT-115 | Different | No help line. Same fields and filters, Add Source last. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTmdbPicker`) |

Custom filters:

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-125, SET-CONT-126, SET-CONT-127, SET-CONT-128, SET-CONT-129, SET-CONT-130, SET-CONT-131, SET-CONT-132, SET-CONT-133, SET-CONT-134, SET-CONT-135, SET-CONT-136, SET-CONT-137, SET-CONT-138, SET-CONT-139, SET-CONT-140, SET-CONT-141, SET-CONT-142 | Same | All eighteen fields, with the Android help text as the placeholder; non-numeric values in numeric fields are dropped. | `js/ui/screens/collection/collectionEditorScreen.js` (`FILTER_DEFINITIONS`, `editTextField`) |

Quick chips:

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-143, SET-CONT-144, SET-CONT-145, SET-CONT-146, SET-CONT-147, SET-CONT-148 | Same | Movie genre chips. | `js/ui/screens/collection/collectionEditorScreen.js` (`QUICK_CHIP_SECTIONS`, `renderTmdbPicker`) |
| SET-CONT-149, SET-CONT-150, SET-CONT-151, SET-CONT-152, SET-CONT-153, SET-CONT-154 | Same | Series genre chips, shown when Type is Series. With Both on, the movie chips are shown instead. | `js/ui/screens/collection/collectionEditorScreen.js` (`QUICK_CHIP_SECTIONS`, `renderTmdbPicker`) |
| SET-CONT-155, SET-CONT-156, SET-CONT-157, SET-CONT-158, SET-CONT-159, SET-CONT-160, SET-CONT-161, SET-CONT-162, SET-CONT-163, SET-CONT-164, SET-CONT-165, SET-CONT-166, SET-CONT-167, SET-CONT-168, SET-CONT-169, SET-CONT-170, SET-CONT-171, SET-CONT-172, SET-CONT-173, SET-CONT-174, SET-CONT-175, SET-CONT-176, SET-CONT-177, SET-CONT-178, SET-CONT-179, SET-CONT-180, SET-CONT-181, SET-CONT-182, SET-CONT-183, SET-CONT-184, SET-CONT-185, SET-CONT-186, SET-CONT-187, SET-CONT-188 | Same | Same chips and values for languages, countries, keywords, studios, networks, watch providers and regions. | `js/ui/screens/collection/collectionEditorScreen.js` (`QUICK_CHIP_SECTIONS`, `renderTmdbPicker`) |

Presets:

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-189, SET-CONT-190, SET-CONT-191, SET-CONT-192, SET-CONT-193, SET-CONT-194, SET-CONT-195, SET-CONT-196, SET-CONT-197, SET-CONT-198, SET-CONT-199 | Same | Same eleven presets, types and IDs, in the same order. | `js/core/collections/collectionEditorModel.js` (`TMDB_PRESETS`) |

Trakt Lists:

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-CONT-116 | Same | Back row at the bottom, and the Back key. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTraktPicker`) |
| SET-CONT-117, SET-CONT-118 | Same | Same hints. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTraktPicker`) |
| SET-CONT-119 | Same | Default Both. Shown as a Type row plus a separate Both switch. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTraktPicker`) |
| SET-CONT-120, SET-CONT-121 | Same | Same sorts and directions, stepped through with OK. | `js/ui/screens/collection/collectionEditorScreen.js` (`renderTraktPicker`) |
| SET-CONT-122 | Different | Searching with both boxes empty shows the TMDB “Examples: …” text as the error. | `js/ui/screens/collection/collectionEditorScreen.js` (`searchTrakt`) |
| SET-CONT-123, SET-CONT-124 | Same | Add Source / Save Source. | `js/ui/screens/collection/collectionEditorScreen.js` (`addTraktFromInput`) |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-CONT-01 | Samsung and LG only | The Addons screen shows how many add-ons are linked and a sync status line. | `js/ui/screens/plugin/pluginScreen.js` (`buildSyncStatusText`) |
| L-CONT-02 | Samsung and LG only | Each plugin repository has an “Enable all” / “Disable all” button. | `js/ui/screens/plugin/pluginsScreenMethods-02-provider-rows.js` (`repositoryCard`) |

## Still to check

- Which TV models run plugin providers: the screen reports this from a runtime test.
- Focus position after Back from Addons, Plugins, Reorder and Collections.
