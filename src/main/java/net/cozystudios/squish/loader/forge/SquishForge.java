//? if forge {
/*package net.cozystudios.squish.loader.forge;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.event.EntityInteractHandler;
import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.event.HeadDragonPacket;
import net.cozystudios.squish.event.PlayerJoinHandler;
import net.cozystudios.squish.event.SugarRushScaleHandler;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.item.ExplosiveCandyItem;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.registries.RegisterEvent;

import java.util.Optional;

@Mod(Squish.MOD_ID)
public final class SquishForge {

    private static final String PROTOCOL = "1";

    public static final SimpleChannel CHANNEL = NetworkRegistry.ChannelBuilder.named(SquishId.of("main"))
            .networkProtocolVersion(() -> PROTOCOL)
            .clientAcceptedVersions(NetworkRegistry.acceptMissingOr(PROTOCOL))
            .serverAcceptedVersions(NetworkRegistry.acceptMissingOr(PROTOCOL))
            .simpleChannel();

    public SquishForge() {
        CHANNEL.registerMessage(0, HeadDragonPacket.class, HeadDragonPacket::write, HeadDragonPacket::new, (packet, context) -> {
            context.get().enqueueWork(() -> HeadDragons.update(packet));
            context.get().setPacketHandled(true);
        }, Optional.of(NetworkDirection.PLAY_TO_CLIENT));

        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener(SquishForge::register);
        modBus.addListener(SquishForge::registerAttributes);
        modBus.addListener(SquishForge::setup);

        MinecraftForge.EVENT_BUS.addListener(SquishForge::onInteract);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onJoin);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onRespawn);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onStartTracking);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onServerTick);
        MinecraftForge.EVENT_BUS.addListener(SquishForge::onServerStopped);

        if (FMLEnvironment.dist == Dist.CLIENT) SquishForgeClient.init(modBus);
    }

    private static void register(RegisterEvent event) {
        Squish.register(event.getRegistryKey());
    }

    private static void registerAttributes(EntityAttributeCreationEvent event) {
        SquishEntities.registerAttributes((type, attributes) -> event.put(type, attributes.build()));
    }

    private static void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(SugarRushScaleHandler::register);
    }

    private static void onInteract(PlayerInteractEvent.EntityInteractSpecific event) {
        if (!EntityInteractHandler.handleInteraction(event.getEntity(), event.getHand(), event.getTarget())) return;
        event.setCancellationResult(ActionResult.SUCCESS);
        event.setCanceled(true);
    }

    private static void onJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayerEntity player) PlayerJoinHandler.handleJoin(player, player.getServer());
    }

    private static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayerEntity player) HeadDragonHandler.send(player, player);
    }

    private static void onStartTracking(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayerEntity viewer && event.getTarget() instanceof ServerPlayerEntity player) {
            HeadDragonHandler.send(viewer, player);
        }
    }

    private static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) Squish.onServerTick(event.getServer());
    }

    private static void onServerStopped(ServerStoppedEvent event) {
        ExplosiveCandyItem.clearExplosions(event.getServer());
    }
}
*///?}
