# PrimeAPI

**PrimeAPI 1.0.0** — общие публичные контракты интеграции для экосистемы Minecraft-плагинов PRIME.

PrimeAPI поставляется как лёгкий серверный библиотечный плагин. Он не добавляет игровые команды, меню или механики. Его задача — предоставить общие API-классы через штатный механизм загрузки Bukkit/Paper, чтобы другие плагины могли безопасно использовать единые типы.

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

## Установка

1. Скачайте `PrimeAPI-1.0.0.jar` из опубликованного GitHub Release.
2. Поместите JAR в папку `plugins`.
3. Перезапустите сервер.

Самостоятельным плагинам PRIME не требуется устанавливать PrimeAPI. Плагины, использующие API, должны объявлять PrimeAPI как `softdepend`, проверять его наличие до загрузки API-интеграции и сохранять fallback, если интеграция необязательна.

## Подключение в Maven через JitPack

Текущий опубликованный Git-тег репозитория называется `PrimeAPI`. Поэтому потребители используют именно эту версию координаты JitPack:

```xml
<repositories>
    <repository>
        <id>jitpack</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.AssamyOfficial</groupId>
        <artifactId>PrimeAPI</artifactId>
        <version>PrimeAPI</version>
        <scope>provided</scope>
        <optional>true</optional>
    </dependency>
</dependencies>
```

Не включайте копию PrimeAPI внутрь JAR потребителя: общие API-типы должны иметь единый classloader и идентичность классов. При создании нового Git-тега обновляйте Maven-версию потребителей на точное имя этого тега.

## API 1.0

В первой версии опубликованы:

- `corp.prime.api.PrimeAPI` — версия публичного API.
- `corp.prime.api.afk.AfkService` — контракт доступа к AFK-сервису.

Сервисы регистрируются и ищутся через стандартный Bukkit ServicesManager. PrimeAPI не регистрирует игровые сервисы автоматически.

## Документация

- [PRIME Development Standard](PRIME_DEVELOPMENT_STANDARD.md)
- [Шаблон нового PRIME-плагина](docs/PLUGIN_TEMPLATE.md)
- [Архитектура и правила интеграции](docs/ARCHITECTURE.md)

## Поддержка PrimeDev

- VK: https://vk.ru/pro100_3abei
- Telegram: https://t.me/pro100_3abei
- Discord: https://discord.gg/hy5MCU4pa
- Discord username: `assamy_`

Разработано **PrimeDev**.
