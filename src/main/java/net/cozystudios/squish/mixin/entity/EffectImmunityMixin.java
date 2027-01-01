//? if >=26.4 {
/*package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class EffectImmunityMixin {
    @Inject(method = "canBeAffected", at = @At("HEAD"), cancellable = true)
    private void squish$letBabyWithersRegenerate(MobEffectInstance effect, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof BabyWitherEntity && effect.getEffect() == MobEffects.REGENERATION) cir.setReturnValue(true);
    }
}
*///?}
