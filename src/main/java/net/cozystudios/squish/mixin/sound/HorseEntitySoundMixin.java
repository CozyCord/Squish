package net.cozystudios.squish.mixin.sound;

import net.cozystudios.squish.registry.sound.SquishSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.horse.Horse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Horse.class)
public abstract class HorseEntitySoundMixin {

    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    private void squish$babyAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        Horse horse = (Horse) (Object) this;
        if (horse.isBaby()) {
            cir.setReturnValue(SquishSounds.BABY_HORSE_AMBIENT);
        }
    }

    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    private void squish$babyHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        Horse horse = (Horse) (Object) this;
        if (horse.isBaby()) {
            cir.setReturnValue(SquishSounds.BABY_HORSE_HURT);
        }
    }

    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    private void squish$babyDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        Horse horse = (Horse) (Object) this;
        if (horse.isBaby()) {
            cir.setReturnValue(SquishSounds.BABY_HORSE_DEATH);
        }
    }

    @Inject(method = "getAngrySound", at = @At("HEAD"), cancellable = true)
    private void squish$babyAngrySound(CallbackInfoReturnable<SoundEvent> cir) {
        Horse horse = (Horse) (Object) this;
        if (horse.isBaby()) {
            cir.setReturnValue(SquishSounds.BABY_HORSE_ANGRY);
        }
    }

    @Inject(method = "getEatingSound", at = @At("HEAD"), cancellable = true)
    private void squish$babyEatSound(CallbackInfoReturnable<SoundEvent> cir) {
        Horse horse = (Horse) (Object) this;
        if (horse.isBaby()) {
            cir.setReturnValue(SquishSounds.BABY_HORSE_EAT);
        }
    }
}
