package net.cozystudios.squish.client.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.cozystudios.squish.client.model.baby.BabyIronGolemModel;
import net.cozystudios.squish.client.render.BlockSprite;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.registry.entity.BabyIronGolemEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.level.block.Blocks;

public class PoppyLayer extends SquishLayer<BabyIronGolemEntity, BabyIronGolemModel> {

    private static final float SCALE = 0.45F;

    private final BlockSprite poppy;

    public PoppyLayer(SquishMobRenderer<BabyIronGolemEntity, BabyIronGolemModel> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.poppy = new BlockSprite(context, Blocks.POPPY.defaultBlockState());
    }

    @Override
    protected void draw(BabyIronGolemEntity entity, RenderCanvas<BabyIronGolemEntity> canvas) {
        PoseStack matrices = canvas.matrices;
        matrices.pushPose();
        BabyIronGolemModel model = this.getParentModel();
        model.root().translateAndRotate(matrices);
        model.getHead().translateAndRotate(matrices);
        model.getPoppyAnchor().translateAndRotate(matrices);
        RenderCanvas.turn(matrices, Axis.XP, 180.0F);
        matrices.scale(SCALE, SCALE, SCALE);
        canvas.block(this.poppy);
        matrices.popPose();
    }
}
