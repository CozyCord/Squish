package net.cozystudios.squish.client.render.backport;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;
//? if <1.21.2 {
import net.minecraft.world.item.ArmorItem;
//?}
//? if >=1.21.2 {
/*import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.equipment.Equippable;
*///?}

import java.util.List;

public final class BabyArmor {
    public static final List<EquipmentSlot> SLOTS = List.of(EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.HEAD);

    private BabyArmor() {}

    public static boolean hasModel(Mob mob) {
        for (EquipmentSlot slot : SLOTS) {
            ItemStack stack = mob.getItemBySlot(slot);
            ResourceLocation material = getMaterial(stack, slot);
            if (material != null && !stack.is(Items.ELYTRA) && BackportTextures.armor(material) == null) return false;
        }
        return true;
    }

    @Nullable
    public static ResourceLocation getMaterial(ItemStack stack, EquipmentSlot slot) {
        //? if >=1.21.2 {
        /*Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
        if (equippable == null || equippable.slot() != slot) return null;
        *///?}
        //? if >=1.21.11 {
        /*return equippable.assetId().map(ResourceKey::identifier).orElse(null);
        *///?} elif >=1.21.4 {
        /*return equippable.assetId().map(ResourceKey::location).orElse(null);
        *///?} elif >=1.21.2 {
        /*return equippable.model().orElse(null);
        *///?} else {
        if (!(stack.getItem() instanceof ArmorItem armor) || armor.getEquipmentSlot() != slot) return null;
        return armor.getMaterial().unwrapKey().map(ResourceKey::location).orElse(null);
        //?}
    }
}
