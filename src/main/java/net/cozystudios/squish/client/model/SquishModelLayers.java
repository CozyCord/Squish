package net.cozystudios.squish.client.model;

import net.cozystudios.squish.client.model.baby.BabyCreeperModel;
import net.cozystudios.squish.client.model.baby.BabyEnderDragonModel;
import net.cozystudios.squish.client.model.baby.BabyEndermanModel;
import net.cozystudios.squish.client.model.baby.BabyIronGolemModel;
import net.cozystudios.squish.client.model.baby.BabySkeletonModel;
import net.cozystudios.squish.client.model.baby.BabyWardenModel;
import net.cozystudios.squish.client.model.baby.BabyWitherModel;
import net.cozystudios.squish.util.SquishId;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public final class SquishModelLayers {

    public static final ModelLayerLocation BABY_CREEPER = layer("baby_creeper");
    public static final ModelLayerLocation BABY_IRON_GOLEM = layer("baby_iron_golem");
    public static final ModelLayerLocation BABY_ENDERMAN = layer("baby_enderman");
    public static final ModelLayerLocation BABY_SKELETON = layer("baby_skeleton");
    public static final ModelLayerLocation BABY_WARDEN = layer("baby_warden");
    public static final ModelLayerLocation BABY_ENDER_DRAGON = layer("baby_ender_dragon");
    public static final ModelLayerLocation BABY_WITHER = layer("baby_wither");

    private SquishModelLayers() {}

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(SquishId.of(name), "main");
    }

    public static void register(BiConsumer<ModelLayerLocation, Supplier<LayerDefinition>> layers) {
        layers.accept(BABY_CREEPER, BabyCreeperModel::getTexturedModelData);
        layers.accept(BABY_IRON_GOLEM, BabyIronGolemModel::getTexturedModelData);
        layers.accept(BABY_ENDERMAN, BabyEndermanModel::getTexturedModelData);
        layers.accept(BABY_SKELETON, BabySkeletonModel::getTexturedModelData);
        layers.accept(BABY_WARDEN, BabyWardenModel::getTexturedModelData);
        layers.accept(BABY_ENDER_DRAGON, BabyEnderDragonModel::getTexturedModelData);
        layers.accept(BABY_WITHER, BabyWitherModel::getTexturedModelData);
    }
}
