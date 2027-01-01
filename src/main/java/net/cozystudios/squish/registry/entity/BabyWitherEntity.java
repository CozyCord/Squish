package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.entity.companion.CompanionFollowOwnerGoal;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.registry.entity.wither.SideHead;
import net.cozystudios.squish.registry.entity.wither.WitherAttackGoal;
import net.cozystudios.squish.util.FidgetTimer;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class BabyWitherEntity extends FlyingCompanionEntity {

    public static final int ASSEMBLE_DURATION = 80;
    public static final int SHOOT_DURATION = 14;

    private static final byte SHOOT_STATUS = 4;
    private static final int SHOOT_DELAY = 7;
    private static final double HOVER_HEIGHT = 0.5;
    private static final double GROUND_RANGE = 6.0;

    private int shotTicks;
    private int shootAnimationTicks;
    private float moveProgress;
    private float lastMoveProgress;
    private final FidgetTimer<Fidget> fidgets = new FidgetTimer<>(Fidget.values(), 140);
    private final SideHead rightHead = new SideHead(this, 1);
    private final SideHead leftHead = new SideHead(this, -1);

    public BabyWitherEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createBabyWitherAttributes() {
        return GameCompat.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.FLYING_SPEED, 0.34)
                .add(Attributes.ATTACK_DAMAGE, 4.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.2)
                .add(Attributes.FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new WitherAttackGoal(this));
        this.goalSelector.addGoal(4, new CompanionFollowOwnerGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.45));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, true, this::isThreat));
    }

    @Override
    public boolean isInvertedHealAndHarm() {
        return false;
    }

    //? if <26.4 {
    @Override
    public boolean canBeAffected(MobEffectInstance effect) {
        if (effect.getEffect() == MobEffects.WITHER) return false;
        return effect.getEffect() == MobEffects.REGENERATION || super.canBeAffected(effect);
    }
    //?}

    //? if >=1.21.2 {
    /*@Override
    public boolean isInvulnerableTo(ServerLevel world, DamageSource source) {
        return source.is(DamageTypes.WITHER) || super.isInvulnerableTo(world, source);
    }
    *///?} else {
    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return source.is(DamageTypes.WITHER) || super.isInvulnerableTo(source);
    }
    //?}

    public void startShot() {
        this.shotTicks = SHOOT_DELAY;
        this.level().broadcastEntityEvent(this, SHOOT_STATUS);
    }

    private void launchSkull() {
        LivingEntity target = this.getTarget();
        if (target == null || !target.isAlive() || !this.canAttack(target)) return;

        BabyWitherSkullEntity skull = GameCompat.create(SquishEntities.BABY_WITHER_SKULL, this.level());
        if (skull == null) return;
        Vec3 aim = target.getBoundingBox().getCenter().subtract(this.getEyePosition()).normalize();
        Vec3 mouth = this.getEyePosition().add(aim.scale(0.4));
        skull.launch(this, target, mouth, aim, this.random.nextInt(8) == 0);
        this.level().addFreshEntity(skull);
        this.playSound(SoundEvents.WITHER_SHOOT, 0.25f, 1.8f);
    }

    @Override
    //? if >=1.21.2 {
    /*protected void customServerAiStep(ServerLevel world) {
        super.customServerAiStep(world);
    *///?} else {
    protected void customServerAiStep() {
        super.customServerAiStep();
    //?}
        if (!this.isPassenger()) this.requestFlight();
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide()) {
            if (!this.isInvisible() && this.random.nextInt(12) == 0) {
                this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(0.5), this.getY(0.7), this.getRandomZ(0.5), 0.0, 0.0, 0.0);
            }
            return;
        }
        if (this.shotTicks > 0 && --this.shotTicks == 0) this.launchSkull();
    }

    @Override
    public void travel(Vec3 movementInput) {
        if (this.isHatching()) {
            this.setDeltaMovement(Vec3.ZERO);
            return;
        }
        super.travel(movementInput);
    }

    @Override
    protected Vec3 adjustFlight(Vec3 velocity) {
        double height = this.getHeightAboveGround();
        double rise = Math.clamp((HOVER_HEIGHT - height) * 0.2, -0.15, 0.1);
        if (velocity.lengthSqr() < 1.0E-4) return height > GROUND_RANGE ? velocity : new Vec3(0.0, rise, 0.0);
        return height < HOVER_HEIGHT ? new Vec3(velocity.x, Math.max(velocity.y, rise), velocity.z) : velocity;
    }

    private double getHeightAboveGround() {
        Vec3 start = this.position().add(0.0, 0.05, 0.0);
        HitResult hit = this.level().clip(new ClipContext(start, start.add(0.0, -GROUND_RANGE - 0.1, 0.0),
                ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, this));
        return hit.getType() == HitResult.Type.MISS ? Double.MAX_VALUE : this.getY() - hit.getLocation().y;
    }

    @Override
    protected void tickHatching(int ticks) {
        int elapsed = ASSEMBLE_DURATION - ticks;
        if (elapsed < 48 && elapsed % 4 == 0) {
            this.spawnSoulSand(elapsed > 22 ? 8 : 4);
        }
        if (elapsed == 12) {
            this.playSound(GameCompat.SOUL_SAND_STEP, 1.0f, 0.8f);
        } else if (elapsed == 22) {
            this.playSound(GameCompat.SOUL_SAND_BREAK, 1.0f, 0.8f);
            ((ServerLevel) this.level()).sendParticles(ParticleTypes.SOUL, this.getX(), this.getY() + 0.2, this.getZ(), 12, 0.35, 0.1, 0.35, 0.03);
        } else if (elapsed == 41 || elapsed == 48) {
            this.popHead(elapsed == 41 ? 1 : -1);
        } else if (elapsed == 60) {
            this.playSound(SoundEvents.WITHER_AMBIENT, 0.4f, 1.9f);
        }
    }

    private void spawnSoulSand(int count) {
        BlockState ground = this.level().getBlockState(BlockPos.containing(this.getX(), this.getY() - 0.3, this.getZ()));
        if (ground.isAir()) return;
        ((ServerLevel) this.level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ground),
                this.getX(), this.getY() + 0.05, this.getZ(), count, 0.3, 0.05, 0.3, 0.05);
    }

    private void popHead(int side) {
        this.playSound(GameCompat.BONE_BLOCK_PLACE, 1.0f, side > 0 ? 1.3f : 1.6f);
        Vec3 head = this.getSideHeadPos(side);
        ((ServerLevel) this.level()).sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SOUL_SAND.defaultBlockState()),
                head.x, head.y, head.z, 10, 0.12, 0.12, 0.12, 0.05);
    }

    public Vec3 getSideHeadPos(int side) {
        Vec3 right = Vec3.directionFromRotation(0.0f, this.yBodyRot + 90.0f);
        return this.position().add(right.scale(0.47 * side)).add(0.0, 0.8, 0.0);
    }

    @Override
    protected void tickAnimations() {
        super.tickAnimations();
        if (this.shootAnimationTicks > 0) this.shootAnimationTicks--;
        double speed = this.getClientSpeed();
        this.lastMoveProgress = this.moveProgress;
        this.moveProgress += (Math.clamp((float) speed / 0.2f, 0.0f, 1.0f) - this.moveProgress) * 0.2f;
        this.rightHead.tick();
        this.leftHead.tick();
        this.fidgets.tick(speed < 0.02 && this.moveProgress < 0.1f && !this.isInSittingPose() && !this.isHatching()
                && this.shootAnimationTicks == 0 && this.getSniffTime(0.0f) == 0.0f, this.random);
    }

    public float getMoveProgress(float tickDelta) {
        return Mth.lerp(tickDelta, this.lastMoveProgress, this.moveProgress);
    }

    public float getShootTime(float tickDelta) {
        return elapsedSeconds(this.shootAnimationTicks, SHOOT_DURATION, tickDelta);
    }

    public Fidget getFidget() {
        return this.fidgets.getFidget();
    }

    public float getFidgetTime(float tickDelta) {
        return this.fidgets.getTime(tickDelta);
    }

    public SideHead getRightHead() {
        return this.rightHead;
    }

    public SideHead getLeftHead() {
        return this.leftHead;
    }

    @Override
    public void handleEntityEvent(byte status) {
        if (status == SHOOT_STATUS) {
            this.shootAnimationTicks = SHOOT_DURATION;
        } else {
            super.handleEntityEvent(status);
        }
    }

    @Override
    protected int getHatchDuration() {
        return ASSEMBLE_DURATION;
    }

    @Override
    protected SoundEvent getHatchStartSound() {
        return GameCompat.SOUL_SAND_PLACE;
    }

    @Override
    protected Item getCandy() {
        return SquishItems.WITHER_CANDY;
    }

    @Override
    protected ItemStack getKeepsake() {
        return new ItemStack(SquishBlocks.BABY_WITHER_SKULL);
    }

    @Override
    protected SoundEvent getSitSound() {
        return SoundEvents.WITHER_AMBIENT;
    }

    @Override
    protected boolean canSniff() {
        return this.getDeltaMovement().horizontalDistanceSqr() < 1.0E-3;
    }

    @Override
    protected double getTakeoffSpeed() {
        return 0.05;
    }

    @Override
    protected double getHeightAbove(Entity target) {
        return Math.min(1.0, target.getBbHeight() * 0.6);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return this.isHatching() ? null : SoundEvents.WITHER_AMBIENT;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 240;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.WITHER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WITHER_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
    }

    @Override
    protected float getSoundVolume() {
        return 0.3f;
    }

    @Override
    public float getVoicePitch() {
        return 1.8f + this.random.nextFloat() * 0.2f;
    }

    public enum Fidget implements FidgetTimer.Fidget {
        YAWN(64),
        HEAD_SHAKE(40),
        HEAD_BUMP(72),
        HEAD_SPIN(56);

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
