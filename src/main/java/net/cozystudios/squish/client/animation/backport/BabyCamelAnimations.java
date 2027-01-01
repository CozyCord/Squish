package net.cozystudios.squish.client.animation.backport;

import static net.cozystudios.squish.client.animation.backport.BabyAnimation.curve;
import static net.cozystudios.squish.client.animation.backport.BabyAnimation.line;

public final class BabyCamelAnimations {

    public static final BabyAnimation WALK = BabyAnimation.looped(1.5F)
            .turn("root", line(0.0F, 0.0F, 0.0F, 2.5F), curve(0.75F, 0.0F, 0.0F, -2.5F), line(1.5F, 0.0F, 0.0F, 2.5F))
            .turn("head", line(0.0F, 2.5F, 0.0F, 0.0F), curve(0.375F, -2.5F, 0.0F, 0.0F), curve(0.75F, 2.5F, 0.0F, 0.0F), curve(1.125F, -2.5F, 0.0F, 0.0F), line(1.5F, 2.5F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.4583F, 0.0F, 0.0F, 0.1F))
            .turn("right_front_leg", line(0.0F, -22.5F, 0.0F, 0.0F), curve(0.75F, 22.5F, 0.0F, 0.0F), line(1.5F, -22.5F, 0.0F, 0.0F))
            .move("right_front_leg", line(0.0F, 0.075F, 0.0F, 0.0F), curve(0.75F, 0.075F, 0.0F, 0.0F), curve(1.2083F, 0.075F, 4.0F, 0.0F), line(1.5F, 0.075F, 0.0F, 0.0F))
            .turn("left_front_leg", line(0.0F, 22.5F, 0.0F, 0.0F), curve(0.75F, -22.5F, 0.0F, 0.0F), line(1.5F, 22.5F, 0.0F, 0.0F))
            .move("left_front_leg", line(0.0F, -0.1F, 0.0F, 0.0F), curve(0.4583F, -0.1F, 4.0F, 0.0F), curve(0.75F, -0.1F, 0.0F, 0.0F), line(1.5F, -0.1F, 0.0F, 0.0F))
            .turn("left_hind_leg", line(0.0F, 22.5F, 0.0F, 0.0F), curve(0.375F, -9.49F, 0.0F, 0.0F), curve(0.5833F, -17.5F, 0.0F, 0.0F), line(1.2083F, 7.38F, 0.0F, 0.0F), line(1.5F, 22.5F, 0.0F, 0.0F))
            .move("left_hind_leg", line(0.0F, -0.1F, 0.0F, 0.0F), curve(0.25F, -0.1F, 5.0F, 0.0F), curve(0.5833F, -0.1F, 0.0F, -0.1F), curve(1.5F, -0.1F, 0.0F, 0.0F))
            .turn("right_hind_leg", curve(0.0F, -15.83F, 0.0F, 0.0F), curve(0.75F, 22.5F, 0.0F, 0.0F), curve(1.0F, -7.38F, 0.0F, 0.0F), curve(1.25F, -21.0F, 0.0F, 0.0F), curve(1.5F, -15.83F, 0.0F, 0.0F))
            .move("right_hind_leg", line(0.0F, 0.1F, 0.0F, 0.0F), curve(0.6667F, 0.1F, 0.0F, 0.0F), curve(1.0F, 0.1F, 4.0F, 0.17F), curve(1.2083F, 0.1F, 0.0F, -0.11F), line(1.5F, 0.1F, 0.0F, 0.0F))
            .turn("left_ear", line(0.0F, 0.0F, 0.0F, 0.0F), curve(0.375F, 0.0F, 0.0F, 22.5F), curve(0.75F, 0.0F, 0.0F, 0.0F), curve(1.125F, 0.0F, 0.0F, 22.5F), line(1.5F, 0.0F, 0.0F, 0.0F))
            .turn("right_ear", line(0.0F, 0.0F, 0.0F, 0.0F), curve(0.375F, 0.0F, 0.0F, -22.5F), curve(0.75F, 0.0F, 0.0F, 0.0F), curve(1.125F, 0.0F, 0.0F, -22.5F), line(1.5F, 0.0F, 0.0F, 0.0F))
            .turn("tail", line(0.0F, 15.94F, -8.42F, 20.94F), curve(0.75F, 15.94F, 8.42F, -20.94F), line(1.5F, 15.94F, -8.42F, 20.94F))
            .move("body", line(0.0F, 0.0F, -0.6F, 0.0F), line(0.4583F, 0.0F, -0.6F, 0.0F));

