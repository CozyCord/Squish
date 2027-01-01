package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Turtle;

public class BabyTurtleModel extends BabyQuadrupedModel<Turtle> {

    public BabyTurtleModel(ModelPart root) {
        super(root, SquishRenderTypes::cutoutCull);
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F), PartPose.offset(0.0F, 22.9F, 1.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 6).addBox(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 3.0F), PartPose.offset(0.0F, 22.9F, -1.0F));
        root.addOrReplaceChild(
            "right_hind_leg", CubeListBuilder.create().texOffs(-1, 0).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), PartPose.offset(-2.0F, 23.9F, 2.5F)
        );
        root.addOrReplaceChild(
            "left_hind_leg", CubeListBuilder.create().texOffs(-1, 1).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), PartPose.offset(2.0F, 23.9F, 2.5F)
        );
        root.addOrReplaceChild(
            "right_front_leg", CubeListBuilder.create().texOffs(8, 6).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), PartPose.offset(-2.0F, 23.9F, -0.5F)
        );
        root.addOrReplaceChild(
            "left_front_leg", CubeListBuilder.create().texOffs(8, 7).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), PartPose.offset(2.0F, 23.9F, -0.5F)
        );
        return LayerDefinition.create(mesh, 16, 16);
    }

    @Override
    protected void pose(Turtle turtle, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(turtle, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (!turtle.isInWater() && turtle.onGround()) {
            float swing = Mth.cos(limbSwing * 5.0F) * limbSwingAmount;
            this.rightFrontLeg.yRot = -swing * 8.0F;
            this.leftFrontLeg.yRot = swing * 8.0F;
            this.rightHindLeg.yRot = -swing * 3.0F;
            this.leftHindLeg.yRot = swing * 3.0F;
        } else {
            float swing = Mth.cos(limbSwing * 0.6662F * 0.6F) * 0.5F * limbSwingAmount;
            this.rightHindLeg.xRot = swing;
            this.leftHindLeg.xRot = -swing;
            this.rightFrontLeg.zRot = -swing;
            this.leftFrontLeg.zRot = swing;
        }
    }
}
