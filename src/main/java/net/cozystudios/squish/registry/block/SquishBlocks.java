package net.cozystudios.squish.registry.block;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
//? if <=1.20.4 {
import net.minecraft.block.enums.Instrument;
//?}
import net.minecraft.registry.Registries;
import net.minecraft.sound.BlockSoundGroup;

public final class SquishBlocks {

    public static final Block MELTED_SUGAR_BLOCK = register("melted_sugar", new MeltedSugarBlock(AbstractBlock.Settings.create()
            .mapColor(MapColor.ORANGE)
            //? if <=1.20.4 {
            .instrument(Instrument.BASS)
            //?}
            .strength(0.0f)
            .velocityMultiplier(0.4F)
            .jumpVelocityMultiplier(0.5F)
            .sounds(BlockSoundGroup.HONEY)
            .nonOpaque()
            .allowsSpawning((state, world, pos, entityType) -> false)
            .solidBlock((state, world, pos) -> false)
            .suffocates((state, world, pos) -> false)
            .blockVision((state, world, pos) -> false)));

    public static final Block HARDENED_SUGAR_BLOCK = register("hardened_sugar", new Block(AbstractBlock.Settings.create()
            .mapColor(MapColor.ORANGE)
            .strength(0.8f)
            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
            .nonOpaque()));

    public static final Block BABY_DRAGON_EGG = register("baby_dragon_egg", new BabyDragonEggBlock(AbstractBlock.Settings.create()
            .mapColor(MapColor.BLACK)
            .strength(0.4f, 1200.0f)
            .sounds(BlockSoundGroup.STONE)
            .luminance(state -> 3)
            .pistonBehavior(PistonBehavior.DESTROY)
            .solid()
            .nonOpaque()));

    public static final Block BABY_WITHER_SKULL = register("baby_wither_skull", new BabyWitherSkullBlock(AbstractBlock.Settings.create()
            .mapColor(MapColor.BLACK)
            .strength(0.4f, 1200.0f)
            .sounds(BlockSoundGroup.BONE)
            .pistonBehavior(PistonBehavior.DESTROY)
            .solid()
            .nonOpaque()));

    private SquishBlocks() {}

    private static Block register(String name, Block block) {
        return Platform.register(Registries.BLOCK, SquishId.of(name), block);
    }

    public static void register() {
    }
}
