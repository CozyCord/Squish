package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.PigEntity;

public class BabyPigModel extends BabyQuadrupedModel<PigEntity> {

    public BabyPigModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData(Dilation g) {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 0).cuboid(-3.5F, -3.0F, -4.5F, 7.0F, 6.0F, 9.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 19.0F, 0.5F)
        );
        root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 15)
                .cuboid(-3.5F, -5.0F, -5.0F, 7.0F, 6.0F, 6.0F, new Dilation(0.025F))
                .uv(6, 27)
                .cuboid(-1.5F, -1.975F, -6.0F, 3.0F, 2.0F, 1.0F, new Dilation(0.015F)),
            ModelTransform.pivot(0.0F, 19.0F, -2.0F)
        );
        root.addChild(
            "left_front_leg",
            ModelPartBuilder.create().uv(0, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(2.5F, 22.0F, -3.0F)
        );
        root.addChild(
            "right_front_leg",
            ModelPartBuilder.create().uv(23, 0).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-2.5F, 22.0F, -3.0F)
        );
        root.addChild(
            "left_hind_leg",
            ModelPartBuilder.create().uv(0, 4).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(2.5F, 22.0F, 4.0F)
        );
        root.addChild(
            "right_hind_leg",
            ModelPartBuilder.create().uv(23, 4).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-2.5F, 22.0F, 4.0F)
        );
        return TexturedModelData.of(mesh, 32, 32);
    }
}
