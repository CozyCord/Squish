//? if fabric {
package net.cozystudios.squish.loader.fabric.datagen;

import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.SquishId;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
//? if <=1.20.4 {
import net.minecraft.data.server.recipe.RecipeJsonProvider;
//?} else {
/*import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.registry.RegistryWrapper;
*///?}
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Identifier;

//? if <=1.20.4 {
import java.util.function.Consumer;
//?} else {
/*import java.util.concurrent.CompletableFuture;
*///?}

public class SquishRecipeProvider extends FabricRecipeProvider {
    //? if <=1.20.4 {
    public SquishRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
    //?} else {
    /*public SquishRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
    *///?}
        CookingRecipeJsonBuilder.createCampfireCooking(Ingredient.ofItems(Items.SUGAR), RecipeCategory.MISC, SquishBlocks.MELTED_SUGAR_BLOCK, 0.1f, 600)
                .criterion(hasItem(Items.SUGAR), conditionsFromItem(Items.SUGAR))
                .offerTo(exporter, SquishId.of("squish", "campfire_melt_sugar"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.LOLLIPOP, 1)
                .input(SquishItems.HARDENED_SUGAR_SHARD)
                .input(Items.STICK)
                .criterion(hasItem(SquishItems.HARDENED_SUGAR_SHARD), conditionsFromItem(SquishItems.HARDENED_SUGAR_SHARD))
                .offerTo(exporter, SquishId.of("squish", "blank_lollipop"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.HARDENED_SUGAR_SHARD, 4)
                .input(SquishBlocks.HARDENED_SUGAR_BLOCK)
                .criterion(hasItem(SquishBlocks.HARDENED_SUGAR_BLOCK), conditionsFromItem(SquishBlocks.HARDENED_SUGAR_BLOCK))
                .offerTo(exporter, SquishId.of("squish", "hardened_sugar_shard_from_block"));

        CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(SquishItems.HARDENED_SUGAR_SHARD), RecipeCategory.MISC, SquishItems.BITTER_SUGAR_SHARD, 0.1f, 200)
                .criterion(hasItem(SquishItems.HARDENED_SUGAR_SHARD), conditionsFromItem(SquishItems.HARDENED_SUGAR_SHARD))
                .offerTo(exporter, SquishId.of("squish", "bitter_sugar_shard_from_smelting"));

        CookingRecipeJsonBuilder.createSmoking(Ingredient.ofItems(SquishItems.HARDENED_SUGAR_SHARD), RecipeCategory.MISC, SquishItems.BITTER_SUGAR_SHARD, 0.1f, 100)
                .criterion(hasItem(SquishItems.HARDENED_SUGAR_SHARD), conditionsFromItem(SquishItems.HARDENED_SUGAR_SHARD))
                .offerTo(exporter, SquishId.of("squish", "bitter_sugar_shard_from_smoking"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.BITTER_CANDY, 1)
                .input(SquishItems.BITTER_SUGAR_SHARD)
                .input(Items.STICK)
                .criterion(hasItem(SquishItems.BITTER_SUGAR_SHARD), conditionsFromItem(SquishItems.BITTER_SUGAR_SHARD))
                .offerTo(exporter, SquishId.of("squish", "bitter_candy"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.EXPLOSIVE_ESSENCE, 1)
                .input(Items.GUNPOWDER)
                .input(SquishItems.SQUISH_ESSENCE)
                .criterion(hasItem(SquishItems.SQUISH_ESSENCE), conditionsFromItem(SquishItems.SQUISH_ESSENCE))
                .offerTo(exporter, SquishId.of("squish", "explosive_essence"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.POPPY_ESSENCE, 1)
                .input(Items.POPPY)
                .input(SquishItems.SQUISH_ESSENCE)
                .criterion(hasItem(SquishItems.SQUISH_ESSENCE), conditionsFromItem(SquishItems.SQUISH_ESSENCE))
                .offerTo(exporter, SquishId.of("squish", "poppy_essence"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.ENDER_ESSENCE, 1)
                .input(Items.ENDER_PEARL)
                .input(SquishItems.SQUISH_ESSENCE)
                .criterion(hasItem(SquishItems.SQUISH_ESSENCE), conditionsFromItem(SquishItems.SQUISH_ESSENCE))
                .offerTo(exporter, SquishId.of("squish", "ender_essence"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.SKELLY_ESSENCE, 1)
                .input(Items.BONE)
                .input(SquishItems.SQUISH_ESSENCE)
                .criterion(hasItem(SquishItems.SQUISH_ESSENCE), conditionsFromItem(SquishItems.SQUISH_ESSENCE))
                .offerTo(exporter, SquishId.of("squish", "skelly_essence"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.SCULK_ESSENCE, 1)
                .input(Items.ECHO_SHARD)
                .input(SquishItems.SQUISH_ESSENCE)
                .criterion(hasItem(SquishItems.SQUISH_ESSENCE), conditionsFromItem(SquishItems.SQUISH_ESSENCE))
                .offerTo(exporter, SquishId.of("squish", "sculk_essence"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.DRAGON_ESSENCE)
                .input(Items.DRAGON_BREATH)
                .input(SquishItems.SQUISH_ESSENCE)
                .criterion(hasItem(SquishItems.SQUISH_ESSENCE), conditionsFromItem(SquishItems.SQUISH_ESSENCE))
                .offerTo(exporter, SquishId.of("squish", "dragon_essence"));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, SquishItems.WITHER_ESSENCE)
                .input(Items.WITHER_ROSE)
                .input(SquishItems.SQUISH_ESSENCE)
                .criterion(hasItem(SquishItems.SQUISH_ESSENCE), conditionsFromItem(SquishItems.SQUISH_ESSENCE))
                .offerTo(exporter, SquishId.of("squish", "wither_essence"));
    }
}
//? }
