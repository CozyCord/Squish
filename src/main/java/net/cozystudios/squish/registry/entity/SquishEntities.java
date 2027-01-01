package net.cozystudios.squish.registry.entity;

import net.cozystudios.squish.util.SquishId;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

import java.util.function.BiConsumer;

public final class SquishEntities {

    public static final EntityType<BabyCreeperEntity> BABY_CREEPER = register("baby_creeper",
            EntityType.Builder.of(BabyCreeperEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.9f)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final EntityType<BabyIronGolemEntity> BABY_IRON_GOLEM = register("baby_iron_golem",
            EntityType.Builder.of(BabyIronGolemEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 0.95f)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .updateInterval(3));

    public static final EntityType<BabyEndermanEntity> BABY_ENDERMAN = register("baby_enderman",
            EntityType.Builder.of(BabyEndermanEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 1.0f)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final EntityType<BabySkeletonEntity> BABY_SKELETON = register("baby_skeleton",
            EntityType.Builder.of(BabySkeletonEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.9f)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final EntityType<BabyWardenEntity> BABY_WARDEN = register("baby_warden",
            EntityType.Builder.of(BabyWardenEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 1.0f)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final EntityType<BabyEnderDragonEntity> BABY_ENDER_DRAGON = register("baby_ender_dragon",
            EntityType.Builder.of(BabyEnderDragonEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 0.95f)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .updateInterval(2));

    public static final EntityType<DragonBreathCloudEntity> DRAGON_BREATH_CLOUD = register("dragon_breath_cloud",
            EntityType.Builder.<DragonBreathCloudEntity>of(DragonBreathCloudEntity::new, MobCategory.MISC)
                    .sized(2.6f, 0.5f)
                    .fireImmune()
                    .clientTrackingRange(6)
                    .updateInterval(20));

    public static final EntityType<BabyWitherEntity> BABY_WITHER = register("baby_wither",
            EntityType.Builder.of(BabyWitherEntity::new, MobCategory.CREATURE)
                    .sized(0.8f, 0.95f)
                    .eyeHeight(0.8f)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .updateInterval(2));

    public static final EntityType<BabyWitherSkullEntity> BABY_WITHER_SKULL = register("baby_wither_skull",
            EntityType.Builder.<BabyWitherSkullEntity>of(BabyWitherSkullEntity::new, MobCategory.MISC)
                    .sized(0.25f, 0.25f)
                    .fireImmune()
                    .clientTrackingRange(4)
                    .updateInterval(2));

    public static final EntityType<SquishEssenceEntity> SQUISH_ESSENCE = register("squish_essence", essence(SquishEssenceEntity::new));
    public static final EntityType<CandyEssenceEntity> EXPLOSIVE_ESSENCE = register("explosive_essence", candyEssence(CandyEssence.EXPLOSIVE));
    public static final EntityType<CandyEssenceEntity> POPPY_ESSENCE = register("poppy_essence", candyEssence(CandyEssence.POPPY));
    public static final EntityType<CandyEssenceEntity> ENDER_ESSENCE = register("ender_essence", candyEssence(CandyEssence.ENDER));
    public static final EntityType<CandyEssenceEntity> SKELLY_ESSENCE = register("skelly_essence", candyEssence(CandyEssence.SKELLY));
    public static final EntityType<CandyEssenceEntity> SCULK_ESSENCE = register("sculk_essence", candyEssence(CandyEssence.SCULK));
    public static final EntityType<CandyEssenceEntity> DRAGON_ESSENCE = register("dragon_essence", candyEssence(CandyEssence.DRAGON));
    public static final EntityType<CandyEssenceEntity> WITHER_ESSENCE = register("wither_essence", candyEssence(CandyEssence.WITHER));

    private SquishEntities() {}

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        //? if >=1.21.2 {
        /*EntityType<T> type = builder.build(ResourceKey.create(Registries.ENTITY_TYPE, SquishId.of(name)));
        *///?} else {
        EntityType<T> type = builder.build(name);
        //?}
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, SquishId.of(name), type);
    }

    private static <T extends Entity> EntityType.Builder<T> essence(EntityType.EntityFactory<T> factory) {
        return EntityType.Builder.of(factory, MobCategory.MISC).sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10);
    }

    private static EntityType.Builder<CandyEssenceEntity> candyEssence(CandyEssence essence) {
        return essence((type, world) -> new CandyEssenceEntity(essence, type, world));
    }

    public static void register() {
    }

    public static void registerAttributes(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier.Builder> attributes) {
        attributes.accept(BABY_CREEPER, BabyCreeperEntity.createBabyCreeperAttributes());
        attributes.accept(BABY_IRON_GOLEM, BabyIronGolemEntity.createBabyIronGolemAttributes());
        attributes.accept(BABY_ENDERMAN, BabyEndermanEntity.createBabyEndermanAttributes());
        attributes.accept(BABY_SKELETON, BabySkeletonEntity.createBabySkeletonAttributes());
        attributes.accept(BABY_WARDEN, BabyWardenEntity.createBabyWardenAttributes());
        attributes.accept(BABY_ENDER_DRAGON, BabyEnderDragonEntity.createBabyEnderDragonAttributes());
        attributes.accept(BABY_WITHER, BabyWitherEntity.createBabyWitherAttributes());
    }
}
