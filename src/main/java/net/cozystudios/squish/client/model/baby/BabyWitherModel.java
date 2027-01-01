package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.cozystudios.squish.registry.entity.wither.SideHead;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import static net.cozystudios.squish.client.model.baby.BabyAnimUtil.*;

public class BabyWitherModel extends SquishModel<BabyWitherEntity> {

    private static final float DEGREES = Mth.DEG_TO_RAD;
    private static final float PI = Mth.PI;
    private static final float TAU = Mth.TWO_PI;
    private static final float TILT = 34.0F * DEGREES;

    private final ModelPart body;
    private final ModelPart middleHead;
    private final ModelPart rightHead;
    private final ModelPart leftHead;
    private final ModelPart[] spine;
    private float weight = 1.0F;

    public BabyWitherModel(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
        this.middleHead = this.body.getChild("middle_head");
        this.rightHead = this.body.getChild("right_head");
        this.leftHead = this.body.getChild("left_head");
        ModelPart ribcage = this.body.getChild("ribcage");
        ModelPart tail = ribcage.getChild("tail");
        this.spine = new ModelPart[]{ribcage, tail, tail.getChild("tail_tip")};
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition data = new MeshDefinition();
        PartDefinition body = data.getRoot().addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 32).addBox(-7.0F, -1.0F, -1.0F, 14.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, 14.0F, 0.0F));
        body.addOrReplaceChild("middle_head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                PartPose.offset(0.0F, -1.0F, 0.0F));
        body.addOrReplaceChild("right_head",
                CubeListBuilder.create().texOffs(32, 0).addBox(-3.0F, -5.5F, -3.5F, 6.0F, 6.0F, 6.0F),
                PartPose.offsetAndRotation(-7.5F, -0.5F, 0.0F, 0.0F, 0.0F, -6.0F * DEGREES));
        body.addOrReplaceChild("left_head",
                CubeListBuilder.create().texOffs(32, 12).addBox(-3.0F, -5.5F, -3.5F, 6.0F, 6.0F, 6.0F),
                PartPose.offsetAndRotation(7.5F, -0.5F, 0.0F, 0.0F, 0.0F, 6.0F * DEGREES));
        PartDefinition ribcage = body.addOrReplaceChild("ribcage",
                CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-1.5F, 0.5F, -1.5F, 3.0F, 6.0F, 3.0F)
                        .texOffs(0, 26).addBox(-4.0F, 1.0F, -2.0F, 8.0F, 2.0F, 4.0F)
                        .texOffs(24, 26).addBox(-3.0F, 4.0F, -2.0F, 6.0F, 2.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 10.0F * DEGREES, 0.0F, 0.0F));
        PartDefinition tail = ribcage.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(12, 16).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 3.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, TILT, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail_tip",
                CubeListBuilder.create().texOffs(24, 16).addBox(-1.0F, -0.4F, -1.0F, 2.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, 1.9F, 0.3F, TILT, 0.0F, 0.0F));
        return LayerDefinition.create(data, 64, 64);
    }

    @Override
    protected void pose(BabyWitherEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);
        float seconds = (animationProgress + entity.getAnimationOffset()) / 20.0F;

        if (entity.isPlayingHatchAnimation()) {
            float time = entity.getHatchTime(this.tickDelta);
            this.weight = 1.0F;
            this.animateAssemble(time);
            this.weight = smooth(ramp(time, 3.2F, 0.8F));
            this.animateIdle(seconds);
            return;
        }

        float sit = smooth(entity.getSitProgress(this.tickDelta));
        float glide = smooth(entity.getGlideProgress(this.tickDelta)) * (1.0F - sit);
        float move = smooth(entity.getMoveProgress(this.tickDelta)) * (1.0F - sit) * (1.0F - glide);
        float still = 1.0F - sit - glide - move;
        float calm = 1.0F - move - glide;

        float look = (1.0F - 0.6F * glide) * DEGREES;
        this.middleHead.yRot += Math.clamp(headYaw, -45.0F, 45.0F) * look;
        this.middleHead.xRot += Math.clamp(headPitch, -35.0F, 30.0F) * look;

        this.weight = still;
        this.animateIdle(seconds);
        this.animateFidget(entity.getFidget(), entity.getFidgetTime(this.tickDelta));
        this.weight = move;
        this.animateMoving(seconds);
        this.weight = sit;
        this.animateSitting(seconds);
        this.weight = 1.0F;
        this.animateSit(sit);
        this.animateSideHead(this.rightHead, entity.getRightHead(), seconds, 1.0F, calm * (1.0F - 0.2F * sit));
        this.animateSideHead(this.leftHead, entity.getLeftHead(), seconds, -1.0F, calm * (1.0F - 0.2F * sit));
        this.animateSniff(entity.getSniffTime(this.tickDelta));
        this.animateShoot(entity.getShootTime(this.tickDelta));
        this.weight = glide;
        this.animateGlide(Mth.positiveModulo(seconds, 6.0F));
        this.weight = 1.0F;
    }

    private void animateIdle(float time) {
        float bob = TAU * time * 0.375F;
        float slow = TAU * time / 8.0F;
        this.move(this.body, 0.0F, 0.7F * sin(bob), 0.0F);
        this.rotate(this.body, 1.5F * sin(bob - 0.5F), 0.0F, 2.0F * sin(slow));
        this.rotate(this.middleHead, -2.5F * sin(bob - 0.3F), 0.0F, 2.5F * sin(slow * 2.0F + 0.5F));
        this.sway(bob, 3.0F, 1.6F, slow * 2.0F);
    }

    private void animateSideHead(ModelPart part, SideHead head, float time, float side, float strength) {
        float focus = smooth(head.getFocus(this.tickDelta));
        float wave = TAU * time / 8.0F;
        float yaw;
        float pitch;
        float roll;
        if (side > 0.0F) {
            yaw = 11.0F * sin(wave + 0.4F) + 7.0F * sin(wave * 2.0F + 1.9F);
            pitch = 5.0F * sin(wave * 2.0F + 0.6F) + 3.0F * sin(wave * 3.0F);
            roll = 2.0F * sin(wave * 3.0F + 1.0F) - 1.5F;
        } else {
            yaw = 12.0F * sin(wave + 2.5F) + 6.0F * sin(wave * 3.0F + 0.5F);
            pitch = 5.0F * sin(wave * 2.0F + 2.7F) - 3.0F * sin(wave * 3.0F + 0.8F);
            roll = 2.0F * sin(wave * 3.0F + 2.6F) + 1.5F;
        }
        yaw = Mth.lerp(focus, yaw, head.getYaw(this.tickDelta));
        pitch = Mth.lerp(focus, pitch, head.getPitch(this.tickDelta));
        float turn = Math.min(Math.abs(yaw) / 18.0F, 1.4F);
        this.weight = strength;
        this.rotate(part, pitch, yaw, roll - 5.0F * turn * turn * side);
        this.weight = 1.0F;
    }

    private void animateMoving(float time) {
        float beat = TAU * time / 1.6F;
        this.move(this.body, 0.0F, 0.6F * sin(beat), 0.0F);
        this.rotate(this.body, 16.0F + 2.0F * sin(beat - 0.5F), 0.0F, 2.5F * sin(beat));
        this.rotate(this.middleHead, -14.0F - 2.0F * sin(beat - 0.8F), 0.0F, -2.0F * sin(beat));
        this.rotate(this.rightHead, -12.0F + 3.0F * sin(beat - 1.1F), 0.0F, 2.0F * sin(beat - 0.6F));
        this.rotate(this.leftHead, -12.0F + 3.0F * sin(beat - 1.6F), 0.0F, 2.0F * sin(beat - 0.6F));
        this.bend(7.0F, 1.1F);
        this.sway(beat, 5.0F, 0.0F, 0.0F);
    }

    private void animateGlide(float time) {
        if (this.weight <= 0.0F) return;
        float wave = TAU * time / 6.0F;
        float beat = wave * 2.0F;
        this.move(this.body, 0.0F, 0.5F * sin(beat), 0.0F);
        this.rotate(this.body, 58.0F + 3.0F * sin(beat - 0.4F), 0.0F, 7.0F * sin(wave));
        this.rotate(this.middleHead, -50.0F - 3.0F * sin(beat - 0.7F), 0.0F, -4.0F * sin(wave));
        this.move(this.middleHead, 0.0F, 0.6F, -0.6F);
        this.rotateSideHeads(-48.0F, 0.0F, -5.0F);
        this.rotate(this.rightHead, 4.0F * sin(beat - 1.0F), 7.0F * sin(wave + 0.6F), 0.0F);
        this.rotate(this.leftHead, 4.0F * sin(beat - 1.7F), 7.0F * sin(wave + 1.7F), 0.0F);
        this.rotate(this.spine[0], 4.0F, 0.0F, 0.0F);
        this.rotate(this.spine[1], -22.0F, 0.0F, 0.0F);
        this.rotate(this.spine[2], -26.0F, 0.0F, 0.0F);
        for (int i = 0; i < this.spine.length; i++) {
            this.rotate(this.spine[i], (2.5F + 2.5F * i) * sin(beat * 2.0F - 0.8F * (i + 1)), 0.0F, (3.0F + 3.0F * i) * sin(wave - 0.5F * (i + 1)));
        }

        float rise = pop(time, 1.85F, 3.35F);
        float room = hold(time, 1.75F, 2.05F, 3.55F, 4.1F);
        float landing = swell(time, 3.17F, 3.75F);
        this.rotateSideHeads(-5.0F * rise, 0.0F, -11.0F * room);
        this.move(this.rightHead, -0.5F * room, 0.0F, 0.0F);
        this.move(this.leftHead, 0.5F * room, 0.0F, 0.0F);
        this.move(this.body, 0.0F, -0.5F * landing, 0.0F);
        this.scale(this.middleHead, 1.0F + 0.06F * landing, 1.0F - 0.11F * landing, 1.0F + 0.06F * landing);
        this.barrelRoll(720.0F * smooth(ramp(time, 2.0F, 1.1F)) * this.weight, 5.6F * rise * this.weight);
    }

    private void barrelRoll(float turn, float lift) {
        if (lift <= 0.0F) return;
        ModelPart head = this.middleHead;
        Quaternionf before = new Quaternionf().rotationZYX(head.zRot, head.yRot, head.xRot);
        Quaternionf after = new Quaternionf().rotationX(-this.body.xRot).rotateZ(turn * DEGREES).rotateX(this.body.xRot).mul(before);
        Vector3f rise = new Vector3f(0.0F, -lift, 0.0F).rotateX(-this.body.xRot);
        Vector3f shift = before.transform(new Vector3f(0.0F, -4.0F, 0.0F)).sub(after.transform(new Vector3f(0.0F, -4.0F, 0.0F))).add(rise);
        Vector3f angles = after.get(new Matrix3f()).getEulerAnglesZYX(new Vector3f());
        head.setRotation(angles.x, angles.y, angles.z);
        head.x += shift.x;
        head.y += shift.y;
        head.z += shift.z;
    }

    private void animateSit(float sit) {
        if (sit <= 0.0F) return;
        float nod = swell(sit, 0.45F, 1.0F);
        this.move(this.body, 0.0F, -6.6F * sit, 0.0F);
        this.rotate(this.body, -5.0F * sit, 0.0F, 0.0F);
        this.rotate(this.spine[0], 80.0F * sit, 0.0F, 0.0F);
        this.rotate(this.spine[1], -30.0F * sit, 0.0F, 44.0F * sit);
        this.rotate(this.spine[2], -32.0F * sit, 0.0F, 48.0F * sit);
        this.rotate(this.middleHead, 5.0F * sit + 6.0F * nod, 0.0F, 0.0F);
        this.rotateSideHeads(5.0F * sit + 8.0F * nod, 0.0F, -3.0F * sit - 4.0F * nod);
    }

    private void animateSitting(float time) {
        float beat = TAU * time / 4.0F;
        float breath = sin(beat);
        this.scale(this.spine[0], 1.0F + 0.02F * breath, 1.0F, 1.0F + 0.03F * breath);
        this.rotate(this.middleHead, -3.0F * breath, 0.0F, 5.0F * sin(beat * 0.5F));
        this.rotate(this.spine[2], 0.0F, 0.0F, 7.0F * sin(beat - 0.6F));
    }

    private void animateSniff(float time) {
        if (time <= 0.0F) return;
        float age = time * 20.0F;
        float middle = swell(time, 0.0F, 2.0F);
        float sides = swell(time, 0.15F, 1.85F);
        this.rotate(this.middleHead, -(15.0F + 4.0F * sin(age * 0.7F)) * middle, 14.0F * sin(time * PI) * sin(time * PI / 2.0F), 0.0F);
        this.rotate(this.rightHead, -(12.0F + 4.0F * sin(age * 0.7F - 1.2F)) * sides, -13.0F * sides + 6.0F * sin(time * PI) * sides, -6.0F * sides);
        this.rotate(this.leftHead, -(12.0F + 4.0F * sin(age * 0.7F - 2.4F)) * sides, 13.0F * sides + 6.0F * sin(time * PI) * sides, 6.0F * sides);
        this.move(this.body, 0.0F, 0.4F * sides, 0.0F);
        this.bend(4.0F * sides, 1.3F);
        this.rotate(this.spine[2], 0.0F, 0.0F, 6.0F * sin(age * 0.35F) * sides);
    }

    private void animateShoot(float time) {
        if (time <= 0.0F) return;
        float progress = time / 0.7F;
        float windup = swell(progress, 0.0F, 0.5F);
        float lunge = sin(PI * (float) Math.pow(ramp(progress, 0.26F, 0.74F), 0.62));
        lunge *= lunge;
        this.move(this.body, 0.0F, 0.3F * windup, 0.9F * windup - 0.9F * lunge);
        this.rotate(this.body, -9.0F * windup + 9.0F * lunge, 0.0F, 0.0F);
        this.rotate(this.middleHead, -12.0F * windup + 6.0F * lunge, 0.0F, 0.0F);
        this.move(this.middleHead, 0.0F, 0.0F, 0.5F * windup - 1.3F * lunge);
        this.rotateSideHeads(-6.0F * windup + 5.0F * lunge, 0.0F, -6.0F * lunge);
        for (int i = 0; i < this.spine.length; i++) {
            float pull = swell(progress, 0.08F * i, 0.5F + 0.08F * i);
            float whip = hold(progress, 0.26F + 0.06F * i, 0.52F + 0.06F * i, 0.52F + 0.06F * i, 0.88F + 0.06F * i);
            this.rotate(this.spine[i], (6.0F + 3.0F * i) * pull - (8.0F + 4.0F * i) * whip, 0.0F, 0.0F);
        }
    }

    private void animateFidget(BabyWitherEntity.Fidget fidget, float time) {
        if (time <= 0.0F) return;
        switch (fidget) {
            case YAWN -> this.animateYawn(time);
            case HEAD_SHAKE -> this.animateHeadShake(time);
            case HEAD_BUMP -> this.animateHeadBump(time);
            case HEAD_SPIN -> this.animateHeadSpin(time);
        }
    }

    private void animateYawn(float time) {
        float open = hold(time, 0.0F, 1.1F, 1.6F, 2.4F);
        float shake = swell(time, 2.1F, 3.2F);
        float age = time * 20.0F;
        this.move(this.body, 0.0F, 0.8F * open, 0.0F);
        this.rotate(this.body, -7.0F * open, 0.0F, 0.0F);
        this.rotate(this.middleHead, -24.0F * open + 7.0F * shake, 0.0F,
                5.0F * open + 1.5F * sin(age * 0.9F) * swell(time, 0.9F, 1.8F) + 5.0F * sin(age * 0.6F) * shake);
        this.scale(this.spine[0], 1.0F + 0.05F * open, 1.0F + 0.04F * open, 1.0F + 0.05F * open);
        float right = hold(time, 0.45F, 1.3F, 1.8F, 2.7F);
        float left = hold(time, 0.75F, 1.5F, 2.0F, 2.9F);
        this.rotate(this.rightHead, -13.0F * right, 6.0F * right, -9.0F * right);
        this.rotate(this.leftHead, -13.0F * left, -6.0F * left, 9.0F * left);
        for (int i = 0; i < this.spine.length; i++) {
            float delay = 0.1F * i;
            this.rotate(this.spine[i], (-5.0F - 9.0F * i) * hold(time, delay, 1.1F + delay, 1.6F + delay, 2.5F + delay), 0.0F, 0.0F);
        }
    }

    private void animateHeadShake(float time) {
        float middle = swell(time, 0.0F, 1.7F);
        float sides = swell(time, 0.2F, 2.0F);
        float beat = time * TAU / 0.5F;
        float room = hold(time, 0.0F, 0.5F, 1.4F, 2.0F);
        this.rotate(this.middleHead, 5.0F * middle, 15.0F * sin(beat) * middle, 4.0F * sin(beat - 0.7F) * middle);
        this.move(this.rightHead, -0.5F * room, 0.0F, 0.0F);
        this.move(this.leftHead, 0.5F * room, 0.0F, 0.0F);
        this.rotate(this.rightHead, 0.0F, 13.0F * sin(beat - 1.1F) * sides, (-11.0F + 3.0F * sin(beat - 1.6F)) * sides);
        this.rotate(this.leftHead, 0.0F, 13.0F * sin(beat - 1.5F) * sides, (11.0F + 3.0F * sin(beat - 2.0F)) * sides);
        this.rotate(this.body, 0.0F, -4.0F * sin(beat - 0.4F) * sides, 0.0F);
        for (int i = 0; i < this.spine.length; i++) {
            this.rotate(this.spine[i], 0.0F, 0.0F, (3.0F + 3.0F * i) * sin(beat - 1.0F - 0.6F * i) * sides);
        }
    }

    private void animateHeadBump(float time) {
        float reach = hold(time, 0.0F, 0.45F, 0.5F, 0.72F);
        float hit = hold(time, 0.55F, 0.72F, 0.76F, 1.15F);
        float knocked = hold(time, 0.68F, 0.86F, 0.95F, 1.4F);
        this.rotate(this.rightHead, 0.0F, 0.0F, -12.0F * reach + 14.0F * hit);
        this.move(this.rightHead, -0.3F * reach, 0.0F, 0.0F);
        this.rotate(this.middleHead, 2.0F * knocked, 0.0F, 8.0F * knocked);
        this.rotate(this.leftHead, 0.0F, 0.0F, 11.0F * knocked);

        reach = hold(time, 1.2F, 1.65F, 1.7F, 1.92F);
        hit = hold(time, 1.75F, 1.92F, 1.96F, 2.35F);
        knocked = hold(time, 1.88F, 2.06F, 2.15F, 2.6F);
        this.rotate(this.leftHead, 0.0F, 0.0F, 12.0F * reach - 14.0F * hit);
        this.rotate(this.middleHead, 2.0F * knocked, 0.0F, -8.0F * knocked);
        this.rotate(this.rightHead, 0.0F, 0.0F, -11.0F * knocked);

        float shake = swell(time, 2.5F, 3.6F);
        this.rotate(this.middleHead, 6.0F * shake, 12.0F * sin((time - 2.5F) * TAU / 0.42F) * shake, 0.0F);
        this.rotateSideHeads(4.0F * shake, 0.0F, -9.0F * shake);
        this.rotate(this.body, 0.0F, 0.0F, 2.5F * (hold(time, 0.68F, 0.9F, 1.0F, 1.6F) - hold(time, 1.88F, 2.1F, 2.2F, 2.8F)));
        for (int i = 0; i < this.spine.length; i++) {
            float delay = 0.07F * i;
            float swing = hold(time, 0.74F + delay, 1.0F + delay, 1.1F + delay, 1.75F + delay)
                    - hold(time, 1.94F + delay, 2.2F + delay, 2.3F + delay, 2.95F + delay);
            this.rotate(this.spine[i], 0.0F, 0.0F, -(3.0F + 3.0F * i) * swing);
        }
    }

    private void animateHeadSpin(float time) {
        float crouch = swell(time, 0.0F, 0.4F);
        float rise = pop(time, 0.2F, 1.65F);
        float landing = swell(time, 1.48F, 2.05F);
        float dizzy = swell(time, 1.75F, 2.6F);
        float beat = (time - 1.75F) * TAU / 0.4F;
        float room = hold(time, 0.05F, 0.4F, 1.6F, 2.1F);
        this.move(this.middleHead, 0.0F, 5.6F * rise, 0.0F);
        this.rotate(this.middleHead, 5.0F * dizzy, 720.0F * smooth(ramp(time, 0.32F, 1.2F)), 4.0F * sin(beat) * dizzy);
        this.scale(this.middleHead, 1.0F + 0.05F * crouch + 0.07F * landing, 1.0F - 0.09F * crouch - 0.12F * landing, 1.0F + 0.05F * crouch + 0.07F * landing);
        this.rotateSideHeads(-15.0F * rise, -9.0F * rise, -11.0F * room);
        this.move(this.body, 0.0F, -0.5F * crouch + 0.5F * rise - 0.8F * landing, 0.0F);
        this.rotate(this.spine[1], -7.0F * rise + 8.0F * landing, 0.0F, 0.0F);
        this.rotate(this.spine[2], -10.0F * rise + 11.0F * landing, 0.0F, 9.0F * sin(beat - 1.0F) * dizzy);
    }

    private void animateAssemble(float time) {
        float age = time * 20.0F;
        float jitter = 0.7F * swell(time, 0.05F, 0.6F) + 1.2F * swell(time, 0.6F, 1.35F);
        float buried = 1.0F - (time > 1.1F ? overshoot((time - 1.1F) / 1.25F) : 0.0F);
        float curl = 1.0F - smooth(ramp(time, 1.3F, 1.1F));
        this.move(this.body, 0.0F, -11.0F * buried, 0.0F);
        this.rotate(this.middleHead, -9.0F * swell(time, 1.2F, 2.2F), 7.0F * sin(age * 0.8F) * jitter, 6.0F * sin(age * 1.1F) * jitter);
        this.move(this.middleHead, 0.0F, 0.5F * Math.abs(sin(age * 0.55F)) * jitter, 0.0F);
        this.rotate(this.spine[0], 6.0F * curl, 0.0F, 0.0F);
        this.rotate(this.spine[1], -44.0F * curl, 0.0F, 0.0F);
        this.rotate(this.spine[2], -36.0F * curl, 0.0F, 0.0F);
        this.growSideHead(this.rightHead, time, 2.05F, 1.0F);
        this.growSideHead(this.leftHead, time, 2.4F, -1.0F);

        float shake = swell(time, 2.95F, 3.9F);
        float beat = (time - 2.95F) * TAU / 0.45F;
        this.rotate(this.middleHead, 4.0F * shake, 13.0F * sin(beat) * shake, 4.0F * sin(beat - 0.7F) * shake);
        this.rotate(this.rightHead, 0.0F, 11.0F * sin(beat - 1.0F) * shake, -8.0F * shake);
        this.rotate(this.leftHead, 0.0F, 11.0F * sin(beat - 1.4F) * shake, 8.0F * shake);
        this.rotate(this.spine[2], 0.0F, 0.0F, 9.0F * sin(beat - 1.6F) * shake);
        this.rotate(this.spine[1], 0.0F, 0.0F, 6.0F * sin(beat - 1.0F) * shake);
        this.move(this.body, 0.0F, 0.7F * swell(time, 2.3F, 3.3F), 0.0F);
    }

    private void growSideHead(ModelPart head, float time, float start, float side) {
        float size = time > start ? Math.max(0.001F, overshoot((time - start) / 0.5F)) : 0.001F;
        float nod = swell(time, start, start + 0.9F);
        this.scale(head, size, size, size);
        this.rotate(head, -10.0F * nod, 0.0F, -9.0F * side * nod);
    }

    private void bend(float pitch, float growth) {
        for (ModelPart part : this.spine) {
            this.rotate(part, pitch, 0.0F, 0.0F);
            pitch *= growth;
        }
    }

    private void sway(float beat, float pitch, float roll, float rollBeat) {
        for (int i = 0; i < this.spine.length; i++) {
            this.rotate(this.spine[i], pitch * sin(beat - 0.7F * (i + 1)), 0.0F, roll * sin(rollBeat - 0.6F * (i + 1)));
            pitch *= 1.45F;
            roll *= 1.4F;
        }
    }

    private void rotateSideHeads(float pitch, float yaw, float roll) {
        this.rotate(this.rightHead, pitch, yaw, roll);
        this.rotate(this.leftHead, pitch, -yaw, -roll);
    }

    private void rotate(ModelPart part, float pitch, float yaw, float roll) {
        part.xRot += pitch * this.weight * DEGREES;
        part.yRot += yaw * this.weight * DEGREES;
        part.zRot += roll * this.weight * DEGREES;
    }

    private void move(ModelPart part, float x, float up, float z) {
        part.x += x * this.weight;
        part.y -= up * this.weight;
        part.z += z * this.weight;
    }

    private void scale(ModelPart part, float x, float y, float z) {
        part.xScale += (x - 1.0F) * this.weight;
        part.yScale += (y - 1.0F) * this.weight;
        part.zScale += (z - 1.0F) * this.weight;
    }

    private static float sin(float value) {
        return (float) Math.sin(value);
    }
}
