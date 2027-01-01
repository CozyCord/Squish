package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.Squishable;
import net.minecraft.world.entity.animal.Turtle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Turtle.class)
public abstract class TurtleEntitySquishMixin {
    @Inject(method = "ageBoundaryReached", cancellable = true, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/animal/Turtle;isBaby()Z"))
    private void squish$keepScuteOnUnsquish(CallbackInfo ci) {
        if (((Squishable) this).squish$isUnsquishing()) ci.cancel();
    }
}
