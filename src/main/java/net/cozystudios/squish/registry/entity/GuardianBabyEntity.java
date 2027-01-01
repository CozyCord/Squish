package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.util.SavedValues;
import net.cozystudios.squish.util.VoidRescue;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;

public abstract class GuardianBabyEntity extends SquishBabyEntity {

    private final VoidRescue voidRescue = new VoidRescue(this);

    protected GuardianBabyEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    public abstract void dropKeepsake();

    protected boolean isThreat(LivingEntity entity) {
        if (this.isOrderedToSit() || !(entity instanceof Enemy)) return false;
        if (!(entity instanceof NeutralMob angerable)) return true;
        LivingEntity victim = angerable.getTarget();
        return victim != null && (victim == this || victim == this.getOwner());
    }

    @Override
    protected boolean healsWithCandy() {
        return true;
    }

    @Override
    protected void toggleSitting() {
        super.toggleSitting();
        this.jumping = false;
        this.navigation.stop();
        this.setTarget(null);
    }

    @Override
    protected boolean isImmobile() {
        return super.isImmobile() || this.isBusy();
    }

    @Override
    public boolean isPushable() {
        return !this.isBusy() && super.isPushable();
    }

    private boolean isShielded(DamageSource source) {
        return this.isBusy() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY);
    }

    //? if >=1.21.2 {
    /*@Override
    public boolean isInvulnerableTo(ServerLevel world, DamageSource source) {
        return this.isShielded(source) || super.isInvulnerableTo(world, source);
    }

    @Override
    public boolean hurtServer(ServerLevel world, DamageSource source, float amount) {
        if (this.isInvulnerableTo(world, source)) return false;
        this.setOrderedToSit(false);
        return super.hurtServer(world, source, amount);
    }
    *///?} else {
    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return this.isShielded(source) || super.isInvulnerableTo(source);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) return false;
        if (!this.level().isClientSide()) this.setOrderedToSit(false);
        return super.hurt(source, amount);
    }
    //?}

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide()) this.voidRescue.tick();
    }

    @Override
    protected void onBelowWorld() {
        if (!(this.level() instanceof ServerLevel world) || this.voidRescue.rescue(world)) return;
        this.escapeVoid();
    }

    protected void escapeVoid() {
        this.setOrderedToSit(false);
        this.setDeltaMovement(0.0, 1.5, 0.0);
    }

    @Override
    public void die(DamageSource source) {
        if (!this.level().isClientSide() && !this.isRemoved() && !this.dead) this.dropKeepsake();
        super.die(source);
    }

    @Override
    protected void save(SavedValues values) {
        this.voidRescue.save(values);
    }

    @Override
    protected void load(SavedValues values) {
        this.voidRescue.load(values);
    }
}
