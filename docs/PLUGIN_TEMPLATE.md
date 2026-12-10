# PRIME Plugin Template

**Purpose:** starter structure and release checklist for every new PRIME Minecraft plugin.
**Maintained by:** PrimeDev
**Baseline:** Java 21, Maven, Paper API 1.20.6+

This template complements `PRIME_DEVELOPMENT_STANDARD.md`. If a product needs an exception, document it in that repository and explain why.

## 1. Repository structure

Use this as the default layout; add folders only when the plugin needs them.

```text
PluginName/
├── .github/
│   └── workflows/
│       └── build.yml
├── docs/
│   └── (optional detailed documentation)
├── src/
│   └── main/
│       ├── java/
│       │   └── corp/prime/<plugin>/
│       │       └── PluginMain.java
│       └── resources/
│           ├── plugin.yml
│           └── config.yml (when configuration is needed)
├── CHANGELOG.md
├── LICENSE
├── README.md
└── pom.xml
```

Use a stable lowercase Java package below `corp.prime`. Keep the plugin's own implementation inside its package; public cross-plugin contracts belong in PrimeAPI only when there is a real consumer and a stable use case.

## 2. Maven baseline

Replace `PluginName`, `plugin-name`, and the initial version. Keep server APIs in `provided` scope. Add optional integrations only when the code actually uses them.

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>corp.prime</groupId>
    <artifactId>PluginName</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <name>PluginName</name>
    <description>Short description of the plugin by PrimeDev.</description>

    <properties>
        <java.version>21</java.version>
        <paper.version>1.20.6-R0.1-SNAPSHOT</paper.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <repositories>
        <repository>
            <id>papermc</id>
            <url>https://repo.papermc.io/repository/maven-public/</url>
        </repository>
    </repositories>

    <dependencies>
        <dependency>
            <groupId>io.papermc.paper</groupId>
            <artifactId>paper-api</artifactId>
            <version>${paper.version}</version>
            <scope>provided</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>3.13.0</version>
                <configuration>
                    <release>${java.version}</release>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

### Optional PrimeAPI integration

Only add this when the plugin consumes a published PrimeAPI contract. Do not make PrimeAPI a hard runtime dependency merely because it is part of the PRIME family.

Add the JitPack repository:

```xml
<repository>
    <id>jitpack</id>
    <url>https://jitpack.io</url>
</repository>
```

Add the dependency using the exact published Git tag:

```xml
<dependency>
    <groupId>com.github.AssamyOfficial</groupId>
    <artifactId>PrimeAPI</artifactId>
    <version>PrimeAPI</version>
    <scope>provided</scope>
    <optional>true</optional>
</dependency>
```

The version above corresponds to the currently published tag named `PrimeAPI`. If the repository adopts semantic version tags later, update this value to the exact tag selected for that release. Never guess a JitPack version.

## 3. plugin.yml baseline

```yaml
name: PluginName
version: 1.0.0
main: corp.prime.plugin.PluginMain
api-version: '1.20.6'
author: PrimeDev
description: Short plugin description

# Add only when the implementation has been verified on Folia.
# folia-supported: true

# Keep optional dependencies optional.
# softdepend:
#   - PrimeAPI
```

Declare commands, aliases, permissions, defaults, and descriptions in this file. Keep the descriptor version synchronized with `pom.xml`. Add `PrimeAPI` to `softdepend` only when the plugin has an actual integration path, and load API-linked classes only after checking that the dependency is present.

## 4. CHANGELOG.md baseline

Keep an unreleased section during development. Record user-visible changes as they are implemented, not only immediately before publication.

```markdown
# Changelog

## Unreleased

### Added
- 

### Changed
- 

### Fixed
- 

### Improved
- 

### Compatibility
- 

## [1.0.0] — First release

### Added
- Initial public functionality.

### Compatibility
- Java 21, Paper API 1.20.6.
```

Rules:
- `Unreleased` is the working list and is not a published version.
- Do not create a release heading or bump a version for every commit.
- Before publication, move the completed items into a dated/versioned release section and clear `Unreleased`.
- Keep entries concise and understandable to server owners.
- Record configuration migrations, permission changes, command changes, API changes, and compatibility changes explicitly.
- Never rewrite old release history to claim a feature existed earlier.

## 5. README.md required sections

Every plugin README should include:
1. Product name, current published version, and short purpose.
2. Features and important limitations.
3. Minecraft/server and Java requirements.
4. Installation steps.
5. Commands and aliases.
6. Permissions and defaults.
7. Configuration reference, including defaults and examples.
8. Integrations and standalone/fallback behavior.
9. Build instructions and exact JAR name.
10. Tested compatibility matrix (do not claim untested platforms).
11. PrimeDev support contacts:
   - VK: https://vk.ru/pro100_3abei
   - Telegram: https://t.me/pro100_3abei
   - Discord server: https://discord.gg/hy5MCU4pa
   - Discord username: `assamy_`

## 6. GitHub Actions baseline

Use the same build gate for all Maven-based PRIME plugins. Save this as `.github/workflows/build.yml` and replace the artifact name/pattern for the project.

```yaml
name: Build PluginName

on:
  push:
    branches: [main]
  pull_request:
    branches: [main]
  workflow_dispatch:

permissions:
  contents: read

jobs:
  build:
    name: Build with Maven
    runs-on: ubuntu-latest
    steps:
      - name: Checkout
        uses: actions/checkout@v4

      - name: Set up Java 21
        uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '21'
          cache: maven

      - name: Build and verify
        run: mvn -B -ntp clean verify

      - name: Upload plugin artifact
        uses: actions/upload-artifact@v4
        with:
          name: PluginName
          path: target/PluginName-*.jar
          if-no-files-found: error
```

A green build proves that the configured automated build passed. It does not replace testing on a live Minecraft server.

## 7. Release workflow

1. Finish the feature set; do not publish every development commit.
2. Review the accumulated `Unreleased` entries and update documentation.
3. Run `mvn -B -ntp clean verify` from a clean checkout.
4. Check that `pom.xml`, `plugin.yml`, README, and the JAR filename use the same release version.
5. Test on the declared Paper baseline; test other platforms only if they will be advertised as supported.
6. Test commands, permissions, tab completion, colors, configuration, reload/lifecycle, and missing optional dependencies.
7. Verify integrations with the exact dependency versions being documented.
8. Create the release tag and GitHub Release only after checks pass.
9. Attach the final JAR and publish concise release notes from the changelog.
10. Keep the next development changes under `Unreleased`.

## 8. PRIME-specific non-negotiables

- Follow `PRIME_DEVELOPMENT_STANDARD.md` for colors, command output, diagnostics, architecture, compatibility, and support contacts.
- Successful feature activation: green + optional white. Successful feature deactivation: red + optional white. Neutral output: yellow/white. Errors: red only.
- PrimeAPI is optional by default. Preserve standalone behavior and legacy APIs when upgrading integrations.
- Do not shade Paper/Bukkit APIs or PrimeAPI into consumer plugin JARs.
- Do not claim Folia support based only on `folia-supported: true`; verify scheduler and thread-safety behavior.
- Keep one authoritative owner for each shared capability.
- Document every meaningful change in the correct plugin's changelog.
