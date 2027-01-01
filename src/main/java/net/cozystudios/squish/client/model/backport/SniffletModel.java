package net.cozystudios.squish.client.model.backport;

import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabySnifferAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.util.math.MathHelper;

public class SniffletModel extends SquishModel<SnifferEntity> {
    private final ModelPart head;
    private final BabyAnimation.Rig search;
    private final BabyAnimation.Rig walk;
    private final BabyAnimation.Rig dig;
    private final BabyAnimation.Rig longSniff;
    private final BabyAnimation.Rig standUp;
    private final BabyAnimation.Rig happy;
    private final BabyAnimation.Rig sniff;

    public SniffletModel(ModelPart root) {
        super(root);
        this.head = root.getChild("bone").getChild("body").getChild("head");
        this.search = BabySnifferAnimations.SEARCH.rig(root);
        this.walk = BabySnifferAnimations.WALK.rig(root);
        this.dig = BabySnifferAnimations.DIG.rig(root);
        this.longSniff = BabySnifferAnimations.LONG_SNIFF.rig(root);
        this.standUp = BabySnifferAnimations.STAND_UP.rig(root);
        this.happy = BabySnifferAnimations.HAPPY.rig(root);
        this.sniff = BabySnifferAnimations.SNIFF.rig(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData bone = root.addChild("bone", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));
        ModelPartData body = bone.addChild(
            "body",
            ModelPartBuilder.create()
                .uv(0, 35)
                .cuboid(-13.0F, -14.0F, -0.5F, 14.0F, 14.0F, 20.0F, new Dilation(0.25F))
                .uv(0, 0)
                .cuboid(-13.0F, -14.0F, -0.5F, 14.0F, 15.0F, 20.0F)
                .uv(68, 0)
                .cuboid(-13.0F, 0.0F, -0.5F, 14.0F, 0.0F, 20.0F),
            ModelTransform.pivot(6.0F, -3.0F, -9.5F)
        );
        ModelPartData head = body.addChild(
            "head",
            ModelPartBuilder.create()
                .uv(68, 20)
                .cuboid(-5.0F, -4.25F, -7.5F, 10.0F, 9.0F, 9.0F)
                .uv(88, 20)
                .cuboid(-5.0F, 3.75F, -7.5F, 10.0F, 0.0F, 9.0F),
            ModelTransform.pivot(-6.0F, -4.75F, 0.0F)
        );
        head.addChild(
            "left_ear", ModelPartBuilder.create().uv(104, 38).cuboid(0.0F, 0.0F, -2.0F, 1.0F, 11.0F, 3.0F), ModelTransform.pivot(5.0F, -4.25F, -1.5F)
        );
        head.addChild(
            "right_ear", ModelPartBuilder.create().uv(96, 38).cuboid(-1.0F, 0.0F, -2.0F, 1.0F, 11.0F, 3.0F), ModelTransform.pivot(-5.0F, -4.25F, -1.5F)
        );
        head.addChild(
            "nose", ModelPartBuilder.create().uv(68, 47).cuboid(-5.0F, -3.0F, -2.0F, 10.0F, 3.0F, 4.0F), ModelTransform.pivot(0.0F, -1.25F, -9.5F)
        );
        head.addChild(
            "lower_beak", ModelPartBuilder.create().uv(68, 38).cuboid(-5.0F, -2.5F, -2.0F, 10.0F, 5.0F, 4.0F), ModelTransform.pivot(0.0F, 1.25F, -9.5F)
        );
        bone.addChild(
            "right_front_leg", ModelPartBuilder.create().uv(0, 69).cuboid(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F), ModelTransform.pivot(-4.0F, -4.0F, -7.0F)
        );
        bone.addChild(
            "right_mid_leg", ModelPartBuilder.create().uv(0, 78).cuboid(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F), ModelTransform.pivot(-4.0F, -4.0F, 0.0F)
        );
        bone.addChild(
            "right_hind_leg", ModelPartBuilder.create().uv(0, 87).cuboid(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F), ModelTransform.pivot(-4.0F, -4.0F, 7.0F)
        );
        bone.addChild(
            "left_front_leg", ModelPartBuilder.create().uv(16, 69).cuboid(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F), ModelTransform.pivot(4.0F, -4.0F, -7.0F)
        );
        bone.addChild(
            "left_mid_leg", ModelPartBuilder.create().uv(16, 78).cuboid(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F), ModelTransform.pivot(4.0F, -4.0F, 0.0F)
        );
        bone.addChild(
            "left_hind_leg", ModelPartBuilder.create().uv(16, 87).cuboid(-2.0F, -1.0F, -2.0F, 4.0F, 5.0F, 4.0F), ModelTransform.pivot(4.0F, -4.0F, 7.0F)
        );
        return TexturedModelData.of(mesh, 128, 128);
    }

    @Override
    protected void pose(SnifferEntity sniffer, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
        (sniffer.isSearching() ? this.search : this.walk).walk(limbSwing, limbSwingAmount, 9.0F, 100.0F);
        this.dig.play(sniffer.diggingAnimationState, ageInTicks);
        this.longSniff.play(sniffer.sniffingAnimationState, ageInTicks);
        this.standUp.play(sniffer.risingAnimationState, ageInTicks);
        this.happy.play(sniffer.feelingHappyAnimationState, ageInTicks);
        this.sniff.play(sniffer.scentingAnimationState, ageInTicks);
    }
}
