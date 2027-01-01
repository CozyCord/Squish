package net.cozystudios.squish.compat.jei;

//? if <=1.20.4 {
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.cozystudios.squish.Squish;
import net.cozystudios.squish.registry.block.SquishBlocks;
import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.cozystudios.squish.registry.entity.SquishEntities;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class WitherAwakeningCategory implements IRecipeCategory<WitherAwakeningRecipe> {

    public static final RecipeType<WitherAwakeningRecipe> TYPE =
            new RecipeType<>(new Identifier(Squish.MOD_ID, "wither_awakening"), WitherAwakeningRecipe.class);

    private static final int WIDTH = 210;
    private static final int HEIGHT = 84;
    private static final int TEXT_COLOR = 0x555555;

    private final IDrawable background;
    private final IDrawable icon;
    private BabyWitherEntity baby;

    public WitherAwakeningCategory(IGuiHelper helper) {
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(SquishBlocks.BABY_WITHER_SKULL));
    }

    @Override
    public RecipeType<WitherAwakeningRecipe> getRecipeType() {
        return TYPE;
    }

    @Override
    public Text getTitle() {
        return Text.translatable("category.squish.wither_awakening");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, WitherAwakeningRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 47, 12).addItemStack(recipe.skull());
        builder.addSlot(RecipeIngredientRole.INPUT, 47, 29).addItemStacks(recipe.bases());
        builder.addSlot(RecipeIngredientRole.INPUT, 95, 20).addItemStack(recipe.essence());
    }

    @Override
    public void draw(WitherAwakeningRecipe recipe, IRecipeSlotsView view, DrawContext graphics, double mouseX, double mouseY) {
        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer tr = client.textRenderer;

        graphics.drawText(tr, "+", 77, 24, TEXT_COLOR, false);
        graphics.drawText(tr, "→", 125, 24, TEXT_COLOR, false);

        if (client.world != null) {
            if (baby == null || baby.getWorld() != client.world) {
                baby = SquishEntities.BABY_WITHER.create(client.world);
            }
            if (baby != null) {
                baby.age = client.player == null ? 0 : client.player.age;
                InventoryScreen.drawEntity(graphics, 162, 48, 32, (float) (162 - mouseX), (float) (20 - mouseY), baby);
            }
        }

        Text hint1 = Text.translatable("category.squish.wither_awakening.hint1");
        Text hint2 = Text.translatable("category.squish.wither_awakening.hint2");
        graphics.drawText(tr, hint1, (WIDTH - tr.getWidth(hint1)) / 2, 60, TEXT_COLOR, false);
        graphics.drawText(tr, hint2, (WIDTH - tr.getWidth(hint2)) / 2, 72, TEXT_COLOR, false);
    }
}
//?} else {
/*public class WitherAwakeningCategory {}
*///?}
