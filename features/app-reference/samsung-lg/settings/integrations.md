# Integrations — Samsung and LG

Source `7314b70d` (1.12.0). The hub and most Connected Services, TMDB and MDBList rows match, but many Usenet settings change nothing on Samsung and LG, the provider and indexer forms are one dialog per field, and playback webhooks are missing. Usenet sources and playback settings stay on the TV; they are not synced.

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-01 | Same | "Connected Services" row with the same description; opens its page. | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderIntegrationHub`) |
| SET-INT-02 | Same | "Usenet" row with the same description; opens its page. | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderIntegrationHub`) |
| SET-INT-03 | Same | "TMDB" row with the same description; opens its page. | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderIntegrationHub`) |
| SET-INT-04 | Same | "MDBList Ratings", "External ratings providers". | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderIntegrationHub`) |
| SET-INT-05 | Same | "Anime-Skip", "Anime intro/outro skip timestamps". | `js/ui/screens/settings/settingsScreenMethods-07-render-plugins-section.js` (`renderIntegrationHub`) |

## Connected Services

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-06 | Same | Same text. On by default, shown on only with a cloud-library account and disabled without one. | `js/ui/screens/settings/settingsIntegrationDetailDebridMarkup.js` (`renderDebridIntegrationMarkup`) |
| SET-INT-07 | Same | Same text, default Off, disabled until a resolver account is connected. | `js/ui/screens/settings/settingsIntegrationDetailDebridMarkup.js` (`renderDebridIntegrationMarkup`) |
| SET-INT-08 | Same | Shown only when resolving is on and more than one account can resolve. | `js/ui/screens/settings/settingsIntegrationDetailDebridMarkup.js` (`renderDebridIntegrationMarkup`), `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-09, SET-INT-10 | Different | Same rows, "Not set"/"Connected" and browser sign-in. On a connected account the confirmation focuses Disconnect first (Android lists Cancel first), so pressing OK twice removes the account. | `js/ui/screens/settings/settingsScreenMethods-03-render-text-dialog.js` (`refreshDebridDeviceAuthDialog`) |
| SET-INT-11 | Same | Default Off, shown only when resolving works; turning it on sets 2 links. | `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-12 | Different | Same choices (1, 2, 3, 5 links, default 2). The picker does not show the rate-limit warning. | `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-13 | Same | Same row and QR instruction; opens a page served by the TV. | `js/ui/screens/settings/settingsDebridFormatterPhone.js` (`openDebridFormatterPhoneConfig`) |
| SET-INT-14 | Same | Same text, default Off; applied to media server results. | `js/ui/screens/settings/settingsIntegrationDetailDebridMarkup.js` (`renderDebridIntegrationMarkup`), `js/core/debrid/debridStreamPresentationMethods-01-apply.js` (`apply`) |
| SET-INT-15 | Same | "Reset to Default" restores both saved templates at once. | `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-16 | Same | All streams, 5, 10, 20, 50 streams; default All. | `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-17 | Same | "Sort results" with the same six orders; default Original order. | `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-18, SET-INT-19 | Same | Same text and choices (All, 5, 10, 20, 50); default All. | `js/ui/screens/settings/settingsIntegrationDetailDebridMarkup.js` (`renderDebridIntegrationMarkup`), `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-20 | Same | Any, up to 5 GB, up to 10 GB, 5-20, 10-50, 20-100 GB; default Any. | `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |

### Web editor

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-158, SET-INT-159 | Same | "Formatter" (selected first) and "Filters & Sort" tabs; switching does not save. | `js/ui/screens/settings/phonePages/debridFormatterPage.js` (`buildDebridFormatterPage`) |
| SET-INT-160, SET-INT-161 | Same | Same template boxes and built-in defaults. | `js/ui/screens/settings/phonePages/debridFormatterPage.js` (`buildDebridFormatterPage`), `js/data/local/debridSettingsStore.js` (`DEBRID_SETTINGS_DEFAULTS`) |
| SET-INT-162, SET-INT-163, SET-INT-164, SET-INT-165, SET-INT-166 | Same | Number boxes 0-100; 0 or blank means no limit. | `js/ui/screens/settings/phonePages/debridFormatterPage.js` (`buildDebridFormatterPage`) |
| SET-INT-167 | Same | Same six orders. | `js/ui/screens/settings/phonePages/debridFormatterPage.js` (`buildDebridFormatterPage`) |
| SET-INT-168, SET-INT-169, SET-INT-170 | Same | Detailed Preset, Restore Default and Save Settings behave the same, with the same status messages. | `js/ui/screens/settings/phonePages/debridFormatterPage.js` (`buildDebridFormatterPage`), `js/ui/screens/settings/settingsDebridFormatterPhone.js` (`handleDebridFormatterPhoneRequest`) |

