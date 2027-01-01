plugins {
    id("net.fabricmc.fabric-loom-remap")
}

repositories {
    maven("https://maven.blamejared.com")
}

val minecraft = stonecutter.current.version

version = "${property("mod.version")}+mc${property("mod.label")}"
base.archivesName = "squish-fabric"

dependencies {
    minecraft("com.mojang:minecraft:$minecraft")
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:${property("deps.loader")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric")}")
    findProperty("deps.jei")?.let {
        compileOnly("mezz.jei:jei-$minecraft-common-api:$it") { isTransitive = false }
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 21
}

sourceSets.main {
    java.exclude("**/loader/neoforge/**", "**/loader/forge/**")
    resources.srcDir(rootProject.file("src/loot/resources"))
}

if (stonecutter.current.parsed < "1.21.2") {
    sourceSets.main {
        resources.srcDir(rootProject.file("src/legacy/resources"))
    }
}

val versionedMixins = buildList {
    add("backport.BabySizeMixin")
    if (stonecutter.current.parsed >= "1.21.2") {
        add("entity.DolphinFishMixin")
    }
    if (stonecutter.current.parsed < "1.21.6") add("entity.LeashMixin")
    if (stonecutter.current.parsed < "1.21.2") {
        add("entity.DolphinEntitySquishMixin")
        add("entity.GlowSquidEntitySquishMixin")
        add("entity.SquidEntitySquishMixin")
    }
    if (stonecutter.current.parsed < "26.3") add("brewing.BrewingRecipeRegistryMixin")
}

val versionedClientMixins = listOf("backport.EntityRenderDispatcherMixin", "backport.EntityRenderersMixin")

tasks.processResources {
    val jeiPlugin = ",\n    \"jei_mod_plugin\": [\n      \"net.cozystudios.squish.compat.jei.SquishJEIPlugin\"\n    ]"
    val values = mapOf(
        "jei" to if (project.hasProperty("deps.jei")) jeiPlugin else "",
        "version" to project.version,
        "minecraft" to project.property("mod.minecraft"),
        "versioned" to versionedMixins.joinToString("") { ",\n    \"$it\"" },
        "versionedClient" to versionedClientMixins.joinToString("") { ",\n    \"$it\"" },
    )
    inputs.properties(values)
    filesMatching(listOf("fabric.mod.json", "squish.mixins.json")) { expand(values) }
    if (stonecutter.current.parsed < "1.21.2") {
        filesMatching("data/squish/recipe/*.json") { duplicatesStrategy = DuplicatesStrategy.EXCLUDE }
    }
}
