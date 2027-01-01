package net.cozystudios.squish.loader.neoforge;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.event.EntityInteractHandler;
import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.event.HeadDragonPayload;
import net.cozystudios.squish.event.PlayerJoinHandler;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.item.ExplosiveCandyItem;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
//? if >=26.1 {
/*import net.cozystudios.squish.util.GoldenDandelion;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
*///?}

@Mod(Squish.MOD_ID)
public final class SquishNeoForge {

    public SquishNeoForge(IEventBus modBus) {
        modBus.addListener(SquishNeoForge::register);
        modBus.addListener(SquishNeoForge::registerAttributes);
        modBus.addListener(SquishNeoForge::registerPayloads);
        //? if >=26.1 {
        /*modBus.addListener(SquishNeoForge::hideDandelion);
        *///?}

        NeoForge.EVENT_BUS.addListener(SquishNeoForge::onInteract);
        NeoForge.EVENT_BUS.addListener(SquishNeoForge::onJoin);
        NeoForge.EVENT_BUS.addListener(SquishNeoForge::onRespawn);
        NeoForge.EVENT_BUS.addListener(SquishNeoForge::onStartTracking);
        NeoForge.EVENT_BUS.addListener((ServerTickEvent.Post event) -> Squish.onServerTick(event.getServer()));
        NeoForge.EVENT_BUS.addListener((ServerStoppedEvent event) -> ExplosiveCandyItem.clearExplosions(event.getServer()));
    }

    private static void register(RegisterEvent event) {
        Squish.register(event.getRegistryKey());
        //? if >=26.1 {
        /*if (event.getRegistryKey() == Registries.BLOCK) GoldenDandelion.replaceBlocks();
        if (event.getRegistryKey() == Registries.ITEM) GoldenDandelion.replaceItem();
        *///?}
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        SquishEntities.registerAttributes((type, attributes) -> event.put(type, attributes.build()));
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").optional().playToClient(HeadDragonPayload.TYPE, HeadDragonPayload.CODEC,
                (payload, context) -> HeadDragons.update(payload));
    }

    //? if >=26.1 {
    /*private static void hideDandelion(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.remove(new ItemStack(Items.DANDELION), TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    *///?}
    //? if >=26.2 {
    /*private static void onInteract(PlayerInteractEvent.EntityInteract event) {
    *///?} else {
    private static void onInteract(PlayerInteractEvent.EntityInteractSpecific event) {
    //?}
        if (EntityInteractHandler.handleInteraction(event.getEntity(), event.getHand(), event.getTarget())) {
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
        }
    }

    private static void onJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            PlayerJoinHandler.handleJoin(player, GameCompat.getWorld(player).getServer());
        }
    }

    private static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) HeadDragonHandler.send(player, player);
    }

    private static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer viewer && event.getTarget() instanceof ServerPlayer player) {
            HeadDragonHandler.send(viewer, player);
        }
    }
}
