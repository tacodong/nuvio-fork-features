# Movie and show details

**From source only.** These ordinary Compose pages do not wrap their content in `MuiScale`; on the 960 dp-wide reference box, multiply dp by 2 for an approximate 1920 px canvas. No capture was checked. Dimensions below are source dimensions, not measured pixels. `MetaDetailsScreen.kt:1356–1454`, `CastDetailScreen.kt:261–289`, `StreamScreen.kt:720–749`.

## Hero and actions

The detail page presents the selected movie or show, then its available episodes and related material. The hero is 540 dp high normally, and at least 540 dp or the screen height while a trailer plays (`HeroSection.kt:219–221`). Its contents have `xxxl` theme spacing at both sides and `lg` at the bottom (`HeroSection.kt:232–238`). The logo, metadata, description and action controls depend on the metadata available; not all typography has been verified.

The action row is spaced by `md`. Its conditional order is Play or the next episode, Download movie, Add to library or Remove from library, calendar bell, Mark watched or Mark unwatched, rating, Play trailer, and random episode. Unavailable actions are omitted, not left as blank placeholders (`HeroSection.kt:301–403`). Play and library also have long-press handlers. Play can be disabled and then shows the unavailable label (`HeroSection.kt:305–310`, `327–337`). The play button uses 14 dp vertical padding and an 18 dp icon; icon actions use 22 dp icons (`HeroSection.kt:542–565`, `594–618`).

The trailer can change the hero height and logo treatment. The action area animates away while appropriate; do not infer a fixed layout during playback (`HeroSection.kt:192–221`, `295–299`).

### Action reference

The following labels are accessible descriptions for icon buttons, not necessarily printed next to each icon.

| Order | Control | When present | Interaction |
|---|---|---|---|
| 1 | Play triangle; `Play` or a next-episode label | Always; may be disabled with `Playback unavailable` | OK plays; hold OK opens its alternate action (`HeroSection.kt:305–310`; `strings.xml:187–188`, `239`) |
| 2 | Download icon, `Download movie` | Movie download callback exists | OK downloads (`HeroSection.kt:318–325`) |
| 3 | Bookmark/add icon, `Add to library` or `Remove from library` | Always | OK toggles; hold OK has a separate handler (`HeroSection.kt:327–338`; `strings.xml:189–190`) |
| 4 | Bell | Calendar bell exists for the title | OK toggles calendar notification (`HeroSection.kt:340–351`) |
| 5 | Eye, `Mark as watched` or `Mark as unwatched` | Watched toggle is allowed | OK toggles; unavailable during pending update (`HeroSection.kt:354–373`; `strings.xml:191–192`) |
| 6 | Star, rating | A rating provider is available | OK opens rating (`HeroSection.kt:376–382`) |
| 7 | Trailer icon, `Play trailer` | Trailer available and button enabled | OK plays trailer (`HeroSection.kt:384–390`; `strings.xml:193`) |
| 8 | Shuffle or stop | Random episode button enabled | OK starts or stops shuffle (`HeroSection.kt:393–403`) |

Play has a 32 dp radius and 24 dp horizontal and 14 dp vertical content padding. Its icon is 18 dp. Circular icon actions are 48 dp across, with 22 dp icons. Action row gap is 12 dp (`HeroSection.kt:301–303`, `542–565`, `590–618`; `SpacingTokens.kt:64–68`).

### Backdrop, metadata and Back

- The backdrop uses the backdrop URL, falling back to the poster (`MetaDetailsScreen.kt:2519`).
- A background-coloured start-edge gradient fades across 78% of the width; its opacity steps down from 100% through 95%, 84%, 70%, 52%, 34%, 18%, 7%, to transparent. RTL mirrors it (`MetaDetailsScreen.kt:191`, `2556–2595`).
- A bottom gradient begins at 38% of the height and reaches opaque background at the bottom (`MetaDetailsScreen.kt:2603–2624`).
- The first metadata row contains genres, release date, IMDb then TMDB rating where present. Separators appear only as needed. The secondary row contains age and status badges followed by available runtime, country and language (`HeroSection.kt:799–909`).
- Play is white with black text both idle and focused, plus the focus ring. Icon actions use `BackgroundCard` and `TextPrimary`, changing to `Secondary` and `OnSecondary` with a ring when focused (`HeroSection.kt:535–550`, `590–613`).
- Back dismisses a selected comment, then shared trailer overlay, then a playing trailer, otherwise exits the page. A trailer Back restores Play focus (`MetaDetailsScreen.kt:569–582`).

