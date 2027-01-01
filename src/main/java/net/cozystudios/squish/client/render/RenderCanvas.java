package net.cozystudios.squish.client.render;

import net.cozystudios.squish.client.model.SquishModel;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;

import java.util.function.Consumer;

public final class RenderCanvas<T extends LivingEntity> {

    public final MatrixStack matrices;
    public final int light;
    public final int hurtOverlay;
    public final float age;
    public final float tickDelta;

    public final VertexConsumerProvider buffers;
    private final Consumer<SquishModel<T>> poser;

    public RenderCanvas(MatrixStack matrices, VertexConsumerProvider buffers, int light, int hurtOverlay, float age, float tickDelta, Consumer<SquishModel<T>> poser) {
        this.matrices = matrices;
        this.buffers = buffers;
        this.light = light;
        this.hurtOverlay = hurtOverlay;
        this.age = age;
        this.tickDelta = tickDelta;
        this.poser = poser;
    }

    public void model(SquishModel<T> model, RenderLayer type, int overlay, int color) {
        model.render(this.matrices, this.buffers.getBuffer(type), this.light, overlay,
                (color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, (color >>> 24) / 255.0F);
    }

    public void pose(SquishModel<T> model) {
        this.poser.accept(model);
    }

    public void item(T entity, ItemStack stack, ModelTransformationMode display) {
        HeldItemRenderer items = MinecraftClient.getInstance().gameRenderer.firstPersonRenderer;

        items.renderItem(entity, stack, display, display == ModelTransformationMode.THIRD_PERSON_LEFT_HAND, this.matrices, this.buffers, this.light);
    }

    public void part(ModelPart part, RenderLayer type) {
        part.render(this.matrices, this.buffers.getBuffer(type), this.light, this.hurtOverlay);
    }

    public static void turn(MatrixStack matrices, RotationAxis axis, float degrees) {
        matrices.multiply(axis.rotationDegrees(degrees));
    }
}
