package net.cozystudios.squish.event;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public class PlayerJoinHandler {
    public static void handleJoin(ServerPlayer player, MinecraftServer server) {
        giveGuideBook(player, server);
        HeadDragonHandler.send(player, player);
    }

    private static void giveGuideBook(ServerPlayer player, MinecraftServer server) {
        var state = net.cozystudios.squish.save.SquishFirstJoinBookState.get(server);

        if (state.markIfNew(player.getUUID())) {
            ItemStack book = new ItemStack(SquishItems.SQUISH_GUIDEBOOK);

            if (!player.getInventory().add(book)) {
                GameCompat.throwItem(player, book);
            }
        }
    }
}
