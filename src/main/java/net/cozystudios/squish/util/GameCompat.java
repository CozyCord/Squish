package net.cozystudios.squish.util;

import net.cozystudios.squish.Squish;
import net.cozystudios.squish.mixin.accessor.MobEntityAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
//? if >=1.21.2 {
//?} else {
import org.joml.Vector3f;
//?}
//? if >=1.21.2 {
/*import net.minecraft.world.entity.EntitySpawnReason;
*///?}
//? if >=1.21.6 {
/*import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
*///?}
//? if >=1.21.9 {
/*import net.minecraft.core.particles.PowerParticleOption;
*///?}
//? if >=26.2 {
/*import net.minecraft.world.entity.EntitySpawnRequest;
*///?}
//? if >=26.3 {
/*import net.minecraft.util.Prediction;
*///?}
//? if >=26.4 {
/*import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.SoundType;
*///?}

import java.util.Optional;
import java.util.UUID;

public final class GameCompat {

    //? if >=1.21.2 {
    /*public static final SoundEvent EAT_SOUND = SoundEvents.GENERIC_EAT.value();
    *///?} else {
    public static final SoundEvent EAT_SOUND = SoundEvents.GENERIC_EAT;
    //?}

    //? if >=1.21.9 {
    /*public static final ParticleOptions DRAGON_BREATH = PowerParticleOption.create(ParticleTypes.DRAGON_BREATH, 1.0F);
    *///?} else {
    public static final ParticleOptions DRAGON_BREATH = ParticleTypes.DRAGON_BREATH;
    //?}

    //? if >=26.4 {
    /*public static final SoundEvent SOUL_SAND_STEP = SoundEvents.SOUL_SAND.stepSound().orElseThrow().value();
    public static final SoundEvent SOUL_SAND_BREAK = SoundEvents.SOUL_SAND.breakSound().orElseThrow().value();
    public static final SoundEvent SOUL_SAND_PLACE = SoundEvents.SOUL_SAND.placeSound().orElseThrow().value();
    public static final SoundEvent BONE_BLOCK_PLACE = SoundEvents.BONE_BLOCK.placeSound().orElseThrow().value();
    public static final SoundEvent BONE_BLOCK_BREAK = SoundEvents.BONE_BLOCK.breakSound().orElseThrow().value();
    public static final SoundEvent AMETHYST_BLOCK_PLACE = SoundEvents.AMETHYST_BLOCK.placeSound().orElseThrow().value();
    public static final SoundEvent AMETHYST_BLOCK_BREAK = SoundEvents.AMETHYST_BLOCK.breakSound().orElseThrow().value();
    public static final SoundEvent HONEY_BLOCK_HIT = SoundEvents.HONEY_BLOCK.hitSound().orElseThrow().value();
    public static final SoundEvent FLOWERING_AZALEA_PLACE = SoundEvents.FLOWERING_AZALEA.placeSound().orElseThrow().value();
    *///?} else {
    public static final SoundEvent SOUL_SAND_STEP = SoundEvents.SOUL_SAND_STEP;
    public static final SoundEvent SOUL_SAND_BREAK = SoundEvents.SOUL_SAND_BREAK;
    public static final SoundEvent SOUL_SAND_PLACE = SoundEvents.SOUL_SAND_PLACE;
    public static final SoundEvent BONE_BLOCK_PLACE = SoundEvents.BONE_BLOCK_PLACE;
    public static final SoundEvent BONE_BLOCK_BREAK = SoundEvents.BONE_BLOCK_BREAK;
    public static final SoundEvent AMETHYST_BLOCK_PLACE = SoundEvents.AMETHYST_BLOCK_PLACE;
    public static final SoundEvent AMETHYST_BLOCK_BREAK = SoundEvents.AMETHYST_BLOCK_BREAK;
    public static final SoundEvent HONEY_BLOCK_HIT = SoundEvents.HONEY_BLOCK_HIT;
    public static final SoundEvent FLOWERING_AZALEA_PLACE = SoundEvents.FLOWERING_AZALEA_PLACE;
    //?}
    //? if >=26.4 {
    /*public static final ResourceKey<BlockSoundSet> AMETHYST = BlockSoundSets.AMETHYST_BLOCK;
    public static final SoundEvent WAX_ON = SoundEvents.HONEYCOMB_WAX_ON.value();
    public static final SoundEvent SCRAPE = SoundEvents.AXE_SCRAPE.value();
    *///?} elif >=26.3 {
    /*public static final SoundType AMETHYST = SoundType.AMETHYST;
    public static final SoundEvent WAX_ON = SoundEvents.HONEYCOMB_WAX_ON;
    public static final SoundEvent SCRAPE = SoundEvents.AXE_SCRAPE.value();
    *///?} else {
    public static final SoundType AMETHYST = SoundType.AMETHYST;
    public static final SoundEvent WAX_ON = SoundEvents.HONEYCOMB_WAX_ON;
    public static final SoundEvent SCRAPE = SoundEvents.AXE_SCRAPE;
    //?}
    //? if >=26.1 {
    /*public static final SoundEvent WOLF_STEP = SoundEvents.WOLF_STEP.value();
    *///?} else {
    public static final SoundEvent WOLF_STEP = SoundEvents.WOLF_STEP;
    //?}
    //? if >=26.3 {
    /*public static final PushReaction BREAKS_WHEN_PUSHED = PushReaction.POPPED;
    *///?} else {
    public static final PushReaction BREAKS_WHEN_PUSHED = PushReaction.DESTROY;
    //?}

