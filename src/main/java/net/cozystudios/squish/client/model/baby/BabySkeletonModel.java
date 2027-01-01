package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.registry.entity.BabySkeletonEntity;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class BabySkeletonModel extends EntityModel<BabySkeletonEntity> {

    private static final float DEGREES = MathHelper.RADIANS_PER_DEGREE;

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart[] parts;
    private float tickDelta;

    public BabySkeletonModel(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.parts = new ModelPart[]{this.head, this.body, this.leftLeg, this.rightLeg, this.leftArm, this.rightArm};
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        ModelPartData head = modelPartData.addChild("head", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 12.0F, 0.0F));
        head.addChild("head_r1", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        ModelPartData body = modelPartData.addChild("body", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 17.0F, 0.0F));
        body.addChild("body_r1", ModelPartBuilder.create().uv(0, 12).cuboid(-2.0F, -5.0F, -1.0F, 4.0F, 5.0F, 2.0F, new Dilation(0.0F))
                .uv(16, 20).cuboid(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        ModelPartData rightLeg = modelPartData.addChild("right_leg", ModelPartBuilder.create(), ModelTransform.pivot(1.3F, 18.0F, 0.0F));
        rightLeg.addChild("right_leg_r1", ModelPartBuilder.create().uv(0, 19).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        ModelPartData leftLeg = modelPartData.addChild("left_leg", ModelPartBuilder.create(), ModelTransform.pivot(-1.3F, 18.0F, 0.0F));
        leftLeg.addChild("left_leg_r1", ModelPartBuilder.create().uv(12, 12).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        ModelPartData rightArm = modelPartData.addChild("right_arm", ModelPartBuilder.create(), ModelTransform.pivot(4.0F, 12.0F, 0.0F));
        rightArm.addChild("right_arm_r1", ModelPartBuilder.create().uv(20, 12).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        ModelPartData leftArm = modelPartData.addChild("left_arm", ModelPartBuilder.create(), ModelTransform.pivot(-4.0F, 12.0F, 0.0F));
        leftArm.addChild("left_arm_r1", ModelPartBuilder.create().uv(8, 20).cuboid(-2.0F, 0.0F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

        return TexturedModelData.of(modelData, 32, 32);
    }

    @Override
    public void animateModel(BabySkeletonEntity entity, float limbSwing, float limbSwingAmount, float tickDelta) {
        this.tickDelta = tickDelta;
    }

    @Override
    public void setAngles(BabySkeletonEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float sit = BabyAnimUtil.smooth(entity.getSitProgress(this.tickDelta));
        this.pose(ageInTicks, 1.0F, limbSwing * BabyAnimUtil.WALK_CYCLE, BabyAnimUtil.walkWeight(limbSwingAmount, sit), sit);
        BabyAnimUtil.applyHeadRotation(this.head, netHeadYaw, headPitch);
    }

    private void pose(float age, float idle, float swing, float walk, float sit) {
        for (ModelPart part : this.parts) part.resetTransform();

        float beat = age * 0.05F * MathHelper.PI;
        float sin = MathHelper.sin(swing);
        float cos = MathHelper.cos(swing);
        float sinDouble = MathHelper.sin(swing * 2.0F);
        float cosDouble = MathHelper.cos(swing * 2.0F);
        float step = 38.0F * cos * walk * DEGREES;
        float fall = BabyAnimUtil.strideDrop(1.075F, 86.0F * sit * DEGREES);
        float drop = BabyAnimUtil.strideDrop(6.0F, step);

        this.body.pivotY += (0.2F - 0.2F * MathHelper.cos(beat)) * idle + drop + 5.9F * fall;
        this.body.pitch += 3.0F * walk * DEGREES;
        this.body.yaw += 6.0F * cos * walk * DEGREES;
        this.body.roll += (2.0F * MathHelper.cos(beat) * idle + 4.0F * sin * walk) * DEGREES;
        BabyAnimUtil.pivotAt(this.body, 18.0F);
        BabyAnimUtil.carry(this.body, this.head, this.leftArm, this.rightArm);

        this.head.pitch -= (5.0F * MathHelper.sin(beat) * idle + 5.0F * cosDouble * walk + 3.0F * walk) * DEGREES;
        this.head.yaw -= this.body.yaw;
        this.head.roll += (2.0F * MathHelper.sin(beat * 0.5F) * idle + 2.0F * sinDouble * walk) * DEGREES - this.body.roll * 0.5F;

        float spread = ((5.0F + 5.0F * MathHelper.sin(beat - 0.3F)) * idle + 6.0F * sit) * DEGREES;
        float reach = 36.0F * MathHelper.cos(swing - 0.2F) * walk * DEGREES;
        this.leftArm.roll += spread;
        this.rightArm.roll -= spread;
        this.leftArm.pitch += (3.0F * MathHelper.sin(beat * 0.5F) * idle - 36.0F * sit) * DEGREES - reach;
        this.rightArm.pitch += reach - (3.0F * MathHelper.sin(beat * 0.5F) * idle + 36.0F * sit) * DEGREES;

        this.leftLeg.pivotY += drop - 0.9F * BabyAnimUtil.stepLift(swing) * walk + 4.8F * fall;
        this.rightLeg.pivotY += drop - 0.9F * BabyAnimUtil.stepLift(swing + MathHelper.PI) * walk + 4.8F * fall;
        this.leftLeg.pivotZ -= 1.0F * sit;
        this.rightLeg.pivotZ -= 1.0F * sit;
        this.leftLeg.pitch += step - 86.0F * sit * DEGREES;
        this.rightLeg.pitch -= step + 86.0F * sit * DEGREES;
        this.leftLeg.yaw += 16.0F * sit * DEGREES;
        this.rightLeg.yaw -= 16.0F * sit * DEGREES;

        float burst = Math.max(0.0F, MathHelper.sin(age * MathHelper.TAU / 80.0F) - 0.9F) * 10.0F * idle;
        float rattle = MathHelper.sin(age * MathHelper.TAU * 0.25F) * 5.0F * burst * DEGREES;
        this.head.roll += rattle;
        this.leftArm.roll += rattle;
        this.rightArm.roll += rattle;
    }

    //? if >1.20.4 {
    /*@Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, int color) {
        head.render(matrices, vertexConsumer, light, overlay, color);
        body.render(matrices, vertexConsumer, light, overlay, color);
        leftLeg.render(matrices, vertexConsumer, light, overlay, color);
        rightLeg.render(matrices, vertexConsumer, light, overlay, color);
        leftArm.render(matrices, vertexConsumer, light, overlay, color);
        rightArm.render(matrices, vertexConsumer, light, overlay, color);
    }
    *///?} else {
    @Override
    public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
        head.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
        body.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
        leftLeg.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
        rightLeg.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
        leftArm.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
        rightArm.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
    }
    //?}
}
