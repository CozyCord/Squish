package net.cozystudios.squish.mixin.client;

import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
//? if <=1.20.4 {
import net.cozystudios.squish.Squish;
import net.cozystudios.squish.registry.item.SquishBaseItem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
//?}

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {

    //? if <=1.20.4 {
    @ModifyArg(
            //? if fabric {
            method = "renderHeldItemTooltip",
            //?} else {
            /*method = "renderSelectedItemName",
            remap = false,
            *///?}
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;III)I"
            ),
            index = 1
    )
    private Text squish$styleHotbarItemName(Text original) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null || player.getMainHandStack().hasCustomName()) return original;

        String namespace = Registries.ITEM.getId(player.getMainHandStack().getItem()).getNamespace();
        return namespace.equals(Squish.MOD_ID) ? SquishBaseItem.applySquishStyle(original) : original;
    }
    //?}
}
