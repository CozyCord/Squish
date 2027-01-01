package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.entity.companion.CompanionFlutterGoal;
import net.cozystudios.squish.registry.entity.companion.CompanionFollowOwnerGoal;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.cozystudios.squish.registry.entity.dragon.DragonAttackGoal;
import net.cozystudios.squish.registry.entity.dragon.LandOnOwnerHeadGoal;
import net.cozystudios.squish.util.FidgetTimer;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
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

    public BabyEnderDragonEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createBabyEnderDragonAttributes() {
        return GameCompat.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 60.0)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.FLYING_SPEED, 0.38)
                .add(Attributes.ATTACK_DAMAGE, 5.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.2)
                .add(Attributes.FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(3, new DragonAttackGoal(this));
        this.goalSelector.addGoal(4, new CompanionFollowOwnerGoal(this));
        this.goalSelector.addGoal(5, new LandOnOwnerHeadGoal(this));
        this.goalSelector.addGoal(6, new CompanionFlutterGoal(this));
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 0.9));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, true, this::isThreat));
    }

    public boolean canBurn(LivingEntity entity) {
        if (entity == this || !entity.isAlive() || this.isOwnedBy(entity) || !this.canAttack(entity)) return false;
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
        this.level().broadcastEntityEvent(this, BREATH_STATUS);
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
    //? if >=1.21.2 {
    /*public boolean doHurtTarget(ServerLevel world, Entity target) {
    *///?} else {
    public boolean doHurtTarget(Entity target) {
    //?}
        this.level().broadcastEntityEvent(this, BITE_STATUS);
        //? if >=1.21.2 {
        /*boolean hit = super.doHurtTarget(world, target);
        *///?} else {
        boolean hit = super.doHurtTarget(target);
        //?}
        if (hit) this.playSound(SoundEvents.FOX_BITE, 0.7f, 0.9f);
        return hit;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide()) return;

        if (this.perchCooldown > 0) this.perchCooldown--;
        if (this.breathTicks > 0) this.tickBreath();
        if (this.isFlying()) {
            int interval = this.getDeltaMovement().horizontalDistanceSqr() > 0.3 ? 40 : 12;
            if (this.tickCount % interval == 0) this.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.12f, 1.8f);
        }
    }

    @Override
    protected void tickHatching(int ticks) {
        if (ticks == 48 || ticks == 38) {
            this.playSound(SoundEvents.TURTLE_EGG_CRACK, 0.8f, 0.9f);
        } else if (ticks == 32) {
            this.playSound(SoundEvents.TURTLE_EGG_HATCH, 1.0f, 0.8f);
            ((ServerLevel) this.level()).sendParticles(
                    new BlockParticleOption(ParticleTypes.BLOCK, SquishBlocks.BABY_DRAGON_EGG.defaultBlockState()),
                    this.getX(), this.getY(0.4), this.getZ(), 40, 0.25, 0.25, 0.25, 0.1);
        } else if (ticks == 14) {
            this.playSound(SoundEvents.ENDER_DRAGON_AMBIENT, 0.5f, 2.0f);
        }
    }

    private void tickBreath() {
        this.breathTicks--;
        int elapsed = BREATH_DURATION - this.breathTicks;
        LivingEntity target = this.getTarget();
        if (elapsed == 12) this.playSound(SoundEvents.ENDER_DRAGON_SHOOT, 0.5f, 1.7f);

        if (elapsed >= 12 && elapsed <= 28) {
            Vec3 facing = target != null
                    ? target.position().add(0.0, target.getBbHeight() * 0.5, 0.0).subtract(this.getEyePosition()).normalize()
                    : Vec3.directionFromRotation(this.getXRot(), this.getYHeadRot());
            Vec3 mouth = this.getEyePosition().add(facing.scale(0.7));
            for (int i = 0; i < 3; i++) {
                ((ServerLevel) this.level()).sendParticles(GameCompat.DRAGON_BREATH, mouth.x, mouth.y, mouth.z, 0,
                        facing.x + this.random.nextGaussian() * 0.12,
                        facing.y + this.random.nextGaussian() * 0.12,
                        facing.z + this.random.nextGaussian() * 0.12, 0.28);
            }
        }

        if (elapsed == 18 && target != null && this.distanceToSqr(target) <= 64.0) {
            DragonBreathCloudEntity cloud = GameCompat.create(SquishEntities.DRAGON_BREATH_CLOUD, this.level());
            if (cloud == null) return;
            cloud.setOwner(this);
            GameCompat.place(cloud, target.getX(), target.getY(), target.getZ(), 0.0f, 0.0f);
            this.level().addFreshEntity(cloud);
        }
    }

    @Override
    protected void tickAnimations() {
        super.tickAnimations();
        if (this.biteTicks > 0) this.biteTicks--;
        if (this.breathAnimationTicks > 0) this.breathAnimationTicks--;
        this.fidgets.tick(this.onGround() && this.getClientSpeed() < 0.01 && !this.isInSittingPose(), this.random);
    }

    @Override
    public void handleEntityEvent(byte status) {
        switch (status) {
            case BITE_STATUS -> this.biteTicks = BITE_DURATION;
            case BREATH_STATUS -> this.breathAnimationTicks = BREATH_DURATION;
            default -> super.handleEntityEvent(status);
        }
    }

    @Override
    protected int getHatchDuration() {
        return HATCH_DURATION;
    }

    @Override
    protected SoundEvent getHatchStartSound() {
        return SoundEvents.TURTLE_EGG_CRACK;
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
        return SoundEvents.ENDER_DRAGON_AMBIENT;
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
        return Math.min(0.6, target.getBbHeight() * 0.3);
    }

    @Override
    protected void toggleSitting() {
        super.toggleSitting();
        this.setPerchCooldown(PERCH_COOLDOWN);
    }

    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return this.isHatching() ? null : SoundEvents.ENDER_DRAGON_AMBIENT;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 240;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENDER_DRAGON_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENDER_DRAGON_HURT;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(GameCompat.WOLF_STEP, 0.15f, 1.3f);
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
