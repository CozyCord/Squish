package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;
import java.util.function.Predicate;

public class BabyMobRenderer<T extends MobEntity, M extends SquishModel<T>> extends SquishMobRenderer<T, M> {
    private final Function<T, @Nullable Identifier> texture;
    private Predicate<T> shaking = mob -> false;
    private Predicate<T> supported = mob -> true;

    public BabyMobRenderer(EntityRendererFactory.Context context, M model, float shadow, Function<T, @Nullable Identifier> texture) {
        super(context, model, shadow * 2.0F, texture);
        this.texture = texture;
    }

    public BabyMobRenderer(EntityRendererFactory.Context context, M model, float shadow, String texture) {
        this(context, model, shadow, mob -> BackportTextures.of(texture));
    }

    @Override
    public BabyMobRenderer<T, M> with(Function<SquishMobRenderer<T, M>, SquishLayer<T, M>> layer) {
        super.with(layer);
        return this;
    }

    public BabyMobRenderer<T, M> shakingWhen(Predicate<T> shaking) {
        this.shaking = shaking;
        return this;
    }

    public BabyMobRenderer<T, M> onlyWhen(Predicate<T> supported) {
        this.supported = supported;
        return this;
    }

    public boolean supports(T mob) {
        return this.texture.apply(mob) != null && this.supported.test(mob);
    }

    @Override
    protected boolean isShaking(T mob) {
        return super.isShaking(mob) || this.shaking.test(mob);
    }
}
