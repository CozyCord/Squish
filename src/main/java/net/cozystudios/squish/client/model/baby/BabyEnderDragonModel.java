package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class BabyEnderDragonModel extends SinglePartEntityModel<BabyEnderDragonEntity> {

    private static final float DEGREES = MathHelper.RADIANS_PER_DEGREE;
    private static final float PI = MathHelper.PI;
    private static final float TAU = MathHelper.TAU;
    private static final float WALK_SPEED = 0.048F;
    private static final Dilation SKIN = new Dilation(0.0F, 0.01F, 0.0F);

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart rightWing;
    private final ModelPart rightWingTip;
    private final ModelPart leftWing;
    private final ModelPart leftWingTip;
    private final ModelPart tail;
    private final ModelPart tailTip;
    private final ModelPart rightFrontLeg;
    private final ModelPart leftFrontLeg;
    private final ModelPart rightHindLeg;
    private final ModelPart leftHindLeg;
    private final ModelPart[] legs;
    private final float[] legHeights = {4.0F, 4.0F, 4.0F, 4.0F};
    private final float[] legDepths = {-1.0F, -1.0F, 4.5F, 4.5F};
    private float weight = 1.0F;
    private float tickDelta;

    public BabyEnderDragonModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
        this.jaw = this.head.getChild("jaw");
        this.rightWing = this.body.getChild("right_wing");
        this.rightWingTip = this.rightWing.getChild("right_wing_tip");
        this.leftWing = this.body.getChild("left_wing");
        this.leftWingTip = this.leftWing.getChild("left_wing_tip");
        this.tail = this.body.getChild("tail");
        this.tailTip = this.tail.getChild("tail_tip");
        this.rightFrontLeg = root.getChild("right_front_leg");
        this.leftFrontLeg = root.getChild("left_front_leg");
        this.rightHindLeg = root.getChild("right_hind_leg");
        this.leftHindLeg = root.getChild("left_hind_leg");
        this.legs = new ModelPart[]{this.rightFrontLeg, this.leftFrontLeg, this.rightHindLeg, this.leftHindLeg};
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create()
                        .uv(0, 16).cuboid(-4.0F, -4.0F, -3.0F, 8.0F, 7.0F, 9.0F)
                        .uv(76, 0).cuboid(-0.5F, -6.0F, -1.5F, 1.0F, 2.0F, 3.0F)
                        .uv(84, 0).cuboid(-0.5F, -6.0F, 2.5F, 1.0F, 2.0F, 3.0F),
                ModelTransform.pivot(0.0F, 17.0F, 0.0F));
        ModelPartData neck = body.addChild("neck",
                ModelPartBuilder.create().uv(36, 9).cuboid(-2.5F, -3.0F, -4.0F, 5.0F, 5.0F, 4.0F),
                ModelTransform.pivot(0.0F, -2.0F, -2.0F));
        ModelPartData head = neck.addChild("head",
                ModelPartBuilder.create()
                        .uv(0, 0).cuboid(-5.0F, -7.0F, -8.0F, 10.0F, 8.0F, 8.0F)
                        .uv(36, 0).cuboid(-3.0F, -3.0F, -10.0F, 6.0F, 3.0F, 2.0F),
                ModelTransform.pivot(0.0F, -2.0F, -1.0F));
        head.addChild("right_horn",
                ModelPartBuilder.create().uv(52, 0).cuboid(-1.0F, -3.5F, -1.0F, 2.0F, 4.0F, 2.0F),
                ModelTransform.of(-3.0F, -6.5F, -3.0F, 28.0F * DEGREES, 0.0F, 0.0F));
        head.addChild("left_horn",
                ModelPartBuilder.create().uv(60, 0).cuboid(-1.0F, -3.5F, -1.0F, 2.0F, 4.0F, 2.0F),
                ModelTransform.of(3.0F, -6.5F, -3.0F, 28.0F * DEGREES, 0.0F, 0.0F));
        head.addChild("jaw",
                ModelPartBuilder.create().uv(36, 5).cuboid(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 2.0F),
                ModelTransform.pivot(0.0F, 0.0F, -7.0F));
        ModelPartData rightWing = body.addChild("right_wing",
                ModelPartBuilder.create()
                        .uv(36, 26).cuboid(-7.0F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F)
                        .uv(0, 32).cuboid(-7.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                ModelTransform.of(-3.0F, -3.5F, 0.0F, -24.0F * DEGREES, 12.0F * DEGREES, 40.0F * DEGREES));
        rightWing.addChild("right_wing_tip",
                ModelPartBuilder.create()
                        .uv(72, 26).cuboid(-7.0F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F)
                        .uv(28, 32).cuboid(-7.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                ModelTransform.of(-7.0F, 0.0F, 0.0F, 0.0F, 10.0F * DEGREES, -62.0F * DEGREES));
        ModelPartData leftWing = body.addChild("left_wing",
                ModelPartBuilder.create()
                        .uv(54, 26).cuboid(0.0F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F)
                        .uv(56, 32).cuboid(0.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                ModelTransform.of(3.0F, -3.5F, 0.0F, -24.0F * DEGREES, -12.0F * DEGREES, -40.0F * DEGREES));
        leftWing.addChild("left_wing_tip",
                ModelPartBuilder.create()
                        .uv(88, 26).cuboid(0.0F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F)
                        .uv(84, 32).cuboid(0.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                ModelTransform.of(7.0F, 0.0F, 0.0F, 0.0F, -10.0F * DEGREES, 62.0F * DEGREES));
        ModelPartData tail = body.addChild("tail",
                ModelPartBuilder.create()
                        .uv(54, 9).cuboid(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F)
                        .uv(92, 0).cuboid(-0.5F, -4.0F, 0.5F, 1.0F, 2.0F, 3.0F),
                ModelTransform.of(0.0F, -1.5F, 6.0F, 14.0F * DEGREES, 0.0F, 0.0F));
        tail.addChild("tail_tip",
                ModelPartBuilder.create().uv(70, 9).cuboid(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F),
                ModelTransform.of(0.0F, 0.0F, 4.0F, 20.0F * DEGREES, 0.0F, 0.0F));
        root.addChild("right_front_leg",
                ModelPartBuilder.create().uv(36, 18).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                ModelTransform.pivot(-2.5F, 20.0F, -1.0F));
        root.addChild("left_front_leg",
                ModelPartBuilder.create().uv(48, 18).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                ModelTransform.pivot(2.5F, 20.0F, -1.0F));
        root.addChild("right_hind_leg",
                ModelPartBuilder.create().uv(60, 18).cuboid(-1.5F, 0.0F, -2.0F, 3.0F, 4.0F, 4.0F),
                ModelTransform.pivot(-3.0F, 20.0F, 4.5F));
        root.addChild("left_hind_leg",
                ModelPartBuilder.create().uv(74, 18).cuboid(-1.5F, 0.0F, -2.0F, 3.0F, 4.0F, 4.0F),
                ModelTransform.pivot(3.0F, 20.0F, 4.5F));

        return TexturedModelData.of(data, 128, 64);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void animateModel(BabyEnderDragonEntity entity, float limbAngle, float limbDistance, float tickDelta) {
        this.tickDelta = tickDelta;
    }

    @Override
    public void setAngles(BabyEnderDragonEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.reset();

        float seconds = (animationProgress + entity.getAnimationOffset()) / 20.0F;
        if (entity.isPlayingHatchAnimation()) {
            float hatch = entity.getHatchTime(this.tickDelta);
            this.animateHatch(hatch);
            this.weight = smooth(ramp(hatch, 2.6F, 0.6F));
            this.animateIdle(seconds);
            this.weight = 1.0F;
            return;
        }

        float sit = smooth(entity.getSitProgress(this.tickDelta));
        float air = smooth(entity.getAirProgress(this.tickDelta)) * (1.0F - sit);
        float glide = smooth(entity.getGlideProgress(this.tickDelta)) * air;
        float bite = entity.getBiteTime(this.tickDelta);
        float strike = bite <= 0.0F ? 0.0F : smooth(ramp(bite, 0.0F, 0.1F)) * (1.0F - smooth(ramp(bite, 0.48F, 0.12F)));
        float ground = (1.0F - sit) * (1.0F - air);
        float walk = Math.min(limbDistance * 2.5F, 1.0F) * ground * (1.0F - strike);

        float look = 1.0F - 0.6F * glide;
        float yaw = MathHelper.clamp(headYaw, -50.0F, 50.0F) * look * DEGREES;
        float pitch = MathHelper.clamp(headPitch, -35.0F, 40.0F) * look * DEGREES;
        this.neck.yaw += yaw * 0.4F;
        this.head.yaw += yaw * 0.6F;
        this.neck.pitch += pitch * 0.3F;
        this.head.pitch += pitch * 0.7F;

        this.weight = ground * (1.0F - walk);
        this.animateIdle(seconds);
        this.animateFidget(entity.getFidget(), entity.getFidgetTime(this.tickDelta));
        this.weight = walk;
        this.animateWalk(limbAngle * WALK_SPEED * TAU);
        this.weight = 1.0F;
        this.animateSit(sit);
        this.weight = sit;
        this.animateSitting(seconds);
        this.weight = air - glide;
        this.animateHover(seconds);
        this.weight = glide;
        this.animateGlide(seconds, entity.getFlightPitch(this.tickDelta));
        this.weight = 1.0F;
        this.animateSniff(entity.getSniffTime(this.tickDelta));
        this.animateBite(bite, ground);
        this.animateBreath(entity.getBreathTime(this.tickDelta));
    }

    public void poseOnHead(float age) {
        this.reset();
        this.animateOnHead(age / 20.0F);
    }

    private void reset() {
        this.root.traverse().forEach(ModelPart::resetTransform);
        this.weight = 1.0F;
    }

    private void animateIdle(float time) {
        float beat = time * PI;
        float sin = sin(beat);

        this.scale(this.body, 1.0F + 0.015F * sin, 1.0F + 0.02F * sin, 1.0F);
        this.rotate(this.neck, 2.0F * sin(beat - 0.4F), 0.0F, 0.0F);
        this.rotate(this.head, -4.0F * sin, 0.0F, 3.0F * sin(beat * 0.5F));
        this.rotate(this.jaw, 2.0F + 2.0F * sin, 0.0F, 0.0F);
        this.rotateWings(0.0F, 0.0F, 4.0F * sin(beat - 0.5F));
        this.rotateWingTips(0.0F, 0.0F, -5.0F * sin(beat - 0.9F));
        this.rotate(this.tail, 0.0F, 12.0F * sin(beat * 0.5F), 0.0F);
        this.rotate(this.tailTip, 3.0F * sin, 16.0F * sin(beat * 0.5F - 0.7F), 0.0F);
    }

    private void animateFidget(BabyEnderDragonEntity.Fidget fidget, float time) {
        if (time <= 0.0F) return;
        switch (fidget) {
            case FLUTTER -> {
                float t = MathHelper.clamp(time, 0.0F, 3.8F);
                float fade = 1.0F - t / 3.8F;
                float ease = smooth(ramp(t, 0.0F, 0.7F)) * fade * fade;
                float wave = TAU * (2.1F * t - 1.2F * t * t / 7.6F);
                this.move(this.body, 0.0F, 0.35F * ease, 0.0F);
                this.rotateWings(8.0F * ease, 9.0F * sin(wave) * ease, (8.0F + 30.0F * sin(wave)) * ease);
                this.rotateWingTips(0.0F, 0.0F, (8.0F + 24.0F * sin(wave - 1.0F)) * ease);
                this.rotate(this.head, -5.0F * ease, 0.0F, 0.0F);
                this.rotate(this.tail, 6.0F * ease, 0.0F, 0.0F);
            }
            case HEAD_SHAKE -> {
                float ease = swell(time, 0.0F, 2.1F);
                float wave = time * TAU / 0.55F;
                this.rotate(this.head, 5.0F * ease, 16.0F * sin(wave) * ease, 5.0F * sin(wave - 0.7F) * ease);
                this.rotate(this.neck, 0.0F, 4.0F * sin(wave + 0.4F) * ease, 0.0F);
                this.rotate(this.tail, 0.0F, -7.0F * sin(wave - 0.8F) * ease, 0.0F);
            }
            case TAIL_FLICK -> {
                float ease = swell(time, 0.0F, 2.0F);
                float wave = time * TAU / 0.9F;
                this.rotate(this.tail, 6.0F * ease, 15.0F * sin(wave) * ease, 0.0F);
                this.rotate(this.tailTip, 7.0F * ease, 21.0F * sin(wave - 0.8F) * ease, 0.0F);
            }
        }
    }

    private void animateWalk(float wave) {
        float sin = sin(wave);
        float cos = cos(wave);

        this.move(this.body, 0.0F, 0.45F - 0.2F * cos(2.0F * wave), 0.0F);
        this.rotate(this.body, 0.0F, 0.0F, 4.0F * sin);
        this.scale(this.body, 1.0F, 1.0F + 0.03F * cos(2.0F * wave), 1.0F);
        this.stepLeg(this.rightFrontLeg, sin, cos);
        this.stepLeg(this.leftHindLeg, sin, cos);
        this.stepLeg(this.leftFrontLeg, -sin, -cos);
        this.stepLeg(this.rightHindLeg, -sin, -cos);

        this.rotate(this.neck, 3.0F * sin(2.0F * wave), 0.0F, 0.0F);
        this.rotate(this.head, -5.0F * sin(2.0F * wave - 0.4F), 0.0F, -3.0F * sin);
        this.rotateWings(0.0F, 0.0F, 7.0F * sin(2.0F * wave - 0.6F));
        this.rotateWingTips(0.0F, 0.0F, -8.0F * sin(2.0F * wave - 1.2F));
        this.rotate(this.tail, 0.0F, 16.0F * sin, 0.0F);
        this.rotate(this.tailTip, 0.0F, 20.0F * sin(wave - 0.8F), 0.0F);
    }

    private void stepLeg(ModelPart leg, float sin, float cos) {
        float lift = Math.max(0.0F, sin);
        this.rotate(leg, 34.0F * cos, 0.0F, 0.0F);
        this.move(leg, 0.0F, lift * lift * 1.1F + 0.55F * cos * cos, 0.0F);
    }

    private void animateSit(float amount) {
        if (amount <= 0.0F) return;
        this.rotate(this.body, -30.0F * amount, 0.0F, 0.0F);
        this.move(this.body, 0.0F, -1.1F * amount, 0.0F);
        this.move(this.rightFrontLeg, 0.0F, 0.0F, -1.4F * amount);
        this.move(this.leftFrontLeg, 0.0F, 0.0F, -1.4F * amount);
        this.rotateFrontLegs(-4.0F * amount, 0.0F, 3.0F * amount);
        float drop = 4.0F * cos(1.5F * amount) + 2.0F * sin(1.5F * amount) - 4.0F;
        this.move(this.rightHindLeg, 0.0F, drop, 0.4F * amount);
        this.move(this.leftHindLeg, 0.0F, drop, 0.4F * amount);
        this.rotateHindLegs(-86.0F * amount, -20.0F * amount, 0.0F);

        this.rotate(this.neck, 8.0F * amount, 0.0F, 0.0F);
        this.rotate(this.head, 20.0F * amount, 0.0F, 0.0F);
        this.rotate(this.jaw, 2.0F * amount, 0.0F, 0.0F);
        this.rotateWings(-10.0F * amount, 36.0F * amount, 8.0F * amount);
        this.rotateWingTips(0.0F, 0.0F, 2.0F * amount);
        this.rotate(this.tail, 14.0F * amount, 22.0F * amount, 0.0F);
        this.rotate(this.tailTip, -6.0F * amount, 34.0F * amount, 0.0F);
    }

    private void animateSitting(float time) {
        float beat = time * PI;
        float sin = sin(beat);

        this.scale(this.body, 1.0F + 0.015F * sin, 1.0F + 0.015F * sin, 1.0F);
        this.rotate(this.head, -3.0F * sin, 0.0F, 6.0F * sin(beat * 0.5F));
        this.rotate(this.jaw, 2.0F * sin, 0.0F, 0.0F);
        this.rotateWings(0.0F, 0.0F, 2.0F * sin(beat - 0.5F));
        this.rotate(this.tailTip, 0.0F, 14.0F * sin(beat), 0.0F);
    }

    private void animateSniff(float time) {
        if (time <= 0.0F) return;
        float progress = time / 2.0F;
        float ease = swell(progress, 0.0F, 1.0F);
        float age = time * 20.0F;

        this.rotate(this.neck, -6.0F * ease, 0.0F, 0.0F);
        this.rotate(this.head, -(14.0F + 4.0F * sin(age * 0.7F)) * ease, 14.0F * sin(progress * TAU) * sin(progress * PI), 0.0F);
        this.rotate(this.jaw, (3.0F + 3.0F * sin(age * 0.7F)) * ease, 0.0F, 0.0F);
        this.rotateWings(0.0F, 0.0F, 4.0F * sin(age * 0.35F) * ease);
        this.rotate(this.tail, 0.0F, 10.0F * sin(age * 0.35F) * ease, 0.0F);
        this.rotate(this.tailTip, 0.0F, 14.0F * sin(age * 0.35F - 0.8F) * ease, 0.0F);
    }

    private void animateHover(float time) {
        float wave = time / 0.6F * TAU;

        this.lift(-0.7F * sin(wave - 0.5F));
        this.tilt(-14.0F);
        this.rotateWings(16.0F, 6.0F + 9.0F * sin(wave), -22.0F + 42.0F * sin(wave));
        this.rotateWingTips(0.0F, 0.0F, 42.0F - 30.0F * cos(wave));
        this.rotateFrontLegs(34.0F + 5.0F * sin(wave - 0.9F), 0.0F, 0.0F);
        this.rotateHindLegs(30.0F + 6.0F * sin(wave - 1.2F), 0.0F, 0.0F);
        this.rotate(this.neck, 4.0F, 0.0F, 0.0F);
        this.rotate(this.head, 10.0F + 2.0F * sin(wave - 0.8F), 0.0F, 0.0F);
        this.rotate(this.tail, -12.0F + 5.0F * sin(wave - 1.0F), 0.0F, 0.0F);
        this.rotate(this.tailTip, -14.0F + 8.0F * sin(wave - 1.7F), 0.0F, 0.0F);
    }

    private void animateGlide(float time, float flightPitch) {
        float beat = time * PI;
        float sin = sin(beat);

        this.lift(0.35F * sin);
        this.tilt(6.0F);
        this.rotate(this.body, 0.0F, 0.0F, 3.0F * sin);
        this.rotateWings(20.0F, 2.0F, -26.0F + 4.0F * sin(beat - 0.4F));
        this.rotateWingTips(0.0F, 0.0F, 50.0F + 6.0F * sin(beat - 1.0F));
        this.rotateFrontLegs(62.0F + 3.0F * sin, 0.0F, 0.0F);
        this.rotateHindLegs(66.0F + 3.0F * sin(beat - 0.5F), 0.0F, 0.0F);
        this.rotate(this.neck, -4.0F, 0.0F, 0.0F);
        this.rotate(this.head, -3.0F + 2.0F * sin, 0.0F, -3.0F * sin);
        this.rotate(this.tail, -16.0F + 4.0F * sin(beat - 0.6F), 6.0F * sin(beat - 0.6F), 0.0F);
        this.rotate(this.tailTip, -18.0F + 6.0F * sin(beat - 1.3F), 9.0F * sin(beat - 1.3F), 0.0F);

        float climb = smooth(ramp(-flightPitch, 6.0F, 18.0F));
        float dive = smooth(ramp(flightPitch, 12.0F, 18.0F));
        float t = MathHelper.clamp(MathHelper.floorMod(time, 6.0F) - 2.1F, 0.0F, 3.4F);
        float ease = smooth(ramp(t, 0.0F, 0.6F)) * (1.0F - smooth(ramp(t, 1.2F, 2.2F)));
        this.flapWhileGliding(TAU * (1.55F * t - 0.5F * t * t / 6.8F), ease * (1.0F - climb) * (1.0F - dive));
        this.flapWhileGliding(TAU * 1.5F * time, climb);
    }

    private void flapWhileGliding(float wave, float ease) {
        if (ease <= 0.0F) return;
        this.lift((0.7F - 0.6F * sin(wave - 0.5F)) * ease);
        this.rotateWings(0.0F, 9.0F * sin(wave) * ease, (4.0F + 34.0F * sin(wave)) * ease);
        this.rotateWingTips(0.0F, 0.0F, (-6.0F - 24.0F * cos(wave)) * ease);
        this.rotateFrontLegs(4.0F * sin(wave - 0.9F) * ease, 0.0F, 0.0F);
        this.rotateHindLegs(5.0F * sin(wave - 1.2F) * ease, 0.0F, 0.0F);
        this.rotate(this.head, (-4.0F + 2.0F * sin(wave - 0.8F)) * ease, 0.0F, 0.0F);
        this.rotate(this.tail, 4.0F * sin(wave - 1.0F) * ease, 0.0F, 0.0F);
        this.rotate(this.tailTip, 6.0F * sin(wave - 1.7F) * ease, 0.0F, 0.0F);
    }

    private void animateBite(float time, float ground) {
        if (time <= 0.0F) return;
        float progress = time / 0.6F;
        float windup = swell(progress, 0.0F, 0.55F);
        float lunge = sin(PI * (float) Math.pow(ramp(progress, 0.28F, 0.72F), 0.7));
        lunge *= lunge;
        float open = smooth(ramp(progress, 0.0F, 0.4F)) * (1.0F - smooth(ramp(progress, 0.48F, 0.2F)));
        float shift = 0.9F * windup - 2.2F * lunge;

        this.rotate(this.body, -7.0F * windup + 7.0F * lunge, 0.0F, 0.0F);
        this.move(this.body, 0.0F, -0.5F * windup + 0.25F * lunge, shift);
        this.rotate(this.neck, -10.0F * windup + 9.0F * lunge, 0.0F, 0.0F);
        this.move(this.neck, 0.0F, 0.0F, 0.5F * windup - lunge);
        this.rotate(this.head, -12.0F * windup + 5.0F * lunge, 0.0F, 0.0F);
        this.rotate(this.jaw, 42.0F * open, 0.0F, 0.0F);
        this.rotateWings(0.0F, 0.0F, 16.0F * windup - 10.0F * lunge);
        this.rotateWingTips(0.0F, 0.0F, 8.0F * windup - 8.0F * lunge);
        this.rotate(this.tail, -8.0F * windup + 14.0F * lunge, 0.0F, 0.0F);
        this.rotate(this.tailTip, -6.0F * windup + 12.0F * lunge, 0.0F, 0.0F);

        this.weight = ground;
        this.biteStep(this.rightFrontLeg, shift, progress);
        this.biteStep(this.leftFrontLeg, shift, progress - 0.05F);
        this.placeFoot(this.rightHindLeg, shift, 0.0F, 0.0F, 2.0F);
        this.placeFoot(this.leftHindLeg, shift, 0.0F, 0.0F, 2.0F);
        this.weight = 1.0F;
    }

    private void biteStep(ModelPart leg, float shift, float progress) {
        float step = -2.5F * smooth(ramp(progress, 0.26F, 0.22F)) * (1.0F - smooth(ramp(progress, 0.68F, 0.24F)));
        float lift = 1.5F * swell(progress, 0.26F, 0.48F) + 0.8F * swell(progress, 0.68F, 0.92F);
        this.placeFoot(leg, shift, step, lift, 1.3F);
    }

    private void placeFoot(ModelPart leg, float hip, float foot, float lift, float heel) {
        float angle = (float) Math.asin(MathHelper.clamp((foot - hip) / 4.0F, -0.9F, 0.9F));
        this.rotate(leg, angle / DEGREES, 0.0F, 0.0F);
        this.move(leg, 0.0F, 4.0F * cos(angle) + heel * Math.abs(sin(angle)) - 4.0F + lift, hip);
    }

    private void animateBreath(float time) {
        if (time <= 0.0F) return;
        float inhale = smooth(ramp(time, 0.0F, 0.55F)) * (1.0F - smooth(ramp(time, 0.55F, 0.25F)));
        float blow = smooth(ramp(time, 0.6F, 0.25F)) * (1.0F - smooth(ramp(time, 1.4F, 0.6F)));
        float shake = sin(time * 16.0F) * blow;
        float chest = 1.0F + 0.07F * inhale - 0.02F * blow;

        this.rotate(this.body, -7.0F * inhale + 4.0F * blow, 0.0F, 0.0F);
        this.scale(this.body, chest, chest, 1.0F);
        this.rotate(this.neck, -16.0F * inhale + 10.0F * blow, 0.0F, 0.0F);
        this.move(this.neck, 0.0F, 0.0F, -0.8F * blow);
        this.rotate(this.head, -16.0F * inhale + 3.0F * blow, 0.0F, 1.5F * shake);
        this.rotate(this.jaw, 6.0F * inhale + (38.0F + 3.0F * sin(time * 16.0F)) * blow, 0.0F, 0.0F);
        this.rotateWings(6.0F * blow, -10.0F * inhale + 22.0F * blow, 20.0F * inhale - 4.0F * blow + 3.0F * shake);
        this.rotateWingTips(0.0F, 0.0F, 14.0F * inhale + 20.0F * blow);
        this.rotate(this.tail, 8.0F * inhale - 8.0F * blow, 0.0F, 0.0F);
        this.rotate(this.tailTip, 10.0F * inhale - 6.0F * blow, 5.0F * shake, 0.0F);
    }

    private void animateHatch(float time) {
        float progress = time / 3.2F;
        float age = time * 20.0F;
        float curl = 1.0F - smooth(ramp(progress, 0.5F, 0.16F));
        float open = smooth(ramp(progress, 0.5F, 0.14F)) * (1.0F - smooth(ramp(progress, 0.72F, 0.28F)));
        float size = 0.62F + 0.38F * spring(ramp(progress, 0.48F, 0.2F));
        float rock = sin(age * 0.95F) * (swell(progress, 0.04F, 0.24F) + 1.25F * swell(progress, 0.26F, 0.52F));
        float jump = swell(progress, 0.5F, 0.78F);
        float shake = swell(progress, 0.7F, 1.0F);

        this.move(this.body, 0.0F, -3.0F * curl, 0.0F);
        this.rotate(this.body, 0.0F, 0.0F, 9.0F * rock);
        this.rotateFrontLegs(-80.0F * curl - 24.0F * jump, -8.0F * curl, 0.0F);
        this.rotateHindLegs(-84.0F * curl + 24.0F * jump, -14.0F * curl, 0.0F);
        for (ModelPart leg : this.legs) this.move(leg, 0.0F, -2.0F * curl, 0.0F);
        this.rotate(this.neck, 20.0F * curl, 0.0F, 0.0F);
        this.rotate(this.head, 18.0F * curl - 14.0F * open, 12.0F * sin(age * 0.6F) * shake, 5.0F * sin(age * 0.6F - 0.7F) * shake);
        this.rotateWings(-12.0F * curl + 8.0F * open, 52.0F * curl, -14.0F * curl + 18.0F * open + 5.0F * sin(age * 0.6F) * shake);
        this.rotateWingTips(0.0F, 0.0F, -6.0F * curl + 40.0F * open);
        this.rotate(this.jaw, 30.0F * open * swell(progress, 0.5F, 0.9F), 0.0F, 0.0F);
        this.rotate(this.tail, 10.0F * open, 48.0F * curl, 0.0F);
        this.rotate(this.tailTip, 0.0F, 62.0F * curl + 14.0F * sin(age * 0.6F - 0.8F) * shake, 0.0F);

        this.root.xScale = size;
        this.root.yScale = size;
        this.root.zScale = size;
        this.root.pivotY += 24.0F * (1.0F - size) - 2.6F * jump;
    }

    private void animateOnHead(float time) {
        float beat = time * PI;
        float sin = sin(beat);

        this.move(this.body, 0.0F, -4.0F, 0.0F);
        this.scale(this.body, 1.0F + 0.015F * sin, 1.0F + 0.02F * sin, 1.0F);
        this.move(this.rightFrontLeg, 0.0F, -2.4F, -1.0F);
        this.move(this.leftFrontLeg, 0.0F, -2.4F, -1.0F);
        this.move(this.rightHindLeg, 0.0F, -2.0F, 0.0F);
        this.move(this.leftHindLeg, 0.0F, -2.0F, 0.0F);
        this.rotateFrontLegs(-89.0F, -22.0F + 3.0F * sin(beat - 0.5F), 0.0F);
        this.rotateHindLegs(89.0F, 26.0F, 0.0F);
        this.rotate(this.neck, 6.0F + 2.0F * sin, 0.0F, 0.0F);
        this.rotate(this.head, -4.0F - 3.0F * sin, 0.0F, 5.0F * sin(beat * 0.5F));
        this.rotate(this.jaw, 2.0F + 2.0F * sin, 0.0F, 0.0F);
        this.rotateWings(-4.0F, 34.0F, -10.0F + 3.0F * sin(beat - 0.5F));
        this.rotateWingTips(0.0F, 0.0F, 10.0F - 3.0F * sin(beat - 0.9F));
        this.rotate(this.tail, -4.0F, 14.0F * sin(beat * 0.5F), 0.0F);
        this.rotate(this.tailTip, -6.0F, 20.0F * sin(beat * 0.5F - 0.7F), 0.0F);
    }

    private void tilt(float degrees) {
        float sin = sin(-degrees * DEGREES);
        float cos = cos(degrees * DEGREES);

        this.rotate(this.body, degrees, 0.0F, 0.0F);
        for (int i = 0; i < this.legs.length; i++) {
            float y = this.legHeights[i] - 7.0F;
            float z = this.legDepths[i];
            this.move(this.legs[i], 0.0F, y * cos - z * sin - y, y * sin + z * cos - z);
            this.rotate(this.legs[i], degrees, 0.0F, 0.0F);
        }
    }

    private void lift(float height) {
        this.move(this.body, 0.0F, height, 0.0F);
        for (ModelPart leg : this.legs) this.move(leg, 0.0F, height, 0.0F);
    }

    private void rotateWings(float pitch, float yaw, float roll) {
        this.rotate(this.rightWing, pitch, yaw, roll);
        this.rotate(this.leftWing, pitch, -yaw, -roll);
    }

    private void rotateWingTips(float pitch, float yaw, float roll) {
        this.rotate(this.rightWingTip, pitch, yaw, roll);
        this.rotate(this.leftWingTip, pitch, -yaw, -roll);
    }

    private void rotateFrontLegs(float pitch, float yaw, float roll) {
        this.rotate(this.rightFrontLeg, pitch, yaw, roll);
        this.rotate(this.leftFrontLeg, pitch, -yaw, -roll);
    }

    private void rotateHindLegs(float pitch, float yaw, float roll) {
        this.rotate(this.rightHindLeg, pitch, yaw, roll);
        this.rotate(this.leftHindLeg, pitch, -yaw, -roll);
    }

    private void rotate(ModelPart part, float pitch, float yaw, float roll) {
        part.pitch += pitch * this.weight * DEGREES;
        part.yaw += yaw * this.weight * DEGREES;
        part.roll += roll * this.weight * DEGREES;
    }

    private void move(ModelPart part, float x, float up, float z) {
        part.pivotX += x * this.weight;
        part.pivotY -= up * this.weight;
        part.pivotZ += z * this.weight;
    }

    private void scale(ModelPart part, float x, float y, float z) {
        part.xScale += (x - 1.0F) * this.weight;
        part.yScale += (y - 1.0F) * this.weight;
        part.zScale += (z - 1.0F) * this.weight;
    }

    private static float sin(float value) {
        return (float) Math.sin(value);
    }

    private static float cos(float value) {
        return (float) Math.cos(value);
    }

    private static float spring(float value) {
        float t = value - 1.0F;
        return 1.0F + 2.7F * t * t * t + 1.7F * t * t;
    }

    private static float ramp(float value, float start, float length) {
        return MathHelper.clamp((value - start) / length, 0.0F, 1.0F);
    }

    private static float swell(float value, float start, float end) {
        float wave = sin(ramp(value, start, end - start) * PI);
        return wave * wave;
    }

    private static float smooth(float value) {
        return value * value * (3.0F - 2.0F * value);
    }
}