    //? if >=26.2 {
    /*private static final EntitySpawnRequest LOADED = new EntitySpawnRequest(EntitySpawnReason.LOAD, true);
    *///?} elif >=1.21.6 {
    /*private static final EntitySpawnReason LOADED = EntitySpawnReason.LOAD;
    *///?}

    private GameCompat() {}

    public static void place(Entity entity, double x, double y, double z, float yaw, float pitch) {
        //? if >=1.21.5 {
        /*entity.snapTo(x, y, z, yaw, pitch);
        *///?} else {
        entity.moveTo(x, y, z, yaw, pitch);
        //?}
    }

    public static BlockPos getSpawn(ServerLevel world) {
        //? if >=1.21.9 {
        /*return world.getRespawnData().pos();
        *///?} else {
        return world.getSharedSpawnPos();
        //?}
    }

    public static void protect(ItemEntity item) {
        //? if >=26.3 {
        /*item.setPermanentlyInvulnerable(true);
        *///?} else {
        item.setInvulnerable(true);
        //?}
    }

    public static void attack(Mob mob, LivingEntity target) {
        //? if >=1.21.2 {
        /*if (mob.level() instanceof ServerLevel world) mob.doHurtTarget(world, target);
        *///?} else {
        mob.doHurtTarget(target);
        //?}
    }

    public static void throwItem(Player player, ItemStack stack) {
        //? if >=26.3 {
        /*player.drop(stack, false, Prediction.SERVER_ONLY);
        *///?} else {
        player.drop(stack, false);
        //?}
    }

    public static void syncVelocity(Entity entity) {
        //? if >=26.3 {
        /*entity.syncVelocity = true;
        *///?} else {
        entity.hurtMarked = true;
        //?}
    }

    public static boolean randomTeleport(LivingEntity entity, double x, double y, double z) {
        //? if >=26.3 {
        /*return entity.randomTeleport(x, y, z, true, BlockTags.CONSUMABLE_DOES_NOT_TELEPORT_TO);
        *///?} else {
        return entity.randomTeleport(x, y, z, true);
        //?}
    }

    //? if >=26.3 {
    /*public static boolean never(BlockState state, BlockGetter world, BlockPos pos, AABB box) {
        return false;
    }
    *///?} else {
    public static boolean never(BlockState state, BlockGetter world, BlockPos pos) {
        return false;
    }
    //?}

    public static void dropLead(Mob mob) {
        //? if >=1.21.4 {
        /*mob.dropLeash();
        *///?} else {
        mob.dropLeash(true, true);
        //?}
    }

    @Nullable
    public static <T extends Entity> T create(EntityType<T> type, Level world) {
        //? if >=1.21.2 {
        /*return type.create(world, EntitySpawnReason.TRIGGERED);
        *///?} else {
        return type.create(world);
        //?}
    }

    public static CompoundTag save(Entity entity) {
        String id = EntityType.getKey(entity.getType()).toString();
        //? if >=1.21.6 {
        /*try (ProblemReporter.ScopedCollector problems = new ProblemReporter.ScopedCollector(entity.problemPath(), Squish.LOGGER)) {
            TagValueOutput output = TagValueOutput.createWithContext(problems, entity.registryAccess());
            output.putString("id", id);
            entity.saveWithoutId(output);
            return output.buildResult();
        }
        *///?} else {
        CompoundTag nbt = new CompoundTag();
        nbt.putString("id", id);
        entity.saveWithoutId(nbt);
        return nbt;
        //?}
    }

