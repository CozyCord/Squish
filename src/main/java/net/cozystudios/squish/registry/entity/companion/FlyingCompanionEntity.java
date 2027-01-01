package net.cozystudios.squish.registry.entity.companion;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.VoidRescue;
import net.cozystudios.squish.registry.item.SquishBaseItem;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.pathing.BirdNavigation;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public abstract class FlyingCompanionEntity extends TameableEntity {

    public static final int SNIFF_DURATION = 40;

    private static final byte SNIFF_STATUS = 61;
    private static final int FLIGHT_GRACE = 10;
    private static final double FORMATION_RANGE = 1024.0;
    private static final int NO_PLACE = -1;
    private static final TrackedData<Integer> HATCH_TICKS =
            DataTracker.registerData(FlyingCompanionEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> FORMATION_PLACE =
            DataTracker.registerData(FlyingCompanionEntity.class, TrackedDataHandlerRegistry.INTEGER);

    private final EntityNavigation walkNavigation;
    private final EntityNavigation flyNavigation;
    private final CompanionMoveControl companionMoveControl;
    private final VoidRescue voidRescue = new VoidRescue(this);
    private boolean flying;
    private int flightTicks;

    private boolean formationActive;
    private Vec3d formationVelocity = Vec3d.ZERO;
    private Vec3d ownerVelocity = Vec3d.ZERO;
    private Vec3d lastOwnerPos = Vec3d.ZERO;
    private Vec3d serverPos = Vec3d.ZERO;

    private boolean hatchAnimationStarted;
    private int hatchAnimationTicks;
    private int sniffTicks;
    private float sitProgress;
    private float lastSitProgress;
    private float airProgress;
    private float lastAirProgress;
    private float glideProgress;
    private float lastGlideProgress;
    private float flightPitch;
    private float lastFlightPitch;

    protected FlyingCompanionEntity(EntityType<? extends TameableEntity> type, World world) {
        super(type, world);
        this.companionMoveControl = new CompanionMoveControl(this);
        this.moveControl = this.companionMoveControl;
        this.walkNavigation = this.navigation;
        BirdNavigation birdNavigation = new BirdNavigation(this, world);
        birdNavigation.setCanPathThroughDoors(false);
        birdNavigation.setCanEnterOpenDoors(true);
        birdNavigation.setCanSwim(true);
        this.flyNavigation = birdNavigation;
        this.setPathfindingPenalty(PathNodeType.DANGER_FIRE, -1.0f);
        this.setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, -1.0f);
    }

    protected abstract int getHatchDuration();

    protected abstract void tickHatching(int ticks);

    protected abstract SoundEvent getHatchStartSound();

    protected abstract Item getCandy();

    protected abstract ItemStack getKeepsake();

    protected abstract SoundEvent getSitSound();

    protected abstract boolean canSniff();

    protected abstract double getTakeoffSpeed();

    protected abstract double getHeightAbove(Entity target);

    protected Vec3d adjustFlight(Vec3d velocity) {
        return velocity;
    }

    protected void onSitToggled() {
    }

    @Override
    protected void initDataTracker() {
        super.initDataTracker();
        this.dataTracker.startTracking(HATCH_TICKS, 0);
        this.dataTracker.startTracking(FORMATION_PLACE, NO_PLACE);
    }

    protected boolean isThreat(LivingEntity entity) {
        if (this.isSitting() || !(entity instanceof Monster)) return false;
        if (!(entity instanceof Angerable angerable)) return true;
        LivingEntity victim = angerable.getTarget();
        return victim != null && (victim == this || victim == this.getOwner());
    }

    private static boolean isOffLimits(LivingEntity target) {
        return target instanceof CreeperEntity
                || target instanceof EnderDragonEntity
                || target instanceof WitherEntity
                || target instanceof TameableEntity pet && pet.isTamed()
                || target instanceof AbstractHorseEntity horse && horse.isTame();
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        return !isOffLimits(target) && super.canTarget(target);
    }

    @Override
    public boolean canAttackWithOwner(LivingEntity target, LivingEntity owner) {
        if (target instanceof PlayerEntity victim && owner instanceof PlayerEntity attacker && !attacker.shouldDamagePlayer(victim)) return false;
        return !isOffLimits(target);
    }

    public boolean isFlying() {
        return this.flying;
    }

    private boolean isWaiting() {
        return this.isSitting() || this.isTamed() && this.getOwner() == null && !this.isTouchingWater() && !this.isInLava();
    }

    public void requestFlight() {
        if (this.isWaiting() || this.isHatching()) return;
        this.flightTicks = FLIGHT_GRACE;
        if (this.flying) return;
        this.setFlying(true);
        if (this.isOnGround()) this.addVelocity(0.0, this.getTakeoffSpeed(), 0.0);
    }

    protected void setFlying(boolean flying) {
        if (this.flying == flying) return;
        this.navigation.stop();
        this.flying = flying;
        this.navigation = flying ? this.flyNavigation : this.walkNavigation;
        this.companionMoveControl.reset();
    }

    public void steer(Vec3d velocity) {
        this.steer(velocity, null);
    }

    public void steer(Vec3d velocity, @Nullable Entity facing) {
        this.companionMoveControl.steer(velocity, facing);
    }

    public void moveToward(Entity target, double walkSpeed, double flySpeed, boolean fly) {
        if (!fly && (!this.flying || this.isOnGround())) {
            this.setFlying(false);
            Path path = this.navigation.findPathTo(target, 0);
            if (path != null && path.reachesTarget() && this.navigation.startMovingAlong(path, walkSpeed)) return;
        }

        this.requestFlight();
        double height = target.getY() + this.getHeightAbove(target);
        if (!this.navigation.startMovingTo(target.getX(), height, target.getZ(), flySpeed)) {
            this.moveControl.moveTo(target.getX(), height, target.getZ(), flySpeed);
        }
    }

    public void setInFormation(boolean inFormation) {
        if (inFormation == this.isInFormation()) return;
        this.dataTracker.set(FORMATION_PLACE, inFormation ? this.findFormationPlace() : NO_PLACE);
    }

    private boolean isInFormation() {
        return this.dataTracker.get(FORMATION_PLACE) != NO_PLACE;
    }

    private int findFormationPlace() {
        List<FlyingCompanionEntity> flock = this.getWorld().getEntitiesByClass(FlyingCompanionEntity.class,
                this.getBoundingBox().expand(48.0), other -> other != this && other.isInFormation()
                        && Objects.equals(other.getOwnerUuid(), this.getOwnerUuid()));
        int place = 0;
        while (this.isPlaceTaken(flock, place)) place++;
        return place;
    }

    private boolean isPlaceTaken(List<FlyingCompanionEntity> flock, int place) {
        for (FlyingCompanionEntity other : flock) {
            if (other.dataTracker.get(FORMATION_PLACE) == place) return true;
        }
        return false;
    }

    public Vec3d getFormationSpot(LivingEntity owner) {
        Vec3d forward = Vec3d.fromPolar(0.0f, owner.getYaw());
        int place = Math.max(0, this.dataTracker.get(FORMATION_PLACE));
        int row = place / 2;
        double side = (place % 2 == 0 ? 1.0 : -1.0) * (1.8 + row * 1.6);
        return owner.getPos().add(forward.multiply(-2.0 - row * 1.4)).add(-forward.z * side, 0.5, forward.x * side);
    }

    @Override
    public void updateTrackedPositionAndAngles(double x, double y, double z, float yaw, float pitch, int interpolationSteps, boolean interpolate) {
        this.serverPos = new Vec3d(x, y, z);
        if (!this.formationActive) super.updateTrackedPositionAndAngles(x, y, z, yaw, pitch, interpolationSteps, interpolate);
    }

    private void tickFormation() {
        LivingEntity owner = this.isInFormation() ? this.getOwner() : null;
        if (owner == null || !owner.isFallFlying() || this.squaredDistanceTo(owner) > FORMATION_RANGE) {
            if (this.formationActive) {
                this.formationActive = false;
                super.updateTrackedPositionAndAngles(this.serverPos.x, this.serverPos.y, this.serverPos.z, this.getYaw(), this.getPitch(), 5, false);
            }
            return;
        }

        if (!this.formationActive) {
            this.formationActive = true;
            this.lastOwnerPos = owner.getPos();
            this.ownerVelocity = this.getPos().subtract(this.prevX, this.prevY, this.prevZ);
            this.formationVelocity = this.ownerVelocity;
        }
        this.bodyTrackingIncrements = 0;
        this.ownerVelocity = this.ownerVelocity.lerp(owner.getPos().subtract(this.lastOwnerPos), 0.5);
        this.lastOwnerPos = owner.getPos();

        Vec3d offset = this.getFormationSpot(owner).subtract(this.getPos());
        this.formationVelocity = this.formationVelocity.lerp(this.ownerVelocity.add(offset.multiply(0.2)), 0.5);
        this.setPosition(this.getPos().add(this.formationVelocity));
        this.setYaw(MathHelper.stepUnwrappedAngleTowards(this.getYaw(), owner.getYaw(), 20.0f));
    }

    public boolean teleportSafely(Vec3d pos, boolean inAir) {
        if (!VoidRescue.teleport(this, pos)) return false;
        if (inAir) this.requestFlight();
        return true;
    }

    public void startHatching() {
        this.dataTracker.set(HATCH_TICKS, this.getHatchDuration());
        this.playSound(this.getHatchStartSound(), 0.8f, 0.8f);
    }

    public boolean isHatching() {
        return this.dataTracker.get(HATCH_TICKS) > 0;
    }

    public void sniff() {
        if (this.isHatching() || this.getTarget() != null || !this.canSniff()) return;
        this.getWorld().sendEntityStatus(this, SNIFF_STATUS);
        this.playSound(SoundEvents.ENTITY_SNIFFER_SCENTING, 0.4f, 1.6f);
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
    public void onTrackedDataSet(TrackedData<?> data) {
        super.onTrackedDataSet(data);
        if (!HATCH_TICKS.equals(data) || !this.getWorld().isClient) return;
        int ticks = this.dataTracker.get(HATCH_TICKS);
        if (ticks > 0 && !this.hatchAnimationStarted) this.hatchAnimationTicks = ticks;
        this.hatchAnimationStarted = ticks > 0;
    }

    public float getSitProgress(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastSitProgress, this.sitProgress);
    }

    public float getAirProgress(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastAirProgress, this.airProgress);
    }

    public float getGlideProgress(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastGlideProgress, this.glideProgress);
    }

    public float getFlightPitch(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastFlightPitch, this.flightPitch);
    }

    public float getSniffTime(float tickDelta) {
        return elapsedSeconds(this.sniffTicks, SNIFF_DURATION, tickDelta);
    }

    protected static float elapsedSeconds(int ticksLeft, int duration, float tickDelta) {
        return ticksLeft <= 0 ? 0.0f : (duration - ticksLeft + tickDelta) / 20.0f;
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.isHatching();
    }

    @Override
    public boolean isPushable() {
        return !this.isHatching() && super.isPushable();
    }

    @Override
    protected void pushAway(Entity entity) {
        if (!(entity instanceof PlayerEntity)) super.pushAway(entity);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return this.isHatching() && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY) || super.isInvulnerableTo(source);
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) return false;
        if (!this.getWorld().isClient) this.setSitting(false);
        return super.damage(source, amount);
    }

    @Override
    public boolean handleFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }

    @Override
    public void travel(Vec3d movementInput) {
        if (!this.flying || !this.isLogicalSideForUpdatingMovement()) {
            super.travel(movementInput);
            return;
        }
        this.move(MovementType.SELF, this.getVelocity());
        this.updateLimbs(false);
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        if (this.isTouchingWater() || this.isInLava()) this.requestFlight();
        if (this.flying && (this.isWaiting() || --this.flightTicks <= 0)) this.setFlying(false);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();

        if (this.getWorld().isClient) {
            this.tickFormation();
            this.tickAnimations();
            return;
        }

        if (!this.flying && !this.isOnGround() && this.getVelocity().y < 0.0) {
            this.setVelocity(this.getVelocity().multiply(1.0, 0.6, 1.0));
        }
        this.voidRescue.tick();

        int hatchTicks = this.dataTracker.get(HATCH_TICKS);
        if (hatchTicks > 0) {
            this.dataTracker.set(HATCH_TICKS, hatchTicks - 1);
            this.tickHatching(hatchTicks);
        } else if (this.random.nextInt(400) == 0) {
            this.sniff();
        }
    }

    protected void tickAnimations() {
        if (this.hatchAnimationTicks > 0) this.hatchAnimationTicks--;
        if (this.sniffTicks > 0) this.sniffTicks--;
        this.lastSitProgress = this.sitProgress;
        this.lastAirProgress = this.airProgress;
        this.lastGlideProgress = this.glideProgress;
        this.lastFlightPitch = this.flightPitch;

        double speed = this.getClientSpeed();
        boolean inAir = !this.isOnGround() && !this.hasVehicle() && !this.isInSittingPose();
        boolean gliding = inAir && speed > 0.5 && speed < 8.0;
        float pitch = gliding ? (float) (-MathHelper.atan2(this.getY() - this.prevY, speed) * MathHelper.DEGREES_PER_RADIAN) : 0.0f;

        this.sitProgress = approach(this.sitProgress, this.isInSittingPose(), 0.1f);
        this.airProgress = approach(this.airProgress, inAir, 0.2f);
        this.glideProgress = approach(this.glideProgress, gliding, 0.08f);
        this.flightPitch += (MathHelper.clamp(pitch, -50.0f, 50.0f) - this.flightPitch) * 0.15f;
    }

    protected double getClientSpeed() {
        return Math.hypot(this.getX() - this.prevX, this.getZ() - this.prevZ);
    }

    private static float approach(float value, boolean active, float step) {
        return MathHelper.clamp(value + (active ? step : -step), 0.0f, 1.0f);
    }

    @Override
    protected void tickInVoid() {
        if (!(this.getWorld() instanceof ServerWorld world) || this.voidRescue.rescue(world)) return;
        this.setSitting(false);
        this.requestFlight();
        this.setVelocity(0.0, 1.5, 0.0);
    }

    @Override
    public void handleStatus(byte status) {
        if (status == SNIFF_STATUS) {
            this.sniffTicks = SNIFF_DURATION;
        } else {
            super.handleStatus(status);
        }
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack held = player.getStackInHand(hand);

        if (this.isHatching()) return ActionResult.PASS;

        if (player.isSneaking() && held.isOf(SquishItems.BITTER_CANDY)) {
            return ActionResult.PASS;
        }

        if (this.isTamed() && this.isOwner(player)) {
            if (held.isOf(this.getCandy()) && this.getHealth() < this.getMaxHealth()) {
                if (!this.getWorld().isClient) {
                    if (!player.getAbilities().creativeMode) held.decrement(1);
                    this.heal(20.0f);
                    this.playSound(SoundEvents.ENTITY_GENERIC_EAT, 0.6f, 1.4f);
                    this.getWorld().sendEntityStatus(this, (byte) 7);
                }
                return ActionResult.success(this.getWorld().isClient);
            }

            if (SquishBaseItem.isEdible(held)) return ActionResult.PASS;

            if (!this.getWorld().isClient) {
                this.setSitting(!this.isSitting());
                this.jumping = false;
                this.navigation.stop();
                this.setTarget(null);
                this.onSitToggled();
                this.playSound(this.getSitSound(), 0.3f, 2.0f);
            }
            return ActionResult.success(this.getWorld().isClient);
        }

        if (!this.isTamed() && held.isOf(this.getCandy())) {
            if (this.getWorld().isClient) return ActionResult.SUCCESS;

            if (!player.getAbilities().creativeMode) held.decrement(1);

            this.setOwner(player);
            this.setSitting(false);
            this.setTarget(null);

            this.playSound(SoundEvents.ENTITY_PLAYER_LEVELUP, 0.6f, 1.7f);
            this.getWorld().sendEntityStatus(this, (byte) 7);
            return ActionResult.SUCCESS;
        }

        return super.interactMob(player, hand);
    }

    public void dropKeepsake() {
        ItemEntity keepsake = this.dropStack(this.getKeepsake(), 0.3f);
        if (keepsake != null) keepsake.setInvulnerable(true);
    }

    @Override
    public void onDeath(DamageSource source) {
        if (!this.getWorld().isClient && !this.isRemoved() && !this.dead) this.dropKeepsake();
        super.onDeath(source);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("HatchTicks", this.dataTracker.get(HATCH_TICKS));
        this.voidRescue.writeNbt(nbt);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.dataTracker.set(HATCH_TICKS, nbt.getInt("HatchTicks"));
        this.voidRescue.readNbt(nbt);
    }

    @Override
    public boolean canBeLeashedBy(PlayerEntity player) {
        return this.isTamed() && this.isOwner(player);
    }

    @Nullable
    @Override
    public PassiveEntity createChild(ServerWorld world, PassiveEntity otherParent) {
        return null;
    }

    @Override
    public boolean isBaby() {
        return true;
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return false;
    }

    @Override
    public EntityView method_48926() {
        return this.getWorld();
    }
}
