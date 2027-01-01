package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.registry.entity.BabySkeletonEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BabySkeletonModel extends SquishModel<BabySkeletonEntity> {

    private static final float DEGREES = Mth.DEG_TO_RAD;

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart[] parts;

    public BabySkeletonModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.parts = new ModelPart[]{this.head, this.body, this.leftLeg, this.rightLeg, this.leftArm, this.rightArm};
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition head = modelPartData.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 12.0F, 0.0F));
        head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition body = modelPartData.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 17.0F, 0.0F));
        body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 12).addBox(-2.0F, -5.0F, -1.0F, 4.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 20).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition rightLeg = modelPartData.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(1.3F, 18.0F, 0.0F));
        rightLeg.addOrReplaceChild("right_leg_r1", CubeListBuilder.create().texOffs(0, 19).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition leftLeg = modelPartData.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(-1.3F, 18.0F, 0.0F));
        leftLeg.addOrReplaceChild("left_leg_r1", CubeListBuilder.create().texOffs(12, 12).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition rightArm = modelPartData.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(4.0F, 12.0F, 0.0F));
        rightArm.addOrReplaceChild("right_arm_r1", CubeListBuilder.create().texOffs(20, 12).addBox(0.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        PartDefinition leftArm = modelPartData.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(-4.0F, 12.0F, 0.0F));
        leftArm.addOrReplaceChild("left_arm_r1", CubeListBuilder.create().texOffs(8, 20).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        return LayerDefinition.create(modelData, 32, 32);
    }

    @Override
    protected void pose(BabySkeletonEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float sit = BabyAnimUtil.smooth(entity.getSitProgress(this.tickDelta));
        this.pose(ageInTicks, 1.0F, limbSwing * BabyAnimUtil.WALK_CYCLE, BabyAnimUtil.walkWeight(limbSwingAmount, sit), sit);
        BabyAnimUtil.applyHeadRotation(this.head, netHeadYaw, headPitch);
    }

    private void pose(float age, float idle, float swing, float walk, float sit) {
        for (ModelPart part : this.parts) part.resetPose();

        float beat = age * 0.05F * Mth.PI;
        float sin = Mth.sin(swing);
        float cos = Mth.cos(swing);
        float sinDouble = Mth.sin(swing * 2.0F);
        float cosDouble = Mth.cos(swing * 2.0F);
        float step = 38.0F * cos * walk * DEGREES;
        float fall = BabyAnimUtil.strideDrop(1.075F, 86.0F * sit * DEGREES);
        float drop = BabyAnimUtil.strideDrop(6.0F, step);

        this.body.y += (0.2F - 0.2F * Mth.cos(beat)) * idle + drop + 5.9F * fall;
        this.body.xRot += 3.0F * walk * DEGREES;
        this.body.yRot += 6.0F * cos * walk * DEGREES;
        this.body.zRot += (2.0F * Mth.cos(beat) * idle + 4.0F * sin * walk) * DEGREES;
        BabyAnimUtil.pivotAt(this.body, 18.0F);
        BabyAnimUtil.carry(this.body, this.head, this.leftArm, this.rightArm);

        this.head.xRot -= (5.0F * Mth.sin(beat) * idle + 5.0F * cosDouble * walk + 3.0F * walk) * DEGREES;
        this.head.yRot -= this.body.yRot;
        this.head.zRot += (2.0F * Mth.sin(beat * 0.5F) * idle + 2.0F * sinDouble * walk) * DEGREES - this.body.zRot * 0.5F;

        float spread = ((5.0F + 5.0F * Mth.sin(beat - 0.3F)) * idle + 6.0F * sit) * DEGREES;
        float reach = 36.0F * Mth.cos(swing - 0.2F) * walk * DEGREES;
        this.leftArm.zRot += spread;
        this.rightArm.zRot -= spread;
        this.leftArm.xRot += (3.0F * Mth.sin(beat * 0.5F) * idle - 36.0F * sit) * DEGREES - reach;
        this.rightArm.xRot += reach - (3.0F * Mth.sin(beat * 0.5F) * idle + 36.0F * sit) * DEGREES;

        this.leftLeg.y += drop - 0.9F * BabyAnimUtil.stepLift(swing) * walk + 4.8F * fall;
        this.rightLeg.y += drop - 0.9F * BabyAnimUtil.stepLift(swing + Mth.PI) * walk + 4.8F * fall;
        this.leftLeg.z -= 1.0F * sit;
        this.rightLeg.z -= 1.0F * sit;
        this.leftLeg.xRot += step - 86.0F * sit * DEGREES;
        this.rightLeg.xRot -= step + 86.0F * sit * DEGREES;
        this.leftLeg.yRot += 16.0F * sit * DEGREES;
        this.rightLeg.yRot -= 16.0F * sit * DEGREES;

        float burst = Math.max(0.0F, Mth.sin(age * Mth.TWO_PI / 80.0F) - 0.9F) * 10.0F * idle;
        float rattle = Mth.sin(age * Mth.TWO_PI * 0.25F) * 5.0F * burst * DEGREES;
        this.head.zRot += rattle;
        this.leftArm.zRot += rattle;
        this.rightArm.zRot += rattle;
    }

}
