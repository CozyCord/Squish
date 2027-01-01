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
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.util.math.MathHelper;

import java.util.Arrays;

public class BabySquidModel<T extends SquidEntity> extends SquishModel<T> {
    private final ModelPart[] tentacles = new ModelPart[8];

    public BabySquidModel(ModelPart root) {
        super(root);
        Arrays.setAll(this.tentacles, i -> root.getChild(createTentacleName(i)));
    }

    private static String createTentacleName(int i) {
        return "tentacle" + i;
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData meshdefinition = new ModelData();
        ModelPartData root = meshdefinition.getRoot();
        ModelPartData body = root.addChild(
            "body",
            ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -5.0F, -4.0F, 8.0F, 10.0F, 8.0F, new Dilation(0.0F)),
            ModelTransform.pivot(0.0F, 13.0F, 0.0F)
        );
        int tentacleCount = 8;
        ModelPartBuilder tentacle = ModelPartBuilder.create().uv(0, 18).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 6.0F, 2.0F);

        for (int i = 0; i < 8; i++) {
            double angle = i * Math.PI * 2.0 / 8.0;
            float x = (float) Math.cos(angle) * 3.0F;
            float y = 18.5F;
            float z = (float) Math.sin(angle) * 3.0F;
            angle = i * Math.PI * -2.0 / 8.0 + (Math.PI / 2);
            float yRot = (float) angle;
            root.addChild(createTentacleName(i), tentacle, ModelTransform.of(x, 18.5F, z, 0.0F, yRot, 0.0F));
        }

        return TexturedModelData.of(meshdefinition, 32, 32);
    }

    @Override
    protected void pose(T squid, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        float angle = MathHelper.lerp(this.tickDelta, squid.prevTentacleAngle, squid.tentacleAngle);
        for (ModelPart tentacle : this.tentacles) tentacle.pitch = angle;
    }
}
