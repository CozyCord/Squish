package net.cozystudios.squish.client.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public final class SquishRenderLayers {

    private SquishRenderLayers() {}

    public static RenderLayer cutout(Identifier texture) {
        return RenderLayer.getEntityCutoutNoCull(texture);
    }

    public static RenderLayer cutoutCull(Identifier texture) {
        return RenderLayer.getEntityCutout(texture);
    }

    public static RenderLayer armor(Identifier texture) {
        return RenderLayer.getArmorCutoutNoCull(texture);
    }

    public static RenderLayer armorGlint() {
        return RenderLayer.getArmorEntityGlint();
    }

    public static RenderLayer translucent(Identifier texture) {
        return RenderLayer.getEntityTranslucent(texture);
    }

    public static RenderLayer eyes(Identifier texture) {
        return RenderLayer.getEyes(texture);
    }
}
