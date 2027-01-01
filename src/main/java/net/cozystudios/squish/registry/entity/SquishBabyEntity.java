package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.registry.item.SquishBaseItem;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SavedValues;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}

public abstract class SquishBabyEntity extends TamableAnimal {

    protected static final byte HEARTS_STATUS = 7;

    private float sitProgress;
    private float lastSitProgress;

    protected SquishBabyEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    protected abstract Item getCandy();

    protected abstract void playSitSound();

    protected double getWanderSpeed() {
        return 1.0;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new FollowOwnerGoal(this, 1.0, 3.0f, 1.0f));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, this.getWanderSpeed()));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0f));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    public float getSitProgress(float tickDelta) {
        return Mth.lerp(tickDelta, this.lastSitProgress, this.sitProgress);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide()) return;
        this.lastSitProgress = this.sitProgress;
        this.sitProgress = Math.clamp(this.sitProgress + (this.isInSittingPose() ? 0.1f : -0.1f), 0.0f, 1.0f);
    }

    protected void toggleSitting() {
        this.setOrderedToSit(!this.isOrderedToSit());
    }

    protected boolean isBusy() {
        return false;
    }

    protected boolean healsWithCandy() {
        return false;
    }

    protected void onTamed() {
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (this.isBusy() || player.isShiftKeyDown() && held.is(SquishItems.BITTER_CANDY)) return InteractionResult.PASS;

        if (this.isTame() && this.isOwnedBy(player)) {
            if (this.healsWithCandy() && held.is(this.getCandy()) && this.getHealth() < this.getMaxHealth()) {
                if (!this.level().isClientSide()) {
                    held.consume(1, player);
                    this.heal(20.0f);
                    this.playSound(GameCompat.EAT_SOUND, 0.6f, 1.4f);
                    this.level().broadcastEntityEvent(this, HEARTS_STATUS);
                }
                return GameCompat.success(this.level());
            }

            if (SquishBaseItem.isEdible(held)) return InteractionResult.PASS;

            if (!this.level().isClientSide()) {
                this.toggleSitting();
                this.playSitSound();
            }
            return GameCompat.success(this.level());
        }

        if (!this.isTame() && held.is(this.getCandy())) {
            if (!this.level().isClientSide()) {
                held.consume(1, player);
                this.tame(player);
                this.setOrderedToSit(false);
                this.onTamed();
                this.playSound(SoundEvents.PLAYER_LEVELUP, 0.6f, 1.7f);
                this.level().broadcastEntityEvent(this, HEARTS_STATUS);
            }
            return InteractionResult.SUCCESS;
        }

        return super.mobInteract(player, hand);
    }

    @Nullable
    @Override
    public LivingEntity getOwner() {
        LivingEntity owner = super.getOwner();
        return owner != null && owner.level() == this.level() ? owner : null;
    }

    @Override
    public boolean canBeLeashed() {
        return this.isTame();
    }

    //? if >=1.21.6 {
    /*@Override
    public boolean canHaveALeashAttachedTo(Entity holder) {
        return (!(holder instanceof Player player) || this.isOwnedBy(player)) && super.canHaveALeashAttachedTo(holder);
    }
    *///?}

    protected void save(SavedValues values) {
    }

    protected void load(SavedValues values) {
    }

    //? if >=1.21.6 {
    /*@Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        this.save(new SavedValues(output));
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.load(new SavedValues(input));
    }
    *///?} else {
    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        this.save(new SavedValues(nbt));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
        this.load(new SavedValues(nbt));
    }
    //?}

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel world, AgeableMob otherParent) {
        return null;
    }

    //? if >=26.2 {
    /*@Override
    public int getAge() {
        return this.getBabyStartAge();
    }
    *///?} else {
    @Override
    public boolean isBaby() {
        return true;
    }
    //?}

    @Override
    public float getAgeScale() {
        return 1.0f;
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }
}
