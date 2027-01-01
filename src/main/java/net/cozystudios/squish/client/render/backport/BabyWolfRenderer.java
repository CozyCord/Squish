package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyWolfModel;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.WolfEntity;

public class BabyWolfRenderer extends BabyMobRenderer<WolfEntity, BabyWolfModel> {

    public BabyWolfRenderer(EntityRendererFactory.Context context, BabyWolfModel model, float shadow) {
        super(context, model, shadow, BackportTextures::wolf);
    }

    @Override
    public void render(WolfEntity wolf, float yaw, float tickDelta, MatrixStack matrices, VertexConsumerProvider buffers, int light) {
        this.model.tintNextDraw(wolf.isFurWet() ? wolf.getFurWetBrightnessMultiplier(tickDelta) : 1.0F);
        super.render(wolf, yaw, tickDelta, matrices, buffers, light);
    }
}
