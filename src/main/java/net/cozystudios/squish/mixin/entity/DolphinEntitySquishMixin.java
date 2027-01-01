//? if <1.21.2 {
package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.Squishable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Dolphin.class)
public abstract class DolphinEntitySquishMixin extends WaterAnimal implements Squishable {
    @Unique
    private static final EntityDataAccessor<Boolean> SQUISH_PERMA_BABY = SynchedEntityData.defineId(Dolphin.class, EntityDataSerializers.BOOLEAN);

    protected DolphinEntitySquishMixin(EntityType<? extends WaterAnimal> type, Level world) {
        super(type, world);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void squish$defineData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(SQUISH_PERMA_BABY, false);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void squish$save(CompoundTag nbt, CallbackInfo ci) {
        nbt.putBoolean("SquishPermaBaby", this.squish$isSquished());
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void squish$load(CompoundTag nbt, CallbackInfo ci) {
        this.squish$setSquished(nbt.getBoolean("SquishPermaBaby"));
    }

    @Override
    public boolean squish$isSquishData(EntityDataAccessor<?> data) {
        return SQUISH_PERMA_BABY.equals(data);
    }

    @Override
    public boolean squish$isSquished() {
        return this.entityData.get(SQUISH_PERMA_BABY);
    }

    @Override
    public void squish$setSquished(boolean squished) {
        this.entityData.set(SQUISH_PERMA_BABY, squished);
    }
}
//?}
