package net.cozystudios.squish.util;

import net.cozystudios.squish.mixin.accessor.MobEntityAccessor;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;

public final class MobSwap {

    private MobSwap() {}

    public static void replace(MobEntity from, MobEntity to) {
        to.refreshPositionAndAngles(from.getX(), from.getY(), from.getZ(), from.getYaw(), from.getPitch());
        to.setBodyYaw(from.getBodyYaw());
        to.setHeadYaw(from.getHeadYaw());

        if (from.hasCustomName()) {
            to.setCustomName(from.getCustomName());
            to.setCustomNameVisible(from.isCustomNameVisible());
        }

        if (from.isPersistent() || from.hasCustomName()) to.setPersistent();
        if (from.isLeashed()) from.detachLeash(true, true);
        to.getWorld().spawnEntity(to);
        from.discard();
    }

    public static void dropCarried(MobEntity mob) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = mob.getEquippedStack(slot);
            if (!stack.isEmpty() && ((MobEntityAccessor) mob).squish$getDropChance(slot) > 1.0F) {
                mob.dropStack(stack.copy());
            }
        }

        if (mob instanceof EndermanEntity enderman) {
            BlockState carried = enderman.getCarriedBlock();
            if (carried != null) enderman.dropItem(carried.getBlock());
        }
    }
}
