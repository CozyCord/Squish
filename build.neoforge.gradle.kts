plugins {
    id("net.neoforged.moddev")
}

repositories {
    maven("https://maven.blamejared.com")
}

val game = stonecutter.current.version
val deobfuscated = stonecutter.current.parsed >= "26.1"
val javaVersion = if (deobfuscated) 25 else 21

version = "${property("mod.version")}+mc${property("mod.label")}"
base.archivesName = "squish-neoforge"

neoForge {
    version = property("deps.neoforge") as String
}

dependencies {
    findProperty("deps.jei")?.let {
        compileOnly("mezz.jei:jei-$game-common-api:$it") { isTransitive = false }
    }
}

java {
    sourceCompatibility = JavaVersion.toVersion(javaVersion)
    targetCompatibility = JavaVersion.toVersion(javaVersion)
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = javaVersion
}

sourceSets.main {
    java.exclude("**/loader/fabric/**", "**/loader/forge/**")
    java.exclude(if (stonecutter.current.parsed >= "26.1") "**/backport/**" else "**/mixin/client/DonkeyRendererMixin.java")
    resources.srcDir(rootProject.file("src/neoforge/resources"))
    resources.srcDir(rootProject.file(if (stonecutter.current.parsed >= "26.3") "src/brewing/resources" else "src/loot/resources"))
    if (deobfuscated) resources.srcDir(rootProject.file("src/dandelion/resources"))
    if (stonecutter.current.parsed < "1.21.2") resources.srcDir(rootProject.file("src/legacy/resources"))
}

val versionedMixins = buildList {
    if (stonecutter.current.parsed < "26.1") add("backport.BabySizeMixin")
    if (stonecutter.current.parsed >= "1.21.2") {
        add("entity.DolphinFishMixin")
    } else {
        add("entity.DolphinEntitySquishMixin")
        add("entity.GlowSquidEntitySquishMixin")
        add("entity.SquidEntitySquishMixin")
    }
    if (stonecutter.current.parsed < "1.21.6") add("entity.LeashMixin")
    if (stonecutter.current.parsed < "26.3") add("brewing.BrewingRecipeRegistryMixin")
    if (stonecutter.current.parsed >= "26.1") {
        listOf("BlocksMixin", "ItemsMixin", "AgeableMobMixin", "HoldingFlowerMixin").forEach { add("dandelion.$it") }
    }
    if (stonecutter.current.parsed >= "26.3") add("block.BedBlastMixin")
    if (stonecutter.current.parsed >= "26.4") add("entity.EffectImmunityMixin")
}

val versionedClientMixins =
    if (stonecutter.current.parsed >= "26.1") listOf("client.DonkeyRendererMixin")
    else listOf("backport.EntityRenderDispatcherMixin", "backport.EntityRenderersMixin")

tasks.processResources {
    if (stonecutter.current.parsed >= "26.1") exclude("**/backport/**")
    val values = mapOf(
        "version" to project.version,
        "minecraft" to project.property("mod.minecraft"),
        "versioned" to versionedMixins.joinToString("") { ",\n    \"$it\"" },
        "versionedClient" to versionedClientMixins.joinToString("") { ",\n    \"$it\"" },
    )
    inputs.properties(values)
    exclude("fabric.mod.json")
    filesMatching(listOf("META-INF/neoforge.mods.toml", "squish.mixins.json")) { expand(values) }
    if (stonecutter.current.parsed < "1.21.2") {
        filesMatching("data/squish/recipe/*.json") { duplicatesStrategy = DuplicatesStrategy.EXCLUDE }
    }
    if (stonecutter.current.parsed >= "26.3") {
        filesMatching("data/squish/advancement/**") { filter { it.replace("\"recipe\":", "\"recipes\":") } }
    }
}
