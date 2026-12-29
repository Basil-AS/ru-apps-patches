# Получение оригинальных APK через клиенты магазинов

Для загрузки используются готовые CLI-клиенты: [RuStore Downloader](https://github.com/Basil-AS/rustore-downloader) и [Google Play Downloader](https://github.com/Basil-AS/google-play-downloader). Собственная реализация протоколов магазинов в `ru-apps-patches` не поддерживается.

## RuStore

```bash
python3 scripts/rustore-download.py ru.ozon.app.android --output /path/to/original-apks
python3 scripts/rustore-download.py --file packages.txt --output /path/to/original-apks
```

CLI сохраняет все записи `downloadUrls`, проверяет ZIP/CRC и поддерживает возобновление. Пример обезличенного API base: `https://example.com/api` (передавайте собственный endpoint клиента, не публикуйте личные домены в репозитории).

Порядок проверки карточки:
1. Запросить `applicationData/overallInfo/{package}` по точному имени пакета.
2. Если карточка недоступна, искать через `applicationData/apps` и сверять полное совпадение `packageName`.
3. Полученный `appId` передавать в v2 download-link с нужными ABI, SDK, density, locale и `withoutSplits=false`.

## Google Play

```bash
git clone https://github.com/Basil-AS/google-play-downloader.git
cd google-play-downloader
PACKAGE=ru.aliexpress.buyer PLAY_COUNTRY=RU node scripts/resolve-live.mjs
```

`resolve-live.mjs` проверяет delivery и ZIP-префикс через HTTP Range, но не сохраняет полный APK. Для полной загрузки используются `GooglePlayClient.resolve` (`delivery.base`, `delivery.splits`, `delivery.additional`) и `PlayTransport.downloadUrl`.

## Проверки перед патчингом

- Храните оригиналы в приватном каталоге вне Git.
- Для каждого файла фиксируйте источник, `package`, `versionName`, `versionCode`, имя split, ABI, размер, SHA-256 и сертификат.
- У всех частей одного split-набора должны совпадать `package`, `versionCode` и сертификат подписи.
- Не публикуйте токены, заголовки авторизации, cookies и подписанные download URL.

Инструкция по сборке и валидации: [docs/ru/build.md](build.md).
