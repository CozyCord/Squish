package net.cozystudios.squish.client.render.backport;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class BabyArmor {
    public static final List<EquipmentSlot> SLOTS = List.of(EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.HEAD);

    private BabyArmor() {}

    public static boolean hasModel(MobEntity mob) {
        for (EquipmentSlot slot : SLOTS) {
            ItemStack stack = mob.getEquippedStack(slot);
            Identifier material = getMaterial(stack, slot);
            if (material != null && !stack.isOf(Items.ELYTRA) && BackportTextures.armor(material) == null) return false;
        }
        return true;
    }

    @Nullable
    public static Identifier getMaterial(ItemStack stack, EquipmentSlot slot) {
        if (!(stack.getItem() instanceof ArmorItem armor) || armor.getSlotType() != slot) return null;
        Identifier item = Registries.ITEM.getId(armor);
        return item.getNamespace().equals(Identifier.DEFAULT_NAMESPACE) ? new Identifier(armor.getMaterial().getName()) : item;
    }
}
