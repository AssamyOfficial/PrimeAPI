# PRIME Development Standard
**Document:** PRIME_DEVELOPMENT_STANDARD.md  
**Maintainer:** PrimeDev  
**Status:** Baseline standard for all PRIME Minecraft plugins  
**Initial baseline:** 1.0

This document defines the shared engineering, visual, diagnostic, compatibility, release, and support rules for the PRIME plugin ecosystem. Every new PRIME Minecraft plugin must follow it. Existing plugins should adopt it during planned feature releases and maintenance updates without breaking established behavior.

## 1. Product identity

- Product family: **PRIME**.
- Developer / publisher identity: **PrimeDev**.
- Every plugin may have its own product name and accent details, but must remain recognizably part of the PRIME family.
- Use consistent terminology, command response structure, help layout, version information, configuration conventions, and documentation quality.
- Do not add visual effects or decorative output that makes routine administration harder to read.

## 2. Unified in-game color semantics

Color communicates the outcome and meaning of a message. It is functional feedback, not decoration.

| Meaning | Required color | Typical use |
|---|---|---|
| Feature/state successfully enabled | Green, optionally combined with white | Enable flight, god mode, vanish, chat, a feature toggle |
| Feature/state successfully disabled | Red, optionally combined with white | Disable flight, god mode, vanish, chat, a feature toggle |
| Normal command response / neutral information | Yellow or white | Current mode, session time, help, lists, values, status |
| Error / failed operation | Red only | Invalid arguments, missing permission, failed operation, unavailable required service, invalid configuration |

### 2.1 Rules

1. A successful activation uses green + white. The action/result label should be green; explanatory details may be white.
2. A successful deactivation uses red + white. The action/result label should be red; explanatory details may be white.
3. Neutral command output uses yellow and/or white. Use yellow for a heading, important value, or prompt; white for supporting text.
4. Errors must be entirely red. Do not mix green, yellow, or white into an error message.
5. Choose the color from the **actual result**, not merely from the command name or requested action. If an enable operation fails, show a red error, never a green success.
6. Commands that set a value rather than toggle a state should use the result's meaning. For example, successfully setting Creative mode is a successful state change and uses green + white; returning to Survival is also a successful change and uses green + white unless the command explicitly disables a feature. The special red + white deactivation rule applies to turning a feature/state off, not to every change from one value to another.
7. Never use color alone to communicate meaning; include clear wording and, where appropriate, an icon.
8. Keep output readable in clients that do not render RGB/hex colors. Prefer consistent Adventure/MiniMessage formatting where supported.

### 2.2 Examples

- `/fly` turns flight on: green **"Flight enabled"**, white supporting text.
- `/fly` turns flight off: red **"Flight disabled"**, white supporting text.
- `/gm 1` successfully changes the game mode to Creative: green + white success response.
- `/gm 0` successfully changes the game mode to Survival: green + white success response. It is a successful mode change, not a feature deactivation.
- `/time` displays session duration: neutral yellow/white.
- `/px help` displays help: neutral yellow/white.
- Invalid usage, permission denial, or an exception: red-only error response.

## 3. Shared visual language

- Use one consistent PRIME prefix pattern, with the product name identifiable in the prefix where practical (for example, `[PRIME]` plus `[PrimeX]`).
- Use a restrained palette: green for activation, red for deactivation/errors according to Section 2, yellow for neutral highlights, white for body text. Product-specific accent colors may appear in branding, not override message semantics.
- Keep spacing, separators, titles, icons, and pagination consistent across help menus and administrative output.
- Avoid excessive gradients, symbols, emojis, and long decorative banners in routine chat messages.
- Provide clear Russian text by default where the plugin is intended for the Russian-speaking PRIME audience. English may be provided through localization/configuration where practical.
- Do not use ambiguous abbreviations in player-facing messages.

## 4. Command conventions

