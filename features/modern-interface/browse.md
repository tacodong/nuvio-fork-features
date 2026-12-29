# Search, Discover, Library, Calendar and On Demand

## Search

**From source only.** The side-menu captures show the Search icon, not this page.
The ordinary Compose page uses the TV's dp, not MuiScale: on the reference box
1 dp is 2 px. Search covers catalog, Live TV and On Demand according to the
available scope (`SearchScreen.kt:373–387`).

| Part | Source description |
|---|---|
| Page | Column with large theme spacing between sections; top padding is 10 dp in Discover mode, otherwise theme large; bottom is theme large (`SearchScreen.kt:749–755`). |
| Posters | Width and corner radius come from the user's poster settings (`SearchScreen.kt:333`). |
| Starting state | “Start Searching” / “Enter at least 2 characters” (`SearchScreen.kt:840–847`, `strings.xml:2214–2215`). |
| Discover disabled | “Discover is disabled. Enter at least 2 characters” (`SearchScreen.kt:909–915`, `strings.xml:2216`). |
| Search field | Catalog placeholder “Search movies & series” (`SearchScreen.kt:373`, `strings.xml:2213`). Other scopes have their own placeholders. |
| Other scopes | Live prompts “Type a channel name, number or show”; On Demand prompts “Type a movie or series name” (`SearchScreen.kt:380–381`, `strings.xml:2229–2230`). |

The page distinguishes searching, pending query, no results and starting states
(`SearchScreen.kt:928`). Exact field geometry and hold-OK behaviour were not found in the Search input.

