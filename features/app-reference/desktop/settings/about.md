# About — Desktop

Open Settings → System → About. Back returns here from the community or license page and returns to System from About. The footer displays the wordmark and version. The Desktop updater uses its own release feed, not the Android installer or idle-install notification settings.

**Screenshot.** [`desktop-settings-about.jpg`](../images/desktop-settings-about.jpg), `desktop-settings-community.jpg`, `desktop-settings-licenses.jpg`.

![Desktop: settings about](../images/desktop-settings-about.jpg)

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-08 | Supporters & Contributors | Open recognition and project credits | Open | — | Build enables community credit page | Different on Desktop. Opens the member and contributor views. | — |
| SET-ABOUT-07 | Privacy Policy | Learn how Nuvio handles your data | Open | — | Always | Same action. Opens the privacy policy in the system browser. | — |
| SET-ABOUT-09 | Licenses & Attribution | Data sources, acknowledgements, and platform licenses | Open | — | Always | Different on Desktop. Opens the Desktop attribution list. | — |
| SET-ABOUT-06 | Check for updates | Download latest release | Check | App updater state | A check callback is available | Different on Desktop. Checks the Desktop release feed; not an Android APK or system installer action. | This device only |
| D-ABOUT-06 | Test update banner | — | Test | Screen state | A test callback is supplied | Opens a test banner, not a standalone Debug page. | — |

**Code.** `AboutSettingsPage.kt` (`aboutSettingsContent`, `settingsFooterContent`); `UpdateChannelSettings.kt` (`UpdateChannelSettingsRow`); `UpdatePreferences.kt`; `AppUpdaterPlatform.desktop.kt` (`hasSingleUpdateChannel`); `SupportersContributorsPage.kt` (`supportersContributorsContent`, `CommunityDetailsDialog`); `LicensesAttributionsPage.kt` (`licensesAttributionsContent`).

## Update banner

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-19 | Release notes | — | Open | Screen state | Update banner; disabled when the release notes are blank | Different on Desktop. Opens the scrollable notes for the offered release. | — |
| SET-ABOUT-20 | Update | Update available | Download | Local update file | An update is available and not downloaded | Different — the Desktop banner labels this action Update. Starts fetching its platform installer. | This device only |
| SET-ABOUT-21 | Retry | — | Retry | — | Update banner has an error and no downloaded installer | Different on Desktop. Starts another download. | — |
| SET-ABOUT-22 | Install | A new version is ready to install. | Install | Local updater state | Download complete | Different — uses a computer installer instead of Android installation. Applies the platform update; Desktop does not use Android unknown-source permissions. | This device only |
| SET-ABOUT-26 | Close | — | Dismiss | Screen state | Banner not downloading | Different on Desktop. Dismisses the current banner. | — |

“Preparing download” becomes “Downloading [percent]%” once progress arrives. While downloading the banner hides the update and close buttons. The debug run ends with “Banner test complete”, with no Install action. Release notes can be dismissed separately.

**Code.** `AppUpdaterBanner.kt` (`AppUpdaterHost`, `AppUpdateBanner`, release notes dialog); `AppUpdaterPlatform.desktop.kt` (`downloadUpdateAsset`, `installDownloadedUpdate`).

## Community and licenses

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-12 | Contributors | — | **Initial tab** | Screen state | Community page | Different — initial tab on Desktop. Shows contributor cards; click a card for GitHub information. | — |
| SET-ABOUT-10 | Supporters | — | Change tab | Screen state | Community page | Different — shown as the second tab, not initial. Shows supporter cards; click a card for membership level and known supporter-since date. | — |
| SET-ABOUT-13 | Retry | Couldn’t load contributors; Couldn’t load supporters | Retry | — | The active list failed | Same action. Forces another load for the active tab. | — |
| SET-ABOUT-16 | Open GitHub Profile | — | Open | — | Contributor details with a profile URL | Same action. Opens the public contributor page. | — |
| SET-ABOUT-17 | Donate | — | Open | — | Contributor details with support link and donation actions enabled | Different — Donate opens a browser link, not a Ko-fi QR. Opens that contributor’s support link in the browser instead of showing a TV QR. | — |

The empty lists say “No contributors found.” and “No supporters found.” Contributor details show “GitHub profile unavailable” when there is no URL. Supporter details have no secondary action. Desktop does not have TV’s Sponsors tab. Licenses groups app licensing, data and services, playback and UI; the Desktop playback group credits mpv rather than listing Android playback libraries.

**Code.** `SupportersContributorsPage.kt` (`SupportersContributorsBody`, `CommunityTabRow`, `CommunityDetailsDialog`); `LicensesAttributionsPage.kt` (`licensesAttributionsContent`, `platformLicenseItems`).

