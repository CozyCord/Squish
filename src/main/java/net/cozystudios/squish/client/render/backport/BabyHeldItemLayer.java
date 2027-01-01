package net.cozystudios.squish.client.render.backport;

import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.backport.BabyHumanoidModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
//? if >=1.21.11 {
/*import net.cozystudios.squish.client.model.backport.SpearPoses;
*///?}

public class BabyHeldItemLayer<T extends Mob, M extends BabyHumanoidModel<T>> extends SquishLayer<T, M> {

    public BabyHeldItemLayer(SquishMobRenderer<T, M> renderer) {
        super(renderer);
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        this.drawHand(mob, canvas, HumanoidArm.RIGHT, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND);
        this.drawHand(mob, canvas, HumanoidArm.LEFT, ItemDisplayContext.THIRD_PERSON_LEFT_HAND);
    }

    private void drawHand(T mob, RenderCanvas<T> canvas, HumanoidArm side, ItemDisplayContext display) {
        ItemStack stack = side == mob.getMainArm() ? mob.getMainHandItem() : mob.getOffhandItem();
        if (stack.isEmpty()) return;
        canvas.matrices.pushPose();
        this.getParentModel().getArm(side).translateAndRotate(canvas.matrices);
        RenderCanvas.turn(canvas.matrices, Axis.XP, -90.0F);
        RenderCanvas.turn(canvas.matrices, Axis.YP, 180.0F);
        canvas.matrices.translate(0.0F, 1.0F / 16.0F, -4.5F / 16.0F);
        //? if >=1.21.11 {
        /*SpearPoses.moveItem(mob, side, stack, canvas.matrices, canvas.tickDelta);
        *///?}
        canvas.item(mob, stack, display);
        canvas.matrices.popPose();
    }
}
