package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PiglinActivity;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;

public abstract class BabyPiglinModel<T extends MobEntity> extends BabyHumanoidModel<T> {
    private static final float EAR_ANGLE = 5.0F * MathHelper.RADIANS_PER_DEGREE;

    protected final ModelPart rightEar;
    protected final ModelPart leftEar;

    protected BabyPiglinModel(ModelPart root) {
        super(root, SquishRenderLayers::translucent);
        this.rightEar = this.head.getChild("right_ear");
        this.leftEar = this.head.getChild("left_ear");
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 13).cuboid(-3.0F, -3.0F, -1.0F, 6.0F, 5.0F, 3.0F), ModelTransform.pivot(0.0F, 18.0F, -0.5F));
        ModelPartData head = root.addChild(
            "head",
            ModelPartBuilder.create().uv(21, 30).cuboid(-1.5F, -3.0F, -4.5F, 3.0F, 3.0F, 1.0F).uv(0, 0).cuboid(-4.5F, -6.0F, -3.5F, 9.0F, 6.0F, 7.0F),
            ModelTransform.pivot(0.0F, 15.0F, 0.0F)
        );
        head.addChild("hat", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
        ModelPartData leftear = head.addChild("left_ear", ModelPartBuilder.create(), ModelTransform.pivot(4.2F, -4.0F, 0.0F));
        leftear.addChild(
            "left_ear_r1",
            ModelPartBuilder.create().uv(0, 21).cuboid(-0.5F, -3.0F, -2.0F, 1.0F, 6.0F, 4.0F),
            ModelTransform.of(1.0F, 1.75F, 0.0F, 0.0F, 0.0F, -0.6109F)
        );
        ModelPartData rightear = head.addChild("right_ear", ModelPartBuilder.create(), ModelTransform.pivot(-4.2F, -4.0F, 0.0F));
        rightear.addChild(
            "right_ear_r1",
            ModelPartBuilder.create().uv(18, 13).cuboid(-0.5F, -3.0F, -2.0F, 1.0F, 6.0F, 4.0F),
            ModelTransform.of(-1.0F, 1.75F, 0.0F, 0.0F, 0.0F, 0.6109F)
        );
        root.addChild(
            "left_arm", ModelPartBuilder.create().uv(28, 13).cuboid(-1.0F, 0.0F, -1.5F, 2.0F, 5.0F, 3.0F), ModelTransform.pivot(4.0F, 15.0F, 0.0F)
        );
        root.addChild(
            "right_arm", ModelPartBuilder.create().uv(10, 30).cuboid(-1.0F, 0.0F, -1.5F, 2.0F, 5.0F, 3.0F), ModelTransform.pivot(-4.0F, 15.0F, 0.0F)
        );
        root.addChild(
            "right_leg", ModelPartBuilder.create().uv(22, 23).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F), ModelTransform.pivot(-1.5F, 20.0F, 0.0F)
        );
        root.addChild(
            "left_leg", ModelPartBuilder.create().uv(10, 23).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F), ModelTransform.pivot(1.5F, 20.0F, 0.0F)
        );
        return TexturedModelData.of(mesh, 64, 64);
    }

    @Override
    protected void pose(T mob, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.pose(mob, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float flap = ageInTicks * 0.1F + limbSwing * 0.5F;
        float strength = 0.08F + limbSwingAmount * 0.4F;
        this.leftEar.roll = -EAR_ANGLE - MathHelper.cos(flap * 1.2F) * strength;
        this.rightEar.roll = EAR_ANGLE + MathHelper.cos(flap) * strength;
    }

    @Override
    public float getHeadItemScale() {
        return 0.9F;
    }

    public static class Living extends BabyPiglinModel<PiglinEntity> {
        public Living(ModelPart root) {
            super(root);
        }

        @Override
        protected void pose(PiglinEntity piglin, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
            super.pose(piglin, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            boolean rightHanded = piglin.getMainArm() == Arm.RIGHT;
            switch (piglin.getActivity()) {
                case DANCING -> this.dance(ageInTicks / 60.0F);
                case ATTACKING_WITH_MELEE_WEAPON -> {
                    if (piglin.getHandSwingProgress(this.tickDelta) == 0.0F) this.getArm(piglin.getMainArm()).pitch = -1.8F;
                }
                case CROSSBOW_HOLD -> this.aimCrossbow(rightHanded ? 1.0F : -1.0F, this.getArm(piglin.getMainArm()), this.getArm(piglin.getMainArm().getOpposite()));
                case CROSSBOW_CHARGE -> this.loadCrossbow(piglin, rightHanded ? 1.0F : -1.0F);
                case ADMIRING_ITEM -> {
                    this.head.pitch = 0.5F;
                    this.head.yaw = 0.0F;
                    ModelPart arm = rightHanded ? this.leftArm : this.rightArm;
                    arm.yaw = rightHanded ? 0.5F : -0.5F;
                    arm.pitch = -0.9F;
                }
                default -> {
                }
            }
        }

        private void dance(float time) {
            float bounce = MathHelper.sin(time * 40.0F);
            this.rightEar.roll = MathHelper.PI / 6.0F + MathHelper.RADIANS_PER_DEGREE * MathHelper.sin(time * 30.0F) * 10.0F;
            this.leftEar.roll = -MathHelper.PI / 6.0F - MathHelper.RADIANS_PER_DEGREE * MathHelper.cos(time * 30.0F) * 10.0F;
            this.head.pivotX += MathHelper.sin(time * 10.0F);
            this.head.pivotY += bounce + 0.4F;
            this.rightArm.roll = MathHelper.RADIANS_PER_DEGREE * (70.0F + MathHelper.cos(time * 40.0F) * 10.0F);
            this.leftArm.roll = -this.rightArm.roll;
            this.rightArm.pivotY += bounce * 0.5F - 0.5F;
            this.leftArm.pivotY += bounce * 0.5F + 0.5F;
            this.body.pivotY += bounce * 0.35F;
        }

        private void aimCrossbow(float side, ModelPart holding, ModelPart shooting) {
            holding.yaw = -0.3F * side + this.head.yaw;
            shooting.yaw = 0.6F * side + this.head.yaw;
            holding.pitch = -MathHelper.HALF_PI + this.head.pitch + 0.1F;
            shooting.pitch = -1.5F + this.head.pitch;
        }

        private void loadCrossbow(PiglinEntity piglin, float side) {
            ModelPart holding = this.getArm(piglin.getMainArm());
            ModelPart pulling = this.getArm(piglin.getMainArm().getOpposite());
            float duration = CrossbowItem.getPullTime(piglin.getActiveItem());
            float pull = MathHelper.clamp(piglin.getItemUseTime() / duration, 0.0F, 1.0F);
            holding.yaw = -0.8F * side;
            holding.pitch = -0.97079635F;
            pulling.yaw = MathHelper.lerp(pull, 0.4F, 0.85F) * side;
            pulling.pitch = MathHelper.lerp(pull, holding.pitch, -MathHelper.HALF_PI);
        }

        @Override
        protected void attack(PiglinEntity piglin, float progress, float ageInTicks) {
            if (progress > 0.0F && piglin.getActivity() == PiglinActivity.ATTACKING_WITH_MELEE_WEAPON) {
                this.swingWeapon(piglin.getMainArm(), progress, ageInTicks);
            } else {
                super.attack(piglin, progress, ageInTicks);
            }
        }

        private void swingWeapon(Arm side, float progress, float ageInTicks) {
            float strike = MathHelper.sin(progress * MathHelper.PI);
            float follow = MathHelper.sin((1.0F - (1.0F - progress) * (1.0F - progress)) * MathHelper.PI) * 0.4F;
            this.rightArm.roll = 0.0F;
            this.leftArm.roll = 0.0F;
            this.rightArm.yaw = MathHelper.PI / 20.0F;
            this.leftArm.yaw = -MathHelper.PI / 20.0F;
            this.getArm(side).pitch = -1.8849558F + MathHelper.cos(ageInTicks * 0.09F) * 0.15F + strike * 2.2F - follow;
            this.getArm(side.getOpposite()).pitch = MathHelper.cos(ageInTicks * 0.19F) * 0.5F + strike * 1.2F - follow;
            BabyPoses.bob(this.rightArm, ageInTicks, 1.0F);
            BabyPoses.bob(this.leftArm, ageInTicks, -1.0F);
        }
    }

    public static class Zombified extends BabyPiglinModel<ZombifiedPiglinEntity> {
        public Zombified(ModelPart root) {
            super(root);
        }

        @Override
        protected void attack(ZombifiedPiglinEntity piglin, float progress, float ageInTicks) {
            super.attack(piglin, progress, ageInTicks);
            this.raiseArms(piglin, progress);
        }
    }
}
