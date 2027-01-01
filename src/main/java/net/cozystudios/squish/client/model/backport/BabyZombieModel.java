package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.mob.ZombieEntity;

public class BabyZombieModel<T extends ZombieEntity> extends BabyHumanoidModel<T> {

    public BabyZombieModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData(Dilation g) {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild(
            "body", ModelPartBuilder.create().uv(16, 16).cuboid(-2.0F, -2.5F, -1.0F, 4.0F, 5.0F, 2.0F, g), ModelTransform.pivot(0.0F, 17.5F, 0.0F)
        );
        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(3, 3)
                .cuboid(-3.0F, -6.25F, -3.0F, 6.0F, 6.0F, 6.0F, new Dilation(0.0F))
                .uv(35, 3)
                .cuboid(-3.0F, -6.15F, -3.0F, 6.0F, 6.0F, 6.0F, new Dilation(0.25F)),
            ModelTransform.pivot(0.0F, 15.25F, 0.0F)
        );
        head.addChild("hat", ModelPartBuilder.create(), ModelTransform.NONE);
        root.addChild(
            "right_arm", ModelPartBuilder.create().uv(36, 16).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, g), ModelTransform.pivot(-3.0F, 15.5F, 0.0F)
        );
        root.addChild(
            "left_arm", ModelPartBuilder.create().uv(28, 16).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, g), ModelTransform.pivot(3.0F, 15.5F, 0.0F)
        );
        root.addChild(
            "right_leg", ModelPartBuilder.create().uv(8, 16).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, g), ModelTransform.pivot(-1.0F, 20.0F, 0.0F)
        );
        root.addChild(
            "left_leg", ModelPartBuilder.create().uv(0, 16).cuboid(-1.0F, 0.0F, -1.0F, 2.0F, 4.0F, 2.0F, g), ModelTransform.pivot(1.0F, 20.0F, 0.0F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void attack(T zombie, float progress, float ageInTicks) {
        super.attack(zombie, progress, ageInTicks);
        this.raiseArms(zombie, progress);
    }

    @Override
    public float getHeadItemScale() {
        return 0.75F;
    }
}
