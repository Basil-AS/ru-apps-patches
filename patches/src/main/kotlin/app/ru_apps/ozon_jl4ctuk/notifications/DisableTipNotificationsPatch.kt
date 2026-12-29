// Ported from Jl4cTuk/morphe-patches (GPLv3), app/template/patches/ozon/notifications/DisableTipNotificationsPatch.kt.
package app.ru_apps.ozon_jl4ctuk.notifications

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.ru_apps.ozon_jl4ctuk.shared.Constants.COMPATIBILITY_OZON_CURRENT

@Suppress("unused")
val disableTipNotificationsPatch = patch(
    name = "Disable tip notifications",
    description = "Suppresses Ozon push notifications asking the user to leave a pickup-point tip.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_OZON_CURRENT)

    execute {
        val method = OzonPushServiceDelegateFingerprint.method
        val paramIndex = method.parameterTypes.indexOfFirst {
            it.toString() == "Lru/ozon/push/sdk/external/service/RemoteMessage;"
        }
        if (paramIndex < 0) {
            throw PatchException("Disable tip notifications: RemoteMessage parameter not found")
        }
        val msgParam = "p${paramIndex + 1}"
        // Insert at index 0 using Morphe 2.8+ temporary registers and null-guard on RemoteMessage and its map.
        method.addInstructions(
            0,
            """
                if-eqz $msgParam, :morphe_allow_notification
                invoke-virtual/range { $msgParam .. $msgParam }, Lru/ozon/push/sdk/external/service/RemoteMessage;->b()Ljava/util/Map;
                move-result-object t0
                if-eqz t0, :morphe_allow_notification
                const-string t1, "Можно оставить чаевые"
                invoke-interface { t0, t1 }, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z
                move-result t1
                if-nez t1, :morphe_drop_tip_notification
                const-string t1, "Поблагодарите сотрудника за выдачу заказа"
                invoke-interface { t0, t1 }, Ljava/util/Map;->containsValue(Ljava/lang/Object;)Z
                move-result t1
                if-eqz t1, :morphe_allow_notification
                :morphe_drop_tip_notification
                return-void
                :morphe_allow_notification
                nop
            """.trimIndent(),
        )
    }
}
