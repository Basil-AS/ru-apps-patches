# VPN: подход AppPrism и границы патчей

Профиль уменьшает доступные приложению **локальные** признаки VPN. Статус остаётся **экспериментальным**: успешная сборка и проверка DEX не подтверждают запуск, вход в аккаунт или отсутствие серверного ограничения по IP/ASN. Результаты по версиям публикуются в [beta-status.md](beta-status.md).

## Удалённые небезопасные универсальные патчи

Начиная с **`2.0.0-beta.1`** удалены 6 глобальных универсальных патчей без доказанного потока `source → sink`, которые ломали сеть, системные API или создавали ложное чувство защиты:

- `SpoofDefaultProxyAndDnsPatch` (глобальная очистка DNS/proxy)
- `SpoofInstalledVpnAppsPatch` (подавление `queryIntentServices` по соседней строке)
- `SpoofNetworkInterfaceMtuPatch` (подмена MTU для всех интерфейсов)
- `SpoofEmulatorStatusPatch` (широкие перехваты системных файлов/свойств)
- `SpoofInstallSourcePatch` (подмена источника установки)
- `DisableFreeRaspPatch` (ненадёжное отключение RASP)

## Общий слой `NetworkCapabilities` (`Spoof VPN status`)

Патч перенаправляет прямые вызовы `hasTransport` и `hasCapability` в runtime-helper [`VpnMask.java`](../../extensions/privacy/src/main/java/app/privacy/morphe/VpnMask.java). Классы `app.privacy.morphe.*`, `org.webrtc.*`, `org.chromium.*`, `androidx.work.*`, `com.google.android.exoplayer2.*` и `androidx.media3.*` исключены из всех перехватов.

| Исходная проверка | Поведение `VpnMask` |
|---|---|
| `hasTransport(TRANSPORT_VPN)` (`4`) | `false` |
| `hasTransport(TRANSPORT_WIFI)` (`1`), если VPN активен и не сообщены WIFI/CELLULAR/ETHERNET | `true` (предотвращает ложный статус offline на VPN-only сетях) |
| `hasCapability(NET_CAPABILITY_NOT_VPN)` (`15`) | `true` |
| Другие transport / capability | Исходный ответ Android |
| `null`-receiver или исключение платформы | Исходное исключение |

Также `VpnInstructionFlow` поддерживает `Lkotlin/text/StringsKt;` (`equals`, `startsWith`, `contains`) и безопасное прохождение через немодифицирующие проверки `if-eqz` / `if-nez`.

## Телеметрия и точечные проверки интерфейсов

- **`Spoof VPN telemetry field`:** перехватывает `Map.put` с точным ключом VPN-флага и заменяет значение на `Boolean.FALSE` **только** если передан тип `Boolean`. Схемы, строки, числа и `null` сохраняются.
- **`Mask app VPN interface checks`:** точечная обработка проверенных по каноническому отпечатку методов для **6 приложений**:
  1. **Т-Банк** `8.7.1 / 13463` (`tun`, `tap`, `ppp`, `pptp`, `ipsec`)
  2. **Билайн** `5.52.5 / 4419` (`tun`, `utun`, `tap`, `ppp`, `ipsec`)
  3. **Звук** `4.121.0rs / 512100181` (AppsFlyer `tun0`)
  4. **2ГИС** `7.32.0.641.22 / 282010641` (собственный predicate + AppsFlyer comparator)
  5. **Ozon** `19.45.0 / 2733` (AppsFlyer comparator `tun0`)
  6. **СберБанк** `17.15.0 / 2026062517` (`getByName("tun0") → isUp()`)
- **`Mask Ozon scoped interface telemetry`:** для Ozon и Ozon Банк `19.45.0` заменяет только поле `scoped` заголовка `x-ad-params` на штатное представление пустого списка; DNS, proxy и перечисление интерфейсов не трогаются.

Подробные исторические исследования и канонические отпечатки сохранены в теге `v1.5.0-beta.3` (см. [`research/README.md`](../../research/README.md)).

## Как проверяется

- JVM-тесты (`./gradlew :patches:test`) проверяют настоящий `VpnMask.java` (включая VPN-only fallback, VPN+cellular, offline, сохранение исключений) и `VpnStatusPatchTest.kt` (`if-eqz`, `Kotlin StringsKt`, исключение WebRTC).
- Патчи внутри APK **не защищают** от серверного определения VPN по IP/ASN или репутации адреса.
