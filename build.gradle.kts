import gg.meza.stonecraft.mod

plugins {
    id("gg.meza.stonecraft")
}

modSettings {
    generatedResources = project.layout.projectDirectory.dir("src/main/generated")
    clientOptions {
        fov = 90
        guiScale = 3
        narrator = false
        darkBackground = true
        musicVolume = 0.0
    }
}

repositories {
    mavenCentral()
    maven("https://maven.blamejared.com")
    maven("https://jitpack.io")
    maven("https://api.modrinth.com/maven")
}

dependencies {
    if (mod.isFabric) {
        modImplementation("net.fabricmc.fabric-api:fabric-api:${mod.prop("fabric_version")}")
        modApi("com.github.Virtuoel:Pehkui:${mod.prop("pehkui_version")}") {
            exclude(group = "net.fabricmc.fabric-api")
        }

        if (mod.prop("minecraft_version") == "1.20.1") {
            modCompileOnly("mezz.jei:jei-1.20.1-common-api:${mod.prop("jei_version")}")
            modCompileOnly("mezz.jei:jei-1.20.1-fabric-api:${mod.prop("jei_version")}")
        }
    }

    if (mod.isForge) {
        modImplementation("maven.modrinth:pehkui:${mod.prop("pehkui_version")}+${mod.prop("minecraft_version")}-forge")
        modCompileOnly("mezz.jei:jei-1.20.1-common-api:${mod.prop("jei_version")}")
        compileOnly(annotationProcessor("io.github.llamalad7:mixinextras-common:0.5.0")!!)
        include(implementation("io.github.llamalad7:mixinextras-forge:0.5.0")!!)
    }
}

if (mod.isForge) {
    loom.forge.mixinConfig("squish.mixins.json")
    sourceSets.main {
        resources.srcDir(rootProject.file("versions/1.20.1-fabric/src/main/generated"))
        resources.exclude(".cache")
    }
}
