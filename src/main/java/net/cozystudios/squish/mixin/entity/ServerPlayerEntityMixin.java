package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.CompanionTravelHandler;
import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.util.Companions;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerEntityMixin {
    @Inject(method = "showEndCredits", at = @At("HEAD"))
    private void squish$bringCompanionsHome(CallbackInfo ci) {
        CompanionTravelHandler.gather((ServerPlayer) (Object) this);
    }

    @Inject(method = "restoreFrom", at = @At("TAIL"))
    private void squish$copyCompanions(ServerPlayer oldPlayer, boolean alive, CallbackInfo ci) {
        Companions old = (Companions) oldPlayer;
        ((Companions) this).squish$setHeadDragon(old.squish$getHeadDragon());
        ((Companions) this).squish$setTravelers(old.squish$getTravelers());
    }

    //? if >=1.21.9 {
    /*@Inject(method = "removeEntitiesOnShoulder", at = @At("HEAD"))
    private void squish$dropHeadDragon(CallbackInfo ci) {
        HeadDragonHandler.hopOff((ServerPlayer) (Object) this);
    }
    *///?}
}
