package net.cozystudios.squish.mixin.accessor;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
//? if >=1.21.5 {
/*import org.spongepowered.asm.mixin.gen.Accessor;
*///?} else {
import org.spongepowered.asm.mixin.gen.Invoker;
//?}
//? if >=1.21.5 {
/*import net.minecraft.world.entity.DropChances;
*///?}

@Mixin(Mob.class)
public interface MobEntityAccessor {
    //? if >=1.21.5 {
    /*@Accessor("dropChances")
    DropChances squish$getDropChances();
    *///?} else {
    @Invoker("getEquipmentDropChance")
    float squish$getDropChance(EquipmentSlot slot);
    //?}
}
