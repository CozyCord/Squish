package net.cozystudios.squish.registry.entity.warden;

import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class SonicBoomGoal extends Goal {

    private static final int RELEASE_TICK = 26;

    private final BabyWardenEntity warden;
    private int ticks;

    public SonicBoomGoal(BabyWardenEntity warden) {
        this.warden = warden;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return !this.warden.isOrderedToSit() && this.warden.canSonicBoom(this.warden.getTarget());
    }

    @Override
    public boolean canContinueToUse() {
        return this.ticks < BabyWardenEntity.BOOM_DURATION && !this.warden.isOrderedToSit();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.ticks = 0;
        this.warden.getNavigation().stop();
        this.warden.chargeSonicBoom();
    }

    @Override
    public void tick() {
        LivingEntity target = this.warden.getTarget();
        if (target != null) this.warden.getLookControl().setLookAt(target, 30.0F, 30.0F);
        if (++this.ticks == RELEASE_TICK) this.warden.releaseSonicBoom();
    }

    @Override
    public void stop() {
        this.warden.finishSonicBoom();
    }
}
