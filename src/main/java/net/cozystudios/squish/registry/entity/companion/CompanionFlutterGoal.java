package net.cozystudios.squish.registry.entity.companion;

import net.minecraft.entity.ai.goal.FlyGoal;

public class CompanionFlutterGoal extends FlyGoal {

    private final FlyingCompanionEntity companion;

    public CompanionFlutterGoal(FlyingCompanionEntity companion) {
        super(companion, 0.7);
        this.companion = companion;
    }

    @Override
    public boolean canStart() {
        return this.companion.isTamed() && !this.companion.isLeashed() && super.canStart();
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
