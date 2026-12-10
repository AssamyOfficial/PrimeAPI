# PrimeAPI

**PrimeAPI 1.0.0** — общие публичные контракты интеграции для экосистемы Minecraft-плагинов PRIME.

PrimeAPI предназначен для безопасного взаимодействия PRIME-плагинов и сторонних расширений. Это библиотека API, а не самостоятельный игровой плагин: она не добавляет команды, меню или игровые механики на сервер.

## Основные принципы

- **Необязательная зависимость.** PRIME-плагины должны сохранять самостоятельную работу без PrimeAPI.
- **Публичные контракты вместо внутренних классов.** Интеграции используют интерфейсы и Bukkit ServicesManager, а не обращаются к реализации другого плагина.
- **Обратная совместимость.** Существующие API не удаляются без отдельного плана миграции.
- **Один владелец функции.** Например, P-AFK отвечает за AFK-состояние, а другие плагины только используют его сервис.
- **Без лишнего ядра.** В PrimeAPI попадают только действительно общие контракты и небольшие API-типы.

## Требования

- Java 21
- Maven
- Paper API 1.20.6 (provided)

## Подключение в Maven

Добавьте репозиторий PaperMC и зависимость:

```xml
<repositories>
    <repository>
        <id>papermc</id>
        <url>https://repo.papermc.io/repository/maven-public/</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>corp.prime</groupId>
        <artifactId>PrimeAPI</artifactId>
        <version>1.0.0</version>
        <scope>provided</scope>
    </dependency>
</dependencies>
```

PrimeAPI не нужно включать внутрь JAR каждого плагина. Плагин, использующий API, должен корректно проверять доступность нужного сервиса и иметь самостоятельный fallback, если интеграция необязательна.

## API 1.0

В первой версии опубликованы:

- `corp.prime.api.PrimeAPI` — версия публичного API.
- `corp.prime.api.afk.AfkService` — контракт доступа к AFK-сервису.

Сервисы регистрируются и ищутся через стандартный Bukkit ServicesManager. Сам PrimeAPI не запускает отдельный плагин и не регистрирует игровые сервисы автоматически.

## Документация

- [PRIME Development Standard](PRIME_DEVELOPMENT_STANDARD.md)
- [Архитектура и правила интеграции](docs/ARCHITECTURE.md)

## Поддержка PrimeDev

- VK: https://vk.ru/pro100_3abei
- Telegram: https://t.me/pro100_3abei
- Discord: https://discord.gg/hy5MCU4pa
- Discord username: `assamy_`

Разработано **PrimeDev**.
