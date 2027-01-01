package net.cozystudios.squish.registry.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BabyWitherSkullEntity extends ProjectileEntity {

    private static final double SPEED = 0.7;
    private static final float DAMAGE = 4.0F;
    private static final int WITHER_DURATION = 60;
    private static final int LIFETIME = 80;
    private static final TrackedData<Boolean> BLUE =
            DataTracker.registerData(BabyWitherSkullEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    @Nullable
    private LivingEntity target;

    public BabyWitherSkullEntity(EntityType<? extends BabyWitherSkullEntity> type, World world) {
        super(type, world);
    }

    public void launch(BabyWitherEntity wither, LivingEntity target, Vec3d pos, Vec3d direction, boolean blue) {
        this.setOwner(wither);
        this.target = target;
        this.dataTracker.set(BLUE, blue);
        this.setPosition(pos.x, pos.y - this.getHeight() / 2.0, pos.z);
        this.setVelocity(direction.multiply(SPEED));
        this.faceVelocity();
        this.prevYaw = this.getYaw();
        this.prevPitch = this.getPitch();
    }

    @Override
    protected void initDataTracker() {
        this.dataTracker.startTracking(BLUE, false);
    }

    public boolean isBlue() {
        return this.dataTracker.get(BLUE);
    }

    @Override
    public void tick() {
        super.tick();
        World world = this.getWorld();

        if (!world.isClient) {
            if (this.target == null || this.age > LIFETIME) {
                this.pop();
                return;
            }
            this.chaseTarget();
            HitResult hit = this.isInsideTarget() ? new EntityHitResult(this.target) : ProjectileUtil.getCollision(this, this::canHit);
            if (hit.getType() != HitResult.Type.MISS) {
                this.onCollision(hit);
                if (this.isRemoved()) return;
            }
        }

        Vec3d velocity = this.getVelocity();
        this.setPosition(this.getPos().add(velocity));
        this.faceVelocity();
        this.checkBlockCollision();
        if (world.isClient) {
            world.addParticle(ParticleTypes.SMOKE, this.getX(), this.getBodyY(0.5), this.getZ(), 0.0, 0.0, 0.0);
        }
    }

    private boolean isInsideTarget() {
        return this.target != null && this.target.getWorld() == this.getWorld() && this.canHit(this.target)
                && this.target.getBoundingBox().expand(0.3).contains(this.getPos());
    }

    private void chaseTarget() {
        if (this.target == null || !this.target.isAlive() || this.target.getWorld() != this.getWorld()) return;
        Vec3d aim = this.target.getBoundingBox().getCenter().subtract(this.getBoundingBox().getCenter()).normalize();
        Vec3d heading = this.getVelocity().normalize().lerp(aim, 0.25);
        if (heading.lengthSquared() > 1.0E-4) this.setVelocity(heading.normalize().multiply(SPEED));
    }

    private void faceVelocity() {
        Vec3d velocity = this.getVelocity();
        if (velocity.lengthSquared() < 1.0E-6) return;
        this.setYaw((float) (MathHelper.atan2(velocity.z, velocity.x) * MathHelper.DEGREES_PER_RADIAN) - 90.0F);
        this.setPitch((float) (-MathHelper.atan2(velocity.y, velocity.horizontalLength()) * MathHelper.DEGREES_PER_RADIAN));
    }

    @Override
    protected boolean canHit(Entity entity) {
        return entity == this.target && entity.isAlive();
    }

    @Override
    protected void onEntityHit(EntityHitResult hit) {
        if (!(hit.getEntity() instanceof LivingEntity victim) || !(this.getOwner() instanceof BabyWitherEntity wither) || !wither.canTarget(victim)) return;
        if (victim.damage(this.getDamageSources().mobProjectile(this, wither), DAMAGE)) {
            victim.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, WITHER_DURATION, 0), wither);
        }
    }

    @Override
    protected void onCollision(HitResult hit) {
        super.onCollision(hit);
        this.pop();
    }

    private void pop() {
        if (this.getWorld() instanceof ServerWorld world) {
            world.spawnParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getBodyY(0.5), this.getZ(), 6, 0.1, 0.1, 0.1, 0.02);
            world.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.BLOCK_BONE_BLOCK_BREAK, SoundCategory.NEUTRAL, 0.4F, 1.6F);
        }
        this.discard();
    }

    @Override
    public boolean damage(DamageSource source, float amount) {
        return false;
    }

    @Override
    public boolean shouldSave() {
        return false;
    }
}
