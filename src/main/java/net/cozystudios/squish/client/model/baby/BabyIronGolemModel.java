package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.registry.entity.BabyIronGolemEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class BabyIronGolemModel extends SinglePartEntityModel<BabyIronGolemEntity> {

    private static final float DEGREES = MathHelper.RADIANS_PER_DEGREE;

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart nose;
    private final ModelPart body;
    private final ModelPart body2;
    private final ModelPart right_arm;
    private final ModelPart left_arm;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart poppy_anchor;
    private float tickDelta;

    public BabyIronGolemModel(ModelPart root) {
        this.root = root;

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

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData modelPartData = modelData.getRoot();

        ModelPartData head = modelPartData.addChild("head",
                ModelPartBuilder.create().uv(0, 6)
                        .cuboid(-1.5F, -3.0F, -1.0F, 3.0F, 3.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 17.0F, 0.0F));

        head.addChild("poppy_anchor",
                ModelPartBuilder.create(),
                ModelTransform.pivot(-3F, -3F, 4F));

        head.addChild("nose",
                ModelPartBuilder.create()
                        .uv(0, 18)
                        .cuboid(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, -0.5F, -1.0F));

        modelPartData.addChild("body",
                ModelPartBuilder.create().uv(0, 0)
                        .cuboid(-2.0F, -1.5F, -1.5F, 4.0F, 3.0F, 3.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 18.5F, 0.0F));

        modelPartData.addChild("body2",
                ModelPartBuilder.create().uv(10, 6)
                        .cuboid(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new Dilation(0.0F)),
                ModelTransform.pivot(0.0F, 20.0F, 0.0F));

        modelPartData.addChild("right_arm",
                ModelPartBuilder.create().uv(10, 9)
                        .cuboid(-1.0F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.pivot(-2.0F, 17.0F, 0.0F));

        modelPartData.addChild("left_arm",
                ModelPartBuilder.create().uv(0, 11)
                        .cuboid(0.0F, 0.0F, -0.5F, 1.0F, 6.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.pivot(2.0F, 17.0F, 0.0F));

        modelPartData.addChild("left_leg",
                ModelPartBuilder.create().uv(4, 11)
                        .cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.pivot(1.0F, 21.0F, 0.0F));

        modelPartData.addChild("right_leg",
                ModelPartBuilder.create().uv(14, 0)
                        .cuboid(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new Dilation(0.0F)),
                ModelTransform.pivot(-1.0F, 21.0F, 0.0F));

        return TexturedModelData.of(modelData, 32, 32);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void animateModel(BabyIronGolemEntity entity, float limbSwing, float limbSwingAmount, float tickDelta) {
        this.tickDelta = tickDelta;
    }

    @Override
    public void setAngles(BabyIronGolemEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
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
        float step = 34.0F * cos * walk * DEGREES;
        float fall = BabyAnimUtil.strideDrop(1.075F, 86.0F * sit * DEGREES);
        float drop = BabyAnimUtil.strideDrop(3.0F, step);

        this.body.pivotY += (0.15F - 0.15F * MathHelper.cos(beat)) * idle + drop + 2.7F * fall;
        this.body.pitch += 3.0F * walk * DEGREES;
        this.body.yaw += 6.0F * cos * walk * DEGREES;
        this.body.roll += (1.5F * MathHelper.cos(beat) * idle + 6.0F * sin * walk) * DEGREES;
        BabyAnimUtil.pivotAt(this.body, 21.0F);
        BabyAnimUtil.carry(this.body, this.body2, this.head, this.right_arm, this.left_arm);

        this.head.pitch -= (4.0F * MathHelper.sin(beat) * idle + 5.0F * cosDouble * walk + 3.0F * walk) * DEGREES;
        this.head.yaw -= this.body.yaw;
        this.head.roll += (2.0F * MathHelper.sin(beat * 0.5F) * idle + 2.0F * sinDouble * walk) * DEGREES - this.body.roll * 0.5F;

        float spread = ((4.0F + 3.0F * MathHelper.sin(beat - 0.5F)) * idle + 6.0F * sit) * DEGREES;
        float reach = 30.0F * MathHelper.cos(swing - 0.3F) * walk * DEGREES;
        this.right_arm.roll += spread;
        this.left_arm.roll -= spread;
        this.right_arm.pitch += (3.0F * MathHelper.sin(beat * 0.5F) * idle - 54.0F * sit) * DEGREES - reach;
        this.left_arm.pitch += reach - (3.0F * MathHelper.sin(beat * 0.5F) * idle + 54.0F * sit) * DEGREES;

        this.right_leg.pivotY += drop - 0.5F * BabyAnimUtil.stepLift(swing) * walk + 2.4F * fall;
        this.left_leg.pivotY += drop - 0.5F * BabyAnimUtil.stepLift(swing + MathHelper.PI) * walk + 2.4F * fall;
        this.right_leg.pivotZ -= 1.0F * sit;
        this.left_leg.pivotZ -= 1.0F * sit;
        this.right_leg.pitch += step - 86.0F * sit * DEGREES;
        this.left_leg.pitch -= step + 86.0F * sit * DEGREES;
        this.right_leg.yaw += 14.0F * sit * DEGREES;
        this.left_leg.yaw -= 14.0F * sit * DEGREES;
    }
}
