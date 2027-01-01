package net.cozystudios.squish.client.render;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class SquishMobRenderer<T extends MobEntity, M extends SquishModel<T>> extends MobEntityRenderer<T, M> {

    private final Function<T, Identifier> texture;

    public SquishMobRenderer(EntityRendererFactory.Context context, M model, float shadow, Function<T, Identifier> texture) {
        super(context, model, shadow);
        this.texture = texture;
    }

    public SquishMobRenderer(EntityRendererFactory.Context context, M model, float shadow, Identifier texture) {
        this(context, model, shadow, entity -> texture);
    }

    public SquishMobRenderer<T, M> with(Function<SquishMobRenderer<T, M>, SquishLayer<T, M>> layer) {
        this.addFeature(layer.apply(this));
        return this;
    }

    protected void rotate(T entity, MatrixStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
    }

    @Override
    public Identifier getTexture(T entity) {
        return this.texture.apply(entity);
    }

    @Override
    protected void setupTransforms(T entity, MatrixStack matrices, float age, float bodyYaw, float tickDelta) {
        this.rotate(entity, matrices, bodyYaw, tickDelta, () -> super.setupTransforms(entity, matrices, age, bodyYaw, tickDelta));
    }
}
