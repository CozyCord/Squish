package net.cozystudios.squish.registry.entity.wither;

import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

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
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        LivingEntity target = this.wither.getTarget();
        return target != null && target.isAlive() && !this.wither.isSitting() && this.isNearOwner(target);
    }

    @Override
    public boolean shouldContinue() {
        return this.canStart() && EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.test(this.wither.getTarget());
    }

    private boolean isNearOwner(LivingEntity target) {
        LivingEntity owner = this.wither.getOwner();
        return owner == null || owner.getWorld() != this.wither.getWorld() || owner.squaredDistanceTo(target) <= LEASH_DISTANCE;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.pathCountdown = 0;
        this.cooldown = Math.max(this.cooldown, 10);
        this.wither.setAttacking(true);
    }

    @Override
    public void stop() {
        this.wither.setTarget(null);
        this.wither.setAttacking(false);
        this.wither.getNavigation().stop();
    }

    @Override
    public void tick() {
        LivingEntity target = this.wither.getTarget();
        if (target == null) return;

        this.wither.getLookControl().lookAt(target, 30.0F, 30.0F);
        this.cooldown--;

        if (this.wither.squaredDistanceTo(target) <= SHOOTING_DISTANCE && this.wither.canSee(target)) {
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

    private Vec3d keepDistance(LivingEntity target) {
        Vec3d offset = target.getPos().subtract(this.wither.getPos());
        double distance = offset.horizontalLength();
        double speed = distance < CLOSEST ? -0.16 : distance > FARTHEST ? 0.14 : 0.0;
        Vec3d direction = distance < 1.0E-3 ? Vec3d.ZERO : new Vec3d(offset.x / distance, 0.0, offset.z / distance);
        double rise = MathHelper.clamp((offset.y + 1.0) * 0.15, -0.15, 0.15);
        return direction.multiply(speed).add(0.0, rise, 0.0);
    }
}
