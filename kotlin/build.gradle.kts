import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// Pure logic shared by the Nuvio + IPTV Kotlin forks: commonMain only, no UI, stdlib only.
// The forks compile these sources themselves (see ../README.md, "Kotlin forks"); this build
// exists to test them against the shared fixtures in ../features.
plugins {
    // The oldest Kotlin among the forks (Android TV: 2.3.0), so nothing newer slips in.
    kotlin("multiplatform") version "2.3.0"
}

group = "nuvio.forkfeatures"
version = "0.1.0"

kotlin {
    compilerOptions {
        allWarningsAsErrors.set(true)
    }

    // Android TV (JVM 17) and Desktop (JVM 11) both run JVM bytecode.
    jvm {
        compilerOptions { jvmTarget.set(JvmTarget.JVM_11) }
    }
    // The Desktop fork also builds for iOS: declaring these keeps commonMain free of JVM-only
    // APIs. They compile on macOS hosts only and are skipped elsewhere.
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
        jvmTest.dependencies {
            implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.0")
        }
    }
}

tasks.withType<Test>().configureEach {
    // The fixtures live outside this build, in ../features.
    systemProperty("nuvio.featuresRoot", rootDir.resolve("../features").canonicalPath)
    inputs.dir(rootDir.resolve("../features")).withPathSensitivity(PathSensitivity.RELATIVE)
    testLogging {
        events("passed", "failed", "skipped")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}
