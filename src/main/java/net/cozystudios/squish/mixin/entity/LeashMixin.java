//? if <1.21.6 {
package net.cozystudios.squish.mixin.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.cozystudios.squish.registry.entity.SquishBabyEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class LeashMixin {
    @ModifyExpressionValue(method = "interact", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Leashable;canHaveALeashAttachedToIt()Z"))
    private boolean squish$onlyOwnersLeash(boolean original, @Local(argsOnly = true) Player player) {
        return original && (!((Object) this instanceof SquishBabyEntity baby) || baby.isOwnedBy(player));
    }
}
//?}
