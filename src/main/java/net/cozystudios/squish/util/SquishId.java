package net.cozystudios.squish.util;

import net.cozystudios.squish.Squish;
import net.minecraft.resources.ResourceLocation;

public final class SquishId {

    private SquishId() {}

    public static ResourceLocation of(String path) {
        return of(Squish.MOD_ID, path);
    }

    public static ResourceLocation of(String namespace, String path) {
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
    }

    public static ResourceLocation parse(String id) {
        return ResourceLocation.parse(id);
    }
}
