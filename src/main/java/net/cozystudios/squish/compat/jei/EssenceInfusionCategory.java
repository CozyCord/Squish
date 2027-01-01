//? if jei {
package net.cozystudios.squish.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.world.item.ItemStack;

public class EssenceInfusionCategory extends SquishCategory<EssenceInfusionRecipe> {

    public static final RecipeType<EssenceInfusionRecipe> TYPE = createType("essence_infusion", EssenceInfusionRecipe.class);

    public EssenceInfusionCategory(IGuiHelper helper) {
        super(helper, TYPE, "essence_infusion", new ItemStack(SquishItems.SQUISH_ESSENCE), 52, 10, 28);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, EssenceInfusionRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 47, 6).addItemStack(recipe.lollipop());
        builder.addSlot(RecipeIngredientRole.INPUT, 95, 6).addItemStack(recipe.essence());
        builder.addSlot(RecipeIngredientRole.OUTPUT, 147, 6).addItemStack(recipe.result());
    }
}
//?}
