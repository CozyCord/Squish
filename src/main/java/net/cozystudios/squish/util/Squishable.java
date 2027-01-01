package net.cozystudios.squish.util;

import net.minecraft.entity.data.TrackedData;

public interface Squishable {
    boolean squish$isSquished();
    void squish$setSquished(boolean squished);

    default boolean squish$isSquishData(TrackedData<?> data) { return false; }
    default boolean squish$isUnsquishing() { return false; }
    default void squish$setUnsquishing(boolean unsquishing) { }
}