- Every plugin must provide a discoverable help command and a version/about command.
- Where practical, provide short aliases and consistent command patterns, without taking over common commands unnecessarily.
- Help output must list all user-facing commands, concise descriptions, permission requirements where useful, and examples for non-obvious syntax.
- Version/about output must include product name, version, developer identity, supported platform/API baseline, and the support contacts in Section 5.
- Reload commands must validate configuration and report exactly what reloaded and what failed. Do not claim success if part of the reload failed.
- Tab completion should expose valid subcommands and arguments only to users permitted to see/use them.
- Avoid command conflicts. Check the server's command map and document known overlaps; use plugin-specific command roots and aliases where possible.
- A command must not silently swallow an exception or report success before the operation has completed.

## 5. Developer and support contacts

Every PRIME Minecraft plugin must display the following contacts in its version/about output and include them in its README or project documentation:

- **VK:** https://vk.ru/pro100_3abei
- **Telegram:** https://t.me/pro100_3abei
- **Discord server:** https://discord.gg/hy5MCU4pa
- **Discord username:** `assamy_`

In-game links should be clickable when the platform supports clickable Adventure components. Console output must show readable plain-text URLs. Do not invent email addresses or other contact channels.

Suggested layout:

```text
PRIME DEVELOPMENT
Developed by PrimeDev

VK:       https://vk.ru/pro100_3abei
Telegram: https://t.me/pro100_3abei
Discord:  https://discord.gg/hy5MCU4pa
Discord:  assamy_
```

## 6. Diagnostics and logging

A server owner must be able to understand why a plugin or one of its features is not working by reading the console log.

### 6.1 Log levels

- **INFO** — normal lifecycle events, successful initialization, enabled integrations, selected fallback behavior.
- **WARNING** — optional dependency missing, invalid-but-recoverable setting, disabled optional feature, degraded mode.
- **SEVERE / ERROR** — required component failed, operation failed unexpectedly, plugin cannot safely continue, data could not be loaded or saved.
- **DEBUG** — detailed troubleshooting information, disabled by default or controlled by a documented debug setting.

Use the logging API provided by the server. Do not invent custom severity levels that are not mapped to the platform logger.

### 6.2 Error report requirements

Where information is available, an error report should include:
1. Plugin name and version.
2. Component or feature name.
3. Operation that failed.
4. Human-readable cause.
5. Exception and stack trace for unexpected exceptions.
6. A practical next step or configuration/dependency hint, if known.

Example format (illustrative only):

```text
[PrimeX] [SEVERE] Failed to initialize component: VanishManager
[PrimeX] [SEVERE] Operation: register vanish service
[PrimeX] [SEVERE] Cause: required service is unavailable
[PrimeX] [SEVERE] Check the dependency and configuration, then restart the server.
```

### 6.3 Reliability rules

- Never catch and ignore exceptions silently.
- Do not print only `Something went wrong`, `null`, or an unexplained error code.
- Preserve the original exception as the cause and log its stack trace for unexpected failures.
- Validate configuration at startup and identify the exact file path/key and invalid value when safe to do so.
- Distinguish required dependencies from optional integrations. Missing optional integrations should normally produce a WARNING and allow standalone operation.
- Do not disable an entire plugin because an optional integration failed.
- If a required core component fails, fail safely: disable the affected feature or plugin with a clear reason rather than leave a broken partial state.
- Avoid logging secrets, bot tokens, credentials, private player data, or full sensitive configuration values.
- Avoid repeating the same warning every tick. Log once or rate-limit repeated reports and summarize recurring failures.
- Player-facing error messages must follow the red-only rule in Section 2; console diagnostics may include structured labels and stack traces.

## 7. Architecture and PrimeAPI

PrimeAPI is the shared integration contract and toolkit for PRIME products, not a mandatory runtime dependency for every plugin.

- Keep core plugin functionality operational without PrimeAPI unless a product explicitly documents a hard dependency and provides a compelling reason.
- Prefer optional integrations, stable interfaces, service registration, and documented events over direct references to another plugin's internal classes.
- Check dependency presence and API version before using an integration.
- Unregister services, listeners, tasks, and resources on plugin disable.
- Avoid duplicate ownership of features. One plugin should be the authoritative provider for a capability (for example, P-AFK owns the central AFK service).
- Use adapters for third-party integrations. Do not make a third-party plugin mandatory when a standalone fallback is feasible.
- Keep API contracts small, documented, and backward-compatible within a declared major version.
- Do not expose implementation details as public API unless there is a clear integration use case.
- Document ownership, lifecycle, thread-safety, nullability, and version expectations for public interfaces.

