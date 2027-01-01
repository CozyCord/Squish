package net.cozystudios.squish.client.model.backport;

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
import net.minecraft.world.entity.animal.Wolf;
//? if <1.21.2 {
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.util.FastColor;
//?}

public class BabyWolfModel extends SquishModel<Wolf> {
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart tail;
    //? if <1.21.2 {
    private int tint = -1;
    //?}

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

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild(
            "head",
            CubeListBuilder.create()
                .texOffs(0, 12)
                .addBox(-2.99F, -3.25F, -3.0F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.025F))
                .texOffs(17, 12)
                .addBox(-1.5F, -0.24F, -5.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 18.25F, -4.0F)
        );
        head.addOrReplaceChild(
            "right_ear", CubeListBuilder.create().texOffs(0, 5).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F), PartPose.offset(-2.0F, -4.25F, -0.5F)
        );
        head.addOrReplaceChild(
            "left_ear", CubeListBuilder.create().texOffs(20, 5).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F), PartPose.offset(2.0F, -4.25F, -0.5F)
        );
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, -4.0F, 6.0F, 4.0F, 8.0F), PartPose.offset(0.0F, 19.0F, 0.0F));
        root.addOrReplaceChild(
            "right_hind_leg", CubeListBuilder.create().texOffs(0, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(-1.5F, 21.0F, 3.0F)
        );
        root.addOrReplaceChild(
            "left_hind_leg", CubeListBuilder.create().texOffs(8, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(1.5F, 21.0F, 3.0F)
        );
        root.addOrReplaceChild(
            "right_front_leg", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(-1.5F, 21.0F, -3.0F)
        );
        root.addOrReplaceChild(
            "left_front_leg", CubeListBuilder.create().texOffs(20, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F), PartPose.offset(1.5F, 21.0F, -3.0F)
        );
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 19.0F, 3.0F, -0.5236F, 0.0F, 0.0F));
        tail.addOrReplaceChild(
            "tail_r1",
            CubeListBuilder.create().texOffs(22, 16).addBox(-1.0F, -5.7F, -1.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offsetAndRotation(0.0F, -0.6F, 0.2F, -3.1F, 0.0F, 0.0F)
        );
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    protected void pose(Wolf wolf, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        if (wolf.isInSittingPose()) {
            this.sit();
        } else {
            this.rightHindLeg.xRot = BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
            this.leftHindLeg.xRot = BabyPoses.stride(limbSwing, limbSwingAmount, Mth.PI);
            this.rightFrontLeg.xRot = this.leftHindLeg.xRot;
            this.leftFrontLeg.xRot = this.rightHindLeg.xRot;
        }
        this.body.zRot = this.getShake(wolf, -0.16F);
        this.head.zRot = wolf.getHeadRollAngle(this.tickDelta) + this.getShake(wolf, 0.0F);
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        this.tail.zRot = this.getShake(wolf, -0.2F);
        this.tail.xRot = wolf.getTailAngle();
        this.tail.yRot = wolf.isAngry() ? 0.0F : BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
    }

    //? if <1.21.2 {
    public void tintNextDraw(int tint) {
        this.tint = tint;
    }

    @Override
    public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        super.renderToBuffer(matrices, vertices, light, overlay, FastColor.ARGB32.multiply(color, this.tint));
        this.tint = -1;
    }
    //?}

    private float getShake(Wolf wolf, float offset) {
        //? if >=1.21.2 {
        /*float progress = Mth.clamp((wolf.getShakeAnim(this.tickDelta) + offset) / 1.8F, 0.0F, 1.0F);
        return Mth.sin(progress * Mth.PI) * Mth.sin(progress * Mth.PI * 11.0F) * 0.15F * Mth.PI;
        *///?} else {
        return wolf.getBodyRollAngle(this.tickDelta, offset);
        //?}
    }

    private void sit() {
        this.body.xRot = -Mth.PI / 4.0F;
        this.body.y += 2.0F;
        this.body.z -= 1.0F;
        this.tail.y += 4.5F;
        this.tail.z -= 1.0F;
        this.rightHindLeg.xRot = Mth.PI * 1.5F;
        this.rightHindLeg.y += 3.35F;
        this.rightHindLeg.z -= 2.5F;
        this.leftHindLeg.xRot = Mth.PI * 1.5F;
        this.leftHindLeg.y += 3.35F;
        this.leftHindLeg.z -= 2.5F;
        this.rightFrontLeg.xRot = 5.811947F;
        this.rightFrontLeg.x += 0.005F;
        this.rightFrontLeg.y += 0.5F;
        this.leftFrontLeg.xRot = 5.811947F;
        this.leftFrontLeg.x -= 0.005F;
        this.leftFrontLeg.y += 0.5F;
    }
}
