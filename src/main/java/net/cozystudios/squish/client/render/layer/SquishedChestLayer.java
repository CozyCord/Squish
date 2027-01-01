//? if >=26.1 {
/*package net.cozystudios.squish.client.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.minecraft.client.model.animal.equine.DonkeyModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.DonkeyRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.ResourceLocation;

public class SquishedChestLayer extends RenderLayer<DonkeyRenderState, DonkeyModel> {
    private final ModelPart chests = BabyChests.create();
    private final RenderType type;

    public SquishedChestLayer(RenderLayerParent<DonkeyRenderState, DonkeyModel> renderer, ResourceLocation texture) {
        super(renderer);
        this.type = SquishRenderTypes.cutout(texture);
    }

    @Override
    public void submit(PoseStack matrices, SubmitNodeCollector collector, int light, DonkeyRenderState state, float headYaw, float headPitch) {
        if (!state.isBaby || !state.hasChest || state.isInvisible) return;
        int overlay = LivingEntityRenderer.getOverlayCoords(state, 0.0F);
        matrices.pushPose();
        this.getParentModel().root().getChild("body").translateAndRotate(matrices);
        //? if >=26.3 {
        /^collector.submitModelPart(this.chests, matrices, this.type, light, overlay, null, -1, state.outlineColor);
        ^///?} elif >=26.2 {
        /^collector.submitModelPart(this.chests, matrices, this.type, light, overlay, null, -1, null, state.outlineColor);
        ^///?} else {
        collector.submitModelPart(this.chests, matrices, this.type, light, overlay, null, false, false, -1, null, state.outlineColor);
        //?}
        matrices.popPose();
    }
}
*///?}
