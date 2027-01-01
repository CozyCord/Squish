package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.block.BabyWitherSkullBlock;
import net.cozystudios.squish.util.CandyInfusion;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class SquishEssenceEntity extends ThrowableItemProjectile {

    public SquishEssenceEntity(EntityType<? extends SquishEssenceEntity> type, Level world) {
        super(type, world);
    }

    @Override
    protected Item getDefaultItem() {
        return SquishItems.SQUISH_ESSENCE;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.05;
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (this.level().isClientSide()) return;

        Level world = this.level();
        Vec3 pos = this.position();

        world.playSound(null, getX(), getY(), getZ(),
                SoundEvents.SPLASH_POTION_BREAK, SoundSource.NEUTRAL,
                0.8F, 1.2F);

        if (world instanceof ServerLevel serverWorld) {
            serverWorld.sendParticles(GameCompat.dust(0xFF00FF),
                    pos.x, pos.y, pos.z,
                    40,
                    0.4, 0.4, 0.4, 0.05);
        }

        AABB box = new AABB(pos.add(-1.5, -1.5, -1.5), pos.add(1.5, 1.5, 1.5));
        List<ItemEntity> items = world.getEntitiesOfClass(ItemEntity.class, box, e -> {
            ItemStack st = e.getItem();
            return st.is(SquishItems.LOLLIPOP) || st.is(SquishItems.SQUISH_CANDY);
        });

        for (ItemEntity it : items) {
            ItemStack s = it.getItem();
            int count = s.getCount();

            if (s.is(SquishItems.LOLLIPOP)) {
                ItemStack converted = new ItemStack(SquishItems.SQUISH_CANDY, count);
                CandyInfusion.setLevel(converted, 1);
                it.setItem(converted);
            } else {
                CandyInfusion.increment(s);
                it.setItem(s);
            }
        }

        this.reviveWarden(world, box);
        this.hatchDragon(world, box);
        this.awakenWither(world, box);

        this.discard();
    }

    private void reviveWarden(Level world, AABB box) {
        List<ItemEntity> hearts = world.getEntitiesOfClass(ItemEntity.class, box, e -> WardenHeart.isHeart(e.getItem()));

        for (ItemEntity heart : hearts) {
            BabyWardenEntity baby = GameCompat.create(SquishEntities.BABY_WARDEN, world);
            if (baby == null) return;

            if (!this.placeBaby(world, baby, heart.position())) continue;
            takeOne(heart);

            world.addFreshEntity(baby);
            baby.startEmerging();
            if (world instanceof ServerLevel serverWorld) {
                serverWorld.sendParticles(ParticleTypes.SCULK_SOUL,
                        baby.getX(), baby.getY() + 0.3, baby.getZ(),
                        10, 0.3, 0.2, 0.3, 0.03);
            }
            return;
        }
    }

    private void hatchDragon(Level world, AABB box) {
        BabyEnderDragonEntity baby = GameCompat.create(SquishEntities.BABY_ENDER_DRAGON, world);
        if (baby == null) return;

        for (ItemEntity egg : world.getEntitiesOfClass(ItemEntity.class, box, e -> e.getItem().is(SquishBlocks.BABY_DRAGON_EGG.asItem()))) {
            if (!this.placeBaby(world, baby, egg.position())) continue;
            takeOne(egg);
            world.addFreshEntity(baby);
            baby.startHatching();
            return;
        }

        for (BlockPos pos : BlockPos.betweenClosedStream(box).map(BlockPos::immutable).toList()) {
            BlockState state = world.getBlockState(pos);
            if (!state.is(SquishBlocks.BABY_DRAGON_EGG)) continue;

            world.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            if (!this.placeBaby(world, baby, Vec3.atBottomCenterOf(pos))) {
                world.setBlockAndUpdate(pos, state);
                continue;
            }
            world.addFreshEntity(baby);
            baby.startHatching();
            return;
        }
    }

    private void awakenWither(Level world, AABB box) {
        boolean misplaced = !world.getEntitiesOfClass(ItemEntity.class, box, e -> e.getItem().is(SquishBlocks.BABY_WITHER_SKULL.asItem())).isEmpty();

        for (BlockPos pos : BlockPos.betweenClosedStream(box).map(BlockPos::immutable).toList()) {
            BlockState state = world.getBlockState(pos);
            if (!state.is(SquishBlocks.BABY_WITHER_SKULL)) continue;
            if (!BabyWitherSkullBlock.canAwaken(world, pos)) {
                misplaced = true;
                continue;
            }

            BabyWitherEntity baby = GameCompat.create(SquishEntities.BABY_WITHER, world);
            if (baby == null) return;
            world.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            if (!placeBaby(world, baby, Vec3.atBottomCenterOf(pos), state.getValue(BabyWitherSkullBlock.FACING).toYRot())) {
                world.setBlockAndUpdate(pos, state);
                continue;
            }
            world.addFreshEntity(baby);
            baby.startHatching();
            return;
        }

        if (misplaced && this.getOwner() instanceof Player player) {
            GameCompat.showMessage(player, Component.translatable("message.squish.wither_skull_needs_soul_sand"));
        }
    }

    private boolean placeBaby(Level world, Mob baby, Vec3 pos) {
        return placeBaby(world, baby, pos, this.getOwner() == null ? this.random.nextFloat() * 360.0F : this.getOwner().getYRot() + 180.0F);
    }

    private static boolean placeBaby(Level world, Mob baby, Vec3 pos, float yaw) {
        GameCompat.place(baby, pos.x, pos.y, pos.z, yaw, 0.0F);
        if (!world.noCollision(baby)) {
            BlockPos block = BlockPos.containing(pos);
            GameCompat.place(baby, block.getX() + 0.5, pos.y, block.getZ() + 0.5, yaw, 0.0F);
            if (!world.noCollision(baby)) return false;
        }
        baby.setYBodyRot(yaw);
        baby.setYHeadRot(yaw);
        return true;
    }

    private static void takeOne(ItemEntity item) {
        ItemStack remaining = item.getItem().copy();
        remaining.shrink(1);
        if (remaining.isEmpty()) {
            item.discard();
        } else {
            item.setItem(remaining);
        }
    }
}
