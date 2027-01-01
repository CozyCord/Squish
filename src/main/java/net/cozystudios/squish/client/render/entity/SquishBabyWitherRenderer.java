package net.cozystudios.squish.client.render.entity;

import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.model.baby.BabyWitherModel;
import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class SquishBabyWitherRenderer extends FlyingCompanionRenderer<BabyWitherEntity, BabyWitherModel> {

    public static final Identifier TEXTURE = SquishId.of("textures/entity/baby/baby_wither.png");
    public static final RenderLayer EYES = RenderLayer.getEyes(SquishId.of("textures/entity/baby/baby_wither_glow.png"));

    public SquishBabyWitherRenderer(EntityRendererFactory.Context context) {
        super(context, new BabyWitherModel(context.getPart(SquishModelLayers.BABY_WITHER)), TEXTURE, EYES, 0.6);
    }
}
