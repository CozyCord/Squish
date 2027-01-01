package net.cozystudios.squish.client.render.layer;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.util.math.MathHelper;

public final class BabyChests {
    private static final float SCALE = 0.6F;

    private BabyChests() {}

    public static ModelPart create() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartBuilder chest = ModelPartBuilder.create().uv(26, 21).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 8.0F, 3.0F);
        root.addChild("right_chest", chest, ModelTransform.of(-5.6F, -3.0F, 1.0F, 0.0F, -MathHelper.HALF_PI, 0.0F));
        root.addChild("left_chest", chest, ModelTransform.of(3.6F, -3.0F, 1.0F, 0.0F, MathHelper.HALF_PI, 0.0F));
        ModelPart chests = TexturedModelData.of(mesh, 64, 64).createModel();
        for (String name : new String[]{"right_chest", "left_chest"}) {
            ModelPart part = chests.getChild(name);
            part.xScale = SCALE;
            part.yScale = SCALE;
            part.zScale = SCALE;
        }
        return chests;
    }
}
