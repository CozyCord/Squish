package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.PolarBearEntity;
import net.minecraft.util.math.MathHelper;

public class BabyPolarBearModel extends BabyQuadrupedModel<PolarBearEntity> {

    public BabyPolarBearModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 9).cuboid(-4.0F, -3.5F, -6.0F, 8.0F, 7.0F, 12.0F), ModelTransform.pivot(0.0F, 17.5F, 0.0F));
        root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-3.0F, -2.625F, -4.25F, 6.0F, 5.0F, 4.0F)
                .uv(20, 3)
                .cuboid(-2.0F, 0.375F, -6.25F, 4.0F, 2.0F, 2.0F)
                .uv(20, 0)
                .cuboid(-4.0F, -3.625F, -2.75F, 2.0F, 2.0F, 1.0F)
                .uv(26, 0)
                .cuboid(2.0F, -3.625F, -2.75F, 2.0F, 2.0F, 1.0F),
            ModelTransform.pivot(0.0F, 18.625F, -5.75F)
        );
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 34).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.pivot(-2.5F, 21.5F, 4.5F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(12, 34).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.pivot(2.5F, 21.5F, 4.5F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(0, 28).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.pivot(-2.5F, 21.5F, -4.5F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(12, 28).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F), ModelTransform.pivot(2.5F, 21.5F, -4.5F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void pose(PolarBearEntity bear, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(bear, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float standing = bear.getWarningAnimationProgress(this.tickDelta);
        standing *= standing;
        this.body.pitch -= standing * MathHelper.PI * 0.35F;
        this.body.pivotY += standing;
        this.rightFrontLeg.pivotY -= standing * 10.0F;
        this.rightFrontLeg.pivotZ += standing * 2.0F;
        this.rightFrontLeg.pitch -= standing * MathHelper.PI * 0.45F;
        this.leftFrontLeg.pivotY = this.rightFrontLeg.pivotY;
        this.leftFrontLeg.pivotZ = this.rightFrontLeg.pivotZ;
        this.leftFrontLeg.pitch -= standing * MathHelper.PI * 0.45F;
        this.head.pivotY -= standing * 24.0F;
        this.head.pivotZ += standing * 13.0F;
        this.head.pitch += standing * MathHelper.PI * 0.15F;
    }
}
