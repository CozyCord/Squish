package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.BossRewardHandler;
import net.cozystudios.squish.save.BossRewardState;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if <1.21.2 {
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//?}

@Mixin(EnderDragon.class)
public abstract class EnderDragonEntityMixin {
    //? if >=1.21.2 {
    /*@Unique
    private float squish$healthBefore;

    @Inject(method = "reallyHurt", at = @At("HEAD"))
    private void squish$rememberHealth(ServerLevel world, DamageSource source, float amount, CallbackInfo ci) {
        this.squish$healthBefore = ((EnderDragon) (Object) this).getHealth();
    }

    @Inject(method = "reallyHurt", at = @At("RETURN"))
    private void squish$creditFighter(ServerLevel world, DamageSource source, float amount, CallbackInfo ci) {
        EnderDragon dragon = (EnderDragon) (Object) this;
        if (dragon.getHealth() < this.squish$healthBefore) BossRewardHandler.creditDragonFighter(world.getServer(), dragon.getUUID(), source);
    }
    *///?} else {
    @Inject(method = "reallyHurt", at = @At("RETURN"))
    private void squish$creditFighter(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        EnderDragon dragon = (EnderDragon) (Object) this;
        if (cir.getReturnValueZ() && dragon.level() instanceof ServerLevel world) {
            BossRewardHandler.creditDragonFighter(world.getServer(), dragon.getUUID(), source);
        }
    }
    //?}

    @Inject(method = "tickDeath", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;remove(Lnet/minecraft/world/entity/Entity$RemovalReason;)V"))
    private void squish$rewardFighters(CallbackInfo ci) {
        EnderDragon dragon = (EnderDragon) (Object) this;
        if (dragon.level() instanceof ServerLevel world) {
            BossRewardState.get(world.getServer()).rewardDragonFighters(dragon.getUUID());
        }
    }

    @Inject(method = "kill", at = @At("HEAD"))
    private void squish$forgetFight(CallbackInfo ci) {
        EnderDragon dragon = (EnderDragon) (Object) this;
        if (dragon.level() instanceof ServerLevel world) {
            BossRewardState.get(world.getServer()).forgetDragonFight(dragon.getUUID());
        }
    }
}
