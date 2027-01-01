package net.cozystudios.squish.client.render.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.backport.BabyFelineModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public class BabyCatRenderer extends BabyMobRenderer<Cat, BabyFelineModel<Cat>> {

    public BabyCatRenderer(EntityRendererProvider.Context context, BabyFelineModel<Cat> model, float shadow) {
        super(context, model, shadow, BackportTextures::cat);
    }

    @Override
    protected void rotate(Cat cat, PoseStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        float lying = cat.getLieDownAmount(tickDelta);
        if (lying <= 0.0F) return;
        matrices.translate(0.4F * lying, 0.15F * lying, 0.1F * lying);
        RenderCanvas.turn(matrices, Axis.ZP, Mth.rotLerp(lying, 0.0F, 90.0F));
        AABB nearby = new AABB(cat.blockPosition()).inflate(2.0, 2.0, 2.0);
        for (Player player : cat.level().getEntitiesOfClass(Player.class, nearby)) {
            if (!player.isSleeping()) continue;
            matrices.translate(0.15F * lying, 0.0F, 0.0F);
            break;
        }
    }
}
