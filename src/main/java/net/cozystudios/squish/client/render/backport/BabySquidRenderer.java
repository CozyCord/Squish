package net.cozystudios.squish.client.render.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.backport.BabySquidModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Squid;

public class BabySquidRenderer<T extends Squid> extends BabyMobRenderer<T, BabySquidModel<T>> {

    public BabySquidRenderer(EntityRendererProvider.Context context, float shadow, String texture) {
        super(context, new BabySquidModel<>(BabySquidModel.getTexturedModelData().bakeRoot()), shadow, texture);
    }

    @Override
    protected void rotate(T squid, PoseStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        matrices.translate(0.0F, 0.25F, 0.0F);
        RenderCanvas.turn(matrices, Axis.YP, 180.0F - bodyYaw);
        RenderCanvas.turn(matrices, Axis.XP, Mth.lerp(tickDelta, squid.xBodyRotO, squid.xBodyRot));
        RenderCanvas.turn(matrices, Axis.YP, Mth.lerp(tickDelta, squid.zBodyRotO, squid.zBodyRot));
        matrices.translate(0.0F, -0.6F, 0.0F);
    }
}
