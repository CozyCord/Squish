package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.entity.companion.CompanionFollowOwnerGoal;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.registry.entity.wither.SideHead;
import net.cozystudios.squish.registry.entity.wither.WitherAttackGoal;
import net.cozystudios.squish.util.FidgetTimer;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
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

    public BabyWitherEntity(EntityType<? extends TameableEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createBabyWitherAttributes() {
        return TameableEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 40.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.34)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.2)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new SitGoal(this));
        this.goalSelector.add(3, new WitherAttackGoal(this));
        this.goalSelector.add(4, new CompanionFollowOwnerGoal(this));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.45));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        this.goalSelector.add(7, new LookAroundGoal(this));

        this.targetSelector.add(1, new TrackOwnerAttackerGoal(this));
        this.targetSelector.add(2, new AttackWithOwnerGoal(this));
        this.targetSelector.add(3, new RevengeGoal(this));
        this.targetSelector.add(4, new ActiveTargetGoal<>(this, MobEntity.class, 10, true, true, this::isThreat));
    }

    @Override
    public EntityGroup getGroup() {
        return EntityGroup.UNDEAD;
    }

    @Override
    public boolean isUndead() {
        return false;
    }

    @Override
    public boolean canHaveStatusEffect(StatusEffectInstance effect) {
        if (effect.getEffectType() == StatusEffects.WITHER) return false;
        return effect.getEffectType() == StatusEffects.REGENERATION || super.canHaveStatusEffect(effect);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return source.isOf(DamageTypes.WITHER) || super.isInvulnerableTo(source);
    }

    @Override
    protected float getActiveEyeHeight(EntityPose pose, EntityDimensions dimensions) {
        return 0.8f;
    }

    public void startShot() {
        this.shotTicks = SHOOT_DELAY;
        this.getWorld().sendEntityStatus(this, SHOOT_STATUS);
    }

    private void launchSkull() {
        LivingEntity target = this.getTarget();
        if (target == null || !target.isAlive() || !this.canTarget(target)) return;

        BabyWitherSkullEntity skull = SquishEntities.BABY_WITHER_SKULL.create(this.getWorld());
        if (skull == null) return;
        Vec3d aim = target.getBoundingBox().getCenter().subtract(this.getEyePos()).normalize();
        Vec3d mouth = this.getEyePos().add(aim.multiply(0.4));
        skull.launch(this, target, mouth, aim, this.random.nextInt(8) == 0);
        this.getWorld().spawnEntity(skull);
        this.playSound(SoundEvents.ENTITY_WITHER_SHOOT, 0.25f, 1.8f);
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        if (!this.hasVehicle()) this.requestFlight();
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (this.getWorld().isClient) {
            if (!this.isInvisible() && this.random.nextInt(12) == 0) {
                this.getWorld().addParticle(ParticleTypes.SMOKE, this.getParticleX(0.5), this.getBodyY(0.7), this.getParticleZ(0.5), 0.0, 0.0, 0.0);
            }
            return;
        }
        if (this.shotTicks > 0 && --this.shotTicks == 0) this.launchSkull();
    }

    @Override
    public void travel(Vec3d movementInput) {
        if (this.isHatching()) {
            this.setVelocity(Vec3d.ZERO);
            return;
        }
        super.travel(movementInput);
    }

    @Override
    protected Vec3d adjustFlight(Vec3d velocity) {
        double height = this.getHeightAboveGround();
        double rise = MathHelper.clamp((HOVER_HEIGHT - height) * 0.2, -0.15, 0.1);
        if (velocity.lengthSquared() < 1.0E-4) return height > GROUND_RANGE ? velocity : new Vec3d(0.0, rise, 0.0);
        return height < HOVER_HEIGHT ? new Vec3d(velocity.x, Math.max(velocity.y, rise), velocity.z) : velocity;
    }

    private double getHeightAboveGround() {
        Vec3d start = this.getPos().add(0.0, 0.05, 0.0);
        HitResult hit = this.getWorld().raycast(new RaycastContext(start, start.add(0.0, -GROUND_RANGE - 0.1, 0.0),
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.ANY, this));
        return hit.getType() == HitResult.Type.MISS ? Double.MAX_VALUE : this.getY() - hit.getPos().y;
    }

    @Override
    protected void tickHatching(int ticks) {
        int elapsed = ASSEMBLE_DURATION - ticks;
        if (elapsed < 48 && elapsed % 4 == 0) {
            this.spawnSoulSand(elapsed > 22 ? 8 : 4);
        }
        if (elapsed == 12) {
            this.playSound(SoundEvents.BLOCK_SOUL_SAND_STEP, 1.0f, 0.8f);
        } else if (elapsed == 22) {
            this.playSound(SoundEvents.BLOCK_SOUL_SAND_BREAK, 1.0f, 0.8f);
            ((ServerWorld) this.getWorld()).spawnParticles(ParticleTypes.SOUL, this.getX(), this.getY() + 0.2, this.getZ(), 12, 0.35, 0.1, 0.35, 0.03);
        } else if (elapsed == 41 || elapsed == 48) {
            this.popHead(elapsed == 41 ? 1 : -1);
        } else if (elapsed == 60) {
            this.playSound(SoundEvents.ENTITY_WITHER_AMBIENT, 0.4f, 1.9f);
        }
    }

    private void spawnSoulSand(int count) {
        BlockState ground = this.getWorld().getBlockState(BlockPos.ofFloored(this.getX(), this.getY() - 0.3, this.getZ()));
        if (ground.isAir()) return;
        ((ServerWorld) this.getWorld()).spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, ground),
                this.getX(), this.getY() + 0.05, this.getZ(), count, 0.3, 0.05, 0.3, 0.05);
    }

    private void popHead(int side) {
        this.playSound(SoundEvents.BLOCK_BONE_BLOCK_PLACE, 1.0f, side > 0 ? 1.3f : 1.6f);
        Vec3d head = this.getSideHeadPos(side);
        ((ServerWorld) this.getWorld()).spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, Blocks.SOUL_SAND.getDefaultState()),
                head.x, head.y, head.z, 10, 0.12, 0.12, 0.12, 0.05);
    }

    public Vec3d getSideHeadPos(int side) {
        Vec3d right = Vec3d.fromPolar(0.0f, this.bodyYaw + 90.0f);
        return this.getPos().add(right.multiply(0.47 * side)).add(0.0, 0.8, 0.0);
    }

    @Override
    protected void tickAnimations() {
        super.tickAnimations();
        if (this.shootAnimationTicks > 0) this.shootAnimationTicks--;
        double speed = this.getClientSpeed();
        this.lastMoveProgress = this.moveProgress;
        this.moveProgress += (MathHelper.clamp((float) speed / 0.2f, 0.0f, 1.0f) - this.moveProgress) * 0.2f;
        this.rightHead.tick();
        this.leftHead.tick();
        this.fidgets.tick(speed < 0.02 && this.moveProgress < 0.1f && !this.isInSittingPose() && !this.isHatching()
                && this.shootAnimationTicks == 0 && this.getSniffTime(0.0f) == 0.0f, this.random);
    }

    public float getMoveProgress(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastMoveProgress, this.moveProgress);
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
    public void handleStatus(byte status) {
        if (status == SHOOT_STATUS) {
            this.shootAnimationTicks = SHOOT_DURATION;
        } else {
            super.handleStatus(status);
        }
    }

    @Override
    protected int getHatchDuration() {
        return ASSEMBLE_DURATION;
    }

    @Override
    protected SoundEvent getHatchStartSound() {
        return SoundEvents.BLOCK_SOUL_SAND_PLACE;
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
        return SoundEvents.ENTITY_WITHER_AMBIENT;
    }

    @Override
    protected boolean canSniff() {
        return this.getVelocity().horizontalLengthSquared() < 1.0E-3;
    }

    @Override
    protected double getTakeoffSpeed() {
        return 0.05;
    }

    @Override
    protected double getHeightAbove(Entity target) {
        return Math.min(1.0, target.getHeight() * 0.6);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return this.isHatching() ? null : SoundEvents.ENTITY_WITHER_AMBIENT;
    }

    @Override
    public int getMinAmbientSoundDelay() {
        return 240;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_WITHER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_WITHER_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
    }

    @Override
    protected float getSoundVolume() {
        return 0.3f;
    }

    @Override
    public float getSoundPitch() {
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
