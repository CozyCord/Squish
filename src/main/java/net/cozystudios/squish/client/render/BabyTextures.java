package net.cozystudios.squish.client.render;

import net.cozystudios.squish.util.SquishId;
import net.minecraft.resources.ResourceLocation;

public final class BabyTextures {

    private BabyTextures() {}

    public static ResourceLocation baby(String name) {
        return SquishId.of("textures/entity/baby/" + name + ".png");
    }
}
