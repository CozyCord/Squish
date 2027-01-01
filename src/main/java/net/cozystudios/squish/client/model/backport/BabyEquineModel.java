package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.ModelPart;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.util.math.MathHelper;

public abstract class BabyEquineModel<T extends AbstractHorseEntity> extends SquishModel<T> {
    protected static final float DEG_15 = MathHelper.PI / 12.0F;
    protected static final float DEG_30 = MathHelper.PI / 6.0F;

    protected final ModelPart body;
    protected final ModelPart headParts;
    protected final ModelPart rightHindLeg;
    protected final ModelPart leftHindLeg;
    protected final ModelPart rightFrontLeg;
    protected final ModelPart leftFrontLeg;
    protected final ModelPart tail;

    protected BabyEquineModel(ModelPart root, ModelPart limbs) {
        super(root);
        this.body = root.getChild("body");
        this.headParts = limbs.getChild("head_parts");
        this.rightHindLeg = limbs.getChild("right_hind_leg");
        this.leftHindLeg = limbs.getChild("left_hind_leg");
        this.rightFrontLeg = limbs.getChild("right_front_leg");
        this.leftFrontLeg = limbs.getChild("left_front_leg");
        this.tail = this.body.getChild("tail");
    }

    @Override
    protected void pose(T horse, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float eating = horse.getEatingGrassAnimationProgress(this.tickDelta);
        float standing = horse.getAngryAnimationProgress(this.tickDelta);
        float feeding = horse.getEatingAnimationProgress(this.tickDelta);
        float upright = 1.0F - standing;
        float idle = 1.0F - Math.max(standing, eating);
        float yaw = MathHelper.clamp(netHeadYaw, -20.0F, 20.0F) * MathHelper.RADIANS_PER_DEGREE;
        float pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        if (limbSwingAmount > 0.2F) pitch += MathHelper.cos(limbSwing * 0.8F) * 0.15F * limbSwingAmount;

        this.turnHead(eating, standing, idle, feeding, pitch, ageInTicks);
        this.headParts.yaw = (standing + idle) * yaw;
        this.placeHead(eating, standing);
        this.body.pitch = standing * -MathHelper.PI / 4.0F + upright * this.body.pitch;

        float swing = BabyPoses.swing(limbSwing * (horse.isTouchingWater() ? 0.2F : 1.0F), MathHelper.PI);
        this.poseLegs(standing, upright, swing, limbSwingAmount, ageInTicks);

        this.tail.pitch = this.getTailPitch() + DEG_30 + limbSwingAmount * 0.75F;
        this.tail.pivotY += limbSwingAmount * 0.5F;
        this.tail.pivotZ += limbSwingAmount;
        this.tail.yaw = horse.tailWagTicks > 0 ? MathHelper.cos(ageInTicks * 0.7F) : 0.0F;
    }

    protected void turnHead(float eating, float standing, float idle, float feeding, float pitch, float ageInTicks) {
        this.headParts.pitch = standing * (DEG_15 + pitch)
                + eating * (2.1816616F + MathHelper.sin(ageInTicks) * 0.05F)
                + idle * (DEG_30 + pitch + feeding * MathHelper.sin(ageInTicks) * 0.05F);
    }

    private void poseLegs(float standing, float upright, float swing, float limbSwingAmount, float ageInTicks) {
        this.leftFrontLeg.pivotY -= this.getRearingLift() * standing;
        this.leftFrontLeg.pivotZ += this.getRearingReach() * standing;
        this.rightFrontLeg.pivotY = this.leftFrontLeg.pivotY;
        this.rightFrontLeg.pivotZ = this.leftFrontLeg.pivotZ;
        float bob = MathHelper.cos(ageInTicks * 0.6F + MathHelper.PI);
        float front = swing * 0.8F * limbSwingAmount * upright;
        float hind = swing * 0.5F * limbSwingAmount * upright;
        float hindAngle = this.getHindAngle() * standing;
        this.leftHindLeg.pitch = hindAngle - hind;
        this.rightHindLeg.pitch = hindAngle + hind;
        this.leftFrontLeg.pitch = (this.getFrontAngle() + bob) * standing + front;
        this.rightFrontLeg.pitch = (this.getFrontAngle() - bob) * standing - front;
        this.placeHindLegs(standing);
    }

    public ModelPart getBody() {
        return this.body;
    }

    protected void placeHindLegs(float standing) {
    }

    protected abstract void placeHead(float eating, float standing);

    protected abstract float getHindAngle();

    protected abstract float getFrontAngle();

    protected abstract float getRearingLift();

    protected abstract float getRearingReach();

    protected abstract float getTailPitch();
}
