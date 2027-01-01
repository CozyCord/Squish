package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.registry.entity.warden.SonicBoomGoal;
import net.cozystudios.squish.util.FidgetTimer;
import net.cozystudios.squish.util.VoidRescue;
import net.cozystudios.squish.util.WardenHeart;
import net.cozystudios.squish.registry.item.SquishBaseItem;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TimeHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class BabyWardenEntity extends TameableEntity implements Angerable {

    public static final int EMERGE_DURATION = 70;
    public static final int SNIFF_DURATION = 40;
    public static final int ATTACK_DURATION = 14;
    public static final int BOOM_DURATION = 46;

    private static final byte ATTACK_STATUS = 4;
    private static final byte SNIFF_STATUS = 61;
    private static final float BOOM_DAMAGE = 7.0f;
    private static final float BOOM_PITCH = 1.3f;
    private static final int BOOM_COOLDOWN = 100;
    private static final int BOOM_DELAY_AFTER_ATTACK = 40;
    private static final int BOOM_DELAY_ON_NEW_TARGET = 20;
    private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39);
    private static final TrackedData<Integer> ANGER_TIME =
            DataTracker.registerData(BabyWardenEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> EMERGE_TICKS =
            DataTracker.registerData(BabyWardenEntity.class, TrackedDataHandlerRegistry.INTEGER);

    @Nullable
    private UUID angryAt;
    private int sniffTicks;
    private int attackTicks;
    private int boomTicks;
    private int boomCooldown;
    private float sitProgress;
    private float lastSitProgress;
    private final FidgetTimer<Fidget> fidgets = new FidgetTimer<>(Fidget.values(), 140);
    private final VoidRescue voidRescue = new VoidRescue(this);

    public BabyWardenEntity(EntityType<? extends TameableEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createBabyWardenAttributes() {
        return TameableEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 6.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.4)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 20.0);
    }

    //? if <=1.20.4 {
    @Override
    protected void initDataTracker() {
        super.initDataTracker();
        this.dataTracker.startTracking(ANGER_TIME, 0);
        this.dataTracker.startTracking(EMERGE_TICKS, 0);
    }
    //?} else {
    /*@Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(ANGER_TIME, 0);
        builder.add(EMERGE_TICKS, 0);
    }
    *///?}

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new SitGoal(this));
        this.goalSelector.add(3, new SonicBoomGoal(this));
        this.goalSelector.add(4, new MeleeAttackGoal(this, 1.2, true));
        //? if <=1.20.4 {
        this.goalSelector.add(5, new FollowOwnerGoal(this, 1.1, 4.0f, 1.5f, false));
        //?} else {
        /*this.goalSelector.add(5, new FollowOwnerGoal(this, 1.1, 4.0f, 1.5f));
        *///?}
        this.goalSelector.add(6, new WanderAroundFarGoal(this, 1.0));
        this.goalSelector.add(7, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        this.goalSelector.add(8, new LookAroundGoal(this));

        this.targetSelector.add(1, new TrackOwnerAttackerGoal(this));
        this.targetSelector.add(2, new AttackWithOwnerGoal(this));
        this.targetSelector.add(3, new RevengeGoal(this));
        this.targetSelector.add(4, new ActiveTargetGoal<>(this, PlayerEntity.class, 10, true, false, this::shouldAngerAt));
        this.targetSelector.add(5, new ActiveTargetGoal<>(this, MobEntity.class, 10, true, true, this::isThreat));
        this.targetSelector.add(6, new UniversalAngerGoal<>(this, false));
    }

    private boolean isThreat(LivingEntity entity) {
        if (this.isSitting() || !(entity instanceof Monster)) return false;
        if (!(entity instanceof Angerable angerable)) return true;
        LivingEntity victim = angerable.getTarget();
        return victim != null && (victim == this || victim == this.getOwner());
    }

    private static boolean isOffLimits(LivingEntity target) {
        return target instanceof CreeperEntity || target instanceof WardenEntity || target instanceof WitherEntity;
    }

    @Override
    public boolean canTarget(LivingEntity target) {
        if (isOffLimits(target)) return false;
        if (this.isTamed() && target instanceof TameableEntity pet && pet.isTamed()
                && this.getOwnerUuid() != null && this.getOwnerUuid().equals(pet.getOwnerUuid())) return false;
        return super.canTarget(target);
    }

    @Override
    public boolean canAttackWithOwner(LivingEntity target, LivingEntity owner) {
        if (isOffLimits(target)) return false;
        if (target instanceof PlayerEntity victim && owner instanceof PlayerEntity attacker && !attacker.shouldDamagePlayer(victim)) return false;
        if (target instanceof AbstractHorseEntity horse && horse.isTame()) return false;
        return !(target instanceof TameableEntity pet && pet.isTamed());
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        if (target != null && target != this.getTarget()) this.delaySonicBoom(BOOM_DELAY_ON_NEW_TARGET);
        super.setTarget(target);
    }

    private void delaySonicBoom(int ticks) {
        this.boomCooldown = Math.max(this.boomCooldown, ticks);
    }

    public boolean canSonicBoom(@Nullable LivingEntity target) {
        return this.boomCooldown <= 0 && this.isInBoomRange(target);
    }

    private boolean isInBoomRange(@Nullable LivingEntity target) {
        return target != null && target.isAlive() && this.canTarget(target) && this.isInRange(target, 15.0, 20.0);
    }

    public void chargeSonicBoom() {
        this.getWorld().sendEntityStatus(this, EntityStatuses.SONIC_BOOM);
        this.playSound(SoundEvents.ENTITY_WARDEN_SONIC_CHARGE, 1.0f, BOOM_PITCH);
    }

    public void releaseSonicBoom() {
        LivingEntity target = this.getTarget();
        if (!this.isInBoomRange(target) || !(this.getWorld() instanceof ServerWorld world)) return;

        Vec3d chest = new Vec3d(this.getX(), this.getBodyY(0.5), this.getZ());
        Vec3d path = target.getEyePos().subtract(chest);
        Vec3d direction = path.normalize();
        int length = MathHelper.floor(path.length()) + 7;
        for (int i = 1; i < length; i++) {
            Vec3d point = chest.add(direction.multiply(i));
            world.spawnParticles(ParticleTypes.SONIC_BOOM, point.x, point.y, point.z, 1, 0.0, 0.0, 0.0, 0.0);
        }

        this.playSound(SoundEvents.ENTITY_WARDEN_SONIC_BOOM, 1.0f, BOOM_PITCH);
        target.damage(world.getDamageSources().sonicBoom(this), BOOM_DAMAGE);
        double push = 1.0 - target.getAttributeValue(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE);
        target.addVelocity(direction.x * 1.5 * push, direction.y * 0.4 * push, direction.z * 1.5 * push);
    }

    public void finishSonicBoom() {
        this.boomCooldown = BOOM_COOLDOWN;
    }

    public void startEmerging() {
        this.dataTracker.set(EMERGE_TICKS, EMERGE_DURATION);
        this.playSound(SoundEvents.ENTITY_WARDEN_EMERGE, 1.0f, 1.7f);
    }

    public boolean isEmerging() {
        return this.dataTracker.get(EMERGE_TICKS) > 0;
    }

    public float getEmergeProgress(float tickDelta) {
        int ticks = this.dataTracker.get(EMERGE_TICKS);
        return ticks <= 0 ? 1.0f : MathHelper.clamp((EMERGE_DURATION - ticks + tickDelta) / EMERGE_DURATION, 0.0f, 1.0f);
    }

    public float getSitProgress(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastSitProgress, this.sitProgress);
    }

    public float getSniffProgress(float tickDelta) {
        return this.sniffTicks <= 0 ? 0.0f : MathHelper.clamp((SNIFF_DURATION - this.sniffTicks + tickDelta) / SNIFF_DURATION, 0.0f, 1.0f);
    }

    public float getAttackProgress(float tickDelta) {
        return this.attackTicks <= 0 ? 0.0f : MathHelper.clamp((ATTACK_DURATION - this.attackTicks + tickDelta) / ATTACK_DURATION, 0.0f, 1.0f);
    }

    public float getBoomTime(float tickDelta) {
        return this.boomTicks <= 0 ? 0.0f : Math.max(0.0f, BOOM_DURATION - this.boomTicks + tickDelta) / 20.0f * BOOM_PITCH;
    }

    public Fidget getFidget() {
        return this.fidgets.getFidget();
    }

    public float getFidgetTime(float tickDelta) {
        return this.fidgets.getTime(tickDelta);
    }

    @Override
    protected void tickInVoid() {
        if (!(this.getWorld() instanceof ServerWorld world) || this.voidRescue.rescue(world)) return;
        this.setSitting(false);
        this.setVelocity(0.0, 1.5, 0.0);
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.isEmerging();
    }

    @Override
    public boolean isPushable() {
        return !this.isEmerging() && super.isPushable();
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return this.isEmerging() && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY) || super.isInvulnerableTo(source);
    }

    @Override
    public boolean occludeVibrationSignals() {
        return true;
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) return false;
        if (!this.getWorld().isClient) this.setSitting(false);
        return super.damage(source, amount);
    }

    @Override
    public boolean tryAttack(Entity target) {
        this.getWorld().sendEntityStatus(this, ATTACK_STATUS);
        this.delaySonicBoom(BOOM_DELAY_AFTER_ATTACK);
        boolean hit = super.tryAttack(target);
        if (hit) this.playSound(SoundEvents.ENTITY_WARDEN_ATTACK_IMPACT, 0.6f, this.getSoundPitch());
        return hit;
    }

    @Override
    public void tickMovement() {
        super.tickMovement();

        if (this.getWorld().isClient) {
            this.lastSitProgress = this.sitProgress;
            this.sitProgress = MathHelper.clamp(this.sitProgress + (this.isInSittingPose() ? 0.1f : -0.1f), 0.0f, 1.0f);
            if (this.sniffTicks > 0) this.sniffTicks--;
            if (this.attackTicks > 0) this.attackTicks--;
            this.tickBoomAnimation();
            if (this.isEmerging()) this.addDigParticles();
            boolean still = Math.hypot(this.getX() - this.prevX, this.getZ() - this.prevZ) < 0.01;
            this.fidgets.tick(still && this.isOnGround() && !this.isInSittingPose() && !this.isEmerging()
                    && this.attackTicks == 0 && this.sniffTicks == 0 && this.boomTicks == 0, this.random);
            return;
        }

        this.voidRescue.tick();
        if (this.boomCooldown > 0) this.boomCooldown--;
        this.tickAngerLogic((ServerWorld) this.getWorld(), true);

        int emergeTicks = this.dataTracker.get(EMERGE_TICKS);
        if (emergeTicks > 0) {
            this.dataTracker.set(EMERGE_TICKS, emergeTicks - 1);
        } else if (this.getTarget() == null && this.random.nextInt(300) == 0) {
            this.sniff();
        }
    }

    private void tickBoomAnimation() {
        if (this.boomTicks <= 0) return;
        this.boomTicks = this.sitProgress >= 1.0f ? 0 : this.boomTicks - 1;
        this.bodyYaw += MathHelper.wrapDegrees(this.headYaw - this.bodyYaw) * 0.3f;
    }

    private void sniff() {
        this.getWorld().sendEntityStatus(this, SNIFF_STATUS);
        this.playSound(SoundEvents.ENTITY_WARDEN_SNIFF, 0.4f, this.getSoundPitch());
        this.getWorld().getNonSpectatingEntities(FlyingCompanionEntity.class, this.getBoundingBox().expand(8.0))
                .forEach(FlyingCompanionEntity::sniff);
    }

    private void addDigParticles() {
        BlockState ground = this.getSteppingBlockState();
        if (ground.getRenderType() == BlockRenderType.INVISIBLE) return;

        for (int i = 0; i < 6; i++) {
            this.getWorld().addParticle(new BlockStateParticleEffect(ParticleTypes.BLOCK, ground),
                    this.getX() + MathHelper.nextBetween(this.random, -0.5f, 0.5f),
                    this.getY(),
                    this.getZ() + MathHelper.nextBetween(this.random, -0.5f, 0.5f),
                    0.0, 0.1, 0.0);
        }
    }

    @Override
    public void handleStatus(byte status) {
        if (status == SNIFF_STATUS) {
            this.sniffTicks = SNIFF_DURATION;
        } else if (status == ATTACK_STATUS) {
            this.attackTicks = ATTACK_DURATION;
        } else if (status == EntityStatuses.SONIC_BOOM) {
            this.boomTicks = BOOM_DURATION;
        } else {
            super.handleStatus(status);
        }
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack held = player.getStackInHand(hand);

        if (this.isEmerging()) return ActionResult.PASS;

        if (player.isSneaking() && held.isOf(SquishItems.BITTER_CANDY)) {
            return ActionResult.PASS;
        }

        if (this.isTamed() && this.isOwner(player)) {
            if (held.isOf(SquishItems.SCULK_CANDY) && this.getHealth() < this.getMaxHealth()) {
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
                this.playSound(SoundEvents.ENTITY_WARDEN_TENDRIL_CLICKS, 0.6f, 1.6f);
            }
            return ActionResult.success(this.getWorld().isClient);
        }

        if (!this.isTamed() && held.isOf(SquishItems.SCULK_CANDY)) {
            if (this.getWorld().isClient) return ActionResult.SUCCESS;

            if (!player.getAbilities().creativeMode) held.decrement(1);

            this.setOwner(player);
            //? if <=1.20.4 {
            this.setTamed(true);
            //?} else {
            /*this.setTamed(true, true);
            *///?}
            this.setSitting(false);
            this.stopAnger();

            this.playSound(SoundEvents.ENTITY_PLAYER_LEVELUP, 0.6f, 1.7f);
            this.getWorld().sendEntityStatus(this, (byte) 7);
            return ActionResult.SUCCESS;
        }

        return super.interactMob(player, hand);
    }

    @Override
    public void onDeath(DamageSource source) {
        if (!this.getWorld().isClient && !this.isRemoved() && !this.dead) {
            WardenHeart.drop(this);
        }
        super.onDeath(source);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        this.writeAngerToNbt(nbt);
        nbt.putInt("EmergeTicks", this.dataTracker.get(EMERGE_TICKS));
        this.voidRescue.writeNbt(nbt);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.readAngerFromNbt(this.getWorld(), nbt);
        this.dataTracker.set(EMERGE_TICKS, nbt.getInt("EmergeTicks"));
        this.voidRescue.readNbt(nbt);
    }

    @Override
    public int getAngerTime() {
        return this.dataTracker.get(ANGER_TIME);
    }

    @Override
    public void setAngerTime(int angerTime) {
        this.dataTracker.set(ANGER_TIME, angerTime);
    }

    @Nullable
    @Override
    public UUID getAngryAt() {
        return this.angryAt;
    }

    @Override
    public void setAngryAt(@Nullable UUID angryAt) {
        this.angryAt = angryAt;
    }

    @Override
    public void chooseRandomAngerTime() {
        this.setAngerTime(ANGER_TIME_RANGE.get(this.random));
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        if (this.isEmerging()) return null;
        return this.hasAngerTime() ? SoundEvents.ENTITY_WARDEN_ANGRY : SoundEvents.ENTITY_WARDEN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_WARDEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_WARDEN_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ENTITY_WARDEN_STEP, 0.2f, 1.8f);
    }

    @Override
    protected float getSoundVolume() {
        return 0.5f;
    }

    //? if <=1.20.4 {
    @Override
    public boolean canBeLeashedBy(PlayerEntity player) {
        return this.isTamed() && this.isOwner(player);
    }
    //?}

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

    //? if <=1.20.4 {
    @Override
    public EntityView method_48926() {
        return this.getWorld();
    }
    //?}

    public enum Fidget implements FidgetTimer.Fidget {
        STRETCH(64),
        HEAD_TILT(60),
        TENDRIL_SHAKE(36);

        private final int duration;

        Fidget(int duration) {
            this.duration = duration;
        }

        @Override
        public int getDuration() {
            return this.duration;
        }
    }
}
