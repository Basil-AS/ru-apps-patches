# Текущий статус проверок (`2.0.0-beta.1`)

> **Проект находится в статусе beta.** Успешная сборка бандла, JVM/Python-тесты и проверка `checkAndroidApi` (API 26) не доказывают работоспособность приложений на физическом Android-устройстве.

Актуальный список всех патчей и версий: [patches-catalog.md](patches-catalog.md).
Исторические дампы и протоколы `1.5.0-beta.3` сохранены в Git-теге `v1.5.0-beta.3` (см. [`research/README.md`](../../research/README.md)).

## Сводка проверок на Android (runtime)

| Приложение | Версия / versionCode | Среда | Статус | Примечание |
|---|---|---|---|---|
| Авито | `238.5` / 3653 | Android | `needs_retest` | В 2.0 исправлены ViewHolder/Touch/SAF/BAL баги и `ReviewCountParser`; отвязана скрытая зависимость аналитики |
| Яндекс Погода | `26.11.32` / 260110032 | API 36 x86_64 | `blocked` (resign) | Оригинал доходит до `ContainerActivity`, переподписанный оригинал без патчей остаётся на `SplashActivity` |
| AliExpress Россия | `8.93.5.3726643` / 855 | API 30/36 x86_64 | `blocked` (env) | На эмуляторе x86_64 падает сам оригинал (ARM64-трансляция); требуется тест на физическом Android ARM64 |
| Ozon | `19.45.0` / 2733 | — | `not_tested` (R1) | Первый целевой профиль в [ROADMAP.md](../../ROADMAP.md) (`Disable Ozon 19.45 ad mappers`) |
| Т-Банк, СберБанк, Альфа-Банк | текущие | — | `user_report` (#46) | Сообщения пользователей о запуске на `beta.3`; на `2.0.0-beta.1` требуется повторная проверка |
| Wildberries | `7.9.1000-rustore` / 61101 | — | `needs_retest` | В #46 были ошибки патчинга; в 2.0 отвязана скрытая зависимость аналитики и улучшен R8-matching |
| Яндекс Карты, Почта, Музыка, Go, Электрички, Пэй | текущие | — | `needs_retest` | Исправлен `ART VerifyError` в `AppMetricaSafety` и сохранены `MyTracker.initTracker` / `reportAppOpen` |
| VK Видео | `2.0` / 57450 | — | `not_tested` | `NativeSignaturePatch` переведён на сканирование секции `.text` в ELF64 и multi-ABI |
| Mir Pay | `1.66.5.350` / 415 | — | `not_tested` | Защищённый загрузчик `libgp.so`; платёжные сценарии не проверялись |
| Остальные (2ГИС, MAX, Whoosh, RuStore, RuTube, МТС, МегаФон, Билайн, Звук, Госуслуги, ВТБ, Ozon Банк) | см. [каталог](patches-catalog.md) | — | `not_tested` | Для каждого профиля нужен отдельный прогон `O → R → G → M → P` |

## Что подтверждено исторически (`1.5.0-beta.3`)

- **Статические проверки корпуса:** 26 комбинаций `package/versionCode` (25 пакетов, 43 исходных APK) прошли проверку подписей, ZIP/CRC, payload (249 199 записей), native-библиотек (1069 `.so`) и `AndroidManifest.xml`.
- **Погода `26.11.32` (API 36 x86_64):**
  - Без установленной Музыки оригинал достигает `ContainerActivity`, переподписанный оригинал без патчей зависает на `SplashActivity` через 60 с.
  - Удаление собственной декларации `com.yandex.permission.READ_CREDENTIALS` устраняет конфликт `INSTALL_FAILED_DUPLICATE_PERMISSION` при совместной установке с Музыкой.
- **AliExpress `855` (Android 16 ARM64 / API 30–36 x86_64):**
  - На физическом устройстве Android 16 ARM64 ранее наблюдался `SIGSEGV / SEGV_MAPERR / NULL` без backtrace.
  - На эмуляторе x86_64 падает даже нетронутый оригинал, поэтому эмулятор не позволяет локализовать регрессию.

## Что изменилось в `2.0.0-beta.1`

- Миграция на `software.morphe.patches:2.3.1` + `io.github.morpheapp:morphe-patcher:2.9.2` + Gradle `9.9.4` + `AnimalSniffer` API 26 (`checkAndroidApi`).
- Удалены 6 глобальных небезопасных универсальных патчей (подробнее: [vpn-appprism.md](vpn-appprism.md)).
- Исправлены критические баги в `AppMetricaSafety`, `DisableAnalyticsDependency`, `DisableAppsFlyerPatch`, `SpoofVpnStatusPatch`, `VpnMask`, `NativeSignaturePatch`, `CustomBrandingIconPatch` и всех Java-расширениях Авито.
- Обновлён CI/CD: SHA-pinning действий, `ruff`, проверка `ApkInspection.java`, генерация CycloneDX 1.5 `sbom.cdx.json` и `SHA256SUMS.txt`.

## Ограничения

- Платёжные сценарии, NFC, авторизация, push-уведомления и работа без GMS/HMS требуют отдельных проверок.
- Серверное определение VPN по IP/ASN патчами внутри APK не обходится.
- В релизах публикуются только `.mpp`, `patches-list.json`, `patches-bundle.json`, `beta-status.md`, `sbom.cdx.json` и `SHA256SUMS.txt` (без APK и приватных логов).
