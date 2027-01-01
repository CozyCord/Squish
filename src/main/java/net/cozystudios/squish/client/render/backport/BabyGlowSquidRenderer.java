package net.cozystudios.squish.client.render.backport;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.passive.GlowSquidEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class BabyGlowSquidRenderer extends BabySquidRenderer<GlowSquidEntity> {

    public BabyGlowSquidRenderer(EntityRendererFactory.Context context, float shadow) {
        super(context, shadow, "squid/glow_squid_baby");
    }

    @Override
    protected int getBlockLight(GlowSquidEntity squid, BlockPos pos) {
        float darkness = squid.getDarkTicksRemaining() / 10.0F;
        int glow = (int) (15.0F * MathHelper.clamp(1.0F - darkness, 0.0F, 1.0F));
        return glow == 15 ? 15 : Math.max(glow, super.getBlockLight(squid, pos));
    }
}
