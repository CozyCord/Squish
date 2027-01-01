package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.SquishBabies;
import net.minecraft.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.entity.passive.TameableEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FollowOwnerGoal.class)
public abstract class FollowOwnerGoalMixin {

    @Shadow
    @Final
    private TameableEntity tameable;

    @Inject(method = "tryTeleportTo", at = @At("RETURN"))
    private void squish$landSafely(int x, int y, int z, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() && SquishBabies.isBaby(this.tameable)) this.tameable.fallDistance = 0.0F;
    }
}
