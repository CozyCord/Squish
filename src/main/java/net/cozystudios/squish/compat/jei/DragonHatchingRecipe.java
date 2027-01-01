package net.cozystudios.squish.compat.jei;

//? if <=1.20.4 {
import net.minecraft.item.ItemStack;

public record DragonHatchingRecipe(ItemStack egg, ItemStack essence) {}
//?} else {
/*public class DragonHatchingRecipe {}
*///?}
