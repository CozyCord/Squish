package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyCamelAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.CamelEntity;
import net.minecraft.util.math.MathHelper;

public class BabyCamelModel extends SquishModel<CamelEntity> {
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

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData body = root.addChild(
            "body", ModelPartBuilder.create().uv(0, 14).cuboid(-4.5F, -4.0F, -8.0F, 9.0F, 8.0F, 16.0F), ModelTransform.pivot(0.0F, 7.0F, 0.0F)
        );
        body.addChild("tail", ModelPartBuilder.create().uv(50, 38).cuboid(-1.5F, -0.5F, 0.0F, 3.0F, 9.0F, 0.0F), ModelTransform.pivot(0.0F, -1.5F, 8.05F));
        ModelPartData head = body.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(20, 0)
                .cuboid(-2.5F, -3.0F, -7.5F, 5.0F, 5.0F, 7.0F)
                .uv(0, 0)
                .cuboid(-2.5F, -12.0F, -7.5F, 5.0F, 9.0F, 5.0F)
                .uv(0, 14)
                .cuboid(-2.5F, -12.0F, -10.5F, 5.0F, 4.0F, 3.0F),
            ModelTransform.pivot(0.0F, 1.0F, -7.5F)
        );
        head.addChild(
            "right_ear", ModelPartBuilder.create().uv(37, 0).cuboid(-3.0F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F), ModelTransform.pivot(-2.5F, -11.0F, -4.0F)
        );
        head.addChild(
            "left_ear", ModelPartBuilder.create().uv(47, 0).cuboid(0.0F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F), ModelTransform.pivot(2.5F, -11.0F, -4.0F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(36, 14).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), ModelTransform.pivot(-3.0F, 11.5F, -5.5F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(48, 14).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), ModelTransform.pivot(3.0F, 11.5F, -5.5F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(12, 38).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), ModelTransform.pivot(3.0F, 11.5F, 5.5F)
        );
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 38).cuboid(-1.5F, -0.5F, -1.5F, 3.0F, 13.0F, 3.0F), ModelTransform.pivot(-3.0F, 11.5F, 5.5F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void pose(CamelEntity camel, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float pitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);
        float cooldown = camel.getJumpCooldown() - this.tickDelta;
        if (cooldown > 0.0F) pitch = MathHelper.clamp(pitch + 45.0F * cooldown / 55.0F, -25.0F, 70.0F);
        this.head.yaw = MathHelper.clamp(netHeadYaw, -30.0F, 30.0F) * MathHelper.RADIANS_PER_DEGREE;
        this.head.pitch = pitch * MathHelper.RADIANS_PER_DEGREE;
        this.walk.walk(limbSwing, limbSwingAmount, 2.0F, 2.5F);
        this.sit.play(camel.sittingTransitionAnimationState, ageInTicks);
        this.sitPose.play(camel.sittingAnimationState, ageInTicks);
        this.standUp.play(camel.standingTransitionAnimationState, ageInTicks);
        this.idle.play(camel.idlingAnimationState, ageInTicks);
        this.dash.play(camel.dashingAnimationState, ageInTicks);
    }
}
