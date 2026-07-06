plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.vanniktech.mavenPublish)
}


group = "com.konyaco.fluent"
version = "0.0.1-dev.8"

kotlin {
    sourceSets {
        jvm()
        jvmMain {}
        commonMain.dependencies {
            implementation(libs.compose.foundation)
        }
    }
}

