package net.cozystudios.squish.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.registry.entity.BabyWitherSkullEntity;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
//? if <26.2 {
import net.minecraft.client.renderer.MultiBufferSource;
//?}
//? if >=1.21.2 {
/*import net.minecraft.client.renderer.entity.state.EntityRenderState;
*///?}
//? if >=1.21.9 {
/*import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
*///?}

public class BabyWitherSkullRenderer
        //? if >=1.21.2 {
        /*extends EntityRenderer<BabyWitherSkullEntity, BabyWitherSkullRenderer.State> {
        *///?} else {
        extends EntityRenderer<BabyWitherSkullEntity> {
        //?}

    private static final ResourceLocation BLUE_TEXTURE = SquishId.of("minecraft", "textures/entity/wither/wither_invulnerable.png");
    private static final float SCALE = 0.55F;

    private final ModelPart skull;

    public BabyWitherSkullRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.skull = context.bakeLayer(SquishModelLayers.BABY_WITHER).getChild("body").getChild("middle_head");
        this.skull.setPos(0.0F, 0.0F, 0.0F);
    }

    @Override
    protected int getBlockLightLevel(BabyWitherSkullEntity entity, BlockPos pos) {
        return 15;
    }

    private static ResourceLocation getTexture(boolean blue) {
        return blue ? BLUE_TEXTURE : SquishRenderers.WITHER;
    }

    private static void place(PoseStack matrices, float height, float yaw, float pitch) {
        matrices.translate(0.0F, height / 2.0F, 0.0F);
        RenderCanvas.turn(matrices, Axis.YP, 180.0F - yaw);
        RenderCanvas.turn(matrices, Axis.XP, -pitch);
        matrices.scale(-SCALE, -SCALE, SCALE);
        matrices.translate(0.0F, 0.25F, 0.0F);
    }

    //? if >=1.21.2 {
    /*@Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(BabyWitherSkullEntity entity, State state, float tickDelta) {
        super.extractRenderState(entity, state, tickDelta);
        state.blue = entity.isBlue();
        state.yaw = Mth.rotLerp(tickDelta, entity.yRotO, entity.getYRot());
        state.pitch = Mth.lerp(tickDelta, entity.xRotO, entity.getXRot());
    }

    public static class State extends EntityRenderState {
        private boolean blue;
        private float yaw;
        private float pitch;
    }
    *///?}

    //? if >=1.21.9 {
    /*@Override
    public void submit(State state, PoseStack matrices, SubmitNodeCollector collector, CameraRenderState camera) {
        matrices.pushPose();
        place(matrices, state.boundingBoxHeight, state.yaw, state.pitch);
        RenderType type = SquishRenderTypes.cutout(getTexture(state.blue));
        //? if >=26.3 {
        /^collector.submitModelPart(this.skull, matrices, type, state.lightCoords, OverlayTexture.NO_OVERLAY, null, -1, state.outlineColor);
        ^///?} elif >=26.2 {
        /^collector.submitModelPart(this.skull, matrices, type, state.lightCoords, OverlayTexture.NO_OVERLAY, null, -1, null, state.outlineColor);
        ^///?} else {
        collector.submitModelPart(this.skull, matrices, type, state.lightCoords, OverlayTexture.NO_OVERLAY, null, false, false, -1, null, state.outlineColor);
        //?}
        matrices.popPose();
        super.submit(state, matrices, collector, camera);
    }
    *///?} elif >=1.21.2 {
    /*@Override
    public void render(State state, PoseStack matrices, MultiBufferSource buffers, int light) {
        matrices.pushPose();
        place(matrices, state.boundingBoxHeight, state.yaw, state.pitch);
        RenderType type = SquishRenderTypes.cutout(getTexture(state.blue));
        this.skull.render(matrices, buffers.getBuffer(type), light, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
        super.render(state, matrices, buffers, light);
    }
    *///?} else {
    @Override
    public void render(BabyWitherSkullEntity entity, float yaw, float tickDelta, PoseStack matrices, MultiBufferSource buffers, int light) {
        matrices.pushPose();
        place(matrices, entity.getBbHeight(), Mth.rotLerp(tickDelta, entity.yRotO, entity.getYRot()), Mth.lerp(tickDelta, entity.xRotO, entity.getXRot()));
        RenderType type = SquishRenderTypes.cutout(this.getTextureLocation(entity));
        this.skull.render(matrices, buffers.getBuffer(type), light, OverlayTexture.NO_OVERLAY);
        matrices.popPose();
        super.render(entity, yaw, tickDelta, matrices, buffers, light);
    }

    @Override
    public ResourceLocation getTextureLocation(BabyWitherSkullEntity entity) {
        return getTexture(entity.isBlue());
    }
    //?}
}
