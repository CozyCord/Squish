package net.cozystudios.squish.mixin.sound;

import net.cozystudios.squish.registry.sound.SquishSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.Wolf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Wolf.class)
public abstract class WolfEntitySoundMixin {

    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    private void squish$babyAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        Wolf wolf = (Wolf) (Object) this;
        if (wolf.isBaby()) {
            if (wolf.isAngry()) {
                cir.setReturnValue(SquishSounds.BABY_WOLF_ANGRY);
            } else if (wolf.isTame()) {
                cir.setReturnValue(SquishSounds.BABY_WOLF_PANT);
            } else {
                cir.setReturnValue(SquishSounds.BABY_WOLF_AMBIENT);
            }
        }
    }

    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    private void squish$babyHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        Wolf wolf = (Wolf) (Object) this;
        if (wolf.isBaby()) {
            cir.setReturnValue(SquishSounds.BABY_WOLF_HURT);
        }
    }

    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    private void squish$babyDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        Wolf wolf = (Wolf) (Object) this;
        if (wolf.isBaby()) {
            cir.setReturnValue(SquishSounds.BABY_WOLF_DEATH);
        }
    }
}
