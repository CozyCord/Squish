package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.registry.effect.SquishEffects;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if <1.21.2 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.cozystudios.squish.util.Squishable;
//?}

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "jumpFromGround", at = @At("TAIL"))
    private void squish$boostJump(CallbackInfo ci) {
        LivingEntity entity = (LivingEntity) (Object) this;
        MobEffectInstance rush = entity.getEffect(SquishEffects.SUGAR_RUSH);
        if (rush != null) entity.push(0.0, 0.055 + 0.068 * rush.getAmplifier(), 0.0);
    }

    //? if <1.21.2 {
    @Inject(method = "onSyncedDataUpdated(Lnet/minecraft/network/syncher/EntityDataAccessor;)V", at = @At("TAIL"))
    private void squish$resizeOnSquish(EntityDataAccessor<?> data, CallbackInfo ci) {
        if (this instanceof Squishable squishable && squishable.squish$isSquishData(data)) {
            ((LivingEntity) (Object) this).refreshDimensions();
        }
    }

    @ModifyReturnValue(method = "isBaby", at = @At("RETURN"))
    private boolean squish$shrinkSquished(boolean original) {
        return original || this instanceof Squishable squishable && !((Object) this instanceof AgeableMob) && squishable.squish$isSquished();
    }
    //?}
}
