package net.cozystudios.squish.client;

import net.cozystudios.squish.event.HeadDragonPayload;
import net.minecraft.world.entity.player.Player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class HeadDragons {
    private static final Set<UUID> CARRIERS = new HashSet<>();

    private HeadDragons() {}

    public static void update(HeadDragonPayload payload) {
        if (payload.carrying()) {
            CARRIERS.add(payload.player());
        } else {
            CARRIERS.remove(payload.player());
        }
    }

    public static void clear() {
        CARRIERS.clear();
    }

    public static boolean isCarrying(Player player) {
        return CARRIERS.contains(player.getUUID());
    }
}
