plugins {
    java
    id("net.minecraftforge.gradle")
}

val game = stonecutter.current.version
val deobfuscated = stonecutter.current.parsed >= "26.1"
val javaVersion = if (deobfuscated) 25 else 21

version = "${property("mod.version")}+mc${property("mod.label")}"
base.archivesName = "squish-forge"

minecraft {
    if (!deobfuscated) mappings("official", game)
}

repositories {
    minecraft.mavenizer(this)
    maven(fg.forgeMaven)
    maven(fg.minecraftLibsMaven)
    mavenCentral()
    maven("https://maven.fabricmc.net/")
    maven("https://maven.blamejared.com")
}

val nested: Configuration by configurations.creating { isTransitive = false }

dependencies {
    implementation(minecraft.dependency("net.minecraftforge:forge:${property("deps.forge")}"))
    compileOnly("io.github.llamalad7:mixinextras-common:0.5.0")
    annotationProcessor("io.github.llamalad7:mixinextras-common:0.5.0")
    nested("io.github.llamalad7:mixinextras-forge:0.5.0")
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
    java.exclude("**/loader/fabric/**", "**/loader/neoforge/**")
    java.exclude(if (stonecutter.current.parsed >= "26.1") "**/backport/**" else "**/mixin/client/DonkeyRendererMixin.java")
    resources.srcDir(rootProject.file("src/forge/resources"))
    resources.srcDir(rootProject.file(if (stonecutter.current.parsed >= "26.3") "src/brewing/resources" else "src/loot/resources"))
    if (deobfuscated) resources.srcDir(rootProject.file("src/dandelion/resources"))
    if (deobfuscated) resources.srcDir(rootProject.file("src/dandelion-forge/resources"))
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
        listOf("BlocksMixin", "ItemsMixin", "AgeableMobMixin", "HoldingFlowerMixin", "ForgeAliasMixin").forEach { add("dandelion.$it") }
    }
    if (stonecutter.current.parsed >= "26.3") add("block.BedBlastMixin")
    if (stonecutter.current.parsed >= "26.4") add("entity.EffectImmunityMixin")
}

val packFormat = property("mod.pack").toString().toInt()

val versionedClientMixins =
    if (stonecutter.current.parsed >= "26.1") listOf("client.DonkeyRendererMixin")
    else listOf("backport.EntityRenderDispatcherMixin", "backport.EntityRenderersMixin")

tasks.processResources {
    if (stonecutter.current.parsed >= "26.1") exclude("**/backport/**")
    exclude("data/minecraft/villager_trade/**")
    val values = mapOf(
        "pack" to if (packFormat > 81) "\"min_format\": $packFormat,\n    \"max_format\": $packFormat" else "\"pack_format\": $packFormat",
        "version" to project.version,
        "minecraft" to project.property("mod.minecraft"),
        "versioned" to versionedMixins.joinToString("") { ",\n    \"$it\"" },
        "versionedClient" to versionedClientMixins.joinToString("") { ",\n    \"$it\"" },
    )
    inputs.properties(values)
    exclude("fabric.mod.json")
    filesMatching(listOf("META-INF/mods.toml", "pack.mcmeta", "squish.mixins.json")) { expand(values) }
    if (stonecutter.current.parsed < "1.21.2") {
        filesMatching("data/squish/recipe/*.json") { duplicatesStrategy = DuplicatesStrategy.EXCLUDE }
    }
    if (stonecutter.current.parsed >= "26.3") {
        filesMatching("data/squish/advancement/**") { filter { it.replace("\"recipe\":", "\"recipes\":") } }
    }
}

tasks.jar {
    manifest.attributes("MixinConfigs" to "squish.mixins.json")
    from(nested) { into("META-INF/jarjar") }
}
