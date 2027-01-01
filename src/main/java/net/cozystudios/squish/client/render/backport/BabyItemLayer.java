package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.backport.BabyDolphinModel;
import net.cozystudios.squish.client.model.backport.BabyFoxModel;
import net.cozystudios.squish.client.model.backport.BabyPandaModel;
import net.cozystudios.squish.client.model.backport.BabyVillagerModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.entity.passive.FoxEntity;
import net.minecraft.entity.passive.PandaEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BabyItemLayer<T extends MobEntity, M extends SquishModel<T>> extends SquishLayer<T, M> {
    private final Placement<T, M> placement;

    public BabyItemLayer(SquishMobRenderer<T, M> renderer, Placement<T, M> placement) {
        super(renderer);
        this.placement = placement;
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        ItemStack stack = mob.getMainHandStack();
        if (stack.isEmpty()) return;
        canvas.matrices.push();
        if (this.placement.place(mob, this.getContextModel(), canvas)) canvas.item(mob, stack, ModelTransformationMode.GROUND);
        canvas.matrices.pop();
    }

    @FunctionalInterface
    public interface Placement<T extends MobEntity, M extends SquishModel<T>> {
        boolean place(T mob, M model, RenderCanvas<T> canvas);
    }

    public static boolean onDolphin(DolphinEntity dolphin, BabyDolphinModel model, RenderCanvas<DolphinEntity> canvas) {
        float pitch = MathHelper.lerp(canvas.tickDelta, dolphin.prevPitch, dolphin.getPitch());
        float tilt = MathHelper.abs(pitch) / 60.0F;
        if (pitch < 0.0F) {
            canvas.matrices.translate(0.0F, 1.0F - tilt * 0.5F, -1.0F + tilt * 0.5F);
        } else {
            canvas.matrices.translate(0.0F, 1.0F + tilt * 0.8F, -1.0F + tilt * 0.2F);
        }
        return true;
    }

    public static boolean onFox(FoxEntity fox, BabyFoxModel model, RenderCanvas<FoxEntity> canvas) {
        MatrixStack matrices = canvas.matrices;
        boolean sleeping = fox.isSleeping();
        float bodyYaw = MathHelper.lerpAngleDegrees(canvas.tickDelta, fox.prevBodyYaw, fox.bodyYaw);
        float headYaw = MathHelper.lerpAngleDegrees(canvas.tickDelta, fox.prevHeadYaw, fox.headYaw);
        matrices.translate(model.head.pivotX / 16.0F, model.head.pivotY / 16.0F, model.head.pivotZ / 16.0F);
        matrices.scale(0.75F, 0.75F, 0.75F);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Z, fox.getHeadRoll(canvas.tickDelta) * MathHelper.DEGREES_PER_RADIAN);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Y, MathHelper.wrapDegrees(headYaw - bodyYaw));
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, MathHelper.lerp(canvas.tickDelta, fox.prevPitch, fox.getPitch()));
        if (sleeping) {
            matrices.translate(0.4F, 0.26F, 0.15F);
        } else {
            matrices.translate(0.06F, 0.26F, -0.5F);
        }
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, 90.0F);
        if (sleeping) RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Z, 90.0F);
        return true;
    }

    public static boolean onPanda(PandaEntity panda, BabyPandaModel model, RenderCanvas<PandaEntity> canvas) {
        if (!panda.isSitting() || panda.isScaredByThunderstorm()) return false;
        float bite = panda.isEating() ? MathHelper.sin(canvas.age * 0.6F) : 0.0F;
        float reach = panda.isEating() ? 0.2F * bite + 0.2F : 0.0F;
        canvas.matrices.translate(0.1F, 1.4F - 0.09F * bite, -0.6F - reach);
        return true;
    }

    public static boolean onVillager(VillagerEntity villager, BabyVillagerModel model, RenderCanvas<VillagerEntity> canvas) {
        MatrixStack matrices = canvas.matrices;
        model.getArms().rotate(matrices);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, 0.75F * MathHelper.DEGREES_PER_RADIAN);
        matrices.scale(1.07F, 1.07F, 1.07F);
        matrices.translate(0.0F, 0.13F, -0.34F);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, 180.0F);
        return true;
    }
}
