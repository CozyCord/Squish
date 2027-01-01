package net.cozystudios.squish.registry.entity.companion;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.control.MoveControl;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

public class CompanionMoveControl extends MoveControl {

    private final FlyingCompanionEntity companion;
    @Nullable
    private Vec3d steering;
    @Nullable
    private Entity facing;

    public CompanionMoveControl(FlyingCompanionEntity companion) {
        super(companion);
        this.companion = companion;
    }

    public void steer(Vec3d velocity, @Nullable Entity facing) {
        this.steering = velocity;
        this.facing = facing;
    }

    public void reset() {
        this.state = State.WAIT;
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

        this.companion.setForwardSpeed(0.0F);
        this.companion.setUpwardSpeed(0.0F);
        this.companion.setSidewaysSpeed(0.0F);

        Vec3d desired = this.steering != null ? this.steering : this.companion.adjustFlight(this.getPathVelocity());
        Vec3d heading = this.facing != null ? this.facing.getPos().subtract(this.companion.getPos()) : desired;
        this.reset();

        this.companion.setVelocity(this.companion.getVelocity().lerp(desired, 0.3));
        if (heading.horizontalLengthSquared() > 1.0E-3) {
            float yaw = (float) (MathHelper.atan2(heading.z, heading.x) * MathHelper.DEGREES_PER_RADIAN) - 90.0F;
            this.companion.setYaw(this.wrapDegrees(this.companion.getYaw(), yaw, 25.0F));
        }
    }

    private Vec3d getPathVelocity() {
        if (this.state != State.MOVE_TO) return Vec3d.ZERO;
        Vec3d path = new Vec3d(this.targetX, this.targetY, this.targetZ).subtract(this.companion.getPos());
        double speed = this.speed * this.companion.getAttributeValue(EntityAttributes.GENERIC_FLYING_SPEED);
        return path.length() <= speed ? path : path.normalize().multiply(speed);
    }
}
