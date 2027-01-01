package net.cozystudios.squish.mixin.entity;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.cozystudios.squish.util.Squishable;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin {

    @ModifyReturnValue(method = "cannotDespawn", at = @At("RETURN"))
    private boolean squish$keepSquished(boolean original) {
        return original || this instanceof Squishable squishable && squishable.squish$isSquished();
    }
}
