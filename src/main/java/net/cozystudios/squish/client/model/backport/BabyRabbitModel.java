package net.cozystudios.squish.client.model.backport;

import com.google.common.collect.MapMaker;
import net.cozystudios.squish.client.animation.backport.BabyAnimation;
import net.cozystudios.squish.client.animation.backport.BabyRabbitAnimations;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.model.baby.BabyAnimUtil;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Rabbit;

import java.util.Map;

public class BabyRabbitModel extends SquishModel<Rabbit> {
    private static final int HEAD_TILT_DELAY = 180;
    private static final float HOP_SECONDS = 0.75F;

    private final Map<Rabbit, HeadTilt> headTilts = new MapMaker().weakKeys().makeMap();
    private final ModelPart head;
    private final BabyAnimation.Rig hop;
    private final BabyAnimation.Rig headTilt;

    public BabyRabbitModel(ModelPart root) {
        super(root);
        this.head = root.getChild("body").getChild("head");
        this.hop = BabyRabbitAnimations.HOP.rig(root);
        this.headTilt = BabyRabbitAnimations.HEAD_TILT.rig(root);
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 1.6F));
        body.addOrReplaceChild(
            "body_r1",
            CubeListBuilder.create().texOffs(0, 8).addBox(-2.0F, -2.0F, -3.0F, 4.0F, 3.0F, 6.0F),
            PartPose.offsetAndRotation(0.0F, -2.0F, -1.6F, -0.5236F, 0.0F, 0.0F)
        );
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -2.2F, 2.0F));
        tail.addOrReplaceChild(
            "tail_r1",
            CubeListBuilder.create().texOffs(0, 21).addBox(-1.4F, -2.0268F, -1.0177F, 3.0F, 3.0F, 3.0F),
            PartPose.offsetAndRotation(-0.1F, 0.0F, 0.0F, -0.5236F, 0.0F, 0.0F)
        );
        PartDefinition head = body.addOrReplaceChild(
            "head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -3.0F, -3.0F, 5.0F, 4.0F, 4.0F), PartPose.offset(0.0F, -5.0F, -2.6F)
        );
        head.addOrReplaceChild(
            "right_ear", CubeListBuilder.create().texOffs(18, 0).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F), PartPose.offset(-1.5F, -3.5F, -0.5F)
        );
        head.addOrReplaceChild(
            "left_ear", CubeListBuilder.create().texOffs(24, 0).addBox(-1.0F, -3.5F, -0.5F, 2.0F, 4.0F, 1.0F), PartPose.offset(1.5F, -3.5F, -0.5F)
        );
        PartDefinition frontLegs = body.addOrReplaceChild("frontlegs", CubeListBuilder.create(), PartPose.offset(0.0F, -2.5F, -2.6F));
        PartDefinition leftFrontLeg = frontLegs.addOrReplaceChild(
            "left_front_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F)
        );
        leftFrontLeg.addOrReplaceChild(
            "left_front_leg_r1",
            CubeListBuilder.create().texOffs(18, 8).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
            PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
        );
        PartDefinition rightFrontLeg = frontLegs.addOrReplaceChild(
            "right_front_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, 1.0F, -0.5F, 0.3927F, 0.0F, 0.0F)
        );
        rightFrontLeg.addOrReplaceChild(
            "right_front_leg_r1",
            CubeListBuilder.create().texOffs(14, 8).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F),
            PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -0.3927F, 0.0F, 0.0F)
        );
        PartDefinition backLegs = root.addOrReplaceChild("backlegs", CubeListBuilder.create(), PartPose.offset(0.0F, 23.0F, 2.0F));
        PartDefinition leftBackLeg = backLegs.addOrReplaceChild(
            "left_hind_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F)
        );
        leftBackLeg.addOrReplaceChild(
            "left_haunch",
            CubeListBuilder.create().texOffs(10, 17).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
            PartPose.offsetAndRotation(1.0F, 0.0F, 0.5F, 0.0F, -0.7854F, 0.0F)
        );
        PartDefinition rightBackLeg = backLegs.addOrReplaceChild(
            "right_hind_leg", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, 0.5F, 0.5F, 0.0F, 3.1416F, 0.0F)
        );
        rightBackLeg.addOrReplaceChild(
            "right_haunch",
            CubeListBuilder.create().texOffs(0, 17).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 3.0F),
            PartPose.offsetAndRotation(0.5F, 0.0F, -0.9F, 0.0F, 0.7854F, 0.0F)
        );
        return LayerDefinition.create(mesh, 32, 32);
    }

    @Override
    protected void pose(Rabbit rabbit, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        BabyAnimUtil.reset(this.root);
        HeadTilt tilt = this.headTilts.computeIfAbsent(rabbit, HeadTilt::new);
        boolean hopping = rabbit.getJumpCompletion(0.0F) > 0.0F;
        tilt.update(rabbit, ageInTicks, hopping);
        if (tilt.isPlaying()) {
            this.headTilt.play((ageInTicks - tilt.start) / 20.0F);
        } else {
            this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
            this.head.xRot = headPitch * Mth.DEG_TO_RAD;
        }
        if (hopping) this.hop.play(Math.min(rabbit.getJumpCompletion(this.tickDelta), 1.0F) * HOP_SECONDS);
    }

    private static final class HeadTilt {
        private float next;
        private float start = -1.0F;

        private HeadTilt(Rabbit rabbit) {
            this.schedule(rabbit, rabbit.tickCount);
        }

        private void schedule(Rabbit rabbit, float age) {
            this.next = age + HEAD_TILT_DELAY + rabbit.getRandom().nextInt(40);
        }

        private void update(Rabbit rabbit, float age, boolean hopping) {
            if (hopping || rabbit.isLeashed() || rabbit.isNoAi()) {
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
