# Каталог патчей RU Apps Patches

Этот файл автоматически обновляется из артефакта CI (`patches-list.json`) скриптом [`.github/scripts/generate_patches_readme.py`](../../.github/scripts/generate_patches_readme.py). Не редактируйте таблицу вручную.

<!-- PATCHES_START -->
**Bundle `2.0.0-beta.1` — beta.** 88 определений патчей; 187 строк применения по пакетам. Это не число проверенных APK.

Версии ниже — ограничения выбора патча. Они не подтверждают установку, запуск или отсутствие рекламы.
Результаты реальных проверок: [статус beta](beta-status.md).

<details>
<summary>2GIS — ru.dublgis.dgismobile (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `7.29.1.632.4` (versionCode: 282010632) — experimental<br>`7.32.0.641.22` (versionCode: 282010641) — experimental; Android API ≥ 28 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `7.29.1.632.4` (versionCode: 282010632) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `7.29.1.632.4` (versionCode: 282010632) — experimental<br>`7.32.0.641.22` (versionCode: 282010641) — experimental; Android API ≥ 28 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Mask app VPN interface checks**<br>`shared:mask-app-vpn-interface-checks` | Нет (opt-in) | `7.32.0.641.22` (versionCode: 282010641) — experimental; Android API ≥ 28 | Masks fingerprinted tunnel-name results in T-Bank 8.7.1, Beeline 5.52.5, Zvuk 4.121.0rs, 2GIS 7.32.0.641.22, Ozon 19.45.0 and Sberbank 17.15.0. Preserves interface enumeration, getters, exceptions and unrelated multiplexer branches. Fails on changed bytecode; experimental until device testing. |

</details>

<details>
<summary>Alfa-Bank — ru.alfabank.mobile.android (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `12.60.07` (versionCode: 2042600700) — experimental<br>`12.63.37` (versionCode: 2042633700) — experimental; Android API ≥ 28 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `12.60.07` (versionCode: 2042600700) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `12.60.07` (versionCode: 2042600700) — experimental<br>`12.63.37` (versionCode: 2042633700) — experimental; Android API ≥ 28 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>AliExpress — ru.aliexpress.buyer (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `8.89.1.3597464` (versionCode: 844) — experimental<br>`8.93.5.3726643` (versionCode: 855) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `8.89.1.3597464` (versionCode: 844) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `8.89.1.3597464` (versionCode: 844) — experimental<br>`8.93.5.3726643` (versionCode: 855) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Avito — com.avito.android (12)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **AMOLED dark theme**<br>`com.avito.android:amoled-dark-theme` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Makes dark-theme page, app navigation and system bars pure black (AMOLED) while keeping elevated cards, sheets and controls gray so their boundaries remain visible. |
| **Block listings**<br>`com.avito.android:block-listings` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Hides Avito offers from blacklisted adverts or sellers and adds a blacklist manager (import/export compatible with the Ave Blacklist extension). |
| **Disable telemetry**<br>`com.avito.android:disable-telemetry` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Disables Avito first-party clickstream analytics, Avito's direct Adjust telemetry wrapper, AppMetrica, and Varioqub A/B-test reporting. |
| **Disable update prompts**<br>`com.avito.android:disable-update-prompts` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Prevents Avito's force-update screen opener from launching update screens. Toggleable in Настройки Morphe. |
| **Hide professional sellers**<br>`com.avito.android:hide-professional-sellers` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Adds a maximum seller review count to Avito search filters and hides or dims offers from sellers above that limit. |
| **Morphe settings**<br>`com.avito.android:morphe-settings` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Adds a "Настройки Morphe" entry to Avito's settings that hosts the configuration for the other Morphe patches. |
| **Remove ads**<br>`com.avito.android:remove-ads` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Disables Avito ads by removing ad SDK entry points and short-circuiting commercial banner loading. |
| **UI tweaks**<br>`com.avito.android:ui-tweaks` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental; Android API ≥ 28<br>`234.0` (versionCode: 3556) — experimental; Android API ≥ 28<br>`233.5` (versionCode: 3548) — experimental; Android API ≥ 28<br>`233.1` (versionCode: 3541) — experimental; Android API ≥ 28<br>`232.0` (versionCode: 3517) — experimental; Android API ≥ 28<br>`231.5` (versionCode: 3502) — experimental; Android API ≥ 28<br>`231.0` (versionCode: 3489) — experimental; Android API ≥ 28<br>`230.5` (versionCode: 3476) — experimental; Android API ≥ 28<br>`230.0` (versionCode: 3472) — experimental; Android API ≥ 28<br>`229.1` (versionCode: 3444) — experimental; Android API ≥ 28 | Optional interface tweaks, each toggleable in Настройки Morphe: single-row home categories, hide the "Подписки" tab in Избранное, hide installments (Рассрочка) and the "Спросите у продавца" block on offers, expand descriptions by default (no "Читать далее"), hide reserved offers and offer recommendations, hide profile raffle, referral and Avito Pro promos, optionally hide profile sections (recommendations, tools, services, jobs), and hide the Avi assistant tab in the bottom navigation. |
| **Bypass RootBeer root detection**<br>`shared:bypass-rootbeer-root-detection` | Нет (opt-in) | `Версия не ограничена` | Stubs RootBeerNative.checkForRoot() calls to return 0. Java-level RootBeer checks are not modified. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental<br>`238.5` (versionCode: 3653) — experimental; Android API ≥ 28 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `234.5` (versionCode: 3561) — experimental<br>`238.5` (versionCode: 3653) — experimental; Android API ≥ 28 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Beeline — ru.beeline.services (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `5.48.5` (versionCode: 4391) — experimental<br>`5.52.5` (versionCode: 4419) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `5.48.5` (versionCode: 4391) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `5.48.5` (versionCode: 4391) — experimental<br>`5.52.5` (versionCode: 4419) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Mask app VPN interface checks**<br>`shared:mask-app-vpn-interface-checks` | Нет (opt-in) | `5.52.5` (versionCode: 4419) — experimental; Android API ≥ 26 | Masks fingerprinted tunnel-name results in T-Bank 8.7.1, Beeline 5.52.5, Zvuk 4.121.0rs, 2GIS 7.32.0.641.22, Ozon 19.45.0 and Sberbank 17.15.0. Preserves interface enumeration, getters, exceptions and unrelated multiplexer branches. Fails on changed bytecode; experimental until device testing. |

</details>

<details>
<summary>Gosuslugi — ru.rostel (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `27.1.0.9876-rustore` (versionCode: 9876) — experimental<br>`28.0.1.9934-rustore` (versionCode: 9934) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `27.1.0.9876-rustore` (versionCode: 9876) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `27.1.0.9876-rustore` (versionCode: 9876) — experimental<br>`28.0.1.9934-rustore` (versionCode: 9934) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>MAX — ru.oneme.app (6)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Bypass VPN check**<br>`ru.oneme.app:bypass-vpn-check` | Нет (opt-in) | `26.35.0` — experimental<br>`26.34.0` — experimental<br>`26.10.1` — experimental<br>`26.11.3` — experimental | Reduces MAX's external IP-checker fallback list to a single, blockable endpoint. |
| **Disable background telemetry workers**<br>`ru.oneme.app:disable-background-telemetry-workers` | Нет (opt-in) | `26.35.0` — experimental<br>`26.34.0` — experimental<br>`26.10.1` — experimental<br>`26.11.3` — experimental | Stops MAX's SampleUploadWorker (diagnostic uploads to apptracer.ru) and DailyAnalyticsWorker (daily permission-status telemetry) from doing any work. |
| **Disable MAX advertising ID**<br>`ru.oneme.app:disable-max-advertising-id` | Нет (opt-in) | `26.35.0` — experimental<br>`26.34.0` — experimental<br>`26.10.1` — experimental<br>`26.11.3` — experimental | Removes the advertising ID permission so ad and analytics SDKs cannot read the device's real advertising identifier. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `26.35.0` (versionCode: 6861) — experimental | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `26.35.0` (versionCode: 6861) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `26.35.0` (versionCode: 6861) — experimental | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>MegaFon — ru.megafon.mlk (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `4.69.0` (versionCode: 42400548) — experimental<br>`4.71.0` (versionCode: 42400552) — experimental; Android API ≥ 23 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `4.69.0` (versionCode: 42400548) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `4.69.0` (versionCode: 42400548) — experimental<br>`4.71.0` (versionCode: 42400552) — experimental; Android API ≥ 23 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Mir Pay — ru.nspk.mirpay (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `1.64.5.350` (versionCode: 405) — experimental<br>`1.66.5.350` (versionCode: 415) — experimental; Android API ≥ 24 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `1.64.5.350` (versionCode: 405) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `1.64.5.350` (versionCode: 405) — experimental<br>`1.66.5.350` (versionCode: 415) — experimental; Android API ≥ 24 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>MTS — ru.mts.mymts (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `6.77` (versionCode: 150770030) — experimental<br>`6.81` (versionCode: 150810035) — experimental; Android API ≥ 24 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `6.77` (versionCode: 150770030) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `6.77` (versionCode: 150770030) — experimental<br>`6.81` (versionCode: 150810035) — experimental; Android API ≥ 24 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Ozon — ru.ozon.app.android (16)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable checkout tips**<br>`ru.ozon.app.android:disable-checkout-tips` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Removes courier tips UI and prevents tip IDs or tip API calls from being submitted. |
| **Disable lottery and in-app pushes**<br>`ru.ozon.app.android:disable-lottery-and-in-app-pushes` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Disables lottery onboarding and the in-app push SDK used for reward popups. |
| **Disable Ozon 19.45 ad mappers**<br>`ru.ozon.app.android:disable-ozon-19-45-ad-mappers` | Нет (opt-in) | `19.45.0` (versionCode: 2733) — experimental; Android API ≥ 26 | Declines four fingerprinted banner, page-stay and video advertising mappers in Ozon 19.45.0 (2733). Preserves their original evaluation and fails if the bytecode changes. Experimental; device validation required. |
| **Disable telemetry**<br>`ru.ozon.app.android:disable-telemetry` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Disables Ozon analytics, attribution, crash reporting, and telemetry uploads. |
| **Disable tip notifications**<br>`ru.ozon.app.android:disable-tip-notifications` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Suppresses Ozon push notifications asking the user to leave a pickup-point tip. |
| **Hide account lottery and review feed**<br>`ru.ozon.app.android:hide-account-lottery-and-review-feed` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Removes the lottery entry banner and review feed shortcut from the account screen. |
| **Hide Ozon Bank ad banner**<br>`ru.ozon.app.android:hide-ozon-bank-ad-banner` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Removes the advertising banner carousel from the Ozon Bank screen. |
| **Hide seller rating prompt**<br>`ru.ozon.app.android:hide-seller-rating-prompt` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Removes the post-purchase seller rating prompt. |
| **Remove Ozon ads**<br>`ru.ozon.app.android:remove-ozon-ads` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Removes Ozon ad widgets, checkout promotions, floating promotions, banner carousels, and PDP promo blocks. |
| **Show final prices only**<br>`ru.ozon.app.android:show-final-prices-only` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental; Android API ≥ 26<br>`19.37.0` (versionCode: 2720) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 2706) — experimental; Android API ≥ 26 | Hides crossed-out prices, discount percentages, and redundant price rows in the cart total. |
| **Bypass RootBeer root detection**<br>`shared:bypass-rootbeer-root-detection` | Нет (opt-in) | `Версия не ограничена` | Stubs RootBeerNative.checkForRoot() calls to return 0. Java-level RootBeer checks are not modified. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental<br>`19.45.0` (versionCode: 2733) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `19.38.0` (versionCode: 2721) — experimental<br>`19.45.0` (versionCode: 2733) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Mask app VPN interface checks**<br>`shared:mask-app-vpn-interface-checks` | Нет (opt-in) | `19.45.0` (versionCode: 2733) — experimental; Android API ≥ 26 | Masks fingerprinted tunnel-name results in T-Bank 8.7.1, Beeline 5.52.5, Zvuk 4.121.0rs, 2GIS 7.32.0.641.22, Ozon 19.45.0 and Sberbank 17.15.0. Preserves interface enumeration, getters, exceptions and unrelated multiplexer branches. Fails on changed bytecode; experimental until device testing. |
| **Mask Ozon scoped interface telemetry**<br>`shared:mask-ozon-scoped-interface-telemetry` | Нет (opt-in) | `19.45.0` (versionCode: 2733) — experimental; Android API ≥ 26 | Uses the original empty-list value for the scoped interface-name field of x-ad-params in Ozon and Ozon Bank 19.45.0. Preserves enumeration, getters, exceptions, DNS and proxy values. Requires exact method fingerprints; experimental until device and server testing. |

</details>

<details>
<summary>Ozon Bank — ru.ozon.fintech.finance (9)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable Ozon Bank advertising ID**<br>`ru.ozon.fintech.finance:disable-ozon-bank-advertising-id` | Нет (opt-in) | `19.37.0` (versionCode: 16030352) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 16030335) — experimental; Android API ≥ 26 | Removes the advertising ID permission so AdMob and other ad SDKs cannot read the device's real advertising identifier. |
| **Disable Ozon Bank VPN warning**<br>`ru.ozon.fintech.finance:disable-ozon-bank-vpn-warning` | Нет (opt-in) | `19.37.0` (versionCode: 16030352) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 16030335) — experimental; Android API ≥ 26 | Removes the warning shown when Ozon Bank detects an active VPN connection. |
| **Hide Ozon Bank benefit sections**<br>`ru.ozon.fintech.finance:hide-ozon-bank-benefit-sections` | Нет (opt-in) | `19.37.0` (versionCode: 16030352) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 16030335) — experimental; Android API ≥ 26 | Adds options to hide selected non-advertising sections from the Benefit page. |
| **Hide Ozon Bank promotions**<br>`ru.ozon.fintech.finance:hide-ozon-bank-promotions` | Нет (opt-in) | `19.37.0` (versionCode: 16030352) — experimental; Android API ≥ 26<br>`19.31.0` (versionCode: 16030335) — experimental; Android API ≥ 26 | Uses the classic home design and removes promotional cards, sections, shortcuts, and the startup installment offer from Ozon Bank pages. |
| **Bypass RootBeer root detection**<br>`shared:bypass-rootbeer-root-detection` | Нет (opt-in) | `Версия не ограничена` | Stubs RootBeerNative.checkForRoot() calls to return 0. Java-level RootBeer checks are not modified. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `19.37.0` (versionCode: 16030352) — experimental<br>`19.31.0` (versionCode: 16030335) — experimental<br>`19.45.0` (versionCode: 16030356) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `19.37.0` (versionCode: 16030352) — experimental<br>`19.31.0` (versionCode: 16030335) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `19.37.0` (versionCode: 16030352) — experimental<br>`19.31.0` (versionCode: 16030335) — experimental<br>`19.45.0` (versionCode: 16030356) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Mask Ozon scoped interface telemetry**<br>`shared:mask-ozon-scoped-interface-telemetry` | Нет (opt-in) | `19.45.0` (versionCode: 16030356) — experimental; Android API ≥ 26 | Uses the original empty-list value for the scoped interface-name field of x-ad-params in Ozon and Ozon Bank 19.45.0. Preserves enumeration, getters, exceptions, DNS and proxy values. Requires exact method fingerprints; experimental until device and server testing. |

</details>

<details>
<summary>Perekrestok — ru.perekrestok.app (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `3.99.0` (versionCode: 4128) — experimental | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `3.99.0` (versionCode: 4128) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `3.99.0` (versionCode: 4128) — experimental | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>RuStore — ru.vk.store (15)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable ads**<br>`ru.vk.store:disable-ads` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Removes advertisements and search recommendations, clears advertising identifiers, keeps advertising consent disabled, and removes the unsolicited VK ID prompt, with options for additional interface cleanup. |
| **Disable analytics**<br>`ru.vk.store:disable-analytics` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Disables analytics and tracking in RuStore. |
| **Disable background hooks**<br>`ru.vk.store:disable-background-hooks` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Disables RuStore network-state monitoring, built-in VPN sessions, and startup hooks. |
| **Disable background scan**<br>`ru.vk.store:disable-background-scan` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Disables the periodic Kaspersky background device scan. |
| **Disable gaming profile**<br>`ru.vk.store:disable-gaming-profile` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Removes the Game Profile and usage statistics access, hides both gaming cards, and blocks navigation to the profile. |
| **Disable invasive permissions**<br>`ru.vk.store:disable-invasive-permissions` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Removes privileged, phone, SMS, location, storage, billing, USB, and vendor access. |
| **Disable push services**<br>`ru.vk.store:disable-push-services` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Disables RuStore and VK remote push services and background tasks. |
| **Exclude Google Play apps from updates**<br>`ru.vk.store:exclude-google-play-apps-from-updates` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Excludes Google Play installs from RuStore update checks while keeping RuStore and sideloaded apps. |
| **Replace RuStore SDK device identifier**<br>`ru.vk.store:replace-rustore-sdk-device-identifier` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.109.1.0` — experimental | Replaces the RuStore SDK device identifier sent with payment and session requests with the zero UUID. |
| **Replace VK SDK device identifier**<br>`ru.vk.store:replace-vk-sdk-device-identifier` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.109.1.0` — experimental | Replaces the VK SDK device fingerprint sent by VK ID and VK Pay request paths with the zero UUID. |
| **Restore secure-session compatibility**<br>`ru.vk.store:restore-secure-session-compatibility` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Preserves RuStore secure-session requests when the APK is re-signed. |
| **Skip update authentication**<br>`ru.vk.store:skip-update-authentication` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Skips the VK ID authorization suggestion shown during app installs and updates. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `1.111.0.3` (versionCode: 1111003) — experimental<br>`1.108.0.2` (versionCode: 1108002) — experimental | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>RuTube — ru.rutube.app (10)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Custom branding icon**<br>`ru.rutube.app:custom-branding-icon` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Adds a badge to the launcher icon so the patched app is distinguishable from an unpatched install. |
| **Disable ads**<br>`ru.rutube.app:disable-ads` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Prevents the ad SDK from starting, which stops banner ads and pre-roll video ads. |
| **Disable RuTube advertising ID**<br>`ru.rutube.app:disable-rutube-advertising-id` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Removes the advertising ID permission so ad SDKs cannot read the device's real advertising identifier. |
| **Disable Segment analytics**<br>`ru.rutube.app:disable-segment-analytics` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Disables Segment (segment.com) event tracking by no-opping its event-processing entry point. |
| **Enable background playback**<br>`ru.rutube.app:enable-background-playback` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Allows playback to continue when the app is not in the foreground, which is otherwise only available with a paid subscription. |
| **Lift download restrictions**<br>`ru.rutube.app:lift-download-restrictions` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Allows downloading videos the app otherwise refuses, either because the uploader disabled downloads or because the video is longer than six hours. |
| **Unlock subscription features**<br>`ru.rutube.app:unlock-subscription-features` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Reports the account as subscribed to the app itself, which enables features gated behind a paid subscription such as background playback. Anything the server enforces is unaffected. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `31.17.2-rustore` — experimental<br>`31.14.2-rustore` — experimental | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Sberbank — ru.sberbankmobile (6)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable Kaspersky SDK**<br>`ru.sberbankmobile:disable-kaspersky-sdk` | Нет (opt-in) | `17.13.0` (versionCode: 2026062316) — experimental | Disables Sberbank's bundled Kaspersky KAV SDK (background antivirus scanning) manifest entry points. |
| **Disable Sberbank advertising ID**<br>`ru.sberbankmobile:disable-sberbank-advertising-id` | Нет (opt-in) | `17.13.0` (versionCode: 2026062316) — experimental | Removes the advertising ID permission so ad and analytics SDKs cannot read the device's real advertising identifier. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `17.13.0` (versionCode: 2026062316) — experimental<br>`17.15.0` (versionCode: 2026062517) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `17.13.0` (versionCode: 2026062316) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `17.13.0` (versionCode: 2026062316) — experimental<br>`17.15.0` (versionCode: 2026062517) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Mask app VPN interface checks**<br>`shared:mask-app-vpn-interface-checks` | Нет (opt-in) | `17.15.0` (versionCode: 2026062517) — experimental; Android API ≥ 26 | Masks fingerprinted tunnel-name results in T-Bank 8.7.1, Beeline 5.52.5, Zvuk 4.121.0rs, 2GIS 7.32.0.641.22, Ozon 19.45.0 and Sberbank 17.15.0. Preserves interface enumeration, getters, exceptions and unrelated multiplexer branches. Fails on changed bytecode; experimental until device testing. |

</details>

<details>
<summary>T-Bank — com.idamob.tinkoff.android (9)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Bypass anti-tamper**<br>`com.idamob.tinkoff.android:bypass-anti-tamper` | Нет (opt-in) | `8.4.2` (versionCode: 13282) — experimental; Android API ≥ 28<br>`8.3.0` (versionCode: 13196) — experimental; Android API ≥ 28<br>`8.2.3` (versionCode: 13126) — experimental; Android API ≥ 28<br>`8.2.1` (versionCode: 13085) — experimental; Android API ≥ 28<br>`8.1.0` (versionCode: 12998) — experimental; Android API ≥ 28<br>`8.0.0` (versionCode: 12925) — experimental; Android API ≥ 28<br>`7.40.1` (versionCode: 12861) — experimental; Android API ≥ 28<br>`7.39.0` (versionCode: 12782) — experimental; Android API ≥ 28 | Stubs TBank's native RASP executor calls and neutralizes tamper flag reporting. |
| **Bypass STCrypt CKey root detection**<br>`com.idamob.tinkoff.android:bypass-stcrypt-ckey-root-detection` | Нет (opt-in) | `Версия не ограничена` | Disables the STCrypt/CKey SDK's aggregate root-detection check so it always reports a clean (non-rooted) result. |
| **Disable telemetry worker**<br>`com.idamob.tinkoff.android:disable-telemetry-worker` | Нет (opt-in) | `8.4.2` (versionCode: 13282) — experimental; Android API ≥ 28<br>`8.3.0` (versionCode: 13196) — experimental; Android API ≥ 28<br>`8.2.3` (versionCode: 13126) — experimental; Android API ≥ 28<br>`8.2.1` (versionCode: 13085) — experimental; Android API ≥ 28<br>`8.1.0` (versionCode: 12998) — experimental; Android API ≥ 28<br>`8.0.0` (versionCode: 12925) — experimental; Android API ≥ 28<br>`7.40.1` (versionCode: 12861) — experimental; Android API ≥ 28<br>`7.39.0` (versionCode: 12782) — experimental; Android API ≥ 28 | Stops T-Bank's BaseTelemetryWorker-derived background jobs (disk-buffered OpenTelemetry upload) from doing any work. |
| **Remove TBank ads**<br>`com.idamob.tinkoff.android:remove-tbank-ads` | Нет (opt-in) | `8.4.2` (versionCode: 13282) — experimental; Android API ≥ 28<br>`8.3.0` (versionCode: 13196) — experimental; Android API ≥ 28<br>`8.2.3` (versionCode: 13126) — experimental; Android API ≥ 28<br>`8.2.1` (versionCode: 13085) — experimental; Android API ≥ 28<br>`8.1.0` (versionCode: 12998) — experimental; Android API ≥ 28<br>`8.0.0` (versionCode: 12925) — experimental; Android API ≥ 28<br>`7.40.1` (versionCode: 12861) — experimental; Android API ≥ 28<br>`7.39.0` (versionCode: 12782) — experimental; Android API ≥ 28 | Removes TBank stories and promotional surfaces. |
| **Bypass RootBeer root detection**<br>`shared:bypass-rootbeer-root-detection` | Нет (opt-in) | `Версия не ограничена` | Stubs RootBeerNative.checkForRoot() calls to return 0. Java-level RootBeer checks are not modified. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `8.4.2` (versionCode: 13282) — experimental<br>`8.7.1` (versionCode: 13463) — experimental; Android API ≥ 29 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `8.4.2` (versionCode: 13282) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `8.4.2` (versionCode: 13282) — experimental<br>`8.7.1` (versionCode: 13463) — experimental; Android API ≥ 29 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Mask app VPN interface checks**<br>`shared:mask-app-vpn-interface-checks` | Нет (opt-in) | `8.7.1` (versionCode: 13463) — experimental; Android API ≥ 29 | Masks fingerprinted tunnel-name results in T-Bank 8.7.1, Beeline 5.52.5, Zvuk 4.121.0rs, 2GIS 7.32.0.641.22, Ozon 19.45.0 and Sberbank 17.15.0. Preserves interface enumeration, getters, exceptions and unrelated multiplexer branches. Fails on changed bytecode; experimental until device testing. |

</details>

<details>
<summary>VK Video — com.vk.vkvideo (21)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Block deep midroll ads**<br>`com.vk.vkvideo:block-deep-midroll-ads` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Disables the dedicated request_midroll runnable, midpoint configuration, and direct named midroll starts. |
| **Block midroll ads**<br>`com.vk.vkvideo:block-midroll-ads` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Stops the runtime MIDROLL branch before VideoAutoPlay pauses or switches the main video player to the instream ad engine. |
| **Bypass native signature check**<br>`com.vk.vkvideo:bypass-native-signature-check` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Patches the recognized arm64-v8a libvkcore.so .text signature check in VK Video. Experimental; startup must be verified on a device. |
| **Disable ad-free subscription promo**<br>`com.vk.vkvideo:disable-ad-free-subscription-promo` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Disables VK's VIDEO_AD_FREE_SUBSCRIPTION feature gate so profile promo items are never created. |
| **Disable ad pixel tracking**<br>`com.vk.vkvideo:disable-ad-pixel-tracking` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Stops PixelStatsTrackerImpl from sending individual and batch ad pixels. |
| **Disable in-app update**<br>`com.vk.vkvideo:disable-in-app-update` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Disables the VK Video in-app update check and update prompt. |
| **Disable OpenTelemetry APM**<br>`com.vk.vkvideo:disable-opentelemetry-apm` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Disables the ru.ok.tracer/OpenTelemetry pipeline (OkHttp request interception, CPU/network tech-stats, span/metric/log upload) by forcing its tracing-enabled gate off. |
| **Disable video ad repository**<br>`com.vk.vkvideo:disable-video-ad-repository` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Replaces the real video advertising repository with VK's built-in no-op STUB. |
| **Disable VK Video advertising ID**<br>`com.vk.vkvideo:disable-vk-video-advertising-id` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Removes the advertising ID permission so ad SDKs cannot read the device's real advertising identifier. |
| **Disable VK Video MyTarget SDK**<br>`com.vk.vkvideo:disable-vk-video-mytarget-sdk` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Disables MyTarget's auto-init content provider and ad activity so the SDK never starts. |
| **Filter clip feed ads**<br>`com.vk.vkvideo:filter-clip-feed-ads` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Removes server-provided StaticAd, MarketAd, FloatingAd, and MyTarget ad items before the VK Clips feed mapper can render them. |
| **Filter Clips SDK ads**<br>`com.vk.vkvideo:filter-clips-sdk-ads` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Drops client-side Clips SDK ad videos plus StaticAds/MarketAds before they enter the rendered feed. |
| **Fix install conflict with stock VK**<br>`com.vk.vkvideo:fix-install-conflict-with-stock-vk` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Allows the re-signed VK Video build to coexist with the official VK app. |
| **Hide ad XML surfaces**<br>`com.vk.vkvideo:hide-ad-xml-surfaces` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Collapses known catalog, video-banner, and player ad layouts while preserving their XML structure. |
| **Hide home showcase ads**<br>`com.vk.vkvideo:hide-home-showcase-ads` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Replaces the native MyTarget showcase ad card on the home catalog with VK's EmptyVh. |
| **Hide promoted banner content**<br>`com.vk.vkvideo:hide-promoted-banner-content` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Forces VideoDiscoverAdsDto.canShowAdBanner to false. |
| **Remove clip ads**<br>`com.vk.vkvideo:remove-clip-ads` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Disables VK Clips ad feature gates, ad configs, and SDK ad feature parameters. |
| **Remove video ads**<br>`com.vk.vkvideo:remove-video-ads` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Disables player ad feature gates and strips server-provided instream/mobile/sport/banner ad payloads. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental<br>`2.0` (versionCode: 57450) — experimental; Android API ≥ 28 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `1.165` — experimental<br>`1.163` — experimental<br>`2.0` (versionCode: 57450) — experimental; Android API ≥ 28 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>VTB Online — ru.vtb24.mobilebanking.android (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `20.18.1.3` (versionCode: 2090141585) — experimental<br>`20.22.0.3` (versionCode: 2090141620) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `20.18.1.3` (versionCode: 2090141585) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `20.18.1.3` (versionCode: 2090141585) — experimental<br>`20.22.0.3` (versionCode: 2090141620) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Whoosh — com.punicapp.whoosh (3)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `4.0.0` (versionCode: 418060) — experimental<br>`4.3.0` (versionCode: 428360) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `4.0.0` (versionCode: 418060) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `4.0.0` (versionCode: 418060) — experimental<br>`4.3.0` (versionCode: 428360) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Wildberries — com.wildberries.ru (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Remove Wildberries ads**<br>`com.wildberries.ru:remove-wildberries-ads` | Нет (opt-in) | `7.8.3002-rustore` (versionCode: 61085) — experimental; Android API ≥ 26<br>`7.8.3002` (versionCode: 10061085) — experimental; Android API ≥ 26<br>`7.8.2002-rustore` (versionCode: 61082) — experimental; Android API ≥ 26<br>`7.8.2002` (versionCode: 10061082) — experimental; Android API ≥ 26<br>`7.8.1002-rustore` (versionCode: 61079) — experimental; Android API ≥ 26<br>`7.8.1002` (versionCode: 10061079) — experimental; Android API ≥ 26<br>`7.8.0002-rustore` (versionCode: 61076) — experimental; Android API ≥ 26<br>`7.8.0002` (versionCode: 10061076) — experimental; Android API ≥ 26<br>`7.7.9003-rustore` (versionCode: 61073) — experimental; Android API ≥ 26<br>`7.7.9003` (versionCode: 10061073) — experimental; Android API ≥ 26<br>`7.7.8001-rustore` (versionCode: 61069) — experimental; Android API ≥ 26<br>`7.7.8001` (versionCode: 10061069) — experimental; Android API ≥ 26<br>`7.7.7001-rustore` (versionCode: 61066) — experimental; Android API ≥ 26<br>`7.7.7001` (versionCode: 10061066) — experimental; Android API ≥ 26<br>`7.7.6003-rustore` (versionCode: 61064) — experimental; Android API ≥ 26<br>`7.7.6003` (versionCode: 10061064) — experimental; Android API ≥ 26<br>`7.7.5003-rustore` (versionCode: 61060) — experimental; Android API ≥ 26<br>`7.7.5003` (versionCode: 10061060) — experimental; Android API ≥ 26<br>`7.7.4003-rustore` (versionCode: 61056) — experimental; Android API ≥ 26<br>`7.7.4003` (versionCode: 10061056) — experimental; Android API ≥ 26<br>`7.7.3001-rustore` (versionCode: 61052) — experimental; Android API ≥ 26<br>`7.7.3001` (versionCode: 10061052) — experimental; Android API ≥ 26<br>`7.7.2001-rustore` (versionCode: 61050) — experimental; Android API ≥ 26<br>`7.7.2001` (versionCode: 10061050) — experimental; Android API ≥ 26 | Removes Wildberries home banners, grid banners, profile banners, promo headers, product recommendations, and lottery popups. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `7.8.3002-rustore` (versionCode: 61085) — experimental<br>`7.9.1000-rustore` (versionCode: 61101) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `7.8.3002-rustore` (versionCode: 61085) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `7.8.3002-rustore` (versionCode: 61085) — experimental<br>`7.9.1000-rustore` (versionCode: 61101) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |

</details>

<details>
<summary>Yandex Go — ru.yandex.taxi (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `5.98.0` (versionCode: 30128554) — experimental<br>`5.98.6` (versionCode: 30128766) — experimental; Android API ≥ 29 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `5.98.0` (versionCode: 30128554) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `5.98.0` (versionCode: 30128554) — experimental<br>`5.98.6` (versionCode: 30128766) — experimental; Android API ≥ 29 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Fix Yandex credential permission conflict**<br>`shared:fix-yandex-credential-permission-conflict` | Нет (opt-in) | `5.98.6` (versionCode: 30128766) — experimental; Android API ≥ 29 | Removes only this APK's duplicate signature READ_CREDENTIALS declaration so a re-signed Yandex app can coexist with stock Yandex apps. Preserves permission requests and component protection. Does not restore cross-app SSO or the vendor signing identity. Experimental. |

</details>

<details>
<summary>Yandex Mail — ru.yandex.mail (5)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable Yandex Mail ad availability**<br>`ru.yandex.mail:disable-yandex-mail-ad-availability` | Нет (opt-in) | `9.33.0` (versionCode: 127238) — experimental; Android API ≥ 26 | Disables the verified final ad-availability results and their Flow in Mail 9.33.0. Preserves suspension, errors and ordinary provider cleanup; leaves billing and account entitlements unchanged. Exact method fingerprints; experimental until device testing. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `9.30.1` (versionCode: 125935) — experimental<br>`9.33.0` (versionCode: 127238) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `9.30.1` (versionCode: 125935) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `9.30.1` (versionCode: 125935) — experimental<br>`9.33.0` (versionCode: 127238) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Fix Yandex credential permission conflict**<br>`shared:fix-yandex-credential-permission-conflict` | Нет (opt-in) | `9.33.0` (versionCode: 127238) — experimental; Android API ≥ 26 | Removes only this APK's duplicate signature READ_CREDENTIALS declaration so a re-signed Yandex app can coexist with stock Yandex apps. Preserves permission requests and component protection. Does not restore cross-app SSO or the vendor signing identity. Experimental. |

</details>

<details>
<summary>Yandex Maps — ru.yandex.yandexmaps (5)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable Yandex Maps advert layers**<br>`ru.yandex.yandexmaps:disable-yandex-maps-advert-layers` | Нет (opt-in) | `31.1.5` (versionCode: 739740290) — experimental; Android API ≥ 26 | Enables three verified ordinary disable flags in Maps 31.1.5: advert layer, search ad icons and POI ad auction configuration. Preserves native layer setup and unrelated multiplexer branches. Does not cover every banner format or change subscription entitlements. Experimental. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `31.1.3` (versionCode: 739706910) — experimental<br>`31.1.5` (versionCode: 739740290) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `31.1.3` (versionCode: 739706910) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `31.1.3` (versionCode: 739706910) — experimental<br>`31.1.5` (versionCode: 739740290) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Fix Yandex credential permission conflict**<br>`shared:fix-yandex-credential-permission-conflict` | Нет (opt-in) | `31.1.5` (versionCode: 739740290) — experimental; Android API ≥ 26 | Removes only this APK's duplicate signature READ_CREDENTIALS declaration so a re-signed Yandex app can coexist with stock Yandex apps. Preserves permission requests and component protection. Does not restore cross-app SSO or the vendor signing identity. Experimental. |

</details>

<details>
<summary>Yandex Music — ru.yandex.music (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `2026.09.5 #167.1rur` (versionCode: 24026502) — experimental<br>`2026.11.3 #173.1rur` (versionCode: 24026582) — experimental; Android API ≥ 24 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `2026.09.5 #167.1rur` (versionCode: 24026502) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `2026.09.5 #167.1rur` (versionCode: 24026502) — experimental<br>`2026.11.3 #173.1rur` (versionCode: 24026582) — experimental; Android API ≥ 24 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Fix Yandex credential permission conflict**<br>`shared:fix-yandex-credential-permission-conflict` | Нет (opt-in) | `2026.11.3 #173.1rur` (versionCode: 24026582) — experimental; Android API ≥ 24 | Removes only this APK's duplicate signature READ_CREDENTIALS declaration so a re-signed Yandex app can coexist with stock Yandex apps. Preserves permission requests and component protection. Does not restore cross-app SSO or the vendor signing identity. Experimental. |

</details>

<details>
<summary>Yandex Pay — com.yandex.bank (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `0.243.0` (versionCode: 11920) — experimental<br>`0.248.2` (versionCode: 12255) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `0.243.0` (versionCode: 11920) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `0.243.0` (versionCode: 11920) — experimental<br>`0.248.2` (versionCode: 12255) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Fix Yandex credential permission conflict**<br>`shared:fix-yandex-credential-permission-conflict` | Нет (opt-in) | `0.248.2` (versionCode: 12255) — experimental; Android API ≥ 26 | Removes only this APK's duplicate signature READ_CREDENTIALS declaration so a re-signed Yandex app can coexist with stock Yandex apps. Preserves permission requests and component protection. Does not restore cross-app SSO or the vendor signing identity. Experimental. |

</details>

<details>
<summary>Yandex Rasp — ru.yandex.rasp (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `3.73.0` (versionCode: 35000063) — experimental<br>`3.75.0` (versionCode: 35000067) — experimental; Android API ≥ 24 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `3.73.0` (versionCode: 35000063) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `3.73.0` (versionCode: 35000063) — experimental<br>`3.75.0` (versionCode: 35000067) — experimental; Android API ≥ 24 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Fix Yandex credential permission conflict**<br>`shared:fix-yandex-credential-permission-conflict` | Нет (opt-in) | `3.75.0` (versionCode: 35000067) — experimental; Android API ≥ 24 | Removes only this APK's duplicate signature READ_CREDENTIALS declaration so a re-signed Yandex app can coexist with stock Yandex apps. Preserves permission requests and component protection. Does not restore cross-app SSO or the vendor signing identity. Experimental. |

</details>

<details>
<summary>Yandex Weather — ru.yandex.weatherplugin (5)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable Yandex Weather ads**<br>`ru.yandex.weatherplugin:disable-yandex-weather-ads` | Нет (opt-in) | `25.8.20` (versionCode: 250080020) — experimental; Android API ≥ 26<br>`26.11.32` (versionCode: 260110032) — experimental; Android API ≥ 26 | Uses the built-in ads-disabled flag in Weather 25.8.20, or the native-ad and web-map configuration gates in 26.11.32. Pins complete method fingerprints and preserves coroutine, callback and no-ad handling. Experimental; other Yandex apps are not covered. |
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `26.10.10` (versionCode: 260100010) — experimental<br>`25.8.20` (versionCode: 250080020) — experimental; Android API ≥ 26<br>`26.11.32` (versionCode: 260110032) — experimental; Android API ≥ 26 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `26.10.10` (versionCode: 260100010) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `26.10.10` (versionCode: 260100010) — experimental<br>`25.8.20` (versionCode: 250080020) — experimental; Android API ≥ 26<br>`26.11.32` (versionCode: 260110032) — experimental; Android API ≥ 26 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Fix Yandex credential permission conflict**<br>`shared:fix-yandex-credential-permission-conflict` | Нет (opt-in) | `25.8.20` (versionCode: 250080020) — experimental; Android API ≥ 26<br>`26.11.32` (versionCode: 260110032) — experimental; Android API ≥ 26 | Removes only this APK's duplicate signature READ_CREDENTIALS declaration so a re-signed Yandex app can coexist with stock Yandex apps. Preserves permission requests and component protection. Does not restore cross-app SSO or the vendor signing identity. Experimental. |

</details>

<details>
<summary>Zvuk — com.zvooq.openplay (4)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable analytics libraries**<br>`shared:disable-analytics-libraries` | Нет (opt-in) | `4.117.0rs` (versionCode: 511700129) — experimental<br>`4.121.0rs` (versionCode: 512100181) — experimental; Android API ≥ 28 | Disables analytics event submission for present SDKs while preserving initialization, deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled. |
| **Disable analytics manifest components**<br>`shared:disable-analytics-manifest-components` | Нет (opt-in) | `4.117.0rs` (versionCode: 511700129) — experimental | Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components. |
| **Disable AppsFlyer**<br>`shared:disable-appsflyer` | Нет (opt-in) | `4.117.0rs` (versionCode: 511700129) — experimental<br>`4.121.0rs` (versionCode: 512100181) — experimental; Android API ≥ 28 | Disables AppsFlyer attribution while preserving init and error callbacks. Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled. |
| **Mask app VPN interface checks**<br>`shared:mask-app-vpn-interface-checks` | Нет (opt-in) | `4.121.0rs` (versionCode: 512100181) — experimental; Android API ≥ 28 | Masks fingerprinted tunnel-name results in T-Bank 8.7.1, Beeline 5.52.5, Zvuk 4.121.0rs, 2GIS 7.32.0.641.22, Ozon 19.45.0 and Sberbank 17.15.0. Preserves interface enumeration, getters, exceptions and unrelated multiplexer branches. Fails on changed bytecode; experimental until device testing. |

</details>

<details>
<summary>Universal — universal (9)</summary>

| Патч / ID | Включён по умолчанию | Декларированные версии и versionCode | Назначение |
|---|---|---|---|
| **Disable Adjust**<br>`universal:disable-adjust` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Disables Adjust attribution manifest entry points. |
| **Disable Firebase telemetry**<br>`universal:disable-firebase-telemetry` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Disables Firebase analytics, Crashlytics and Performance collection flags in AndroidManifest.xml while preserving FCM push and DataTransport JobScheduler services. |
| **Disable Google Analytics**<br>`universal:disable-google-analytics` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Disables legacy Google Analytics manifest entry points. |
| **Disable RuStore metrics**<br>`universal:disable-rustore-metrics` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Disables RuStore metrics manifest entry points. |
| **Disable Sentry telemetry**<br>`universal:disable-sentry-telemetry` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Disables Sentry SDK auto-init, clears the DSN, and disables io.sentry.* manifest components. |
| **Spoof system proxy properties**<br>`universal:spoof-system-proxy-properties` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Makes System.getProperty("http.proxyHost") and the other JVM-level proxy property keys return null when the actual argument is proven. Preserves unrelated or unknown property reads and original call exceptions. |
| **Spoof USB debugging status**<br>`universal:spoof-usb-debugging-status` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Spoofs USB debugging and related developer settings through common Android APIs. |
| **Spoof VPN status**<br>`universal:spoof-vpn-status` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Masks TRANSPORT_VPN and NOT_VPN through typed runtime guards, plus proven legacy/type and tunnel-name comparisons. Excludes WebRTC, Chromium, WorkManager, ExoPlayer and Media3. Preserves other transports, DNS, routes, interface enumeration and callbacks. Native, reflective and server-side detection is not covered. |
| **Spoof VPN telemetry field**<br>`universal:spoof-vpn-telemetry-field` | Нет (opt-in) | Без ограничений в декларации; фактическая применимость не подтверждена | Guards proven VPN-key Map.put calls: only Boolean payloads become false. Also masks two verified boolean HTTP VPN headers. Preserves schema objects and unrelated fields; does not claim coverage of every serializer, native sender or server-side decision. |

</details>
<!-- PATCHES_END -->
