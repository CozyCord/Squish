package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.util.math.MathHelper;

public class BabyFelineModel<T extends AnimalEntity> extends SquishModel<T> {
    private static final float DEG_45 = MathHelper.PI / 4.0F;

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tailTip;
    private final ModelPart leftHindLeg;
    private final ModelPart rightHindLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightFrontLeg;

    public BabyFelineModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.tail = root.getChild("tail1");
        this.tailTip = root.getChild("tail2");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData partdefinition = meshdefinition.getRoot();
        partdefinition.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-2.5F, -3.0F, -2.875F, 5.0F, 4.0F, 4.0F)
                .uv(18, 0)
                .cuboid(-2.0F, -4.0F, -0.875F, 1.0F, 1.0F, 2.0F)
                .uv(24, 0)
                .cuboid(1.0F, -4.0F, -0.875F, 1.0F, 1.0F, 2.0F)
                .uv(18, 3)
                .cuboid(-1.5F, -1.0F, -3.875F, 3.0F, 2.0F, 1.0F),
            ModelTransform.pivot(0.0F, 20.0F, -3.125F)
        );
        partdefinition.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(18, 18).cuboid(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), ModelTransform.pivot(1.0F, 22.0F, -1.5F)
        );
        partdefinition.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(12, 18).cuboid(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), ModelTransform.pivot(-1.0F, 22.0F, -1.5F)
        );
        partdefinition.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(18, 22).cuboid(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), ModelTransform.pivot(1.0F, 22.0F, 2.5F)
        );
        partdefinition.addChild(
            "body", ModelPartBuilder.create().uv(0, 8).cuboid(-2.0F, -1.5F, -3.5F, 4.0F, 3.0F, 7.0F), ModelTransform.pivot(0.0F, 20.5F, 0.5F)
        );
        partdefinition.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(12, 22).cuboid(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), ModelTransform.pivot(-1.0F, 22.0F, 2.5F)
        );
        partdefinition.addChild(
            "tail1",
            ModelPartBuilder.create().uv(0, 18).cuboid(-0.5F, -0.107F, 0.0849F, 1.0F, 1.0F, 5.0F),
            ModelTransform.of(0.0F, 19.107F, 3.9151F, -0.567232F, 0.0F, 0.0F)
        );
        partdefinition.addChild("tail2", ModelPartBuilder.create(), ModelTransform.NONE);
        return TexturedModelData.of(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(T feline, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        boolean crouching = feline.isInSneakingPose();
        boolean sprinting = feline.isSprinting();
        if (crouching) {
            this.body.pivotY += 0.5F;
            this.head.pivotY += 1.0F;
            this.tail.pivotY += 0.5F;
            this.tailTip.pivotY -= 2.0F;
            this.tailTip.pivotZ += 1.0F;
            this.tail.pitch = MathHelper.HALF_PI;
            this.tailTip.pitch = MathHelper.HALF_PI;
        } else if (sprinting) {
            this.tailTip.pivotY = this.tail.pivotY;
            this.tailTip.pivotZ += 1.0F;
            this.tail.pitch = MathHelper.HALF_PI;
            this.tailTip.pitch = MathHelper.HALF_PI;
        }
        this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        CatEntity cat = feline instanceof CatEntity tamed ? tamed : null;
        if (cat != null && cat.isInSittingPose()) {
            this.sit();
        } else {
            this.walk(limbSwing, limbSwingAmount, crouching, sprinting);
        }
        if (cat == null) return;
        float lying = cat.getSleepAnimation(this.tickDelta);
        if (lying > 0.0F) this.lieDown(lying, cat.getTailCurlAnimation(this.tickDelta));
        float relaxed = cat.getHeadDownAnimation(this.tickDelta);
        if (relaxed > 0.0F) this.head.pitch = MathHelper.lerpAngleDegrees(relaxed, this.head.pitch, -0.58177644F);
    }

    private void walk(float limbSwing, float limbSwingAmount, boolean crouching, boolean sprinting) {
        float gallop = sprinting ? 0.3F : MathHelper.PI;
        this.leftHindLeg.pitch = BabyPoses.swing(limbSwing, 0.0F) * limbSwingAmount;
        this.rightHindLeg.pitch = BabyPoses.swing(limbSwing, gallop) * limbSwingAmount;
        this.leftFrontLeg.pitch = BabyPoses.swing(limbSwing, sprinting ? MathHelper.PI + 0.3F : MathHelper.PI) * limbSwingAmount;
        this.rightFrontLeg.pitch = BabyPoses.swing(limbSwing, sprinting ? MathHelper.PI : 0.0F) * limbSwingAmount;
        float wag = sprinting ? MathHelper.PI / 10.0F : crouching ? 0.47123894F : DEG_45;
        this.tailTip.pitch = 1.7278761F + wag * MathHelper.cos(limbSwing) * limbSwingAmount;
    }

    private void sit() {
        this.body.pitch -= 0.43633232F;
        this.body.pivotY += 1.25F;
        this.head.pivotZ += 0.75F;
        this.tail.pitch += 0.5454154F;
        this.tail.pivotY += 4.0F;
        this.tail.pivotZ -= 0.9F;
        this.leftHindLeg.pivotZ -= 0.9F;
        this.rightHindLeg.pivotZ -= 0.9F;
    }

    private void lieDown(float amount, float tailAmount) {
        this.body.pivotX += 1.0F;
        this.head.pitch = MathHelper.lerpAngleDegrees(amount, this.head.pitch, MathHelper.PI / 18.0F);
        this.head.roll = MathHelper.lerpAngleDegrees(amount, this.head.roll, -MathHelper.PI * 5.0F / 12.0F);
        this.head.pivotX += 1.5F;
        this.head.pivotY += 0.75F;
        this.head.pivotZ -= 0.5F;
        this.rightFrontLeg.pitch = -DEG_45;
        this.rightFrontLeg.pivotX += 3.5F;
        this.rightFrontLeg.pivotY -= 0.5F;
        this.leftFrontLeg.pitch = -MathHelper.HALF_PI;
        this.leftFrontLeg.pivotX += 1.5F;
        this.leftFrontLeg.pivotY -= 1.0F;
        this.leftFrontLeg.pivotZ -= 2.0F;
        this.rightHindLeg.pitch = MathHelper.PI * 2.0F / 9.0F;
        this.rightHindLeg.yaw = MathHelper.PI / 9.0F;
        this.rightHindLeg.roll = -MathHelper.PI / 9.0F;
        this.rightHindLeg.pivotX += 2.5F;
        this.rightHindLeg.pivotY -= 0.25F;
        this.rightHindLeg.pivotZ += 0.5F;
        this.leftHindLeg.pivotX += 1.5F;
        this.leftHindLeg.pivotZ -= 1.0F;
        this.tail.pitch += MathHelper.lerpAngleDegrees(tailAmount, this.tail.pitch, -MathHelper.PI / 6.0F);
        this.tail.yaw += MathHelper.lerpAngleDegrees(tailAmount, this.tail.yaw, 0.0F);
        this.tail.roll += MathHelper.lerpAngleDegrees(tailAmount, this.tail.roll, -MathHelper.PI / 18.0F);
        this.tail.pivotX += 1.0F;
        this.tail.pivotY += 0.5F;
        this.tail.pivotZ -= 0.25F;
    }
}
