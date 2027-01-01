package net.cozystudios.squish.client.model.backport;

import com.google.common.collect.MapMaker;
import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyRabbitAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.entity.passive.RabbitEntity;
import net.minecraft.util.math.MathHelper;

import java.util.Map;

public class BabyRabbitModel extends SquishModel<RabbitEntity> {
    private static final int HEAD_TILT_DELAY = 180;
    private static final float HOP_SECONDS = 0.75F;

    private final Map<RabbitEntity, HeadTilt> headTilts = new MapMaker().weakKeys().makeMap();
    private final ModelPart head;
    private final BabyAnimation.Rig hop;
    private final BabyAnimation.Rig headTilt;

    public BabyRabbitModel(ModelPart root) {
        super(root);
        this.head = root.getChild("body").getChild("head");
        this.hop = BabyRabbitAnimations.HOP.rig(root);
        this.headTilt = BabyRabbitAnimations.HEAD_TILT.rig(root);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData mesh = new ModelData();
        ModelPartData root = mesh.getRoot();
        ModelPartData body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 23.0F, 1.6F));
        body.addChild(
            "body_r1",
            ModelPartBuilder.create().uv(0, 8).cuboid(-2.0F, -2.0F, -3.0F, 4.0F, 3.0F, 6.0F),
            ModelTransform.of(0.0F, -2.0F, -1.6F, -0.5236F, 0.0F, 0.0F)
        );
        ModelPartData tail = body.addChild("tail", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -2.2F, 2.0F));
        tail.addChild(
            "tail_r1",
            ModelPartBuilder.create().uv(0, 21).cuboid(-1.4F, -2.0268F, -1.0177F, 3.0F, 3.0F, 3.0F),
            ModelTransform.of(-0.1F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F)
        );
        ModelPartData head = body.addChild(
            "head", ModelPartBuilder.create().uv(0, 0).cuboid(-2.5F, -3.0F, -3.0F, 5.0F, 4.0F, 4.0F), ModelTransform.pivot(0.0F, -5.0F, -2.6F)
        );
        head.addChild(
            "right_ear", ModelPartBuilder.create().uv(18, 0).cuboid(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F), ModelTransform.pivot(-1.5F, -3.5F, -0.5F)
        );
        head.addChild(
            "left_ear", ModelPartBuilder.create().uv(24, 0).cuboid(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F), ModelTransform.pivot(1.5F, -3.5F, -0.5F)
        );
        ModelPartData frontLegs = body.addChild("frontlegs", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -2.5F, -2.6F));
        ModelPartData leftFrontLeg = frontLegs.addChild(
            "left_front_leg", ModelPartBuilder.create(), ModelTransform.of(1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F)
        );
        leftFrontLeg.addChild(
            "left_front_leg_r1",
            ModelPartBuilder.create().uv(18, 8).cuboid(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
            ModelTransform.of(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
        );
        ModelPartData rightFrontLeg = frontLegs.addChild(
            "right_front_leg", ModelPartBuilder.create(), ModelTransform.of(-1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F)
        );
        rightFrontLeg.addChild(
            "right_front_leg_r1",
            ModelPartBuilder.create().uv(14, 8).cuboid(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
            ModelTransform.of(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
        );
        ModelPartData backLegs = root.addChild("backlegs", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 23.0F, 2.0F));
        ModelPartData leftBackLeg = backLegs.addChild(
            "left_hind_leg", ModelPartBuilder.create(), ModelTransform.of(1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F)
        );
        leftBackLeg.addChild(
            "left_haunch",
            ModelPartBuilder.create().uv(10, 17).cuboid(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
            ModelTransform.of(1.0F, 0.0F, 0.5F, 0.0F, -0.7854F, 0.0F)
        );
        ModelPartData rightBackLeg = backLegs.addChild(
            "right_hind_leg", ModelPartBuilder.create(), ModelTransform.of(-1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F)
        );
        rightBackLeg.addChild(
            "right_haunch",
            ModelPartBuilder.create().uv(0, 17).cuboid(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
            ModelTransform.of(0.5F, 0.0F, -0.9F, 0.0F, 0.7854F, 0.0F)
        );
        return TexturedModelData.of(mesh, 32, 32);
    }

    @Override
    protected void pose(RabbitEntity rabbit, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        HeadTilt tilt = this.headTilts.computeIfAbsent(rabbit, HeadTilt::new);
        boolean hopping = rabbit.getJumpProgress(0.0F) > 0.0F;
        tilt.update(rabbit, ageInTicks, hopping);
        if (tilt.isPlaying()) {
            this.headTilt.play((ageInTicks - tilt.start) / 20.0F);
        } else {
            this.head.yaw = netHeadYaw * MathHelper.RADIANS_PER_DEGREE;
            this.head.pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        }
        if (hopping) this.hop.play(Math.min(rabbit.getJumpProgress(this.tickDelta), 1.0F) * HOP_SECONDS);
    }

    private static final class HeadTilt {
        private float next;
        private float start = -1.0F;

        private HeadTilt(RabbitEntity rabbit) {
            this.schedule(rabbit, rabbit.age);
        }

        private void schedule(RabbitEntity rabbit, float age) {
            this.next = age + HEAD_TILT_DELAY + rabbit.getRandom().nextInt(40);
        }

        private void update(RabbitEntity rabbit, float age, boolean hopping) {
            if (hopping || rabbit.isLeashed() || rabbit.isAiDisabled()) {
                this.start = -1.0F;
                if (!hopping) this.schedule(rabbit, age);
            } else if (age >= this.next) {
                this.start = age;
                this.schedule(rabbit, age);
            }
        }

        private boolean isPlaying() {
            return this.start >= 0.0F;
        }
    }
}
