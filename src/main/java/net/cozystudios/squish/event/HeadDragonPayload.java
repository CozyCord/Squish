package net.cozystudios.squish.event;

import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import java.util.UUID;

public record HeadDragonPayload(UUID player, boolean carrying) implements CustomPacketPayload {

    public static final Type<HeadDragonPayload> TYPE = new Type<>(SquishId.of("head_dragon"));
    public static final StreamCodec<RegistryFriendlyByteBuf, HeadDragonPayload> CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, HeadDragonPayload::player,
            ByteBufCodecs.BOOL, HeadDragonPayload::carrying,
            HeadDragonPayload::new);

    @Override
    public Type<HeadDragonPayload> type() {
        return TYPE;
    }
}
