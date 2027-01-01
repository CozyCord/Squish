package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyFelineModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BabyCatRenderer extends BabyMobRenderer<CatEntity, BabyFelineModel<CatEntity>> {

    public BabyCatRenderer(EntityRendererFactory.Context context, BabyFelineModel<CatEntity> model, float shadow) {
        super(context, model, shadow, BackportTextures::cat);
    }

    @Override
    protected void rotate(CatEntity cat, MatrixStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        float lying = cat.getSleepAnimation(tickDelta);
        if (lying <= 0.0F) return;
        matrices.translate(0.4F * lying, 0.15F * lying, 0.1F * lying);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Z, MathHelper.lerpAngleDegrees(lying, 0.0F, 90.0F));
        Box nearby = new Box(cat.getBlockPos()).expand(2.0, 2.0, 2.0);
        for (PlayerEntity player : cat.method_48926().getNonSpectatingEntities(PlayerEntity.class, nearby)) {
            if (!player.isSleeping()) continue;
            matrices.translate(0.15F * lying, 0.0F, 0.0F);
            break;
        }
    }
}
