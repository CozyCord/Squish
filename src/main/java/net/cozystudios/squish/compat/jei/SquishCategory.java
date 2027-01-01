//? if jei {
package net.cozystudios.squish.compat.jei;

import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.cozystudios.squish.Squish;
import net.cozystudios.squish.client.gui.GuiCanvas;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public abstract class SquishCategory<T> implements IRecipeCategory<T> {

    private static final int WIDTH = 210;
    private static final int TEXT_COLOR = 0xFF555555;

    private final RecipeType<T> type;
    private final IDrawable icon;
    private final String key;
    private final int height;
    private final int signs;
    private final int hints;

    protected SquishCategory(IGuiHelper helper, RecipeType<T> type, String name, ItemStack icon, int height, int signs, int hints) {
        this.type = type;
        this.icon = helper.createDrawableItemStack(icon);
        this.key = "category.squish." + name;
        this.height = height;
        this.signs = signs;
        this.hints = hints;
    }

    protected static <T> RecipeType<T> createType(String name, Class<T> recipe) {
        return RecipeType.create(Squish.MOD_ID, name, recipe);
    }

    @Override
    public RecipeType<T> getRecipeType() {
        return this.type;
    }

    @Override
    public Component getTitle() {
        return Component.translatable(this.key);
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void draw(T recipe, IRecipeSlotsView view, GuiGraphics graphics, double mouseX, double mouseY) {
        GuiCanvas canvas = new GuiCanvas(graphics);
        canvas.text(Component.literal("+"), 77, this.signs, TEXT_COLOR);
        canvas.text(Component.literal("→"), 125, this.signs, TEXT_COLOR);
        canvas.centered(Component.translatable(this.key + ".hint1"), WIDTH / 2, this.hints, TEXT_COLOR);
        canvas.centered(Component.translatable(this.key + ".hint2"), WIDTH / 2, this.hints + 12, TEXT_COLOR);
        this.drawResult(canvas, mouseX, mouseY);
    }

    protected void drawResult(GuiCanvas canvas, double mouseX, double mouseY) {
    }
}
//?}
