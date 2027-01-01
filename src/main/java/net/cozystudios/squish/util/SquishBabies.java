package net.cozystudios.squish.util;

import net.cozystudios.squish.registry.entity.*;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.minecraft.entity.Entity;

public final class SquishBabies {
    private SquishBabies() {}

    public static boolean isBaby(Entity entity) {
        return entity instanceof BabyCreeperEntity
                || entity instanceof BabyIronGolemEntity
                || entity instanceof BabyEndermanEntity
                || entity instanceof BabySkeletonEntity
                || entity instanceof BabyWardenEntity
                || entity instanceof FlyingCompanionEntity;
    }
}
