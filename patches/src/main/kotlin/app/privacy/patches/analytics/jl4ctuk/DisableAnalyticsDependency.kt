// Ported from Jl4cTuk/morphe-patches (GPLv3), app/template/patches/all/analytics/DisableAnalyticsDependency.kt.
package app.privacy.patches.analytics.jl4ctuk

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.classDefForEach
import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.mutableClassDefByOrNull
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.shared.*
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.iface.Method
import org.w3c.dom.Element
import java.util.logging.Logger

private val logger = Logger.getLogger("DisableAnalytics")

/** Exact app targets for the shared privacy patches; SDK contracts are also checked at patch time. */
internal val LEGACY_ANALYTICS_MANIFEST_COMPATIBILITY = arrayOf(
    Compatibility(
        packageName = "ru.ozon.fintech.finance", name = "Ozon Bank",
        targets = listOf(
            AppTarget(isExperimental = true, version = "19.37.0", versionCode = 16030352),
            AppTarget(isExperimental = true, version = "19.31.0", versionCode = 16030335),
        ),
    ),
    Compatibility(
        packageName = "com.vk.vkvideo", name = "VK Video",
        targets = listOf(
            AppTarget(isExperimental = true, version = "1.165"),
            AppTarget(isExperimental = true, version = "1.163"),
        ),
    ),
    Compatibility(
        packageName = "ru.rutube.app", name = "RuTube",
        targets = listOf(
            AppTarget(isExperimental = true, version = "31.17.2-rustore"),
            AppTarget(isExperimental = true, version = "31.14.2-rustore"),
        ),
    ),
    Compatibility(
        packageName = "ru.vk.store", name = "RuStore",
        targets = listOf(
            AppTarget(isExperimental = true, version = "1.111.0.3", versionCode = 1111003),
            AppTarget(isExperimental = true, version = "1.108.0.2", versionCode = 1108002),
        ),
    ),
    Compatibility(
        packageName = "ru.yandex.music",
        name = "Yandex Music",
        targets = listOf(AppTarget(isExperimental = true, version = "2026.09.5 #167.1rur", versionCode = 24026502)),
    ),
    Compatibility(
        packageName = "ru.yandex.yandexmaps",
        name = "Yandex Maps",
        targets = listOf(AppTarget(isExperimental = true, version = "31.1.3", versionCode = 739706910)),
    ),
    Compatibility(
        packageName = "ru.yandex.taxi",
        name = "Yandex Go",
        targets = listOf(AppTarget(isExperimental = true, version = "5.98.0", versionCode = 30128554)),
    ),
    Compatibility(
        packageName = "ru.yandex.rasp",
        name = "Yandex Rasp",
        targets = listOf(AppTarget(isExperimental = true, version = "3.73.0", versionCode = 35000063)),
    ),
    Compatibility(
        packageName = "ru.yandex.weatherplugin",
        name = "Yandex Weather",
        targets = listOf(AppTarget(isExperimental = true, version = "26.10.10", versionCode = 260100010)),
    ),
    Compatibility(
        packageName = "com.yandex.bank",
        name = "Yandex Pay",
        targets = listOf(AppTarget(isExperimental = true, version = "0.243.0", versionCode = 11920)),
    ),
    Compatibility(
        packageName = "ru.sberbankmobile",
        name = "Sberbank",
        targets = listOf(AppTarget(isExperimental = true, version = "17.13.0", versionCode = 2026062316)),
    ),
    Compatibility(
        packageName = "ru.alfabank.mobile.android",
        name = "Alfa-Bank",
        targets = listOf(AppTarget(isExperimental = true, version = "12.60.07", versionCode = 2042600700)),
    ),
    Compatibility(
        packageName = "ru.vtb24.mobilebanking.android",
        name = "VTB Online",
        targets = listOf(AppTarget(isExperimental = true, version = "20.18.1.3", versionCode = 2090141585)),
    ),
    Compatibility(
        packageName = "ru.nspk.mirpay",
        name = "Mir Pay",
        targets = listOf(AppTarget(isExperimental = true, version = "1.64.5.350", versionCode = 405)),
    ),
    Compatibility(
        packageName = "ru.dublgis.dgismobile",
        name = "2GIS",
        targets = listOf(AppTarget(isExperimental = true, version = "7.29.1.632.4", versionCode = 282010632)),
    ),
    Compatibility(
        packageName = "com.zvooq.openplay",
        name = "Zvuk",
        targets = listOf(AppTarget(isExperimental = true, version = "4.117.0rs", versionCode = 511700129)),
    ),
    Compatibility(
        packageName = "ru.oneme.app",
        name = "MAX",
        targets = listOf(AppTarget(isExperimental = true, version = "26.35.0", versionCode = 6861)),
    ),
    Compatibility(
        packageName = "ru.rostel",
        name = "Gosuslugi",
        targets = listOf(AppTarget(isExperimental = true, version = "27.1.0.9876-rustore", versionCode = 9876)),
    ),
    Compatibility(
        packageName = "ru.ozon.app.android",
        name = "Ozon",
        targets = listOf(AppTarget(isExperimental = true, version = "19.38.0", versionCode = 2721)),
    ),
    Compatibility(
        packageName = "com.wildberries.ru",
        name = "Wildberries",
        targets = listOf(AppTarget(isExperimental = true, version = "7.8.3002-rustore", versionCode = 61085)),
    ),
    Compatibility(
        packageName = "com.avito.android",
        name = "Avito",
        targets = listOf(AppTarget(isExperimental = true, version = "234.5", versionCode = 3561)),
    ),
    Compatibility(
        packageName = "ru.aliexpress.buyer",
        name = "AliExpress",
        targets = listOf(AppTarget(isExperimental = true, version = "8.89.1.3597464", versionCode = 844)),
    ),
    Compatibility(
        packageName = "ru.perekrestok.app",
        name = "Perekrestok",
        targets = listOf(AppTarget(isExperimental = true, version = "3.99.0", versionCode = 4128)),
    ),
    Compatibility(
        packageName = "com.punicapp.whoosh",
        name = "Whoosh",
        targets = listOf(AppTarget(isExperimental = true, version = "4.0.0", versionCode = 418060)),
    ),
    Compatibility(
        packageName = "com.idamob.tinkoff.android",
        name = "T-Bank",
        targets = listOf(AppTarget(isExperimental = true, version = "8.4.2", versionCode = 13282)),
    ),
    Compatibility(
        packageName = "ru.yandex.mail",
        name = "Yandex Mail",
        targets = listOf(AppTarget(isExperimental = true, version = "9.30.1", versionCode = 125935)),
    ),
    Compatibility(
        packageName = "ru.beeline.services",
        name = "Beeline",
        targets = listOf(AppTarget(isExperimental = true, version = "5.48.5", versionCode = 4391)),
    ),
    Compatibility(
        packageName = "ru.mts.mymts",
        name = "MTS",
        targets = listOf(AppTarget(isExperimental = true, version = "6.77", versionCode = 150770030)),
    ),
    Compatibility(
        packageName = "ru.megafon.mlk",
        name = "MegaFon",
        targets = listOf(AppTarget(isExperimental = true, version = "4.69.0", versionCode = 42400548)),
    ),
)

