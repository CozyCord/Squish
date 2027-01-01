package net.cozystudios.squish.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.SquishModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
//? if <26.1 {
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
//?}
//? if >=1.21.9 {
/*import net.minecraft.client.renderer.SubmitNodeCollector;
*///?}
//? if <1.21.9 {

import java.util.function.Consumer;
//?}

public final class RenderCanvas<T extends LivingEntity> {

    public final PoseStack matrices;
    public final int light;
    public final int hurtOverlay;
    public final float age;
    public final float tickDelta;
    //? if >=1.21.9 {
    /*private final SubmitNodeCollector collector;
    private final SquishRenderState<T> state;
    private int order;

    public RenderCanvas(PoseStack matrices, SubmitNodeCollector collector, SquishRenderState<T> state, int light, int hurtOverlay) {
        this.matrices = matrices;
        this.collector = collector;
        this.state = state;
        this.light = light;
        this.hurtOverlay = hurtOverlay;
        this.age = state.ageInTicks;
        this.tickDelta = state.tickDelta;
    }
    *///?} else {
    public final MultiBufferSource buffers;
    private final Consumer<SquishModel<T>> poser;

    public RenderCanvas(PoseStack matrices, MultiBufferSource buffers, int light, int hurtOverlay, float age, float tickDelta, Consumer<SquishModel<T>> poser) {
        this.matrices = matrices;
        this.buffers = buffers;
        this.light = light;
        this.hurtOverlay = hurtOverlay;
        this.age = age;
        this.tickDelta = tickDelta;
        this.poser = poser;
    }
    //?}

    public void model(SquishModel<T> model, RenderType type, int overlay, int color) {
        //? if >=26.3 {
        /*this.collector.order(++this.order).submitModel(model, this.state, this.matrices, type, this.light, overlay, color, null, this.state.outlineColor);
        *///?} elif >=1.21.9 {
        /*this.collector.order(++this.order).submitModel(model, this.state, this.matrices, type, this.light, overlay, color, null, this.state.outlineColor, null);
        *///?} else {
        model.renderToBuffer(this.matrices, this.buffers.getBuffer(type), this.light, overlay, color);
        //?}
    }

    //? if <26.1 {
    public void pose(SquishModel<T> model) {
        //? if <1.21.9 {
        this.poser.accept(model);
        //?}
    }

    public void item(T entity, ItemStack stack, ItemDisplayContext display) {
        ItemInHandRenderer items = Minecraft.getInstance().gameRenderer.itemInHandRenderer;
        //? if >=1.21.9 {
        /*items.renderItem(entity, stack, display, this.matrices, this.collector, this.light);
        *///?} elif >=1.21.5 {
        /*items.renderItem(entity, stack, display, this.matrices, this.buffers, this.light);
        *///?} else {
        items.renderItem(entity, stack, display, display == ItemDisplayContext.THIRD_PERSON_LEFT_HAND, this.matrices, this.buffers, this.light);
        //?}
    }
    //?}

    public void part(ModelPart part, RenderType type) {
        //? if >=26.3 {
        /*this.collector.submitModelPart(part, this.matrices, type, this.light, this.hurtOverlay, null, -1, this.state.outlineColor);
        *///?} elif >=26.2 {
        /*this.collector.submitModelPart(part, this.matrices, type, this.light, this.hurtOverlay, null, -1, null, this.state.outlineColor);
        *///?} elif >=1.21.9 {
        /*this.collector.submitModelPart(part, this.matrices, type, this.light, this.hurtOverlay, null, false, false, -1, null, this.state.outlineColor);
        *///?} else {
        part.render(this.matrices, this.buffers.getBuffer(type), this.light, this.hurtOverlay);
        //?}
    }

    public void block(BlockSprite block) {
        //? if >=1.21.9 {
        /*block.draw(this.matrices, this.collector, this.light, OverlayTexture.NO_OVERLAY, this.state.outlineColor);
        *///?} else {
        block.draw(this.matrices, this.buffers, this.light, OverlayTexture.NO_OVERLAY);
        //?}
    }

    public static void turn(PoseStack matrices, Axis axis, float degrees) {
        //? if >=26.3 {
        /*matrices.rotateDegrees(axis, degrees);
        *///?} else {
        matrices.mulPose(axis.rotationDegrees(degrees));
        //?}
    }
}
