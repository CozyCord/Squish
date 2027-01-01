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
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.util.math.MathHelper;

public class BabyDolphinModel extends SquishModel<DolphinEntity> {
    private static final double STILL = 1.0E-7;

    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart tailFin;

    public BabyDolphinModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.tailFin = this.tail.getChild("tail_fin");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData body = root.addChild(
            "body",
            ModelPartBuilder.create().uv(20, 0).cuboid(-3.0F, -2.5F, -4.0F, 6.0F, 5.0F, 8.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 21.5F, 0.0F)
        );
        ModelPartData head = body.addChild(
            "head",
            ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -3.5F, -4.0F, 6.0F, 5.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 1.0F, -4.0F)
        );
        head.addChild(
            "nose",
            ModelPartBuilder.create().uv(0, 9).cuboid(-1.0F, -1.0F, -2.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 0.5F, -4.0F)
        );
        body.addChild(
            "left_fin",
            ModelPartBuilder.create().uv(34, 18).cuboid(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 6.0F, new Dilation(0.0F)),
            ModelTransform.of(1.8F, 0.85F, -2.6F, 0.8727F, 0.0F, 1.7017F)
        );
        body.addChild(
            "right_fin",
            ModelPartBuilder.create().uv(48, 18).mirrored().cuboid(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 6.0F, new Dilation(0.0F)).mirrored(false),
            ModelTransform.of(-1.8F, 0.85F, -2.6F, 0.8727F, 0.0F, -1.7017F)
        );
        ModelPartData tail = body.addChild(
            "tail",
            ModelPartBuilder.create().uv(0, 13).cuboid(-2.0F, -1.5F, 0.0F, 4.0F, 3.0F, 7.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 1.0F, 4.0F)
        );
        tail.addChild(
            "tail_fin",
            ModelPartBuilder.create().uv(22, 13).cuboid(-4.0F, -0.5F, -1.0F, 8.0F, 1.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 0.0F, 6.0F)
        );
        body.addChild(
            "back_fin",
            ModelPartBuilder.create().uv(42, 0).cuboid(-0.5F, -1.0F, 1.0F, 1.0F, 3.0F, 4.0F, new Dilation(0.0F)),
            ModelTransform.of(0.0F, -1.0F, -2.7F, 0.8727F, 0.0F, 0.0F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void pose(DolphinEntity dolphin, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.body.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        this.body.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        if (dolphin.getVelocity().horizontalLengthSquared() <= STILL) return;
        float wave = MathHelper.cos(ageInTicks * 0.3F);
        this.body.pitch += -0.05F - 0.05F * wave;
        this.tail.pitch = -0.1F * wave;
        this.tailFin.pitch = -0.2F * wave;
    }
}
