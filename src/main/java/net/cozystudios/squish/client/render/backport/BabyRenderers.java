package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.model.backport.BabyArmadilloModel;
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
import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.cozystudios.squish.client.render.layer.OverlayLayer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.animal.horse.Donkey;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.animal.horse.Mule;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.entity.animal.horse.TraderLlama;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.monster.Zoglin;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.piglin.Piglin;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.2 {
/*import net.cozystudios.squish.client.render.SquishRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
*///?}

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
        if (!(entity instanceof Mob mob) || !mob.isBaby()) return null;
        BabyMobRenderer<?, ?> renderer = RENDERERS.get(mob.getType());
        return renderer != null && supports(renderer, mob) ? renderer : null;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Mob> boolean supports(BabyMobRenderer<T, ?> renderer, Mob mob) {
        return renderer.supports((T) mob);
    }

    //? if >=1.21.2 {
    /*@Nullable
    public static BabyMobRenderer<?, ?> get(EntityRenderState state) {
        return state instanceof SquishRenderState<?> squish && squish.entity != null ? RENDERERS.get(squish.entity.getType()) : null;
    }
    *///?}

    private static ModelPart bake(LayerDefinition layer) {
        return layer.bakeRoot();
    }

    public static void reload(EntityRendererProvider.Context context) {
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

    private static void addFarmAnimals(EntityRendererProvider.Context context) {
        RENDERERS.put(EntityType.COW, new BabyMobRenderer<>(context, new BabyCowModel<Cow>(bake(BabyCowModel.getTexturedModelData())), 0.35F, BackportTextures::cow));
        RENDERERS.put(EntityType.MOOSHROOM, new BabyMobRenderer<>(context, new BabyCowModel<MushroomCow>(bake(BabyCowModel.getTexturedModelData())), 0.35F, BackportTextures::mooshroom));
        RENDERERS.put(EntityType.PIG, new BabyMobRenderer<>(context, new BabyPigModel(bake(BabyPigModel.getTexturedModelData(CubeDeformation.NONE))), 0.35F, BackportTextures::pig));
        RENDERERS.put(EntityType.CHICKEN, new BabyMobRenderer<>(context, new BabyChickenModel(bake(BabyChickenModel.getTexturedModelData())), 0.15F, BackportTextures::chicken));
        RENDERERS.put(EntityType.GOAT, new BabyMobRenderer<>(context, new BabyGoatModel(bake(BabyGoatModel.getTexturedModelData())), 0.385F, "goat/goat_baby"));
        RENDERERS.put(EntityType.RABBIT, new BabyMobRenderer<>(context, new BabyRabbitModel(bake(BabyRabbitModel.getTexturedModelData())), 0.15F, BackportTextures::rabbit));
        RENDERERS.put(EntityType.BEE, new BabyMobRenderer<>(context, new BabyBeeModel(bake(BabyBeeModel.getTexturedModelData())), 0.2F, BackportTextures::bee));
        RENDERERS.put(EntityType.SHEEP, new BabyMobRenderer<>(context, new BabySheepModel(bake(BabySheepModel.getTexturedModelData())), 0.35F, "sheep/sheep_baby")
                .with(renderer -> new OverlayLayer<>(renderer, sheep -> sheep.isSheared() ? null : cutout("sheep/sheep_wool_baby"),
                        (sheep, age, tickDelta) -> BackportTextures.getWoolColor(sheep, tickDelta))));
    }

    private static void addPets(EntityRendererProvider.Context context) {
        RENDERERS.put(EntityType.OCELOT, new BabyMobRenderer<>(context, new BabyFelineModel<Ocelot>(bake(BabyFelineModel.getTexturedModelData())), 0.2F, "cat/ocelot_baby"));
        RENDERERS.put(EntityType.CAT, new BabyCatRenderer(context, new BabyFelineModel<>(bake(BabyFelineModel.getTexturedModelData())), 0.2F)
                .with(renderer -> new BabyShellLayer<>(renderer, new BabyFelineModel<>(bake(BabyFelineModel.getTexturedModelData())), 1.01F,
                        cat -> cat.isTame() ? cutout("cat/cat_collar_baby") : null,
                        (cat, age, tickDelta) -> cat.getCollarColor().getTextureDiffuseColor())));
        RENDERERS.put(EntityType.WOLF, new BabyWolfRenderer(context, new BabyWolfModel(bake(BabyWolfModel.getTexturedModelData())), 0.25F)
                .with(renderer -> new OverlayLayer<>(renderer, wolf -> wolf.isTame() ? cutout("wolf/wolf_collar_baby") : null,
                        (wolf, age, tickDelta) -> wolf.getCollarColor().getTextureDiffuseColor())));
    }

    private static void addMounts(EntityRendererProvider.Context context) {
        RENDERERS.put(EntityType.HORSE, new BabyMobRenderer<>(context, new BabyHorseModel<Horse>(bake(BabyHorseModel.getTexturedModelData())), 0.375F, BackportTextures::horse)
                .with(renderer -> new OverlayLayer<>(renderer, BackportTextures::markings, OverlayLayer.Tint.none())));
        RENDERERS.put(EntityType.SKELETON_HORSE, new BabyMobRenderer<>(context, new BabyHorseModel<SkeletonHorse>(bake(BabyHorseModel.getTexturedModelData())), 0.375F, "horse/horse_skeleton_baby"));
        RENDERERS.put(EntityType.ZOMBIE_HORSE, new BabyMobRenderer<>(context, new BabyHorseModel<ZombieHorse>(bake(BabyHorseModel.getTexturedModelData())), 0.375F, "horse/horse_zombie_baby"));
        RENDERERS.put(EntityType.DONKEY, new BabyMobRenderer<>(context, new BabyDonkeyModel<Donkey>(bake(BabyDonkeyModel.getTexturedModelData())), 0.375F, "horse/donkey_baby")
                .with(renderer -> new BabyChestLayer<>(renderer, "donkey")));
        RENDERERS.put(EntityType.MULE, new BabyMobRenderer<>(context, new BabyDonkeyModel<Mule>(bake(BabyDonkeyModel.getTexturedModelData())), 0.375F, "horse/mule_baby")
                .with(renderer -> new BabyChestLayer<>(renderer, "mule")));
        RENDERERS.put(EntityType.CAMEL, new BabyMobRenderer<>(context, new BabyCamelModel(bake(BabyCamelModel.getTexturedModelData())), 0.42F, "camel/camel_baby"));
        RENDERERS.put(EntityType.LLAMA, new BabyMobRenderer<>(context, new BabyLlamaModel<Llama>(bake(BabyLlamaModel.getTexturedModelData(CubeDeformation.NONE))), 0.35F, BackportTextures::llama));
        RENDERERS.put(EntityType.TRADER_LLAMA, new BabyMobRenderer<>(context, new BabyLlamaModel<TraderLlama>(bake(BabyLlamaModel.getTexturedModelData(CubeDeformation.NONE))), 0.35F, BackportTextures::llama)
                .with(renderer -> new BabyShellLayer<>(renderer, new BabyLlamaModel<>(bake(BabyLlamaModel.getTexturedModelData(new CubeDeformation(0.2F)))),
                        llama -> SquishRenderTypes.armor(BackportTextures.of("equipment/llama_body/trader_llama_baby")))));
    }

    private static void addWildAnimals(EntityRendererProvider.Context context) {
        RENDERERS.put(EntityType.ARMADILLO, new BabyMobRenderer<>(context, new BabyArmadilloModel(bake(BabyArmadilloModel.getTexturedModelData())), 0.24F, "armadillo/armadillo_baby"));
        RENDERERS.put(EntityType.POLAR_BEAR, new BabyMobRenderer<>(context, new BabyPolarBearModel(bake(BabyPolarBearModel.getTexturedModelData())), 0.45F, "bear/polarbear_baby"));
        RENDERERS.put(EntityType.SNIFFER, new SniffletRenderer(context, new SniffletModel(bake(SniffletModel.getTexturedModelData())), 0.55F));
        RENDERERS.put(EntityType.FOX, new BabyFoxRenderer(context, new BabyFoxModel(bake(BabyFoxModel.getTexturedModelData())), 0.2F)
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onFox)));
        RENDERERS.put(EntityType.PANDA, new BabyPandaRenderer(context, new BabyPandaModel(bake(BabyPandaModel.getTexturedModelData())), 0.45F)
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onPanda)));
    }

    private static void addWaterAnimals(EntityRendererProvider.Context context) {
        RENDERERS.put(EntityType.SQUID, new BabySquidRenderer<Squid>(context, 0.35F, "squid/squid_baby"));
        RENDERERS.put(EntityType.GLOW_SQUID, new BabyGlowSquidRenderer(context, 0.35F));
        RENDERERS.put(EntityType.AXOLOTL, new BabyMobRenderer<>(context, new BabyAxolotlModel(bake(BabyAxolotlModel.getTexturedModelData())), 0.25F, BackportTextures::axolotl));
        RENDERERS.put(EntityType.TURTLE, new BabyMobRenderer<>(context, new BabyTurtleModel(bake(BabyTurtleModel.getTexturedModelData())), 0.1743F, "turtle/turtle_baby"));
        RENDERERS.put(EntityType.DOLPHIN, new BabyMobRenderer<>(context, new BabyDolphinModel(bake(BabyDolphinModel.getTexturedModelData())), 0.455F, "dolphin/dolphin_baby")
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onDolphin)));
    }

    private static void addNetherMobs(EntityRendererProvider.Context context) {
        RENDERERS.put(EntityType.HOGLIN, new BabyMobRenderer<>(context, new BabyHoglinModel<Hoglin>(bake(BabyHoglinModel.getTexturedModelData())), 0.35F, "hoglin/hoglin_baby")
                .shakingWhen(Hoglin::isConverting));
        RENDERERS.put(EntityType.ZOGLIN, new BabyMobRenderer<>(context, new BabyHoglinModel<Zoglin>(bake(BabyHoglinModel.getTexturedModelData())), 0.35F, "hoglin/zoglin_baby"));
        RENDERERS.put(EntityType.STRIDER, new BabyMobRenderer<>(context, new BabyStriderModel(bake(BabyStriderModel.getTexturedModelData())), 0.125F, BackportTextures::strider)
                .shakingWhen(Strider::isSuffocating));
        RENDERERS.put(EntityType.PIGLIN, humanoid(new BabyMobRenderer<>(context, new BabyPiglinModel.Living(bake(BabyPiglinModel.getTexturedModelData())), 0.25F, "piglin/piglin_baby"),
                BabyPiglinModel.Living::new, true, 0.0F, 0.0F).shakingWhen(Piglin::isConverting));
        RENDERERS.put(EntityType.ZOMBIFIED_PIGLIN, humanoid(new BabyMobRenderer<>(context, new BabyPiglinModel.Zombified(bake(BabyPiglinModel.getTexturedModelData())), 0.25F, "piglin/zombified_piglin_baby"),
                BabyPiglinModel.Zombified::new, true, 0.0F, 0.0F));
    }

    private static void addHumanoids(EntityRendererProvider.Context context) {
        RENDERERS.put(EntityType.ZOMBIE, humanoid(new BabyMobRenderer<>(context, new BabyZombieModel<Zombie>(bake(BabyZombieModel.getTexturedModelData(CubeDeformation.NONE))), 0.25F, "zombie/zombie_baby"),
                BabyZombieModel::new, false, 0.0F, 0.0F).shakingWhen(Zombie::isUnderWaterConverting));
        RENDERERS.put(EntityType.HUSK, humanoid(new BabyMobRenderer<>(context, new BabyZombieModel<Husk>(bake(BabyZombieModel.getTexturedModelData(CubeDeformation.NONE))), 0.25F, "zombie/husk_baby"),
                BabyZombieModel::new, false, 0.0F, 0.0F).shakingWhen(Husk::isUnderWaterConverting));
        RENDERERS.put(EntityType.DROWNED, humanoid(new BabyDrownedRenderer(context, new BabyDrownedModel(bake(BabyZombieModel.getTexturedModelData(CubeDeformation.NONE))), 0.25F),
                BabyDrownedModel::new, false, 0.0F, 0.0F)
                .with(renderer -> new BabyShellLayer<>(renderer, new BabyDrownedModel(bake(BabyZombieModel.getTexturedModelData(new CubeDeformation(0.25F)))),
                        drowned -> cutout("zombie/drowned_outer_layer_baby"))));
        RENDERERS.put(EntityType.ZOMBIE_VILLAGER, humanoid(new BabyMobRenderer<>(context, new BabyZombieVillagerModel(bake(BabyZombieVillagerModel.getTexturedModelData())), 0.25F, "zombie_villager/zombie_villager_baby"),
                BabyZombieVillagerModel::new, false, HEAD_ITEM_OFFSET, SKULL_OFFSET)
                .with(renderer -> new BabyVillagerTypeLayer<>(renderer, "zombie_villager", new BabyZombieVillagerModel(bake(BabyZombieVillagerModel.getTexturedModelData()))))
                .shakingWhen(villager -> villager.isConverting() || villager.isUnderWaterConverting()));
        RENDERERS.put(EntityType.VILLAGER, new BabyMobRenderer<>(context, new BabyVillagerModel(bake(BabyVillagerModel.getTexturedModelData())), 0.125F, "villager/villager_baby")
                .onlyWhen(villager -> BackportTextures.villagerType("villager", villager) != null)
                .with(renderer -> new BabyHeadItemLayer<>(renderer, HEAD_ITEM_OFFSET, SKULL_OFFSET))
                .with(renderer -> new BabyVillagerTypeLayer<>(renderer, "villager", new BabyVillagerModel(bake(BabyVillagerModel.getTexturedModelData()))))
                .with(renderer -> new BabyItemLayer<>(renderer, BabyItemLayer::onVillager)));
    }

    private static <T extends Mob, M extends BabyHumanoidModel<T>> BabyMobRenderer<T, M> humanoid(BabyMobRenderer<T, M> mob, Function<ModelPart, M> model, boolean piglin, float itemOffset, float skullOffset) {
        return mob.onlyWhen(BabyArmor::hasModel)
                .with(renderer -> new BabyHeadItemLayer<>(renderer, itemOffset, skullOffset))
                .with(BabyElytraLayer::new)
                .with(BabyHeldItemLayer::new)
                .with(renderer -> new BabyArmorLayer<>(renderer, model, piglin));
    }

    private static RenderType cutout(String texture) {
        return SquishRenderTypes.cutout(BackportTextures.of(texture));
    }
}
