package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cat;

public class BabyFelineModel<T extends Animal> extends SquishModel<T> {
    private static final float DEG_45 = Mth.PI / 4.0F;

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

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        partdefinition.addOrReplaceChild(
            "head",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-2.5F, -3.0F, -2.875F, 5.0F, 4.0F, 4.0F)
                .texOffs(18, 0)
                .addBox(-2.0F, -4.0F, -0.875F, 1.0F, 1.0F, 2.0F)
                .texOffs(24, 0)
                .addBox(1.0F, -4.0F, -0.875F, 1.0F, 1.0F, 2.0F)
                .texOffs(18, 3)
                .addBox(-1.5F, -1.0F, -3.875F, 3.0F, 2.0F, 1.0F),
            PartPose.offset(0.0F, 20.0F, -3.125F)
        );
        partdefinition.addOrReplaceChild(
            "left_front_leg", CubeListBuilder.create().texOffs(18, 18).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), PartPose.offset(1.0F, 22.0F, -1.5F)
        );
        partdefinition.addOrReplaceChild(
            "right_front_leg", CubeListBuilder.create().texOffs(12, 18).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), PartPose.offset(-1.0F, 22.0F, -1.5F)
        );
        partdefinition.addOrReplaceChild(
            "left_hind_leg", CubeListBuilder.create().texOffs(18, 22).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), PartPose.offset(1.0F, 22.0F, 2.5F)
        );
        partdefinition.addOrReplaceChild(
            "body", CubeListBuilder.create().texOffs(0, 8).addBox(-2.0F, -1.5F, -3.5F, 4.0F, 3.0F, 7.0F), PartPose.offset(0.0F, 20.5F, 0.5F)
        );
        partdefinition.addOrReplaceChild(
            "right_hind_leg", CubeListBuilder.create().texOffs(12, 22).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 2.0F), PartPose.offset(-1.0F, 22.0F, 2.5F)
        );
        partdefinition.addOrReplaceChild(
            "tail1",
            CubeListBuilder.create().texOffs(0, 18).addBox(-0.5F, -0.107F, 0.0849F, 1.0F, 1.0F, 5.0F),
            PartPose.offsetAndRotation(0.0F, 19.107F, 3.9151F, -0.567232F, 0.0F, 0.0F)
        );
        partdefinition.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.ZERO);
        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(T feline, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        boolean crouching = feline.isCrouching();
        boolean sprinting = feline.isSprinting();
        if (crouching) {
            this.body.y += 0.5F;
            this.head.y += 1.0F;
            this.tail.y += 0.5F;
            this.tailTip.y -= 2.0F;
            this.tailTip.z += 1.0F;
            this.tail.xRot = Mth.HALF_PI;
            this.tailTip.xRot = Mth.HALF_PI;
        } else if (sprinting) {
            this.tailTip.y = this.tail.y;
            this.tailTip.z += 1.0F;
            this.tail.xRot = Mth.HALF_PI;
            this.tailTip.xRot = Mth.HALF_PI;
        }
        this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        Cat cat = feline instanceof Cat tamed ? tamed : null;
        if (cat != null && cat.isInSittingPose()) {
            this.sit();
        } else {
            this.walk(limbSwing, limbSwingAmount, crouching, sprinting);
        }
        if (cat == null) return;
        float lying = cat.getLieDownAmount(this.tickDelta);
        if (lying > 0.0F) this.lieDown(lying, cat.getLieDownAmountTail(this.tickDelta));
        float relaxed = cat.getRelaxStateOneAmount(this.tickDelta);
        if (relaxed > 0.0F) this.head.xRot = Mth.rotLerp(relaxed, this.head.xRot, -0.58177644F);
    }

    private void walk(float limbSwing, float limbSwingAmount, boolean crouching, boolean sprinting) {
        float gallop = sprinting ? 0.3F : Mth.PI;
        this.leftHindLeg.xRot = BabyPoses.swing(limbSwing, 0.0F) * limbSwingAmount;
        this.rightHindLeg.xRot = BabyPoses.swing(limbSwing, gallop) * limbSwingAmount;
        this.leftFrontLeg.xRot = BabyPoses.swing(limbSwing, sprinting ? Mth.PI + 0.3F : Mth.PI) * limbSwingAmount;
        this.rightFrontLeg.xRot = BabyPoses.swing(limbSwing, sprinting ? Mth.PI : 0.0F) * limbSwingAmount;
        float wag = sprinting ? Mth.PI / 10.0F : crouching ? 0.47123894F : DEG_45;
        this.tailTip.xRot = 1.7278761F + wag * Mth.cos(limbSwing) * limbSwingAmount;
    }

    private void sit() {
        this.body.xRot -= 0.43633232F;
        this.body.y += 1.25F;
        this.head.z += 0.75F;
        this.tail.xRot += 0.5454154F;
        this.tail.y += 4.0F;
        this.tail.z -= 0.9F;
        this.leftHindLeg.z -= 0.9F;
        this.rightHindLeg.z -= 0.9F;
    }

    private void lieDown(float amount, float tailAmount) {
        this.body.x += 1.0F;
        this.head.xRot = Mth.rotLerp(amount, this.head.xRot, Mth.PI / 18.0F);
        this.head.zRot = Mth.rotLerp(amount, this.head.zRot, -Mth.PI * 5.0F / 12.0F);
        this.head.x += 1.5F;
        this.head.y += 0.75F;
        this.head.z -= 0.5F;
        this.rightFrontLeg.xRot = -DEG_45;
        this.rightFrontLeg.x += 3.5F;
        this.rightFrontLeg.y -= 0.5F;
        this.leftFrontLeg.xRot = -Mth.HALF_PI;
        this.leftFrontLeg.x += 1.5F;
        this.leftFrontLeg.y -= 1.0F;
        this.leftFrontLeg.z -= 2.0F;
        this.rightHindLeg.xRot = Mth.PI * 2.0F / 9.0F;
        this.rightHindLeg.yRot = Mth.PI / 9.0F;
        this.rightHindLeg.zRot = -Mth.PI / 9.0F;
        this.rightHindLeg.x += 2.5F;
        this.rightHindLeg.y -= 0.25F;
        this.rightHindLeg.z += 0.5F;
        this.leftHindLeg.x += 1.5F;
        this.leftHindLeg.z -= 1.0F;
        this.tail.xRot += Mth.rotLerp(tailAmount, this.tail.xRot, -Mth.PI / 6.0F);
        this.tail.yRot += Mth.rotLerp(tailAmount, this.tail.yRot, 0.0F);
        this.tail.zRot += Mth.rotLerp(tailAmount, this.tail.zRot, -Mth.PI / 18.0F);
        this.tail.x += 1.0F;
        this.tail.y += 0.5F;
        this.tail.z -= 0.25F;
    }
}
