package net.cozystudios.squish.compat.jei;

//? if <=1.20.4 {
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.recipe.vanilla.IJeiBrewingRecipe;
import mezz.jei.api.recipe.vanilla.IVanillaRecipeFactory;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.cozystudios.squish.Squish;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.WardenHeart;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.PotionUtil;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;

import java.util.List;

@JeiPlugin
public class SquishJEIPlugin implements IModPlugin {

    private static final Identifier ID = new Identifier(Squish.MOD_ID, "jei");

    @Override
    public Identifier getPluginUid() {
        return ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new EssenceInfusionCategory(registration.getJeiHelpers().getGuiHelper()),
                new WardenRevivalCategory(registration.getJeiHelpers().getGuiHelper()),
                new DragonHatchingCategory(registration.getJeiHelpers().getGuiHelper()),
                new WitherAwakeningCategory(registration.getJeiHelpers().getGuiHelper())
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        IJeiHelpers helpers = registration.getJeiHelpers();

        IVanillaRecipeFactory factory = helpers.getVanillaRecipeFactory();
        ItemStack water = PotionUtil.setPotion(new ItemStack(Items.POTION), Potions.WATER);
        ItemStack shard = new ItemStack(SquishItems.HARDENED_SUGAR_SHARD);
        ItemStack essence = new ItemStack(SquishItems.SQUISH_ESSENCE);
        IJeiBrewingRecipe brew = factory.createBrewingRecipe(
                List.of(shard),
                List.of(water),
                essence
        );
        registration.addRecipes(RecipeTypes.BREWING, List.of(brew));

        ItemStack lollipop = new ItemStack(SquishItems.LOLLIPOP);
        List<EssenceInfusionRecipe> infusions = List.of(
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.SQUISH_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.SQUISH_CANDY)),
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.EXPLOSIVE_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.EXPLOSIVE_CANDY)),
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.POPPY_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.POPPY_CANDY)),
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.ENDER_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.ENDER_CANDY)),
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.SKELLY_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.SKELLY_CANDY)),
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.SCULK_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.SCULK_CANDY)),
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.DRAGON_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.DRAGON_CANDY)),
                new EssenceInfusionRecipe(
                        new ItemStack(SquishItems.WITHER_ESSENCE),
                        lollipop,
                        new ItemStack(SquishItems.WITHER_CANDY))
        );
        registration.addRecipes(EssenceInfusionCategory.TYPE, infusions);

        registration.addRecipes(WardenRevivalCategory.TYPE, List.of(
                new WardenRevivalRecipe(
                        new ItemStack(WardenHeart.get()),
                        new ItemStack(SquishItems.SQUISH_ESSENCE))
        ));

        registration.addRecipes(DragonHatchingCategory.TYPE, List.of(
                new DragonHatchingRecipe(
                        new ItemStack(SquishBlocks.BABY_DRAGON_EGG),
                        new ItemStack(SquishItems.SQUISH_ESSENCE))
        ));

        registration.addRecipes(WitherAwakeningCategory.TYPE, List.of(
                new WitherAwakeningRecipe(
                        new ItemStack(SquishBlocks.BABY_WITHER_SKULL),
                        getSummonBases(),
                        new ItemStack(SquishItems.SQUISH_ESSENCE))
        ));
    }

    private static List<ItemStack> getSummonBases() {
        return Registries.BLOCK.getEntryList(BlockTags.WITHER_SUMMON_BASE_BLOCKS)
                .map(blocks -> blocks.stream().map(block -> new ItemStack(block.value())).filter(stack -> !stack.isEmpty()).toList())
                .orElse(List.of());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(SquishItems.LOLLIPOP), EssenceInfusionCategory.TYPE);
    }
}
//?} else {
/*public class SquishJEIPlugin {}
*///?}
