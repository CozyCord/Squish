package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class BabyCreeperEntity extends SquishBabyEntity {

    public BabyCreeperEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createBabyCreeperAttributes() {
        return GameCompat.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.30)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected Item getCandy() {
        return SquishItems.EXPLOSIVE_CANDY;
    }

    @Override
    protected void playSitSound() {
        this.playSound(SoundEvents.SLIME_SQUISH, 0.7f, 1.7f);
    }
}
