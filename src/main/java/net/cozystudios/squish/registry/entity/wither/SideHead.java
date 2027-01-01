package net.cozystudios.squish.registry.entity.wither;

import net.cozystudios.squish.registry.entity.BabyWitherEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SideHead {

    private static final double RANGE = 8.0;
    private static final float INNER_LIMIT = -14.0F;
    private static final float OUTER_LIMIT = 45.0F;
    private static final float GIVE_UP = 30.0F;

    private final BabyWitherEntity wither;
    private final int side;
    @Nullable
    private LivingEntity interest;
    private int countdown;
    private float yaw;
    private float lastYaw;
    private float pitch;
    private float lastPitch;
    private float focus;
    private float lastFocus;

    public SideHead(BabyWitherEntity wither, int side) {
        this.wither = wither;
        this.side = side;
    }

    public void tick() {
        this.lastYaw = this.yaw;
        this.lastPitch = this.pitch;
        this.lastFocus = this.focus;

        if (--this.countdown <= 0) {
            this.countdown = 40 + this.wither.getRandom().nextInt(80);
            this.interest = this.pickInterest();
        }

        boolean focused = this.interest != null && this.lookAt(this.interest);
        this.focus = MathHelper.clamp(this.focus + (focused ? 0.08F : -0.08F), 0.0F, 1.0F);
    }

    @Nullable
    private LivingEntity pickInterest() {
        if (this.wither.getRandom().nextInt(4) == 0) return null;
        List<LivingEntity> nearby = this.wither.getWorld().getEntitiesByClass(LivingEntity.class,
                this.wither.getBoundingBox().expand(RANGE), entity -> entity != this.wither && !entity.isSpectator() && !entity.isInvisible());
        return nearby.isEmpty() ? null : nearby.get(this.wither.getRandom().nextInt(nearby.size()));
    }

    private boolean lookAt(LivingEntity entity) {
        if (entity.isRemoved() || !entity.isAlive()) return false;
        Vec3d offset = entity.getEyePos().subtract(this.wither.getSideHeadPos(this.side));
        double distance = offset.horizontalLength();
        if (distance > RANGE * 1.5 || distance < 0.3) return false;

        float heading = (float) (MathHelper.atan2(offset.z, offset.x) * MathHelper.DEGREES_PER_RADIAN) - 90.0F;
        float outward = MathHelper.wrapDegrees(heading - this.wither.bodyYaw) * this.side;
        if (outward < INNER_LIMIT - GIVE_UP || outward > OUTER_LIMIT + GIVE_UP) return false;

        float wantedYaw = MathHelper.clamp(outward, INNER_LIMIT, OUTER_LIMIT) * this.side;
        float wantedPitch = MathHelper.clamp((float) (-MathHelper.atan2(offset.y, distance) * MathHelper.DEGREES_PER_RADIAN), -30.0F, 30.0F);
        this.yaw += (wantedYaw - this.yaw) * 0.2F;
        this.pitch += (wantedPitch - this.pitch) * 0.2F;
        return true;
    }

    public float getYaw(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastYaw, this.yaw);
    }

    public float getPitch(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastPitch, this.pitch);
    }

    public float getFocus(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.lastFocus, this.focus);
    }
}
