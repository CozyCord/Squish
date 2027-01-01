package net.cozystudios.squish.mixin.entity;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.cozystudios.squish.registry.effect.SquishEffects;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerEntityMixin {

    @ModifyReturnValue(method = "getDestroySpeed", at = @At("RETURN"))
    private float squish$boostMiningSpeed(float original) {
        Player player = (Player) (Object) this;

        if (player.hasEffect(SquishEffects.SUGAR_RUSH)) {
            return original * 7.0F;
        }

        return original;
    }
}
