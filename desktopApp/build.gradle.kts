import org.jetbrains.compose.desktop.application.dsl.AotMode

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose.hot.reload)
}

kotlin {
    jvm("desktop")
    sourceSets {
        val desktopMain by getting {
            dependencies {
                implementation(project(":shared"))
                implementation(compose.desktop.currentOs)
                implementation(compose.material3)
            }
        }
    }
}

compose.desktop {
    application {
        mainClass = "fi.iki.ede.fitsviewer.desktop.MainKt"
        buildTypes.release.aot {
            mode = AotMode.AppCdsPrebuild
        }
    }
}
