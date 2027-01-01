package net.cozystudios.squish.util;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}

import java.util.Optional;

public final class SavedValues {

    //? if >=1.21.6 {
    /*private final ValueInput input;
    private final ValueOutput output;

    public SavedValues(ValueInput input) {
        this.input = input;
        this.output = null;
    }

    public SavedValues(ValueOutput output) {
        this.input = null;
        this.output = output;
    }

    public <T> void put(String key, Codec<T> codec, T value) {
        this.output.store(key, codec, value);
    }

    public <T> Optional<T> get(String key, Codec<T> codec) {
        return this.input.read(key, codec);
    }
    *///?} else {
    private final CompoundTag nbt;

    public SavedValues(CompoundTag nbt) {
        this.nbt = nbt;
    }

    public <T> void put(String key, Codec<T> codec, T value) {
        this.nbt.put(key, codec.encodeStart(NbtOps.INSTANCE, value).getOrThrow());
    }

    public <T> Optional<T> get(String key, Codec<T> codec) {
        return this.nbt.contains(key) ? codec.parse(NbtOps.INSTANCE, this.nbt.get(key)).result() : Optional.empty();
    }
    //?}

    public void putInt(String key, int value) {
        this.put(key, Codec.INT, value);
    }

    public int getInt(String key) {
        return this.get(key, Codec.INT).orElse(0);
    }

    public void putBoolean(String key, boolean value) {
        this.put(key, Codec.BOOL, value);
    }

    public boolean getBoolean(String key) {
        return this.get(key, Codec.BOOL).orElse(false);
    }
}
