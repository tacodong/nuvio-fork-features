# VPN profiles

Open Settings → Live TV & extras → Internet & help → VPN profiles to import a configuration, choose its automatic protection policy and manage saved profiles. Back leaves a chooser without applying a highlighted but unselected row, then returns to the headings.

Screenshot: `tv-settings-vpn.jpg`. Subtitle: “Import OpenVPN and WireGuard configurations”. Up and Down move through rows; OK opens the focused action. The connection status row is focusable for scrolling but OK does not change protection. Import results appear below the import buttons; the result scrolls into view after 150 ms. The saved profiles list shows the profile name, kind, selected check, and login saved/needed status for readable profiles.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-VPN-01 | WireGuard | Import a .conf file with a key unique to this device. Using the same WireGuard key on two devices at once can interrupt playback. | Import .conf | `vpn_profiles_v1`, VPN profile store | Import configuration | Adds the selected configuration to Saved profiles. | Live TV setup sync / Drive backup |
| SET-VPN-02 | OpenVPN | Import an .ovpn file or certificate ZIP bundle | Import .ovpn or ZIP | `vpn_profiles_v1`, VPN profile store | Import configuration | Adds a saved OpenVPN configuration. | Live TV setup sync / Drive backup |
| SET-VPN-03 | Automatic protection | Current mode description | **Off**, HTTP streams only, HTTP + HTTPS streams, Full app | VPN profile store, mode per scope | Disabled while saving | Selects which requests use the chosen VPN. | Live TV setup sync / Drive backup |
| SET-VPN-04 | Apply VPN settings to | Share the VPN selection and protection mode with every Nuvio profile using the default. / Start with the shared settings and choose a separate VPN or protection mode for this Nuvio profile. | **All profiles**, Only this profile | VPN profile store, profile sharing | Disabled while saving | Separates this profile's choice or uses the shared choice. | Live TV setup sync / Drive backup |
| SET-VPN-05 | Allow LAN access | Connect directly to local IP addresses on this device’s Wi-Fi or Ethernet network, such as 192.168.1.20. Internet streams follow your VPN setting. | **Off** / On | VPN profile store, LAN flag | VPN settings loaded; ignores changes while busy | Routes direct LAN traffic outside the VPN. | Live TV setup sync / Drive backup |
| SET-VPN-06 | App information around the VPN | In Full app mode, when scores, schedules, artwork, ratings or trailers don't load through the VPN, they load over your normal connection. Those sites then see your home address and what is being looked up. Channels, films, playlists, guides and add-ons stay in the VPN. | **Off**, When it fails | `nuvio_around_vpn`, `AroundVpn` | Store loaded to change | Allows ordinary-connection fallback for auxiliary requests only. | this device only |
| SET-VPN-07 | Trailers outside the VPN | In Full app mode, find and play trailers over your normal connection. YouTube then sees your home address. Everything else stays in the VPN. The other VPN modes already do this. | **Off** / On | `nuvio_trailer_vpn_route`, `TrailerVpnRoute` | Store loaded to change | Routes trailer search and playback directly in Full app mode. | this device only |
| SET-VPN-08 | [Saved profile] | Profile type, selection and credential state | **None selected**; open profile menu | `vpn_profiles_v1`, VPN profile store | One row per saved profile | Chooses, clears or manages the saved configuration. | Live TV setup sync / Drive backup |

Code: `ui/screens/settings/VpnSettingsContent.kt` → `VpnSettingsContent`, `modeTitle`, `modeDetail`; `livetv/data/AroundVpn.kt`; `core/vpn/TrailerVpnRoute.kt`; `livetv/sync/SyncParts.kt`.

## Protection and saved-profile dialogs

Automatic protection and Apply VPN settings to are 560 dp pickers. OK selects, Back dismisses. Full app can be selected again to retry a declined Android VPN permission prompt. With no chosen profile, “Choose a VPN profile first. The VPN stays off until one is chosen.”

| ID | Option | Description or action | Shown when |
|---|---|---|---|
| SET-VPN-09 | Off | Keep VPN protection off | Protection picker |
| SET-VPN-10 | HTTP streams only | Protect HTTP playback, playlist updates and guide updates. HTTPS uses the normal connection. | Protection picker |
| SET-VPN-11 | HTTP + HTTPS streams | Protect HTTP and HTTPS playback, playlist updates and guide updates. Other app traffic uses the normal connection. | Protection picker |
| SET-VPN-12 | Full app | Protect internet traffic from this app, including HTTPS | Protection picker |
| SET-VPN-13 | Use this profile | Selects this profile. | Profile readable and not selected |
| SET-VPN-14 | Clear selection | Clears selection. | Profile readable and selected |
| SET-VPN-15 | OpenVPN service credentials | Opens the credential form. | Profile readable and takes service credentials |
| SET-VPN-16 | Remove | Opens removal confirmation. | Always in profile menu |

**Remove saved VPN profile?** shows the profile name and actions **Cancel**, then **Remove**. Back behaves like Cancel. **OpenVPN service credentials** has empty username and masked password fields; the keyboard's Next goes to password and Done saves. **Cancel** leaves the profile unchanged, and the save button submits the new credentials. Source: `VpnSettingsContent.kt` → `ProfileMenu`, `Remove`, `Credentials`.

## Connection help

Under Settings → Live TV & extras → Internet & help → Connection help, the DNS setting changes provider lookups. Help below it contains reports instead of network switches.

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-VPN-17 | DNS | How the app finds your provider's servers. Try Cloudflare or Google if channels say the server can't be found | **System**, Cloudflare (1.1.1.1), Google (8.8.8.8) | `choice`, Live TV DNS preferences | Connection | Changes DNS lookup, except while the VPN handles it. | this device only |
| SET-VPN-18 | Crash Report | The last time the app crashed, froze or stopped | Open report | No setting | Help | Opens the saved diagnostics report. | this device only |
| SET-VPN-19 | Start-up Report | What Live TV did while loading this time | Open report | No setting | Help | Opens the current session's loading report. | this device only |
| SET-VPN-20 | Test Poster Lookup | What your addons return for a title | Open tool | No setting | Developer tools enabled | Opens a poster lookup diagnostic. | this device only |
| SET-VPN-21 | Remote Button Tester | Shows every button the remote sends | Open tool | No setting | Developer tools enabled | Displays received remote events. | this device only |

**DNS** says “Not used while the VPN is on: the VPN handles it. Home server names (like nas.local) always work.” **System** says “Your network's normal lookup. If it can't find a provider's server, the app tries Cloudflare and Google by itself.” Both manual choices say “Gets around internet companies that block IPTV servers. Goes around home ad blockers and family filters.” OK saves and closes; Back dismisses. Code: `LiveTvSettingsContent.kt` → `connection`, `help`, `Dns`, `dnsLabel`, `dnsDescription`; `ForkDns`.

## Still to check

- SET-VPN-01, SET-VPN-02, SET-VPN-08 — Verify chooser errors and the order of selected and unselected profile actions.
- SET-VPN-03–07 — Trace no-value defaults and transfer eligibility through the profile and device-local stores.
- SET-VPN-17–21 — Verify exact DNS picker and report action strings and remote focus order.
