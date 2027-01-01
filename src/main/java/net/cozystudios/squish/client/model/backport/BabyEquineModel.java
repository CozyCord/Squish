package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.horse.AbstractHorse;

public abstract class BabyEquineModel<T extends AbstractHorse> extends SquishModel<T> {
    protected static final float DEG_15 = Mth.PI / 12.0F;
    protected static final float DEG_30 = Mth.PI / 6.0F;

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
        float eating = horse.getEatAnim(this.tickDelta);
        float standing = horse.getStandAnim(this.tickDelta);
        float feeding = horse.getMouthAnim(this.tickDelta);
        float upright = 1.0F - standing;
        float idle = 1.0F - Math.max(standing, eating);
        float yaw = Mth.clamp(netHeadYaw, -20.0F, 20.0F) * Mth.DEG_TO_RAD;
        float pitch = headPitch * Mth.DEG_TO_RAD;
        if (limbSwingAmount > 0.2F) pitch += Mth.cos(limbSwing * 0.8F) * 0.15F * limbSwingAmount;

        this.turnHead(eating, standing, idle, feeding, pitch, ageInTicks);
        this.headParts.yRot = (standing + idle) * yaw;
        this.placeHead(eating, standing);
        this.body.xRot = standing * -Mth.PI / 4.0F + upright * this.body.xRot;

        float swing = BabyPoses.swing(limbSwing * (horse.isInWater() ? 0.2F : 1.0F), Mth.PI);
        this.poseLegs(standing, upright, swing, limbSwingAmount, ageInTicks);

        this.tail.xRot = this.getTailPitch() + DEG_30 + limbSwingAmount * 0.75F;
        this.tail.y += limbSwingAmount * 0.5F;
        this.tail.z += limbSwingAmount;
        this.tail.yRot = horse.tailCounter > 0 ? Mth.cos(ageInTicks * 0.7F) : 0.0F;
    }

    protected void turnHead(float eating, float standing, float idle, float feeding, float pitch, float ageInTicks) {
        this.headParts.xRot = standing * (DEG_15 + pitch)
                + eating * (2.1816616F + Mth.sin(ageInTicks) * 0.05F)
                + idle * (DEG_30 + pitch + feeding * Mth.sin(ageInTicks) * 0.05F);
    }

    private void poseLegs(float standing, float upright, float swing, float limbSwingAmount, float ageInTicks) {
        this.leftFrontLeg.y -= this.getRearingLift() * standing;
        this.leftFrontLeg.z += this.getRearingReach() * standing;
        this.rightFrontLeg.y = this.leftFrontLeg.y;
        this.rightFrontLeg.z = this.leftFrontLeg.z;
        float bob = Mth.cos(ageInTicks * 0.6F + Mth.PI);
        float front = swing * 0.8F * limbSwingAmount * upright;
        float hind = swing * 0.5F * limbSwingAmount * upright;
        float hindAngle = this.getHindAngle() * standing;
        this.leftHindLeg.xRot = hindAngle - hind;
        this.rightHindLeg.xRot = hindAngle + hind;
        this.leftFrontLeg.xRot = (this.getFrontAngle() + bob) * standing + front;
        this.rightFrontLeg.xRot = (this.getFrontAngle() - bob) * standing - front;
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
