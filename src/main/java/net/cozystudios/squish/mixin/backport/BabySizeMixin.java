package net.cozystudios.squish.mixin.backport;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.cozystudios.squish.util.backport.BabySizes;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class BabySizeMixin {
    @ModifyReturnValue(method = "getDimensions", at = @At("RETURN"))
    private EntityDimensions squish$fitBabyModel(EntityDimensions original, EntityPose pose) {
        return BabySizes.fit((LivingEntity) (Object) this, pose, original);
    }
}
