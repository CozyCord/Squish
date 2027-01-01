//? if <26.3 {
package net.cozystudios.squish.mixin.brewing;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if <26.3 {
import net.minecraft.world.item.alchemy.PotionBrewing;
//?}

@Mixin(PotionBrewing.class)
public abstract class BrewingRecipeRegistryMixin {
    @Unique
    private static boolean squish$makesEssence(ItemStack input, ItemStack ingredient) {
        return ingredient.is(SquishItems.HARDENED_SUGAR_SHARD) && input.is(Items.POTION)
                && input.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER);
    }

    @Inject(method = "isIngredient", at = @At("HEAD"), cancellable = true)
    private void squish$allowShardAsIngredient(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.is(SquishItems.HARDENED_SUGAR_SHARD)) cir.setReturnValue(true);
    }

    @Inject(method = "hasMix", at = @At("HEAD"), cancellable = true)
    private void squish$hasEssenceRecipe(ItemStack input, ItemStack ingredient, CallbackInfoReturnable<Boolean> cir) {
        if (ingredient.is(SquishItems.HARDENED_SUGAR_SHARD)) cir.setReturnValue(squish$makesEssence(input, ingredient));
    }

    @Inject(method = "mix", at = @At("HEAD"), cancellable = true)
    private void squish$craftEssence(ItemStack ingredient, ItemStack input, CallbackInfoReturnable<ItemStack> cir) {
        if (!ingredient.is(SquishItems.HARDENED_SUGAR_SHARD)) return;
        cir.setReturnValue(squish$makesEssence(input, ingredient) ? new ItemStack(SquishItems.SQUISH_ESSENCE) : input);
    }
}
//?}
