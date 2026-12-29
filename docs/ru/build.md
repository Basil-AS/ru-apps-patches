# Сборка, проверки и релизы

Актуальный стек: **JDK 21**, **Gradle 9.9.4**, **Morphe Gradle plugin `2.3.1`**, **Morphe Patcher `2.9.2`**, **AnimalSniffer `2.0.1` (`gummy-bears-api-26`)**.

Токены GitHub Packages больше **не нужны**: плагин и зависимости загружаются из Gradle Plugin Portal, Google Maven и Maven Central.

## Локальные проверки и сборка

```bash
# Python-линтер и unit-тесты
ruff check scripts/ .github/scripts/
python -m unittest discover -s scripts -p 'test_*.py' -v

# JVM-тесты, проверка Android API 26, сборка бандла и генерация каталога
./gradlew --no-daemon -Pkotlin.incremental=false \
  :patches:test :patches:checkAndroidApi :patches:buildAndroid :patches:generatePatchesList

# Обновление каталога патчей из patches-list.json
python .github/scripts/generate_patches_readme.py \
  Basil-AS/ru-apps-patches main patches-list.json docs/ru/patches-catalog.md
```

Результаты сборки:
- `patches/build/libs/patches-<version>.mpp` — бандл с патчами и расширениями (`extensions/extension.mpe`, `extensions/privacy.mpe`).
- `patches-list.json` — машиночитаемый список патчей, ID, опций и ограничений совместимости.
- `patches/build/reports/animalsniffer/patches.text` — отчёт проверки совместимости с Android API 26 после D8 desugaring.

> Если локальная сборка недоступна из-за ограничений сети или Maven Central, используйте штатный GitHub Actions workflow [`ci.yml`](../../.github/workflows/ci.yml) на ветке `fix/**` или в Pull Request.

## Проверка исходных APK

```bash
python scripts/verify_rustore_downloads.py \
  --matrix scripts/profiles/ru_apps_expansion.tsv \
  --downloads /path/to/private-apks \
  --strict \
  --aapt2 /path/to/aapt2 \
  --apksigner /path/to/apksigner
```

Валидатор проверяет ZIP/CRC, SHA-256, `AndroidManifest.xml`, `package`/`versionCode`/`split`/ABI и подписи (`apksigner` обязателен с `--strict`).

## Публикация релизов

1. Merge в `main` запускает [`ci.yml`](../../.github/workflows/ci.yml), который проверяет Ruff, Python, JVM-тесты, `checkAndroidApi`, собирает `.mpp`, генерирует `docs/ru/patches-catalog.md`, `sbom.cdx.json` и `SHA256SUMS.txt` и сохраняет артефакт `patch-bundle-<SHA>`.
2. Для **beta** (`X.Y.Z-beta.N`): переведите ветку `beta` на проверенный `main` commit. Workflow [`release.yml`](../../.github/workflows/release.yml) выбирает последний успешный `main` CI run по `head_sha`, проверяет целостность и allowlist файлов (без APK), публикует GitHub Pre-release и обновляет `patches-bundle.json` в ветке `dev`.
3. Для **stable** (`X.Y.Z`): запустите [`release.yml`](../../.github/workflows/release.yml) вручную (`workflow_dispatch`, `channel=stable`) на ветке `main`. Обновляется `patches-bundle.json` в ветке `main` и выставляется `--latest`.

Формат поля `created_at` в `patches-bundle.json` сериализуется без суффикса `Z`/offset (UTC, `ISO_LOCAL_DATE_TIME`), так как Morphe разбирает его через `LocalDateTime.parse`. Контракт проверяется в `scripts/test_beta_release.py` настоящим Java-парсером.

Номер версии задаётся явно в `gradle.properties`. Повторное использование тега для других байтов запрещено.
