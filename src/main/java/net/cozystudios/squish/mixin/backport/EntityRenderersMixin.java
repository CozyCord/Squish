package net.cozystudios.squish.mixin.backport;

import net.cozystudios.squish.client.render.backport.BabyRenderers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(EntityRenderers.class)
public abstract class EntityRenderersMixin {
    @Inject(method = "createEntityRenderers", at = @At("RETURN"))
    private static void squish$createBabyRenderers(EntityRendererProvider.Context context, CallbackInfoReturnable<Map<?, ?>> cir) {
        BabyRenderers.reload(context);
    }
}
