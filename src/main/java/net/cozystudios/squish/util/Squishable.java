package net.cozystudios.squish.util;

import net.minecraft.network.syncher.EntityDataAccessor;

public interface Squishable {
    boolean squish$isSquished();
    void squish$setSquished(boolean squished);

    default boolean squish$isSquishData(EntityDataAccessor<?> data) { return false; }
    default boolean squish$isUnsquishing() { return false; }
    default void squish$setUnsquishing(boolean unsquishing) { }
}
