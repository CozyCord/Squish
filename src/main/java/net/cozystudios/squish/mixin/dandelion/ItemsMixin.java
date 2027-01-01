//? if >=26.1 {
/*package net.cozystudios.squish.mixin.dandelion;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=26.2 {
/^import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
^///?}

@Mixin(Items.class)
public abstract class ItemsMixin {
    //? if >=26.2 {
    /^@Inject(method = "registerBlock(Lnet/minecraft/references/BlockItemId;Lnet/minecraft/world/level/block/Block;)Lnet/minecraft/world/item/Item;", at = @At("HEAD"), cancellable = true)
    private static void squish$skipFlower(BlockItemId id, Block block, CallbackInfoReturnable<Item> cir) {
        if (id == BlockItemIds.GOLDEN_DANDELION) cir.setReturnValue(Items.DANDELION);
    }
    ^///?} else {
    @Inject(method = "registerBlock(Lnet/minecraft/world/level/block/Block;)Lnet/minecraft/world/item/Item;", at = @At("HEAD"), cancellable = true)
    private static void squish$skipFlower(Block block, CallbackInfoReturnable<Item> cir) {
        if (block == Blocks.DANDELION && Items.DANDELION != null) cir.setReturnValue(Items.DANDELION);
    }
    //?}
}
*///?}
