package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.AbstractDonkeyEntity;
import net.minecraft.util.math.MathHelper;

public class BabyDonkeyModel<T extends AbstractDonkeyEntity> extends BabyEquineModel<T> {

    public BabyDonkeyModel(ModelPart root) {
        super(root, root.getChild("body"));
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData partdefinition = meshdefinition.getRoot();
        ModelPartData body = partdefinition.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 13).cuboid(-5.0F, -3.0F, -7.0F, 8.0F, 6.0F, 14.0F, new Dilation(0.0F)),
            ModelTransform.pivot(1.0F, 14.0F, 0.0F)
        );
        ModelPartData tail = body.addChild("tail", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -1.5F, 6.5F));
        tail.addChild(
            "tail_r1",
            ModelPartBuilder.create().uv(24, 33).cuboid(-2.5F, -1.0F, -0.5F, 3.0F, 3.0F, 8.0F, new Dilation(0.0F)),
            ModelTransform.of(0.0F, 0.0F, 0.0F, -0.7418F, 0.0F, 0.0F)
        );
        body.addChild(
            "left_hind_leg",
            ModelPartBuilder.create().uv(12, 44).cuboid(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new Dilation(0.0F)),
            ModelTransform.pivot(2.25F, 3.5F, 5.25F)
        );
        body.addChild(
            "right_hind_leg",
            ModelPartBuilder.create().uv(0, 44).cuboid(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-2.4F, 3.5F, 5.4F)
        );
        body.addChild(
            "left_front_leg",
            ModelPartBuilder.create().uv(12, 33).cuboid(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new Dilation(0.0F)),
            ModelTransform.pivot(2.4F, 3.5F, -5.3F)
        );
        body.addChild(
            "right_front_leg",
            ModelPartBuilder.create().uv(0, 33).cuboid(-2.5F, -1.5F, -1.5F, 3.0F, 8.0F, 3.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-2.4F, 3.5F, -5.4F)
        );
        ModelPartData neck = body.addChild("head_parts", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -3.0F, -5.0F));
        neck.addChild(
            "neck_r1",
            ModelPartBuilder.create().uv(30, 9).cuboid(-3.0F, -6.0F, -3.0F, 4.0F, 8.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.of(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F)
        );
        ModelPartData head = neck.addChild("head", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -5.0F, -3.0F));
        head.addChild(
            "head_r1",
            ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -3.6F, -8.4F, 6.0F, 4.0F, 9.0F, new Dilation(0.0F)),
            ModelTransform.of(0.0F, -1.0F, 1.0F, 0.3927F, 0.0F, 0.0F)
        );
        head.addChild(
            "left_ear",
            ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -6.5F, -0.3F, 2.0F, 7.0F, 1.0F, new Dilation(0.0F)),
            ModelTransform.of(2.0F, -3.5F, -1.0F, 0.48F, 0.0F, 0.48F)
        );
        head.addChild(
            "right_ear",
            ModelPartBuilder.create().uv(22, 0).mirrored().cuboid(-2.0F, -6.5F, -0.3F, 2.0F, 7.0F, 1.0F, new Dilation(0.0F)).mirrored(false),
            ModelTransform.of(-2.0F, -3.5F, -1.0F, 0.48F, 0.0F, -0.48F)
        );
        body.addChild("right_chest", ModelPartBuilder.create(), ModelTransform.pivot(-1.0F, 10.0F, 0.0F));
        body.addChild("left_chest", ModelPartBuilder.create(), ModelTransform.pivot(-1.0F, 10.0F, 0.0F));
        return TexturedModelData.of(meshdefinition, 64, 64);
    }

    @Override
    protected void turnHead(float eating, float standing, float idle, float feeding, float pitch, float ageInTicks) {
        this.headParts.pitch = -standing * DEG_15
                + eating * (MathHelper.HALF_PI + MathHelper.sin(ageInTicks) * 0.05F)
                + idle * feeding * MathHelper.sin(ageInTicks) * 0.05F;
    }

    @Override
    protected void placeHead(float eating, float standing) {
        this.headParts.pivotY = MathHelper.lerp(eating, this.headParts.pivotY, -1.2F);
        this.headParts.pivotZ = MathHelper.lerp(standing, this.headParts.pivotZ, -3.6F);
    }

    @Override
    protected void placeHindLegs(float standing) {
        this.leftHindLeg.pivotY = MathHelper.lerp(standing, this.leftHindLeg.pivotY, -0.3F);
        this.rightHindLeg.pivotY = MathHelper.lerp(standing, this.leftHindLeg.pivotY, -0.3F);
    }

    @Override
    protected float getHindAngle() {
        return MathHelper.PI / 3.0F;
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
        return -MathHelper.PI / 4.0F;
    }
}
