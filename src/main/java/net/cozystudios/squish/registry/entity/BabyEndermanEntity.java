package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class BabyEndermanEntity extends SquishBabyEntity {

    public BabyEndermanEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createBabyEndermanAttributes() {
        return GameCompat.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected Item getCandy() {
        return SquishItems.ENDER_CANDY;
    }

    @Override
    protected void playSitSound() {
        this.playSound(SoundEvents.ENDERMAN_TELEPORT, 0.5f, 1.7f);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide() || this.random.nextFloat() >= 0.05f) return;
        this.level().addParticle(ParticleTypes.PORTAL,
                this.getX() + (this.random.nextDouble() - 0.5) * 0.5,
                this.getY() + this.random.nextDouble(),
                this.getZ() + (this.random.nextDouble() - 0.5) * 0.5,
                (this.random.nextDouble() - 0.5) * 0.5,
                -this.random.nextDouble(),
                (this.random.nextDouble() - 0.5) * 0.5);
    }
}
