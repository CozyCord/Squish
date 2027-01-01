package net.cozystudios.squish.loader;

//? if fabric {
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.PacketByteBuf;
//?}
//? if forge {
/*import net.cozystudios.squish.loader.forge.SquishForge;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.RegistryManager;
*///?}
import net.cozystudios.squish.event.HeadDragonPacket;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public final class Platform {

    private Platform() {}

    public static boolean isModLoaded(String id) {
        //? if fabric {
        return FabricLoader.getInstance().isModLoaded(id);
        //?} else {
        /*return ModList.get().isLoaded(id);
        *///?}
    }

    public static void send(ServerPlayerEntity player, HeadDragonPacket packet) {
        //? if fabric {
        if (!ServerPlayNetworking.canSend(player, HeadDragonPacket.ID)) return;
        PacketByteBuf buf = PacketByteBufs.create();
        packet.write(buf);
        ServerPlayNetworking.send(player, HeadDragonPacket.ID, buf);
        //?} else {
        /*if (SquishForge.CHANNEL.isRemotePresent(player.networkHandler.connection)) {
            SquishForge.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
        }
        *///?}
    }

    public static <V, T extends V> T register(Registry<V> registry, Identifier id, T value) {
        //? if fabric {
        return Registry.register(registry, id, value);
        //?} else {
        /*ForgeRegistry<V> forge = RegistryManager.ACTIVE.getRegistry(registry.getKey().getValue());
        if (forge == null) return Registry.register(registry, id, value);
        forge.register(id, value);
        return value;
        *///?}
    }

    public static ItemGroup.Builder createTab() {
        //? if fabric {
        return FabricItemGroup.builder();
        //?} else {
        /*return ItemGroup.builder();
        *///?}
    }
}
