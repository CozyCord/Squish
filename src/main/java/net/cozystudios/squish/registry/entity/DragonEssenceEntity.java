package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;


import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Vector3f;

import java.util.List;

public class DragonEssenceEntity extends ThrownItemEntity {

    public DragonEssenceEntity(EntityType<? extends DragonEssenceEntity> type, World world) {
        super(type, world);
    }

    public DragonEssenceEntity(World world, LivingEntity owner) {
        super(SquishEntities.DRAGON_ESSENCE, owner, world);
    }

    public DragonEssenceEntity(World world, double x, double y, double z) {
        super(SquishEntities.DRAGON_ESSENCE, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return SquishItems.DRAGON_ESSENCE;
    }

    //? if <=1.20.4 {
    @Override
    protected float getGravity() {
        return 0.05F;
    }
    //?}

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (this.getWorld().isClient) return;

        World world = this.getWorld();
        Vec3d pos = this.getPos();

        world.playSound(null, getX(), getY(), getZ(),
                SoundEvents.ENTITY_ENDER_DRAGON_FLAP, SoundCategory.NEUTRAL,
                0.5F, 1.8F);

        if (world instanceof ServerWorld serverWorld) {
            DustParticleEffect dragonDust = new DustParticleEffect(new Vector3f(0.8f, 0.0f, 0.98f), 1.0F);
            serverWorld.spawnParticles(dragonDust,
                    pos.x, pos.y, pos.z,
                    40,
                    0.4, 0.4, 0.4, 0.05);

            serverWorld.spawnParticles(ParticleTypes.DRAGON_BREATH,
                    pos.x, pos.y, pos.z,
                    8,
                    0.3, 0.3, 0.3, 0.03);
        }

        Box box = new Box(pos.add(-1.5, -1.5, -1.5), pos.add(1.5, 1.5, 1.5));
        List<ItemEntity> items = world.getEntitiesByClass(ItemEntity.class, box, e -> {
            ItemStack st = e.getStack();
            return st.isOf(SquishItems.LOLLIPOP);
        });

        for (ItemEntity it : items) {
            ItemStack s = it.getStack();
            int count = s.getCount();
            ItemStack converted = new ItemStack(SquishItems.DRAGON_CANDY, count);
            it.setStack(converted);
        }

        this.discard();
    }
}
