package net.cozystudios.squish.client.render.backport;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.GlowSquid;

public class BabyGlowSquidRenderer extends BabySquidRenderer<GlowSquid> {

    public BabyGlowSquidRenderer(EntityRendererProvider.Context context, float shadow) {
        super(context, shadow, "squid/glow_squid_baby");
    }

    @Override
    protected int getBlockLightLevel(GlowSquid squid, BlockPos pos) {
        float darkness = squid.getDarkTicksRemaining() / 10.0F;
        int glow = (int) (15.0F * Mth.clamp(1.0F - darkness, 0.0F, 1.0F));
        return glow == 15 ? 15 : Math.max(glow, super.getBlockLightLevel(squid, pos));
    }
}
