# Integrations — Android TV

Open **Settings → Integrations** for connected link services, Usenet, TMDB metadata, MDBList scores and Anime Skip timestamps. This hub is titled **Integrations** and says “Manage available integrations”. OK opens the focused row; Back from the child returns to that integration's entry. Playback webhooks are a separate route under **Live TV & extras → Webhooks**; it is included here because it sends playback events to an integration. **Screenshot.** `tv-settings-integrations.jpg`

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-01 | Connected Services | Experimental cloud account sources | Open | — | Integrations hub | Opens link resolution and cloud library settings. | — |
| SET-INT-02 | Usenet | Providers, indexers, playback and diagnostics | Open | — | Integrations hub | Opens built-in search and playback tuning. | — |
| SET-INT-03 | TMDB | Metadata enrichment controls | Open | — | Integrations hub | Opens metadata settings. | — |
| SET-INT-04 | MDBList | External ratings providers | Open | — | Integrations hub | Opens external rating display settings. | — |
| SET-INT-05 | Anime Skip | Anime intro/outro skip timestamps | Open | — | Integrations hub | Opens the Anime Skip service settings. | — |

**Code.** `ui/screens/settings/SettingsScreen.kt` → `IntegrationSettingsSection` and integration hub dispatch.

## Connected Services

“Connect accounts for links and library access”. The first note says “These integrations are experimental and may be kept, changed, or removed later.” Torbox and Premiumize are visible; the hidden Real-Debrid definition is not a third selectable service. A service is selectable for resolution only when connected and capable of resolving links. **Screenshot.** `tv-settings-connected-services.jpg`

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-06 | Cloud library | Browse and play files already in your connected accounts. | Off, **On when connected** | `debrid_settings` · `cloud_library_enabled` | Enabled with a cloud-library account | Shows the remote cloud file library. | Account |
| SET-INT-07 | Resolve playable links | Ask a connected service for playable links when a result needs it. This may add the item to that service. | **Off**, On | `debrid_settings` · `debrid_enabled` | Connected resolver required to take effect | Lets a connected service resolve playable links. | Account |
| SET-INT-08 | Resolve with | Choose which connected account handles playable links. | **First connected resolver**, Torbox, Premiumize | `debrid_settings` · `preferred_resolver_provider_id` | Resolve playable links on and both providers connected | Selects the service that handles resolution. | Account |
| SET-INT-09 | Torbox | Link your Torbox account in the browser. | **Not set**, Connected | `debrid_settings` · `torbox_api_key` | Always | Opens browser sign-in or disconnects a linked Torbox account. | Account (credential sync) |
| SET-INT-10 | Premiumize | Link your Premiumize account in the browser. | **Not set**, Connected | `debrid_settings` · `premiumize_api_key` | Always | Opens browser sign-in or disconnects a linked Premiumize account. | Account (credential sync) |
| SET-INT-11 | Prepare links | Resolve playable links before playback starts. | **Off**, On | `debrid_settings` · `instant_playback_preparation_limit` | Playable link resolution effective | Resolves links before Watch is pressed. | Account |
| SET-INT-12 | Links to prepare | — | 1 link, **2 links**, 3 links, 5 links | `debrid_settings` · `instant_playback_preparation_limit` | Prepare links on | Caps how many links are prepared per result list. | Account |
| SET-INT-13 | Web editor | Configure source display, filters, and sorting from another device. | Open web editor | `debrid_settings` · `debrid_stream_name_template`, `debrid_stream_description_template`, `stream_preferences` | Always | Opens a QR overlay and local editor for source formatting and preferences. | Account (saved entries) |
| SET-INT-14 | Use for media servers | Show media server results with these templates instead of their usual details. | **Off**, On | `debrid_settings` · `debrid_format_server_results` | Always | Applies source templates to media-server streams. | Account |
| SET-INT-15 | Reset formatting | Restore default source formatting. | Reset | `debrid_settings` · template keys | Always | Restores the built-in name and description templates. | Account |
| SET-INT-16 | Max results | Limit how many Direct Debrid sources appear. | **All streams**, 5 streams, 10 streams, 20 streams, 50 streams | `debrid_settings` · `stream_preferences.maxResults` | Playable link resolution effective | Limits Direct Debrid results after filtering and sorting. | Account |
| SET-INT-17 | Sort results | Choose how results are ordered. | **Original order**, Best quality first, Largest first, Smallest first, Best audio first, Language first | `debrid_settings` · `stream_preferences.sortCriteria` | Playable link resolution effective | Sets the ordering criteria for Direct Debrid. | Account |
| SET-INT-18 | Per resolution limit | Cap repeated 2160p, 1080p, 720p results after sorting. | **All streams**, 5 streams, 10 streams, 20 streams, 50 streams | `debrid_settings` · `stream_preferences.maxPerResolution` | Playable link resolution effective | Removes excess repeats per resolution. | Account |
| SET-INT-19 | Per quality limit | Cap repeated BluRay, WEB-DL, REMUX results after sorting. | **All streams**, 5 streams, 10 streams, 20 streams, 50 streams | `debrid_settings` · `stream_preferences.maxPerQuality` | Playable link resolution effective | Removes excess repeats per source quality. | Account |
| SET-INT-20 | Size range | Filter streams by file size. | **Any**, Up to 5GB, Up to 10GB, 5-20GB, 10-50GB, 20-100GB | `debrid_settings` · `stream_preferences.sizeMinGb`, `sizeMaxGb` | Playable link resolution effective | Drops streams outside the selected bounds. | Account |

OK chooses and closes **Resolve with**, **Links to prepare**, **Max results**, **Sort results** or **Size range**; Back discards. **Links to prepare** warns “Use a lower count when possible. Connected services may rate-limit how many links can be resolved in a time period. Opening a movie or episode can count toward those limits even if you do not press Watch, because the links are prepared ahead of time.” The Web editor overlay says “Scan this QR code on your phone to configure Debrid source settings.” When no resolver is connected, the account section is preceded by “Connect an account first.”

**Connect Torbox / Connect Premiumize** opens a 620 dp centered dialog and starts sign-in. At first it says “Starting secure sign-in...”. Once a code arrives, it says “Scan the QR and enter this code to approve Nuvio.” and shows a 196 dp QR, then the user code and verification URL. While polling it says “Waiting for approval...”. Approval saves the credential and closes the dialog. Failure uses “Could not start sign-in.” or a short provider error; missing configuration says “This sign-in method is not configured in this build.”; expiry says “This code expired. Try again.” **Cancel** and Back dismiss. **Retry** appears after starting finishes without an active session. If already connected, **Disconnect Torbox / Disconnect Premiumize** shows “[service] is connected on this device.”, then **Cancel**, **Disconnect**; Disconnect removes the credential and closes. The status row never shows the stored credential.

### Web editor

**Web editor** shows the QR and local address. **Close** or Back returns to the TV row. In a phone browser the editor says **Customize Debrid streams** and “Adjust stream labels, filters, and sorting used for Direct Debrid results.” Tabs switch between unsaved drafts; changing tabs does not save.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-158 | Formatter | — | **Selected**, inactive | — | First tab | Shows template fields. | — |
| SET-INT-159 | Filters & Sort | — | Inactive, selected | — | Second tab | Shows Stream rules. | — |
| SET-INT-160 | Name Template | — | **Resolution shorthand + service + Instant** (Direct if resolution is missing), custom | `debrid_settings` · `debrid_stream_name_template` | Formatter selected | Formats the source name; the default omits Instant on Usenet and server results. | Account |
| SET-INT-161 | Description Template | — | **Built-in multiline description**, custom | `debrid_settings` · `debrid_stream_description_template` | Formatter selected | Formats the source details below its name. | Account |
| SET-INT-162 | Max results | — | 0–100 displayed range, step 1 stream; **0 (all)** | `stream_preferences.maxResults` | Filters & Sort selected | Caps the total after filtering and sorting. | Account |
| SET-INT-163 | Per Resolution | — | 0–100 displayed range, step 1 stream; **0 (all)** | `stream_preferences.maxPerResolution` | Filters & Sort selected | Caps repeats within a resolution. | Account |
| SET-INT-164 | Per Quality | — | 0–100 displayed range, step 1 stream; **0 (all)** | `stream_preferences.maxPerQuality` | Filters & Sort selected | Caps repeats within a release quality. | Account |
| SET-INT-165 | Min Size GB | — | 0–100 displayed range, step 1 GB; **0 (no minimum)** | `stream_preferences.sizeMinGb` | Filters & Sort selected | Applies the lower size bound. | Account |
| SET-INT-166 | Max Size GB | — | 0–100 displayed range, step 1 GB; **0 (no maximum)** | `stream_preferences.sizeMaxGb` | Filters & Sort selected | Applies the upper size bound. | Account |
| SET-INT-167 | Sort | — | **Original order**, Best quality first, Largest first, Smallest first, Best audio first, Language first | `stream_preferences.sortCriteria` | Filters & Sort selected | Replaces the active ordering criteria. | Account |
| SET-INT-168 | Detailed Preset | — | Load preset | Unsaved templates | Either tab | Replaces only the two draft templates with the detailed preset. | — |
| SET-INT-169 | Restore Default | — | Load defaults | Unsaved templates and rules | Either tab | Resets the two templates and the rules in the browser, unlike TV Reset formatting, which immediately resets only the saved templates. | — |
| SET-INT-170 | Save Settings | — | Save | Templates and stream preferences | Either tab | Submits both tabs together; new stream results use the saved values. | Account |

