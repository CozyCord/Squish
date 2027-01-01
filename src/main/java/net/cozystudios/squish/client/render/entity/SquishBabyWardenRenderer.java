package net.cozystudios.squish.client.render.entity;

import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.model.baby.BabyWardenModel;
import net.cozystudios.squish.client.render.entity.feature.BabyWardenGlowFeatureRenderer;
import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.util.Identifier;

public class SquishBabyWardenRenderer extends MobEntityRenderer<BabyWardenEntity, BabyWardenModel> {

    private static final Identifier TEXTURE = SquishId.of("squish", "textures/entity/baby/baby_warden.png");

    public SquishBabyWardenRenderer(EntityRendererFactory.Context context) {
        super(context, new BabyWardenModel(context.getPart(SquishModelLayers.BABY_WARDEN)), 0.4f);
        this.addFeature(new BabyWardenGlowFeatureRenderer(this));
    }

    @Override
    public Identifier getTexture(BabyWardenEntity entity) {
        return TEXTURE;
    }
}
