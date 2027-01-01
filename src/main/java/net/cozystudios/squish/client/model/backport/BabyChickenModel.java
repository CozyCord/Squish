package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.util.math.MathHelper;

public class BabyChickenModel extends SquishModel<ChickenEntity> {
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart rightWing;
    private final ModelPart leftWing;

    public BabyChickenModel(ModelPart root) {
        super(root);
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.rightWing = root.getChild("right_wing");
        this.leftWing = root.getChild("left_wing");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -2.25F, -0.75F, 4.0F, 4.0F, 4.0F).uv(10, 8).cuboid(-1.0F, -0.25F, -1.75F, 2.0F, 1.0F, 1.0F),
            ModelTransform.pivot(0.0F, 20.25F, -1.25F)
        );
        root.addChild(
            "left_leg",
            ModelPartBuilder.create().uv(2, 2).cuboid(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 0.0F).uv(0, 1).cuboid(-0.5F, 2.0F, -1.0F, 1.0F, 0.0F, 1.0F),
            ModelTransform.pivot(1.0F, 22.0F, 0.5F)
        );
        root.addChild(
            "right_leg",
            ModelPartBuilder.create().uv(0, 2).cuboid(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 0.0F).uv(0, 0).cuboid(-0.5F, 2.0F, -1.0F, 1.0F, 0.0F, 1.0F),
            ModelTransform.pivot(-1.0F, 22.0F, 0.5F)
        );
        root.addChild(
            "right_wing", ModelPartBuilder.create().uv(6, 8).cuboid(0.0F, 0.0F, -1.0F, 1.0F, 0.0F, 2.0F), ModelTransform.pivot(2.0F, 20.0F, 0.0F)
        );
        root.addChild(
            "left_wing", ModelPartBuilder.create().uv(4, 8).cuboid(-1.0F, 0.0F, -1.0F, 1.0F, 0.0F, 2.0F), ModelTransform.pivot(-2.0F, 20.0F, 0.0F)
        );
        return TexturedModelData.of(mesh, 16, 16);
    }

    @Override
    protected void pose(ChickenEntity chicken, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float flap = MathHelper.lerp(this.tickDelta, chicken.prevFlapProgress, chicken.flapProgress);
        float flapSpeed = MathHelper.lerp(this.tickDelta, chicken.prevMaxWingDeviation, chicken.maxWingDeviation);
        this.rightWing.roll = (MathHelper.sin(flap) + 1.0F) * flapSpeed;
        this.leftWing.roll = -this.rightWing.roll;
        this.rightLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
        this.leftLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, MathHelper.PI);
    }
}
