package net.cozystudios.squish.registry.block.entity;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class SquishBlockEntities {

    public static final BlockEntityType<MeltedSugarBlockEntity> MELTED_SUGAR_BE = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            SquishId.of("melted_sugar"),
            Platform.createBlockEntityType(MeltedSugarBlockEntity::new, SquishBlocks.MELTED_SUGAR_BLOCK)
    );

    public static void register() {
    }
}
