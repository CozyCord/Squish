package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;


import net.cozystudios.squish.registry.block.BabyWitherSkullBlock;
import net.cozystudios.squish.util.CandyInfusion;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.sound.SoundEvents;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class SquishEssenceEntity extends ThrownItemEntity {

    public SquishEssenceEntity(EntityType<? extends SquishEssenceEntity> type, World world) {
        super(type, world);
    }

    public SquishEssenceEntity(World world, LivingEntity owner) {
        super(SquishEntities.SQUISH_ESSENCE, owner, world);
    }

    public SquishEssenceEntity(World world, double x, double y, double z) {
        super(SquishEntities.SQUISH_ESSENCE, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return SquishItems.SQUISH_ESSENCE;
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
                SoundEvents.ENTITY_SPLASH_POTION_BREAK, SoundCategory.NEUTRAL,
                0.8F, 1.2F);

        if (world instanceof ServerWorld serverWorld) {
            DustParticleEffect magentaDust = new DustParticleEffect(new Vec3d(1.0, 0.0, 1.0).toVector3f(), 1.0F);
            serverWorld.spawnParticles(magentaDust,
                    pos.x, pos.y, pos.z,
                    40,
                    0.4, 0.4, 0.4, 0.05);
        }

        Box box = new Box(pos.add(-1.5, -1.5, -1.5), pos.add(1.5, 1.5, 1.5));
        List<ItemEntity> items = world.getEntitiesByClass(ItemEntity.class, box, e -> {
            ItemStack st = e.getStack();
            return st.isOf(SquishItems.LOLLIPOP) || st.isOf(SquishItems.SQUISH_CANDY);
        });

        for (ItemEntity it : items) {
            ItemStack s = it.getStack();
            int count = s.getCount();

            if (s.isOf(SquishItems.LOLLIPOP)) {
                ItemStack converted = new ItemStack(SquishItems.SQUISH_CANDY, count);
                CandyInfusion.setLevel(converted, 1);
                it.setStack(converted);
            } else {
                CandyInfusion.increment(s);
                it.setStack(s);
            }
        }

        this.reviveWarden(world, box);
        this.hatchDragon(world, box);
        this.awakenWither(world, box);

        this.discard();
    }

    private void reviveWarden(World world, Box box) {
        List<ItemEntity> hearts = world.getEntitiesByClass(ItemEntity.class, box, e -> WardenHeart.isHeart(e.getStack()));

        for (ItemEntity heart : hearts) {
            BabyWardenEntity baby = SquishEntities.BABY_WARDEN.create(world);
            if (baby == null) return;

            if (!this.placeBaby(world, baby, heart.getPos())) continue;
            takeOne(heart);

            world.spawnEntity(baby);
            baby.startEmerging();
            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.SCULK_SOUL,
                        baby.getX(), baby.getY() + 0.3, baby.getZ(),
                        10, 0.3, 0.2, 0.3, 0.03);
            }
            return;
        }
    }

    private void hatchDragon(World world, Box box) {
        BabyEnderDragonEntity baby = SquishEntities.BABY_ENDER_DRAGON.create(world);
        if (baby == null) return;

        for (ItemEntity egg : world.getEntitiesByClass(ItemEntity.class, box, e -> e.getStack().isOf(SquishBlocks.BABY_DRAGON_EGG.asItem()))) {
            if (!this.placeBaby(world, baby, egg.getPos())) continue;
            takeOne(egg);
            world.spawnEntity(baby);
            baby.startHatching();
            return;
        }

        for (BlockPos pos : BlockPos.stream(box).map(BlockPos::toImmutable).toList()) {
            BlockState state = world.getBlockState(pos);
            if (!state.isOf(SquishBlocks.BABY_DRAGON_EGG)) continue;

            world.setBlockState(pos, Blocks.AIR.getDefaultState());
            if (!this.placeBaby(world, baby, Vec3d.ofBottomCenter(pos))) {
                world.setBlockState(pos, state);
                continue;
            }
            world.spawnEntity(baby);
            baby.startHatching();
            return;
        }
    }

    private void awakenWither(World world, Box box) {
        boolean misplaced = !world.getEntitiesByClass(ItemEntity.class, box, e -> e.getStack().isOf(SquishBlocks.BABY_WITHER_SKULL.asItem())).isEmpty();

        for (BlockPos pos : BlockPos.stream(box).map(BlockPos::toImmutable).toList()) {
            BlockState state = world.getBlockState(pos);
            if (!state.isOf(SquishBlocks.BABY_WITHER_SKULL)) continue;
            if (!BabyWitherSkullBlock.canAwaken(world, pos)) {
                misplaced = true;
                continue;
            }

            BabyWitherEntity baby = SquishEntities.BABY_WITHER.create(world);
            if (baby == null) return;
            world.setBlockState(pos, Blocks.AIR.getDefaultState());
            if (!placeBaby(world, baby, Vec3d.ofBottomCenter(pos), state.get(BabyWitherSkullBlock.FACING).asRotation())) {
                world.setBlockState(pos, state);
                continue;
            }
            world.spawnEntity(baby);
            baby.startHatching();
            return;
        }

        if (misplaced && this.getOwner() instanceof PlayerEntity player) {
            player.sendMessage(Text.translatable("message.squish.wither_skull_needs_soul_sand"), true);
        }
    }

    private boolean placeBaby(World world, MobEntity baby, Vec3d pos) {
        return placeBaby(world, baby, pos, this.getOwner() == null ? this.random.nextFloat() * 360.0F : this.getOwner().getYaw() + 180.0F);
    }

    private static boolean placeBaby(World world, MobEntity baby, Vec3d pos, float yaw) {
        baby.refreshPositionAndAngles(pos.x, pos.y, pos.z, yaw, 0.0F);
        if (!world.isSpaceEmpty(baby)) {
            BlockPos block = BlockPos.ofFloored(pos);
            baby.refreshPositionAndAngles(block.getX() + 0.5, pos.y, block.getZ() + 0.5, yaw, 0.0F);
            if (!world.isSpaceEmpty(baby)) return false;
        }
        baby.setBodyYaw(yaw);
        baby.setHeadYaw(yaw);
        return true;
    }

    private static void takeOne(ItemEntity item) {
        ItemStack remaining = item.getStack().copy();
        remaining.decrement(1);
        if (remaining.isEmpty()) {
            item.discard();
        } else {
            item.setStack(remaining);
        }
    }
}
