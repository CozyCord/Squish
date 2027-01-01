package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.util.SquishId;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;

public final class SquishItemGroup {

    private SquishItemGroup() {}

    public static void register() {
        Platform.register(Registries.ITEM_GROUP, SquishId.of("squish_group"), Platform.createTab()
                .displayName(Text.literal("Squish"))
                .icon(() -> new ItemStack(SquishItems.SQUISH_CANDY))
                .entries((displayContext, entries) -> {
                    entries.add(SquishItems.SQUISH_CANDY);
                    entries.add(SquishItems.BITTER_CANDY);
                    entries.add(SquishItems.EXPLOSIVE_CANDY);
                    entries.add(SquishItems.POPPY_CANDY);
                    entries.add(SquishItems.ENDER_CANDY);
                    entries.add(SquishItems.SKELLY_CANDY);
                    entries.add(SquishItems.SCULK_CANDY);
                    entries.add(SquishItems.DRAGON_CANDY);
                    entries.add(SquishItems.WITHER_CANDY);
                    entries.add(SquishItems.LOLLIPOP);
                    entries.add(SquishItems.SQUISH_ESSENCE);
                    entries.add(SquishItems.EXPLOSIVE_ESSENCE);
                    entries.add(SquishItems.POPPY_ESSENCE);
                    entries.add(SquishItems.ENDER_ESSENCE);
                    entries.add(SquishItems.SKELLY_ESSENCE);
                    entries.add(SquishItems.SCULK_ESSENCE);
                    entries.add(SquishItems.DRAGON_ESSENCE);
                    entries.add(SquishItems.WITHER_ESSENCE);
                    if (!WardenHeart.usesHeartOfTheDeep()) {
                        entries.add(SquishItems.WARDEN_HEART);
                    }
                    entries.add(SquishBlocks.BABY_DRAGON_EGG);
                    entries.add(SquishBlocks.BABY_WITHER_SKULL);
                    entries.add(SquishBlocks.MELTED_SUGAR_BLOCK);
                    entries.add(SquishBlocks.HARDENED_SUGAR_BLOCK);
                    entries.add(SquishItems.HARDENED_SUGAR_SHARD);
                    entries.add(SquishItems.BITTER_SUGAR_SHARD);
                    entries.add(SquishItems.SQUISH_GUIDEBOOK);
                })
                .build());
    }
}
