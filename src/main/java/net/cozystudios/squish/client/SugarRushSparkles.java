package net.cozystudios.squish.client;

import net.cozystudios.squish.registry.effect.SquishEffects;
import net.cozystudios.squish.registry.effect.SugarRushStatusEffect;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;

public final class SugarRushSparkles {

    private SugarRushSparkles() {}

    public static void tick(Minecraft client) {
        Player player = client.player;
        if (player == null || client.isPaused() || !player.hasEffect(SquishEffects.SUGAR_RUSH)) return;
        RandomSource random = player.getRandom();
        player.level().addParticle(GameCompat.dust(SugarRushStatusEffect.getSparkleColor()),
                player.getX() + (random.nextDouble() - 0.5) * 0.6,
                player.getY(0.6) + random.nextDouble() * 0.5,
                player.getZ() + (random.nextDouble() - 0.5) * 0.6,
                0.0, 0.02, 0.0);
    }
}
