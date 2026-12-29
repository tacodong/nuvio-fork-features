# About — Android TV

Open Settings → About for the app version, updates, privacy policy, community credits and licenses. Back closes the active update or credits dialog before returning to About; from About it returns focus to its rail item.

## App information and updates

**Screenshot.** `tv-settings-about.jpg`, `tv-settings-update-channel.jpg`, `tv-settings-update-beta-confirm.jpg`.

“App information, updates, and legal links” heads a centered scrolling card. At the top is the 40 dp app wordmark, then “Made with ❤️ by Tapframe and friends” and “Version [version]”. Up/Down move through actions; OK activates. Builds without in-app updates start focus at Privacy Policy.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-01 | Update channel | Choose the type of app updates to receive | **Stable**; Beta | `update_settings/update_channel`; local consent `beta_test_builds_confirmed` | In-app updates on; not a private tester build | Selects the release track; Beta requires local confirmation. | Live TV setup sync for channel; consent this device only |
| SET-ABOUT-02 | Automatic update banner | Show a banner when a new version is available | Off; **On** | `update_settings/update_banner_enabled` | In-app updates on | Enables the automatic new-version banner. | Live TV setup sync |
| SET-ABOUT-03 | Optimize updates during install | Faster first launch after an update, but the app closes for about a minute while it installs. Turn off to use Android's installer screen instead | **Off**; On | `update_settings/optimize_during_install` | In-app updates on and installer supports dex metadata | Substitutes an optimized installation for the normal installer. | Live TV setup sync |
| SET-ABOUT-04 | Install updates automatically | Download new versions in the background and install them while the device is idle | **Off**; On | `update_settings/auto_install_enabled` | In-app updates on, Android 12 or newer | Downloads updates in the background and installs at idle. | Live TV setup sync |
| SET-ABOUT-05 | Notify after automatic updates | Show a banner on the next launch after the app updates itself | Off; **On** | `update_settings/auto_install_notice_enabled` | Automatic install on | Shows the post-update banner at next launch. | Live TV setup sync |
| SET-ABOUT-06 | Check for updates | Download latest release | Check | `update_settings/last_check_at_ms` | In-app updates on | Forces a check and shows feedback even when no update is offered. | This device only |
| SET-ABOUT-07 | Privacy Policy | View our privacy policy | Open | — | Always | Opens the policy in an external handler. | — |
| SET-ABOUT-08 | Support Nuvio | Support the project and view community credits | Open | — | Support Nuvio enabled by the build | Opens community credits. | — |
| SET-ABOUT-09 | Licenses & Attribution | Data sources, acknowledgements, and Android licenses | Open | — | Always | Opens the license and credits screen. | — |

### Update channel choices

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-45 | Stable | Intended for everyday use. | **Stable** | `update_settings/update_channel` | Update channel picker | Sets the stable feed and closes the picker. | Live TV setup sync |
| SET-ABOUT-46 | Beta | Early updates that may contain bugs, break features, or behave unexpectedly. | Beta | `update_settings/update_channel` after confirmation | Update channel picker | Opens the consent prompt when switching from Stable. | Live TV setup sync for channel |
| SET-ABOUT-47 | Cancel | — | Dismiss | — | Switch to Beta? | Leaves the current release channel unchanged. | — |
| SET-ABOUT-48 | Switch to Beta | — | Confirm | `update_settings/update_channel`, `beta_test_builds_confirmed` | Switch to Beta? | Records local consent and selects the Beta feed. | Live TV setup sync for channel; consent this device only |

The 500 dp “Update channel” picker says “Choose the type of updates you want to receive”. Stable: “Intended for everyday use.” Beta: “Early updates that may contain bugs, break features, or behave unexpectedly.” Select an already active channel or Stable to close immediately. Choosing Beta from Stable opens “Switch to Beta?” with “You may receive several test builds a day. They can be unstable, crash or break features. Switching back offers the last Stable version when compatible. Otherwise, you’ll get the next Stable release.” Cancel/Back dismiss the dialog; “Switch to Beta” records consent and changes channels. Check feedback is “You’re using the latest version.” or, when reverting cannot install the last Stable release, “You’ll receive the next stable release when it becomes available”.

