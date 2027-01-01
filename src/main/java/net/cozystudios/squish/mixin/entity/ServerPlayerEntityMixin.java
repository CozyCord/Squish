package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.CompanionTravelHandler;
import net.cozystudios.squish.util.Companions;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
//? if forge {
/*import net.minecraftforge.common.util.ITeleporter;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin {

    //? if fabric {
    @Inject(method = "moveToWorld", at = @At("HEAD"))
    private void squish$bringCompanions(ServerWorld destination, CallbackInfoReturnable<Entity> cir) {
    //?} else {
    /*@Inject(method = "changeDimension", at = @At("HEAD"), remap = false)
    private void squish$bringCompanions(ServerWorld destination, ITeleporter teleporter, CallbackInfoReturnable<Entity> cir) {
    *///?}
        CompanionTravelHandler.gather((ServerPlayerEntity) (Object) this);
    }

    @Inject(method = "copyFrom", at = @At("TAIL"))
    private void squish$copyCompanions(ServerPlayerEntity oldPlayer, boolean alive, CallbackInfo ci) {
        Companions old = (Companions) oldPlayer;
        ((Companions) this).squish$setHeadDragon(old.squish$getHeadDragon());
        ((Companions) this).squish$setTravelers(old.squish$getTravelers());
    }
}
