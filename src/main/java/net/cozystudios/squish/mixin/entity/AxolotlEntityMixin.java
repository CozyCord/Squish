package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.Squishable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Axolotl.class)
public abstract class AxolotlEntityMixin {
    @Inject(method = "saveToBucketTag", at = @At("TAIL"))
    private void squish$saveToBucket(ItemStack stack, CallbackInfo ci) {
        if (!((Squishable) this).squish$isSquished()) return;
        CustomData.update(DataComponents.BUCKET_ENTITY_DATA, stack, nbt -> nbt.putBoolean("SquishPermaBaby", true));
    }

    @Inject(method = "loadFromBucketTag", at = @At("TAIL"))
    private void squish$loadFromBucket(CompoundTag nbt, CallbackInfo ci) {
        //? if >=1.21.5 {
        /*if (!nbt.getBooleanOr("SquishPermaBaby", false)) return;
        *///?} else {
        if (!nbt.getBoolean("SquishPermaBaby")) return;
        //?}
        ((Axolotl) (Object) this).setAge(-24000);
        ((Squishable) this).squish$setSquished(true);
    }
}
