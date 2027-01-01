package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyDonkeyModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.cozystudios.squish.client.render.layer.BabyChests;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;

public class BabyChestLayer<T extends AbstractChestedHorse> extends SquishLayer<T, BabyDonkeyModel<T>> {
    private final ModelPart chests = BabyChests.create();
    private final RenderType type;

    public BabyChestLayer(SquishMobRenderer<T, BabyDonkeyModel<T>> renderer, String texture) {
        super(renderer);
        this.type = SquishRenderTypes.cutout(SquishId.of("minecraft", "textures/entity/horse/" + texture + ".png"));
    }

    @Override
    protected void draw(T entity, RenderCanvas<T> canvas) {
        if (!entity.hasChest() || entity.isInvisible()) return;
        canvas.matrices.pushPose();
        this.getParentModel().getBody().translateAndRotate(canvas.matrices);
        canvas.part(this.chests, this.type);
        canvas.matrices.popPose();
    }
}
