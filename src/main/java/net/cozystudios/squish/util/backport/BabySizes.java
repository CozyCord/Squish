package net.cozystudios.squish.util.backport;

import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.EntityAttachments;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;

import java.util.HashMap;
import java.util.Map;

public final class BabySizes {
    private static final EntityDimensions CAMEL_SITTING = EntityDimensions.scalable(0.95F, 0.425F).withEyeHeight(0.41F);
    private static final Map<EntityType<?>, EntityDimensions> SIZES = new HashMap<>();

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

        add(EntityType.RABBIT, EntityDimensions.scalable(0.24F, 0.4F).withEyeHeight(0.39F));
        add(EntityType.BEE, EntityDimensions.scalable(0.275F, 0.25F).withEyeHeight(0.15F));
        add(EntityType.SQUID, EntityDimensions.scalable(0.5F, 0.5F).withEyeHeight(0.37F));
        add(EntityType.GLOW_SQUID, EntityDimensions.scalable(0.5F, 0.5F).withEyeHeight(0.37F));
        add(EntityType.CAMEL, EntityDimensions.scalable(0.95F, 1.4F).withEyeHeight(1.38F));
        add(EntityType.ARMADILLO, EntityType.ARMADILLO.getDimensions().scale(0.6F).withEyeHeight(0.21875F));
        add(EntityType.VILLAGER, EntityDimensions.scalable(0.49F, 0.98F).withEyeHeight(0.63F));

        shrink(EntityType.DOLPHIN, 0.65F, 0.09375F, 0.3125F);
        shrink(EntityType.FOX, 0.6F, 0.34375F, 0.375F);
        shrink(EntityType.PANDA, 0.5F, 0.28125F, 0.5625F);

        carry(EntityType.HORSE, 0.7F, 0.125F, 0.0F);
        carry(EntityType.SKELETON_HORSE, 0.7F, 0.25F, 0.0F);
        carry(EntityType.ZOMBIE_HORSE, 0.7F, 0.25F, 0.0F);
        carry(EntityType.DONKEY, 0.5F, -0.03125F, -0.3125F);
        carry(EntityType.MULE, 0.5F, -0.03125F, -0.3125F);
        carry(EntityType.LLAMA, 0.5F, 0.25F, -0.3F);
        carry(EntityType.TRADER_LLAMA, 0.5F, 0.25F, -0.3F);
        carry(EntityType.TURTLE, 0.3F, 0.0F, -0.25F);

        ride(EntityType.ZOMBIE, 0.775F, 0.1875F);
        ride(EntityType.DROWNED, 0.775F, 0.1875F);
        ride(EntityType.HUSK, 0.825F, 0.1875F);
        ride(EntityType.ZOMBIE_VILLAGER, 0.67F, 0.125F);
        ride(EntityType.PIGLIN, 0.78F, 0.1875F);
        ride(EntityType.ZOMBIFIED_PIGLIN, 0.78F, 0.1875F);
    }

    private BabySizes() {}

    private static void add(EntityType<?> type, EntityDimensions size) {
        SIZES.put(type, size);
    }

    private static void add(EntityType<?> type, float width, float height, float eyes, float seat) {
        add(type, attach(EntityDimensions.scalable(width, height).withEyeHeight(eyes), EntityAttachment.PASSENGER, seat, 0.0F));
    }

    private static void shrink(EntityType<?> type, float scale, float eyes, float seat) {
        add(type, attach(type.getDimensions().scale(scale).withEyeHeight(eyes), EntityAttachment.PASSENGER, seat, 0.0F));
    }

    private static void carry(EntityType<?> type, float scale, float drop, float back) {
        add(type, attach(type.getDimensions(), EntityAttachment.PASSENGER, type.getHeight() - drop, back).scale(scale));
    }

    private static void ride(EntityType<?> type, float eyes, float seat) {
        add(type, attach(EntityDimensions.scalable(0.49F, 0.98F).withEyeHeight(eyes), EntityAttachment.VEHICLE, seat, 0.0F));
    }

    private static EntityDimensions attach(EntityDimensions size, EntityAttachment attachment, float height, float back) {
        return size.withAttachments(EntityAttachments.builder().attach(attachment, 0.0F, height, back));
    }

    public static EntityDimensions fit(LivingEntity entity, Pose pose, EntityDimensions original) {
        if (!entity.isBaby()) return original;
        EntityDimensions size = SIZES.get(entity.getType());
        if (size == null) return original;
        if (entity.getType() == EntityType.CAMEL && pose == Pose.SITTING) return CAMEL_SITTING;
        return entity.getType() == EntityType.GOAT && pose == Pose.LONG_JUMPING ? size.scale(0.7F) : size;
    }
}
