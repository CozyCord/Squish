package net.cozystudios.squish.util;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public final class MobSwap {

    private MobSwap() {}

    public static void replace(Mob from, Mob to) {
        GameCompat.place(to, from.getX(), from.getY(), from.getZ(), from.getYRot(), from.getXRot());
        to.setYBodyRot(from.getVisualRotationYInDegrees());
        to.setYHeadRot(from.getYHeadRot());

        if (from.hasCustomName()) {
            to.setCustomName(from.getCustomName());
            to.setCustomNameVisible(from.isCustomNameVisible());
        }

        if (from.isPersistenceRequired() || from.hasCustomName()) to.setPersistenceRequired();
        if (from.isLeashed()) GameCompat.dropLead(from);
        to.level().addFreshEntity(to);
        from.discard();
    }

    public static void dropCarried(Mob mob) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = mob.getItemBySlot(slot);
            if (!stack.isEmpty() && GameCompat.getDropChance(mob, slot) > 1.0F) {
                GameCompat.drop(mob, stack.copy(), 0.0F);
            }
        }

        if (mob instanceof EnderMan enderman) {
            BlockState carried = enderman.getCarriedBlock();
            if (carried != null) GameCompat.drop(enderman, new ItemStack(carried.getBlock()), 0.0F);
        }
    }
}
