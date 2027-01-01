package net.cozystudios.squish.registry.item;

import net.cozystudios.squish.util.GameCompat;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

public class EnderCandyItem extends SquishBaseItem {
    public EnderCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            int additionalDuration = 1200;
            MobEffectInstance existingEffect = player.getEffect(MobEffects.NIGHT_VISION);
            if (existingEffect != null) {
                int newDuration = existingEffect.getDuration() + additionalDuration;
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, newDuration, 0));
            } else {
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, additionalDuration, 0));
            }

            teleportRandomly(player, world);
        }
        return super.finishUsingItem(stack, world, user);
    }

    private void teleportRandomly(Player player, Level world) {
        double startX = player.getX();
        double startY = player.getY();
        double startZ = player.getZ();

        for (int i = 0; i < 16; ++i) {
            double targetX = player.getX() + (world.getRandom().nextDouble() - 0.5) * 16.0;
            double targetY = Math.clamp(
                    player.getY() + (double)(world.getRandom().nextInt(16) - 8),
                    GameCompat.getBottom(world),
                    GameCompat.getTop(world)
            );
            double targetZ = player.getZ() + (world.getRandom().nextDouble() - 0.5) * 16.0;

            if (player.isPassenger()) {
                player.stopRiding();
            }

            Vec3 vec3d = player.position();
            if (GameCompat.randomTeleport(player, targetX, targetY, targetZ)) {
                world.gameEvent(GameEvent.TELEPORT, vec3d, GameEvent.Context.of(player));
                world.playSound(null, startX, startY, startZ, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
                player.playSound(SoundEvents.CHORUS_FRUIT_TELEPORT, 1.0F, 1.0F);
                break;
            }
        }
    }
}
