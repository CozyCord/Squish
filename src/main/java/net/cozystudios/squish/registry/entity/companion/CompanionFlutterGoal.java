package net.cozystudios.squish.registry.entity.companion;

import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;

public class CompanionFlutterGoal extends WaterAvoidingRandomFlyingGoal {

    private final FlyingCompanionEntity companion;

    public CompanionFlutterGoal(FlyingCompanionEntity companion) {
        super(companion, 0.7);
        this.companion = companion;
    }

    @Override
    public boolean canUse() {
        return this.companion.isTame() && !this.companion.isLeashed() && super.canUse();
    }

    @Override
    public void start() {
        this.companion.requestFlight();
        super.start();
    }

    @Override
    public void tick() {
        this.companion.requestFlight();
    }
}
