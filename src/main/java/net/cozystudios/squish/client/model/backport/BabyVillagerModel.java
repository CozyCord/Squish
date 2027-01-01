package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.util.math.MathHelper;

public class BabyVillagerModel extends SquishModel<VillagerEntity> implements WearsHead {
    private final ModelPart head;
    private final ModelPart arms;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public BabyVillagerModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.arms = root.getChild("arms");
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        return TexturedModelData.of(createBodyModel(), 64, 64);
    }

    public static ModelData createBodyModel() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData arms = root.addChild("arms", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 17.5F, 0.0F));
        arms.addChild(
            "right_hand",
            ModelPartBuilder.create()
                .uv(36, 15)
                .cuboid(-1.0F, -2.4925F, -1.8401F, 2.0F, 4.0F, 2.0F)
                .uv(16, 15)
                .cuboid(5.0F, -2.4925F, -1.8401F, 2.0F, 4.0F, 2.0F),
            ModelTransform.of(-3.0F, 1.4025F, -0.9599F, -1.0472F, 0.0F, 0.0F)
        );
        arms.addChild(
            "middlearm_r1",
            ModelPartBuilder.create().uv(24, 17).cuboid(-2.0F, -0.9924F, -0.9825F, 4.0F, 2.0F, 2.0F),
            ModelTransform.of(0.0F, 0.9024F, -1.8175F, -1.0472F, 0.0F, 0.0F)
        );
        root.addChild(
            "right_leg", ModelPartBuilder.create().uv(8, 23).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(-1.0F, 21.5F, 0.0F)
        );
        root.addChild(
            "left_leg", ModelPartBuilder.create().uv(0, 23).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(1.0F, 21.5F, 0.0F)
        );
        ModelPartData head = root.addChild(
            "head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -3.5F, 8.0F, 8.0F, 7.0F), ModelTransform.pivot(0.0F, 16.0F, 0.0F)
        );
        head.addChild(
            "hat",
            ModelPartBuilder.create().uv(0, 30).cuboid(-4.0F, -4.0F, -3.5F, 8.0F, 8.0F, 7.0F, new Dilation(0.3F)),
            ModelTransform.pivot(0.0F, -4.0F, 0.0F)
        );
        head.addChild(
            "hat_rim", ModelPartBuilder.create().uv(0, 45).cuboid(-7.0F, -0.5F, -6.0F, 14.0F, 1.0F, 12.0F), ModelTransform.pivot(0.0F, -4.5F, 0.0F)
        );
        head.addChild("nose", ModelPartBuilder.create().uv(23, 0).cuboid(-1.0F, 0.0F, -0.5F, 2.0F, 2.0F, 1.0F), ModelTransform.pivot(0.0F, -2.0F, -4.0F));
        root.addChild(
            "body", ModelPartBuilder.create().uv(0, 15).cuboid(-2.0F, -2.75F, -1.5F, 4.0F, 5.0F, 3.0F), ModelTransform.pivot(0.0F, 18.75F, 0.0F)
        );
        root.addChild(
            "bb_main",
            ModelPartBuilder.create().uv(16, 21).cuboid(-2.5F, -8.0F, -1.5F, 4.0F, 6.0F, 3.0F, new Dilation(0.2F)),
            ModelTransform.pivot(0.5F, 24.0F, 0.0F)
        );
        return mesh;
    }

    @Override
    protected void pose(VillagerEntity villager, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        if (villager.getHeadRollingTimeLeft() > 0) {
            this.head.roll = 0.3F * MathHelper.sin(0.45F * ageInTicks);
            this.head.pitch = 0.4F;
        }
        this.rightLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F) * 0.5F;
        this.leftLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, MathHelper.PI) * 0.5F;
    }

    public ModelPart getArms() {
        return this.arms;
    }

    @Override
    public ModelPart getHead() {
        return this.head;
    }

    @Override
    public float getHeadItemScale() {
        return 0.85F;
    }
}
