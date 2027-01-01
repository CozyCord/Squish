package net.cozystudios.squish.util;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;

public interface Companions {
    NbtCompound squish$getHeadDragon();

    void squish$setHeadDragon(NbtCompound dragon);

    NbtList squish$getTravelers();

    void squish$setTravelers(NbtList travelers);
}
