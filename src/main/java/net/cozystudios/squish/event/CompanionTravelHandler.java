package net.cozystudios.squish.event;

import net.cozystudios.squish.mixin.accessor.ServerGamePacketListenerImplAccessor;
import net.cozystudios.squish.util.Companions;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SquishBabies;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.TamableAnimal;

import java.util.ArrayList;
import java.util.List;

public final class CompanionTravelHandler {
    private static final double RANGE = 32.0;

    private CompanionTravelHandler() {}

    public static void gather(ServerPlayer player) {
        if (player.isSpectator() || !player.isAlive() || player.wonGame) return;

        List<TamableAnimal> pets = player.level().getEntitiesOfClass(TamableAnimal.class,
                player.getBoundingBox().inflate(RANGE), pet -> follows(pet, player));
        if (pets.isEmpty()) return;

        List<CompoundTag> travelers = new ArrayList<>(((Companions) player).squish$getTravelers());
        for (TamableAnimal pet : pets) {
            travelers.add(GameCompat.save(pet));
            pet.discard();
        }
        ((Companions) player).squish$setTravelers(travelers);
    }

    private static boolean follows(TamableAnimal pet, ServerPlayer player) {
        return SquishBabies.isBaby(pet) && pet.isAlive() && pet.isTame() && player.getUUID().equals(GameCompat.getOwnerId(pet))
                && !pet.isOrderedToSit() && !pet.isPassenger() && !pet.isVehicle()
                && (!pet.isLeashed() || pet.getLeashHolder() == player);
    }

    public static void tick(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (!player.wonGame && player.isAlive() && hasArrived(player) && !((Companions) player).squish$getTravelers().isEmpty()) {
                release(player);
            }
        }
    }

    private static boolean hasArrived(ServerPlayer player) {
        return ((ServerGamePacketListenerImplAccessor) player.connection).squish$getAwaitingPosition() == null;
    }

    private static void release(ServerPlayer player) {
        List<CompoundTag> travelers = ((Companions) player).squish$getTravelers();
        ((Companions) player).squish$setTravelers(new ArrayList<>());
        for (CompoundTag traveler : travelers) {
            GameCompat.load(traveler, GameCompat.getWorld(player)).ifPresent(pet -> {
                GameCompat.place(pet, player.getX(), player.getY(), player.getZ(), player.getYRot(), 0.0F);
                pet.setDeltaMovement(0.0, 0.0, 0.0);
                pet.resetFallDistance();
                pet.setPortalCooldown();
                HeadDragonHandler.spawn(player, pet);
            });
        }
    }
}
