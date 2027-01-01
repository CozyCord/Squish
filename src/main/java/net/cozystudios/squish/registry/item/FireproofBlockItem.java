package net.cozystudios.squish.registry.item;

import net.minecraft.block.Block;

public class FireproofBlockItem extends SquishBaseBlockItem {
    public FireproofBlockItem(Block block, Settings settings) {
        super(block, settings.fireproof());
    }
}
