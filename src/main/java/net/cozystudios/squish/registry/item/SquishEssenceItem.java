package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.entity.SquishEssenceEntity;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.level.Level;

public class SquishEssenceItem extends EssenceItem {

    public SquishEssenceItem(Properties settings) {
        super(SoundEvents.SPLASH_POTION_THROW, settings);
    }

    @Override
    protected ThrowableItemProjectile createProjectile(Level world) {
        return new SquishEssenceEntity(SquishEntities.SQUISH_ESSENCE, world);
    }
}
