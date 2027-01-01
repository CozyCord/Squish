package net.cozystudios.squish.registry.entity;

import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;

public class DragonBreathCloudEntity extends AreaEffectCloudEntity {

    private static final int LIFETIME = 60;
    private static final int DAMAGE_INTERVAL = 10;
    private static final float DAMAGE = 2.0F;

    public DragonBreathCloudEntity(EntityType<? extends AreaEffectCloudEntity> type, World world) {
        super(type, world);
        this.setParticleType(ParticleTypes.DRAGON_BREATH);
        this.setRadius(1.3F);
        this.setDuration(LIFETIME);
        this.setWaitTime(0);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getWorld().isClient || this.isRemoved()) return;

        if (!(this.getOwner() instanceof BabyEnderDragonEntity dragon)) {
            this.discard();
            return;
        }
        if (this.age % DAMAGE_INTERVAL != 1) return;

        float radius = this.getRadius();
        for (LivingEntity entity : this.getWorld().getNonSpectatingEntities(LivingEntity.class, this.getBoundingBox().expand(0.0, 0.5, 0.0))) {
            double x = entity.getX() - this.getX();
            double z = entity.getZ() - this.getZ();
            if (x * x + z * z <= radius * radius && dragon.canBurn(entity)) {
                entity.damage(this.getDamageSources().indirectMagic(this, dragon), DAMAGE);
            }
        }
    }
}
