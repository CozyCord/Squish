package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;

import java.util.function.Function;

public abstract class BabyHumanoidModel<T extends Mob> extends SquishModel<T> implements WearsHead {
    private static final float SHOULDER = 2.5F;

    protected final ModelPart head;
    protected final ModelPart body;
    protected final ModelPart rightArm;
    protected final ModelPart leftArm;
    protected final ModelPart rightLeg;
    protected final ModelPart leftLeg;

    protected BabyHumanoidModel(ModelPart root) {
        this(root, SquishRenderTypes::cutout);
    }

    protected BabyHumanoidModel(ModelPart root, Function<ResourceLocation, RenderType> renderType) {
        super(root, renderType);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public ModelPart getArm(HumanoidArm arm) {
        return arm == HumanoidArm.LEFT ? this.leftArm : this.rightArm;
    }

    @Override
    public ModelPart getHead() {
        return this.head;
    }

    @Override
    protected void pose(T mob, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.leftArm.xRot = BabyPoses.swing(limbSwing, 0.0F) * limbSwingAmount;
        this.rightArm.xRot = -this.leftArm.xRot;
        this.rightLeg.xRot = BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
        this.leftLeg.xRot = -this.rightLeg.xRot;
        this.rightLeg.yRot = 0.005F;
        this.leftLeg.yRot = -0.005F;
        this.rightLeg.zRot = 0.005F;
        this.leftLeg.zRot = -0.005F;
        if (mob.isPassenger()) this.sit();
        this.holdItems(mob);
        this.attack(mob, mob.getAttackAnim(this.tickDelta), ageInTicks);
        BabyPoses.bob(this.rightArm, ageInTicks, 1.0F);
        BabyPoses.bob(this.leftArm, ageInTicks, -1.0F);
    }

    private void sit() {
        this.rightArm.xRot -= Mth.PI / 5.0F;
        this.leftArm.xRot -= Mth.PI / 5.0F;
        this.rightLeg.xRot = -1.4137167F;
        this.rightLeg.yRot = Mth.PI / 10.0F;
        this.rightLeg.zRot = 0.07853982F;
        this.leftLeg.xRot = -1.4137167F;
        this.leftLeg.yRot = -Mth.PI / 10.0F;
        this.leftLeg.zRot = -0.07853982F;
    }

    protected void holdItems(T mob) {
        //? if >=1.21.11 {
        /*SpearPoses.hold(mob, this.rightArm, this.leftArm, this.head, this.tickDelta);
        *///?}
    }

    protected void attack(T mob, float progress, float ageInTicks) {
        if (progress <= 0.0F) return;
        HumanoidArm side = getSwingingArm(mob);
        this.body.yRot = Mth.sin(Mth.sqrt(progress) * Mth.TWO_PI) * 0.2F;
        if (side == HumanoidArm.LEFT) this.body.yRot *= -1.0F;
        this.rightArm.z = Mth.sin(this.body.yRot) * SHOULDER;
        this.rightArm.x = -Mth.cos(this.body.yRot) * SHOULDER;
        this.leftArm.z = -this.rightArm.z;
        this.leftArm.x = -this.rightArm.x;
        this.rightArm.yRot += this.body.yRot;
        this.leftArm.yRot += this.body.yRot;
        this.leftArm.xRot += this.body.yRot;
        //? if >=1.21.11 {
        /*if (SpearPoses.isStabbing(mob)) {
            SpearPoses.stab(this.rightArm, this.leftArm, this.getArm(side), this.body.yRot, progress);
            return;
        }
        *///?}
        float rest = 1.0F - progress;
        rest *= rest;
        float strike = Mth.sin((1.0F - rest * rest) * Mth.PI);
        float reach = Mth.sin(progress * Mth.PI) * -(this.head.xRot - 0.7F) * 0.75F;
        ModelPart arm = this.getArm(side);
        arm.xRot -= strike * 1.2F + reach;
        arm.yRot += this.body.yRot * 2.0F;
        arm.zRot += Mth.sin(progress * Mth.PI) * -0.4F;
    }

    protected void raiseArms(T mob, float progress) {
        //? if >=1.21.11 {
        /*if (SpearPoses.isHeld(mob)) return;
        *///?}
        boolean raised = mob.getMainHandItem().isEmpty();
        float drop = raised ? -Mth.PI / (mob.isAggressive() ? 1.5F : 2.25F) : 0.0F;
        float turn = (raised ? 1.0F : -1.0F) * Mth.sin(progress * Mth.PI);
        float lift = Mth.sin((1.0F - (1.0F - progress) * (1.0F - progress)) * Mth.PI);
        float pitch = drop + turn * 1.2F - lift * 0.4F;
        float yaw = 0.1F - turn * 0.6F;
        if (!this.isThrowing(mob, HumanoidArm.RIGHT)) turnArm(this.rightArm, pitch, raised ? -yaw : yaw);
        if (!this.isThrowing(mob, HumanoidArm.LEFT)) turnArm(this.leftArm, pitch, raised ? yaw : -yaw);
    }

    protected boolean isThrowing(T mob, HumanoidArm arm) {
        return false;
    }

    private static void turnArm(ModelPart arm, float pitch, float yaw) {
        arm.xRot = pitch;
        arm.yRot = yaw;
        arm.zRot = 0.0F;
    }

    static HumanoidArm getSwingingArm(Mob mob) {
        return mob.swingingArm == InteractionHand.OFF_HAND ? mob.getMainArm().getOpposite() : mob.getMainArm();
    }
}