Search's top row is Discover button, microphone when speech recognition is
available, text field, then a clear button only for a non-empty query
(`SearchScreen.kt:1414–1450,1510–1545,1654–1665`). Discover and microphone
buttons use theme `huge` size and `md` corner radius, card fill, and the focus
ring border when focused (`SearchScreen.kt:1420–1438,1512–1533`). The source
snapshot's Search input has no language-switch button (`SearchScreen.kt:1387–
1675`); this observation is about 1.2.0, not later fork changes.

Initial focus goes to the microphone when voice recognition is available,
otherwise the text field; saved focus takes precedence (`SearchScreen.kt:208–210,615–628`). The input
accepts one line with autocorrect off; Done submits and hides the system
keyboard; Enter submits; Down hides the keyboard and moves to the first
available result (`SearchScreen.kt:1589–1637`, `779–792`). Recent searches
have “Recent searches” and “Clear history”, a selectable query and individual
remove action; rows are separated by 10 dp (`SearchScreen.kt:1218–1252,
1272–1279,1315–1333`; `strings.xml:2217–2218`). The clear icon returns focus
to the field (`SearchScreen.kt:1654–1665`).

Voice errors are “No speech detected. Try again.”, “Microphone permission is
required for voice search.”, “Voice recognition failed. Try again.” and “Voice
search is unavailable on this device.” (`strings.xml:2220–2223`). Catalog empty
is “No Results” / “Try searching with different keywords”; other scopes use
“No channels or shows found”, “Nothing found in On Demand”, or “No channels,
shows or On Demand found” (`strings.xml:2224–2233`). Errors include “No
searchable catalogs found in installed addons”, “Failed to load addons” and
“Search failed” (`strings.xml:2234,3275–3276`). Results can include Live TV,
On Demand and add-on rows in the configured section order (`SearchScreen.kt:
779–792,863–873`).

**What is easy to get wrong:** a catalog search and a Live TV search do not
have the same prompt or results source.

**Check your page**

- Open Search and check the initial focus.
- Check the Discover, microphone, field and conditional clear control.
- Enter a query and press Done; check results.
- Press Down from the field to move to results.
- Select and remove a recent search; clear history.
- Check an empty result and a voice error.
## Discover

**From source only.** Discover presents catalog rows with configurable poster
width and corner radius; poster height is calculated, not a fixed pixel size
(`DiscoverScreen.kt:57–59`). If disabled, show “Discover is disabled” and
“Enable Discover in Layout settings” (`DiscoverScreen.kt:90–91`,
`strings.xml:2681–2682`). The ordinary page is not Mui-scaled. Its filter and grid details follow.

Discover's stored default is `IN_SEARCH`, including invalid stored values
(`LayoutPreferenceDataStore.kt:270–273`); it is opened with the Search-row
Discover button (`SearchScreen.kt:794–801`). Alternative settings put it in
the side menu or turn it off (`MainActivity.kt:1402–1403`,
`DiscoverScreen.kt:88–91`). Its filter row is **Type, Catalog, Genre**, each
with equal weight and theme-md spacing; unselected catalog says “Select”,
unselected genre says “Default” (`SearchDiscoverSection.kt:130–150,152–208`,
`strings.xml:2610–2614`). Dropdown cards have 14 dp corners, 14 dp horizontal
and 10 dp vertical padding; menus are at most 320 dp high
(`SearchDiscoverSection.kt:338–373,412–417`).

The adaptive grid has a 10 dp horizontal gap and theme-lg vertical gap; its
minimum cell size derives from the configured poster size, with a separate
landscape rule (`SearchDiscoverSection.kt:605–609,659–661`). Empty messages are
“Select a catalog” / “Choose a discover catalog to browse” and “No content
found” / “Try a different genre or catalog”; the action says “Load more” and
loading says “Loading...” (`SearchDiscoverSection.kt:275–284,747–753`,
`strings.xml:2608–2618`).

**What is easy to get wrong:** disabled Discover is an explicit state, not an
empty search result.

**Check your page**

- Check the default entry from Search.
- Check Type, Catalog and Genre order.
- Open each filter and select a value.
- Check the adaptive poster grid.
- Check empty and loading states.
- Turn Discover off and check its disabled message.
## Library

**From source only.** The ordinary page is not Mui-scaled. Its initial view is
Saved (`LibraryScreen.kt:167–174`). It can also show Cloud or Servers, depending
on the available modes. The title is “Library” (`LibraryScreen.kt:351`,
`strings.xml:2237`).

| Part | Size or behaviour |
|---|---|
| Grid | Padding: theme xxxl at both sides, xl top, xxl bottom. Horizontal gap theme md, vertical gap theme lg (`LibraryScreen.kt:340–342`). |
| Posters | User-set width and radius; height is width × 3/2 (`LibraryScreen.kt:207–209`). |
| Title | Letter spacing 0.5 sp; source label uses 2 sp letter spacing (`LibraryScreen.kt:351–370`). |
| Loading | “Syncing library…” uses a vertically spaced 14 dp layout (`LibraryScreen.kt:279–304`). |
| Empty | “No items to display”; disconnected Trakt and Simkl have separate connection messages (`LibraryScreen.kt:479–488`, `strings.xml:2347–2354`). |

Cloud offers refresh; the page has a Downloads action (`LibraryScreen.kt:387–413`).
Back behaviour and exact colour values for all Library states remain unverified.

Saved and Cloud are view choices; Servers is offered only when there is an
enabled server (`LibraryScreen.kt:167–174,766–782`). Saved's two rows of
controls are **List, Type, Sort**, then **Genre, Year, Watched**; Sort, Genre
and Year are conditional on available options (`LibraryScreen.kt:1207–1315`,
`strings.xml:2258–2263`). Type is data-dependent and includes “All”
(`LibraryScreen.kt:1232–1242`, `strings.xml:2346`). Sorting options include
“Trakt Order”, “Provider Order”, “Added ↓”, “Added ↑”, “Released ↓”,
“Released ↑”, “Title A-Z”, “Title Z-A” (`strings.xml:2309–2316`). The chosen
sort can be persisted; fallback differs by source, with provider default for
available provider sources and Added ↓ otherwise (`LibraryViewModel.kt:707–718`).

The initial state width is 126 dp, or 252 px at 2 px/dp; corresponding poster
height is 189 dp / 378 px. This is an initial state, subsequently replaced by
the saved poster setting (`LibraryViewModel.kt:145,748–760`, `LibraryScreen.kt:
207–209`). Grid columns are adaptive, using poster width or landscape height as
minimum (`LibraryScreen.kt:315–320`). OK opens detail; hold OK opens poster
options (`LibraryScreen.kt:503–529`). Server shelves have See All only when
more exists, and share the long-press options (`LibraryServerContent.kt:53–71`).
A server failure has a separate 180 dp error region; loading and no-server
content have 260 dp regions (`LibraryServerContent.kt:37–50,74–80`).

The local empty subtitle is “Change your filters or start saving your favorites
to see them here”; Trakt and Simkl use their own hints or disconnected account
messages (`LibraryScreen.kt:479–491`, `strings.xml:2347–2354`).

**What is easy to get wrong:** Saved is the initial view, not necessarily the
only source; a disconnected service is not an ordinary empty library.

**Check your page**

- Open Library and check Saved is selected.
- Check List, Type and Sort, then Genre, Year and Watched.
- Select a filter and check the result grid.
- Press OK on a poster to open details.
- Hold OK on a poster to open options.
- Check empty and disconnected-source messages.
- If configured, open Servers and its See All.
## Catalog See All

**From source only.** This ordinary, non-Mui page expands a catalog into a
poster grid. Its heading is the catalog name, with an add-on source line when
available (`CatalogSeeAllScreen.kt:209–226`). Poster size and radius follow the
user's poster settings (`CatalogSeeAllScreen.kt:93–95`).

| Part | Source size or behaviour |
|---|---|
| Page | Vertical padding theme xl; heading horizontal padding theme xxxl (`CatalogSeeAllScreen.kt:209–216`). |
| Grid | Start padding xxxl, end xl, top md, bottom xxl; horizontal gap md, vertical gap lg (`CatalogSeeAllScreen.kt:248–256`). |
| Loading | More data is requested when the row has more and is not loading (`CatalogSeeAllScreen.kt:162`). |
| Back | Returns using the supplied Back callback (`CatalogSeeAllScreen.kt:101`). |
| Empty | Dedicated empty title and subtitle (`CatalogSeeAllScreen.kt:366–367`). |

Empty-state English labels and all focus colours remain unverified.

See All uses adaptive columns, minimum poster width, or poster height in
landscape (`CatalogSeeAllScreen.kt:243–246`). Height is width × 1.5 and radius
is configured (`CatalogSeeAllScreen.kt:90–97`); the common initial 126 dp
width gives 189 dp height, before saved settings load (`HomeUiState.kt:50`,
`CatalogSeeAllScreen.kt:88–95`). Paging begins when the last visible item is
within 10 items of the end, only if more exists and the row is not loading
(`CatalogSeeAllScreen.kt:151–175`). OK opens detail; hold OK opens poster
options (`CatalogSeeAllScreen.kt:290–300`).

**What is easy to get wrong:** the heading comes from the catalog, not a fixed
“See All” label; pagination is not a separate static list.

**Check your page**

- Open a catalog and check its title and source.
- Check the adaptive poster grid and spacing.
- Press OK on a poster.
- Hold OK to open poster options.
- Scroll near the end and check more items load.
- Press Back and check the previous page.
## Calendar

**From source only.** The side menu opens the Live TV fork calendar, not the
older `ui/screens/calendar/CalendarScreen.kt`: the route explicitly calls
`livetv.calendar.CalendarScreen` (`NuvioNavHost.kt:1865–1867`). This page
uses `MuiScale(1280f)` (`CalendarScreen.kt:435`). The initial tab is Upcoming;
LIST is the fallback unless the saved view is WEEK or MONTH
(`CalendarScreen.kt:205–208`).

| Region | Size or content |
|---|---|
| View selector | Agenda, Week, Month; settings button (`MuiCalendar.kt:130–153`). |
| Tab row | Upcoming, Recently aired, Airing today, Following, Hidden (`CalendarScreen.kt:427–432`). |
| Filters | Shows, Movies, Live TV, optionally Games; Prime time, Streaming, Following (`CalendarScreen.kt:414–422`). |
| Tabs | 32 dp high with 8 dp gaps, followed by 14 dp space (`MuiCalendar.kt:156–173`). |
| List row | 72 dp high, 14 dp corners and horizontal padding, 14 dp gap. Time column 72 dp; image 40 × 56 dp, 6 dp corners (`MuiCalendar.kt:235–246`). |
| Empty panel | 60 dp top padding, 10 dp gaps; 15 sp dim text in a 560 dp width; optional selected 38 dp action (`MuiCalendar.kt:181–186`). |
| States | Loading, connection error with Retry, and different empty messages by tab and filter (`CalendarScreen.kt:458–472`). |

Focused rows use Mui Focus, idle rows Mui Card (`MuiCalendar.kt:235–238`):
normal theme Card `#242424`, Focus based on `#3C3C3C` mixed 10% to the accent
(`MuiKit.kt:117–190`). Back handling depends on whether the sidebar is open
(`CalendarScreen.kt:246`). Week and Month are alternate saved views.

