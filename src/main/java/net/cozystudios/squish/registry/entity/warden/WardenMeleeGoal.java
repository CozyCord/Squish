package net.cozystudios.squish.registry.entity.warden;

import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class WardenMeleeGoal extends MeleeAttackGoal {

    public WardenMeleeGoal(BabyWardenEntity warden) {
        super(warden, 1.2, true);
    }

    @Override
    protected boolean canPerformAttack(LivingEntity target) {
        double reach = this.mob.getBbWidth() * 2.0F;
        return this.isTimeToAttack() && this.mob.distanceToSqr(target) <= reach * reach + target.getBbWidth();
    }
}
