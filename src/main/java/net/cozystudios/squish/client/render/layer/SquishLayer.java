package net.cozystudios.squish.client.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.Mob;
//? if <26.2 {
import net.minecraft.client.renderer.MultiBufferSource;
//?}
//? if >=1.21.2 {
/*import net.cozystudios.squish.client.render.SquishRenderState;
*///?}
//? if >=1.21.9 {
/*import net.minecraft.client.renderer.SubmitNodeCollector;
*///?}

public abstract class SquishLayer<T extends Mob, M extends SquishModel<T>>
        //? if >=1.21.2 {
        /*extends RenderLayer<SquishRenderState<T>, M> {
        *///?} else {
        extends RenderLayer<T, M> {
        //?}

    protected SquishLayer(SquishMobRenderer<T, M> renderer) {
        super(renderer);
    }

    protected abstract void draw(T entity, RenderCanvas<T> canvas);

    //? if >=1.21.9 {
    /*@Override
    public void submit(PoseStack matrices, SubmitNodeCollector collector, int light, SquishRenderState<T> state, float headYaw, float headPitch) {
        this.draw(state.entity, new RenderCanvas<>(matrices, collector, state, light, LivingEntityRenderer.getOverlayCoords(state, 0.0F)));
    }
    *///?} elif >=1.21.2 {
    /*@Override
    public void render(PoseStack matrices, MultiBufferSource buffers, int light, SquishRenderState<T> state, float headYaw, float headPitch) {
        this.draw(state.entity, new RenderCanvas<>(matrices, buffers, light, LivingEntityRenderer.getOverlayCoords(state, 0.0F), state.ageInTicks, state.tickDelta, model -> model.setupAnim(state)));
    }
    *///?} else {
    @Override
    public void render(PoseStack matrices, MultiBufferSource buffers, int light, T entity,
                       float limbSwing, float limbSwingAmount, float tickDelta, float age, float headYaw, float headPitch) {
        this.draw(entity, new RenderCanvas<>(matrices, buffers, light, LivingEntityRenderer.getOverlayCoords(entity, 0.0F), age, tickDelta, model -> {
            model.prepareMobModel(entity, limbSwing, limbSwingAmount, tickDelta);
            model.setupAnim(entity, limbSwing, limbSwingAmount, age, headYaw, headPitch);
        }));
    }
    //?}
}
