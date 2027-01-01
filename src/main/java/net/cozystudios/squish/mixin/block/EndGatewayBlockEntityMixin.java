package net.cozystudios.squish.mixin.block;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.cozystudios.squish.event.CompanionTravelHandler;
import net.minecraft.block.entity.EndGatewayBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EndGatewayBlockEntity.class)
public abstract class EndGatewayBlockEntityMixin {

    @WrapOperation(method = "tryTeleportingEntity",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;teleport(DDD)V"))
    private static void squish$bringCompanions(Entity entity, double x, double y, double z, Operation<Void> original) {
        entity.streamSelfAndPassengers().toList().forEach(traveler -> {
            if (traveler instanceof ServerPlayerEntity player) CompanionTravelHandler.gather(player);
        });
        original.call(entity, x, y, z);
    }
}