**Template fields** displays non-interactive examples, in order: resolution, quality, visual tags joined with ` | `, audio tags joined with ` | `, matched release tags joined with ` | `, formatted file size, bitrate, age, tier, language flags joined with spaces, and Ready / Not Ready for cache status. The built-in description uses title and year; quality, visual tags and encode; audio tags and channels; size, release group and indexer; cache status and service (service alone for Usenet and media servers); filename, in that line order. Missing attributes do not print their placeholders. **Detailed Preset** puts resolution, quality, visual tags and tier in the name, and groups title, source/video, audio/languages, size/bitrate/age and service/indexer/release group in the description.

Under **Stream rules**, three checkbox groups (Preferred, Required, Excluded) appear for each criterion in this order: resolutions, qualities, visual tags, audio tags, channels, encodes, languages. They use the values listed below, except the browser puts 3D immediately after 10bit and SDR after AI; browser languages omit Polish, Czech and Latino. **Required release groups** and **Excluded release groups** are multiline fields after the checkboxes. The browser splits release groups by line (unlike the TV input, which also splits commas). Blank and negative numeric entries submit zero. Save displays “Saving…” then “Saved. New streams will use these settings.” or “Could not save” / the returned validation message. Both template fields must be submitted; a missing field produces “Both templates are required”. If initial loading fails: “Could not load Debrid settings”. See `core/server/DebridFormatterWebPage.kt`, `DebridFormatterConfigServer.kt`, `core/debrid/DebridStreamFormatterDefaults.kt`.

### Direct Debrid filters

These controls are below Size range and only appear while playable resolution is effective. Preferred boosts ordering; required keeps only matches; excluded removes matches. Required and excluded sets start empty. Preferred sets initially use their built-in orders except languages, which start empty. Each picker uses options of its criterion; release groups instead accept a text list. The backing store is `debrid_settings` under `stream_preferences`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-21 | Preferred resolutions | Sort selected resolutions first, in default order. | **All**, resolutions below | `preferredResolutions` | Resolution active | Ranks matching resolutions above others. | Account |
| SET-INT-22 | Required resolutions | Only show selected resolutions. | **None**, resolutions below | `requiredResolutions` | Resolution active | Keeps selected resolutions. | Account |
| SET-INT-23 | Excluded resolutions | Hide selected resolutions. | **None**, resolutions below | `excludedResolutions` | Resolution active | Drops selected resolutions. | Account |
| SET-INT-24 | Preferred qualities | Sort selected qualities first, in default order. | **All**, qualities below | `preferredQualities` | Resolution active | Ranks matching release qualities higher. | Account |
| SET-INT-25 | Required qualities | Only show selected source qualities. | **None**, qualities below | `requiredQualities` | Resolution active | Keeps selected qualities. | Account |
| SET-INT-26 | Excluded qualities | Hide selected source qualities. | **None**, qualities below | `excludedQualities` | Resolution active | Drops selected qualities. | Account |
| SET-INT-27 | Preferred visual tags | Sort DV, HDR, 10bit, IMAX and similar tags. | **All**, visual tags below | `preferredVisualTags` | Resolution active | Ranks matching HDR and visual tags higher. | Account |
| SET-INT-28 | Required visual tags | Require DV, HDR, 10bit, IMAX, SDR and similar tags. | **None**, visual tags below | `requiredVisualTags` | Resolution active | Keeps streams with selected tags. | Account |
| SET-INT-29 | Excluded visual tags | Hide DV, HDR, 10bit, 3D and similar tags. | **None**, visual tags below | `excludedVisualTags` | Resolution active | Drops streams with selected tags. | Account |
| SET-INT-30 | Preferred audio tags | Sort Atmos, TrueHD, DTS, AAC and similar tags. | **All**, audio tags below | `preferredAudioTags` | Resolution active | Ranks matching audio tags higher. | Account |
| SET-INT-31 | Required audio tags | Require Atmos, TrueHD, DTS, AAC and similar tags. | **None**, audio tags below | `requiredAudioTags` | Resolution active | Keeps streams with selected audio tags. | Account |
| SET-INT-32 | Excluded audio tags | Hide selected audio tags. | **None**, audio tags below | `excludedAudioTags` | Resolution active | Drops streams with selected audio tags. | Account |
| SET-INT-33 | Preferred channels | Sort preferred channel layouts first. | **All**, channels below | `preferredAudioChannels` | Resolution active | Ranks matching layouts higher. | Account |
| SET-INT-34 | Required channels | Only show selected channel layouts. | **None**, channels below | `requiredAudioChannels` | Resolution active | Keeps selected layouts. | Account |
| SET-INT-35 | Excluded channels | Hide selected channel layouts. | **None**, channels below | `excludedAudioChannels` | Resolution active | Drops selected layouts. | Account |
| SET-INT-36 | Preferred encodes | Sort AV1, HEVC, AVC and similar encodes. | **All**, encodes below | `preferredEncodes` | Resolution active | Ranks matching codecs higher. | Account |
| SET-INT-37 | Required encodes | Require AV1, HEVC, AVC and similar encodes. | **None**, encodes below | `requiredEncodes` | Resolution active | Keeps selected codecs. | Account |
| SET-INT-38 | Excluded encodes | Hide selected encodes. | **None**, encodes below | `excludedEncodes` | Resolution active | Drops selected codecs. | Account |
| SET-INT-39 | Preferred languages | Sort preferred audio languages first. | **None**, languages below | `preferredLanguages` | Resolution active | Ranks selected languages higher. | Account |
| SET-INT-40 | Required languages | Only show streams with selected languages. | **None**, languages below | `requiredLanguages` | Resolution active | Keeps matches for the selected languages. | Account |
| SET-INT-41 | Excluded languages | Hide streams where every language is excluded. | **None**, languages below | `excludedLanguages` | Resolution active | Keeps multilingual results if at least one language is not excluded. | Account |
| SET-INT-42 | Required release groups | Only show selected release groups. | **Empty**, text list | `requiredReleaseGroups` | Resolution active | Keeps matching release groups. | Account |
| SET-INT-43 | Excluded release groups | Hide selected release groups. | **Empty**, text list | `excludedReleaseGroups` | Resolution active | Drops matching release groups. | Account |

The multi-choice dialog title matches its row. Ordered choices:

- Resolutions: 2160p, 1440p, 1080p, 720p, 576p, 480p, 360p, Unknown.
- Qualities: BluRay REMUX, BluRay, WEB-DL, WEBRip, HDRip, HC HD-Rip, DVDRip, HDTV, CAM, TS, TC, SCR, Unknown.
- Visual tags: HDR+DV, DV Only, HDR Only, HDR10+, HDR10, DV, HDR, HLG, 10bit, IMAX, SDR, 3D, AI, H-OU, H-SBS, Unknown.
- Audio tags: Atmos, DD+, DD, DTS:X, DTS-HD MA, DTS-HD, DTS-ES, DTS, TrueHD, OPUS, FLAC, AAC, Unknown.
- Channels: 7.1, 6.1, 5.1, 2.0, Unknown.
- Encodes: AV1, HEVC, AVC, XviD, DivX, Unknown.
- Languages: English, Hindi, Italian, Spanish, French, German, Portuguese, Polish, Czech, Latino, Japanese, Korean, Chinese, Hebrew, Multi, Unknown.

