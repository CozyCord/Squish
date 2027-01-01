package net.cozystudios.squish.save;

import com.mojang.serialization.Codec;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.LevelResource;
//? if >=26.1 {
/*import net.cozystudios.squish.Squish;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
*///?}
//? if >=1.21.5 {
/*import net.minecraft.world.level.saveddata.SavedDataType;
*///?}
//? if >=26.1 {
/*import net.minecraft.world.level.storage.SavedDataStorage;
*///?}

import java.util.function.Supplier;

public abstract class SquishState extends SavedData {

    //? if >=1.21.5 {
    /*protected static final class Key<T extends SquishState> {

        private final SavedDataType<T> type;
        //? if >=26.1 {
        /^private final String legacyFile;
        private final Codec<T> codec;
        ^///?}

        protected Key(String name, Supplier<T> constructor, Codec<T> codec) {
            //? if >=26.1 {
            /^this.type = new SavedDataType<>(SquishId.of(name), constructor, codec, null);
            this.legacyFile = "squish_" + name + ".dat";
            this.codec = codec;
            ^///?} else {
            this.type = new SavedDataType<>("squish_" + name, constructor, codec, null);
            //?}
        }

        protected T get(MinecraftServer server) {
            //? if >=26.1 {
            /^SavedDataStorage storage = server.overworld().getDataStorage();
            if (storage.get(this.type) == null) this.readLegacy(server).ifPresent(state -> storage.set(this.type, state));
            ^///?}
            return server.overworld().getDataStorage().computeIfAbsent(this.type);
        }

        //? if >=26.1 {
        /^private Optional<T> readLegacy(MinecraftServer server) {
            Path file = server.getWorldPath(LevelResource.ROOT).resolve("data").resolve(this.legacyFile);
            if (!Files.exists(file)) return Optional.empty();
            try {
                return this.codec.parse(NbtOps.INSTANCE, NbtIo.readCompressed(file, NbtAccounter.unlimitedHeap()).getCompoundOrEmpty("data"))
                        .resultOrPartial(error -> Squish.LOGGER.error("Could not read {}: {}", file, error));
            } catch (IOException e) {
                Squish.LOGGER.error("Could not read {}", file, e);
                return Optional.empty();
            }
        }
        ^///?}
    }
    *///?} else {
    private Key<?> key;

    @Override
    public CompoundTag save(CompoundTag nbt, HolderLookup.Provider registries) {
        return this.key.write(this);
    }

    protected static final class Key<T extends SquishState> {

        private final String name;
        private final Codec<T> codec;
        private final Factory<T> factory;

        protected Key(String name, Supplier<T> constructor, Codec<T> codec) {
            this.name = "squish_" + name;
            this.codec = codec;
            this.factory = new Factory<>(constructor, (nbt, registries) ->
                    codec.parse(NbtOps.INSTANCE, nbt).result().orElseGet(constructor), null);
        }

        protected T get(MinecraftServer server) {
            T state = server.overworld().getDataStorage().computeIfAbsent(this.factory, this.name);
            ((SquishState) state).key = this;
            return state;
        }

        @SuppressWarnings("unchecked")
        private CompoundTag write(SquishState state) {
            return (CompoundTag) this.codec.encodeStart(NbtOps.INSTANCE, (T) state).getOrThrow();
        }
    }
    //?}
}
