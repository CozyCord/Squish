package net.cozystudios.squish.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

import java.util.function.Function;

public class SquishMobRenderer<T extends Mob, M extends SquishModel<T>>
        //? if >=1.21.2 {
        /*extends MobRenderer<T, SquishRenderState<T>, M> {
        *///?} else {
        extends MobRenderer<T, M> {
        //?}

    private final Function<T, ResourceLocation> texture;

    public SquishMobRenderer(EntityRendererProvider.Context context, M model, float shadow, Function<T, ResourceLocation> texture) {
        super(context, model, shadow);
        this.texture = texture;
    }

    public SquishMobRenderer(EntityRendererProvider.Context context, M model, float shadow, ResourceLocation texture) {
        this(context, model, shadow, entity -> texture);
    }

    public SquishMobRenderer<T, M> with(Function<SquishMobRenderer<T, M>, SquishLayer<T, M>> layer) {
        this.addLayer(layer.apply(this));
        return this;
    }

    protected void rotate(T entity, PoseStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
    }

    //? if >=1.21.2 {
    /*@Override
    public ResourceLocation getTextureLocation(SquishRenderState<T> state) {
        return this.texture.apply(state.entity);
    }

    @Override
    public SquishRenderState<T> createRenderState() {
        return new SquishRenderState<>();
    }

    @Override
    public void extractRenderState(T entity, SquishRenderState<T> state, float tickDelta) {
        super.extractRenderState(entity, state, tickDelta);
        state.entity = entity;
        state.tickDelta = tickDelta;
    }

    @Override
    protected void setupRotations(SquishRenderState<T> state, PoseStack matrices, float bodyYaw, float scale) {
        this.rotate(state.entity, matrices, bodyYaw, state.tickDelta, () -> super.setupRotations(state, matrices, bodyYaw, scale));
    }
    *///?} else {
    @Override
    public ResourceLocation getTextureLocation(T entity) {
        return this.texture.apply(entity);
    }

    @Override
    protected void setupRotations(T entity, PoseStack matrices, float age, float bodyYaw, float tickDelta, float scale) {
        this.rotate(entity, matrices, bodyYaw, tickDelta, () -> super.setupRotations(entity, matrices, age, bodyYaw, tickDelta, scale));
    }
    //?}
}
