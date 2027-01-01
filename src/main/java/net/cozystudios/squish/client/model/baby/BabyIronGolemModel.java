package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.registry.entity.BabyIronGolemEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BabyIronGolemModel extends SquishModel<BabyIronGolemEntity> {

    private static final float DEGREES = Mth.DEG_TO_RAD;

    private final ModelPart head;
    private final ModelPart nose;
    private final ModelPart body;
    private final ModelPart body2;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart poppy_anchor;

    public BabyIronGolemModel(ModelPart root) {
        super(root);

        this.head = root.getChild("head");
        this.nose = this.head.getChild("nose");
        this.body = root.getChild("body");
        this.body2 = root.getChild("body2");
        this.right_arm = root.getChild("right_arm");
        this.left_arm = root.getChild("left_arm");
        this.left_leg = root.getChild("left_leg");
        this.right_leg = root.getChild("right_leg");
        this.poppy_anchor = this.head.getChild("poppy_anchor");
    }

    public ModelPart getHead() {
        return this.head;
    }

    public ModelPart getPoppyAnchor() {
        return this.poppy_anchor;
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 6)
                        .addBox(-1.5F, -3.0F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 17.0F, 0.0F));

        head.addOrReplaceChild("poppy_anchor",
                CubeListBuilder.create(),
                PartPose.offset(-3F, -3F, 4F));

        head.addOrReplaceChild("nose",
                CubeListBuilder.create()
                        .texOffs(0, 18)
                        .addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -0.5F, -1.0F));

        modelPartData.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-2.0F, -1.5F, -1.5F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 18.5F, 0.0F));

        modelPartData.addOrReplaceChild("body2",
                CubeListBuilder.create().texOffs(10, 6)
                        .addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 20.0F, 0.0F));

        modelPartData.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(10, 9)
                        .addBox(-1.0F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-2.0F, 17.0F, 0.0F));

        modelPartData.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(0, 11)
                        .addBox(0.0F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.0F, 17.0F, 0.0F));

        modelPartData.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(4, 11)
                        .addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(1.0F, 21.0F, 0.0F));

        modelPartData.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(14, 0)
                        .addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-1.0F, 21.0F, 0.0F));

        return LayerDefinition.create(modelData, 32, 32);
    }

    @Override
    protected void pose(BabyIronGolemEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float sit = BabyAnimUtil.smooth(entity.getSitProgress(this.tickDelta));
        this.pose(ageInTicks, 1.0F, limbSwing * BabyAnimUtil.WALK_CYCLE, BabyAnimUtil.walkWeight(limbSwingAmount, sit), sit);
        BabyAnimUtil.applyHeadRotation(this.head, netHeadYaw, headPitch);
    }

    private void pose(float age, float idle, float swing, float walk, float sit) {
        BabyAnimUtil.reset(this.root);

        float beat = age * 0.05F * Mth.PI;
        float sin = Mth.sin(swing);
        float cos = Mth.cos(swing);
        float sinDouble = Mth.sin(swing * 2.0F);
        float cosDouble = Mth.cos(swing * 2.0F);
        float step = 34.0F * cos * walk * DEGREES;
        float fall = BabyAnimUtil.strideDrop(1.075F, 86.0F * sit * DEGREES);
        float drop = BabyAnimUtil.strideDrop(3.0F, step);

        this.body.y += (0.15F - 0.15F * Mth.cos(beat)) * idle + drop + 2.7F * fall;
        this.body.xRot += 3.0F * walk * DEGREES;
        this.body.yRot += 6.0F * cos * walk * DEGREES;
        this.body.zRot += (1.5F * Mth.cos(beat) * idle + 6.0F * sin * walk) * DEGREES;
        BabyAnimUtil.pivotAt(this.body, 21.0F);
        BabyAnimUtil.carry(this.body, this.body2, this.head, this.right_arm, this.left_arm);

        this.head.xRot -= (4.0F * Mth.sin(beat) * idle + 5.0F * cosDouble * walk + 3.0F * walk) * DEGREES;
        this.head.yRot -= this.body.yRot;
        this.head.zRot += (2.0F * Mth.sin(beat * 0.5F) * idle + 2.0F * sinDouble * walk) * DEGREES - this.body.zRot * 0.5F;

        float spread = ((4.0F + 3.0F * Mth.sin(beat - 0.5F)) * idle + 6.0F * sit) * DEGREES;
        float reach = 30.0F * Mth.cos(swing - 0.3F) * walk * DEGREES;
        this.right_arm.zRot += spread;
        this.left_arm.zRot -= spread;
        this.right_arm.xRot += (3.0F * Mth.sin(beat * 0.5F) * idle - 54.0F * sit) * DEGREES - reach;
        this.left_arm.xRot += reach - (3.0F * Mth.sin(beat * 0.5F) * idle + 54.0F * sit) * DEGREES;

        this.right_leg.y += drop - 0.5F * BabyAnimUtil.stepLift(swing) * walk + 2.4F * fall;
        this.left_leg.y += drop - 0.5F * BabyAnimUtil.stepLift(swing + Mth.PI) * walk + 2.4F * fall;
        this.right_leg.z -= 1.0F * sit;
        this.left_leg.z -= 1.0F * sit;
        this.right_leg.xRot += step - 86.0F * sit * DEGREES;
        this.left_leg.xRot -= step + 86.0F * sit * DEGREES;
        this.right_leg.yRot += 14.0F * sit * DEGREES;
        this.left_leg.yRot -= 14.0F * sit * DEGREES;
    }
}
