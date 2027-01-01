package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.SniffletModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.phys.AABB;

public class SniffletRenderer extends BabyMobRenderer<Sniffer, SniffletModel> {

    public SniffletRenderer(EntityRendererProvider.Context context, SniffletModel model, float shadow) {
        super(context, model, shadow, "sniffer/snifflet");
    }

    //? if >=1.21.2 {
    /*@Override
    protected AABB getBoundingBoxForCulling(Sniffer sniffer) {
        return super.getBoundingBoxForCulling(sniffer).inflate(0.6F);
    }
    *///?}
}
