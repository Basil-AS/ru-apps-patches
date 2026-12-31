# Инструкция для ИИ-агентов

## Цель и ближайшая работа

Довести конкретные профили патчей до проверяемой работы на Android: приложение устанавливается, открывает рабочий экран, выполняет основной сценарий, а выбранный патч даёт наблюдаемый эффект. Сборка MPP/APK сама по себе этого не подтверждает.

Порядок задач находится в [ROADMAP.md](ROADMAP.md), текущий статус — в [docs/ru/beta-status.md](docs/ru/beta-status.md). Первый целевой профиль — **Ozon 19.45.0 / versionCode 2733, один патч `Disable Ozon 19.45 ad mappers`**.

## Обязательный порядок диагностики

`Оригинал → переподпись → merge (если нужен) → пересборка без изменений → один патч → минимальный совместный профиль`.

- Все варианты сравнивать в одной среде и с одинаковыми условиями.
- ARM64-трансляция на x86_64 не заменяет успешный оригинал на ARM64.
- Живой процесс, `SplashActivity`, пустой crash buffer и зелёный CI не означают рабочее приложение.
- В отчётах различать `static_pass`, установку, запуск, основной сценарий и эффект патча.

## Правила изменения патчей (Morphe 2.x)

- Использовать API `software.morphe.patches:2.3.1` / `morphe-patcher:2.9.2` (`patch(...)`, `t0`/`t1`, `listDecodableFiles` с glob-паттернами, `containsAllStrings` вместо raw `strings =` для подстрок).
- Проверять `invoke/range`, широкие/высокие регистры, `move-result`, переходы, `try/catch` и возвращаемый тип.
- Не писать `final`-поля из чужого класса; не обрывать конструкторы и `<clinit>`; сохранять `initTracker`, `reportAppOpen`, callback/Task/coroutine contracts и FCM push metadata.
- Не возвращать удалённые глобальные небезопасные универсальные патчи (DNS/proxy/MTU/installed-apps/emulator/install-source/FreeRASP).
- Не добавлять `--force` и не включать экспериментальные/универсальные патчи по умолчанию.

## Сборка и проверки

```bash
ruff check scripts/ .github/scripts/
python -m unittest discover -s scripts -p 'test_*.py' -v
./gradlew --no-daemon -Pkotlin.incremental=false \
  :patches:test :patches:checkAndroidApi :patches:buildAndroid :patches:generatePatchesList
python .github/scripts/generate_patches_readme.py \
  Basil-AS/ru-apps-patches main patches-list.json docs/ru/patches-catalog.md
```

Сборка работает без GitHub Packages и токенов (см. [docs/ru/build.md](docs/ru/build.md)). Если локальная сеть/Maven Central ограничена, проверять сборку и тесты в GitHub Actions CI на ветке `fix/**` или в PR.

## Публикация и конфиденциальность

- Исходники менять в отдельной ветке, PR направлять в `main`. Не force-push `main`, не переводить `beta` ради проверки кода.
- Входные профили лежат в `scripts/profiles/`.
- APK, split-наборы, ключи, пароли, приватные домены, имена личных устройств и служебные файлы агента держать вне публичного Git.
- В конце задачи сообщить 5 пунктов: что изменено, что проверено, что не проверено, где PR/доказательство, какой один следующий шаг.
