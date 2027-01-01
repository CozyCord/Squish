//? if fabric {
package net.cozystudios.squish.loader.fabric;

import net.cozystudios.squish.SquishClient;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.render.SquishRenderers;
import net.cozystudios.squish.client.render.entity.feature.HeadDragonFeatureRenderer;
import net.cozystudios.squish.event.HeadDragonPacket;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;

public class SquishFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        SquishModelLayers.register((layer, model) -> EntityModelLayerRegistry.registerModelLayer(layer, model::get));
        SquishRenderers.register(EntityRendererRegistry::register);
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerEntityRenderer player) helper.register(new HeadDragonFeatureRenderer(player, context));
        });
        BlockRenderLayerMap.INSTANCE.putBlock(SquishBlocks.MELTED_SUGAR_BLOCK, RenderLayer.getTranslucent());

        ClientPlayNetworking.registerGlobalReceiver(HeadDragonPacket.ID, (client, handler, buf, sender) -> {
            HeadDragonPacket packet = new HeadDragonPacket(buf);
            client.execute(() -> HeadDragons.update(packet));
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(HeadDragons::clear));
        ItemTooltipCallback.EVENT.register((stack, context, lines) -> SquishClient.styleTooltip(stack, lines));
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) ->
                ScreenEvents.afterRender(screen).register((current, context, mouseX, mouseY, delta) -> SquishClient.drawBadge(current, context)));
    }
}
//?}
