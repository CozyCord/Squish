//? if forge && >=26.1 {
/*package net.cozystudios.squish.mixin.dandelion;

import net.cozystudios.squish.util.GoldenDandelion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(targets = "net.minecraftforge.registries.NamespacedWrapper", remap = false)
public abstract class ForgeAliasMixin {
    @ModifyArg(method = {
            "get(Lnet/minecraft/resources/ResourceKey;)Ljava/util/Optional;",
            "get(Lnet/minecraft/resources/ResourceLocation;)Ljava/util/Optional;",
            "getHolder(Lnet/minecraft/resources/ResourceLocation;)Ljava/util/Optional;"
    }, at = @At(value = "INVOKE", target = "Ljava/util/Map;get(Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object squish$followAlias(Object name) {
        return GoldenDandelion.resolve(name);
    }
}
*///?}
