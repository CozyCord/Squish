pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.neoforged.net/releases")
        maven("https://maven.minecraftforge.net")
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10.2"
}

stonecutter {
    create(rootProject) {
        val remapped = listOf("1.21.1", "1.21.3", "1.21.4", "1.21.5", "1.21.8", "1.21.10", "1.21.11")
        val versions = remapped + listOf("26.1", "26.2", "26.3", "26.4")
        for (version in versions) {
            val fabric = version(version)
            if (version in remapped) fabric.buildscript = "build.remap.gradle.kts"
            for (loader in listOf("neoforge", "forge")) {
                version("$version-$loader", version).buildscript = "build.$loader.gradle.kts"
            }
        }
        vcsVersion = "26.4"
    }
}

rootProject.name = "Squish-Modern"
