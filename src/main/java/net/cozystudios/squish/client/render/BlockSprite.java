package net.cozystudios.squish.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.level.block.state.BlockState;
//? if <26.1 {
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
//?}
//? if <26.2 {
import net.minecraft.client.renderer.MultiBufferSource;
//?}
//? if >=1.21.9 {
/*import net.minecraft.client.renderer.SubmitNodeCollector;
*///?}
//? if >=26.1 {
/*import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
*///?}

public final class BlockSprite {

    private final BlockState block;
    //? if >=26.1 {
    /*private static final BlockDisplayContext CONTEXT = BlockDisplayContext.create();
    private final BlockModelResolver models;
    *///?} elif <1.21.9 {
    private final BlockRenderDispatcher renderer;
    //?}

    public BlockSprite(EntityRendererProvider.Context context, BlockState block) {
        this.block = block;
        //? if >=26.1 {
        /*this.models = context.getBlockModelResolver();
        *///?} elif <1.21.9 {
        this.renderer = context.getBlockRenderDispatcher();
        //?}
    }

    //? if >=26.1 {
    /*public void draw(PoseStack matrices, SubmitNodeCollector collector, int light, int overlay, int outline) {
        BlockModelRenderState state = new BlockModelRenderState();
        this.models.update(state, this.block, CONTEXT);
        state.submit(matrices, collector, light, overlay, outline);
    }
    *///?} elif >=1.21.9 {
    /*public void draw(PoseStack matrices, SubmitNodeCollector collector, int light, int overlay, int outline) {
        collector.submitBlock(matrices, this.block, light, overlay, outline);
    }
    *///?} else {
    public void draw(PoseStack matrices, MultiBufferSource buffers, int light, int overlay) {
        this.renderer.renderSingleBlock(this.block, matrices, buffers, light, overlay);
    }
    //?}
}
