package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.util.math.MathHelper;

public class BabyBeeModel extends SquishModel<BeeEntity> {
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

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData bone = root.addChild(
            "bone",
            ModelPartBuilder.create()
                .uv(6, 12)
                .cuboid(1.0F, -1.6667F, -2.1633F, 1.0F, 2.0F, 2.0F)
                .uv(0, 12)
                .cuboid(-2.0F, -1.6667F, -2.1933F, 1.0F, 2.0F, 2.0F),
            ModelTransform.pivot(0.0F, 19.6667F, -1.8567F)
        );
        ModelPartData body = bone.addChild(
            "body", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -2.0F, -2.5F, 4.0F, 4.0F, 5.0F), ModelTransform.pivot(0.0F, 1.3333F, 2.3567F)
        );
        body.addChild("stinger", ModelPartBuilder.create().uv(13, 2).cuboid(0.0F, -0.5F, 0.0F, 0.0F, 1.0F, 1.0F), ModelTransform.pivot(0.0F, 0.5F, 2.5F));
        bone.addChild(
            "right_wing",
            ModelPartBuilder.create().uv(3, 9).cuboid(-3.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F),
            ModelTransform.of(-1.0F, -0.6667F, 0.8567F, 0.2182F, 0.3491F, 0.0F)
        );
        bone.addChild(
            "left_wing",
            ModelPartBuilder.create().uv(-3, 9).mirrored().cuboid(0.0F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F).mirrored(false),
            ModelTransform.of(1.0F, -0.6667F, 0.8567F, 0.2182F, -0.3491F, 0.0F)
        );
        bone.addChild(
            "front_legs", ModelPartBuilder.create().uv(13, 0).cuboid(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 0.0F), ModelTransform.pivot(0.0F, 3.3333F, 1.8567F)
        );
        bone.addChild(
            "middle_legs", ModelPartBuilder.create().uv(13, 1).cuboid(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 0.0F), ModelTransform.pivot(0.0F, 3.3333F, 2.8567F)
        );
        bone.addChild(
            "back_legs", ModelPartBuilder.create().uv(13, 2).cuboid(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 0.0F), ModelTransform.pivot(0.0F, 3.3333F, 3.8567F)
        );
        return TexturedModelData.of(mesh, 32, 32);
    }

    @Override
    protected void pose(BeeEntity bee, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.stinger.visible = !bee.hasStung();
        if (!bee.isOnGround() || bee.getVelocity().lengthSquared() >= STILL) this.fly(ageInTicks, bee.hasAngerTime());
        float roll = bee.getBodyPitch(this.tickDelta);
        if (roll > 0.0F) this.bone.pitch = BabyPoses.turnTo(roll, this.bone.pitch, 3.0915928F);
    }

    private void fly(float ageInTicks, boolean angry) {
        this.rightWing.yaw = 0.0F;
        this.rightWing.roll = MathHelper.cos(ageInTicks * 120.32113F * MathHelper.RADIANS_PER_DEGREE) * MathHelper.PI * 0.15F;
        this.leftWing.pitch = this.rightWing.pitch;
        this.leftWing.yaw = this.rightWing.yaw;
        this.leftWing.roll = -this.rightWing.roll;
        this.frontLegs.pitch = MathHelper.PI / 4.0F;
        this.middleLegs.pitch = MathHelper.PI / 4.0F;
        this.backLegs.pitch = MathHelper.PI / 4.0F;
        if (angry) return;
        float bob = MathHelper.cos(ageInTicks * 0.18F);
        this.bone.pitch = 0.1F + bob * MathHelper.PI * 0.025F;
        this.bone.pivotY -= bob * 0.9F;
        this.frontLegs.pitch = -bob * MathHelper.PI * 0.1F + MathHelper.PI / 8.0F;
        this.backLegs.pitch = -bob * MathHelper.PI * 0.05F + MathHelper.PI / 4.0F;
    }
}
