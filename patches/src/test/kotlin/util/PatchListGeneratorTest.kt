package util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PatchListGeneratorTest {
    @Test
    fun `computePatchId handles single multi universal and non-ascii names`() {
        assertEquals("ru.example.app:remove-ads", computePatchId(listOf("ru.example.app"), "Remove ads!"))
        assertEquals("shared:disable-tracking", computePatchId(listOf("a.one", "b.two"), "Disable tracking"))
        assertEquals("universal:spoof-vpn-status", computePatchId(emptyList(), "Spoof VPN status"))

        val cyrillic = computePatchId(listOf("ru.example.app"), "Убрать рекламу")
        assertTrue(cyrillic.matches(Regex("^ru\\.example\\.app:patch-[0-9a-f]{8}$")), cyrillic)
    }

    @Test
    fun `formatIconColor strips alpha channel and pads RGB hex`() {
        assertEquals("#112233", formatIconColor(0xFF112233.toInt()))
        assertEquals("#0000AB", formatIconColor(0x0000AB))
    }
}
