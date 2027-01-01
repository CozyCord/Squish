package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

import java.util.function.Function;

public abstract class BabyQuadrupedModel<T extends MobEntity> extends SquishModel<T> {
    protected final ModelPart head;
    protected final ModelPart body;
    protected final ModelPart rightHindLeg;
    protected final ModelPart leftHindLeg;
    protected final ModelPart rightFrontLeg;
    protected final ModelPart leftFrontLeg;

    protected BabyQuadrupedModel(ModelPart root) {
        this(root, SquishRenderLayers::cutout);
    }

    protected BabyQuadrupedModel(ModelPart root, Function<Identifier, RenderLayer> renderType) {
        super(root, renderType);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
    }

    @Override
    protected void pose(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        this.walk(limbSwing, limbSwingAmount);
    }

    protected void walk(float limbSwing, float limbSwingAmount) {
        this.rightHindLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, 0.0F);
        this.leftHindLeg.pitch = BabyPoses.stride(limbSwing, limbSwingAmount, MathHelper.PI);
        this.rightFrontLeg.pitch = this.leftHindLeg.pitch;
        this.leftFrontLeg.pitch = this.rightHindLeg.pitch;
    }
}
