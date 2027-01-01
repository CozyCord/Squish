package net.cozystudios.squish.client.render.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.backport.BabyFoxModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Fox;

public class BabyFoxRenderer extends BabyMobRenderer<Fox, BabyFoxModel> {

    public BabyFoxRenderer(EntityRendererProvider.Context context, BabyFoxModel model, float shadow) {
        super(context, model, shadow, BackportTextures::fox);
    }

    @Override
    protected void rotate(Fox fox, PoseStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        if (fox.isPouncing() || fox.isFaceplanted()) RenderCanvas.turn(matrices, Axis.XP, -Mth.lerp(tickDelta, fox.xRotO, fox.getXRot()));
    }
}
