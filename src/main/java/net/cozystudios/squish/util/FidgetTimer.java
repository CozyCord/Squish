package net.cozystudios.squish.util;

import net.minecraft.util.RandomSource;

public final class FidgetTimer<F extends Enum<F> & FidgetTimer.Fidget> {
    private final F[] fidgets;
    private final int rarity;
    private F fidget;
    private int ticks;

    public FidgetTimer(F[] fidgets, int rarity) {
        this.fidgets = fidgets;
        this.rarity = rarity;
        this.fidget = fidgets[0];
    }

    public void tick(boolean relaxed, RandomSource random) {
        if (this.ticks > 0) {
            this.ticks--;
        } else if (relaxed && random.nextInt(this.rarity) == 0) {
            this.fidget = this.fidgets[random.nextInt(this.fidgets.length)];
            this.ticks = this.fidget.getDuration();
        }
    }

    public F getFidget() {
        return this.fidget;
    }

    public float getTime(float tickDelta) {
        return this.ticks <= 0 ? 0.0F : (this.fidget.getDuration() - this.ticks + tickDelta) / 20.0F;
    }

    public interface Fidget {
        int getDuration();
    }
}
