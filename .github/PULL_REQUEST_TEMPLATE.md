## Симптом / Symptom
<!-- Какая конкретная проблема или задача решается (package, versionName, versionCode, патч). -->

## Причина и границы знания / Root cause & scope
<!-- Что подтверждено кодом/тестом, а что пока не проверено на устройстве. -->

## Изменения / Changes
-

## Проверка / Verification
- [ ] `python -m unittest discover -s scripts -p 'test_*.py' -v`
- [ ] `ruff check scripts/ .github/scripts/`
- [ ] `./gradlew --no-daemon -Pkotlin.incremental=false :patches:test :patches:checkAndroidApi :patches:buildAndroid :patches:generatePatchesList` (или зелёный CI)
- [ ] Проверено отсутствие личных данных, APK, ключей, токенов и служебных файлов агента

## Остаток и следующий шаг / Remaining risks
<!-- Какие проверки на реальном Android-устройстве ещё нужны. -->
