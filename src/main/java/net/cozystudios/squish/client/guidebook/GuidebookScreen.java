package net.cozystudios.squish.client.guidebook;

import net.cozystudios.squish.client.gui.GuiCanvas;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
//? if >=1.21.9 {
/*import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
*///?}

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GuidebookScreen extends Screen {

    private static final ResourceLocation TEXTURE = SquishId.of("textures/gui/guidebook.png");
    private static final int TEXTURE_WIDTH = 512;
    private static final int TEXTURE_HEIGHT = 256;
    private static final int WIDTH = 272;
    private static final int HEIGHT = 180;
    private static final int PAGE_WIDTH = 116;
    private static final int PAGE_HEIGHT = 151;
    private static final int LEFT_PAGE = 15;
    private static final int RIGHT_PAGE = 141;
    private static final int PAGE_TOP = 18;
    private static final int TITLE = 0xFF8A0F3C;
    private static final int TEXT = 0xFF000000;
    private static final int LINK = 0xFFC2185B;
    private static final int SLOT = 0x30800040;
    private static final int SLOT_EDGE = 0x80800040;
    private static final int CONTENTS_TOP = 16;
    private static final int CONTENTS_STEP = 13;
    private static final int KEY_RIGHT = 262;
    private static final int KEY_LEFT = 263;

    private static int lastSpread;

    private final Guidebook book = Guidebook.load();
    private final List<Integer> chapters = new ArrayList<>();
    private final Map<String, LivingEntity> entities = new HashMap<>();
    private ItemStack hovered = ItemStack.EMPTY;
    private int spread;
    private int left;
    private int top;

    public GuidebookScreen() {
        super(Component.translatable("item.squish.squish_guidebook"));
        for (int i = 0; i < this.book.pages.size(); i++) {
            if (this.book.pages.get(i).chapter != null) this.chapters.add(i);
        }
        this.spread = Math.min(lastSpread, this.getLastSpread());
    }

    public static void open() {
        //? if >=26.2 {
        /*Minecraft.getInstance().gui.setScreen(new GuidebookScreen());
        *///?} else {
        Minecraft.getInstance().setScreen(new GuidebookScreen());
        //?}
    }

    @Override
    protected void init() {
        this.left = (this.width - WIDTH) / 2;
        this.top = (this.height - HEIGHT) / 2;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    //? if >=26.4 {
    /*@Override
    public void extractRenderState(GuiGraphics graphics) {
        super.extractRenderState(graphics);
        this.draw(new GuiCanvas(graphics), graphics.mouseX(), graphics.mouseY());
    }
    *///?} elif >=26.1 {
    /*@Override
    public void extractRenderState(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        this.draw(new GuiCanvas(graphics), mouseX, mouseY);
    }
    *///?} else {
    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        this.draw(new GuiCanvas(graphics), mouseX, mouseY);
    }
    //?}

    //? if >=1.21.9 {
    /*@Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        return event.button() == 0 && this.click(event.x(), event.y()) || super.mouseClicked(event, doubled);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        return this.press(event.key()) || super.keyPressed(event);
    }
    *///?} else {
    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return button == 0 && this.click(mouseX, mouseY) || super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        return this.press(key) || super.keyPressed(key, scanCode, modifiers);
    }
    //?}

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        return scrollY != 0.0 && this.turnTo(this.spread + (scrollY < 0.0 ? 1 : -1));
    }

    private boolean press(int key) {
        if (key == KEY_RIGHT) return this.turnTo(this.spread + 1);
        return key == KEY_LEFT && this.turnTo(this.spread - 1);
    }

    private boolean click(double mouseX, double mouseY) {
        if (this.spread > 0 && this.isOverArrow(mouseX, mouseY, true)) return this.turnTo(this.spread - 1);
        if (this.spread < this.getLastSpread() && this.isOverArrow(mouseX, mouseY, false)) return this.turnTo(this.spread + 1);
        if (this.spread > 0 && this.isOverHome(mouseX, mouseY)) return this.turnTo(0);
        if (this.spread == 0) {
            for (int i = 0; i < this.chapters.size(); i++) {
                if (this.isOverChapter(mouseX, mouseY, i)) return this.turnTo(this.chapters.get(i) / 2 + 1);
            }
        }
        return false;
    }

    private boolean turnTo(int spread) {
        if (spread < 0 || spread > this.getLastSpread() || spread == this.spread) return false;
        this.spread = spread;
        lastSpread = spread;
        if (Minecraft.getInstance().player != null) Minecraft.getInstance().player.playSound(SoundEvents.BOOK_PAGE_TURN, 0.6F, 1.0F);
        return true;
    }

    private int getLastSpread() {
        return (this.book.pages.size() + 1) / 2;
    }

    private boolean isOver(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;
    }

    private boolean isOverArrow(double mouseX, double mouseY, boolean back) {
        return this.isOver(mouseX, mouseY, this.left + (back ? 13 : WIDTH - 31), this.top + HEIGHT - 6, 18, 10);
    }

    private boolean isOverHome(double mouseX, double mouseY) {
        return this.isOver(mouseX, mouseY, this.left + WIDTH / 2 - 9, this.top + HEIGHT - 5, 18, 9);
    }

    private boolean isOverChapter(double mouseX, double mouseY, int chapter) {
        return this.isOver(mouseX, mouseY, this.left + RIGHT_PAGE, this.top + PAGE_TOP + CONTENTS_TOP + chapter * CONTENTS_STEP, PAGE_WIDTH, CONTENTS_STEP);
    }

    private void draw(GuiCanvas canvas, int mouseX, int mouseY) {
        this.hovered = ItemStack.EMPTY;
        this.drawTexture(canvas, this.left, this.top, 0, 0, WIDTH, HEIGHT);
        int leftPage = this.left + LEFT_PAGE;
        int rightPage = this.left + RIGHT_PAGE;
        int pageTop = this.top + PAGE_TOP;

        if (this.spread == 0) {
            this.drawIntro(canvas, leftPage, pageTop);
            this.drawContents(canvas, rightPage, pageTop, mouseX, mouseY);
        } else {
            int page = (this.spread - 1) * 2;
            this.drawPage(canvas, page, leftPage, pageTop, mouseX, mouseY);
            this.drawPage(canvas, page + 1, rightPage, pageTop, mouseX, mouseY);
            this.drawTexture(canvas, this.left + WIDTH / 2 - 9, this.top + HEIGHT - 5, this.isOverHome(mouseX, mouseY) ? 326 : 308, 0, 18, 9);
        }

        if (this.spread > 0) {
            this.drawTexture(canvas, this.left + 13, this.top + HEIGHT - 6, this.isOverArrow(mouseX, mouseY, true) ? 290 : 272, 10, 18, 10);
        }
        if (this.spread < this.getLastSpread()) {
            this.drawTexture(canvas, this.left + WIDTH - 31, this.top + HEIGHT - 6, this.isOverArrow(mouseX, mouseY, false) ? 290 : 272, 0, 18, 10);
        }
        if (!this.hovered.isEmpty()) canvas.tooltip(this.hovered, mouseX, mouseY);
    }

    private void drawIntro(GuiCanvas canvas, int x, int y) {
        canvas.centered(Component.literal(this.book.title), x + PAGE_WIDTH / 2, y, TITLE);
        canvas.centered(Component.literal(this.book.subtitle), x + PAGE_WIDTH / 2, y + 12, TEXT);
        this.drawSeparator(canvas, x, y + 25);
        canvas.paragraph(Component.literal(this.book.intro), x, y + 34, PAGE_WIDTH, PAGE_HEIGHT - 34, TEXT);
    }

    private void drawContents(GuiCanvas canvas, int x, int y, int mouseX, int mouseY) {
        this.drawTitle(canvas, Component.translatable("gui.squish.guidebook.contents"), x, y);
        for (int i = 0; i < this.chapters.size(); i++) {
            Guidebook.Page page = this.book.pages.get(this.chapters.get(i));
            int row = y + CONTENTS_TOP + i * CONTENTS_STEP;
            canvas.item(getStack(page.icon), x, row - 1);
            canvas.text(Component.literal(page.chapter), x + 20, row + 3, this.isOverChapter(mouseX, mouseY, i) ? LINK : TEXT);
        }
    }

    private void drawPage(GuiCanvas canvas, int index, int x, int y, int mouseX, int mouseY) {
        if (index >= this.book.pages.size()) return;
        Guidebook.Page page = this.book.pages.get(index);
        Component text = Component.literal(page.text);
        int start = 0;
        switch (page.type) {
            case "spotlight" -> {
                ItemStack stack = getStack(page.item);
                this.drawTitle(canvas, Component.literal(page.title), x, y);
                this.drawSlot(canvas, stack, x + PAGE_WIDTH / 2 - 8, y + 16, mouseX, mouseY);
                start = 40;
            }
            case "crafting" -> {
                this.drawRecipe(canvas, page, x, y, mouseX, mouseY);
                return;
            }
            case "entity" -> {
                this.drawTitle(canvas, Component.literal(page.title), x, y);
                this.drawTexture(canvas, x + PAGE_WIDTH / 2 - 53, y + 12, 405, 149, 106, 106);
                this.drawEntity(canvas, page, x, y + 12, mouseX, mouseY);
                start = 119;
            }
            default -> {
                if (!page.title.isEmpty()) {
                    this.drawTitle(canvas, Component.literal(page.title), x, y);
                    start = 18;
                }
            }
        }
        canvas.paragraph(text, x, y + start, PAGE_WIDTH, PAGE_HEIGHT - start, TEXT);
    }

    private void drawRecipe(GuiCanvas canvas, Guidebook.Page page, int x, int y, int mouseX, int mouseY) {
        ItemStack result = getStack(page.result);
        this.drawTitle(canvas, Component.translatable(result.getItem().getDescriptionId()), x, y);
        int grid = x + 4;
        int gridTop = y + 45;
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = slot < page.ingredients.size() ? getStack(page.ingredients.get(slot)) : ItemStack.EMPTY;
            this.drawSlot(canvas, stack, grid + slot % 3 * 19, gridTop + slot / 3 * 19, mouseX, mouseY);
        }
        canvas.text(Component.literal("→"), x + 69, gridTop + 23, TEXT);
        this.drawSlot(canvas, result, x + 89, gridTop + 19, mouseX, mouseY);
    }

    private void drawEntity(GuiCanvas canvas, Guidebook.Page page, int x, int y, int mouseX, int mouseY) {
        LivingEntity entity = this.getEntity(page.entity);
        if (entity == null) return;
        entity.tickCount = Minecraft.getInstance().player == null ? 0 : Minecraft.getInstance().player.tickCount;
        canvas.entity(entity, x + PAGE_WIDTH / 2 - 50, y + 3, 100, 100, (int) (60.0F * page.scale), mouseX, mouseY);
    }

    private void drawSlot(GuiCanvas canvas, ItemStack stack, int x, int y, int mouseX, int mouseY) {
        canvas.fill(x - 1, y - 1, 18, 18, SLOT_EDGE);
        canvas.fill(x, y, 16, 16, 0xFFFFF8E8);
        canvas.fill(x, y, 16, 16, SLOT);
        if (stack.isEmpty()) return;
        canvas.item(stack, x, y);
        if (this.isOver(mouseX, mouseY, x, y, 16, 16)) this.hovered = stack;
    }

    private void drawTitle(GuiCanvas canvas, Component title, int x, int y) {
        canvas.centered(title, x + PAGE_WIDTH / 2, y, TITLE);
        this.drawSeparator(canvas, x, y + 11);
    }

    private void drawSeparator(GuiCanvas canvas, int x, int y) {
        this.drawTexture(canvas, x + PAGE_WIDTH / 2 - 55, y, 140, 180, 110, 3);
    }

    private void drawTexture(GuiCanvas canvas, int x, int y, int u, int v, int width, int height) {
        canvas.texture(TEXTURE, x, y, u, v, width, height, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    private static ItemStack getStack(String id) {
        return id == null || id.isEmpty() ? ItemStack.EMPTY : new ItemStack(GameCompat.getItem(SquishId.parse(id)));
    }

    private LivingEntity getEntity(String id) {
        if (Minecraft.getInstance().level == null) return null;
        return this.entities.computeIfAbsent(id, key ->
                GuiCanvas.createEntity(GameCompat.getEntityType(SquishId.parse(key)), Minecraft.getInstance().level));
    }
}
