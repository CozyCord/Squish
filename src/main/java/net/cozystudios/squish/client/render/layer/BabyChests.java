package net.cozystudios.squish.client.render.layer;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public final class BabyChests {
    private static final float SCALE = 0.6F;

    private BabyChests() {}

    public static ModelPart create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeListBuilder chest = CubeListBuilder.create().texOffs(26, 21).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 8.0F, 3.0F);
        root.addOrReplaceChild("right_chest", chest, PartPose.offsetAndRotation(-5.6F, -3.0F, 1.0F, 0.0F, -Mth.HALF_PI, 0.0F));
        root.addOrReplaceChild("left_chest", chest, PartPose.offsetAndRotation(3.6F, -3.0F, 1.0F, 0.0F, Mth.HALF_PI, 0.0F));
        ModelPart chests = LayerDefinition.create(mesh, 64, 64).bakeRoot();
        for (String name : new String[]{"right_chest", "left_chest"}) {
            ModelPart part = chests.getChild(name);
            part.xScale = SCALE;
            part.yScale = SCALE;
            part.zScale = SCALE;
        }
        return chests;
    }
}
