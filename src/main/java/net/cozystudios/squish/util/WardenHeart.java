package net.cozystudios.squish.util;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class WardenHeart {
    private WardenHeart() {}

    private static final ResourceLocation HEART_OF_THE_DEEP = SquishId.of("deeperdarker", "heart_of_the_deep");

    public static boolean usesHeartOfTheDeep() {
        return BuiltInRegistries.ITEM.containsKey(HEART_OF_THE_DEEP);
    }

    public static Item get() {
        return usesHeartOfTheDeep() ? GameCompat.getItem(HEART_OF_THE_DEEP) : SquishItems.WARDEN_HEART;
    }

    public static boolean isHeart(ItemStack stack) {
        return stack.is(SquishItems.WARDEN_HEART) || stack.is(get());
    }

    public static void drop(Entity entity) {
        ItemEntity item = GameCompat.drop(entity, new ItemStack(get()), 0.3F);
        if (item != null) {
            GameCompat.protect(item);
        }
    }
}
