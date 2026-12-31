# Политика безопасности / Security Policy

## Сообщение об уязвимостях

Если вы обнаружили ошибку безопасности, небезопасную модификацию байткода или утечку приватных данных:

- **Не публикуйте** токены, ключи подписи, персональные логи или APK в публичных Issues.
- Создайте **GitHub Security Advisory** (вкладка *Security → Advisories → Report a vulnerability*) или минимальный обезличенный Issue с описанием проблемы, затронутым пакетом и SHA релиза.

## Конфиденциальность и политика артефактов

- В репозитории и релизах публикуются **только исходный код патчей, расширения, метаданные, SBOM и контрольные суммы**.
- Оригинальные и пропатченные APK, split-наборы, ключи подписи, пароли, приватные домены и сырые журналы устройств не хранятся и не распространяются.

## Проверка целостности релизов

Каждый релиз содержит `SHA256SUMS.txt` и CycloneDX `sbom.cdx.json`. Перед установкой проверьте контрольную сумму скачанного `.mpp`:

```bash
sha256sum -c SHA256SUMS.txt
```

```powershell
Get-FileHash .\patches-<version>.mpp -Algorithm SHA256
```

---

## English summary

Report vulnerabilities via GitHub Security Advisories without posting tokens, keystores, personal logs, or APKs. Releases contain only patch bundles, metadata, `sbom.cdx.json`, and `SHA256SUMS.txt` — never pre-patched APKs. Verify downloaded bundles with `sha256sum -c SHA256SUMS.txt`.
