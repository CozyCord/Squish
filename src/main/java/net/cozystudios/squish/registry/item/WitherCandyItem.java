package net.cozystudios.squish.registry.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class WitherCandyItem extends SquishBaseItem {
    private static final int ABSORPTION_DURATION = 300;
    private static final int WITHER_DURATION = 100;

    public WitherCandyItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (!world.isClient && user instanceof PlayerEntity player) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, ABSORPTION_DURATION, 3));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, WITHER_DURATION, 0));
        }
        return super.finishUsing(stack, world, user);
    }
}
