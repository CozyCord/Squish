package net.cozystudios.squish.client.render.layer;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;

public abstract class SquishLayer<T extends MobEntity, M extends SquishModel<T>>
        extends FeatureRenderer<T, M> {

    protected SquishLayer(SquishMobRenderer<T, M> renderer) {
        super(renderer);
    }

    protected abstract void draw(T entity, RenderCanvas<T> canvas);

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider buffers, int light, T entity,
                       float limbSwing, float limbSwingAmount, float tickDelta, float age, float headYaw, float headPitch) {
        this.draw(entity, new RenderCanvas<>(matrices, buffers, light, LivingEntityRenderer.getOverlay(entity, 0.0F), age, tickDelta, model -> {
            model.animateModel(entity, limbSwing, limbSwingAmount, tickDelta);
            model.setAngles(entity, limbSwing, limbSwingAmount, age, headYaw, headPitch);
        }));
    }
}
