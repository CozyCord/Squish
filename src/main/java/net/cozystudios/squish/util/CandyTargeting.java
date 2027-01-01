package net.cozystudios.squish.util;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.Nullable;

import java.util.function.Predicate;

public final class CandyTargeting {
    private static final double REACH = 3.5;
    private static final double LENIENCY = 0.3;

    private CandyTargeting() {}

    @Nullable
    public static LivingEntity find(PlayerEntity user, Predicate<LivingEntity> filter) {
        Vec3d start = user.getEyePos();
        Vec3d end = start.add(user.getRotationVec(1.0F).multiply(REACH));
        end = user.getWorld().raycast(new RaycastContext(start, end,
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, user)).getPos();

        LivingEntity closest = null;
        double closestDistance = Double.MAX_VALUE;

        for (LivingEntity entity : user.getWorld().getEntitiesByClass(LivingEntity.class,
                new Box(start, end).expand(1.0), e -> e != user && e.isAlive() && filter.test(e))) {
            Box box = entity.getBoundingBox().expand(LENIENCY);
            Vec3d hit = box.contains(start) ? start : box.raycast(start, end).orElse(null);
            if (hit == null || !user.canSee(entity)) continue;

            double distance = hit.squaredDistanceTo(start);
            if (distance < closestDistance) {
                closestDistance = distance;
                closest = entity;
            }
        }

        return closest;
    }
}
