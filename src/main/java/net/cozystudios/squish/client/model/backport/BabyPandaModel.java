package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.PandaEntity;
import net.minecraft.util.math.MathHelper;

public class BabyPandaModel extends BabyQuadrupedModel<PandaEntity> {

    public BabyPandaModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 11).cuboid(-4.5F, -3.5F, -5.5F, 9.0F, 7.0F, 11.0F), ModelTransform.pivot(0.0F, 18.5F, 2.5F));
        root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 5.0F)
                .uv(24, 6)
                .cuboid(-2.0F, 1.0F, -6.0F, 4.0F, 2.0F, 1.0F)
                .uv(24, 0)
                .cuboid(-4.5F, -4.0F, -3.5F, 3.0F, 3.0F, 1.0F)
                .uv(33, 0)
                .cuboid(1.5F, -4.0F, -3.5F, 3.0F, 3.0F, 1.0F),
            ModelTransform.pivot(0.0F, 19.0F, -3.0F)
        );
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 34).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), ModelTransform.pivot(-3.0F, 22.0F, 6.5F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(12, 34).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), ModelTransform.pivot(3.0F, 22.0F, 6.5F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(0, 29).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), ModelTransform.pivot(-3.0F, 22.0F, -1.5F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(12, 29).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), ModelTransform.pivot(3.0F, 22.0F, -1.5F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void pose(PandaEntity panda, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(panda, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (panda.getAskForBambooTicks() > 0) {
            this.head.yaw = 0.35F * MathHelper.sin(0.6F * ageInTicks);
            this.head.roll = 0.35F * MathHelper.sin(0.6F * ageInTicks);
            this.rightFrontLeg.pitch = -0.75F * MathHelper.sin(0.3F * ageInTicks);
            this.leftFrontLeg.pitch = 0.75F * MathHelper.sin(0.3F * ageInTicks);
        }
        if (panda.isSneezing()) this.sneeze(panda.getSneezeProgress());
        float sitting = panda.getSittingAnimationProgress(this.tickDelta);
        if (sitting > 0.0F) this.sit(panda, sitting, ageInTicks);
        float lying = panda.getLieOnBackAnimationProgress(this.tickDelta);
        if (lying > 0.0F) {
            this.rightHindLeg.pitch = -0.6F * MathHelper.sin(ageInTicks * 0.15F);
            this.leftHindLeg.pitch = 0.6F * MathHelper.sin(ageInTicks * 0.15F);
            this.rightFrontLeg.pitch = 0.3F * MathHelper.sin(ageInTicks * 0.25F);
            this.leftFrontLeg.pitch = -0.3F * MathHelper.sin(ageInTicks * 0.25F);
            this.head.pitch = BabyPoses.turnTo(lying, this.head.pitch, MathHelper.HALF_PI);
        }
    }

    private void sneeze(int time) {
        if (time < 15) {
            this.head.pitch = -MathHelper.PI / 4.0F * time / 14.0F;
        } else if (time < 20) {
            this.head.pitch = -MathHelper.PI / 4.0F;
        }
    }

    private void sit(PandaEntity panda, float sitting, float ageInTicks) {
        this.body.pitch = BabyPoses.turnTo(sitting, this.body.pitch, MathHelper.PI / 18.0F);
        this.body.pivotZ = MathHelper.lerp(sitting, this.body.pivotZ, -1.5F);
        this.head.pivotZ = MathHelper.lerp(sitting, this.head.pivotZ, -11.5F);
        this.head.pivotY = MathHelper.lerp(sitting, this.head.pivotY, 17.5F);
        this.rightFrontLeg.pivotZ = MathHelper.lerp(sitting, this.rightFrontLeg.pivotZ, -5.0F);
        this.leftFrontLeg.pivotZ = MathHelper.lerp(sitting, this.leftFrontLeg.pivotZ, -5.0F);
        this.rightHindLeg.pivotZ = MathHelper.lerp(sitting, this.rightHindLeg.pivotZ, 3.0F);
        this.leftHindLeg.pivotZ = MathHelper.lerp(sitting, this.leftHindLeg.pivotZ, 3.0F);
        this.rightFrontLeg.roll = -0.27079642F;
        this.leftFrontLeg.roll = 0.27079642F;
        this.rightHindLeg.roll = 0.5707964F;
        this.leftHindLeg.roll = -0.5707964F;
        if (panda.isEating()) {
            this.head.pitch = MathHelper.HALF_PI + 0.2F * MathHelper.sin(ageInTicks * 0.6F);
            this.rightFrontLeg.pitch = -0.4F - 0.2F * MathHelper.sin(ageInTicks * 0.6F);
            this.leftFrontLeg.pitch = this.rightFrontLeg.pitch;
        }
        if (panda.isScaredByThunderstorm()) {
            this.head.pitch = 2.1707964F;
            this.rightFrontLeg.pitch = -0.9F;
            this.leftFrontLeg.pitch = -0.9F;
        }
    }
}
