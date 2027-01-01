package net.cozystudios.squish.mixin.brewing;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BrewingStandBlockEntity.class)
public abstract class BrewingStandBlockEntityMixin {

    @Shadow private DefaultedList<ItemStack> inventory;
    @Shadow int brewTime;
    @Shadow private Item itemBrewing;

    @Inject(method = "readNbt", at = @At("TAIL"))
    private void squish$resumeBrewing(CallbackInfo ci) {
        if (this.brewTime > 0 && this.inventory.get(3).isOf(SquishItems.HARDENED_SUGAR_SHARD)) {
            this.itemBrewing = SquishItems.HARDENED_SUGAR_SHARD;
        }
    }
}
