import com.vanniktech.maven.publish.KotlinMultiplatform
import org.jetbrains.kotlin.gradle.plugin.KotlinPlatformType
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSetTree

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.vanniktech.mavenPublish)
}

group = "com.konyaco.fluent"
version = "0.0.1-dev.10"

kotlin {
    jvm()

    applyDefaultHierarchyTemplate {
        sourceSetTrees(KotlinSourceSetTree.main, KotlinSourceSetTree.test)

        common {
            group("jvm") {
                withJvm()
            }

            group("skiko") {
                withJvm()
                group("native")
                group("web")
            }

            group("jvmCommon") {
                group("jvm")
                group("android")
            }

            group("desktop") {
                group("macos")
                group("mingw")
                group("linux")
                group("jvm")
            }

            group("android") {
                withCompilations { it.platformType == KotlinPlatformType.androidJvm }
            }
        }

    }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.kotlinx.datetime)
//            implementation(libs.haze)
            implementation(libs.haze.v2)
            implementation(libs.haze.blur.v2)
            implementation(project(":fluent-icons-core"))
        }
        jvmMain {}
    }
}
