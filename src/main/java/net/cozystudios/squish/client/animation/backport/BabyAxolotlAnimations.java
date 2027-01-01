package net.cozystudios.squish.client.animation.backport;

import static net.cozystudios.squish.client.animation.backport.BabyAnimation.curve;
import static net.cozystudios.squish.client.animation.backport.BabyAnimation.line;

public final class BabyAxolotlAnimations {

    public static final BabyAnimation SWIM = BabyAnimation.looped(1.0F)
            .turn("body", curve(0.0F, 8.0F, 0.0F, 0.0F), curve(0.24F, 12.0F, 0.0F, 0.0F), curve(0.68F, -7.5F, 0.0F, 0.0F), line(1.0F, 8.0F, 0.0F, 0.0F))
            .move("body", curve(0.0F, 0.0F, 0.0F, 0.0F), curve(0.52F, 0.0F, -1.0F, 0.0F), curve(0.96F, 0.0F, -0.05F, 0.0F))
            .turn("right_front_leg", curve(0.0F, 310.0F, 70.0F, 400.0F), curve(0.24F, 330.0F, 70.0F, 420.0F), curve(0.52F, 290.0F, 65.0F, 384.0F), curve(0.76F, 290.0F, 70.0F, 380.0F), curve(0.96F, 310.0F, 70.0F, 400.0F))
            .turn("right_hind_leg", curve(0.0F, 105.0F, -95.0F, 180.0F), curve(0.28F, 105.0F, -85.0F, 180.0F), curve(0.52F, 105.0F, -80.0F, 180.0F), curve(0.76F, 105.0F, -95.0F, 180.0F), curve(0.96F, 105.0F, -95.0F, 180.0F))
            .turn("left_front_leg", curve(0.0F, -50.0F, -70.0F, -40.0F), curve(0.52F, -60.0F, -68.0F, -30.0F), curve(0.76F, -55.0F, -70.0F, -30.0F), curve(0.96F, -50.0F, -70.0F, -40.0F))
            .turn("left_hind_leg", curve(0.0F, 70.0F, -80.0F, 15.0F), curve(0.28F, 130.0F, -80.0F, -45.0F), curve(0.52F, 120.0F, -70.0F, -35.0F), curve(0.76F, 80.0F, -70.0F, 5.0F), curve(0.96F, 70.0F, -80.0F, 15.0F))
            .turn("tail", curve(0.0F, 0.0F, 15.0F, 0.0F), curve(0.52F, 0.0F, -15.0F, 0.0F), curve(0.96F, 0.0F, 13.36F, 0.0F))
            .turn("head", curve(0.0F, -7.5F, 0.0F, 0.0F), curve(0.28F, -13.9F, 0.0F, 0.0F), curve(0.72F, 14.23F, 0.0F, 0.0F), curve(1.0F, -7.5F, 0.0F, 0.0F))
            .turn("left_gills", curve(0.0F, 0.0F, -72.0F, 0.0F), curve(0.2F, 0.0F, -79.9F, 0.0F), curve(0.64F, 0.0F, -38.1F, 0.0F), curve(0.96F, 0.0F, -72.0F, 0.0F))
            .turn("right_gills", curve(0.0F, 0.0F, 72.0F, 0.0F), curve(0.2F, 0.0F, 86.5F, 0.0F), curve(0.64F, 0.0F, 26.7F, 0.0F), curve(0.96F, 0.0F, 72.0F, 0.0F))
            .turn("top_gills", curve(0.0F, -57.0F, 0.0F, 0.0F), curve(0.2F, -68.7F, 0.0F, 0.0F), curve(0.64F, -24.2F, 0.0F, 0.0F), curve(0.96F, -57.0F, 0.0F, 0.0F));

