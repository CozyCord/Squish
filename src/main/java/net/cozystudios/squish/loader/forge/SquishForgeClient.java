package net.cozystudios.squish.loader.forge;

import net.cozystudios.squish.SquishClient;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.client.SugarRushSparkles;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.render.SquishRenderers;
import net.cozystudios.squish.client.render.layer.HeadDragonLayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
//? if <1.21.6 {
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
//?}
//? if >=1.21.6 && <26.1 {
/*import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraftforge.eventbus.api.bus.BusGroup;
*///?}
//? if <26.1 {
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
//?}
//? if <1.21.9 {
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
//?} else {
/*import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.world.entity.player.PlayerModelType;
*///?}
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.RegisterEvent;
*///?}

final class SquishForgeClient {

    private SquishForgeClient() {}

    static void init(FMLJavaModLoadingContext context) {
        //? if >=26.1 {
        /*EntityRenderersEvent.RegisterLayerDefinitions.BUS.addListener(SquishForgeClient::registerModelLayers);
        EntityRenderersEvent.AddLayers.BUS.addListener(SquishForgeClient::addLayers);
        *///?} elif >=1.21.6 {
        /*BusGroup modBus = context.getModBusGroup();
        EntityRenderersEvent.RegisterLayerDefinitions.getBus(modBus).addListener(SquishForgeClient::registerModelLayers);
        EntityRenderersEvent.RegisterRenderers.getBus(modBus).addListener(SquishForgeClient::registerRenderers);
        EntityRenderersEvent.AddLayers.getBus(modBus).addListener(SquishForgeClient::addLayers);
        FMLClientSetupEvent.getBus(modBus).addListener(SquishForgeClient::setup);
        *///?} else {
        IEventBus modBus = context.getModEventBus();
        modBus.addListener(SquishForgeClient::registerModelLayers);
        modBus.addListener(SquishForgeClient::registerRenderers);
        modBus.addListener(SquishForgeClient::addLayers);
        modBus.addListener(SquishForgeClient::setup);
        //?}
        //? if >=26.4 {
        /*RegisterEvent.getBus(context.getModBusGroup()).addListener(SquishForgeClient::registerRenderers);
        *///?} elif >=26.1 {
        /*EntityRenderersEvent.RegisterRenderers.BUS.addListener(SquishForgeClient::registerRenderers);
        *///?}

        //? if >=1.21.6 {
        /*ClientPlayerNetworkEvent.LoggingOut.BUS.addListener(event -> HeadDragons.clear());
        TickEvent.ClientTickEvent.Post.BUS.addListener(event -> SugarRushSparkles.tick(Minecraft.getInstance()));
        ItemTooltipEvent.BUS.addListener(SquishForgeClient::styleTooltip);
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> HeadDragons.clear());
        MinecraftForge.EVENT_BUS.addListener((TickEvent.ClientTickEvent.Post event) -> SugarRushSparkles.tick(Minecraft.getInstance()));
        MinecraftForge.EVENT_BUS.addListener(SquishForgeClient::styleTooltip);
        //?}
    }

    private static void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        SquishModelLayers.register(event::registerLayerDefinition);
    }

    //? if >=26.4 {
    /*private static void registerRenderers(RegisterEvent event) {
        if (event.getRegistryKey() == ClientRegistries.ENTITY_RENDERER) SquishRenderers.register(SquishForgeClient::registerRenderer);
    }

    private static <T extends Entity> void registerRenderer(EntityType<? extends T> type, EntityRendererProvider<T> renderer) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, EntityType.getKey(type), renderer);
    }
    *///?} else {
    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        SquishRenderers.register(event::registerEntityRenderer);
    }
    //?}

    private static void addLayers(EntityRenderersEvent.AddLayers event) {
        //? if >=1.21.9 {
        /*for (PlayerModelType model : event.getModelTypes()) {
            AvatarRenderer<AbstractClientPlayer> player = event.getPlayerRenderer(model);
            if (player != null) player.addLayer(new HeadDragonLayer(player, event.getContext()));
        }
        *///?} else {
        for (PlayerSkin.Model model : event.getSkins()) {
            PlayerRenderer player = event.getPlayerSkin(model);
            if (player != null) player.addLayer(new HeadDragonLayer(player, event.getContext()));
        }
        //?}
    }

    private static void styleTooltip(ItemTooltipEvent event) {
        SquishClient.styleTooltip(event.getItemStack(), event.getToolTip());
    }
    //? if <26.1 {

    private static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            //? if >=1.21.6 {
            /*ItemBlockRenderTypes.setRenderLayer(SquishBlocks.MELTED_SUGAR_BLOCK, ChunkSectionLayer.TRANSLUCENT);
            *///?} else {
            ItemBlockRenderTypes.setRenderLayer(SquishBlocks.MELTED_SUGAR_BLOCK, RenderType.translucent());
            //?}
        });
    }
    //?}
}
