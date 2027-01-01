package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.registry.entity.CandyEssence;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.level.Level;

public class CandyEssenceItem extends EssenceItem {

    private final CandyEssence essence;

    public CandyEssenceItem(CandyEssence essence, Properties settings) {
        super(essence.getThrowSound(), settings);
        this.essence = essence;
    }

    @Override
    protected ThrowableItemProjectile createProjectile(Level world) {
        return this.essence.createProjectile(world);
    }
}
