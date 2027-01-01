package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.util.GameCompat;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class DragonBreathCloudEntity extends AreaEffectCloud {

    private static final int LIFETIME = 60;
    private static final int DAMAGE_INTERVAL = 10;
    private static final float DAMAGE = 2.0F;

    public DragonBreathCloudEntity(EntityType<? extends AreaEffectCloud> type, Level world) {
        super(type, world);
        GameCompat.setParticle(this, GameCompat.DRAGON_BREATH);
        this.setRadius(1.3F);
        this.setDuration(LIFETIME);
        this.setWaitTime(0);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide() || this.isRemoved()) return;

        if (!(this.getOwner() instanceof BabyEnderDragonEntity dragon)) {
            this.discard();
            return;
        }
        if (this.tickCount % DAMAGE_INTERVAL != 1) return;

        float radius = this.getRadius();
        for (LivingEntity entity : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(0.0, 0.5, 0.0))) {
            double x = entity.getX() - this.getX();
            double z = entity.getZ() - this.getZ();
            if (x * x + z * z <= radius * radius && dragon.canBurn(entity)) {
                GameCompat.hurt(entity, this.damageSources().indirectMagic(dragon, dragon), DAMAGE);
            }
        }
    }
}
