package net.cozystudios.squish.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class GuiCanvas {

    private static final int PREVIEW_ID = -1;

    private final DrawContext context;
    private final TextRenderer font = MinecraftClient.getInstance().textRenderer;

    public GuiCanvas(DrawContext context) {
        this.context = context;
    }

    public void texture(Identifier texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        RenderSystem.enableBlend();
        this.context.drawTexture(texture, x, y, u, v, width, height, textureWidth, textureHeight);
        RenderSystem.disableBlend();
    }

    public void text(OrderedText text, int x, int y, int color) {
        this.context.drawText(this.font, text, x, y, color, false);
    }

    public void text(Text text, int x, int y, int color) {
        this.text(text.asOrderedText(), x, y, color);
    }

    public void centered(Text text, int x, int y, int color) {
        this.text(text, x - this.font.getWidth(text) / 2, y, color);
    }

    public void paragraph(Text text, int x, int y, int width, int height, int color) {
        float scale = 1.0F;
        List<OrderedText> lines = this.font.wrapLines(text, width);
        while (lines.size() * this.font.fontHeight * scale > height && scale > 0.5F) {
            scale -= 0.05F;
            lines = this.font.wrapLines(text, (int) (width / scale));
        }

        this.context.getMatrices().push();
        this.context.getMatrices().translate(x, y, 0.0F);
        this.context.getMatrices().scale(scale, scale, 1.0F);
        for (int i = 0; i < lines.size(); i++) {
            this.text(lines.get(i), 0, i * this.font.fontHeight, color);
        }
        this.context.getMatrices().pop();
    }

    public void fill(int x, int y, int width, int height, int color) {
        this.context.fill(x, y, x + width, y + height, color);
    }

    @Nullable
    public static LivingEntity createEntity(EntityType<?> type, World world) {
        if (!(type.create(world) instanceof LivingEntity entity)) return null;
        entity.setId(PREVIEW_ID);
        return entity;
    }

    public void entity(LivingEntity entity, int x, int y, int width, int height, int size, double mouseX, double mouseY) {
        int centerX = x + width / 2;
        int centerY = y + height / 2;
        this.context.enableScissor(x, y, x + width, y + height);
        InventoryScreen.drawEntity(this.context, centerX, centerY + (int) (entity.getHeight() / 2.0F * size), size,
                (float) (centerX - mouseX), (float) (centerY - mouseY), entity);
        this.context.disableScissor();
    }

    public void item(ItemStack stack, int x, int y) {
        this.context.drawItemWithoutEntity(stack, x, y);
    }

    public void tooltip(ItemStack stack, int mouseX, int mouseY) {
        this.context.drawItemTooltip(this.font, stack, mouseX, mouseY);
    }
}
