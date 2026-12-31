# RU Apps Patches

[![CI](https://github.com/Basil-AS/ru-apps-patches/actions/workflows/ci.yml/badge.svg)](https://github.com/Basil-AS/ru-apps-patches/actions/workflows/ci.yml)
[![Release](https://img.shields.io/github/v/release/Basil-AS/ru-apps-patches?include_prereleases&label=release)](https://github.com/Basil-AS/ru-apps-patches/releases)
[![License: GPLv3](https://img.shields.io/badge/license-GPLv3-blue.svg)](LICENSE)
[![Morphe 2.x](https://img.shields.io/badge/Morphe-2.9.2-6f42c1.svg)](https://github.com/MorpheApp/morphe-patcher)

Набор патчей **Morphe 2.x** для российских Android-приложений: отключение рекламы и телеметрии, локальная маскировка признаков VPN, точечные UI-улучшения и чёрный список объявлений/продавцов для Авито.

> **Честный статус:** текущая ветка — **`2.0.0-beta.1`**. Сборка бандла, JVM/Python-тесты и проверка Android API 26 (`checkAndroidApi`) подтверждают корректность кода и деклараций, но **не заменяют проверку запуска на физическом Android-устройстве**. Актуальный статус по каждому приложению находится в [сводке beta](docs/ru/beta-status.md).

## Возможности

- **Без GitHub Packages и токенов:** сборка переведена на `software.morphe.patches:2.3.1` и `io.github.morpheapp:morphe-patcher:2.9.2` (Gradle Plugin Portal / Maven Central, Gradle 9.9.4).
- **Безопасный opt-in:** экспериментальные и универсальные патчи отключены по умолчанию; 6 глобальных небезопасных универсальных патчей (подмена DNS, proxy, MTU, списка VPN-приложений, эмулятора, источника установки и FreeRASP) удалены.
- **Прозрачная совместимость:** полный перечень всех патчей, ID, опций и точных `versionCode` вынесен в [каталог патчей](docs/ru/patches-catalog.md).
- **Контроль целостности:** каждый релиз публикует `patches-<version>.mpp`, `patches-list.json`, `sbom.cdx.json` и `SHA256SUMS.txt` (без APK, ключей и приватных логов).

## Приложения и текущий статус

| Приложение | Пакет | Назначение патчей | Статус runtime |
|---|---|---|---|
| Авито | `com.avito.android` | Реклама, чёрный список, фильтр продавцов, UI, AMOLED, телеметрия | Требуется повторная проверка на 2.x |
| Ozon | `ru.ozon.app.android` | Реклама, цены, уведомления, телеметрия, VPN | `static_pass` (19.45.0 / 2733), runtime — план R1 |
| Ozon Банк | `ru.ozon.fintech.finance` | Промо на главной, разделы Выгоды, предупреждение VPN | `static_pass` (19.45.0), runtime не подтверждён |
| VK Видео | `com.vk.vkvideo` | Реклама, шортсы, обновления, подпись `.text` (ARM64) | `static_pass` (2.0 / 57450), runtime не подтверждён |
| RuStore | `ru.vk.store` | Реклама, аналитика, вкладки, пуши, Google Play, Kaspersky | Целевые патчи в каталоге, runtime не подтверждён |
| RuTube | `ru.rutube.app` | Реклама, иконка, Segment analytics | Целевые патчи в каталоге, runtime не подтверждён |
| Wildberries | `com.wildberries.ru` | Реклама | Требуется проверка на 2.x (отвязана скрытая аналитика) |
| Т-Банк | `com.idamob.tinkoff.android` | Истории/промо, телеметрия, VPN | `static_pass` (8.7.1), отчёт пользователя в #46 |
| СберБанк | `ru.sberbankmobile` | AD_ID, Kaspersky SDK, VPN | `static_pass` (17.15.0), отчёт пользователя в #46 |
| Альфа-Банк / ВТБ / Mir Pay | `ru.alfabank...`, `ru.vtb24...`, `ru.nspk.mirpay` | Аналитика SDK (opt-in) | Mir Pay: защищённый загрузчик, оплата не проверена |
| Яндекс (Погода, Карты, Почта, Музыка, Go, Электрички, Пэй) | `ru.yandex.*`, `com.yandex.bank` | Реклама, конфликт `READ_CREDENTIALS`, аналитика | Погода 26.11.32: блокер переподписи (R2); исправлен VerifyError AppMetrica |
| 2ГИС / MAX / Whoosh / Билайн / МегаФон / МТС / Звук / Госуслуги / AliExpress | см. [каталог](docs/ru/patches-catalog.md) | Точечные ad/privacy/VPN-патчи (opt-in) | AliExpress: сбой native-моста на x86_64; нужен ARM64-контроль (R3) |

Полный список версий и ID патчей: [docs/ru/patches-catalog.md](docs/ru/patches-catalog.md).

## Быстрая установка в Morphe 2.x

1. Откройте **Morphe 2.x** → **Sources (Источники)** → добавьте репозиторий `Basil-AS/ru-apps-patches`.
2. Для тестовых сборок `2.0.0-beta.x` включите **Pre-release patches** и обновите список источников.
3. Скачайте **точный** оригинальный APK (или полный комплект split APK) из проверенного источника — см. [источники оригиналов](docs/ru/apk-sources.md).
4. Выберите минимально необходимый набор патчей (начните с 1–2 целевых), соберите APK и проверьте запуск до включения дополнительных opt-in патчей.

### Работа со Split APK (RuStore / APKM / XAPK)

Некоторые приложения (Ozon, Госуслуги, СберБанк, МТС, VK Видео, Билайн, Whoosh, AliExpress) распространяются как набор раздельных APK (`base.apk` + `config.arm64_v8a.apk` + `config.xxxhdpi.apk` и др.).

- Скачивайте **все** части одной версии с совпадающим `versionCode` и сертификатом.
- Один `base.apk` без `config.arm64_v8a.apk` не установится или завершится с ошибкой нехватки `.so`.
- Передавайте в Morphe полный комплект split APK или предварительно объединённый бандл; не используйте `--force` для обхода несовместимости версий.

## Важные предупреждения

- **Opt-in и экспериментальные патчи:** универсальные и privacy-патчи не включаются автоматически. Перед комбинированием нескольких патчей сначала проверьте запуск оригинала и одиночного патча.
- **Банки и антитампер:** банковские, платёжные и защищённые приложения (Mir Pay, МТС, Яндекс Погода 26.11.32) могут блокировать работу после самой переподписи APK — это не гарантированно решается патчами.
- **VPN и серверные проверки:** патчи из [раздела AppPrism](docs/ru/vpn-appprism.md) скрывают только локальные Android/Kotlin-признаки. Определение VPN по IP/ASN на стороне сервера ими не обходится.
- **Политика публикации:** в репозитории и релизах нет готовых APK, ключей подписи и пользовательских логов — см. [SECURITY.md](SECURITY.md).

## Устранение типовых проблем

| Проблема | Что проверить |
|---|---|
| Не виден `2.0.0-beta.1` в Morphe | Включите **Pre-release patches** для источника `Basil-AS/ru-apps-patches` и обновите каталог |
| Ошибка несовместимости версии при патчинге | Сверьте точные `versionName`, `versionCode` и ABI с [каталогом патчей](docs/ru/patches-catalog.md) |
| `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | Удалите оригинал (подпись отличается); для пары приложений Яндекса включите `Fix Yandex credential permission conflict` |
| `INSTALL_FAILED_DUPLICATE_PERMISSION` (Яндекс) | Примените `Fix Yandex credential permission conflict` ко всем переподписанным приложениям семейства |
| Ошибка загрузки библиотек (`UnsatisfiedLinkError`) | Убедитесь, что в комплекте присутствует `config.arm64_v8a.apk` той же версии |
| Зависание на splash / вылет после патчинга | Проверьте переподписанный оригинал без патчей (см. протокол в [ROADMAP.md](ROADMAP.md)) и приложите обезличенный logcat в [Issues](https://github.com/Basil-AS/ru-apps-patches/issues) |

## Документация

- [Каталог всех патчей и совместимости](docs/ru/patches-catalog.md)
- [Текущий статус проверок (beta-status)](docs/ru/beta-status.md)
- [Источники оригинальных APK и split-наборов](docs/ru/apk-sources.md)
- [Получение APK через клиенты магазинов](docs/ru/apk-download-clients.md)
- [Сборка, AnimalSniffer и публикация релизов](docs/ru/build.md)
- [VPN-патчи и методология AppPrism](docs/ru/vpn-appprism.md)
- [Инструкция по использованию Morphe](docs/ru/usage.md)
- [План стабилизации (ROADMAP)](ROADMAP.md) · [Правила для контрибьюторов и ИИ-агентов](AGENTS.md)
- [Безопасность и проверка контрольных сумм](SECURITY.md) · [История изменений](CHANGELOG.md)
