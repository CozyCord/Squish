package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BabyEnderDragonModel extends SquishModel<BabyEnderDragonEntity> {

    private static final float DEGREES = Mth.DEG_TO_RAD;
    private static final float PI = Mth.PI;
    private static final float TAU = Mth.TWO_PI;
    private static final float WALK_SPEED = 0.048F;
    private static final CubeDeformation SKIN = new CubeDeformation(0.0F, 0.01F, 0.0F);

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

    public BabyEnderDragonModel(ModelPart root) {
        super(root);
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

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition data = new MeshDefinition();
        PartDefinition root = data.getRoot();

        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(0, 16).addBox(-4.0F, -4.0F, -3.0F, 8.0F, 7.0F, 9.0F)
                        .texOffs(76, 0).addBox(-0.5F, -6.0F, -1.5F, 1.0F, 2.0F, 3.0F)
                        .texOffs(84, 0).addBox(-0.5F, -6.0F, 2.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offset(0.0F, 17.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild("neck",
                CubeListBuilder.create().texOffs(36, 9).addBox(-2.5F, -3.0F, -4.0F, 5.0F, 5.0F, 4.0F),
                PartPose.offset(0.0F, -2.0F, -2.0F));
        PartDefinition head = neck.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.0F, -7.0F, -8.0F, 10.0F, 8.0F, 8.0F)
                        .texOffs(36, 0).addBox(-3.0F, -3.0F, -10.0F, 6.0F, 3.0F, 2.0F),
                PartPose.offset(0.0F, -2.0F, -1.0F));
        head.addOrReplaceChild("right_horn",
                CubeListBuilder.create().texOffs(52, 0).addBox(-1.0F, -3.5F, -1.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offsetAndRotation(-3.0F, -6.5F, -3.0F, 28.0F * DEGREES, 0.0F, 0.0F));
        head.addOrReplaceChild("left_horn",
                CubeListBuilder.create().texOffs(60, 0).addBox(-1.0F, -3.5F, -1.0F, 2.0F, 4.0F, 2.0F),
                PartPose.offsetAndRotation(3.0F, -6.5F, -3.0F, 28.0F * DEGREES, 0.0F, 0.0F));
        head.addOrReplaceChild("jaw",
                CubeListBuilder.create().texOffs(36, 5).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 2.0F),
                PartPose.offset(0.0F, 0.0F, -7.0F));
        PartDefinition rightWing = body.addOrReplaceChild("right_wing",
                CubeListBuilder.create()
                        .texOffs(36, 26).addBox(-7.0F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F)
                        .texOffs(0, 32).addBox(-7.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                PartPose.offsetAndRotation(-3.0F, -3.5F, 0.0F, -24.0F * DEGREES, 12.0F * DEGREES, 40.0F * DEGREES));
        rightWing.addOrReplaceChild("right_wing_tip",
                CubeListBuilder.create()
                        .texOffs(72, 26).addBox(-7.0F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F)
                        .texOffs(28, 32).addBox(-7.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                PartPose.offsetAndRotation(-7.0F, 0.0F, 0.0F, 0.0F, 10.0F * DEGREES, -62.0F * DEGREES));
        PartDefinition leftWing = body.addOrReplaceChild("left_wing",
                CubeListBuilder.create()
                        .texOffs(54, 26).addBox(0.0F, -1.0F, -1.0F, 7.0F, 2.0F, 2.0F)
                        .texOffs(56, 32).addBox(0.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                PartPose.offsetAndRotation(3.0F, -3.5F, 0.0F, -24.0F * DEGREES, -12.0F * DEGREES, -40.0F * DEGREES));
        leftWing.addOrReplaceChild("left_wing_tip",
                CubeListBuilder.create()
                        .texOffs(88, 26).addBox(0.0F, -0.5F, -0.5F, 7.0F, 1.0F, 1.0F)
                        .texOffs(84, 32).addBox(0.0F, 0.0F, 0.0F, 7.0F, 0.0F, 7.0F, SKIN),
                PartPose.offsetAndRotation(7.0F, 0.0F, 0.0F, 0.0F, -10.0F * DEGREES, 62.0F * DEGREES));
        PartDefinition tail = body.addOrReplaceChild("tail",
                CubeListBuilder.create()
                        .texOffs(54, 9).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 4.0F)
                        .texOffs(92, 0).addBox(-0.5F, -4.0F, 0.5F, 1.0F, 2.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -1.5F, 6.0F, 14.0F * DEGREES, 0.0F, 0.0F));
        tail.addOrReplaceChild("tail_tip",
                CubeListBuilder.create().texOffs(70, 9).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 4.0F, 20.0F * DEGREES, 0.0F, 0.0F));
        root.addOrReplaceChild("right_front_leg",
                CubeListBuilder.create().texOffs(36, 18).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                PartPose.offset(-2.5F, 20.0F, -1.0F));
        root.addOrReplaceChild("left_front_leg",
                CubeListBuilder.create().texOffs(48, 18).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                PartPose.offset(2.5F, 20.0F, -1.0F));
        root.addOrReplaceChild("right_hind_leg",
                CubeListBuilder.create().texOffs(60, 18).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 4.0F, 4.0F),
                PartPose.offset(-3.0F, 20.0F, 4.5F));
        root.addOrReplaceChild("left_hind_leg",
                CubeListBuilder.create().texOffs(74, 18).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 4.0F, 4.0F),
                PartPose.offset(3.0F, 20.0F, 4.5F));

        return LayerDefinition.create(data, 128, 64);
    }

    @Override
    protected void pose(BabyEnderDragonEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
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
        float yaw = Math.clamp(headYaw, -50.0F, 50.0F) * look * DEGREES;
        float pitch = Math.clamp(headPitch, -35.0F, 40.0F) * look * DEGREES;
        this.neck.yRot += yaw * 0.4F;
        this.head.yRot += yaw * 0.6F;
        this.neck.xRot += pitch * 0.3F;
        this.head.xRot += pitch * 0.7F;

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

    @Override
    public void poseIdle(float age) {
        this.reset();
        this.animateOnHead(age / 20.0F);
    }

    private void reset() {
        this.root.getAllParts().forEach(ModelPart::resetPose);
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
                float t = Math.clamp(time, 0.0F, 3.8F);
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
        float t = Math.clamp(Mth.positiveModulo(time, 6.0F) - 2.1F, 0.0F, 3.4F);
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
        float angle = (float) Math.asin(Math.clamp((foot - hip) / 4.0F, -0.9F, 0.9F));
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
        this.root.y += 24.0F * (1.0F - size) - 2.6F * jump;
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

    private static float cos(float value) {
        return (float) Math.cos(value);
    }

    private static float spring(float value) {
        float t = value - 1.0F;
        return 1.0F + 2.7F * t * t * t + 1.7F * t * t;
    }

    private static float ramp(float value, float start, float length) {
        return Math.clamp((value - start) / length, 0.0F, 1.0F);
    }

    private static float swell(float value, float start, float end) {
        float wave = sin(ramp(value, start, end - start) * PI);
        return wave * wave;
    }

    private static float smooth(float value) {
        return value * value * (3.0F - 2.0F * value);
    }
}
