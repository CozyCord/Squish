package net.cozystudios.squish.client.model.backport;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public final class BabyPoses {
    private static final float STRIDE = 0.6662F;

    private BabyPoses() {}

    public static float swing(float limbSwing, float offset) {
        return Mth.cos(limbSwing * STRIDE + offset);
    }

    public static float stride(float limbSwing, float limbSwingAmount, float offset) {
        return swing(limbSwing, offset) * 1.4F * limbSwingAmount;
    }

    public static float turnTo(float amount, float from, float to) {
        float turn = (to - from) % Mth.TWO_PI;
        if (turn < -Mth.PI) turn += Mth.TWO_PI;
        if (turn >= Mth.PI) turn -= Mth.TWO_PI;
        return from + amount * turn;
    }

    public static void bob(ModelPart part, float ageInTicks, float strength) {
        part.zRot += strength * (Mth.cos(ageInTicks * 0.09F) * 0.05F + 0.05F);
        part.xRot += strength * Mth.sin(ageInTicks * 0.067F) * 0.05F;
    }
}
