package net.cozystudios.squish.registry.entity.dragon;

import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.predicate.entity.EntityPredicates;

import java.util.EnumSet;

public class DragonAttackGoal extends Goal {

    private static final double LEASH_DISTANCE = 576.0;

    private final BabyEnderDragonEntity dragon;
    private int pathCountdown;
    private int biteCooldown;
    private int breathCooldown;

    public DragonAttackGoal(BabyEnderDragonEntity dragon) {
        this.dragon = dragon;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        LivingEntity target = this.dragon.getTarget();
        return target != null && target.isAlive() && !this.dragon.isSitting() && this.isNearOwner(target);
    }

    @Override
    public boolean shouldContinue() {
        LivingEntity target = this.dragon.getTarget();
        return this.canStart() && EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.test(target);
    }

    private boolean isNearOwner(LivingEntity target) {
        LivingEntity owner = this.dragon.getOwner();
        return owner == null || owner.getWorld() != this.dragon.getWorld() || owner.squaredDistanceTo(target) <= LEASH_DISTANCE;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.pathCountdown = 0;
        this.breathCooldown = Math.max(this.breathCooldown, 20);
        this.dragon.setAttacking(true);
    }

    @Override
    public void stop() {
        this.dragon.setTarget(null);
        this.dragon.setAttacking(false);
        this.dragon.getNavigation().stop();
    }

    @Override
    public void tick() {
        LivingEntity target = this.dragon.getTarget();
        if (target == null) return;

        this.dragon.getLookControl().lookAt(target, 30.0F, 30.0F);
        if (this.dragon.isFlying()) this.dragon.requestFlight();
        this.biteCooldown--;
        this.breathCooldown--;

        if (this.dragon.isBreathing()) {
            this.dragon.getNavigation().stop();
            return;
        }

        double distance = this.dragon.squaredDistanceTo(target);
        double reach = this.dragon.getWidth() * this.dragon.getWidth() * 4.0 + target.getWidth();
        boolean inReach = distance <= reach;

        if (--this.pathCountdown <= 0) {
            this.pathCountdown = distance > 256.0 ? 12 : 6;
            boolean fly = distance > 25.0 || !target.isOnGround() || Math.abs(target.getY() - this.dragon.getY()) > 1.2;
            this.dragon.moveToward(target, 1.25, 0.9, fly);
        }

        if (inReach && this.biteCooldown <= 0 && this.dragon.canSee(target)) {
            this.biteCooldown = 20;
            this.dragon.tryAttack(target);
        } else if (this.breathCooldown <= 0 && this.biteCooldown <= 8 && distance <= 36.0 && this.dragon.canSee(target)) {
            this.breathCooldown = 120 + this.dragon.getRandom().nextInt(60);
            this.dragon.startBreath();
        }
    }
}
