package net.cozystudios.squish.client.model;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.client.model.baby.*;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;
import net.minecraft.client.model.TexturedModelData;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public final class SquishModelLayers {

    public static final EntityModelLayer BABY_CREEPER = layer("baby_creeper");
    public static final EntityModelLayer BABY_IRON_GOLEM = layer("baby_iron_golem");
    public static final EntityModelLayer BABY_ENDERMAN = layer("baby_enderman");
    public static final EntityModelLayer BABY_SKELETON = layer("baby_skeleton");
    public static final EntityModelLayer BABY_WARDEN = layer("baby_warden");
    public static final EntityModelLayer BABY_ENDER_DRAGON = layer("baby_ender_dragon");
    public static final EntityModelLayer BABY_WITHER = layer("baby_wither");

    private SquishModelLayers() {}

    private static EntityModelLayer layer(String name) {
        return new EntityModelLayer(SquishId.of(Squish.MOD_ID, name), "main");
    }

    public static void register(BiConsumer<EntityModelLayer, Supplier<TexturedModelData>> layers) {
        layers.accept(BABY_CREEPER, BabyCreeperModel::getTexturedModelData);
        layers.accept(BABY_IRON_GOLEM, BabyIronGolemModel::getTexturedModelData);
        layers.accept(BABY_ENDERMAN, BabyEndermanModel::getTexturedModelData);
        layers.accept(BABY_SKELETON, BabySkeletonModel::getTexturedModelData);
        layers.accept(BABY_WARDEN, BabyWardenModel::getTexturedModelData);
        layers.accept(BABY_ENDER_DRAGON, BabyEnderDragonModel::getTexturedModelData);
        layers.accept(BABY_WITHER, BabyWitherModel::getTexturedModelData);
    }
}
