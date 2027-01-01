package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.Squishable;
import net.minecraft.entity.passive.AxolotlEntity;
//? if <=1.20.4 {
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//?}
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AxolotlEntity.class)
public abstract class AxolotlEntityMixin {

    //? if <=1.20.4 {
    @Inject(method = "copyDataToStack", at = @At("TAIL"))
    private void squish$saveToBucket(ItemStack stack, CallbackInfo ci) {
        if (((Squishable) this).squish$isSquished()) stack.getOrCreateNbt().putBoolean("SquishPermaBaby", true);
    }

    @Inject(method = "copyDataFromNbt", at = @At("TAIL"))
    private void squish$loadFromBucket(NbtCompound nbt, CallbackInfo ci) {
        if (!nbt.getBoolean("SquishPermaBaby")) return;
        ((AxolotlEntity) (Object) this).setBreedingAge(-24000);
        ((Squishable) this).squish$setSquished(true);
    }
    //?}
}
