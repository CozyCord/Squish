package net.cozystudios.squish.client.animation.backport;

import static net.cozystudios.squish.client.animation.backport.BabyAnimation.curve;
import static net.cozystudios.squish.client.animation.backport.BabyAnimation.line;

public final class BabyFoxAnimations {

    public static final BabyAnimation WALK = BabyAnimation.looped(0.5F)
            .move("head", line(0.0F, 0.0F, -1.025F, 0.0F))
            .turn("right_hind_leg", curve(0.0F, -35.0F, 0.0F, 0.0F), line(0.25F, 35.0F, 0.0F, 0.0F), curve(0.5F, -35.0F, 0.0F, 0.0F))
            .move("right_hind_leg", line(0.0F, 0.05F, 0.6F, -0.02F), line(0.25F, 0.05F, 0.6F, -0.02F), line(0.5F, 0.05F, 0.6F, -0.02F))
            .grow("right_hind_leg", line(0.0F, 1.0F, 1.15F, 1.0F))
            .turn("left_hind_leg", curve(0.0F, 35.0F, 0.0F, 0.0F), line(0.25F, -35.0F, 0.0F, 0.0F), curve(0.5F, 35.0F, 0.0F, 0.0F))
            .move("left_hind_leg", line(0.0F, -0.05F, 0.6F, -0.02F), line(0.25F, -0.05F, 0.6F, -0.02F), line(0.5F, -0.05F, 0.6F, -0.02F))
            .grow("left_hind_leg", line(0.0F, 1.0F, 1.15F, 1.0F))
            .turn("right_front_leg", curve(0.0F, 35.0F, 0.0F, 0.0F), line(0.25F, -35.0F, 0.0F, 0.0F), curve(0.5F, 35.0F, 0.0F, 0.0F))
            .move("right_front_leg", line(0.0F, 0.05F, 0.6F, -0.4F))
            .grow("right_front_leg", line(0.0F, 1.0F, 1.15F, 1.0F))
            .turn("left_front_leg", curve(0.0F, -35.0F, 0.0F, 0.0F), line(0.25F, 35.0F, 0.0F, 0.0F), curve(0.5F, -35.0F, 0.0F, 0.0F))
            .move("left_front_leg", line(0.0F, -0.05F, 0.6F, -0.4F))
            .grow("left_front_leg", line(0.0F, 1.0F, 1.15F, 1.0F))
            .turn("tail", curve(0.0F, -2.5F, 0.0F, 0.0F))
            .move("tail", curve(0.0F, 0.0F, -0.05F, 0.0F));

    private BabyFoxAnimations() {}
}
