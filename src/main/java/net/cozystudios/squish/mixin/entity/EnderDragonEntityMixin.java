package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.BossRewardHandler;
import net.cozystudios.squish.save.BossRewardState;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderDragonEntity.class)
public abstract class EnderDragonEntityMixin {

    @Inject(method = "parentDamage", at = @At("RETURN"))
    private void squish$creditFighter(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        EnderDragonEntity dragon = (EnderDragonEntity) (Object) this;
        if (cir.getReturnValueZ() && dragon.getWorld() instanceof ServerWorld world) {
            BossRewardHandler.creditDragonFighter(world.getServer(), dragon.getUuid(), source);
        }
    }

    @Inject(method = "updatePostDeath", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/boss/dragon/EnderDragonEntity;remove(Lnet/minecraft/entity/Entity$RemovalReason;)V"))
    private void squish$rewardFighters(CallbackInfo ci) {
        EnderDragonEntity dragon = (EnderDragonEntity) (Object) this;
        if (dragon.getWorld() instanceof ServerWorld world) {
            BossRewardState.get(world.getServer()).rewardDragonFighters(dragon.getUuid());
        }
    }

    @Inject(method = "kill", at = @At("HEAD"))
    private void squish$forgetFight(CallbackInfo ci) {
        EnderDragonEntity dragon = (EnderDragonEntity) (Object) this;
        if (dragon.getWorld() instanceof ServerWorld world) {
            BossRewardState.get(world.getServer()).forgetDragonFight(dragon.getUuid());
        }
    }
}
