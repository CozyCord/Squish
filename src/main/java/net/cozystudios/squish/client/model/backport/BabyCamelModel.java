package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyCamelAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.camel.Camel;

public class BabyCamelModel extends SquishModel<Camel> {
    private final ModelPart head;
    private final BabyAnimation.Rig walk;
    private final BabyAnimation.Rig sit;
    private final BabyAnimation.Rig sitPose;
    private final BabyAnimation.Rig standUp;
    private final BabyAnimation.Rig idle;
    private final BabyAnimation.Rig dash;

    public BabyCamelModel(ModelPart root) {
        super(root);
        this.head = root.getChild("body").getChild("head");
        this.walk = BabyCamelAnimations.WALK.rig(root);
        this.sit = BabyCamelAnimations.SIT.rig(root);
        this.sitPose = BabyCamelAnimations.SIT_POSE.rig(root);
        this.standUp = BabyCamelAnimations.STAND_UP.rig(root);
        this.idle = BabyCamelAnimations.IDLE.rig(root);
        this.dash = BabyCamelAnimations.DASH.rig(root);
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild(
            "body", CubeListBuilder.create().texOffs(0, 14).addBox(-4.5F, -4.0F, -8.0F, 9.0F, 8.0F, 16.0F), PartPose.offset(0.0F, 7.0F, 0.0F)
        );
        body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(50, 38).addBox(-1.5F, -0.5F, 0.0F, 3.0F, 9.0F, 0.0F), PartPose.offset(0.0F, -1.5F, 8.05F));
        PartDefinition head = body.addOrReplaceChild(
            "head",
            CubeListBuilder.create()
                .texOffs(20, 0)
                .addBox(-2.5F, -3.0F, -7.5F, 5.0F, 5.0F, 7.0F)
                .texOffs(0, 0)
                .addBox(-2.5F, -12.0F, -7.5F, 5.0F, 9.0F, 5.0F)
                .texOffs(0, 14)
                .addBox(-2.5F, -12.0F, -10.5F, 5.0F, 4.0F, 3.0F),
            PartPose.offset(0.0F, 1.0F, -7.5F)
        );
        head.addOrReplaceChild(
            "right_ear", CubeListBuilder.create().texOffs(37, 0).addBox(-3.0F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F), PartPose.offset(-2.5F, -11.0F, -4.0F)
        );
        head.addOrReplaceChild(
            "left_ear", CubeListBuilder.create().texOffs(47, 0).addBox(0.0F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F), PartPose.offset(2.5F, -11.0F, -4.0F)
        );
        root.addOrReplaceChild(
            "right_front_leg", CubeListBuilder.create().texOffs(36, 14).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), PartPose.offset(-3.0F, 11.5F, -5.5F)
        );
        root.addOrReplaceChild(
            "left_front_leg", CubeListBuilder.create().texOffs(48, 14).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), PartPose.offset(3.0F, 11.5F, -5.5F)
        );
        root.addOrReplaceChild(
            "left_hind_leg", CubeListBuilder.create().texOffs(12, 38).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), PartPose.offset(3.0F, 11.5F, 5.5F)
        );
        root.addOrReplaceChild(
            "right_hind_leg", CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), PartPose.offset(-3.0F, 11.5F, 5.5F)
        );
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    protected void pose(Camel camel, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float pitch = Mth.clamp(headPitch, -25.0F, 45.0F);
        float cooldown = camel.getJumpCooldown() - this.tickDelta;
        if (cooldown > 0.0F) pitch = Mth.clamp(pitch + 45.0F * cooldown / 55.0F, -25.0F, 70.0F);
        this.head.yRot = Mth.clamp(netHeadYaw, -30.0F, 30.0F) * Mth.DEG_TO_RAD;
        this.head.xRot = pitch * Mth.DEG_TO_RAD;
        this.walk.walk(limbSwing, limbSwingAmount, 2.0F, 2.5F);
        this.sit.play(camel.sitAnimationState, ageInTicks);
        this.sitPose.play(camel.sitPoseAnimationState, ageInTicks);
        this.standUp.play(camel.sitUpAnimationState, ageInTicks);
        this.idle.play(camel.idleAnimationState, ageInTicks);
        this.dash.play(camel.dashAnimationState, ageInTicks);
    }
}
