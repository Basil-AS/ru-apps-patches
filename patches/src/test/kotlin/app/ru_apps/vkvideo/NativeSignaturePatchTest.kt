package app.ru_apps.vkvideo

import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotSame

class NativeSignaturePatchTest {
    private fun fixture(
        pattern: ByteArray = vkCoreOriginalPattern,
        outsideTextPattern: ByteArray? = null,
    ): ByteArray {
        val shstrtab = byteArrayOf(0) + ".text\u0000.shstrtab\u0000".toByteArray(Charsets.US_ASCII)
        val textOffset = 128
        val textSize = 128
        val shstrOffset = textOffset + textSize
        val shTableOffset = shstrOffset + shstrtab.size
        val totalSize = shTableOffset + 3 * 64
        val bytes = ByteArray(totalSize)
        val buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)

        // ELF64 header
        byteArrayOf(0x7f, 0x45, 0x4c, 0x46).copyInto(bytes)
        bytes[4] = 2 // ELFCLASS64
        bytes[5] = 1 // ELFDATA2LSB
        buf.putShort(18, 183) // EM_AARCH64
        buf.putLong(40, shTableOffset.toLong()) // e_shoff
        buf.putShort(58, 64) // e_shentsize
        buf.putShort(60, 3) // e_shnum
        buf.putShort(62, 2) // e_shstrndx

        // Pattern inside .text
        pattern.copyInto(bytes, textOffset + 16)
        // Optional decoy pattern outside .text (e.g. header/padding area before textOffset)
        outsideTextPattern?.copyInto(bytes, 80)

        // Section string table
        shstrtab.copyInto(bytes, shstrOffset)

        // Section 1: .text
        val sh1 = shTableOffset + 64
        buf.putInt(sh1 + 0, 1) // ".text"
        buf.putLong(sh1 + 24, textOffset.toLong())
        buf.putLong(sh1 + 32, textSize.toLong())

        // Section 2: .shstrtab
        val sh2 = shTableOffset + 128
        buf.putInt(sh2 + 0, 7) // ".shstrtab"
        buf.putLong(sh2 + 24, shstrOffset.toLong())
        buf.putLong(sh2 + 32, shstrtab.size.toLong())

        return bytes
    }

    @Test
    fun `patches a single recognized arm64 text pattern without changing input or decoy`() {
        val original = fixture(outsideTextPattern = vkCoreOriginalPattern)
        val before = original.copyOf()
        val result = prepareVkCoreLibraries(mapOf("arm64-v8a" to original)).getValue("arm64-v8a")
        assertContentEquals(before, original)
        assertNotSame(original, result)
        assertEquals(original.size, result.size)
        assertContentEquals(vkCorePatchedPattern, result.copyOfRange(144, 144 + vkCorePatchedPattern.size))
        // Decoy outside .text must remain untouched.
        assertContentEquals(vkCoreOriginalPattern, result.copyOfRange(80, 80 + vkCoreOriginalPattern.size))
    }

    @Test
    fun `one already patched fingerprint is idempotent`() {
        val original = fixture(vkCorePatchedPattern)
        assertContentEquals(original, prepareVkCoreLibraries(mapOf("arm64-v8a" to original)).getValue("arm64-v8a"))
    }

    @Test
    fun `multi-abi input patches only arm64-v8a`() {
        val arm64 = fixture()
        val armv7 = ByteArray(128)
        val result = prepareVkCoreLibraries(mapOf("arm64-v8a" to arm64, "armeabi-v7a" to armv7))
        assertEquals(setOf("arm64-v8a"), result.keys)
    }

    @Test
    fun `missing unsupported or wrong-architecture library fails`() {
        assertFailsWith<IllegalArgumentException> { prepareVkCoreLibraries(emptyMap()) }
        assertFailsWith<IllegalArgumentException> { prepareVkCoreLibraries(mapOf("x86_64" to fixture())) }
        assertFailsWith<IllegalArgumentException> {
            prepareVkCoreLibraries(mapOf("arm64-v8a" to fixture().also { it[4] = 1 }))
        }
    }

    @Test
    fun `changed duplicate or mixed fingerprints in text fail`() {
        assertFailsWith<IllegalStateException> {
            prepareVkCoreLibraries(mapOf("arm64-v8a" to fixture().also { it[144] = 0 }))
        }
        assertFailsWith<IllegalStateException> {
            prepareVkCoreLibraries(mapOf("arm64-v8a" to fixture().also { vkCoreOriginalPattern.copyInto(it, 180) }))
        }
        assertFailsWith<IllegalStateException> {
            prepareVkCoreLibraries(mapOf("arm64-v8a" to fixture().also { vkCorePatchedPattern.copyInto(it, 180) }))
        }
    }
}
