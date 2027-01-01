//? if >=26.1 {
/*package net.cozystudios.squish.mixin.dandelion;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//? if >=26.1 {
/^import net.minecraft.references.BlockIds;
^///?}
//? if >=26.2 {
/^import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
^///?}

import java.util.function.Function;

@Mixin(Blocks.class)
public abstract class BlocksMixin {
    //? if >=26.2 {
    /^@Inject(method = "register(Lnet/minecraft/references/BlockItemId;Ljava/util/function/Function;Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)Lnet/minecraft/world/level/block/Block;", at = @At("HEAD"), cancellable = true)
    private static void squish$skipFlower(BlockItemId id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, CallbackInfoReturnable<Block> cir) {
        if (id == BlockItemIds.GOLDEN_DANDELION) cir.setReturnValue(Blocks.DANDELION);
    }

    @Inject(method = "register(Lnet/minecraft/resources/ResourceKey;Ljava/util/function/Function;Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)Lnet/minecraft/world/level/block/Block;", at = @At("HEAD"), cancellable = true)
    private static void squish$skipPot(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, CallbackInfoReturnable<Block> cir) {
        if (id == BlockIds.POTTED_GOLDEN_DANDELION) cir.setReturnValue(Blocks.POTTED_DANDELION);
    }
    ^///?} else {
    @Inject(method = "register(Ljava/lang/String;Ljava/util/function/Function;Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)Lnet/minecraft/world/level/block/Block;", at = @At("HEAD"), cancellable = true)
    private static void squish$skipFlower(String id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties, CallbackInfoReturnable<Block> cir) {
        if (id.equals("golden_dandelion")) cir.setReturnValue(Blocks.DANDELION);
        if (id.equals("potted_golden_dandelion")) cir.setReturnValue(Blocks.POTTED_DANDELION);
    }
    //?}
}
*///?}
