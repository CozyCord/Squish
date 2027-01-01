package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.monster.Drowned;
import net.minecraft.world.item.Items;

public class BabyDrownedModel extends BabyZombieModel<Drowned> {

    public BabyDrownedModel(ModelPart root) {
        super(root);
    }

    @Override
    protected void pose(Drowned drowned, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(drowned, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swimming = drowned.getSwimAmount(this.tickDelta);
        if (swimming > 0.0F) this.swim(swimming, 0.35F * Mth.sin(0.1F * ageInTicks), 0.55F * Mth.sin(0.1F * ageInTicks));
    }

    private void swim(float amount, float stroke, float kick) {
        this.rightArm.xRot = BabyPoses.turnTo(amount, this.rightArm.xRot, -Mth.PI * 0.8F) + amount * stroke;
        this.leftArm.xRot = BabyPoses.turnTo(amount, this.leftArm.xRot, -Mth.PI * 0.8F) - amount * stroke;
        this.rightArm.zRot = BabyPoses.turnTo(amount, this.rightArm.zRot, -0.15F);
        this.leftArm.zRot = BabyPoses.turnTo(amount, this.leftArm.zRot, 0.15F);
        this.leftLeg.xRot -= amount * kick;
        this.rightLeg.xRot += amount * kick;
        this.head.xRot = 0.0F;
    }

    @Override
    protected void holdItems(Drowned drowned) {
        super.holdItems(drowned);
        for (HumanoidArm side : HumanoidArm.values()) {
            if (!this.isThrowing(drowned, side)) continue;
            ModelPart arm = this.getArm(side);
            arm.xRot = arm.xRot * 0.5F - Mth.PI;
            arm.yRot = 0.0F;
        }
    }

    @Override
    protected boolean isThrowing(Drowned drowned, HumanoidArm arm) {
        return drowned.getMainArm() == arm && drowned.isAggressive() && drowned.getMainHandItem().is(Items.TRIDENT);
    }
}