### Trailer autoplay and defaults

Autoplay is on by default. Its delay is 7 seconds. The timer starts only with the Play button focused, an available in-app trailer, no already-playing trailer, autoplay enabled, and no trailer already played (`TrailerSettingsDataStore.kt:39–43`; `MetaDetailsViewModel.kt:3372–3389`). The selected delay is in seconds and is converted to milliseconds (`MetaDetailsViewModel.kt:418–419`).

| Preference | Default | Source |
|---|---|---|
| Season posters | Off; text chips instead | `LayoutPreferenceDataStore.kt:365–370` |
| Blur unwatched episodes | Off | `LayoutPreferenceDataStore.kt:365–366` |
| Random episode | Off | `LayoutPreferenceDataStore.kt:373–374` |
| Episode options style | Blur | `LayoutPreferenceDataStore.kt:392–395` |
| Trailer button | On, subject to availability | `LayoutPreferenceDataStore.kt:451–452` |
| Full release date | On | `LayoutPreferenceDataStore.kt:463–464` |
| Poster corner radius | 12 dp | `LayoutPreferenceDataStore.kt:62`, `344–345` |
| Trailer in background | Off | `TrailerSettingsDataStore.kt:39–44` |
| Pause trailer on scroll | On | `TrailerSettingsDataStore.kt:39–44` |
| Trailer subtitles | Off | `TrailerSettingsDataStore.kt:45–46` |

**What is easy to get wrong:** Treating every action as always present, or moving the conditional download button after the library action.

### Hero detail and focus

- The default logo box is 100 dp high and at most 40% of the row width, fit and aligned to the start. A missing or failed logo uses the title in `displayMedium` and `TextPrimary`. (`HeroSection.kt:159–170`, `201–215`, `241–268`).
- Hero content is bottom-aligned. In source order, it is logo or title, actions, optional calendar next line, creator/director/writer credit, optional MDBList ratings, description, then the metadata row (`HeroSection.kt:225–238`, `301–305`, `406–449`). This order is not interchangeable.
- Description and credit are at most 60% of the content width. Credit is one line with ellipsis. The description can open a full synopsis (`HeroSection.kt:411–421`, `431–440`).
- The source requests focus for the Play action (`MetaDetailsScreen.kt:1688`). Restore and overlay cases have their own focus handling; do not treat this as a guarantee for every return navigation.
- During a visible trailer, the non-logo action content is hidden. If the logo remains visible, it shrinks to 60 dp high and 25% width over 600 ms; if hidden it slides down 140 dp over 600 ms (`HeroSection.kt:188–215`, `271–294`).

## Seasons and episodes

A series with seasons normally shows season tabs before its episode row. A single season for metadata of type `other` suppresses those tabs (`MetaDetailsScreen.kt:2906–2922`). Labels are `Specials` for season zero and `Season %1$d` otherwise (`EpisodesSection.kt:354`; `strings.xml:199–200`). Season actions include watched-state changes and, when available, marking previous seasons watched (`EpisodesSection.kt:1396–1421`).

| Element | Source size or rule |
|---|---|
| Text season chip | 20 dp radius; label padded 20 dp horizontally and 10 dp vertically (`EpisodesSection.kt:331`, `447`) |
| Optional poster season tab | 150 dp high, 6 dp radius (`EpisodesSection.kt:141–142`) |
| Episode card, 960 dp-wide device | 320 × 207 dp; user-selected corner radius, default argument 12 dp; 22 sp title and 18 sp description line height, description at most three lines (`EpisodesSection.kt:1453–1456`, `1511–1534`) |
| Wider device | At 1000 dp: 360 × 235 dp; at 1300 dp: 400 × 263 dp (`EpisodesSection.kt:1459–1464`, `1485–1490`) |

The card can display progress, watched state, rating and episode information. Episode cards also display progress and watched state. `EpisodesSection.kt:1221–1245`, `1313–1367`.

### Episode artwork

The whole 320 × 207 dp card is filled by cropped artwork, not an image above separate text. It has a transparent-to-black bottom scrim, reaching 95% black at the bottom; the text column is bottom-aligned (`EpisodesSection.kt:1113–1179`). Focus adds a ring without replacing the artwork (`EpisodesSection.kt:1106–1111`).

At the 960 dp reference width, the episode row's side padding is 48 dp, vertical padding and gap are 16 dp, and text content padding is 16 dp with 20 dp at the bottom (`EpisodesSection.kt:1511–1525`; `SpacingTokens.kt:65–68`). The card's focus ring follows the user-selected corner shape (`EpisodesSection.kt:1106–1111`).