Focus starts on the first selected choice, or the first choice when none is selected. Up and Down move through the list, OK toggles the focused check mark. Beneath the list, **Clear** empties the draft, **Save** writes it in list order and closes, and Back discards. Saving an empty preferred resolution, quality, visual, audio, channel or encode list restores its built-in order. A release group dialog uses the row title and “Enter one group per line.” The field gets initial focus. **Clear** empties the draft, while **Save**, keyboard Done or Enter trims names, splits on commas and line breaks, discards blank entries and keeps only the first occurrence of a duplicate before saving. Back discards.

**Code.** `ui/screens/settings/DebridSettingsScreen.kt` → `DebridSettingsContent`, `debridRuleRows`, `DebridDeviceAuthDialog`, `DebridSizeRangeDialog`, `DebridMultiChoiceDialog`, `DebridTextListDialog`; `DebridSettingsViewModel.kt`; `data/local/DebridSettingsDataStore.kt`; `core/debrid/DebridProvider.kt`; `domain/model/DebridSettings.kt`; `core/sync/ProviderCredentialSyncService.kt`.

## Usenet

“Providers, indexers, playback and diagnostics”. The page shows the built-in source switch, then **NNTP providers**, **Newznab indexers**, **Search results**, **Playback and engine**, **Diagnostics**. Empty provider and indexer sections start expanded and say “None added yet”; configured sections start collapsed. OK toggles each header independently. Provider connections deliver articles; indexers find NZB files that name the articles to download. The source configuration is per profile; playback tuning is device-wide. **Screenshot.** `tv-settings-usenet.jpg`

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-44 | Search built-in indexers | Find NZBs and play them directly with your providers. API keys and logins are saved in this profile and sync, encrypted, with your playlists. | **Off**, On | Usenet source config · `enabled`, `firstUseAccepted` | Source config loaded | Enables the built-in result source; first enable asks for consent. | Live TV setup sync / Drive backup |
| SET-INT-45 | Set up from phone | Use your phone to edit Usenet sources and result labels. | Open QR | Usenet source config | Source config loaded | Opens the temporary local editor; blank phone credential fields keep saved credentials for the same server. | Live TV setup sync / Drive backup (saved settings) |
| SET-INT-46 | Add NNTP provider | Provider priority hint | Open form | Source config · `providers` | Provider section open | Adds a download server. | Live TV setup sync / Drive backup |
| SET-INT-47 | Add Newznab indexer | Indexer hint | Open form | Source config · `indexers` | Indexer section open | Adds an indexer searched for titles. | Live TV setup sync / Drive backup |
| SET-INT-48 | Search lower priorities only as fallback | Off: every indexer is searched. On: lower-priority indexers are only searched when the higher ones find nothing, which saves API hits. | **Off**, On | Source config · `indexerFallback` | Indexer section open | Changes search from all enabled indexers to priority groups. | Live TV setup sync / Drive backup |
| SET-INT-49 | Hide repeated releases | Show each release once. Prefer copies with matching languages, then the indexer with the highest priority. | **Off**, On | Source config · `hideDuplicates` | Indexer section open | Deduplicates releases across indexers. | Live TV setup sync / Drive backup |

On a profile's first switch-on, **Built-in Usenet** says:

> Nuvio connects to your indexers and Usenet providers directly from this device, with your own accounts. Nothing goes through a Nuvio or shared server.
>
> • Your indexers and providers see this device's IP address, like any other app you use at home.
> • API keys and logins are saved in this profile and sync, encrypted, with your playlists.
> • Every search uses API hits on each enabled indexer. For indexers with low limits, give them a lower priority and turn on Search lower priorities only as fallback.
> • Each indexer and provider still applies its own rules and limits.

**Cancel** or Back leaves it off. **Turn on** enables it and saves acceptance. Up/Down scrolls the notice by 60% of the viewport while text remains; focus stays on the buttons. If enabled without an enabled provider and an enabled indexer, the page says “Add and enable at least one provider and one indexer to search.” See `BuiltInUsenetNoticeDialog.kt`.

The phone panel says “Scan this QR code with a phone on the same network to edit Usenet sources, the addon name and result labels.” Status after a save: “Saved from phone: [name]”. The source action dialog is titled with the selected source. Back dismisses it. Up/Down moves between the entries below and OK selects the focused entry.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-143 | Edit | — | Open form | Source configuration | Every source | Opens the existing provider or indexer form without applying changes. | — |
| SET-INT-144 | Priority | Current priority | **1 (highest)**, Priority 2, Priority 3, Priority 4, 5 (lowest) | Provider or indexer · `priority` | Every source | Reorders the source within the priority-ranked list. | Live TV setup sync / Drive backup |
| SET-INT-145 | Tune connections | Find the connection limit, port and connection allowance that work best on this network | Open tuner | Provider · `port`, `tls`, `connections` on Apply | Provider action menu | Runs or reviews an optional connection and throughput measurement. | Live TV setup sync / Drive backup (applied values) |
| SET-INT-146 | Enabled | — | Off, **On** | Provider or indexer · `enabled` | Every source | Toggles inclusion immediately and closes the action menu. | Live TV setup sync / Drive backup |
| SET-INT-147 | Move up | — | Move one position | Ordered provider or indexer list | Previous entry has the same priority | Moves up within the current priority and closes the action menu. | Live TV setup sync / Drive backup |
| SET-INT-148 | Move down | — | Move one position | Ordered provider or indexer list | Next entry has the same priority | Moves down within the current priority and closes the action menu. | Live TV setup sync / Drive backup |
| SET-INT-149 | Delete source | — | Open confirmation | Ordered provider or indexer list | Every source | Asks whether to remove the selected source and its credential. | — |
| SET-INT-150 | Cancel | — | Dismiss | — | Delete source confirmation | Closes without deleting. Back does the same. | — |
| SET-INT-151 | Delete source | — | Confirm removal | Source configuration | Delete source confirmation | Removes the selected source and closes the dialog. | Live TV setup sync / Drive backup |

**Priority** for a provider says “Providers with the same priority share traffic. Lower priorities are only used for articles the higher ones are missing.” For an indexer it says “Priority orders your indexers. It decides which copy of a repeated release is kept when Hide repeated releases is on, and which indexers are searched first when Search lower priorities only as fallback is on.” OK saves and closes, Back leaves the priority unchanged. Equal-priority indexers are searched together in fallback mode. **Delete source** says “Remove this source and its saved credentials from this profile?”

#### Tune connections

**Tune [provider]** starts without running a test. The intro reads: “Checks how many connections the account accepts, then measures the download speed on the provider’s ports and with more and more connections. It takes about two minutes and downloads a lot of test data: often more than 1 GB, and up to about 4 GB on a fast line. It counts against a block account. Do not play anything meanwhile. Other devices using this account at the same time lower the limit found. Nothing is saved until you apply the result.” The primary button regains focus as the phase changes; Left/Right reaches the secondary button if present, and OK invokes the focused action.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-152 | Cancel | — | Dismiss | — | Before running, or after a changed recommendation; left button | Closes without writing provider values. | — |
| SET-INT-153 | Start | — | Run | — | Before running; right, initially focused | Starts the limit and throughput test. | — |
| SET-INT-154 | Stop | — | Stop | — | While running; only button | Stops the test but leaves the dialog open. Back does the same. | — |
| SET-INT-155 | Apply | — | Save recommendation | Provider · `port`, `tls`, `connections` | Successful result differing from the saved provider; right button | Writes the recommended values. | Live TV setup sync / Drive backup |
| SET-INT-156 | Run again | — | Run | — | Stopped, failed, or no applicable change; left button | Starts a fresh measurement. | — |
| SET-INT-157 | Close | — | Dismiss | — | Stopped, failed, or no applicable change; right button | Closes the report without changing settings. Back does the same. | — |

