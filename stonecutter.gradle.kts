plugins {
    id("dev.kikugie.stonecutter")
    id("net.fabricmc.fabric-loom") version "1.20.2" apply false
    id("net.fabricmc.fabric-loom-remap") version "1.20.2" apply false
    id("net.neoforged.moddev") version "2.0.152" apply false
    id("net.minecraftforge.gradle") version "7.0.42" apply false
}

stonecutter active "1.21.1"

val movedIn1215 = mapOf(
    "animal.Sheep" to "animal.sheep.Sheep",
    "animal.Wolf" to "animal.wolf.Wolf",
)

val movedIn12111 = mapOf(
    "animal.Cat" to "animal.feline.Cat",
    "animal.Chicken" to "animal.chicken.Chicken",
    "animal.Cow" to "animal.cow.Cow",
    "animal.Dolphin" to "animal.dolphin.Dolphin",
    "animal.IronGolem" to "animal.golem.IronGolem",
    "animal.Pig" to "animal.pig.Pig",
    "animal.Rabbit" to "animal.rabbit.Rabbit",
    "animal.Squid" to "animal.squid.Squid",
    "animal.WaterAnimal" to "animal.fish.WaterAnimal",
    "animal.Turtle" to "animal.turtle.Turtle",
    "animal.Bee" to "animal.bee.Bee",
    "animal.Fox" to "animal.fox.Fox",
    "animal.MushroomCow" to "animal.cow.MushroomCow",
    "animal.Ocelot" to "animal.feline.Ocelot",
    "animal.Panda" to "animal.panda.Panda",
    "animal.PolarBear" to "animal.polarbear.PolarBear",
    "monster.Zombie" to "monster.zombie.Zombie",
    "monster.Husk" to "monster.zombie.Husk",
    "monster.Drowned" to "monster.zombie.Drowned",
    "monster.ZombieVillager" to "monster.zombie.ZombieVillager",
    "monster.ZombifiedPiglin" to "monster.zombie.ZombifiedPiglin",
    "npc.Villager" to "npc.villager.Villager",
    "npc.VillagerDataHolder" to "npc.villager.VillagerDataHolder",
    "boss.EnderDragonPart" to "boss.enderdragon.EnderDragonPart",
    "monster.Skeleton" to "monster.skeleton.Skeleton",
    "npc.AbstractVillager" to "npc.villager.AbstractVillager",
    "projectile.ThrowableItemProjectile" to "projectile.throwableitemprojectile.ThrowableItemProjectile",
)

stonecutter parameters {
    val loader = current.project.substringAfter('-', "fabric")
    for (name in listOf("fabric", "neoforge", "forge")) constants[name] = loader == name
    constants["jei"] = current.version !in listOf("1.21.3", "1.21.4")

    fun move(since: String, from: String, to: String) = replacements.string(current.parsed >= since) { replace(from, to) }

    fun moveEntity(since: String, from: String, to: String) {
        move(since, "net.minecraft.world.entity.$from;", "net.minecraft.world.entity.$to;")
        val slashed = from.replace('.', '/')
        move(since, "Lnet/minecraft/world/entity/$slashed;", "Lnet/minecraft/world/entity/${to.replace('.', '/')};")
    }

    movedIn1215.forEach { (from, to) -> moveEntity("1.21.5", from, to) }
    movedIn12111.forEach { (from, to) -> moveEntity("1.21.11", from, to) }
    move("1.21.11", "world.entity.animal.horse.", "world.entity.animal.equine.")
    move("1.21.11", "world.entity.GlowSquid;", "world.entity.animal.squid.GlowSquid;")
    move("1.21.11", "client.model.PlayerModel;", "client.model.player.PlayerModel;")
    move("1.21.11", "client.renderer.RenderType;", "client.renderer.rendertype.RenderType;")
    move("1.21.11", "ResourceLocation", "Identifier")
    move("1.21.2", "true, this::isThreat)", "true, (target, level) -> this.isThreat(target))")
    move("1.21.5", "MobEffects.CONFUSION", "MobEffects.NAUSEA")
    move("1.21.5", "MobEffects.HARM", "MobEffects.INSTANT_DAMAGE")
    move("1.21.5", "MobEffects.DAMAGE_BOOST", "MobEffects.STRENGTH")
    move("1.21.5", "MobEffects.DAMAGE_RESISTANCE", "MobEffects.RESISTANCE")
    move("26.1", "client.renderer.state.CameraRenderState;", "client.renderer.state.level.CameraRenderState;")
    move("26.1", "GuiGraphics", "GuiGraphicsExtractor")
    move("26.1", "EndDragonFight", "EnderDragonFight")
    move("26.1", "PathType.DANGER_FIRE", "PathType.FIRE_IN_NEIGHBOR")
    move("26.1", "PathType.DAMAGE_FIRE", "PathType.FIRE")
    move("26.1", "client.rendering.v1.EntityModelLayerRegistry;", "client.rendering.v1.ModelLayerRegistry;")
    move("26.1", "EntityModelLayerRegistry.register", "ModelLayerRegistry.register")
    move("26.1", "fabric.api.itemgroup.v1.FabricItemGroup;", "fabric.api.creativetab.v1.FabricCreativeModeTab;")
    move("26.1", "FabricItemGroup.builder", "FabricCreativeModeTab.builder")
    replacements.regex(current.parsed >= "26.2") {
        replace("\\bEntityType\\.([A-Z_]{2,})\\b", "EntityTypes.$1", "\\bEntityTypes\\.([A-Z_]{2,})\\b", "EntityType.$1")
    }
    move("26.3", "monster.EnderMan;", "monster.Enderman;")
    move("26.3", "instanceof EnderMan ", "instanceof Enderman ")
    move("26.4", "level.block.SoundType;", "level.block.sounds.BlockSoundSets;")
    move("26.4", ".sound(SoundType.", ".sound(BlockSoundSets.")
    move("26.4", "client.renderer.RenderPipelines;", "client.renderer.pipeline.RenderPipelines;")
}