    public static final BabyAnimation WALK = BabyAnimation.looped(2.72F)
            .turn("right_front_leg", curve(0.0F, 2.5F, 10.0F, -30.0F), curve(1.32F, 2.5F, -22.5F, -30.0F), curve(2.72F, 2.5F, 10.0F, -30.0F))
            .move("right_front_leg", curve(1.92F, 0.5F, 0.0F, 0.8F))
            .turn("right_hind_leg", curve(0.0F, 260.0F, -10.0F, 230.0F), curve(1.32F, 90.0F, -20.0F, 50.0F), curve(2.72F, 260.0F, -10.0F, 230.0F))
            .move("right_hind_leg", curve(0.0F, 0.5F, 0.0F, 0.0F), curve(2.72F, 0.5F, 0.0F, 0.0F))
            .turn("left_front_leg", curve(0.0F, -2.5F, 32.5F, 30.0F), curve(1.32F, -2.5F, -12.0F, 30.0F), curve(2.72F, -2.5F, 32.5F, 30.0F))
            .move("left_front_leg", curve(0.0F, -0.5F, 0.0F, 0.7F))
            .turn("left_hind_leg", curve(0.0F, -2.5F, -30.0F, 30.0F), curve(1.32F, 2.5F, 12.0F, 30.0F), curve(2.72F, -2.5F, -30.0F, 30.0F))
            .move("left_hind_leg", curve(0.0F, -0.5F, 0.0F, 0.0F), curve(2.72F, -0.5F, 0.0F, 0.0F))
            .turn("tail", curve(0.0F, 0.0F, -10.0F, 0.0F), curve(1.32F, 0.0F, 10.0F, 0.0F), curve(2.72F, 0.0F, -10.0F, 0.0F))
            .turn("head", curve(0.0F, 0.0F, -7.5F, 0.0F), curve(1.32F, 0.0F, 6.7F, 0.0F), curve(2.72F, 0.0F, -7.5F, 0.0F))
            .turn("left_gills", curve(0.0F, 0.0F, 38.1F, 0.0F), curve(1.08F, 0.0F, 45.6F, 0.0F), curve(1.44F, 0.0F, 45.6F, 0.0F), curve(2.72F, 0.0F, 38.1F, 0.0F))
            .turn("right_gills", curve(0.0F, 0.0F, -50.0F, 0.0F), curve(1.08F, 0.0F, -59.0F, 0.0F), curve(1.36F, 0.0F, -59.0F, 0.0F), curve(2.72F, 0.0F, -50.0F, 0.0F))
            .turn("top_gills", curve(0.0F, 33.0F, 0.0F, 0.0F), curve(1.08F, 47.4F, 0.0F, 0.0F), curve(1.44F, 47.4F, 0.0F, 0.0F), curve(2.72F, 33.0F, 0.0F, 0.0F));

    public static final BabyAnimation WALK_UNDERWATER = BabyAnimation.looped(2.04F)
            .turn("body", curve(0.0F, 0.0F, -5.0F, 6.0F), curve(1.04F, 0.0F, 5.0F, -4.0F), curve(2.04F, 0.0F, -5.0F, 6.0F))
            .move("body", curve(0.0F, 0.0F, 1.5F, 0.0F), curve(2.04F, 0.0F, 1.5F, 0.0F))
            .turn("right_front_leg", curve(0.0F, 0.0F, -15.0F, -30.0F), curve(0.72F, 0.0F, 9.0F, -30.0F), curve(1.12F, 0.0F, 13.0F, -24.0F), curve(1.44F, 0.0F, 9.0F, -30.0F), curve(2.04F, 0.0F, -15.0F, -30.0F))
            .move("right_front_leg", curve(0.0F, 0.0F, 0.0F, 0.0F), curve(0.96F, 0.4F, 0.0F, 0.0F), curve(2.04F, 0.0F, 0.0F, 0.0F))
            .turn("right_hind_leg", curve(0.0F, 95.0F, -20.0F, 70.0F), curve(0.68F, 255.0F, -20.0F, 230.0F), curve(1.12F, 280.0F, -25.0F, 255.0F), curve(1.52F, 255.0F, -20.0F, 230.0F), curve(2.04F, 95.0F, -20.0F, 70.0F))
            .move("right_hind_leg", curve(0.0F, 0.5F, 0.0F, 0.0F), curve(0.96F, 0.5F, 0.0F, 0.0F), curve(2.04F, 0.5F, 0.0F, 0.0F))
            .turn("left_front_leg", curve(0.0F, -5.0F, -20.0F, 30.0F), curve(0.72F, 0.0F, 10.0F, 25.0F), curve(1.44F, 0.0F, 10.0F, 25.0F), curve(2.04F, -5.0F, -20.0F, 30.0F))
            .move("left_front_leg", curve(0.0F, -0.5F, 0.0F, 0.0F), curve(0.96F, 0.0F, 0.0F, 0.0F), curve(2.04F, -0.5F, 0.0F, 0.0F))
            .turn("left_hind_leg", curve(0.0F, 5.0F, 15.0F, 25.0F), curve(0.72F, -10.0F, -20.0F, 35.0F), curve(1.44F, -10.0F, -20.0F, 35.0F), curve(2.04F, 5.0F, 15.0F, 25.0F))
            .move("left_hind_leg", curve(0.0F, -0.7F, 0.0F, 0.0F), curve(0.96F, -0.4F, 0.0F, 0.0F), curve(2.04F, -0.7F, 0.0F, 0.0F))
            .turn("tail", curve(0.0F, 0.0F, 16.5F, 0.0F), curve(0.56F, 0.0F, 1.12F, 0.0F), curve(1.44F, 0.0F, 17.5F, 0.0F), curve(2.04F, 0.0F, 16.5F, 0.0F))
            .turn("head", curve(0.0F, 0.0F, 4.0F, -5.8F), curve(1.04F, 0.0F, -4.0F, 5.0F), curve(2.04F, 0.0F, 4.0F, -5.8F))
            .turn("left_gills", curve(0.0F, 0.0F, -60.0F, 0.0F), curve(1.24F, 0.0F, -45.0F, 0.0F), curve(2.04F, 0.0F, -60.0F, 0.0F))
            .turn("right_gills", curve(0.0F, 0.0F, 38.0F, 0.0F), curve(0.64F, 0.0F, 53.0F, 0.0F), curve(2.04F, 0.0F, 38.0F, 0.0F))
            .turn("top_gills", curve(0.0F, -34.0F, 0.0F, 0.0F), curve(1.04F, -41.5F, 0.0F, 0.0F), curve(2.04F, -34.0F, 0.0F, 0.0F));

