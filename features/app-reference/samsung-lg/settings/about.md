# About — Samsung and LG

Source `7314b70d` (1.12.0). There is no update channel or Beta. NuTube and Music credits, including SponsorBlock, are missing from Licenses & Attribution.

## App information and updates

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ABOUT-01 | Missing | No update channel setting; only full releases are offered. |  |
| SET-ABOUT-02 | Same | On by default. Shown on Samsung, and on LG only with the direct updater or Homebrew Channel. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`), `js/core/update/updateController.js` |
| SET-ABOUT-03 | Not applicable | Android install optimisation; these TVs have no APK installer. |  |
| SET-ABOUT-04 | Same | Off by default, shown where the app can update itself. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`), `js/core/update/updateController.js` (`setAutoInstallEnabled`) |
| SET-ABOUT-05 | Same | On by default, shown when automatic install is on. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`) |
| SET-ABOUT-06 | Different | Same on Samsung and updater-capable LG. Otherwise the subtitle reads "Check the latest release for manual installation" and an "App Update" dialog is used. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`) |
| SET-ABOUT-07 | Same | "Privacy Policy" opens a link. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`) |
| SET-ABOUT-08 | Same | "Support Nuvio", always shown. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`) |
| SET-ABOUT-09 | Different | Subtitle is "Data & services". | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`) |

## Update channel choices

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ABOUT-45, SET-ABOUT-46, SET-ABOUT-47, SET-ABOUT-48 | Missing | No channel picker or Beta consent. |  |

## Community and legal pages

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ABOUT-10 | Different | Supporters is the first tab but the page opens on Contributors. | `js/ui/screens/supporters/supportersContributorsScreen.js` (`DEFAULT_TAB`) |
| SET-ABOUT-11, SET-ABOUT-12 | Same | "Sponsors" and "Contributors" tabs. | `js/ui/screens/supporters/supportersContributorsScreen.js` (`TABS`) |
| SET-ABOUT-13 | Same | "Retry" on a failed tab. | `js/ui/screens/supporters/supportersContributorsScreenMethods-03-activate-target.js` (`activateTarget`) |
| SET-ABOUT-14, SET-ABOUT-15, SET-ABOUT-16 | Same | Same three open actions. | `js/ui/screens/supporters/supportersContributorsScreenMethods-02-render-contributor-card.js` (`renderDialog`) |
| SET-ABOUT-17 | Same | "Show Ko-fi QR" / "Hide Ko-fi QR". | `js/ui/screens/supporters/supportersContributorsScreenMethods-02-render-contributor-card.js` (`renderDialog`) |
| SET-ABOUT-18 | Same | "Close". | `js/ui/screens/supporters/supportersContributorsScreenMethods-02-render-contributor-card.js` (`renderDialog`) |
| SET-ABOUT-19 | Same | Release notes button on the banner. | `js/ui/components/updateBanner.js` |
| SET-ABOUT-20 | Different | "Download" on Samsung; LG shows "Install", which downloads and installs together. | `js/ui/components/updateBanner.js`, `js/core/update/updateController.js` (`downloadUpdate`) |
| SET-ABOUT-21 | Same | "Retry". | `js/ui/components/updateBanner.js` |
| SET-ABOUT-22 | Different | Samsung: "Install" reloads into the new version. LG has no separate install step. | `js/core/update/updateController.js` (`installUpdate`) |
| SET-ABOUT-23, SET-ABOUT-24, SET-ABOUT-25 | Not applicable | Android installer and permission dialogs. |  |
| SET-ABOUT-26 | Same | "Close", hidden while downloading. | `js/ui/components/updateBanner.js` |

## License and attribution links

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-ABOUT-27 | Different | Same text, but the link opens the NuvioTVSmart repository. | `js/ui/screens/settings/licensesAttributionsScreen.js` (`SECTIONS`) |
| SET-ABOUT-28 | Missing | No SponsorBlock credit, although NuTube on LG uses it. |  |
| SET-ABOUT-29 | Missing | No DeArrow entry (no DeArrow feature was found either). |  |
| SET-ABOUT-30, SET-ABOUT-31, SET-ABOUT-32, SET-ABOUT-33, SET-ABOUT-34, SET-ABOUT-35, SET-ABOUT-36, SET-ABOUT-37 | Same | Same data and service credits. | `js/ui/screens/settings/licensesAttributionsScreen.js` (`SECTIONS`) |
| SET-ABOUT-38, SET-ABOUT-39, SET-ABOUT-40, SET-ABOUT-41 | Missing | No credits for Nuvio One, BitChord, MediaServiceCore or Schibsted Grotesk. |  |
| SET-ABOUT-42, SET-ABOUT-43 | Not applicable | Android playback engines. These TVs list hls.js, dash.js and other web libraries instead. |  |
| SET-ABOUT-44 | Not applicable | No speech recognition model is used by the Samsung or LG app. |  |
| SET-ABOUT-49 | Not applicable | Haze is an Android interface library. |  |

## Samsung and LG only

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| L-ABOUT-01 | Samsung and LG only | "Console debug": shows the latest errors and warnings. | `js/ui/screens/settings/settingsScreenMethods-12-render-trakt-stats-strip.js` (`renderAboutSection`) |
| L-ABOUT-02 | Samsung and LG only | Credits for hls.js, dash.js, JSZip, pako, libbitsub and Material Icons. | `js/ui/screens/settings/licensesAttributionsScreen.js` (`SECTIONS`) |

## Still to check

- SET-ABOUT-07, SET-ABOUT-14, SET-ABOUT-15, SET-ABOUT-16 and the license links — whether opening a web link does anything on each TV.
