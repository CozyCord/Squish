package net.cozystudios.squish.registry.entity.companion;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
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
    private Vec3d lastOwnerPos;
    private Vec3d ownerVelocity = Vec3d.ZERO;
    private int countdown;
    private int blockedTicks;

    public CompanionFollowOwnerGoal(FlyingCompanionEntity companion) {
        this.companion = companion;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        LivingEntity owner = this.companion.getOwner();
        if (owner == null || !this.canFollow(owner)) return false;
        if (!owner.isFallFlying() && this.companion.squaredDistanceTo(owner) < START_DISTANCE && !this.isOnAnotherFloor(owner)) return false;
        this.owner = owner;
        return true;
    }

    @Override
    public boolean shouldContinue() {
        if (this.owner == null || this.owner.isRemoved() || !this.canFollow(this.owner)) return false;
        return isAirborne(this.owner) || this.companion.squaredDistanceTo(this.owner) > STOP_DISTANCE || this.isOnAnotherFloor(this.owner);
    }

    private boolean isOnAnotherFloor(LivingEntity owner) {
        return Math.abs(owner.getY() - this.companion.getY()) > 1.5 && !this.companion.canSee(owner);
    }

    private boolean canFollow(LivingEntity owner) {
        return !owner.isSpectator() && !this.companion.isSitting() && !this.companion.hasVehicle() && !this.companion.isLeashed()
                && owner.getWorld() == this.companion.getWorld();
    }

    private static boolean isAirborne(LivingEntity owner) {
        return owner.isFallFlying() || !owner.isOnGround() && owner instanceof PlayerEntity player && player.getAbilities().flying;
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.countdown = 0;
        this.blockedTicks = 0;
        this.lastOwnerPos = null;
        this.ownerVelocity = Vec3d.ZERO;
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

        Vec3d ownerPos = this.owner.getPos();
        if (this.lastOwnerPos != null) {
            this.ownerVelocity = this.ownerVelocity.lerp(ownerPos.subtract(this.lastOwnerPos), 0.25);
        }
        this.lastOwnerPos = ownerPos;

        if (this.owner.isFallFlying()) {
            this.glideBehindOwner(ownerPos);
            return;
        }

        this.companion.setInFormation(false);
        this.companion.getLookControl().lookAt(this.owner, 10.0F, this.companion.getMaxLookPitchChange());
        if (this.companion.isFlying()) this.companion.requestFlight();
        this.blockedTicks = this.companion.canSee(this.owner) ? 0 : this.blockedTicks + 1;
        double distance = this.companion.squaredDistanceTo(this.owner);
        boolean airborne = isAirborne(this.owner);
        if (airborne && distance <= STOP_DISTANCE) this.companion.steer(Vec3d.ZERO);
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

    private void glideBehindOwner(Vec3d ownerPos) {
        this.companion.requestFlight();
        this.companion.getNavigation().stop();

        this.companion.setInFormation(true);

        Vec3d forward = Vec3d.fromPolar(0.0F, this.owner.getYaw());
        Vec3d target = this.companion.getFormationSpot(this.owner);
        Vec3d offset = target.subtract(this.companion.getPos());

        if (offset.lengthSquared() > GLIDE_TELEPORT_DISTANCE) {
            if (this.companion.teleportSafely(target, true) || this.companion.teleportSafely(ownerPos, true)) {
                this.companion.setVelocity(this.ownerVelocity);
            }
            return;
        }

        Vec3d velocity = this.ownerVelocity.add(offset.multiply(0.15));
        if (velocity.length() > MAX_GLIDE_SPEED) velocity = velocity.normalize().multiply(MAX_GLIDE_SPEED);
        this.companion.steer(velocity);
        this.companion.getLookControl().lookAt(this.companion.getEyePos().add(this.ownerVelocity.add(forward).multiply(8.0)));
    }

    private boolean tryTeleport(double distance) {
        BlockPos base = this.owner.getBlockPos();
        boolean airborne = isAirborne(this.owner);

        for (int i = 0; i < 20; i++) {
            BlockPos pos = base.add(this.random(3), this.random(1), this.random(3));
            if (Math.abs(pos.getX() + 0.5 - this.owner.getX()) < 1.5 && Math.abs(pos.getZ() + 0.5 - this.owner.getZ()) < 1.5) continue;

            boolean inAir = airborne || i >= 10 && distance >= 400.0;
            if (!inAir && LandPathNodeMaker.getLandNodeType(this.companion.getWorld(), pos.mutableCopy()) != PathNodeType.WALKABLE) continue;
            if (this.companion.teleportSafely(Vec3d.ofBottomCenter(pos), inAir)) return true;
        }
        return false;
    }

    private int random(int range) {
        return this.companion.getRandom().nextBetween(-range, range);
    }
}