An available release takes precedence over a notice about an automatic install. The top banner shows its tag and “Update available”, “Preparing download”, “Downloading [percent]%”, or “Download complete. Ready to install.” The automatic-install notice says “Updated automatically while the device was idle”. Opening Release notes pauses that notice's dismiss timer; a new offered tag closes the notes. The notes body scrolls and renders Markdown, or says “No release notes were provided.” Back closes the notes. When optimization applies, “The app closes during this update” explains that Android will install and optimize for about a minute; it says either to reopen the app afterwards or that it reopens itself, depending on Android version. Back dismisses the choice. If unknown-source permission is required, the dialog says “Allow installs from unknown sources to continue.” Returning from system Settings retries installation while that dialog is still active.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-19 | Release notes | — | Open | Screen state | Update or installed-release banner | Opens this release's notes. | — |
| SET-ABOUT-20 | Download | Update available | Start | Locally downloaded installer | New update not yet downloaded | Starts fetching the installer; the action is disabled during download. | This device only |
| SET-ABOUT-21 | Retry | — | Retry | — | Update banner reports an error and no installer is ready | Retries the download. | — |
| SET-ABOUT-22 | Install | — | Start | — | Installer is ready | Starts installation or opens its permission/optimization dialog. | — |
| SET-ABOUT-23 | Use Android installer without optimization | — | Continue | — | Optimization dialog | Uses the system installer for this update instead. | — |
| SET-ABOUT-24 | Install | — | Continue | — | Optimization dialog | Confirms the optimized install. | — |
| SET-ABOUT-25 | Open Settings | Allow installs from unknown sources to continue. | Open | Android install permission | Unknown-source permission dialog | Opens the Android permission screen for the app. | This device only |
| SET-ABOUT-26 | Close | — | Dismiss | — | Banner when not downloading, or unknown-source permission dialog | Dismisses the current banner or dialog. | — |

**Code.** `AboutScreen.kt` (`AboutSettingsContent`), `UpdateChannelSettings.kt` (`UpdateChannelSettings`, `UpdateChannelPicker`); full-build `updater/UpdatePreferences.kt`, `UpdateViewModel.kt`, `UpdateChannel.kt`, `ui/UpdateBannerHost.kt` (`UpdateBannerHost`), `ui/UpdateBanner.kt` (`UpdateBanner`), `ui/UpdateDialogs.kt` (`UpdateReleaseNotesDialog`, `UpdateOptimizedInstallDialog`, `UpdateUnknownSourcesDialog`).

## Community and legal pages

**Screenshot.** `tv-settings-about-community.jpg`, `tv-settings-about-license.jpg`.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-10 | Supporters | — | **Initial tab** | Screen state | Community page | Shows supporter cards; select a card for its details. | — |
| SET-ABOUT-11 | Sponsors | — | Change tab | Screen state | Community page | Shows sponsor cards; select a card for its channel. | — |
| SET-ABOUT-12 | Contributors | — | Change tab | Screen state | Community page | Shows contributor cards; select a card for account information. | — |
| SET-ABOUT-13 | Retry | — | Retry | — | An active community tab failed to load | Reloads that tab. | — |
| SET-ABOUT-14 | Open support page | — | Open | — | Supporter details | Opens the project support page. | — |
| SET-ABOUT-15 | Open sponsor channel | — | Open | — | Sponsor details | Opens the sponsor’s channel if a channel link is available. | — |
| SET-ABOUT-16 | Open GitHub Profile | — | Open | — | Contributor details | Opens the contributor’s public profile when available. | — |
| SET-ABOUT-17 | Show Ko-fi QR | — | Show / Hide Ko-fi QR | Screen state | A contributor has a configured support link | Shows or hides the support QR. | — |
| SET-ABOUT-18 | Close | — | Close | — | Supporter, sponsor or contributor details | Returns to the credits list. | — |

Supporters states: “Loading supporters…”, “No supporters found yet.”, “Couldn’t load supporters”. Sponsors: “Loading sponsors…”, “No sponsors found yet.”, “Couldn’t load sponsors”. Contributors: “Loading GitHub contributors…”, “No contributors found yet.”, “Couldn’t load contributors”. The detail dialog title is the selected person or sponsor name. Arrows move between tabs, cards and dialog actions; OK selects or opens; Back closes. Licenses & Attribution says “Data providers, service credits, and Android playback licenses used by Nuvio TV.” Its sections are “APP LICENSE”, “DATA & SERVICES”, “ANDROID PLAYBACK LICENSES” and “UI LIBRARIES”; the links below appear in that order.

**Code.** `SupportersContributorsScreen.kt` (`SupportersContentPanel`, `SupportersTabContent`, `SponsorsTabContent`, `ContributorsTabContent`, `SupporterDetailsDialog`, `SponsorDetailsDialog`, `ContributorDetailsDialog`), `SupportersContributorsViewModel.kt`; `LicensesAttributionsScreen.kt` (`LicensesAttributionsDetailsPanel`, `AttributionDetailRow`, attribution list builders).