Progress displays “Connecting to the provider…”, “Checking the connection limit: [count] accepted so far…”, “Measuring port [port] with [count] connections…”, or “Measuring [count] connections…”. Each completed reading says “Port [port], [count] connections: [speed] Mbps”. Stop shows “Stopped. Nothing was changed.” Failure shows the provider test's connection error, “Could not download the test data. Check the internet connection and try again.”, “This provider does not have the test articles, so its speed could not be measured.”, or “Too little arrived to measure a speed. Try again later.”

Success says “Connection limit: [count]. The next connection was refused.” or “Connection limit: none found up to [count] connections.” If the saved allowance exceeds the observed limit, it adds “The current allowance of [count] is above the limit: playback would get refused connections and stall while the engine retries them.” Next it shows “[count] connections already reach [speed] Mbps.” and either “Recommended: port [new port] with a connection allowance of [new count] (now port [current port] with [current count]). It stays under the limit and is otherwise not lowered.” or “Nothing to apply: the current port and connection allowance are already the best choice.” “Test data downloaded: [size]” comes before the individual readings. See `UsenetProviderTuneDialog.kt` → `ProviderTuneDialog`, `TuneSummary`; `UsenetSourcesViewModel.kt` → `openTune`, `startTune`, `stopTune`, `applyTune`; `core/usenet/NntpProviderTuner.kt`.

#### Add NNTP provider and Edit NNTP provider

Fields scroll; actions and test results stay beneath them. The inputs remain drafts until Save. Back or Cancel dismiss. Setting values sync with Live TV setup and are included in Drive backup once saved; invoking a test never syncs or saves a draft.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-177 | Set up from phone | — | Open QR | — | New provider and phone setup available | Leaves the form for the phone flow. | — |
| SET-INT-178 | Name | — | **Empty**, text | Provider · `name` | Form open | Labels the provider on TV and in statistics. | Live TV setup sync / Drive backup |
| SET-INT-179 | Server host (for example news.example.com) | — | **Empty**, bare hostname or IP address | Provider · `host` | Form open | Sets the NNTP server address. | Live TV setup sync / Drive backup |
| SET-INT-180 | Port | — | 1–65,535, whole port number; **563** | Provider · `port` | Form open | Sets the server port. | Live TV setup sync / Drive backup |
| SET-INT-181 | Use TLS | — | Off, **On** | Provider · `tls` | Form open | Chooses TLS; if the field was 119 or 563, swaps it to 563 with TLS or 119 without it. | Live TV setup sync / Drive backup |
| SET-INT-182 | Username | — | **Empty**, text | Provider · `username` | Form open | Sets the NNTP login name. | Live TV setup sync / Drive backup |
| SET-INT-183 | Password | — | **Empty**, masked text | Provider · `password` | Form open | Sets the NNTP password. | Live TV setup sync / Drive backup |
| SET-INT-184 | Connection allowance | — | 1–4,096 connections, step 1; **20** | Provider · `connections` | Form open | Sets the allowance available for this provider. | Live TV setup sync / Drive backup |
| SET-INT-185 | Cancel | — | Dismiss | — | Form open; first button | Returns without applying edits. | — |
| SET-INT-186 | Test provider | — | Test draft | — | Form open; second button, disabled during the test | Tests the provider's connection and sign-in without saving. | — |
| SET-INT-187 | Save | — | Save | Provider record | Form open; rightmost primary button | Validates and writes the provider. | Live TV setup sync / Drive backup |

Name and host are trimmed and required; enter a host without a URL or port. Port and allowance must parse as integers in range. Usernames reject colons; credentials reject carriage return, line feed and null characters. Invalid data says “Check the name, host, port (1–65535), credentials and connections (1–4096).” The test shows “Connecting to the provider…” while running and one of these results. The result is hidden when the current draft differs from the tested values.

- Signed in: “Connected and signed in.” No credentials needed: “Connected. No sign-in was needed.”
- Cannot connect: “Could not connect. Check the host, port and TLS setting.”
- TLS failure: “Secure connection failed. Check the TLS setting and port (usually 563 with TLS, 119 without).”
- Authentication failure: “Sign-in failed. Check the username and password.”
- Refused connection: “The provider refused the connection. It may have reached its connection limit, or the account may be inactive.”
- Local address blocked: “This is a local network address. Enable Allow self-hosted servers to use it.”

#### Add Newznab indexer and Edit Newznab indexer

“Enter the indexer URL; the API path (usually /api) is added to it. Supports Newznab and compatible Prowlarr or NZBHydra endpoints.” Fields and nested pickers edit the draft. **Advanced** starts closed. Cancel or Back discards the draft; only Save writes it.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-188 | Set up from phone | — | Open QR | — | New indexer and phone setup available | Leaves the form for the phone flow. | — |
| SET-INT-189 | Name | — | **Empty**, text | Indexer · `name` | Form open | Names the indexer in results and statistics. | Live TV setup sync / Drive backup |
| SET-INT-190 | URL | — | **Empty**, HTTP or HTTPS URL | Indexer · `apiUrl` | Form open | Sets the base address; an existing matching API path is not appended again. | Live TV setup sync / Drive backup |
| SET-INT-191 | API path | — | **`/api` for new entries**, blank or custom path | Indexer · `apiPath` | Form open | Appends the path to the address unless it is blank or is already the last path segment sequence. | Live TV setup sync / Drive backup |
| SET-INT-192 | API key | — | **Empty**, masked text | Indexer · `apiKey` | Form open | Supplies the credential for indexer requests. | Live TV setup sync / Drive backup |
| SET-INT-193 | Fetch limit | Results fetched per query from this indexer before filtering. Unlimited reads every available page and can take longer and use more API requests. Hydra counts as one indexer. | **Use global setting**, Unlimited, 100, 200, 500, 1,000 results per query | Indexer · `fetchResultsLimit` | Form open | Caps retrieval before filtering, independent of the display limit. | Live TV setup sync / Drive backup |
| SET-INT-194 | Search mode | — | **Automatic**, Forced Query, Both | Indexer · `searchMode` | Form open | Searches by ID with title fallback, title only, or both with duplicate releases suppressed for this indexer. | Live TV setup sync / Drive backup |
| SET-INT-195 | Advanced | Title matching, categories, timeout and User-Agents | **Closed**, Open | — | Form open | Shows or hides the following fields without clearing their drafts. | — |
| SET-INT-196 | Reject conflicting IDs | Hide title search results when a reported IMDb, TMDB or TVDB ID disagrees with a known ID from the same catalog. | Off, **On** | Indexer · `rejectConflictingIds` | Advanced open | Rejects contradictory title-search matches. | Live TV setup sync / Drive backup |
| SET-INT-197 | Hide ambiguous title matches | For title searches, hide results with extra title words unless a known title or an IMDb, TMDB or TVDB ID confirms the match. This can hide valid releases. | **Off**, On | Indexer · `strictTitleMatching` | Advanced open | Rejects ambiguous title-search matches even without a contradictory ID. | Live TV setup sync / Drive backup |
| SET-INT-198 | Movie categories | Newznab category numbers, separated by commas. Leave blank to search 2000 for movies and 5000 for TV. Add an indexer’s own categories when it files some releases outside them. | **Blank (2000)**, comma-separated category numbers | Indexer · `movieCategories` | Advanced open | Limits movie requests to the entered categories. | Live TV setup sync / Drive backup |
| SET-INT-199 | TV categories | Shared help after both category fields | **Blank (5000)**, comma-separated category numbers | Indexer · `tvCategories` | Advanced open | Limits series requests to the entered categories. | Live TV setup sync / Drive backup |
| SET-INT-200 | Request timeout | How long each request to this indexer may take before it counts as failed. | **Default (25 s)**, 5, 10, 15, 20, 30, 45, 60, 90 seconds, plus an existing custom timeout | Indexer · `timeoutSeconds` | Advanced open | Sets timeout per request to this indexer. | Live TV setup sync / Drive backup |
| SET-INT-201 | Search/API User-Agent | Sent to this indexer for searches, capability checks and tests. Leave it on the global setting unless this indexer asks for a different one. | **Use global setting**, custom | Indexer · `searchUserAgent` | Advanced open | Overrides the global search identity for this indexer only. | Live TV setup sync / Drive backup |
| SET-INT-202 | NZB download User-Agent | Sent when downloading this indexer’s NZBs. Leave it on the global setting unless this indexer asks for a different one. | **Use global setting**, custom | Indexer · `downloadUserAgent` | Advanced open | Overrides the global download identity for this indexer's NZBs. | Live TV setup sync / Drive backup |
| SET-INT-203 | Cancel | — | Dismiss | — | Form open; first button | Leaves without saving edits. | — |
| SET-INT-204 | Test indexer | — | Test draft | — | Form open; second button, disabled during test | Checks indexer capabilities without saving. | — |
| SET-INT-205 | Save | — | Save | Indexer record | Form open; rightmost primary button | Normalizes and validates the indexer, then writes it. | Live TV setup sync / Drive backup |

