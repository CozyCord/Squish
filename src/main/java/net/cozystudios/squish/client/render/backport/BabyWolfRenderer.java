package net.cozystudios.squish.client.render.backport;

import com.mojang.blaze3d.vertex.PoseStack;
import net.cozystudios.squish.client.model.backport.BabyWolfModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Wolf;
//? if <1.21.2 {
import net.minecraft.client.renderer.MultiBufferSource;
//?}
//? if >=1.21.2 {
/*import net.cozystudios.squish.client.render.SquishRenderState;
*///?}

public class BabyWolfRenderer extends BabyMobRenderer<Wolf, BabyWolfModel> {

    public BabyWolfRenderer(EntityRendererProvider.Context context, BabyWolfModel model, float shadow) {
        super(context, model, shadow, BackportTextures::wolf);
    }

    private static int getWetTint(Wolf wolf, float tickDelta) {
        //? if >=1.21.2 {
        /*float shade = wolf.getWetShade(tickDelta);
        *///?} else {
        float shade = wolf.isWet() ? wolf.getWetShade(tickDelta) : 1.0F;
        //?}
        return 0xFF000000 | Mth.floor(shade * 255.0F) * 0x010101;
    }

    //? if >=1.21.2 {
    /*@Override
    protected int getModelTint(SquishRenderState<Wolf> state) {
        return getWetTint(state.entity, state.tickDelta);
    }
    *///?} else {
    @Override
    public void render(Wolf wolf, float yaw, float tickDelta, PoseStack matrices, MultiBufferSource buffers, int light) {
        this.model.tintNextDraw(getWetTint(wolf, tickDelta));
        super.render(wolf, yaw, tickDelta, matrices, buffers, light);
    }
    //?}
}