## License and attribution links

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-ABOUT-27 | Nuvio TV | Source code and license terms are available in the project repository. Licensed under the GNU General Public License v3.0. | Open | — | APP LICENSE | OK opens the TV project's repository. | — |
| SET-ABOUT-28 | SponsorBlock | Segment data from SponsorBlock by Ajay Ramachandran and community contributors (CC BY-NC-SA 4.0). | Open | — | DATA & SERVICES | OK opens the SponsorBlock project. | — |
| SET-ABOUT-29 | DeArrow | Alternative titles and thumbnails from DeArrow by Ajay Ramachandran and community contributors (CC BY-NC-SA 4.0). | Open | — | DATA & SERVICES | OK opens the DeArrow project. | — |
| SET-ABOUT-30 | The Movie Database (TMDB) | TMDB API attribution | Open | — | DATA & SERVICES | OK opens the TMDB site. | — |
| SET-ABOUT-31 | Trakt | Trakt authentication and sync attribution | Open | — | DATA & SERVICES | OK opens the Trakt site. | — |
| SET-ABOUT-32 | Simkl | Simkl tracking attribution | Open | — | DATA & SERVICES | OK opens the Simkl site. | — |
| SET-ABOUT-33 | Premiumize | Premiumize access and cloud playback attribution | Open | — | DATA & SERVICES | OK opens the Premiumize site. | — |
| SET-ABOUT-34 | TorBox | TorBox access and cloud playback attribution | Open | — | DATA & SERVICES | OK opens the TorBox site. | — |
| SET-ABOUT-35 | MDBList | MDBList ratings and tracking attribution | Open | — | DATA & SERVICES | OK opens the MDBList site. | — |
| SET-ABOUT-36 | IntroDB | IntroDB community timestamps attribution | Open | — | DATA & SERVICES | OK opens the IntroDB site. | — |
| SET-ABOUT-37 | IMDb Non-Commercial Datasets | Ratings and vote counts attribution | Open | — | DATA & SERVICES | OK opens the IMDb datasets page. | — |
| SET-ABOUT-38 | Nuvio One | Adapted NuTube and Music features, GPLv3 | Open | — | ANDROID PLAYBACK LICENSES | OK opens the original Nuvio One repository. | — |
| SET-ABOUT-39 | BitChord | Music library, lyrics, matching and playback design attribution | Open | — | ANDROID PLAYBACK LICENSES | OK opens the BitChord repository. | — |
| SET-ABOUT-40 | SmartTube / MediaServiceCore | Shared media engine attribution | Open | — | ANDROID PLAYBACK LICENSES | OK opens the MediaServiceCore repository. | — |
| SET-ABOUT-41 | Schibsted Grotesk | Music uses Schibsted Grotesk by the Schibsted-Grotesk Project Authors under the SIL Open Font License 1.1. | Open | — | ANDROID PLAYBACK LICENSES | OK opens the font repository. | — |
| SET-ABOUT-42 | AndroidX Media3 ExoPlayer 1.8.0 | Used as an Android playback engine. Licensed under the Apache License, Version 2.0. | Open | — | ANDROID PLAYBACK LICENSES | OK opens the Apache 2.0 license. | — |
| SET-ABOUT-43 | libmpv / libmpv-android | Used as an Android playback engine. The libmpv-android wrapper is licensed under the MIT license; mpv/libmpv and bundled native components retain their upstream license terms. | Open | — | ANDROID PLAYBACK LICENSES | OK opens the Android wrapper project. | — |
| SET-ABOUT-44 | Audio subtitle sync | Credits Silero VAD, sherpa-onnx, and the English speech recognition model | Open | — | ANDROID PLAYBACK LICENSES | OK opens the sherpa-onnx project. | — |
| SET-ABOUT-49 | Haze 1.7.2 | Used for background blur effects. Created by Chris Banes. Licensed under the Apache License, Version 2.0. | Open | — | UI LIBRARIES | OK opens the Haze license. | — |

Up and Down move through the links in the order above; OK opens the link, and Back returns to About.

**Code.** `LicensesAttributionsScreen.kt` (`AttributionDetailRow`, `appLicenseItem`, `dataAttributionItems`, `playbackLicenseItems`).

## Still to check

- SET-ABOUT-10–18 — Verify each community dialog's complete body and focus return per tab; names and dates come from the live list.
- SET-ABOUT-19–26 — Check any system installer text and focus after returning from Android's permission screen; Android supplies both.
- SET-ABOUT-30–40, SET-ABOUT-44 — Replace abbreviated credit descriptions with the full rendered attribution bodies.
