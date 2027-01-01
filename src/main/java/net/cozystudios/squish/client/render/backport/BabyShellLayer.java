package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.OverlayLayer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.mob.MobEntity;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public class BabyShellLayer<T extends MobEntity, M extends SquishModel<T>> extends SquishLayer<T, M> {
    private final M model;
    private final Function<T, @Nullable RenderLayer> type;
    private final OverlayLayer.Tint<T> tint;
    private final float scale;

    public BabyShellLayer(SquishMobRenderer<T, M> renderer, M model, float scale, Function<T, @Nullable RenderLayer> type, OverlayLayer.Tint<T> tint) {
        super(renderer);
        this.model = model;
        this.scale = scale;
        this.type = type;
        this.tint = tint;
    }

    public BabyShellLayer(SquishMobRenderer<T, M> renderer, M model, Function<T, @Nullable RenderLayer> type) {
        this(renderer, model, 1.0F, type, OverlayLayer.Tint.none());
    }

    @Override
    protected void draw(T mob, RenderCanvas<T> canvas) {
        RenderLayer type = mob.isInvisible() ? null : this.type.apply(mob);
        if (type == null) return;
        canvas.matrices.push();
        canvas.matrices.translate(0.0F, 1.501F * (1.0F - this.scale), 0.0F);
        canvas.matrices.scale(this.scale, this.scale, this.scale);
        canvas.pose(this.model);
        canvas.model(this.model, type, canvas.hurtOverlay, this.tint.getColor(mob, canvas.age, canvas.tickDelta));
        canvas.matrices.pop();
    }
}
