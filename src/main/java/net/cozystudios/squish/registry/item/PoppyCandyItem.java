package net.cozystudios.squish.registry.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PoppyCandyItem extends SquishBaseItem {
    public PoppyCandyItem(Properties settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity user) {
        if (!world.isClientSide() && user instanceof Player player) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 600, 1));
        }
        return super.finishUsingItem(stack, world, user);
    }
}
