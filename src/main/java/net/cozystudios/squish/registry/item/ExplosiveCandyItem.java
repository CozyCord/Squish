package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.util.GameCompat;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ExplosiveCandyItem extends SquishBaseItem {

    private static final Map<UUID, Integer> PENDING_EXPLOSIONS = new ConcurrentHashMap<>();
    private static final int EXPLOSION_DELAY_TICKS = 50;

    public ExplosiveCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.CREEPER_PRIMED, SoundSource.PLAYERS,
                    1.0F, 1.0F);

            int explosionTime = world.getServer().getTickCount() + EXPLOSION_DELAY_TICKS;
            PENDING_EXPLOSIONS.put(player.getUUID(), explosionTime);
        }
        return super.finishUsingItem(stack, world, user);
    }

    public static void tickExplosions(MinecraftServer server) {
        PENDING_EXPLOSIONS.entrySet().removeIf(entry -> {
            ServerPlayer player = server.getPlayerList().getPlayer(entry.getKey());
            if (player == null || !player.isAlive()) return true;
            if (server.getTickCount() < entry.getValue()) return false;

            triggerExplosion(GameCompat.getWorld(player), player);
            return true;
        });
    }

    public static void clearExplosions(MinecraftServer server) {
        PENDING_EXPLOSIONS.clear();
    }

    private static void triggerExplosion(ServerLevel world, Player player) {
        world.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS,
                1.0F, 1.0F);

        world.sendParticles(ParticleTypes.EXPLOSION_EMITTER,
                player.getX(), player.getY() + 1, player.getZ(),
                1, 0, 0, 0, 0);

        if (!player.getAbilities().invulnerable && player.getHealth() > 1.0F) {
            player.setHealth(1.0F);
        }

        player.setDeltaMovement(player.getDeltaMovement().add(0, 0.5, 0));
        GameCompat.syncVelocity(player);
    }
}
