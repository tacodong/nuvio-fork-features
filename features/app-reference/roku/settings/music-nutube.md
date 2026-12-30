# Music & NuTube — Roku

Source `713d4b63`. [Android TV reference](../../android-tv/settings/music-nutube.md).

Music comes first, then NuTube. Music rows are from `8326ed78`.

## Music

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-MEDIA-01 | Different | “Show Music in the menu”; YouTube Music only. Default off. | `components/MusicUi.brs` (`Music_Section`) |
| SET-MEDIA-05 | Different | “Keep going with similar songs”. Default on. | `components/MusicUi.brs` (`Music_Section`) |
| SET-MEDIA-02–SET-MEDIA-04, SET-MEDIA-06–SET-MEDIA-12 | Missing | Music always goes on while browsing, and can’t go on outside the app. Roku has “Save what you play” and “Clear listening history” instead. | `components/MusicUi.brs` (`Music_Section`) |

## NuTube

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-MEDIA-13 | Different | “Show NuTube in the menu”, default off. Other rows appear when enabled. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-14 | Different | “YouTube account” → “Sign in” opens a panel with a code and a QR code. One account per profile. | `components/NuTubeUi.brs` (`NuTube_SignIn`) |
| SET-MEDIA-15 | Different | Back closes the panel and stops the sign-in. | `components/NuTubeUi.brs` (`NuTube_SignStop`) |
| SET-MEDIA-16 | Different | The “YouTube account” row shows the account's name. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-17 | Different | The same row opens a menu with “Sign out”, which also tells Google. | `components/NuTubeUi.brs` (`NuTube_AccountSheet`, `NuTube_SignOut`) |
| SET-MEDIA-18–SET-MEDIA-23 | Missing | No corresponding Roku control in this settings section. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-24 | Different | “Play the next video”, default on: the next one in the list or a related one. | `components/NuTubeUi.brs` (`NuTube_Section`), `components/views/NuTubePlayer.brs` (`NuP_NextItem`) |
| SET-MEDIA-25 | Different | “Use H.264 video only” is off by default and limits quality to 1080p when on. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-26 | Different | “Use H.264 video only” is off by default and limits quality to 1080p when on. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-27 | Different | “Quality” is the highest NuTube may use: Automatic, or 2160p to 360p. The player changes the same setting. | `components/NuTubeUi.brs` (`NuTube_QualitySheet`) |
| SET-MEDIA-28–SET-MEDIA-35 | Missing | No corresponding Roku control in this settings section. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-36 | Different | “Hidden channels” opens a list; choosing one shows it again. | `components/NuTubeUi.brs` (`NuTube_Row`) |
| SET-MEDIA-37–SET-MEDIA-39 | Missing | No corresponding Roku control in this settings section. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-40 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-41–SET-MEDIA-42 | Missing | No corresponding Roku control in this settings section. | `components/NuTubeUi.brs` (`NuTube_Section`) |
| SET-MEDIA-43 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-44 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-45 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-46 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-47 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-48 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-49 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
| SET-MEDIA-50 | Different | “Skip sponsors (SponsorBlock)” defaults off. Enabling it reveals individual segment categories. | `components/NuTubeUi.brs` (`NuTube_Section`); `components/NuTubeUi.brs` (`NuTube_KindNames`) |
