package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.render.SquishRenderTypes;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.npc.VillagerDataHolder;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.Nullable;
//? if <1.21.5 {
import net.minecraft.core.registries.BuiltInRegistries;
//?}
//? if >=1.21.6 {
/*import net.minecraft.client.color.ColorLerper;
*///?}

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class BackportTextures {
    private static final int JEB_TICKS = 25;
    private static final Map<String, Optional<ResourceLocation>> FOUND = new HashMap<>();

    private BackportTextures() {}

    public static void clear() {
        FOUND.clear();
    }

    @Nullable
    public static ResourceLocation of(String name) {
        return FOUND.computeIfAbsent(name, key -> {
            ResourceLocation id = SquishId.of("textures/entity/backport/" + key + ".png");
            return Minecraft.getInstance().getResourceManager().getResource(id).map(resource -> id);
        }).orElse(null);
    }

    @Nullable
    public static ResourceLocation cat(Cat cat) {
        return variant("cat/cat_", cat.getVariant());
    }

    @Nullable
    public static ResourceLocation cow(Cow cow) {
        //? if >=1.21.5 {
        /*return variant("cow/cow_", cow.getVariant());
        *///?} else {
        return of("cow/cow_temperate_baby");
        //?}
    }

    @Nullable
    public static ResourceLocation pig(Pig pig) {
        //? if >=1.21.5 {
        /*return variant("pig/pig_", pig.getVariant());
        *///?} else {
        return of("pig/pig_temperate_baby");
        //?}
    }

    @Nullable
    public static ResourceLocation chicken(Chicken chicken) {
        //? if >=1.21.5 {
        /*return variant("chicken/chicken_", chicken.getVariant());
        *///?} else {
        return of("chicken/chicken_temperate_baby");
        //?}
    }

    @Nullable
    private static ResourceLocation variant(String prefix, Holder<?> variant) {
        ResourceLocation id = getId(variant);
        return isVanilla(id) ? of(prefix + id.getPath() + "_baby") : null;
    }

    @Nullable
    private static ResourceLocation getId(Holder<?> holder) {
        //? if >=1.21.11 {
        /*return holder.unwrapKey().map(ResourceKey::identifier).orElse(null);
        *///?} else {
        return holder.unwrapKey().map(ResourceKey::location).orElse(null);
        //?}
    }

    private static boolean isVanilla(@Nullable ResourceLocation id) {
        return id != null && id.getNamespace().equals("minecraft");
    }

    @Nullable
    public static ResourceLocation mooshroom(MushroomCow mooshroom) {
        return of("cow/mooshroom_" + mooshroom.getVariant().getSerializedName() + "_baby");
    }

    @Nullable
    public static ResourceLocation wolf(Wolf wolf) {
        ResourceLocation texture = wolf.getTexture();
        String path = texture.getPath();
        if (!isVanilla(texture) || !path.endsWith(".png")) return null;
        return of("wolf/" + path.substring(path.lastIndexOf('/') + 1, path.length() - 4) + "_baby");
    }

    @Nullable
    public static ResourceLocation rabbit(Rabbit rabbit) {
        if (rabbit.hasCustomName() && "Toast".equals(rabbit.getName().getString())) return of("rabbit/rabbit_toast_baby");
        Rabbit.Variant variant = rabbit.getVariant();
        return of("rabbit/rabbit_" + (variant == Rabbit.Variant.EVIL ? "caerbannog" : variant.getSerializedName()) + "_baby");
    }

    @Nullable
    public static ResourceLocation axolotl(Axolotl axolotl) {
        return of("axolotl/axolotl_" + axolotl.getVariant().getName() + "_baby");
    }

    @Nullable
    public static ResourceLocation horse(Horse horse) {
        return of("horse/horse_" + horse.getVariant().getSerializedName().replace("_", "") + "_baby");
    }

    @Nullable
    public static RenderType markings(Horse horse) {
        String name = switch (horse.getMarkings()) {
            case WHITE -> "white";
            case WHITE_FIELD -> "whitefield";
            case WHITE_DOTS -> "whitedots";
            case BLACK_DOTS -> "blackdots";
            default -> null;
        };
        return name == null ? null : SquishRenderTypes.translucent(of("horse/horse_markings_" + name + "_baby"));
    }

    @Nullable
    public static ResourceLocation fox(Fox fox) {
        String snow = fox.getVariant().getSerializedName().equals("snow") ? "_snow" : "";
        return of("fox/fox" + snow + (fox.isSleeping() ? "_sleep_baby" : "_baby"));
    }

    @Nullable
    public static ResourceLocation llama(Llama llama) {
        return of("llama/llama_" + llama.getVariant().getSerializedName() + "_baby");
    }

    @Nullable
    public static ResourceLocation panda(Panda panda) {
        Panda.Gene gene = panda.getVariant();
        return of("panda/" + (gene == Panda.Gene.NORMAL ? "" : gene.getSerializedName() + "_") + "panda_baby");
    }

    @Nullable
    public static ResourceLocation bee(Bee bee) {
        return of("bee/bee" + (bee.isAngry() ? "_angry" : "") + (bee.hasNectar() ? "_nectar" : "") + "_baby");
    }

    @Nullable
    public static ResourceLocation strider(Strider strider) {
        return of(strider.isSuffocating() ? "strider/strider_cold_baby" : "strider/strider_baby");
    }

    @Nullable
    public static ResourceLocation villagerType(String folder, VillagerDataHolder villager) {
        ResourceLocation type = getType(villager);
        return isVanilla(type) ? of(folder + "/baby/" + type.getPath()) : null;
    }

    @Nullable
    private static ResourceLocation getType(VillagerDataHolder villager) {
        //? if >=1.21.5 {
        /*return getId(villager.getVillagerData().type());
        *///?} else {
        return BuiltInRegistries.VILLAGER_TYPE.getKey(villager.getVillagerData().getType());
        //?}
    }

    public static String getProfession(VillagerDataHolder villager) {
        //? if >=1.21.5 {
        /*ResourceLocation id = getId(villager.getVillagerData().profession());
        *///?} else {
        ResourceLocation id = BuiltInRegistries.VILLAGER_PROFESSION.getKey(villager.getVillagerData().getProfession());
        //?}
        return isVanilla(id) ? id.getPath() : "";
    }

    public static int getWoolColor(Sheep sheep, float tickDelta) {
        if (!sheep.hasCustomName() || !"jeb_".equals(sheep.getName().getString())) return getWoolColor(sheep.getColor());
        int step = sheep.tickCount / JEB_TICKS + sheep.getId();
        float blend = (sheep.tickCount % JEB_TICKS + tickDelta) / JEB_TICKS;
        int from = getWoolColor(DyeColor.byId(step % 16));
        int to = getWoolColor(DyeColor.byId((step + 1) % 16));
        return 0xFF000000 | blend(from, to, blend, 16) | blend(from, to, blend, 8) | blend(from, to, blend, 0);
    }

    private static int blend(int from, int to, float blend, int shift) {
        return (int) Mth.lerp(blend, from >> shift & 0xFF, to >> shift & 0xFF) << shift;
    }

    private static int getWoolColor(DyeColor color) {
        //? if >=1.21.6 {
        /*return ColorLerper.Type.SHEEP.getColor(color);
        *///?} else {
        return Sheep.getColor(color);
        //?}
    }

    @Nullable
    public static ResourceLocation armor(ResourceLocation material) {
        if (!isVanilla(material)) return null;
        String name = material.getPath().equals("turtle") ? "turtle_scute" : material.getPath();
        return of("equipment/humanoid_baby/" + name);
    }
}