// New targets belong here only after both bytecode privacy patches have been
// applied to those exact APK versions. This does not claim installation/runtime
// success, and does not expand the optional manifest-components patch.
private val BETA_PRIVACY_TARGETS = mapOf(
    "com.avito.android" to AppTarget(isExperimental = true, version = "238.5", versionCode = 3653, minSdk = 28),
    "com.idamob.tinkoff.android" to AppTarget(isExperimental = true, version = "8.7.1", versionCode = 13463, minSdk = 29),
    "com.punicapp.whoosh" to AppTarget(isExperimental = true, version = "4.3.0", versionCode = 428360, minSdk = 26),
    "com.vk.vkvideo" to AppTarget(isExperimental = true, version = "2.0", versionCode = 57450, minSdk = 28),
    "com.yandex.bank" to AppTarget(isExperimental = true, version = "0.248.2", versionCode = 12255, minSdk = 26),
    "com.zvooq.openplay" to AppTarget(isExperimental = true, version = "4.121.0rs", versionCode = 512100181, minSdk = 28),
    "ru.alfabank.mobile.android" to AppTarget(isExperimental = true, version = "12.63.37", versionCode = 2042633700, minSdk = 28),
    "ru.aliexpress.buyer" to AppTarget(isExperimental = true, version = "8.93.5.3726643", versionCode = 855, minSdk = 26),
    "ru.beeline.services" to AppTarget(isExperimental = true, version = "5.52.5", versionCode = 4419, minSdk = 26),
    "com.wildberries.ru" to AppTarget(isExperimental = true, version = "7.9.1000-rustore", versionCode = 61101, minSdk = 26),
)

