# Changelog

## 1.1.0 — Navigation service contract

### Added
- Shared navigation service contract for PrimeX, P-NAVIGATION, and PrimeMenu.
- Typed navigation actions, result statuses, and destination entries.
- Provider selection policy: P-NAVIGATION first, PrimeX built-in navigation as fallback.

## 1.0.0 — Initial stable API

### Added
- Базовый публичный API PRIME с SemVer-версией.
- Контракт `corp.prime.api.afk.AfkService` для единого AFK-сервиса.
- Лёгкий Bukkit/Paper bootstrap-плагин для общего classloader API-классов.
- Документация по архитектуре, необязательным интеграциям, совместимости и требованиям к scheduler-контексту.

### Compatibility
- PrimeAPI подключается как необязательная зависимость.
- Игровые механики и сервисы остаются во владении профильных плагинов.
- P-AFK предоставляет новый контракт и сохраняет исторический AFK API.
