# Internet — VPN and Connection help

Open Settings → Live TV & extras → Internet, then choose VPN or Connection help. Click **VPN profiles** to open the profile dialog. Escape returns from the current dialog step; the settings back arrow returns to the category list. Screenshot slots: [`desktop-settings-vpn.jpg`](../images/desktop-settings-vpn.jpg), `desktop-settings-connection-help.jpg`.

![Desktop: settings vpn](../images/desktop-settings-vpn.jpg)

## VPN profiles

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-VPN-01 | VPN profiles | Import and back up WireGuard and OpenVPN profiles | Open dialog | No setting | VPN heading | Lists saved VPN configurations and protection. | this device only |
| SET-VPN-03 | Playback protection | Current protection scope | **Off**, HTTP only, HTTP and HTTPS, Playback, playlists and guides, Playback and app web requests | `scope` in `windows_vpn_playback` | Enabled unless an operation is busy | Controls which Desktop requests can start or use the selected VPN. | this device only |
| SET-VPN-08 | [Saved profile] | WireGuard or OpenVPN; selected profile carries a marker | **None** initially; choose profile to edit | Saved profile and `selected` field in Desktop VPN profile store | One row per saved profile | Opens its edit, verify and selection controls. | Live TV setup sync / Drive backup |
| D-SET-VPN-02 | Close | — | Close | No setting | Disabled during operations | Closes the top-level dialog. | this device only |
| D-SET-VPN-03 | Import profile | — | Choose `.conf` or `.ovpn` | Desktop VPN profile store | Disabled if busy or the profile store could not be read | Imports WireGuard for `.conf` or OpenVPN for `.ovpn` and names it from the file stem. | Live TV setup sync / Drive backup |

The picker filters to “VPN profiles (*.conf, *.ovpn)”. Cancel leaves the list alone. Invalid import shows “Could not import this VPN configuration. Choose a valid .conf or .ovpn file.” A failed list read shows “Windows could not read the saved VPN profiles. Restore a valid setup backup to recover them.” Desktop presents the profile manager on Desktop; an imported protocol can be enabled and verified only when its bundled engine is available. The profile dialog's help reads “OpenVPN 2 is selected automatically for supported UDP fragment profiles. Protection is set on this device.”

### Playback protection

“The selected VPN profile starts automatically for supported streams in the built-in player.” If no usable engine is available for the current selection, the dialog says “Select a VPN profile with an available Windows engine.” Off stays available. A scope change can require reopening the stream; the app retires the previous routing session. Neither broad scope is a system-wide VPN. **Back** closes the scope choices without a further change.

| ID | Name | Description on screen | Action |
|---|---|---|---|
| SET-VPN-09 | Off | Use your regular connection. | Uses normal routing. |
| SET-VPN-10 | HTTP only | Protect HTTP media requests. HTTPS uses your regular connection. | Protects only HTTP playback requests. |
| SET-VPN-11 | HTTP and HTTPS | Protect HTTP and HTTPS media requests. | Protects both media request types. |
| D-SET-VPN-04 | Playback, playlists and guides | Protect both HTTP and HTTPS for playback, playlist and guide updates, Xtream and Stalker. Background updates can start the VPN. Other apps and account traffic are unaffected. | Adds provider data requests to both media types. |
| D-SET-VPN-05 | Playback and app web requests | Adds catalog, artwork, add-ons, account, sync and downloads to playlist and playback protection. External apps, network shares, local automations and embedded browsers are outside this scope. | Adds the supported app web traffic. |

### Saved profile

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| D-SET-VPN-06 | Profile name | — | Existing name; up to 256 characters | `name`, Desktop VPN profile store | Editing any profile | Renames the selected configuration when saved. | Live TV setup sync / Drive backup |
| SET-VPN-04 | Use for every profile | — | Off / **On** when editor opens | `selected` in Desktop VPN profile store | Editing any profile | Applies the selection to all profiles if on; otherwise saves for this profile. | Live TV setup sync / Drive backup |
| SET-VPN-15 | OpenVPN service credentials | Use the manual connection credentials from your VPN provider. | Open form | OpenVPN configuration, Desktop VPN profile store | OpenVPN only | Saves assigned service credentials. | Live TV setup sync / Drive backup |
| D-SET-VPN-07 | Verify VPN profile | Run a brief connection check without routing playback. | Run check | No setting | Profile has a bundled engine | Tests a handshake and connection without selecting the profile. | this device only |
| D-SET-VPN-08 | Back | — | Return | No setting | Profile editor not busy | Returns to VPN profiles. | this device only |
| SET-VPN-16 | Remove | — | Confirm removal | Profile and its selections | Profile editor not busy | Opens the removal confirmation. | Live TV setup sync / Drive backup |
| SET-VPN-13 | Save selection | — | Save | `name` and `selected`, Desktop VPN profile store | Profile editor not busy | Saves the name and scope of selection, then closes the editor. | Live TV setup sync / Drive backup |

