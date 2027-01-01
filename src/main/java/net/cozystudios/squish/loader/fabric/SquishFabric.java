//? if fabric {
package net.cozystudios.squish.loader.fabric;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.event.EntityInteractHandler;
import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.event.PlayerJoinHandler;
import net.cozystudios.squish.event.SugarRushScaleHandler;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.item.ExplosiveCandyItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.networking.v1.EntityTrackingEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;

public class SquishFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        Squish.registerAll();
        SquishEntities.registerAttributes(FabricDefaultAttributeRegistry::register);
        SugarRushScaleHandler.register();

        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) ->
                EntityInteractHandler.handleInteraction(player, hand, entity) ? ActionResult.SUCCESS : ActionResult.PASS);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> PlayerJoinHandler.handleJoin(handler.getPlayer(), server));
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> HeadDragonHandler.send(newPlayer, newPlayer));
        EntityTrackingEvents.START_TRACKING.register((entity, viewer) -> {
            if (entity instanceof ServerPlayerEntity player) HeadDragonHandler.send(viewer, player);
        });
        ServerTickEvents.END_SERVER_TICK.register(Squish::onServerTick);
        ServerLifecycleEvents.SERVER_STOPPED.register(ExplosiveCandyItem::clearExplosions);
    }
}
//?}
