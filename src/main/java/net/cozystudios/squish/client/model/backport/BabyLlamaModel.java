package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.LlamaEntity;

public class BabyLlamaModel<T extends LlamaEntity> extends BabyQuadrupedModel<T> {

    public BabyLlamaModel(ModelPart root) {
        super(root);
        root.getChild("right_chest").visible = false;
        root.getChild("left_chest").visible = false;
    }

    public static TexturedModelData getTexturedModelData(Dilation g) {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(0, 0)
                .cuboid(-3.0F, -9.0F, -4.0F, 6.0F, 11.0F, 4.0F, g)
                .uv(0, 15)
                .cuboid(-1.5F, -7.0F, -7.0F, 3.0F, 3.0F, 3.0F, g)
                .uv(20, 4)
                .cuboid(0.5F, -11.0F, -3.0F, 2.0F, 2.0F, 2.0F, g)
                .uv(20, 0)
                .cuboid(-2.5F, -11.0F, -3.0F, 2.0F, 2.0F, 2.0F, g),
            ModelTransform.pivot(0.0F, 12.0F, -4.0F)
        );
        root.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 45).cuboid(-1.4F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, g), ModelTransform.pivot(-2.5F, 16.5F, 4.5F)
        );
        root.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(12, 45).cuboid(-1.6F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, g), ModelTransform.pivot(2.5F, 16.5F, 4.5F)
        );
        root.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(0, 34).cuboid(-1.4F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, g), ModelTransform.pivot(-2.5F, 16.5F, -3.5F)
        );
        root.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(12, 34).cuboid(-1.6F, -0.5F, -1.5F, 3.0F, 8.0F, 3.0F, g), ModelTransform.pivot(2.5F, 16.5F, -3.5F)
        );
        root.addChild(
            "body", ModelPartBuilder.create().uv(0, 15).cuboid(-4.0F, -3.0F, -8.5F, 8.0F, 6.0F, 13.0F, g), ModelTransform.pivot(0.0F, 14.0F, 2.5F)
        );
        root.addChild(
            "right_chest",
            ModelPartBuilder.create().uv(45, 28).cuboid(-3.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, g),
            ModelTransform.of(-8.5F, 4.0F, 3.0F, 0.0F, (float) (Math.PI / 2), 0.0F)
        );
        root.addChild(
            "left_chest",
            ModelPartBuilder.create().uv(45, 41).cuboid(-3.0F, 0.0F, 0.0F, 8.0F, 8.0F, 3.0F, g),
            ModelTransform.of(5.5F, 4.0F, 3.0F, 0.0F, (float) (Math.PI / 2), 0.0F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }
}
