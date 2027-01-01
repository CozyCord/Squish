package net.cozystudios.squish.registry.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class WitherCandyItem extends SquishBaseItem {
    private static final int ABSORPTION_DURATION = 300;
    private static final int WITHER_DURATION = 100;

    public WitherCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, ABSORPTION_DURATION, 3));
            player.addEffect(new MobEffectInstance(MobEffects.WITHER, WITHER_DURATION, 0));
        }
        return super.finishUsingItem(stack, world, user);
    }
}