Fetch limit, Search mode and Request timeout apply on OK and return to the form; Back cancels that picker. **Search mode** says “Automatic tries an ID first and falls back to the title. Forced Query searches by title. Both combines the two searches and shows each release once for this indexer.” Agent editors can reset to the global setting, not Nuvio's built-in identity if the global one was customized. Name and URL are required. A URL cannot have user credentials or a fragment; the API path rejects whitespace, `?`, `#`, backslashes and dot segments. Invalid input generally says “Enter a name, a valid HTTP or HTTPS URL and an API path such as /api.” Invalid categories say “Use category numbers separated by commas, such as 2000,2100.” and open Advanced. The test shows “Checking indexer capabilities…”, then “Indexer connection succeeded.” or “Could not connect. Check the API URL, key and indexer limits.” A modified draft hides the previous test result.

### Search results

Sorting, quality, size and age filters.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-50 | Usenet addon name | Give Usenet one source tab with this name. Leave blank to group results by their labels. | **Blank** or custom name | Source config · `customAddonName` | Search group open | Groups Usenet results under one name when set. | Live TV setup sync / Drive backup |
| SET-INT-51 | Result label format | Current template | Default template or edited text and inserted variables | Source config · `addonNameFormat` | Search group open | Derives displayed source labels from the result metadata. | Live TV setup sync / Drive backup |
| SET-INT-52 | Filters | Choose which releases to keep, hide or prefer. | Open | Source config · filter settings below | Search group open | Opens the filter editor. | Live TV setup sync / Drive backup |
| SET-INT-53 | Sort priority | Choose what to compare first when ordering releases. | Default priorities or reordered criteria | Source config · `sortPriority` | Search group open | Changes the order in which comparison rules are applied. | Live TV setup sync / Drive backup |
| SET-INT-54 | Edit sorting from phone | Choose a preset or customize quality tiers, languages and release-group rules. Preview the order before saving. | Open local editor | Source config · `ranking` | Phone setup available | Sets a native Usenet profile without changing other sources. | Live TV setup sync / Drive backup |
| SET-INT-55 | Maximum results | Total results shown across all indexers after filtering and sorting. Does not change an explicit fetch limit. | No limit, 10, 25, **50**, 100, 200, 500 results | Source config · `maxResults` | Search group open | Limits the visible result list across indexers. | Live TV setup sync / Drive backup |
| SET-INT-56 | Default fetch limit | Results fetched per query unless an indexer overrides this setting. Each page costs an API request. Auto follows Maximum results when higher than 200, up to 1000. | Auto (calculated), 100, **200**, 500, 1,000 results | Source config · `indexerResultsLimit` | Search group open | Changes how many results the indexer query can fetch. | Live TV setup sync / Drive backup |
| SET-INT-57 | Show results as each indexer answers | Off: the list appears once every indexer answered, or after 5 seconds if one is slow, and fills in from there. On: it grows and reorders as each indexer answers. | **Off**, On | Source config · `progressiveResults` | Search group open | Controls when results first appear. | Live TV setup sync / Drive backup |
| SET-INT-58 | Show available releases first | Releases labelled AVAILABLE played recently with your providers, here or in another episode of the same pack. On: they are listed first whatever the sort, and fallback reaches them first. Off: they keep their place. | **Off**, On | Source config · `availableFirst` | Search group open | Prioritizes recently playable releases. | Live TV setup sync / Drive backup |
| SET-INT-59 | Use Debrid formatting | Show each result with the templates from Connected Services → Formatting, like Debrid sources, instead of its usual details. | **Off**, On | Source config · `useStreamFormatter` | Search group open | Substitutes Connected Services formatting for normal Usenet details. | Live TV setup sync / Drive backup |
| SET-INT-60 | Show release names | Show the release name of each result above its details. Hidden, its release group ends the details. | Off, **On** | Source config · `showReleaseNames` | Debrid formatting off | Shows or suppresses the raw release name. | Live TV setup sync / Drive backup |
| SET-INT-61 | Minimum resolution | — | **No limit**, 480p, 720p, 1080p, 2160p | Source config · `minResolution` | Filter dialog | Hides releases below the resolution limit. | Live TV setup sync / Drive backup |
| SET-INT-62 | Maximum release size | — | **No limit**, 5, 10, 20, 40, 80, 120, 200 GB | Source config · `maxSizeGb` | Filter dialog | Hides larger releases. | Live TV setup sync / Drive backup |
| SET-INT-63 | Maximum release age in days | — | **No limit**, 30, 90, 365, 1,000, 3,000, 5,000 days | Source config · `maxAgeDays` | Filter dialog | Hides older releases. | Live TV setup sync / Drive backup |
| SET-INT-64 | Exclude CAM, telesync and screener releases | — | Off, **On** | Source config · `excludeLowQuality` | Filter dialog | Rejects low-quality source tags. | Live TV setup sync / Drive backup |
| SET-INT-65 | Exclude full Blu-ray and DVD discs | Hide whole disc releases. A Blu-ray disc plays from its feature clip; a DVD disc does not play. Remuxes of a disc always show. | **Off**, On | Source config · `excludeFullDisc` | Filter dialog | Hides full Blu-ray/DVD releases. | Live TV setup sync / Drive backup |
| SET-INT-66 | Sorting profile | Profile description | **Current sorting**, Balanced, Best Quality, Smaller Files, 1080p / SDR, saved custom profile if present | Source config · `ranking.preset` | Sort priority dialog | Changes which quality, size and codec traits are preferred. | Live TV setup sync / Drive backup |
| SET-INT-67 | Preferred language | Prefer releases labelled with this audio language before quality and size. Other and unlabelled releases remain available. Applies to native Usenet only. | **No language preference**, English, Japanese, Dutch, German, French, Spanish, Italian, Portuguese, Korean, Chinese, Hindi, Russian, Ukrainian, Arabic, Polish, Turkish, Multiple audio languages, Dual audio | Source config · `ranking` language preference | Non-original, non-custom profile | Prioritizes labeled matches without filtering other releases. | Live TV setup sync / Drive backup |
| SET-INT-68 | Sort results | — | **Best resolution first**, Largest first, Smallest first, Newest first, Indexer priority | Source config · `sort` | Original sorting | Sets the simple comparison mode. | Live TV setup sync / Drive backup |

**Usenet addon name** shows the row's description above a **Name** field. **Cancel** and Back discard; **Save** trims the value. **Result label format** uses `{indexer.name}` by default. A live preview beneath the template field shows the output. **Insert variable** appends one token with a separating space: `{indexer.customName}`, `{indexer.name}`, `{indexer.aggregator}`, `{indexer.host}`, `{indexer.url}`, `{indexer.tagline}`. Blank saved template restores the default.

**Filters** groups these category pickers above **Release limits**. Each category has the same five controls described below; Indexer is disabled when none is configured.

