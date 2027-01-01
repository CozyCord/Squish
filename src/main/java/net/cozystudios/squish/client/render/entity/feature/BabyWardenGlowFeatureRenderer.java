package net.cozystudios.squish.client.render.entity.feature;

import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.cozystudios.squish.client.model.baby.BabyWardenModel;
import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class BabyWardenGlowFeatureRenderer extends FeatureRenderer<BabyWardenEntity, BabyWardenModel> {

    private static final Identifier GLOW = SquishId.of("squish", "textures/entity/baby/baby_warden_glow.png");
    private static final Identifier HEART = SquishId.of("squish", "textures/entity/baby/baby_warden_heart.png");
    private static final float PULSE_TICKS = 60.0f;
    private static final float DIMMEST = 0.12f;

    public BabyWardenGlowFeatureRenderer(FeatureRendererContext<BabyWardenEntity, BabyWardenModel> context) {
        super(context);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, BabyWardenEntity entity,
                       float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        if (entity.isInvisible()) return;

        float wave = 0.5f - 0.5f * MathHelper.cos(animationProgress / PULSE_TICKS * MathHelper.TAU);
        wave = Math.max(wave, BabyAnimUtil.hold(entity.getBoomTime(tickDelta), 0.0f, 1.0f, 2.4f, 2.95f));
        this.renderLayer(matrices, vertexConsumers, light, entity, GLOW, 1.0f);
        this.renderLayer(matrices, vertexConsumers, light, entity, HEART, MathHelper.lerp(wave, DIMMEST, 1.0f));
    }

    private void renderLayer(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, BabyWardenEntity entity, Identifier texture, float alpha) {
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucentEmissive(texture));
        int overlay = LivingEntityRenderer.getOverlay(entity, 0.0f);

        //? if <=1.20.4 {
        this.getContextModel().render(matrices, consumer, light, overlay, 1.0f, 1.0f, 1.0f, alpha);
        //?} else {
        /*this.getContextModel().render(matrices, consumer, light, overlay, (int) (alpha * 255.0f) << 24 | 0xFFFFFF);
        *///?}
    }
}
