package net.cozystudios.squish.loader;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
//? if fabric {
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.loader.api.FabricLoader;
//?}
//? if neoforge {
/*import net.neoforged.fml.ModList;
import net.neoforged.neoforge.network.PacketDistributor;
*///?}
//? if forge {
/*import net.cozystudios.squish.loader.forge.SquishForge;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.RegistryManager;
*///?}
//? if !fabric && >=1.21.2 {
/*import java.util.Set;
*///?}

public final class Platform {

    private Platform() {}

    public static boolean isModLoaded(String id) {
        //? if fabric {
        return FabricLoader.getInstance().isModLoaded(id);
        //?} elif forge && >=26.1 {
        /*return ModList.isLoaded(id);
        *///?} else {
        /*return ModList.get().isLoaded(id);
        *///?}
    }

    public static void send(ServerPlayer player, CustomPacketPayload payload) {
        //? if fabric {
        if (ServerPlayNetworking.canSend(player, payload.type())) ServerPlayNetworking.send(player, payload);
        //?}
        //? if neoforge {
        /*if (player.connection.hasChannel(payload.type())) PacketDistributor.sendToPlayer(player, payload);
        *///?}
        //? if forge {
        /*if (SquishForge.CHANNEL.isRemotePresent(player.connection.getConnection())) {
            SquishForge.CHANNEL.send(payload, PacketDistributor.PLAYER.with(player));
        }
        *///?}
    }

    public static CreativeModeTab.Builder createTab() {
        //? if fabric {
        return FabricItemGroup.builder();
        //?} else {
        /*return CreativeModeTab.builder();
        *///?}
    }

    public static <T extends BlockEntity> BlockEntityType<T> createBlockEntityType(BlockEntityFactory<T> factory, Block block) {
        //? if fabric {
        return FabricBlockEntityTypeBuilder.<T>create(factory::create, block).build();
        //?} elif >=1.21.2 {
        /*return new BlockEntityType<>(factory::create, Set.of(block));
        *///?} else {
        /*return BlockEntityType.Builder.<T>of(factory::create, block).build(null);
        *///?}
    }

    public static void addAlias(Registry<?> registry, ResourceLocation from, ResourceLocation to) {
        //? if forge && >=26.1 {
        /*((ForgeRegistry<?>) RegistryManager.ACTIVE.getRegistry(registry.key().identifier())).addAlias(from, to);
        *///?} elif neoforge || >=26.1 {
        /*registry.addAlias(from, to);
        *///?}
    }

    @FunctionalInterface
    public interface BlockEntityFactory<T extends BlockEntity> {
        T create(BlockPos pos, BlockState state);
    }
}
