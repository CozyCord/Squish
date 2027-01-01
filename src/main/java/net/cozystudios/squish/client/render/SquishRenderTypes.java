package net.cozystudios.squish.client.render;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
//? if >=1.21.11 {
/*import net.minecraft.client.renderer.rendertype.RenderTypes;
*///?}

public final class SquishRenderTypes {

    private SquishRenderTypes() {}

    public static RenderType cutout(ResourceLocation texture) {
        //? if >=26.1 {
        /*return RenderTypes.entityCutout(texture);
        *///?} elif >=1.21.11 {
        /*return RenderTypes.entityCutoutNoCull(texture);
        *///?} else {
        return RenderType.entityCutoutNoCull(texture);
        //?}
    }

    //? if <26.1 {
    public static RenderType cutoutCull(ResourceLocation texture) {
        //? if >=1.21.11 {
        /*return RenderTypes.entityCutout(texture);
        *///?} else {
        return RenderType.entityCutout(texture);
        //?}
    }

    public static RenderType armor(ResourceLocation texture) {
        //? if >=1.21.11 {
        /*return RenderTypes.armorCutoutNoCull(texture);
        *///?} else {
        return RenderType.armorCutoutNoCull(texture);
        //?}
    }

    public static RenderType armorGlint() {
        //? if >=1.21.11 {
        /*return RenderTypes.armorEntityGlint();
        *///?} else {
        return RenderType.armorEntityGlint();
        //?}
    }
    //?}

    public static RenderType translucent(ResourceLocation texture) {
        //? if >=1.21.11 {
        /*return RenderTypes.entityTranslucent(texture);
        *///?} else {
        return RenderType.entityTranslucent(texture);
        //?}
    }

    public static RenderType emissive(ResourceLocation texture) {
        //? if >=1.21.11 {
        /*return RenderTypes.entityTranslucentEmissive(texture);
        *///?} else {
        return RenderType.entityTranslucentEmissive(texture);
        //?}
    }

    public static RenderType eyes(ResourceLocation texture) {
        //? if >=1.21.11 {
        /*return RenderTypes.eyes(texture);
        *///?} else {
        return RenderType.eyes(texture);
        //?}
    }
}
