//? if forge {
/*package net.cozystudios.squish.loader.forge;

import net.cozystudios.squish.SquishClient;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.render.SquishRenderers;
import net.cozystudios.squish.client.render.entity.feature.HeadDragonFeatureRenderer;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

final class SquishForgeClient {

    private SquishForgeClient() {}

    static void init(IEventBus modBus) {
        modBus.addListener(SquishForgeClient::registerModelLayers);
        modBus.addListener(SquishForgeClient::registerRenderers);
        modBus.addListener(SquishForgeClient::addLayers);
        modBus.addListener(SquishForgeClient::setup);

        MinecraftForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> HeadDragons.clear());
        MinecraftForge.EVENT_BUS.addListener((ItemTooltipEvent event) -> SquishClient.styleTooltip(event.getItemStack(), event.getToolTip()));
        MinecraftForge.EVENT_BUS.addListener((ScreenEvent.Render.Post event) -> SquishClient.drawBadge(event.getScreen(), event.getGuiGraphics()));
    }

    private static void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        SquishModelLayers.register(event::registerLayerDefinition);
    }

    private static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        SquishRenderers.register(event::registerEntityRenderer);
    }

    private static void addLayers(EntityRenderersEvent.AddLayers event) {
        for (String skin : event.getSkins()) {
            PlayerEntityRenderer player = event.getSkin(skin);
            if (player != null) player.addFeature(new HeadDragonFeatureRenderer(player, event.getContext()));
        }
    }

    private static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> RenderLayers.setRenderLayer(SquishBlocks.MELTED_SUGAR_BLOCK, RenderLayer.getTranslucent()));
    }
}
*///?}
