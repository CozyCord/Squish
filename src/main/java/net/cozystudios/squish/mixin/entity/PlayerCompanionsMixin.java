package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.Companions;
import net.cozystudios.squish.util.SavedValues;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if <1.21.9 {
import net.cozystudios.squish.event.HeadDragonHandler;
//?}
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}

import java.util.ArrayList;
import java.util.List;

@Mixin(Player.class)
public abstract class PlayerCompanionsMixin implements Companions {
    @Unique
    private static final String HEAD_DRAGON = "SquishHeadDragon";
    @Unique
    private static final String TRAVELERS = "SquishTravelers";

    @Unique
    private CompoundTag squish$headDragon = new CompoundTag();
    @Unique
    private List<CompoundTag> squish$travelers = new ArrayList<>();

    @Override
    public CompoundTag squish$getHeadDragon() {
        return this.squish$headDragon;
    }

    @Override
    public void squish$setHeadDragon(CompoundTag dragon) {
        this.squish$headDragon = dragon;
    }

    @Override
    public List<CompoundTag> squish$getTravelers() {
        return this.squish$travelers;
    }

    @Override
    public void squish$setTravelers(List<CompoundTag> travelers) {
        this.squish$travelers = travelers;
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    /*private void squish$saveCompanions(ValueOutput output, CallbackInfo ci) {
    *///?} else {
    private void squish$saveCompanions(CompoundTag output, CallbackInfo ci) {
    //?}
        SavedValues values = new SavedValues(output);
        if (!this.squish$headDragon.isEmpty()) values.put(HEAD_DRAGON, CompoundTag.CODEC, this.squish$headDragon);
        if (!this.squish$travelers.isEmpty()) values.put(TRAVELERS, CompoundTag.CODEC.listOf(), this.squish$travelers);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    /*private void squish$loadCompanions(ValueInput input, CallbackInfo ci) {
    *///?} else {
    private void squish$loadCompanions(CompoundTag input, CallbackInfo ci) {
    //?}
        SavedValues values = new SavedValues(input);
        this.squish$headDragon = values.get(HEAD_DRAGON, CompoundTag.CODEC).orElseGet(CompoundTag::new);
        this.squish$travelers = new ArrayList<>(values.get(TRAVELERS, CompoundTag.CODEC.listOf()).orElseGet(List::of));
    }

    //? if <1.21.9 {
    @Inject(method = "removeEntitiesOnShoulder", at = @At("HEAD"))
    private void squish$dropHeadDragon(CallbackInfo ci) {
        if ((Object) this instanceof ServerPlayer player) HeadDragonHandler.hopOff(player);
    }
    //?}
}
