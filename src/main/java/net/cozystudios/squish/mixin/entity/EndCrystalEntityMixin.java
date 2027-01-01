package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.BossRewardHandler;
import net.minecraft.entity.boss.dragon.EnderDragonFight;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EndCrystalEntity.class)
public abstract class EndCrystalEntityMixin {

    @Inject(method = "crystalDestroyed", at = @At("HEAD"))
    private void squish$creditCrystalBreaker(DamageSource source, CallbackInfo ci) {
        EndCrystalEntity crystal = (EndCrystalEntity) (Object) this;
        if (!(crystal.getWorld() instanceof ServerWorld world)) return;

        EnderDragonFight fight = world.getEnderDragonFight();
        if (fight == null) return;

        EnderDragonFightAccessor accessor = (EnderDragonFightAccessor) fight;
        if (accessor.squish$isDragonKilled() || accessor.squish$getDragonUuid() == null) return;
        BossRewardHandler.creditDragonFighter(world.getServer(), accessor.squish$getDragonUuid(), source);
    }
}
