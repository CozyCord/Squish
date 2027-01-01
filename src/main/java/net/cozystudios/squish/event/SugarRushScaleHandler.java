package net.cozystudios.squish.event;

import net.cozystudios.squish.registry.effect.SquishEffects;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import virtuoel.pehkui.api.ScaleData;
import virtuoel.pehkui.api.ScaleModifier;
import virtuoel.pehkui.api.ScaleRegistries;
import virtuoel.pehkui.api.ScaleType;
import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.TypedScaleModifier;

public class SugarRushScaleHandler {

    private static final float SHRUNK = 0.5f;

    private static final ScaleModifier MODIFIER = ScaleRegistries.register(
            ScaleRegistries.SCALE_MODIFIERS, SquishId.of("sugar_rush"), new TypedScaleModifier(() -> SugarRushScaleHandler.TYPE));

    private static final ScaleType TYPE = ScaleRegistries.register(
            ScaleRegistries.SCALE_TYPES, SquishId.of("sugar_rush"),
            ScaleType.Builder.create().affectsDimensions().addDependentModifier(MODIFIER).build());

    public static void register() {
        ScaleTypes.BASE.getDefaultBaseValueModifiers().add(MODIFIER);
    }

    public static void tick(MinecraftServer server) {
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            boolean hasEffect = player.hasStatusEffect(SquishEffects.SUGAR_RUSH);
            ScaleData rush = TYPE.getScaleData(player);

            if (!hasEffect && rush.getBaseScale() != 1.0f) {
                rush.setScale(1.0f);
            } else if (hasEffect && rush.getBaseScale() == 1.0f) {
                ScaleData base = ScaleTypes.BASE.getScaleData(player);
                if (base.getBaseScale() == SHRUNK) {
                    base.setScale(1.0f);
                    rush.setScale(SHRUNK);
                }
            }
        }
    }

    public static void shrink(PlayerEntity player) {
        TYPE.getScaleData(player).setScale(SHRUNK);
    }
}
