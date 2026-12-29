/*
 * Copyright 2025 Morphe.
 * https://github.com/MorpheApp/morphe-patches-template
 */

package util

import app.morphe.patcher.patch.Patch
import app.morphe.patcher.patch.loadPatchesFromJar
import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import java.io.File
import java.security.MessageDigest
import java.util.jar.JarFile
import kotlin.reflect.KClass
import kotlin.reflect.KType
import kotlin.reflect.KVariance

fun main(args: Array<String>) {
    val expectedVersion = System.getProperty("patches.version")
    val patchFile = if (args.isNotEmpty()) {
        File(args[0])
    } else {
        val version = expectedVersion
            ?: error("Provide bundle path as argv[0] or set patches.version system property")
        File("build/libs/patches-$version.mpp")
    }
    check(patchFile.isFile) {
        "Expected patch bundle does not exist: ${patchFile.path}"
    }
    val actualVersion = JarFile(patchFile).use { jar ->
        jar.manifest?.mainAttributes?.getValue("Version")
    } ?: error("Patch bundle has no Version in its manifest: ${patchFile.path}")
    if (expectedVersion != null) {
        check(actualVersion == expectedVersion) {
            "Patch bundle version mismatch: expected $expectedVersion, found $actualVersion"
        }
    }
    val loadedPatches = loadPatchesFromJar(setOf(patchFile))
    val outputFile = if (args.size >= 2) File(args[1]) else File("../patches-list.json")
    generatePatchList(actualVersion, loadedPatches, outputFile)
}

internal fun computePatchId(packageNames: List<String>, name: String): String {
    val scope = when (packageNames.size) {
        0 -> "universal"
        1 -> packageNames.single()
        else -> "shared"
    }
    val slug = name.lowercase().replace(Regex("[^a-z0-9]+"), "-").trim('-')
    if (slug.isNotEmpty()) return "$scope:$slug"
    val digest = MessageDigest.getInstance("SHA-256")
        .digest(name.toByteArray(Charsets.UTF_8))
        .take(4)
        .joinToString("") { "%02x".format(it) }
    return "$scope:patch-$digest"
}

internal fun formatIconColor(argbOrRgb: Int): String = "#%06X".format(argbOrRgb and 0xFFFFFF)

private fun generatePatchList(version: String, patches: Set<Patch>, outputFile: File) {
    val ids = patches.associateWith { patch ->
        val packages = patch.compatibility?.mapNotNull { it.packageName }.orEmpty()
        val name = requireNotNull(patch.name) { "Exported patch has no name" }
        computePatchId(packages, name)
    }
    check(ids.values.toSet().size == ids.size) {
        "Duplicate patch identity: give overlapping implementations distinct names"
    }

    val patchesMap = patches.sortedBy { ids.getValue(it) }.map { patch ->
        val namedDeps = patch.dependencies.mapNotNull { dep -> ids[dep] ?: dep.name }
        val internalCount = patch.dependencies.count { dep -> (ids[dep] ?: dep.name) == null }
        JsonPatch(
            id = ids.getValue(patch),
            name = patch.name!!,
            description = patch.description,
            default = patch.default,
            category = patch.category,
            dependencies = namedDeps,
            internalDependenciesCount = internalCount,
            compatiblePackages = patch.compatibility?.map { compat ->
                val packageName = requireNotNull(compat.packageName) {
                    "Patch '${patch.name}' declares a Compatibility entry with null packageName"
                }
                JsonCompatibility(
                    packageName = packageName,
                    name = compat.name,
                    description = compat.description,
                    apkFileType = compat.apkFileType?.name,
                    appIconColor = compat.appIconColor?.let(::formatIconColor),
                    signatures = compat.signatures,
                    formFactor = compat.formFactor?.name,
                    targets = compat.targets.map { target ->
                        JsonCompatibility.Target(
                            version = target.version,
                            versionCodes = target.versionCodes?.mapKeys { it.key.name },
                            isExperimental = target.isExperimental,
                            minSdk = target.minSdk,
                            description = target.description,
                        )
                    },
                )
            },
            options = patch.options.values.map { option ->
                JsonPatch.Option(
                    key = option.key,
                    title = option.title,
                    description = option.description,
                    required = option.required,
                    type = option.type.kotlinName(),
                    default = option.default,
                    values = option.values,
                )
            },
        )
    }

    val gson = GsonBuilder()
        .serializeNulls()
        .disableHtmlEscaping()
        .setPrettyPrinting()
        .create()

    val jsonObject = JsonObject()
    jsonObject.addProperty(
        "NOTE",
        "Do NOT manually edit this file. Regenerate it from the built bundle with " +
            "\"./gradlew :patches:generatePatchesList\" and keep it in sync with CI artifacts.",
    )
    jsonObject.addProperty("version", version)
    jsonObject.add("patches", gson.toJsonTree(patchesMap))

    outputFile.writeText(gson.toJson(jsonObject) + "\n")
}

private fun KType.kotlinName(): String {
    val name = (classifier as? KClass<*>)?.qualifiedName ?: classifier.toString()
    val arguments = if (arguments.isEmpty()) "" else arguments.joinToString(prefix = "<", postfix = ">") {
        val argumentName = it.type?.kotlinName() ?: return@joinToString "*"
        when (it.variance) {
            KVariance.IN -> "in $argumentName"
            KVariance.OUT -> "out $argumentName"
            else -> argumentName
        }
    }
    return name + arguments + if (isMarkedNullable) "?" else ""
}

@Suppress("unused")
private class JsonPatch(
    val id: String,
    val name: String? = null,
    val description: String? = null,
    val default: Boolean = false,
    val category: String? = null,
    val dependencies: List<String>,
    val internalDependenciesCount: Int,
    val compatiblePackages: List<JsonCompatibility>? = null,
    val options: List<Option>,
) {
    class Option(
        val key: String,
        val title: String?,
        val description: String?,
        val required: Boolean,
        val type: String,
        val default: Any?,
        val values: Map<String, Any?>?,
    )
}

@Suppress("unused")
private class JsonCompatibility(
    val packageName: String,
    val name: String?,
    val description: String?,
    val apkFileType: String?,
    val appIconColor: String?,
    val signatures: Set<String>?,
    val formFactor: String?,
    val targets: List<Target>,
) {
    class Target(
        val version: String?,
        val versionCodes: Map<String, Int>?,
        val isExperimental: Boolean,
        val minSdk: Int?,
        val description: String?,
    )
}
