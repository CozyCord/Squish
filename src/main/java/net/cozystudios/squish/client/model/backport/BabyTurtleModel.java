package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.util.math.MathHelper;

public class BabyTurtleModel extends BabyQuadrupedModel<TurtleEntity> {

    public BabyTurtleModel(ModelPart root) {
        super(root, SquishRenderLayers::cutoutCull);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F), ModelTransform.pivot(0.0F, 22.9F, 1.0F));
        root.addChild("head", ModelPartBuilder.create().uv(0, 6).cuboid(-1.5F, -2.0F, -3.0F, 3.0F, 3.0F, 3.0F), ModelTransform.pivot(0.0F, 22.9F, -1.0F));
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(-1, 0).cuboid(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), ModelTransform.pivot(-2.0F, 23.9F, 2.5F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(-1, 1).cuboid(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), ModelTransform.pivot(2.0F, 23.9F, 2.5F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(8, 6).cuboid(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), ModelTransform.pivot(-2.0F, 23.9F, -0.5F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(8, 7).cuboid(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F), ModelTransform.pivot(2.0F, 23.9F, -0.5F)
        );
        return TexturedModelData.of(mesh, 16, 16);
    }

    @Override
    protected void pose(TurtleEntity turtle, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(turtle, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        if (!turtle.isTouchingWater() && turtle.isOnGround()) {
            float swing = MathHelper.cos(limbSwing * 5.0F) * limbSwingAmount;
            this.rightFrontLeg.yaw = -swing * 8.0F;
            this.leftFrontLeg.yaw = swing * 8.0F;
            this.rightHindLeg.yaw = -swing * 3.0F;
            this.leftHindLeg.yaw = swing * 3.0F;
        } else {
            float swing = MathHelper.cos(limbSwing * 0.6662F * 0.6F) * 0.5F * limbSwingAmount;
            this.rightHindLeg.pitch = swing;
            this.leftHindLeg.pitch = -swing;
            this.rightFrontLeg.roll = -swing;
            this.leftFrontLeg.roll = swing;
        }
    }
}