// December APK corpus: exact build identities; all targets remain experimental.
private val CORPUS_PRIVACY_TARGETS = mapOf(
    "ru.dublgis.dgismobile" to listOf(
        AppTarget(isExperimental = true, version = "7.32.0.641.22", versionCode = 282010641, minSdk = 28),
    ),
    "ru.megafon.mlk" to listOf(
        AppTarget(isExperimental = true, version = "4.71.0", versionCode = 42400552, minSdk = 23),
    ),
    "ru.mts.mymts" to listOf(
        AppTarget(isExperimental = true, version = "6.81", versionCode = 150810035, minSdk = 24),
    ),
    "ru.nspk.mirpay" to listOf(
        AppTarget(isExperimental = true, version = "1.66.5.350", versionCode = 415, minSdk = 24),
    ),
    "ru.ozon.app.android" to listOf(
        AppTarget(isExperimental = true, version = "19.45.0", versionCode = 2733, minSdk = 26),
    ),
    "ru.ozon.fintech.finance" to listOf(
        AppTarget(isExperimental = true, version = "19.45.0", versionCode = 16030356, minSdk = 26),
    ),
    "ru.rostel" to listOf(
        AppTarget(isExperimental = true, version = "28.0.1.9934-rustore", versionCode = 9934, minSdk = 26),
    ),
    "ru.sberbankmobile" to listOf(
        AppTarget(isExperimental = true, version = "17.15.0", versionCode = 2026062517, minSdk = 26),
    ),
    "ru.vtb24.mobilebanking.android" to listOf(
        AppTarget(isExperimental = true, version = "20.22.0.3", versionCode = 2090141620, minSdk = 26),
    ),
    "ru.yandex.mail" to listOf(
        AppTarget(isExperimental = true, version = "9.33.0", versionCode = 127238, minSdk = 26),
    ),
    "ru.yandex.music" to listOf(
        AppTarget(isExperimental = true, version = "2026.11.3 #173.1rur", versionCode = 24026582, minSdk = 24),
    ),
    "ru.yandex.rasp" to listOf(
        AppTarget(isExperimental = true, version = "3.75.0", versionCode = 35000067, minSdk = 24),
    ),
    "ru.yandex.taxi" to listOf(
        AppTarget(isExperimental = true, version = "5.98.6", versionCode = 30128766, minSdk = 29),
    ),
    "ru.yandex.weatherplugin" to listOf(
        AppTarget(isExperimental = true, version = "25.8.20", versionCode = 250080020, minSdk = 26),
        AppTarget(isExperimental = true, version = "26.11.32", versionCode = 260110032, minSdk = 26),
    ),
    "ru.yandex.yandexmaps" to listOf(
        AppTarget(isExperimental = true, version = "31.1.5", versionCode = 739740290, minSdk = 26),
    ),
)