| ID | Category | Values in order |
|---|---|---|
| SET-INT-123 | Resolution | 2160p, 1440p, 1080p, 720p, 576p, 480p, 360p, 240p, 144p, Unknown |
| SET-INT-124 | Quality | BluRay REMUX, BluRay, WEB-DL, WEBRip, HDRip, HC HD-Rip, DVD REMUX, DVDRip, HDTV, CAM, TS, TC, SCR, Unknown |
| SET-INT-125 | Encode | AV1, HEVC, AVC, VC-1, XviD, DivX, MPEG-4, Unknown |
| SET-INT-126 | Visual tags | HDR+DV, DV Only, HDR Only, HDR10+, HDR10, DV, HDR, HLG, 10bit, 3D, IMAX, AI, Upscaled, SDR, H-OU, H-SBS, Unknown |
| SET-INT-127 | Audio tags | Atmos, DD+, DD, DTS:X, DTS-HD MA, DTS-HD, DTS-ES, DTS, TrueHD, PCM, Opus, FLAC, AAC, Unknown |
| SET-INT-128 | Audio channels | 1.0, 2.0, 2.1, 5.1, 6.1, 7.1, Unknown |
| SET-INT-129 | Audio languages | Dual Audio, Dubbed, Multi, Original, Unknown, then subtitle language names in alphabetical order |
| SET-INT-130 | Subtitle languages | Dual Audio, Dubbed, Multi, Original, Unknown, then subtitle language names in alphabetical order |
| SET-INT-131 | Indexer | Configured indexers in source order, identified by name |

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-132 | Required | Keep releases matching any selected value. | **None**, selected values | Category rule · `required` | Category opened | A release must match at least one value when this list is nonempty. | Live TV setup sync / Drive backup |
| SET-INT-133 | Excluded | Hide releases matching any selected value. For language: Hide releases when all their languages are excluded. | **None**, selected values | Category rule · `excluded` | Category opened | Drops matches, but keeps a multilingual result with at least one language not excluded. | Live TV setup sync / Drive backup |
| SET-INT-134 | Included | Keep matches through other category, size and age filters. Password checks, profile rules and the result limit still apply. | **None**, selected values | Category rule · `included` | Category opened | An inclusion in any category bypasses the normal release filters but not those remaining checks. | Live TV setup sync / Drive backup |
| SET-INT-135 | Preferred | Choose the values to rank first, then set their preference order. | **None**, selected values | Category rule · `preferred` | Category opened | Ranks matches ahead of other releases. | Live TV setup sync / Drive backup |
| SET-INT-136 | Preference order | — | Position 1 through list length, then Remove | Category rule · `preferred` | Enabled with at least one preferred value | Moves or removes one preferred value. | Live TV setup sync / Drive backup |
| SET-INT-137 | Select criteria | The first criterion wins. Each next criterion breaks ties. Choose preferred values in Filters to add a category here. | Initially categories that already have preferences; Size, Age, Indexer priority and categories with preferences or already selected | Source config · `sortPriority` | Sort priority dialog | Applies criteria in saved order; selecting a ranked row opens its position picker. | Live TV setup sync / Drive backup |
| SET-INT-138 | Smallest first | — | **Off**, On | Source config · `smallestFirst` | Size selected | Changes size ordering from largest to smallest first. | Live TV setup sync / Drive backup |
| SET-INT-139 | Oldest first | — | **Off**, On | Source config · `oldestFirst` | Age selected | Changes date ordering from newest to oldest first. | Live TV setup sync / Drive backup |

**Filters** shows “[count]/4 lists set” beside a category if at least one rule is set. OK opens it; Back returns to the category list. In its multi-choice dialogs OK toggles, **Clear** empties the draft, **Save** saves the rules, and Back discards. Preferred and Select criteria preserve selection order. The **Move [name] to position** picker lists numbered slots in current order and **Remove** last; OK applies and closes it, Back returns unchanged. A first preference added to an already explicitly ordered list appends that criterion. Unspecified size or date sorts last in either direction. The **Sort remaining ties** heading precedes Sorting profile, and either Preferred language or Sort results when applicable. See `UsenetFilterDialogs.kt` → `UsenetFiltersDialog`, `FilterCategoryDialog`, `PositionDialog`, `UsenetSortPriorityDialog`; `core/usenet/UsenetFilterOptions.kt`; `UsenetFilterRules.kt` → `UsenetResultOrder`.

### Playback and engine

Fallback, missing articles, startup and connections. The keys are stored in `usenet_performance`. Single-choice lists apply on OK; Back cancels. User-Agent dialogs accept a single printable ASCII line up to 256 characters; Cancel discards, Save validates, and resetting restores the Nuvio app/version agent. An indexer's or add-on's download agent overrides the global download agent.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-69 | Allow self-hosted servers | Allow addon-supplied NZB and provider addresses on your local network or this device. Enable only for trusted addons and self-hosted services. Link-local addresses remain blocked. Applies to the next stream. | **Off**, On | `allowPrivateNetwork` | Playback group open | Allows trusted local endpoints on the next stream. | Live TV setup sync / Drive backup |
| SET-INT-70 | Search/API User-Agent | How Nuvio names itself for indexer searches, capability checks and connection tests. Change it only if an indexer asks for a different one. | **Default**, custom | `searchUserAgent` | Playback group open | Sets the HTTP identity used for indexer queries. | Live TV setup sync / Drive backup |
| SET-INT-71 | NZB download User-Agent | How Nuvio names itself when downloading NZBs (grabs). An indexer’s or addon’s own User-Agent takes precedence. Change it only if an indexer asks for a different one. | **Default**, custom | `downloadUserAgent` | Playback group open | Sets the default identity used for NZB downloads. | Live TV setup sync / Drive backup |
| SET-INT-72 | Automatic Usenet fallback | If a Usenet stream fails, try following Usenet sources up to your configured attempt limit. Torrent and other streams never switch automatically. | **Off**, On | `fallbackEnabled` | Playback group open | Tries following Usenet releases on failure, never other source types. | Live TV setup sync / Drive backup |
| SET-INT-73 | Maximum Fallback Attempts | Try up to this many alternative streams when automatic fallback is enabled (1–50). The two-minute preparation budget still applies. Changes apply to the next stream selection. | 1–50 attempts, step 1; **5** | `fallbackMaxAttempts` | Playback group open | Stops fallback after this many candidates or when the preparation budget ends. | Live TV setup sync / Drive backup |
| SET-INT-74 | Fill Missing Articles | Try to continue through small gaps in a damaged video. Missing content may cause picture or audio glitches, and some videos may still fail. Off by default. Applies to the next stream. | **Off**, On | `holeFilling` | Playback group open | Allows gaps below the limits instead of immediate failure. | Live TV setup sync / Drive backup |
| SET-INT-75 | Maximum Missing Articles | Total missing articles allowed across one playback (1–50). Lower values reject damaged sources sooner. | 1–50 articles, step 1; **5** | `maxMissingArticles` | Fill Missing Articles on | Caps total missing articles and clamps the consecutive limit to match. | Live TV setup sync / Drive backup |
| SET-INT-76 | Maximum Consecutive Missing Articles | Largest gap allowed in a row (1–10). Lower values allow only smaller interruptions. Essential header articles are never filled. | 1–10 articles, step 1; **2**; no option exceeds total limit | `maxConsecutiveMissing` | Fill Missing Articles on | Rejects a gap larger than this threshold. | Live TV setup sync / Drive backup |
| SET-INT-77 | Prefetch First Usenet Result | Prepare the first Usenet result immediately on the stream results page and keep it ready for up to two minutes. Uses provider connections and some bandwidth. | **Off**, On | `prefetchResults` | Playback group open | Prepares the first result ahead of pressing play. | Live TV setup sync / Drive backup |
| SET-INT-78 | Cache NZB Files | Cache NZB files up to 64 MiB each, using up to 256 MiB of storage. Files expire after 14 days without use; least recently used files are removed when space is needed. Works with uncompressed NZBs and across app restarts. Turning this off clears the cache. | Off, **On** | `cacheNzb` | Playback group open | Stores reusable NZBs on disk, or removes the cache when switched off. | Live TV setup sync / Drive backup |
| SET-INT-79 | Fast MKV Startup | Prepare the video’s beginning and seek index together. Uses a little extra bandwidth and memory. Applies to the next stream. | Off, **On** | `fastMkvStartup` | Playback group open | Fetches the MKV opening and index together. | Live TV setup sync / Drive backup |
| SET-INT-80 | Fast NZB Fetch | Request compressed NZB metadata to reduce startup latency. Applies to the next stream. | Off, **On** | `fastNzbFetch` | Playback group open | Requests compressed metadata. | Live TV setup sync / Drive backup |
| SET-INT-81 | Pre-warm Usenet Engine | Keep the engine ready while browsing. Uses extra memory; this setting alone does not open provider connections. | **Off**, On | `prewarmOnLaunch` | Playback group open | Starts the local engine before playback. | Live TV setup sync / Drive backup |
| SET-INT-82 | Performance Profile | Memory and streaming presets. Changes apply to the next stream. | **Low memory** on low-RAM devices, **Balanced** on other devices, High throughput | `profile` | Playback group open | Applies a different engine memory and streaming budget. | Live TV setup sync / Drive backup |
| SET-INT-83 | Read-Ahead Segments | Prepare upcoming segments within the profile’s memory budget. | **Automatic**, 2, 4, 8, 16, 24, 32, 48, 64, 96, 128, 256, 512 segments | `readAhead` | Playback group open | Adjusts how much upcoming data is prepared. | Live TV setup sync / Drive backup |
| SET-INT-84 | Max Connections | Automatic follows the server allowances supplied by your addon. | **Automatic**, 4, 8, 12, 16, 20, 24, 32, 40, 50, 60, 80, 100, 150, 200, 300, 500 connections | `maxConnections` | Playback group open | Sets an explicit upper connection count. | Live TV setup sync / Drive backup |

