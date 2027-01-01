package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.registry.entity.warden.SonicBoomGoal;
import net.cozystudios.squish.registry.entity.warden.WardenMeleeGoal;
import net.cozystudios.squish.util.FidgetTimer;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SavedValues;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.5 {
/*import net.minecraft.world.entity.EntityReference;
*///?}
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}

import java.util.UUID;

public class BabyWardenEntity extends GuardianBabyEntity implements NeutralMob {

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
    private static final UniformInt ANGER_TIME_RANGE = TimeUtil.rangeOfSeconds(20, 39);
    private static final EntityDataAccessor<Integer> ANGER_TIME =
            SynchedEntityData.defineId(BabyWardenEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EMERGE_TICKS =
            SynchedEntityData.defineId(BabyWardenEntity.class, EntityDataSerializers.INT);

    //? if >=1.21.11 {
    /*@Nullable
    private EntityReference<LivingEntity> angryAt;
    *///?} else {
    @Nullable
    private UUID angryAt;
    //?}
    private int sniffTicks;
    private int attackTicks;
    private int boomTicks;
    private int boomCooldown;
    private final FidgetTimer<Fidget> fidgets = new FidgetTimer<>(Fidget.values(), 140);

    public BabyWardenEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createBabyWardenAttributes() {
        return GameCompat.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.ATTACK_DAMAGE, 6.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4)
                .add(Attributes.FOLLOW_RANGE, 20.0);
    }

    

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ANGER_TIME, 0);
        builder.define(EMERGE_TICKS, 0);
    }

    @Override
    protected Item getCandy() {
        return SquishItems.SCULK_CANDY;
    }

    @Override
    protected void playSitSound() {
        this.playSound(SoundEvents.WARDEN_TENDRIL_CLICKS, 0.6f, 1.6f);
    }

    @Override
    protected boolean isBusy() {
        return this.isEmerging();
    }

    @Override
    protected void onTamed() {
        this.stopBeingAngry();
    }

    @Override
    public void dropKeepsake() {
        WardenHeart.drop(this);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new SonicBoomGoal(this));
        this.goalSelector.addGoal(4, new WardenMeleeGoal(this));
        this.goalSelector.addGoal(5, new FollowOwnerGoal(this, 1.1, 4.0f, 1.5f));
        
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, this::isAngryAt));
        this.targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, true, this::isThreat));
        this.targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, false));
    }

    private static boolean isOffLimits(LivingEntity target) {
        return target instanceof Creeper || target instanceof Warden || target instanceof WitherBoss;
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        if (isOffLimits(target)) return false;
        UUID owner = GameCompat.getOwnerId(this);
        if (this.isTame() && target instanceof TamableAnimal pet && pet.isTame() && owner != null && owner.equals(GameCompat.getOwnerId(pet))) return false;
        return super.canAttack(target);
    }

    @Override
    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if (isOffLimits(target)) return false;
        if (target instanceof Player victim && owner instanceof Player attacker && !attacker.canHarmPlayer(victim)) return false;
        if (target instanceof AbstractHorse horse && horse.isTamed()) return false;
        return !(target instanceof TamableAnimal pet && pet.isTame());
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
        return target != null && target.isAlive() && this.canAttack(target) && this.closerThan(target, 15.0, 20.0);
    }

    public void chargeSonicBoom() {
        this.level().broadcastEntityEvent(this, EntityEvent.SONIC_CHARGE);
        this.playSound(SoundEvents.WARDEN_SONIC_CHARGE, 1.0f, BOOM_PITCH);
    }

    public void releaseSonicBoom() {
        LivingEntity target = this.getTarget();
        if (!this.isInBoomRange(target) || !(this.level() instanceof ServerLevel world)) return;

        Vec3 chest = new Vec3(this.getX(), this.getY(0.5), this.getZ());
        Vec3 path = target.getEyePosition().subtract(chest);
        Vec3 direction = path.normalize();
        int length = Mth.floor(path.length()) + 7;
        for (int i = 1; i < length; i++) {
            Vec3 point = chest.add(direction.scale(i));
            world.sendParticles(ParticleTypes.SONIC_BOOM, point.x, point.y, point.z, 1, 0.0, 0.0, 0.0, 0.0);
        }

        this.playSound(SoundEvents.WARDEN_SONIC_BOOM, 1.0f, BOOM_PITCH);
        GameCompat.hurt(target, world.damageSources().sonicBoom(this), BOOM_DAMAGE);
        double push = 1.0 - target.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
        target.push(direction.x * 1.5 * push, direction.y * 0.4 * push, direction.z * 1.5 * push);
    }

    public void finishSonicBoom() {
        this.boomCooldown = BOOM_COOLDOWN;
    }

    public void startEmerging() {
        this.entityData.set(EMERGE_TICKS, EMERGE_DURATION);
        this.playSound(SoundEvents.WARDEN_EMERGE, 1.0f, 1.7f);
    }

    public boolean isEmerging() {
        return this.entityData.get(EMERGE_TICKS) > 0;
    }

    public float getEmergeProgress(float tickDelta) {
        int ticks = this.entityData.get(EMERGE_TICKS);
        return ticks <= 0 ? 1.0f : Math.clamp((EMERGE_DURATION - ticks + tickDelta) / EMERGE_DURATION, 0.0f, 1.0f);
    }

    public float getSniffProgress(float tickDelta) {
        return this.sniffTicks <= 0 ? 0.0f : Math.clamp((SNIFF_DURATION - this.sniffTicks + tickDelta) / SNIFF_DURATION, 0.0f, 1.0f);
    }

    public float getAttackProgress(float tickDelta) {
        return this.attackTicks <= 0 ? 0.0f : Math.clamp((ATTACK_DURATION - this.attackTicks + tickDelta) / ATTACK_DURATION, 0.0f, 1.0f);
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
    public boolean dampensVibrations() {
        return true;
    }

    @Override
    //? if >=1.21.2 {
    /*public boolean doHurtTarget(ServerLevel world, Entity target) {
    *///?} else {
    public boolean doHurtTarget(Entity target) {
    //?}
        this.level().broadcastEntityEvent(this, ATTACK_STATUS);
        this.delaySonicBoom(BOOM_DELAY_AFTER_ATTACK);
        //? if >=1.21.2 {
        /*boolean hit = super.doHurtTarget(world, target);
        *///?} else {
        boolean hit = super.doHurtTarget(target);
        //?}
        if (hit) this.playSound(SoundEvents.WARDEN_ATTACK_IMPACT, 0.6f, this.getVoicePitch());
        return hit;
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (this.level().isClientSide()) {
            if (this.sniffTicks > 0) this.sniffTicks--;
            if (this.attackTicks > 0) this.attackTicks--;
            this.tickBoomAnimation();
            if (this.isEmerging()) this.addDigParticles();
            boolean still = Math.hypot(this.getX() - this.xo, this.getZ() - this.zo) < 0.01;
            this.fidgets.tick(still && this.onGround() && !this.isInSittingPose() && !this.isEmerging()
                    && this.attackTicks == 0 && this.sniffTicks == 0 && this.boomTicks == 0, this.random);
            return;
        }

        if (this.boomCooldown > 0) this.boomCooldown--;
        this.updatePersistentAnger((ServerLevel) this.level(), true);

        int emergeTicks = this.entityData.get(EMERGE_TICKS);
        if (emergeTicks > 0) {
            this.entityData.set(EMERGE_TICKS, emergeTicks - 1);
        } else if (this.getTarget() == null && this.random.nextInt(300) == 0) {
            this.sniff();
        }
    }

    private void tickBoomAnimation() {
        if (this.boomTicks <= 0) return;
        this.boomTicks = this.getSitProgress(1.0f) >= 1.0f ? 0 : this.boomTicks - 1;
        this.yBodyRot += Mth.wrapDegrees(this.yHeadRot - this.yBodyRot) * 0.3f;
    }

    private void sniff() {
        this.level().broadcastEntityEvent(this, SNIFF_STATUS);
        this.playSound(SoundEvents.WARDEN_SNIFF, 0.4f, this.getVoicePitch());
        this.level().getEntitiesOfClass(FlyingCompanionEntity.class, this.getBoundingBox().inflate(8.0))
                .forEach(FlyingCompanionEntity::sniff);
    }

    private void addDigParticles() {
        BlockState ground = this.getBlockStateOn();
        if (ground.getRenderShape() == RenderShape.INVISIBLE) return;

        for (int i = 0; i < 6; i++) {
            this.level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, ground),
                    this.getX() + Mth.randomBetween(this.random, -0.5f, 0.5f),
                    this.getY(),
                    this.getZ() + Mth.randomBetween(this.random, -0.5f, 0.5f),
                    0.0, 0.1, 0.0);
        }
    }

    @Override
    public void handleEntityEvent(byte status) {
        if (status == SNIFF_STATUS) {
            this.sniffTicks = SNIFF_DURATION;
        } else if (status == ATTACK_STATUS) {
            this.attackTicks = ATTACK_DURATION;
        } else if (status == EntityEvent.SONIC_CHARGE) {
            this.boomTicks = BOOM_DURATION;
        } else {
            super.handleEntityEvent(status);
        }
    }

    //? if >=1.21.11 {
    /*@Override
    public long getPersistentAngerEndTime() {
        int angerTime = this.entityData.get(ANGER_TIME);
        return angerTime > 0 ? this.level().getGameTime() + angerTime : NO_ANGER_END_TIME;
    }

    @Override
    public void setPersistentAngerEndTime(long endTime) {
        this.entityData.set(ANGER_TIME, endTime > 0L ? (int) Math.max(0L, endTime - this.level().getGameTime()) : 0);
    }

    @Override
    public void updatePersistentAnger(ServerLevel world, boolean keepAngryAtPlayers) {
        LivingEntity target = this.getTarget();
        if ((target == null || target.isDeadOrDying()) && this.angryAt != null && world.getEntity(this.angryAt.getUUID()) instanceof Mob) {
            this.stopBeingAngry();
            return;
        }

        if (target != null && (this.angryAt == null || !this.angryAt.matches(target))) {
            this.setPersistentAngerTarget(EntityReference.of(target));
            this.startPersistentAngerTimer();
        }

        int angerTime = this.entityData.get(ANGER_TIME);
        if (angerTime > 0 && (!(target instanceof Player) || !keepAngryAtPlayers)) {
            this.entityData.set(ANGER_TIME, angerTime - 1);
            if (angerTime == 1) this.stopBeingAngry();
        }
    }

    @Override
    public void addPersistentAngerSaveData(ValueOutput output) {
        output.putInt("AngerTime", this.entityData.get(ANGER_TIME));
        output.storeNullable(TAG_ANGRY_AT, EntityReference.codec(), this.angryAt);
    }

    @Nullable
    @Override
    public EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.angryAt;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> angryAt) {
        this.angryAt = angryAt;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setTimeToRemainAngry(ANGER_TIME_RANGE.sample(this.random));
    }
    *///?} else {
    @Override
    public int getRemainingPersistentAngerTime() {
        return this.entityData.get(ANGER_TIME);
    }

    @Override
    public void setRemainingPersistentAngerTime(int angerTime) {
        this.entityData.set(ANGER_TIME, angerTime);
    }

    @Nullable
    @Override
    public UUID getPersistentAngerTarget() {
        return this.angryAt;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID angryAt) {
        this.angryAt = angryAt;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(ANGER_TIME_RANGE.sample(this.random));
    }
    //?}

    @Override
    protected void save(SavedValues values) {
        super.save(values);
        values.putInt("EmergeTicks", this.entityData.get(EMERGE_TICKS));
    }

    @Override
    protected void load(SavedValues values) {
        super.load(values);
        this.entityData.set(EMERGE_TICKS, values.getInt("EmergeTicks"));
    }

    //? if >=1.21.6 {
    /*@Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        this.addPersistentAngerSaveData(output);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.readPersistentAngerSaveData(this.level(), input);
    }
    *///?} else {
    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        this.addPersistentAngerSaveData(nbt);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
        this.readPersistentAngerSaveData(this.level(), nbt);
    }
    //?}

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        if (this.isEmerging()) return null;
        return this.isAngry() ? SoundEvents.WARDEN_ANGRY : SoundEvents.WARDEN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.WARDEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WARDEN_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.WARDEN_STEP, 0.2f, 1.8f);
    }

    @Override
    protected float getSoundVolume() {
        return 0.5f;
    }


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
