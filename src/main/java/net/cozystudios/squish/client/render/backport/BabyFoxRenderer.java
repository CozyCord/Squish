package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyFoxModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.FoxEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BabyFoxRenderer extends BabyMobRenderer<FoxEntity, BabyFoxModel> {

    public BabyFoxRenderer(EntityRendererFactory.Context context, BabyFoxModel model, float shadow) {
        super(context, model, shadow, BackportTextures::fox);
    }

    @Override
    protected void rotate(FoxEntity fox, MatrixStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        if (fox.isChasing() || fox.isWalking()) RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, -MathHelper.lerp(tickDelta, fox.prevPitch, fox.getPitch()));
    }
}
