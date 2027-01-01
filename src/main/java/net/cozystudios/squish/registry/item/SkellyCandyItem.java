package net.cozystudios.squish.registry.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SkellyCandyItem extends SquishBaseItem {
    public SkellyCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            int duration = 600;
            MobEffectInstance existingEffect = player.getEffect(MobEffects.DAMAGE_RESISTANCE);
            if (existingEffect != null) {
                int newDuration = existingEffect.getDuration() + duration;
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, newDuration, 0));
            } else {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, duration, 0));
            }
        }
        return super.finishUsingItem(stack, world, user);
    }
}
