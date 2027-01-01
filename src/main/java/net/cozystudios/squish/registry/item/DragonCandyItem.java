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
import net.minecraft.world.phys.Vec3;

public class DragonCandyItem extends SquishBaseItem {
    private static final int DURATION = 300;
    private static final double LAUNCH_SPEED = 1.3;

    public DragonCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            Vec3 velocity = player.getDeltaMovement();
            player.stopRiding();
            player.setDeltaMovement(velocity.x, LAUNCH_SPEED, velocity.z);
            GameCompat.syncVelocity(player);
            player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, DURATION, 0));
            world.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ENDER_DRAGON_FLAP, SoundSource.PLAYERS, 0.8F, 1.4F);
        }
        return super.finishUsingItem(stack, world, user);
    }
}
