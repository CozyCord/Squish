//? if >=26.1 {
/*package net.cozystudios.squish.mixin.client;

import net.cozystudios.squish.client.render.layer.SquishedChestLayer;
import net.minecraft.client.model.animal.equine.DonkeyModel;
import net.minecraft.client.renderer.entity.DonkeyRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.DonkeyRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DonkeyRenderer.class)
public abstract class DonkeyRendererMixin<T extends AbstractChestedHorse> extends LivingEntityRenderer<T, DonkeyRenderState, DonkeyModel> {
    @Shadow
    @Final
    private ResourceLocation adultTexture;

    private DonkeyRendererMixin() {
        super(null, null, 0.0F);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void squish$addBabyChests(CallbackInfo ci) {
        this.addLayer(new SquishedChestLayer(this, this.adultTexture));
    }
}
*///?}
