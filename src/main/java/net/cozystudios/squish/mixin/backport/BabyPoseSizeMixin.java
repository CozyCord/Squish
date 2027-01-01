package net.cozystudios.squish.mixin.backport;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.cozystudios.squish.util.backport.BabySizes;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.CamelEntity;
import net.minecraft.entity.passive.GoatEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({CamelEntity.class, GoatEntity.class})
public abstract class BabyPoseSizeMixin {
    @ModifyReturnValue(method = "getDimensions", at = @At("RETURN"))
    private EntityDimensions squish$fitBabyPose(EntityDimensions original, EntityPose pose) {
        if (pose != EntityPose.SITTING && pose != EntityPose.LONG_JUMPING) return original;
        return BabySizes.fit((LivingEntity) (Object) this, pose, original);
    }
}
