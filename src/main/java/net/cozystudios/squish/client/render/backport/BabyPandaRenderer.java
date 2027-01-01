package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyPandaModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.PandaEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class BabyPandaRenderer extends BabyMobRenderer<PandaEntity, BabyPandaModel> {
    private static final float HEIGHT = 0.3F;

    public BabyPandaRenderer(EntityRendererFactory.Context context, BabyPandaModel model, float shadow) {
        super(context, model, shadow, BackportTextures::panda);
    }

    @Override
    protected void rotate(PandaEntity panda, MatrixStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        if (panda.playingTicks > 0) this.roll(matrices, panda.playingTicks, tickDelta);
        float pitch = MathHelper.lerp(tickDelta, panda.prevPitch, panda.getPitch());
        float sitting = panda.getSittingAnimationProgress(tickDelta);
        if (sitting > 0.0F) {
            matrices.translate(0.0F, 0.8F * sitting, 0.0F);
            RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, pitch + 90.0F * sitting);
            matrices.translate(0.0F, -sitting, 0.0F);
            if (panda.isScaredByThunderstorm()) {
                RenderCanvas.turn(matrices, RotationAxis.POSITIVE_Y, MathHelper.cos((panda.age + tickDelta) * 1.25F) * MathHelper.PI * 0.05F);
                matrices.translate(0.0F, 0.8F, 0.55F);
            }
        }
        float lying = panda.getLieOnBackAnimationProgress(tickDelta);
        if (lying > 0.0F) {
            matrices.translate(0.0F, 0.5F * lying, 0.0F);
            RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, pitch + 180.0F * lying);
        }
    }

    private void roll(MatrixStack matrices, int time, float tickDelta) {
        if (time >= 32) return;
        int quarter = time / 8;
        float progress = Math.min(time % 8 + (time % 8 == 7 ? 0.0F : tickDelta), 7.0F) / 7.0F;
        float height = switch (quarter) {
            case 0 -> (HEIGHT + 0.2F) * progress;
            case 1 -> HEIGHT + 0.2F + (HEIGHT - 0.2F) * progress;
            case 2 -> HEIGHT + HEIGHT * (1.0F - progress);
            default -> HEIGHT * (1.0F - progress);
        };
        matrices.translate(0.0F, height, 0.0F);
        RenderCanvas.turn(matrices, RotationAxis.POSITIVE_X, -90.0F * (quarter + progress));
    }
}
