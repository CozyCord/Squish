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
import net.minecraft.world.entity.animal.Bee;

public class BabyBeeModel extends SquishModel<Bee> {
    private static final double STILL = 1.0E-7;

    private final ModelPart bone;
    private final ModelPart rightWing;
    private final ModelPart leftWing;
    private final ModelPart frontLegs;
    private final ModelPart middleLegs;
    private final ModelPart backLegs;
    private final ModelPart stinger;

    public BabyBeeModel(ModelPart root) {
        super(root);
        this.bone = root.getChild("bone");
        this.stinger = this.bone.getChild("body").getChild("stinger");
        this.rightWing = this.bone.getChild("right_wing");
        this.leftWing = this.bone.getChild("left_wing");
        this.frontLegs = this.bone.getChild("front_legs");
        this.middleLegs = this.bone.getChild("middle_legs");
        this.backLegs = this.bone.getChild("back_legs");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition bone = root.addOrReplaceChild(
            "bone",
            CubeListBuilder.create()
                .texOffs(6, 12)
                .addBox(1.0F, -1.6667F, -2.1633F, 1.0F, 2.0F, 2.0F)
                .texOffs(0, 12)
                .addBox(-2.0F, -1.6667F, -2.1933F, 1.0F, 2.0F, 2.0F),
            PartPose.offset(0.0F, 19.6667F, -1.8567F)
        );
        PartDefinition body = bone.addOrReplaceChild(
            "body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.0F, -2.5F, 4.0F, 4.0F, 5.0F), PartPose.offset(0.0F, 1.3333F, 2.3567F)
        );
        body.addOrReplaceChild("stinger", CubeListBuilder.create().texOffs(13, 2).addBox(0.0F, -0.5F, 0.0F, 0.0F, 1.0F, 1.0F), PartPose.offset(0.0F, 0.5F, 2.5F));
        bone.addOrReplaceChild(
            "right_wing",
            CubeListBuilder.create().texOffs(3, 9).addBox(-3.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F),
            PartPose.offsetAndRotation(-1.0F, -0.6667F, 0.8567F, 0.2182F, 0.3491F, 0.0F)
        );
        bone.addOrReplaceChild(
            "left_wing",
            CubeListBuilder.create().texOffs(-3, 9).mirror().addBox(0.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F).mirror(false),
            PartPose.offsetAndRotation(1.0F, -0.6667F, 0.8567F, 0.2182F, -0.3491F, 0.0F)
        );
        bone.addOrReplaceChild(
            "front_legs", CubeListBuilder.create().texOffs(13, 0).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 0.0F), PartPose.offset(0.0F, 3.3333F, 1.8567F)
        );
        bone.addOrReplaceChild(
            "middle_legs", CubeListBuilder.create().texOffs(13, 1).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 0.0F), PartPose.offset(0.0F, 3.3333F, 2.8567F)
        );
        bone.addOrReplaceChild(
            "back_legs", CubeListBuilder.create().texOffs(13, 2).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 0.0F), PartPose.offset(0.0F, 3.3333F, 3.8567F)
        );
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    protected void pose(Bee bee, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.stinger.visible = !bee.hasStung();
        if (!bee.onGround() || bee.getDeltaMovement().lengthSqr() >= STILL) this.fly(ageInTicks, bee.isAngry());
        float roll = bee.getRollAmount(this.tickDelta);
        if (roll > 0.0F) this.bone.xRot = BabyPoses.turnTo(roll, this.bone.xRot, 3.0915928F);
    }

    private void fly(float ageInTicks, boolean angry) {
        this.rightWing.yRot = 0.0F;
        this.rightWing.zRot = Mth.cos(ageInTicks * 120.32113F * Mth.DEG_TO_RAD) * Mth.PI * 0.15F;
        this.leftWing.xRot = this.rightWing.xRot;
        this.leftWing.yRot = this.rightWing.yRot;
        this.leftWing.zRot = -this.rightWing.zRot;
        this.frontLegs.xRot = Mth.PI / 4.0F;
        this.middleLegs.xRot = Mth.PI / 4.0F;
        this.backLegs.xRot = Mth.PI / 4.0F;
        if (angry) return;
        float bob = Mth.cos(ageInTicks * 0.18F);
        this.bone.xRot = 0.1F + bob * Mth.PI * 0.025F;
        this.bone.y -= bob * 0.9F;
        this.frontLegs.xRot = -bob * Mth.PI * 0.1F + Mth.PI / 8.0F;
        this.backLegs.xRot = -bob * Mth.PI * 0.05F + Mth.PI / 4.0F;
    }
}
