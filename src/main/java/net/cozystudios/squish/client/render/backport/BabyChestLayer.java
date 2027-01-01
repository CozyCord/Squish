package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyDonkeyModel;
import net.cozystudios.squish.client.render.RenderCanvas;
import net.cozystudios.squish.client.render.SquishMobRenderer;
import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.cozystudios.squish.client.render.layer.BabyChests;
import net.cozystudios.squish.client.render.layer.SquishLayer;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.passive.AbstractDonkeyEntity;

public class BabyChestLayer<T extends AbstractDonkeyEntity> extends SquishLayer<T, BabyDonkeyModel<T>> {
    private final ModelPart chests = BabyChests.create();
    private final RenderLayer type;

    public BabyChestLayer(SquishMobRenderer<T, BabyDonkeyModel<T>> renderer, String texture) {
        super(renderer);
        this.type = SquishRenderLayers.cutout(SquishId.of("minecraft", "textures/entity/horse/" + texture + ".png"));
    }

    @Override
    protected void draw(T entity, RenderCanvas<T> canvas) {
        if (!entity.hasChest() || entity.isInvisible()) return;
        canvas.matrices.push();
        this.getContextModel().getBody().rotate(canvas.matrices);
        canvas.part(this.chests, this.type);
        canvas.matrices.pop();
    }
}
