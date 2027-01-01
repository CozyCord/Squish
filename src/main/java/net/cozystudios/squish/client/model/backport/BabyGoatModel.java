package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.GoatEntity;
import net.minecraft.util.math.MathHelper;

public class BabyGoatModel extends BabyQuadrupedModel<GoatEntity> {

    public BabyGoatModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(29, 12).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(1.5F, 19.5F, 3.0F)
        );
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(21, 12).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(-1.5F, 19.5F, 3.0F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(21, 5).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(-1.5F, 19.5F, -2.0F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(29, 5).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F), ModelTransform.pivot(1.5F, 19.5F, -2.0F)
        );
        root.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 10).cuboid(-3.0F, -2.3F, -4.5F, 6.0F, 5.0F, 9.0F).uv(0, 24).cuboid(-2.5F, -2.2F, -4.0F, 5.0F, 4.0F, 8.0F),
            ModelTransform.pivot(0.0F, 17.8F, 0.0F)
        );
        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -3.8126F, -5.1548F, 4.0F, 4.0F, 6.0F),
            ModelTransform.of(0.0F, 15.5F, -3.0F, 0.4363F, 0.0F, 0.0F)
        );
        head.addChild(
            "right_horn",
            ModelPartBuilder.create().uv(24, 0).mirrored().cuboid(0.0F, -4.5F, 0.0F, 1.0F, 2.0F, 1.0F).mirrored(false),
            ModelTransform.of(-1.5F, -1.5F, -1.0F, (float) (-Math.PI / 8), 0.0F, 0.0F)
        );
        head.addChild(
            "left_horn",
            ModelPartBuilder.create().uv(24, 0).mirrored().cuboid(2.0F, -4.5F, 0.0F, 1.0F, 2.0F, 1.0F).mirrored(false),
            ModelTransform.of(-1.5F, -1.5F, -1.0F, (float) (-Math.PI / 8), 0.0F, 0.0F)
        );
        head.addChild(
            "right_ear",
            ModelPartBuilder.create().uv(0, 12).mirrored().cuboid(-2.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F).mirrored(false),
            ModelTransform.of(-1.7F, -2.3126F, 0.1452F, 0.0F, -0.5236F, 0.0F)
        );
        head.addChild(
            "left_ear",
            ModelPartBuilder.create().uv(0, 12).cuboid(0.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F),
            ModelTransform.of(1.7F, -2.3126F, 0.1452F, 0.0F, 0.5236F, 0.0F)
        );
        head.addChild(
            "HeadMain", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0F, -2.5F, -4.0F, 4.0F, 4.0F, 6.0F), ModelTransform.pivot(0.0F, -1.3126F, -1.1548F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void pose(GoatEntity goat, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(goat, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float ramming = goat.getHeadPitch();
        this.head.pitch = ramming == 0.0F ? MathHelper.PI / 8.0F : ramming;
    }
}
