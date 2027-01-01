package net.cozystudios.squish.registry.entity.warden;

import net.cozystudios.squish.registry.entity.BabyWardenEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.Goal;

import java.util.EnumSet;

public class SonicBoomGoal extends Goal {

    private static final int RELEASE_TICK = 26;

    private final BabyWardenEntity warden;
    private int ticks;

    public SonicBoomGoal(BabyWardenEntity warden) {
        this.warden = warden;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK));
    }

    @Override
    public boolean canStart() {
        return !this.warden.isSitting() && this.warden.canSonicBoom(this.warden.getTarget());
    }

    @Override
    public boolean shouldContinue() {
        return this.ticks < BabyWardenEntity.BOOM_DURATION && !this.warden.isSitting();
    }

    @Override
    public boolean shouldRunEveryTick() {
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
        if (target != null) this.warden.getLookControl().lookAt(target, 30.0F, 30.0F);
        if (++this.ticks == RELEASE_TICK) this.warden.releaseSonicBoom();
    }

    @Override
    public void stop() {
        this.warden.finishSonicBoom();
    }
}
