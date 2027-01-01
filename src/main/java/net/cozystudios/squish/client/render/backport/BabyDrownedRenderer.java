package net.cozystudios.squish.client.render.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.backport.BabyDrownedModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.monster.Drowned;

public class BabyDrownedRenderer extends BabyMobRenderer<Drowned, BabyDrownedModel> {

    public BabyDrownedRenderer(EntityRendererProvider.Context context, BabyDrownedModel model, float shadow) {
        super(context, model, shadow, "zombie/drowned_baby");
    }

    @Override
    protected void rotate(Drowned drowned, PoseStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        float swimming = drowned.getSwimAmount(tickDelta);
        if (swimming <= 0.0F) return;
        float middle = drowned.getBbHeight() / 2.0F / drowned.getScale();
        matrices.translate(0.0F, middle, 0.0F);
        RenderCanvas.turn(matrices, Axis.XP, swimming * (-10.0F - Mth.lerp(tickDelta, drowned.xRotO, drowned.getXRot())));
        matrices.translate(0.0F, -middle, 0.0F);
    }
}
