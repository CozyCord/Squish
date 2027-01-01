package net.cozystudios.squish.event;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class EntityInteractHandler {
    public static boolean handleInteraction(Player player, InteractionHand hand, Entity entity) {
        if (player.isSpectator()) return false;

        ItemStack stack = player.getItemInHand(hand);

        if (!stack.is(SquishItems.SQUISH_CANDY) && !stack.is(SquishItems.BITTER_CANDY)) {
            return false;
        }

        Entity target = entity instanceof EnderDragonPart part ? part.parentMob : entity;
        if (!(target instanceof LivingEntity living)) {
            return false;
        }

        if (player.isShiftKeyDown()) {
            stack.interactLivingEntity(player, living, hand);
            return true;
        }
        return false;
    }
}
