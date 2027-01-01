package net.cozystudios.squish.event;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.save.SquishFirstJoinBookState;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

public final class PlayerJoinHandler {

    private PlayerJoinHandler() {}

    public static void handleJoin(ServerPlayerEntity player, MinecraftServer server) {
        HeadDragonHandler.send(player, player);
        var state = SquishFirstJoinBookState.get(server);

        if (state.markIfNew(player.getUuid())) {
            ItemStack book = new ItemStack(SquishItems.SQUISH_GUIDEBOOK);

            if (!player.getInventory().insertStack(book)) {
                player.dropItem(book, false);
            }
        }
    }
}
