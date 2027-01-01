//? if >=26.3 {
/*package net.cozystudios.squish.mixin.block;

import net.cozystudios.squish.event.BossRewardHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BedBlock.class)
public abstract class BedBlastMixin {
    @Inject(method = "destroyOnUse", at = @At("HEAD"))
    private void squish$startBedBlast(BlockState state, Level world, BlockPos pos, Player player, CallbackInfoReturnable<InteractionResult> cir) {
        if (!world.isClientSide()) BossRewardHandler.setBedBomber(player);
    }

    @Inject(method = "destroyOnUse", at = @At("RETURN"))
    private void squish$endBedBlast(BlockState state, Level world, BlockPos pos, Player player, CallbackInfoReturnable<InteractionResult> cir) {
        if (!world.isClientSide()) BossRewardHandler.setBedBomber(null);
    }
}
*///?}
