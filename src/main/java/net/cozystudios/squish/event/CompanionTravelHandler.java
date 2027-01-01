package net.cozystudios.squish.event;

import net.cozystudios.squish.mixin.accessor.ServerPlayNetworkHandlerAccessor;
import net.cozystudios.squish.util.Companions;
import net.cozystudios.squish.util.SquishBabies;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.List;

public final class CompanionTravelHandler {
    private static final double RANGE = 32.0;

    private CompanionTravelHandler() {}

    public static void gather(ServerPlayerEntity player) {
        if (player.isSpectator() || !player.isAlive() || player.notInAnyWorld) return;

        List<TameableEntity> pets = player.getWorld().getEntitiesByClass(TameableEntity.class,
                player.getBoundingBox().expand(RANGE), pet -> follows(pet, player));
        if (pets.isEmpty()) return;

        NbtList travelers = ((Companions) player).squish$getTravelers().copy();
        for (TameableEntity pet : pets) {
            NbtCompound nbt = new NbtCompound();
            nbt.putString("id", EntityType.getId(pet.getType()).toString());
            pet.writeNbt(nbt);
            travelers.add(nbt);
            pet.discard();
        }
        ((Companions) player).squish$setTravelers(travelers);
    }

    private static boolean follows(TameableEntity pet, ServerPlayerEntity player) {
        return SquishBabies.isBaby(pet) && pet.isAlive() && pet.isTamed() && player.getUuid().equals(pet.getOwnerUuid())
                && !pet.isSitting() && !pet.hasVehicle() && !pet.hasPassengers()
                && (!pet.isLeashed() || pet.getHoldingEntity() == player);
    }

    public static void tick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (!player.notInAnyWorld && player.isAlive() && hasArrived(player) && !((Companions) player).squish$getTravelers().isEmpty()) {
                release(player);
            }
        }
    }

    private static boolean hasArrived(ServerPlayerEntity player) {
        return ((ServerPlayNetworkHandlerAccessor) player.networkHandler).squish$getRequestedTeleportPos() == null;
    }

    private static void release(ServerPlayerEntity player) {
        NbtList travelers = ((Companions) player).squish$getTravelers();
        ((Companions) player).squish$setTravelers(new NbtList());
        for (NbtElement traveler : travelers) {
            EntityType.getEntityFromNbt((NbtCompound) traveler, player.getWorld()).ifPresent(pet -> {
                pet.refreshPositionAndAngles(player.getX(), player.getY(), player.getZ(), player.getYaw(), 0.0F);
                pet.setVelocity(0.0, 0.0, 0.0);
                pet.fallDistance = 0.0F;
                pet.resetPortalCooldown();
                HeadDragonHandler.spawn(player, pet);
            });
        }
    }
}