### Episode options

Hold OK on an episode to open its options. The options depend on watched status, rewatch, available provider, playback and progress. In order, the list can contain:

1. `Mark as rewatched` or `Mark as not rewatched`.
2. `Mark as watched` or `Mark as unwatched`.
3. `Mark season as watched` or `Mark season as unwatched`.
4. `Mark previous in this season as watched`.
5. Episode rating or the current rating.
6. Play, Playing, or the unavailable label.
7. Extra supplied actions, then `Open episode comments`.
8. `Play manually`, then `Start from beginning` when applicable.

The first enabled action is initially selected (`EpisodeOptionsOverlay.kt:220–324`; `strings.xml:175`, `205–215`). Rewatch state suppresses the original watched toggle until the rewatch is removed. The artwork overlay uses an unwatched-episode blur when that setting is on (`EpisodeOptionsOverlay.kt:234–247`, `679–685`). In the noncompact overlay the action column is 360 dp wide, with 64 dp horizontal and 48 dp vertical padding; compact uses 320 dp and 32/24 dp (`EpisodeOptionsOverlay.kt:160–164`).

**What is easy to get wrong:** Using the 400 dp wide-screen card on the 960 dp reference box, or showing `Season 0` instead of `Specials`.

## Related sections and comments

The available related tabs are built in this order: `Creator and Cast`, `Ratings`, `More like this`, `Trailer`, then the collection name or collection fallback. Each is conditional. Ratings here is an episode-ratings section for shows when enabled (`MetaDetailsScreen.kt:2192–2197`, `2217–2260`; `strings.xml:246–252`). Comments are a separate section below the related area, not one of these tabs (`MetaDetailsScreen.kt:3348–3350`).

| Content | Source size |
|---|---|
| Cast person | 150 dp item width; 100 dp portrait; names and roles below (`CastSection.kt:201–202`, `545–569`) |
| Trailer | 260 × 146 dp card (`TrailerSection.kt:168–171`) |
| More like this | 260 × 146 dp card (`MoreLikeThisSection.kt:112–115`) |
| Collection | 260 × 146 dp card (`CollectionSection.kt:112–115`) |
| Comment | 360 × 230 dp, 18 dp inner padding (`CommentsSection.kt:542–560`) |
| Rating panel | 560 dp wide; score 64 sp with 68 sp line height (`RatingPanel.kt:66`, `204`) |

Comments use `Comments` and `Reviews from Trakt`. Show comments can switch between `Show` and `Episode`; the episode picker is `Choose Episode`. Empty and failure text are `No Trakt reviews available yet.` and `Couldn't load Trakt reviews right now.` Spoilers say `Spoiler review. Press OK to reveal.` (`strings.xml:256–276`; `CommentsSection.kt:279–301`, `387–397`, `534`).

The currently selected related tab supplies one row. A collection can instead be split out into a separate subsequent row. After comments come company rows: shows put `Network` before `Production`, movies put `Production` before `Network`, and empty rows are absent (`MetaDetailsScreen.kt:3142–3160`, `3305–3307`, `3348–3350`, `3382–3385`, `3413–3415`, `3443–3445`, `3473–3475`; `strings.xml:264–265`). Company logo tiles are 140 dp wide and `huge` high (`CompanyLogosSection.kt:271–272`).

Episode ratings show `Loading episode ratings...` while loading and `Episode ratings are unavailable.` when unavailable. Season controls have 14 dp corners; each episode rating tile is 72 × 46 dp (`EpisodeRatingsSection.kt:140–159`, `197–218`, `265–281`; `strings.xml:2601–2602`).

The rating action is a round-ended `BackgroundCard` surface, focused `Secondary` with a ring and 1.1 scale. It shows an outlined star without a rating or filled star and number with a rating (`RatingActionButton.kt:65–71`, `94–128`, `144–149`).

The rating dialog requests initial focus on the stars. Its save action is enabled only for a positive changed score and while not saving. Confirm on the stars saves under the same condition; an existing rating enables Remove (`RatingPanel.kt:116–145`, `156–173`).

The rating dialog can offer Remove and Save and identifies its sync provider (`RatingPanel.kt:141–169`). Its focused and selected colours, complete labels and provider availability are not yet verified.

**What is easy to get wrong:** Making comments another related tab, or showing the show-only ratings tab for every movie.

### Check your page

