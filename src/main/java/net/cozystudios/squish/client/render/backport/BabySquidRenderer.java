package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabySquidModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BabySquidRenderer<T extends SquidEntity> extends BabyMobRenderer<T, BabySquidModel<T>> {

    public BabySquidRenderer(EntityRendererFactory.Context context, float shadow, String texture) {
        super(context, new BabySquidModel<>(BabySquidModel.getTexturedModelData().createModel()), shadow, texture);
    }

    @Override
    protected void rotate(T squid, MatrixStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        matrices.translate(0.0F, 0.25F, 0.0F);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Y, 180.0F - bodyYaw);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, MathHelper.lerp(tickDelta, squid.prevTiltAngle, squid.tiltAngle));
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Y, MathHelper.lerp(tickDelta, squid.prevRollAngle, squid.rollAngle));
        matrices.translate(0.0F, -0.6F, 0.0F);
    }
}