### Direct Debrid filters

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-21, SET-INT-22, SET-INT-23, SET-INT-24, SET-INT-25, SET-INT-26, SET-INT-27, SET-INT-28, SET-INT-29, SET-INT-30, SET-INT-31, SET-INT-32, SET-INT-33, SET-INT-34, SET-INT-35, SET-INT-36, SET-INT-37, SET-INT-38 | Different | Same rows, text, values, order and defaults. The picker saves each tick at once: there is no Clear or Save, Back does not undo, and focus starts on the first choice. Emptying a preferred list restores the built-in order. | `js/ui/screens/settings/settingsScreenHelpers-06-debrid-rule-rows.js` (`debridRuleRows`), `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |
| SET-INT-39, SET-INT-40, SET-INT-41 | Different | Same as above, and the language list has an extra "Original" choice before Unknown. | `js/ui/screens/settings/settingsScreenHelpers-06-debrid-rule-rows.js` (`debridRuleRows`), `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`), `js/data/local/debridSettingsStore.js` (`DEBRID_STREAM_LANGUAGES`) |
| SET-INT-42, SET-INT-43 | Different | Multi-line box split on commas and line breaks with duplicates removed. No "Enter one group per line." help and no Clear button. | `js/ui/screens/settings/settingsIntegrationDetailDebridActions.js` (`registerDebridIntegrationActions`) |

## Usenet

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-44 | Different | Default Off. The row says credentials stay on this TV and nothing syncs. The first-run prompt is "Enable built-in Usenet?" with a shorter message and Enable/Cancel. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-45 | Same | Same row and QR instruction. The TV does not show "Saved from phone: [name]" afterwards. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/ui/screens/settings/settingsUsenetPhone.js` (`openUsenetPhoneConfig`) |
| SET-INT-46 | Different | "Add NNTP provider" row, but it opens a chain of one-field dialogs instead of a form. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`) |
| SET-INT-47 | Different | "Add Newznab indexer" row, but it opens a chain of one-field dialogs instead of a form. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-48 | Different | Same description and default Off; titled "Indexer priority fallback". | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/core/usenet/builtInUsenetService.js` (`BuiltInUsenetService`) |
| SET-INT-49 | Different | Titled "Hide duplicates". The switch is saved but nothing reads it, so repeated releases are not hidden. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |

#### Source action menu

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-143 | Different | Edit runs the whole dialog chain again from Name; nothing is saved until the last step. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-144 | Different | Five priorities labelled "Priority 1" to "Priority 5", without "(highest)"/"(lowest)". | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-145 | Same | "Tune connections" for providers. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-146 | Different | A "Disable"/"Enable" entry instead of an "Enabled" Off/On entry. Providers also get "Test provider", indexers "Test connection", and both menus have Cancel. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-147, SET-INT-148 | Same | "Move up"/"Move down" appear only between entries of equal priority. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-149, SET-INT-150, SET-INT-151 | Same | "Delete source", then the same question with Cancel focused. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |

#### Tune connections

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-152, SET-INT-153 | Same | Cancel and Start (focused), with the same introduction text. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`openUsenetTuneDialog`), `js/ui/screens/settings/settingsUsenetDiagnostics.js` (`buildUsenetTuneView`) |
| SET-INT-154 | Different | Stop ends the test and keeps the dialog. Back closes the dialog (and stops the test) instead of leaving it open. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`openUsenetTuneDialog`), `js/ui/screens/settings/settingsUsenetDiagnostics.js` (`buildUsenetTuneView`) |
| SET-INT-155, SET-INT-156, SET-INT-157 | Same | Apply when a change is recommended; otherwise Run again and Close. Same progress and result messages. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`openUsenetTuneDialog`), `js/ui/screens/settings/settingsUsenetDiagnostics.js` (`buildUsenetTuneView`) |

