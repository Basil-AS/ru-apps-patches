# История изменений / Changelog

## [2.0.0-beta.1] (2026-12-29)

### ⚡ Платформа и инфраструктура
- Миграция на **Morphe 2.x**: `software.morphe.patches:2.3.1`, `io.github.morpheapp:morphe-patcher:2.9.2`, Gradle `9.9.4`.
- Убрана зависимость от GitHub Packages и токенов `read:packages` — сборка работает через Gradle Plugin Portal / Maven Central.
- Подключён **AnimalSniffer** (`gummy-bears-api-26`, задача `checkAndroidApi`) для контроля совместимости с Android API 26 после D8 desugaring.
- Удалены устаревшие файлы (`package.json`, `.releaserc`, `scripts/local_build.*`, архивы и тяжёлые `.json.gz`-дампы вынесены за пределы рабочей ветки в тег `v1.5.0-beta.3`).
- Настроен промышленный CI/CD: SHA-pinning всех GitHub Actions, `ruff`, синтаксическая проверка `ApkInspection.java`, генерация CycloneDX 1.5 `sbom.cdx.json` и `SHA256SUMS.txt`.
- Добавлены `SECURITY.md`, `.github/PULL_REQUEST_TEMPLATE.md` и отдельный автогенерируемый каталог [`docs/ru/patches-catalog.md`](docs/ru/patches-catalog.md).

### 🐛 Исправления байткода и расширений
- **AppMetrica / аналитика (`#46`, `#65`):** исправлена запись `iput-object` в `p0` при переиспользовании регистра R8 (`ART VerifyError`), сохранены `MyTracker.initTracker` и `reportAppOpen`, убран обход подклассов за пределами `io.appmetrica.analytics.*`, условное редактирование `AndroidManifest.xml`, отвязана скрытая зависимость `disableAnalyticsDependency` от 4 неаналитических патчей.
- **AppsFlyer / Firebase / Sentry:** callback `onError` для AppsFlyer v6 `start()`, сохранены `TransportBackendDiscovery` / `SessionLifecycleService` / MoEngage FCM, исправлен `io.sentry.auto-init`.
- **VPN:** в `VpnMask.hasTransport` исправлен ложный offline при VPN-only сети, исключены WebRTC/Chromium/WorkManager/ExoPlayer/Media3 из перехватов, добавлена поддержка `Lkotlin/text/StringsKt;` и `if-eqz`/`if-nez` проверок в `VpnInstructionFlow`.
- **Приложения:** переведены 12 `Fingerprints.kt` на `containsAllStrings`, исправлен glob `res/mipmap-*` и WebP `VP8 `/`VP8X` в RuTube, добавлено сканирование только `.text` в ELF64 для VK Видео, исправлены регистры `t0`/`t1` и null-проверки в Ozon/Ozon Банк/Avito/RuStore/MAX/Rutube/T-Bank/Wildberries, добавлена проверка `xmlns:app` в T-Bank.
- **Java-расширения Авито:** убраны Hidden API reflection (`mListenerInfo`/`mOnTouchListener`) и хардкоды R8 (`f36730e`, `C29931c`), исправлен перезапуск без `AlarmManager` BAL-блокировки, исправлена утечка ViewHolder и `OnGlobalLayoutListener`, добавлен Edge-to-Edge `WindowInsets`, асинхронный SAF I/O с лимитом 10 МБ, чистый `ReviewCountParser` с поддержкой `«1,5 тыс. отзывов»` и JVM-тестами.
- **Безопасность:** удалены 6 глобальных небезопасных универсальных патчей (`SpoofDefaultProxyAndDns`, `SpoofInstalledVpnApps`, `SpoofNetworkInterfaceMtu`, `SpoofEmulatorStatus`, `SpoofInstallSource`, `DisableFreeRasp`).

### 📄 Документация и конфиденциальность
- Полностью переписан `README.md` под пользователей (бейджи, таблица статуса, быстрая установка Morphe 2.x и Split APK, частые ошибки).
- Объединены `apk-sources.md` и `apk-sources-beta3.md` с точными именами split-частей.
- Удалены приватные ссылки и упоминания личных устройств.

## [1.5.0-beta.3] (2026-12-02)
- Статическая матрица для 26 профилей (25 приложений), точные VPN-интерфейсы для 2ГИС/Ozon/Сбер, фикс `created_at` для Morphe `LocalDateTime.parse`.

## [1.4.0](https://github.com/Basil-AS/ru-apps-patches/compare/v1.3.1...v1.4.0) (2026-10-14)
- add Yandex Weather support ([588367d](https://github.com/Basil-AS/ru-apps-patches/commit/588367d584e0dabeb8a7329aa204a9552c1fe522))

## [1.3.1](https://github.com/Basil-AS/ru-apps-patches/compare/v1.3.0...v1.3.1) (2026-10-13)
- **analytics:** preserve AppMetrica activation with sending disabled ([ab7d269](https://github.com/Basil-AS/ru-apps-patches/commit/ab7d269e7483dd728cc5db06584de9b0e660ba60))

## [1.3.0](https://github.com/Basil-AS/ru-apps-patches/compare/v1.2.0...v1.3.0) (2026-10-12)
- populate patches-bundle.json for v1.2.0 ([5ed8053](https://github.com/Basil-AS/ru-apps-patches/commit/5ed80530bafb893878db9bfe01ad30aaab462293))
- **ru-apps:** publish verified app matrix and release CI ([11942d6](https://github.com/Basil-AS/ru-apps-patches/commit/11942d687189da8129e75b9129e5c1fe522))
