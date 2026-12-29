# План стабилизации RU Apps Patches

Актуальная очередь работ после миграции на **Morphe 2.x (`2.0.0-beta.1`)**. Фактический статус приложений фиксируется в [docs/ru/beta-status.md](docs/ru/beta-status.md).

## Цель

Довести конкретные профили патчей до воспроизводимой работы на физическом Android ARM64: установка → запуск рабочего экрана → основной сценарий → наблюдаемый эффект патча.

## Очередь задач

| ID | Приоритет | Задача | Статус |
|---|---|---|---|
| **R0** | P0 | Миграция на Morphe 2.x, AnimalSniffer API 26, фиксы байткода/расширений, CI/SBOM/доки | В PR `2.0.0-beta.1` |
| **R1** (#53) | P0 | **Ozon 19.45.0 / 2733**: прогон `O → R → G → M → P` с `Disable Ozon 19.45 ad mappers` | Следующий шаг |
| **R2** (#54) | P0 | **Яндекс Погода 26.11.32**: локализовать причину остановки на `SplashActivity` после переподписи | Блокер переподписи |
| **R3** (#55) | P0 | **AliExpress 855**: проверка оригинала и native crash на физическом Android ARM64 | Требуется ARM64 |
| **R4** (#56) | P1 | По одному добавить проверенные privacy/VPN патчи к профилю, прошедшему R1 | После R1 |
| **R5** (#57) | P1 | Выпуск первого runtime-подтверждённого профиля через Morphe 2.x feed | После R1 |
| **R6** | P1 | Повторная проверка Авито, Wildberries, Карт, Т-Банка, Сбера, VK Видео на `2.0.0-beta.1` | По одному приложению |

## Протокол диагностики

`Оригинал (O) → переподпись (R) → merge (G, для splits) → пересборка без изменений (M) → один патч (P) → минимальное сочетание (C)`.

- Входные профили: [`scripts/profiles/`](scripts/profiles/) (`beta-apk-inputs.json`, `official-sources.json`, `patch-profiles.json`, `ru_apps_expansion.tsv`).
- Клиенты загрузки: [docs/ru/apk-download-clients.md](docs/ru/apk-download-clients.md).
- Источники и split-наборы: [docs/ru/apk-sources.md](docs/ru/apk-sources.md).
- Исторические отчёты `1.5.0-beta.3`: [`research/README.md`](research/README.md).

## Проверки кода

```bash
ruff check scripts/ .github/scripts/
python -m unittest discover -s scripts -p 'test_*.py' -v
./gradlew --no-daemon -Pkotlin.incremental=false \
  :patches:test :patches:checkAndroidApi :patches:buildAndroid :patches:generatePatchesList
```
