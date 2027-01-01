//? if >=26.1 {
/*package net.cozystudios.squish.util;

import net.cozystudios.squish.loader.Platform;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Collection;

public final class GoldenDandelion {

    private static final ResourceLocation FLOWER = id("golden_dandelion");
    private static final ResourceLocation POTTED = id("potted_golden_dandelion");

    private GoldenDandelion() {}

    public static void replaceBlocks() {
        Platform.addAlias(BuiltInRegistries.BLOCK, FLOWER, id("dandelion"));
        Platform.addAlias(BuiltInRegistries.BLOCK, POTTED, id("potted_dandelion"));
    }

    public static void replaceItem() {
        Platform.addAlias(BuiltInRegistries.ITEM, FLOWER, id("dandelion"));
    }

    public static Object resolve(Object name) {
        if (FLOWER.equals(name)) return id("dandelion");
        return POTTED.equals(name) ? id("potted_dandelion") : name;
    }

    public static void hide(Collection<ItemStack> stacks) {
        stacks.removeIf(stack -> stack.is(Items.DANDELION));
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }
}
*///?}
