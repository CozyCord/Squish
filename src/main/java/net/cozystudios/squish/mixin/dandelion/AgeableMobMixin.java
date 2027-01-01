//? if >=26.1 {
/*package net.cozystudios.squish.mixin.dandelion;

import net.minecraft.world.entity.AgeableMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AgeableMob.class)
public abstract class AgeableMobMixin {
    @Inject(method = "canUseGoldenDandelion", at = @At("HEAD"), cancellable = true)
    private static void squish$keepGrowing(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}
*///?}