#### Add NNTP provider and Edit NNTP provider

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-177 | Missing | The provider dialogs have no "Set up from phone" button; only the page row above. |  |
| SET-INT-178, SET-INT-179 | Same | Name and server host are required. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`), `js/data/local/usenetSourcesStore.js` (`validateUsenetProvider`) |
| SET-INT-180 | Different | A fixed list (563, 119, 443, 80, 8119), no typed port. Editing a provider with another port highlights 563, and OK replaces the saved port. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`) |
| SET-INT-181 | Different | A choice of "TLS (nntps)" or "Plain (nntp)"; the port does not swap with it. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`) |
| SET-INT-182, SET-INT-183 | Same | Text username and masked password, both optional. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`) |
| SET-INT-184 | Different | A fixed list (5, 10, 20, 40, 50), default 20, no typed number. Editing a provider with another allowance highlights 5, and OK replaces the saved value. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`) |
| SET-INT-185 | Different | Each dialog can be cancelled, which drops the whole chain; there is no single form. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`) |
| SET-INT-186 | Different | Not in the dialogs. "Test provider" is in the saved provider's action menu and on the phone page; the result shows in the row. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |
| SET-INT-187 | Different | No Save button: the provider is written after the last step (Priority). | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetProviderWizard`) |

#### Add Newznab indexer and Edit Newznab indexer

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-188 | Missing | No "Set up from phone" button inside the indexer dialogs. |  |
| SET-INT-189, SET-INT-190, SET-INT-191, SET-INT-192 | Same | Name, URL, API path (default /api) and masked API key. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-193 | Different | "Use global setting", 100, 200, 500, 1000; there is no Unlimited. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-194 | Different | Automatic, Forced Query, Both (default Automatic), without the explanation. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-195 | Missing | No Advanced section; the TV chain asks every offered field in turn. |  |
| SET-INT-196, SET-INT-197 | Different | Not on the TV. Both switches are only on the phone page (same defaults). | `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |
| SET-INT-198, SET-INT-199 | Different | Text steps with no help text or shown default. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-200 | Different | "25 s", 5, 10, 15, 20, 30, 45, 60, 90 s. A custom timeout is not listed, so pressing OK on the highlighted 25 s replaces it. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-201, SET-INT-202 | Different | Empty text step (blank uses the global setting), with no explanation. The download agent is not sent on Samsung or LG playback (see SET-INT-71). After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): the download agent step is hidden on Samsung and LG. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-203 | Different | Each dialog can be cancelled, which drops the whole chain. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |
| SET-INT-204 | Different | Not in the dialogs. "Test connection" is in the saved indexer's action menu and on the phone page. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |
| SET-INT-205 | Different | No Save button: the indexer is written after the last step. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`bindUsenetIndexerWizard`) |

### Search results

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-50 | Different | Titled "Custom source name"; same effect. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-51 | Different | "Source name format" is a plain text box on the TV (preview and Insert variable only on the phone). The saved format is not read when results are built, so it changes nothing. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-52 | Different | TV Filters holds only the five release limits (SET-INT-61 to 65); category rules are on the phone page only. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |
| SET-INT-53 | Different | TV Sort priority offers Sort results, preferred audio language and preferred subtitle language; the ordered criteria list is on the phone only. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-54 | Same | "Edit sorting from phone" with the same description. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-55 | Same | "Maximum results": No limit, 10, 25, 50, 100, 200, 500; default 50. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-56 | Different | Same title and choices, but the default is Auto, not 200. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/data/local/usenetSourcesStore.js` (`USENET_SOURCE_DEFAULTS`) |
| SET-INT-57 | Different | Titled "Progressive results"; default Off and it works. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-58 | Different | Titled "Available first"; default Off and it works. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-59 | Different | "Use Debrid formatting" is shown but nothing reads it: results keep their usual details. Turning it on only hides Show release names. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-60 | Same | Default On; hidden when Use Debrid formatting is on. | `js/core/usenet/usenetRelease.js` (`usenetArrange`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-61 | Same | No limit, 480p, 720p, 1080p, 2160p. | `js/core/usenet/usenetRelease.js` (`usenetArrange`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-62 | Different | Titled "Maximum size"; same choices. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-63 | Different | Titled "Maximum age", values shown as "30d" and so on; same choices. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-64 | Different | Titled "Exclude low quality"; default On. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-65 | Different | Titled "Exclude full disc", no explanation; default Off. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-66 | Different | No sorting profile on the TV; the five profiles and a custom one are on the phone page. | `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |
| SET-INT-67 | Different | TV has "Preferred audio language" (default Any) with a shorter list, plus a subtitle language; the profile language is on the phone. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |
| SET-INT-68 | Different | Choices read "Quality", "Largest", "Smallest", "Newest", "Indexer"; default Quality. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-123, SET-INT-124, SET-INT-125, SET-INT-126, SET-INT-127, SET-INT-128, SET-INT-129, SET-INT-130, SET-INT-131 | Different | No category pickers on the TV; these filters can only be set on the phone page. | `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-132, SET-INT-133, SET-INT-134, SET-INT-135, SET-INT-136 | Different | Required, Excluded, Included, Preferred and preference order exist only on the phone page. | `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |
| SET-INT-137, SET-INT-138, SET-INT-139 | Different | Criteria order, Smallest first and Oldest first exist only on the phone page. | `js/ui/screens/settings/phonePages/usenetSourcesPage.js` (`buildUsenetSourcesPage`), `js/ui/screens/settings/settingsUsenetPhone.js` (`handleUsenetPhoneRequest`) |

