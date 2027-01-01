package net.cozystudios.squish.mixin.backport;

import net.cozystudios.squish.client.render.backport.BabyRenderers;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.EntityRenderers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(EntityRenderers.class)
public abstract class EntityRenderersMixin {
    @Inject(method = "reloadEntityRenderers", at = @At("RETURN"))
    private static void squish$createBabyRenderers(EntityRendererFactory.Context context, CallbackInfoReturnable<Map<?, ?>> cir) {
        BabyRenderers.reload(context);
    }
}
