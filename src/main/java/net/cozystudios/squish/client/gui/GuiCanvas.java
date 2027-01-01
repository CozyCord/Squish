package net.cozystudios.squish.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.5 {
/*import net.minecraft.client.renderer.RenderPipelines;
*///?}
//? if >=26.4 {
/*import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.client.gui.GuiPipeline;
*///?}

import java.util.List;

public final class GuiCanvas {

    private static final int PREVIEW_ID = -1;

    public final GuiGraphics graphics;
    private final Font font = Minecraft.getInstance().font;

    public GuiCanvas(GuiGraphics graphics) {
        this.graphics = graphics;
    }

    public void texture(ResourceLocation texture, int x, int y, int u, int v, int width, int height, int textureWidth, int textureHeight) {
        this.scaled(texture, x, y, width, height, u, v, width, height, textureWidth, textureHeight);
    }

    public void scaled(ResourceLocation texture, int x, int y, int width, int height, int u, int v,
                       int regionWidth, int regionHeight, int textureWidth, int textureHeight) {
        //? if >=26.4 {
        /*this.graphics.blit(GuiPipeline.TEXTURED, texture, x, y, u, v, width, height, regionWidth, regionHeight, textureWidth, textureHeight);
        *///?} elif >=1.21.6 {
        /*this.graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, u, v, width, height, regionWidth, regionHeight, textureWidth, textureHeight);
        *///?} elif >=1.21.2 {
        /*this.graphics.blit(RenderType::guiTextured, texture, x, y, u, v, width, height, regionWidth, regionHeight, textureWidth, textureHeight);
        *///?} else {
        RenderSystem.enableBlend();
        this.graphics.blit(texture, x, y, width, height, u, v, regionWidth, regionHeight, textureWidth, textureHeight);
        RenderSystem.disableBlend();
        //?}
    }

    public void text(FormattedCharSequence text, int x, int y, int color) {
        //? if >=26.1 {
        /*this.graphics.text(this.font, text, x, y, color, false);
        *///?} else {
        this.graphics.drawString(this.font, text, x, y, color, false);
        //?}
    }

    public void text(Component text, int x, int y, int color) {
        this.text(text.getVisualOrderText(), x, y, color);
    }

    public void centered(Component text, int x, int y, int color) {
        this.text(text, x - this.font.width(text) / 2, y, color);
    }

    public void paragraph(Component text, int x, int y, int width, int height, int color) {
        float scale = 1.0F;
        List<FormattedCharSequence> lines = this.font.split(text, width);
        while (lines.size() * this.font.lineHeight * scale > height && scale > 0.5F) {
            scale -= 0.05F;
            lines = this.font.split(text, (int) (width / scale));
        }

        this.push(x, y, scale);
        for (int i = 0; i < lines.size(); i++) {
            this.text(lines.get(i), 0, i * this.font.lineHeight, color);
        }
        this.pop();
    }

    public void fill(int x, int y, int width, int height, int color) {
        this.graphics.fill(x, y, x + width, y + height, color);
    }

    @Nullable
    public static LivingEntity createEntity(EntityType<?> type, Level world) {
        if (!(GameCompat.create(type, world) instanceof LivingEntity entity)) return null;
        entity.setId(PREVIEW_ID);
        return entity;
    }

    public void entity(LivingEntity entity, int x, int y, int width, int height, int size, double mouseX, double mouseY) {
        //? if >=1.21.6 {
        /*int left = (int) this.graphics.pose().m20();
        int top = (int) this.graphics.pose().m21();
        *///?} else {
        int left = (int) this.graphics.pose().last().pose().m30();
        int top = (int) this.graphics.pose().last().pose().m31();
        //?}
        int x0 = x + left;
        int y0 = y + top;
        this.push(-left, -top, 1.0F);
        //? if >=26.4 {
        /*EntityPortraitWidget.extractEntityInInventoryFollowsMouse(this.graphics, x0, y0, x0 + width, y0 + height, size, 0.0F, entity);
        *///?} elif >=26.1 {
        /*InventoryScreen.extractEntityInInventoryFollowsMouse(this.graphics, x0, y0, x0 + width, y0 + height, size, 0.0F, (float) mouseX + left, (float) mouseY + top, entity);
        *///?} else {
        InventoryScreen.renderEntityInInventoryFollowsMouse(this.graphics, x0, y0, x0 + width, y0 + height, size, 0.0F, (float) mouseX + left, (float) mouseY + top, entity);
        //?}
        this.pop();
    }

    private void push(float x, float y, float scale) {
        //? if >=1.21.6 {
        /*this.graphics.pose().pushMatrix();
        this.graphics.pose().translate(x, y);
        this.graphics.pose().scale(scale, scale);
        *///?} else {
        this.graphics.pose().pushPose();
        this.graphics.pose().translate(x, y, 0.0F);
        this.graphics.pose().scale(scale, scale, 1.0F);
        //?}
    }

    private void pop() {
        //? if >=1.21.6 {
        /*this.graphics.pose().popMatrix();
        *///?} else {
        this.graphics.pose().popPose();
        //?}
    }

    public void item(ItemStack stack, int x, int y) {
        //? if >=26.1 {
        /*this.graphics.fakeItem(stack, x, y);
        *///?} else {
        this.graphics.renderFakeItem(stack, x, y);
        //?}
    }

    public void tooltip(ItemStack stack, int mouseX, int mouseY) {
        //? if >=1.21.6 {
        /*this.graphics.setTooltipForNextFrame(this.font, stack, mouseX, mouseY);
        *///?} else {
        this.graphics.renderTooltip(this.font, stack, mouseX, mouseY);
        //?}
    }
}
