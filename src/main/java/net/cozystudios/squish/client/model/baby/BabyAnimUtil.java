package net.cozystudios.squish.client.model.baby;

import net.minecraft.client.model.ModelPart;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.model.ModelTransform;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class BabyAnimUtil {

    public static final float WALK_CYCLE = 0.04F * MathHelper.TAU;

    private BabyAnimUtil() {}

    public static final float DEG_TO_RAD = (float)(Math.PI / 180.0);

    public static void reset(ModelPart root) {
        root.traverse().forEach(ModelPart::resetTransform);
    }

    public static void applyHeadRotation(ModelPart head, float netHeadYaw, float headPitch) {
        head.yaw   += netHeadYaw * DEG_TO_RAD;
        head.pitch += headPitch  * DEG_TO_RAD;
    }

    public static float smooth(float value) {
        return value * value * (3.0F - 2.0F * value);
    }

    public static float ramp(float value, float start, float length) {
        return MathHelper.clamp((value - start) / length, 0.0F, 1.0F);
    }

    public static float swell(float value, float start, float end) {
        float wave = MathHelper.sin(ramp(value, start, end - start) * MathHelper.PI);
        return wave * wave;
    }

    public static float hold(float value, float start, float full, float release, float end) {
        return smooth(ramp(value, start, full - start)) * (1.0F - smooth(ramp(value, release, end - release)));
    }

    public static float pop(float value, float start, float end) {
        return smooth(MathHelper.clamp(1.35F * MathHelper.sin(ramp(value, start, end - start) * MathHelper.PI), 0.0F, 1.0F));
    }

    public static float overshoot(float value) {
        float t = MathHelper.clamp(value, 0.0F, 1.0F) - 1.0F;
        return 1.0F + 2.7F * t * t * t + 1.7F * t * t;
    }

    public static float walkWeight(float limbSwingAmount, float sit) {
        return Math.min(limbSwingAmount * 2.5F, 1.0F) * (1.0F - sit);
    }

    public static float strideDrop(float legLength, float legPitch) {
        return legLength * (1.0F - MathHelper.cos(legPitch));
    }

    public static float stepLift(float swing) {
        float lift = 0.5F + 0.5F * MathHelper.sin(swing);
        return lift * lift;
    }

    public static void pivotAt(ModelPart part, float pivotY) {
        Vector3f arm = new Vector3f(0.0F, pivotY - part.getDefaultTransform().pivotY, 0.0F);
        Vector3f turned = turn(part, new Vector3f(arm));
        part.pivotX += arm.x - turned.x;
        part.pivotY += arm.y - turned.y;
        part.pivotZ += arm.z - turned.z;
    }

    public static void carry(ModelPart body, ModelPart... parts) {
        ModelTransform bodyRest = body.getDefaultTransform();
        for (ModelPart part : parts) {
            ModelTransform rest = part.getDefaultTransform();
            Vector3f turned = turn(body, new Vector3f(rest.pivotX - bodyRest.pivotX, rest.pivotY - bodyRest.pivotY, rest.pivotZ - bodyRest.pivotZ));
            part.pivotX += body.pivotX + turned.x - rest.pivotX;
            part.pivotY += body.pivotY + turned.y - rest.pivotY;
            part.pivotZ += body.pivotZ + turned.z - rest.pivotZ;
            part.pitch += body.pitch;
            part.yaw += body.yaw;
            part.roll += body.roll;
        }
    }

    private static Vector3f turn(ModelPart part, Vector3f offset) {
        return offset.mul(part.xScale, part.yScale, part.zScale).rotate(new Quaternionf().rotationZYX(part.roll, part.yaw, part.pitch));
    }
}
