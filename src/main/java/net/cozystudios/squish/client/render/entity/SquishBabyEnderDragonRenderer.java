package net.cozystudios.squish.client.render.entity;

import net.cozystudios.squish.client.model.SquishModelLayers;
import net.cozystudios.squish.client.model.baby.BabyEnderDragonModel;
import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;

public class SquishBabyEnderDragonRenderer extends FlyingCompanionRenderer<BabyEnderDragonEntity, BabyEnderDragonModel> {

    public static final Identifier TEXTURE = SquishId.of("textures/entity/baby/baby_ender_dragon.png");
    public static final RenderLayer EYES = RenderLayer.getEyes(SquishId.of("textures/entity/baby/baby_ender_dragon_glow.png"));

    public SquishBabyEnderDragonRenderer(EntityRendererFactory.Context context) {
        super(context, new BabyEnderDragonModel(context.getPart(SquishModelLayers.BABY_ENDER_DRAGON)), TEXTURE, EYES, 0.45);
    }
}