    public static final BabyAnimation IDLE_UNDERWATER = BabyAnimation.looped(5.2F)
            .turn("body", curve(0.0F, -8.9F, 0.0F, 0.0F), curve(2.6F, -2.6F, 0.0F, 0.0F), curve(5.2F, -8.9F, 0.0F, 0.0F))
            .move("body", curve(0.0F, 0.0F, 0.0F, 0.0F), curve(2.6F, 0.0F, -0.5F, 0.0F), curve(5.2F, 0.0F, 0.0F, 0.0F))
            .turn("right_front_leg", curve(0.0F, -5.0F, -20.0F, -55.0F), curve(2.6F, 1.0F, -20.0F, -65.0F), curve(5.2F, -5.0F, -20.0F, -55.0F))
            .move("right_front_leg", curve(0.0F, 0.15F, -0.3391F, 0.0876F))
            .turn("right_hind_leg", curve(0.0F, 60.0F, -60.0F, 15.0F), curve(2.6F, 75.0F, -60.0F, 0.0F), curve(5.2F, 60.0F, -60.0F, 15.0F))
            .move("right_hind_leg", curve(5.2F, 0.0F, -0.4F, 0.0F))
            .turn("left_front_leg", curve(0.0F, 0.0F, 20.0F, 50.0F), curve(2.6F, 0.0F, 20.0F, 60.0F), curve(5.2F, 0.0F, 20.0F, 50.0F))
            .move("left_front_leg", curve(2.68F, -0.15F, -0.4F, 0.3F))
            .turn("left_hind_leg", curve(0.0F, -135.0F, -50.0F, -330.0F), curve(2.6F, -160.0F, -60.0F, -295.0F), curve(5.2F, -135.0F, -50.0F, -330.0F))
            .move("left_hind_leg", curve(5.2F, 0.0F, -0.5F, 0.0F))
            .turn("tail", curve(0.0F, 0.0F, 15.0F, 0.0F), curve(2.6F, 0.0F, -32.0F, 0.0F), curve(5.2F, 0.0F, 15.0F, 0.0F))
            .turn("head", curve(0.0F, 11.7F, 0.0F, 0.0F), curve(2.6F, 2.4F, 0.0F, 0.0F), curve(5.2F, 11.7F, 0.0F, 0.0F))
            .turn("left_gills", curve(0.0F, 0.0F, -25.6F, 0.0F), curve(3.12F, 0.0F, 16.0F, 0.0F), curve(5.2F, 0.0F, -25.6F, 0.0F))
            .turn("right_gills", curve(0.0F, 0.0F, 23.0F, 0.0F), curve(2.08F, 0.0F, -26.0F, 0.0F), curve(5.2F, 0.0F, 23.0F, 0.0F))
            .turn("top_gills", curve(0.0F, -19.2F, 0.0F, 0.0F), curve(2.6F, 12.3F, 0.0F, 0.0F), curve(5.2F, -19.2F, 0.0F, 0.0F));

