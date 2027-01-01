//? if fabric {
package net.cozystudios.squish.loader.fabric.datagen;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ModelIds;
import net.minecraft.data.client.Models;

public class SquishModelProvider extends FabricModelProvider {
    public SquishModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(SquishBlocks.MELTED_SUGAR_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(SquishBlocks.HARDENED_SUGAR_BLOCK);
        blockStateModelGenerator.registerSimpleState(SquishBlocks.BABY_DRAGON_EGG);
        blockStateModelGenerator.registerParentedItemModel(SquishBlocks.BABY_DRAGON_EGG, ModelIds.getBlockModelId(SquishBlocks.BABY_DRAGON_EGG));
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(SquishBlocks.BABY_WITHER_SKULL);
        blockStateModelGenerator.registerParentedItemModel(SquishBlocks.BABY_WITHER_SKULL, ModelIds.getBlockModelId(SquishBlocks.BABY_WITHER_SKULL));
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(SquishItems.SQUISH_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.LOLLIPOP, Models.GENERATED);
        itemModelGenerator.register(SquishItems.SQUISH_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.HARDENED_SUGAR_SHARD, Models.GENERATED);
        itemModelGenerator.register(SquishItems.BITTER_SUGAR_SHARD, Models.GENERATED);
        itemModelGenerator.register(SquishItems.BITTER_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.EXPLOSIVE_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.EXPLOSIVE_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.POPPY_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.POPPY_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.ENDER_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.ENDER_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.SKELLY_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.SKELLY_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.SCULK_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.SCULK_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.DRAGON_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.DRAGON_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.WITHER_CANDY, Models.GENERATED);
        itemModelGenerator.register(SquishItems.WITHER_ESSENCE, Models.GENERATED);
        itemModelGenerator.register(SquishItems.WARDEN_HEART, Models.GENERATED);
    }
}
//? }
