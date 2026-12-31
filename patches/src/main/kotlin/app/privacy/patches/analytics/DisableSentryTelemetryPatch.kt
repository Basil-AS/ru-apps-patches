// Ported from xob0t/morphe-patches (GPLv3), app/privacy/patches/analytics/DisableSentryTelemetryPatch.kt.
package app.privacy.patches.analytics

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch
import app.shared.childrenNamed
import app.shared.disableComponentsWhere
import app.shared.setApplicationMetaData
import org.w3c.dom.Element

@Suppress("unused")
val disableSentryTelemetryPatch = patch(
    name = "Disable Sentry telemetry",
    description = "Disables Sentry SDK auto-init, clears the DSN, and disables io.sentry.* manifest components.",
    default = false,
) {
    execute {
        document("AndroidManifest.xml").use { document ->
            val application = document.documentElement.childrenNamed("application").single() as Element

            application.setApplicationMetaData("io.sentry.auto-init", "false")
            application.setApplicationMetaData("io.sentry.dsn", "")

            val disabledComponents = application.disableComponentsWhere { name ->
                name.startsWith("io.sentry.")
            }

            println("Disable Sentry telemetry: disabled $disabledComponents manifest components.")
        }
    }
}
