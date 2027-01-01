package net.cozystudios.squish.registry.effect;

import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public final class SquishEffects {

    public static final Holder<MobEffect> SUGAR_RUSH = Registry.registerForHolder(
            BuiltInRegistries.MOB_EFFECT, SquishId.of("sugar_rush"), new SugarRushStatusEffect());

    private SquishEffects() {}

    public static void register() {
    }
}
