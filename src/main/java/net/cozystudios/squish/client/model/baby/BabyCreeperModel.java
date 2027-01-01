package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.registry.entity.BabyCreeperEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class BabyCreeperModel extends SinglePartEntityModel<BabyCreeperEntity> {

    private static final float DEGREES = MathHelper.RADIANS_PER_DEGREE;

    private final ModelPart root;
    private final ModelPart upper_legs;
    private final ModelPart hind_legs;
    private final ModelPart body;
    private final ModelPart head;
    private float tickDelta;

    public BabyCreeperModel(ModelPart root) {
        this.root = root;
        this.upper_legs = root.getChild("upper_legs");
        this.hind_legs = root.getChild("hind_legs");
        this.body = root.getChild("body");
        this.head = root.getChild("head");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        modelPartData.addChild("upper_legs",
                ModelPartBuilder.create()
                        .uv(12, 8).cuboid(-2.0F, 0.0F, -1.0F, 4.0F, 2.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 22.0F, -1.0F));

        modelPartData.addChild("hind_legs",
                ModelPartBuilder.create()
                        .uv(12, 11).cuboid(-2.0F, 0.0F, 0.0F, 4.0F, 2.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 22.0F, 1.0F));

        modelPartData.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 8).cuboid(-2.0F, -3.0F, -1.0F, 4.0F, 6.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 19.0F, 0.0F));

        modelPartData.addChild("head",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-2.0F, -3.9F, -2.0F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 16.0F, 0.0F));

        return TexturedModelData.of(modelData, 32, 32);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void animateModel(BabyCreeperEntity entity, float limbSwing, float limbSwingAmount, float tickDelta) {
        this.tickDelta = tickDelta;
    }

    @Override
    public void setAngles(BabyCreeperEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float sit = BabyAnimUtil.smooth(entity.getSitProgress(this.tickDelta));
        this.pose(ageInTicks, 1.0F, limbSwing * BabyAnimUtil.WALK_CYCLE, BabyAnimUtil.walkWeight(limbSwingAmount, sit), sit);
        BabyAnimUtil.applyHeadRotation(this.head, netHeadYaw, headPitch);
    }

    private void pose(float age, float idle, float swing, float walk, float sit) {
        BabyAnimUtil.reset(this.root);

        float beat = age * 0.05F * MathHelper.PI;
        float sin = MathHelper.sin(swing);
        float cos = MathHelper.cos(swing);
        float sinDouble = MathHelper.sin(swing * 2.0F);
        float cosDouble = MathHelper.cos(swing * 2.0F);
        float step = 38.0F * cos * walk * DEGREES;
        float fall = BabyAnimUtil.strideDrop(1.075F, 86.0F * sit * DEGREES);
        float drop = BabyAnimUtil.strideDrop(2.0F, step);

        this.body.pivotY += (0.2F - 0.2F * MathHelper.cos(beat)) * idle + drop + 1.7F * fall;
        this.body.pitch -= 6.0F * sit * DEGREES;
        this.body.roll += (1.5F * MathHelper.cos(beat) * idle + 5.0F * sin * walk) * DEGREES;
        this.body.yScale += 0.05F * cosDouble * walk;
        BabyAnimUtil.pivotAt(this.body, 22.0F);
        BabyAnimUtil.carry(this.body, this.head);

        this.head.pitch += (6.0F * sit - 4.0F * MathHelper.sin(beat) * idle - 5.0F * cosDouble * walk) * DEGREES;
        this.head.roll += (3.0F * MathHelper.sin(beat * 0.5F) * idle + 2.0F * sinDouble * walk) * DEGREES - this.body.roll * 0.5F;

        this.upper_legs.pivotY += drop - 0.5F * BabyAnimUtil.stepLift(swing) * walk + 1.8F * fall;
        this.hind_legs.pivotY += drop - 0.5F * BabyAnimUtil.stepLift(swing + MathHelper.PI) * walk + 1.8F * fall;
        this.upper_legs.pitch += step - 86.0F * sit * DEGREES;
        this.hind_legs.pitch += 86.0F * sit * DEGREES - step;
    }
}
