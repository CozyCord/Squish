package net.cozystudios.squish.client.render.entity;

import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.registry.entity.BabyWitherSkullEntity;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BabyWitherSkullRenderer extends EntityRenderer<BabyWitherSkullEntity> {

    private static final Identifier BLUE_TEXTURE = new Identifier("textures/entity/wither/wither_invulnerable.png");
    private static final float SCALE = 0.55f;

    private final ModelPart skull;

    public BabyWitherSkullRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.skull = context.getPart(SquishModelLayers.BABY_WITHER).getChild("body").getChild("middle_head");
        this.skull.setPivot(0.0f, 0.0f, 0.0f);
    }

    @Override
    protected int getBlockLight(BabyWitherSkullEntity entity, BlockPos pos) {
        return 15;
    }

    @Override
    public void render(BabyWitherSkullEntity entity, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        matrices.translate(0.0f, entity.getHeight() / 2.0f, 0.0f);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - MathHelper.lerpAngleDegrees(tickDelta, entity.prevYaw, entity.getYaw())));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-MathHelper.lerp(tickDelta, entity.prevPitch, entity.getPitch())));
        matrices.scale(-SCALE, -SCALE, SCALE);
        matrices.translate(0.0f, 0.25f, 0.0f);
        this.skull.render(matrices, vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(this.getTexture(entity))), light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(BabyWitherSkullEntity entity) {
        return entity.isBlue() ? BLUE_TEXTURE : SquishBabyWitherRenderer.TEXTURE;
    }
}
