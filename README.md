# RU Apps Patches — beta

Экспериментальные патчи [Morphe](https://morphe.software) для Android-приложений.
**Стабильная работа приложений пока не подтверждена.** Успешные сборка `.mpp`, применение патча,
подпись APK и запуск — разные этапы проверки. Поддержка указывается для конкретного APK и набора патчей.

## Текущий статус

[Статус beta и результаты проверок](docs/ru/beta-status.md) — единственная текущая сводка.
Отчёты за октябрь сохранены как архив; они не подтверждают работоспособность новых сборок.
Релиз `v1.4.0` также исторический: его наличие в GitHub Latest не является рекомендацией стабильной версии.

Публично распространяются только `.mpp`, исходный код, metadata и хеши.
Исходные и пропатченные APK в репозиторий, Issues, Actions artifacts и Releases не загружаются.

## Получить тестовую сборку

1. Добавьте [источник RU Apps Patches](https://morphe.software/add-source?github=Basil-AS/ru-apps-patches).
2. В настройках этого источника включите **Pre-release patches** и обновите источник.
3. Проверьте, что загружена версия `1.5.0-beta.*`, а выбранный APK совпадает с декларацией нужного патча.
   Сверьте версию и набор патчей с [таблицей проверок](docs/ru/beta-status.md).
4. Выбирайте небольшой набор патчей в Expert mode. Экспериментальные патчи по умолчанию выключены.

Beta публикуется отдельным GitHub prerelease после тестов. Релиз использует проверенный CI artifact
без пересборки; стабильный релиз автоматически не создаётся.
Morphe получает prerelease metadata из ветки `dev`. Также доступен прямой beta feed:
[`beta/patches-bundle.json`](https://raw.githubusercontent.com/Basil-AS/ru-apps-patches/beta/patches-bundle.json).
Он обновляется после успешной публикации. Подробности установки и split APK: [инструкция](docs/ru/usage.md).
Оригинальные версии для тестового профиля: [ссылки на скачивание и SHA-256](docs/ru/apk-sources.md).

## Bugs и Ideas

- [Сообщить об ошибке](https://github.com/Basil-AS/ru-apps-patches/issues/new?template=bug_report.yml): APK package/versionCode, источник и SHA-256, ABI, Android, версия Morphe и список патчей, лог ошибки.
- [Предложить идею](https://github.com/Basil-AS/ru-apps-patches/issues/new?template=feature_request.yml): приложение и конкретный сценарий.

Пожалуйста, не прикладывайте APK, ключи подписи, токены, персональные данные или полные логи аккаунта.

## Каталог патчей

Каталог генерируется из собранного `.mpp`. Ограничения версий приводятся для каждого патча отдельно;
они описывают выбор патча и не заменяют проверку на устройстве.

<!-- PATCHES_START -->
Каталог beta будет обновлён из проверенного CI artifact перед публикацией.
<!-- PATCHES_END -->

## Разработка

- [Сборка и проверки](docs/ru/build.md)
- [Область поддержки](docs/ru/apps.md)
- [Участие в проекте](CONTRIBUTING.md)

Лицензия: [GNU GPL v3.0](LICENSE). Основа: [morphe-patches-template](https://github.com/MorpheApp/morphe-patches-template).
Проект независим от Morphe и разработчиков патчируемых приложений.
