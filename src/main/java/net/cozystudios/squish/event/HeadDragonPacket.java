package net.cozystudios.squish.event;

import net.cozystudios.squish.util.SquishId;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

import java.util.UUID;

public record HeadDragonPacket(UUID player, boolean carrying) {

    public static final Identifier ID = SquishId.of("head_dragon");

    public HeadDragonPacket(PacketByteBuf buf) {
        this(buf.readUuid(), buf.readBoolean());
    }

    public void write(PacketByteBuf buf) {
        buf.writeUuid(this.player);
        buf.writeBoolean(this.carrying);
    }
}
