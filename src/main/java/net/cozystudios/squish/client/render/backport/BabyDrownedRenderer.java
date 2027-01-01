package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyDrownedModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BabyDrownedRenderer extends BabyMobRenderer<DrownedEntity, BabyDrownedModel> {

    public BabyDrownedRenderer(EntityRendererFactory.Context context, BabyDrownedModel model, float shadow) {
        super(context, model, shadow, "zombie/drowned_baby");
    }

    @Override
    protected void rotate(DrownedEntity drowned, MatrixStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        float swimming = drowned.getLeaningPitch(tickDelta);
        if (swimming <= 0.0F) return;
        float middle = drowned.getHeight() / 2.0F / drowned.getScaleFactor();
        matrices.translate(0.0F, middle, 0.0F);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, swimming * (-10.0F - MathHelper.lerp(tickDelta, drowned.prevPitch, drowned.getPitch())));
        matrices.translate(0.0F, -middle, 0.0F);
    }
}
