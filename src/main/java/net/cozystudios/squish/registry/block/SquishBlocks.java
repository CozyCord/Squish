package net.cozystudios.squish.registry.block;

import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public final class SquishBlocks {

    public static final Block MELTED_SUGAR_BLOCK = register("melted_sugar", MeltedSugarBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .instrument(NoteBlockInstrument.BASS)
                    .strength(0.0f)
                    .speedFactor(0.4F)
                    .jumpFactor(0.5F)
                    .sound(SoundType.HONEY_BLOCK)
                    .noOcclusion()
                    .isValidSpawn((state, world, pos, entityType) -> false)
                    .isRedstoneConductor((state, world, pos) -> false)
                    .isSuffocating((state, world, pos) -> false)
                    .isViewBlocking(GameCompat::never));

    public static final Block HARDENED_SUGAR_BLOCK = register("hardened_sugar", Block::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.8f)
                    .sound(GameCompat.AMETHYST)
                    .noOcclusion());

    public static final Block BABY_DRAGON_EGG = register("baby_dragon_egg", BabyDragonEggBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.4f, 1200.0f)
                    .sound(SoundType.STONE)
                    .lightLevel(state -> 3)
                    .pushReaction(GameCompat.BREAKS_WHEN_PUSHED)
                    .forceSolidOn()
                    .noOcclusion());

    public static final Block BABY_WITHER_SKULL = register("baby_wither_skull", BabyWitherSkullBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.4f, 1200.0f)
                    .sound(SoundType.BONE_BLOCK)
                    .pushReaction(GameCompat.BREAKS_WHEN_PUSHED)
                    .forceSolidOn()
                    .noOcclusion());

    private SquishBlocks() {}

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> block, BlockBehaviour.Properties settings) {
        //? if >=1.21.2 {
        /*settings.setId(ResourceKey.create(Registries.BLOCK, SquishId.of(name)));
        *///?}
        return Registry.register(BuiltInRegistries.BLOCK, SquishId.of(name), block.apply(settings));
    }

    public static void register() {
    }
}
