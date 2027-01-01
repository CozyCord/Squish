package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.registry.entity.BabyCreeperEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BabyCreeperModel extends SquishModel<BabyCreeperEntity> {

    private static final float DEGREES = Mth.DEG_TO_RAD;

    private final ModelPart upper_legs;
    private final ModelPart hind_legs;
    private final ModelPart body;
    private final ModelPart head;

    public BabyCreeperModel(ModelPart root) {
        super(root);
        this.upper_legs = root.getChild("upper_legs");
        this.hind_legs = root.getChild("hind_legs");
        this.body = root.getChild("body");
        this.head = root.getChild("head");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        modelPartData.addOrReplaceChild("upper_legs",
                CubeListBuilder.create()
                        .texOffs(12, 8).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 22.0F, -1.0F));

        modelPartData.addOrReplaceChild("hind_legs",
                CubeListBuilder.create()
                        .texOffs(12, 11).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 22.0F, 1.0F));

        modelPartData.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 8).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 19.0F, 0.0F));

        modelPartData.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-2.0F, -3.9F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 16.0F, 0.0F));

        return LayerDefinition.create(modelData, 32, 32);
    }

    @Override
    protected void pose(BabyCreeperEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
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
        float step = 38.0F * cos * walk * DEGREES;
        float fall = BabyAnimUtil.strideDrop(1.075F, 86.0F * sit * DEGREES);
        float drop = BabyAnimUtil.strideDrop(2.0F, step);

        this.body.y += (0.2F - 0.2F * Mth.cos(beat)) * idle + drop + 1.7F * fall;
        this.body.xRot -= 6.0F * sit * DEGREES;
        this.body.zRot += (1.5F * Mth.cos(beat) * idle + 5.0F * sin * walk) * DEGREES;
        this.body.yScale += 0.05F * cosDouble * walk;
        BabyAnimUtil.pivotAt(this.body, 22.0F);
        BabyAnimUtil.carry(this.body, this.head);

        this.head.xRot += (6.0F * sit - 4.0F * Mth.sin(beat) * idle - 5.0F * cosDouble * walk) * DEGREES;
        this.head.zRot += (3.0F * Mth.sin(beat * 0.5F) * idle + 2.0F * sinDouble * walk) * DEGREES - this.body.zRot * 0.5F;

        this.upper_legs.y += drop - 0.5F * BabyAnimUtil.stepLift(swing) * walk + 1.8F * fall;
        this.hind_legs.y += drop - 0.5F * BabyAnimUtil.stepLift(swing + Mth.PI) * walk + 1.8F * fall;
        this.upper_legs.xRot += step - 86.0F * sit * DEGREES;
        this.hind_legs.xRot += 86.0F * sit * DEGREES - step;
    }
}
