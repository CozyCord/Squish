package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.SquishModel;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.2 {
/*import net.cozystudios.squish.client.render.SquishRenderState;
*///?}

import java.util.function.Function;
import java.util.function.Predicate;

public class BabyMobRenderer<T extends Mob, M extends SquishModel<T>> extends SquishMobRenderer<T, M> {
    private final Function<T, @Nullable ResourceLocation> texture;
    private final float shadow;
    private Predicate<T> shaking = mob -> false;
    private Predicate<T> supported = mob -> true;

    public BabyMobRenderer(EntityRendererProvider.Context context, M model, float shadow, Function<T, @Nullable ResourceLocation> texture) {
        super(context, model, shadow, texture);
        this.texture = texture;
        this.shadow = shadow;
    }

    public BabyMobRenderer(EntityRendererProvider.Context context, M model, float shadow, String texture) {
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

    //? if >=1.21.2 {
    /*@Override
    protected float getShadowRadius(SquishRenderState<T> state) {
        return this.shadow * state.scale;
    }

    @Override
    protected boolean isShaking(SquishRenderState<T> state) {
        return super.isShaking(state) || this.shaking.test(state.entity);
    }
    *///?} else {
    @Override
    protected float getShadowRadius(T mob) {
        return this.shadow * mob.getScale();
    }

    @Override
    protected boolean isShaking(T mob) {
        return super.isShaking(mob) || this.shaking.test(mob);
    }
    //?}
}
