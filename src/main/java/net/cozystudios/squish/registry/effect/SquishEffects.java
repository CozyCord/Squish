package net.cozystudios.squish.registry.effect;

import net.cozystudios.squish.loader.Platform;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
//? if >1.20.4 {
/*import net.minecraft.registry.entry.RegistryEntry;
*///?}

public final class SquishEffects {

    //? if <=1.20.4 {
    public static final StatusEffect SUGAR_RUSH = Platform.register(
            Registries.STATUS_EFFECT, SquishId.of("sugar_rush"), new SugarRushStatusEffect());
    //?} else {
    /*public static final RegistryEntry<StatusEffect> SUGAR_RUSH = Registry.registerReference(
            Registries.STATUS_EFFECT, SquishId.of("sugar_rush"), new SugarRushStatusEffect());
    *///?}

    private SquishEffects() {}

    public static void register() {
    }
}
