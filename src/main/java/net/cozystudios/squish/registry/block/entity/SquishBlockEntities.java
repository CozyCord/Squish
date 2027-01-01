package net.cozystudios.squish.registry.block.entity;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.Squish;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.cozystudios.squish.registry.block.SquishBlocks;

public class SquishBlockEntities {
    public static BlockEntityType<MeltedSugarBlockEntity> MELTED_SUGAR_BE;

    public static void register() {
        MELTED_SUGAR_BE = Platform.register(
                Registries.BLOCK_ENTITY_TYPE,
                SquishId.of(Squish.MOD_ID, "melted_sugar"),
                BlockEntityType.Builder.create(MeltedSugarBlockEntity::new, SquishBlocks.MELTED_SUGAR_BLOCK).build(null)
        );
    }
}
