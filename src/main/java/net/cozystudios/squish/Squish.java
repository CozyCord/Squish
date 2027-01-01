package net.cozystudios.squish;

import net.cozystudios.squish.event.BossRewardHandler;
import net.cozystudios.squish.event.CompanionTravelHandler;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.block.entity.SquishBlockEntities;
import net.cozystudios.squish.registry.effect.SquishEffects;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.registry.item.ExplosiveCandyItem;
import net.cozystudios.squish.registry.item.SquishItemGroup;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.sound.SquishSounds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.LinkedHashMap;
import java.util.Map;

public final class Squish {

    public static final String MOD_ID = "squish";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final Map<ResourceKey<? extends Registry<?>>, Runnable> CONTENT = new LinkedHashMap<>();

    static {
        CONTENT.put(Registries.SOUND_EVENT, SquishSounds::register);
        CONTENT.put(Registries.MOB_EFFECT, SquishEffects::register);
        CONTENT.put(Registries.BLOCK, SquishBlocks::register);
        CONTENT.put(Registries.ENTITY_TYPE, SquishEntities::register);
        CONTENT.put(Registries.ITEM, SquishItems::register);
        CONTENT.put(Registries.BLOCK_ENTITY_TYPE, SquishBlockEntities::register);
        CONTENT.put(Registries.CREATIVE_MODE_TAB, SquishItemGroup::register);
    }

    private Squish() {}

    public static void registerAll() {
        CONTENT.values().forEach(Runnable::run);
    }

    public static void register(ResourceKey<? extends Registry<?>> registry) {
        Runnable content = CONTENT.get(registry);
        if (content != null) content.run();
    }

    public static void onServerTick(MinecraftServer server) {
        BossRewardHandler.tick(server);
        CompanionTravelHandler.tick(server);
        ExplosiveCandyItem.tickExplosions(server);
    }
}