## 8. Compatibility policy

### Primary platform

- **Paper** is the primary target and reference implementation.
- **Purpur** compatibility should be tested and maintained where possible.
- **Spigot** compatibility should be supported where the required features and APIs permit it.
- **Folia** requires explicit thread-safety review and correct region/global scheduler usage. Do not claim Folia support based only on a descriptor flag.

### Third-party plugins

- Integrations should be optional whenever practical.
- Detect installed plugins and versions safely.
- Use public APIs and documented service interfaces; avoid reflection or internal implementation hooks unless unavoidable and isolated.
- Maintain a compatibility matrix listing tested plugin/server versions and known limitations.
- Never claim universal compatibility. State exactly what has been tested.

## 9. Java, build, and code quality

- Current project baseline for the active PRIME Minecraft plugins: Java 21 and Maven, unless a project explicitly documents an approved exception.
- Declare API dependencies as `provided`; do not shade server APIs.
- Keep dependency versions explicit and reproducible.
- Validate required commands, permissions, configuration files, and integrations during startup.
- Use clear package naming under the PRIME namespace and consistent class responsibilities.
- Avoid duplicated logic across plugins when it belongs in a stable shared utility or API.
- Do not introduce a shared dependency solely to avoid a few lines of code.
- Every release candidate must compile cleanly and be tested on its declared server baseline.

## 10. Configuration standards

- Provide sensible defaults and comments for non-obvious settings.
- Use stable, lowercase, hierarchical YAML keys.
- Validate types, ranges, enum values, and required sections.
- On invalid values, log the exact key and fallback behavior. Do not silently replace important values.
- Preserve user configuration during updates; do not overwrite existing files without an explicit migration strategy.
- Document new, changed, and removed settings in the changelog.

## 11. Testing and release gates

Before publishing a release:

1. Build from a clean checkout.
2. Confirm the plugin loads on the declared primary Paper version.
3. Test the main commands, permissions, tab completion, and help/version output.
4. Test enabled/disabled/error color semantics.
5. Test missing optional dependencies and standalone fallback.
6. Test reload, disable, and re-enable lifecycle where supported.
7. Review console output for actionable diagnostics and absence of repeated noise.
8. Test Purpur/Spigot/Folia only when they are listed as supported for that release.
9. Test integrations with the exact third-party versions listed in the compatibility matrix.
10. Update README, changelog, configuration documentation, and version metadata.

Each published release must provide a real user-facing improvement, bug fix, compatibility update, or meaningful maintenance change. Do not bump versions solely to create activity or imply a ranking guarantee.

## 12. Documentation, CI, and publishing

Each repository should contain, as applicable:

- `README.md` — purpose, features, requirements, installation, commands, permissions, configuration, compatibility, support contacts.
- `CHANGELOG.md` — user-visible changes by version, including an `Unreleased` section during development.
- `LICENSE` — project license.
- `docs/` — detailed guides and integration notes where needed.
- Compatibility matrix — tested Minecraft/server/API/dependency versions.
- `.github/workflows/build.yml` — Java 21 Maven clean verification and a downloadable JAR artifact.

New repositories should follow `docs/PLUGIN_TEMPLATE.md`. CI success is a build gate, not a substitute for runtime server testing.

Release pages and plugin-site descriptions must use consistent naming, screenshots, feature descriptions, version requirements, and PrimeDev contacts. Never advertise an untested feature or platform as supported.

## 13. Adoption by existing products

Apply this standard to PrimeChat, PrimeX, and P-AFK in planned updates. Preserve existing commands and behavior unless a separately documented change is approved. New products, including PrimeMenu and P-NAVIGATION, must follow this standard from their first implementation.

## 14. Change control

This document is the baseline. Changes to shared conventions should be made here first, then applied consistently to affected products. Product-specific exceptions must be documented with a reason and must not contradict the safety and reliability rules above.

---

**PRIME DEVELOPMENT — Built by PrimeDev**  
Support: VK · Telegram · Discord (links listed in Section 5)
