package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.registry.item.SquishItems;
import net.cozystudios.squish.util.GameCompat;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public enum CandyEssence {
    EXPLOSIVE(() -> SquishEntities.EXPLOSIVE_ESSENCE, () -> SquishItems.EXPLOSIVE_ESSENCE, () -> SquishItems.EXPLOSIVE_CANDY,
            0xFF8000, SoundEvents.FIREWORK_ROCKET_BLAST, 0.8F, 1.2F, null),
    POPPY(() -> SquishEntities.POPPY_ESSENCE, () -> SquishItems.POPPY_ESSENCE, () -> SquishItems.POPPY_CANDY,
            0xE63333, GameCompat.FLOWERING_AZALEA_PLACE, 0.8F, 1.2F, null),
    ENDER(() -> SquishEntities.ENDER_ESSENCE, () -> SquishItems.ENDER_ESSENCE, () -> SquishItems.ENDER_CANDY,
            0x800080, SoundEvents.ENDERMAN_TELEPORT, 0.8F, 1.2F, new Burst(ParticleTypes.PORTAL, 20, 0.5)),
    SKELLY(() -> SquishEntities.SKELLY_ESSENCE, () -> SquishItems.SKELLY_ESSENCE, () -> SquishItems.SKELLY_CANDY,
            0xE6E6D9, SoundEvents.SKELETON_AMBIENT, 0.8F, 1.2F, new Burst(ParticleTypes.SMOKE, 15, 0.02)),
    SCULK(() -> SquishEntities.SCULK_ESSENCE, () -> SquishItems.SCULK_ESSENCE, () -> SquishItems.SCULK_CANDY,
            0x009194, SoundEvents.SCULK_CATALYST_BLOOM, 0.8F, 1.2F, new Burst(ParticleTypes.SCULK_SOUL, 8, 0.03)),
    DRAGON(() -> SquishEntities.DRAGON_ESSENCE, () -> SquishItems.DRAGON_ESSENCE, () -> SquishItems.DRAGON_CANDY,
            0xCC00FA, SoundEvents.ENDER_DRAGON_FLAP, 0.5F, 1.8F, new Burst(GameCompat.DRAGON_BREATH, 8, 0.03)),
    WITHER(() -> SquishEntities.WITHER_ESSENCE, () -> SquishItems.WITHER_ESSENCE, () -> SquishItems.WITHER_CANDY,
            0x29212E, SoundEvents.SPLASH_POTION_BREAK, 0.8F, 0.7F, new Burst(ParticleTypes.SOUL, 8, 0.03));

    private final Supplier<EntityType<CandyEssenceEntity>> projectile;
    private final Supplier<Item> item;
    private final Supplier<Item> candy;
    private final int color;
    private final SoundEvent sound;
    private final float volume;
    private final float pitch;
    @Nullable
    private final Burst burst;

    CandyEssence(Supplier<EntityType<CandyEssenceEntity>> projectile, Supplier<Item> item, Supplier<Item> candy,
                 int color, SoundEvent sound, float volume, float pitch, @Nullable Burst burst) {
        this.projectile = projectile;
        this.item = item;
        this.candy = candy;
        this.color = color;
        this.sound = sound;
        this.volume = volume;
        this.pitch = pitch;
        this.burst = burst;
    }

    public CandyEssenceEntity createProjectile(Level world) {
        return new CandyEssenceEntity(this, this.projectile.get(), world);
    }

    public SoundEvent getThrowSound() {
        return switch (this) {
            case ENDER -> SoundEvents.ENDER_PEARL_THROW;
            case SKELLY -> SoundEvents.SKELETON_SHOOT;
            default -> SoundEvents.SPLASH_POTION_THROW;
        };
    }

    public Item getItem() {
        return this.item.get();
    }

    public Item getCandy() {
        return this.candy.get();
    }

    public int getColor() {
        return this.color;
    }

    public SoundEvent getSound() {
        return this.sound;
    }

    public float getVolume() {
        return this.volume;
    }

    public float getPitch() {
        return this.pitch;
    }

    @Nullable
    public Burst getBurst() {
        return this.burst;
    }

    public record Burst(ParticleOptions particle, int count, double speed) {
    }
}
