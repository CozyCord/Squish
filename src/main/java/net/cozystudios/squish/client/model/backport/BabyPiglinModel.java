package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinArmPose;
import net.minecraft.world.item.CrossbowItem;

public abstract class BabyPiglinModel<T extends Mob> extends BabyHumanoidModel<T> {
    private static final float EAR_ANGLE = 5.0F * Mth.DEG_TO_RAD;

    protected final ModelPart rightEar;
    protected final ModelPart leftEar;

    protected BabyPiglinModel(ModelPart root) {
        super(root, SquishRenderTypes::translucent);
        this.rightEar = this.head.getChild("right_ear");
        this.leftEar = this.head.getChild("left_ear");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 13).addBox(-3.0F, -3.0F, -1.0F, 6.0F, 5.0F, 3.0F), PartPose.offset(0.0F, 18.0F, -0.5F));
        PartDefinition head = root.addOrReplaceChild(
            "head",
            CubeListBuilder.create().texOffs(21, 30).addBox(-1.5F, -3.0F, -4.5F, 3.0F, 3.0F, 1.0F).texOffs(0, 0).addBox(-4.5F, -6.0F, -3.5F, 9.0F, 6.0F, 7.0F),
            PartPose.offset(0.0F, 15.0F, 0.0F)
        );
        head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftear = head.addOrReplaceChild("left_ear", CubeListBuilder.create(), PartPose.offset(4.2F, -4.0F, 0.0F));
        leftear.addOrReplaceChild(
            "left_ear_r1",
            CubeListBuilder.create().texOffs(0, 21).addBox(-0.5F, -3.0F, -2.0F, 1.0F, 6.0F, 4.0F),
            PartPose.offsetAndRotation(1.0F, 1.75F, 0.0F, 0.0F, 0.0F, -0.6109F)
        );
        PartDefinition rightear = head.addOrReplaceChild("right_ear", CubeListBuilder.create(), PartPose.offset(-4.2F, -4.0F, 0.0F));
        rightear.addOrReplaceChild(
            "right_ear_r1",
            CubeListBuilder.create().texOffs(18, 13).addBox(-0.5F, -3.0F, -2.0F, 1.0F, 6.0F, 4.0F),
            PartPose.offsetAndRotation(-1.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.6109F)
        );
        root.addOrReplaceChild(
            "left_arm", CubeListBuilder.create().texOffs(28, 13).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 5.0F, 3.0F), PartPose.offset(4.0F, 15.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "right_arm", CubeListBuilder.create().texOffs(10, 30).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 5.0F, 3.0F), PartPose.offset(-4.0F, 15.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "right_leg", CubeListBuilder.create().texOffs(22, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F), PartPose.offset(-1.5F, 20.0F, 0.0F)
        );
        root.addOrReplaceChild(
            "left_leg", CubeListBuilder.create().texOffs(10, 23).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F), PartPose.offset(1.5F, 20.0F, 0.0F)
        );
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    protected void pose(T mob, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(mob, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float flap = ageInTicks * 0.1F + limbSwing * 0.5F;
        float strength = 0.08F + limbSwingAmount * 0.4F;
        this.leftEar.zRot = -EAR_ANGLE - Mth.cos(flap * 1.2F) * strength;
        this.rightEar.zRot = EAR_ANGLE + Mth.cos(flap) * strength;
    }

    @Override
    public float getHeadItemScale() {
        return 0.9F;
    }

    public static class Living extends BabyPiglinModel<Piglin> {

        public Living(ModelPart root) {
            super(root);
        }

        @Override
        protected void pose(Piglin piglin, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
            super.pose(piglin, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            boolean rightHanded = piglin.getMainArm() == HumanoidArm.RIGHT;
            switch (piglin.getArmPose()) {
                case DANCING -> this.dance(ageInTicks / 60.0F);
                case ATTACKING_WITH_MELEE_WEAPON -> {
                    if (piglin.getAttackAnim(this.tickDelta) == 0.0F) this.getArm(piglin.getMainArm()).xRot = -1.8F;
                }
                case CROSSBOW_HOLD -> this.aimCrossbow(rightHanded ? 1.0F : -1.0F, this.getArm(piglin.getMainArm()), this.getArm(piglin.getMainArm().getOpposite()));
                case CROSSBOW_CHARGE -> this.loadCrossbow(piglin, rightHanded ? 1.0F : -1.0F);
                case ADMIRING_ITEM -> {
                    this.head.xRot = 0.5F;
                    this.head.yRot = 0.0F;
                    ModelPart arm = rightHanded ? this.leftArm : this.rightArm;
                    arm.yRot = rightHanded ? 0.5F : -0.5F;
                    arm.xRot = -0.9F;
                }
                default -> {
                }
            }
        }

        private void dance(float time) {
            float bounce = Mth.sin(time * 40.0F);
            this.rightEar.zRot = Mth.PI / 6.0F + Mth.DEG_TO_RAD * Mth.sin(time * 30.0F) * 10.0F;
            this.leftEar.zRot = -Mth.PI / 6.0F - Mth.DEG_TO_RAD * Mth.cos(time * 30.0F) * 10.0F;
            this.head.x += Mth.sin(time * 10.0F);
            this.head.y += bounce + 0.4F;
            this.rightArm.zRot = Mth.DEG_TO_RAD * (70.0F + Mth.cos(time * 40.0F) * 10.0F);
            this.leftArm.zRot = -this.rightArm.zRot;
            this.rightArm.y += bounce * 0.5F - 0.5F;
            this.leftArm.y += bounce * 0.5F + 0.5F;
            this.body.y += bounce * 0.35F;
        }

        private void aimCrossbow(float side, ModelPart holding, ModelPart shooting) {
            holding.yRot = -0.3F * side + this.head.yRot;
            shooting.yRot = 0.6F * side + this.head.yRot;
            holding.xRot = -Mth.HALF_PI + this.head.xRot + 0.1F;
            shooting.xRot = -1.5F + this.head.xRot;
        }

        private void loadCrossbow(Piglin piglin, float side) {
            ModelPart holding = this.getArm(piglin.getMainArm());
            ModelPart pulling = this.getArm(piglin.getMainArm().getOpposite());
            float duration = CrossbowItem.getChargeDuration(piglin.getUseItem(), piglin);
            float pull = Mth.clamp(piglin.getTicksUsingItem() / duration, 0.0F, 1.0F);
            holding.yRot = -0.8F * side;
            holding.xRot = -0.97079635F;
            pulling.yRot = Mth.lerp(pull, 0.4F, 0.85F) * side;
            pulling.xRot = Mth.lerp(pull, holding.xRot, -Mth.HALF_PI);
        }

        @Override
        protected void attack(Piglin piglin, float progress, float ageInTicks) {
            if (progress > 0.0F && piglin.getArmPose() == PiglinArmPose.ATTACKING_WITH_MELEE_WEAPON) {
                this.swingWeapon(piglin.getMainArm(), progress, ageInTicks);
            } else {
                super.attack(piglin, progress, ageInTicks);
            }
        }

        private void swingWeapon(HumanoidArm side, float progress, float ageInTicks) {
            float strike = Mth.sin(progress * Mth.PI);
            float follow = Mth.sin((1.0F - (1.0F - progress) * (1.0F - progress)) * Mth.PI) * 0.4F;
            this.rightArm.zRot = 0.0F;
            this.leftArm.zRot = 0.0F;
            this.rightArm.yRot = Mth.PI / 20.0F;
            this.leftArm.yRot = -Mth.PI / 20.0F;
            this.getArm(side).xRot = -1.8849558F + Mth.cos(ageInTicks * 0.09F) * 0.15F + strike * 2.2F - follow;
            this.getArm(side.getOpposite()).xRot = Mth.cos(ageInTicks * 0.19F) * 0.5F + strike * 1.2F - follow;
            BabyPoses.bob(this.rightArm, ageInTicks, 1.0F);
            BabyPoses.bob(this.leftArm, ageInTicks, -1.0F);
        }
    }

    public static class Zombified extends BabyPiglinModel<ZombifiedPiglin> {

        public Zombified(ModelPart root) {
            super(root);
        }

        @Override
        protected void attack(ZombifiedPiglin piglin, float progress, float ageInTicks) {
            super.attack(piglin, progress, ageInTicks);
            this.raiseArms(piglin, progress);
        }
    }
}
