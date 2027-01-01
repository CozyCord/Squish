package net.cozystudios.squish.mixin.backport;

import net.cozystudios.squish.client.render.backport.BabyRenderers;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=1.21.2 {
/*import net.minecraft.client.renderer.entity.state.EntityRenderState;
*///?}

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
    //? if >=1.21.2 {
    /*@Inject(method = "getRenderer(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/client/renderer/entity/EntityRenderer;", at = @At("HEAD"), cancellable = true)
    private void squish$useBabyRenderer(Entity entity, CallbackInfoReturnable<EntityRenderer<?, ?>> cir) {
    *///?} else {
    @Inject(method = "getRenderer(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/client/renderer/entity/EntityRenderer;", at = @At("HEAD"), cancellable = true)
    private void squish$useBabyRenderer(Entity entity, CallbackInfoReturnable<EntityRenderer<?>> cir) {
    //?}
        SquishMobRenderer<?, ?> renderer = BabyRenderers.get(entity);
        if (renderer != null) cir.setReturnValue(renderer);
    }

    //? if >=1.21.5 {
    /*@Inject(method = "getRenderer(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)Lnet/minecraft/client/renderer/entity/EntityRenderer;", at = @At("HEAD"), cancellable = true)
    private void squish$useBabyRenderer(EntityRenderState state, CallbackInfoReturnable<EntityRenderer<?, ?>> cir) {
        SquishMobRenderer<?, ?> renderer = BabyRenderers.get(state);
        if (renderer != null) cir.setReturnValue(renderer);
    }
    *///?}
}
