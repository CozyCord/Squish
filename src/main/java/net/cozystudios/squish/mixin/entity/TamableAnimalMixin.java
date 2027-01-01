package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.SquishBabies;
import net.minecraft.world.entity.TamableAnimal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TamableAnimal.class)
public abstract class TamableAnimalMixin {
    @Inject(method = "maybeTeleportTo", at = @At("RETURN"))
    private void squish$landSafely(int x, int y, int z, CallbackInfoReturnable<Boolean> cir) {
        TamableAnimal pet = (TamableAnimal) (Object) this;
        if (cir.getReturnValue() && SquishBabies.isBaby(pet)) pet.resetFallDistance();
    }
}
