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
import net.minecraft.world.entity.monster.Strider;

public class BabyStriderModel extends SquishModel<Strider> {
    private static final float SPEED = 1.5F;

    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private final ModelPart body;
    private final ModelPart frontBristle;
    private final ModelPart middleBristle;
    private final ModelPart backBristle;

    public BabyStriderModel(ModelPart root) {
        super(root);
        this.rightLeg = root.getChild("right_leg");
        this.leftLeg = root.getChild("left_leg");
        this.body = root.getChild("body");
        this.frontBristle = this.body.getChild("bristle2");
        this.middleBristle = this.body.getChild("bristle1");
        this.backBristle = this.body.getChild("bristle0");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild(
            "body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -3.75F, -4.0F, 7.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 16.75F, 0.0F)
        );
        root.addOrReplaceChild(
            "right_leg",
            CubeListBuilder.create().texOffs(0, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offset(-1.5F, 20.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "left_leg",
            CubeListBuilder.create().texOffs(8, 24).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
            PartPose.offset(1.5F, 20.0F, 0.0F)
        );
        body.addOrReplaceChild(
            "bristle0",
            CubeListBuilder.create().texOffs(0, 21).addBox(-3.5F, -2.5F, 0.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, -4.25F, 2.0F)
        );
        body.addOrReplaceChild(
            "bristle1",
            CubeListBuilder.create().texOffs(0, 18).addBox(-3.5F, -2.5F, 0.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, -4.25F, 0.0F)
        );
        body.addOrReplaceChild(
            "bristle2",
            CubeListBuilder.create().texOffs(0, 15).addBox(-3.5F, -2.5F, 0.0F, 7.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, -4.25F, -2.0F)
        );
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    protected void pose(Strider strider, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float amount = Math.min(limbSwingAmount, 0.25F);
        float stride = limbSwing * SPEED;
        float step = stride * 0.5F;
        if (!strider.isVehicle()) {
            this.body.xRot = headPitch * Mth.DEG_TO_RAD;
            this.body.yRot = netHeadYaw * Mth.DEG_TO_RAD;
        }
        this.body.zRot = 0.4F * Mth.sin(stride) * amount;
        this.body.y = 17.25F - 2.0F * Mth.cos(stride) * amount;
        this.leftLeg.xRot = Mth.sin(step) * 2.0F * amount;
        this.rightLeg.xRot = -this.leftLeg.xRot;
        this.leftLeg.zRot = Mth.PI / 18.0F * Mth.cos(step) * amount;
        this.rightLeg.zRot = -this.leftLeg.zRot;
        this.leftLeg.y = 20.0F - 4.0F * Mth.sin(step) * amount;
        this.rightLeg.y = 20.0F + 4.0F * Mth.sin(step) * amount;
        float flow = -Mth.cos(stride) * amount;
        this.frontBristle.xRot += flow * 0.6F + 0.1F * Mth.sin(ageInTicks * 0.4F);
        this.middleBristle.xRot += flow * 1.2F + 0.1F * Mth.sin(ageInTicks * 0.2F);
        this.backBristle.xRot += flow * 1.3F - 0.05F * Mth.sin(ageInTicks * 0.4F);
    }
}
