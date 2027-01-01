package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Panda;

public class BabyPandaModel extends BabyQuadrupedModel<Panda> {

    public BabyPandaModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 11).addBox(-4.5F, -3.5F, -5.5F, 9.0F, 7.0F, 11.0F), PartPose.offset(0.0F, 18.5F, 2.5F));
        root.addOrReplaceChild(
            "head",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 5.0F)
                .texOffs(24, 6)
                .addBox(-2.0F, 1.0F, -6.0F, 4.0F, 2.0F, 1.0F)
                .texOffs(24, 0)
                .addBox(-4.5F, -4.0F, -3.5F, 3.0F, 3.0F, 1.0F)
                .texOffs(33, 0)
                .addBox(1.5F, -4.0F, -3.5F, 3.0F, 3.0F, 1.0F),
            PartPose.offset(0.0F, 19.0F, -3.0F)
        );
        root.addOrReplaceChild(
            "right_hind_leg", CubeListBuilder.create().texOffs(0, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), PartPose.offset(-3.0F, 22.0F, 6.5F)
        );
        root.addOrReplaceChild(
            "left_hind_leg", CubeListBuilder.create().texOffs(12, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), PartPose.offset(3.0F, 22.0F, 6.5F)
        );
        root.addOrReplaceChild(
            "right_front_leg", CubeListBuilder.create().texOffs(0, 29).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), PartPose.offset(-3.0F, 22.0F, -1.5F)
        );
        root.addOrReplaceChild(
            "left_front_leg", CubeListBuilder.create().texOffs(12, 29).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 2.0F, 3.0F), PartPose.offset(3.0F, 22.0F, -1.5F)
        );
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    protected void pose(Panda panda, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(panda, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (panda.getUnhappyCounter() > 0) {
            this.head.yRot = 0.35F * Mth.sin(0.6F * ageInTicks);
            this.head.zRot = 0.35F * Mth.sin(0.6F * ageInTicks);
            this.rightFrontLeg.xRot = -0.75F * Mth.sin(0.3F * ageInTicks);
            this.leftFrontLeg.xRot = 0.75F * Mth.sin(0.3F * ageInTicks);
        }
        if (panda.isSneezing()) this.sneeze(panda.getSneezeCounter());
        float sitting = panda.getSitAmount(this.tickDelta);
        if (sitting > 0.0F) this.sit(panda, sitting, ageInTicks);
        float lying = panda.getLieOnBackAmount(this.tickDelta);
        if (lying > 0.0F) {
            this.rightHindLeg.xRot = -0.6F * Mth.sin(ageInTicks * 0.15F);
            this.leftHindLeg.xRot = 0.6F * Mth.sin(ageInTicks * 0.15F);
            this.rightFrontLeg.xRot = 0.3F * Mth.sin(ageInTicks * 0.25F);
            this.leftFrontLeg.xRot = -0.3F * Mth.sin(ageInTicks * 0.25F);
            this.head.xRot = BabyPoses.turnTo(lying, this.head.xRot, Mth.HALF_PI);
        }
    }

    private void sneeze(int time) {
        if (time < 15) {
            this.head.xRot = -Mth.PI / 4.0F * time / 14.0F;
        } else if (time < 20) {
            this.head.xRot = -Mth.PI / 4.0F;
        }
    }

    private void sit(Panda panda, float sitting, float ageInTicks) {
        this.body.xRot = BabyPoses.turnTo(sitting, this.body.xRot, Mth.PI / 18.0F);
        this.body.z = Mth.lerp(sitting, this.body.z, -1.5F);
        this.head.z = Mth.lerp(sitting, this.head.z, -11.5F);
        this.head.y = Mth.lerp(sitting, this.head.y, 17.5F);
        this.rightFrontLeg.z = Mth.lerp(sitting, this.rightFrontLeg.z, -5.0F);
        this.leftFrontLeg.z = Mth.lerp(sitting, this.leftFrontLeg.z, -5.0F);
        this.rightHindLeg.z = Mth.lerp(sitting, this.rightHindLeg.z, 3.0F);
        this.leftHindLeg.z = Mth.lerp(sitting, this.leftHindLeg.z, 3.0F);
        this.rightFrontLeg.zRot = -0.27079642F;
        this.leftFrontLeg.zRot = 0.27079642F;
        this.rightHindLeg.zRot = 0.5707964F;
        this.leftHindLeg.zRot = -0.5707964F;
        if (panda.isEating()) {
            this.head.xRot = Mth.HALF_PI + 0.2F * Mth.sin(ageInTicks * 0.6F);
            this.rightFrontLeg.xRot = -0.4F - 0.2F * Mth.sin(ageInTicks * 0.6F);
            this.leftFrontLeg.xRot = this.rightFrontLeg.xRot;
        }
        if (panda.isScared()) {
            this.head.xRot = 2.1707964F;
            this.rightFrontLeg.xRot = -0.9F;
            this.leftFrontLeg.xRot = -0.9F;
        }
    }
}
