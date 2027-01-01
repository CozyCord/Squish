package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.CompanionTravelHandler;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    //? if >=26.3 {
    /*@Inject(method = "teleportToPortalDestination", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;teleport(Lnet/minecraft/world/level/portal/TeleportTransition;)Lnet/minecraft/world/entity/Entity;"))
    *///?} elif >=1.21.2 {
    /*@Inject(method = "handlePortal", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;teleport(Lnet/minecraft/world/level/portal/TeleportTransition;)Lnet/minecraft/world/entity/Entity;"))
    *///?} else {
    @Inject(method = "handlePortal", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;changeDimension(Lnet/minecraft/world/level/portal/DimensionTransition;)Lnet/minecraft/world/entity/Entity;"))
    //?}
    private void squish$bringCompanions(CallbackInfo ci) {
        ((Entity) (Object) this).getSelfAndPassengers().toList().forEach(traveler -> {
            if (traveler instanceof ServerPlayer player) CompanionTravelHandler.gather(player);
        });
    }
}
