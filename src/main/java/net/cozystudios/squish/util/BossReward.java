package net.cozystudios.squish.util;

import com.mojang.serialization.Codec;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;

public enum BossReward implements StringRepresentable {
    DRAGON_EGG("dragon_egg"),
    WITHER_SKULL("wither_skull"),
    WARDEN_HEART("warden_heart");

    public static final Codec<BossReward> CODEC = StringRepresentable.fromEnum(BossReward::values);

    private final String name;

    BossReward(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }

    public ItemStack createStack() {
        return switch (this) {
            case DRAGON_EGG -> new ItemStack(SquishBlocks.BABY_DRAGON_EGG);
            case WITHER_SKULL -> new ItemStack(SquishBlocks.BABY_WITHER_SKULL);
            case WARDEN_HEART -> new ItemStack(WardenHeart.get());
        };
    }

    public Component getEarnedMessage() {
        return Component.translatable("message.squish." + this.name + "_earned");
    }

    public Component getNoRoomMessage() {
        return Component.translatable("message.squish." + this.name + "_no_room");
    }
}
