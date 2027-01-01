package net.cozystudios.squish.mixin.brewing;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BrewingStandBlockEntity.class)
public abstract class BrewingStandBlockEntityMixin {

    @Shadow private NonNullList<ItemStack> items;
    @Shadow int brewTime;
    @Shadow private Item ingredient;

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void squish$resumeBrewing(CallbackInfo ci) {
        if (this.brewTime > 0 && this.items.get(3).is(SquishItems.HARDENED_SUGAR_SHARD)) {
            this.ingredient = SquishItems.HARDENED_SUGAR_SHARD;
        }
    }
}