**Diagnostics** expands startup timings plus source statistics. With no ExoPlayer sample, **Last ExoPlayer startup** says “Play a Usenet stream with ExoPlayer to see its startup timings here.” A sample adds timing groups for the last startup, engine internals, NZB stages and NZB cache. Missing measurements show an em dash. Unavailable data for a configured source displays “No data yet”. Source charts appear only when they have values, in order **Releases played**, **NZB downloads**, **Articles served**; indexer cards precede provider cards.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-140 | Statistics period | The days the source statistics below count | Last 7 days, **Last 30 days**, All time | `usenet_source_stats` · `period` | At least one configured provider or indexer | Recomputes the stats for the selected reporting interval. | This device only |
| SET-INT-141 | Statistics content | The searches and playback the source statistics below count | **All**, Movies, Shows | `usenet_source_stats` · `content` | At least one configured provider or indexer | Filters measurements by content type. | This device only |
| SET-INT-142 | Reset statistics | Clear the counts of every provider and indexer | Cancel, Clear | `usenet_source_stats` · accumulated counts | At least one configured provider or indexer | Clears statistics without changing source setup or report filters. | This device only |

Period and content save and close on OK; Back dismisses unchanged. **Reset statistics** asks “Clear all provider and indexer statistics? This cannot be undone.” **Cancel** or Back preserves them; **Clear** erases the counts immediately. These statistics are shared across profiles on this device. See `UsenetDiagnosticsCard.kt`, `UsenetStatsCard.kt` → `StatsChoiceRow`, `StatsResetRow`, `IndexerStatsCard`, `ProviderStatsCard`; `core/usenet/UsenetSourceStats.kt` → `SharedPreferencesUsenetStatsStorage`, `setPeriod`, `setContent`, `reset`.

**Code.** `ui/screens/settings/UsenetSettingsScreen.kt` → `UsenetSettingsContent`; `UsenetSourcesCard.kt` → `UsenetSourcesCard`, `ProviderEditor`, `IndexerEditor`, `AddonNameFormatEditor`; `UsenetFilterDialogs.kt`; `UsenetSettingsCard.kt` → `UsenetSettingsCard`, `UserAgentEditor`; `core/usenet/UsenetSources.kt` → `UsenetSourceConfiguration`, `UsenetProvider.validate`, `UsenetIndexer`; `UsenetSettings.kt` → `UsenetSettings`, `UsenetConfiguration`; `livetv/sync/UsenetBackup.kt`.

## TMDB

**TMDB Enrichment** — “Choose which metadata fields should come from TMDB”. The master switch enables the other controls; disabling it keeps their choices. **TMDB Language** applies on OK, Back dismisses. It uses the alphabetical [Playback language list](playback.md), inserting English (Australia), English (Canada), and English (United Kingdom) after English and before Estonian. There are no None, Default, or Original options. Each language displays its uppercase code on the right. All keys are in the active profile's `tmdb_settings` DataStore.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-85 | Enable TMDB Enrichment | Use TMDB as a metadata source to enhance addon data | **Off**, On | `tmdb_enabled` | Always | Enables metadata enrichment. | Account |
| SET-INT-86 | Enable on Modern Home | Also apply TMDB enrichment to Modern Home hero and focused cards | **Off**, On | `tmdb_modern_home_enabled` | TMDB on | Uses enriched title art in Modern Home. | Account |
| SET-INT-87 | Enrich Continue Watching | Apply TMDB enrichment to Continue Watching items | Off, **On** | `tmdb_enrich_continue_watching` | TMDB on | Enriches resume items. | Account |
| SET-INT-88 | Language | TMDB metadata language for title, logo, and enabled fields | **English**, languages listed above | `tmdb_language` | TMDB on | Requests the selected language for text and localized artwork. | Account |
| SET-INT-89 | Artwork | Logo and backdrop images from TMDB | Off, **On** | `tmdb_use_artwork` | TMDB on | Supplies logos and backdrops. | Account |
| SET-INT-90 | Basic Info | Description, genres, and rating from TMDB | Off, **On** | `tmdb_use_basic_info` | TMDB on | Supplies synopsis, genres and rating. | Account |
| SET-INT-91 | Details | Runtime, status, country, and language from TMDB | Off, **On** | `tmdb_use_details` | TMDB on | Supplies the detail facts. | Account |
| SET-INT-92 | Credits | Cast with photos, director, and writer from TMDB | Off, **On** | `tmdb_use_credits` | TMDB on | Supplies cast and crew metadata. | Account |
| SET-INT-93 | Productions | Production companies from TMDB | Off, **On** | `tmdb_use_productions` | TMDB on | Adds production companies. | Account |
| SET-INT-94 | Networks | Networks with logos from TMDB | Off, **On** | `tmdb_use_networks` | TMDB on | Adds networks and their artwork. | Account |
| SET-INT-95 | Episodes | Episode titles, overviews, thumbnails, and runtime from TMDB | Off, **On** | `tmdb_use_episodes` | TMDB on | Supplies episode-card data. | Account |
| SET-INT-96 | Season Posters | Season posters from TMDB for the season tabs on the details page | **Off**, On | `tmdb_use_season_posters` | TMDB on | Adds posters to season tabs. | Account |
| SET-INT-97 | Trailers | Trailer candidates from TMDB videos for the detail trailer section | Off, **On** | `tmdb_use_trailers` | Build allows in-app trailers; TMDB on | Adds TMDB trailer candidates. | Account |
| SET-INT-98 | More Like This | TMDB recommendation backdrops on detail and post-play screens | Off, **On** | `tmdb_use_more_like_this` | TMDB on | Enriches recommendations with TMDB backdrops. | Account |
| SET-INT-99 | Collections | TMDB movie collections in release order | Off, **On** | `tmdb_use_collections` | TMDB on | Adds a film's TMDB collection on its details page. | Account |

**Code.** `ui/screens/settings/TmdbSettingsScreen.kt` → `TmdbSettingsContent`; `TmdbSettingsViewModel.kt`; `data/local/TmdbSettingsDataStore.kt`; `core/tmdb/TmdbCollectionSourceResolver.kt`; TMDB detail and Home enrichment readers.

## MDBList