Calendar's saved Live TV setting starts as LIST (`LiveTvModels.kt:691`); the
initial filters are all kinds and all airtimes (`CalendarScreen.kt:205–208`).
Recently aired is omitted in grid view; Hidden appears only when there are
hidden items or it is selected (`CalendarScreen.kt:426–433`). Selecting Week or
Month returns to Upcoming (`CalendarScreen.kt:435–438`). Tap a selected filter
to return to all (`CalendarScreen.kt:411–422`).

On an entry, OK opens Live TV options for a guide airing by default; the setting
can instead prefer the detail page. A game opens its game page (`CalendarScreen.kt:301–314`, `LiveTvModels.kt:693`). Hold OK opens that entry's options
(`CalendarScreen.kt:399–400`, `MuiCalendar.kt:235–238`). Agenda groups entries
under day labels with 8 dp vertical spacing and 12 sp strong dim labels
(`MuiCalendar.kt:296–302`). Week has seven weighted day columns separated by
8 dp, 14 dp day corners and 6 dp internal spacing (`MuiCalendar.kt:731–759`).
Month uses equally weighted cells with 6 dp gaps and 10 dp corners, plus a
320 dp detail panel (`MuiCalendar.kt:857–900,948–949`). These are Mui units,
not raw TV dp.

**What is easy to get wrong:** the older calendar implementation is not the
side-menu destination. The list's dimensions are scaled Mui units, not 2 px
per dp on the reference box.

