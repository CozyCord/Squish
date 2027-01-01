//? if >=26.1 {
/*package net.cozystudios.squish.mixin.dandelion;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.panda.Panda;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({Camel.class, AbstractChestedHorse.class, Horse.class, Panda.class})
public abstract class HoldingFlowerMixin {
    @ModifyExpressionValue(method = "mobInteract", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isHolding(Lnet/minecraft/world/item/Item;)Z"))
    private boolean squish$ignoreFlower(boolean holding) {
        return false;
    }
}
*///?}
