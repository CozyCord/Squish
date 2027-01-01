package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class CandyEssenceEntity extends ThrowableItemProjectile {

    private final CandyEssence essence;

    public CandyEssenceEntity(CandyEssence essence, EntityType<? extends CandyEssenceEntity> type, Level world) {
        super(type, world);
        this.essence = essence;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.05;
    }

    @Override
    protected Item getDefaultItem() {
        return this.essence == null ? SquishItems.SQUISH_ESSENCE : this.essence.getItem();
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!(this.level() instanceof ServerLevel world)) return;

        Vec3 pos = this.position();
        world.playSound(null, pos.x, pos.y, pos.z, this.essence.getSound(), SoundSource.NEUTRAL, this.essence.getVolume(), this.essence.getPitch());
        world.sendParticles(GameCompat.dust(this.essence.getColor()), pos.x, pos.y, pos.z, 40, 0.4, 0.4, 0.4, 0.05);
        CandyEssence.Burst burst = this.essence.getBurst();
        if (burst != null) world.sendParticles(burst.particle(), pos.x, pos.y, pos.z, burst.count(), 0.3, 0.3, 0.3, burst.speed());

        for (ItemEntity item : world.getEntitiesOfClass(ItemEntity.class, new AABB(pos, pos).inflate(1.5), e -> e.getItem().is(SquishItems.LOLLIPOP))) {
            item.setItem(new ItemStack(this.essence.getCandy(), item.getItem().getCount()));
        }
        this.discard();
    }
}
