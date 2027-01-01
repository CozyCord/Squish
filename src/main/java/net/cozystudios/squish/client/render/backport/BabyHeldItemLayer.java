package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyHumanoidModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.RotationAxis;

public class BabyHeldItemLayer<T extends MobEntity, M extends BabyHumanoidModel<T>> extends SquishLayer<T, M> {

    public BabyHeldItemLayer(SquishMobRenderer<T, M> renderer) {
        super(renderer);
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        this.drawHand(mob, canvas, Arm.RIGHT, ModelTransformationMode.THIRD_PERSON_RIGHT_HAND);
        this.drawHand(mob, canvas, Arm.LEFT, ModelTransformationMode.THIRD_PERSON_LEFT_HAND);
    }

    private void drawHand(T mob, RenderCanvas<T> canvas, Arm side, ModelTransformationMode display) {
        ItemStack stack = side == mob.getMainArm() ? mob.getMainHandStack() : mob.getOffHandStack();
        if (stack.isEmpty()) return;
        canvas.matrices.push();
        this.getContextModel().getArm(side).rotate(canvas.matrices);
        RenderCanvas.turn(canvas.matrices, RotationAxis.POSITIVE_X, -90.0F);
        RenderCanvas.turn(canvas.matrices, RotationAxis.POSITIVE_Y, 180.0F);
        canvas.matrices.translate(0.0F, 1.0F / 16.0F, -4.5F / 16.0F);

        canvas.item(mob, stack, display);
        canvas.matrices.pop();
    }
}
