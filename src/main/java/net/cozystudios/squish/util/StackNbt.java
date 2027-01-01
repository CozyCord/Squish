package net.cozystudios.squish.util;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import java.util.function.Consumer;

public final class StackNbt {

    private StackNbt() {}

    public static CompoundTag get(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }

    private static void edit(ItemStack stack, Consumer<CompoundTag> change) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, change);
    }

    public static void putInt(ItemStack stack, String key, int value) {
        edit(stack, nbt -> nbt.putInt(key, value));
    }

    public static void putBoolean(ItemStack stack, String key, boolean value) {
        edit(stack, nbt -> nbt.putBoolean(key, value));
    }

    public static void remove(ItemStack stack, String key) {
        if (hasKey(stack, key)) edit(stack, nbt -> nbt.remove(key));
    }

    public static int getInt(ItemStack stack, String key) {
        //? if >=1.21.5 {
        /*return get(stack).getIntOr(key, 0);
        *///?} else {
        return get(stack).getInt(key);
        //?}
    }

    public static boolean getBoolean(ItemStack stack, String key) {
        //? if >=1.21.5 {
        /*return get(stack).getBooleanOr(key, false);
        *///?} else {
        return get(stack).getBoolean(key);
        //?}
    }

    public static boolean hasKey(ItemStack stack, String key) {
        return get(stack).contains(key);
    }
}
