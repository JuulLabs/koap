plugins {
    kotlin("multiplatform")
    kotlin("plugin.serialization")
}

kotlin {
    js {
        browser()
        binaries.executable()
    }

    sourceSets {
        all {
            languageSettings.optIn("kotlin.ExperimentalStdlibApi")
        }

        jsMain.dependencies {
            implementation(project(":koap-core"))
            implementation(libs.kotlinx.coroutines.js)
            implementation(libs.kotlinx.serialization.json)
            npm("buffer", "6.0.3")
            npm("cbor", "8.1.0")
            npm("process", "0.11.10")
            npm("stream-browserify", "3.0.0")
        }

        jsTest.dependencies {
            implementation(kotlin("test-js"))
        }
    }
}
