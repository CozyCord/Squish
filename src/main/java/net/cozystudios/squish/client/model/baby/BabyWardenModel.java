package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelPartNames;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.util.math.MathHelper;

public class BabyWardenModel extends SinglePartEntityModel<BabyWardenEntity> {

    private static final float DEGREES = MathHelper.RADIANS_PER_DEGREE;

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart rightTendril;
    private final ModelPart leftTendril;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightRibcage;
    private final ModelPart leftRibcage;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;
    private float tickDelta;

    public BabyWardenModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild(EntityModelPartNames.BODY);
        this.head = this.body.getChild(EntityModelPartNames.HEAD);
        this.rightTendril = this.head.getChild("right_tendril");
        this.leftTendril = this.head.getChild("left_tendril");
        this.rightArm = this.body.getChild(EntityModelPartNames.RIGHT_ARM);
        this.leftArm = this.body.getChild(EntityModelPartNames.LEFT_ARM);
        this.rightRibcage = this.body.getChild("right_ribcage");
        this.leftRibcage = this.body.getChild("left_ribcage");
        this.rightLeg = root.getChild(EntityModelPartNames.RIGHT_LEG);
        this.leftLeg = root.getChild(EntityModelPartNames.LEFT_LEG);
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();

        ModelPartData body = root.addChild(EntityModelPartNames.BODY,
                ModelPartBuilder.create().uv(0, 16).cuboid(-4.5F, -6.0F, -3.0F, 9.0F, 6.0F, 6.0F),
                ModelTransform.pivot(0.0F, 20.0F, 0.0F));
        ModelPartData head = body.addChild(EntityModelPartNames.HEAD,
                ModelPartBuilder.create().uv(0, 0).cuboid(-5.0F, -8.0F, -4.5F, 10.0F, 8.0F, 8.0F),
                ModelTransform.pivot(0.0F, -6.0F, 0.0F));
        head.addChild("right_tendril",
                ModelPartBuilder.create().uv(0, 28).cuboid(-7.0F, -6.0F, 0.0F, 7.0F, 8.0F, 0.0F, new Dilation(0.0F, 0.0F, 0.01F)),
                ModelTransform.pivot(-5.0F, -6.0F, 0.0F));
        head.addChild("left_tendril",
                ModelPartBuilder.create().uv(14, 28).cuboid(0.0F, -6.0F, 0.0F, 7.0F, 8.0F, 0.0F, new Dilation(0.0F, 0.0F, 0.01F)),
                ModelTransform.pivot(5.0F, -6.0F, 0.0F));
        body.addChild(EntityModelPartNames.RIGHT_ARM,
                ModelPartBuilder.create().uv(36, 0).cuboid(-3.0F, 0.0F, -2.0F, 3.0F, 8.0F, 4.0F),
                ModelTransform.pivot(-4.5F, -5.5F, 0.0F));
        body.addChild(EntityModelPartNames.LEFT_ARM,
                ModelPartBuilder.create().uv(50, 0).cuboid(0.0F, 0.0F, -2.0F, 3.0F, 8.0F, 4.0F),
                ModelTransform.pivot(4.5F, -5.5F, 0.0F));
        body.addChild("right_ribcage",
                ModelPartBuilder.create().uv(28, 28).cuboid(0.0F, -2.0F, -0.05F, 4.0F, 5.0F, 0.0F),
                ModelTransform.pivot(-4.5F, -3.0F, -3.1F));
        body.addChild("left_ribcage",
                ModelPartBuilder.create().uv(36, 28).cuboid(-4.0F, -2.0F, -0.05F, 4.0F, 5.0F, 0.0F),
                ModelTransform.pivot(4.5F, -3.0F, -3.1F));
        root.addChild(EntityModelPartNames.RIGHT_LEG,
                ModelPartBuilder.create().uv(30, 16).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                ModelTransform.pivot(-2.5F, 20.0F, 0.0F));
        root.addChild(EntityModelPartNames.LEFT_LEG,
                ModelPartBuilder.create().uv(42, 16).cuboid(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                ModelTransform.pivot(2.5F, 20.0F, 0.0F));

        return TexturedModelData.of(data, 64, 64);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void animateModel(BabyWardenEntity entity, float limbAngle, float limbDistance, float tickDelta) {
        this.tickDelta = tickDelta;
    }

    @Override
    public void setAngles(BabyWardenEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.root.traverse().forEach(ModelPart::resetTransform);

        float sit = smooth(entity.getSitProgress(this.tickDelta));
        float attack = entity.getAttackProgress(this.tickDelta);
        float strike = smooth(ramp(attack, 0.0F, 0.15F)) * (1.0F - smooth(ramp(attack, 0.8F, 0.2F)));
        float boom = entity.getBoomTime(this.tickDelta);
        float brace = BabyAnimUtil.hold(boom, 0.0F, 0.6F, 2.5F, 2.95F) * (1.0F - sit);
        float walk = Math.min(limbDistance * 2.5F, 1.0F) * (1.0F - sit) * (1.0F - strike) * (1.0F - brace);
        float look = 1.0F - 0.8F * brace;

        this.head.yaw = MathHelper.clamp(headYaw, -40.0F, 40.0F) * look * DEGREES;
        this.head.pitch = MathHelper.clamp(headPitch, -25.0F, 40.0F) * look * DEGREES;

        this.animateIdle(animationProgress);
        this.animateWalk(limbAngle * BabyAnimUtil.WALK_CYCLE, walk);
        this.animateFidget(entity.getFidget(), entity.getFidgetTime(this.tickDelta), (1.0F - walk) * (1.0F - sit) * (1.0F - strike) * (1.0F - brace));
        this.animateSit(sit);
        this.animateSniff(entity.getSniffProgress(this.tickDelta), animationProgress);
        this.animateAttack(attack);
        this.animateSonicBoom(boom, animationProgress, 1.0F - sit);
        this.animateEmerge(entity.getEmergeProgress(this.tickDelta), animationProgress);
    }

    private void animateIdle(float age) {
        float beat = age * 0.05F * MathHelper.PI;
        float sin = MathHelper.sin(beat);
        float cos = MathHelper.cos(beat);

        this.body.pivotY += 0.2F - 0.2F * cos;
        this.body.roll += 2.0F * cos * DEGREES;
        this.leftArm.roll -= (5.0F + 5.0F * sin) * DEGREES;
        this.rightArm.roll += (5.0F + 5.0F * sin) * DEGREES;
        this.head.pitch -= 5.0F * sin * DEGREES;

        float sway = MathHelper.sin(beat - 0.9F) * 7.0F * DEGREES;
        float twitch = Math.max(0.0F, MathHelper.sin(age * 0.043F) - 0.9F) * 10.0F * MathHelper.sin(age * 1.4F) * 9.0F * DEGREES;
        this.leftTendril.roll += sway + twitch;
        this.rightTendril.roll -= sway + twitch;
        this.leftTendril.yaw -= MathHelper.sin(beat * 0.5F) * 10.0F * DEGREES;
        this.rightTendril.yaw += MathHelper.sin(beat * 0.5F) * 10.0F * DEGREES;
    }

    private void animateWalk(float swing, float weight) {
        float sin = MathHelper.sin(swing);
        float cos = MathHelper.cos(swing);
        float sinDouble = MathHelper.sin(swing * 2.0F);
        float cosDouble = MathHelper.cos(swing * 2.0F);
        float bob = 0.5F * sinDouble * weight;

        this.body.pivotY += bob;
        this.leftLeg.pivotY += bob;
        this.rightLeg.pivotY += bob;
        this.body.roll += 5.0F * sin * weight * DEGREES;
        this.body.yScale += 0.05F * cosDouble * weight;

        this.leftArm.pitch += 40.0F * cos * weight * DEGREES;
        this.rightArm.pitch -= 40.0F * cos * weight * DEGREES;
        this.leftLeg.pitch += (15.0F - 40.0F * cos) * weight * DEGREES;
        this.rightLeg.pitch += (15.0F + 40.0F * cos) * weight * DEGREES;

        this.head.pitch -= 5.0F * cosDouble * weight * DEGREES;
        this.head.roll += 2.0F * sinDouble * weight * DEGREES;

        float drag = MathHelper.sin(swing * 2.0F - 0.8F) * 8.0F * weight * DEGREES;
        this.leftTendril.roll += drag;
        this.rightTendril.roll -= drag;
    }

    private void animateSit(float weight) {
        this.body.pivotY += 3.3F * weight;
        this.leftLeg.pivotY += 2.5F * weight;
        this.rightLeg.pivotY += 2.5F * weight;
        this.leftLeg.pivotZ -= 2.5F * weight;
        this.rightLeg.pivotZ -= 2.5F * weight;
        this.leftLeg.pitch -= 86.0F * weight * DEGREES;
        this.rightLeg.pitch -= 86.0F * weight * DEGREES;
        this.leftLeg.yaw -= 22.0F * weight * DEGREES;
        this.rightLeg.yaw += 22.0F * weight * DEGREES;
        this.leftArm.pitch -= 42.0F * weight * DEGREES;
        this.rightArm.pitch -= 42.0F * weight * DEGREES;
        this.leftArm.roll -= 6.0F * weight * DEGREES;
        this.rightArm.roll += 6.0F * weight * DEGREES;
    }

    private void animateFidget(BabyWardenEntity.Fidget fidget, float time, float weight) {
        if (time <= 0.0F || weight <= 0.0F) return;
        switch (fidget) {
            case STRETCH -> this.animateStretch(time, weight);
            case HEAD_TILT -> this.animateHeadTilt(time, weight);
            case TENDRIL_SHAKE -> this.animateTendrilShake(time, weight);
        }
    }

    private void animateStretch(float time, float weight) {
        float age = time * 20.0F;
        float reach = BabyAnimUtil.hold(time, 0.1F, 1.1F, 1.7F, 2.6F) * weight;
        float arch = BabyAnimUtil.hold(time, 0.25F, 1.2F, 1.7F, 2.4F) * weight;
        float shake = swell(time, 2.3F, 3.2F) * weight;
        float strain = MathHelper.sin(age * 0.9F) * swell(time, 0.9F, 1.9F) * weight;
        float wobble = MathHelper.sin(age * 0.8F) * shake;
        float spread = (20.0F * reach - 16.0F * (swell(time, 0.1F, 1.1F) + swell(time, 1.8F, 2.6F)) * weight) * DEGREES;
        float droop = (-13.0F * arch + 3.0F * strain - 7.0F * wobble) * DEGREES;

        this.body.xScale -= 0.02F * arch;
        this.body.yScale += 0.09F * arch;
        this.body.zScale -= 0.02F * arch;
        this.body.pitch += (4.0F * shake - 7.0F * arch) * DEGREES;
        this.leftArm.pivotX += 1.2F * reach;
        this.rightArm.pivotX -= 1.2F * reach;
        this.leftArm.pitch += (1.5F * strain - 158.0F * reach) * DEGREES;
        this.rightArm.pitch += (1.5F * strain - 158.0F * reach) * DEGREES;
        this.leftArm.yaw -= 16.0F * reach * DEGREES;
        this.rightArm.yaw += 16.0F * reach * DEGREES;
        this.leftArm.roll += spread;
        this.rightArm.roll -= spread;
        this.leftTendril.roll += droop;
        this.rightTendril.roll -= droop;
        this.head.pitch += (6.0F * shake - 13.0F * arch) * DEGREES;
        this.head.roll += (1.5F * strain + 4.0F * wobble) * DEGREES;
    }

    private void animateHeadTilt(float time, float weight) {
        float first = BabyAnimUtil.hold(time, 0.0F, 0.45F, 1.15F, 1.6F) * weight;
        float second = BabyAnimUtil.hold(time, 1.2F, 1.7F, 2.3F, 2.8F) * weight;
        float tendrils = (9.0F * BabyAnimUtil.hold(time, 1.35F, 1.85F, 2.4F, 2.95F)
                - 12.0F * BabyAnimUtil.hold(time, 0.12F, 0.6F, 1.25F, 1.75F)) * weight * DEGREES;

        this.head.pitch += 3.0F * (first + second) * DEGREES;
        this.head.yaw += 8.0F * (first - second) * DEGREES;
        this.head.roll += (15.0F * first - 14.0F * second) * DEGREES;
        this.head.pivotY -= 0.7F * (first + second);
        this.body.roll += 2.0F * (second - first) * DEGREES;
        this.leftTendril.roll += tendrils;
        this.rightTendril.roll += tendrils;
    }

    private void animateTendrilShake(float time, float weight) {
        float strength = swell(time, 0.1F, 1.7F) * weight;
        float beat = time * MathHelper.TAU / 0.24F;

        this.head.pitch += 6.0F * strength * DEGREES;
        this.head.roll += 3.0F * MathHelper.sin(beat * 0.5F) * strength * DEGREES;
        this.body.pivotY += 0.25F * strength;
        this.leftTendril.yaw += 8.0F * strength * DEGREES;
        this.rightTendril.yaw -= 8.0F * strength * DEGREES;
        this.leftTendril.roll += (17.0F * MathHelper.sin(beat) - 6.0F) * strength * DEGREES;
        this.rightTendril.roll += (6.0F - 17.0F * MathHelper.sin(beat - 0.5F)) * strength * DEGREES;
    }

    private void animateSniff(float progress, float age) {
        if (progress <= 0.0F) return;
        float weight = MathHelper.sin(progress * MathHelper.PI);
        this.head.pitch -= (16.0F + 5.0F * MathHelper.sin(age * 1.1F)) * weight * DEGREES;
        this.head.yaw += MathHelper.sin(progress * MathHelper.TAU) * 14.0F * DEGREES;
        float quiver = MathHelper.sin(age * 1.7F) * 10.0F * weight * DEGREES;
        this.leftTendril.roll += quiver;
        this.rightTendril.roll -= quiver;
    }

    private void animateAttack(float progress) {
        if (progress <= 0.0F) return;
        float raise = swell(progress, 0.0F, 0.4F);
        float slam = MathHelper.sin((float) Math.pow(ramp(progress, 0.1F, 0.9F), 0.6) * MathHelper.PI);
        slam *= slam;
        float shift = 0.8F * raise - 2.0F * slam;

        this.body.pivotY += 0.3F * slam;
        this.body.pivotZ += shift;
        this.body.pitch += (22.0F * slam - 10.0F * raise) * DEGREES;
        this.head.pitch -= (6.0F * raise + 12.0F * slam) * DEGREES;

        float step = -2.6F * smooth(ramp(progress, 0.12F, 0.26F)) * (1.0F - smooth(ramp(progress, 0.6F, 0.34F)));
        float lift = 1.3F * swell(progress, 0.12F, 0.38F) + 0.7F * swell(progress, 0.6F, 0.94F);
        placeFoot(this.leftLeg, shift, step, lift);
        placeFoot(this.rightLeg, shift, 0.0F, 0.0F);

        float swing = (140.0F * raise + 70.0F * slam) * DEGREES;
        float spread = (7.0F * slam - 8.0F * raise) * DEGREES;
        this.leftArm.pitch -= swing;
        this.rightArm.pitch -= swing;
        this.leftArm.roll += spread;
        this.rightArm.roll -= spread;

        float drag = 12.0F * (raise - slam) * DEGREES;
        this.leftTendril.roll += drag;
        this.rightTendril.roll -= drag;
    }

    private void animateSonicBoom(float time, float age, float weight) {
        if (time <= 0.0F || weight <= 0.0F) return;
        float curl = (0.85F * smooth(ramp(time, 0.0F, 1.05F)) + 0.15F * smooth(ramp(time, 1.0F, 0.6F)))
                * (1.0F - smooth(ramp(time, 1.64F, 0.22F))) * weight;
        float burst = BabyAnimUtil.overshoot(ramp(time, 1.68F, 0.32F)) * (1.0F - smooth(ramp(time, 2.35F, 0.6F))) * weight;
        float ribs = smooth(ramp(time, 1.66F, 0.14F)) * (1.0F - smooth(ramp(time, 2.4F, 0.4F))) * weight;
        float tremble = MathHelper.sin(age * 2.3F) * curl * ramp(time, 0.5F, 1.1F);

        this.body.pivotY += 1.3F * curl + 0.5F * burst;
        this.body.pivotZ += 0.6F * curl + 0.8F * burst;
        this.body.pitch += (38.0F * curl - 24.0F * burst) * DEGREES;
        this.body.roll += 1.5F * tremble * DEGREES;
        this.head.pivotZ -= 1.0F * burst;
        this.head.pitch += (42.0F * curl - 30.0F * burst) * DEGREES;
        this.head.roll += 2.0F * tremble * DEGREES;

        this.rightRibcage.yaw += 125.0F * ribs * DEGREES;
        this.leftRibcage.yaw -= 125.0F * ribs * DEGREES;

        float hug = 26.0F * curl * DEGREES;
        float fling = 20.0F * burst * DEGREES;
        this.leftArm.pitch += (72.0F * burst - 58.0F * curl) * DEGREES;
        this.rightArm.pitch += (72.0F * burst - 58.0F * curl) * DEGREES;
        this.leftArm.yaw += hug;
        this.rightArm.yaw -= hug;
        this.leftArm.roll -= fling;
        this.rightArm.roll += fling;

        float tendrils = (16.0F * curl - 22.0F * burst + 10.0F * tremble) * DEGREES;
        this.leftTendril.roll += tendrils;
        this.rightTendril.roll -= tendrils;
    }

    private static void placeFoot(ModelPart leg, float hip, float foot, float lift) {
        float angle = (float) Math.asin((foot - hip) / 4.0F);
        leg.pitch += angle;
        leg.pivotY += 4.0F - 4.0F * MathHelper.cos(angle) - 1.5F * Math.abs(MathHelper.sin(angle)) - lift;
        leg.pivotZ += hip;
    }

    private void animateEmerge(float progress, float age) {
        if (progress >= 1.0F) return;
        float buried = 1.0F - smooth(MathHelper.clamp((progress - 0.12F) / 0.7F, 0.0F, 1.0F));
        float reach = 1.0F - smooth(MathHelper.clamp((progress - 0.55F) / 0.35F, 0.0F, 1.0F));
        float shake = MathHelper.sin(age * 1.3F) * buried;

        this.root.pivotY += 21.0F * buried;
        this.root.roll += 5.0F * shake * DEGREES;
        this.root.yaw += 7.0F * MathHelper.sin(age * 0.7F) * buried * DEGREES;
        this.leftArm.pitch -= (150.0F + 14.0F * shake) * reach * DEGREES;
        this.rightArm.pitch -= (150.0F - 14.0F * shake) * reach * DEGREES;

        float shakeOff = MathHelper.sin(MathHelper.clamp((progress - 0.8F) / 0.2F, 0.0F, 1.0F) * MathHelper.PI);
        this.head.roll += MathHelper.sin(age * 1.6F) * 12.0F * shakeOff * DEGREES;
    }

    private static float ramp(float value, float start, float length) {
        return MathHelper.clamp((value - start) / length, 0.0F, 1.0F);
    }

    private static float swell(float value, float start, float end) {
        float wave = MathHelper.sin(ramp(value, start, end - start) * MathHelper.PI);
        return wave * wave;
    }

    private static float smooth(float value) {
        return value * value * (3.0F - 2.0F * value);
    }
}
