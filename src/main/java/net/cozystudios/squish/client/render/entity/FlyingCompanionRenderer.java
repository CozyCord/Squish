package net.cozystudios.squish.client.render.entity;

import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.feature.EyesFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public abstract class FlyingCompanionRenderer<T extends FlyingCompanionEntity, M extends EntityModel<T>> extends MobEntityRenderer<T, M> {

    private final Identifier texture;
    private final double pivot;

    protected FlyingCompanionRenderer(EntityRendererFactory.Context context, M model, Identifier texture, RenderLayer eyes, double pivot) {
        super(context, model, 0.4f);
        this.texture = texture;
        this.pivot = pivot;
        this.addFeature(new EyesFeatureRenderer<>(this) {
            @Override
            public RenderLayer getEyesTexture() {
                return eyes;
            }
        });
    }

    @Override
    protected void setupTransforms(T entity, MatrixStack matrices, float animationProgress, float bodyYaw, float tickDelta) {
        super.setupTransforms(entity, matrices, animationProgress, bodyYaw, tickDelta);
        float pitch = entity.getFlightPitch(tickDelta) * entity.getGlideProgress(tickDelta);
        if (pitch == 0.0f) return;
        matrices.translate(0.0, this.pivot, 0.0);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-pitch));
        matrices.translate(0.0, -this.pivot, 0.0);
    }

    @Override
    public Identifier getTexture(T entity) {
        return this.texture;
    }
}
