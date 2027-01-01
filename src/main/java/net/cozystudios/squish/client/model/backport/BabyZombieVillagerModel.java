package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.mob.ZombieVillagerEntity;

public class BabyZombieVillagerModel extends BabyHumanoidModel<ZombieVillagerEntity> {

    public BabyZombieVillagerModel(ModelPart root) {
        super(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild(
            "body",
            ModelPartBuilder.create()
                .uv(0, 15)
                .cuboid(-2.0F, -2.75F, -1.5F, 4.0F, 5.0F, 3.0F)
                .uv(16, 22)
                .cuboid(-2.0F, -2.75F, -1.5F, 4.0F, 6.0F, 3.0F, new Dilation(0.1F)),
            ModelTransform.pivot(0.0F, 18.75F, 0.0F)
        );
        ModelPartData head = root.addChild(
            "head", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -3.5F, 8.0F, 8.0F, 7.0F), ModelTransform.pivot(0.0F, 16.0F, 0.0F)
        );
        head.addChild(
            "hat",
            ModelPartBuilder.create().uv(0, 31).cuboid(-4.0F, -4.0F, -3.5F, 8.0F, 8.0F, 7.0F, new Dilation(0.3F)),
            ModelTransform.pivot(0.0F, -4.0F, 0.0F)
        );
        head.addChild(
            "hat_rim", ModelPartBuilder.create().uv(0, 46).cuboid(-7.0F, -0.5F, -6.0F, 14.0F, 1.0F, 12.0F), ModelTransform.pivot(0.0F, -4.5F, 0.0F)
        );
        head.addChild("nose", ModelPartBuilder.create().uv(23, 0).cuboid(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 1.0F), ModelTransform.pivot(0.0F, -1.0F, -4.0F));
        ModelPartData right_arm = root.addChild(
            "right_arm",
            ModelPartBuilder.create().uv(24, 15).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(-3.0F, 15.5F, 0.0F)
        );
        ModelPartData left_arm = root.addChild(
            "left_arm",
            ModelPartBuilder.create().uv(16, 15).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new Dilation(0.0F)),
            ModelTransform.pivot(3.0F, 15.5F, 0.0F)
        );
        root.addChild(
            "right_leg", ModelPartBuilder.create().uv(8, 23).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(-1.0F, 21.5F, 0.0F)
        );
        root.addChild(
            "left_leg", ModelPartBuilder.create().uv(0, 23).cuboid(-1.0F, -0.5F, -1.0F, 2.0F, 3.0F, 2.0F), ModelTransform.pivot(1.0F, 21.5F, 0.0F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void attack(ZombieVillagerEntity zombie, float progress, float ageInTicks) {
        super.attack(zombie, progress, ageInTicks);
        this.raiseArms(zombie, progress);
    }

    @Override
    public float getHeadItemScale() {
        return 0.85F;
    }
}
