package net.cozystudios.squish.registry.entity.companion;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class CompanionMoveControl extends MoveControl {

    private final FlyingCompanionEntity companion;
    @Nullable
    private Vec3 steering;
    @Nullable
    private Entity facing;

    public CompanionMoveControl(FlyingCompanionEntity companion) {
        super(companion);
        this.companion = companion;
    }

    public void steer(Vec3 velocity, @Nullable Entity facing) {
        this.steering = velocity;
        this.facing = facing;
    }

    public void reset() {
        this.operation = Operation.WAIT;
        this.steering = null;
        this.facing = null;
    }

    @Override
    public void tick() {
        if (!this.companion.isFlying()) {
            this.steering = null;
            super.tick();
            return;
        }

        this.companion.setZza(0.0F);
        this.companion.setYya(0.0F);
        this.companion.setXxa(0.0F);

        Vec3 desired = this.steering != null ? this.steering : this.companion.adjustFlight(this.getPathVelocity());
        Vec3 heading = this.facing != null ? this.facing.position().subtract(this.companion.position()) : desired;
        this.reset();

        this.companion.setDeltaMovement(this.companion.getDeltaMovement().lerp(desired, 0.3));
        if (heading.horizontalDistanceSqr() > 1.0E-3) {
            float yaw = (float) (Mth.atan2(heading.z, heading.x) * Mth.RAD_TO_DEG) - 90.0F;
            this.companion.setYRot(this.rotlerp(this.companion.getYRot(), yaw, 25.0F));
        }
    }

    private Vec3 getPathVelocity() {
        if (this.operation != Operation.MOVE_TO) return Vec3.ZERO;
        Vec3 path = new Vec3(this.wantedX, this.wantedY, this.wantedZ).subtract(this.companion.position());
        double speed = this.speedModifier * this.companion.getAttributeValue(Attributes.FLYING_SPEED);
        return path.length() <= speed ? path : path.normalize().scale(speed);
    }
}
