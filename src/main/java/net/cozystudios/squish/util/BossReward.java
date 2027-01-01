package net.cozystudios.squish.util;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public enum BossReward {
    DRAGON_EGG("dragon_egg"),
    WITHER_SKULL("wither_skull"),
    WARDEN_HEART("warden_heart");

    private final String name;

    BossReward(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public ItemStack createStack() {
        return switch (this) {
            case DRAGON_EGG -> new ItemStack(SquishBlocks.BABY_DRAGON_EGG);
            case WITHER_SKULL -> new ItemStack(SquishBlocks.BABY_WITHER_SKULL);
            case WARDEN_HEART -> new ItemStack(WardenHeart.get());
        };
    }

    public Text getEarnedMessage() {
        return Text.translatable("message.squish." + this.name + "_earned");
    }

    public Text getNoRoomMessage() {
        return Text.translatable("message.squish." + this.name + "_no_room");
    }
}