1. Open a movie and check that the logo or fallback title appears above its actions.
2. Move focus across the actions and check the conditional order.
3. Open a show and check season labels, including `Specials` when present.
4. Focus an episode and check that its text overlays the image.
5. Hold OK on an episode and check that its available actions open.
6. Select each available related tab and check the content changes.
7. Find comments below the related area and reveal a spoiler with OK.
8. Open a rating, change the stars and check Save and Remove availability.
9. If a trailer plays, press Back and check that the detail page returns.
10. Check network and production rows in the order appropriate to a show or movie.

# Cast person page

**From source only.** This page presents a portrait and biography above filmography. The background has a start-edge accent gradient fading to transparent by 60% of the width; it mirrors for RTL (`CastDetailScreen.kt:261–280`). The portrait is 160 × 240 dp; the hero uses `xxxl` side padding and `xxl` top padding (`CastDetailScreen.kt:386–394`). Name and birth/death information sit alongside it. A truncated biography can expand when the portrait is selected; expanded biography hides filmography (`CastDetailScreen.kt:289–304`, `479–550`).

The `Filmography` heading includes the visible count, and conditional filters are `All`, `Movies`, `Series` (`CastDetailScreen.kt:312–320`, `645–647`; `strings.xml:2566–2567`). Filmography cards are 112 dp wide; source has 168 dp and 240 dp height variants (`CastDetailScreen.kt:224–234`). Empty/error copy and exact variant default are not found.

**What is easy to get wrong:** Leaving the filmography visible when biography is expanded, or omitting the start-side accent gradient.

### Check your page

1. Open a person from the cast row.
2. Check the portrait, name and biography appear above filmography.
3. Check the accent fades from the start edge of the page.
4. Expand a truncated biography and check filmography disappears.
5. Collapse the biography and check filmography returns.
6. When filters are offered, select All, Movies and Series and check the count and credits change.

# Stream list

**From source only.** This page presents title context at left and source selection at right. On the left, the logo is fit inside a 120 dp high area; failed or missing artwork falls back to a centered title, at most three lines. The context column is 80% of the available left width (`StreamScreen.kt:742–770`). Episodes add season and episode information; movies use available genre and year (`StreamScreen.kt:739–740`, `773–778`).

The source list groups entries by provider and uses vertically spaced cards (`StreamScreen.kt:1357–1396`). Loading can show `Finding stream source`; errors provide `Retry` (`StreamScreen.kt:469`, `1109–1150`; `strings.xml:1933–1936`). The page has resume information when available (`StreamScreen.kt:155`). Provider-filter defaults and all directional focus transitions still need verification.

The source region takes 60% of the row (`StreamScreen.kt:581–584`). The backdrop image uses crop aligned to the top end, at 70% opacity while loading and 50% otherwise; the change takes 500 ms (`StreamScreen.kt:657–677`). A horizontal background-colour gradient is strongest at both edges and weakest near the center (`StreamScreen.kt:688–707`).

The right content area contains a rounded, translucent card: resume or download pill, addon filters, optional notice, then loading/error/empty/list (`StreamScreen.kt:957–1007`, `1030–1060`). The resume pill is 36 dp high with 20 dp corners. When the first result finishes loading, the page requests focus for it unless the user already moved (`StreamScreen.kt:912–916`, `984–993`).

A source card fills its list width and grows with content. It uses `BackgroundElevated` both idle and focused, an `md` radius, a focus ring and no focus scale (`StreamScreen.kt:1492–1518`). Inside are a title and optional description, optional top or bottom badges and optional addon logo/name on the right (`StreamScreen.kt:1520–1539`, `1546–1590`, `1598–1624`). Source cards have no fixed height in this implementation. OK selects the card through its click handler (`StreamScreen.kt:1454`, `1492–1494`). A distinct hold-OK action was not found in the card implementation (`StreamScreen.kt:1450–1629`).

The normal empty state reads `No streams found` followed by `Try installing more addons to find streams`. Error text is supplied by the failure and a focused `Retry` control is offered (`StreamScreen.kt:1100–1182`; `strings.xml:1933–1935`).

**What is easy to get wrong:** Assuming a missing logo leaves an empty area; the title is the fallback.

### Check your page

1. Open streams for a movie and check the title context is on the left.
2. Open streams for an episode and check the episode context is shown.
3. Check that a missing or failed logo falls back to the title.
4. Check the provider filters and select one with OK.
5. Check that a source card shows its name and available description and badges.
6. Move focus to a source and check the focus ring is visible.
7. Press OK on a source and check it starts the selected playback flow.
8. Check loading, empty and error states when they can be reproduced; on error select Retry.
