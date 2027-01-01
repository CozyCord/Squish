package net.cozystudios.squish.mixin.block;

import net.cozystudios.squish.event.BossRewardHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({
        //? if <26.3
        BedBlock.class,
        RespawnAnchorBlock.class
})
public abstract class ExplodingBedMixin {
    @Inject(method = "useWithoutItem", at = @At("HEAD"))
    private void squish$startBedBlast(BlockState state, Level world, BlockPos pos, Player player,
                                      BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        if (!world.isClientSide()) BossRewardHandler.setBedBomber(player);
    }

    @Inject(method = "useWithoutItem", at = @At("RETURN"))
    private void squish$endBedBlast(BlockState state, Level world, BlockPos pos, Player player,
                                    BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        if (!world.isClientSide()) BossRewardHandler.setBedBomber(null);
    }
}
