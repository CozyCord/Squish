package net.cozystudios.squish.util;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class WardenHeart {
    private WardenHeart() {}

    private static final Identifier HEART_OF_THE_DEEP = SquishId.of("deeperdarker", "heart_of_the_deep");

    public static boolean usesHeartOfTheDeep() {
        return Registries.ITEM.containsId(HEART_OF_THE_DEEP);
    }

    public static Item get() {
        return usesHeartOfTheDeep() ? Registries.ITEM.get(HEART_OF_THE_DEEP) : SquishItems.WARDEN_HEART;
    }

    public static boolean isHeart(ItemStack stack) {
        return stack.isOf(SquishItems.WARDEN_HEART) || stack.isOf(get());
    }

    public static void drop(Entity entity) {
        ItemEntity item = entity.dropStack(new ItemStack(get()), 0.3F);
        if (item != null) {
            item.setInvulnerable(true);
        }
    }
}
