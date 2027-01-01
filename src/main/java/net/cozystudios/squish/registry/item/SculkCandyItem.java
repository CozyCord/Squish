package net.cozystudios.squish.registry.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SculkCandyItem extends SquishBaseItem {
    private static final int DURATION = 300;

    public SculkCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, DURATION, 2));
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, DURATION, 0));
        }
        return super.finishUsingItem(stack, world, user);
    }
}
