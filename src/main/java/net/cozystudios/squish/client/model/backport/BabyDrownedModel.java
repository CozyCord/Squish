package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.ModelPart;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

public class BabyDrownedModel extends BabyZombieModel<DrownedEntity> {

    public BabyDrownedModel(ModelPart root) {
        super(root);
    }

    @Override
    protected void pose(DrownedEntity drowned, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(drowned, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swimming = drowned.getLeaningPitch(this.tickDelta);
        if (swimming > 0.0F) this.swim(swimming, 0.35F * MathHelper.sin(0.1F * ageInTicks), 0.55F * MathHelper.sin(0.1F * ageInTicks));
    }

    private void swim(float amount, float stroke, float kick) {
        this.rightArm.pitch = BabyPoses.turnTo(amount, this.rightArm.pitch, -MathHelper.PI * 0.8F) + amount * stroke;
        this.leftArm.pitch = BabyPoses.turnTo(amount, this.leftArm.pitch, -MathHelper.PI * 0.8F) - amount * stroke;
        this.rightArm.roll = BabyPoses.turnTo(amount, this.rightArm.roll, -0.15F);
        this.leftArm.roll = BabyPoses.turnTo(amount, this.leftArm.roll, 0.15F);
        this.leftLeg.pitch -= amount * kick;
        this.rightLeg.pitch += amount * kick;
        this.head.pitch = 0.0F;
    }

    @Override
    protected void holdItems(DrownedEntity drowned) {
        super.holdItems(drowned);
        for (Arm side : Arm.values()) {
            if (!this.isThrowing(drowned, side)) continue;
            ModelPart arm = this.getArm(side);
            arm.pitch = arm.pitch * 0.5F - MathHelper.PI;
            arm.yaw = 0.0F;
        }
    }

    @Override
    protected boolean isThrowing(DrownedEntity drowned, Arm arm) {
        return drowned.getMainArm() == arm && drowned.isAttacking() && drowned.getMainHandStack().isOf(Items.TRIDENT);
    }
}