internal val DISABLE_ANALYTICS_COMPATIBILITY = LEGACY_ANALYTICS_MANIFEST_COMPATIBILITY.map { legacy ->
    Compatibility(
        packageName = requireNotNull(legacy.packageName),
        name = requireNotNull(legacy.name),
        targets = legacy.targets + listOfNotNull(BETA_PRIVACY_TARGETS[legacy.packageName]) +
            CORPUS_PRIVACY_TARGETS[legacy.packageName].orEmpty(),
    )
}.toTypedArray()

private const val APP_METRICA_API_CLASS = "Lio/appmetrica/analytics/AppMetrica;"
private const val APP_METRICA_CONFIG_CLASS = "Lio/appmetrica/analytics/AppMetricaConfig;"
private const val APP_METRICA_REPORTER_CONFIG_CLASS = "Lio/appmetrica/analytics/ReporterConfig;"
private const val APP_METRICA_LIBRARY_ADAPTER_CLASS =
    "Lio/appmetrica/analytics/AppMetricaLibraryAdapter;"
private const val APP_METRICA_MODULES_FACADE_CLASS =
    "Lio/appmetrica/analytics/ModulesFacade;"
private const val APP_METRICA_PACKAGE_PREFIX = "Lio/appmetrica/analytics/"
private const val APP_METRICA_IMPL_PREFIX = "Lio/appmetrica/analytics/impl/"
private const val MY_TRACKER_API_CLASS = "Lcom/my/tracker/MyTracker;"

private val legacyYandexMetricaFacadeClasses = listOf(
    "Lcom/yandex/metrica/YandexMetrica;",
    "Lcom/yandex/metrica/AppMetricaJsInterface;",
    "Lcom/yandex/metrica/AppMetricaInitializerJsInterface;",
)

private data class MethodSignature(
    val name: String,
    val parameters: List<String>,
)

private fun Method.signature() = MethodSignature(
    name,
    parameterTypes.map(CharSequence::toString),
)

private fun Method.isPublicVoidImplementation() =
    returnType == "V" &&
        !name.startsWith("<") &&
        implementation != null &&
        AccessFlags.PUBLIC.isSet(accessFlags)

private fun MutableMethod.disable() {
    addInstructions(0, "return-void")
}

// Keep initialization, deeplinks (reportAppOpen), callbacks and configuration APIs working.
internal fun Method.isTelemetryProducer() =
    (name.startsWith("report") && name != "reportAppOpen") || name == "sendEventsBuffer"

private val appMetricaFacadeClasses = setOf(
    APP_METRICA_API_CLASS,
    APP_METRICA_LIBRARY_ADAPTER_CLASS,
    APP_METRICA_MODULES_FACADE_CLASS,
)

private val appMetricaReporterRequirements = setOf(
    MethodSignature("reportEvent", listOf("Ljava/lang/String;")),
    MethodSignature(
        "reportEvent",
        listOf("Ljava/lang/String;", "Ljava/util/Map;"),
    ),
    MethodSignature(
        "reportError",
        listOf("Ljava/lang/String;", "Ljava/lang/Throwable;"),
    ),
    MethodSignature("sendEventsBuffer", emptyList()),
    MethodSignature("setDataSendingEnabled", listOf("Z")),
)

