package net.cozystudios.squish.client.render;

import net.cozystudios.squish.client.render.entity.*;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.minecraft.client.render.entity.EmptyEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;

public final class SquishRenderers {

    private SquishRenderers() {}

    public static void register(Registrar renderers) {
        renderers.register(SquishEntities.SQUISH_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.EXPLOSIVE_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.POPPY_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.ENDER_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.SKELLY_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.SCULK_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.DRAGON_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.WITHER_ESSENCE, FlyingItemEntityRenderer::new);
        renderers.register(SquishEntities.BABY_CREEPER, SquishBabyCreeperRenderer::new);
        renderers.register(SquishEntities.BABY_IRON_GOLEM, SquishBabyIronGolemRenderer::new);
        renderers.register(SquishEntities.BABY_ENDERMAN, SquishBabyEndermanRenderer::new);
        renderers.register(SquishEntities.BABY_SKELETON, SquishBabySkeletonRenderer::new);
        renderers.register(SquishEntities.BABY_WARDEN, SquishBabyWardenRenderer::new);
        renderers.register(SquishEntities.BABY_ENDER_DRAGON, SquishBabyEnderDragonRenderer::new);
        renderers.register(SquishEntities.BABY_WITHER, SquishBabyWitherRenderer::new);
        renderers.register(SquishEntities.BABY_WITHER_SKULL, BabyWitherSkullRenderer::new);
        renderers.register(SquishEntities.DRAGON_BREATH_CLOUD, EmptyEntityRenderer::new);
    }

    @FunctionalInterface
    public interface Registrar {
        <T extends Entity> void register(EntityType<? extends T> type, EntityRendererFactory<T> renderer);
    }
}
