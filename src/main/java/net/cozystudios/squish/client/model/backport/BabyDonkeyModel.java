package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;

public class BabyDonkeyModel<T extends AbstractChestedHorse> extends BabyEquineModel<T> {

    public BabyDonkeyModel(ModelPart root) {
        super(root, root.getChild("body"));
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild(
            "body",
            CubeListBuilder.create().texOffs(0, 13).addBox(-5.0F, -3.0F, -7.0F, 8.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)),
            PartPose.offset(1.0F, 14.0F, 0.0F)
        );
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -1.5F, 6.5F));
        tail.addOrReplaceChild(
            "tail_r1",
            CubeListBuilder.create().texOffs(24, 33).addBox(-2.5F, -1.0F, -0.5F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0F)
        );
        body.addOrReplaceChild(
            "left_hind_leg",
            CubeListBuilder.create().texOffs(12, 44).addBox(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
            PartPose.offset(2.25F, 3.5F, 5.25F)
        );
        body.addOrReplaceChild(
            "right_hind_leg",
            CubeListBuilder.create().texOffs(0, 44).addBox(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
            PartPose.offset(-2.4F, 3.5F, 5.4F)
        );
        body.addOrReplaceChild(
            "left_front_leg",
            CubeListBuilder.create().texOffs(12, 33).addBox(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
            PartPose.offset(2.4F, 3.5F, -5.3F)
        );
        body.addOrReplaceChild(
            "right_front_leg",
            CubeListBuilder.create().texOffs(0, 33).addBox(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
            PartPose.offset(-2.4F, 3.5F, -5.4F)
        );
        PartDefinition neck = body.addOrReplaceChild("head_parts", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0F, -5.0F));
        neck.addOrReplaceChild(
            "neck_r1",
            CubeListBuilder.create().texOffs(30, 9).addBox(-3.0F, -6.0F, -3.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)),
            PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F)
        );
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -3.0F));
        head.addOrReplaceChild(
            "head_r1",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -3.6F, -8.4F, 6.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)),
            PartPose.offsetAndRotation(0.0F, -1.0F, 1.0F, 0.3927F, 0.0F, 0.0F)
        );
        head.addOrReplaceChild(
            "left_ear",
            CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -6.5F, -0.3F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)),
            PartPose.offsetAndRotation(2.0F, -3.5F, -1.0F, 0.48F, 0.0F, 0.48F)
        );
        head.addOrReplaceChild(
            "right_ear",
            CubeListBuilder.create().texOffs(22, 0).mirror().addBox(-2.0F, -6.5F, -0.3F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false),
            PartPose.offsetAndRotation(-2.0F, -3.5F, -1.0F, 0.48F, 0.0F, -0.48F)
        );
        body.addOrReplaceChild("right_chest", CubeListBuilder.create(), PartPose.offset(-1.0F, 10.0F, 0.0F));
        body.addOrReplaceChild("left_chest", CubeListBuilder.create(), PartPose.offset(-1.0F, 10.0F, 0.0F));
        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    protected void turnHead(float eating, float standing, float idle, float feeding, float pitch, float ageInTicks) {
        this.headParts.xRot = -standing * DEG_15
                + eating * (Mth.HALF_PI + Mth.sin(ageInTicks) * 0.05F)
                + idle * feeding * Mth.sin(ageInTicks) * 0.05F;
    }

    @Override
    protected void placeHead(float eating, float standing) {
        this.headParts.y = Mth.lerp(eating, this.headParts.y, -1.2F);
        this.headParts.z = Mth.lerp(standing, this.headParts.z, -3.6F);
    }

    @Override
    protected void placeHindLegs(float standing) {
        this.leftHindLeg.y = Mth.lerp(standing, this.leftHindLeg.y, -0.3F);
        this.rightHindLeg.y = Mth.lerp(standing, this.leftHindLeg.y, -0.3F);
    }

    @Override
    protected float getHindAngle() {
        return Mth.PI / 3.0F;
    }

    @Override
    protected float getFrontAngle() {
        return 0.0F;
    }

    @Override
    protected float getRearingLift() {
        return 1.0F;
    }

    @Override
    protected float getRearingReach() {
        return 0.5F;
    }

    @Override
    protected float getTailPitch() {
        return -Mth.PI / 4.0F;
    }
}
