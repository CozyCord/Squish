//? if >=1.21.2 {
/*package net.cozystudios.squish.mixin.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.cozystudios.squish.util.Squishable;
import net.minecraft.world.entity.animal.Dolphin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Dolphin.class)
public abstract class DolphinFishMixin {
    //? if >=26.1 {
    /^@ModifyExpressionValue(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Dolphin;canAgeUp()Z"))
    ^///?} else {
    @ModifyExpressionValue(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Dolphin;isBaby()Z"))
    //?}
    private boolean squish$takeFishWhileSquished(boolean growing) {
        return growing && !((Squishable) this).squish$isSquished();
    }
}
*///?}
