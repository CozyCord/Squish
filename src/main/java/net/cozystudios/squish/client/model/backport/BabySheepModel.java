package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.SheepEntity;

public class BabySheepModel extends BabyQuadrupedModel<SheepEntity> {

    public BabySheepModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 10).cuboid(-3.0F, -2.0F, -4.5F, 6.0F, 4.0F, 9.0F), ModelTransform.pivot(0.0F, 17.0F, 0.5F));
        root.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-2.5F, -4.5F, -3.5F, 5.0F, 5.0F, 5.0F), ModelTransform.pivot(0.0F, 15.5F, -2.5F));
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 23).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(-2.0F, 19.0F, 3.0F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(24, 12).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(2.0F, 19.0F, 3.0F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(8, 23).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(-2.0F, 19.0F, -2.0F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(24, 5).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(2.0F, 19.0F, -2.0F)
        );
        return TexturedModelData.of(mesh, 64, 32);
    }

    @Override
    protected void pose(SheepEntity sheep, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(sheep, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        this.head.pivotY += sheep.getNeckAngle(this.tickDelta) * 4.5F;
        this.head.pitch = sheep.getHeadAngle(this.tickDelta);
    }
}
