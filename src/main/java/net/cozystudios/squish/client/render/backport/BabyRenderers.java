package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyAxolotlModel;
import net.cozystudios.squish.client.model.backport.BabyBeeModel;
import net.cozystudios.squish.client.model.backport.BabyCamelModel;
import net.cozystudios.squish.client.model.backport.BabyChickenModel;
import net.cozystudios.squish.client.model.backport.BabyCowModel;
import net.cozystudios.squish.client.model.backport.BabyDolphinModel;
import net.cozystudios.squish.client.model.backport.BabyDonkeyModel;
import net.cozystudios.squish.client.model.backport.BabyDrownedModel;
import net.cozystudios.squish.client.model.backport.BabyFelineModel;
import net.cozystudios.squish.client.model.backport.BabyFoxModel;
import net.cozystudios.squish.client.model.backport.BabyGoatModel;
import net.cozystudios.squish.client.model.backport.BabyHoglinModel;
import net.cozystudios.squish.client.model.backport.BabyHorseModel;
import net.cozystudios.squish.client.model.backport.BabyHumanoidModel;
import net.cozystudios.squish.client.model.backport.BabyLlamaModel;
import net.cozystudios.squish.client.model.backport.BabyPandaModel;
import net.cozystudios.squish.client.model.backport.BabyPigModel;
import net.cozystudios.squish.client.model.backport.BabyPiglinModel;
import net.cozystudios.squish.client.model.backport.BabyPolarBearModel;
import net.cozystudios.squish.client.model.backport.BabyRabbitModel;
import net.cozystudios.squish.client.model.backport.BabySheepModel;
import net.cozystudios.squish.client.model.backport.BabyStriderModel;
import net.cozystudios.squish.client.model.backport.BabyTurtleModel;
import net.cozystudios.squish.client.model.backport.BabyVillagerModel;
import net.cozystudios.squish.client.model.backport.BabyWolfModel;
import net.cozystudios.squish.client.model.backport.BabyZombieModel;
import net.cozystudios.squish.client.model.backport.BabyZombieVillagerModel;
import net.cozystudios.squish.client.model.backport.SniffletModel;
import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.cozystudios.squish.client.render.layer.OverlayLayer;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.HoglinEntity;
import net.minecraft.entity.mob.HuskEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PiglinEntity;
import net.minecraft.entity.mob.SkeletonHorseEntity;
import net.minecraft.entity.mob.ZoglinEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.mob.ZombieHorseEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.DonkeyEntity;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.entity.passive.MooshroomEntity;
import net.minecraft.entity.passive.MuleEntity;
import net.minecraft.entity.passive.OcelotEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.passive.StriderEntity;
import net.minecraft.entity.passive.TraderLlamaEntity;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public final class BabyRenderers {
    private static final float HEAD_ITEM_OFFSET = -0.1171875F;
    private static final float SKULL_OFFSET = -0.07421875F;
    private static final Map<EntityType<?>, BabyMobRenderer<?, ?>> RENDERERS = new HashMap<>();

    private BabyRenderers() {}

    @Nullable
    public static BabyMobRenderer<?, ?> get(Entity entity) {
        if (!(entity instanceof MobEntity mob) || !mob.isBaby()) return null;
        BabyMobRenderer<?, ?> renderer = RENDERERS.get(mob.getType());
        return renderer != null && supports(renderer, mob) ? renderer : null;
    }

    @SuppressWarnings("unchecked")
    private static <T extends MobEntity> boolean supports(BabyMobRenderer<T, ?> renderer, MobEntity mob) {
        return renderer.supports((T) mob);
    }

    private static ModelPart bake(TexturedModelData layer) {
        return layer.createModel();
    }

    public static void reload(EntityRendererFactory.Context context) {
        RENDERERS.clear();
        BackportTextures.clear();
        addFarmAnimals(context);
        addPets(context);
        addMounts(context);
        addWildAnimals(context);
        addWaterAnimals(context);
        addNetherMobs(context);
        addHumanoids(context);
    }

    private static void addFarmAnimals(EntityRendererFactory.Context context) {
        RENDERERS.put(EntityType.COW, new BabyMobRenderer<>(context, new BabyCowModel<CowEntity>(bake(BabyCowModel.getTexturedModelData())), 0.35F, "cow/cow_temperate_baby"));
        RENDERERS.put(EntityType.MOOSHROOM, new BabyMobRenderer<>(context, new BabyCowModel<MooshroomEntity>(bake(BabyCowModel.getTexturedModelData())), 0.35F, BackportTextures::mooshroom));
        RENDERERS.put(EntityType.PIG, new BabyMobRenderer<>(context, new BabyPigModel(bake(BabyPigModel.getTexturedModelData(Dilation.NONE))), 0.35F, "pig/pig_temperate_baby"));
        RENDERERS.put(EntityType.CHICKEN, new BabyMobRenderer<>(context, new BabyChickenModel(bake(BabyChickenModel.getTexturedModelData())), 0.15F, "chicken/chicken_temperate_baby"));
        RENDERERS.put(EntityType.GOAT, new BabyMobRenderer<>(context, new BabyGoatModel(bake(BabyGoatModel.getTexturedModelData())), 0.385F, "goat/goat_baby"));
        RENDERERS.put(EntityType.RABBIT, new BabyMobRenderer<>(context, new BabyRabbitModel(bake(BabyRabbitModel.getTexturedModelData())), 0.15F, BackportTextures::rabbit));
        RENDERERS.put(EntityType.BEE, new BabyMobRenderer<>(context, new BabyBeeModel(bake(BabyBeeModel.getTexturedModelData())), 0.2F, BackportTextures::bee));
        RENDERERS.put(EntityType.SHEEP, new BabyMobRenderer<>(context, new BabySheepModel(bake(BabySheepModel.getTexturedModelData())), 0.35F, "sheep/sheep_baby")
                .with(renderer -> new OverlayLayer<>(renderer, sheep -> sheep.isSheared() ? null : cutout("sheep/sheep_wool_baby"),
                        (sheep, age, tickDelta) -> BackportTextures.getWoolColor(sheep, tickDelta))));
    }

    private static void addPets(EntityRendererFactory.Context context) {
        RENDERERS.put(EntityType.OCELOT, new BabyMobRenderer<>(context, new BabyFelineModel<OcelotEntity>(bake(BabyFelineModel.getTexturedModelData())), 0.2F, "cat/ocelot_baby"));
        RENDERERS.put(EntityType.CAT, new BabyCatRenderer(context, new BabyFelineModel<>(bake(BabyFelineModel.getTexturedModelData())), 0.2F)
                .with(renderer -> new BabyShellLayer<>(renderer, new BabyFelineModel<>(bake(BabyFelineModel.getTexturedModelData())), 1.01F,
                        cat -> cat.isTamed() ? cutout("cat/cat_collar_baby") : null,
                        (cat, age, tickDelta) -> BackportTextures.getColor(cat.getCollarColor().getColorComponents()))));
        RENDERERS.put(EntityType.WOLF, new BabyWolfRenderer(context, new BabyWolfModel(bake(BabyWolfModel.getTexturedModelData())), 0.25F)
                .with(renderer -> new OverlayLayer<>(renderer, wolf -> wolf.isTamed() ? cutout("wolf/wolf_collar_baby") : null,
                        (wolf, age, tickDelta) -> BackportTextures.getColor(wolf.getCollarColor().getColorComponents()))));
    }

    private static void addMounts(EntityRendererFactory.Context context) {
        RENDERERS.put(EntityType.HORSE, new BabyMobRenderer<>(context, new BabyHorseModel<HorseEntity>(bake(BabyHorseModel.getTexturedModelData())), 0.375F, BackportTextures::horse)
                .with(renderer -> new OverlayLayer<>(renderer, BackportTextures::markings, OverlayLayer.Tint.none())));
        RENDERERS.put(EntityType.SKELETON_HORSE, new BabyMobRenderer<>(context, new BabyHorseModel<SkeletonHorseEntity>(bake(BabyHorseModel.getTexturedModelData())), 0.375F, "horse/horse_skeleton_baby"));
        RENDERERS.put(EntityType.ZOMBIE_HORSE, new BabyMobRenderer<>(context, new BabyHorseModel<ZombieHorseEntity>(bake(BabyHorseModel.getTexturedModelData())), 0.375F, "horse/horse_zombie_baby"));
        RENDERERS.put(EntityType.DONKEY, new BabyMobRenderer<>(context, new BabyDonkeyModel<DonkeyEntity>(bake(BabyDonkeyModel.getTexturedModelData())), 0.375F, "horse/donkey_baby")
                .with(renderer -> new BabyChestLayer<>(renderer, "donkey")));
        RENDERERS.put(EntityType.MULE, new BabyMobRenderer<>(context, new BabyDonkeyModel<MuleEntity>(bake(BabyDonkeyModel.getTexturedModelData())), 0.375F, "horse/mule_baby")
                .with(renderer -> new BabyChestLayer<>(renderer, "mule")));
        RENDERERS.put(EntityType.CAMEL, new BabyMobRenderer<>(context, new BabyCamelModel(bake(BabyCamelModel.getTexturedModelData())), 0.42F, "camel/camel_baby"));
        RENDERERS.put(EntityType.LLAMA, new BabyMobRenderer<>(context, new BabyLlamaModel<LlamaEntity>(bake(BabyLlamaModel.getTexturedModelData(Dilation.NONE))), 0.35F, BackportTextures::llama));
        RENDERERS.put(EntityType.TRADER_LLAMA, new BabyMobRenderer<>(context, new BabyLlamaModel<TraderLlamaEntity>(bake(BabyLlamaModel.getTexturedModelData(Dilation.NONE))), 0.35F, BackportTextures::llama)
                .with(renderer -> new BabyShellLayer<>(renderer, new BabyLlamaModel<>(bake(BabyLlamaModel.getTexturedModelData(new Dilation(0.2F)))),
                        llama -> SquishRenderLayers.armor(BackportTextures.of("equipment/llama_body/trader_llama_baby")))));
    }

    private static void addWildAnimals(EntityRendererFactory.Context context) {
        RENDERERS.put(EntityType.POLAR_BEAR, new BabyMobRenderer<>(context, new BabyPolarBearModel(bake(BabyPolarBearModel.getTexturedModelData())), 0.45F, "bear/polarbear_baby"));
        RENDERERS.put(EntityType.SNIFFER, new SniffletRenderer(context, new SniffletModel(bake(SniffletModel.getTexturedModelData())), 0.55F));
        RENDERERS.put(EntityType.FOX, new BabyFoxRenderer(context, new BabyFoxModel(bake(BabyFoxModel.getTexturedModelData())), 0.2F)
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onFox)));
        RENDERERS.put(EntityType.PANDA, new BabyPandaRenderer(context, new BabyPandaModel(bake(BabyPandaModel.getTexturedModelData())), 0.45F)
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onPanda)));
    }

    private static void addWaterAnimals(EntityRendererFactory.Context context) {
        RENDERERS.put(EntityType.SQUID, new BabySquidRenderer<SquidEntity>(context, 0.35F, "squid/squid_baby"));
        RENDERERS.put(EntityType.GLOW_SQUID, new BabyGlowSquidRenderer(context, 0.35F));
        RENDERERS.put(EntityType.AXOLOTL, new BabyMobRenderer<>(context, new BabyAxolotlModel(bake(BabyAxolotlModel.getTexturedModelData())), 0.25F, BackportTextures::axolotl));
        RENDERERS.put(EntityType.TURTLE, new BabyMobRenderer<>(context, new BabyTurtleModel(bake(BabyTurtleModel.getTexturedModelData())), 0.1743F, "turtle/turtle_baby"));
        RENDERERS.put(EntityType.DOLPHIN, new BabyMobRenderer<>(context, new BabyDolphinModel(bake(BabyDolphinModel.getTexturedModelData())), 0.455F, "dolphin/dolphin_baby")
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onDolphin)));
    }

    private static void addNetherMobs(EntityRendererFactory.Context context) {
        RENDERERS.put(EntityType.HOGLIN, new BabyMobRenderer<>(context, new BabyHoglinModel<HoglinEntity>(bake(BabyHoglinModel.getTexturedModelData())), 0.35F, "hoglin/hoglin_baby")
                .shakingWhen(HoglinEntity::canConvert));
        RENDERERS.put(EntityType.ZOGLIN, new BabyMobRenderer<>(context, new BabyHoglinModel<ZoglinEntity>(bake(BabyHoglinModel.getTexturedModelData())), 0.35F, "hoglin/zoglin_baby"));
        RENDERERS.put(EntityType.STRIDER, new BabyMobRenderer<>(context, new BabyStriderModel(bake(BabyStriderModel.getTexturedModelData())), 0.125F, BackportTextures::strider)
                .shakingWhen(StriderEntity::isCold));
        RENDERERS.put(EntityType.PIGLIN, humanoid(new BabyMobRenderer<>(context, new BabyPiglinModel.Living(bake(BabyPiglinModel.getTexturedModelData())), 0.25F, "piglin/piglin_baby"),
                BabyPiglinModel.Living::new, true, 0.0F, 0.0F).shakingWhen(PiglinEntity::shouldZombify));
        RENDERERS.put(EntityType.ZOMBIFIED_PIGLIN, humanoid(new BabyMobRenderer<>(context, new BabyPiglinModel.Zombified(bake(BabyPiglinModel.getTexturedModelData())), 0.25F, "piglin/zombified_piglin_baby"),
                BabyPiglinModel.Zombified::new, true, 0.0F, 0.0F));
    }

    private static void addHumanoids(EntityRendererFactory.Context context) {
        RENDERERS.put(EntityType.ZOMBIE, humanoid(new BabyMobRenderer<>(context, new BabyZombieModel<ZombieEntity>(bake(BabyZombieModel.getTexturedModelData(Dilation.NONE))), 0.25F, "zombie/zombie_baby"),
                BabyZombieModel::new, false, 0.0F, 0.0F).shakingWhen(ZombieEntity::isConvertingInWater));
        RENDERERS.put(EntityType.HUSK, humanoid(new BabyMobRenderer<>(context, new BabyZombieModel<HuskEntity>(bake(BabyZombieModel.getTexturedModelData(Dilation.NONE))), 0.25F, "zombie/husk_baby"),
                BabyZombieModel::new, false, 0.0F, 0.0F).shakingWhen(HuskEntity::isConvertingInWater));
        RENDERERS.put(EntityType.DROWNED, humanoid(new BabyDrownedRenderer(context, new BabyDrownedModel(bake(BabyZombieModel.getTexturedModelData(Dilation.NONE))), 0.25F),
                BabyDrownedModel::new, false, 0.0F, 0.0F)
                .with(renderer -> new BabyShellLayer<>(renderer, new BabyDrownedModel(bake(BabyZombieModel.getTexturedModelData(new Dilation(0.25F)))),
                        drowned -> cutout("zombie/drowned_outer_layer_baby"))));
        RENDERERS.put(EntityType.ZOMBIE_VILLAGER, humanoid(new BabyMobRenderer<>(context, new BabyZombieVillagerModel(bake(BabyZombieVillagerModel.getTexturedModelData())), 0.25F, "zombie_villager/zombie_villager_baby"),
                BabyZombieVillagerModel::new, false, HEAD_ITEM_OFFSET, SKULL_OFFSET)
                .with(renderer -> new BabyVillagerTypeLayer<>(renderer, "zombie_villager", new BabyZombieVillagerModel(bake(BabyZombieVillagerModel.getTexturedModelData()))))
                .shakingWhen(villager -> villager.isConverting() || villager.isConvertingInWater()));
        RENDERERS.put(EntityType.VILLAGER, new BabyMobRenderer<>(context, new BabyVillagerModel(bake(BabyVillagerModel.getTexturedModelData())), 0.125F, "villager/villager_baby")
                .onlyWhen(villager -> BackportTextures.villagerType("villager", villager) != null)
                .with(renderer -> new BabyHeadItemLayer<>(renderer, HEAD_ITEM_OFFSET, SKULL_OFFSET))
                .with(renderer -> new BabyVillagerTypeLayer<>(renderer, "villager", new BabyVillagerModel(bake(BabyVillagerModel.getTexturedModelData()))))
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onVillager)));
    }

    private static <T extends MobEntity, M extends BabyHumanoidModel<T>> BabyMobRenderer<T, M> humanoid(BabyMobRenderer<T, M> mob, Function<ModelPart, M> model, boolean piglin, float itemOffset, float skullOffset) {
        return mob.onlyWhen(BabyArmor::hasModel)
                .with(renderer -> new BabyHeadItemLayer<>(renderer, itemOffset, skullOffset))
                .with(BabyElytraLayer::new)
                .with(BabyHeldItemLayer::new)
                .with(renderer -> new BabyArmorLayer<>(renderer, model, piglin));
    }

    private static RenderLayer cutout(String texture) {
        return SquishRenderLayers.cutout(BackportTextures.of(texture));
    }
}
