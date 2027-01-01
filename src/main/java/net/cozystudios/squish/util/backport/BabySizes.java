package net.cozystudios.squish.util.backport;

import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class BabySizes {
    private static final double RIDER_DEPTH = 0.1875;
    private static final Size CAMEL_SITTING = new Size(0.95F, 0.425F, 0.41F, 0.425F);
    private static final Map<EntityType<?>, Size> SIZES = new HashMap<>();

    static {
        add(EntityType.COW, 0.45F, 0.7F, 0.69F, 0.75F);
        add(EntityType.MOOSHROOM, 0.45F, 0.7F, 0.69F, 0.75F);
        add(EntityType.PIG, 0.45F, 0.45F, 0.40625F, 0.5F);
        add(EntityType.SHEEP, 0.45F, 0.65F, 0.65625F, 0.5625F);
        add(EntityType.GOAT, 0.45F, 0.65F, 0.59375F, 0.53125F);
        add(EntityType.CHICKEN, 0.3F, 0.4F, 0.28125F, 0.375F);
        add(EntityType.CAT, 0.3F, 0.35F, 0.34375F, 0.3125F);
        add(EntityType.OCELOT, 0.3F, 0.35F, 0.34375F, 0.3125F);
        add(EntityType.WOLF, 0.3F, 0.425F, 0.34375F, 0.4375F);
        add(EntityType.AXOLOTL, 0.375F, 0.21F, 0.09375F, 0.1875F);
        add(EntityType.POLAR_BEAR, 0.7F, 0.7F, 0.34375F, 0.625F);
        add(EntityType.HOGLIN, 0.75F, 0.85F, 0.625F, 0.875F);
        add(EntityType.ZOGLIN, 0.75F, 0.85F, 0.625F, 0.875F);
        add(EntityType.STRIDER, 0.45F, 0.85F, 0.4375F, 0.65625F);
        add(EntityType.SNIFFER, 0.95F, 0.875F, 0.525F, 1.046875F);

        add(EntityType.RABBIT, 0.24F, 0.4F, 0.39F);
        add(EntityType.BEE, 0.275F, 0.25F, 0.15F);
        add(EntityType.SQUID, 0.5F, 0.5F, 0.37F);
        add(EntityType.GLOW_SQUID, 0.5F, 0.5F, 0.37F);
        add(EntityType.CAMEL, 0.95F, 1.4F, 1.38F);
        add(EntityType.VILLAGER, 0.49F, 0.98F, 0.63F);

        shrink(EntityType.DOLPHIN, 0.65F, 0.09375F, 0.3125F);
        shrink(EntityType.FOX, 0.6F, 0.34375F, 0.375F);
        shrink(EntityType.PANDA, 0.5F, 0.28125F, 0.5625F);

        carry(EntityType.HORSE, 0.7F, 0.125F, 0.95F);
        carry(EntityType.SKELETON_HORSE, 0.7F, 0.25F, 0.95F);
        carry(EntityType.ZOMBIE_HORSE, 0.7F, 0.25F, 0.95F);
        carry(EntityType.DONKEY, 0.5F, -0.03125F, 0.95F);
        carry(EntityType.MULE, 0.5F, -0.03125F, 0.95F);
        carry(EntityType.LLAMA, 0.5F, 0.25F, 0.95F);
        carry(EntityType.TRADER_LLAMA, 0.5F, 0.25F, 0.95F);
        carry(EntityType.TURTLE, 0.3F, 0.0F, 0.85F);

        add(EntityType.ZOMBIE, 0.49F, 0.98F, 0.775F);
        add(EntityType.DROWNED, 0.49F, 0.98F, 0.775F);
        add(EntityType.HUSK, 0.49F, 0.98F, 0.825F);
        add(EntityType.ZOMBIE_VILLAGER, 0.49F, 0.98F, 0.67F);
        add(EntityType.PIGLIN, 0.49F, 0.98F, 0.78F);
        add(EntityType.ZOMBIFIED_PIGLIN, 0.49F, 0.98F, 0.78F);
    }

    private BabySizes() {}

    private static void add(EntityType<?> type, float width, float height, float eyes) {
        add(type, width, height, eyes, height);
    }

    private static void add(EntityType<?> type, float width, float height, float eyes, float seat) {
        SIZES.put(type, new Size(width, height, eyes, seat));
    }

    private static void shrink(EntityType<?> type, float scale, float eyes, float seat) {
        add(type, type.getWidth() * scale, type.getHeight() * scale, eyes, seat);
    }

    private static void carry(EntityType<?> type, float scale, float drop, float eyes) {
        float height = type.getHeight() * scale;
        add(type, type.getWidth() * scale, height, height * eyes, height - drop * scale);
    }

    @Nullable
    private static Size find(LivingEntity entity, EntityPose pose) {
        if (pose == EntityPose.SLEEPING || !entity.isBaby()) return null;
        return entity.getType() == EntityType.CAMEL && pose == EntityPose.SITTING ? CAMEL_SITTING : SIZES.get(entity.getType());
    }

    public static EntityDimensions fit(LivingEntity entity, EntityPose pose, EntityDimensions original) {
        Size size = find(entity, pose);
        if (size == null) return original;
        float scale = original.width / (entity.getType().getWidth() * entity.getScaleFactor());
        return EntityDimensions.changing(size.width * scale, size.height * scale);
    }

    public static float getEyeHeight(LivingEntity entity, EntityPose pose, EntityDimensions dimensions, float original) {
        Size size = find(entity, pose);
        return size == null ? original : size.eyes * dimensions.height / size.height;
    }

    public static double getSeat(LivingEntity entity, double original) {
        Size size = find(entity, entity.getPose());
        return size == null ? original : (size.seat - RIDER_DEPTH) * entity.getHeight() / size.height;
    }

    private record Size(float width, float height, float eyes, float seat) {}
}
