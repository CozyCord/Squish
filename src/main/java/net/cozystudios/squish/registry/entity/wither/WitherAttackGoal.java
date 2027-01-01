package net.cozystudios.squish.registry.entity.wither;

import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class WitherAttackGoal extends Goal {

    private static final double LEASH_DISTANCE = 576.0;
    private static final double SHOOTING_DISTANCE = 100.0;
    private static final double CLOSEST = 3.5;
    private static final double FARTHEST = 7.0;
    private static final int COOLDOWN = 30;

    private final BabyWitherEntity wither;
    private int pathCountdown;
    private int cooldown;

    public WitherAttackGoal(BabyWitherEntity wither) {
        this.wither = wither;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.wither.getTarget();
        return target != null && target.isAlive() && !this.wither.isOrderedToSit() && this.isNearOwner(target);
    }

    @Override
    public boolean canContinueToUse() {
        return this.canUse() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(this.wither.getTarget());
    }

    private boolean isNearOwner(LivingEntity target) {
        LivingEntity owner = this.wither.getOwner();
        return owner == null || owner.level() != this.wither.level() || owner.distanceToSqr(target) <= LEASH_DISTANCE;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.pathCountdown = 0;
        this.cooldown = Math.max(this.cooldown, 10);
        this.wither.setAggressive(true);
    }

    @Override
    public void stop() {
        this.wither.setTarget(null);
        this.wither.setAggressive(false);
        this.wither.getNavigation().stop();
    }

    @Override
    public void tick() {
        LivingEntity target = this.wither.getTarget();
        if (target == null) return;

        this.wither.getLookControl().setLookAt(target, 30.0F, 30.0F);
        this.cooldown--;

        if (this.wither.distanceToSqr(target) <= SHOOTING_DISTANCE && this.wither.hasLineOfSight(target)) {
            this.pathCountdown = 0;
            this.wither.getNavigation().stop();
            this.wither.steer(this.keepDistance(target), target);
            if (this.cooldown <= 0) {
                this.cooldown = COOLDOWN;
                this.wither.startShot();
            }
        } else if (--this.pathCountdown <= 0) {
            this.pathCountdown = 8;
            this.wither.moveToward(target, 1.0, 1.0, true);
        }
    }

    private Vec3 keepDistance(LivingEntity target) {
        Vec3 offset = target.position().subtract(this.wither.position());
        double distance = offset.horizontalDistance();
        double speed = distance < CLOSEST ? -0.16 : distance > FARTHEST ? 0.14 : 0.0;
        Vec3 direction = distance < 1.0E-3 ? Vec3.ZERO : new Vec3(offset.x / distance, 0.0, offset.z / distance);
        double rise = Math.clamp((offset.y + 1.0) * 0.15, -0.15, 0.15);
        return direction.scale(speed).add(0.0, rise, 0.0);
    }
}
