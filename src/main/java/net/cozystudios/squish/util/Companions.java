package net.cozystudios.squish.util;

import net.minecraft.nbt.CompoundTag;

import java.util.List;

public interface Companions {

    CompoundTag squish$getHeadDragon();

    void squish$setHeadDragon(CompoundTag dragon);

    List<CompoundTag> squish$getTravelers();

    void squish$setTravelers(List<CompoundTag> travelers);
}
