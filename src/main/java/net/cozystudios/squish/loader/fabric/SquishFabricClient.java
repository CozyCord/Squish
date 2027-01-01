package net.cozystudios.squish.loader.fabric;

import net.cozystudios.squish.SquishClient;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.client.SugarRushSparkles;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.render.SquishRenderers;
import net.cozystudios.squish.client.render.layer.HeadDragonLayer;
import net.cozystudios.squish.event.HeadDragonPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.renderer.RenderType;
//? if <26.1 {
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
//?} else {
/*import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
*///?}
//? if >=1.21.6 && <26.1 {
/*import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
*///?} elif <1.21.6 {
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
//?}
//? if >=1.21.6 {
/*import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
*///?}
//? if <1.21.9 {
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
//?} else {
/*import net.minecraft.client.renderer.entity.player.AvatarRenderer;
*///?}
//? if >=26.4 {
/*import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
*///?} else {
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
//?}

public class SquishFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        SquishModelLayers.register((layer, model) -> EntityModelLayerRegistry.registerModelLayer(layer, model::get));
        //? if >=26.4 {
        /*SquishRenderers.register(SquishFabricClient::registerRenderer);
        *///?} else {
        SquishRenderers.register(EntityRendererRegistry::register);
        //?}
        //? if >=26.1 {
        /*LivingEntityRenderLayerRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof AvatarRenderer<?> player) helper.register(new HeadDragonLayer(player, context));
        });
        *///?} elif >=1.21.9 {
        /*LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof AvatarRenderer<?> player) helper.register(new HeadDragonLayer(player, context));
        });
        *///?} else {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) -> {
            if (renderer instanceof PlayerRenderer player) helper.register(new HeadDragonLayer(player, context));
        });
        //?}
        //? if >=1.21.6 && <26.1 {
        /*BlockRenderLayerMap.putBlock(SquishBlocks.MELTED_SUGAR_BLOCK, ChunkSectionLayer.TRANSLUCENT);
        *///?} elif <1.21.6 {
        BlockRenderLayerMap.INSTANCE.putBlock(SquishBlocks.MELTED_SUGAR_BLOCK, RenderType.translucent());
        //?}

        ClientPlayNetworking.registerGlobalReceiver(HeadDragonPayload.TYPE, (payload, context) ->
                context.client().execute(() -> HeadDragons.update(payload)));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> client.execute(HeadDragons::clear));
        ClientTickEvents.END_CLIENT_TICK.register(SugarRushSparkles::tick);
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> SquishClient.styleTooltip(stack, lines));
    }
    //? if >=26.4 {

    /*private static <T extends Entity> void registerRenderer(EntityType<? extends T> type, EntityRendererProvider<T> renderer) {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, type, renderer);
    }
    *///?}
}
