package net.cozystudios.squish.util;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public final class CandyTargeting {
    private static final double REACH = 3.5;
    private static final double LENIENCY = 0.3;

    private CandyTargeting() {}

    @Nullable
    public static LivingEntity find(Player user, Predicate<LivingEntity> filter) {
        Vec3 start = user.getEyePosition();
        Vec3 end = start.add(user.getViewVector(1.0F).scale(REACH));
        end = user.level().clip(new ClipContext(start, end,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, user)).getLocation();

        LivingEntity closest = null;
        double closestDistance = Double.MAX_VALUE;

        for (LivingEntity entity : user.level().getEntitiesOfClass(LivingEntity.class,
                new AABB(start, end).inflate(1.0), e -> e != user && e.isAlive() && filter.test(e))) {
            AABB box = entity.getBoundingBox().inflate(LENIENCY);
            Vec3 hit = box.contains(start) ? start : box.clip(start, end).orElse(null);
            if (hit == null || !user.hasLineOfSight(entity)) continue;

            double distance = hit.distanceToSqr(start);
            if (distance < closestDistance) {
                closestDistance = distance;
                closest = entity;
            }
        }

        return closest;
    }
}
