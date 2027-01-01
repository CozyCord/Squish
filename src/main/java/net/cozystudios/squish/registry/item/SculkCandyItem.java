package net.cozystudios.squish.registry.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class SculkCandyItem extends SquishBaseItem {
    private static final int DURATION = 300;

    public SculkCandyItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (!world.isClient && user instanceof PlayerEntity player) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, DURATION, 2));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, DURATION, 0));
        }
        return super.finishUsing(stack, world, user);
    }
}
