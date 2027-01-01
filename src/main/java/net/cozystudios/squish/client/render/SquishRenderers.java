package net.cozystudios.squish.client.render;

import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.cozystudios.squish.client.model.baby.BabyCreeperModel;
import net.cozystudios.squish.client.model.baby.BabyEnderDragonModel;
import net.cozystudios.squish.client.model.baby.BabyEndermanModel;
import net.cozystudios.squish.client.model.baby.BabyIronGolemModel;
import net.cozystudios.squish.client.model.baby.BabySkeletonModel;
import net.cozystudios.squish.client.model.baby.BabyWardenModel;
import net.cozystudios.squish.client.model.baby.BabyWitherModel;
import net.cozystudios.squish.client.render.layer.OverlayLayer;
import net.cozystudios.squish.client.render.layer.PoppyLayer;
import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public final class SquishRenderers {

    public static final ResourceLocation DRAGON = BabyTextures.baby("baby_ender_dragon");
    public static final RenderType DRAGON_EYES = SquishRenderTypes.eyes(BabyTextures.baby("baby_ender_dragon_glow"));
    public static final ResourceLocation WITHER = BabyTextures.baby("baby_wither");
    private static final RenderType WITHER_EYES = SquishRenderTypes.eyes(BabyTextures.baby("baby_wither_glow"));
    private static final RenderType ENDERMAN_EYES = SquishRenderTypes.eyes(BabyTextures.baby("baby_enderman_eyes"));
    private static final RenderType WARDEN_GLOW = SquishRenderTypes.emissive(BabyTextures.baby("baby_warden_glow"));
    private static final RenderType WARDEN_HEART = SquishRenderTypes.emissive(BabyTextures.baby("baby_warden_heart"));
    private static final float PULSE_TICKS = 60.0F;
    private static final float DIMMEST = 0.12F;

    private SquishRenderers() {}

    public static void register(Registrar renderers) {
        renderers.register(SquishEntities.SQUISH_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.EXPLOSIVE_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.POPPY_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.ENDER_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.SKELLY_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.SCULK_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.DRAGON_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.WITHER_ESSENCE, ThrownItemRenderer::new);
        renderers.register(SquishEntities.DRAGON_BREATH_CLOUD, NoopRenderer::new);
        renderers.register(SquishEntities.BABY_WITHER_SKULL, BabyWitherSkullRenderer::new);

        renderers.register(SquishEntities.BABY_CREEPER, context -> new SquishMobRenderer<>(context,
                new BabyCreeperModel(context.bakeLayer(SquishModelLayers.BABY_CREEPER)), 0.125F, BabyTextures.baby("creeper")));
        renderers.register(SquishEntities.BABY_SKELETON, context -> new SquishMobRenderer<>(context,
                new BabySkeletonModel(context.bakeLayer(SquishModelLayers.BABY_SKELETON)), 0.15F, BabyTextures.baby("baby_skeleton")));
        renderers.register(SquishEntities.BABY_IRON_GOLEM, context -> new SquishMobRenderer<>(context,
                new BabyIronGolemModel(context.bakeLayer(SquishModelLayers.BABY_IRON_GOLEM)), 0.15F, BabyTextures.baby("iron_golem"))
                .with(renderer -> new PoppyLayer(renderer, context)));
        renderers.register(SquishEntities.BABY_ENDERMAN, context -> new SquishMobRenderer<>(context,
                new BabyEndermanModel(context.bakeLayer(SquishModelLayers.BABY_ENDERMAN)), 0.15F, BabyTextures.baby("baby_enderman"))
                .with(renderer -> OverlayLayer.eyes(renderer, ENDERMAN_EYES)));
        renderers.register(SquishEntities.BABY_WARDEN, context -> new SquishMobRenderer<>(context,
                new BabyWardenModel(context.bakeLayer(SquishModelLayers.BABY_WARDEN)), 0.2F, BabyTextures.baby("baby_warden"))
                .with(renderer -> new OverlayLayer<>(renderer, warden -> WARDEN_GLOW, OverlayLayer.Tint.none()))
                .with(renderer -> new OverlayLayer<>(renderer, warden -> WARDEN_HEART, SquishRenderers::getHeartColor)));
        renderers.register(SquishEntities.BABY_ENDER_DRAGON, context -> new FlyingCompanionRenderer<>(context,
                new BabyEnderDragonModel(context.bakeLayer(SquishModelLayers.BABY_ENDER_DRAGON)), DRAGON, DRAGON_EYES, 0.45));
        renderers.register(SquishEntities.BABY_WITHER, context -> new FlyingCompanionRenderer<>(context,
                new BabyWitherModel(context.bakeLayer(SquishModelLayers.BABY_WITHER)), WITHER, WITHER_EYES, 0.6));
    }

    private static int getHeartColor(BabyWardenEntity warden, float age, float tickDelta) {
        float wave = 0.5F - 0.5F * Mth.cos(age / PULSE_TICKS * Mth.TWO_PI);
        wave = Math.max(wave, BabyAnimUtil.hold(warden.getBoomTime(tickDelta), 0.0F, 1.0F, 2.4F, 2.95F));
        return (int) (Mth.lerp(wave, DIMMEST, 1.0F) * 255.0F) << 24 | 0xFFFFFF;
    }

    @FunctionalInterface
    public interface Registrar {
        <T extends Entity> void register(EntityType<? extends T> type, EntityRendererProvider<T> renderer);
    }
}
