package net.cozystudios.squish.client.render.layer;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.mob.MobEntity;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public class OverlayLayer<T extends MobEntity, M extends SquishModel<T>> extends SquishLayer<T, M> {

    private final Function<T, @Nullable RenderLayer> type;
    private final Tint<T> tint;
    private final boolean eyes;

    private OverlayLayer(SquishMobRenderer<T, M> renderer, Function<T, @Nullable RenderLayer> type, Tint<T> tint, boolean eyes) {
        super(renderer);
        this.type = type;
        this.tint = tint;
        this.eyes = eyes;
    }

    public OverlayLayer(SquishMobRenderer<T, M> renderer, Function<T, @Nullable RenderLayer> type, Tint<T> tint) {
        this(renderer, type, tint, false);
    }

    public static <T extends MobEntity, M extends SquishModel<T>> OverlayLayer<T, M> eyes(SquishMobRenderer<T, M> renderer, RenderLayer type) {
        return new OverlayLayer<>(renderer, entity -> type, Tint.none(), true);
    }

    @Override
    protected void draw(T entity, RenderCanvas<T> canvas) {
        if (entity.isInvisible() && !this.eyes) return;
        RenderLayer type = this.type.apply(entity);
        if (type == null) return;
        canvas.model(this.getContextModel(), type, this.eyes ? OverlayTexture.DEFAULT_UV : canvas.hurtOverlay,
                this.tint.getColor(entity, canvas.age, canvas.tickDelta));
    }

    @FunctionalInterface
    public interface Tint<T> {
        int getColor(T entity, float age, float tickDelta);

        static <T> Tint<T> none() {
            return (entity, age, tickDelta) -> 0xFFFFFFFF;
        }
    }
}
