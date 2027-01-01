package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyFoxAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.FoxEntity;
import net.minecraft.util.math.MathHelper;

public class BabyFoxModel extends SquishModel<FoxEntity> {
    private static final float CROUCH_DEPTH = 5.0F / 3.0F;
    public final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart tail;
    private final BabyAnimation.Rig walk;
    private float kicking;

    public BabyFoxModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.tail = this.body.getChild("tail");
        this.walk = BabyFoxAnimations.WALK.rig(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData root = meshdefinition.getRoot();
        root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-3.0F, -2.125F, -5.125F, 6.0F, 5.0F, 5.0F, new Dilation(0.0F))
                .uv(18, 20)
                .cuboid(-1.0F, 0.875F, -7.125F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F))
                .uv(22, 8)
                .cuboid(-3.0F, -4.125F, -4.125F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F))
                .uv(22, 11)
                .cuboid(1.0F, -4.125F, -4.125F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 18.125F, 0.125F)
        );
        root.addChild(
            "right_hind_leg",
            ModelPartBuilder.create().uv(22, 4).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-1.5F, 22.0F, 4.0F)
        );
        root.addChild(
            "left_hind_leg",
            ModelPartBuilder.create().uv(22, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(1.5F, 22.0F, 4.0F)
        );
        root.addChild(
            "right_front_leg",
            ModelPartBuilder.create().uv(22, 4).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-1.5F, 22.0F, 0.0F)
        );
        root.addChild(
            "left_front_leg",
            ModelPartBuilder.create().uv(22, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(1.5F, 22.0F, 0.0F)
        );
        ModelPartData body = root.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 10).cuboid(-2.5F, -2.0F, -3.0F, 5.0F, 4.0F, 6.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 20.0F, 2.0F)
        );
        body.addChild(
            "tail",
            ModelPartBuilder.create().uv(0, 20).cuboid(-1.5F, -1.48F, -1.0F, 3.0F, 3.0F, 6.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, -0.5F, 3.0F)
        );
        return TexturedModelData.of(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(FoxEntity fox, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        boolean crouching = fox.isInSneakingPose();
        boolean sleeping = fox.isSleeping();
        boolean faceplanted = fox.isWalking();
        this.showLegs(!sleeping || crouching);
        this.head.roll = fox.getHeadRoll(this.tickDelta);
        this.walk.walk(limbSwing, limbSwingAmount, 1.0F, 2.5F);
        if (crouching) {
            this.crouch(fox.getBodyRotationHeightOffset(this.tickDelta) * CROUCH_DEPTH, ageInTicks);
        } else if (sleeping) {
            this.sleep();
        } else if (fox.isSitting()) {
            this.sit();
        }
        if (sleeping) {
            this.head.pitch = 0.0F;
            this.head.yaw = -MathHelper.PI * 2.0F / 3.0F;
            this.head.roll = MathHelper.cos(ageInTicks * 0.027F) / 22.0F;
        } else if (!faceplanted && !crouching) {
            this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
            this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        }
        if (faceplanted) this.kick();
    }

    private void showLegs(boolean visible) {
        this.rightHindLeg.visible = visible;
        this.leftHindLeg.visible = visible;
        this.rightFrontLeg.visible = visible;
        this.leftFrontLeg.visible = visible;
    }

    private void crouch(float amount, float ageInTicks) {
        this.body.pitch += 0.10471976F;
        this.body.pivotY += amount / 6.0F;
        this.head.pivotY += amount * 0.5F;
        float wiggle = MathHelper.cos(ageInTicks) * 0.05F;
        this.body.yaw = wiggle;
        this.rightHindLeg.roll = wiggle;
        this.leftHindLeg.roll = wiggle;
        this.rightFrontLeg.roll = wiggle / 2.0F;
        this.leftFrontLeg.roll = wiggle / 2.0F;
    }

    private void sleep() {
        this.body.roll = -MathHelper.HALF_PI;
        this.body.pitch = -MathHelper.PI / 18.0F;
        this.body.pivotX -= 1.5F;
        this.body.pivotY += 1.5F;
        this.body.pivotZ -= 1.5F;
        this.tail.pitch = -2.1816616F;
        this.tail.pivotX -= 0.7F;
        this.tail.pivotY += 0.9F;
        this.tail.pivotZ += 0.6F;
        this.head.pivotX -= 2.0F;
        this.head.pivotY += 2.8F;
        this.head.pivotZ -= 4.0F;
    }

    private void sit() {
        this.body.pitch = -0.959931F;
        this.body.pivotY += 1.5F;
        this.body.pivotZ -= 2.25F;
        this.tail.pitch = 0.95993114F;
        this.tail.pivotY -= 0.6F;
        this.tail.pivotZ -= 1.0F;
        this.head.pitch = 0.0F;
        this.head.yaw = 0.0F;
        this.head.pivotY -= 0.75F;
        this.rightFrontLeg.pitch = -MathHelper.PI / 12.0F;
        this.leftFrontLeg.pitch = -MathHelper.PI / 12.0F;
        this.rightFrontLeg.pivotZ -= 1.5F;
        this.leftFrontLeg.pivotZ -= 1.5F;
        this.rightFrontLeg.pivotX += 0.01F;
        this.leftFrontLeg.pivotX -= 0.01F;
        this.rightHindLeg.pivotZ -= 3.75F;
        this.leftHindLeg.pivotZ -= 3.75F;
        this.rightHindLeg.pivotX += 0.01F;
        this.leftHindLeg.pivotX -= 0.01F;
    }

    private void kick() {
        this.kicking += 0.67F;
        float swing = MathHelper.cos(this.kicking * 0.4662F) * 0.1F;
        this.rightHindLeg.pitch = swing;
        this.leftHindLeg.pitch = -swing;
        this.rightFrontLeg.pitch = -swing;
        this.leftFrontLeg.pitch = swing;
    }
}
