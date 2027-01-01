package net.cozystudios.squish.client.model.baby;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class BabyWardenModel extends SquishModel<BabyWardenEntity> {

    private static final float DEGREES = Mth.DEG_TO_RAD;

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

    public BabyWardenModel(ModelPart root) {
        super(root);
        this.body = root.getChild(PartNames.BODY);
        this.head = this.body.getChild(PartNames.HEAD);
        this.rightTendril = this.head.getChild("right_tendril");
        this.leftTendril = this.head.getChild("left_tendril");
        this.rightArm = this.body.getChild(PartNames.RIGHT_ARM);
        this.leftArm = this.body.getChild(PartNames.LEFT_ARM);
        this.rightRibcage = this.body.getChild("right_ribcage");
        this.leftRibcage = this.body.getChild("left_ribcage");
        this.rightLeg = root.getChild(PartNames.RIGHT_LEG);
        this.leftLeg = root.getChild(PartNames.LEFT_LEG);
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition data = new MeshDefinition();
        PartDefinition root = data.getRoot();

        PartDefinition body = root.addOrReplaceChild(PartNames.BODY,
                CubeListBuilder.create().texOffs(0, 16).addBox(-4.5F, -6.0F, -3.0F, 9.0F, 6.0F, 6.0F),
                PartPose.offset(0.0F, 20.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild(PartNames.HEAD,
                CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -8.0F, -4.5F, 10.0F, 8.0F, 8.0F),
                PartPose.offset(0.0F, -6.0F, 0.0F));
        head.addOrReplaceChild("right_tendril",
                CubeListBuilder.create().texOffs(0, 28).addBox(-7.0F, -6.0F, 0.0F, 7.0F, 8.0F, 0.0F, new CubeDeformation(0.0F, 0.0F, 0.01F)),
                PartPose.offset(-5.0F, -6.0F, 0.0F));
        head.addOrReplaceChild("left_tendril",
                CubeListBuilder.create().texOffs(14, 28).addBox(0.0F, -6.0F, 0.0F, 7.0F, 8.0F, 0.0F, new CubeDeformation(0.0F, 0.0F, 0.01F)),
                PartPose.offset(5.0F, -6.0F, 0.0F));
        body.addOrReplaceChild(PartNames.RIGHT_ARM,
                CubeListBuilder.create().texOffs(36, 0).addBox(-3.0F, 0.0F, -2.0F, 3.0F, 8.0F, 4.0F),
                PartPose.offset(-4.5F, -5.5F, 0.0F));
        body.addOrReplaceChild(PartNames.LEFT_ARM,
                CubeListBuilder.create().texOffs(50, 0).addBox(0.0F, 0.0F, -2.0F, 3.0F, 8.0F, 4.0F),
                PartPose.offset(4.5F, -5.5F, 0.0F));
        body.addOrReplaceChild("right_ribcage",
                CubeListBuilder.create().texOffs(28, 28).addBox(0.0F, -2.0F, -0.05F, 4.0F, 5.0F, 0.0F),
                PartPose.offset(-4.5F, -3.0F, -3.1F));
        body.addOrReplaceChild("left_ribcage",
                CubeListBuilder.create().texOffs(36, 28).addBox(-4.0F, -2.0F, -0.05F, 4.0F, 5.0F, 0.0F),
                PartPose.offset(4.5F, -3.0F, -3.1F));
        root.addOrReplaceChild(PartNames.RIGHT_LEG,
                CubeListBuilder.create().texOffs(30, 16).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                PartPose.offset(-2.5F, 20.0F, 0.0F));
        root.addOrReplaceChild(PartNames.LEFT_LEG,
                CubeListBuilder.create().texOffs(42, 16).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 4.0F, 3.0F),
                PartPose.offset(2.5F, 20.0F, 0.0F));

        return LayerDefinition.create(data, 64, 64);
    }

    @Override
    protected void pose(BabyWardenEntity entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);

        float sit = smooth(entity.getSitProgress(this.tickDelta));
        float attack = entity.getAttackProgress(this.tickDelta);
        float strike = smooth(ramp(attack, 0.0F, 0.15F)) * (1.0F - smooth(ramp(attack, 0.8F, 0.2F)));
        float boom = entity.getBoomTime(this.tickDelta);
        float brace = BabyAnimUtil.hold(boom, 0.0F, 0.6F, 2.5F, 2.95F) * (1.0F - sit);
        float walk = Math.min(limbDistance * 2.5F, 1.0F) * (1.0F - sit) * (1.0F - strike) * (1.0F - brace);
        float look = 1.0F - 0.8F * brace;

        this.head.yRot = Math.clamp(headYaw, -40.0F, 40.0F) * look * DEGREES;
        this.head.xRot = Math.clamp(headPitch, -25.0F, 40.0F) * look * DEGREES;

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
        float beat = age * 0.05F * Mth.PI;
        float sin = Mth.sin(beat);
        float cos = Mth.cos(beat);

        this.body.y += 0.2F - 0.2F * cos;
        this.body.zRot += 2.0F * cos * DEGREES;
        this.leftArm.zRot -= (5.0F + 5.0F * sin) * DEGREES;
        this.rightArm.zRot += (5.0F + 5.0F * sin) * DEGREES;
        this.head.xRot -= 5.0F * sin * DEGREES;

        float sway = Mth.sin(beat - 0.9F) * 7.0F * DEGREES;
        float twitch = Math.max(0.0F, Mth.sin(age * 0.043F) - 0.9F) * 10.0F * Mth.sin(age * 1.4F) * 9.0F * DEGREES;
        this.leftTendril.zRot += sway + twitch;
        this.rightTendril.zRot -= sway + twitch;
        this.leftTendril.yRot -= Mth.sin(beat * 0.5F) * 10.0F * DEGREES;
        this.rightTendril.yRot += Mth.sin(beat * 0.5F) * 10.0F * DEGREES;
    }

    private void animateWalk(float swing, float weight) {
        float sin = Mth.sin(swing);
        float cos = Mth.cos(swing);
        float sinDouble = Mth.sin(swing * 2.0F);
        float cosDouble = Mth.cos(swing * 2.0F);
        float bob = 0.5F * sinDouble * weight;

        this.body.y += bob;
        this.leftLeg.y += bob;
        this.rightLeg.y += bob;
        this.body.zRot += 5.0F * sin * weight * DEGREES;
        this.body.yScale += 0.05F * cosDouble * weight;

        this.leftArm.xRot += 40.0F * cos * weight * DEGREES;
        this.rightArm.xRot -= 40.0F * cos * weight * DEGREES;
        this.leftLeg.xRot += (15.0F - 40.0F * cos) * weight * DEGREES;
        this.rightLeg.xRot += (15.0F + 40.0F * cos) * weight * DEGREES;

        this.head.xRot -= 5.0F * cosDouble * weight * DEGREES;
        this.head.zRot += 2.0F * sinDouble * weight * DEGREES;

        float drag = Mth.sin(swing * 2.0F - 0.8F) * 8.0F * weight * DEGREES;
        this.leftTendril.zRot += drag;
        this.rightTendril.zRot -= drag;
    }

    private void animateSit(float weight) {
        this.body.y += 3.3F * weight;
        this.leftLeg.y += 2.5F * weight;
        this.rightLeg.y += 2.5F * weight;
        this.leftLeg.z -= 2.5F * weight;
        this.rightLeg.z -= 2.5F * weight;
        this.leftLeg.xRot -= 86.0F * weight * DEGREES;
        this.rightLeg.xRot -= 86.0F * weight * DEGREES;
        this.leftLeg.yRot -= 22.0F * weight * DEGREES;
        this.rightLeg.yRot += 22.0F * weight * DEGREES;
        this.leftArm.xRot -= 42.0F * weight * DEGREES;
        this.rightArm.xRot -= 42.0F * weight * DEGREES;
        this.leftArm.zRot -= 6.0F * weight * DEGREES;
        this.rightArm.zRot += 6.0F * weight * DEGREES;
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
        float strain = Mth.sin(age * 0.9F) * swell(time, 0.9F, 1.9F) * weight;
        float wobble = Mth.sin(age * 0.8F) * shake;
        float spread = (20.0F * reach - 16.0F * (swell(time, 0.1F, 1.1F) + swell(time, 1.8F, 2.6F)) * weight) * DEGREES;
        float droop = (-13.0F * arch + 3.0F * strain - 7.0F * wobble) * DEGREES;

        this.body.xScale -= 0.02F * arch;
        this.body.yScale += 0.09F * arch;
        this.body.zScale -= 0.02F * arch;
        this.body.xRot += (4.0F * shake - 7.0F * arch) * DEGREES;
        this.leftArm.x += 1.2F * reach;
        this.rightArm.x -= 1.2F * reach;
        this.leftArm.xRot += (1.5F * strain - 158.0F * reach) * DEGREES;
        this.rightArm.xRot += (1.5F * strain - 158.0F * reach) * DEGREES;
        this.leftArm.yRot -= 16.0F * reach * DEGREES;
        this.rightArm.yRot += 16.0F * reach * DEGREES;
        this.leftArm.zRot += spread;
        this.rightArm.zRot -= spread;
        this.leftTendril.zRot += droop;
        this.rightTendril.zRot -= droop;
        this.head.xRot += (6.0F * shake - 13.0F * arch) * DEGREES;
        this.head.zRot += (1.5F * strain + 4.0F * wobble) * DEGREES;
    }

    private void animateHeadTilt(float time, float weight) {
        float first = BabyAnimUtil.hold(time, 0.0F, 0.45F, 1.15F, 1.6F) * weight;
        float second = BabyAnimUtil.hold(time, 1.2F, 1.7F, 2.3F, 2.8F) * weight;
        float tendrils = (9.0F * BabyAnimUtil.hold(time, 1.35F, 1.85F, 2.4F, 2.95F)
                - 12.0F * BabyAnimUtil.hold(time, 0.12F, 0.6F, 1.25F, 1.75F)) * weight * DEGREES;

        this.head.xRot += 3.0F * (first + second) * DEGREES;
        this.head.yRot += 8.0F * (first - second) * DEGREES;
        this.head.zRot += (15.0F * first - 14.0F * second) * DEGREES;
        this.head.y -= 0.7F * (first + second);
        this.body.zRot += 2.0F * (second - first) * DEGREES;
        this.leftTendril.zRot += tendrils;
        this.rightTendril.zRot += tendrils;
    }

    private void animateTendrilShake(float time, float weight) {
        float strength = swell(time, 0.1F, 1.7F) * weight;
        float beat = time * Mth.TWO_PI / 0.24F;

        this.head.xRot += 6.0F * strength * DEGREES;
        this.head.zRot += 3.0F * Mth.sin(beat * 0.5F) * strength * DEGREES;
        this.body.y += 0.25F * strength;
        this.leftTendril.yRot += 8.0F * strength * DEGREES;
        this.rightTendril.yRot -= 8.0F * strength * DEGREES;
        this.leftTendril.zRot += (17.0F * Mth.sin(beat) - 6.0F) * strength * DEGREES;
        this.rightTendril.zRot += (6.0F - 17.0F * Mth.sin(beat - 0.5F)) * strength * DEGREES;
    }

    private void animateSniff(float progress, float age) {
        if (progress <= 0.0F) return;
        float weight = Mth.sin(progress * Mth.PI);
        this.head.xRot -= (16.0F + 5.0F * Mth.sin(age * 1.1F)) * weight * DEGREES;
        this.head.yRot += Mth.sin(progress * Mth.TWO_PI) * 14.0F * DEGREES;
        float quiver = Mth.sin(age * 1.7F) * 10.0F * weight * DEGREES;
        this.leftTendril.zRot += quiver;
        this.rightTendril.zRot -= quiver;
    }

    private void animateAttack(float progress) {
        if (progress <= 0.0F) return;
        float raise = swell(progress, 0.0F, 0.4F);
        float slam = Mth.sin((float) Math.pow(ramp(progress, 0.1F, 0.9F), 0.6) * Mth.PI);
        slam *= slam;
        float shift = 0.8F * raise - 2.0F * slam;

        this.body.y += 0.3F * slam;
        this.body.z += shift;
        this.body.xRot += (22.0F * slam - 10.0F * raise) * DEGREES;
        this.head.xRot -= (6.0F * raise + 12.0F * slam) * DEGREES;

        float step = -2.6F * smooth(ramp(progress, 0.12F, 0.26F)) * (1.0F - smooth(ramp(progress, 0.6F, 0.34F)));
        float lift = 1.3F * swell(progress, 0.12F, 0.38F) + 0.7F * swell(progress, 0.6F, 0.94F);
        placeFoot(this.leftLeg, shift, step, lift);
        placeFoot(this.rightLeg, shift, 0.0F, 0.0F);

        float swing = (140.0F * raise + 70.0F * slam) * DEGREES;
        float spread = (7.0F * slam - 8.0F * raise) * DEGREES;
        this.leftArm.xRot -= swing;
        this.rightArm.xRot -= swing;
        this.leftArm.zRot += spread;
        this.rightArm.zRot -= spread;

        float drag = 12.0F * (raise - slam) * DEGREES;
        this.leftTendril.zRot += drag;
        this.rightTendril.zRot -= drag;
    }

    private void animateSonicBoom(float time, float age, float weight) {
        if (time <= 0.0F || weight <= 0.0F) return;
        float curl = (0.85F * smooth(ramp(time, 0.0F, 1.05F)) + 0.15F * smooth(ramp(time, 1.0F, 0.6F)))
                * (1.0F - smooth(ramp(time, 1.64F, 0.22F))) * weight;
        float burst = BabyAnimUtil.overshoot(ramp(time, 1.68F, 0.32F)) * (1.0F - smooth(ramp(time, 2.35F, 0.6F))) * weight;
        float ribs = smooth(ramp(time, 1.66F, 0.14F)) * (1.0F - smooth(ramp(time, 2.4F, 0.4F))) * weight;
        float tremble = Mth.sin(age * 2.3F) * curl * ramp(time, 0.5F, 1.1F);

        this.body.y += 1.3F * curl + 0.5F * burst;
        this.body.z += 0.6F * curl + 0.8F * burst;
        this.body.xRot += (38.0F * curl - 24.0F * burst) * DEGREES;
        this.body.zRot += 1.5F * tremble * DEGREES;
        this.head.z -= 1.0F * burst;
        this.head.xRot += (42.0F * curl - 30.0F * burst) * DEGREES;
        this.head.zRot += 2.0F * tremble * DEGREES;

        this.rightRibcage.yRot += 125.0F * ribs * DEGREES;
        this.leftRibcage.yRot -= 125.0F * ribs * DEGREES;

        float hug = 26.0F * curl * DEGREES;
        float fling = 20.0F * burst * DEGREES;
        this.leftArm.xRot += (72.0F * burst - 58.0F * curl) * DEGREES;
        this.rightArm.xRot += (72.0F * burst - 58.0F * curl) * DEGREES;
        this.leftArm.yRot += hug;
        this.rightArm.yRot -= hug;
        this.leftArm.zRot -= fling;
        this.rightArm.zRot += fling;

        float tendrils = (16.0F * curl - 22.0F * burst + 10.0F * tremble) * DEGREES;
        this.leftTendril.zRot += tendrils;
        this.rightTendril.zRot -= tendrils;
    }

    private static void placeFoot(ModelPart leg, float hip, float foot, float lift) {
        float angle = (float) Math.asin((foot - hip) / 4.0F);
        leg.xRot += angle;
        leg.y += 4.0F - 4.0F * Mth.cos(angle) - 1.5F * Math.abs(Mth.sin(angle)) - lift;
        leg.z += hip;
    }

    private void animateEmerge(float progress, float age) {
        if (progress >= 1.0F) return;
        float buried = 1.0F - smooth(Math.clamp((progress - 0.12F) / 0.7F, 0.0F, 1.0F));
        float reach = 1.0F - smooth(Math.clamp((progress - 0.55F) / 0.35F, 0.0F, 1.0F));
        float shake = Mth.sin(age * 1.3F) * buried;

        this.root.y += 21.0F * buried;
        this.root.zRot += 5.0F * shake * DEGREES;
        this.root.yRot += 7.0F * Mth.sin(age * 0.7F) * buried * DEGREES;
        this.leftArm.xRot -= (150.0F + 14.0F * shake) * reach * DEGREES;
        this.rightArm.xRot -= (150.0F - 14.0F * shake) * reach * DEGREES;

        float shakeOff = Mth.sin(Math.clamp((progress - 0.8F) / 0.2F, 0.0F, 1.0F) * Mth.PI);
        this.head.zRot += Mth.sin(age * 1.6F) * 12.0F * shakeOff * DEGREES;
    }

    private static float ramp(float value, float start, float length) {
        return Math.clamp((value - start) / length, 0.0F, 1.0F);
    }

    private static float swell(float value, float start, float end) {
        float wave = Mth.sin(ramp(value, start, end - start) * Mth.PI);
        return wave * wave;
    }

    private static float smooth(float value) {
        return value * value * (3.0F - 2.0F * value);
    }
}
