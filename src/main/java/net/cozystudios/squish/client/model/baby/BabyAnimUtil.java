package net.cozystudios.squish.client.model.baby;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.util.Mth;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class BabyAnimUtil {

    public static final float WALK_CYCLE = 0.04F * Mth.TWO_PI;

    private BabyAnimUtil() {}

    public static final float DEG_TO_RAD = (float)(Math.PI / 180.0);

    public static void reset(ModelPart root) {
        root.getAllParts().forEach(ModelPart::resetPose);
    }

    public static void applyHeadRotation(ModelPart head, float netHeadYaw, float headPitch) {
        head.yRot   += netHeadYaw * DEG_TO_RAD;
        head.xRot += headPitch  * DEG_TO_RAD;
    }

    public static float smooth(float value) {
        return value * value * (3.0F - 2.0F * value);
    }

    public static float ramp(float value, float start, float length) {
        return Math.clamp((value - start) / length, 0.0F, 1.0F);
    }

    public static float swell(float value, float start, float end) {
        float wave = Mth.sin(ramp(value, start, end - start) * Mth.PI);
        return wave * wave;
    }

    public static float hold(float value, float start, float full, float release, float end) {
        return smooth(ramp(value, start, full - start)) * (1.0F - smooth(ramp(value, release, end - release)));
    }

    public static float pop(float value, float start, float end) {
        return smooth(Math.clamp(1.35F * Mth.sin(ramp(value, start, end - start) * Mth.PI), 0.0F, 1.0F));
    }

    public static float overshoot(float value) {
        float t = Math.clamp(value, 0.0F, 1.0F) - 1.0F;
        return 1.0F + 2.7F * t * t * t + 1.7F * t * t;
    }

    public static float walkWeight(float limbSwingAmount, float sit) {
        return Math.min(limbSwingAmount * 2.5F, 1.0F) * (1.0F - sit);
    }

    public static float strideDrop(float legLength, float legPitch) {
        return legLength * (1.0F - Mth.cos(legPitch));
    }

    public static float stepLift(float swing) {
        float lift = 0.5F + 0.5F * Mth.sin(swing);
        return lift * lift;
    }

    public static void pivotAt(ModelPart part, float pivotY) {
        Vector3f arm = new Vector3f(0.0F, pivotY - PoseCompat.y(part.getInitialPose()), 0.0F);
        Vector3f turned = turn(part, new Vector3f(arm));
        part.x += arm.x - turned.x;
        part.y += arm.y - turned.y;
        part.z += arm.z - turned.z;
    }

    public static void carry(ModelPart body, ModelPart... parts) {
        PartPose bodyRest = body.getInitialPose();
        for (ModelPart part : parts) {
            PartPose rest = part.getInitialPose();
            Vector3f turned = turn(body, new Vector3f(PoseCompat.x(rest) - PoseCompat.x(bodyRest), PoseCompat.y(rest) - PoseCompat.y(bodyRest), PoseCompat.z(rest) - PoseCompat.z(bodyRest)));
            part.x += body.x + turned.x - PoseCompat.x(rest);
            part.y += body.y + turned.y - PoseCompat.y(rest);
            part.z += body.z + turned.z - PoseCompat.z(rest);
            part.xRot += body.xRot;
            part.yRot += body.yRot;
            part.zRot += body.zRot;
        }
    }

    private static Vector3f turn(ModelPart part, Vector3f offset) {
        return offset.mul(part.xScale, part.yScale, part.zScale).rotate(new Quaternionf().rotationZYX(part.zRot, part.yRot, part.xRot));
    }
}
