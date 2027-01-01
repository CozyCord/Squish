package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.util.SquishId;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class SquishItemGroup {

    private SquishItemGroup() {}

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, SquishId.of("squish_group"), Platform.createTab()
                .title(Component.literal("Squish"))
                .icon(() -> new ItemStack(SquishItems.SQUISH_CANDY))
                .displayItems((displayContext, entries) -> {
                    entries.accept(SquishItems.SQUISH_CANDY);
                    entries.accept(SquishItems.BITTER_CANDY);
                    entries.accept(SquishItems.EXPLOSIVE_CANDY);
                    entries.accept(SquishItems.POPPY_CANDY);
                    entries.accept(SquishItems.ENDER_CANDY);
                    entries.accept(SquishItems.SKELLY_CANDY);
                    entries.accept(SquishItems.SCULK_CANDY);
                    entries.accept(SquishItems.DRAGON_CANDY);
                    entries.accept(SquishItems.WITHER_CANDY);
                    entries.accept(SquishItems.LOLLIPOP);
                    entries.accept(SquishItems.SQUISH_ESSENCE);
                    entries.accept(SquishItems.EXPLOSIVE_ESSENCE);
                    entries.accept(SquishItems.POPPY_ESSENCE);
                    entries.accept(SquishItems.ENDER_ESSENCE);
                    entries.accept(SquishItems.SKELLY_ESSENCE);
                    entries.accept(SquishItems.SCULK_ESSENCE);
                    entries.accept(SquishItems.DRAGON_ESSENCE);
                    entries.accept(SquishItems.WITHER_ESSENCE);
                    if (!WardenHeart.usesHeartOfTheDeep()) {
                        entries.accept(SquishItems.WARDEN_HEART);
                    }
                    entries.accept(SquishBlocks.BABY_DRAGON_EGG);
                    entries.accept(SquishBlocks.BABY_WITHER_SKULL);
                    entries.accept(SquishBlocks.MELTED_SUGAR_BLOCK);
                    entries.accept(SquishBlocks.HARDENED_SUGAR_BLOCK);
                    entries.accept(SquishItems.HARDENED_SUGAR_SHARD);
                    entries.accept(SquishItems.BITTER_SUGAR_SHARD);
                    entries.accept(SquishItems.SQUISH_GUIDEBOOK);
                })
                .build());
    }
}
