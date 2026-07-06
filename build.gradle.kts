import com.vanniktech.maven.publish.KotlinMultiplatform

plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.vanniktech.mavenPublish) apply false
}

/**
 * Retrieves the [publishing][org.gradle.api.publish.PublishingExtension] extension.
 */
val org.gradle.api.Project.`publishing`: org.gradle.api.publish.PublishingExtension get() =
    (this as org.gradle.api.plugins.ExtensionAware).extensions.getByName("publishing") as org.gradle.api.publish.PublishingExtension

/**
 * Configures the [publishing][org.gradle.api.publish.PublishingExtension] extension.
 */
fun org.gradle.api.Project.`publishing`(configure: Action<org.gradle.api.publish.PublishingExtension>): Unit =
    (this as org.gradle.api.plugins.ExtensionAware).extensions.configure("publishing", configure)
/**
 * Retrieves the [mavenPublishing][com.vanniktech.maven.publish.MavenPublishBaseExtension] extension.
 */
val org.gradle.api.Project.`mavenPublishing`: com.vanniktech.maven.publish.MavenPublishBaseExtension get() =
    (this as org.gradle.api.plugins.ExtensionAware).extensions.getByName("mavenPublishing") as com.vanniktech.maven.publish.MavenPublishBaseExtension

/**
 * Configures the [mavenPublishing][com.vanniktech.maven.publish.MavenPublishBaseExtension] extension.
 */
fun org.gradle.api.Project.`mavenPublishing`(configure: Action<com.vanniktech.maven.publish.MavenPublishBaseExtension>): Unit =
    (this as org.gradle.api.plugins.ExtensionAware).extensions.configure("mavenPublishing", configure)


subprojects {
    afterEvaluate {
        if (plugins.hasPlugin("com.vanniktech.maven.publish")) {
            val myMavenName = project.findProperty("my.maven.name") as String? ?: "MyLocalMaven"
            val myMavenUrl = project.findProperty("my.maven.url") as String? ?: "D:\\maven"
            publishing {
                repositories {
                    maven {
                        name = myMavenName
                        url = uri(myMavenUrl)
                    }
                }
            }
            mavenPublishing {
                publishToMavenCentral()
                configure(KotlinMultiplatform(sourcesJar = false))
                coordinates(groupId = group.toString(), artifactId = project.name, version = version.toString())
            }
        }
    }
}
