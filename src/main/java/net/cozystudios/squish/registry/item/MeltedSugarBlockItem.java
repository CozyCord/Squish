package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.util.StackNbt;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class MeltedSugarBlockItem extends SquishBaseBlockItem {

    public MeltedSugarBlockItem(Block block, Properties settings) {
        super(block, settings);
    }

    @Override
    public Component getName(ItemStack stack) {
        if (!StackNbt.getBoolean(stack, "Preserved")) return super.getName(stack);
        return SquishBaseItem.applySquishStyle(Component.translatable("block.squish.waxed_melted_sugar_block"));
    }
}
