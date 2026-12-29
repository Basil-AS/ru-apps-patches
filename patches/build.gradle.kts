import com.android.tools.r8.CompilationMode
import com.android.tools.r8.D8
import com.android.tools.r8.D8Command
import com.android.tools.r8.OutputMode
import com.android.tools.r8.utils.ArchiveResourceProvider
import ru.vyarus.gradle.plugin.animalsniffer.AnimalSniffer

plugins {
    // Fails the build if the patches file uses JDK APIs that do not exist on Android API 26.
    alias(libs.plugins.animalsniffer)
}

group = "app.ru_apps"

// Match the Morphe plugin's Kotlin/JVM target when compiling Java test sources.
java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

patches {
    about {
        name = "RU Apps Patches"
        description = "Патчи Morphe для российских Android-приложений (2.x beta)"
        source = "https://github.com/Basil-AS/ru-apps-patches"
        author = "Basil-AS"
        contact = "https://github.com/Basil-AS/ru-apps-patches/issues"
        website = "https://github.com/Basil-AS/ru-apps-patches"
        license = "GPLv3"
    }
}

// Separate configuration so gson is available at runtime for the
// generatePatchesList task but never bundled into the APK.
val patchListGeneratorClasspath = configurations.create("patchListGeneratorClasspath")

// Compile injected pure-Java helpers in the JVM regression suite.
// Android API doubles live exclusively under src/test/java; neither the doubles
// nor test dependencies are part of the extension or patch bundle.
val syncPureExtensionTests = tasks.register<Copy>("syncPureExtensionTests") {
    from(rootProject.file("extensions/extension/src/main/java/app/avito/sellerfilter/ReviewCountParser.java"))
    into(layout.buildDirectory.dir("generated/test-java/app/avito/sellerfilter"))
}

sourceSets["test"].java.srcDir(rootProject.file("extensions/privacy/src/main/java"))
sourceSets["test"].java.srcDir(syncPureExtensionTests)

dependencies {
    compileOnly(libs.gson)
    patchListGeneratorClasspath(libs.gson)

    // Android API level 26 is the minimum API the patches are compiled for (see buildAndroid).
    signature(libs.android.api.signature) { artifact { type = "signature" } }

    testImplementation(kotlin("test-junit5"))
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation(libs.morphe.patcher)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

animalsniffer {
    // Checking only compiled sources would miss bundled dependencies,
    // so the whole patches archive is checked by checkAndroidApi below.
    sourceSets = emptyList()
}

tasks {
    val patchesFile = jar.flatMap { it.archiveFile }

    test {
        useJUnitPlatform()
    }

    register<JavaExec>("generatePatchesList") {
        description = "Generate patches-list.json from the built patch bundle"

        dependsOn(build)

        classpath = sourceSets["main"].runtimeClasspath + patchListGeneratorClasspath
        mainClass.set("util.PatchListGeneratorKt")
        systemProperty("patches.version", project.version.toString())
        argumentProviders.add(
            CommandLineArgumentProvider {
                listOf(patchesFile.get().asFile.absolutePath)
            },
        )
    }

    // Runs D8 on every class in the patches jar (patches + bundled deps) outputting class files
    // so AnimalSniffer validates the APIs after D8 backports such as List.of()/Optional.isEmpty().
    val desugarPatchesClasses = register("desugarPatchesClasses") {
        val classpath = sourceSets["main"].compileClasspath
        val output = layout.buildDirectory.file("animalsniffer/patches-desugared.jar")

        inputs.file(patchesFile)
        inputs.files(classpath)
        outputs.file(output)

        doLast {
            val patchesPath = patchesFile.get().asFile.toPath()
            val outputPath = output.get().asFile.toPath()

            D8.run(
                D8Command.builder()
                    .addProgramResourceProvider(ArchiveResourceProvider.fromArchive(patchesPath, true))
                    .addClasspathFiles(classpath.files.filter { it.exists() }.map { it.toPath() })
                    .setMode(CompilationMode.DEBUG)
                    .setMinApiLevel(26)
                    .setOutput(outputPath, OutputMode.ClassFile)
                    .build(),
            )
        }
    }

    val extractPatchesClasses = register<Sync>("extractPatchesClasses") {
        from(desugarPatchesClasses.map { zipTree(it.outputs.files.singleFile) }) {
            include("**/*.class")
        }
        into(layout.buildDirectory.dir("animalsniffer/patches-classes"))
    }

    val checkAndroidApi = register<AnimalSniffer>("checkAndroidApi") {
        description = "Checks that the patches file only uses APIs available on Android API 26."
        group = "verification"

        source(extractPatchesClasses)
        classpath = sourceSets["main"].compileClasspath
        animalsnifferSignatures = configurations["signature"]
        animalsnifferClasspath = configurations["animalsniffer"]
        sourcesDirs = sourceSets["main"].allSource.sourceDirectories
        reports.text.outputLocation = layout.buildDirectory.file("reports/animalsniffer/patches.text")
        reports.csv.outputLocation = layout.buildDirectory.file("reports/animalsniffer/patches.csv")
    }

    check {
        dependsOn(checkAndroidApi)
    }

    // buildAndroid does not depend on check.
    named("buildAndroid") {
        dependsOn(checkAndroidApi)
    }
}
