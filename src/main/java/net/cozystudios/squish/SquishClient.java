package net.cozystudios.squish;

import net.cozystudios.squish.registry.item.SquishBaseItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public final class SquishClient {

    private SquishClient() {}

    public static void styleTooltip(ItemStack stack, List<Component> lines) {
        if (!lines.isEmpty() && BuiltInRegistries.ITEM.getKey(stack.getItem()).getNamespace().equals(Squish.MOD_ID)) {
            lines.set(0, SquishBaseItem.applySquishStyle(lines.get(0)));
        }
    }
}
