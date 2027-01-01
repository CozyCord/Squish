//? if <1.21.2 {
package net.cozystudios.squish.mixin.entity;

import net.cozystudios.squish.util.Squishable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Squid.class)
public abstract class SquidEntitySquishMixin extends WaterAnimal implements Squishable {
    @Unique
    private static final EntityDataAccessor<Boolean> SQUISH_PERMA_BABY = SynchedEntityData.defineId(Squid.class, EntityDataSerializers.BOOLEAN);

    protected SquidEntitySquishMixin(EntityType<? extends WaterAnimal> type, Level world) {
        super(type, world);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SQUISH_PERMA_BABY, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putBoolean("SquishPermaBaby", this.squish$isSquished());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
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
