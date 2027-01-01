package net.cozystudios.squish.event;

import net.cozystudios.squish.registry.item.SquishItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class EntityInteractHandler {
    public static boolean handleInteraction(PlayerEntity player, Hand hand, Entity entity) {
        if (player.isSpectator()) return false;

        ItemStack stack = player.getStackInHand(hand);

        if (!stack.isOf(SquishItems.SQUISH_CANDY) && !stack.isOf(SquishItems.BITTER_CANDY)) {
            return false;
        }

        Entity target = entity instanceof EnderDragonPart part ? part.owner : entity;
        if (!(target instanceof LivingEntity living)) {
            return false;
        }

        if (player.isSneaking()) {
            stack.useOnEntity(player, living, hand);
            return true;
        }
        return false;
    }
}
