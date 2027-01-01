package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.registry.effect.SquishEffects;
import net.cozystudios.squish.util.Squishable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.entity.passive.GlowSquidEntity;
import net.minecraft.entity.passive.SquidEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "jump", at = @At("TAIL"))
    private void squish$boostJump(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity.hasStatusEffect(SquishEffects.SUGAR_RUSH)) {
            int amplifier = entity.getStatusEffect(SquishEffects.SUGAR_RUSH).getAmplifier();
            double boost = 0.28D + (0.1D * amplifier);
            entity.addVelocity(0, boost, 0);
        }
    }

    @Inject(method = "onTrackedDataSet", at = @At("TAIL"))
    private void squish$resizeOnSquish(TrackedData<?> data, CallbackInfo ci) {
        if (this instanceof Squishable squishable && squishable.squish$isSquishData(data)) {
            ((LivingEntity) (Object) this).calculateDimensions();
        }
    }

    @Inject(method = "isBaby", at = @At("RETURN"), cancellable = true)
    private void squish$modifyIsBabyForWaterCreatures(CallbackInfoReturnable<Boolean> cir) {
        LivingEntity entity = (LivingEntity) (Object) this;
        if (entity instanceof DolphinEntity || entity instanceof SquidEntity || entity instanceof GlowSquidEntity) {
            if (entity instanceof Squishable squishable && squishable.squish$isSquished()) {
                cir.setReturnValue(true);
            }
        }
    }
}
