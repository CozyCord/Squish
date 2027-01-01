package net.cozystudios.squish.compat.jei;

//? if <=1.20.4 {
import net.minecraft.item.ItemStack;

import java.util.List;

public record WitherAwakeningRecipe(ItemStack skull, List<ItemStack> bases, ItemStack essence) {}
//?} else {
/*public class WitherAwakeningRecipe {}
*///?}
