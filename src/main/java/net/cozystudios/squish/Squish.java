package net.cozystudios.squish;

import net.cozystudios.squish.event.BossRewardHandler;
import net.cozystudios.squish.event.CompanionTravelHandler;
import net.cozystudios.squish.event.SugarRushScaleHandler;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.block.entity.SquishBlockEntities;
import net.cozystudios.squish.registry.effect.SquishEffects;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.item.ExplosiveCandyItem;
import net.cozystudios.squish.registry.item.SquishItemGroup;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.sound.SquishSounds;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedHashMap;
import java.util.Map;

public final class Squish {

    public static final String MOD_ID = "squish";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final Map<RegistryKey<? extends Registry<?>>, Runnable> CONTENT = new LinkedHashMap<>();

    static {
        CONTENT.put(RegistryKeys.SOUND_EVENT, SquishSounds::register);
        CONTENT.put(RegistryKeys.STATUS_EFFECT, SquishEffects::register);
        CONTENT.put(RegistryKeys.BLOCK, SquishBlocks::register);
        CONTENT.put(RegistryKeys.ENTITY_TYPE, SquishEntities::register);
        CONTENT.put(RegistryKeys.ITEM, SquishItems::register);
        CONTENT.put(RegistryKeys.BLOCK_ENTITY_TYPE, SquishBlockEntities::register);
        CONTENT.put(RegistryKeys.ITEM_GROUP, SquishItemGroup::register);
    }

    private Squish() {}

    public static void registerAll() {
        CONTENT.values().forEach(Runnable::run);
    }

    public static void register(RegistryKey<? extends Registry<?>> registry) {
        Runnable content = CONTENT.get(registry);
        if (content != null) content.run();
    }

    public static void onServerTick(MinecraftServer server) {
        SugarRushScaleHandler.tick(server);
        BossRewardHandler.tick(server);
        CompanionTravelHandler.tick(server);
        ExplosiveCandyItem.tickExplosions(server);
    }
}