### Playback and engine

On Samsung and LG the engine settings are saved but not sent with the playback request; only the Vega (Amazon) path sends them.

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-69 | Different | Same title and text, default Off. Used by Test provider and Tune connections, but not sent to the engine for playback. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`), `js/core/usenet/usenetResolver.js` (`resolve`) |
| SET-INT-70 | Different | Titled "Search User-Agent"; used for indexer requests. Edit with Reset. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-71 | Different | Titled "Download User-Agent". The custom value is not sent with Samsung or LG playback requests. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-72, SET-INT-73 | Different | "Automatic Usenet fallback" and "Maximum Fallback Attempts" are shown and saved (Off, 5), but nothing reads them: a failed stream is not replaced. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-74 | Different | Titled "Hole filling"; default Off. No effect on Samsung or LG. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-75, SET-INT-76 | Different | Same titles, ranges and defaults (5 and 2). No effect on Samsung or LG. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-77 | Different | Titled "Prefetch results". Nothing reads it, so it does nothing. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-78 | Different | Same text, default On. Not sent on Samsung or LG, so switching it has no effect. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-79, SET-INT-80 | Different | Same text, default On. No effect on Samsung or LG. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-81 | Different | "Pre-warm Usenet Engine" is saved but nothing reads it. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-82 | Different | Low memory, Balanced, Throughput (Low memory default on low-memory TVs). No effect on Samsung or LG. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-83 | Different | Titled "Read ahead"; same choices. No effect on Samsung or LG. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-84 | Different | Same choices, default Automatic. No effect on Samsung or LG. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): hidden on Samsung and LG. | `js/core/usenet/usenetResolver.js` (`vegaEngineOptions`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |

#### Diagnostics

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-140, SET-INT-141 | Same | Same choices and defaults (Last 30 days, All). | `js/ui/screens/settings/settingsUsenetDiagnostics.js` (`buildUsenetDiagnosticsBody`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |
| SET-INT-142 | Same | "Reset statistics" with the same question and Cancel/Clear. | `js/ui/screens/settings/settingsUsenetDiagnostics.js` (`buildUsenetDiagnosticsBody`), `js/ui/screens/settings/settingsIntegrationDetailUsenet.js` (`renderUsenetIntegrationDetail`) |

## TMDB

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-85 | Same | Default Off; other rows are disabled while off. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |
| SET-INT-86, SET-INT-87 | Same | Same text; defaults Off and On. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |
| SET-INT-88 | Different | Same language list by name, default English, but no uppercase code is shown on the right. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`), `js/ui/screens/settings/settingsScreenHelpers-05-mask-value.js` (`tmdbLanguageOptions`) |
| SET-INT-89, SET-INT-90, SET-INT-91, SET-INT-92, SET-INT-93, SET-INT-94, SET-INT-95 | Same | Same text, all On by default. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |
| SET-INT-96 | Same | Default Off. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |
| SET-INT-97, SET-INT-98, SET-INT-99 | Same | Same text, On by default. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |

