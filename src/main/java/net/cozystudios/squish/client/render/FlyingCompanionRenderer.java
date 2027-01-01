package net.cozystudios.squish.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.layer.OverlayLayer;
import net.cozystudios.squish.registry.entity.companion.FlyingCompanionEntity;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class FlyingCompanionRenderer<T extends FlyingCompanionEntity, M extends SquishModel<T>> extends SquishMobRenderer<T, M> {

    private final double pivot;

    public FlyingCompanionRenderer(EntityRendererProvider.Context context, M model, ResourceLocation texture, RenderType eyes, double pivot) {
        super(context, model, 0.2F, texture);
        this.pivot = pivot;
        this.with(renderer -> OverlayLayer.eyes(renderer, eyes));
    }

    @Override
    protected void rotate(T entity, PoseStack matrices, float bodyYaw, float tickDelta, Runnable vanilla) {
        vanilla.run();
        float pitch = entity.getFlightPitch(tickDelta) * entity.getGlideProgress(tickDelta);
        if (pitch == 0.0F) return;
        matrices.translate(0.0, this.pivot, 0.0);
        RenderCanvas.turn(matrices, Axis.XP, -pitch);
        matrices.translate(0.0, -this.pivot, 0.0);
    }
}
