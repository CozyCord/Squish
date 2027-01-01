package net.cozystudios.squish.mixin.backport;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.cozystudios.squish.util.backport.BabySizes;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class BabyEyesMixin {
    @ModifyReturnValue(method = "getEyeHeight(Lnet/minecraft/entity/EntityPose;Lnet/minecraft/entity/EntityDimensions;)F", at = @At("RETURN"))
    private float squish$fitBabyEyes(float original, EntityPose pose, EntityDimensions dimensions) {
        return BabySizes.getEyeHeight((LivingEntity) (Object) this, pose, dimensions, original);
    }
}
