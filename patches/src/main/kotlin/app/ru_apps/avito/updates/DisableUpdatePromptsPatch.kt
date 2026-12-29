// Ported from xob0t/morphe-patches (GPLv3), app/avito/patches/updates/DisableUpdatePromptsPatch.kt.
package app.ru_apps.avito.updates

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.getInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.smali.ExternalLabel
import app.ru_apps.avito.Constants.COMPATIBILITY_AVITO
import app.ru_apps.avito.settings.MorpheSettingsRegistry
import app.ru_apps.avito.settings.morpheSettingsPatch

private const val MORPHE_SETTINGS_CLASS = "Lapp/avito/morphe/MorpheSettings;"
private const val SETTING_KEY = "avito_disable_updates"

@Suppress("unused")
val disableUpdatePromptsPatch = patch(
    name = "Disable update prompts",
    description = "Prevents Avito's force-update screen opener from launching update screens. " +
        "Toggleable in Настройки Morphe.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_AVITO)
    dependsOn(morpheSettingsPatch)

    execute {
        MorpheSettingsRegistry.addSwitch(
            key = SETTING_KEY,
            title = "Отключить обновления",
            summary = "Не показывать экраны принудительного обновления",
            default = true,
            section = MorpheSettingsRegistry.Section.APP,
            order = 20,
        )

        val method = ForceUpdateOpenFingerprint.method
        // Use Morphe 2.8+ temporary registers so p0/p1 are never clobbered on methods with < 2 locals.
        method.addInstructions(
            0,
            """
                const-string t0, "$SETTING_KEY"
                const/4 t1, 0x1
                invoke-static { t0, t1 }, $MORPHE_SETTINGS_CLASS->isEnabled(Ljava/lang/String;Z)Z
                move-result t0
                if-eqz t0, :stock
                return-void
            """.trimIndent(),
            ExternalLabel("stock", method.getInstruction(0)),
        )
    }
}
