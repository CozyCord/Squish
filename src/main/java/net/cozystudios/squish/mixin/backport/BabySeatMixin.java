package net.cozystudios.squish.mixin.backport;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.cozystudios.squish.util.backport.BabySizes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class BabySeatMixin {
    @ModifyExpressionValue(method = "updatePassengerPosition(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/Entity$PositionUpdater;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getMountedHeightOffset()D"))
    private double squish$fitBabySeat(double original) {
        return (Object) this instanceof LivingEntity entity ? BabySizes.getSeat(entity, original) : original;
    }
}
