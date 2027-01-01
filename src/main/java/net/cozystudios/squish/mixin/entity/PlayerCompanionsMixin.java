package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.util.Companions;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerCompanionsMixin implements Companions {

    @Unique
    private static final String HEAD_DRAGON = "SquishHeadDragon";
    @Unique
    private static final String TRAVELERS = "SquishTravelers";

    @Unique
    private NbtCompound squish$headDragon = new NbtCompound();
    @Unique
    private NbtList squish$travelers = new NbtList();

    @Override
    public NbtCompound squish$getHeadDragon() {
        return this.squish$headDragon;
    }

    @Override
    public void squish$setHeadDragon(NbtCompound dragon) {
        this.squish$headDragon = dragon;
    }

    @Override
    public NbtList squish$getTravelers() {
        return this.squish$travelers;
    }

    @Override
    public void squish$setTravelers(NbtList travelers) {
        this.squish$travelers = travelers;
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void squish$writeCompanions(NbtCompound nbt, CallbackInfo ci) {
        if (!this.squish$headDragon.isEmpty()) nbt.put(HEAD_DRAGON, this.squish$headDragon);
        if (!this.squish$travelers.isEmpty()) nbt.put(TRAVELERS, this.squish$travelers);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void squish$readCompanions(NbtCompound nbt, CallbackInfo ci) {
        this.squish$headDragon = nbt.getCompound(HEAD_DRAGON);
        this.squish$travelers = nbt.getList(TRAVELERS, NbtElement.COMPOUND_TYPE);
    }

    @Inject(method = "dropShoulderEntities", at = @At("HEAD"))
    private void squish$dropHeadDragon(CallbackInfo ci) {
        if ((Object) this instanceof ServerPlayerEntity player) HeadDragonHandler.hopOff(player);
    }
}
