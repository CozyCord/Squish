plugins {
    id("net.fabricmc.fabric-loom")
}

repositories {
    maven("https://maven.blamejared.com")
}

val minecraft = stonecutter.current.version

version = "${property("mod.version")}+mc${property("mod.label")}"
base.archivesName = "squish-fabric"

dependencies {
    minecraft("com.mojang:minecraft:$minecraft")
    implementation("net.fabricmc:fabric-loader:${property("deps.loader")}")
    implementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric")}")
    findProperty("deps.jei")?.let {
        compileOnly("mezz.jei:jei-$minecraft-common-api:$it") { isTransitive = false }
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
}

sourceSets.main {
    java.exclude("**/loader/neoforge/**", "**/loader/forge/**", "**/backport/**")
    resources.srcDir(rootProject.file("src/dandelion/resources"))
    resources.srcDir(rootProject.file(if (stonecutter.current.parsed >= "26.3") "src/brewing/resources" else "src/loot/resources"))
}

val versionedMixins = buildList {
    add("entity.DolphinFishMixin")
    listOf("BlocksMixin", "ItemsMixin", "AgeableMobMixin", "HoldingFlowerMixin").forEach { add("dandelion.$it") }
    if (stonecutter.current.parsed < "26.3") add("brewing.BrewingRecipeRegistryMixin")
    if (stonecutter.current.parsed >= "26.3") add("block.BedBlastMixin")
    if (stonecutter.current.parsed >= "26.4") add("entity.EffectImmunityMixin")
}

val versionedClientMixins = listOf("client.DonkeyRendererMixin")

tasks.processResources {
    exclude("**/backport/**")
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
    val unlockKey = if (stonecutter.current.parsed >= "26.3") "recipes" else "recipe"
    inputs.property("unlockKey", unlockKey)
    if (unlockKey == "recipes") {
        filesMatching("data/squish/advancement/**") { filter { it.replace("\"recipe\":", "\"$unlockKey\":") } }
    }
}
