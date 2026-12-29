# Content & Discovery — Roku

Source `2d45650b` (`codex/page-layouts`). [Android TV reference](../../android-tv/settings/content-discovery.md).

Content & Discovery has Addons, Catalogs, Collections and Media servers. Some collection editing is in phone setup.

## Sources

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-01 | Same | Addons and Catalogs open separate management menus. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-02 | Different | Media servers are under Content & Discovery; add Jellyfin, Emby or Plex. | `components/Connected.brs` (`Conn_Sections`); `components/Connected.brs` (`Conn_Row`) |
| SET-CONT-03 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Home

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-04 | Same | Addons and Catalogs open separate management menus. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-05 | Different | “Create and edit collections” opens phone setup. Existing collections can be individually shown/hidden. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |

## Addons

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-06 | Different | Add with keyboard or phone setup. Manage add-ons with Up, Down and Delete; Reload catalogs requests catalog data again. | `components/Menus.brs` (`menuAddons`); `components/Menus.brs` (`menuAddon`) |
| SET-CONT-07 | Different | Add with keyboard or phone setup. Manage add-ons with Up, Down and Delete; Reload catalogs requests catalog data again. | `components/Menus.brs` (`menuAddons`); `components/Menus.brs` (`menuAddon`) |
| SET-CONT-08 | Different | Add with keyboard or phone setup. Manage add-ons with Up, Down and Delete; Reload catalogs requests catalog data again. | `components/Menus.brs` (`menuAddons`); `components/Menus.brs` (`menuAddon`) |
| SET-CONT-09 | Different | Add with keyboard or phone setup. Manage add-ons with Up, Down and Delete; Reload catalogs requests catalog data again. | `components/Menus.brs` (`menuAddons`); `components/Menus.brs` (`menuAddon`) |
| SET-CONT-10 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-11 | Different | Add with keyboard or phone setup. Manage add-ons with Up, Down and Delete; Reload catalogs requests catalog data again. | `components/Menus.brs` (`menuAddons`); `components/Menus.brs` (`menuAddon`) |
| SET-CONT-12–SET-CONT-207 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Media servers

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-13 | Different | Media servers are under Content & Discovery; add Jellyfin, Emby or Plex. | `components/Connected.brs` (`Conn_Sections`); `components/Connected.brs` (`Conn_Row`) |
| SET-CONT-14 | Different | Media servers are under Content & Discovery; add Jellyfin, Emby or Plex. | `components/Connected.brs` (`Conn_Sections`); `components/Connected.brs` (`Conn_Row`) |
| SET-CONT-15 | Different | Media servers are under Content & Discovery; add Jellyfin, Emby or Plex. | `components/Connected.brs` (`Conn_Sections`); `components/Connected.brs` (`Conn_Row`) |
| SET-CONT-16–SET-CONT-241 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Server details

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-17 | Different | Server management offers server and library choices in a drawer; sign-in and removal are separate actions. | `components/Connected.brs` (`Conn_ServerMenu`); `components/Connected.brs` (`Conn_LibMenu`); `components/Connected.brs` (`Conn_Sheet`) |
| SET-CONT-18–SET-CONT-19 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-20 | Different | Server management offers server and library choices in a drawer; sign-in and removal are separate actions. | `components/Connected.brs` (`Conn_ServerMenu`); `components/Connected.brs` (`Conn_LibMenu`); `components/Connected.brs` (`Conn_Sheet`) |
| SET-CONT-21 | Different | Server management offers server and library choices in a drawer; sign-in and removal are separate actions. | `components/Connected.brs` (`Conn_ServerMenu`); `components/Connected.brs` (`Conn_LibMenu`); `components/Connected.brs` (`Conn_Sheet`) |
| SET-CONT-22 | Different | Server management offers server and library choices in a drawer; sign-in and removal are separate actions. | `components/Connected.brs` (`Conn_ServerMenu`); `components/Connected.brs` (`Conn_LibMenu`); `components/Connected.brs` (`Conn_Sheet`) |
| SET-CONT-23 | Different | Server management offers server and library choices in a drawer; sign-in and removal are separate actions. | `components/Connected.brs` (`Conn_ServerMenu`); `components/Connected.brs` (`Conn_LibMenu`); `components/Connected.brs` (`Conn_Sheet`) |

## Plugins

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-24–SET-CONT-31 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Reorder Home Catalogs

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-32–SET-CONT-35 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-36 | Different | Catalog management shows, hides and moves Home rows. | `components/Settings.brs` (`Settings_Model`); `components/Menus.brs` (`menuCatalogs`) |
| SET-CONT-37 | Different | Catalog management shows, hides and moves Home rows. | `components/Settings.brs` (`Settings_Model`); `components/Menus.brs` (`menuCatalogs`) |
| SET-CONT-38 | Different | Built-in Home rows for favorite and recent live channels, not user-added row types. | `components/LiveUi.brs` (`Live_HomeRows`) |
| SET-CONT-39 | Different | Built-in Home rows for favorite and recent live channels, not user-added row types. | `components/LiveUi.brs` (`Live_HomeRows`) |
| SET-CONT-40–SET-CONT-97 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

## Collections

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-46 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-47 | Different | “Import collection” in Content takes an address for an add-on list; editing actual collections is separate. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-48 | Different | “Create and edit collections” opens phone setup. Existing collections can be individually shown/hidden. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-49 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-50 | Different | “Create and edit collections” opens phone setup. Existing collections can be individually shown/hidden. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-51–SET-CONT-100 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-101 | Different | “Import collection” in Content takes an address for an add-on list; editing actual collections is separate. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-102–SET-CONT-105 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-106 | Different | “Import collection” in Content takes an address for an add-on list; editing actual collections is separate. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-107 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |

### Collection editor

| ID | Status | How Roku does it | Code |
|---|---|---|---|
| SET-CONT-52 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-53 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-54 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-55 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-56 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-57 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-58 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-59 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-60 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-61 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-62 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-208–SET-CONT-211 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
| SET-CONT-63 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-64 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-65 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-66 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-67 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-68 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-69 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-70 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-71 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-72 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-73 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-74 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-75 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-76 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-77 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-78 | Not verified | Collection editing goes to phone setup; this editor control was not traced there. | `components/Settings.brs` (`Settings_Model`); `components/Settings.brs` (`onSettingsEvent`) |
| SET-CONT-108–SET-CONT-124 | Missing | No corresponding Roku control in this settings section. | `components/Settings.brs` (`Settings_Model`) |
