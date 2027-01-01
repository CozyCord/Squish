package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.entity.companion.CompanionFlutterGoal;
import net.cozystudios.squish.registry.entity.companion.CompanionFollowOwnerGoal;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.registry.entity.dragon.DragonAttackGoal;
import net.cozystudios.squish.registry.entity.dragon.LandOnOwnerHeadGoal;
import net.cozystudios.squish.util.FidgetTimer;
import net.minecraft.block.BlockState;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BabyEnderDragonEntity extends FlyingCompanionEntity {

    public static final int HATCH_DURATION = 64;
    public static final int BITE_DURATION = 12;
    public static final int BREATH_DURATION = 40;

    private static final byte BITE_STATUS = 4;
    private static final byte BREATH_STATUS = 62;
    private static final int PERCH_COOLDOWN = 100;

    private int breathTicks;
    private int perchCooldown = PERCH_COOLDOWN;
    private int biteTicks;
    private int breathAnimationTicks;
    private final FidgetTimer<Fidget> fidgets = new FidgetTimer<>(Fidget.values(), 60);

    public BabyEnderDragonEntity(EntityType<? extends TameableEntity> type, World world) {
        super(type, world);
    }

    public static DefaultAttributeContainer.Builder createBabyEnderDragonAttributes() {
        return TameableEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 60.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.28)
                .add(EntityAttributes.GENERIC_FLYING_SPEED, 0.38)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 5.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.2)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new SwimGoal(this));
        this.goalSelector.add(2, new SitGoal(this));
        this.goalSelector.add(3, new DragonAttackGoal(this));
        this.goalSelector.add(4, new CompanionFollowOwnerGoal(this));
        this.goalSelector.add(5, new LandOnOwnerHeadGoal(this));
        this.goalSelector.add(6, new CompanionFlutterGoal(this));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 0.9));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
        this.goalSelector.add(9, new LookAroundGoal(this));

        this.targetSelector.add(1, new TrackOwnerAttackerGoal(this));
        this.targetSelector.add(2, new AttackWithOwnerGoal(this));
        this.targetSelector.add(3, new RevengeGoal(this));
        this.targetSelector.add(4, new ActiveTargetGoal<>(this, MobEntity.class, 10, true, true, this::isThreat));
    }

    public boolean canBurn(LivingEntity entity) {
        if (entity == this || !entity.isAlive() || this.isOwner(entity) || !this.canTarget(entity)) return false;
        return entity == this.getTarget() || this.isThreat(entity);
    }

    public boolean isReadyToPerch() {
        return this.perchCooldown <= 0;
    }

    public void setPerchCooldown(int ticks) {
        this.perchCooldown = ticks;
    }

    public boolean isBreathing() {
        return this.breathTicks > 0;
    }

    public void startBreath() {
        this.breathTicks = BREATH_DURATION;
        this.getWorld().sendEntityStatus(this, BREATH_STATUS);
    }

    public float getBiteTime(float tickDelta) {
        return elapsedSeconds(this.biteTicks, BITE_DURATION, tickDelta);
    }

    public float getBreathTime(float tickDelta) {
        return elapsedSeconds(this.breathAnimationTicks, BREATH_DURATION, tickDelta);
    }

    public Fidget getFidget() {
        return this.fidgets.getFidget();
    }

    public float getFidgetTime(float tickDelta) {
        return this.fidgets.getTime(tickDelta);
    }

    @Override
    public boolean tryAttack(Entity target) {
        this.getWorld().sendEntityStatus(this, BITE_STATUS);
        boolean hit = super.tryAttack(target);
        if (hit) this.playSound(SoundEvents.ENTITY_FOX_BITE, 0.7f, 0.9f);
        return hit;
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        if (this.getWorld().isClient) return;

        if (this.perchCooldown > 0) this.perchCooldown--;
        if (this.breathTicks > 0) this.tickBreath();
        if (this.isFlying()) {
            int interval = this.getVelocity().horizontalLengthSquared() > 0.3 ? 40 : 12;
            if (this.age % interval == 0) this.playSound(SoundEvents.ENTITY_ENDER_DRAGON_FLAP, 0.12f, 1.8f);
        }
    }

    @Override
    protected void tickHatching(int ticks) {
        if (ticks == 48 || ticks == 38) {
            this.playSound(SoundEvents.ENTITY_TURTLE_EGG_CRACK, 0.8f, 0.9f);
        } else if (ticks == 32) {
            this.playSound(SoundEvents.ENTITY_TURTLE_EGG_HATCH, 1.0f, 0.8f);
            ((ServerWorld) this.getWorld()).spawnParticles(
                    new BlockStateParticleEffect(ParticleTypes.BLOCK, SquishBlocks.BABY_DRAGON_EGG.getDefaultState()),
                    this.getX(), this.getBodyY(0.4), this.getZ(), 40, 0.25, 0.25, 0.25, 0.1);
        } else if (ticks == 14) {
            this.playSound(SoundEvents.ENTITY_ENDER_DRAGON_AMBIENT, 0.5f, 2.0f);
        }
    }

    private void tickBreath() {
        this.breathTicks--;
        int elapsed = BREATH_DURATION - this.breathTicks;
        LivingEntity target = this.getTarget();
        if (elapsed == 12) this.playSound(SoundEvents.ENTITY_ENDER_DRAGON_SHOOT, 0.5f, 1.7f);

        if (elapsed >= 12 && elapsed <= 28) {
            Vec3d facing = target != null
                    ? target.getPos().add(0.0, target.getHeight() * 0.5, 0.0).subtract(this.getEyePos()).normalize()
                    : Vec3d.fromPolar(this.getPitch(), this.getHeadYaw());
            Vec3d mouth = this.getEyePos().add(facing.multiply(0.7));
            for (int i = 0; i < 3; i++) {
                ((ServerWorld) this.getWorld()).spawnParticles(ParticleTypes.DRAGON_BREATH, mouth.x, mouth.y, mouth.z, 0,
                        facing.x + this.random.nextGaussian() * 0.12,
                        facing.y + this.random.nextGaussian() * 0.12,
                        facing.z + this.random.nextGaussian() * 0.12, 0.28);
            }
        }

        if (elapsed == 18 && target != null && this.squaredDistanceTo(target) <= 64.0) {
            DragonBreathCloudEntity cloud = SquishEntities.DRAGON_BREATH_CLOUD.create(this.getWorld());
            if (cloud == null) return;
            cloud.setOwner(this);
            cloud.refreshPositionAndAngles(target.getX(), target.getY(), target.getZ(), 0.0f, 0.0f);
            this.getWorld().spawnEntity(cloud);
        }
    }

    @Override
    protected void tickAnimations() {
        super.tickAnimations();
        if (this.biteTicks > 0) this.biteTicks--;
        if (this.breathAnimationTicks > 0) this.breathAnimationTicks--;
        this.fidgets.tick(this.isOnGround() && this.getClientSpeed() < 0.01 && !this.isInSittingPose(), this.random);
    }

    @Override
    public void handleStatus(byte status) {
        switch (status) {
            case BITE_STATUS -> this.biteTicks = BITE_DURATION;
            case BREATH_STATUS -> this.breathAnimationTicks = BREATH_DURATION;
            default -> super.handleStatus(status);
        }
    }

    @Override
    protected int getHatchDuration() {
        return HATCH_DURATION;
    }

    @Override
    protected SoundEvent getHatchStartSound() {
        return SoundEvents.ENTITY_TURTLE_EGG_CRACK;
    }

    @Override
    protected Item getCandy() {
        return SquishItems.DRAGON_CANDY;
    }

    @Override
    protected ItemStack getKeepsake() {
        return new ItemStack(SquishBlocks.BABY_DRAGON_EGG);
    }

    @Override
    protected SoundEvent getSitSound() {
        return SoundEvents.ENTITY_ENDER_DRAGON_AMBIENT;
    }

    @Override
    protected boolean canSniff() {
        return !this.isFlying();
    }

    @Override
    protected double getTakeoffSpeed() {
        return 0.25;
    }

    @Override
    protected double getHeightAbove(Entity target) {
        return Math.min(0.6, target.getHeight() * 0.3);
    }

    @Override
    protected void onSitToggled() {
        this.setPerchCooldown(PERCH_COOLDOWN);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return this.isHatching() ? null : SoundEvents.ENTITY_ENDER_DRAGON_AMBIENT;
    }

    @Override
    public int getMinAmbientSoundDelay() {
        return 240;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_ENDER_DRAGON_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_ENDER_DRAGON_HURT;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.ENTITY_WOLF_STEP, 0.15f, 1.3f);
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
        FLUTTER(76),
        HEAD_SHAKE(42),
        TAIL_FLICK(40);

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
