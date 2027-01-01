package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.warden.Warden;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Warden.class)
public abstract class WardenEntityMixin {

    @Inject(method = "canTargetEntity", at = @At("HEAD"), cancellable = true)
    private void squish$ignoreBabyWarden(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof BabyWardenEntity) {
            cir.setReturnValue(false);
        }
    }
}
