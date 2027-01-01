package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.client.guidebook.GuidebookScreen;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SquishGuidebookItem extends SquishBaseItem {

    public SquishGuidebookItem(Properties settings) {
        super(settings);
    }

    @Override
    protected InteractionResult onUse(Level world, Player user, InteractionHand hand) {
        if (world.isClientSide()) GuidebookScreen.open();
        return GameCompat.success(world);
    }
}
