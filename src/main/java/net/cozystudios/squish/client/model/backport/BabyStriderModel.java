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
import net.minecraft.entity.passive.StriderEntity;
import net.minecraft.util.math.MathHelper;

public class BabyStriderModel extends SquishModel<StriderEntity> {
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

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData body = root.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 0).cuboid(-3.5F, -3.75F, -4.0F, 7.0F, 7.0F, 8.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 16.75F, 0.0F)
        );
        root.addChild(
            "right_leg",
            ModelPartBuilder.create().uv(0, 24).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-1.5F, 20.0F, 0.0F)
        );
        root.addChild(
            "left_leg",
            ModelPartBuilder.create().uv(8, 24).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(1.5F, 20.0F, 0.0F)
        );
        body.addChild(
            "bristle0",
            ModelPartBuilder.create().uv(0, 21).cuboid(-3.5F, -2.5F, 0.0F, 7.0F, 3.0F, 0.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, -4.25F, 2.0F)
        );
        body.addChild(
            "bristle1",
            ModelPartBuilder.create().uv(0, 18).cuboid(-3.5F, -2.5F, 0.0F, 7.0F, 3.0F, 0.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, -4.25F, 0.0F)
        );
        body.addChild(
            "bristle2",
            ModelPartBuilder.create().uv(0, 15).cuboid(-3.5F, -2.5F, 0.0F, 7.0F, 3.0F, 0.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, -4.25F, -2.0F)
        );
        return TexturedModelData.of(mesh, 32, 32);
    }

    @Override
    protected void pose(StriderEntity strider, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float amount = Math.min(limbSwingAmount, 0.25F);
        float stride = limbSwing * SPEED;
        float step = stride * 0.5F;
        if (!strider.hasPassengers()) {
            this.body.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
            this.body.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        }
        this.body.roll = 0.4F * MathHelper.sin(stride) * amount;
        this.body.pivotY = 17.25F - 2.0F * MathHelper.cos(stride) * amount;
        this.leftLeg.pitch = MathHelper.sin(step) * 2.0F * amount;
        this.rightLeg.pitch = -this.leftLeg.pitch;
        this.leftLeg.roll = MathHelper.PI / 18.0F * MathHelper.cos(step) * amount;
        this.rightLeg.roll = -this.leftLeg.roll;
        this.leftLeg.pivotY = 20.0F - 4.0F * MathHelper.sin(step) * amount;
        this.rightLeg.pivotY = 20.0F + 4.0F * MathHelper.sin(step) * amount;
        float flow = -MathHelper.cos(stride) * amount;
        this.frontBristle.pitch += flow * 0.6F + 0.1F * MathHelper.sin(ageInTicks * 0.4F);
        this.middleBristle.pitch += flow * 1.2F + 0.1F * MathHelper.sin(ageInTicks * 0.2F);
        this.backBristle.pitch += flow * 1.3F - 0.05F * MathHelper.sin(ageInTicks * 0.4F);
    }
}