**Check your page**

- Open Calendar and check Upcoming and Agenda.
- Check the tab and filter order.
- Select a filter twice to return to all.
- Press OK on a guide airing and check its action.
- Hold OK on an entry and check options.
- Switch to Week and Month.
- Check loading and connection-error states.
## On Demand

**From source only.** The side menu routes to `OnDemandHomeScreen`
(`NuvioNavHost.kt:2016`). The cached initial Tidy fallback is off
(`OnDemandHomeScreen.kt:200`); once loaded, the actual stored state wins. The
ordinary layout is therefore the initial fallback, not the modern tidy grid.

| Part | Source description |
|---|---|
| Posters | User-set width and radius; height is width × 1.5 (`OnDemandHomeScreen.kt:325–327`). |
| Toolbar | Top 24 dp, end 32 dp, controls 10 dp apart. Tidy switch; Movies and Series tabs only if both kinds exist and Tidy is off (`OnDemandHomeScreen.kt:676–701`). |
| Loading | Separate loading branch when there are no rows or collections (`OnDemandHomeScreen.kt:517`). |
| Empty | Title 20 sp semibold, 6 dp gap, hint 14 sp (`OnDemandHomeScreen.kt:525–530`). |
| Back | Returns through row navigation or opens sidebar; Back inside folder exits folder (`OnDemandHomeScreen.kt:433–435`). |
| Adult content | PIN prompt and wrong-PIN state (`OnDemandHomeScreen.kt:439–443`). |

| Other layout | When |
|---|---|
| Modern tidy | Modern look and Tidy enabled, outside a folder or See All; uses `MuiScale(1280f)` and 18 dp vertical spacing (`OnDemandHomeScreen.kt:203`, `469–472`). |
| Folder / See All | Separate navigation states (`OnDemandHomeScreen.kt:204`, `433–435`). |

Exact row measurements, focus and playback behaviour remain to be established.

The `Screen.OnDemand` route opens this page and passes the selected Home
layout and poster settings (`NuvioNavHost.kt:1998–2016`). The stored Home layout
default is Modern (`LayoutPreferenceDataStore.kt:170–175`). Movies is the
initial in-process kind; a later selection is remembered while the app runs
(`OnDemandHomeScreen.kt:185–193,947–950`). When only one kind is available it
is selected automatically. The normal header order is optional playlist picker,
Tidy View switch, conditional Movies and Series, Downloads, Search, settings
(`OnDemandHomeScreen.kt:691–707`).

The English empty text is “Nothing to show yet” / “Turn on On Demand for a
playlist in Settings → Live TV, or show some groups with the settings button.”
The kind labels are “Movies”, “Series”, “Downloads”, and the row action is
“See all” (`strings_iptv_on_demand.xml:10–15`). The Menu key opens Manage VOD
Groups, or on a focused title offers “Fix Match” and “Manage VOD Groups”
(`OnDemandHomeScreen.kt:455–465,724–734`, `strings_iptv_on_demand.xml:22–23`).
Hold OK on an eligible Tidy genre or director folder offers Hide and Manage VOD
Groups (`OnDemandHomeScreen.kt:373–376,736–744`).

**What is easy to get wrong:** On Demand is not always Mui-scaled. The 1280
scale applies to the modern tidy branch, not to the initial Tidy-off fallback.

**Check your page**

- Open On Demand with Tidy off and check the toolbar.
- Check Movies and Series when both exist.
- Open Downloads and Search.
- Press Menu on a title and check its actions.
- Open See all, then press Back.
- Check the empty message with no available groups.
- Turn Tidy on and check its different layout.
