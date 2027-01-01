package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.registry.entity.BabyEndermanEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BabyEndermanModel extends SquishModel<BabyEndermanEntity> {

    private static final float DEGREES = Mth.DEG_TO_RAD;

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart[] parts;

    public BabyEndermanModel(ModelPart root) {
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

        modelPartData.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));

        modelPartData.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 12).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 14.0F, 0.0F));

        modelPartData.addOrReplaceChild("left_leg", CubeListBuilder.create()
                        .texOffs(0, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-1.5F, 19.0F, 0.0F));

        modelPartData.addOrReplaceChild("right_leg", CubeListBuilder.create()
                        .texOffs(0, 21).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(1.5F, 19.0F, 0.0F));

        modelPartData.addOrReplaceChild("left_arm", CubeListBuilder.create()
                        .texOffs(20, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-3.5F, 14.0F, 0.0F));

        modelPartData.addOrReplaceChild("right_arm", CubeListBuilder.create()
                        .texOffs(20, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(3.5F, 14.0F, 0.0F));

        return LayerDefinition.create(modelData, 32, 32);
    }

    @Override
    protected void pose(BabyEndermanEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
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
        float step = 36.0F * cos * walk * DEGREES;
        float fall = BabyAnimUtil.strideDrop(1.075F, 86.0F * sit * DEGREES);
        float drop = BabyAnimUtil.strideDrop(5.0F, step);

        this.body.y += (0.2F - 0.2F * Mth.cos(beat)) * idle + drop + 4.8F * fall;
        this.body.xRot += 4.0F * walk * DEGREES;
        this.body.yRot += 5.0F * cos * walk * DEGREES;
        this.body.zRot += (1.5F * Mth.cos(beat) * idle + 4.0F * sin * walk) * DEGREES;
        BabyAnimUtil.pivotAt(this.body, 19.0F);
        BabyAnimUtil.carry(this.body, this.head, this.leftArm, this.rightArm);

        this.head.xRot -= (4.0F * Mth.sin(beat) * idle + 5.0F * cosDouble * walk + 4.0F * walk) * DEGREES;
        this.head.yRot -= this.body.yRot;
        this.head.zRot += (4.0F * Mth.sin(beat * 0.5F) * idle + 2.0F * sinDouble * walk) * DEGREES - this.body.zRot * 0.5F;

        float spread = ((5.0F + 4.0F * Mth.sin(beat - 0.6F)) * idle + 6.0F * sit) * DEGREES;
        float reach = 26.0F * Mth.cos(swing - 0.4F) * walk * DEGREES;
        this.leftArm.zRot += spread;
        this.rightArm.zRot -= spread;
        this.leftArm.xRot += (5.0F * Mth.sin(beat * 0.5F) * idle - 58.0F * sit) * DEGREES - reach;
        this.rightArm.xRot += reach - (5.0F * Mth.sin(beat * 0.5F) * idle + 58.0F * sit) * DEGREES;

        this.leftLeg.y += drop - 0.8F * BabyAnimUtil.stepLift(swing) * walk + 4.3F * fall;
        this.rightLeg.y += drop - 0.8F * BabyAnimUtil.stepLift(swing + Mth.PI) * walk + 4.3F * fall;
        this.leftLeg.z -= 1.0F * sit;
        this.rightLeg.z -= 1.0F * sit;
        this.leftLeg.xRot += step - 86.0F * sit * DEGREES;
        this.rightLeg.xRot -= step + 86.0F * sit * DEGREES;
        this.leftLeg.yRot += 14.0F * sit * DEGREES;
        this.rightLeg.yRot -= 14.0F * sit * DEGREES;
    }

}
