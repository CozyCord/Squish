package net.cozystudios.squish.registry.entity.dragon;

import net.cozystudios.squish.event.HeadDragonHandler;
import net.cozystudios.squish.registry.entity.BabyEnderDragonEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class LandOnOwnerHeadGoal extends Goal {

    private static final int TIMEOUT = 140;

    private final BabyEnderDragonEntity dragon;
    @Nullable
    private ServerPlayer owner;
    private int ticks;

    public LandOnOwnerHeadGoal(BabyEnderDragonEntity dragon) {
        this.dragon = dragon;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
    }

    @Override
    public boolean canUse() {
        if (!this.dragon.isReadyToPerch() || this.dragon.getRandom().nextInt(30) != 0) return false;
        if (!(this.dragon.getOwner() instanceof ServerPlayer player) || !this.canLandOn(player)) return false;
        this.owner = player;
        return this.dragon.distanceToSqr(player) <= 100.0 && this.dragon.hasLineOfSight(player);
    }

    @Override
    public boolean canContinueToUse() {
        return this.owner != null && this.ticks < TIMEOUT && this.canLandOn(this.owner)
                && this.dragon.distanceToSqr(this.owner) <= 144.0 && (this.ticks % 20 != 0 || this.dragon.hasLineOfSight(this.owner));
    }

    private boolean canLandOn(ServerPlayer player) {
        return !this.dragon.isOrderedToSit() && !this.dragon.isLeashed() && !this.dragon.isPassenger() && !this.dragon.isBreathing()
                && this.dragon.getTarget() == null && HeadDragonHandler.canPerch(player)
                && player.level() == this.dragon.level();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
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

        Vec3 head = this.owner.position().add(0.0, this.owner.getBbHeight(), 0.0);
        Vec3 offset = head.subtract(this.dragon.position());

        if (offset.horizontalDistanceSqr() < 0.25 && offset.y > -0.8 && offset.y < 1.3) {
            HeadDragonHandler.perch(this.owner, this.dragon);
            return;
        }

        if (offset.lengthSqr() > 9.0) {
            if (this.ticks % 10 == 1) this.dragon.getNavigation().moveTo(head.x, head.y + 0.5, head.z, 1.0);
            return;
        }

        this.dragon.getNavigation().stop();
        double speed = Math.min(0.3, offset.length());
        double rise = offset.horizontalDistanceSqr() > 1.0 ? 0.4 : 0.0;
        this.dragon.steer(offset.add(0.0, rise, 0.0).normalize().scale(speed));
    }
}
