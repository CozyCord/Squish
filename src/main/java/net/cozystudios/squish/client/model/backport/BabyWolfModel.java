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
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.util.math.MathHelper;

public class BabyWolfModel extends SquishModel<WolfEntity> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart tail;
    private float tint = 1.0F;

    public BabyWolfModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.tail = root.getChild("tail");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 12)
                .cuboid(-2.99F, -3.25F, -3.0F, 6.0F, 5.0F, 5.0F, new Dilation(0.025F))
                .uv(17, 12)
                .cuboid(-1.5F, -0.24F, -5.0F, 3.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 18.25F, -4.0F)
        );
        head.addChild(
            "right_ear", ModelPartBuilder.create().uv(0, 5).cuboid(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F), ModelTransform.pivot(-2.0F, -4.25F, -0.5F)
        );
        head.addChild(
            "left_ear", ModelPartBuilder.create().uv(20, 5).cuboid(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F), ModelTransform.pivot(2.0F, -4.25F, -0.5F)
        );
        root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -2.0F, -4.0F, 6.0F, 4.0F, 8.0F), ModelTransform.pivot(0.0F, 19.0F, 0.0F));
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 22).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(-1.5F, 21.0F, 3.0F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(8, 22).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(1.5F, 21.0F, 3.0F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(-1.5F, 21.0F, -3.0F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(20, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(1.5F, 21.0F, -3.0F)
        );
        ModelPartData tail = root.addChild("tail", ModelPartBuilder.create(), ModelTransform.of(0.0F, 19.0F, 3.0F, -0.5236F, 0.0F, 0.0F));
        tail.addChild(
            "tail_r1",
            ModelPartBuilder.create().uv(22, 16).cuboid(-1.0F, -5.7F, -1.0F, 2.0F, 6.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.of(0.0F, -0.6F, 0.2F, -3.1F, 0.0F, 0.0F)
        );
        return TexturedModelData.of(mesh, 32, 32);
    }

    @Override
    protected void pose(WolfEntity wolf, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        if (wolf.isInSittingPose()) {
            this.sit();
        } else {
            this.rightHindLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
            this.leftHindLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, MathHelper.PI);
            this.rightFrontLeg.pitch = this.leftHindLeg.pitch;
            this.leftFrontLeg.pitch = this.rightHindLeg.pitch;
        }
        this.body.roll = this.getShake(wolf, -0.16F);
        this.head.roll = wolf.getBegAnimationProgress(this.tickDelta) + this.getShake(wolf, 0.0F);
        this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        this.tail.roll = this.getShake(wolf, -0.2F);
        this.tail.pitch = wolf.getTailAngle();
        this.tail.yaw = wolf.hasAngerTime() ? 0.0F : BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
    }

    public void tintNextDraw(float tint) {
        this.tint = tint;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha) {
        super.render(matrices, vertices, light, overlay, red * this.tint, green * this.tint, blue * this.tint, alpha);
        this.tint = 1.0F;
    }

    private float getShake(WolfEntity wolf, float offset) {
        return wolf.getShakeAnimationProgress(this.tickDelta, offset);
    }

    private void sit() {
        this.body.pitch = -MathHelper.PI / 4.0F;
        this.body.pivotY += 2.0F;
        this.body.pivotZ -= 1.0F;
        this.tail.pivotY += 4.5F;
        this.tail.pivotZ -= 1.0F;
        this.rightHindLeg.pitch = MathHelper.PI * 1.5F;
        this.rightHindLeg.pivotY += 3.35F;
        this.rightHindLeg.pivotZ -= 2.5F;
        this.leftHindLeg.pitch = MathHelper.PI * 1.5F;
        this.leftHindLeg.pivotY += 3.35F;
        this.leftHindLeg.pivotZ -= 2.5F;
        this.rightFrontLeg.pitch = 5.811947F;
        this.rightFrontLeg.pivotX += 0.005F;
        this.rightFrontLeg.pivotY += 0.5F;
        this.leftFrontLeg.pitch = 5.811947F;
        this.leftFrontLeg.pivotX -= 0.005F;
        this.leftFrontLeg.pivotY += 0.5F;
    }
}