“Configure external ratings shown in the detail hero”. The master switch gates subordinate controls. **Rating Order** starts IMDb, Trakt, TMDB, Rotten Tomatoes, Audience Score, Letterboxd, Metacritic, MyAnimeList. “First 3 enabled and available ratings are shown on the modern hero. Use the reorder button to change their order.” OK on reorder begins and confirms a move, Up/Down moves, Back cancels. A move temporarily blocks other row actions. All keys are in `mdblist_settings`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-100 | Enable MDBList Ratings | Fetch ratings from external providers in metadata detail screen | **Off**, On | `mdblist_enabled` | Always | Fetches external scores for the title detail hero. | Account |
| SET-INT-101 | API Key | Use your MDBList account connected in Tracking, or enter a separate API key for ratings. | **Empty**, personal override | `mdblist_api_key` | Ratings enabled | Overrides the Tracking credential for this ratings request. | Account (credential sync) |
| SET-INT-102 | Use Ratings on Hero | Show MDBList ratings on hero carousel (modern and classic/grid) | **Off**, On | `mdblist_show_on_hero` | Ratings enabled | Adds scores to Home hero carousels. | Account |
| SET-INT-103 | IMDb | — | Off, **On** | `mdblist_show_imdb` | Ratings enabled | Includes the IMDb score when present. | Account |
| SET-INT-104 | Trakt | — | Off, **On** | `mdblist_show_trakt` | Ratings enabled | Includes the Trakt score when present. | Account |
| SET-INT-105 | TMDB | — | Off, **On** | `mdblist_show_tmdb` | Ratings enabled | Includes the TMDB score when present. | Account |
| SET-INT-106 | Rotten Tomatoes | — | Off, **On** | `mdblist_show_tomatoes` | Ratings enabled | Includes the critic score when present. | Account |
| SET-INT-107 | Audience Score | — | Off, **On** | `mdblist_show_audience` | Ratings enabled | Includes the audience score when present. | Account |
| SET-INT-108 | Letterboxd | — | Off, **On** | `mdblist_show_letterboxd` | Ratings enabled | Includes the Letterboxd score when present. | Account |
| SET-INT-109 | Metacritic | — | Off, **On** | `mdblist_show_metacritic` | Ratings enabled | Includes the Metacritic score when present. | Account |
| SET-INT-110 | MyAnimeList | — | Off, **On** | `mdblist_show_mal` | Ratings enabled | Includes the MyAnimeList score when present. | Account |
| SET-INT-111 | Reorder | — | Move focused provider | `mdblist_rating_order` | Ratings enabled and more than one provider | Changes which available ratings appear first. | Account |

**MDBList API Key**: “An API key overrides your connected account for ratings. Clear it to use the connected account again.” Field placeholder “Enter MDBList API key”. The settings row masks a saved key, shows “Using connected account” if that is the fallback, or “Not set”. The dialog itself opens with the current value in an unmasked single-line editor. OK on the field card transfers focus into the text editor; keyboard Done hides the keyboard without saving.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-171 | Cancel | — | Dismiss | — | MDBList API Key dialog; first button | Closes without applying edits. Back also dismisses. | — |
| SET-INT-172 | Clear | — | Remove override | Rating API key | MDBList API Key dialog; second button | Clears the override and returns to ratings. | Account (credential sync) |
| SET-INT-173 | Save | — | Save or “Saving…” | Rating API key | MDBList API Key dialog; third button | Trims and validates through MDBList's user endpoint; a blank value clears without validating. | Account (credential sync) |

Save ignores repeat presses during validation. Success closes the dialog; failure leaves it open and toasts “Invalid MDBList API key”.

**Code.** `ui/screens/settings/MDBListSettingsScreen.kt` → `MDBListSettingsBody`, `MDBListApiKeyDialog`, `RatingOrderRow`; `data/local/MDBListSettingsDataStore.kt`; `domain/model/MDBListSettings.kt`; `core/sync/ProviderCredentialSyncService.kt`; MDBList rating repository and hero readers.

## Anime Skip

“Configure your Anime Skip Client ID for anime intro/outro skipping”. Retrieval only takes effect with a usable client ID.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-112 | Enable Anime Skip | Fetch skip timestamps from anime-skip.com | **Off**, On | `animeskip_settings` · `animeskip_enabled` | Always | Fetches episode opening and ending ranges. | Account |
| SET-INT-113 | Client ID | Required to fetch skip timestamps from anime-skip.com | **Empty** or client ID | `animeskip_settings` · `animeskip_client_id` | Anime Skip enabled | Authorizes timestamp requests. | Account (credential sync) |

**Anime Skip Client ID**: “Create your own Client ID at anime-skip.com/account/settings”. The settings row masks a saved ID; with none it shows “Not set”. The unmasked single-line editor opens with the existing ID, or with “Enter Client ID” when blank. OK on the field card focuses the editor. Keyboard Done hides the keyboard but does not submit.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-174 | Cancel | — | Dismiss | — | Anime Skip Client ID dialog; first button | Discards edits. Back also dismisses. | — |
| SET-INT-175 | Clear | — | Remove ID | `animeskip_client_id` | Anime Skip Client ID dialog; second button | Clears the ID and closes. | Account (credential sync) |
| SET-INT-176 | Save | — | Save or “Saving…” | `animeskip_client_id` | Anime Skip Client ID dialog; third button | Trims the input and validates a nonempty ID by requesting a show by its AniList ID; an empty value clears. | Account (credential sync) |

Save ignores repeat presses while validating. Success closes; failure stays open and toasts “Invalid Client ID”. AniList is used for lookup, not exposed here as a separate account or settings page.

**Code.** `ui/screens/settings/AnimeSkipSettingsScreen.kt` → `AnimeSkipSettingsContent`, `AnimeSkipClientIdDialog`; `data/local/AnimeSkipSettingsDataStore.kt`; Anime Skip provider and skip segment aggregation in the player.

## Playback webhooks

Open **Settings → Live TV & extras → Webhooks**. The header is **Playback webhooks**: “Only on this TV. Applies to all profiles. Use a trusted endpoint.” The first row gets entry and search focus. Back closes the editor before it returns to the hub. The store is device-local `local_playback_webhook` SharedPreferences; neither the URL nor event choices sync.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-INT-114 | Webhook URL | “Enter your private webhook URL” or “Saved on this TV. Select to replace or clear.” | **Empty**, private URL | `url` | Always | Sets the event destination and leaves sending off until enabled again. | This device only |
| SET-INT-115 | Test webhook | Send a test event without viewing details, even if playback events are off. | Send one test | — | URL configured | Checks delivery without including a playing title. | This device only |
| SET-INT-116 | Send playback events | Shares titles, playback times and selected chapter details. Clear the URL to disconnect. | **Off**, On | `enabled` | URL configured | Enables sending opted-in playback events. | This device only |
| SET-INT-117 | Movies | — | Off, **On** | `movies` | Always | Includes film events when sending is on. | This device only |
| SET-INT-118 | TV episodes | — | Off, **On** | `episodes` | Always | Includes series episode events when sending is on. | This device only |
| SET-INT-119 | Live TV | Includes the channel name. Guide previews and Multiview are excluded. | **Off**, On | `live` | Always | Includes full-screen live channel events when sending is on. | This device only |
| SET-INT-120 | Chapter changes | — | Off, **On** | `chapters` | Always | Includes chapter transitions. | This device only |
| SET-INT-121 | Start of credits | Requires a recognized credits marker. Playback time alone is never used. | Off, **On** | `credits` | Always | Sends an event only at a recognized credits cue. | This device only |
| SET-INT-122 | Keep episodes together | Send an episode change instead of a stop and start during autoplay. | Off, **On** | `continuous` | Always | Emits a single episode transition for autoplay instead of two separate events. | This device only |

**Webhook URL** opens a masked and initially blank field, even if already configured. The keyboard's Done submits; Down moves to **Save**. **Save** trims and validates, **Clear** appears only with a saved URL and clears it and disables sending, **Cancel** discards. Invalid input stays open with “Use HTTPS or a local HTTP address like http://homeassistant.local:8123/api/webhook/…”. The limit is 2,048 characters, with no whitespace, control characters, credentials, or fragment. HTTP is limited to localhost or loopback, `.local`, `.home.arpa`, and private IPv4 ranges. Tests say “Sending test…”, then “Test delivered” or “Test failed. Check the URL, network and VPN access to local devices.” While sending, pressing OK again does not duplicate it. Requests have 2-second connect and 3-second call limits, no redirect or automatic retry; the event queue holds 12, drops the oldest on overflow, and skips stale events at 5 seconds or if settings changed.

**Code.** `ui/screens/settings/ExtrasHubContent.kt`, `MovedSettingsPages.kt` → `WebhookSettingsPage`; `PlaybackWebhookSettings.kt` → `PlaybackWebhookSettings`; `core/webhook/PlaybackHooks.kt` → `validWebhook`, `webhookClient`, `postWebhook`; `PlaybackEvents.kt` → `WebhookOptions` and event filtering.

## Still to check

- SET-INT-06–28 — verify Debrid legacy normalization and per-option picker order where TV and browser differ.
- SET-INT-29–84, 114–205 — finish Usenet sorting, source editor and diagnostic states and check pinned readers against documented defaults.
- SET-INT-85–113 — verify all localization and credential editor copy and focus paths.
