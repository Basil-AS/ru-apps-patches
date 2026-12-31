// Ported from Solvo37/VK-Video-Morphe-Patches (GPLv3), dev/solvo37/vkvideopatches/NativeSignaturePatch.kt.
package app.ru_apps.vkvideo

import app.morphe.patcher.patch.listApkEntries
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.ru_apps.vkvideo.Constants.VK_VIDEO
import java.nio.ByteBuffer
import java.nio.ByteOrder

internal val vkCoreOriginalPattern = byteArrayOf(
    0x1f, 0x1c, 0x00, 0x72,
    0xe8.toByte(), 0x07, 0x00, 0xf9.toByte(),
    0x00, 0x05, 0x00, 0x54,
)

internal val vkCorePatchedPattern = byteArrayOf(
    0x1f, 0x1c, 0x00, 0x72,
    0xe8.toByte(), 0x07, 0x00, 0xf9.toByte(),
    0x00, 0x04, 0x00, 0x54,
)

private fun ByteArray.indexesOf(pattern: ByteArray, from: Int, toExclusive: Int): List<Int> {
    if (pattern.isEmpty() || toExclusive - from < pattern.size) return emptyList()
    val matches = mutableListOf<Int>()
    for (offset in from..(toExclusive - pattern.size)) {
        var matchesPattern = true
        for (index in pattern.indices) {
            if (this[offset + index] != pattern[index]) {
                matchesPattern = false
                break
            }
        }
        if (matchesPattern) matches += offset
    }
    return matches
}

/** Returns byte offset range [start, endExclusive) of the ELF64 .text section. */
internal fun findElf64TextSectionRange(bytes: ByteArray): IntRange {
    require(bytes.size >= 64) { "ELF64 library is truncated" }
    val buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
    val eShOff = buf.getLong(40)
    val eShEntSize = buf.getShort(58).toInt() and 0xFFFF
    val eShNum = buf.getShort(60).toInt() and 0xFFFF
    val eShStrNdx = buf.getShort(62).toInt() and 0xFFFF
    require(eShOff > 0 && eShEntSize >= 64 && eShNum > 0 && eShStrNdx in 0 until eShNum) {
        "VK Video libvkcore.so has no valid ELF64 section header table (.text required)"
    }
    val tableEnd = eShOff + eShEntSize.toLong() * eShNum
    require(tableEnd <= bytes.size) { "ELF64 section header table exceeds file size" }

    val strHdr = (eShOff + eShStrNdx.toLong() * eShEntSize).toInt()
    val strOff = buf.getLong(strHdr + 24)
    val strSize = buf.getLong(strHdr + 32)
    require(strOff >= 0 && strSize >= 0 && strOff + strSize <= bytes.size) {
        "ELF64 section string table exceeds file size"
    }

    for (i in 0 until eShNum) {
        val hdr = (eShOff + i.toLong() * eShEntSize).toInt()
        val nameOffset = buf.getInt(hdr)
        if (nameOffset < 0 || strOff + nameOffset >= strOff + strSize) continue
        val nameStart = (strOff + nameOffset).toInt()
        val nameEnd = (nameStart until (strOff + strSize).toInt()).firstOrNull { bytes[it] == 0.toByte() } ?: continue
        val sectionName = String(bytes, nameStart, nameEnd - nameStart, Charsets.US_ASCII)
        if (sectionName == ".text") {
            val secOff = buf.getLong(hdr + 24)
            val secSize = buf.getLong(hdr + 32)
            require(secOff >= 0 && secSize > 0 && secOff + secSize <= bytes.size) {
                "ELF64 .text section exceeds file size"
            }
            return secOff.toInt() until (secOff + secSize).toInt()
        }
    }
    error("VK Video libvkcore.so does not contain a .text section")
}

/** Patch only arm64-v8a libvkcore.so within its ELF64 .text section; preserve other ABIs untouched. */
internal fun prepareVkCoreLibraries(libraries: Map<String, ByteArray>): Map<String, ByteArray> {
    require(libraries.isNotEmpty()) {
        "VK Video libvkcore.so is missing; merge the complete split set before applying this patch"
    }
    val arm64 = libraries["arm64-v8a"]
        ?: throw IllegalArgumentException(
            "VK Video native signature patch requires arm64-v8a; found ${libraries.keys.sorted().joinToString()}",
        )
    require(
        arm64.size >= 64 &&
            arm64.copyOfRange(0, 4).contentEquals(byteArrayOf(0x7f, 0x45, 0x4c, 0x46)) &&
            arm64[4].toInt() == 2 && arm64[5].toInt() == 1 &&
            (arm64[18].toInt() and 0xff) == 183 && arm64[19].toInt() == 0,
    ) {
        "VK Video libvkcore.so must be a little-endian AArch64 ELF64 library"
    }
    val textRange = findElf64TextSectionRange(arm64)
    val patchedOffsets = arm64.indexesOf(vkCorePatchedPattern, textRange.first, textRange.last + 1)
    val originalOffsets = arm64.indexesOf(vkCoreOriginalPattern, textRange.first, textRange.last + 1)
    val patchedArm64 = when {
        patchedOffsets.size == 1 && originalOffsets.isEmpty() -> arm64.copyOf()
        originalOffsets.size == 1 && patchedOffsets.isEmpty() -> arm64.copyOf().also { bytes ->
            vkCorePatchedPattern.copyInto(bytes, originalOffsets.single())
        }
        else -> error(
            "Expected exactly one VK core signature-check pattern in .text, found " +
                "${originalOffsets.size} original and ${patchedOffsets.size} patched. " +
                "The native fingerprint needs updating.",
        )
    }
    return mapOf("arm64-v8a" to patchedArm64)
}

@Suppress("unused")
val bypassNativeSignatureCheckPatch = patch(
    name = "Bypass native signature check",
    description = "Patches the recognized arm64-v8a libvkcore.so .text signature check in VK Video. Experimental; startup must be verified on a device.",
    default = false,
) {
    compatibleWith(VK_VIDEO)

    execute {
        val libraryPath = Regex("^lib/([^/]+)/libvkcore\\.so$")
        val libraries = listApkEntries("lib/")
            .mapNotNull { path -> libraryPath.matchEntire(path)?.let { it.groupValues[1] to resourceFile(path) } }
            .toMap()
        val prepared = prepareVkCoreLibraries(libraries.mapValues { (_, file) -> file.readBytes() })
        prepared.forEach { (abi, bytes) ->
            libraries.getValue(abi).writeBytes(bytes)
        }
        println("Bypass native signature check: validated and patched arm64-v8a libvkcore.so (.text)")
    }
}
