# Оригинальные APK и split-наборы

Ссылки ниже ведут на публичный CDN RuStore и зафиксированы по состоянию на **2 декабря 2026 года**. APK в Git не хранятся.

Для получения актуальных ссылок используйте готовые клиенты магазинов: [docs/ru/apk-download-clients.md](apk-download-clients.md). После скачивания сверяйте SHA-256 и `versionCode` по файлам в [`scripts/profiles/`](../../scripts/profiles/): [`beta-apk-inputs.json`](../../scripts/profiles/beta-apk-inputs.json) и [`official-sources.json`](../../scripts/profiles/official-sources.json).

> **Важно для split-наборов:** скачивайте **все** части одной версии с одинаковым сертификатом. Один `base` APK без `config.arm64_v8a` не является полным приложением. Не применяйте `--force` при расхождении версий.

## Набор декабрь 2026 (ранее `beta.3`)

| Приложение | Версия / versionCode | Официальные файлы |
|---|---|---|
| 2ГИС | `7.32.0.641.22` / 282010641 | [APK](https://static.rustore.ru/2026/11/25/ff/3758c4ac-1030-46ea-b9d5-81172c09b82b.apk) |
| МегаФон | `4.71.0` / 42400552 | [APK](https://static.rustore.ru/2026/11/23/65/7f30f716-caa6-4e0e-9aa0-fb17dabcc42e.apk) |
| Мой МТС | `6.81` / 150810035 | [base](https://static.rustore.ru/2026/11/24/c7/dfab460f-6417-4c3f-a4aa-cb505c88fe95.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/11/24/c7/e0b8a54f-d283-4d66-b624-9200296f9c6b.apk) · [config.xxxhdpi](https://static.rustore.ru/2026/11/24/c7/ff0ad3ed-f06e-4130-9b9f-3e6f70f092d7.apk) · [config.ru](https://static.rustore.ru/2026/11/24/c7/9e6ba1c6-4cf0-4055-ab97-8634faf4d355.apk) |
| Mir Pay | `1.66.5.350` / 415 | [APK](https://static.rustore.ru/2026/11/18/c0/f35bedf2-ddff-4d64-8d37-67b41daaf7dd.apk) |
| Ozon | `19.45.0` / 2733 | [base](https://static.rustore.ru/2026/11/20/ec/b0f76eae-3d63-4258-adc6-95201f502572.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/11/20/ec/5eb6bf06-1599-464a-90c9-77f2b514ddd3.apk) · [config.xxxhdpi](https://static.rustore.ru/2026/11/20/ec/22ad13e2-0472-406e-a21d-79fe5c37efb0.apk) |
| Ozon Банк | `19.45.0` / 16030356 | [APK](https://static.rustore.ru/2026/11/18/a1/688095f3-d1a1-4482-8c15-31edae4a2704.apk) |
| Госуслуги | `28.0.1.9934-rustore` / 9934 | [base](https://static.rustore.ru/2026/10/30/a2/ea3d3999-b546-42c9-9ae3-a14442aec80b.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/10/30/a2/aa176c7f-41de-4530-adf6-0b1c098c4d04.apk) |
| СберБанк | `17.15.0` / 2026062517 | [base](https://static.rustore.ru/2026/11/13/e4/6503d7e9-0ebb-4d4d-8c39-71bd4d283091.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/11/13/e4/35c7ea1b-33fc-4a92-b348-b7a75754a9bf.apk) |
| ВТБ | `20.22.0.3` / 2090141620 | [APK](https://static.rustore.ru/2026/11/21/a7/75ee2d04-edc2-4cc6-b1f2-88f5c0a662f0.apk) |
| Яндекс Почта | `9.33.0` / 127238 | [APK](https://static.rustore.ru/2026/11/13/6a/a5f518e3-711a-4627-aaad-278190f7fc6d.apk) |
| Яндекс Музыка | `2026.11.3 #173.1rur` / 24026582 | [APK](https://static.rustore.ru/2026/11/27/ac/2bf54aba-29a8-4a86-84b6-11020fbc92cc.apk) |
| Яндекс Электрички | `3.75.0` / 35000067 | [APK](https://static.rustore.ru/2026/11/30/e1/811e3f2a-dbba-427c-8d77-21429449e87e.apk) |
| Яндекс Go | `5.98.6` / 30128766 | [APK](https://static.rustore.ru/2026/11/9/zz/cdf81b73-cd8c-4dbe-b7bc-efb1ee2db3ab.apk) |
| Яндекс Погода | `26.11.32` / 260110032 | [APK](https://static.rustore.ru/2026/11/27/9c/4a148488-2082-42f6-8bff-7ff15c1146ca.apk) |
| Яндекс Карты | `31.1.5` / 739740290 | [APK](https://static.rustore.ru/2026/11/12/d8/1df93b0e-bf20-45b4-a9c0-8ee0e1848148.apk) |

## Предыдущий набор (ранее `beta.2`)

| Приложение | Версия / versionCode | Официальные файлы |
|---|---|---|
| Avito | `238.5` / 3653 | [APK](https://static.rustore.ru/2026/11/24/ad/de15847d-62ab-4ff0-972f-d81b7c07173f.apk) |
| Т-Банк | `8.7.1` / 13463 | [APK](https://static.rustore.ru/2026/11/23/31/1a3fd5f8-b330-4a19-9c67-a61ea27d4fbc.apk) |
| Whoosh | `4.3.0` / 428360 | [base](https://static.rustore.ru/2026/11/23/41/618b79c6-3273-4bbb-a7b4-dc7e88c6e636.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/11/23/41/2749defc-74a8-49e4-8d1e-e0e342d27aa2.apk) · [config.xxxhdpi](https://static.rustore.ru/2026/11/23/41/87fa3010-ed82-4003-9566-2273fcb35e76.apk) · [config.ru](https://static.rustore.ru/2026/11/23/41/4986076d-2402-42bf-bd43-d0cccaa9dadf.apk) |
| VK Видео | `2.0` / 57450 | [base](https://static.rustore.ru/2026/12/1/5f/57225fe9-a70c-4933-ba1b-49d8dfd2e3ac.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/12/1/5f/20d36df5-9063-4067-b042-e4c9fa08518e.apk) · [config.xxxhdpi](https://static.rustore.ru/2026/12/1/5f/cfd3e9de-396a-4faa-a15f-ffb848c1f334.apk) · [config.ru](https://static.rustore.ru/2026/12/1/5f/9303d4e6-4fff-4c57-8650-09b2909276fe.apk) |
| Яндекс Пэй | `0.248.2` / 12255 | [APK](https://static.rustore.ru/2026/11/20/a1/30fa5347-72dd-49c4-a322-bc53e0eee1a3.apk) |
| Звук | `4.121.0rs` / 512100181 | [APK](https://static.rustore.ru/2026/11/20/4c/250c498e-cbd4-4404-9ffe-fa19f0309177.apk) |
| Альфа-Банк | `12.63.37` / 2042633700 | [APK](https://static.rustore.ru/2026/11/30/1e/8de925fc-463c-42ca-b300-96e997e0beda.apk) |
| AliExpress Россия | `8.93.5.3726643` / 855 | [base](https://static.rustore.ru/2026/11/30/47/32301884-afaf-437a-8ceb-7cc906125555.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/11/30/47/aa0c0518-1069-4a6d-8144-66e6b3101f4c.apk) · [config.xxxhdpi](https://static.rustore.ru/2026/11/30/47/28929f83-4dea-4c0b-9a59-453b71ad1146.apk) |
| Билайн | `5.52.5` / 4419 | [base](https://static.rustore.ru/2026/12/1/82/1acf59ef-9b94-4a7a-a256-ff37e3ff8d4c.apk) · [config.arm64_v8a](https://static.rustore.ru/2026/12/1/82/1d5f3121-5e19-41d6-9e94-117afdf80463.apk) · [config.xxxhdpi](https://static.rustore.ru/2026/12/1/82/339bac7c-8768-4651-a4bb-c1eda3d79c72.apk) |
| Wildberries | `7.9.1000-rustore` / 61101 | [APK](https://static.rustore.ru/2026/12/1/57/4a557c23-7f09-46b7-bee1-9f9a75091e68.apk) |

Исторические отчёты инвентаризации доступны в теге `v1.5.0-beta.3` — см. [`research/README.md`](../../research/README.md).
