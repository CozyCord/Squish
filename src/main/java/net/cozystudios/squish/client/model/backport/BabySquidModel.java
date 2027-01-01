package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Squid;

import java.util.Arrays;

public class BabySquidModel<T extends Squid> extends SquishModel<T> {
    private final ModelPart[] tentacles = new ModelPart[8];

    public BabySquidModel(ModelPart root) {
        super(root);
        Arrays.setAll(this.tentacles, i -> root.getChild(createTentacleName(i)));
    }

    private static String createTentacleName(int i) {
        return "tentacle" + i;
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition root = meshdefinition.getRoot();
        PartDefinition body = root.addOrReplaceChild(
            "body",
            CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -5.0F, -4.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)),
            PartPose.offset(0.0F, 13.0F, 0.0F)
        );
        int tentacleCount = 8;
        CubeListBuilder tentacle = CubeListBuilder.create().texOffs(0, 18).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 6.0F, 2.0F);

        for (int i = 0; i < 8; i++) {
            double angle = i * Math.PI * 2.0 / 8.0;
            float x = (float) Math.cos(angle) * 3.0F;
            float y = 18.5F;
            float z = (float) Math.sin(angle) * 3.0F;
            angle = i * Math.PI * -2.0 / 8.0 + (Math.PI / 2);
            float yRot = (float) angle;
            root.addOrReplaceChild(createTentacleName(i), tentacle, PartPose.offsetAndRotation(x, 18.5F, z, 0.0F, yRot, 0.0F));
        }

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(T squid, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float angle = Mth.lerp(this.tickDelta, squid.oldTentacleAngle, squid.tentacleAngle);
        for (ModelPart tentacle : this.tentacles) tentacle.xRot = angle;
    }
}