    public static Optional<Entity> load(CompoundTag nbt, ServerLevel world) {
        //? if >=1.21.6 {
        /*try (ProblemReporter.ScopedCollector problems = new ProblemReporter.ScopedCollector(Squish.LOGGER)) {
            return EntityType.create(TagValueInput.create(problems, world.registryAccess(), nbt), world, LOADED);
        }
        *///?} elif >=1.21.2 {
        /*return EntityType.create(nbt, world, EntitySpawnReason.LOAD);
        *///?} else {
        return EntityType.create(nbt, world);
        //?}
    }

    @Nullable
    public static ItemEntity drop(Entity entity, ItemStack stack, float height) {
        //? if >=1.21.2 {
        /*return entity.level() instanceof ServerLevel world ? entity.spawnAtLocation(world, stack, height) : null;
        *///?} else {
        return entity.spawnAtLocation(stack, height);
        //?}
    }

    public static boolean hurt(Entity entity, DamageSource source, float amount) {
        //? if >=1.21.2 {
        /*return entity.level() instanceof ServerLevel world && entity.hurtServer(world, source, amount);
        *///?} else {
        return entity.hurt(source, amount);
        //?}
    }

    public static InteractionResult success(Level world) {
        //? if >=1.21.2 {
        /*return InteractionResult.SUCCESS;
        *///?} else {
        return InteractionResult.sidedSuccess(world.isClientSide());
        //?}
    }

    public static DustParticleOptions dust(int color) {
        //? if >=1.21.2 {
        /*return new DustParticleOptions(color, 1.0F);
        *///?} else {
        return new DustParticleOptions(new Vector3f((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F), 1.0F);
        //?}
    }

    public static Item getItem(ResourceLocation id) {
        //? if >=1.21.2 {
        /*return BuiltInRegistries.ITEM.getValue(id);
        *///?} else {
        return BuiltInRegistries.ITEM.get(id);
        //?}
    }

    public static EntityType<?> getEntityType(ResourceLocation id) {
        //? if >=1.21.2 {
        /*return BuiltInRegistries.ENTITY_TYPE.getValue(id);
        *///?} else {
        return BuiltInRegistries.ENTITY_TYPE.get(id);
        //?}
    }

    public static AttributeSupplier.Builder createAnimalAttributes() {
        //? if >=1.21.2 {
        /*return Animal.createAnimalAttributes();
        *///?} else {
        return Mob.createMobAttributes();
        //?}
    }

    public static void setParticle(AreaEffectCloud cloud, ParticleOptions particle) {
        //? if >=1.21.6 {
        /*cloud.setCustomParticle(particle);
        *///?} else {
        cloud.setParticle(particle);
        //?}
    }

    public static float getDropChance(Mob mob, EquipmentSlot slot) {
        //? if >=1.21.5 {
        /*return ((MobEntityAccessor) mob).squish$getDropChances().byEquipment(slot);
        *///?} else {
        return ((MobEntityAccessor) mob).squish$getDropChance(slot);
        //?}
    }

    public static void showMessage(Player player, Component message) {
        //? if >=26.1 {
        /*player.sendOverlayMessage(message);
        *///?} else {
        player.displayClientMessage(message, true);
        //?}
    }

    @Nullable
    public static UUID getOwnerId(TamableAnimal pet) {
        //? if >=1.21.5 {
        /*return pet.getOwnerReference() == null ? null : pet.getOwnerReference().getUUID();
        *///?} else {
        return pet.getOwnerUUID();
        //?}
    }

    public static void setOwner(TamableAnimal pet, Player owner) {
        //? if >=1.21.5 {
        /*pet.setOwner(owner);
        *///?} else {
        pet.setOwnerUUID(owner.getUUID());
        //?}
    }

    public static boolean isMovedHere(Entity entity) {
        //? if >=1.21.5 {
        /*return entity.isLocalInstanceAuthoritative();
        *///?} else {
        return entity.isControlledByLocalInstance();
        //?}
    }

    public static ServerLevel getWorld(ServerPlayer player) {
        return (ServerLevel) player.level();
    }

    public static int getBottom(Level world) {
        //? if >=1.21.2 {
        /*return world.getMinY();
        *///?} else {
        return world.getMinBuildHeight();
        //?}
    }

    public static int getTop(Level world) {
        //? if >=1.21.2 {
        /*return world.getMaxY();
        *///?} else {
        return world.getMaxBuildHeight() - 1;
        //?}
    }
}
