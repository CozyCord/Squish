package net.cozystudios.squish.client.render.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.backport.BabyDolphinModel;
import net.cozystudios.squish.client.model.backport.BabyFoxModel;
import net.cozystudios.squish.client.model.backport.BabyPandaModel;
import net.cozystudios.squish.client.model.backport.BabyVillagerModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class BabyItemLayer<T extends Mob, M extends SquishModel<T>> extends SquishLayer<T, M> {
    private final Placement<T, M> placement;

    public BabyItemLayer(SquishMobRenderer<T, M> renderer, Placement<T, M> placement) {
        super(renderer);
        this.placement = placement;
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        ItemStack stack = mob.getMainHandItem();
        if (stack.isEmpty()) return;
        canvas.matrices.pushPose();
        if (this.placement.place(mob, this.getParentModel(), canvas)) canvas.item(mob, stack, ItemDisplayContext.GROUND);
        canvas.matrices.popPose();
    }

    @FunctionalInterface
    public interface Placement<T extends Mob, M extends SquishModel<T>> {
        boolean place(T mob, M model, RenderCanvas<T> canvas);
    }

    public static boolean onDolphin(Dolphin dolphin, BabyDolphinModel model, RenderCanvas<Dolphin> canvas) {
        float pitch = Mth.lerp(canvas.tickDelta, dolphin.xRotO, dolphin.getXRot());
        float tilt = Mth.abs(pitch) / 60.0F;
        if (pitch < 0.0F) {
            canvas.matrices.translate(0.0F, 1.0F - tilt * 0.5F, -1.0F + tilt * 0.5F);
        } else {
            canvas.matrices.translate(0.0F, 1.0F + tilt * 0.8F, -1.0F + tilt * 0.2F);
        }
        return true;
    }

    public static boolean onFox(Fox fox, BabyFoxModel model, RenderCanvas<Fox> canvas) {
        PoseStack matrices = canvas.matrices;
        boolean sleeping = fox.isSleeping();
        float bodyYaw = Mth.rotLerp(canvas.tickDelta, fox.yBodyRotO, fox.yBodyRot);
        float headYaw = Mth.rotLerp(canvas.tickDelta, fox.yHeadRotO, fox.yHeadRot);
        matrices.translate(model.head.x / 16.0F, model.head.y / 16.0F, model.head.z / 16.0F);
        matrices.scale(0.75F, 0.75F, 0.75F);
        RenderCanvas.turn(matrices, Axis.ZP, fox.getHeadRollAngle(canvas.tickDelta) * Mth.RAD_TO_DEG);
        RenderCanvas.turn(matrices, Axis.YP, Mth.wrapDegrees(headYaw - bodyYaw));
        RenderCanvas.turn(matrices, Axis.XP, Mth.lerp(canvas.tickDelta, fox.xRotO, fox.getXRot()));
        if (sleeping) {
            matrices.translate(0.4F, 0.26F, 0.15F);
        } else {
            matrices.translate(0.06F, 0.26F, -0.5F);
        }
        RenderCanvas.turn(matrices, Axis.XP, 90.0F);
        if (sleeping) RenderCanvas.turn(matrices, Axis.ZP, 90.0F);
        return true;
    }

    public static boolean onPanda(Panda panda, BabyPandaModel model, RenderCanvas<Panda> canvas) {
        if (!panda.isSitting() || panda.isScared()) return false;
        float bite = panda.isEating() ? Mth.sin(canvas.age * 0.6F) : 0.0F;
        float reach = panda.isEating() ? 0.2F * bite + 0.2F : 0.0F;
        canvas.matrices.translate(0.1F, 1.4F - 0.09F * bite, -0.6F - reach);
        return true;
    }

    public static boolean onVillager(Villager villager, BabyVillagerModel model, RenderCanvas<Villager> canvas) {
        PoseStack matrices = canvas.matrices;
        model.getArms().translateAndRotate(matrices);
        RenderCanvas.turn(matrices, Axis.XP, 0.75F * Mth.RAD_TO_DEG);
        matrices.scale(1.07F, 1.07F, 1.07F);
        matrices.translate(0.0F, 0.13F, -0.34F);
        RenderCanvas.turn(matrices, Axis.XP, 180.0F);
        return true;
    }
}