Contributor details show Donate before Open GitHub Profile when both are available. Neither button closes the dialog. Supporter details have no action buttons. Escape or clicking outside dismisses either dialog; there is no TV-style Close button. Loading text is “Loading contributors...” or “Loading supporters...”.

## License and attribution links

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-27 | Nuvio | Source code and license terms are available in the project repository. | Open | — | APP LICENSE | Different — opens the Desktop repository. | — |
| SET-ABOUT-30 | The Movie Database (TMDB) | TMDB API attribution | Open | — | DATA & SERVICES | Same destination: the TMDB site. | — |
| SET-ABOUT-31 | Trakt | Trakt authentication and sync attribution | Open | — | DATA & SERVICES | Same destination: the Trakt site. | — |
| SET-ABOUT-32 | Simkl | Simkl tracking attribution | Open | — | DATA & SERVICES | Same destination: the Simkl site. | — |
| SET-ABOUT-33 | Premiumize | Premiumize access and cloud playback attribution | Open | — | DATA & SERVICES | Same destination: the Premiumize site. | — |
| SET-ABOUT-34 | TorBox | TorBox access and cloud playback attribution | Open | — | DATA & SERVICES | Same destination: the TorBox site. | — |
| SET-ABOUT-35 | MDBList | MDBList ratings and tracking attribution | Open | — | DATA & SERVICES | Same destination: the MDBList site. | — |
| SET-ABOUT-36 | IntroDB | IntroDB community timestamps attribution | Open | — | DATA & SERVICES | Same destination: the IntroDB site. | — |
| SET-ABOUT-37 | IMDb Non-Commercial Datasets | Ratings and vote counts attribution | Open | — | DATA & SERVICES | Same destination: the IMDb datasets page. | — |
| SET-ABOUT-43 | mpv / libmpv | Used for playback on desktop builds. | Open | — | PLAYBACK LICENSE | Different — opens mpv instead of the Android wrapper project. | — |
| D-ABOUT-07 | Nuvio Usenet engine | Streams NZB releases from your NNTP providers. Runs as a separate program on this device; its third-party notices are bundled with the app. | Open | — | PLAYBACK LICENSE; Desktop can find its Usenet engine executable | Opens the Usenet engine project. | — |
| SET-ABOUT-49 | Haze 1.7.2 | Used for background blur effects. Created by Chris Banes. | Open | — | UI LIBRARIES | Same destination: the Haze license. | — |

**Code.** `LicensesAttributionsPage.kt` (`licensesAttributionsContent`, `LicensesAttributionsBody`, `LinkedPlainRow`, `attributionItems`, `appLicenseItem`, `platformLicenseItems`); `UsenetPlatform.desktop.kt` (`isSupported`).

The Desktop release feed uses All releases; the shared Stable/Beta picker is not rendered.

## Not on Desktop

| TV ID | TV control |
|---|---|
| SET-ABOUT-01 | Update channel |
| SET-ABOUT-02 | Automatic update banner |
| SET-ABOUT-03 | Optimize updates during install |
| SET-ABOUT-04 | Install updates automatically |
| SET-ABOUT-05 | Notify after automatic updates |
| SET-ABOUT-23 | Use Android installer without optimization |
| SET-ABOUT-24 | Install |
| SET-ABOUT-25 | Open Settings |
| SET-ABOUT-11 | Sponsors |
| SET-ABOUT-14 | Open support page |
| SET-ABOUT-15 | Open sponsor channel |
| SET-ABOUT-18 | Close |
| SET-ABOUT-28 | SponsorBlock |
| SET-ABOUT-29 | DeArrow |
| SET-ABOUT-38 | Nuvio One |
| SET-ABOUT-39 | BitChord |
| SET-ABOUT-40 | SmartTube / MediaServiceCore |
| SET-ABOUT-41 | Schibsted Grotesk |
| SET-ABOUT-42 | AndroidX Media3 ExoPlayer 1.8.0 |
| SET-ABOUT-44 | Audio subtitle sync |
| SET-ABOUT-45 | Stable |
| SET-ABOUT-46 | Beta |
| SET-ABOUT-47 | Cancel |
| SET-ABOUT-48 | Switch to Beta |

## Still to check

- SET-ABOUT-08, SET-ABOUT-10–17 — Enumerate the membership-card actions, funding progress states and exact empty/error texts for the configurations that enable them.
- SET-ABOUT-19–22, SET-ABOUT-26 — Check complete update banner copy and focus return from release notes and installer outcomes on Windows and macOS.
- SET-ABOUT-27, SET-ABOUT-30–37, SET-ABOUT-43, SET-ABOUT-49, D-ABOUT-07 — Verify the full attribution bodies and any separate license badge text.