    public static final BabyAnimation SIT = BabyAnimation.looped(2.0F)
            .turn("body", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.4F, 9.26F, 0.0F, 0.0F), line(0.6F, 18.15F, 0.0F, 0.0F), curve(0.9F, 30.0F, 0.0F, 0.0F), line(1.2F, 21.14F, 0.0F, 0.0F), line(1.3F, 15.0F, 0.0F, 0.0F), line(1.4F, 2.5F, 0.0F, 0.0F), line(1.6F, 2.5F, 0.0F, 0.0F), line(1.7F, 2.5F, 0.0F, 0.0F), line(2.0F, 2.5F, 0.0F, 0.0F))
            .move("body", line(0.0F, 0.0F, -0.1F, 0.0F), line(0.2F, 0.0F, -1.5F, 0.0F), line(0.4F, 0.0F, -2.21F, 0.04F), line(0.6F, 0.0F, -2.21F, 0.04F), line(1.1F, 0.0F, -5.23F, 0.33F), line(1.2F, 0.0F, -6.06F, 0.17F), line(1.3F, 0.0F, -11.7F, 0.0F), line(1.4F, 0.0F, -13.35F, 0.0F), line(1.6F, 0.0F, -13.25F, 0.0F), line(1.7F, 0.0F, -13.25F, 0.0F), line(2.0F, 0.0F, -13.25F, 0.0F))
            .turn("right_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5F, -2.5F, 0.0F, 0.0F), line(0.7F, -23.0F, 0.0F, 0.0F), line(1.0F, -30.0F, 0.0F, 0.0F), line(1.1F, -44.5F, 0.0F, 0.0F), line(1.3F, -73.25F, 6.5F, 0.0F), line(1.4F, -90.0F, 10.0F, 0.0F), line(1.7F, -90.0F, 10.0F, 0.0F), line(2.0F, -90.0F, 10.0F, 0.0F))
            .move("right_front_leg", line(0.0F, 0.125F, -0.1F, 0.0F), line(0.5F, 0.125F, -0.1F, 0.4F), line(0.6F, 0.12F, -0.15F, 2.5F), line(0.7F, 0.12F, -0.6F, 4.6F), line(0.9F, 0.12F, -0.87F, 5.97F), line(1.0F, 0.125F, -1.0F, 6.9F), line(1.1F, 0.325F, -2.6F, 7.6F), line(1.3F, -0.28F, -7.45F, 8.06F), line(1.4F, 0.1F, -11.0F, 6.0F), line(1.7F, 0.1F, -11.0F, 6.0F), line(2.0F, 0.1F, -11.0F, 6.0F))
            .turn("left_front_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5F, -2.5F, 0.0F, 0.0F), line(0.7F, -23.0F, 0.0F, 0.0F), line(1.0F, -30.0F, 0.0F, 0.0F), line(1.1F, -45.5F, 0.0F, 0.0F), line(1.3F, -73.5F, -6.5F, 0.0F), line(1.4F, -90.0F, -10.0F, 0.0F), line(1.7F, -90.0F, -10.0F, 0.0F), line(2.0F, -90.0F, -10.0F, 0.0F))
            .move("left_front_leg", line(0.0F, -0.125F, 0.0F, 0.0F), line(0.5F, -0.125F, 0.0F, 0.0F), line(0.6F, -0.13F, -0.18F, 2.35F), line(0.7F, -0.13F, -0.57F, 4.7F), line(0.9F, -0.13F, -0.86F, 6.07F), line(1.0F, -0.125F, -1.0F, 6.8F), line(1.1F, -0.22F, -2.7F, 7.8F), line(1.3F, 0.19F, -7.5F, 8.01F), line(1.4F, 0.0F, -11.0F, 6.0F), line(1.7F, 0.0F, -10.9F, 6.0F), line(2.0F, 0.0F, -11.0F, 6.0F))
            .turn("left_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5F, 0.0F, 0.0F, 0.0F), line(0.9F, -10.0F, 0.0F, 0.0F), line(1.1F, -31.47F, -0.45F, 1.29F), line(1.2F, -49.78F, -10.29F, -1.15F), line(1.3F, -79.21F, -13.72F, -1.53F), line(1.4F, -90.0F, -11.88F, -0.54F), line(2.0F, -90.0F, -11.88F, -0.54F))
            .move("left_hind_leg", line(0.0F, -0.1F, 0.0F, 0.0F), line(0.5F, -0.1F, 0.0F, 0.0F), line(0.9F, -0.1F, 0.0F, 1.0F), line(1.1F, 0.56F, -3.49F, 2.18F), line(1.3F, 1.22F, -8.72F, 3.0F), line(1.4F, 1.4F, -10.95F, 1.95F), line(2.0F, 1.4F, -10.95F, 1.95F))
            .turn("right_hind_leg", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5F, 0.0F, 0.0F, 0.0F), line(0.9F, -10.0F, 0.0F, 0.0F), line(1.1F, -31.13F, 0.56F, -1.3F), line(1.2F, -49.8F, 10.3F, 1.15F), line(1.3F, -79.21F, 13.72F, 1.53F), line(1.4F, -90.0F, 11.89F, 0.54F), line(2.0F, -90.0F, 11.89F, 0.54F))
            .move("right_hind_leg", line(0.0F, 0.1F, 0.0F, 0.0F), line(0.5F, 0.1F, 0.0F, 0.0F), line(0.9F, 0.1F, 0.0F, 1.0F), line(1.1F, 0.2F, -0.75F, 1.5F), line(1.2F, -0.51F, -3.49F, 2.18F), line(1.3F, -1.22F, -8.72F, 3.1F), line(1.4F, -1.33F, -11.0F, 1.95F), line(2.0F, -1.33F, -11.0F, 1.95F))
            .turn("head", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.1F, 0.0F, 0.0F, 0.0F), line(0.4F, -20.42F, 0.0F, 0.0F), line(0.9F, -31.25F, 0.0F, 0.0F), line(1.1F, -26.5F, 0.0F, 0.0F), line(1.2F, -19.25F, 0.0F, 0.0F), line(1.3F, -14.5F, 0.0F, 0.0F), line(1.4F, -4.75F, 0.0F, 0.0F), line(1.6F, -4.75F, 0.0F, 0.0F), line(2.0F, -4.75F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.1F, 0.0F, 0.0F, 0.0F), line(0.4F, 0.0F, 0.38F, 0.44F), line(0.9F, 0.0F, 0.35F, 0.88F), line(1.1F, 0.0F, -0.3F, 1.21F), line(1.3F, 0.0F, -0.3F, 1.22F), line(1.6F, 0.0F, 0.0F, 1.22F))
            .turn("tail", line(0.0F, 5.0F, 0.0F, 0.0F), line(0.9F, 5.0F, 0.0F, 0.0F), line(1.2F, 25.0F, 0.0F, 0.0F), line(1.4F, 52.5F, 0.0F, 0.0F), line(1.6F, 62.5F, 0.0F, 0.0F), line(1.8F, 52.5F, 0.0F, 0.0F), line(2.0F, 52.5F, 0.0F, 0.0F))
            .turn("left_ear", line(0.0F, 0.0F, 0.0F, -45.0F), line(1.2F, 0.0F, 0.0F, -45.0F), line(1.3F, 0.0F, 0.0F, -62.5F), line(1.4F, 0.0F, 0.0F, -45.0F), line(1.5F, 0.0F, 0.0F, 20.0F), line(1.6F, 0.0F, 0.0F, -22.5F), line(2.0F, 0.0F, 0.0F, -22.5F))
            .turn("right_ear", line(0.0F, 0.0F, 0.0F, 45.0F), line(1.2F, 0.0F, 0.0F, 45.0F), line(1.3F, 0.0F, 0.0F, 60.0F), line(1.4F, 0.0F, 0.0F, 45.0F), line(1.5F, 0.0F, 0.0F, -20.0F), line(1.6F, 0.0F, 0.0F, 15.0F), line(2.0F, 0.0F, 0.0F, 15.0F));

    public static final BabyAnimation SIT_POSE = BabyAnimation.looped(0.0F)
            .turn("body", line(0.0F, 2.5F, 0.0F, 0.0F))
            .move("body", line(0.0F, 0.0F, -13.25F, 0.0F))
            .turn("right_front_leg", line(0.0F, -90.0F, 10.0F, 0.0F))
            .move("right_front_leg", line(0.0F, 0.1F, -11.0F, 6.0F))
            .turn("left_front_leg", line(0.0F, -90.0F, -10.0F, 0.0F))
            .move("left_front_leg", line(0.0F, 0.0F, -11.0F, 6.0F))
            .turn("left_hind_leg", line(0.0F, -90.0F, -11.88F, -0.54F))
            .move("left_hind_leg", line(0.0F, 1.4F, -10.95F, 1.95F))
            .turn("right_hind_leg", line(0.0F, -90.0F, 11.89F, 0.54F))
            .move("right_hind_leg", line(0.0F, -1.33F, -11.0F, 1.95F))
            .turn("head", line(0.0F, -4.75F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, 0.0F, 1.22F))
            .turn("tail", line(0.0F, 52.5F, 0.0F, 0.0F))
            .turn("left_ear", line(0.0F, 0.0F, 0.0F, -22.5F))
            .turn("right_ear", line(0.0F, 0.0F, 0.0F, 15.0F));

    public static final BabyAnimation STAND_UP = BabyAnimation.looped(2.6F)
            .turn("body", line(0.0F, 2.5F, 0.0F, 0.0F), line(0.2F, 2.5F, 0.0F, 0.0F), line(0.9F, -12.5F, 0.0F, 0.0F), line(1.0F, -12.6F, 0.0F, 0.0F), line(1.9F, 0.0F, 0.0F, 0.0F), line(2.3F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .move("body", line(0.0F, 0.0F, -13.25F, 0.0F), line(0.2F, 0.0F, -13.25F, 0.0F), line(0.3F, 0.0F, -11.52F, -0.85F), line(0.9F, 0.0F, -9.4335F, -1.6246F), line(1.0F, 0.0F, -9.15F, -1.58F), line(1.2F, 0.0F, -8.5F, -1.3F), curve(1.9F, 0.0F, -1.7F, 0.0F), line(2.3F, 0.0F, -0.1F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .turn("right_front_leg", line(0.0F, -90.0F, 10.0F, 0.0F), line(0.2F, -75.21F, 9.37F, 2.45F), line(0.3F, -70.21F, 9.37F, 2.45F), line(0.8F, -40.55F, 8.68F, 1.23F), line(1.0F, -40.55F, 8.68F, 1.23F), line(1.2F, -20.45F, 7.61F, 0.74F), line(1.5F, -20.45F, 7.61F, 0.74F), line(1.6F, -20.45F, 7.61F, 0.74F), line(1.9F, 0.0F, 0.0F, 0.0F), line(2.1F, 0.0F, 0.0F, 0.0F), line(2.3F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .move("right_front_leg", line(0.0F, 0.1F, -11.0F, 6.0F), line(0.2F, 0.1F, -8.0F, 6.0F), line(0.3F, -0.12F, -7.18F, 5.0F), line(0.8F, -0.9942F, -2.3474F, 2.2929F), line(1.0F, -0.9942F, -2.3474F, 2.2929F), line(1.2F, -0.72F, -0.6F, 1.71F), line(1.5F, -0.72F, -0.6F, 1.71F), line(1.6F, -0.72F, -0.6F, 1.71F), line(1.7F, -0.21F, -0.55F, 1.05F), line(1.8F, -0.21F, 0.73F, 0.52F), line(1.9F, 0.05F, 0.0F, 0.0F), line(2.1F, 0.05F, 0.0F, 0.0F), line(2.2F, 0.0F, 0.0F, 0.0F), line(2.3F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .turn("left_front_leg", line(0.0F, -90.0F, -10.0F, 0.0F), line(0.2F, -74.2F, -9.3F, -2.45F), line(0.3F, -69.2F, -9.32F, -2.4F), line(0.8F, -46.75F, -10.0F, 0.0F), line(1.0F, -46.75F, -10.0F, 0.0F), line(1.2F, -24.31F, -9.2F, 0.0F), line(1.5F, -24.31F, -9.2F, 0.0F), line(1.7F, -24.31F, -9.2F, 0.0F), line(1.9F, -12.15F, -4.6F, 0.0F), line(2.0F, -12.15F, -4.6F, 0.0F), line(2.2F, 0.0F, 0.0F, 0.0F), line(2.5F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .move("left_front_leg", line(0.0F, 0.0F, -11.0F, 6.0F), line(0.2F, 0.0F, -7.89F, 4.96F), line(0.3F, 0.0F, -6.89F, 4.96F), line(0.8F, 0.65F, -2.98F, 3.56F), line(1.0F, 0.65F, -2.98F, 3.56F), line(1.2F, 0.5F, -0.69F, 2.47F), line(1.5F, 0.5F, -0.69F, 2.47F), line(1.7F, 0.5F, -0.69F, 2.47F), line(1.9F, 0.4F, 0.0F, 0.0F), line(2.1F, 0.2F, 1.0F, 0.0F), line(2.2F, -0.025F, 0.0F, 0.0F), line(2.3F, -0.02F, 0.0F, 0.0F), line(2.5F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .turn("left_hind_leg", line(0.0F, -90.0F, -12.0F, -0.5F), line(0.2F, -90.0F, -12.0F, -0.5F), line(0.5F, -89.79F, -17.4F, -0.8F), line(0.8F, -89.38F, -11.59F, -0.99F), line(0.9F, -89.09F, -7.49F, -0.98F), line(1.0F, -88.5F, -4.3F, -1.0F), line(1.2F, -79.5F, -4.3F, -1.0F), line(1.3F, -66.11F, -4.19F, -1.05F), line(1.5F, -47.51F, -4.19F, -1.05F), line(1.7F, -35.11F, -4.19F, -1.05F), line(1.8F, -20.63F, 0.0F, 0.0F), line(1.9F, 5.0F, 0.0F, 0.0F), line(2.1F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .move("left_hind_leg", line(0.0F, 1.5F, -10.949F, 1.9507F), line(0.2F, 1.5F, -10.949F, 1.9507F), line(0.5F, 1.0F, -11.0F, 1.75F), line(0.8F, 0.16F, -11.11F, 0.49F), line(0.9F, -0.81F, -10.95F, -0.02F), line(1.0F, -0.77F, -10.8F, -0.94F), line(1.2F, -0.77F, -8.7F, -0.94F), line(1.3F, -1.6F, -6.43F, -1.59F), line(1.5F, -1.36F, -3.37F, -1.65F), line(1.7F, -1.2F, -1.33F, -1.69F), line(1.8F, -0.6F, 2.0F, -0.3F), line(1.9F, -0.2F, 1.9F, -1.0F), line(2.1F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .turn("right_hind_leg", line(0.0F, -90.0F, 12.0F, 0.5F), line(0.2F, -90.0F, 12.0F, 0.5F), line(0.5F, -90.0F, 17.5F, 1.0F), line(0.8F, -90.0F, 8.5F, 0.73F), line(0.9F, -90.0F, 3.0F, 0.37F), line(1.0F, -75.38F, 0.0F, 0.0F), line(1.3F, -56.38F, 0.0F, 0.0F), line(1.5F, -30.15F, 0.0F, 0.0F), line(1.6F, 3.6F, 0.0F, 0.0F), line(1.7F, 0.0F, 0.0F, 0.0F), line(1.9F, 0.0F, 0.0F, 0.0F), line(2.1F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .move("right_hind_leg", line(0.0F, -1.3F, -11.0F, 1.95F), line(0.2F, -1.3F, -11.0F, 1.95F), line(0.5F, -0.7F, -10.9F, 1.8F), line(0.8F, -0.06F, -11.2F, 0.21F), line(0.9F, 0.39F, -11.2F, -0.23F), line(1.0F, 0.24F, -8.0F, -1.27F), line(1.3F, 0.34F, -4.53F, -0.8F), line(1.4F, 0.3F, -1.88F, -0.42F), line(1.5F, 0.25F, 0.18F, 0.3F), line(1.6F, 0.25F, 1.48F, -1.75F), line(1.7F, 0.1F, 0.0F, -0.4F), line(1.9F, 0.1F, 0.0F, 0.0F), line(2.1F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .turn("head", line(0.0F, -4.75F, 0.0F, 0.0F), line(0.2F, 5.65F, 0.0F, 0.0F), line(0.5F, 40.0F, 0.0F, 0.0F), curve(1.5F, 46.68F, 0.0F, 0.0F), curve(1.6F, 37.5F, 0.0F, 0.0F), line(2.0F, 0.0F, 0.0F, 0.0F), line(2.6F, 0.0F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, 0.0F, 0.0F), line(0.5F, 0.0F, 0.8368F, 1.9553F), line(1.8F, 0.0F, -0.95F, 1.5F), line(2.3F, 0.0F, -0.95F, 1.42F), line(2.6F, 0.0F, -0.95F, 1.42F))
            .turn("tail", line(0.0F, 46.5F, 0.0F, 0.0F), line(0.2F, 46.5F, 0.0F, 0.0F), line(0.3F, 39.0F, 0.0F, 0.0F), line(0.5F, 40.75F, 0.0F, 0.0F), line(0.7F, 47.0F, 0.0F, 0.0F), line(0.8F, 49.5F, 0.0F, 0.0F), line(0.9F, 52.75F, 0.0F, 0.0F), line(1.0F, 50.5F, 0.0F, 0.0F), line(1.1F, 42.75F, 0.0F, 0.0F), line(1.3F, 1.75F, 0.0F, 0.0F), line(1.4F, 7.0F, 0.0F, 0.0F), line(1.8F, 6.0F, 0.0F, 0.0F), line(2.3F, 5.0F, 0.0F, 0.0F), line(2.6F, 5.0F, 0.0F, 0.0F))
            .turn("right_ear", line(0.0F, 0.0F, 0.0F, 15.0F), line(1.0F, 0.0F, 0.0F, 15.0F), line(1.4F, 0.0F, 0.0F, 15.0F), line(1.6F, 0.0F, 0.0F, 5.0F), line(1.9F, 0.0F, 0.0F, -23.75F), line(2.2F, 0.0F, 0.0F, -23.75F), line(2.3F, 0.0F, 0.0F, 12.5F), line(2.4F, 0.0F, 0.0F, 67.5F), line(2.5F, 0.0F, 0.0F, 45.0F), line(2.6F, 0.0F, 0.0F, 45.0F))
            .turn("left_ear", line(0.0F, 0.0F, 0.0F, -22.5F), line(1.0F, 0.0F, 0.0F, -22.5F), line(1.4F, 0.0F, 0.0F, -22.5F), line(1.6F, 0.0F, 0.0F, -7.5F), line(1.9F, 0.0F, 0.0F, 22.5F), line(2.2F, 0.0F, 0.0F, 22.5F), line(2.3F, 0.0F, 0.0F, -22.5F), line(2.4F, 0.0F, 0.0F, -55.0F), line(2.5F, 0.0F, 0.0F, -45.0F), line(2.6F, 0.0F, 0.0F, -45.0F));

    public static final BabyAnimation IDLE = BabyAnimation.looped(4.0F)
            .turn("tail", curve(0.0F, 5.0F, 0.0F, 0.0F), curve(1.0F, 4.9811F, 0.4352F, -4.9811F), curve(3.0F, 4.9872F, -0.2942F, 3.3674F), curve(4.0F, 5.0F, 0.0F, 0.0F))
            .turn("head", curve(0.0F, 0.0F, 0.0F, 0.0F), curve(2.0F, -2.5F, 0.0F, 0.0F), curve(4.0F, 0.0F, 0.0F, 0.0F))
            .turn("left_ear", curve(0.0F, 0.0F, 0.0F, -45.0F), curve(2.5F, 0.0F, 0.0F, -45.0F), curve(2.625F, 0.0F, 0.0F, 22.5F), curve(2.75F, 0.0F, 0.0F, -45.0F), curve(2.875F, 0.0F, 0.0F, 22.5F), curve(3.0F, 0.0F, 0.0F, -45.0F), curve(4.0F, 0.0F, 0.0F, -45.0F))
            .turn("right_ear", curve(0.0F, 0.0F, 0.0F, 45.0F), curve(2.5F, 0.0F, 0.0F, 45.0F), curve(2.625F, 0.0F, 0.0F, -22.5F), curve(2.75F, 0.0F, 0.0F, 45.0F), curve(2.875F, 0.0F, 0.0F, -22.5F), curve(3.0F, 0.0F, 0.0F, 45.0F), curve(4.0F, 0.0F, 0.0F, 45.0F))
            .move("body", line(0.0F, 0.0F, -0.1F, 0.0F));

    public static final BabyAnimation DASH = BabyAnimation.looped(0.5F)
            .turn("body", line(0.0F, 5.0F, 0.0F, 0.0F), line(0.5F, 5.0F, 0.0F, 0.0F))
            .move("body", line(0.0F, 0.0F, -2.8F, 0.0F))
            .turn("tail", curve(0.0F, 67.5F, 0.0F, 0.0F), curve(0.125F, 112.5F, 0.0F, 0.0F), curve(0.25F, 67.5F, 0.0F, 0.0F), curve(0.375F, 112.5F, 0.0F, 0.0F), curve(0.5F, 67.5F, 0.0F, 0.0F))
            .turn("head", curve(0.0F, 5.0F, 0.0F, 0.0F), curve(0.125F, 0.0F, 0.0F, 0.0F), curve(0.25F, 5.0F, 0.0F, 0.0F), curve(0.375F, 0.0F, 0.0F, 0.0F), curve(0.5F, 5.0F, 0.0F, 0.0F))
            .move("head", line(0.0F, 0.0F, 0.0F, 1.0F), line(0.5F, 0.0F, 0.0F, 1.0F))
            .turn("right_front_leg", curve(0.0F, 44.9727F, 1.7675F, -1.7683F), curve(0.125F, -90.0F, 0.0F, 0.0F), curve(0.25F, 44.9727F, 1.7675F, -1.7683F), curve(0.375F, -90.0F, 0.0F, 0.0F), curve(0.5F, 44.9727F, 1.7675F, -1.7683F))
            .move("right_front_leg", line(0.0F, 0.05F, 0.0F, 0.0F))
            .turn("left_front_leg", curve(0.0F, -90.0F, 0.0F, 0.0F), curve(0.125F, 44.9727F, -1.7675F, 1.7683F), curve(0.25F, -90.0F, 0.0F, 0.0F), curve(0.375F, 44.9727F, -1.7675F, 1.7683F), curve(0.5F, -90.0F, 0.0F, 0.0F))
            .move("left_front_leg", line(0.0F, -0.05F, 0.0F, 0.0F))
            .turn("left_hind_leg", curve(0.0F, 90.0F, 0.0F, 0.0F), curve(0.125F, -45.0F, 0.0F, 0.0F), curve(0.25F, 90.0F, 0.0F, 0.0F), curve(0.375F, -45.0F, 0.0F, 0.0F), curve(0.5F, 90.0F, 0.0F, 0.0F))
            .move("left_hind_leg", line(0.0F, -0.05F, 0.0F, 0.0F))
            .turn("right_hind_leg", curve(0.0F, -45.0F, 0.0F, 0.0F), curve(0.125F, 90.0F, 0.0F, 0.0F), curve(0.25F, -45.0F, 0.0F, 0.0F), curve(0.375F, 90.0F, 0.0F, 0.0F), curve(0.5F, -45.0F, 0.0F, 0.0F))
            .move("right_hind_leg", line(0.0F, 0.05F, 0.0F, 0.0F))
            .turn("left_ear", line(0.0F, 0.0F, -67.5F, 0.0F), line(0.5F, 0.0F, -67.5F, 0.0F))
            .turn("right_ear", line(0.0F, 0.0F, 67.5F, 0.0F), line(0.5F, 0.0F, 67.5F, 0.0F));

    private BabyCamelAnimations() {}
}
