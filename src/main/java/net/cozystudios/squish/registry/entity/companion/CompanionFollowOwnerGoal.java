package net.cozystudios.squish.registry.entity.companion;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class CompanionFollowOwnerGoal extends Goal {

    private static final double START_DISTANCE = 25.0;
    private static final double STOP_DISTANCE = 7.0;
    private static final double TELEPORT_DISTANCE = 144.0;
    private static final double GLIDE_TELEPORT_DISTANCE = 576.0;
    private static final double MAX_GLIDE_SPEED = 3.5;
    private static final int BLOCKED_LIMIT = 80;

    private final FlyingCompanionEntity companion;
    @Nullable
    private LivingEntity owner;
    @Nullable
    private Vec3 lastOwnerPos;
    private Vec3 ownerVelocity = Vec3.ZERO;
    private int countdown;
    private int blockedTicks;

    public CompanionFollowOwnerGoal(FlyingCompanionEntity companion) {
        this.companion = companion;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity owner = this.companion.getOwner();
        if (owner == null || !this.canFollow(owner)) return false;
        if (!owner.isFallFlying() && this.companion.distanceToSqr(owner) < START_DISTANCE && !this.isOnAnotherFloor(owner)) return false;
        this.owner = owner;
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.owner == null || this.owner.isRemoved() || !this.canFollow(this.owner)) return false;
        return isAirborne(this.owner) || this.companion.distanceToSqr(this.owner) > STOP_DISTANCE || this.isOnAnotherFloor(this.owner);
    }

    private boolean isOnAnotherFloor(LivingEntity owner) {
        return Math.abs(owner.getY() - this.companion.getY()) > 1.5 && !this.companion.hasLineOfSight(owner);
    }

    private boolean canFollow(LivingEntity owner) {
        return !owner.isSpectator() && !this.companion.isOrderedToSit() && !this.companion.isPassenger() && !this.companion.isLeashed()
                && owner.level() == this.companion.level();
    }

    private static boolean isAirborne(LivingEntity owner) {
        return owner.isFallFlying() || !owner.onGround() && owner instanceof Player player && player.getAbilities().flying;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.countdown = 0;
        this.blockedTicks = 0;
        this.lastOwnerPos = null;
        this.ownerVelocity = Vec3.ZERO;
    }

    @Override
    public void stop() {
        this.owner = null;
        this.companion.setInFormation(false);
        this.companion.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (this.owner == null) return;

        Vec3 ownerPos = this.owner.position();
        if (this.lastOwnerPos != null) {
            this.ownerVelocity = this.ownerVelocity.lerp(ownerPos.subtract(this.lastOwnerPos), 0.25);
        }
        this.lastOwnerPos = ownerPos;

        if (this.owner.isFallFlying()) {
            this.glideBehindOwner(ownerPos);
            return;
        }

        this.companion.setInFormation(false);
        this.companion.getLookControl().setLookAt(this.owner, 10.0F, this.companion.getMaxHeadXRot());
        if (this.companion.isFlying()) this.companion.requestFlight();
        this.blockedTicks = this.companion.hasLineOfSight(this.owner) ? 0 : this.blockedTicks + 1;
        double distance = this.companion.distanceToSqr(this.owner);
        boolean airborne = isAirborne(this.owner);
        if (airborne && distance <= STOP_DISTANCE) this.companion.steer(Vec3.ZERO);
        if (--this.countdown > 0) return;
        this.countdown = 8;

        if ((distance >= TELEPORT_DISTANCE || this.blockedTicks >= BLOCKED_LIMIT) && this.tryTeleport(distance)) {
            this.blockedTicks = 0;
            return;
        }

        if (airborne && distance <= STOP_DISTANCE) {
            this.companion.requestFlight();
            this.companion.getNavigation().stop();
            return;
        }

        boolean fly = this.companion.isFlying() || airborne || distance > 81.0
                || Math.abs(this.owner.getY() - this.companion.getY()) > 2.5;
        this.companion.moveToward(this.owner, 1.0, 1.0, fly);
    }

    private void glideBehindOwner(Vec3 ownerPos) {
        this.companion.requestFlight();
        this.companion.getNavigation().stop();

        this.companion.setInFormation(true);

        Vec3 forward = Vec3.directionFromRotation(0.0F, this.owner.getYRot());
        Vec3 target = this.companion.getFormationSpot(this.owner);
        Vec3 offset = target.subtract(this.companion.position());

        if (offset.lengthSqr() > GLIDE_TELEPORT_DISTANCE) {
            if (this.companion.teleportSafely(target, true) || this.companion.teleportSafely(ownerPos, true)) {
                this.companion.setDeltaMovement(this.ownerVelocity);
            }
            return;
        }

        Vec3 velocity = this.ownerVelocity.add(offset.scale(0.15));
        if (velocity.length() > MAX_GLIDE_SPEED) velocity = velocity.normalize().scale(MAX_GLIDE_SPEED);
        this.companion.steer(velocity);
        this.companion.getLookControl().setLookAt(this.companion.getEyePosition().add(this.ownerVelocity.add(forward).scale(8.0)));
    }

    private boolean tryTeleport(double distance) {
        BlockPos base = this.owner.blockPosition();
        boolean airborne = isAirborne(this.owner);

        for (int i = 0; i < 20; i++) {
            BlockPos pos = base.offset(this.random(3), this.random(1), this.random(3));
            if (Math.abs(pos.getX() + 0.5 - this.owner.getX()) < 1.5 && Math.abs(pos.getZ() + 0.5 - this.owner.getZ()) < 1.5) continue;

            boolean inAir = airborne || i >= 10 && distance >= 400.0;
            if (!inAir && WalkNodeEvaluator.getPathTypeStatic(this.companion, pos) != PathType.WALKABLE) continue;
            if (this.companion.teleportSafely(Vec3.atBottomCenterOf(pos), inAir)) return true;
        }
        return false;
    }

    private int random(int range) {
        return this.companion.getRandom().nextIntBetweenInclusive(-range, range);
    }
}
