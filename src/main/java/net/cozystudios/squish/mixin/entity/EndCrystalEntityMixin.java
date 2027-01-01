package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.BossRewardHandler;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.level.dimension.end.EndDragonFight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EndCrystal.class)
public abstract class EndCrystalEntityMixin {
    @Inject(method = "onDestroyedBy", at = @At("HEAD"))
    //? if >=1.21.2 {
    /*private void squish$creditCrystalBreaker(ServerLevel level, DamageSource source, CallbackInfo ci) {
    *///?} else {
    private void squish$creditCrystalBreaker(DamageSource source, CallbackInfo ci) {
    //?}
        if (!(((EndCrystal) (Object) this).level() instanceof ServerLevel world)) return;
        EndDragonFight fight = world.getDragonFight();
        if (fight == null) return;
        DragonFightAccessor accessor = (DragonFightAccessor) fight;
        if (accessor.squish$isDragonKilled() || accessor.squish$getDragonUuid() == null) return;
        BossRewardHandler.creditDragonFighter(world.getServer(), accessor.squish$getDragonUuid(), source);
    }
}
