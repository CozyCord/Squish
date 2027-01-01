package net.cozystudios.squish.event;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.cozystudios.squish.util.Companions;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;

public final class HeadDragonHandler {
    private HeadDragonHandler() {}

    public static boolean canPerch(ServerPlayerEntity player) {
        return player.isAlive() && !player.isSpectator() && !player.isSleeping() && player.isOnGround()
                && !player.getAbilities().flying && !player.isFallFlying() && !player.isTouchingWater() && !player.inPowderSnow
                && !player.hasVehicle() && !hasDragon(player);
    }

    public static boolean hasDragon(ServerPlayerEntity player) {
        return !((Companions) player).squish$getHeadDragon().isEmpty();
    }

    public static void perch(ServerPlayerEntity player, BabyEnderDragonEntity dragon) {
        if (!canPerch(player) || dragon.isRemoved() || !dragon.isAlive()) return;

        NbtCompound nbt = new NbtCompound();
        nbt.putString("id", EntityType.getId(dragon.getType()).toString());
        dragon.writeNbt(nbt);
        ((Companions) player).squish$setHeadDragon(nbt);
        dragon.discard();
        player.getWorld().playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                SoundEvents.ENTITY_ENDER_DRAGON_AMBIENT, SoundCategory.NEUTRAL, 0.2F, 2.0F);
        sync(player);
    }

    public static void hopOff(ServerPlayerEntity player) {
        if (!hasDragon(player)) return;
        NbtCompound nbt = ((Companions) player).squish$getHeadDragon();
        ((Companions) player).squish$setHeadDragon(new NbtCompound());
        sync(player);

        EntityType.getEntityFromNbt(nbt, player.getWorld()).ifPresent(entity -> {
            entity.refreshPositionAndAngles(player.getX(), player.getY() + player.getHeight(), player.getZ(), player.getYaw(), 0.0F);
            if (!player.getWorld().isSpaceEmpty(entity)) {
                entity.refreshPositionAndAngles(player.getX(), player.getY() + 0.7, player.getZ(), player.getYaw(), 0.0F);
            }
            if (entity instanceof BabyEnderDragonEntity dragon) {
                dragon.setOwnerUuid(player.getUuid());
                dragon.requestFlight();
            }
            entity.setVelocity(player.getVelocity().x, 0.2, player.getVelocity().z);
            spawn(player, entity);
        });
    }

    static void spawn(ServerPlayerEntity player, Entity entity) {
        if (!player.getServerWorld().tryLoadEntity(entity)) {
            entity.setUuid(MathHelper.randomUuid(player.getRandom()));
            player.getServerWorld().tryLoadEntity(entity);
        }
    }

    private static void sync(ServerPlayerEntity player) {
        for (ServerPlayerEntity viewer : player.getServerWorld().getPlayers()) {
            send(viewer, player);
        }
    }

    public static void send(ServerPlayerEntity viewer, ServerPlayerEntity player) {
        if (viewer.networkHandler != null) Platform.send(viewer, new HeadDragonPacket(player.getUuid(), hasDragon(player)));
    }
}
