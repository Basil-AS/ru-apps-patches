// Ported from virzak/morphe-patches (GPLv3), app/rutube/patches/branding/CustomBrandingIconPatch.kt.
package app.ru_apps.rutube.branding

import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.decode
import app.morphe.patcher.patch.listDecodableFiles
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.ru_apps.rutube.shared.Constants.COMPATIBILITY_RUTUBE
import java.io.File

private const val ICON_RESOURCES = "/rutube/branding"

private val DENSITIES = listOf("mdpi", "hdpi", "xhdpi", "xxhdpi", "xxxhdpi")

private val SUPPORTED_EXTENSIONS = listOf("png", "webp")

private object BundledIcons

private val LAUNCHER_ICONS = mapOf(
    "ic_launcher" to listOf(48, 72, 96, 144, 192),
    "ic_launcher_foreground" to listOf(108, 162, 216, 324, 432),
    "ic_launcher_round" to listOf(48, 72, 96, 144, 192),
)

@Suppress("unused")
val customBrandingIconPatch = patch(
    name = "Custom branding icon",
    description = "Adds a badge to the launcher icon so the patched app is " +
        "distinguishable from an unpatched install.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_RUTUBE)

    execute {
        val mipmapFiles = listDecodableFiles("res/mipmap-*")
            .filter { path ->
                val fileName = path.substringAfterLast('/')
                SUPPORTED_EXTENSIONS.any { ext -> fileName.endsWith(".$ext") }
            }
        if (mipmapFiles.isNotEmpty()) {
            decode(*mipmapFiles.toTypedArray())
        }

        val res = resourceFile("res")
        if (!res.isDirectory) throw PatchException("No decoded res directory to patch.")

        val mipmapDirs = res.listFiles()
            ?.filter { it.isDirectory && it.name.startsWith("mipmap-") }
            .orEmpty()

        var replaced = 0

        LAUNCHER_ICONS.forEach { (icon, sizes) ->
            DENSITIES.zip(sizes).forEach { (density, expectedSize) ->
                val target = mipmapDirs
                    .filter { it.name.substringAfter("mipmap-").substringBefore("-") == density }
                    .flatMap { dir -> SUPPORTED_EXTENSIONS.map { ext -> File(dir, "$icon.$ext") } }
                    .firstOrNull(File::exists)
                    ?: return@forEach

                val actualSize = target.imageWidth()
                if (actualSize != expectedSize) {
                    throw PatchException(
                        "Expected $icon at $density to be ${expectedSize}px, " +
                            "but it is ${actualSize}px. The launcher icons have changed " +
                            "shape in this version and the replacements no longer fit.",
                    )
                }

                val ext = target.extension
                val replacement = BundledIcons.javaClass
                    .getResourceAsStream("$ICON_RESOURCES/$icon-$density.$ext")
                    ?: throw PatchException("Missing bundled icon $icon-$density.$ext.")

                replacement.use { input -> target.outputStream().use(input::copyTo) }
                replaced++
            }
        }

        if (replaced == 0) {
            throw PatchException(
                "Found none of the expected launcher icons under res/mipmap-*. " +
                    "The app's icon resources have been renamed.",
            )
        }
    }
}

private fun File.imageWidth(): Int = when (extension.lowercase()) {
    "png" -> pngWidth()
    "webp" -> webpWidth()
    else -> throw PatchException("$name is neither a PNG nor a WebP file.")
}

private fun java.io.InputStream.readUpTo(buffer: ByteArray): Int {
    var total = 0
    while (total < buffer.size) {
        val count = read(buffer, total, buffer.size - total)
        if (count < 0) break
        total += count
    }
    return total
}

private fun File.pngWidth(): Int = inputStream().use { stream ->
    val header = ByteArray(24)
    if (stream.readUpTo(header) != 24) throw PatchException("$name is not a PNG.")
    header.copyOfRange(16, 20).fold(0) { acc, byte -> (acc shl 8) or (byte.toInt() and 0xFF) }
}

private fun File.webpWidth(): Int = inputStream().use { stream ->
    val header = ByteArray(30)
    val read = stream.readUpTo(header)
    if (read < 25 ||
        header.copyOfRange(0, 4).toString(Charsets.US_ASCII) != "RIFF" ||
        header.copyOfRange(8, 12).toString(Charsets.US_ASCII) != "WEBP"
    ) {
        throw PatchException("$name is not a WebP file.")
    }

    val fourCc = header.copyOfRange(12, 16).toString(Charsets.US_ASCII)
    when (fourCc) {
        "VP8L" -> {
            // 1 signature byte (0x2F), then LE 32-bit packing 14-bit width-1.
            val bits = (header[21].toInt() and 0xFF) or
                ((header[22].toInt() and 0xFF) shl 8) or
                ((header[23].toInt() and 0xFF) shl 16) or
                ((header[24].toInt() and 0xFF) shl 24)
            (bits and 0x3FFF) + 1
        }
        "VP8 " -> {
            // Lossy VP8 bitstream: 3-byte frame tag, 3-byte start code (9D 01 2A), LE 16-bit width & 0x3FFF.
            if (read < 28) throw PatchException("$name has a truncated VP8 header.")
            ((header[26].toInt() and 0xFF) or ((header[27].toInt() and 0xFF) shl 8)) and 0x3FFF
        }
        "VP8X" -> {
            // Extended WebP: 4-byte flags, then LE 24-bit canvas width-1 at bytes 24..26.
            if (read < 27) throw PatchException("$name has a truncated VP8X header.")
            ((header[24].toInt() and 0xFF) or
                ((header[25].toInt() and 0xFF) shl 8) or
                ((header[26].toInt() and 0xFF) shl 16)) + 1
        }
        else -> throw PatchException("$name uses unsupported WebP chunk format '$fourCc'.")
    }
}
