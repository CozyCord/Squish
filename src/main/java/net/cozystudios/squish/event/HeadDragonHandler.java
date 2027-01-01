package net.cozystudios.squish.event;

import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.util.Companions;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public final class HeadDragonHandler {

    private HeadDragonHandler() {}

    public static boolean canPerch(ServerPlayer player) {
        return player.isAlive() && !player.isSpectator() && !player.isSleeping() && player.onGround()
                && !player.getAbilities().flying && !player.isFallFlying() && !player.isInWater() && !player.isInPowderSnow
                && !player.isPassenger() && !hasDragon(player);
    }

    public static boolean hasDragon(ServerPlayer player) {
        return !((Companions) player).squish$getHeadDragon().isEmpty();
    }

    public static void perch(ServerPlayer player, BabyEnderDragonEntity dragon) {
        if (!canPerch(player) || dragon.isRemoved() || !dragon.isAlive()) return;

        ((Companions) player).squish$setHeadDragon(GameCompat.save(dragon));
        dragon.discard();
        player.level().playSound(null, player.getX(), player.getEyeY(), player.getZ(),
                SoundEvents.ENDER_DRAGON_AMBIENT, SoundSource.NEUTRAL, 0.2F, 2.0F);
        sync(player);
    }

    public static void hopOff(ServerPlayer player) {
        if (!hasDragon(player)) return;
        CompoundTag nbt = ((Companions) player).squish$getHeadDragon();
        ((Companions) player).squish$setHeadDragon(new CompoundTag());
        sync(player);

        GameCompat.load(nbt, GameCompat.getWorld(player)).ifPresent(entity -> {
            GameCompat.place(entity, player.getX(), player.getY() + player.getBbHeight(), player.getZ(), player.getYRot(), 0.0F);
            if (!player.level().noCollision(entity)) {
                GameCompat.place(entity, player.getX(), player.getY() + 0.7, player.getZ(), player.getYRot(), 0.0F);
            }
            if (entity instanceof BabyEnderDragonEntity dragon) {
                GameCompat.setOwner(dragon, player);
                dragon.requestFlight();
            }
            entity.setDeltaMovement(player.getDeltaMovement().x, 0.2, player.getDeltaMovement().z);
            spawn(player, entity);
        });
    }

    static void spawn(ServerPlayer player, Entity entity) {
        if (!GameCompat.getWorld(player).addWithUUID(entity)) {
            entity.setUUID(Mth.createInsecureUUID(player.getRandom()));
            GameCompat.getWorld(player).addWithUUID(entity);
        }
    }

    private static void sync(ServerPlayer player) {
        for (ServerPlayer viewer : GameCompat.getWorld(player).players()) send(viewer, player);
    }

    public static void send(ServerPlayer viewer, ServerPlayer player) {
        if (viewer.connection != null) Platform.send(viewer, new HeadDragonPayload(player.getUUID(), hasDragon(player)));
    }
}
