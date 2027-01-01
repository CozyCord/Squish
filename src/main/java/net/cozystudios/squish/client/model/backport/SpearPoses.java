//? if >=1.21.11 {
/*package net.cozystudios.squish.client.model.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.effects.SpearAnimations;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Ease;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwingAnimationType;
import net.minecraft.world.item.component.SwingAnimation;

public final class SpearPoses {

    private SpearPoses() {}

    public static boolean isHeld(Mob mob) {
        return isHeld(mob, HumanoidArm.RIGHT) || isHeld(mob, HumanoidArm.LEFT);
    }

    private static boolean isHeld(Mob mob, HumanoidArm side) {
        ItemStack stack = mob.getItemHeldByArm(side);
        if (stack.is(ItemTags.SPEARS) || mob.swinging && isStabbedWith(stack)) return true;
        return mob instanceof Zombie && !(mob instanceof ZombifiedPiglin) && isStabbedWith(mob.getItemHeldByArm(side.getOpposite()));
    }

    private static boolean isStabbedWith(ItemStack stack) {
        SwingAnimation swing = stack.get(DataComponents.SWING_ANIMATION);
        return swing != null && swing.type() == SwingAnimationType.STAB;
    }

    public static boolean isStabbing(Mob mob) {
        return mob.getMainHandItem().getSwingAnimation().type() == SwingAnimationType.STAB;
    }

    private static HumanoidRenderState createState(Mob mob, float tickDelta) {
        HumanoidRenderState state = new HumanoidRenderState();
        HumanoidMobRenderer.extractHumanoidRenderState(mob, state, tickDelta, Minecraft.getInstance().getItemModelResolver());
        state.ticksSinceKineticHitFeedback = mob.getTicksSinceLastKineticHitFeedback(tickDelta);
        return state;
    }

    public static void hold(Mob mob, ModelPart rightArm, ModelPart leftArm, ModelPart head, float tickDelta) {
        if (!isHeld(mob)) return;
        HumanoidRenderState state = createState(mob, tickDelta);
        for (HumanoidArm side : HumanoidArm.values()) {
            boolean right = side == HumanoidArm.RIGHT;
            if (isHeld(mob, side)) SpearAnimations.thirdPersonHandUse(right ? rightArm : leftArm, head, right, state.getUseItemStackForArm(side), state);
        }
    }

    public static void stab(ModelPart rightArm, ModelPart leftArm, ModelPart arm, float bodyYaw, float progress) {
        rightArm.yRot -= bodyYaw;
        leftArm.yRot -= bodyYaw;
        leftArm.xRot -= bodyYaw;
        float raise = Ease.inOutSine(ramp(progress, 0.0F, 0.05F));
        float thrust = Ease.inQuad(ramp(progress, 0.05F, 0.2F));
        float recover = Ease.inOutExpo(ramp(progress, 0.4F, 1.0F));
        arm.xRot += (90.0F * raise - 120.0F * thrust + 30.0F * recover) * Mth.DEG_TO_RAD;
    }

    private static float ramp(float value, float from, float to) {
        return Mth.clamp(Mth.inverseLerp(value, from, to), 0.0F, 1.0F);
    }

    public static void moveItem(Mob mob, HumanoidArm side, ItemStack stack, PoseStack matrices, float tickDelta) {
        if (!isHeld(mob)) return;
        HumanoidRenderState state = createState(mob, tickDelta);
        if (state.attackTime > 0.0F && state.mainArm == side && isStabbing(mob)) SpearAnimations.thirdPersonAttackItem(state, matrices);
        float using = state.ticksUsingItem(side);
        if (using != 0.0F && isHeld(mob, side)) SpearAnimations.thirdPersonUseItem(state, matrices, using, side, stack);
    }
}
*///?}
