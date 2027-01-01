package net.cozystudios.squish.client.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.cozystudios.squish.client.HeadDragons;
import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.model.baby.BabyEnderDragonModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.cozystudios.squish.client.render.SquishRenderers;
import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
//? if <26.2 {
import net.minecraft.client.renderer.MultiBufferSource;
//?}
//? if >=1.21.2 {
/*import net.cozystudios.squish.client.render.SquishRenderState;
*///?}
//? if >=1.21.2 && <1.21.9 {
/*import net.minecraft.client.renderer.entity.state.PlayerRenderState;
*///?}
//? if >=1.21.9 {
/*import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
*///?}

public class HeadDragonLayer
        //? if >=1.21.9 {
        /*extends RenderLayer<AvatarRenderState, PlayerModel> {
        *///?} elif >=1.21.2 {
        /*extends RenderLayer<PlayerRenderState, PlayerModel> {
        *///?} else {
        extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
        //?}

    private static final float SCALE = 0.75F;
    private static final float GROUND = 1.5F;
    private static final float HEAD_TOP = 0.5F;
    private static final float HELMET_HEIGHT = 0.0625F;

    private final BabyEnderDragonModel dragon;

    //? if >=1.21.9 {
    /*public HeadDragonLayer(RenderLayerParent<AvatarRenderState, PlayerModel> renderer, EntityRendererProvider.Context context) {
    *///?} elif >=1.21.2 {
    /*public HeadDragonLayer(RenderLayerParent<PlayerRenderState, PlayerModel> renderer, EntityRendererProvider.Context context) {
    *///?} else {
    public HeadDragonLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> renderer, EntityRendererProvider.Context context) {
    //?}
        super(renderer);
        this.dragon = new BabyEnderDragonModel(context.bakeLayer(SquishModelLayers.BABY_ENDER_DRAGON));
    }

    //? if >=1.21.9 {
    /*@Override
    public void submit(PoseStack matrices, SubmitNodeCollector collector, int light, AvatarRenderState state, float headYaw, float headPitch) {
        Player player = getPlayer(state.id);
        if (player != null) this.draw(player, new RenderCanvas<>(matrices, collector, createPose(state), light, OverlayTexture.NO_OVERLAY));
    }
    *///?} elif >=1.21.2 {
    /*@Override
    public void render(PoseStack matrices, MultiBufferSource buffers, int light, PlayerRenderState state, float headYaw, float headPitch) {
        Player player = getPlayer(state.id);
        if (player != null) this.draw(player, new RenderCanvas<>(matrices, buffers, light, OverlayTexture.NO_OVERLAY, state.ageInTicks, 0.0F, model -> {}));
    }
    *///?} else {
    @Override
    public void render(PoseStack matrices, MultiBufferSource buffers, int light, AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float tickDelta, float age, float headYaw, float headPitch) {
        this.draw(player, new RenderCanvas<>(matrices, buffers, light, OverlayTexture.NO_OVERLAY, age, tickDelta, model -> {}));
    }
    //?}

    //? if >=1.21.9 {
    /*private static SquishRenderState<BabyEnderDragonEntity> createPose(AvatarRenderState state) {
        SquishRenderState<BabyEnderDragonEntity> pose = new SquishRenderState<>();
        pose.ageInTicks = state.ageInTicks;
        pose.outlineColor = state.outlineColor;
        return pose;
    }
    *///?}

    //? if >=1.21.2 {
    /*private static Player getPlayer(int id) {
        return Minecraft.getInstance().level != null && Minecraft.getInstance().level.getEntity(id) instanceof Player player ? player : null;
    }
    *///?}

    private void draw(Player player, RenderCanvas<BabyEnderDragonEntity> canvas) {
        if (player.isInvisible() || !HeadDragons.isCarrying(player)) return;
        PoseStack matrices = canvas.matrices;
        matrices.pushPose();
        this.getParentModel().head.translateAndRotate(matrices);
        float top = HEAD_TOP + (player.getItemBySlot(EquipmentSlot.HEAD).isEmpty() ? 0.0F : HELMET_HEIGHT);
        matrices.translate(0.0F, -top - GROUND * SCALE, 0.0F);
        matrices.scale(SCALE, SCALE, SCALE);
        this.dragon.poseIdle(canvas.age);
        canvas.model(this.dragon, SquishRenderTypes.cutout(SquishRenderers.DRAGON), OverlayTexture.NO_OVERLAY, 0xFFFFFFFF);
        canvas.model(this.dragon, SquishRenderers.DRAGON_EYES, OverlayTexture.NO_OVERLAY, 0xFFFFFFFF);
        matrices.popPose();
    }
}
