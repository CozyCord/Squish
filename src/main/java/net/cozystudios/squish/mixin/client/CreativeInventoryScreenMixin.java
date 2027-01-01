package net.cozystudios.squish.mixin.client;

import net.cozystudios.squish.client.gui.GuiCanvas;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeInventoryScreenMixin extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu> {
    @Unique
    private static final ResourceLocation SQUISH_GROUP = SquishId.of("squish_group");
    @Unique
    private static final ResourceLocation SQUISH_GUI = SquishId.of("textures/gui/squish_creative.png");
    @Unique
    private static final ResourceLocation SQUISH_BADGE = SquishId.of("textures/gui/tooltip_badges/squish_badge.png");

    @Shadow
    private static CreativeModeTab selectedTab;

    protected CreativeInventoryScreenMixin(CreativeModeInventoryScreen.ItemPickerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Unique
    private static boolean squish$isSelected() {
        return selectedTab != null && SQUISH_GROUP.equals(BuiltInRegistries.CREATIVE_MODE_TAB.getKey(selectedTab));
    }

    //? if >=26.4 {
    /*@Inject(method = "extractBackground", at = @At("TAIL"))
    private void squish$drawBackground(GuiGraphics graphics, CallbackInfo ci) {
    *///?} elif >=26.1 {
    /*@Inject(method = "extractBackground", at = @At("TAIL"))
    private void squish$drawBackground(GuiGraphics graphics, int mouseX, int mouseY, float delta, CallbackInfo ci) {
    *///?} else {
    @Inject(method = "renderBg", at = @At("TAIL"))
    private void squish$drawBackground(GuiGraphics graphics, float delta, int mouseX, int mouseY, CallbackInfo ci) {
    //?}
        if (!squish$isSelected()) return;
        new GuiCanvas(graphics).texture(SQUISH_GUI, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
    }

    //? if >=26.4 {
    /*@Inject(method = "extractLabels", at = @At("TAIL"))
    private void squish$drawBadge(GuiGraphics graphics, CallbackInfo ci) {
    *///?} elif >=26.1 {
    /*@Inject(method = "extractLabels", at = @At("TAIL"))
    private void squish$drawBadge(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
    *///?} else {
    @Inject(method = "renderLabels", at = @At("TAIL"))
    private void squish$drawBadge(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
    //?}
        if (squish$isSelected()) new GuiCanvas(graphics).scaled(SQUISH_BADGE, 7, 4, 45, 11, 0, 0, 64, 17, 64, 17);
    }
}
