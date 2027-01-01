//? if >=1.21.2 {
/*package net.cozystudios.squish.client.render;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.2 {
/^import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
^///?}

public class SquishRenderState<T extends LivingEntity> extends LivingEntityRenderState {
    @Nullable
    public T entity;
    public float tickDelta;
}
*///?}
