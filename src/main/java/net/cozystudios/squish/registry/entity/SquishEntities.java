package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.loader.Platform;
import com.google.common.collect.ImmutableSet;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.registry.Registries;
import net.minecraft.resource.featuretoggle.FeatureFlags;

import java.util.function.BiConsumer;

public final class SquishEntities {

    public static final EntityType<BabyCreeperEntity> BABY_CREEPER = register("baby_creeper",
            BabyCreeperEntity::new, SpawnGroup.CREATURE, EntityDimensions.fixed(0.6f, 0.9f), false, 8, 3);

    public static final EntityType<BabyIronGolemEntity> BABY_IRON_GOLEM = register("baby_iron_golem",
            BabyIronGolemEntity::new, SpawnGroup.CREATURE, EntityDimensions.fixed(0.7f, 0.95f), true, 10, 3);

    public static final EntityType<BabyEndermanEntity> BABY_ENDERMAN = register("baby_enderman",
            BabyEndermanEntity::new, SpawnGroup.CREATURE, EntityDimensions.fixed(0.5f, 1.0f), false, 8, 3);

    public static final EntityType<BabySkeletonEntity> BABY_SKELETON = register("baby_skeleton",
            BabySkeletonEntity::new, SpawnGroup.CREATURE, EntityDimensions.fixed(0.5f, 0.9f), false, 8, 3);

    public static final EntityType<BabyWardenEntity> BABY_WARDEN = register("baby_warden",
            BabyWardenEntity::new, SpawnGroup.CREATURE, EntityDimensions.fixed(0.7f, 1.0f), true, 8, 3);

    public static final EntityType<BabyEnderDragonEntity> BABY_ENDER_DRAGON = register("baby_ender_dragon",
            BabyEnderDragonEntity::new, SpawnGroup.CREATURE, EntityDimensions.fixed(0.7f, 0.95f), true, 8, 2);

    public static final EntityType<DragonBreathCloudEntity> DRAGON_BREATH_CLOUD = register("dragon_breath_cloud",
            DragonBreathCloudEntity::new, SpawnGroup.MISC, EntityDimensions.changing(2.6f, 0.5f), true, 6, 20);

    public static final EntityType<BabyWitherEntity> BABY_WITHER = register("baby_wither",
            BabyWitherEntity::new, SpawnGroup.CREATURE, EntityDimensions.fixed(0.8f, 0.95f), true, 8, 2);

    public static final EntityType<BabyWitherSkullEntity> BABY_WITHER_SKULL = register("baby_wither_skull",
            BabyWitherSkullEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), true, 4, 2);

    public static final EntityType<SquishEssenceEntity> SQUISH_ESSENCE = register("squish_essence",
            SquishEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    public static final EntityType<ExplosiveEssenceEntity> EXPLOSIVE_ESSENCE = register("explosive_essence",
            ExplosiveEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    public static final EntityType<PoppyEssenceEntity> POPPY_ESSENCE = register("poppy_essence",
            PoppyEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    public static final EntityType<EnderEssenceEntity> ENDER_ESSENCE = register("ender_essence",
            EnderEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    public static final EntityType<SkellyEssenceEntity> SKELLY_ESSENCE = register("skelly_essence",
            SkellyEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    public static final EntityType<SculkEssenceEntity> SCULK_ESSENCE = register("sculk_essence",
            SculkEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    public static final EntityType<DragonEssenceEntity> DRAGON_ESSENCE = register("dragon_essence",
            DragonEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    public static final EntityType<WitherEssenceEntity> WITHER_ESSENCE = register("wither_essence",
            WitherEssenceEntity::new, SpawnGroup.MISC, EntityDimensions.fixed(0.25f, 0.25f), false, 4, 10);

    private SquishEntities() {}

    private static <T extends Entity> EntityType<T> register(String name, EntityType.EntityFactory<T> factory, SpawnGroup group,
                                                             EntityDimensions dimensions, boolean fireImmune, int range, int interval) {
        return Platform.register(Registries.ENTITY_TYPE, SquishId.of(name), new EntityType<>(factory, group, true, true, fireImmune, true,
                ImmutableSet.of(), dimensions, range, interval, FeatureFlags.VANILLA_FEATURES));
    }

    public static void register() {
    }

    public static void registerAttributes(BiConsumer<EntityType<? extends LivingEntity>, DefaultAttributeContainer.Builder> attributes) {
        attributes.accept(BABY_CREEPER, BabyCreeperEntity.createBabyCreeperAttributes());
        attributes.accept(BABY_IRON_GOLEM, BabyIronGolemEntity.createBabyIronGolemAttributes());
        attributes.accept(BABY_ENDERMAN, BabyEndermanEntity.createBabyEndermanAttributes());
        attributes.accept(BABY_SKELETON, BabySkeletonEntity.createBabySkeletonAttributes());
        attributes.accept(BABY_WARDEN, BabyWardenEntity.createBabyWardenAttributes());
        attributes.accept(BABY_ENDER_DRAGON, BabyEnderDragonEntity.createBabyEnderDragonAttributes());
        attributes.accept(BABY_WITHER, BabyWitherEntity.createBabyWitherAttributes());
    }
}
