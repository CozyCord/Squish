package net.cozystudios.squish.client.render.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.backport.BabyPandaModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Panda;

public class BabyPandaRenderer extends BabyMobRenderer<Panda, BabyPandaModel> {
    private static final float HEIGHT = 0.3F;

    public BabyPandaRenderer(EntityRendererProvider.Context context, BabyPandaModel model, float shadow) {
        super(context, model, shadow, BackportTextures::panda);
    }

    @Override
    protected void rotate(Panda panda, PoseStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        if (panda.rollCounter > 0) this.roll(matrices, panda.rollCounter, tickDelta);
        float pitch = Mth.lerp(tickDelta, panda.xRotO, panda.getXRot());
        float sitting = panda.getSitAmount(tickDelta);
        if (sitting > 0.0F) {
            matrices.translate(0.0F, 0.8F * sitting, 0.0F);
            RenderCanvas.turn(matrices, Axis.XP, pitch + 90.0F * sitting);
            matrices.translate(0.0F, -sitting, 0.0F);
            if (panda.isScared()) {
                RenderCanvas.turn(matrices, Axis.YP, Mth.cos((panda.tickCount + tickDelta) * 1.25F) * Mth.PI * 0.05F);
                matrices.translate(0.0F, 0.8F, 0.55F);
            }
        }
        float lying = panda.getLieOnBackAmount(tickDelta);
        if (lying > 0.0F) {
            matrices.translate(0.0F, 0.5F * lying, 0.0F);
            RenderCanvas.turn(matrices, Axis.XP, pitch + 180.0F * lying);
        }
    }

    private void roll(PoseStack matrices, int time, float tickDelta) {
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
        RenderCanvas.turn(matrices, Axis.XP, -90.0F * (quarter + progress));
    }
}
