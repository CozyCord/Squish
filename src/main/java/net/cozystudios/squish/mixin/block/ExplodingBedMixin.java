package net.cozystudios.squish.mixin.block;

import net.cozystudios.squish.event.BossRewardHandler;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({BedBlock.class, RespawnAnchorBlock.class})
public abstract class ExplodingBedMixin {

    @Inject(method = "onUse", at = @At("HEAD"))
    private void squish$startBedBlast(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                                      BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
        if (!world.isClient) BossRewardHandler.setBedBomber(player);
    }

    @Inject(method = "onUse", at = @At("RETURN"))
    private void squish$endBedBlast(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
                                    BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
        if (!world.isClient) BossRewardHandler.setBedBomber(null);
    }
}
