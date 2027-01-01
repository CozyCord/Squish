package net.cozystudios.squish.loader.neoforge;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.SquishClient;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.client.SugarRushSparkles;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.render.SquishRenderers;
import net.cozystudios.squish.client.render.layer.HeadDragonLayer;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
//? if <26.1 {
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
//?}
//? if >=1.21.6 && <26.1 {
/*import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
*///?}
//? if <1.21.9 {
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
//?} else {
/*import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.world.entity.player.PlayerModelType;
*///?}
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.RegisterEvent;
*///?}

@Mod(value = Squish.MOD_ID, dist = Dist.CLIENT)
public final class SquishNeoForgeClient {

    public SquishNeoForgeClient(IEventBus modBus) {
        modBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions event) ->
                SquishModelLayers.register(event::registerLayerDefinition));
        modBus.addListener(SquishNeoForgeClient::registerRenderers);
        modBus.addListener(SquishNeoForgeClient::addLayers);
        //? if <26.1 {
        modBus.addListener(SquishNeoForgeClient::setup);
        //?}

        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> HeadDragons.clear());
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> SugarRushSparkles.tick(Minecraft.getInstance()));
        NeoForge.EVENT_BUS.addListener((ItemTooltipEvent event) -> SquishClient.styleTooltip(event.getItemStack(), event.getToolTip()));
    }

    //? if >=26.4 {
    /*private static void registerRenderers(RegisterEvent event) {
        if (event.getRegistryKey() == ClientRegistries.ENTITY_RENDERER) SquishRenderers.register(SquishNeoForgeClient::registerRenderer);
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
        /*for (PlayerModelType model : event.getSkins()) {
            AvatarRenderer<?> player = event.getPlayerRenderer(model);
            if (player != null) player.addLayer(new HeadDragonLayer(player, event.getContext()));
        }
        *///?} else {
        for (PlayerSkin.Model model : event.getSkins()) {
            PlayerRenderer player = event.getSkin(model);
            if (player != null) player.addLayer(new HeadDragonLayer(player, event.getContext()));
        }
        //?}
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
