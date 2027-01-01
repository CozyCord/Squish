package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.registry.item.SquishCandyItem;
import net.cozystudios.squish.util.SavedValues;
import net.cozystudios.squish.util.Squishable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}

@Mixin(AgeableMob.class)
public abstract class PassiveEntitySquishMixin extends LivingEntity implements Squishable {
    @Unique
    private static final String PERMA_BABY = "SquishPermaBaby";

    @Shadow
    protected int age;

    @Shadow
    public abstract void setAge(int age);

    //? if >=26.1 {
    /*@Shadow
    public abstract boolean isAgeLocked();

    @Shadow
    protected abstract void setAgeLocked(boolean locked);
    *///?}

    @Unique
    private boolean squish$permaBaby;
    @Unique
    private boolean squish$unsquishing;

    protected PassiveEntitySquishMixin(EntityType<? extends LivingEntity> type, Level world) {
        super(type, world);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    /*private void squish$saveSquished(ValueOutput output, CallbackInfo ci) {
    *///?} else {
    private void squish$saveSquished(CompoundTag output, CallbackInfo ci) {
    //?}
        SavedValues values = new SavedValues(output);
        values.putBoolean(PERMA_BABY, this.squish$permaBaby);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    //? if >=1.21.6 {
    /*private void squish$loadSquished(ValueInput input, CallbackInfo ci) {
    *///?} else {
    private void squish$loadSquished(CompoundTag input, CallbackInfo ci) {
    //?}
        SavedValues values = new SavedValues(input);
        this.squish$permaBaby = values.getBoolean(PERMA_BABY);
        //? if >=26.1 {
        /*if (this.isAgeLocked() && this.isBaby() && SquishCandyItem.isSquishTarget(this)) {
            this.squish$permaBaby = true;
            this.setAgeLocked(false);
        }
        *///?}
        if (!this.squish$permaBaby) return;
        this.setAge(-24000);
        if (!this.level().isClientSide() && ((Object) this instanceof AbstractVillager || !this.isBaby())) {
            this.squish$permaBaby = false;
            this.setAge(0);
        }
    }

    @Inject(method = "setAge", at = @At("HEAD"), cancellable = true)
    private void squish$blockPositiveAge(int age, CallbackInfo ci) {
        if (this.squish$permaBaby && age > -24000) {
            this.age = -24000;
            ci.cancel();
        }
    }

    @Override
    public boolean squish$isSquished() {
        return this.squish$permaBaby;
    }

    @Override
    public void squish$setSquished(boolean squished) {
        this.squish$permaBaby = squished;
    }

    @Override
    public boolean squish$isUnsquishing() {
        return this.squish$unsquishing;
    }

    @Override
    public void squish$setUnsquishing(boolean unsquishing) {
        this.squish$unsquishing = unsquishing;
    }
}
