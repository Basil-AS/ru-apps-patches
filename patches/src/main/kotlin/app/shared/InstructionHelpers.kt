// Ported from xob0t/morphe-patches (GPLv3), app/shared/InstructionHelpers.kt.
package app.shared

import com.android.tools.smali.dexlib2.iface.Method
import com.android.tools.smali.dexlib2.iface.instruction.Instruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import com.android.tools.smali.dexlib2.iface.reference.StringReference

internal fun Instruction.methodReferenceOrNull(): MethodReference? =
    (this as? ReferenceInstruction)?.reference as? MethodReference

internal fun Instruction.fieldReferenceOrNull(): FieldReference? =
    (this as? ReferenceInstruction)?.reference as? FieldReference

internal fun Instruction.stringReferenceOrNull(): String? =
    ((this as? ReferenceInstruction)?.reference as? StringReference)?.string

/**
 * Checks whether a method contains every required substring in any order.
 * Preserves Morphe 1.x `strings = listOf(...)` substring semantics under Morphe 2.x,
 * where raw `strings` switched to exact equality.
 */
internal fun Method.containsAllStrings(vararg required: String): Boolean =
    containsAllStrings(required.toList())

internal fun Method.containsAllStrings(required: List<String>): Boolean {
    if (required.isEmpty()) return true
    val instructions = implementation?.instructions ?: return false
    val remaining = required.toMutableSet()
    for (instruction in instructions) {
        val value = instruction.stringReferenceOrNull() ?: continue
        remaining.removeAll { needle -> value.contains(needle) }
        if (remaining.isEmpty()) return true
    }
    return false
}
