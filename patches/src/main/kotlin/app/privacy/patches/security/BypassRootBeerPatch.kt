package app.privacy.patches.security

import app.morphe.patcher.extensions.InstructionExtensions.instructionsOrNull
import app.morphe.patcher.extensions.InstructionExtensions.replaceInstruction
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.classDefForEach
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch
import app.shared.intConstant
import app.shared.methodReferenceOrNull
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

private const val ROOT_BEER_NATIVE = "Lcom/scottyab/rootbeer/RootBeerNative;"

private fun MethodReference.isRootBeerCheckForRoot() = definingClass == ROOT_BEER_NATIVE &&
    name == "checkForRoot" &&
    parameterTypes.size == 1 &&
    parameterTypes[0].toString() == "[Ljava/lang/Object;" &&
    returnType == "I"

@Suppress("unused")
val bypassRootBeerPatch = patch(
    name = "Bypass RootBeer root detection",
    description = "Stubs RootBeerNative.checkForRoot() calls to return 0. Java-level RootBeer checks are not modified.",
    default = false,
) {
    compatibleWith(
        Compatibility(packageName = "com.avito.android", name = "Avito"),
        Compatibility(packageName = "com.idamob.tinkoff.android", name = "T-Bank"),
        Compatibility(packageName = "ru.ozon.app.android", name = "Ozon"),
        Compatibility(packageName = "ru.ozon.fintech.finance", name = "Ozon Bank"),
    )

    execute {
        var patchedCalls = 0

        classDefForEach { classDef ->
            val hasTarget = classDef.methods.any { method ->
                method.instructionsOrNull?.any { instruction ->
                    instruction.opcode in setOf(Opcode.INVOKE_VIRTUAL, Opcode.INVOKE_VIRTUAL_RANGE) &&
                        instruction.methodReferenceOrNull()?.isRootBeerCheckForRoot() == true
                } == true
            }
            if (!hasTarget) return@classDefForEach

            mutableClassDefBy(classDef).methods.forEach { method ->
                val instructions = method.instructionsOrNull?.toList() ?: return@forEach

                instructions.forEachIndexed { index, instruction ->
                    if (instruction.opcode !in setOf(Opcode.INVOKE_VIRTUAL, Opcode.INVOKE_VIRTUAL_RANGE)) {
                        return@forEachIndexed
                    }
                    val reference = instruction.methodReferenceOrNull()
                    if (reference?.isRootBeerCheckForRoot() != true) return@forEachIndexed

                    method.replaceInstruction(index, "nop")

                    val nextInstruction = instructions.getOrNull(index + 1)
                    if (nextInstruction?.opcode == Opcode.MOVE_RESULT) {
                        val moveResult = nextInstruction as OneRegisterInstruction
                        method.replaceInstruction(
                            index + 1,
                            intConstant(moveResult.registerA),
                        )
                    }
                    patchedCalls++
                }
            }
        }

        println("Bypass RootBeer root detection: stubbed $patchedCalls checkForRoot() call(s).")
    }
}
