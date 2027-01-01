package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.util.GameCompat;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class BabyWitherSkullEntity extends Projectile {

    private static final double SPEED = 0.7;
    private static final float DAMAGE = 4.0F;
    private static final int WITHER_DURATION = 60;
    private static final int LIFETIME = 80;
    private static final EntityDataAccessor<Boolean> BLUE =
            SynchedEntityData.defineId(BabyWitherSkullEntity.class, EntityDataSerializers.BOOLEAN);

    @Nullable
    private LivingEntity target;

    public BabyWitherSkullEntity(EntityType<? extends BabyWitherSkullEntity> type, Level world) {
        super(type, world);
    }

    public void launch(BabyWitherEntity wither, LivingEntity target, Vec3 pos, Vec3 direction, boolean blue) {
        this.setOwner(wither);
        this.target = target;
        this.entityData.set(BLUE, blue);
        this.setPos(pos.x, pos.y - this.getBbHeight() / 2.0, pos.z);
        this.setDeltaMovement(direction.scale(SPEED));
        this.faceVelocity();
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(BLUE, false);
    }

    public boolean isBlue() {
        return this.entityData.get(BLUE);
    }

    @Override
    public void tick() {
        super.tick();
        Level world = this.level();

        if (!world.isClientSide()) {
            if (this.target == null || this.tickCount > LIFETIME) {
                this.pop();
                return;
            }
            this.chaseTarget();
            HitResult hit = this.isInsideTarget() ? new EntityHitResult(this.target) : ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
            if (hit.getType() != HitResult.Type.MISS) {
                this.onHit(hit);
                if (this.isRemoved()) return;
            }
        }

        Vec3 velocity = this.getDeltaMovement();
        this.setPos(this.position().add(velocity));
        this.faceVelocity();
        //? if >=1.21.2 {
        /*this.applyEffectsFromBlocks();
        *///?} else {
        this.checkInsideBlocks();
        //?}
        if (world.isClientSide()) {
            world.addParticle(ParticleTypes.SMOKE, this.getX(), this.getY(0.5), this.getZ(), 0.0, 0.0, 0.0);
        }
    }

    private boolean isInsideTarget() {
        return this.target != null && this.target.level() == this.level() && this.canHitEntity(this.target)
                && this.target.getBoundingBox().inflate(0.3).contains(this.position());
    }

    private void chaseTarget() {
        if (this.target == null || !this.target.isAlive() || this.target.level() != this.level()) return;
        Vec3 aim = this.target.getBoundingBox().getCenter().subtract(this.getBoundingBox().getCenter()).normalize();
        Vec3 heading = this.getDeltaMovement().normalize().lerp(aim, 0.25);
        if (heading.lengthSqr() > 1.0E-4) this.setDeltaMovement(heading.normalize().scale(SPEED));
    }

    private void faceVelocity() {
        Vec3 velocity = this.getDeltaMovement();
        if (velocity.lengthSqr() < 1.0E-6) return;
        this.setYRot((float) (Mth.atan2(velocity.z, velocity.x) * Mth.RAD_TO_DEG) - 90.0F);
        this.setXRot((float) (-Mth.atan2(velocity.y, velocity.horizontalDistance()) * Mth.RAD_TO_DEG));
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity == this.target && entity.isAlive();
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        if (!(hit.getEntity() instanceof LivingEntity victim) || !(this.getOwner() instanceof BabyWitherEntity wither) || !wither.canAttack(victim)) return;
        if (GameCompat.hurt(victim, this.damageSources().mobProjectile(this, wither), DAMAGE)) {
            victim.addEffect(new MobEffectInstance(MobEffects.WITHER, WITHER_DURATION, 0), wither);
        }
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        this.pop();
    }

    private void pop() {
        if (this.level() instanceof ServerLevel world) {
            world.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY(0.5), this.getZ(), 6, 0.1, 0.1, 0.1, 0.02);
            world.playSound(null, this.getX(), this.getY(), this.getZ(), GameCompat.BONE_BLOCK_BREAK, SoundSource.NEUTRAL, 0.4F, 1.6F);
        }
        this.discard();
    }

    @Override
    //? if >=1.21.2 {
    /*public boolean hurtServer(ServerLevel world, DamageSource source, float amount) {
    *///?} else {
    public boolean hurt(DamageSource source, float amount) {
    //?}
        return false;
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }
}
