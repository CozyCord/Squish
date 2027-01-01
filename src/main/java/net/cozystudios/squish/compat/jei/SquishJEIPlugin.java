//? if jei {
package net.cozystudios.squish.compat.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.entity.CandyEssence;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.cozystudios.squish.util.SquishId;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class SquishJEIPlugin implements IModPlugin {

    private static final ResourceLocation ID = SquishId.of("jei");

    @Override
    public ResourceLocation getPluginUid() {
        return ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper helper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new EssenceInfusionCategory(helper),
                new BabyCategory(helper, BabyCategory.WARDEN, "warden_revival", new ItemStack(WardenHeart.get()), SquishEntities.BABY_WARDEN),
                new BabyCategory(helper, BabyCategory.DRAGON, "dragon_hatching", new ItemStack(SquishBlocks.BABY_DRAGON_EGG), SquishEntities.BABY_ENDER_DRAGON),
                new BabyCategory(helper, BabyCategory.WITHER, "wither_awakening", new ItemStack(SquishBlocks.BABY_WITHER_SKULL), SquishEntities.BABY_WITHER));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        ItemStack essence = new ItemStack(SquishItems.SQUISH_ESSENCE);
        ItemStack lollipop = new ItemStack(SquishItems.LOLLIPOP);

        registration.addRecipes(RecipeTypes.BREWING, List.of(registration.getVanillaRecipeFactory().createBrewingRecipe(
                List.of(new ItemStack(SquishItems.HARDENED_SUGAR_SHARD)),
                PotionContents.createItemStack(Items.POTION, Potions.WATER),
                essence,
                SquishId.of("squish_essence"))));

        List<EssenceInfusionRecipe> infusions = new ArrayList<>();
        infusions.add(new EssenceInfusionRecipe(essence, lollipop, new ItemStack(SquishItems.SQUISH_CANDY)));
        for (CandyEssence candy : CandyEssence.values()) {
            infusions.add(new EssenceInfusionRecipe(new ItemStack(candy.getItem()), lollipop, new ItemStack(candy.getCandy())));
        }
        registration.addRecipes(EssenceInfusionCategory.TYPE, infusions);

        registration.addRecipes(BabyCategory.WARDEN, List.of(new BabyRecipe(new ItemStack(WardenHeart.get()), List.of(), essence)));
        registration.addRecipes(BabyCategory.DRAGON, List.of(new BabyRecipe(new ItemStack(SquishBlocks.BABY_DRAGON_EGG), List.of(), essence)));
        registration.addRecipes(BabyCategory.WITHER, List.of(new BabyRecipe(new ItemStack(SquishBlocks.BABY_WITHER_SKULL), getSummonBases(), essence)));
    }

    private static List<ItemStack> getSummonBases() {
        List<ItemStack> bases = new ArrayList<>();
        BuiltInRegistries.BLOCK.getTagOrEmpty(BlockTags.WITHER_SUMMON_BASE_BLOCKS).forEach(block -> {
            ItemStack stack = new ItemStack(block.value());
            if (!stack.isEmpty()) bases.add(stack);
        });
        return bases;
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(SquishItems.LOLLIPOP), EssenceInfusionCategory.TYPE);
    }
}
//?}
