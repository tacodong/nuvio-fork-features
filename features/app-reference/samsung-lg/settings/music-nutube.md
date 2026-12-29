# Music & NuTube — Samsung and LG

Source `7314b70d` (1.12.0). LG only (webOS 5 and later); Samsung shows neither toggle. The two on/off switches are in Settings → Layout → Sidebar & Navigation, each section's gear holds a short list (Music: 2 choices and the account; NuTube: Quality, SponsorBlock and its categories, and the account), and the choices are stored on the TV for all profiles.

## Music

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-MEDIA-01 | Different | "Music" switch in Settings → Layout, "Show YouTube Music in the menu. An account is optional." Off by default. Not synced or backed up. | `js/ui/screens/settings/settingsLayoutMarkup.js`, `js/music/musicSettings.js` (`MusicSettings`) |
| SET-MEDIA-02 | Missing | No switch; music always keeps playing while you browse and stops for a video. | `js/music/musicPlayer.js` (`tick`) |
| SET-MEDIA-03 | Missing | No switch; music pauses when the app is hidden. Whether these TVs allow background play is unproven. | `js/music/musicPlayer.js` (`onHidden`) |
| SET-MEDIA-04 | Different | "Sound": Best (default) or Save data. No description. | `js/ui/screens/music/musicScreen.js` (`settingRows`) |
| SET-MEDIA-05 | Different | "Keep going with similar songs", On by default. Stored on this TV only. | `js/music/musicSettings.js` (`normalize`) |
| SET-MEDIA-06, SET-MEDIA-07, SET-MEDIA-08, SET-MEDIA-09, SET-MEDIA-10, SET-MEDIA-11, SET-MEDIA-12 | Missing | No track transition, skip silence, speed, equalizer, download quality, sleep timer or Integrations. The app's player sleep timer does not stop Music. | `js/ui/screens/music/musicScreen.js` (`settingRows`) |

## NuTube

| ID | Same, different or missing | How Samsung and LG do it | Code |
|---|---|---|---|
| SET-MEDIA-13 | Different | "NuTube" switch in Settings → Layout, "Show YouTube in the menu. An account is optional." Off by default. LG only. Not synced or backed up. | `js/ui/screens/settings/settingsLayoutMarkup.js`, `js/nutube/nutubeSettings.js` (`available`) |
| SET-MEDIA-14 | Different | "YouTube account · Sign in" (or the top "Sign in" button) shows a QR code and the address and code Google returns, with a note that a spare account is safer. | `js/ui/screens/nutube/mediaScreenBase.js` (`openSignIn`), `js/nutube/youtubeAccount.js` (`startSignIn`) |
| SET-MEDIA-15 | Same | "Cancel" stops the pending request. | `js/ui/screens/nutube/mediaScreenBase.js` (`closeDialog`) |
| SET-MEDIA-16 | Different | The row reads "YouTube account" with "[name] · Sign out" and can be pressed. | `js/ui/screens/nutube/mediaScreenBase.js` (`accountRow`) |
| SET-MEDIA-17 | Different | Asks "Sign out of YouTube?" first ("Only this profile on this TV is signed out."), then tells Google to revoke the sign-in. | `js/nutube/youtubeAccount.js` (`signOut`) |
| SET-MEDIA-18 | Missing | No NuTube row on Home. | - |
| SET-MEDIA-19 | Missing | No switch; the clock is always shown. | `js/ui/screens/nutube/mediaScreenBase.js` (`renderTop`) |
| SET-MEDIA-20 | Missing | No thumbnail previews. | - |
| SET-MEDIA-21 | Different | No switch. Captions start off; the last language you picked in the player is used again. | `js/ui/screens/nutube/nutubePlayer.js` (`setCaptions`) |
| SET-MEDIA-22 | Missing | No choice; topic pages are always asked for the United States. | `js/nutube/youtubeClient.js` (`PAGES`) |
| SET-MEDIA-23 | Missing | No choice; fixed at 5 across. | `js/ui/screens/nutube/mediaScreenBase.js` (`columns`) |
| SET-MEDIA-24 | Missing | No autoplay; the player closes when a video ends. | `js/ui/screens/nutube/nutubePlayer.js` (`handleVideo`) |
| SET-MEDIA-25, SET-MEDIA-26 | Missing | No compatibility or video format setting. The app keeps VP9, or H.264 when that goes higher, by itself. | `js/nutube/youtubePlaylist.js` (`tidyMasterPlaylist`) |
| SET-MEDIA-27 | Different | Called "Quality", no description; same choices, Auto by default. | `js/ui/screens/nutube/nutubeScreen.js` (`settingRows`) |
| SET-MEDIA-28, SET-MEDIA-29, SET-MEDIA-30 | Missing | No volume offset, better titles or better thumbnails. | - |
| SET-MEDIA-31 | Different | No switch; Shorts are always left out. | `js/nutube/youtubeTvPages.js` (`parseTile`) |
| SET-MEDIA-32 | Missing | Watched videos cannot be hidden (cards show a progress bar). | `js/ui/screens/nutube/nutubeScreen.js` (`card`) |
| SET-MEDIA-33 | Different | No switch; upcoming videos are always left out. | `js/nutube/youtubeParse.js` (`fromVideoRenderer`, `fromLockup`), `js/nutube/youtubeTvPages.js` (`parseTile`) |
| SET-MEDIA-34, SET-MEDIA-35, SET-MEDIA-36 | Missing | No hidden words or channels. | - |
| SET-MEDIA-37 | Missing | No saved setting. The page you were on is kept only while the app stays running. | `js/ui/screens/nutube/mediaScreenBase.js` (`mount`) |
| SET-MEDIA-38, SET-MEDIA-39 | Missing | Tabs cannot be reordered or hidden. | `js/ui/screens/nutube/nutubeScreen.js` (`TABS`) |
| SET-MEDIA-40 | Different | The row is called "SponsorBlock"; Off by default. | `js/ui/screens/nutube/nutubeScreen.js` (`settingRows`) |
| SET-MEDIA-41 | Missing | No "ask first"; marked parts are always skipped. | `js/ui/screens/nutube/nutubePlayer.js` (`tick`) |
| SET-MEDIA-42 | Missing | No switch; a "Skipped: [category]" notice always shows. | `js/ui/screens/nutube/nutubePlayer.js` (`tick`) |
| SET-MEDIA-43 | Different | "Skip: Sponsors", On by default. | `js/nutube/nutubeSettings.js` (`SPONSOR_CATEGORIES`) |
| SET-MEDIA-44, SET-MEDIA-45, SET-MEDIA-46, SET-MEDIA-48 | Same | "Skip: Self-promotion", "Like and subscribe reminders" (both On), "Intros", "Previews and recaps" (both Off). | `js/nutube/nutubeSettings.js` (`SPONSOR_CATEGORIES`, `DEFAULTS`) |
| SET-MEDIA-47 | Different | "Skip: End cards", Off by default. | `js/nutube/nutubeSettings.js` (`SPONSOR_CATEGORIES`) |
| SET-MEDIA-49 | Different | "Skip: Parts of music videos without music", Off by default. | `js/nutube/nutubeSettings.js` (`SPONSOR_CATEGORIES`) |
| SET-MEDIA-50 | Different | "Skip: Tangents and jokes", Off by default. | `js/nutube/nutubeSettings.js` (`SPONSOR_CATEGORIES`) |

## Still to check

- The sign-in success and failure screens on a real LG.
