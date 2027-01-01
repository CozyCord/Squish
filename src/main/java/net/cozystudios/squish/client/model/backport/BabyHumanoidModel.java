package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

import java.util.function.Function;

public abstract class BabyHumanoidModel<T extends MobEntity> extends SquishModel<T> implements WearsHead {
    private static final float SHOULDER = 2.5F;

    protected final ModelPart head;
    protected final ModelPart body;
    protected final ModelPart rightArm;
    protected final ModelPart leftArm;
    protected final ModelPart rightLeg;
    protected final ModelPart leftLeg;

    protected BabyHumanoidModel(ModelPart root) {
        this(root, SquishRenderLayers::cutout);
    }

    protected BabyHumanoidModel(ModelPart root, Function<Identifier, RenderLayer> renderType) {
        super(root, renderType);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public ModelPart getArm(Arm arm) {
        return arm == Arm.LEFT ? this.leftArm : this.rightArm;
    }

    @Override
    public ModelPart getHead() {
        return this.head;
    }

    @Override
    protected void pose(T mob, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        this.leftArm.pitch = BabyPoses.swing(limbSwing, 0.0F) * limbSwingAmount;
        this.rightArm.pitch = -this.leftArm.pitch;
        this.rightLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
        this.leftLeg.pitch = -this.rightLeg.pitch;
        this.rightLeg.yaw = 0.005F;
        this.leftLeg.yaw = -0.005F;
        this.rightLeg.roll = 0.005F;
        this.leftLeg.roll = -0.005F;
        if (mob.hasVehicle()) this.sit();
        this.holdItems(mob);
        this.attack(mob, mob.getHandSwingProgress(this.tickDelta), ageInTicks);
        BabyPoses.bob(this.rightArm, ageInTicks, 1.0F);
        BabyPoses.bob(this.leftArm, ageInTicks, -1.0F);
    }

    private void sit() {
        this.rightArm.pitch -= MathHelper.PI / 5.0F;
        this.leftArm.pitch -= MathHelper.PI / 5.0F;
        this.rightLeg.pitch = -1.4137167F;
        this.rightLeg.yaw = MathHelper.PI / 10.0F;
        this.rightLeg.roll = 0.07853982F;
        this.leftLeg.pitch = -1.4137167F;
        this.leftLeg.yaw = -MathHelper.PI / 10.0F;
        this.leftLeg.roll = -0.07853982F;
    }

    protected void holdItems(T mob) {

    }

    protected void attack(T mob, float progress, float ageInTicks) {
        if (progress <= 0.0F) return;
        Arm side = getSwingingArm(mob);
        this.body.yaw = MathHelper.sin(MathHelper.sqrt(progress) * MathHelper.TAU) * 0.2F;
        if (side == Arm.LEFT) this.body.yaw *= -1.0F;
        this.rightArm.pivotZ = MathHelper.sin(this.body.yaw) * SHOULDER;
        this.rightArm.pivotX = -MathHelper.cos(this.body.yaw) * SHOULDER;
        this.leftArm.pivotZ = -this.rightArm.pivotZ;
        this.leftArm.pivotX = -this.rightArm.pivotX;
        this.rightArm.yaw += this.body.yaw;
        this.leftArm.yaw += this.body.yaw;
        this.leftArm.pitch += this.body.yaw;

        float rest = 1.0F - progress;
        rest *= rest;
        float strike = MathHelper.sin((1.0F - rest * rest) * MathHelper.PI);
        float reach = MathHelper.sin(progress * MathHelper.PI) * -(this.head.pitch - 0.7F) * 0.75F;
        ModelPart arm = this.getArm(side);
        arm.pitch -= strike * 1.2F + reach;
        arm.yaw += this.body.yaw * 2.0F;
        arm.roll += MathHelper.sin(progress * MathHelper.PI) * -0.4F;
    }

    protected void raiseArms(T mob, float progress) {
        boolean raised = mob.getMainHandStack().isEmpty();
        float drop = raised ? -MathHelper.PI / (mob.isAttacking() ? 1.5F : 2.25F) : 0.0F;
        float turn = (raised ? 1.0F : -1.0F) * MathHelper.sin(progress * MathHelper.PI);
        float lift = MathHelper.sin((1.0F - (1.0F - progress) * (1.0F - progress)) * MathHelper.PI);
        float pitch = drop + turn * 1.2F - lift * 0.4F;
        float yaw = 0.1F - turn * 0.6F;
        if (!this.isThrowing(mob, Arm.RIGHT)) turnArm(this.rightArm, pitch, raised ? -yaw : yaw);
        if (!this.isThrowing(mob, Arm.LEFT)) turnArm(this.leftArm, pitch, raised ? yaw : -yaw);
    }

    protected boolean isThrowing(T mob, Arm arm) {
        return false;
    }

    private static void turnArm(ModelPart arm, float pitch, float yaw) {
        arm.pitch = pitch;
        arm.yaw = yaw;
        arm.roll = 0.0F;
    }

    static Arm getSwingingArm(MobEntity mob) {
        return mob.preferredHand == Hand.OFF_HAND ? mob.getMainArm().getOpposite() : mob.getMainArm();
    }
}
