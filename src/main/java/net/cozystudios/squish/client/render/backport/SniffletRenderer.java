package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.SniffletModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.passive.SnifferEntity;

public class SniffletRenderer extends BabyMobRenderer<SnifferEntity, SniffletModel> {

    public SniffletRenderer(EntityRendererFactory.Context context, SniffletModel model, float shadow) {
        super(context, model, shadow, "sniffer/snifflet");
    }

}
