package net.cozystudios.squish.registry.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class SquishBaseBlockItem extends BlockItem {

    public SquishBaseBlockItem(Block block, Properties settings) {
        super(block, settings);
    }

    @Override
    public Component getName(ItemStack stack) {
        return SquishBaseItem.applySquishStyle(super.getName(stack));
    }
}
