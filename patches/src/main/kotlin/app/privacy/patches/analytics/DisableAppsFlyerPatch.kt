package app.privacy.patches.analytics

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.classDefByOrNull
import app.morphe.patcher.patch.classDefForEach
import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.packageMetadata
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.privacy.patches.analytics.jl4ctuk.DISABLE_ANALYTICS_COMPATIBILITY
import app.shared.childrenNamed
import app.shared.disableComponentsByPrefix
import app.shared.removeChildren
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.util.ReferenceUtil
import org.w3c.dom.Element
import java.util.logging.Logger

private const val APPS_FLYER_LIB_CLASS = "Lcom/appsflyer/AppsFlyerLib;"
private const val CONTEXT_CLASS = "Landroid/content/Context;"
private const val STRING_CLASS = "Ljava/lang/String;"
private const val REQUEST_LISTENER_CLASS = "Lcom/appsflyer/attribution/AppsFlyerRequestListener;"

private val logger = Logger.getLogger("DisableAppsFlyer")

private fun disableAppsFlyerManifestEntries() {
    document("AndroidManifest.xml").use { document ->
        val manifest = document.documentElement
        val application = manifest.childrenNamed("application").single() as Element

        manifest.removeChildren(
            manifest.childrenNamed("uses-permission")
                .filter { it.getAttribute("android:name") == "com.appsflyer.referrer.INSTALL_PROVIDER" },
        )

        val disabledComponents = application.disableComponentsByPrefix("com.appsflyer.")
        logger.info("Disable AppsFlyer: disabled $disabledComponents manifest components.")
    }
}

private fun tryApplyAppsFlyer7StoppedState(): Boolean {
    val firstSpec = mapsAppsFlyer7Profile.first()
    val firstClass = classDefByOrNull(firstSpec.descriptor.substringBefore("->")) ?: return false
    val firstMethod = firstClass.methods.singleOrNull {
        ReferenceUtil.getMethodDescriptor(it) == firstSpec.descriptor
    } ?: return false

    val matchesAll = mapsAppsFlyer7Profile.all { spec ->
        val classDef = classDefByOrNull(spec.descriptor.substringBefore("->")) ?: return@all false
        val method = classDef.methods.singleOrNull {
            ReferenceUtil.getMethodDescriptor(it) == spec.descriptor
        } ?: return@all false
        try {
            method.verifyAppsFlyer7Fingerprint(spec)
            true
        } catch (_: PatchException) {
            false
        }
    }
    if (!matchesAll) return false

    val edit = firstMethod.prepareStoppedStateReturn(firstSpec)
    mutableClassDefBy(firstClass).methods.single {
        ReferenceUtil.getMethodDescriptor(it) == firstSpec.descriptor
    }.applyStoppedStateReturn(edit)
    logger.info(
        "AppsFlyer 7 (${packageMetadata.packageName}): forced stopped-state return; init/start/listener paths preserved",
    )
    return true
}

@Suppress("unused")
val disableAppsFlyerPatch = patch(
    name = "Disable AppsFlyer",
    description = "Disables AppsFlyer attribution while preserving init and error callbacks. " +
        "Leaves AndroidManifest.xml untouched when AppsFlyer is not bundled.",
    default = false,
) {
    compatibleWith(*DISABLE_ANALYTICS_COMPATIBILITY)

    execute {
        if (tryApplyAppsFlyer7StoppedState()) {
            disableAppsFlyerManifestEntries()
            return@execute
        }

        val startMethods = mutableListOf<MutableMethod>()
        var sdkFacadeFound = false
        classDefForEach { classDef ->
            if (classDef.type == APPS_FLYER_LIB_CLASS) sdkFacadeFound = true
            if (classDef.superclass != APPS_FLYER_LIB_CLASS) return@classDefForEach

            val candidates = classDef.methods.filter { method ->
                method.name == "start" &&
                    method.returnType == "V" &&
                    !AccessFlags.STATIC.isSet(method.accessFlags) &&
                    method.parameterTypes.size == 3 &&
                    method.parameterTypes[0].toString() == CONTEXT_CLASS &&
                    method.parameterTypes[1].toString() == STRING_CLASS &&
                    method.parameterTypes[2].toString() == REQUEST_LISTENER_CLASS &&
                    method.implementation != null
            }
            val mutableMethods = mutableClassDefBy(classDef).methods
            candidates.forEach { target ->
                startMethods += mutableMethods.first { method ->
                    method.name == target.name && method.parameterTypes == target.parameterTypes
                }
            }
        }

        if (!sdkFacadeFound && startMethods.isEmpty()) {
            logger.info("AppsFlyer: SDK not present — leaving manifest and DEX untouched")
            return@execute
        }

        when (startMethods.size) {
            0 -> {
                logger.warning(
                    "AppsFlyer facade is present without a matching v6 start() or fingerprinted v7 profile; skipping bytecode hook",
                )
            }
            1 -> {
                // Preserve listener completion instead of hanging callers waiting on AppsFlyerRequestListener.
                startMethods.single().addInstructions(
                    0,
                    """
                        if-eqz p3, :skip_callback
                        const/16 t0, 0x28
                        const-string t1, "AppsFlyer stopped"
                        invoke-interface { p3, t0, t1 }, $REQUEST_LISTENER_CLASS->onError(ILjava/lang/String;)V
                        :skip_callback
                        return-void
                    """.trimIndent(),
                )
                logger.info("AppsFlyer: disabled SDK start() choke point with listener error callback")
            }
            else -> throw PatchException(
                "Disable AppsFlyer: expected one start(Context, String, " +
                    "AppsFlyerRequestListener) implementation, found ${startMethods.size}",
            )
        }
        disableAppsFlyerManifestEntries()
    }
}
