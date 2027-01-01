package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyFoxAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Fox;

public class BabyFoxModel extends SquishModel<Fox> {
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

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();
        root.addOrReplaceChild(
            "head",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-3.0F, -2.125F, -5.125F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(18, 20)
                .addBox(-1.0F, 0.875F, -7.125F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(22, 8)
                .addBox(-3.0F, -4.125F, -4.125F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(22, 11)
                .addBox(1.0F, -4.125F, -4.125F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 18.125F, 0.125F)
        );
        root.addOrReplaceChild(
            "right_hind_leg",
            CubeListBuilder.create().texOffs(22, 4).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offset(-1.5F, 22.0F, 4.0F)
        );
        root.addOrReplaceChild(
            "left_hind_leg",
            CubeListBuilder.create().texOffs(22, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offset(1.5F, 22.0F, 4.0F)
        );
        root.addOrReplaceChild(
            "right_front_leg",
            CubeListBuilder.create().texOffs(22, 4).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offset(-1.5F, 22.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "left_front_leg",
            CubeListBuilder.create().texOffs(22, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offset(1.5F, 22.0F, 0.0F)
        );
        PartDefinition body = root.addOrReplaceChild(
            "body",
            CubeListBuilder.create().texOffs(0, 10).addBox(-2.5F, -2.0F, -3.0F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 20.0F, 2.0F)
        );
        body.addOrReplaceChild(
            "tail",
            CubeListBuilder.create().texOffs(0, 20).addBox(-1.5F, -1.48F, -1.0F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, -0.5F, 3.0F)
        );
        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(Fox fox, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        boolean crouching = fox.isCrouching();
        boolean sleeping = fox.isSleeping();
        boolean faceplanted = fox.isFaceplanted();
        this.showLegs(!sleeping || crouching);
        this.head.zRot = fox.getHeadRollAngle(this.tickDelta);
        this.walk.walk(limbSwing, limbSwingAmount, 1.0F, 2.5F);
        if (crouching) {
            this.crouch(fox.getCrouchAmount(this.tickDelta) * CROUCH_DEPTH, ageInTicks);
        } else if (sleeping) {
            this.sleep();
        } else if (fox.isSitting()) {
            this.sit();
        }
        if (sleeping) {
            this.head.xRot = 0.0F;
            this.head.yRot = -Mth.PI * 2.0F / 3.0F;
            this.head.zRot = Mth.cos(ageInTicks * 0.027F) / 22.0F;
        } else if (!faceplanted && !crouching) {
            this.head.xRot = headPitch * Mth.DEG_TO_RAD;
            this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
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
        this.body.xRot += 0.10471976F;
        this.body.y += amount / 6.0F;
        this.head.y += amount * 0.5F;
        float wiggle = Mth.cos(ageInTicks) * 0.05F;
        this.body.yRot = wiggle;
        this.rightHindLeg.zRot = wiggle;
        this.leftHindLeg.zRot = wiggle;
        this.rightFrontLeg.zRot = wiggle / 2.0F;
        this.leftFrontLeg.zRot = wiggle / 2.0F;
    }

    private void sleep() {
        this.body.zRot = -Mth.HALF_PI;
        this.body.xRot = -Mth.PI / 18.0F;
        this.body.x -= 1.5F;
        this.body.y += 1.5F;
        this.body.z -= 1.5F;
        this.tail.xRot = -2.1816616F;
        this.tail.x -= 0.7F;
        this.tail.y += 0.9F;
        this.tail.z += 0.6F;
        this.head.x -= 2.0F;
        this.head.y += 2.8F;
        this.head.z -= 4.0F;
    }

    private void sit() {
        this.body.xRot = -0.959931F;
        this.body.y += 1.5F;
        this.body.z -= 2.25F;
        this.tail.xRot = 0.95993114F;
        this.tail.y -= 0.6F;
        this.tail.z -= 1.0F;
        this.head.xRot = 0.0F;
        this.head.yRot = 0.0F;
        this.head.y -= 0.75F;
        this.rightFrontLeg.xRot = -Mth.PI / 12.0F;
        this.leftFrontLeg.xRot = -Mth.PI / 12.0F;
        this.rightFrontLeg.z -= 1.5F;
        this.leftFrontLeg.z -= 1.5F;
        this.rightFrontLeg.x += 0.01F;
        this.leftFrontLeg.x -= 0.01F;
        this.rightHindLeg.z -= 3.75F;
        this.leftHindLeg.z -= 3.75F;
        this.rightHindLeg.x += 0.01F;
        this.leftHindLeg.x -= 0.01F;
    }

    private void kick() {
        this.kicking += 0.67F;
        float swing = Mth.cos(this.kicking * 0.4662F) * 0.1F;
        this.rightHindLeg.xRot = swing;
        this.leftHindLeg.xRot = -swing;
        this.rightFrontLeg.xRot = -swing;
        this.leftFrontLeg.xRot = swing;
    }
}