## MDBList

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-100 | Same | Default Off. | `js/ui/screens/settings/settingsIntegrationDetailMdblist.js` (`renderMdblistIntegrationDetail`) |
| SET-INT-101 | Different | Same text, but ratings are fetched only with a typed API key: an account connected in Tracking is not used. When an account is connected the row says "Using connected account" even so, and hides any saved key. After [PR 20](https://github.com/tacodong/NuvioPlusIPTV-SmartTV/pull/20): the connected account is used when no key is typed. | `js/ui/screens/settings/settingsIntegrationDetailMdblist.js` (`renderMdblistIntegrationDetail`), `js/data/repository/mdbListRepository.js` (`getRatingsForMeta`) |
| SET-INT-102 | Same | Default Off. | `js/ui/screens/settings/settingsIntegrationDetailMdblist.js` (`renderMdblistIntegrationDetail`) |
| SET-INT-103, SET-INT-104, SET-INT-105, SET-INT-106, SET-INT-107, SET-INT-108, SET-INT-109, SET-INT-110 | Same | Same eight sources, all On, same starting order. | `js/ui/screens/settings/settingsIntegrationDetailMdblist.js` (`renderMdblistIntegrationDetail`), `js/data/local/mdbListSettingsStore.js` (`MDBLIST_RATING_ORDER`) |
| SET-INT-111 | Same | Reorder button; Up/Down moves, OK confirms, Back cancels. | `js/ui/screens/settings/settingsIntegrationDetailMdblist.js` (`renderMdblistIntegrationDetail`), `js/ui/screens/settings/settingsScreenMethods-14-activate-focused.js` (`onKeyDown`) |
| SET-INT-171, SET-INT-172 | Same | Cancel and Clear. The dialog omits the "overrides your connected account" help. | `js/ui/screens/settings/settingsIntegrationDetailMdblist.js` (`renderMdblistIntegrationDetail`) |
| SET-INT-173 | Different | Checks the key and shows "Saving..."; an invalid key shows its message inside the dialog, not as a pop-up toast. | `js/ui/screens/settings/settingsIntegrationDetailMdblist.js` (`renderMdblistIntegrationDetail`) |

## Anime Skip

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-112 | Same | Default Off. | `js/ui/screens/settings/settingsIntegrationDetailAnimeskip.js` (`renderAnimeskipIntegrationDetail`) |
| SET-INT-113 | Different | Masked ID or "Not set", but the dialog has no help line saying where to create an ID and no placeholder. | `js/ui/screens/settings/settingsIntegrationDetailAnimeskip.js` (`renderAnimeskipIntegrationDetail`) |
| SET-INT-174 | Same | Cancel and Back discard. | `js/ui/screens/settings/settingsIntegrationDetailAnimeskip.js` (`renderAnimeskipIntegrationDetail`) |
| SET-INT-175 | Missing | No Clear button; delete the text and Save. |  |
| SET-INT-176 | Different | Saves the trimmed text without checking it, so a wrong Client ID is accepted. | `js/ui/screens/settings/settingsIntegrationDetailAnimeskip.js` (`renderAnimeskipIntegrationDetail`) |

## Playback webhooks

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-INT-114, SET-INT-115, SET-INT-116, SET-INT-117, SET-INT-118, SET-INT-119, SET-INT-120, SET-INT-121, SET-INT-122 | Missing | No webhook setting, sender or English text anywhere in the app. |  |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-INT-01 | Samsung and LG only | TMDB page: "TMDB API key" row for your own key, checked with TMDB; the app reloads after saving. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |
| L-INT-02 | Samsung and LG only | TMDB page: "Prefer original-language titles and synopses" switch. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |
| L-INT-03 | Samsung and LG only | TMDB page: "Original languages" picker that limits which titles show in their original language. | `js/ui/screens/settings/settingsIntegrationDetailTmdb.js` (`renderTmdbIntegrationDetail`) |

## Still to check

- On each TV brand: whether the phone pages (Web editor, Usenet) open, and whether provider article statistics fill in.
- Whether the published build can start Premiumize sign-in (it shows "not configured" without a client ID).
- Whether the Samsung or LG engine has its own built-in values for the settings the app does not send.
- Where focus lands after the last step of the provider and indexer dialogs.
