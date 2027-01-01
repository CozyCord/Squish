package net.cozystudios.squish;

import net.cozystudios.squish.mixin.accessor.CreativeInventoryScreenAccessor;
import net.cozystudios.squish.mixin.accessor.HandledScreenAccessor;
import net.cozystudios.squish.registry.item.SquishBaseItem;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public final class SquishClient {

    private static final Identifier SQUISH_BADGE = SquishId.of("textures/gui/tooltip_badges/squish_badge.png");

    private SquishClient() {}

    public static void styleTooltip(ItemStack stack, List<Text> lines) {
        if (!lines.isEmpty() && Registries.ITEM.getId(stack.getItem()).getNamespace().equals(Squish.MOD_ID)) {
            lines.set(0, SquishBaseItem.applySquishStyle(lines.get(0)));
        }
    }

    public static void drawBadge(Screen screen, DrawContext context) {
        if (!(screen instanceof CreativeInventoryScreen creative)) return;
        ItemGroup selectedTab = CreativeInventoryScreenAccessor.getSelectedTab();
        if (selectedTab == null || !SquishId.of("squish_group").equals(Registries.ITEM_GROUP.getId(selectedTab))) return;

        int left = ((HandledScreenAccessor) creative).getX();
        int top = ((HandledScreenAccessor) creative).getY();

        context.getMatrices().push();
        context.getMatrices().translate(left + 7, top + 4, 0);
        context.getMatrices().scale(0.35f, 0.35f, 1.0f);
        context.drawTexture(SQUISH_BADGE, 0, 0, 0, 0, 128, 32, 128, 32);
        context.getMatrices().pop();
    }
}
