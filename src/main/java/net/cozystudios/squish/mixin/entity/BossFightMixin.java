package net.cozystudios.squish.mixin.entity;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import net.cozystudios.squish.event.BossRewardHandler;
import net.cozystudios.squish.util.BossReward;
import net.cozystudios.squish.util.SavedValues;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.warden.Warden;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Mixin({WitherBoss.class, Warden.class})
public abstract class BossFightMixin {
    @Unique
    private static final String FIGHTERS = "SquishFighters";
    @Unique
    private static final Codec<Map<UUID, Float>> FIGHTERS_CODEC = Codec.mapPair(UUIDUtil.CODEC.fieldOf("Player"), Codec.FLOAT.fieldOf("Damage")).codec().listOf().xmap(
            fighters -> fighters.stream().collect(Collectors.toMap(Pair::getFirst, Pair::getSecond, Float::sum)),
            fighters -> fighters.entrySet().stream().map(fighter -> Pair.of(fighter.getKey(), fighter.getValue())).toList());

    @Unique
    private final Map<UUID, Float> squish$fighters = new HashMap<>();
    @Unique
    private float squish$healthBefore;

    //? if >=1.21.2 {
    /*@Inject(method = "hurtServer", at = @At("HEAD"))
    private void squish$rememberHealth(ServerLevel world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        this.squish$healthBefore = ((LivingEntity) (Object) this).getHealth();
    }

    @Inject(method = "hurtServer", at = @At("RETURN"))
    private void squish$creditFighter(ServerLevel world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        this.squish$credit(world, source);
    }
    *///?} else {
    @Inject(method = "hurt", at = @At("HEAD"))
    private void squish$rememberHealth(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        this.squish$healthBefore = ((LivingEntity) (Object) this).getHealth();
    }

    @Inject(method = "hurt", at = @At("RETURN"))
    private void squish$creditFighter(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (((LivingEntity) (Object) this).level() instanceof ServerLevel world) this.squish$credit(world, source);
    }
    //?}

    @Unique
    private void squish$credit(ServerLevel world, DamageSource source) {
        LivingEntity boss = (LivingEntity) (Object) this;
        float dealt = this.squish$healthBefore - boss.getHealth();
        if (dealt <= 0.0F) return;

        if (source.is(DamageTypes.GENERIC_KILL)) {
            this.squish$fighters.clear();
            return;
        }

        ServerPlayer fighter = BossRewardHandler.getFighter(world.getServer(), source);
        if (fighter != null) this.squish$fighters.merge(fighter.getUUID(), dealt, Float::sum);
        if (!boss.isDeadOrDying()) return;

        BossReward reward = (Object) this instanceof WitherBoss ? BossReward.WITHER_SKULL : BossReward.WARDEN_HEART;
        BossRewardHandler.rewardFighters(world.getServer(), this.squish$fighters, reward, source);
        this.squish$fighters.clear();
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    /*private void squish$saveFighters(ValueOutput output, CallbackInfo ci) {
    *///?} else {
    private void squish$saveFighters(CompoundTag output, CallbackInfo ci) {
    //?}
        SavedValues values = new SavedValues(output);
        if (!this.squish$fighters.isEmpty()) values.put(FIGHTERS, FIGHTERS_CODEC, this.squish$fighters);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    /*private void squish$loadFighters(ValueInput input, CallbackInfo ci) {
    *///?} else {
    private void squish$loadFighters(CompoundTag input, CallbackInfo ci) {
    //?}
        SavedValues values = new SavedValues(input);
        this.squish$fighters.clear();
        values.get(FIGHTERS, FIGHTERS_CODEC).ifPresent(this.squish$fighters::putAll);
    }
}
