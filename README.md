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

1. Соберите проект командой `mvn clean package`.
2. Поместите `PrimeAPI-1.0.0.jar` в папку `plugins`.
3. Перезапустите сервер.
4. Плагины, которым нужна интеграция, должны объявлять PrimeAPI как `softdepend` и проверять его наличие перед загрузкой классов API.

Самостоятельным плагинам PRIME не требуется устанавливать PrimeAPI.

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

Не включайте копию PrimeAPI внутрь JAR потребителя: общие API-типы должны иметь единый classloader и идентичность классов.

## API 1.0

В первой версии опубликованы:

- `corp.prime.api.PrimeAPI` — версия публичного API.
- `corp.prime.api.afk.AfkService` — контракт доступа к AFK-сервису.

Сервисы регистрируются и ищутся через стандартный Bukkit ServicesManager. PrimeAPI не регистрирует игровые сервисы автоматически.

## Документация

- [PRIME Development Standard](PRIME_DEVELOPMENT_STANDARD.md)
- [Архитектура и правила интеграции](docs/ARCHITECTURE.md)

## Поддержка PrimeDev

- VK: https://vk.ru/pro100_3abei
- Telegram: https://t.me/pro100_3abei
- Discord: https://discord.gg/hy5MCU4pa
- Discord username: `assamy_`

Разработано **PrimeDev**.
