package net.cozystudios.squish.mixin.backport;

import net.cozystudios.squish.client.render.backport.BabyRenderers;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
    @Inject(method = "getRenderer", at = @At("HEAD"), cancellable = true)
    private void squish$useBabyRenderer(Entity entity, CallbackInfoReturnable<EntityRenderer<?>> cir) {
        SquishMobRenderer<?, ?> renderer = BabyRenderers.get(entity);
        if (renderer != null) cir.setReturnValue(renderer);
    }
}
