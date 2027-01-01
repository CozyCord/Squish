package net.cozystudios.squish.mixin.backport;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.cozystudios.squish.util.backport.BabySizes;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class BabySizeMixin {
    @ModifyExpressionValue(method = "getDimensions", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;getDefaultDimensions(Lnet/minecraft/world/entity/Pose;)Lnet/minecraft/world/entity/EntityDimensions;"))
    private EntityDimensions squish$fitBabyModel(EntityDimensions original, @Local(argsOnly = true) Pose pose) {
        return BabySizes.fit((LivingEntity) (Object) this, pose, original);
    }
}
