package net.cozystudios.squish.client.render.entity.feature;

import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.model.baby.BabyEnderDragonModel;
import net.cozystudios.squish.client.render.entity.SquishBabyEnderDragonRenderer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;

public class HeadDragonFeatureRenderer extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {

    private static final float SCALE = 0.75f;
    private static final float GROUND = 1.5f;
    private static final float HEAD_TOP = 0.5f;
    private static final float HELMET_HEIGHT = 0.0625f;

    private final BabyEnderDragonModel dragon;

    public HeadDragonFeatureRenderer(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context,
                                     EntityRendererFactory.Context rendererContext) {
        super(context);
        this.dragon = new BabyEnderDragonModel(rendererContext.getPart(SquishModelLayers.BABY_ENDER_DRAGON));
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, AbstractClientPlayerEntity player,
                       float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        if (player.isInvisible() || !HeadDragons.isCarrying(player)) return;

        matrices.push();
        this.getContextModel().head.rotate(matrices);
        float top = HEAD_TOP + (player.getEquippedStack(EquipmentSlot.HEAD).isEmpty() ? 0.0f : HELMET_HEIGHT);
        matrices.translate(0.0f, -top - GROUND * SCALE, 0.0f);
        matrices.scale(SCALE, SCALE, SCALE);

        this.dragon.poseOnHead(animationProgress);
        this.dragon.render(matrices, vertexConsumers.getBuffer(this.dragon.getLayer(SquishBabyEnderDragonRenderer.TEXTURE)),
                light, OverlayTexture.DEFAULT_UV, 1.0f, 1.0f, 1.0f, 1.0f);
        this.dragon.render(matrices, vertexConsumers.getBuffer(SquishBabyEnderDragonRenderer.EYES),
                light, OverlayTexture.DEFAULT_UV, 1.0f, 1.0f, 1.0f, 1.0f);
        matrices.pop();
    }
}
