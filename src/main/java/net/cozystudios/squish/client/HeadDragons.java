package net.cozystudios.squish.client;

import net.cozystudios.squish.event.HeadDragonPacket;
import net.minecraft.entity.player.PlayerEntity;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class HeadDragons {
    private static final Set<UUID> CARRIERS = new HashSet<>();

    private HeadDragons() {}

    public static void update(HeadDragonPacket packet) {
        if (packet.carrying()) {
            CARRIERS.add(packet.player());
        } else {
            CARRIERS.remove(packet.player());
        }
    }

    public static void clear() {
        CARRIERS.clear();
    }

    public static boolean isCarrying(PlayerEntity player) {
        return CARRIERS.contains(player.getUuid());
    }
}