The credentials dialog has **Service username** and masked **Service password**, each capped at 1,024 characters; **Back** clears the draft, **Save credentials** applies it. Verification reports “VPN handshake and tunneled connection verified.”, “The profile could not verify a tunneled connection.”, or “VPN verification could not start. Check the profile and service credentials.” Remove asks “Remove this VPN profile from your saved setup? Profiles that use it will have no VPN selected.” **Keep profile** goes back; **Remove** deletes it and clears references. Save failure reads “Could not save the VPN selection.” There is no Android-style Full app, Allow LAN access, App information around the VPN, Trailers outside the VPN, or Clear selection control in this Desktop dialog.

Code: `ExtrasSettings.kt` → `Vpn`; `PlatformVpnProfilesRow.desktop.kt` → `WindowsVpnProfilesDialog`, `scopeLabel`, `chooseWindowsVpnFile`; `WindowsVpnProfiles.kt`; `WindowsPlaybackVpn.kt` → `setMode`, `current`; `PlatformVpnBackup.kt` → `exportVpnBackup`, `restoreVpnBackup`.

## Connection help

| ID | Name | Description on screen | Choices (default in bold) | Saved as | Shown or enabled when | What it changes in the app | Syncs |
|---|---|---|---|---|---|---|---|
| SET-VPN-17 | DNS | How the app finds your provider's servers. Try Cloudflare or Google if channels say the server can't be found. | **System**, Cloudflare (1.1.1.1), Google (8.8.8.8) | `choice` in `livetv_dns` | Connection help | Chooses the app's resolver; changing it clears the DNS answer cache. | this device only |
| SET-VPN-19 | Start-Up Report | What Live TV did since the app started: loading, guide, Sports, On Demand, recordings and playback problems | Open report | No setting | Connection help | Opens current Live TV start-up diagnostics. | this device only |

Crash Report is hidden because the Desktop platform reports it unsupported. Test Poster Lookup and Remote Button Tester do not appear in this heading. Code: `LiveTvSettingsPage.kt` → `ConnectionHelp`, `Dns`, `StartUpReport`; `ForkDns.desktop.kt`; `CrashReportPlatform.desktop.kt`.

## Not on Desktop

| TV ID | Android TV control | Desktop difference |
|---|---|---|
| SET-VPN-01 | WireGuard | No separate WireGuard import row; the single Import profile chooser detects the configuration type. |
| SET-VPN-02 | OpenVPN | No separate OpenVPN import row; use Import profile. |
| SET-VPN-05 | Allow LAN access | No LAN switch in the Desktop profile editor. Network shares are not sent through the widest protection scope. |
| SET-VPN-06 | App information around the VPN | No independent toggle; the chosen protection scope governs app requests. |
| SET-VPN-07 | Trailers outside the VPN | No independent trailer toggle. |
| SET-VPN-12 | Full app | No system-wide tunnel mode; the widest scope is Playback and app web requests. |
| SET-VPN-14 | Clear selection | No separate clear-selection action in the profile editor. |
| SET-VPN-18 | Crash Report | Hidden by the Desktop platform check. |
| SET-VPN-20 | Test Poster Lookup | Not in Desktop Connection help. |
| SET-VPN-21 | Remote Button Tester | Not in Desktop Connection help. |

## Still to check

- SET-VPN-04, SET-VPN-08, D-SET-VPN-03 — Verify import filters and initial editor selection for existing profile overrides.
- SET-VPN-15, SET-VPN-16, D-SET-VPN-07 — Verify all profile dialog error and in-progress states.
- SET-VPN-17, SET-VPN-19 — Verify and number DNS choices and rendered diagnostics actions.
