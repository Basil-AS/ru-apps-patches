// Ported from xob0t/morphe-patches (GPLv3), app/privacy/patches/analytics/DisableFirebaseTelemetryPatch.kt.
package app.privacy.patches.analytics

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.shared.childrenNamed
import app.shared.disableFirebaseAnalyticsCollection
import org.w3c.dom.Element

@Suppress("unused")
val disableFirebaseTelemetryPatch = patch(
    name = "Disable Firebase telemetry",
    description = "Disables Firebase analytics, Crashlytics and Performance collection flags in " +
        "AndroidManifest.xml while preserving FCM push and DataTransport JobScheduler services.",
    default = false,
) {
    execute {
        document("AndroidManifest.xml").use { document ->
            val application = document.documentElement.childrenNamed("application").single() as Element
            application.disableFirebaseAnalyticsCollection()
        }
    }
}
