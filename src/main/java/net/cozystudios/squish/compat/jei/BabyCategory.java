//? if jei {
package net.cozystudios.squish.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import net.cozystudios.squish.client.gui.GuiCanvas;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class BabyCategory extends SquishCategory<BabyRecipe> {

    public static final RecipeType<BabyRecipe> WARDEN = createType("warden_revival", BabyRecipe.class);
    public static final RecipeType<BabyRecipe> DRAGON = createType("dragon_hatching", BabyRecipe.class);
    public static final RecipeType<BabyRecipe> WITHER = createType("wither_awakening", BabyRecipe.class);

    private final EntityType<? extends LivingEntity> babyType;
    private LivingEntity baby;

    public BabyCategory(IGuiHelper helper, RecipeType<BabyRecipe> type, String name, ItemStack icon, EntityType<? extends LivingEntity> babyType) {
        super(helper, type, name, icon, 84, 24, 60);
        this.babyType = babyType;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, BabyRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 47, recipe.bases().isEmpty() ? 20 : 12).addItemStack(recipe.relic());
        if (!recipe.bases().isEmpty()) builder.addSlot(RecipeIngredientRole.INPUT, 47, 29).addItemStacks(recipe.bases());
        builder.addSlot(RecipeIngredientRole.INPUT, 95, 20).addItemStack(recipe.essence());
    }

    @Override
    protected void drawResult(GuiCanvas canvas, double mouseX, double mouseY) {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null) return;
        if (this.baby == null || this.baby.level() != client.level) this.baby = GuiCanvas.createEntity(this.babyType, client.level);
        if (this.baby == null) return;
        this.baby.tickCount = client.player == null ? 0 : client.player.tickCount;
        canvas.entity(this.baby, 137, 2, 50, 56, 32, mouseX, mouseY);
    }
}
//?}
