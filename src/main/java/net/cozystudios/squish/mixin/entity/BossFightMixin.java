package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.BossRewardHandler;
import net.cozystudios.squish.util.BossReward;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mixin({WitherEntity.class, WardenEntity.class})
public abstract class BossFightMixin {

    @Unique
    private static final String FIGHTERS = "SquishFighters";

    @Unique
    private final Map<UUID, Float> squish$fighters = new HashMap<>();
    @Unique
    private float squish$healthBefore;

    @Inject(method = "damage", at = @At("HEAD"))
    private void squish$rememberHealth(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        this.squish$healthBefore = ((LivingEntity) (Object) this).getHealth();
    }

    @Inject(method = "damage", at = @At("RETURN"))
    private void squish$creditFighter(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity boss = (LivingEntity) (Object) this;
        float dealt = this.squish$healthBefore - boss.getHealth();
        if (dealt <= 0.0F || !(boss.getWorld() instanceof ServerWorld world)) return;

        if (source.isOf(DamageTypes.GENERIC_KILL)) {
            this.squish$fighters.clear();
            return;
        }

        ServerPlayerEntity fighter = BossRewardHandler.getFighter(world.getServer(), source);
        if (fighter != null) this.squish$fighters.merge(fighter.getUuid(), dealt, Float::sum);
        if (!boss.isDead()) return;

        BossReward reward = (Object) this instanceof WitherEntity ? BossReward.WITHER_SKULL : BossReward.WARDEN_HEART;
        BossRewardHandler.rewardFighters(world.getServer(), this.squish$fighters, reward, source);
        this.squish$fighters.clear();
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void squish$writeFighters(NbtCompound nbt, CallbackInfo ci) {
        if (this.squish$fighters.isEmpty()) return;
        NbtList fighters = new NbtList();
        this.squish$fighters.forEach((player, damage) -> {
            NbtCompound fighter = new NbtCompound();
            fighter.putUuid("Player", player);
            fighter.putFloat("Damage", damage);
            fighters.add(fighter);
        });
        nbt.put(FIGHTERS, fighters);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void squish$readFighters(NbtCompound nbt, CallbackInfo ci) {
        this.squish$fighters.clear();
        for (NbtElement element : nbt.getList(FIGHTERS, NbtElement.COMPOUND_TYPE)) {
            NbtCompound fighter = (NbtCompound) element;
            this.squish$fighters.put(fighter.getUuid("Player"), fighter.getFloat("Damage"));
        }
    }
}
