package net.cozystudios.squish.registry.effect;

import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.awt.Color;

public class SugarRushStatusEffect extends MobEffect {

    private static final long SPARKLE_CYCLE = 3000L;
    private static final long SWIRL_CYCLE = 1200L;

    public SugarRushStatusEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xdf3c73);
        this.modify(Attributes.SCALE, -0.5);
        this.modify(Attributes.MOVEMENT_SPEED, -0.05);
        this.modify(Attributes.ATTACK_SPEED, 0.5);
        this.modify(Attributes.STEP_HEIGHT, -0.5);
        this.modify(Attributes.BLOCK_INTERACTION_RANGE, -0.5);
        this.modify(Attributes.ENTITY_INTERACTION_RANGE, -0.5);
        this.modify(Attributes.SAFE_FALL_DISTANCE, -0.5);
        this.modify(Attributes.FALL_DAMAGE_MULTIPLIER, 1.0);
    }

    private void modify(Holder<Attribute> attribute, double amount) {
        this.addAttributeModifier(attribute, SquishId.of("sugar_rush"), amount, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    }

    private static int getRainbow(long cycle) {
        return Color.HSBtoRGB((System.currentTimeMillis() % cycle) / (float) cycle, 0.9F, 1.0F) & 0xFFFFFF;
    }

    public static int getSparkleColor() {
        return getRainbow(SPARKLE_CYCLE);
    }

    @Override
    public void addAttributeModifiers(AttributeMap attributes, int amplifier) {
        super.addAttributeModifiers(attributes, 0);
    }

    @Override
    public int getColor() {
        return getRainbow(SWIRL_CYCLE);
    }

    @Override
    public ParticleOptions createParticleOptions(MobEffectInstance effect) {
        return ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, (effect.isAmbient() ? 38 : 255) << 24 | this.getColor());
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Sugar Rush").withStyle(style -> style.withBold(true).withColor(getSparkleColor()));
    }
}
