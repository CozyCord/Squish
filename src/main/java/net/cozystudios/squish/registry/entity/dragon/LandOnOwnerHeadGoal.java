package net.cozystudios.squish.registry.entity.dragon;

import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class LandOnOwnerHeadGoal extends Goal {

    private static final int TIMEOUT = 140;

    private final BabyEnderDragonEntity dragon;
    @Nullable
    private ServerPlayerEntity owner;
    private int ticks;

    public LandOnOwnerHeadGoal(BabyEnderDragonEntity dragon) {
        this.dragon = dragon;
        this.setControls(EnumSet.of(Control.MOVE, Control.LOOK, Control.JUMP));
    }

    @Override
    public boolean canStart() {
        if (!this.dragon.isReadyToPerch() || this.dragon.getRandom().nextInt(30) != 0) return false;
        if (!(this.dragon.getOwner() instanceof ServerPlayerEntity player) || !this.canLandOn(player)) return false;
        this.owner = player;
        return this.dragon.squaredDistanceTo(player) <= 100.0 && this.dragon.canSee(player);
    }

    @Override
    public boolean shouldContinue() {
        return this.owner != null && this.ticks < TIMEOUT && this.canLandOn(this.owner)
                && this.dragon.squaredDistanceTo(this.owner) <= 144.0 && (this.ticks % 20 != 0 || this.dragon.canSee(this.owner));
    }

    private boolean canLandOn(ServerPlayerEntity player) {
        return !this.dragon.isSitting() && !this.dragon.isLeashed() && !this.dragon.hasVehicle() && !this.dragon.isBreathing()
                && this.dragon.getTarget() == null && HeadDragonHandler.canPerch(player)
                && player.getWorld() == this.dragon.getWorld();
    }

    @Override
    public boolean shouldRunEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.ticks = 0;
    }

    @Override
    public void stop() {
        this.owner = null;
        this.dragon.getNavigation().stop();
        if (!this.dragon.isRemoved()) this.dragon.setPerchCooldown(100);
    }

    @Override
    public void tick() {
        if (this.owner == null) return;
        this.ticks++;
        this.dragon.requestFlight();

        Vec3d head = this.owner.getPos().add(0.0, this.owner.getHeight(), 0.0);
        Vec3d offset = head.subtract(this.dragon.getPos());

        if (offset.horizontalLengthSquared() < 0.25 && offset.y > -0.8 && offset.y < 1.3) {
            HeadDragonHandler.perch(this.owner, this.dragon);
            return;
        }

        if (offset.lengthSquared() > 9.0) {
            if (this.ticks % 10 == 1) this.dragon.getNavigation().startMovingTo(head.x, head.y + 0.5, head.z, 1.0);
            return;
        }

        this.dragon.getNavigation().stop();
        double speed = Math.min(0.3, offset.length());
        double rise = offset.horizontalLengthSquared() > 1.0 ? 0.4 : 0.0;
        this.dragon.steer(offset.add(0.0, rise, 0.0).normalize().multiply(speed));
    }
}
