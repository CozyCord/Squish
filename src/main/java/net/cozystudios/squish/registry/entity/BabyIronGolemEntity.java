package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.GameCompat;
import net.cozystudios.squish.util.SavedValues;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class BabyIronGolemEntity extends SquishBabyEntity {

    private boolean playerCreated;

    public BabyIronGolemEntity(EntityType<? extends TamableAnimal> type, Level world) {
        super(type, world);
    }

    public static AttributeSupplier.Builder createBabyIronGolemAttributes() {
        return GameCompat.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected Item getCandy() {
        return SquishItems.POPPY_CANDY;
    }

    @Override
    protected void playSitSound() {
        this.playSound(SoundEvents.IRON_GOLEM_STEP, 0.8f, 1.4f);
    }

    @Override
    protected double getWanderSpeed() {
        return 0.9;
    }

    public boolean isPlayerCreated() {
        return this.playerCreated;
    }

    public void setPlayerCreated(boolean playerCreated) {
        this.playerCreated = playerCreated;
    }

    @Override
    protected void save(SavedValues values) {
        values.putBoolean("PlayerCreated", this.playerCreated);
    }

    @Override
    protected void load(SavedValues values) {
        this.playerCreated = values.getBoolean("PlayerCreated");
    }
}
