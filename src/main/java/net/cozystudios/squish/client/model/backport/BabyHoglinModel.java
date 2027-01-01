package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.mob.Hoglin;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;

public class BabyHoglinModel<T extends MobEntity & Hoglin> extends SquishModel<T> {
    private final ModelPart head;
    private final ModelPart rightEar;
    private final ModelPart leftEar;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;

    public BabyHoglinModel(ModelPart root) {
        super(root);
        this.head = root.getChild("head");
        this.rightEar = this.head.getChild("right_ear");
        this.leftEar = this.head.getChild("left_ear");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-5.0F, -2.2605F, -10.547F, 10.0F, 4.0F, 12.0F)
                .uv(44, 29)
                .cuboid(-7.0F, -4.0981F, -8.4879F, 2.0F, 5.0F, 2.0F)
                .uv(52, 29)
                .cuboid(5.0F, -4.0981F, -8.4879F, 2.0F, 5.0F, 2.0F),
            ModelTransform.of(0.0F, 13.0F, -7.0F, 0.8727F, 0.0F, 0.0F)
        );
        root.addChild(
            "body",
            ModelPartBuilder.create()
                .uv(0, 16)
                .cuboid(-4.0F, -14.0F, -7.0F, 8.0F, 8.0F, 14.0F, new Dilation(0.02F))
                .uv(24, 39)
                .cuboid(0.0F, -18.0F, -8.0F, 0.0F, 6.0F, 11.0F, new Dilation(0.02F)),
            ModelTransform.pivot(0.0F, 24.0F, 0.0F)
        );
        head.addChild(
            "right_ear",
            ModelPartBuilder.create().uv(32, 5).cuboid(-5.1F, -0.5F, -2.0F, 6.0F, 1.0F, 4.0F),
            ModelTransform.of(-5.0F, -1.0F, -1.5F, 0.0F, 0.0F, -0.8727F)
        );
        head.addChild(
            "left_ear",
            ModelPartBuilder.create().uv(32, 0).mirrored().cuboid(-0.9F, -0.5F, -2.0F, 6.0F, 1.0F, 4.0F).mirrored(false),
            ModelTransform.of(5.0F, -1.0F, -1.5F, 0.0F, 0.0F, 0.8727F)
        );
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 47).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F), ModelTransform.pivot(-2.5F, 18.0F, 4.5F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(12, 47).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F), ModelTransform.pivot(2.5F, 18.0F, 4.5F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(0, 38).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F), ModelTransform.pivot(-2.5F, 18.0F, -4.5F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(12, 38).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F), ModelTransform.pivot(2.5F, 18.0F, -4.5F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void pose(T hoglin, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float flap = limbSwingAmount * MathHelper.sin(limbSwing);
        this.rightEar.roll = -MathHelper.PI * 2.0F / 9.0F - flap;
        this.leftEar.roll = MathHelper.PI * 2.0F / 9.0F + flap;
        float headbutt = 1.0F - MathHelper.abs(10 - 2 * hoglin.getMovementCooldownTicks()) / 10.0F;
        this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        this.head.pitch = MathHelper.lerp(headbutt, 0.87266463F, -MathHelper.PI / 9.0F);
        this.head.pivotY += headbutt * 2.5F;
        this.rightFrontLeg.pitch = MathHelper.cos(limbSwing) * 1.2F * limbSwingAmount;
        this.leftFrontLeg.pitch = -this.rightFrontLeg.pitch;
        this.rightHindLeg.pitch = this.leftFrontLeg.pitch;
        this.leftHindLeg.pitch = this.rightFrontLeg.pitch;
    }
}
