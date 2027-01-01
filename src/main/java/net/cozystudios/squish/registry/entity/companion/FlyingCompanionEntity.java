package net.cozystudios.squish.registry.entity.companion;

import net.cozystudios.squish.registry.entity.GuardianBabyEntity;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SavedValues;
import net.cozystudios.squish.util.VoidRescue;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public abstract class FlyingCompanionEntity extends GuardianBabyEntity {

    public static final int SNIFF_DURATION = 40;

    private static final byte SNIFF_STATUS = 61;
    private static final int FLIGHT_GRACE = 10;
    private static final double FORMATION_RANGE = 1024.0;
    private static final int NO_PLACE = -1;
    private static final EntityDataAccessor<Integer> HATCH_TICKS =
            SynchedEntityData.defineId(FlyingCompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> FORMATION_PLACE =
            SynchedEntityData.defineId(FlyingCompanionEntity.class, EntityDataSerializers.INT);

    private final PathNavigation walkNavigation;
    private final PathNavigation flyNavigation;
    private final CompanionMoveControl companionMoveControl;
    private boolean flying;
    private int flightTicks;

    private boolean formationActive;
    private Vec3 formationVelocity = Vec3.ZERO;
    private Vec3 ownerVelocity = Vec3.ZERO;
    private Vec3 lastOwnerPos = Vec3.ZERO;
    private Vec3 formationPos = Vec3.ZERO;
    private float formationYaw;

    private boolean hatchAnimationStarted;
    private int hatchAnimationTicks;
    private int sniffTicks;
    private float airProgress;
    private float lastAirProgress;
    private float glideProgress;
    private float lastGlideProgress;
    private float flightPitch;
    private float lastFlightPitch;

    protected FlyingCompanionEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
        this.companionMoveControl = new CompanionMoveControl(this);
        this.moveControl = this.companionMoveControl;
        this.walkNavigation = this.navigation;
        FlyingPathNavigation birdNavigation = new FlyingPathNavigation(this, world);
        birdNavigation.setCanOpenDoors(false);
        //? if <1.21.4 {
        birdNavigation.setCanPassDoors(true);
        //?}
        birdNavigation.setCanFloat(true);
        this.flyNavigation = birdNavigation;
        this.setPathfindingMalus(PathType.DANGER_FIRE, -1.0f);
        this.setPathfindingMalus(PathType.DAMAGE_FIRE, -1.0f);
    }

    protected abstract int getHatchDuration();

    protected abstract void tickHatching(int ticks);

    protected abstract SoundEvent getHatchStartSound();

    protected abstract ItemStack getKeepsake();

    protected abstract SoundEvent getSitSound();

    @Override
    protected void playSitSound() {
        this.playSound(this.getSitSound(), 0.3f, 2.0f);
    }

    @Override
    protected boolean isBusy() {
        return this.isHatching();
    }

    @Override
    protected void onTamed() {
        this.setTarget(null);
    }

    protected abstract boolean canSniff();

    protected abstract double getTakeoffSpeed();

    protected abstract double getHeightAbove(Entity target);

    protected Vec3 adjustFlight(Vec3 velocity) {
        return velocity;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HATCH_TICKS, 0);
        builder.define(FORMATION_PLACE, NO_PLACE);
    }

    private static boolean isOffLimits(LivingEntity target) {
        return target instanceof Creeper
                || target instanceof EnderDragon
                || target instanceof WitherBoss
                || target instanceof TamableAnimal pet && pet.isTame()
                || target instanceof AbstractHorse horse && horse.isTamed();
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        return !isOffLimits(target) && super.canAttack(target);
    }

    @Override
    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if (target instanceof Player victim && owner instanceof Player attacker && !attacker.canHarmPlayer(victim)) return false;
        return !isOffLimits(target);
    }

    public boolean isFlying() {
        return this.flying;
    }

    private boolean isWaiting() {
        return this.isOrderedToSit() || this.isTame() && this.getOwner() == null && !this.isInWater() && !this.isInLava();
    }

    public void requestFlight() {
        if (this.isWaiting() || this.isHatching()) return;
        this.flightTicks = FLIGHT_GRACE;
        if (this.flying) return;
        this.setFlying(true);
        if (this.onGround()) this.push(0.0, this.getTakeoffSpeed(), 0.0);
    }

    protected void setFlying(boolean flying) {
        if (this.flying == flying) return;
        this.navigation.stop();
        this.flying = flying;
        this.navigation = flying ? this.flyNavigation : this.walkNavigation;
        this.companionMoveControl.reset();
    }

    public void steer(Vec3 velocity) {
        this.steer(velocity, null);
    }

    public void steer(Vec3 velocity, @Nullable Entity facing) {
        this.companionMoveControl.steer(velocity, facing);
    }

    public void moveToward(Entity target, double walkSpeed, double flySpeed, boolean fly) {
        if (!fly && (!this.flying || this.onGround())) {
            this.setFlying(false);
            Path path = this.navigation.createPath(target, 0);
            if (path != null && path.canReach() && this.navigation.moveTo(path, walkSpeed)) return;
        }

        this.requestFlight();
        double height = target.getY() + this.getHeightAbove(target);
        if (!this.navigation.moveTo(target.getX(), height, target.getZ(), flySpeed)) {
            this.moveControl.setWantedPosition(target.getX(), height, target.getZ(), flySpeed);
        }
    }

    public void setInFormation(boolean inFormation) {
        if (inFormation == this.isInFormation()) return;
        this.entityData.set(FORMATION_PLACE, inFormation ? this.findFormationPlace() : NO_PLACE);
    }

    private boolean isInFormation() {
        return this.entityData.get(FORMATION_PLACE) != NO_PLACE;
    }

    private int findFormationPlace() {
        List<FlyingCompanionEntity> flock = this.level().getEntitiesOfClass(FlyingCompanionEntity.class,
                this.getBoundingBox().inflate(48.0), other -> other != this && other.isInFormation()
                        && Objects.equals(GameCompat.getOwnerId(other), GameCompat.getOwnerId(this)));
        int place = 0;
        while (this.isPlaceTaken(flock, place)) place++;
        return place;
    }

    private boolean isPlaceTaken(List<FlyingCompanionEntity> flock, int place) {
        for (FlyingCompanionEntity other : flock) {
            if (other.entityData.get(FORMATION_PLACE) == place) return true;
        }
        return false;
    }

    public Vec3 getFormationSpot(LivingEntity owner) {
        Vec3 forward = Vec3.directionFromRotation(0.0f, owner.getYRot());
        int place = Math.max(0, this.entityData.get(FORMATION_PLACE));
        int row = place / 2;
        double side = (place % 2 == 0 ? 1.0 : -1.0) * (1.8 + row * 1.6);
        return owner.position().add(forward.scale(-2.0 - row * 1.4)).add(-forward.z * side, 0.5, forward.x * side);
    }

    private void tickFormation() {
        LivingEntity owner = this.isInFormation() ? this.getOwner() : null;
        if (owner == null || !owner.isFallFlying() || this.distanceToSqr(owner) > FORMATION_RANGE) {
            if (this.formationActive) {
                this.formationActive = false;
                this.setPos(this.formationPos);
                this.glideTo(this.getPositionCodec().decode(0L, 0L, 0L));
            }
            return;
        }

        if (!this.formationActive) {
            this.formationActive = true;
            this.formationPos = this.position();
            this.formationYaw = this.getYRot();
            this.lastOwnerPos = owner.position();
            this.ownerVelocity = this.position().subtract(this.xo, this.yo, this.zo);
            this.formationVelocity = this.ownerVelocity;
        }
        this.stopGliding();
        this.ownerVelocity = this.ownerVelocity.lerp(owner.position().subtract(this.lastOwnerPos), 0.5);
        this.lastOwnerPos = owner.position();

        Vec3 offset = this.getFormationSpot(owner).subtract(this.formationPos);
        this.formationVelocity = this.formationVelocity.lerp(this.ownerVelocity.add(offset.scale(0.2)), 0.5);
        this.formationPos = this.formationPos.add(this.formationVelocity);
        this.formationYaw = Mth.approachDegrees(this.formationYaw, owner.getYRot(), 20.0f);
        this.setPos(this.formationPos);
        this.setYRot(this.formationYaw);
    }

    private void glideTo(Vec3 pos) {
        //? if >=26.3 {
        /*this.moveOrInterpolateTo(pos, this.getYRot(), this.getXRot());
        *///?} elif >=1.21.5 {
        /*this.getInterpolation().interpolateTo(pos, this.getYRot(), this.getXRot());
        *///?} else {
        this.lerpTo(pos.x, pos.y, pos.z, this.getYRot(), this.getXRot(), 5);
        //?}
    }

    private void stopGliding() {
        //? if >=1.21.5 {
        /*this.getInterpolation().cancel();
        *///?} else {
        this.lerpSteps = 0;
        //?}
    }

    public boolean teleportSafely(Vec3 pos, boolean inAir) {
        if (!VoidRescue.teleport(this, pos)) return false;
        if (inAir) this.requestFlight();
        return true;
    }

    public void startHatching() {
        this.entityData.set(HATCH_TICKS, this.getHatchDuration());
        this.playSound(this.getHatchStartSound(), 0.8f, 0.8f);
    }

    public boolean isHatching() {
        return this.entityData.get(HATCH_TICKS) > 0;
    }

    public void sniff() {
        if (this.isHatching() || this.getTarget() != null || !this.canSniff()) return;
        this.level().broadcastEntityEvent(this, SNIFF_STATUS);
        this.playSound(SoundEvents.SNIFFER_SCENTING, 0.4f, 1.6f);
    }

    public float getAnimationOffset() {
        return this.getId() * 37 % 960;
    }

    public boolean isPlayingHatchAnimation() {
        return this.hatchAnimationTicks > 0;
    }

    public float getHatchTime(float tickDelta) {
        return elapsedSeconds(this.hatchAnimationTicks, this.getHatchDuration(), tickDelta);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
        super.onSyncedDataUpdated(data);
        if (!HATCH_TICKS.equals(data) || !this.level().isClientSide()) return;
        int ticks = this.entityData.get(HATCH_TICKS);
        if (ticks > 0 && !this.hatchAnimationStarted) this.hatchAnimationTicks = ticks;
        this.hatchAnimationStarted = ticks > 0;
    }

    public float getAirProgress(float tickDelta) {
        return Mth.lerp(tickDelta, this.lastAirProgress, this.airProgress);
    }

    public float getGlideProgress(float tickDelta) {
        return Mth.lerp(tickDelta, this.lastGlideProgress, this.glideProgress);
    }

    public float getFlightPitch(float tickDelta) {
        return Mth.lerp(tickDelta, this.lastFlightPitch, this.flightPitch);
    }

    public float getSniffTime(float tickDelta) {
        return elapsedSeconds(this.sniffTicks, SNIFF_DURATION, tickDelta);
    }

    protected static float elapsedSeconds(int ticksLeft, int duration, float tickDelta) {
        return ticksLeft <= 0 ? 0.0f : (duration - ticksLeft + tickDelta) / 20.0f;
    }

    @Override
    protected void doPush(Entity entity) {
        if (!(entity instanceof Player)) super.doPush(entity);
    }

    @Override
    //? if >=1.21.5 {
    /*public boolean causeFallDamage(double fallDistance, float damageMultiplier, DamageSource damageSource) {
    *///?} else {
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
    //?}
        return false;
    }

    @Override
    public void travel(Vec3 movementInput) {
        if (!this.flying || !GameCompat.isMovedHere(this)) {
            super.travel(movementInput);
            return;
        }
        this.move(MoverType.SELF, this.getDeltaMovement());
        this.calculateEntityAnimation(false);
    }

    @Override
    //? if >=1.21.2 {
    /*protected void customServerAiStep(ServerLevel world) {
        super.customServerAiStep(world);
    *///?} else {
    protected void customServerAiStep() {
        super.customServerAiStep();
    //?}
        if (this.isInWater() || this.isInLava()) this.requestFlight();
        if (this.flying && (this.isWaiting() || --this.flightTicks <= 0)) this.setFlying(false);
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (this.level().isClientSide()) {
            this.tickFormation();
            this.tickAnimations();
            return;
        }

        if (!this.flying && !this.onGround() && this.getDeltaMovement().y < 0.0) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(1.0, 0.6, 1.0));
        }

        int hatchTicks = this.entityData.get(HATCH_TICKS);
        if (hatchTicks > 0) {
            this.entityData.set(HATCH_TICKS, hatchTicks - 1);
            this.tickHatching(hatchTicks);
        } else if (this.random.nextInt(400) == 0) {
            this.sniff();
        }
    }

    protected void tickAnimations() {
        if (this.hatchAnimationTicks > 0) this.hatchAnimationTicks--;
        if (this.sniffTicks > 0) this.sniffTicks--;
        this.lastAirProgress = this.airProgress;
        this.lastGlideProgress = this.glideProgress;
        this.lastFlightPitch = this.flightPitch;

        double speed = this.getClientSpeed();
        boolean inAir = !this.onGround() && !this.isPassenger() && !this.isInSittingPose();
        boolean gliding = inAir && speed > 0.5 && speed < 8.0;
        float pitch = gliding ? (float) (-Mth.atan2(this.getY() - this.yo, speed) * Mth.RAD_TO_DEG) : 0.0f;

        this.airProgress = approach(this.airProgress, inAir, 0.2f);
        this.glideProgress = approach(this.glideProgress, gliding, 0.08f);
        this.flightPitch += (Math.clamp(pitch, -50.0f, 50.0f) - this.flightPitch) * 0.15f;
    }

    protected double getClientSpeed() {
        return Math.hypot(this.getX() - this.xo, this.getZ() - this.zo);
    }

    private static float approach(float value, boolean active, float step) {
        return Math.clamp(value + (active ? step : -step), 0.0f, 1.0f);
    }

    @Override
    protected void escapeVoid() {
        super.escapeVoid();
        this.requestFlight();
    }

    @Override
    protected void save(SavedValues values) {
        super.save(values);
        values.putInt("HatchTicks", this.entityData.get(HATCH_TICKS));
    }

    @Override
    protected void load(SavedValues values) {
        super.load(values);
        this.entityData.set(HATCH_TICKS, values.getInt("HatchTicks"));
    }

    @Override
    public void handleEntityEvent(byte status) {
        if (status == SNIFF_STATUS) {
            this.sniffTicks = SNIFF_DURATION;
        } else {
            super.handleEntityEvent(status);
        }
    }

    @Override
    public void dropKeepsake() {
        ItemEntity keepsake = GameCompat.drop(this, this.getKeepsake(), 0.3f);
        if (keepsake != null) GameCompat.protect(keepsake);
    }

}