    public static final BabyAnimation IDLE_SEAFLOOR = BabyAnimation.looped(5.12F)
            .move("body", curve(0.0F, 0.0F, 1.5F, 0.0F), curve(5.12F, 0.0F, 1.5F, 0.0F))
            .turn("right_front_leg", curve(5.04F, 190.0F, -15.0F, -30.0F))
            .move("right_front_leg", curve(0.0F, 0.3F, 0.0F, 0.5F), curve(5.12F, 0.3F, 0.0F, 0.5F))
            .turn("right_hind_leg", curve(0.0F, 360.0F, 0.0F, -30.0F))
            .move("right_hind_leg", line(0.0F, 0.18F, 0.0F, 0.0F), line(5.12F, 0.18F, 0.0F, 0.0F))
            .turn("left_front_leg", curve(5.04F, 190.0F, 18.0F, 30.0F))
            .move("left_front_leg", curve(0.0F, -0.1F, 0.0F, 0.5F), curve(5.12F, -0.1F, 0.0F, 0.5F))
            .turn("left_hind_leg", curve(5.04F, 180.0F, 0.0F, 30.0F))
            .move("left_hind_leg", line(0.0F, -0.2F, 0.0F, 0.0F), line(5.12F, -0.2F, 0.0F, 0.0F))
            .turn("tail", curve(0.04F, 0.0F, -12.0F, 0.0F), curve(2.56F, 0.0F, 12.0F, 0.0F), curve(5.12F, 0.0F, -12.0F, 0.0F))
            .turn("left_gills", curve(0.0F, 0.0F, 10.0F, 0.0F), curve(3.12F, 0.0F, -16.0F, 0.0F), curve(5.12F, 0.0F, 10.0F, 0.0F))
            .turn("right_gills", curve(0.0F, 0.0F, -16.0F, 0.0F), curve(2.08F, 0.0F, 12.0F, 0.0F), curve(5.12F, 0.0F, -16.0F, 0.0F))
            .turn("top_gills", curve(0.0F, 10.0F, 0.0F, 0.0F), curve(2.56F, -16.0F, 0.0F, 0.0F), curve(5.12F, 10.0F, 0.0F, 0.0F));

    public static final BabyAnimation IDLE = BabyAnimation.looped(2.88F)
            .turn("right_front_leg", curve(0.0F, 160.0F, -10.0F, -37.5F))
            .move("right_front_leg", line(0.0F, 0.2F, 0.0F, 0.0F))
            .turn("right_hind_leg", curve(1.72F, 360.0F, 0.0F, -45.0F))
            .turn("left_front_leg", curve(0.0F, 160.0F, 10.0F, 37.5F))
            .move("left_front_leg", line(0.0F, -0.2F, 0.0F, 0.0F))
            .turn("left_hind_leg", curve(0.0F, 0.0F, 0.0F, 37.5F))
            .turn("tail", curve(0.0F, 0.0F, 10.0F, 0.0F), line(0.72F, 0.0F, -14.0F, 0.0F), line(0.96F, 0.0F, -21.0F, 0.0F), curve(1.4F, 0.0F, -25.0F, 0.0F), curve(2.04F, 0.0F, -16.75F, 0.0F), curve(2.84F, 0.0F, 10.0F, 0.0F))
            .turn("head", curve(0.04F, 0.0F, 0.0F, -6.0F), line(1.32F, -6.45F, -1.45F, -6.5F), line(1.48F, -6.45F, -1.45F, -6.5F), curve(2.84F, 0.0F, 0.0F, -6.0F))
            .turn("left_gills", curve(0.0F, 0.0F, 38.0F, 0.0F), curve(1.28F, 0.0F, 45.5F, 0.0F), curve(1.64F, 0.0F, 45.5F, 0.0F), curve(2.8F, 0.0F, 38.0F, 0.0F))
            .turn("right_gills", curve(0.04F, 0.0F, -50.0F, 0.0F), curve(1.32F, 0.0F, -59.0F, 0.0F), curve(1.6F, 0.0F, -59.0F, 0.0F), curve(2.84F, 0.0F, -50.0F, 0.0F))
            .turn("top_gills", curve(0.0F, 33.0F, 0.0F, 0.0F), curve(1.28F, 47.4F, 0.0F, 0.0F), curve(1.64F, 47.4F, 0.0F, 0.0F), curve(2.8F, 33.0F, 0.0F, 0.0F));

    public static final BabyAnimation PLAY_DEAD = BabyAnimation.once(0.04F)
            .turn("body", curve(0.0F, 0.0F, 0.0F, 30.0F))
            .turn("right_front_leg", curve(0.0F, 202.35F, -30.33F, -40.82F))
            .move("right_front_leg", line(0.0F, 0.2F, 0.0F, 0.0F))
            .turn("right_hind_leg", curve(0.0F, 418.0F, -50.0F, 35.8F))
            .turn("left_front_leg", curve(0.0F, 177.0F, 22.76F, 15.9F))
            .move("left_front_leg", line(0.0F, -0.2F, 0.0F, 0.0F))
            .turn("left_hind_leg", curve(0.0F, 16.4287F, -37.6467F, 16.9822F))
            .turn("tail", line(0.0F, 0.0F, -18.67F, 0.0F))
            .turn("head", line(0.0F, -4.21F, -0.95F, -6.33F))
            .turn("left_gills", curve(0.0F, 0.0F, 43.21F, 0.0F))
            .turn("right_gills", curve(0.0F, 0.0F, -55.87F, 0.0F))
            .turn("top_gills", curve(0.0F, 43.0F, 0.0F, 0.0F));

    private BabyAxolotlAnimations() {}
}
