package net.cozystudios.squish.loader.fabric;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.event.EntityInteractHandler;
import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.event.HeadDragonPayload;
import net.cozystudios.squish.event.PlayerJoinHandler;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.item.ExplosiveCandyItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
//? if >=26.1 {
/*import net.cozystudios.squish.util.GoldenDandelion;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
*///?}

public class SquishFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        Squish.registerAll();
        SquishEntities.registerAttributes(FabricDefaultAttributeRegistry::register);
        //? if >=26.1 {
        /*GoldenDandelion.replaceBlocks();
        GoldenDandelion.replaceItem();
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
            GoldenDandelion.hide(output.getDisplayStacks());
            GoldenDandelion.hide(output.getSearchTabStacks());
        });
        PayloadTypeRegistry.clientboundPlay().register(HeadDragonPayload.TYPE, HeadDragonPayload.CODEC);
        *///?} else {
        PayloadTypeRegistry.playS2C().register(HeadDragonPayload.TYPE, HeadDragonPayload.CODEC);
        //?}

        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) ->
                EntityInteractHandler.handleInteraction(player, hand, entity) ? InteractionResult.SUCCESS : InteractionResult.PASS);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> PlayerJoinHandler.handleJoin(handler.getPlayer(), server));
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> HeadDragonHandler.send(newPlayer, newPlayer));
        EntityTrackingEvents.START_TRACKING.register((entity, viewer) -> {
            if (entity instanceof ServerPlayer player) HeadDragonHandler.send(viewer, player);
        });
        ServerTickEvents.END_SERVER_TICK.register(Squish::onServerTick);
        ServerLifecycleEvents.SERVER_STOPPED.register(ExplosiveCandyItem::clearExplosions);
    }
}
