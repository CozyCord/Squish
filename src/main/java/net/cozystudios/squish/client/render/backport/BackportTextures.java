package net.cozystudios.squish.client.render.backport;

import net.cozystudios.squish.client.render.SquishRenderLayers;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.passive.FoxEntity;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.entity.passive.MooshroomEntity;
import net.minecraft.entity.passive.PandaEntity;
import net.minecraft.entity.passive.RabbitEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.entity.passive.StriderEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.registry.Registries;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.village.VillagerDataContainer;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class BackportTextures {
    private static final int JEB_TICKS = 25;
    private static final Map<String, Optional<Identifier>> FOUND = new HashMap<>();

    private BackportTextures() {}

    public static void clear() {
        FOUND.clear();
    }

    @Nullable
    public static Identifier of(String name) {
        return FOUND.computeIfAbsent(name, key -> {
            Identifier id = SquishId.of("textures/entity/backport/" + key + ".png");
            return MinecraftClient.getInstance().getResourceManager().getResource(id).map(resource -> id);
        }).orElse(null);
    }

    @Nullable
    public static Identifier cat(CatEntity cat) {
        Identifier id = Registries.CAT_VARIANT.getId(cat.getVariant());
        return isVanilla(id) ? of("cat/cat_" + id.getPath() + "_baby") : null;
    }

    private static boolean isVanilla(@Nullable Identifier id) {
        return id != null && id.getNamespace().equals("minecraft");
    }

    @Nullable
    public static Identifier mooshroom(MooshroomEntity mooshroom) {
        return of("cow/mooshroom_" + mooshroom.getVariant().asString() + "_baby");
    }

    @Nullable
    public static Identifier wolf(WolfEntity wolf) {
        return of(wolf.isTamed() ? "wolf/wolf_tame_baby" : wolf.hasAngerTime() ? "wolf/wolf_angry_baby" : "wolf/wolf_baby");
    }

    @Nullable
    public static Identifier rabbit(RabbitEntity rabbit) {
        if (rabbit.hasCustomName() && "Toast".equals(rabbit.getName().getString())) return of("rabbit/rabbit_toast_baby");
        RabbitEntity.RabbitType variant = rabbit.getVariant();
        return of("rabbit/rabbit_" + (variant == RabbitEntity.RabbitType.EVIL ? "caerbannog" : variant.asString()) + "_baby");
    }

    @Nullable
    public static Identifier axolotl(AxolotlEntity axolotl) {
        return of("axolotl/axolotl_" + axolotl.getVariant().getName() + "_baby");
    }

    @Nullable
    public static Identifier horse(HorseEntity horse) {
        return of("horse/horse_" + horse.getVariant().asString().replace("_", "") + "_baby");
    }

    @Nullable
    public static RenderLayer markings(HorseEntity horse) {
        String name = switch (horse.getMarking()) {
            case WHITE -> "white";
            case WHITE_FIELD -> "whitefield";
            case WHITE_DOTS -> "whitedots";
            case BLACK_DOTS -> "blackdots";
            default -> null;
        };
        return name == null ? null : SquishRenderLayers.translucent(of("horse/horse_markings_" + name + "_baby"));
    }

    @Nullable
    public static Identifier fox(FoxEntity fox) {
        String snow = fox.getVariant().asString().equals("snow") ? "_snow" : "";
        return of("fox/fox" + snow + (fox.isSleeping() ? "_sleep_baby" : "_baby"));
    }

    @Nullable
    public static Identifier llama(LlamaEntity llama) {
        return of("llama/llama_" + llama.getVariant().asString() + "_baby");
    }

    @Nullable
    public static Identifier panda(PandaEntity panda) {
        PandaEntity.Gene gene = panda.getProductGene();
        return of("panda/" + (gene == PandaEntity.Gene.NORMAL ? "" : gene.asString() + "_") + "panda_baby");
    }

    @Nullable
    public static Identifier bee(BeeEntity bee) {
        return of("bee/bee" + (bee.hasAngerTime() ? "_angry" : "") + (bee.hasNectar() ? "_nectar" : "") + "_baby");
    }

    @Nullable
    public static Identifier strider(StriderEntity strider) {
        return of(strider.isCold() ? "strider/strider_cold_baby" : "strider/strider_baby");
    }

    @Nullable
    public static Identifier villagerType(String folder, VillagerDataContainer villager) {
        Identifier type = getType(villager);
        return isVanilla(type) ? of(folder + "/baby/" + type.getPath()) : null;
    }

    @Nullable
    private static Identifier getType(VillagerDataContainer villager) {
        return Registries.VILLAGER_TYPE.getId(villager.getVillagerData().getType());
    }

    public static String getProfession(VillagerDataContainer villager) {
        Identifier id = Registries.VILLAGER_PROFESSION.getId(villager.getVillagerData().getProfession());
        return isVanilla(id) ? id.getPath() : "";
    }

    public static int getWoolColor(SheepEntity sheep, float tickDelta) {
        if (!sheep.hasCustomName() || !"jeb_".equals(sheep.getName().getString())) return getWoolColor(sheep.getColor());
        int step = sheep.age / JEB_TICKS + sheep.getId();
        float blend = (sheep.age % JEB_TICKS + tickDelta) / JEB_TICKS;
        int from = getWoolColor(DyeColor.byId(step % 16));
        int to = getWoolColor(DyeColor.byId((step + 1) % 16));
        return 0xFF000000 | blend(from, to, blend, 16) | blend(from, to, blend, 8) | blend(from, to, blend, 0);
    }

    private static int blend(int from, int to, float blend, int shift) {
        return (int) MathHelper.lerp(blend, from >> shift & 0xFF, to >> shift & 0xFF) << shift;
    }

    private static int getWoolColor(DyeColor color) {
        return getColor(SheepEntity.getRgbColor(color));
    }

    public static int getColor(float[] color) {
        return 0xFF000000 | MathHelper.floor(color[0] * 255.0F) << 16 | MathHelper.floor(color[1] * 255.0F) << 8 | MathHelper.floor(color[2] * 255.0F);
    }

    @Nullable
    public static Identifier armor(Identifier material) {
        if (!isVanilla(material)) return null;
        String name = material.getPath().equals("turtle") ? "turtle_scute" : material.getPath();
        return of("equipment/humanoid_baby/" + name);
    }
}
