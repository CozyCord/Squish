package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.util.math.MathHelper;

public class BabyHorseModel<T extends AbstractHorseEntity> extends BabyEquineModel<T> {

    public BabyHorseModel(ModelPart root) {
        super(root, root);
    }

    public static TexturedModelData getTexturedModelData() {
        return TexturedModelData.of(createBabyMesh(Dilation.NONE), 64, 64);
    }

    public static ModelData createBabyMesh(Dilation g) {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData Body = root.addChild(
            "body", ModelPartBuilder.create().uv(0, 13).cuboid(-4.0F, -3.5F, -7.0F, 8.0F, 7.0F, 14.0F, g), ModelTransform.pivot(0.0F, 12.5F, 0.0F)
        );
        Body.addChild(
            "tail",
            ModelPartBuilder.create().uv(24, 34).cuboid(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 8.0F, g),
            ModelTransform.of(0.0F, -1.0F, 7.0F, -0.7418F, 0.0F, 0.0F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(12, 46).cuboid(-1.5F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, g), ModelTransform.pivot(2.4F, 16.0F, 5.4F)
        );
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 46).cuboid(-1.5F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, g), ModelTransform.pivot(-2.4F, 16.0F, 5.4F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(12, 34).cuboid(-1.5F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, g), ModelTransform.pivot(2.4F, 16.0F, -5.4F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(0, 34).cuboid(-1.5F, -1.0F, -1.5F, 3.0F, 9.0F, 3.0F, g), ModelTransform.pivot(-2.4F, 16.0F, -5.4F)
        );
        ModelPartData neck = root.addChild(
            "head_parts",
            ModelPartBuilder.create().uv(30, 0).cuboid(-2.0F, -6.0F, -2.0F, 4.0F, 8.0F, 4.0F, g),
            ModelTransform.of(0.0F, 10.0F, -6.0F, 0.6109F, 0.0F, 0.0F)
        );
        ModelPartData head = neck.addChild(
            "head", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -3.9484F, -6.705F, 6.0F, 4.0F, 9.0F, g), ModelTransform.pivot(0.0F, -6.0516F, -0.2951F)
        );
        head.addChild(
            "left_ear",
            ModelPartBuilder.create().uv(0, 4).cuboid(-1.0F, -2.5F, -0.8F, 2.0F, 3.0F, 1.0F, g),
            ModelTransform.of(2.0F, -4.2484F, 1.9451F, 0.0F, 0.0F, 0.2618F)
        );
        head.addChild(
            "right_ear",
            ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, -2.5F, -0.5F, 2.0F, 3.0F, 1.0F, g),
            ModelTransform.of(-2.0F, -4.2484F, 1.645F, 0.0F, 0.0F, -0.2618F)
        );
        return mesh;
    }

    @Override
    protected void placeHead(float eating, float standing) {
        this.headParts.pivotY += MathHelper.lerp(eating, MathHelper.lerp(standing, 0.0F, -2.0F), 2.0F);
        this.headParts.pivotZ = MathHelper.lerp(standing, this.headParts.pivotZ, -4.0F);
    }

    @Override
    protected float getHindAngle() {
        return DEG_15;
    }

    @Override
    protected float getFrontAngle() {
        return -MathHelper.PI / 3.0F;
    }

    @Override
    protected float getRearingLift() {
        return 4.0F;
    }

    @Override
    protected float getRearingReach() {
        return 0.0F;
    }

    @Override
    protected float getTailPitch() {
        return -MathHelper.HALF_PI;
    }
}