@Suppress("unused")
val disableAnalyticsManifestPatch = patch(
    name = "Disable analytics manifest components",
    description = "Optional removal of tracking entry points. Preserves AppMetrica, Firebase Sessions, and MoEngage FCM push components.",
    default = false,
) {
    compatibleWith(*LEGACY_ANALYTICS_MANIFEST_COMPATIBILITY)

    execute {
        document("AndroidManifest.xml").use { document ->
            val manifest = document.documentElement
            val application = manifest.childrenNamed("application").single() as Element

            mapOf(
                "io.appmetrica.analytics.auto_tracking_enabled" to "false",
                "io.appmetrica.analytics.location_tracking_enabled" to "false",
            ).forEach { (name, value) -> application.setApplicationMetaData(name, value) }
            application.disableFirebaseAnalyticsCollection()

            val myTrackerFound = application.disableComponentsWhere {
                it.startsWith("com.my.tracker.") ||
                    it.startsWith("ru.mail.mytracker.") ||
                    it.contains(".mytracker.", ignoreCase = true)
            } > 0
            logger.info("MyTracker: ${if (myTrackerFound) "patched" else "not found"}")

            val googleAnalyticsFound = application.disableComponentsByPrefix(
                "com.google.android.gms.analytics.",
                "com.google.android.gms.tagmanager.",
            ) > 0
            logger.info(
                "Google Analytics: ${if (googleAnalyticsFound) "patched" else "not found"}",
            )

            application.setApplicationMetaData("io.sentry.auto-init", "false")
            application.setApplicationMetaData("io.sentry.dsn", "")
            val sentryFound = application.disableComponentsWhere { it.startsWith("io.sentry.") } > 0
            logger.info("Sentry: ${if (sentryFound) "patched" else "not found"}")

            manifest.removeChildren(
                manifest.childrenNamed("uses-permission")
                    .filter { it.getAttribute("android:name").startsWith("com.adjust.") },
            )
            val adjustFound = application.disableComponentsByPrefix("com.adjust.") > 0
            logger.info("Adjust: ${if (adjustFound) "patched" else "not found"}")

            manifest.removeChildren(
                manifest.childrenNamed("uses-permission")
                    .filter {
                        it.getAttribute("android:name") ==
                            "com.appsflyer.referrer.INSTALL_PROVIDER"
                    },
            )
            val appsFlyerFound = application.disableComponentsByPrefix("com.appsflyer.") > 0
            logger.info("AppsFlyer: ${if (appsFlyerFound) "patched" else "not found"}")

            application.setApplicationMetaData("com.facebook.sdk.AutoLogAppEventsEnabled", "false")
            application.setApplicationMetaData(
                "com.facebook.sdk.AdvertiserIDCollectionEnabled",
                "false",
            )
            val fbEvents = application.disableComponentsByPrefix("com.facebook.appevents.")
            val fbAnalytics = application.disableComponentsByPrefix("com.facebook.analytics.")
            logger.info("Facebook: ${if (fbEvents + fbAnalytics > 0) "patched" else "not found"}")

            application.setApplicationMetaData(
                "com_moengage_core_file_based_initialisation_enabled",
                "false",
            )
            application.setApplicationMetaData(
                "com_moengage_core_background_data_sync_enabled",
                "false",
            )
            application.setApplicationMetaData("com_moengage_core_carrier_tracking_enabled", "false")
            application.setApplicationMetaData(
                "com_moengage_core_device_attribute_tracking_enabled",
                "false",
            )
            application.setApplicationMetaData(
                "com_moengage_core_user_registration_enabled",
                "false",
            )
            // Preserve com_moengage_fcm_registration_enabled and MoEngage components for FCM push delivery.

            val comScoreFound = application.disableComponentsByPrefix("com.comscore.") > 0
            logger.info("comScore: ${if (comScoreFound) "patched" else "not found"}")

            val amplitudeFound = application.disableComponentsByPrefix("com.amplitude.") > 0
            logger.info("Amplitude: ${if (amplitudeFound) "patched" else "not found"}")

            val mixpanelFound = application.disableComponentsByPrefix("com.mixpanel.") > 0
            logger.info("Mixpanel: ${if (mixpanelFound) "patched" else "not found"}")
        }
    }
}

