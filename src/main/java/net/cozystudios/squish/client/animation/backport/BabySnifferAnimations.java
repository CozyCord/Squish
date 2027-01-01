package net.cozystudios.squish.client.animation.backport;

import static net.cozystudios.squish.client.animation.backport.BabyAnimation.curve;
import static net.cozystudios.squish.client.animation.backport.BabyAnimation.line;

public final class BabySnifferAnimations {

    public static final BabyAnimation WALK = BabyAnimation.looped(2.0F)
            .turn("right_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5833F, 35.0F, 0.0F, 0.0F), line(1.0F, -35.0F, 0.0F, 0.0F), line(1.1667F, 0.0F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .move("right_front_leg", line(0.0F, 0.0F, 0.0F, 3.0F), line(0.75F, 0.0F, 4.0F, -1.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.1667F, 0.0F, 0.0F, -1.0F), line(2.0F, 0.0F, 0.0F, 3.0F))
            .turn("right_mid_leg", line(0.0F, -7.0F, 0.0F, 0.0F), line(0.1667F, -35.0F, 0.0F, 0.0F), line(0.3333F, 0.0F, 0.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.1667F, 0.0F, 0.0F, 0.0F), line(1.75F, 35.0F, 0.0F, 0.0F), line(2.0F, -7.0F, 0.0F, 0.0F))
            .move("right_mid_leg", line(0.0F, 0.0F, 2.67F, -0.67F), line(0.1667F, 0.0F, 0.0F, 0.0F), line(0.3333F, 0.0F, 0.0F, -2.0F), line(1.0F, 0.0F, 0.0F, 2.0F), line(1.1667F, 0.0F, 0.0F, 3.0F), line(1.9167F, 0.0F, 4.0F, -1.0F), line(2.0F, 0.0F, 2.67F, -0.67F))
            .turn("right_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5833F, 0.0F, 0.0F, 0.0F), line(1.0F, 25.0F, 0.0F, 0.0F), line(1.1667F, 35.0F, 0.0F, 0.0F), line(1.5833F, -35.0F, 0.0F, 0.0F), line(1.75F, 0.0F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .move("right_hind_leg", line(0.0F, 0.0F, 0.0F, -0.5F), line(0.5833F, 0.0F, 0.0F, 2.0F), line(1.0F, 0.0F, 2.22F, 0.78F), line(1.3333F, 0.0F, 4.0F, -1.0F), line(1.5833F, 0.0F, 0.0F, 0.0F), line(1.75F, 0.0F, 0.0F, -2.0F), line(2.0F, 0.0F, 0.0F, -0.5F))
            .turn("left_front_leg", line(0.0F, -35.0F, 0.0F, 0.0F), line(0.1667F, 0.0F, 0.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.5833F, 35.0F, 0.0F, 0.0F), line(2.0F, -35.0F, 0.0F, 0.0F))
            .move("left_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.1667F, 0.0F, 0.0F, -1.0F), line(1.0F, 0.0F, 0.0F, 3.0F), line(1.75F, 0.0F, 4.0F, -1.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .turn("left_mid_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.1667F, 0.0F, 0.0F, 0.0F), line(0.75F, 35.0F, 0.0F, 0.0F), line(1.1667F, -35.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .move("left_mid_leg", line(0.0F, 0.0F, 0.0F, 2.0F), line(0.1667F, 0.0F, 0.0F, 3.0F), line(0.9167F, 0.0F, 4.0F, -1.0F), line(1.1667F, 0.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, -2.0F), line(2.0F, 0.0F, 0.0F, 2.0F))
            .turn("left_hind_leg", line(0.0F, 25.0F, 0.0F, 0.0F), line(0.1667F, 35.0F, 0.0F, 0.0F), line(0.5833F, -35.0F, 0.0F, 0.0F), line(0.75F, 0.0F, 0.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.5833F, 0.0F, 0.0F, 0.0F), line(2.0F, 25.0F, 0.0F, 0.0F))
            .move("left_hind_leg", line(0.0F, 0.0F, 2.22F, 0.78F), line(0.3333F, 0.0F, 4.0F, -1.0F), line(0.5833F, 0.0F, 0.0F, 0.0F), line(0.75F, 0.0F, 0.0F, -2.0F), line(1.0F, 0.0F, 0.0F, -0.5F), line(1.5833F, 0.0F, 0.0F, 2.0F), line(2.0F, 0.0F, 2.22F, 0.78F))
            .turn("body", line(0.0F, 1.0F, 0.0F, -2.5F), line(0.5F, -1.0F, 0.0F, 0.0F), line(1.0F, 1.0F, 0.0F, 2.5F), line(1.5F, -1.0F, 0.0F, 0.0F), line(2.0F, 1.0F, 0.0F, -2.5F))
            .move("body", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.2083F, 0.0F, 0.0F, 0.0F), line(0.375F, 0.0F, -1.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.2083F, 0.0F, 0.0F, 0.0F), line(1.375F, 0.0F, -1.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .turn("head", curve(0.0F, 7.5F, 0.0F, 0.0F), curve(0.1667F, 9.0F, 0.0F, 0.0F), curve(0.875F, -1.0F, 0.0F, 0.0F), curve(1.25F, 7.0F, 0.0F, 0.0F), curve(1.75F, 5.0F, 0.0F, 0.0F), curve(2.0F, 7.5F, 0.0F, 0.0F))
            .turn("left_ear", curve(0.0F, 0.0F, 0.0F, -2.5F), curve(0.5F, 0.0F, 0.0F, -7.5F), curve(1.0F, 0.0F, 0.0F, -2.5F), curve(1.5F, 0.0F, 0.0F, -7.5F), curve(2.0F, 0.0F, 0.0F, -2.5F))
            .turn("right_ear", curve(0.0F, 0.0F, 0.0F, 2.5F), curve(0.5F, 0.0F, 0.0F, 7.5F), curve(1.0F, 0.0F, 0.0F, 2.5F), curve(1.5F, 0.0F, 0.0F, 7.5F), curve(2.0F, 0.0F, 0.0F, 2.5F));

    public static final BabyAnimation SEARCH = BabyAnimation.looped(2.0F)
            .turn("right_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5833F, 35.0F, 0.0F, 0.0F), line(1.0F, -35.0F, 0.0F, 0.0F), line(1.1667F, 0.0F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .move("right_front_leg", line(0.0F, 0.0F, 0.0F, 3.0F), line(0.75F, 0.0F, 4.0F, -1.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.1667F, 0.0F, 0.0F, -1.0F), line(2.0F, 0.0F, 0.0F, 3.0F))
            .turn("right_mid_leg", line(0.0F, -7.0F, 0.0F, 0.0F), line(0.1667F, -35.0F, 0.0F, 0.0F), line(0.3333F, 0.0F, 0.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.1667F, 0.0F, 0.0F, 0.0F), line(1.75F, 35.0F, 0.0F, 0.0F), line(2.0F, -7.0F, 0.0F, 0.0F))
            .move("right_mid_leg", line(0.0F, 0.0F, 2.67F, -0.67F), line(0.1667F, 0.0F, 0.0F, 0.0F), line(0.3333F, 0.0F, 0.0F, -2.0F), line(1.0F, 0.0F, 0.0F, 2.0F), line(1.1667F, 0.0F, 0.0F, 3.0F), line(1.9167F, 0.0F, 4.0F, -1.0F), line(2.0F, 0.0F, 2.67F, -0.67F))
            .turn("right_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5833F, 0.0F, 0.0F, 0.0F), line(1.0F, 25.0F, 0.0F, 0.0F), line(1.1667F, 35.0F, 0.0F, 0.0F), line(1.5833F, -35.0F, 0.0F, 0.0F), line(1.75F, 0.0F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .move("right_hind_leg", line(0.0F, 0.0F, 0.0F, -0.5F), line(0.5833F, 0.0F, 0.0F, 2.0F), line(1.0F, 0.0F, 2.22F, 0.78F), line(1.3333F, 0.0F, 4.0F, -1.0F), line(1.5833F, 0.0F, 0.0F, 0.0F), line(1.75F, 0.0F, 0.0F, -2.0F), line(2.0F, 0.0F, 0.0F, -0.5F))
            .turn("left_front_leg", line(0.0F, -35.0F, 0.0F, 0.0F), line(0.1667F, 0.0F, 0.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.5833F, 35.0F, 0.0F, 0.0F), line(2.0F, -35.0F, 0.0F, 0.0F))
            .move("left_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.1667F, 0.0F, 0.0F, -1.0F), line(1.0F, 0.0F, 0.0F, 3.0F), line(1.75F, 0.0F, 4.0F, -1.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .turn("left_mid_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.1667F, 0.0F, 0.0F, 0.0F), line(0.75F, 35.0F, 0.0F, 0.0F), line(1.1667F, -35.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F))
            .move("left_mid_leg", line(0.0F, 0.0F, 0.0F, 2.0F), line(0.1667F, 0.0F, 0.0F, 3.0F), line(0.9167F, 0.0F, 4.0F, -1.0F), line(1.1667F, 0.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, -2.0F), line(2.0F, 0.0F, 0.0F, 2.0F))
            .turn("left_hind_leg", line(0.0F, 25.0F, 0.0F, 0.0F), line(0.1667F, 35.0F, 0.0F, 0.0F), line(0.5833F, -35.0F, 0.0F, 0.0F), line(0.75F, 0.0F, 0.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F), line(1.5833F, 0.0F, 0.0F, 0.0F), line(2.0F, 25.0F, 0.0F, 0.0F))
            .move("left_hind_leg", line(0.0F, 0.0F, 2.22F, 0.78F), line(0.3333F, 0.0F, 4.0F, -1.0F), line(0.5833F, 0.0F, 0.0F, 0.0F), line(0.75F, 0.0F, 0.0F, -2.0F), line(1.0F, 0.0F, 0.0F, -0.5F), line(1.5833F, 0.0F, 0.0F, 2.0F), line(2.0F, 0.0F, 2.22F, 0.78F))
            .turn("body", line(0.0F, 2.5F, 0.0F, 0.0F), line(0.5F, 1.25F, 0.0F, 0.0F), line(1.5F, 0.0F, 0.0F, 0.0F), line(2.0F, 2.5F, 0.0F, 0.0F))
            .turn("head", line(0.0F, 35.0F, 0.0F, 0.0F), line(0.125F, 33.61503F, 11.46526F, 9.803F), line(0.875F, 34.71128F, 17.67415F, 14.15251F), line(1.125F, 37.21128F, -17.67415F, -14.15251F), line(1.875F, 38.30529F, -21.62827F, -17.40292F), line(2.0F, 35.0F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, -2.0F, 0.0F), line(2.0F, 0.0F, -2.0F, 0.0F))
            .turn("left_ear", line(0.0F, 0.0F, 0.0F, -2.5F), line(0.25F, 0.0F, 0.0F, -15.0F), line(0.5F, 0.0F, 0.0F, -2.5F), line(0.75F, 0.0F, 0.0F, -15.0F), line(1.0F, 0.0F, 0.0F, -2.5F), line(1.25F, 0.0F, 0.0F, -15.0F), line(1.5F, 0.0F, 0.0F, -2.5F), line(1.75F, 0.0F, 0.0F, -15.0F), line(2.0F, 0.0F, 0.0F, -2.5F))
            .turn("right_ear", line(0.0F, 0.0F, 0.0F, 2.5F), line(0.25F, 0.0F, 0.0F, 15.0F), line(0.5F, 0.0F, 0.0F, 2.5F), line(0.75F, 0.0F, 0.0F, 15.0F), line(1.0F, 0.0F, 0.0F, 2.5F), line(1.25F, 0.0F, 0.0F, 15.0F), line(1.5F, 0.0F, 0.0F, 2.5F), line(1.75F, 0.0F, 0.0F, 15.0F), line(2.0F, 0.0F, 0.0F, 2.5F))
            .grow("nose", curve(0.0F, 1.0F, 1.0F, 1.0F), curve(0.0833F, 1.0F, 1.5F, 1.0F), curve(0.2083F, 1.0F, 1.0F, 1.0F), curve(0.375F, 1.0F, 1.0F, 1.0F), curve(0.4583F, 1.0F, 2.5F, 1.0F), curve(0.625F, 1.0F, 1.0F, 1.0F), curve(0.8333F, 1.0F, 1.0F, 1.0F), curve(0.9167F, 1.0F, 2.5F, 1.0F), curve(1.0833F, 1.0F, 1.0F, 1.0F), curve(1.2917F, 1.0F, 1.0F, 1.0F), curve(1.3333F, 1.0F, 2.5F, 1.0F), curve(1.5F, 1.0F, 1.0F, 1.0F), curve(1.625F, 1.0F, 1.0F, 1.0F), curve(1.6667F, 1.0F, 3.5F, 1.0F), curve(1.8333F, 1.0F, 1.0F, 1.0F), curve(2.0F, 1.0F, 1.0F, 1.0F));

    public static final BabyAnimation DIG = BabyAnimation.once(8.0F)
            .turn("body", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5F, 1.5F, 0.0F, 0.0F), line(1.3333F, -5.0F, 0.0F, 0.0F), line(1.5F, 0.0F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F), line(2.5F, 2.5F, 0.0F, 0.0F), line(3.0F, 0.0F, 0.0F, 0.0F), line(3.5F, 2.5F, 0.0F, 0.0F), line(4.0F, 0.0F, 0.0F, 0.0F), line(4.5F, 2.5F, 0.0F, 0.0F), line(5.6667F, 5.0F, 0.0F, 0.0F), line(5.8333F, -2.5F, 0.0F, 0.0F), line(6.0F, 0.0F, 0.0F, 0.0F))
            .move("body", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 1.0F, 0.0F), line(1.5F, 0.0F, -7.0F, 0.0F))
            .grow("body", line(0.0F, 1.0F, 1.0F, 1.0F), line(1.5F, 1.0F, 1.0F, 1.0F), line(1.5417F, 1.04F, 0.98F, 1.02F), line(1.5833F, 1.0F, 1.0F, 1.0F))
            .turn("head", curve(0.0F, 0.0F, 0.0F, 0.0F), curve(1.1667F, 10.0F, 0.0F, 0.0F), curve(1.4167F, -10.0F, 0.0F, 0.0F), curve(1.5F, 0.0F, 0.0F, 0.0F), curve(1.5833F, 0.0F, 0.0F, 0.0F), curve(1.875F, 0.0F, 0.0F, 0.0F), curve(2.0833F, 0.0F, 0.0F, 0.0F), curve(2.5F, 47.5F, 0.0F, 0.0F), curve(2.6667F, 38.44F, 0.0F, 0.0F), curve(2.875F, 10.95951F, 13.57454F, -14.93501F), curve(3.2083F, 47.5F, 0.0F, 0.0F), curve(3.5833F, 55.0F, 0.0F, 0.0F), curve(3.7917F, 4.2932F, -16.187F, 10.90042F), curve(4.125F, 47.5F, 0.0F, 0.0F), curve(4.4167F, 54.71135F, 7.98009F, -5.56662F), curve(4.5F, 55.72895F, -6.77684F, 4.46197F), curve(4.5833F, 54.71135F, 7.98009F, -5.56662F), curve(4.6667F, 55.72895F, -6.77684F, 4.46197F), curve(4.75F, 54.71135F, 7.98009F, -5.56662F), curve(4.8333F, 55.72895F, -6.77684F, 4.46197F), curve(5.0F, 65.0F, 0.0F, 0.0F), curve(5.75F, 65.0F, 0.0F, 0.0F), curve(5.9167F, -32.5F, 0.0F, 0.0F), line(6.25F, 0.0F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.625F, 0.0F, 0.0F, 0.0F), line(1.375F, 0.0F, 1.0F, 0.0F), line(1.5F, 0.0F, 1.0F, 0.0F), line(1.5833F, 0.0F, 1.0F, 0.0F), line(1.875F, 0.0F, 1.0F, 0.0F), line(2.0833F, 0.0F, 3.0F, 0.0F), line(2.2917F, 0.0F, 6.0F, 0.0F), line(2.6667F, 0.0F, 0.0F, 0.0F), line(3.2083F, 0.0F, 4.0F, 0.0F), line(3.5833F, 0.0F, 0.0F, 0.0F), line(4.125F, 0.0F, 4.0F, 0.0F), line(5.0F, 0.0F, 0.0F, 0.0F), line(5.75F, 0.0F, 1.0F, 0.0F), line(6.0F, 0.0F, 1.5F, 0.0F), line(6.25F, 0.0F, 1.0F, 0.0F))
            .turn("left_ear", line(0.0F, 0.0F, 0.0F, -2.5F), line(1.25F, 0.0F, 0.0F, -2.5F), line(1.4167F, 0.0F, 0.0F, -50.0F), line(1.5833F, 0.0F, 0.0F, -30.0F), line(5.9167F, 0.0F, 0.0F, -30.0F), line(6.0833F, 0.0F, 0.0F, -65.0F), line(6.3333F, 0.0F, 0.0F, -30.0F))
            .turn("right_ear", line(0.0F, 0.0F, 0.0F, 2.5F), line(1.25F, 0.0F, 0.0F, 2.5F), line(1.4167F, 0.0F, 0.0F, 50.0F), line(1.5833F, 0.0F, 0.0F, 30.0F), line(5.9167F, 0.0F, 0.0F, 30.0F), line(6.0833F, 0.0F, 0.0F, 65.0F), line(6.3333F, 0.0F, 0.0F, 30.0F))
            .turn("right_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.2083F, 0.0F, 0.0F, 0.0F), line(1.375F, 0.0F, 0.0F, 90.0F))
            .move("right_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.2083F, 0.0F, 0.0F, 0.0F), line(1.2917F, -2.0F, -0.75F, 0.0F), line(1.375F, -4.0F, -5.5F, 0.0F))
            .turn("right_mid_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.25F, 0.0F, 0.0F, 0.0F), line(1.4167F, 0.0F, 0.0F, 90.0F))
            .move("right_mid_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.25F, 0.0F, 0.0F, 0.0F), line(1.3333F, -2.0F, -0.75F, 0.0F), line(1.4167F, -4.0F, -5.5F, 0.0F))
            .turn("right_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, 0.0F), line(1.5F, 0.0F, 0.0F, 90.0F))
            .move("right_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, 0.0F), line(1.4167F, -2.0F, -0.75F, 0.0F), line(1.5F, -4.0F, -5.5F, 0.0F))
            .turn("left_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.2083F, 0.0F, 0.0F, 0.0F), line(1.375F, 0.0F, 0.0F, -90.0F))
            .move("left_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.2083F, 0.0F, 0.0F, 0.0F), line(1.2917F, 2.0F, -0.75F, 0.0F), line(1.375F, 4.0F, -5.5F, 0.0F))
            .turn("left_mid_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.25F, 0.0F, 0.0F, 0.0F), line(1.4167F, 0.0F, 0.0F, -90.0F))
            .move("left_mid_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.25F, 0.0F, 0.0F, 0.0F), line(1.3333F, 2.0F, -0.75F, 0.0F), line(1.4167F, 4.0F, -5.5F, 0.0F))
            .turn("left_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, 0.0F), line(1.5F, 0.0F, 0.0F, -90.0F))
            .move("left_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(1.3333F, 0.0F, 0.0F, 0.0F), line(1.4167F, 2.0F, -0.75F, 0.0F), line(1.5F, 4.0F, -5.5F, 0.0F));

    public static final BabyAnimation LONG_SNIFF = BabyAnimation.once(1.0F)
            .grow("nose", curve(0.0F, 1.0F, 1.0F, 1.0F), curve(0.0833F, 1.0F, 0.7F, 1.0F), curve(0.125F, 1.0F, 3.0F, 1.0F), curve(0.25F, 1.0F, 3.0F, 1.0F), curve(0.7083F, 1.0F, 4.0F, 1.0F), curve(0.8333F, 1.0F, 1.0F, 1.0F), curve(1.0F, 1.0F, 1.0F, 1.0F))
            .turn("head", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.125F, -5.0F, 0.0F, 0.0F), line(0.875F, -20.0F, 0.0F, 0.0F), line(1.0F, 0.0F, 0.0F, 0.0F));

    public static final BabyAnimation STAND_UP = BabyAnimation.once(3.0F)
            .turn("body", line(0.25F, 0.0F, 0.0F, 0.0F), line(0.75F, 2.5F, 0.0F, 0.0F), line(1.5F, -2.5F, 0.0F, 0.0F), line(1.7083F, 0.0F, 0.0F, 0.0F))
            .move("body", line(0.25F, 0.0F, -7.0F, 0.0F), line(0.75F, 0.0F, -7.0F, 0.0F), line(1.5F, 0.0F, 0.0F, 0.0F), line(1.7083F, 0.0F, 0.0F, 0.0F))
            .turn("head", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.3333F, -5.0F, 0.0F, 0.0F), line(0.7083F, 0.0F, 0.0F, 0.0F), line(1.0F, 10.0F, 0.0F, 0.0F), line(1.375F, 0.0F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, 1.0F, 0.0F), line(1.375F, 0.0F, 1.0F, 0.0F))
            .turn("left_ear", line(0.0F, 0.0F, 0.0F, -30.0F), line(0.9167F, 0.0F, 0.0F, -30.0F), line(1.2083F, 0.0F, 0.0F, -5.0F))
            .turn("right_ear", line(0.0F, 0.0F, 0.0F, 30.0F), line(0.9167F, 0.0F, 0.0F, 30.0F), line(1.2083F, 0.0F, 0.0F, 5.0F))
            .turn("right_front_leg", curve(0.0F, 0.0F, 0.0F, 90.0F), curve(0.4583F, 0.0F, 0.0F, 0.0F))
            .move("right_front_leg", curve(0.0F, -4.0F, -5.5F, 0.0F), curve(0.2083F, 6.0F, -5.5F, 0.0F), curve(0.4583F, 0.0F, 0.0F, 0.0F))
            .turn("right_mid_leg", curve(0.0833F, 0.0F, 0.0F, 90.0F), curve(0.5833F, 0.0F, 0.0F, 0.0F))
            .move("right_mid_leg", curve(0.0833F, -4.0F, -5.5F, 0.0F), curve(0.3333F, 6.0F, -5.5F, 0.0F), curve(0.5833F, 0.0F, 0.0F, 0.0F))
            .turn("right_hind_leg", curve(0.1667F, 0.0F, 0.0F, 90.0F), curve(0.6667F, 0.0F, 0.0F, 0.0F))
            .move("right_hind_leg", curve(0.1667F, -4.0F, -5.5F, 0.0F), curve(0.4167F, 6.0F, -5.5F, 0.0F), curve(0.6667F, 0.0F, 0.0F, 0.0F))
            .turn("left_front_leg", curve(0.0F, 0.0F, 0.0F, -90.0F), curve(0.4583F, 0.0F, 0.0F, 0.0F))
            .move("left_front_leg", curve(0.0F, 4.0F, -5.5F, 0.0F), curve(0.2083F, -6.0F, -5.5F, 0.0F), curve(0.4583F, 0.0F, 0.0F, 0.0F))
            .turn("left_mid_leg", curve(0.0833F, 0.0F, 0.0F, -90.0F), curve(0.5833F, 0.0F, 0.0F, 0.0F))
            .move("left_mid_leg", curve(0.0833F, 4.0F, -5.5F, 0.0F), curve(0.3333F, -6.0F, -5.5F, 0.0F), curve(0.5833F, 0.0F, 0.0F, 0.0F))
            .turn("left_hind_leg", curve(0.1667F, 0.0F, 0.0F, -90.0F), curve(0.6667F, 0.0F, 0.0F, 0.0F))
            .move("left_hind_leg", curve(0.1667F, 4.0F, -5.5F, 0.0F), curve(0.4167F, -6.0F, -5.5F, 0.0F), curve(0.6667F, 0.0F, 0.0F, 0.0F));

    public static final BabyAnimation HAPPY = BabyAnimation.looped(2.0F)
            .turn("head", line(0.0F, 0.0F, 0.0F, 0.0F), curve(0.5F, -32.00206F, 19.3546F, -11.70092F), curve(1.0F, 0.0F, 0.0F, 0.0F), curve(1.5F, -32.00206F, -19.3546F, 11.70092F), curve(2.0F, 0.0F, 0.0F, 0.0F))
            .turn("left_ear", curve(0.5F, 0.0F, 0.0F, 0.0F), curve(0.75F, 0.0F, 0.0F, -67.5F), curve(0.9583F, 0.0F, 0.0F, 0.0F), curve(1.125F, 0.0F, 0.0F, -67.5F), curve(1.2917F, 0.0F, 0.0F, 0.0F))
            .turn("right_ear", curve(0.5F, 0.0F, 0.0F, 0.0F), curve(0.75F, 0.0F, 0.0F, 67.5F), curve(0.9583F, 0.0F, 0.0F, 0.0F), curve(1.125F, 0.0F, 0.0F, 67.5F), curve(1.2917F, 0.0F, 0.0F, 0.0F));

    public static final BabyAnimation SNIFF = BabyAnimation.looped(8.0F)
            .grow("nose", line(0.0F, 1.0F, 1.0F, 1.0F), line(0.5417F, 1.0F, 1.0F, 1.0F), curve(0.5833F, 1.0F, 0.5F, 1.0F), curve(0.6667F, 1.0F, 2.5F, 1.0F), curve(0.7917F, 1.0F, 1.0F, 1.0F), curve(0.9167F, 1.0F, 1.0F, 1.0F), curve(1.0F, 1.0F, 3.0F, 1.0F), line(1.125F, 1.0F, 1.0F, 1.0F), line(2.0F, 1.0F, 1.0F, 1.0F));

    private BabySnifferAnimations() {}
}
