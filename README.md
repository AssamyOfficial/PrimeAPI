# PrimeAPI

**PrimeAPI** is the lightweight public contract layer for the PRIME Minecraft plugin ecosystem.

It contains shared interfaces and data types only. It does not own gameplay systems and is designed to remain an optional dependency.

## Contracts

- AFK service: `corp.prime.api.afk.AfkService` (implemented by P-AFK).
- Navigation service: `corp.prime.api.navigation.NavigationService` (implemented by the active navigation provider).

For navigation, P-NAVIGATION is the preferred provider. PrimeX contains a complete built-in implementation and acts as fallback when P-NAVIGATION is absent. PrimeMenu is a GUI client and never performs navigation itself.

## Requirements

- Java 21
- Paper API 1.20.6 baseline
- Maven

## Build

```bash
mvn -B -ntp clean verify
```

PrimeAPI must be included as a `provided` dependency and must not be shaded into consumer plugin JARs.
