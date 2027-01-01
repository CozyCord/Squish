package net.cozystudios.squish.mixin.brewing;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.BrewingRecipeRegistry;
//? if <=1.20.4 {
import net.minecraft.potion.PotionUtil;
//?} else {
/*import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BrewingRecipeRegistry.class)
public abstract class BrewingRecipeRegistryMixin {

    @Unique
    private static boolean squish$makesEssence(ItemStack input, ItemStack ingredient) {
        if (!ingredient.isOf(SquishItems.HARDENED_SUGAR_SHARD) || !input.isOf(Items.POTION)) return false;
        //? if <=1.20.4 {
        return PotionUtil.getPotion(input) == Potions.WATER;
        //?} else {
        /*return input.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT).matches(Potions.WATER);
        *///?}
    }

    //? if <=1.20.4 {
    @Inject(method = "isValidIngredient", at = @At("HEAD"), cancellable = true)
    private static void squish$allowShardAsIngredient(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.isOf(SquishItems.HARDENED_SUGAR_SHARD)) cir.setReturnValue(true);
    }

    @Inject(method = "hasRecipe", at = @At("HEAD"), cancellable = true)
    private static void squish$hasEssenceRecipe(ItemStack input, ItemStack ingredient, CallbackInfoReturnable<Boolean> cir) {
        if (squish$makesEssence(input, ingredient)) cir.setReturnValue(true);
    }

    @Inject(method = "craft", at = @At("HEAD"), cancellable = true)
    private static void squish$craftEssence(ItemStack ingredient, ItemStack input, CallbackInfoReturnable<ItemStack> cir) {
        if (squish$makesEssence(input, ingredient)) cir.setReturnValue(new ItemStack(SquishItems.SQUISH_ESSENCE));
    }
    //?} else {
    /*@Inject(method = "isValidIngredient", at = @At("HEAD"), cancellable = true)
    private void squish$allowShardAsIngredient(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.isOf(SquishItems.HARDENED_SUGAR_SHARD)) cir.setReturnValue(true);
    }

    @Inject(method = "hasRecipe", at = @At("HEAD"), cancellable = true)
    private void squish$hasEssenceRecipe(ItemStack input, ItemStack ingredient, CallbackInfoReturnable<Boolean> cir) {
        if (squish$makesEssence(input, ingredient)) cir.setReturnValue(true);
    }

    @Inject(method = "craft", at = @At("HEAD"), cancellable = true)
    private void squish$craftEssence(ItemStack ingredient, ItemStack input, CallbackInfoReturnable<ItemStack> cir) {
        if (squish$makesEssence(input, ingredient)) cir.setReturnValue(new ItemStack(SquishItems.SQUISH_ESSENCE));
    }
    *///?}
}