@Suppress("unused")
val disableAnalyticsDependency = patch(
    name = "Disable analytics libraries",
    description = "Disables analytics event submission for present SDKs while preserving initialization, " +
        "deeplinks (reportAppOpen), callbacks and push metadata. Leaves AndroidManifest.xml untouched when no target SDK is bundled.",
    default = false,
) {
    compatibleWith(*DISABLE_ANALYTICS_COMPATIBILITY)

    execute {
        val classHierarchy = mutableMapOf<String, String?>()
        val reporterCandidates = mutableMapOf<String, Boolean>()
        val patchedFacadeCounts = mutableMapOf<String, Int>()
        var appMetricaPresent = false
        var patchedMyTrackerMethods = 0

        if (mutableClassDefByOrNull(APP_METRICA_API_CLASS) != null) {
            appMetricaPresent = true
            val configurations = listOfNotNull(
                mutableClassDefByOrNull(APP_METRICA_CONFIG_CLASS),
                mutableClassDefByOrNull(APP_METRICA_REPORTER_CONFIG_CLASS),
            )
            configurations.forEach { configClass ->
                val field = configClass.fields.singleOrNull {
                    it.name == "dataSendingEnabled" && it.type == "Ljava/lang/Boolean;" &&
                        !AccessFlags.STATIC.isSet(it.accessFlags)
                }
                if (field == null) {
                    logger.warning("${configClass.type}: dataSendingEnabled field missing (likely stripped by R8), skipping constructor gate")
                    return@forEach
                }
                val constructors = configClass.methods.filter { it.name == "<init>" && it.implementation != null }
                var exits = 0
                constructors.forEach { ctor ->
                    try {
                        exits += ctor.disableSendingBeforeConstructorReturns()
                    } catch (ex: PatchException) {
                        logger.warning("${configClass.type}-><init>: skipped unsafe constructor (${ex.message})")
                    }
                }
                logger.info("${field.definingClass}: forced sending off at $exits constructor exits")
            }
        }

        classDefForEach { classDef ->
            classHierarchy[classDef.type] = classDef.superclass

            if (classDef.type in appMetricaFacadeClasses) {
                appMetricaPresent = true
                val methods = mutableClassDefBy(classDef).methods
                    .filter(Method::isPublicVoidImplementation)
                var patchedMethods = 0
                methods.forEach { method ->
                    when {
                        classDef.type == APP_METRICA_API_CLASS && method.name == "activate" -> Unit
                        classDef.type == APP_METRICA_API_CLASS &&
                            method.signature() == MethodSignature("setDataSendingEnabled", listOf("Z")) -> {
                            method.forceBooleanArgumentFalse()
                            patchedMethods++
                        }
                        method.isTelemetryProducer() -> {
                            method.disable()
                            patchedMethods++
                        }
                    }
                }
                if (patchedMethods > 0) {
                    patchedFacadeCounts[classDef.type] = patchedMethods
                }
            }

            if (classDef.type == MY_TRACKER_API_CLASS) {
                // Preserve MyTracker.initTracker so singleton/deeplink/callback contracts remain valid.
                val methods = mutableClassDefBy(classDef).methods
                    .filter(Method::isPublicVoidImplementation)
                val telemetryMethods = methods.filter {
                    it.name.startsWith("track") || it.name == "flush"
                }
                telemetryMethods.forEach(MutableMethod::disable)
                patchedMyTrackerMethods = telemetryMethods.size
            }

            if (
                classDef.type.startsWith(APP_METRICA_IMPL_PREFIX) &&
                classDef.methods
                    .filter { it.implementation != null }
                    .mapTo(mutableSetOf()) { it.signature() }
                    .containsAll(appMetricaReporterRequirements)
            ) {
                reporterCandidates[classDef.type] =
                    AccessFlags.ABSTRACT.isSet(classDef.accessFlags)
            }
        }

        var patchedReporterMethods = 0
        var reporterTypeCount = 0
        if (reporterCandidates.isNotEmpty()) {
            appMetricaPresent = true
            val reporterTypes = reporterCandidates.keys.toMutableSet()
            while (true) {
                // Restrict hierarchy traversal strictly to AppMetrica's own namespace.
                val descendants = classHierarchy
                    .filter { (type, parent) ->
                        parent in reporterTypes && type.startsWith(APP_METRICA_PACKAGE_PREFIX)
                    }
                    .keys - reporterTypes
                if (!reporterTypes.addAll(descendants)) break
            }
            logger.info(
                "AppMetrica reporter hierarchy: ${reporterCandidates.size} matching roots, " +
                    "${reporterTypes.size} covered classes",
            )

            reporterTypes.forEach { reporterType ->
                val methods = mutableClassDefBy(reporterType).methods.filter(Method::isPublicVoidImplementation)
                methods.forEach { method ->
                    when {
                        method.signature() == MethodSignature("setDataSendingEnabled", listOf("Z")) -> {
                            method.forceBooleanArgumentFalse()
                            patchedReporterMethods++
                        }
                        method.isTelemetryProducer() -> {
                            method.disable()
                            patchedReporterMethods++
                        }
                    }
                }
            }
            reporterTypeCount = reporterTypes.size
        }

        val firebaseAnalyticsMethods = FirebaseAnalyticsCollectionFingerprint
            .matchAll(0..1)
            .map { it.method }
        firebaseAnalyticsMethods.forEach { it.forceBooleanArgumentFalse() }

        val crashlyticsMethods = FirebaseCrashlyticsCollectionFingerprint
            .matchAll(0..1)
            .map { it.method }
        crashlyticsMethods.forEach(MutableMethod::disable)

        val crashlyticsBoxedMethods = FirebaseCrashlyticsCollectionBoxedFingerprint
            .matchAll(0..1)
            .map { it.method }
        crashlyticsBoxedMethods.forEach(MutableMethod::disable)

        val crashlyticsSendUnsentReportsMethods = FirebaseCrashlyticsSendUnsentReportsFingerprint
            .matchAll(0..1)
            .map { it.method }
        crashlyticsSendUnsentReportsMethods.forEach(MutableMethod::disable)

        val performanceMethods = FirebasePerformanceCollectionFingerprint
            .matchAll(0..1)
            .map { it.method }
        performanceMethods.forEach(MutableMethod::disable)

        val performanceBoxedMethods = FirebasePerformanceCollectionBoxedFingerprint
            .matchAll(0..1)
            .map { it.method }
        performanceBoxedMethods.forEach(MutableMethod::disable)

        val firebasePresent = (
            firebaseAnalyticsMethods.size +
                crashlyticsMethods.size +
                crashlyticsBoxedMethods.size +
                crashlyticsSendUnsentReportsMethods.size +
                performanceMethods.size +
                performanceBoxedMethods.size
            ) > 0

        var patchedLegacyMetricaMethods = 0
        legacyYandexMetricaFacadeClasses.forEach { classType ->
            mutableClassDefByOrNull(classType)?.methods
                ?.filter { method ->
                    !method.name.startsWith("<") &&
                        method.returnType == "V" &&
                        method.implementation != null &&
                        method.isTelemetryProducer()
                }
                ?.forEach { method ->
                    method.disable()
                    patchedLegacyMetricaMethods++
                }
        }

        // Only open/edit AndroidManifest.xml when a supported SDK was actually found.
        if (appMetricaPresent || firebasePresent) {
            document("AndroidManifest.xml").use { document ->
                val application = document.documentElement.childrenNamed("application").single() as Element
                if (appMetricaPresent) {
                    mapOf(
                        "io.appmetrica.analytics.auto_tracking_enabled" to "false",
                        "io.appmetrica.analytics.location_tracking_enabled" to "false",
                    ).forEach { (name, value) -> application.setApplicationMetaData(name, value) }
                }
                if (firebasePresent) {
                    application.disableFirebaseAnalyticsCollection()
                }
            }
        }

        logger.info(
            "AppMetrica: patched ${patchedFacadeCounts.values.sum()} facade and " +
                "$patchedReporterMethods reporter methods across $reporterTypeCount reporter classes",
        )
        logger.info("MyTracker: patched $patchedMyTrackerMethods telemetry methods (initTracker preserved)")
        logger.info("Legacy Yandex Metrica facades: patched $patchedLegacyMetricaMethods methods")
        logger.info(
            "Firebase collection controls: patched " +
                "${firebaseAnalyticsMethods.size + crashlyticsMethods.size + crashlyticsBoxedMethods.size + crashlyticsSendUnsentReportsMethods.size + performanceMethods.size + performanceBoxedMethods.size} methods",
        )
    }
}
