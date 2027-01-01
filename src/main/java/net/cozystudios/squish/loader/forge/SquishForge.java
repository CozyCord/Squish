package net.cozystudios.squish.loader.forge;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.event.EntityInteractHandler;
import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.event.HeadDragonPayload;
import net.cozystudios.squish.event.PlayerJoinHandler;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.item.ExplosiveCandyItem;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.network.Channel;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.registries.RegisterEvent;
//? if <1.21.6 {
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
//?}
//? if >=1.21.6 && <26.1 {
/*import net.minecraftforge.eventbus.api.bus.BusGroup;
*///?}
//? if >=26.1 {
/*import net.cozystudios.squish.util.GoldenDandelion;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
*///?}

@Mod(Squish.MOD_ID)
public final class SquishForge {

    public static final Channel<CustomPacketPayload> CHANNEL = ChannelBuilder.named(SquishId.of("main"))
            .networkProtocolVersion(1)
            .optional()
            .payloadChannel()
            .play()
            .clientbound()
            .addMain(HeadDragonPayload.TYPE, HeadDragonPayload.CODEC, (payload, context) -> HeadDragons.update(payload))
            .build();

    //? if <1.21.2 {
    public SquishForge() {
        FMLJavaModLoadingContext context = FMLJavaModLoadingContext.get();
    //?} else {
    /*public SquishForge(FMLJavaModLoadingContext context) {
    *///?}
        //? if >=26.1 {
        /*RegisterEvent.getBus(context.getModBusGroup()).addListener(SquishForge::register);
        EntityAttributeCreationEvent.BUS.addListener(SquishForge::registerAttributes);
        BuildCreativeModeTabContentsEvent.BUS.addListener(SquishForge::hideDandelion);
        *///?} elif >=1.21.6 {
        /*BusGroup modBus = context.getModBusGroup();
        RegisterEvent.getBus(modBus).addListener(SquishForge::register);
        EntityAttributeCreationEvent.getBus(modBus).addListener(SquishForge::registerAttributes);
        *///?} else {
        IEventBus modBus = context.getModEventBus();
        modBus.addListener(SquishForge::register);
        modBus.addListener(SquishForge::registerAttributes);
        //?}

        //? if >=1.21.6 {
        /*PlayerInteractEvent.EntityInteractSpecific.BUS.addListener(SquishForge::onInteract);
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(SquishForge::onJoin);
        PlayerEvent.PlayerRespawnEvent.BUS.addListener(SquishForge::onRespawn);
        PlayerEvent.StartTracking.BUS.addListener(SquishForge::onStartTracking);
        TickEvent.ServerTickEvent.Post.BUS.addListener(SquishForge::onServerTick);
        ServerStoppedEvent.BUS.addListener(SquishForge::onServerStopped);
        *///?} else {
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onInteract);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onJoin);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onRespawn);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onStartTracking);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onServerTick);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onServerStopped);
        //?}

        if (FMLEnvironment.dist == Dist.CLIENT) SquishForgeClient.init(context);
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

    //? if >=26.1 {
    /*private static void hideDandelion(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) event.getEntries().remove(new ItemStack(Items.DANDELION));
    }

    *///?}
    //? if >=1.21.6 {
    /*private static boolean onInteract(PlayerInteractEvent.EntityInteractSpecific event) {
        if (!EntityInteractHandler.handleInteraction(event.getEntity(), event.getHand(), event.getTarget())) return false;
        event.setCancellationResult(InteractionResult.SUCCESS);
        return true;
    }
    *///?} else {
    private static void onInteract(PlayerInteractEvent.EntityInteractSpecific event) {
        if (!EntityInteractHandler.handleInteraction(event.getEntity(), event.getHand(), event.getTarget())) return;
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }
    //?}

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

    private static void onServerTick(TickEvent.ServerTickEvent.Post event) {
        //? if >=1.21.9 {
        /*Squish.onServerTick(event.server());
        *///?} else {
        Squish.onServerTick(event.getServer());
        //?}
    }

    private static void onServerStopped(ServerStoppedEvent event) {
        ExplosiveCandyItem.clearExplosions(event.getServer());
    }
}
